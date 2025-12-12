package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.entity;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "proveedores")
@Getter @Setter
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nombre_proveedor", nullable=false)
    private String nombreProveedor;

    @Column(nullable=false)
    private String direccion;

    @Column(name="apoderado_legal", nullable=false)
    private String apoderadoLegal;
}

