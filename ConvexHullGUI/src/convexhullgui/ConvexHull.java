package convexhullgui;
import java.io.*;
import java.util.*;


public class ConvexHull {

	static LinkedList <PointPair> OriginalInputPoints = new LinkedList <PointPair>();
	static LinkedList <PointPair> InputPoints 		  = new LinkedList <PointPair>();
	static LinkedList <PointPair> InputPointsL 		  = new LinkedList <PointPair>();
	static LinkedList <PointPair> InputPointsU 	      = new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPoints          = new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPointsL         = new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPointsU         = new LinkedList <PointPair>();
	static double maxABS =0;
	
	public ConvexHull(String path) {
		
		BufferedReader in;
	    try { 
			in = new BufferedReader(new FileReader(path));
		
			//input points, sorting them as we go
			String str;
			while((str = in.readLine()) != null)
			{
				StringTokenizer tokens = new StringTokenizer(str, ",");
				if(tokens.hasMoreTokens())
				insertSortPair(new PointPair(Integer.parseInt(tokens.nextToken()),
					                     	 Integer.parseInt(tokens.nextToken())));
			}
		
			
//			printPoints();
		
			System.out.print("\n VALRUS \n");
			for(int i = 0; i <InputPoints.size(); i++)
			{
				OriginalInputPoints.add(new PointPair(InputPoints.get(i)));
				if(Math.abs(InputPoints.get(i).x) > maxABS)
					{maxABS = Math.abs(InputPoints.get(i).x);
					 
					}
				if(Math.abs(InputPoints.get(i).y) > maxABS)
					{
					maxABS = Math.abs(InputPoints.get(i).y);
					}
				System.out.print("\n TOBY \n");
				
			}
			if(InputPoints.size()>1)
				{splitUandL();}
			else if (InputPoints.size()==1)
				{System.out.print("{" + InputPoints.getFirst().x +"," + InputPoints.getFirst().y + "}\n");
				 return;
				 }
			else
				{System.out.print("{}\n");	
				 return;
				 }
			initHulls();
			if(!InputPointsU.isEmpty())
				computeHullU();
			if(!InputPointsL.isEmpty())
				computeHullL();
			combineHulls();
			
		} catch (IOException e) {	e.printStackTrace();} 
	}

	private static void printHullSizes() {
		System.out.print("\n HullU "+HullPointsU.size()+
						 "\n HullL "+HullPointsL.size()+"\n");
	}

	private static void combineHulls() {
		HullPointsL.removeLast();
		int index = 0;
		while(index < HullPointsU.size())
			{
			 HullPoints.add(HullPointsU.get(index));
			 index++;
			}
		index = 0;
		while(index < HullPointsL.size())
			{
			 HullPoints.add(HullPointsL.get(HullPointsL.size()-++index));
			 
			}
		
		index=0;
		PointPair hullPoints = new PointPair(0,0);
//		System.out.print( "\nCONVEX HULL OUTPUT { ");
		while(index < HullPoints.size()){
			hullPoints = HullPoints.get(index);
			System.out.print( "{" + hullPoints.x + "," + hullPoints.y + "}");
			index++;
		}
//		System.out.print(" }\n\n");
		System.out.print("\n");
	}

	private static void computeHullU() {
		String side=null;
		double determinant =0.0;
		while(!InputPointsU.isEmpty()){
			HullPointsU.add(InputPointsU.pop());
			determinant = getDeterminant(HullPointsU.get(HullPointsU.size()-1),
											 HullPointsU.get(HullPointsU.size()-2),
											 HullPointsU.get(HullPointsU.size()-3));
			if(determinant <= 0.0){HullPointsU.remove(HullPointsU.size()-2);}
		}
		
	}

	private static void computeHullL() {
		String side=null;
		double determinant =0.0;
		while(!InputPointsL.isEmpty()){
			HullPointsL.add(InputPointsL.pop());	
			determinant = getDeterminant(HullPointsL.get(HullPointsL.size()-1),
					 						 HullPointsL.get(HullPointsL.size()-2),
					 						 HullPointsL.get(HullPointsL.size()-3));
			if(determinant >= 0.0){HullPointsL.remove(HullPointsL.size()-2);}
		}
		
	}
	private static void initHulls() {
		
		HullPointsU.add(InputPointsU.pop());
		HullPointsU.add(InputPointsU.pop());
		HullPointsL.add(InputPointsL.pop());
		HullPointsL.add(InputPointsL.pop());
	}

	private static void splitUandL() {
		
		PointPair LeftMost  = InputPoints.removeFirst();
		PointPair RightMost = InputPoints.removeLast();
		
		if(LeftMost.y<=RightMost.y)
		while(!InputPoints.isEmpty()){
			if(whatSide(LeftMost, InputPoints.getFirst(), RightMost)=="left")
				InputPointsU.add(InputPoints.pop());
			else if(whatSide(LeftMost, InputPoints.getFirst(), RightMost)=="right")
				InputPointsL.add(InputPoints.pop());
			else
				InputPointsL.add(InputPoints.pop());
		}
		if(LeftMost.y>RightMost.y)
			while(!InputPoints.isEmpty()){
				if(whatSide(LeftMost, InputPoints.getFirst(), RightMost)=="right")
					InputPointsU.add(InputPoints.pop());
				else if(whatSide(LeftMost, InputPoints.getFirst(), RightMost)=="left")
					InputPointsL.add(InputPoints.pop());
				else
					InputPointsL.add(InputPoints.pop());
			}
		
		InputPointsL.addFirst(LeftMost);
		InputPointsL.addLast (RightMost);
		InputPointsU.addFirst(LeftMost);
		InputPointsU.addLast (RightMost);
				
	}


	private static void insertSortPair(PointPair pointPair) {
		PointPair other = new PointPair(pointPair);
		// case of empty list, pointPair is first element, so insert
		if(InputPoints.size() == 0)
		{
			InputPoints.add(pointPair);
			//OriginalInputPoints.add(other);
			return;
		}
		
		// case of pointPair x value is larger than last element of list, insert it last
		else if (pointPair.x >= InputPoints.getLast().x)
		{
			InputPoints.addLast(pointPair);
			//OriginalInputPoints.addLast(other);
			return;
		}
		
		// case of poitPair x value is smaller than first element of list, insert it first
		else if (pointPair.x <= InputPoints.getFirst().x)
		{
			InputPoints.addFirst(pointPair);
			//OriginalInputPoints.addFirst(other);
			return;
		}
		
		// x value lies somewhere in the middle. find where, and insert
		else {
			  for(int i=0; i<InputPoints.size(); i++)
			  {
				if (pointPair.x > InputPoints.get(i).x && pointPair.x <= InputPoints.get(i+1).x)
				{
					InputPoints.add(i+1, pointPair);
					//OriginalInputPoints.add(i+1, other);
					return;
				}
			  }	
		}
	}
	
	public static double getDeterminant(PointPair p1,PointPair p2, PointPair p3) {
		
	      return (p1.x * p2.y + p3.x * 
	    		  p1.y + p2.x * p3.y - 
	    		  p3.x * p2.y - p2.x * 
	    		  p1.y - p1.x * p3.y);
	   } 
	
	
	public static void printPoints(){
		System.out.print("\nINPUT       POINTS { ");
		for(int i = 0; i<InputPoints.size(); i++)	
		    System.out.print("{"+InputPoints.get(i).x + ","+InputPoints.get(i).y + "}");
		System.out.print(" }\n");
	}

	 public static String whatSide(PointPair old, PointPair middle, PointPair newest){
		 double x0 = middle.x;		double y0 = middle.y;
		 double x1 = old.x;		    double y1 = old.y;
		 double x2 = newest.x;		double y2 = newest.y;
		 double  x = (y0-y1)*(x2-x1)/((y2-y1)) + x1;

		 if (x < x0 ) return "right";
		 else if (x  > x0 ) return "left";
		 else return "on";
	 }	 
	 
	 public static LinkedList<PointPair> GetOriginalSet(){
		 return OriginalInputPoints;
	 }
	 
	 public static LinkedList<PointPair> GetTopSet(){
		 return InputPointsU;
	 }
	 
	 public static LinkedList<PointPair> GetBottomSet(){
		 return InputPointsL;
	 }
	 
	 public static LinkedList<PointPair> GetTopHull(){
		 return HullPointsU;
	 }
	 
	 public static LinkedList<PointPair> GetBottomHull(){
		 return HullPointsL;
	 }
	 
	 public static LinkedList<PointPair> GetHull(){
		 return HullPoints;
	 }
	 
	 public static LinkedList<PointPair> GetOuterPoints(){
		 LinkedList <PointPair> OuterPoints = new LinkedList <PointPair>();
		 OuterPoints.add(OriginalInputPoints.getFirst());
		 OuterPoints.add(OriginalInputPoints.getLast());
		 return OuterPoints;
	 }
	 
	 public static double GetMaxABS(){
		 return maxABS;
	 }
}
