package com.lrpa.app.utils;

import com.lrpa.app.controller.dto.requestdto.PageableDto;
import com.lrpa.app.persistance.enums.EstadoProducto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.text.DecimalFormat;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public final class Utility {
    //SUMAR TODOS LOS PRECIOS DE CADA PRODUCTO
    /*public static BigDecimal getTotalPrice(List<Integer> dishes) {
        return dishes.stream()
                .map(DishDTO::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }*/

    /*  GESTIÓN DEL PEDIDO POR PRODUCTO
    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public Pedido crearPedido(Pedido pedido) {
        // Validar los productos en el pedido
        for (DetallePedido detalle : pedido.getDetalles()) {
            Producto producto = productoRepository.findById(detalle.getProducto().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
            if (producto.getStock() < detalle.getCantidad()) {
                throw new BusinessException("Stock insuficiente para el producto " + producto.getNombre());
            }
            detalle.setPedido(pedido);
            detalle.setProducto(producto);
            detalle.setPrecio(producto.getPrecio());
        }
        // Calcular el total del pedido
        pedido.setTotal(pedido.getDetalles().stream()
                .mapToDouble(detalle -> detalle.getCantidad() * detalle.getPrecio())
                .sum());
        // Guardar el pedido en la base de datos
        return pedidoRepository.save(pedido);
    }
   */

    // Region metodo que permite ordenar y paginar
    public Pageable setPageable(PageableDto pageableDTO) {
        Integer sortOrder = pageableDTO.getOrder();
        String sortField = pageableDTO.getField();
        int pageNumber = pageableDTO.getPageNumber();
        int perPage = pageableDTO.getPageSize();

        Pageable pageable;
        if (Objects.nonNull(sortOrder) && !sortField.isBlank()) {
            Sort.Direction direction = sortOrder.equals(1) ? Sort.Direction.ASC : Sort.Direction.DESC;
            pageable = PageRequest.of(pageNumber, perPage, Sort.by(direction, sortField));
        } else {
            pageable = PageRequest.of(pageNumber, perPage, Sort.by("id").descending());
        }
        return pageable;
    }

    public static boolean validateEmail(String email) {
        email=StringUtils.trimAllWhitespace(email);
        Pattern emailRegex = Pattern.compile("^[a-z0-9ñÑ]+(?!.*(?:\\+{2,}|\\-{2,}|\\.{2,}))(?:[\\.+\\-_]{0,1}[a-z0-9Ññ])*@gmail\\.com$", Pattern.CASE_INSENSITIVE);
        Matcher matcher = emailRegex.matcher(email);
        return matcher.find();
    }

    public static EstadoProducto convertStringByEnum(String status) {
        try {
            return EstadoProducto.valueOf(status);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Estado no válido: " + status);
        }
    }


    // ? Para formatear un numero a cadena input 12345L , formato ###,###.## === 12,345.00
    public static String numberFormat(double src, String fmt) {// Format : ###.####
        fmt = fmt.replace("#", "0");
        DecimalFormat df = new DecimalFormat(fmt);
        return df.format(src);
    }

    public static String numberFormat(long src, String fmt) {// Format : ###.####
        fmt = fmt.replace("#", "0");
        DecimalFormat df = new DecimalFormat(fmt);
        return df.format(src);
    }
}
