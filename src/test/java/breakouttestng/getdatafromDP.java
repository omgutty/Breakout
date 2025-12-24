package breakouttestng;

import org.testng.annotations.DataProvider;

import helper.Utility;


public class getdatafromDP {
	
		//(Option -1)
		@DataProvider (name= "Logindata")
		 public static  Object[][] getlogin(){
			 System.out.println("Test data getting reaedy");
			 
			 Object[][] arr= new Object[3][7];
			 arr[0][0]= "testuser";
			 arr[0][1]= "test"+Utility.getCurrentDateTime()+"@email.com";
			 arr[0][2]= "test@123";
			 arr[0][3]= "Java";
			 arr[0][4]="Male";
			 arr[0][5]= "Assam";
			 arr[0][6]="Playing";
			 
			 
			 arr[1][0]= "testuser";
			 arr[1][1]= "test"+Utility.getCurrentDateTime()+"@email.com";
			 arr[1][2]= "test@123";
			 arr[1][3]= "AWS";
			 arr[1][4]= "Female";
			 arr[1][5]= "Kerala";
			 arr[1][6]="Reading";
			 
			 
			 arr[2][0]= "testuser";
			 arr[2][1]= "test"+Utility.getCurrentDateTime()+"@email.com";
			 arr[2][2]= "test@123";
			 arr[2][3]= "AWS";
			 arr[2][4]= "Female";
			 arr[2][5]= "Goa";
			 arr[2][6]="Reading";
			 
			 
			 System.out.println("Test data generated");
			 
			 return arr;

		  }
		
		
		
		@DataProvider (name="gettingvalidloginANDpassword")
		public static Object[][] validloginverification() {
			
			Object[][] credentials= ExcelUtility.getdata("UserData", "validcredentials");
			
			return credentials;
		}
		
		@DataProvider (name="GetSignUpDataFromExcel")
		public static Object[][] getdatafromexcel() {
			
			Object[][] arr= ExcelUtility.getdata("UserData","signupdata");
			
			return arr;
			
		}
		

}
