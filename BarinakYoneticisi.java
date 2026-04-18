package service;

import exception.KayitBulunamadi;
import exception.DogrulamaHatasi;
import model.Hayvan;
import model.Kedi;
import model.Kopek;
import repository.GenericDeposu;
import util.DosyaYardimcisi;

import java.util.List;

public class BarinakYoneticisi  {

    private GenericDeposu<Hayvan> hayvanDepo;

    public BarinakYoneticisi () {
        this.hayvanDepo = new GenericDeposu<>();
        // Başlangıç verisi
        try {
            hayvanDepo.add(new Kopek(1, "Karabaş", 3, 25.5, "Kangal"));
            hayvanDepo.add(new Kedi(2, "Pamuk", 2, 4.0, "Van Kedisi"));
        } catch (DogrulamaHatasi e) {
            e.printStackTrace();
        }
    }

    // Yeni hayvan ekleme (Polimorfizm: Kopek/Kedi nesnesi Hayvan referansına atanıyor)
    public void hayvanEkle(int type, int id, String isim, int yas, double agirlik, String cins) {
        try {
            // ID var mı kontrol
            if (hayvanDepo.getById(id) != null) {
                System.out.println("Hata: Bu ID zaten kayıtlı: " + id);
                return;
            }

            Hayvan hayvan;
            if (type == 1) hayvan = new Kopek(id, isim, yas, agirlik, cins);
            else if (type == 2) hayvan = new Kedi(id, isim, yas, agirlik, cins);
            else { System.out.println("Hata: Böyle bir tür yok"); return; }

            hayvanDepo.add(hayvan);
            System.out.println("Hayvan başarıyla eklendi.");

        } catch (DogrulamaHatasi e) {
            System.err.println("Hata: " + e.getMessage());
        }
    }



    public void hayvaniSil(int id) {
        boolean isRemoved = hayvanDepo.remove(id);
        if (isRemoved) {
            System.out.println("Hayvan silindi ID: " + id);
            DosyaYardimcisi.logToFile("Hayvan silindi ID: " + id);
        } else {
            // Özel RuntimeException kullanımı
            throw new KayitBulunamadi("Silinecek ID bulunamadı: " + id);
        }
    }

    public void hayvanListele() {
        List<Hayvan> list = hayvanDepo.getAll();
        // Collections.sort kullanımı
        java.util.Collections.sort(list);

        System.out.println("\n--- Hayvan Listesi ---");
        for (Hayvan a : list) {
            System.out.println(a.getDetails());
        }
    }

    // Arama İşlemi (String metotları)
    public void hayvanAra(String query) {
        List<Hayvan> all = hayvanDepo.getAll();
        boolean found = false;
        for (Hayvan a : all) {
            // String metotları: toLowerCase, contains
            if (a.getIsim().toLowerCase().contains(query.toLowerCase()) ||
                    a.getCins().toLowerCase().contains(query.toLowerCase())) {
                System.out.println("Bulundu: " + a.getDetails());
                found = true;
            }
        }
        if (!found) System.out.println("Kayıt bulunamadı.");
    }

    public void hayvanaAsiYap(int id, String asiAdi) {
        Hayvan a = hayvanDepo.findById(id);
        if (a != null) {
            a.asiEkle(asiAdi);
        } else {
            System.out.println("Hayvan bulunamadı!");
        }
    }

    public void asiBilgisiGoster(int id) {
        Hayvan a = hayvanDepo.findById(id);
        if (a != null) {
            a.asiKartiGoster();
        }
    }

    // Bakım işlemleri
    public void bakimYap(int id, String type) {
        Hayvan a = hayvanDepo.findById(id);
        if (a == null) {
            System.out.println("Hayvan bulunamadı.");
            return;
        }

        // Switch-case yapısı
        switch (type.toLowerCase()) {
            case "besle":
                a.besle();
                break;
            case "temizle":
                a.temizle();
                break;
            default:
                System.out.println("Geçersiz bakım türü.");
        }
    }

    // Hesaplama
    public void ucretHesapla(int id) {
        Hayvan a = hayvanDepo.findById(id);
        if(a != null) {
            double temelUcret = 100.0;
            // Explicit cast örneği (double int)
            int yaklasikUcret = (int) a.asiUcretiHesapla(temelUcret);
            System.out.println("Hesaplanan aşı ücreti: " + yaklasikUcret + " TL");
        }
    }
}
