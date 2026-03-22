package main;

import java.util.*;

import entity.User;
import service.UserService;
import entity.Transaction;


public class Main {
    // banking system
    private static Scanner sc = new Scanner(System.in);
      static Main main = new Main();
     static  UserService userService = new UserService();
     
    
    public static void main(String[] args) {

        while(true){
       
    System.out.println("Enter your name");
     final String userName = sc.nextLine();
    System.out.println("Enter your password");
    String password = sc.nextLine();
   
  
     
   User user= userService.login(userName, password);
 

    if(user !=null && user.getRole()=="admin"){
        main.initAdmin();
    }
   else if(user !=null && user.getRole()=="user"){
        main.initUser(user);
    }
else{
    System.out.println("login failled");
}
        }

}    

private void initUser(User userdetails){
    boolean flag = true;
    while (flag) {
        
    
            System.out.println("1. Exit or logout");
            System.out.println("2. Transfer money");
            System.out.println("3. print all transactions");
            System.out.println("4. Raise a cheque book request");
 int selectedOption= sc.nextInt();
        sc.nextLine();
        switch (selectedOption) {
            case 1:
                System.out.println("you successfully logged out...");
                break;
              case 2:
                System.out.println("you are transfering money");
                main.fundTransfer(userdetails);
                System.out.println("monney transfered succesfully");
                
                break;

              case 3:
main.printTransaction(userdetails.getUsername());
                break;  
        
                case 4:
                    Map <String, Boolean> map = main.validCheckbook(userdetails.getUsername());
                    if(map.containsKey(userdetails.getUsername()) && map.get(userdetails.getUsername())){
                        System.out.println("");
                    }
main.raiseChequeBookRequest(userdetails.getUsername());
                    break;
            default:
                break;
        }
    }
}

private void initAdmin(){
    boolean flag= true;
    while(flag){
        System.out.println("1. Exit or logout");
        System.out.println("2. Create an costumer account");
        System.out.println("3. Check bank Balance");
        int selectedOption= sc.nextInt();
        sc.nextLine();
        switch (selectedOption) {
            case 1:
                flag=false;
                System.out.println("You loggedout succesfully....");
                break;
            case 2:
              
               flag = false;
                    System.out.println( "creting an bank account");
                     main.createAccount();
                break;
            case 3:
                flag=false;
                System.out.println("Checking bank balance");
                main.checkBalance();
                break;
            default:
                System.out.println("wrong choice");
                }
        

    }
    
}

private Map<String, Boolean> validCheckbook(String userId){
  return userService.validCheckbook(userId);
}
private void raiseChequeBookRequest(String userId){
userService.raiseChequeBookRequest(userId);
}
private void printTransaction(String userId){
    userService.printTransaction(userId);
}

private void createAccount(){
    System.out.println("Enter username");
    String username = sc.next();
   
    System.out.println("Enter password");
    String password = sc.next();
    System.out.println("Enter contactNumber");
    String contact = sc.next();
    
    boolean result = userService.createAccount(username, password, contact);
    if(result==true){
        System.out.println("Account created successfully..");
    }
    else{
        System.out.println("Something went wrong, aaccount is not created..");
    }


}

// check bank balance
private void checkBalance(){
    System.out.println("Enter username");
    String name = sc.next();
    System.out.println("Enter contact number");
    String contactNum = sc.next();
    userService.checkBalance(name, contactNum);
}

// FUND TRANSFER
private void fundTransfer(User userdetails){
    System.out.println("enter username of payee");
    String userid = sc.next();
   long ans =  userService.validateUser(userid);
   if(ans>0){
System.out.println("Enter amount to be transfered");
double amount = sc.nextDouble();
if(userService.validateBalance(userdetails.getUsername()) >=amount){
   
userService.fundTransfer(userdetails.getUsername(), userid, amount);
System.out.println("fund is transfering"+userdetails.getAccountBalance());
}else{
    System.out.println("insufficient balance");
}

   }else{
    System.out.println("Enter correct userid");
   }
    
}
}
