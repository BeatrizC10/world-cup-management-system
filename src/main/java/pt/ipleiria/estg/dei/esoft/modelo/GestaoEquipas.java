
package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.LinkedList;
import java.util.List;

public class GestaoEquipas {

    private List<Equipa> equipas;

    public GestaoEquipas() {
        equipas = new LinkedList<>();
    }

    public boolean addEquipa(Equipa equipa) {

        for (Equipa e : equipas) {
            if (e.getNome().equalsIgnoreCase(equipa.getNome())) {
                return false;
            }
        }

        equipas.add(equipa);
        return true;
    }

    public boolean removeEquipa(Equipa equipa) {
        return equipas.remove(equipa);
    }

    public List<Equipa> getEquipas() { return equipas; }

    public int size()      { return equipas.size(); }
    public boolean isEmpty() { return equipas.isEmpty(); }
}