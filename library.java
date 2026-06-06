 package libraryManagement;

 import java.util.Scanner;
 import java.util.ArrayList;

class AddBooks{
     private ArrayList<String> books = new ArrayList<>();
     Scanner sp = new Scanner(System.in);
    
    
    int no;
    int no1;

    public void addbook(){
        Scanner sc = new Scanner(System.in);
       
        System.out.println("----YOU WANT TO ADD BOOK Please type yes or no----");
         String user = sc.nextLine();
      
       
         if (user.equals("yes")) {
            
        System.out.println("Enter the Book Name You Want To Add");
         String add = sc.nextLine();
        System.out.println("Enter the Book No ");
         no = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the Auther Name ");
        String auther = sc.nextLine();
         books.add(add);
        System.out.println("----Book has been saved---- "+books.size());

        }
         else if (user.equals("no")) {

            
        }
    }






    public void issueBook(){
        Scanner sp = new Scanner(System.in);
        System.out.println("\n");
        System.out.println("----You want to IssuBook ?----");
         String user = sp.nextLine();
         if (user.equals("yes")) {
        System.out.println("Enter Your Name ");
        String user1= sp.nextLine();
        System.out.println("Enter the book name ");
        String name = sp.nextLine();
        System.out.println("Enter the Book no");
         no1 = sp.nextInt();
        if (books.contains(name)) {
    books.remove(name);
    System.out.println("Book issued: " + name+" to "+user1);
     System.out.println("----Your last Date is to Return 12-12-2026 Book "+name+" Issued to "+user1+"----");

} else {
    System.out.println("Book not available!");
}
        

    }
     else if (user.equals("no")) {

            
        }
}








public void returnBook(){
    Scanner sc = new Scanner(System.in);
    System.out.println("\n");
    System.out.println("----Return Book ?----");
    String user = sc.nextLine();
    if(user.equals("yes")){
        System.out.println("Enter Your Name");
        String user1 = sc.nextLine();
    System.out.println("Enter the Book Name YOU Want To Return");
    String name = sc.nextLine();
    System.out.println("Enter the Book Number");
    int a = sc.nextInt();
    books.add(name);
    System.out.println("----Your Book "+name+" Has Been Returned---- "+user1);



    }
    else if(user.equals("No")){

    }
}





public void showBooks(){
    System.out.println("\n");
    System.out.println("----YOU WANT TO SEE AVAILABLE BOOKS ? Yes or No----");
    String a = sp.nextLine();
    if(a.equals("yes")){
         System.out.println("\n--- Available Books ---");
     if (books.isEmpty()) {
        System.out.println("No books available.");
    } else {
        for (String elements : books) {
            System.out.println("- " + elements);
        }
    }

}
}
}
    


    




public class library {
    public static void main(String[] args) {
        AddBooks a = new AddBooks();
        a.addbook();
        a.issueBook();
        a.returnBook();
        a.showBooks();
    }
    
}


