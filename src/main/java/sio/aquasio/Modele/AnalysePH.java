package sio.aquasio.Modele;

public class AnalysePH {
    private String date;
    private double valeurPH;

    public AnalysePH(String date, double valeurPH) {
        this.date = date;
        this.valeurPH = valeurPH;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getValeurPH() {
        return valeurPH;
    }

    public void setValeurPH(double valeurPH) {
        this.valeurPH = valeurPH;
    }
}
