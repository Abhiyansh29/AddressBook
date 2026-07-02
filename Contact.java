public class Contact {
    private String firstName;
    private String LastName;
     private String address;
    private String city;
   
    private String state;
    private String zip;
    private String phoneNumber;
    private String email;


    public Contact(){

    }

    public Contact(String firstName,String LastName,String address,String city,String state,String zip,String phoneNumber, String email){
        this.firstName=firstName;
        this.LastName=LastName;
         this.address=address;
        this.city=city;
        this.state=state;
        this.zip=zip;
        this.phoneNumber=phoneNumber;
        this.email=email;
    }

    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return LastName;
    }
    public String getAddress(){
        return address;
    }

    public String getCity(){
        return city;
    }
    public String getState(){
        return state;
    }
    public String getZip(){
        return zip;
    }
    public String getphoneNumber(){
        return phoneNumber;
    }
    public String getEmail(){
        return email;
    } 
    public void setFirstName(){
        this.firstName=firstName;
    }
    public void  setLastName(){
        this.LastName=LastName;
    }
    public void  setAddress(){
        this.address=address;
    }
    public void  setCity(){
        this.city=city;
    }
    public void setState(){
        this.state=state;
    }
    public void  setZip(){
        this.zip=zip;
    }
    public void setphoneNumber(){
        this.phoneNumber=phoneNumber;
    }
    public void setEmail(){
        this.email=email;
    } 

    @Override
    public String toString(){
        return "\nFirst Name : "+firstName +
                "\nLast Name : "+LastName +
                 "\nAddress : "+address +
                 "\nCity : "+city+
                 "\nState : "+state +
                 "\nZip : "+zip +
                 "\nPhone no : "+phoneNumber+
                 "\nEmail : "+email ;
        
    }




}
