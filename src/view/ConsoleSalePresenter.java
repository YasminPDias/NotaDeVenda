package view;

import java.time.LocalDate;
import model.Sale;
import model.SaleItem;
import model.SalePresenter;

public class ConsoleSalePresenter implements SalePresenter {

    @Override
    public void show(Sale sale) {
        System.out.println("===== Nota de Venda =====");
        System.out.println();
        
        System.out.printf("%-20s %-10s %-10s %-10s%n", "Produto", "Preço", "Qtd", "Total");

        for (SaleItem item : sale.getItems()) {
            System.out.printf("%-20s %-10.2f %-10d %-10.2f%n",
                    item.getProduct().getDescription(),
                    item.getProduct().getPrice(),
                    item.getAmount(),
                    item.getTotalAmount());
        }

        System.out.println("-------------------------------------------------------------");
        System.out.printf("Total da venda: R$ %.2f%n", sale.getTotalAmount());
    }
}
