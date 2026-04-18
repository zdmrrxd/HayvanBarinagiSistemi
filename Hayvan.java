package model;

import exception.DogrulamaHatasi;
import interfaces.IBakimYapilabilir;
import interfaces.IAsiYapilabilir;

import java.util.ArrayList;
import java.util.List;

// Hem Abstract sınıf hem interface implementasyonu (Çoklu Kalıtım Rolü)
public abstract class Hayvan extends TemelVarlik implements IBakimYapilabilir, IAsiYapilabilir, Comparable<Hayvan> {

    // Encapsulation: Private alan
    private String isim;
    private int yas;
    private double agirlik;
    private String cins;
    private List<String> asilar; // Collection kullanımı

    // Constructor Overloading 1
    public Hayvan(int id, String isim, int yas) throws DogrulamaHatasi {
        super(id);
        setIsim(isim);
        setYas(yas);
        this.asilar = new ArrayList<>();
    }

    // Constructor Overloading 2
    public Hayvan(int id, String isim, int yas, double agirlik, String cins) throws DogrulamaHatasi {
        this(id, isim, yas); // this() kullanımı
        setAgirlik(agirlik);
        setCins(cins);
    }

    // Setter 1: Null ve Empty kontrolü
    public void setIsim(String isim) throws DogrulamaHatasi {
        if (isim == null || isim.trim().isEmpty()) {
            throw new DogrulamaHatasi("İsim boş olamaz!");
        }
        this.isim = isim;
    }

    // Setter 2: Aralık kontrolü
    public void setYas(int yas) throws DogrulamaHatasi {
        if (yas < 0 || yas > 30) {
            throw new DogrulamaHatasi("Yaş 0-30 arasında olmalıdır.");
        }
        this.yas = yas;
    }

    // Setter 3: Negatif kontrolü
    public void setAgirlik(double agirlik) throws DogrulamaHatasi {
        if (agirlik <= 0) {
            throw new DogrulamaHatasi("Ağırlık 0'dan büyük olmalıdır.");
        }
        this.agirlik = agirlik;
    }

    // Setter 4: Null kontrolü
    public void setCins(String cins) throws DogrulamaHatasi {
        if (cins == null) {
            throw new DogrulamaHatasi("Cins bilgisi null olamaz.");
        }
        this.cins = cins;
    }

    // Getterlar
    public String getIsim() { return isim; }
    public int getYas() { return yas; }
    public double getAgirlik() { return agirlik; }
    public String getCins() { return cins; }
    public List<String> getAsilar() { return asilar; }


    @Override
    public double asiUcretiHesapla(double temelUcret) {
        return temelUcret + (asilar.size() * 50);
    }


    @Override
    public void asiEkle(String asiAdi) {
        this.asilar.add(asiAdi);
        System.out.println(isim + " isimli hayvana " + asiAdi + " aşısı yapıldı.");
    }

    @Override
    public void asiKartiGoster() {
        System.out.println("--- " + isim + " Aşı Karnesi ---");
        if(asilar.isEmpty()){
            System.out.println("Henüz aşı yapılmamış.");
        } else {
            for(String v : asilar) { // for-each döngüsü
                System.out.println("- " + v);
            }
        }
    }

    // Polimorfizm: compareTo override
    @Override
    public int compareTo(Hayvan o) {
        return this.isim.compareTo(o.isim);
    }

    public abstract String bakimBilgisiAl();
}