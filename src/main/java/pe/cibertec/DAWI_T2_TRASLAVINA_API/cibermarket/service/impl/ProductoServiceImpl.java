package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.service.impl;



import org.springframework.stereotype.Service;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.dto.ProductoProveedorDTO;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.entity.Producto;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.exception.ResourceNotFoundException;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.repository.ProductoRepository;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.service.ProductoService;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Producto> listarProductos() {
        return repo.findAll();
    }

    @Override
    public Producto agregarProducto(Producto producto) {
        return repo.save(producto);
    }

    @Override
    public void eliminarProducto(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Producto no encontrado con id: " + id);
        }
        repo.deleteById(id);
    }

    @Override
    public List<ProductoProveedorDTO> listarProductosPorProveedor(Long idProveedor) {
        return repo.listarProductosPorProveedor(idProveedor);
    }
}

