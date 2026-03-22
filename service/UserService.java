package service;
import java.util.*;
import entity.*;
import repository.UserRepository;

public class UserService {
    private UserRepository user = new UserRepository();
  // 
    public User login(String username, String password){
      return  user.login(username,password);
    }
// 
    public boolean createAccount(String username, String password, String contact){
return user.createAccount(username,password,contact);
    }
    // 
    public void checkBalance(String username, String contact){
      user.checkBalance(username, contact);
    }
    // 
    public long validateUser(String userid){
      return user.validateUser(userid);
    }
      // 
        public double validateBalance(String userid){
  return  user.validateBalance(userid);
  }
  // 
  public User getUser(String userid){
    return user.getUser(userid);
  }
  // 
  public void fundTransfer(String userName, String payeeId, double amount){
    user.fundTransfer(userName, payeeId, amount);
  }
  // 
  public void printTransaction(String userId){
    user.printTransaction(userId);
  }
    // 
  public void raiseChequeBookRequest(String userId){
user.raiseChequeBookRequest(userId);
}
// 
public Map<String, Boolean> validCheckbook(String userId){
    return user.validCheckbook(userId);
}
}
