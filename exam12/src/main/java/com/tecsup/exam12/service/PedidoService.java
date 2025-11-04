package com.tecsup.exam12.service;

import com.tecsup.exam12.entity.Pedido;
import com.tecsup.exam12.entity.Mesa;
import com.tecsup.exam12.entity.DetallePedido;
import com.tecsup.exam12.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;
    
    @Autowired
    private MesaService mesaService;

    public Pedido savePedido(Pedido pedido) {
        // Calcular total del pedido
        BigDecimal total = BigDecimal.ZERO;
        if (pedido.getDetalles() != null) {
            for (DetallePedido detalle : pedido.getDetalles()) {
                total = total.add(detalle.getSubtotal());
            }
        }
        pedido.setTotal(total);
        
        // Cambiar estado de la mesa a ocupada si el pedido está activo
        if (pedido.getEstado() == Pedido.EstadoPedido.PENDIENTE || 
            pedido.getEstado() == Pedido.EstadoPedido.EN_PREPARACION) {
            Mesa mesa = pedido.getMesa();
            mesa.setEstado(Mesa.EstadoMesa.OCUPADA);
            mesaService.saveMesa(mesa);
        }
        
        return pedidoRepository.save(pedido);
    }

    public Pedido updatePedido(Pedido pedido) {
        return savePedido(pedido);
    }

    public void deletePedido(Long id) {
        Optional<Pedido> pedidoOpt = pedidoRepository.findById(id);
        if (pedidoOpt.isPresent()) {
            Pedido pedido = pedidoOpt.get();
            // Liberar mesa si se cancela el pedido
            Mesa mesa = pedido.getMesa();
            mesa.setEstado(Mesa.EstadoMesa.DISPONIBLE);
            mesaService.saveMesa(mesa);
            
            pedidoRepository.deleteById(id);
        }
    }

    @Transactional(readOnly = true)
    public Optional<Pedido> findById(Long id) {
        return pedidoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Pedido> findAll() {
        return pedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Pedido> findByEstado(Pedido.EstadoPedido estado) {
        return pedidoRepository.findByEstado(estado);
    }

    @Transactional(readOnly = true)
    public List<Pedido> findByMesaId(Long mesaId) {
        return pedidoRepository.findByMesaId(mesaId);
    }

    @Transactional(readOnly = true)
    public List<Pedido> findByUsuarioId(Long usuarioId) {
        return pedidoRepository.findByUsuarioId(usuarioId);
    }

    @Transactional(readOnly = true)
    public List<Pedido> findPedidosActivos() {
        return pedidoRepository.findPedidosActivos();
    }

    @Transactional(readOnly = true)
    public Long countPedidosPendientes() {
        return pedidoRepository.countPedidosPendientes();
    }

    @Transactional(readOnly = true)
    public List<Pedido> findByFechaHoraBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return pedidoRepository.findByFechaHoraBetween(fechaInicio, fechaFin);
    }

    public Pedido cambiarEstadoPedido(Long pedidoId, Pedido.EstadoPedido nuevoEstado) {
        Optional<Pedido> pedidoOpt = findById(pedidoId);
        if (pedidoOpt.isPresent()) {
            Pedido pedido = pedidoOpt.get();
            pedido.setEstado(nuevoEstado);
            
            // Si el pedido se entrega o cancela, liberar la mesa
            if (nuevoEstado == Pedido.EstadoPedido.ENTREGADO || 
                nuevoEstado == Pedido.EstadoPedido.CANCELADO) {
                Mesa mesa = pedido.getMesa();
                mesa.setEstado(Mesa.EstadoMesa.DISPONIBLE);
                mesaService.saveMesa(mesa);
            }
            
            return updatePedido(pedido);
        }
        throw new RuntimeException("Pedido no encontrado con ID: " + pedidoId);
    }
}
