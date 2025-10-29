package mahasiswa;

import java.util.Date;

public class Mahasiswa {
    // Semua atribut harus private
    private String nama;
    private String nim;
    private String jurusan;
    private int umur;
    private Date tglLahir;
    private String[] skills;

    // Constructor lengkap
    public Mahasiswa(String nama, String nim, String jurusan, int umur, Date tglLahir, String[] skills) {
        setNama(nama);
        setNim(nim);
        setJurusan(jurusan);
        setUmur(umur);
        setTglLahir(tglLahir);
        setSkills(skills);
    }

    // Method tampilkan info
    public void tampilkanInfo() {
        System.out.println("=== Data Mahasiswa ===");
        System.out.println("Nama          : " + nama);
        System.out.println("NIM           : " + nim);
        System.out.println("Jurusan       : " + jurusan);
        System.out.println("Umur          : " + umur);
        System.out.println("Tanggal Lahir : " + tglLahir);
        System.out.print("Keahlian      : ");
        if (skills != null) {
            for (String s : skills) {
                System.out.print(s + " ");
            }
        }
        System.out.println("\n");
    }

    // Getter & Setter dengan validasi + defensive copy
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("⚠️ Nama tidak boleh kosong!");
        } else if (!nama.matches("[a-zA-Z ]+")) {
            System.out.println("⚠️ Nama hanya boleh berisi huruf!");
        } else {
            this.nama = nama;
        }
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        if (nim == null || nim.trim().isEmpty()) {
            System.out.println("⚠️ NIM tidak boleh kosong!");
        } else {
            this.nim = nim;
        }
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        if (jurusan == null || jurusan.trim().isEmpty()) {
            System.out.println("⚠️ Jurusan tidak boleh kosong!");
        } else if (jurusan.length() < 3) {
            System.out.println("⚠️ Jurusan harus minimal 3 karakter!");
        } else {
            this.jurusan = jurusan;
        }
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        if (umur <= 0) {
            System.out.println("⚠️ Umur harus lebih dari 0!");
        } else {
            this.umur = umur;
        }
    }

    public Date getTglLahir() {
        return (tglLahir == null) ? null : new Date(tglLahir.getTime()); // Defensive copy
    }

    public void setTglLahir(Date tglLahir) {
        if (tglLahir == null) {
            System.out.println("⚠️ Tanggal lahir tidak boleh null!");
        } else {
            this.tglLahir = new Date(tglLahir.getTime()); // Defensive copy
        }
    }

    public String[] getSkills() {
        return (skills == null) ? new String[0] : skills.clone(); // Defensive copy
    }

    public void setSkills(String[] skills) {
        if (skills != null) {
            this.skills = skills.clone();
        } else {
            this.skills = new String[0];
        }
    }
}
