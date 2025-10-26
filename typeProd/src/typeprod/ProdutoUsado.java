/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package typeprod;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author alisonbruno
 */
public class ProdutoUsado extends Produto {
    protected Date manufacturaDate;
    
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    public ProdutoUsado() {
    }

    public ProdutoUsado(Date manufacturaDate, String name, Double preco) {
        super(name, preco);
        this.manufacturaDate = manufacturaDate;
    }

    public Date getManufacturaDate() {
        return manufacturaDate;
    }

    public void setManufacturaDate(Date manufacturaDate) {
        this.manufacturaDate = manufacturaDate;
    }

   
    
    
    @Override
    public String precoTag(){
        return this.name + " (used) $ " + this.preco +" (Manufacture date: " + sdf.format(manufacturaDate) +" )";
    }
}
