/*Create a java Application where we have one class like Employee in this contains two static variables like Company Name, Company Id and non – static variables like EmpId, EmpName, EmpSalary and EmpAge then we have One Employee Class like display this is going printing the Employee Details then invoke display method under the main method. Must display 5 different Employee Details.*/

class employee{
	static String companyName="Cisco";
	static int companyId=21331;

	int empid;
	String empName;
	double empsalary;
	int empAge;
	
	void display(){
		System.out.println("companyName:"+companyName);
		System.out.println("companyId:"+companyId);

		System.out.println("employee ID:"+empid);
		System.out.println("employee Name:"+empName);
		System.out.println("empsalary:"+empsalary);
		System.out.println("empAge:"+empAge);

}
public static void main(String args[]){
	employee e1 = new employee();
	e1.empid=101;
	e1.empName="Praveen";
	e1.empsalary=25000.00;
	e1.empAge=23;

 	e1.display();

	
	employee e2 = new employee();

	e2.empid=101;
	e2.empName="Venky";
	e2.empsalary=25000.00;
	e2.empAge=23;

 	e2.display();
}
}