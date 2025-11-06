package view;

import model.Sale;
public class main {

	public static void main(String[] args) {
		
		Sale sale = new Sale();
		sale.addSaleItem("Malta", 45.00, 5); 
		sale.addSaleItem("Pileco Nobre", 30.00, 5); 
		sale.addSaleItem("Farinha Panco", 15.80, 2); 
		   
		
		ConsoleSalePresenter presenter = new ConsoleSalePresenter();
		presenter.show(sale);
		
	}

}