package ma.projet.classes;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "projet")
public class Projet {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "nom", nullable = false)
    private String nom;
    
    @Column(name = "date_debut", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    
    @ManyToOne
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employeResponsable;
    
    @OneToMany(mappedBy = "projet", fetch = FetchType.LAZY)
    private List<Tache> taches;
    
    // Constructeurs
    public Projet() {
    }
    
    public Projet(String nom, Date dateDebut, Employe employeResponsable) {
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.employeResponsable = employeResponsable;
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public Date getDateDebut() {
        return dateDebut;
    }
    
    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }
    
    public Employe getEmployeResponsable() {
        return employeResponsable;
    }
    
    public void setEmployeResponsable(Employe employeResponsable) {
        this.employeResponsable = employeResponsable;
    }
    
    public List<Tache> getTaches() {
        return taches;
    }
    
    public void setTaches(List<Tache> taches) {
        this.taches = taches;
    }
}
