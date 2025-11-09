package BK;

public class OpenAccount {
   //instance variable you can access them using an objects
    //encapsulation = data hiding
    //data=attributes=properties

    private   int IdNumber;
    private   String address;
    private   int telephone;
    private   int age;
    private   String email;

    //class variable
    // getter and setters
    // you ask your methods  to look if the variable exist which is setter(every sett should parameters.every get should data type
    //


    public OpenAccount(int idNumber, String address, int telephone, int age, String email) {
        IdNumber = idNumber;
        this.address = address;
        this.telephone = telephone;
        this.age = age;
        this.email = email;
    }

    public void setIdNumber(int idNumber) {
        IdNumber = idNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
