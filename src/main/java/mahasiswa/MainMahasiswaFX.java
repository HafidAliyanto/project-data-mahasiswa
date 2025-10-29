package mahasiswa;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.Date;

public class MainMahasiswaFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Input Data Mahasiswa");

        // === Komponen Input ===
        Label lblNama = new Label("Nama:");
        TextField txtNama = new TextField();

        Label lblNim = new Label("NIM:");
        TextField txtNim = new TextField();

        Label lblJurusan = new Label("Jurusan:");
        TextField txtJurusan = new TextField();

        Label lblUmur = new Label("Umur:");
        TextField txtUmur = new TextField();

        Button btnSimpan = new Button("Simpan");
        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);

        // === Layout ===
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);

        grid.add(lblNama, 0, 0);
        grid.add(txtNama, 1, 0);
        grid.add(lblNim, 0, 1);
        grid.add(txtNim, 1, 1);
        grid.add(lblJurusan, 0, 2);
        grid.add(txtJurusan, 1, 2);
        grid.add(lblUmur, 0, 3);
        grid.add(txtUmur, 1, 3);
        grid.add(btnSimpan, 1, 4);
        grid.add(outputArea, 0, 5, 2, 1);

        // === Aksi Tombol Simpan ===
        btnSimpan.setOnAction(e -> {
            try {
                String nama = txtNama.getText();
                String nim = txtNim.getText();
                String jurusan = txtJurusan.getText();
                int umur = Integer.parseInt(txtUmur.getText());

                String[] skills = { "JavaFX", "OOP" };
                Date tgl = new Date();

                Mahasiswa mhs = new Mahasiswa(nama, nim, jurusan, umur, tgl, skills);

                // Validasi tambahan: pastikan semua field terisi
                if (mhs.getNama() == null || mhs.getNim() == null || mhs.getJurusan() == null || mhs.getUmur() == 0) {
                    showAlert("Input tidak valid. Periksa kembali data Anda!");
                } else {
                    outputArea.setText(
                            "=== Data Mahasiswa ===\n" +
                                    "Nama: " + mhs.getNama() + "\n" +
                                    "NIM: " + mhs.getNim() + "\n" +
                                    "Jurusan: " + mhs.getJurusan() + "\n" +
                                    "Umur: " + mhs.getUmur());
                }

            } catch (NumberFormatException ex) {
                showAlert("Umur harus berupa angka!");
            } catch (Exception ex) {
                showAlert("Terjadi kesalahan: " + ex.getMessage());
            }
        });

        Scene scene = new Scene(grid, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showAlert(String pesan) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Validasi Gagal");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
