<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Page</title>

<style>
	body {
		background-color: #f2f2f2;
        font-family: Arial, sans-serif;
        font-size: 14px;
	}
	
	table {
		background-color: #d9e6f2;
        padding: 15px;
	}
	
	input {
		font-size: 14px;
        padding: 5px;
	}
	
	.page-title {
    	text-align: center;
    	color: #ff4fa3;
    	background-color: #e6f2ff;
    	border: 2px solid #b3d9ff;
    	padding: 10px;
    	margin-bottom: 20px;
    	font-weight: bold;
    	text-decoration: underline;
    }
    
    .error-message {
    	color: red;
    	font-size: 14px;
    	width: 150px;
    	font-weight: bold;
    }
</style>
</head>

<body>

<h2 class="page-title">Registration Page</h2>

<img src="filename" >

<form name="regForm"
      action="<%=request.getContextPath()%>/RegistrationServlet"
      method="post">
      
<table style="border-spacing: 10px;">
<tr>
	<td style="font-weight:bold;">UserName</td>
	<td><input type="text" name="username" required maxlength="10" title="username cannot be blank and must not exceed 10 
	characters only." /></td>
	<td><span class="error-message">UserName can not be Blank</span></td>
</tr>

<tr>
	<td style="font-weight:bold;">Password</td>
	<td><input type="password" name="password" required maxlength="10" pattern="[A-Za-z0-9$_]{1,10}" title="password cannot be 
	blank and must not exceed 10 characters including digits and $,_ characters only." /></td>
	<td><span class="error-message">password should not be Blank</span></td>
</tr>

<tr>
    <td style="font-weight:bold;">ReType Password</td>
    <td><input type="password" name="retypePassword" required maxlength="10" title="re-enter the same password" /></td>
    <td><span class="error-message">Enter correct password</span></td>
</tr>

<tr>
    <td style="font-weight:bold;">Mobile Number</td>
    <td><input type="text" name="mobile" required maxlength="10" pattern="[0-9]{10}" title="mobile number is 10 digits 
    only." /></td>
    <td><span class="error-message">Enter Valid NumberMobile Number can not be Blank</span></td>
</tr>

<tr>
    <td style="font-weight:bold;">Email Id</td>
    <td><input type="email" name="email" required title="Enter a valid email address" /></td>
    <td><span class="error-message">Enter valid Email IdEmail Field can not be Blank</span></td>
</tr>

<tr>
    <td colspan="2" align="center">
        <input type="submit" value="Submit" />
    </td>
</tr>
</table>

</form>

</body>
</html>