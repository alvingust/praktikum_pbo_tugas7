class Civitas {
    String nama;
    String status;

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void info() {
        System.out.println(nama + " adalah bagian dari civitas akademika Fakultas Teknik sebagai " + status);
    }
}

class Dosen extends Civitas {
    public Dosen(String nama) {
        super(nama, "Dosen");
    }
}

class Mahasiswa6 extends Civitas {
    public Mahasiswa6(String nama) {
        super(nama, "Mahasiswa");
    }
}

class Staff extends Civitas {
    public Staff(String nama) {
        super(nama, "Staff");
    }
}

public class Nomor6 {
    public static void main(String[] args) {
        Dosen d = new Dosen("Pak Budi");
        Mahasiswa6 m = new Mahasiswa6("Alvin");
        Staff s = new Staff("Ibu Sari");

        d.info();
        m.info();
        s.info();
    }
}
