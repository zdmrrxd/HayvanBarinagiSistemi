package model;

import exception.DogrulamaHatasi;

public class Kopek extends Hayvan {

    public Kopek(int id, String isim, int yas, double agirlik, String cins) throws DogrulamaHatasi {
        super(id, isim, yas, agirlik, cins);
    }

    @Override
    public String getDetails() {
        return "Köpek [ID=" + getId() +
                ", Ad=" + getIsim() +
                ", Yaş=" + getYas() +
                ", Cins=" + getCins() +
                ", Kilo=" + getAgirlik() + "]";
    }

    @Override
    public String getType() {
        return "Köpek";
    }

    @Override
    public void besle() {
        System.out.println(getIsim() + " isimli köpek kemik ile beslendi.");
    }

    @Override
    public void temizle() {
        System.out.println(getIsim() + " isimli köpeğin tüyleri tarandı.");
    }

    @Override
    public String bakimBilgisiAl() {
        return "Köpek bakımı tamamlandı.";
    }


}