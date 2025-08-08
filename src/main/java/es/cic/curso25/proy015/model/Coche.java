package es.cic.curso25.proy015.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Coche {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String marca;

    private int anoFabricacion;

    private String conductorPrincipal;

    private int plaza;

    @ManyToOne
    @JoinColumn(name = "id_garaje")
    private Garaje garaje;

    @OneToMany(mappedBy = "coche", cascade = CascadeType.PERSIST) // para que si se guarda un coche lo hagan sus multas asociadas
    private List<Multa> multas = new ArrayList<>();

    public Coche() {
        
    }

    public Coche(Long id, String marca, int anoFabricacion, String conductorPrincipal, int plaza, Garaje garaje,
            List<Multa> multas) {
        this.id = id;
        this.marca = marca;
        this.anoFabricacion = anoFabricacion;
        this.conductorPrincipal = conductorPrincipal;
        this.plaza = plaza;
        this.garaje = garaje;
        this.multas = multas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnoFabricacion() {
        return anoFabricacion;
    }

    public void setAnoFabricacion(int anoFabricacion) {
        this.anoFabricacion = anoFabricacion;
    }

    public String getConductorPrincipal() {
        return conductorPrincipal;
    }

    public void setConductorPrincipal(String conductorPrincipal) {
        this.conductorPrincipal = conductorPrincipal;
    }

    public int getPlaza() {
        return plaza;
    }

    public void setPlaza(int plaza) {
        this.plaza = plaza;
    }

    public Garaje getGaraje() {
        return garaje;
    }

    public void setGaraje(Garaje garaje) {
        this.garaje = garaje;
    }

    public List<Multa> getMultas() {
        return multas;
    }

    public void setMultas(List<Multa> multas) {
        this.multas = multas;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Coche other = (Coche) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Coche [id=" + id + ", marca=" + marca + ", anoFabricacion=" + anoFabricacion + ", conductorPrincipal="
                + conductorPrincipal + ", plaza=" + plaza + ", garaje=" + garaje + "]";
    }


}
