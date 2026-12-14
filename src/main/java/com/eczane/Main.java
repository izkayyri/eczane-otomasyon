package com.eczane;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.util.Optional;

public class Main extends Application {

    private Stage window;
    private BorderPane anaIskelet;
    private ObservableList<Ilac> ilacListesiVerileri;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        window = primaryStage;
        window.setTitle("Eczane Stok Otomasyonu");

        ilacListesiVerileri = FXCollections.observableArrayList(
                new Ilac("8699546010011", "Parol 500 mg 30 Tablet", "Ağrı Kesici", 120, 45.50),
                new Ilac("8699522090123", "Augmentin BID 1000 mg", "Antibiyotik", 3, 185.00),
                new Ilac("8699546090245", "Majezik 100 mg 15 Tablet", "Ağrı Kesici", 65, 78.25),
                new Ilac("8699514010055", "Nurofen Cold & Flu", "Soğuk Algınlığı", 40, 92.00),
                new Ilac("8699578020089", "Bepanthol Cilt Bakım Kremi", "Dermokozmetik", 30, 210.00));

        window.setScene(olusturGirisEkrani());
        window.show();
    }

    private Scene olusturGirisEkrani() {
        VBox kart = new VBox(18);
        kart.setAlignment(Pos.CENTER);
        kart.setPadding(new Insets(40, 35, 40, 35));
        kart.setMaxWidth(380);
        kart.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 16;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.25), 25, 0, 0, 10);");

        Label lblIkon = new Label("✚");
        lblIkon.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        lblIkon.setTextFill(Color.WHITE);
        lblIkon.setAlignment(Pos.CENTER);
        lblIkon.setPrefSize(64, 64);
        lblIkon.setStyle("-fx-background-color: #2abc82; -fx-background-radius: 32;");

        Label baslik = new Label("ECZANE STOK");
        baslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        baslik.setTextFill(Color.web("#1e293b"));

        Label altBaslik = new Label("Yönetim Paneline Giriş Yapın");
        altBaslik.setFont(Font.font("Segoe UI", 13));
        altBaslik.setTextFill(Color.web("#64748b"));
        altBaslik.setPadding(new Insets(-10, 0, 5, 0));

        TextField txtKullanici = new TextField();
        txtKullanici.setPromptText("Kullanıcı Adı (admin)");
        txtKullanici.setPrefHeight(42);
        txtKullanici.setStyle(inputStili());

        PasswordField txtSifre = new PasswordField();
        txtSifre.setPromptText("Şifre (1234)");
        txtSifre.setPrefHeight(42);
        txtSifre.setStyle(inputStili());

        Button btnGiris = new Button("Giriş Yap");
        btnGiris.setMaxWidth(Double.MAX_VALUE);
        btnGiris.setPrefHeight(44);
        String btnNormal = "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand;";
        String btnHover = "-fx-background-color: #1d4ed8; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand;";
        btnGiris.setStyle(btnNormal);
        btnGiris.setOnMouseEntered(e -> btnGiris.setStyle(btnHover));
        btnGiris.setOnMouseExited(e -> btnGiris.setStyle(btnNormal));

        Label lblHata = new Label();
        lblHata.setTextFill(Color.web("#ef4444"));
        lblHata.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));

        btnGiris.setOnAction(e -> {
            if (txtKullanici.getText().equals("admin") && txtSifre.getText().equals("1234")) {
                window.setScene(olusturAnaPanel());
            } else {
                lblHata.setText("Hatalı kullanıcı adı veya şifre!");
            }
        });

        txtSifre.setOnAction(e -> btnGiris.fire());

        kart.getChildren().addAll(lblIkon, baslik, altBaslik, txtKullanici, txtSifre, btnGiris, lblHata);

        StackPane arkaPlan = new StackPane(kart);
        arkaPlan.setStyle("-fx-background-color: linear-gradient(to bottom right, #1e293b, #334155);");
        return new Scene(arkaPlan, 950, 620);
    }

    private String inputStili() {
        return "-fx-background-color: #f8fafc;" +
                "-fx-border-color: #cbd5e1;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 0 12 0 12;" +
                "-fx-font-size: 13px;";
    }

    private Scene olusturAnaPanel() {
        anaIskelet = new BorderPane();

        VBox solMenu = new VBox(10);
        solMenu.setPadding(new Insets(20));
        solMenu.setPrefWidth(220);
        solMenu.setStyle("-fx-background-color: #2c3e50;");

        Label logo = new Label("ECZANE STOK");
        logo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        logo.setTextFill(Color.WHITE);
        logo.setPadding(new Insets(0, 0, 20, 0));

        Button btnDashboard = menuButonuOlustur("▤  Dashboard");
        Button btnIlacListesi = menuButonuOlustur("☰  İlaç Listesi & Düzenle");
        Button btnIlacEkle = menuButonuOlustur("＋  Yeni İlaç Ekle");

        // Kırmızı Çıkış Butonu
        Button btnCikis = new Button("⏻  Çıkış Yap");
        btnCikis.setPrefWidth(180);
        btnCikis.setPrefHeight(40);
        btnCikis.setAlignment(Pos.CENTER_LEFT);
        String cikisNormal = "-fx-background-color: rgba(231, 76, 60, 0.15); -fx-text-fill: #ff7675; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;";
        String cikisHover = "-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;";
        btnCikis.setStyle(cikisNormal);
        btnCikis.setOnMouseEntered(e -> btnCikis.setStyle(cikisHover));
        btnCikis.setOnMouseExited(e -> btnCikis.setStyle(cikisNormal));

        btnDashboard.setOnAction(e -> anaIskelet.setCenter(olusturDashboardEkrani()));
        btnIlacListesi.setOnAction(e -> anaIskelet.setCenter(ilacTablosuOlustur()));
        btnIlacEkle.setOnAction(e -> anaIskelet.setCenter(olusturIlacEkleEkrani()));

        // Çıkış Onay Diyaloğu
        btnCikis.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Oturumu Kapat");
            alert.setHeaderText("Çıkış yapmak istediğinize emin misiniz?");
            alert.setContentText("Giriş ekranına yönlendirileceksiniz.");

            ButtonType btnEvet = new ButtonType("Evet, Çıkış Yap");
            ButtonType btnHayir = new ButtonType("İptal", ButtonBar.ButtonData.CANCEL_CLOSE);
            alert.getButtonTypes().setAll(btnEvet, btnHayir);

            Optional<ButtonType> sonuc = alert.showAndWait();
            if (sonuc.isPresent() && sonuc.get() == btnEvet) {
                window.setScene(olusturGirisEkrani());
            }
        });

        Region bosluk = new Region();
        VBox.setVgrow(bosluk, Priority.ALWAYS);

        solMenu.getChildren().addAll(logo, btnDashboard, btnIlacListesi, btnIlacEkle, bosluk, btnCikis);

        anaIskelet.setLeft(solMenu);
        anaIskelet.setCenter(olusturDashboardEkrani());

        return new Scene(anaIskelet, 1050, 700);
    }

    private Button menuButonuOlustur(String metin) {
        Button btn = new Button(metin);
        btn.setPrefWidth(180);
        btn.setPrefHeight(40);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #ecf0f1; -fx-font-size: 14px; -fx-background-radius: 6; -fx-cursor: hand;");
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 6;"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #ecf0f1; -fx-font-size: 14px; -fx-background-radius: 6;"));
        return btn;
    }

    private VBox olusturDashboardEkrani() {
        VBox icerik = new VBox(20);
        icerik.setPadding(new Insets(30));
        icerik.setStyle("-fx-background-color: #f4f6f9;");

        Label baslik = new Label("Dashboard - Genel Bakış");
        baslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        baslik.setTextFill(Color.web("#2c3e50"));

        int toplamCesit = ilacListesiVerileri.size();
        int toplamStokAdedi = ilacListesiVerileri.stream().mapToInt(i -> i.stokProperty().get()).sum();
        double toplamStokDegeri = ilacListesiVerileri.stream()
                .mapToDouble(i -> i.stokProperty().get() * i.fiyatProperty().get()).sum();
        long kritikStokSayisi = ilacListesiVerileri.stream().filter(i -> i.stokProperty().get() < 20).count();

        HBox kartlar = new HBox(20);
        kartlar.getChildren().addAll(
                istatistikKarti("Toplam İlaç Çeşidi", toplamCesit + " Çeşit", "#3498db"),
                istatistikKarti("Toplam Stok Adedi", toplamStokAdedi + " Kutu", "#2abc82"),
                istatistikKarti("Toplam Stok Değeri", String.format("₺%,.2f", toplamStokDegeri), "#9b59b6"),
                istatistikKarti("Kritik Stok Uyarısı", kritikStokSayisi + " İlaç", "#e74c3c"));

        VBox hareketKutusu = new VBox(15);
        hareketKutusu.setPadding(new Insets(20));
        hareketKutusu.setStyle(
                "-fx-background-color: white; -fx-background-radius: 8; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.06), 8, 0, 0, 3);");

        Label altBaslik = new Label("Son Stok Hareketleri");
        altBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 17));
        altBaslik.setTextFill(Color.web("#2c3e50"));

        VBox hareketListesi = new VBox(8);
        hareketListesi.getChildren().addAll(
                hareketSatiri("10:42", "Stok Girişi", "Parol 500 mg 30 Tablet", "+50 Kutu", "#2abc82"),
                hareketSatiri("09:15", "Stok Çıkışı", "Augmentin BID 1000 mg", "-2 Kutu", "#e74c3c"),
                hareketSatiri("08:30", "Kritik Stok Uyarısı", "Majezik 100 mg 15 Tablet", "Kalan: 3 Kutu", "#f39c12"));

        hareketKutusu.getChildren().addAll(altBaslik, new Separator(), hareketListesi);
        icerik.getChildren().addAll(baslik, kartlar, hareketKutusu);
        return icerik;
    }

    private HBox hareketSatiri(String zaman, String tip, String ilac, String miktar, String renkKodu) {
        HBox satir = new HBox(15);
        satir.setAlignment(Pos.CENTER_LEFT);
        satir.setPadding(new Insets(8, 12, 8, 12));
        satir.setStyle(
                "-fx-background-color: #f8fafc; -fx-background-radius: 5; -fx-border-color: #e2e8f0; -fx-border-width: 0 0 1 0;");

        Label lblZaman = new Label(zaman);
        lblZaman.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblZaman.setTextFill(Color.GRAY);
        lblZaman.setPrefWidth(50);

        Label lblTip = new Label(tip);
        lblTip.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblTip.setTextFill(Color.web(renkKodu));
        lblTip.setPrefWidth(120);

        Label lblIlac = new Label(ilac);
        lblIlac.setFont(Font.font("Segoe UI", FontWeight.MEDIUM, 13));
        lblIlac.setPrefWidth(220);

        Label lblMiktar = new Label(miktar);
        lblMiktar.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblMiktar.setTextFill(Color.web(renkKodu));

        satir.getChildren().addAll(lblZaman, lblTip, lblIlac, lblMiktar);
        return satir;
    }

    private VBox istatistikKarti(String baslik, String deger, String renk) {
        VBox kart = new VBox(10);
        kart.setPadding(new Insets(20));
        kart.setPrefWidth(210);
        kart.setStyle("-fx-background-color: " + renk
                + "; -fx-background-radius: 8; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 2);");

        Label lblBaslik = new Label(baslik);
        lblBaslik.setTextFill(Color.WHITE);
        lblBaslik.setFont(Font.font("Segoe UI", 13));

        Label lblDeger = new Label(deger);
        lblDeger.setTextFill(Color.WHITE);
        lblDeger.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        kart.getChildren().addAll(lblBaslik, lblDeger);
        return kart;
    }

    private VBox ilacTablosuOlustur() {
        VBox kutu = new VBox(15);
        kutu.setPadding(new Insets(30));
        kutu.setStyle("-fx-background-color: #f4f6f9;");

        Label baslik = new Label("İlaç Stok Listesi ve Düzenleme");
        baslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        baslik.setTextFill(Color.web("#2c3e50"));

        TextField aramaCubugu = new TextField();
        aramaCubugu.setPromptText("İlaç adı, barkod veya kategori ile ara...");
        aramaCubugu.setPrefHeight(38);
        aramaCubugu.setStyle("-fx-font-size: 14px; -fx-background-radius: 6;");

        FilteredList<Ilac> filtrelenmisVeri = new FilteredList<>(ilacListesiVerileri, p -> true);

        aramaCubugu.textProperty().addListener((observable, oldValue, newValue) -> {
            filtrelenmisVeri.setPredicate(ilac -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String aranan = newValue.toLowerCase();

                return ilac.adProperty().get().toLowerCase().contains(aranan) ||
                        ilac.barkodProperty().get().contains(aranan) ||
                        ilac.kategoriProperty().get().toLowerCase().contains(aranan);
            });
        });

        TableView<Ilac> tablo = new TableView<>();
        tablo.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        TableColumn<Ilac, String> colBarkod = new TableColumn<>("Barkod");
        colBarkod.setCellValueFactory(data -> data.getValue().barkodProperty());

        TableColumn<Ilac, String> colAd = new TableColumn<>("İlaç Adı");
        colAd.setCellValueFactory(data -> data.getValue().adProperty());

        TableColumn<Ilac, String> colKategori = new TableColumn<>("Kategori");
        colKategori.setCellValueFactory(data -> data.getValue().kategoriProperty());

        TableColumn<Ilac, Number> colStok = new TableColumn<>("Stok Adedi");
        colStok.setCellValueFactory(data -> data.getValue().stokProperty());

        tablo.setRowFactory(t -> new TableRow<Ilac>() {
            @Override
            protected void updateItem(Ilac item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else if (item.stokProperty().get() < 20) {
                    setStyle("-fx-background-color: #ffeef0;");
                } else {
                    setStyle("");
                }
            }
        });

        TableColumn<Ilac, String> colDurum = new TableColumn<>("Durum");
        colDurum.setPrefWidth(100);
        colDurum.setCellFactory(column -> new TableCell<Ilac, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (isEmpty() || getTableView().getItems().get(getIndex()) == null) {
                    setText("");
                    setStyle("");
                } else {
                    Ilac ilac = getTableView().getItems().get(getIndex());
                    if (ilac.stokProperty().get() < 20) {
                        setText("● Kritik");
                        setTextFill(Color.web("#e74c3c"));
                        setStyle("-fx-font-weight: bold;");
                    } else {
                        setText("✔ Normal");
                        setTextFill(Color.web("#27ae60"));
                    }
                }
            }
        });

        TableColumn<Ilac, Number> colFiyat = new TableColumn<>("Fiyat (₺)");
        colFiyat.setCellValueFactory(data -> data.getValue().fiyatProperty());

        tablo.getColumns().addAll(colBarkod, colAd, colKategori, colStok, colDurum, colFiyat);
        tablo.setItems(filtrelenmisVeri);
        VBox.setVgrow(tablo, Priority.ALWAYS);

        VBox duzenlePaneli = new VBox(10);
        duzenlePaneli.setPadding(new Insets(15));
        duzenlePaneli.setStyle(
                "-fx-background-color: white; -fx-background-radius: 8; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 2);");

        Label lblDuzenleBaslik = new Label("Seçili İlacı Düzenle veya Sil (Tablodan bir satıra tıklayın)");
        lblDuzenleBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        lblDuzenleBaslik.setTextFill(Color.web("#34495e"));

        HBox alanlar = new HBox(10);
        TextField txtDuzenleBarkod = new TextField();
        txtDuzenleBarkod.setPromptText("Barkod");
        txtDuzenleBarkod.setPrefWidth(140);

        TextField txtDuzenleAd = new TextField();
        txtDuzenleAd.setPromptText("İlaç Adı");
        txtDuzenleAd.setPrefWidth(200);

        ComboBox<String> cmbDuzenleKategori = new ComboBox<>();
        cmbDuzenleKategori.getItems().addAll("Ağrı Kesici", "Antibiyotik", "Soğuk Algınlığı", "Dermokozmetik",
                "Vitamin & Takviye", "Diğer");
        cmbDuzenleKategori.setPromptText("Kategori");
        cmbDuzenleKategori.setPrefWidth(140);

        TextField txtDuzenleStok = new TextField();
        txtDuzenleStok.setPromptText("Stok");
        txtDuzenleStok.setPrefWidth(80);

        TextField txtDuzenleFiyat = new TextField();
        txtDuzenleFiyat.setPromptText("Fiyat");
        txtDuzenleFiyat.setPrefWidth(90);

        Button btnGuncelle = new Button("Güncelle");
        btnGuncelle.setStyle(
                "-fx-background-color: #2980b9; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");

        Button btnSil = new Button("Sil");
        btnSil.setStyle(
                "-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");

        alanlar.getChildren().addAll(txtDuzenleBarkod, txtDuzenleAd, cmbDuzenleKategori, txtDuzenleStok,
                txtDuzenleFiyat, btnGuncelle, btnSil);

        Label lblIslemMesaj = new Label();
        lblIslemMesaj.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));

        tablo.getSelectionModel().selectedItemProperty().addListener((obs, eskiSecim, yeniSecim) -> {
            if (yeniSecim != null) {
                txtDuzenleBarkod.setText(yeniSecim.barkodProperty().get());
                txtDuzenleAd.setText(yeniSecim.adProperty().get());
                cmbDuzenleKategori.setValue(yeniSecim.kategoriProperty().get());
                txtDuzenleStok.setText(String.valueOf(yeniSecim.stokProperty().get()));
                txtDuzenleFiyat.setText(String.valueOf(yeniSecim.fiyatProperty().get()));
                lblIslemMesaj.setText("");
            }
        });

        btnGuncelle.setOnAction(e -> {
            Ilac secili = tablo.getSelectionModel().getSelectedItem();
            if (secili == null) {
                lblIslemMesaj.setTextFill(Color.RED);
                lblIslemMesaj.setText("Lütfen önce tablodan güncellenecek ilacı seçin!");
                return;
            }
            try {
                int yeniStok = Integer.parseInt(txtDuzenleStok.getText().trim());
                double yeniFiyat = Double.parseDouble(txtDuzenleFiyat.getText().trim().replace(",", "."));

                secili.barkodProperty().set(txtDuzenleBarkod.getText().trim());
                secili.adProperty().set(txtDuzenleAd.getText().trim());
                secili.kategoriProperty().set(cmbDuzenleKategori.getValue());
                secili.stokProperty().set(yeniStok);
                secili.fiyatProperty().set(yeniFiyat);

                tablo.refresh();
                lblIslemMesaj.setTextFill(Color.web("#27ae60"));
                lblIslemMesaj.setText("✓ İlaç bilgileri güncellendi!");
            } catch (NumberFormatException ex) {
                lblIslemMesaj.setTextFill(Color.RED);
                lblIslemMesaj.setText("Stok ve fiyat sayısal olmalıdır!");
            }
        });

        btnSil.setOnAction(e -> {
            Ilac secili = tablo.getSelectionModel().getSelectedItem();
            if (secili == null) {
                lblIslemMesaj.setTextFill(Color.RED);
                lblIslemMesaj.setText("Lütfen önce tablodan silinecek ilacı seçin!");
                return;
            }
            ilacListesiVerileri.remove(secili);
            txtDuzenleBarkod.clear();
            txtDuzenleAd.clear();
            cmbDuzenleKategori.setValue(null);
            txtDuzenleStok.clear();
            txtDuzenleFiyat.clear();
            lblIslemMesaj.setTextFill(Color.web("#e74c3c"));
            lblIslemMesaj.setText("✓ İlaç listeden silindi!");
        });

        duzenlePaneli.getChildren().addAll(lblDuzenleBaslik, alanlar, lblIslemMesaj);
        kutu.getChildren().addAll(baslik, aramaCubugu, tablo, duzenlePaneli);
        return kutu;
    }

    private VBox olusturIlacEkleEkrani() {
        VBox kutu = new VBox(20);
        kutu.setPadding(new Insets(30));
        kutu.setStyle("-fx-background-color: #f4f6f9;");

        Label baslik = new Label("Yeni İlaç Ekle");
        baslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        baslik.setTextFill(Color.web("#2c3e50"));

        VBox formKarti = new VBox(16);
        formKarti.setPadding(new Insets(30));
        formKarti.setMaxWidth(480);
        formKarti.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 15, 0, 0, 5);");

        Label formBaslik = new Label("İlaç Bilgilerini Girin");
        formBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        formBaslik.setTextFill(Color.web("#334155"));

        TextField txtBarkod = new TextField();
        txtBarkod.setPromptText("Barkod Numarası (Örn: 8699546010099)");
        txtBarkod.setPrefHeight(42);
        txtBarkod.setStyle(inputStili());

        TextField txtAd = new TextField();
        txtAd.setPromptText("İlaç Adı (Örn: Apranax Fort 550 mg)");
        txtAd.setPrefHeight(42);
        txtAd.setStyle(inputStili());

        ComboBox<String> cmbKategori = new ComboBox<>();
        cmbKategori.getItems().addAll("Ağrı Kesici", "Antibiyotik", "Soğuk Algınlığı", "Dermokozmetik",
                "Vitamin & Takviye", "Diğer");
        cmbKategori.setPromptText("Kategori Seçin");
        cmbKategori.setPrefHeight(42);
        cmbKategori.setMaxWidth(Double.MAX_VALUE);
        cmbKategori.setStyle(inputStili());

        HBox sayiAlanlari = new HBox(12);
        TextField txtStok = new TextField();
        txtStok.setPromptText("Stok Adedi (Örn: 50)");
        txtStok.setPrefHeight(42);
        txtStok.setStyle(inputStili());
        HBox.setHgrow(txtStok, Priority.ALWAYS);

        TextField txtFiyat = new TextField();
        txtFiyat.setPromptText("Birim Fiyat ₺ (Örn: 85.50)");
        txtFiyat.setPrefHeight(42);
        txtFiyat.setStyle(inputStili());
        HBox.setHgrow(txtFiyat, Priority.ALWAYS);

        sayiAlanlari.getChildren().addAll(txtStok, txtFiyat);

        Button btnKaydet = new Button("＋  İlacı Stoğa Ekle");
        btnKaydet.setPrefHeight(44);
        btnKaydet.setMaxWidth(Double.MAX_VALUE);
        String kayitNormal = "-fx-background-color: #2abc82; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand;";
        String kayitHover = "-fx-background-color: #219d6b; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand;";
        btnKaydet.setStyle(kayitNormal);
        btnKaydet.setOnMouseEntered(e -> btnKaydet.setStyle(kayitHover));
        btnKaydet.setOnMouseExited(e -> btnKaydet.setStyle(kayitNormal));

        Label lblDurum = new Label();
        lblDurum.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        btnKaydet.setOnAction(e -> {
            if (txtBarkod.getText().isEmpty() || txtAd.getText().isEmpty() || cmbKategori.getValue() == null
                    || txtStok.getText().isEmpty() || txtFiyat.getText().isEmpty()) {
                lblDurum.setTextFill(Color.web("#ef4444"));
                lblDurum.setText("Lütfen tüm alanları eksiksiz doldurun!");
                return;
            }

            try {
                int stok = Integer.parseInt(txtStok.getText().trim());
                double fiyat = Double.parseDouble(txtFiyat.getText().trim().replace(",", "."));

                Ilac yeniIlac = new Ilac(
                        txtBarkod.getText().trim(),
                        txtAd.getText().trim(),
                        cmbKategori.getValue(),
                        stok,
                        fiyat);

                ilacListesiVerileri.add(yeniIlac);

                lblDurum.setTextFill(Color.web("#2abc82"));
                lblDurum.setText("✓ " + txtAd.getText() + " başarıyla listeye eklendi!");

                txtBarkod.clear();
                txtAd.clear();
                cmbKategori.setValue(null);
                txtStok.clear();
                txtFiyat.clear();

            } catch (NumberFormatException ex) {
                lblDurum.setTextFill(Color.web("#ef4444"));
                lblDurum.setText("Stok adedi tam sayı, fiyat ise sayısal değer olmalıdır!");
            }
        });

        formKarti.getChildren().addAll(formBaslik, new Separator(), txtBarkod, txtAd, cmbKategori, sayiAlanlari,
                btnKaydet, lblDurum);
        kutu.getChildren().addAll(baslik, formKarti);
        return kutu;
    }
}
