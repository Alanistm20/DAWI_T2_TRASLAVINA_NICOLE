package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.service.impl;


import org.springframework.stereotype.Service;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.entity.Proveedor;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.repository.ProveedorRepository;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.service.ProveedorService;

import java.util.List;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository repo;

    public ProveedorServiceImpl(ProveedorRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Proveedor> listarProveedores() {
        return repo.findAll();
    }
}
