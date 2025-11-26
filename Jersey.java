public class Jersey extends Merch{
  private String teamName;
  private int playerNumber;
  private String sponsor;
  
  public Jersey(){
    teamName = "";
    playerNumber = 1;
    sponsor = "";
  }

  public Jersey(double price, int amount, String size, String teamName, int playerNumber, String sponsor){
    super(price,amount,size);
    this.teamName = teamName;
    this.playerNumber = playerNumber;
    this.sponsor = sponsor;
  }

  public String getTeamName(){
    return teamName;
  }
  public int getPlayerNumber(){
    return playerNumber;
  }
  public String getSponsor(){
    return sponsor;
  }

  
  public void setTeamName(String newTeamName){
    teamName = newTeamName;
  }
  public void setPlayerNumber(int newPlayerNumber){
    playerNumber= newPlayerNumber;
  }
  public void setSponsor(String newSponsor){
    sponsor = newSponsor;
  }

  public String toString(){
    return "The price of your t-shirt is: " + getPrice() + ". The amount of t-shirts you produced is: " + getAmount() + ". The size of your t-shirt is: " + getSize() + " the teamName on your jeresy is " + getTeamName() + ". The player number on your t-shirt is: " + getPlayerNumber() + ". The sponsor of your jeresy is: " + getSponsor();
  }
}