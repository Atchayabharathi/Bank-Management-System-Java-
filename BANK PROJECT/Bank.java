class Bank 
{
	private String bname,branch,isfc;
	
	Account[] acc;
	
	private Bank(String bname,String branch,String isfc){
		this.bname=bname;
		this.branch=branch;
		this.isfc=isfc;
	}
	
	public String getBname(){
		return bname;  
	}
	public String getBranch(){
		return branch;
	}
	public String getIsfc(){
		return isfc;
	}
	
	public static Bank getBank(String bname,String branch,String isfc){
		return new Bank(bname,branch,isfc);
	}
	
	public void detailsOfBank(){
		System.out.println("Bank name : "+ getBname());
		System.out.println("Bank branch : "+ getBranch());
		System.out.println("Bank isfc : "+ getIsfc());
		
	}
	
	public void totalSavageAcc(){
		int count=0;
		for(int i=0;i<acc.length;i++){
			if(acc[i].getType().equals("Saving Account")){
				count++;
			}
		}
		System.out.println(count);
	}
	
}
