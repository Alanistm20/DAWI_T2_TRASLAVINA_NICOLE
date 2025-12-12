package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.service;



import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.dto.ProductoProveedorDTO;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.entity.Producto;

import java.util.List;

public interface ProductoService {
    List<Producto> listarProductos();
    Producto agregarProducto(Producto producto);
    void eliminarProducto(Long id);
    List<ProductoProveedorDTO> listarProductosPorProveedor(Long idProveedor);
}

