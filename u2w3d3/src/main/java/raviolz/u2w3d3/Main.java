package raviolz.u2w3d3;

import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) throws Exception {
        Info info = new Info("Mario", "Rossi", new SimpleDateFormat("dd/MM/yyyy").parse("22/01/1990"));
        DataSource adapter = new InfoAdapter(info);
        UserData userData = new UserData();
        userData.getData(adapter);
        userData.stampaDati();
    }
}