/*Q2. Problem Statement: 
Create a Java application to manage product batches for a manufacturing company. Each batch contains 
multiple products. You must implement the following: 

Requirements: 
1. POJO Class: 
Create a Product class with the following fields: 
o productId (int) 
o productName (String) 
o unitPrice (double) 
o quantity (int) 
o batchId (int) 
Include a parameterized constructor, getter & setter methods, and a method double totalPrice() 
that returns the total price (unitPrice * quantity). 
 
2. Main Operations in Main Class (do not use collections — use arrays only): 
Menu Options: 
1. Add Product 
2. Remove Product by ID 
3. Display All Products 
4. Find Batch with Highest Total Value 
5. Sort Products by Unit Price (Descending) 
6. Exit  */
import java.util.*;
class Product
{
    private int Id;
    private String Name;
    private double Price;
    private int Quatity;
    private int BatchId;
    private double TotalPrice;
  
    public void setId(int Id)
    {
       this.Id=Id;
    }
    public int getId()
    {
      return Id;
    }
    public void setName(String Name)
    {
       this.Name=Name;
    }
    public String getName()
    {
       return Name;
    }
    public void setPrice(double Price)
    {
      this.Price=Price;
    }
    public double getPrice()
    {
       return Price;
    }
    public void setQuatity(int Quatity)
    {
        this.Quatity=Quatity;
    }
    public int getQuatity()
    {
      return Quatity;
    }
    public void setBatchId(int BatchId)
    {
        this.BatchId=BatchId;
    }
    public int getBatchId()
    {
       return BatchId;
    }
    public double getTotalPrice()
    {
       return Quatity*Price;
    }
    Product(int Id,String Name,double Price,int Quatity,int BatchId)
    {
         this.Id=Id;
         this.Name=Name;
         this.Price=Price;
         this.Quatity=Quatity;
         this.BatchId=BatchId;
    }
    public String toString()
    {
       return "ID:"+Id+"Name:"+Name+"Quatity:"+Quatity+"Price:"+Price+"BatchId:"+BatchId;
    }
}
public class ProductApp
{
     public static void main(String args[])
     {
        Scanner sc=new Scanner(System.in);
        
        Product pc[]=new Product[3];
   do{
        System.out.println(1.add Product\n);          
        for(int i=0;i<pc.length;i++)
        {
              System.out.println("add productID");
              int Id=sc.nextInt();
              System.out.println("enter the Quatity ");
              int Quatity=sc.nextInt();
              System.out.println("enter the Price ");
              double Price=sc.nextInt();
              System.out.println("enter the batchId ");
              int BatchId=sc.nextInt();
              sc.nextLine();
              System.out.println("enter the name ");
              String Name=sc.nextLine();
              sc.nextLine();
  
              pc[i]=new Product(Id,Name,Price,Quatity,BatchId);
        }
     }
}
     




















