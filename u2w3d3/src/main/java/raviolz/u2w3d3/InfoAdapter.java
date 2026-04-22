package raviolz.u2w3d3;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;

public class InfoAdapter implements DataSource { // per dire che si comporta come un datasource perche' userdata accetta solo Datasource

    private Info info; // oggeto info da adattare

    public InfoAdapter(Info info) {
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        return info.getNome() + " " + info.getCognome(); // adatto gli attributi di info al metodo di Userdata. Ha nome e Cognome il metodo vuole nome completo
    }

    @Override
    public int getEta() { // UserData vuole l eta', ma Info ha la data di nascita
        LocalDate nascita = info.getDataDiNascita()
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        return Period.between(nascita, LocalDate.now()).getYears();
    }
}