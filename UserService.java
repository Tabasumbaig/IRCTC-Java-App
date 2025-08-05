import java.util.HashMap;
import java.util.Map;

public class UserService{
    private  Map<String , User> userMap= new HashMap<>();
    private User currentUser = null;

    public boolean registerUser( String username, String fullName, String password, String contact){
        if(userMap.containsKey(username)){
            System.out.println("username alreay exist...");
            return false;
        }
        User user = new User(username,fullName,contact, password);
        userMap.put(username, user);
        System.out.println("registration successfull.......");
        return true;
    }
    public boolean loginUser(String username, String password){
        if(!userMap.containsKey(username)){
            System.out.println("User name does not exist...");
            return false;
        }
        User user=userMap.get(username);
        if(!user.getPassword().equals(password)){
            System.out.println("Incorrect Password");
            return false;
        }
        currentUser = user;
        System.out.println("Wellcome :"+ currentUser.getFullName()+ "!");
        return true;
    }
    public void logOutUser(){
        if(currentUser!=null){
            System.out.println("log out :" +currentUser.getFullName());
        }
        currentUser=null;
    }
    public User getCurrentUser(){
        return currentUser;
    }
    public boolean isLoggedIn(){
        return currentUser!=null;
    }



}