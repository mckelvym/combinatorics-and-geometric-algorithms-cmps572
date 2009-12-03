package convexhullgui;

import java.util.LinkedList;

public class UpperLowerAlgorithm {

	static LinkedList <PointPair> InputPointsULAlg 	  = new LinkedList <PointPair>();
	static LinkedList <PointPair> InputPointsL 		  = new LinkedList <PointPair>();
	static LinkedList <PointPair> InputPointsU 	      = new LinkedList <PointPair>();
	static LinkedList <PointPair> OriginalInputPointsL= new LinkedList <PointPair>();
	static LinkedList <PointPair> OriginalInputPointsU= new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPoints          = new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPointsL         = new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPointsU         = new LinkedList <PointPair>();
	
	UpperLowerAlgorithm(){
	
//	InputPointsX = (LinkedList<PointPair>) ConvexHull.InputPoints.clone();	
	
	insertSortPairs();
		
	if(ConvexHull.InputPoints.size()>1)
		{splitUandL();}
	else if (ConvexHull.InputPoints.size()==1)
	{System.out.print(ConvexHull.InputPoints.getFirst().x +" " + ConvexHull.InputPoints.getFirst().y + "\n");
	 HullPoints.add(ConvexHull.InputPoints.get(0));
	 return;
	 }
	else
	{System.out.print("{}\n");	
	 return;
	 }
	
	initHulls();
	copyHulls();
	if(!InputPointsU.isEmpty())
		computeHullU();
	if(!InputPointsL.isEmpty())
		computeHullL();
	combineHulls();
	ConsolePrint();
	 
	}
	
	private static void insertSortPairs() {
		while(!ConvexHull.InputPoints.isEmpty()){
			InputPointsULAlg.add(ConvexHull.InputPoints.pop());
//			System.out.print("\n WOOP "+InputPointsX.getLast().x +" " + InputPointsX.getLast().y + "\n");
		}
		//ConvexHull.InputPoints.clear();
		
		while(!InputPointsULAlg.isEmpty()){
//		System.out.print("\n WOOP2 "+InputPointsX.getFirst().x +" " + InputPointsX.getFirst().y + "\n");	
		PointPair pointPair = InputPointsULAlg.pop();
		//		PointPair other = new PointPair(pointPair);
		// case of empty list, pointPair is first element, so insert
		if(ConvexHull.InputPoints.size() == 0)
		{
			ConvexHull.InputPoints.add(pointPair);
			//OriginalInputPoints.add(other);
			//return;
			//break;
		}
		
		// case of pointPair x value is larger than last element of list, insert it last
		else if (pointPair.x > ConvexHull.InputPoints.getLast().x)
		{
			ConvexHull.InputPoints.addLast(pointPair);
			//OriginalInputPoints.addLast(other);
			//return;
			//break;
		}
		
		// case of poitPair x value is smaller than first element of list, insert it first
		else if (pointPair.x < ConvexHull.InputPoints.getFirst().x)
		{
			ConvexHull.InputPoints.addFirst(pointPair);
			//OriginalInputPoints.addFirst(other);
			//return;
			//break;
		}
		
		// case of poitPair x value is equal first element of list, insert based on y
		else if (pointPair.x == ConvexHull.InputPoints.getFirst().x)
		{
			if(pointPair.y < ConvexHull.InputPoints.getFirst().y)
				ConvexHull.InputPoints.addFirst(pointPair);
			else
				ConvexHull.InputPoints.add(1,pointPair);	
			//OriginalInputPoints.addFirst(other);
			//return;
			//break;
		}
		
		// case of poitPair x value is equal last element of list, insert based on y
		else if (pointPair.x == ConvexHull.InputPoints.getLast().x)
		{
			
			if(pointPair.y > ConvexHull.InputPoints.getLast().y)
				ConvexHull.InputPoints.addLast(pointPair);
			else
				ConvexHull.InputPoints.add(ConvexHull.InputPoints.size()-2,pointPair);//(InputPoints.size()-2,pointPair);
				//InputPoints.add(InputPoints.size()-2,pointPair);	
			//OriginalInputPoints.addFirst(other);
			//indexer++;
			//return;
			//break;
		}
		
		// x value lies somewhere in the middle. find where, and insert
		else {
			  for(int i=0; i<ConvexHull.InputPoints.size(); i++)
			  {
				if (pointPair.x > ConvexHull.InputPoints.get(i).x && pointPair.x <= ConvexHull.InputPoints.get(i+1).x)
				{
					ConvexHull.InputPoints.add(i+1, pointPair);
					//OriginalInputPoints.add(i+1, other);
					//return;
					//break;
				}
			  }	
		}
		}	
	}
	
	private static void splitUandL() {
		
		PointPair LeftMost  = ConvexHull.InputPoints.removeFirst();
		PointPair RightMost = ConvexHull.InputPoints.removeLast();
		
		if(LeftMost.y<=RightMost.y)
		while(!ConvexHull.InputPoints.isEmpty()){
			if(whatSide(LeftMost, ConvexHull.InputPoints.getFirst(), RightMost)=="left")
				InputPointsU.add(ConvexHull.InputPoints.pop());
			else if(whatSide(LeftMost, ConvexHull.InputPoints.getFirst(), RightMost)=="right")
				InputPointsL.add(ConvexHull.InputPoints.pop());
			else
				InputPointsL.add(ConvexHull.InputPoints.pop());
		}
		if(LeftMost.y>RightMost.y)
			while(!ConvexHull.InputPoints.isEmpty()){
				if(whatSide(LeftMost, ConvexHull.InputPoints.getFirst(), RightMost)=="right")
					InputPointsU.add(ConvexHull.InputPoints.pop());
				else if(whatSide(LeftMost, ConvexHull.InputPoints.getFirst(), RightMost)=="left")
					InputPointsL.add(ConvexHull.InputPoints.pop());
				else
					InputPointsL.add(ConvexHull.InputPoints.pop());
			}
		
		InputPointsL.addFirst(LeftMost);
		InputPointsL.addLast (RightMost);
		InputPointsU.addFirst(LeftMost);
		InputPointsU.addLast (RightMost);
				
	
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
	 
	private void copyHulls() {
		for(int i = 0; i<InputPointsU.size();i++)			
			OriginalInputPointsU.add(InputPointsU.get(i));
		for(int i = 0; i<InputPointsL.size();i++)			
			OriginalInputPointsL.add(InputPointsL.get(i));
	}
		
	private static void initHulls() {
		
		HullPointsU.add(InputPointsU.pop());
		HullPointsU.add(InputPointsU.pop());
		HullPointsL.add(InputPointsL.pop());
		HullPointsL.add(InputPointsL.pop());
	}

	private static void computeHullL() {
//		String side=null;
		double determinant =0.0;
		LinkedList <PointPair> HullPointsCopy = new LinkedList<PointPair>();
		while(!InputPointsL.isEmpty()){
			HullPointsL.add(InputPointsL.pop());	
			HullPointsCopy.clear();
			for(int i = 0; i < HullPointsL.size()-2; i++)
			{
				HullPointsCopy.add(HullPointsL.get(i));
			}
			for(int i=HullPointsCopy.size()-1; i>=0; i--){
			determinant = getDeterminant(HullPointsL.get(HullPointsL.size()-1),
					 					 HullPointsL.get(HullPointsL.size()-2),
					 					 HullPointsCopy.get(i));
			if(determinant >= 0.0 
				|| 
			        ((HullPointsL.get(HullPointsL.size()-1).x == 
				      HullPointsL.get(HullPointsL.size()-3).x)			&&
				     (HullPointsL.get(HullPointsL.size()-1).x == 
				      HullPointsL.get(HullPointsL.size()-2).x)
				||
					((HullPointsL.get(HullPointsL.size()-1).y == 
					  HullPointsL.get(HullPointsL.size()-3).y)			&&
					 (HullPointsL.get(HullPointsL.size()-1).y == 
					  HullPointsL.get(HullPointsL.size()-2).y))))
				
			       {HullPointsL.remove(HullPointsL.size()-2);}
		 }
		}	
	}
	
	private static void computeHullU() {
//		String side=null;
		double determinant =0.0;
		LinkedList <PointPair> HullPointsCopy = new LinkedList<PointPair>();
		while(!InputPointsU.isEmpty()){
			HullPointsU.add(InputPointsU.pop());
			
			HullPointsCopy.clear();
			for(int i = 0; i < HullPointsU.size()-2; i++)
			{
				HullPointsCopy.add(HullPointsU.get(i));
			}
			for(int i=HullPointsCopy.size()-1; i>=0; i--){
			determinant = getDeterminant(HullPointsU.get(HullPointsU.size()-1),
					 					 HullPointsU.get(HullPointsU.size()-2),
					 					 HullPointsCopy.get(i));
			
			if(determinant <= 0.0 
			    || 
			        ((HullPointsU.get(HullPointsU.size()-1).x == 
				      HullPointsU.get(HullPointsU.size()-3).x)			&&
				     (HullPointsU.get(HullPointsU.size()-1).x == 
				      HullPointsU.get(HullPointsU.size()-2).x)
				||
					((HullPointsU.get(HullPointsU.size()-1).y == 
					  HullPointsU.get(HullPointsU.size()-3).y)			&&
					 (HullPointsU.get(HullPointsU.size()-1).y == 
					  HullPointsU.get(HullPointsU.size()-2).y))))
			{HullPointsU.remove(HullPointsU.size()-2);}
			}
		}
		
	}

	public static double getDeterminant(PointPair p1,PointPair p2, PointPair p3) {
		
	      return (p1.x * p2.y + p3.x * 
	    		  p1.y + p2.x * p3.y - 
	    		  p3.x * p2.y - p2.x * 
	    		  p1.y - p1.x * p3.y);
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
	}

	private void ConsolePrint() {
		for(int i=HullPoints.size()-1; i>0; i--)
		{
			System.out.print(HullPoints.get(i).x + " " +
							   HullPoints.get(i).y + "\n");
		}
		
	}
	
	private static void printHullSizes() {
		System.out.print("\n HullU "+HullPointsU.size()+
						 "\n HullL "+HullPointsL.size()+"\n");
	}
	
	 public static LinkedList<PointPair> GetTopSet(){
		 return OriginalInputPointsU;
	 }
	 
	 public static LinkedList<PointPair> GetBottomSet(){
		 return OriginalInputPointsL;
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
		 OuterPoints.add(HullPointsU.getFirst());
		 OuterPoints.add(HullPointsU.getLast());
		 return OuterPoints;
	 }
}
