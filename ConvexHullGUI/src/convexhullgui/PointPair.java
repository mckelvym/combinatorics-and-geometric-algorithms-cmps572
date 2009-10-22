package convexhullgui;

public class PointPair   {
	   public int y = 0;
	   public int x = 0;
	   
	   public PointPair(int x, int y)
	   {
	   	this.x = x;
	   	this.y = y;
	   }

	   public PointPair(PointPair another){
		   this.x = another.x;
		   this.y = another.y;
	   }
	

}
