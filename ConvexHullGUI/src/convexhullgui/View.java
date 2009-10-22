package convexhullgui;

import java.io.File;
import java.util.LinkedList;

import org.eclipse.jface.viewers.IStructuredContentProvider;
import org.eclipse.jface.viewers.ITableLabelProvider;
import org.eclipse.jface.viewers.LabelProvider;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.Viewer;
import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.graphics.GC;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Transform;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.Listener;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.ui.ISharedImages;
import org.eclipse.ui.PlatformUI;
import org.eclipse.ui.part.ViewPart;

public class View extends ViewPart {
	public static final String ID = "ConvexHullGUI.view";
	protected int x;
	protected int y;
	ConvexHull ch;
	double scale =0;													
	
	/**
	 * This is a callback that will allow us to create the viewer and initialize
	 * it.
	 */
	public void createPartControl(Composite parent) {
		Shell tmp;
		System.out.println(new File(".").getAbsolutePath());
		parent.setLayout(new GridLayout(1, false));
		{
			tmp = new Shell(Display.getCurrent().getActiveShell(), SWT.TITLE | SWT.BORDER | SWT.APPLICATION_MODAL);
			tmp.setSize(0, 0);
			tmp.open();
			FileDialog fileDialog = new FileDialog(tmp, SWT.OPEN);
			
			
			ch = new ConvexHull(fileDialog.open());
			
			{
				final Canvas canvas = new Canvas(parent, SWT.NONE);
				
				GridData gridData = new GridData(SWT.FILL, SWT.FILL, true, true, 1, 1);
				canvas.setLayoutData(gridData);
				canvas.setLayout(new GridLayout(1, false));
				canvas.addListener(SWT.Paint, new Listener(){

					

					@Override
					public void handleEvent(Event event) {
						GC gc = new GC(canvas);
						x = canvas.getSize().x;
						y = canvas.getSize().y;
						System.out.println("BLAH");
						if(y>x)scale = ((x/2)/ConvexHull.GetMaxABS());
						else   scale = ((y/2)/ConvexHull.GetMaxABS());
						System.out.println(scale);
						
//						gc.drawLine(1, 1, x-1, 1);
//						gc.drawLine(1, 1, 1, y-1);
//						gc.drawLine(x-1, 1, x-1, y-1);
//						gc.drawLine(1, y-1, x-1, y-1);
						gc.setBackground(new Color(Display.getCurrent(), 0, 0, 0));
						gc.fillRectangle(0, 0, x, y);
						Transform t = new Transform(Display.getCurrent(), 1, 0, 0, -1, x/2, y/2);
						gc.setTransform(t);
						
						
						gc.setLineWidth(1);
						
//						System.out.println(ConvexHull.GetOuterPoints().size());
						gc.setForeground(new Color(Display.getCurrent(), 0, 0, 255));
						drawHull(gc, ConvexHull.GetHull());
						gc.setForeground(new Color(Display.getCurrent(), 255, 255, 255));
						gc.drawLine((int) (ConvexHull.GetOuterPoints().get(0).x*scale),
								(int) (ConvexHull.GetOuterPoints().get(0).y*scale),
								(int) (ConvexHull.GetOuterPoints().get(1).x*scale),
								(int) (ConvexHull.GetOuterPoints().get(1).y*scale));
						System.out.println(ConvexHull.GetOriginalSet().size());
						drawPoints(gc,ConvexHull.GetOriginalSet());
						gc.setForeground(new Color(Display.getCurrent(), 255, 0, 0));
						drawPoints(gc,ConvexHull.GetTopHull());
						gc.setForeground(new Color(Display.getCurrent(), 0, 255, 0));
						drawPoints(gc,ConvexHull.GetBottomHull());
//						gc.setForeground(new Color(Display.getCurrent(), 0, 0, 255));
//						drawPoints(gc,ConvexHull.GetHull());
					    
						
					}

					private void drawHull(GC gc, LinkedList<PointPair> h) {
						
						
						for(int i=0; i<h.size()-1; i++){
							gc.drawLine((int) (h.get(i).x*scale), 
									    (int) (h.get(i).y*scale), 
									    (int) (h.get(i+1).x*scale), 
									    (int) (h.get(i+1).y*scale));
						}
						
					}

					private void drawPoints(GC gc, LinkedList<PointPair> set) {
						for(int i = 0; i < set.size(); i++){
							System.out.println("Drawing: " 
									+ set.get(i).x + ", " + set.get(i).y);
							gc.drawOval((int) (set.get(i).x*scale), 
									    (int) (set.get(i).y*scale), 2,2);
							
						}
						
					}
					
				});
			}
			
		}
		tmp.dispose();
	}

	/**
	 * Passing the focus request to the viewer's control.
	 */
	public void setFocus() {
	
	}
}