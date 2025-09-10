public class HarshadNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=36;
		int temp=num;
		int sum=0;
		while(num>0) {
			int digit=num%10;
			sum+=digit;
			num=num/10;	
		}
		if(temp%sum==0) {
			System.out.println("harshad number");
		}
		else {
			System.out.println("Not a harshad number");
		}
	
	}

}
