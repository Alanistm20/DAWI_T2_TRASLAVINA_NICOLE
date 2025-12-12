package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.dto.ProductoProveedorDTO;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.entity.Producto;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

   @Query("""
SELECT new pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.dto.ProductoProveedorDTO(
    p.nombreProducto,
    p.cantidad,
    p.precioUnitario,
    pr.nombreProveedor,
    pr.direccion,
    pr.apoderadoLegal
)
FROM Producto p JOIN p.proveedor pr
WHERE pr.id = :idProveedor
""")

    List<ProductoProveedorDTO> listarProductosPorProveedor(@Param("idProveedor") Long idProveedor);
}
