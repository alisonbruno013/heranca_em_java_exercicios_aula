/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package typeprod;

/**
 *
 * @author alisonbruno
 */
public class ProdutoImportado extends Produto {
    protected Double customsFee;

    public ProdutoImportado() {
    }

    public ProdutoImportado(Double customsFee, String name, Double preco) {
        super(name, preco);
        this.customsFee = customsFee;
    }

    public Double getCustomsFee() {
        return customsFee;
    }

    public void setCustomsFee(Double customsFee) {
        this.customsFee = customsFee;
    }

    @Override
   public String precoTag(){
        return this.name + " $ " + this.tatalPrice() +" (customs Fee: $ " + customsFee + ")";
    }
    
    public double tatalPrice(){
        return this.preco + this.customsFee;
    }
}
