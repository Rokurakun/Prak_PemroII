package application.controller;

import java.sql.SQLException;
import java.time.LocalDate;

import application.dao.BukuDAO;
import application.dao.PelangganDAO;
import application.dao.PenjualanDAO;
import application.model.Buku;
import application.model.Pelanggan;
import application.model.Penjualan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML private TextField txtNama, txtEmail, txtTelepon;
    @FXML private TableView<Pelanggan> tablePelanggan;
    @FXML private TableColumn<Pelanggan, String> colPelangganNama, colPelangganEmail, colPelangganTelepon;

    @FXML private TextField txtJudul, txtPenulis, txtHarga, txtStok;
    @FXML private TableView<Buku> tableBuku;
    @FXML private TableColumn<Buku, String> colBukuJudul, colBukuPenulis;
    @FXML private TableColumn<Buku, Double> colBukuHarga;
    @FXML private TableColumn<Buku, Integer> colBukuStok;

    @FXML private ComboBox<Pelanggan> cbPelanggan;
    @FXML private ComboBox<Buku> cbBuku;
    @FXML private TextField txtJumlah;
    @FXML private DatePicker dpTanggal;
    @FXML private TableView<Penjualan> tablePenjualan;
    @FXML private TableColumn<Penjualan, String> colJualPelanggan, colJualBuku;
    @FXML private TableColumn<Penjualan, Integer> colJualJumlah;
    @FXML private TableColumn<Penjualan, Double> colJualTotal;
    @FXML private TableColumn<Penjualan, LocalDate> colJualTanggal;

    private final PelangganDAO pelangganDAO = new PelangganDAO();
    private final BukuDAO bukuDAO = new BukuDAO();
    private final PenjualanDAO penjualanDAO = new PenjualanDAO();

    private final ObservableList<Pelanggan> listPelanggan = FXCollections.observableArrayList();
    private final ObservableList<Buku> listBuku = FXCollections.observableArrayList();
    private final ObservableList<Penjualan> listPenjualan = FXCollections.observableArrayList();

    public void initialize() {
        colPelangganNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colPelangganEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPelangganTelepon.setCellValueFactory(new PropertyValueFactory<>("telepon"));

        colBukuJudul.setCellValueFactory(new PropertyValueFactory<>("judul"));
        colBukuPenulis.setCellValueFactory(new PropertyValueFactory<>("penulis"));
        colBukuHarga.setCellValueFactory(new PropertyValueFactory<>("harga"));
        colBukuStok.setCellValueFactory(new PropertyValueFactory<>("stok"));

        colJualPelanggan.setCellValueFactory(new PropertyValueFactory<>("namaPelanggan"));
        colJualBuku.setCellValueFactory(new PropertyValueFactory<>("judulBuku"));
        colJualJumlah.setCellValueFactory(new PropertyValueFactory<>("jumlah"));
        colJualTotal.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));
        colJualTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));

        tablePelanggan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, p) -> {
            if (p != null) {
                txtNama.setText(p.getNama());
                txtEmail.setText(p.getEmail());
                txtTelepon.setText(p.getTelepon());
            }
        });

        tableBuku.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, b) -> {
            if (b != null) {
                txtJudul.setText(b.getJudul());
                txtPenulis.setText(b.getPenulis());
                txtHarga.setText(String.valueOf(b.getHarga()));
                txtStok.setText(String.valueOf(b.getStok()));
            }
        });

        tablePenjualan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, pj) -> {
            if (pj != null) {
                for (Pelanggan p : listPelanggan) {
                    if (p.getPelangganId() == pj.getPelangganId()) {
                        cbPelanggan.setValue(p);
                        break;
                    }
                }
                for (Buku b : listBuku) {
                    if (b.getBukuId() == pj.getBukuId()) {
                        cbBuku.setValue(b);
                        break;
                    }
                }
                txtJumlah.setText(String.valueOf(pj.getJumlah()));
                dpTanggal.setValue(pj.getTanggal());
            }
        });

        loadPelanggan();
        loadBuku();
        loadPenjualan();
    }

    //PELANGGAN

    private void loadPelanggan() {
        try {
            listPelanggan.setAll(pelangganDAO.getAll());
            tablePelanggan.setItems(listPelanggan);
            cbPelanggan.setItems(listPelanggan);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal memuat data pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void handleAddPelanggan() {
        if (txtNama.getText().isBlank() || txtEmail.getText().isBlank() || txtTelepon.getText().isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Semua field Pelanggan wajib diisi.");
            return;
        }
        try {
            Pelanggan p = new Pelanggan(0, txtNama.getText().trim(), txtEmail.getText().trim(), txtTelepon.getText().trim());
            pelangganDAO.insert(p);
            handleClearPelanggan();
            loadPelanggan();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal menambah pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditPelanggan() {
        Pelanggan selected = tablePelanggan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data pelanggan di tabel terlebih dahulu.");
            return;
        }
        if (txtNama.getText().isBlank() || txtEmail.getText().isBlank() || txtTelepon.getText().isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Semua field Pelanggan wajib diisi.");
            return;
        }
        try {
            selected.setNama(txtNama.getText().trim());
            selected.setEmail(txtEmail.getText().trim());
            selected.setTelepon(txtTelepon.getText().trim());
            pelangganDAO.update(selected);
            handleClearPelanggan();
            loadPelanggan();
            loadPenjualan();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal mengubah pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeletePelanggan() {
        Pelanggan selected = tablePelanggan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data pelanggan yang ingin dihapus.");
            return;
        }
        if (!confirmDelete("Yakin ingin menghapus pelanggan ini? Data penjualan terkait juga akan terhapus.")) {
            return;
        }
        try {
            pelangganDAO.delete(selected.getPelangganId());
            handleClearPelanggan();
            loadPelanggan();
            loadPenjualan();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal menghapus pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void handleClearPelanggan() {
        txtNama.clear();
        txtEmail.clear();
        txtTelepon.clear();
        tablePelanggan.getSelectionModel().clearSelection();
    }

    //BUKU

    private void loadBuku() {
        try {
            listBuku.setAll(bukuDAO.getAll());
            tableBuku.setItems(listBuku);
            cbBuku.setItems(listBuku);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal memuat data buku: " + e.getMessage());
        }
    }

    @FXML
    private void handleAddBuku() {
        if (txtJudul.getText().isBlank() || txtPenulis.getText().isBlank()
                || txtHarga.getText().isBlank() || txtStok.getText().isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Semua field Buku wajib diisi.");
            return;
        }
        try {
            double harga = Double.parseDouble(txtHarga.getText().trim());
            int stok = Integer.parseInt(txtStok.getText().trim());
            if (harga < 0 || stok < 0) {
                showAlert(Alert.AlertType.WARNING, "Validasi", "Harga dan Stok tidak boleh negatif.");
                return;
            }
            Buku b = new Buku(0, txtJudul.getText().trim(), txtPenulis.getText().trim(), harga, stok);
            bukuDAO.insert(b);
            handleClearBuku();
            loadBuku();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Harga dan Stok harus berupa angka.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal menambah buku: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditBuku() {
        Buku selected = tableBuku.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data buku di tabel terlebih dahulu.");
            return;
        }
        if (txtJudul.getText().isBlank() || txtPenulis.getText().isBlank()
                || txtHarga.getText().isBlank() || txtStok.getText().isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Semua field Buku wajib diisi.");
            return;
        }
        try {
            double harga = Double.parseDouble(txtHarga.getText().trim());
            int stok = Integer.parseInt(txtStok.getText().trim());
            if (harga < 0 || stok < 0) {
                showAlert(Alert.AlertType.WARNING, "Validasi", "Harga dan Stok tidak boleh negatif.");
                return;
            }
            selected.setJudul(txtJudul.getText().trim());
            selected.setPenulis(txtPenulis.getText().trim());
            selected.setHarga(harga);
            selected.setStok(stok);
            bukuDAO.update(selected);
            handleClearBuku();
            loadBuku();
            loadPenjualan();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Harga dan Stok harus berupa angka.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal mengubah buku: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeleteBuku() {
        Buku selected = tableBuku.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data buku yang ingin dihapus.");
            return;
        }
        if (!confirmDelete("Yakin ingin menghapus buku ini? Data penjualan terkait juga akan terhapus.")) {
            return;
        }
        try {
            bukuDAO.delete(selected.getBukuId());
            handleClearBuku();
            loadBuku();
            loadPenjualan();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal menghapus buku: " + e.getMessage());
        }
    }

    @FXML
    private void handleClearBuku() {
        txtJudul.clear();
        txtPenulis.clear();
        txtHarga.clear();
        txtStok.clear();
        tableBuku.getSelectionModel().clearSelection();
    }

    //PENJUALAN

    private void loadPenjualan() {
        try {
            listPenjualan.setAll(penjualanDAO.getAll());
            tablePenjualan.setItems(listPenjualan);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal memuat data penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void handleAddPenjualan() {
        Pelanggan pl = cbPelanggan.getValue();
        Buku b = cbBuku.getValue();
        LocalDate tgl = dpTanggal.getValue();

        if (pl == null || b == null || txtJumlah.getText().isBlank() || tgl == null) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Lengkapi semua field Penjualan.");
            return;
        }
        try {
            int jumlah = Integer.parseInt(txtJumlah.getText().trim());
            if (jumlah <= 0) {
                showAlert(Alert.AlertType.WARNING, "Validasi", "Jumlah pembelian harus lebih dari 0.");
                return;
            }
            double totalHarga = b.getHarga() * jumlah;
            Penjualan pj = new Penjualan(0, jumlah, totalHarga, tgl, pl, b);
            penjualanDAO.insert(pj);
            handleClearPenjualan();
            loadPenjualan();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Jumlah harus berupa angka bulat.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal menambah penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditPenjualan() {
        Penjualan selected = tablePenjualan.getSelectionModel().getSelectedItem();
        Pelanggan pl = cbPelanggan.getValue();
        Buku b = cbBuku.getValue();
        LocalDate tgl = dpTanggal.getValue();

        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data penjualan di tabel terlebih dahulu.");
            return;
        }
        if (pl == null || b == null || txtJumlah.getText().isBlank() || tgl == null) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Lengkapi semua field Penjualan.");
            return;
        }
        try {
            int jumlah = Integer.parseInt(txtJumlah.getText().trim());
            if (jumlah <= 0) {
                showAlert(Alert.AlertType.WARNING, "Validasi", "Jumlah pembelian harus lebih dari 0.");
                return;
            }
            double totalHarga = b.getHarga() * jumlah;
            selected.setPelanggan(pl);
            selected.setBuku(b);
            selected.setJumlah(jumlah);
            selected.setTotalHarga(totalHarga);
            selected.setTanggal(tgl);
            penjualanDAO.update(selected);
            handleClearPenjualan();
            loadPenjualan();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Jumlah harus berupa angka bulat.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal mengubah penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeletePenjualan() {
        Penjualan selected = tablePenjualan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data penjualan yang ingin dihapus.");
            return;
        }
        if (!confirmDelete("Yakin ingin menghapus transaksi penjualan ini?")) {
            return;
        }
        try {
            penjualanDAO.delete(selected.getPenjualanId());
            handleClearPenjualan();
            loadPenjualan();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal menghapus penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void handleClearPenjualan() {
        cbPelanggan.setValue(null);
        cbBuku.setValue(null);
        txtJumlah.clear();
        dpTanggal.setValue(null);
        tablePenjualan.getSelectionModel().clearSelection();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private boolean confirmDelete(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Konfirmasi Hapus");
        alert.setHeaderText(null);
        alert.setContentText(message);
        return alert.showAndWait()
                .filter(btn -> btn == ButtonType.OK)
                .isPresent();
    }
}