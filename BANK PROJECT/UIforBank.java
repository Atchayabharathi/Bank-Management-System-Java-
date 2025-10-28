class UIforBank
{
	public static void main(String[] args) 
	{
		Account a1=Account.getAccRef("Atchaya","Saving Account",976534568,4000);
		Account a2=Account.getAccRef("tabrez","Deposit Account",976523423,500);
		Account a3=Account.getAccRef("harshini","Saving Account",976534567,2300);
		
		Bank b1=Bank.getBank("HDFC","vadapalani","HIFER13456768");
		Account[] acc=new Account[3];
		acc[0]=a1;
		acc[1]=a2;
		acc[2]=a3;
		b1.acc=acc;
		System.out.println("*************Account  Information**********");
		
		for(int i=0;i<acc.length;i++){
				b1.detailsOfBank();
				acc[i].detailsOfAccount();
				System.out.println("**************************");
		}
		
		b1.totalSavageAcc();
	}
}
