/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package typeprod;

import java.util.ArrayList;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

/**
 *
 * @author alisonbruno
 */
public class TypeProd {

    /**
     * @param args the command line arguments
     * @throws java.text.ParseException
     */
    public static void main(String[] args) throws ParseException {
        // TODO code application logic here

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Enter the number of products: ");
        int quantProd = sc.nextInt();

        ArrayList<Produto> lista = new ArrayList<>(quantProd);
        char tipo;
        for (int i = 0; i < quantProd; i++) {
            System.out.println("Product #" + (i + 1) + " data:");
            System.out.println("Common, used or Imported (c/u/i)");
            tipo = Character.toUpperCase(sc.next().charAt(0));
            sc.nextLine();
            switch (tipo) {
                case 'C' ->                     {
                        System.out.println("Name: ");
                        String name = sc.nextLine();
                        System.out.println("Price: ");
                        double price = sc.nextDouble();
                        lista.add(new Produto(name, price));
                    }
                case 'U' ->                     {
                        System.out.println("Name: ");
                        String name = sc.nextLine();
                        System.out.println("Price: ");
                        double price = sc.nextDouble();
                        System.out.println("Manufacture date (DD/MM/AAAA): ");
                        sc.nextLine(); // limpa o buffer antes de ler a data
                        String dateStr = sc.nextLine();
                        Date dt = sdf.parse(dateStr);
                        lista.add(new ProdutoUsado(dt, name, price)
                        );                         }
                case 'I' ->                     {
                        System.out.println("Name: ");
                        String name = sc.nextLine();
                        System.out.println("Price: ");
                        double price = sc.nextDouble();
                        System.out.println("Customs Fee: ");
                        double cs = sc.nextDouble();
                        lista.add(new ProdutoImportado(cs, name, price));
                    }
                default -> System.out.println("Opção invalida");
            }

        }
        System.out.println("\nPRICE TAGS: \n");
        for (Produto l : lista) {
            System.out.println(l.precoTag());

        }

    }

}
