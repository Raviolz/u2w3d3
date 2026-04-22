package raviolz.u2w3d3;

public class UserData {
    private String nomeCompleto;
    private int eta;

    public void getData(DataSource ds) {
        nomeCompleto = ds.getNomeCompleto();
        eta = ds.getEta();
    }

    public void stampaDati() {
        System.out.println("Nome completo: " + nomeCompleto);
        System.out.println("Età: " + eta);
    }
}