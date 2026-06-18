package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Gere a bilheteira: preços, lugares e bilhetes comprados.
 * Cobre as operações de BilheteiraView + GestaoBilheteiraView.
 */
public class GestaoBilheteira {

    private List<Bilhete> bilhetesVendidos;
    private int    lugaresTotal;
    private double precoNormal;
    private double precoVIP;

    //  Construtores

    public GestaoBilheteira(int lugaresTotal, double precoNormal, double precoVIP) {
        this.lugaresTotal    = lugaresTotal;
        this.precoNormal     = precoNormal;
        this.precoVIP        = precoVIP;
        this.bilhetesVendidos = new LinkedList<>();
    }

    //  Getters / Setters

    public int    getLugaresTotal()                     { return lugaresTotal; }
    public void   setLugaresTotal(int n)               { this.lugaresTotal = n; }

    public double getPrecoNormal()                      { return precoNormal; }
    public void   setPrecoNormal(double p)             { this.precoNormal = p; }

    public double getPrecoVIP()                         { return precoVIP; }
    public void   setPrecoVIP(double p)                { this.precoVIP = p; }

    public List<Bilhete> getBilhetesVendidos()          { return bilhetesVendidos; }

    // lógica

    public boolean comprarBilhete(Bilhete bilhete) {
        if (getLugaresDisponiveis() <= 0) return false;
        if (bilhetesVendidos.contains(bilhete)) return false; // lugar duplicado
        bilhetesVendidos.add(bilhete);
        return true;
    }

    public boolean cancelarBilhete(Bilhete bilhete) {
        return bilhetesVendidos.remove(bilhete);
    }

    public int getLugaresVendidos()    { return bilhetesVendidos.size(); }
    public int getLugaresDisponiveis() { return lugaresTotal - getLugaresVendidos(); }

    public int getPercentagemOcupacao() {
        if (lugaresTotal == 0) return 0;
        return (int) ((getLugaresVendidos() / (double) lugaresTotal) * 100);
    }

    public double getReceitaTotal() {
        return bilhetesVendidos.stream()
                .mapToDouble(Bilhete::getPreco)
                .sum();
    }

    public static boolean isPrecosValidos(double normal, double vip) {
        return normal > 0 && vip > 0 && vip >= normal;
    }
}