public class Main {
	
	public static void main(String[] args) {
		
		int arr[]= {3,9,8,9,5,10,4,6};
		
		int Even_sum=0;
		int odd_sum=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				Even_sum+=arr[i];
			}
			else {
				odd_sum+=arr[i];
			}
		}
		System.out.println(Even_sum);
		System.out.println(odd_sum);
		
		if(Even_sum > odd_sum) {
			int max=arr[0];
			for(int i=0;i<arr.length;i++) {
				if(arr[i]>max) {
				max=arr[i];
				}
			}
			System.out.println("maximun element of array:" + max);
		}
		
		else if (odd_sum>Even_sum) {
			int min=arr[0];
			for(int i=0;i<arr.length;i++) {
				if(arr[i]<min) {
				
				min=arr[i];
				}
			}
			
			for(int j=1;j<=min;j++) {
				if(min%j==0) {
					System.out.println(j);
				}
			}
		}
		
		else {
			int count =0;
			for(int i=1;i<=Even_sum;i++) {
				if(Even_sum%i==0) {
					count++;
				}
			}
			if(count==2) {
				System.out.println("prime number");
			}
			else {
				System.out.println("not a prime number");
			}
			
		}
		
	}

}
