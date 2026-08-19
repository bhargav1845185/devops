package virat;

public class java {
public int userlogin(String in_user,String in_pwd)
{
	ResourceBundle rb=resourceBundle.getBundle("config");
	string username=rb.getstring("username");
	string password=rb.getString("password");
	
	if(in_user.equals(username)&& in_pwd.euals(password))
		return 1;
	else return 0;
}
	

}