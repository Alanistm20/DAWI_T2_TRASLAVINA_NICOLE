package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.entity;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Getter @Setter
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nombre_producto", nullable=false)
    private String nombreProducto;

    @Column(nullable=false)
    private Integer cantidad;

    @Column(name="precio_unitario", nullable=false)
    private BigDecimal precioUnitario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable=false)
    private Proveedor proveedor;
}
