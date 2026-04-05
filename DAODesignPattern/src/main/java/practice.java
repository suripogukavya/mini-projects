import java.util.List;
import java.util.Scanner;

import com.tap.daoImpl.UserDAOImpl;
import com.tap.model.User;

public class practice {

	public static void main(String[] args) {
//	   Scanner scan=new Scanner(System.in);
//	   System.out.println("enter the id");
//	   int id=scan.nextInt();
//   System.out.println("enter the name");
//	   String name=scan.next();
//	   System.out.println("enter the email");
//	   String email=scan.next();
//	   System.out.println("enter the password");
//	   String password=scan.next();
//	   System.out.println("enter the address");
//	   String address=scan.next();
//	   System.out.println("enter the phonenumber");
//	   String phone=scan.next();
//	   System.out.println("enter the role");
//	   String role=scan.next();
//	   User u =new User(id,name,email,password,address,phone,role);
//	   UserDAOImpl  impl=new UserDAOImpl(); 
//	    int res =impl.addUser(u);
//        System.out.println(res);
//        Scanner scan=new Scanner(System.in);
// 	   System.out.println("enter the id");
// 	   int id=scan.nextInt();
// 	  UserDAOImpl  impl=new UserDAOImpl(); 
//	   User user =impl.getUser(id);
//	   System.out.println(user);
//	   Scanner scan=new Scanner(System.in);
// 	   System.out.println("enter the id");
// 	   int id=scan.nextInt();
// 	  UserDAOImpl  impl=new UserDAOImpl(); 
//	   User user =impl.getUser(id);
//	   System.out.println(user);
//	   impl.updateUser(user);
//	   user.setPassword("1234");
//	   User user1 =impl.getUser(id);
//	   System.out.println(user1);
//    impl.updateUser(user1);
//	   Scanner scan=new Scanner(System.in);
	  // System.out.println("enter the email");
	   System.out.println("enter the id");
	   Scanner scan=new Scanner(System.in);
 	   int id=scan.nextInt();
 	   UserDAOImpl  impl=new UserDAOImpl(); 
 	    impl.deleteUser(id);
 	    System.out.println(id);
 
//	 UserDAOImpl  impl=new UserDAOImpl(); 
//	 List<User> allusers=impl.getAllUsers();
//	 for(User user :allusers)
//	 {
//		 System.out.println(user);
//	 }
	 
	 
	   
	   

	}

}
