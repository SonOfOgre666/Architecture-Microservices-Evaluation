package ma.projet.beans;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "mariage")
public class Mariage {
    
    @EmbeddedId
    private MariagePK id;
    
    @ManyToOne
    @MapsId("hommeId")
    @JoinColumn(name = "homme_id")
    private Homme homme;
    
    @ManyToOne
    @MapsId("femmeId")
    @JoinColumn(name = "femme_id")
    private Femme femme;
    
    @Column(name = "date_debut", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    
    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;
    
    @Column(name = "nombre_enfants")
    private int nombreEnfants;
    
    // Constructeurs
    public Mariage() {
    }
    
    public Mariage(Homme homme, Femme femme, Date dateDebut, Date dateFin, int nombreEnfants) {
        this.id = new MariagePK(homme.getId(), femme.getId(), dateDebut);
        this.homme = homme;
        this.femme = femme;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nombreEnfants = nombreEnfants;
    }
    
    // Getters et Setters
    public MariagePK getId() {
        return id;
    }
    
    public void setId(MariagePK id) {
        this.id = id;
    }
    
    public Homme getHomme() {
        return homme;
    }
    
    public void setHomme(Homme homme) {
        this.homme = homme;
    }
    
    public Femme getFemme() {
        return femme;
    }
    
    public void setFemme(Femme femme) {
        this.femme = femme;
    }
    
    public Date getDateDebut() {
        return dateDebut;
    }
    
    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }
    
    public Date getDateFin() {
        return dateFin;
    }
    
    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }
    
    public int getNombreEnfants() {
        return nombreEnfants;
    }
    
    public void setNombreEnfants(int nombreEnfants) {
        this.nombreEnfants = nombreEnfants;
    }
}

@Embeddable
class MariagePK implements Serializable {
    
    @Column(name = "homme_id")
    private int hommeId;
    
    @Column(name = "femme_id")
    private int femmeId;
    
    @Column(name = "date_debut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    
    public MariagePK() {
    }
    
    public MariagePK(int hommeId, int femmeId, Date dateDebut) {
        this.hommeId = hommeId;
        this.femmeId = femmeId;
        this.dateDebut = dateDebut;
    }
    
    // Getters, Setters, equals et hashCode
    public int getHommeId() {
        return hommeId;
    }
    
    public void setHommeId(int hommeId) {
        this.hommeId = hommeId;
    }
    
    public int getFemmeId() {
        return femmeId;
    }
    
    public void setFemmeId(int femmeId) {
        this.femmeId = femmeId;
    }
    
    public Date getDateDebut() {
        return dateDebut;
    }
    
    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MariagePK)) return false;
        MariagePK that = (MariagePK) o;
        return hommeId == that.hommeId && 
               femmeId == that.femmeId && 
               dateDebut.equals(that.dateDebut);
    }
    
    @Override
    public int hashCode() {
        int result = hommeId;
        result = 31 * result + femmeId;
        result = 31 * result + dateDebut.hashCode();
        return result;
    }
}
