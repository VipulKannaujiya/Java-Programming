class User{
    String name;
    User(String name){
        this.name = name;
    }
    void printUpperCaseName(){
        if (name == null) {
            System.out.println("Name is not set!");
        } else{
            System.out.println("Name : " + name.toUpperCase());
        }
    }
}
class ReferenceDemo{
    public static void main(String[] args) {
        User u1 = null;
        if (u1 != null) {
            u1.printUpperCaseName();
        } else {
            System.out.println("User u1 object does not exist (null)!");
        }

        User u2 = new User(null);
        u2.printUpperCaseName();
        
        User u3 = new User("Vipul");
        u3.printUpperCaseName();

    }
}