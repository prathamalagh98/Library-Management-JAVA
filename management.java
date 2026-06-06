package libraryManagement;

import java.util.ArrayList;
import java.util.Scanner;

class  Manage{
    Scanner sc = new Scanner(System.in);
    private ArrayList<String> book = new ArrayList<>();

    public void Addbook(){
        System.out.println("----YOU Want To Add Book ?---- \n----If Yes then Write , Other Wise Write No----");
        String user = sc.nextLine();

        if(user.equals("yes")){
            System.out.println("Enter Book Name");
            String name = sc.nextLine();
             System.out.println("Enter Book Number");
            int no = sc.nextInt();
            book.add(name);
            System.out.println("----Book Has Been Added----"+book.size());
        }
    }

    public void ShowBook(){
        System.out.println("Available Books");
        if(book.isEmpty()){
            System.out.println("no book");

        }
        else{
            for(String elements: book){
                System.out.println("- "+elements);
            }
        }
    }






}

public class management {
    public static void main(String[] args) {
        Manage m = new Manage();
        m.Addbook();
        m.ShowBook();
    }

    
}
