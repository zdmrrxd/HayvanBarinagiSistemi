package Main;

import exception.KayitBulunamadi;
import service.BarinakYoneticisi;
import util.DosyaYardimcisi;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BarinakSwingArayuz extends JFrame {

    // Servis katmanı nesnesi
    // Tüm hayvan işlemlerini burada çağırıyoruz
    private final BarinakYoneticisi yonetici;

    // Yeni hayvan ekleme form alanları
    private JTextField txtTur;
    private JTextField txtId;
    private JTextField txtIsim;
    private JTextField txtYas;
    private JTextField txtAgirlik;
    private JTextField txtCins;

    // Silme ve arama alanları
    private JTextField txtSilId;
    private JTextField txtArama;

    // Aşı işlemleri alanları
    private JTextField txtAsiId;
    private JTextField txtAsiAdi;

    // Bakım işlemleri alanları
    private JTextField txtBakimId;
    private JTextField txtBakimIslem;

    // Aşı kartı ve ücret hesap için ortak kullanılan ID alanı
    private JTextField txtInfoId;

    // Sağ panelde gösterilecek çıktı alanı
    private JTextArea txtCikti;

    // Renk paleti
    private final Color RENK_SARI = new Color(188, 212, 205);
    private final Color RENK_KEHRIBAR = new Color(101, 194, 170);
    private final Color RENK_KAHVERENGI = new Color(12, 11, 10);

    public BarinakSwingArayuz() {
        // Servisi başlat
        yonetici = new BarinakYoneticisi();

        // Pencere ayarlarını yap
        pencereAyarlariniYap();

        // Tüm arayüz bileşenlerini oluştur
        arayuzBilesenleriniOlustur();
    }

    private void pencereAyarlariniYap() {
        // Pencere başlığı
        setTitle("Hayvan Barınak Sistemi - Swing Arayüz");

        // X ile kapatınca programı tamamen bitir
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Pencere boyutu
        setSize(1000, 800);

        // Ekranın ortasında aç
        setLocationRelativeTo(null);

        // Ana yerleşim
        setLayout(new BorderLayout());
    }

    private void arayuzBilesenleriniOlustur() {
        // Ana panel üst başlık + sol işlemler + sağ çıktı alanını taşır
        JPanel anaPanel = new JPanel(new BorderLayout());
        anaPanel.setBackground(RENK_SARI);

        // Ana panelin üst alt boşluğu
        anaPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        add(anaPanel, BorderLayout.CENTER);

        // Üst başlık
        JLabel lblBaslik = new JLabel("Hayvan Barınak Sistemi Yönetim Paneli", SwingConstants.CENTER);
        lblBaslik.setOpaque(true);
        lblBaslik.setBackground(RENK_KEHRIBAR);
        lblBaslik.setBorder(new EmptyBorder(10, 10, 10, 10));
        lblBaslik.setFont(new Font("SansSerif", Font.BOLD, 22));
        anaPanel.add(lblBaslik, BorderLayout.NORTH);

        // Sol panel tüm giriş alanları ve butonlar için
        JPanel solPanel = new JPanel();
        solPanel.setLayout(new BoxLayout(solPanel, BoxLayout.Y_AXIS));
        solPanel.setBackground(RENK_SARI);
        solPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Sol panel uzun olursa kaydırma gelsin
        JScrollPane solScroll = new JScrollPane(solPanel);
        solScroll.setPreferredSize(new Dimension(380, 0));
        solScroll.setBorder(null);
        anaPanel.add(solScroll, BorderLayout.WEST);

        // Yeni hayvan ekleme başlığı
        solPanel.add(baslikEtiketi("Yeni Hayvan Ekle"));

        // Yeni hayvan ekleme formu 6 satır 2 kolon
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2, 5, 5));
        formPanel.setOpaque(false);
        formPanel.setBorder(new EmptyBorder(8, 0, 8, 0));
        solPanel.add(formPanel);

        formPanel.add(new JLabel("Tür (1:Köpek, 2:Kedi):"));
        txtTur = new JTextField();
        formPanel.add(txtTur);

        formPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("İsim:"));
        txtIsim = new JTextField();
        formPanel.add(txtIsim);

        formPanel.add(new JLabel("Yaş:"));
        txtYas = new JTextField();
        formPanel.add(txtYas);

        formPanel.add(new JLabel("Ağırlık:"));
        txtAgirlik = new JTextField();
        formPanel.add(txtAgirlik);

        formPanel.add(new JLabel("Cins:"));
        txtCins = new JTextField();
        formPanel.add(txtCins);

        // Ekle butonu
        JButton btnEkle = butonOlustur("Hayvan Ekle");
        setFullWidth(btnEkle);
        btnEkle.addActionListener(e -> hayvanEkle());
        solPanel.add(btnEkle);

        solPanel.add(Box.createVerticalStrut(12));

        // Temel işlemler bölümü
        solPanel.add(baslikEtiketi("Temel İşlemler"));

        JPanel temelPanel = new JPanel();
        temelPanel.setLayout(new BoxLayout(temelPanel, BoxLayout.Y_AXIS));
        temelPanel.setOpaque(false);
        temelPanel.setBorder(new EmptyBorder(8, 0, 8, 0));
        solPanel.add(temelPanel);

        // Silme satırı
        JPanel satirSil = satirPaneli();
        satirSil.add(new JLabel("Silinecek ID:"));
        txtSilId = new JTextField(10);
        satirSil.add(txtSilId);
        temelPanel.add(satirSil);

        JButton btnSil = butonOlustur("Hayvan Sil");
        setFullWidth(btnSil);
        btnSil.addActionListener(e -> hayvaniSil());
        temelPanel.add(btnSil);

        temelPanel.add(Box.createVerticalStrut(6));

        // Arama satırı
        JPanel satirAra = satirPaneli();
        satirAra.add(new JLabel("Aranacak kelime:"));
        txtArama = new JTextField(10);
        satirAra.add(txtArama);
        temelPanel.add(satirAra);

        JButton btnAra = butonOlustur("Hayvan Ara");
        setFullWidth(btnAra);
        btnAra.addActionListener(e -> hayvanAra());
        temelPanel.add(btnAra);

        temelPanel.add(Box.createVerticalStrut(6));

        // Listele butonu
        JButton btnListele = butonOlustur("Tüm Hayvanları Listele");
        setFullWidth(btnListele);
        btnListele.addActionListener(e -> hayvanListele());
        temelPanel.add(btnListele);

        solPanel.add(Box.createVerticalStrut(12));

        // Aşı ve bakım bölümü
        solPanel.add(baslikEtiketi("Aşı ve Bakım İşlemleri"));

        JPanel asiBakimPanel = new JPanel();
        asiBakimPanel.setLayout(new BoxLayout(asiBakimPanel, BoxLayout.Y_AXIS));
        asiBakimPanel.setOpaque(false);
        asiBakimPanel.setBorder(new EmptyBorder(8, 0, 8, 0));
        solPanel.add(asiBakimPanel);

        // Aşı yapılacak hayvan ID
        JPanel satirAsiId = satirPaneli();
        satirAsiId.add(new JLabel("Aşı yapılacak olan hayvanın ID'si:"));
        txtAsiId = new JTextField(10);
        satirAsiId.add(txtAsiId);
        asiBakimPanel.add(satirAsiId);

        // Aşı adı
        JPanel satirAsiAdi = satirPaneli();
        satirAsiAdi.add(new JLabel("Aşı Adı:"));
        txtAsiAdi = new JTextField(10);
        satirAsiAdi.add(txtAsiAdi);
        asiBakimPanel.add(satirAsiAdi);

        JButton btnAsi = butonOlustur("Aşı Yap");
        setFullWidth(btnAsi);
        btnAsi.addActionListener(e -> hayvanaAsiYap());
        asiBakimPanel.add(btnAsi);

        asiBakimPanel.add(Box.createVerticalStrut(6));

        // Bakım yapılacak hayvan ID
        JPanel satirBakimId = satirPaneli();
        satirBakimId.add(new JLabel("Bakım yapılacak olan hayvanın ID'si:"));
        txtBakimId = new JTextField(10);
        satirBakimId.add(txtBakimId);
        asiBakimPanel.add(satirBakimId);

        // Bakım tipi besle veya temizle
        JPanel satirBakimIslem = satirPaneli();
        satirBakimIslem.add(new JLabel("İşlem (besle/temizle):"));
        txtBakimIslem = new JTextField(10);
        satirBakimIslem.add(txtBakimIslem);
        asiBakimPanel.add(satirBakimIslem);

        JButton btnBakim = butonOlustur("Bakım Yap");
        setFullWidth(btnBakim);
        btnBakim.addActionListener(e -> bakimYap());
        asiBakimPanel.add(btnBakim);

        solPanel.add(Box.createVerticalStrut(12));

        // Aşı kartı ücret log bölümü
        solPanel.add(baslikEtiketi("Aşı Kartı • Ücret • Log"));

        JPanel kartUcretPanel = new JPanel();
        kartUcretPanel.setLayout(new BoxLayout(kartUcretPanel, BoxLayout.Y_AXIS));
        kartUcretPanel.setOpaque(false);
        kartUcretPanel.setBorder(new EmptyBorder(8, 0, 8, 0));
        solPanel.add(kartUcretPanel);

        // Ortak ID satırı
        JPanel satirInfo = satirPaneli();
        satirInfo.add(new JLabel("Hayvan ID'si:"));
        txtInfoId = new JTextField(10);
        satirInfo.add(txtInfoId);
        kartUcretPanel.add(satirInfo);

        JButton btnAsiKart = butonOlustur("Aşı Kayıtlarını Göster");
        setFullWidth(btnAsiKart);
        btnAsiKart.addActionListener(e -> asiBilgisiGoster());
        kartUcretPanel.add(btnAsiKart);

        JButton btnUcret = butonOlustur("Aşı Ücretini Hesapla");
        setFullWidth(btnUcret);
        btnUcret.addActionListener(e -> ucretHesapla());
        kartUcretPanel.add(btnUcret);

        JButton btnLog = butonOlustur("Sistem Loglarını Oku");
        setFullWidth(btnLog);
        btnLog.addActionListener(e -> loglariOku());
        kartUcretPanel.add(btnLog);

        // Sağ panel çıktı alanı
        JPanel sagPanel = new JPanel(new BorderLayout());
        sagPanel.setBackground(RENK_SARI);
        sagPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        anaPanel.add(sagPanel, BorderLayout.CENTER);

        JLabel lblCikti = new JLabel("Çıktı Alanı / Sistem Mesajları");
        lblCikti.setOpaque(true);
        lblCikti.setBackground(RENK_KEHRIBAR);
        lblCikti.setBorder(new EmptyBorder(5, 5, 5, 5));
        sagPanel.add(lblCikti, BorderLayout.NORTH);

        txtCikti = new JTextArea();
        txtCikti.setEditable(false);
        txtCikti.setLineWrap(true);
        txtCikti.setWrapStyleWord(true);
        txtCikti.setFont(new Font("Monospaced", Font.PLAIN, 20));

        JScrollPane scroll = new JScrollPane(txtCikti);
        scroll.setBorder(BorderFactory.createLineBorder(RENK_KAHVERENGI, 4));
        sagPanel.add(scroll, BorderLayout.CENTER);

        // Program açılır açılmaz listeyi göster
        hayvanListele();
    }

    // Bölüm başlıklarını aynı görünümde üretir
    private JLabel baslikEtiketi(String yazi) {
        JLabel lbl = new JLabel(yazi);
        lbl.setOpaque(true);
        lbl.setBackground(RENK_KEHRIBAR);
        lbl.setBorder(new EmptyBorder(5, 5, 5, 5));
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));
        return lbl;
    }

    // Bir satırda label ve textfield için düzen verir
    // GridLayout 1 satır 2 kolon ile hizayı sabitler
    private JPanel satirPaneli() {
        JPanel p = new JPanel(new GridLayout(1, 2, 8, 0));
        p.setOpaque(false);
        return p;
    }

    // Ortak buton tasarımı
    private JButton butonOlustur(String yazi) {
        JButton btn = new JButton(yazi);
        btn.setBackground(RENK_KAHVERENGI);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        return btn;
    }

    // BoxLayout içinde butonların paneli tam genişlik kaplamasını sağlar
    private void setFullWidth(JComponent comp) {
        comp.setMaximumSize(new Dimension(Integer.MAX_VALUE, comp.getPreferredSize().height));
    }

    // Servis tarafında yazdırılan System.out çıktısını yakalar ve sağdaki alana basar
    private void konsolCiktisiniGoster(Runnable islem) {
        PrintStream eskiOut = System.out;

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(bos);

        System.setOut(ps);

        try {
            islem.run();
        } catch (Exception e) {
            e.printStackTrace(ps);
        } finally {
            System.out.flush();
            System.setOut(eskiOut);
        }

        String cikti = bos.toString();
        if (cikti.trim().isEmpty()) {
            cikti = "(Herhangi bir çıktı yok, işlem tamamlandı.)";
        }
        txtCikti.setText(cikti);
    }

    private void hayvanEkle() {
        //Boş alan kontrolü
        if (txtTur.getText().trim().isEmpty() ||
                txtId.getText().trim().isEmpty() ||
                txtIsim.getText().trim().isEmpty() ||
                txtYas.getText().trim().isEmpty() ||
                txtAgirlik.getText().trim().isEmpty() ||
                txtCins.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Hiçbir alan boş bırakılamaz.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        //Sayısal dönüşüm kontrolü
        try {
            int tur = Integer.parseInt(txtTur.getText().trim());
            int id = Integer.parseInt(txtId.getText().trim());
            String isim = txtIsim.getText().trim();
            int yas = Integer.parseInt(txtYas.getText().trim());
            if (yas < 0 || yas > 30) {
                JOptionPane.showMessageDialog(
                        this,
                        "Yaş 0 ile 30 arasında olmalıdır.",
                        "Giriş Hatası",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            String agirlikStr = txtAgirlik.getText().trim().replace(",", ".");
            double agirlik = Double.parseDouble(agirlikStr);
            String cins = txtCins.getText().trim();
            konsolCiktisiniGoster(() ->
                    yonetici.hayvanEkle(tur, id, isim, yas, agirlik, cins)
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Tür, ID, Yaş ve Ağırlık alanları sayısal olmalıdır.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // Silme işlemi
    private void hayvaniSil() {
        //Boş alan kontrolü
        if (txtSilId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silinecek ID boş bırakılamaz.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        //Sayısal kontrol
        try {
            int id = Integer.parseInt(txtSilId.getText().trim());

            konsolCiktisiniGoster(() -> {
                try {
                    yonetici.hayvaniSil(id);
                } catch (KayitBulunamadi e) {
                    System.out.println("Uyarı: " + e.getMessage());
                }
            });
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silinecek ID sayısal olmalıdır.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // Arama işlemi
    private void hayvanAra() {
        String kelime = txtArama.getText().trim();

        if (kelime.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Aranacak kelime boş olamaz.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        konsolCiktisiniGoster(() -> yonetici.hayvanAra(kelime));
    }

    // Listeleme işlemi
    private void hayvanListele() {
        konsolCiktisiniGoster(yonetici::hayvanListele);
    }

    // Aşı ekleme işlemi
    private void hayvanaAsiYap() {
        try {
            int id = Integer.parseInt(txtAsiId.getText().trim());
            String asiAdi = txtAsiAdi.getText().trim();

            if (asiAdi.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Aşı adı boş olamaz.",
                        "Giriş Hatası",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            konsolCiktisiniGoster(() -> yonetici.hayvanaAsiYap(id, asiAdi));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Aşı ID sayısal olmalıdır.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Bakım işlemi
    private void bakimYap() {
        try {
            int id = Integer.parseInt(txtBakimId.getText().trim());
            String islem = txtBakimIslem.getText().trim();

            if (islem.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Bakım işlemi (besle/temizle) boş olamaz.",
                        "Giriş Hatası",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            konsolCiktisiniGoster(() -> yonetici.bakimYap(id, islem));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Bakım ID sayısal olmalıdır.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Aşı kartını yazdırma
    private void asiBilgisiGoster() {
        //Boş olduğunu kontrol
        if (txtInfoId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Hayvan ID boş bırakılamaz.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        //Sayısal kontrol
        try {
            int id = Integer.parseInt(txtInfoId.getText().trim());
            konsolCiktisiniGoster(() -> yonetici.asiBilgisiGoster(id));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Hayvan ID sayısal olmalıdır.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // Ücret hesaplama
    private void ucretHesapla() {
        //Boş kontrol
        if (txtInfoId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Hayvan ID boş bırakılamaz.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        //Sayısal kontrol
        try {
            int id = Integer.parseInt(txtInfoId.getText().trim());
            konsolCiktisiniGoster(() -> yonetici.ucretHesapla(id));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Hayvan ID sayısal olmalıdır.",
                    "Giriş Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // Log dosyasını okuma
    private void loglariOku() {
        konsolCiktisiniGoster(DosyaYardimcisi::readLogs);
    }

    // Programı başlatan main metodu
    public static void main(String[] args) {
        // Sistemin temasını kullanma
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // Swing arayüzünü EDT üzerinde başlatma
        SwingUtilities.invokeLater(() -> {
            BarinakSwingArayuz pencere = new BarinakSwingArayuz();
            pencere.setVisible(true);
        });
    }
}
