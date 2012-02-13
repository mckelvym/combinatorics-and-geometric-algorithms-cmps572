package convexhullgui;

import java.util.LinkedList;

public class ConvexHull
{

	static LinkedList<PointPair>	OriginalInputPoints	= new LinkedList<PointPair>();
	static LinkedList<PointPair>	InputPoints			= new LinkedList<PointPair>();
	static LinkedList<PointPair>	InputPointsL		= new LinkedList<PointPair>();
	static LinkedList<PointPair>	InputPointsU		= new LinkedList<PointPair>();
	static LinkedList<PointPair>	HullPoints			= new LinkedList<PointPair>();
	static LinkedList<PointPair>	HullPointsL			= new LinkedList<PointPair>();
	static LinkedList<PointPair>	HullPointsU			= new LinkedList<PointPair>();
	static double					maxABS				= 0;

	private static void combineHulls()
	{
		HullPointsL.removeLast();
		int index = 0;
		while (index < HullPointsU.size())
		{
			HullPoints.add(HullPointsU.get(index));
			index++;
		}
		index = 0;
		while (index < HullPointsL.size())
		{
			HullPoints.add(HullPointsL.get(HullPointsL.size() - ++index));

		}

		index = 0;
		PointPair hullPoints = new PointPair(0, 0);
		// System.out.print( "\nCONVEX HULL OUTPUT { ");
		while (index < HullPoints.size())
		{
			hullPoints = HullPoints.get(index);
			System.out.print("{" + hullPoints.x + "," + hullPoints.y + "}");
			index++;
		}
		// System.out.print(" }\n\n");
		System.out.print("\n");
	}

	private static void computeHullL()
	{
		double determinant = 0.0;
		while (!InputPointsL.isEmpty())
		{
			HullPointsL.add(InputPointsL.pop());
			determinant = getDeterminant(
					HullPointsL.get(HullPointsL.size() - 1),
					HullPointsL.get(HullPointsL.size() - 2),
					HullPointsL.get(HullPointsL.size() - 3));
			if (determinant >= 0.0)
			{
				HullPointsL.remove(HullPointsL.size() - 2);
			}
		}

	}

	private static void computeHullU()
	{
		double determinant = 0.0;
		while (!InputPointsU.isEmpty())
		{
			HullPointsU.add(InputPointsU.pop());
			determinant = getDeterminant(
					HullPointsU.get(HullPointsU.size() - 1),
					HullPointsU.get(HullPointsU.size() - 2),
					HullPointsU.get(HullPointsU.size() - 3));
			if (determinant <= 0.0)
			{
				HullPointsU.remove(HullPointsU.size() - 2);
			}
		}

	}

	public static LinkedList<PointPair> GetBottomHull()
	{
		return HullPointsL;
	}

	public static LinkedList<PointPair> GetBottomSet()
	{
		return InputPointsL;
	}

	public static double getDeterminant(final PointPair p1, final PointPair p2,
			final PointPair p3)
	{

		return p1.x * p2.y + p3.x * p1.y + p2.x * p3.y - p3.x * p2.y - p2.x
				* p1.y - p1.x * p3.y;
	}

	public static LinkedList<PointPair> GetHull()
	{
		return HullPoints;
	}

	public static double GetMaxABS()
	{
		return maxABS;
	}

	public static LinkedList<PointPair> GetOriginalSet()
	{
		return OriginalInputPoints;
	}

	public static LinkedList<PointPair> GetOuterPoints()
	{
		final LinkedList<PointPair> OuterPoints = new LinkedList<PointPair>();
		OuterPoints.add(OriginalInputPoints.getFirst());
		OuterPoints.add(OriginalInputPoints.getLast());
		return OuterPoints;
	}

	public static LinkedList<PointPair> GetTopHull()
	{
		return HullPointsU;
	}

	public static LinkedList<PointPair> GetTopSet()
	{
		return InputPointsU;
	}

	private static void initHulls()
	{

		HullPointsU.add(InputPointsU.pop());
		HullPointsU.add(InputPointsU.pop());
		HullPointsL.add(InputPointsL.pop());
		HullPointsL.add(InputPointsL.pop());
	}

	private static void insertSortPair(final PointPair pointPair)
	{
		new PointPair(pointPair);
		// case of empty list, pointPair is first element, so insert
		if (InputPoints.size() == 0)
		{
			InputPoints.add(pointPair);
			// OriginalInputPoints.add(other);
			return;
		}

		// case of pointPair x value is larger than last element of list, insert
		// it last
		else if (pointPair.x >= InputPoints.getLast().x)
		{
			InputPoints.addLast(pointPair);
			// OriginalInputPoints.addLast(other);
			return;
		}

		// case of poitPair x value is smaller than first element of list,
		// insert it first
		else if (pointPair.x <= InputPoints.getFirst().x)
		{
			InputPoints.addFirst(pointPair);
			// OriginalInputPoints.addFirst(other);
			return;
		}

		// x value lies somewhere in the middle. find where, and insert
		else
		{
			for (int i = 0; i < InputPoints.size(); i++)
			{
				if (pointPair.x > InputPoints.get(i).x
						&& pointPair.x <= InputPoints.get(i + 1).x)
				{
					InputPoints.add(i + 1, pointPair);
					// OriginalInputPoints.add(i+1, other);
					return;
				}
			}
		}
	}

	private static void printHullSizes()
	{
		System.out.print("\n HullU " + HullPointsU.size() + "\n HullL "
				+ HullPointsL.size() + "\n");
	}

	public static void printPoints()
	{
		System.out.print("\nINPUT       POINTS { ");
		for (int i = 0; i < InputPoints.size(); i++)
		{
			System.out.print("{" + InputPoints.get(i).x + ","
					+ InputPoints.get(i).y + "}");
		}
		System.out.print(" }\n");
	}

	private static void splitUandL()
	{

		final PointPair LeftMost = InputPoints.removeFirst();
		final PointPair RightMost = InputPoints.removeLast();

		if (LeftMost.y <= RightMost.y)
		{
			while (!InputPoints.isEmpty())
			{
				if (whatSide(LeftMost, InputPoints.getFirst(), RightMost) == "left")
				{
					InputPointsU.add(InputPoints.pop());
				}
				else if (whatSide(LeftMost, InputPoints.getFirst(), RightMost) == "right")
				{
					InputPointsL.add(InputPoints.pop());
				}
				else
				{
					InputPointsL.add(InputPoints.pop());
				}
			}
		}
		if (LeftMost.y > RightMost.y)
		{
			while (!InputPoints.isEmpty())
			{
				if (whatSide(LeftMost, InputPoints.getFirst(), RightMost) == "right")
				{
					InputPointsU.add(InputPoints.pop());
				}
				else if (whatSide(LeftMost, InputPoints.getFirst(), RightMost) == "left")
				{
					InputPointsL.add(InputPoints.pop());
				}
				else
				{
					InputPointsL.add(InputPoints.pop());
				}
			}
		}

		InputPointsL.addFirst(LeftMost);
		InputPointsL.addLast(RightMost);
		InputPointsU.addFirst(LeftMost);
		InputPointsU.addLast(RightMost);

	}

	public static String whatSide(final PointPair old, final PointPair middle,
			final PointPair newest)
	{
		final double x0 = middle.x;
		final double y0 = middle.y;
		final double x1 = old.x;
		final double y1 = old.y;
		final double x2 = newest.x;
		final double y2 = newest.y;
		final double x = (y0 - y1) * (x2 - x1) / (y2 - y1) + x1;

		if (x < x0)
		{
			return "right";
		}
		else if (x > x0)
		{
			return "left";
		}
		else
		{
			return "on";
		}
	}

	public ConvexHull(final String path)
	{

		try
		{
			// in = new BufferedReader(new FileReader(path));

			insertSortPair(new PointPair(-5, -5));
			insertSortPair(new PointPair(5, -5));
			insertSortPair(new PointPair(-5, 5));
			insertSortPair(new PointPair(5, 5));
			insertSortPair(new PointPair(-8, -5));
			insertSortPair(new PointPair(-2, 0));

			// printPoints();

			System.out.print("\n VALRUS \n");
			for (int i = 0; i < InputPoints.size(); i++)
			{
				OriginalInputPoints.add(new PointPair(InputPoints.get(i)));
				if (Math.abs(InputPoints.get(i).x) > maxABS)
				{
					maxABS = Math.abs(InputPoints.get(i).x);

				}
				if (Math.abs(InputPoints.get(i).y) > maxABS)
				{
					maxABS = Math.abs(InputPoints.get(i).y);
				}
				System.out.print("\n TOBY \n");

			}
			if (InputPoints.size() > 1)
			{
				splitUandL();
			}
			else if (InputPoints.size() == 1)
			{
				System.out.print("{" + InputPoints.getFirst().x + ","
						+ InputPoints.getFirst().y + "}\n");
				return;
			}
			else
			{
				System.out.print("{}\n");
				return;
			}
			initHulls();
			if (!InputPointsU.isEmpty())
			{
				computeHullU();
			}
			if (!InputPointsL.isEmpty())
			{
				computeHullL();
			}
			combineHulls();

		}
		catch (final Exception e)
		{
			e.printStackTrace();
		}
	}
}
