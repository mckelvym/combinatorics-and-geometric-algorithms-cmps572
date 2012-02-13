package convexhullgui;

public class PointPair
{
	public int	y	= 0;
	public int	x	= 0;

	public PointPair(final int x, final int y)
	{
		this.x = x;
		this.y = y;
	}

	public PointPair(final PointPair another)
	{
		this.x = another.x;
		this.y = another.y;
	}

}
