public class Tugas_7 {
    public static void main(String[] args) {
        BufferedReader input = new BufferedReader(new inputStreamReader(System.in));

        System.out.print("Inputkan nama sekolah: ");
        String namasekolah = input.readline();

        System.out.print("Inputkan jarak rumah ke sekolah: ");
        double jaraktempuh = Double.parseDouble(input.readline());

        System.out.print("Inputkan kode plat nomer kendaraan: ");
        char kodeplat = input.readLine().charAt(0);

        System.out.print("Inputkan anak ke berapa: ");
        int anakke = Integer.parseInt(input.readline());

        // menampilkan output
        System.out.println("\n ======= output =======");
        System.out.println("Nama Sekolah: " + namasekolah);
        System.out.println("Jarak Rumah Ke Sekolah: " + jaraktempuh + " km");
        System.out.println("Anak Ke Berapa: " + anakke);
    }
}       





         

    
}
