class SumpahPemuda {
    String kalimat1;

    public SumpahPemuda() {
        kalimat1 = "Kami putra dan putri Indonesia";
    }

    void lanjutan() {
        System.out.println("Mengaku bertumpah darah yang satu, tanah air Indonesia");
        System.out.println("Mengaku berbangsa yang satu, bangsa Indonesia");
        System.out.println("Menjunjung bahasa persatuan, bahasa Indonesia");
    }
}

public class Nomor4 {
    public static void main(String[] args) {
        SumpahPemuda sp = new SumpahPemuda();
        System.out.println(sp.kalimat1);
        sp.lanjutan();
    }
}
