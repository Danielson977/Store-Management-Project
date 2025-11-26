public class Merch{
  
  private double price;
  private int amount;
  private String size;
  
  public Merch(){
    price = 1.0;
    amount = 1;
    size = "";
  } 
  public Merch(double price, int amount, String size){
    this.price = price;
    this.amount = amount;
    this.size = size;
  }
  
  public double getPrice(){
    return price;
  }
  public int getAmount(){
    return amount;
  }
  public String getSize(){
    return size;
  }

  public void setPrice(double price) {
    this.price = price;
  }

}