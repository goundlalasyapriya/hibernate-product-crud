package priya.com.hibernate_product_crud;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ProductDAO dao=new ProductDAO();

    	  Product p1=new Product("Laptop","Gaming Laptop",70000,10);
    	  Product p2=new Product("Phone","Android Phone",20000,20);

    	  dao.insertProduct(p1);
    	  dao.insertProduct(p2);

    	  Product p=dao.getProduct(1);
    	  System.out.println(p.getName());

    	  dao.updateProduct(1,75000);

    	  dao.deleteProduct(2);
    }
}
