package repository;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import entity.Transaction;
// import java.util.HashSet;
import entity.User;

// import entity.User;
public class UserRepository {
    private static Set<User> users = new HashSet<>();
    private static List<Transaction> transactions = new ArrayList<>();
    Map <String, Boolean> checkBookRequest = new HashMap<>();

  static{
    User user1 = new User("admin", "admin", "6398979602", "admin", 100000);

     User user2 = new User("user1", "user1", "1234567", "user", 100000);

     User user3 = new User("user3", "user3", "12345678", "user", 10000);

    //  User user4 = new User("user3", "user3", "12345678", "costumer", 10000);

     users.add(user1);
     users.add(user2);
     users.add(user3);

    }

   

    public User login(String username, String password){
List<User> finalUserlist = users.stream().filter(n->n.getUsername().equals(username) && n.getPassword().equals(password)).collect(Collectors.toList());

if(!finalUserlist.isEmpty()){
return finalUserlist.get(0);
}
else{
  return null;
}
    }

    public boolean createAccount(String username, String password, String contact){
User user = new User(username, password, contact, "user", 500);
return users.add(user);
    }
  
   public void checkBalance(String username, String contact){
 users.stream().filter(n->n.getUsername().equals(username) && n.getContactNumber().equals(contact)).forEach(n->System.out.println(n.getAccountBalance()));
   }


   public long validateUser(String userid){
   long num =  users.stream().filter(n->n.getUsername().equals(userid)).count();
   return num;
   }

  public double validateBalance(String userid){
    List<User> result =  users.stream().filter(n->n.getUsername().equals(userid)).collect(Collectors.toList());
    return result.get(0).getAccountBalance();
  }

 public User getUser(String userid) {
List<User> finalresult = users.stream().filter(n->n.getUsername().equals(userid)).collect(Collectors.toList());
return finalresult.get(0);
  }

  
  private void debit(String userName,String payeeId, double amount){
    
   User user =  getUser(userName);
    double initialBalance = user.getAccountBalance();
   users.remove(user);
  
   System.out.println(initialBalance);
   double finalBalance = initialBalance-amount;
   user.setAccountBalance(finalBalance);
   users.add(user);
   
   Transaction transaction = new Transaction(LocalDate.now(), payeeId, amount, "debited", initialBalance, finalBalance,userName);
  // System.out.println(transaction);
   transactions.add(transaction);
   
}

  private void credit(String username , String payeeId, double amount){
   
    User user = getUser(payeeId);
    double initialBalance = user.getAccountBalance();
    users.remove(user);
    
    double finalBalance = user.getAccountBalance()+amount;
   
    user.setAccountBalance(finalBalance);
    users.add(user);
    Transaction transaction = new Transaction(LocalDate.now(), username, amount ,"Credited", initialBalance, finalBalance,payeeId);
    //  System.out.println(transaction);
     transactions.add(transaction);
  
  }

  public void fundTransfer(String userName, String payeeId, double amount){
    debit(userName,payeeId, amount);
    credit(userName,payeeId, amount);
   
  }

  public void printTransaction(String userId){
   List<Transaction> finalTransaction =  transactions.stream().filter(n->n.getTransactionBy().equals(userId)).collect(Collectors.toList());
   System.out.println("Date \t UserId \t Amount \t Transactiontype \t initialAmount \t finalBalance ");
   for(Transaction t: finalTransaction){
System.out.println(t.getTransactionDate() +"\t"+t.getTransactionUserId()+"\t"+t.getTransactionAmount()+"\t"+t.getTransactionType()+"\t"+t.getInitialBalance()+"\t"+t.getFinalBalance());
   }
  }

   public void raiseChequeBookRequest(String userId){
checkBookRequest.put(userId, false);
}

public Map<String, Boolean> validCheckbook(String userId){
    return checkBookRequest;
}
    }

