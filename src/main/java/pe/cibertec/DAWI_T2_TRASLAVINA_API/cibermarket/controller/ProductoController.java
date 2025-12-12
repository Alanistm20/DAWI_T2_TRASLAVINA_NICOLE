package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.controller;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.dto.ProductoProveedorDTO;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.entity.Producto;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.service.ProductoService;
import java.util.List;
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // listarProductos
    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        return ResponseEntity.ok(service.listarProductos());
    }

    // agregarProductos
    @PostMapping
    public ResponseEntity<Producto> agregarProducto(@RequestBody Producto producto) {
        Producto saved = service.agregarProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // eliminarProductos
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarProducto(@PathVariable Long id) {
        service.eliminarProducto(id);
        return ResponseEntity.ok("Producto eliminado correctamente");
    }

    //  reporte
    @GetMapping("/reporte/proveedor/{idProveedor}")
    public ResponseEntity<List<ProductoProveedorDTO>> listarProductosPorProveedor(@PathVariable Long idProveedor) {
        return ResponseEntity.ok(service.listarProductosPorProveedor(idProveedor));
    }
}
