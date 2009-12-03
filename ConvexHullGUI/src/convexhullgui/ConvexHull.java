package convexhullgui;
import java.io.*;
import java.util.*;


public class ConvexHull {

	static LinkedList <PointPair> InputPoints 		  = new LinkedList <PointPair>();
	
	static double maxABS =0;
	static int indexer=1;
	
	public ConvexHull(String path) {
		
		BufferedReader in;
	    try { 
			in = new BufferedReader(new FileReader(path));
		
			String str;
			while((str = in.readLine()) != null)
			{
				StringTokenizer tokens = new StringTokenizer(str, " ");
				if(tokens.hasMoreTokens())
				InputPoints.add(new PointPair(Double.parseDouble(tokens.nextToken()),
					                     	 Double.parseDouble(tokens.nextToken())));
				
			}
		

			for(int i = 0; i <InputPoints.size(); i++)
			{

				if(Math.abs(InputPoints.get(i).x) > maxABS)
					{maxABS = Math.abs(InputPoints.get(i).x);
					 
					}
				if(Math.abs(InputPoints.get(i).y) > maxABS)
					{
					maxABS = Math.abs(InputPoints.get(i).y);
					}
			}
			
//		GrahamScanAlgorithm gh = new GrahamScanAlgorithm();
		UpperLowerAlgorithm ch = new UpperLowerAlgorithm();
		
		} catch (IOException e) {	e.printStackTrace();} 
	}


	 
	 
	 public static double GetMaxABS(){
		 return maxABS;
	 }
	 
	 
}
