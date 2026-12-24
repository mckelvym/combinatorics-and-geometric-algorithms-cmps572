# Combinatorics and Geometric Algorithms (CMPS 572) Class Projects

## About

Class projects and files for Combinatorics and Geometric Algorithms (CMPS 572) in the Fall of 2009.

## Context

The project is ConvexHullGUI. It finds the convex hull of a set of points and draws it. It is an Eclipse Rich Client Platform (RCP) application in Java, for Eclipse 3.5 and Java 1.6. It uses SWT to draw.

| Folder | Content |
|---|---|
| [ConvexHullGUI](ConvexHullGUI) | The project at the end of the course (December 2009) |
| [export](export) | The Mac OS X build of the December version, exported from Eclipse |
| [ConvexHullGUI-2012](ConvexHullGUI-2012) | A 2012 rework of the October 2009 version |

The git history also has the October 2009 version of `ConvexHullGUI`.

## ConvexHullGUI

At start, the program opens a file dialog. Select a points file. The program reads the points, calculates the convex hull, and draws the points and the hull on a grid.

The points file has one point on each line: x and y, separated by a space. The values can be decimal. For example, from the `points` file in the export:

```
4 5
3 10
-10 10
2 38.3
```

[UpperLowerAlgorithm.java](ConvexHullGUI/src/convexhullgui/UpperLowerAlgorithm.java) calculates the hull:

1. Sort the points by x.
2. Use the leftmost and rightmost points as the two ends. Put each other point in the upper set or the lower set, from its side of the line between the two ends.
3. Calculate the upper hull and the lower hull. A determinant gives the direction of each turn.
4. Combine the two hulls.

The window draws the upper set in yellow, the lower set in purple, and the hull with lines that change from green to red.

Known limitations:

- [GrahamScanAlgorithm.java](ConvexHullGUI/src/convexhullgui/GrahamScanAlgorithm.java) is not complete, and the program does not use it. `computeAngle` always returns 2.
- [DivideAndConquerAlgorithm.java](ConvexHullGUI/src/convexhullgui/DivideAndConquerAlgorithm.java) is an empty class.
- [inputfile](ConvexHullGUI/inputfile) uses the October format: integers, separated by a comma. The December version cannot read it.

## export

[ConvexHullGUI.zip](export/ConvexHullGUI.zip) contains `ConvexHullGUI.app`, the Eclipse 3.5 plug-ins it uses, and a sample `points` file. The app and the SWT native libraries are 32-bit (i386 and PowerPC) builds. They ran on Mac OS X with Java 6 in 2009. They do not run on current macOS.

## ConvexHullGUI-2012

This folder is the October 2009 version, reformatted in 2012. It does not read a points file: six fixed points are in the code. It does not have the December classes.

## Build

[build.sh](build.sh) compiles a project with a current JDK (Java 8 or later). It uses the Eclipse 3.5 libraries from `export/ConvexHullGUI.zip`:

```sh
./build.sh                      # ConvexHullGUI, into build/ConvexHullGUI/classes
./build.sh ConvexHullGUI-2012   # the 2012 rework
```

Both projects compiled with OpenJDK 17 in 2026. The script does not run the program, because the SWT native libraries in the export are 32-bit. To run the program, import the project into an Eclipse IDE with the Plug-in Development Environment and run it as an Eclipse application. This was not tested in 2026.
