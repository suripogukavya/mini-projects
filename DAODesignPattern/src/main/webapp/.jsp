<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
<style>
  /* Page background */
  body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background: linear-gradient(135deg, #ff9a9e, #fad0c4);
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    margin: 0;
  }

  /* Login form container */
  .login-container {
    background-color: white;
    padding: 40px;
    border-radius: 15px;
    box-shadow: 0px 10px 20px rgba(0,0,0,0.2);
    width: 350px;
    text-align: center;
  }

  .login-container h2 {
    margin-bottom: 30px;
    color: #ff6f91;
    font-weight: bold;
  }

  /* Input fields */
  input[type=email], input[type=password] {
    width: 90%;
    padding: 12px;
    margin: 10px 0;
    border-radius: 8px;
    border: 1px solid #ddd;
    box-sizing: border-box;
    transition: all 0.3s ease;
  }

  input[type=email]:focus, input[type=password]:focus {
    border-color: #ff6f91;
    box-shadow: 0 0 5px rgba(255,111,145,0.5);
    outline: none;
  }

  /* Submit button */
  input[type=submit] {
    width: 95%;
    padding: 12px;
    margin-top: 20px;
    background: #ff6f91;
    color: white;
    border: none;
    border-radius: 10px;
    font-size: 16px;
    cursor: pointer;
    transition: 0.3s ease;
  }

  input[type=submit]:hover {
    background: #ff3f70;
  }

  /* Error message */
  p.error-msg {
    color: red;
    margin-top: 15px;
    font-weight: bold;
  }

  /* Link for registration */
  .login-container a {
    display: block;
    margin-top: 20px;
    color: #ff6f91;
    text-decoration: none;
    transition: 0.3s;
  }

  .login-container a:hover {
    text-decoration: underline;
    color: #ff3f70;
  }
</style>
</head>
<body>
  <div class="login-container">
    <h2>User Login</h2>
    <form action="login" method="post">
        <input type="email" name="email" placeholder="Email" required><br>
        <input type="password" name="password" placeholder="Password" required><br>
        <input type="submit" value="Login">
    </form>
    
    <p class="error-msg">${errorMsg}</p>

    <a href="register.jsp">Don't have an account? Register</a>
  </div>
</body>
</html>