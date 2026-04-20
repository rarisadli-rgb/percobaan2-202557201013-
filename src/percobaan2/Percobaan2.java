/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percobaan2;

/**
 *
 * @author LENOVO
 */
public class Percobaan2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String data[][] = {
            {"ABDUL", "085646668991", "Kediri"},
            {"KUSNO", "085646668992", "Trenggalek"},
            {"PONIRAN", "085646668999", "Bojonegoro"}
        };
        
        System.out.println("NAMA\tALAMAT\tTELEPON");
        
        for (int i = 0; i < data.length; i++) {
            System.out.println(
            data[i][0] + "\t" +
            data[i][2] + "\t" +
            data[i][1]
        );
        }
    }
    
}
