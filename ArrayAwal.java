public class ArrayAwal {
    public static void main(String[] args) {
        String[] nama = {"Alice","Bob","Charlie",};
        String[] alamat ={"New York","Los Angeles","Chicago"};
        int[] umur = new int[3];
        umur[0] = 25;   
        umur[1] = 30;
        umur[2] = 22;
        

        System.out.println(alamat[1]);

        System.out.println("List Alamat:");
        for (int i = 0; i < alamat.length; i++) {
            System.out.println( alamat[i]);
        }
          System.out.println("List Nama:");
        for (int a = 0; a < nama.length; a++) {
            System.out.println( nama[a]);
        }
            System.out.println("List Umur:");
        for (int b = 0; b < umur.length; b++) {
            System.out.println( umur[b]);
     
    }       
    System.out.println("Jumlah Data Umur: " + umur.length);
    System.out.println("Jumlah Data Nama: " + nama.length);
    System.out.println("Jumlah Data Alamat: " + alamat.length);

}
 
    }


