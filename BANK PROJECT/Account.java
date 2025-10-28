class Account
{
	private String Acc_holder_name,type;
	private long acc_no;
	private double balance;
	
	private Account(String Acc_holder_name,String type,long acc_no,double balance){
		this.Acc_holder_name=Acc_holder_name;
		this.type=type;
		this.acc_no=acc_no;
		this.balance=balance;
	}
	
	public String getAccHolderName(){
		return Acc_holder_name;
	}
	public String getType(){
		return type;
	}
	public long getAccNo(){
		return acc_no;
	}
	public double getBalance(){
		return balance;
	}
	public static Account getAccRef(String Acc_holder_name,String type,long acc_no,double balance){
		return new Account(Acc_holder_name,type,acc_no,balance);
	}
	public void detailsOfAccount(){
		System.out.println("Account holder Name :"+ getAccHolderName());
		System.out.println("Account Type :"+ getType());
		System.out.println("Account number:"+ getAccNo());
		System.out.println("Account balance :"+ getBalance());
		
	}
}
