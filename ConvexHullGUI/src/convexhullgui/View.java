package convexhullgui;

import java.util.LinkedList;
import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.graphics.GC;
import org.eclipse.swt.graphics.Transform;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.Listener;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.ui.part.ViewPart;

public class View extends ViewPart {
	public static final String ID = "ConvexHullGUI.view";
	protected double x;
	protected double y;
	ConvexHull ch;
	double scale =0;
	
	
	/**
	 * This is a callback that will allow us to create the viewer and initialize
	 * it.
	 */
	public void createPartControl(Composite parent) {
		
		Shell tmp;
		
		parent.setLayout(new GridLayout(1, false));
		{
			tmp = new Shell(Display.getCurrent().getActiveShell(), SWT.TITLE | SWT.BORDER | SWT.APPLICATION_MODAL);
			tmp.setSize(0, 0);
			tmp.open();
			FileDialog fileDialog = new FileDialog(tmp, SWT.OPEN);
//			Combo combo = new Combo (tmp, SWT.READ_ONLY);

//			while (!tmp.isDisposed ()) {
//				if (!display.readAndDispatch ()) display.sleep ();
			
			
			ch = new ConvexHull(fileDialog.open());
			
			{
				final Canvas canvas = new Canvas(parent, SWT.NONE);
				
				
//				
//				combo.setItems (new String [] {"A", "B", "C"});
//				combo.setSize (200, 200);
//						
				
				GridData gridData = new GridData(SWT.FILL, SWT.FILL, true, true, 1, 1);
				canvas.setLayoutData(gridData);
				canvas.setLayout(new GridLayout(1, false));
				
				canvas.addListener(SWT.Paint, new Listener(){

					@Override
					public void handleEvent(Event event) {
						GC gc = new GC(canvas);
						x = canvas.getSize().x;
						y = canvas.getSize().y;
						
						if(y>x)scale = (((x)/2)/ConvexHull.GetMaxABS());
						else   scale = (((y)/2)/ConvexHull.GetMaxABS());
						scale *= .9;
												
//						gc.drawLine(1, 1, x-1, 1);
//						gc.drawLine(1, 1, 1, y-1);
//						gc.drawLine(x-1, 1, x-1, y-1);
//						gc.drawLine(1, y-1, x-1, y-1);
						gc.setBackground(new Color(Display.getCurrent(), 0, 0, 0));
						gc.fillRectangle(0, 0, (int)(x+1), (int)(y+1));
						Transform t = new Transform(Display.getCurrent(), 1, 0, 0, -1, (int)(x/2), (int)(y/2));
						gc.setTransform(t);
						
						
						gc.setLineWidth(1);
						
//						System.out.println(ConvexHull.GetOuterPoints().size());
											
						gc.setForeground(new Color(Display.getCurrent(), 15,15,15));
						for(int i=1; i<1000; i+=1)
						{
							gc.drawLine((int)(i*scale),-(int)(y*scale), (int)(i*scale), (int)(y*scale));
							gc.drawLine(-(int)(i*scale),-(int)(y*scale), -(int)(i*scale), (int)(y*scale));
						}
						for(int i=1; i<1000; i+=1)
						{
							gc.drawLine(-(int)(x*scale), (int)(i*scale), (int)(x*scale),(int)(i*scale));
							gc.drawLine((int)(x*scale), -(int)(i*scale), -(int)(x*scale),-(int)(i*scale));
						}
						
						gc.setForeground(new Color(Display.getCurrent(), 45,45,45));
						for(int i=5; i<1000; i+=5)
						{
							gc.drawLine((int)(i*scale),-(int)(y*scale), (int)(i*scale), (int)(y*scale));
							gc.drawLine(-(int)(i*scale),-(int)(y*scale), -(int)(i*scale), (int)(y*scale));
						}
						for(int i=5; i<1000; i+=5)
						{
							gc.drawLine(-(int)(x*scale), (int)(i*scale), (int)(x*scale),(int)(i*scale));
							gc.drawLine((int)(x*scale), -(int)(i*scale), -(int)(x*scale),-(int)(i*scale));
						}
						
						
						gc.setForeground(new Color(Display.getCurrent(), 255, 255, 255));
						gc.drawLine(-(int)(x*scale/2), 0, (int)(x*scale/2),0);
						gc.drawLine(0,-(int)(y*scale/2), 0, (int)(y*scale/2));
						//gc.drawLine(0, 0, (int)(x*scale/2), 0);
						//gc.drawLine(0, 0, -(int)(x*scale/2), 0);
						gc.setForeground(new Color(Display.getCurrent(), 255, 255, 0));
						drawPoints(gc,UpperLowerAlgorithm.GetTopSet());
						gc.setForeground(new Color(Display.getCurrent(), 160, 32, 240));
						drawPoints(gc,UpperLowerAlgorithm.GetBottomSet());
						gc.setForeground(new Color(Display.getCurrent(), 0, 0, 255));
						drawHull(gc, UpperLowerAlgorithm.GetHull());
						gc.setForeground(new Color(Display.getCurrent(), 0, 0, 255));
						gc.drawLine((int) (UpperLowerAlgorithm.GetOuterPoints().get(0).x*scale),
									(int) (UpperLowerAlgorithm.GetOuterPoints().get(0).y*scale),
									(int) (UpperLowerAlgorithm.GetOuterPoints().get(1).x*scale),
									(int) (UpperLowerAlgorithm.GetOuterPoints().get(1).y*scale));
						gc.setForeground(new Color(Display.getCurrent(), 255, 255, 255));
						
//						
//						drawPoints(gc,ConvexHull.GetOriginalSet());
//						gc.setForeground(new Color(Display.getCurrent(), 255, 0, 0));
//						drawPointsHull(gc,ConvexHull.GetTopHull());
//						gc.setForeground(new Color(Display.getCurrent(), 0, 255, 0));
//						drawPointsHull(gc,ConvexHull.GetBottomHull());
//						gc.setForeground(new Color(Display.getCurrent(), 0, 0, 255));
						drawPointsHull(gc,UpperLowerAlgorithm.GetHull());
						gc.setForeground(new Color(Display.getCurrent(), 255, 255, 255));
					    gc.drawOval((int)(UpperLowerAlgorithm.GetOuterPoints().getFirst().x*scale-10), 
					    		    (int)(UpperLowerAlgorithm.GetOuterPoints().getFirst().y*scale-10), 
					    		    (int) (20), (int)(20));
					    						
					}

					private void drawHull(GC gc, LinkedList<PointPair> h) {
						int colorFactor = (int)(255/h.size());
						int red = 0;
						int green = 255;
						for(int i=h.size()-1; i>0; i--){
							
							gc.setForeground(new Color(Display.getCurrent(),red+=colorFactor, green-=colorFactor,0));
							gc.drawLine((int) (h.get(i-1).x*scale), 
									    (int) (h.get(i-1).y*scale), 
									    (int) (h.get(i).x*scale), 
									    (int) (h.get(i).y*scale));
//							while(Display.getCurrent().readAndDispatch());
//							try {
//								Display.getCurrent().getThread().sleep(1000);
//							} catch (InterruptedException e) {
//								// TODO Auto-generated catch block
//								e.printStackTrace();
//							}
						}
						
					}

					private void drawPoints(GC gc, LinkedList<PointPair> set) {						
						for(int i = 0; i < set.size(); i++){
						
							gc.drawOval((int) (set.get(i).x*scale)-1, 
									    (int) (set.get(i).y*scale)-1, 2,2);
							
							
						}
						
					}
					private void drawPointsHull(GC gc, LinkedList<PointPair> set) {
						int colorFactor = (int)(255/set.size());
						int red = 255;
						int green = 0;
						
//						for(int i = 0; i < set.size(); i++){
//							gc.setForeground(new Color(Display.getCurrent(), red-=colorFactor, green+=colorFactor,0));
//							gc.drawOval((int) (set.get(i).x*scale-2), 
//								        (int) (set.get(i).y*scale-2), 6,6);	
//						}		
						red = 255;
						green = 0;
						for(int i = 0; i < set.size(); i++){
							//gc.setBackground(new Color(Display.getCurrent(), 255, 255,255));
							gc.setBackground(new Color(Display.getCurrent(), red-=colorFactor, green+=colorFactor,0));
							gc.fillOval((int) (set.get(i).x*scale-2), 
								        (int) (set.get(i).y*scale-2), 6,6);	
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
