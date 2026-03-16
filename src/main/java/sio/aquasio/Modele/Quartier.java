package sio.aquasio.Modele;

import java.util.ArrayList;

public class Quartier {
    private int idQuartier;
    private String nomQuartier;
    private ArrayList<PointPrelevement> lesPoints;

    public Quartier(int idQuartier, String nomQuartier) {
        this.idQuartier = idQuartier;
        this.nomQuartier = nomQuartier;
        this.lesPoints = new ArrayList<>();
    }

    public int getIdQuartier() {
        return idQuartier;
    }

    public void setIdQuartier(int idQuartier) {
        this.idQuartier = idQuartier;
    }

    public String getNomQuartier() {
        return nomQuartier;
    }

    public void setNomQuartier(String nomQuartier) {
        this.nomQuartier = nomQuartier;
    }

    public ArrayList<PointPrelevement> getLesPoints() {
        return lesPoints;
    }

    public void setLesPoints(ArrayList<PointPrelevement> lesPoints) {
        this.lesPoints = lesPoints;
    }
}
