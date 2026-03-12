public class Town {
    String nameTown;
    String nameCountry;
    int nomberPeople;
    char category;

    public String getNameTown(){
        return  nameTown;
    }
    public String getNameCountry() {
        return nameCountry;
    }
    public  int getNomberPeople(){
        return  nomberPeople;
    }
    public void setNameTown(String nTown){
        nameTown = nTown;
    }
    public void setNameCountry(String nCountry){
        nameCountry = nCountry;
    }
    public void setNomberPeople(int npoeple){
        nomberPeople = npoeple;
        this.setCategory();
    }
    private void setCategory(){
        int interval [] = { 0, 1000, 10000, 100000, 500000, 1000000, 5000000, 10000000};
        char categories[] = {'?', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};
        int i = 0;
        while(i < interval.length && this.nomberPeople > interval[i])
            i++;
        this.category = categories[i];
    }
    public String descibe(){
        return "\t"+this.nameTown+" is a Town in "+this.nameCountry+ " and has" +this.nomberPeople+ " living => and she is of category "
        +this.category;
    }
    public String compare(Town town1){
        String rst = new String();
        if (town1.getNomberPeople() > this.nomberPeople)
            rst = town1.getNameTown()+" is a town more populated than " + this.nameTown;
        else
        rst = this.nameTown+" is a town more populated than " + town1.getNameTown();
        return rst;
    }


    public  Town(){

    }


  public  Town(String nTown, String nCountry, int npoeple){
      nameTown = nTown;
      nameCountry =  nCountry;
      nomberPeople = npoeple;

  }



}
