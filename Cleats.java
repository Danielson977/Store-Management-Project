public class Cleats extends Merch{
  private String material;

  public Cleats(){
    material = "";
  }

  public Cleats(double price, int amount, String size, String material){
    super(price,amount,size);
    this.material = material;
  }

  public String getMaterial(){
    return material;
  }
  
  public void setMaterial(String newMaterial){
    material = newMaterial;
  }
  


  public String toString(){
    return "The price of your cleats is: " + getPrice() + ". The amount of cleats you produced is: " + getAmount() + ". The size of your cleats is: " + getSize() + " the material of your cleats are: " + getMaterial();
  }
}
