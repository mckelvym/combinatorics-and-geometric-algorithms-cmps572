package convexhullgui;

import java.util.LinkedList;

public class GrahamScanAlgorithm {
	
	static LinkedList <PointPair> InputPointsGSAlg 	  = new LinkedList <PointPair>();
	static LinkedList <PointPair> InitPoints	      = new LinkedList <PointPair>();
	static LinkedList <PointPair> SortedPointsAngles  = new LinkedList <PointPair>();
	static LinkedList <PointPair> InputPointsU 	      = new LinkedList <PointPair>();
	static LinkedList <PointPair> OriginalInputPointsL= new LinkedList <PointPair>();
	static LinkedList <PointPair> OriginalInputPointsU= new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPoints          = new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPointsL         = new LinkedList <PointPair>();
	static LinkedList <PointPair> HullPointsU         = new LinkedList <PointPair>();
	static PointPair startPoint = new PointPair(0,0);
	
	GrahamScanAlgorithm(){
	
		copyInputPoints();
		loadFirstPoint();
		insertSortPairsbyPolarAngle();
		printPairs();
	}
	
	private void loadFirstPoint() {
//		System.out.println(InputPointsGSAlg.size());
		PointPair pointPair = InputPointsGSAlg.pop();
		for(int i = 1 ; i < InputPointsGSAlg.size(); i++)
		{
			if(InputPointsGSAlg.get(i).y < pointPair.y)
			{
				InputPointsGSAlg.addLast(pointPair);
				pointPair = InputPointsGSAlg.remove(i);
			}
			else if(InputPointsGSAlg.get(i).y == pointPair.y)
			{
				if( InputPointsGSAlg.get(i).x < pointPair.x )
				{
					InputPointsGSAlg.addLast(pointPair);
					pointPair = InputPointsGSAlg.remove(i);
				}	
			}
		}
//		SortedPoints.addFirst(pointPair);
		startPoint = pointPair;
//		System.out.println(InputPointsGSAlg.size());
		System.out.println("first point: "+pointPair.x + " " + pointPair.y);
	}

	private void copyInputPoints() {
		for(int i = 0; i< ConvexHull.InputPoints.size(); i++)
		{
			InputPointsGSAlg.add(ConvexHull.InputPoints.get(i));
			InitPoints.add(ConvexHull.InputPoints.get(i));
		}
	}

	private void printPairs() {
		System.out.print("\n");
		System.out.print("---------------\n");
		System.out.print("  Graham Scan  \n");
		System.out.print("---------------");
		for(int i =0; i < InitPoints.size(); i++)
			System.out.print("\n x = "+ InitPoints.get(i).x +" y = "+InitPoints.get(i).y);
		System.out.print("\n");
	}

	public static void insertSortPairsbyPolarAngle(){
		 
		while(!InitPoints.isEmpty())
		{
//			System.out.println(InputPointsGSAlg.size());
			PointPair pointPair = InputPointsGSAlg.pop();
			pointPair.angle = computeAngle(startPoint, pointPair);
			for(int i = 1; i < InitPoints.size(); i++)
			{
				if(pointPair.angle<InitPoints.get(i).angle)
					SortedPointsAngles.addFirst(pointPair);
				else
					SortedPointsAngles.addLast(pointPair);
			}
		}
		
	}

	public static double computeAngle(PointPair start, PointPair newPoint){
		return 2;
	}
	
}
