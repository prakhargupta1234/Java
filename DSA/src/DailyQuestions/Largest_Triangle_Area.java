package DailyQuestions;

public class Largest_Triangle_Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	   public static double Largest_Triangle_Area(int[][] arr) {
			double ans = 0;
			for (int i = 0; i < arr.length; i++) {
				for (int j = i + 1; j < arr.length; j++) {
					for (int k = j + 1; k < arr.length; k++) {

						double x1 = arr[i][0];
						double y1 = arr[i][1];

						double x2 = arr[j][0];
						double y2 = arr[j][1];

						double x3 = arr[k][0];
						double y3 = arr[k][1];
						
						double a=Math.sqrt(Math.pow((x1-x2), 2)+Math.pow((y1-y2), 2));
						double b=Math.sqrt(Math.pow((x2-x3), 2)+Math.pow((y2-y3), 2));
						double c=Math.sqrt(Math.pow((x3-x1), 2)+Math.pow((y3-y1), 2));
						double s= (a+b+c)*.5;
						double area=0;
						double temp =(s*(s-a)*(s-b)*(s-c));
	                    if(temp>0){
	                        area= Math.sqrt(temp);
	                    }
						ans= Math.max(area, ans);
					}
				}
			}
			
			return ans;
		}
}
