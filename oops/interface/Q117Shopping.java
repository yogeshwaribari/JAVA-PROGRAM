/*Question 117: Write a Java program to implement shopping cart system using interface
Asked In Practice Assignment
Create a POJO class CartItem with fields itemName, price, and quantity.
Create an interface Cart with method calculateTotal(CartItem c).
Apply:

GST = 18%

Input:
Enter item: Headphones
Enter price: 1000
Enter quantity: 2

Output:
Total : 2000
GST : 360
Final Amount : 2360*/
import java.util.*;

class CartItem //pojo class
{
	private String itemName;
	private int price;
	private int quantity;
	
	public void setItemName(String itemName)
	{
		this.itemName=itemName;
	}
	public String getItemName()
	{
		return itemName;
	}
	public void setPrice(int price)
	{
		this.price=price;
	}
	public int getPrice()
	{
		return price;
	}
	public void setQuantity(int quantity)
	{
		this.quantity=quantity;
	}
	public int getQuantity()
	{
		return quantity;
	}
}
interface Cart
{
	void calculateTotal(CartItem c);
}
	
class Shoppingcart implements Cart
{
	public void calculateTotal(CartItem c)
	{
		System.out.println("item :"+c.getItemName());
		int tot=c.getPrice()*c.getQuantity();
		System.out.println("Total :"+tot);
		int gst=(tot*18)/100;
		System.out.println("GST :"+gst);
		System.out.println("Final Amt :"+(tot+gst));
	}
}
class Q117Shopping
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		CartItem c=new CartItem();
		System.out.println("Enter item");
		c.setItemName(xyz.nextLine());
		System.out.println("Enter price");
		c.setPrice(xyz.nextInt());
		System.out.println("Enter quantity");
		c.setQuantity(xyz.nextInt());
		
		Cart cart=new Shoppingcart();
		cart.calculateTotal(c);
	}
}