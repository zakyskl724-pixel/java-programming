import javax.swing.JOptionPane;

public class hummatech2 {
    public static void main(String[] args) {
   
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor kendaraan");
       


        switch (platnomor) {
        
            case "W":
                System.out.println("Sidoarjo");
                break;
               
            case "AG":
                System.out.println("Tulungagung, Trenggalek, Kediri");
                break;
               
            case "AE":
                System.out.println("Madiun, Ponorogo, Magetan, Pacitan");
                break;
                
            default:
                System.out.println("Yang Anda inputkan tidak tersedia dalam data kami");
    
        }        
    }            
}    

    

