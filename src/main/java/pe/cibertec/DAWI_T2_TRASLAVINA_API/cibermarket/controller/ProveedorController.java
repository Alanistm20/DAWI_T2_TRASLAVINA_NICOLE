package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.entity.Proveedor;
import pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.service.ProveedorService;

import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    private final ProveedorService service;

    public ProveedorController(ProveedorService service) {
        this.service = service;
    }

    // listarProveedores
    @GetMapping
    public ResponseEntity<List<Proveedor>> listarProveedores() {
        return ResponseEntity.ok(service.listarProveedores());
    }
}
