package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.dto;



import java.math.BigDecimal;

public record ProductoProveedorDTO(
        String nombreProducto,
        Integer cantidad,
        BigDecimal precioUnitario,
        String nombreProveedor,
        String direccion,
        String apoderadoLegal
) {}
