import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

import com.tap.daoImpl.UserDAOImpl;
import com.tap.model.User;

public class USERSOUTPUT {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        UserDAOImpl impl = new UserDAOImpl();
        // ---- Add User ----

       System.out.println("Enter ID:");
        int id = scan.nextInt();
        scan.nextLine(); // important! consume newline

        System.out.println("Enter Name:");
        String name = scan.nextLine(); // now works correctly
        System.out.println("Enter Email:");
        String email = scan.nextLine();
        System.out.println("Enter Password:");
        String password = scan.nextLine();
       
       System.out.println("Enter Phone Number:");
        String phone = scan.nextLine();

        System.out.println("Enter Role:");
        String role = scan.nextLine();
        User u =new User();
        int res=impl.addUser(u);
        System.out.println(res);

        // ---- Get User ----
        System.out.println("Enter ID to fetch:");
        int fetchId = scan.nextInt();
        scan.nextLine();

        User fetchedUser = impl.getUser(fetchId);
        if(fetchedUser != null)
            System.out.println("Fetched User: " + fetchedUser);
        else
            System.out.println("User not found!");

        // ---- Update User Password ----
        System.out.println("Enter ID to update password:");
        int updateId = scan.nextInt();
        scan.nextLine();

        User updateUser = impl.getUser(updateId);
        if(updateUser != null) {
            System.out.println("Enter new password:");
            String newPass = scan.nextLine();
            updateUser.setPassword(newPass);
            impl.updateUser(updateUser);
            System.out.println("Password updated!");
        } else {
            System.out.println("User not found!");
        }

        // ---- Delete User ----
        System.out.println("Enter ID to delete:");
        int deleteId = scan.nextInt();
        scan.nextLine();

        impl.deleteUser(deleteId);
        System.out.println("User with ID " + deleteId + " deleted.");

        // ---- Get All Users ----
        List<User> allUsers = impl.getAllUsers();
        System.out.println("All Users:");
        for(User user : allUsers) {
            System.out.println(user);
        }

        scan.close();
    }
}










