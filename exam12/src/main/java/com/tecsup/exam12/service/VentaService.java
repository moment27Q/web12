package com.tecsup.exam12.service;

import com.tecsup.exam12.entity.Venta;
import com.tecsup.exam12.entity.Pedido;
import com.tecsup.exam12.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;
    
    @Autowired
    private PedidoService pedidoService;

    public Venta saveVenta(Venta venta) {
        // Marcar el pedido como entregado al crear la venta
        Pedido pedido = venta.getPedido();
        pedido.setEstado(Pedido.EstadoPedido.ENTREGADO);
        pedidoService.updatePedido(pedido);
        
        return ventaRepository.save(venta);
    }

    public Venta updateVenta(Venta venta) {
        return ventaRepository.save(venta);
    }

    public void deleteVenta(Long id) {
        ventaRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Venta> findById(Long id) {
        return ventaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Venta> findAll() {
        return ventaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Venta> findByFechaVentaBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return ventaRepository.findByFechaVentaBetween(fechaInicio, fechaFin);
    }

    @Transactional(readOnly = true)
    public List<Venta> findByCajeroId(Long cajeroId) {
        return ventaRepository.findByCajeroId(cajeroId);
    }

    @Transactional(readOnly = true)
    public BigDecimal getTotalVentasPorPeriodo(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        BigDecimal total = ventaRepository.getTotalVentasPorPeriodo(fechaInicio, fechaFin);
        return total != null ? total : BigDecimal.ZERO;
    }

    @Transactional(readOnly = true)
    public Long countVentasHoy() {
        return ventaRepository.countVentasHoy();
    }

    @Transactional(readOnly = true)
    public List<Venta> findByMetodoPago(Venta.MetodoPago metodoPago) {
        return ventaRepository.findByMetodoPago(metodoPago);
    }

    @Transactional(readOnly = true)
    public List<Venta> findVentasDeHoy() {
        LocalDateTime inicioHoy = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime finHoy = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59);
        return findByFechaVentaBetween(inicioHoy, finHoy);
    }

    @Transactional(readOnly = true)
    public BigDecimal getTotalVentasHoy() {
        LocalDateTime inicioHoy = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime finHoy = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59);
        return getTotalVentasPorPeriodo(inicioHoy, finHoy);
    }
}
