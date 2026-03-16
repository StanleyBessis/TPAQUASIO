package sio.aquasio.Modele;

import java.util.ArrayList;

public class PointPrelevement {
    private int idPoint;
    private String emplacement;
    private ArrayList<AnalysePH> lesAnalyses;

    public PointPrelevement(int idPoint, String emplacement) {
        this.idPoint = idPoint;
        this.emplacement = emplacement;
        this.lesAnalyses = new ArrayList<>();
    }

    public int getIdPoint() { return idPoint; }
    public String getEmplacement() { return emplacement; }
    public ArrayList<AnalysePH> getLesAnalyses() { return lesAnalyses; }

    public double calculerMoyennePH() {
        if (lesAnalyses.isEmpty()) return 0;
        double somme = 0;
        for (AnalysePH a : lesAnalyses) {
            somme += a.getValeurPH();
        }
        return somme / lesAnalyses.size();
    }

    public boolean isEauAcide() {
        return calculerMoyennePH() < 7.0;
    }
}

