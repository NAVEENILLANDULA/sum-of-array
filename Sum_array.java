public class Sum_array {
	
	public static void main(String[] args) {
		int a[]= {3,6,8,9,6	,7};
		
		int sum=0;
		
		for(int i=0;i<a.length;i++) {
			sum+=a[i];
		}
		System.out.println("sum of a array:"+sum);
		
		
		//Even sum
		int even_sum=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				even_sum+=a[i];
			}
		}
		System.out.println("sum of even elements:"+even_sum);
		
		//even index position sum
		
		int evenIndexSum=0;
		for(int i=0;i<a.length;i++) {
			if(i%2==0) {
				evenIndexSum+=a[i];
			}
		}
		System.out.println("sum of even index positions:"+ evenIndexSum);
	}

}
