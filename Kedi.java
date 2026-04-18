package model;

import exception.DogrulamaHatasi;

public class Kedi extends Hayvan {

    public Kedi(int id, String name, int age, double weight, String breed) throws DogrulamaHatasi {
        super(id, name, age, weight, breed);
    }


    @Override
    public String getDetails() {
        //Kedinin tüm bilgilerini metin olarak döndürür
        return "Kedi [ID=" + getId() +
                ", Ad=" + getIsim() +
                ", Yaş=" + getYas() +
                ", Cins=" + getCins() +
                ", Kilo=" + getAgirlik() + "]";
    }
    //Hayvanın türünü belirtir
    //Polimorfizm
    @Override
    public String getType() {
        return "Kedi";
    }

    //Kediye özgü bakım işlemleri tanımlanmıştır
    //Polimorfizm
    @Override
    public void besle() {
        System.out.println(getIsim() + " isimli kedi yaş mama ile beslendi.");
    }

    @Override
    public void temizle() {
        System.out.println(getIsim() + " isimli kedinin kumu temizlendi.");
    }

    @Override
    public String bakimBilgisiAl() {
        return "Kedi bakımı tamamlandı.";
    }

}