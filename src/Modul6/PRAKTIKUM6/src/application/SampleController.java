package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SampleController {
	@FXML private TableView<Mahasiswa> tableMahasiswa;
	@FXML private TableColumn<Mahasiswa, String> colNim;
	@FXML private TableColumn<Mahasiswa, String> colNama;
	
	public void initialize() {
		colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
		colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
		
		ObservableList<Mahasiswa> listMahasiswa = FXCollections.observableArrayList();
		listMahasiswa.add(new Mahasiswa(1, "Dillon", "2510817210009"));
		listMahasiswa.add(new Mahasiswa(2, "Dani", "2510817210014"));
		listMahasiswa.add(new Mahasiswa(3, "Adan", "2510817110003"));
		listMahasiswa.add(new Mahasiswa(4, "Rama", "2510817310028"));
		listMahasiswa.add(new Mahasiswa(5, "Riski", "2510817210032"));
		listMahasiswa.add(new Mahasiswa(6, "Abar", "2510817110019"));
		listMahasiswa.add(new Mahasiswa(7, "Rapli", "2510817210004"));
		listMahasiswa.add(new Mahasiswa(8, "Aupa", "2510817210025"));
		listMahasiswa.add(new Mahasiswa(9, "Riyad", "2510817310007"));
		listMahasiswa.add(new Mahasiswa(10, "Padil", "2510817310012"));
		
		tableMahasiswa.setItems(listMahasiswa);
	}
}
