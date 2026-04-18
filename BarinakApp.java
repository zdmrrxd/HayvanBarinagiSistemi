package Main;

import exception.KayitBulunamadi;
import service.BarinakYoneticisi ;
import util.DosyaYardimcisi;
import java.util.Scanner;


public class BarinakApp {


    // Statik Main Metodu
    public static void main(String[] args) {


    BarinakYoneticisi yonetici = new BarinakYoneticisi ();
        Scanner scanner = new Scanner(System.in);
        int secim = 0;

        System.out.println("Hayvan Barınak Sistemi");

        // do-while döngüsü
        do {
            printMenu();
            System.out.print("Seçiminiz: ");

            // Try-catch ile giriş hatalarını yakalama
            try {
                if (scanner.hasNextInt()) {
                    secim = scanner.nextInt();
                    scanner.nextLine();
                } else {
                    System.out.println("Lütfen sayısal bir değer giriniz.");
                    scanner.next(); // Hatalı girdiyi atlar
                    continue;
                }

                // Switch-case yapısı
                switch (secim) {
                    case 1:
                        System.out.print("Tür (1:Köpek, 2:Kedi): ");
                        int tur = scanner.nextInt();
                        System.out.print("ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("İsim: ");
                        String isim = scanner.nextLine();
                        System.out.print("Yaş: ");
                        int yas = scanner.nextInt();
                        System.out.print("Kilo: ");
                        double agirlik = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Cins: ");
                        String cins = scanner.nextLine();

                        yonetici.hayvanEkle(tur, id, isim, yas, agirlik, cins);
                        break;
                    case 2:
                        System.out.print("Silinecek ID: ");
                        int delId = scanner.nextInt();
                        // Custom Exception ve Genel Exception catch yapısı
                        try {
                            yonetici.hayvaniSil(delId);
                        } catch (KayitBulunamadi e) {
                            System.out.println("Uyarı: " + e.getMessage());
                        } catch (Exception e) {
                            System.out.println("Kritik hata: " + e.getMessage());
                        }
                        break;
                    case 3:
                        System.out.print("Aranacak kelime: ");
                        String q = scanner.nextLine();
                        yonetici.hayvanAra(q);
                        break;
                    case 4:
                        yonetici.hayvanListele();
                        break;
                    case 5:
                        System.out.print("ID: ");
                        int vId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Aşı Adı: ");
                        String vName = scanner.nextLine();
                        yonetici.hayvanaAsiYap(vId, vName);
                        break;
                    case 6:
                        System.out.print("ID: ");
                        int mId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("İşlem (besle/temizle): ");
                        String op = scanner.nextLine();
                        yonetici.bakimYap(mId, op);
                        break;
                    case 7:
                        System.out.print("ID: ");
                        int cId = scanner.nextInt();
                        yonetici.asiBilgisiGoster(cId);
                        break;
                    case 8:
                        System.out.print("ID: ");
                        int costId = scanner.nextInt();
                        yonetici.ucretHesapla(costId);
                        break;
                    case 9:
                        DosyaYardimcisi.readLogs();
                        break;
                    case 0:
                        System.out.println("Çıkış yapılıyor...");
                        break;
                    default:
                        System.out.println("Geçersiz seçim!");
                }

            } catch (Exception e) {
                System.out.println("Ana menüde beklenmedik hata: " + e.getMessage());
            } finally {
                // Finally bloğu örneği
                System.out.println("----------------------------");
            }

        } while (secim != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Yeni Hayvan Ekle");
        System.out.println("2. Hayvan Sil");
        System.out.println("3. Hayvan Ara");
        System.out.println("4. Tüm Hayvanları Listele");
        System.out.println("5. Aşı Yap");
        System.out.println("6. Bakım Yap (Besle/Temizle)");
        System.out.println("7. Aşı Kayıtlarını Gör");
        System.out.println("8. Aşı Ücreti Hesapla");
        System.out.println("9. Sistem Girişlerini Oku");
        System.out.println("0. Çıkış");
    }
}