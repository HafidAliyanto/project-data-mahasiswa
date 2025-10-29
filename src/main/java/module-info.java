module mahasiswa {
    requires javafx.controls;
    requires javafx.fxml;

    opens mahasiswa to javafx.fxml;
    exports mahasiswa;
}
