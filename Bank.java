import java.sql.*;

public class Bank {

public void createAccount(int accNo, String name, double balance, String username, String password) {
    try {
        Connection con = DBconnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO accounts VALUES (?, ?, ?, ?, ?)"
        );

        ps.setInt(1, accNo);
        ps.setString(2, name);
        ps.setDouble(3, balance);
        ps.setString(4, username);
        ps.setString(5, password);

        ps.executeUpdate();
        System.out.println("Account Created!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public boolean login(String username, String password) {
        try {
            Connection con = DBconnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM accounts WHERE username=? AND password=?"
            );

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next(); // true if found

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // (Other methods like deposit, withdraw, etc...)

    // DEPOSIT


public void deposit(int accNo, double amount) {
    try {
        Connection con = DBconnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE accounts SET balance = balance + ? WHERE acc_no = ?"
        );

        ps.setDouble(1, amount);
        ps.setInt(2, accNo);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Account not found!");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


// withdraw

public void withdraw(int accNo, double amount) {
    try {
        Connection con = DBconnection.getConnection();

        // Check balance first
        PreparedStatement check = con.prepareStatement(
            "SELECT balance FROM accounts WHERE acc_no=?"
        );
        check.setInt(1, accNo);
        ResultSet rs = check.executeQuery();

        if (rs.next()) {
            double balance = rs.getDouble(1);

            if (balance >= amount) {
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE accounts SET balance = balance - ? WHERE acc_no = ?"
                );

                ps.setDouble(1, amount);
                ps.setInt(2, accNo);
                ps.executeUpdate();

                System.out.println("Withdraw Successful!");
            } else {
                System.out.println("Insufficient Balance!");
            }
        } else {
            System.out.println("Account not found!");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

// balance
public void checkBalance(int accNo) {
    try {
        Connection con = DBconnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT balance FROM accounts WHERE acc_no=?"
        );

        ps.setInt(1, accNo);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Balance: " + rs.getDouble(1));
        } else {
            System.out.println("Account not found!");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

//Transfer money

public void transfer(int fromAcc, int toAcc, double amount) {
    try {
        Connection con = DBconnection.getConnection();

        // Step 1: Check sender balance
        PreparedStatement check = con.prepareStatement(
            "SELECT balance FROM accounts WHERE acc_no=?"
        );
        check.setInt(1, fromAcc);
        ResultSet rs = check.executeQuery();

        if (rs.next()) {
            double balance = rs.getDouble(1);

            if (balance >= amount) {

                // Step 2: Deduct from sender
                PreparedStatement debit = con.prepareStatement(
                    "UPDATE accounts SET balance = balance - ? WHERE acc_no=?"
                );
                debit.setDouble(1, amount);
                debit.setInt(2, fromAcc);
                debit.executeUpdate();

                // Step 3: Add to receiver
                PreparedStatement credit = con.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE acc_no=?"
                );
                credit.setDouble(1, amount);
                credit.setInt(2, toAcc);
                int rows = credit.executeUpdate();

                if (rows > 0) {
                    System.out.println("Transfer Successful!");
                } else {
                    System.out.println("Receiver account not found!");
                }

            } else {
                System.out.println("Insufficient Balance!");
            }
        } else {
            System.out.println("Sender account not found!");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

//crate 


}