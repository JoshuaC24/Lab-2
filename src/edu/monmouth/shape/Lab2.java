package edu.monmouth.shape;

import java.io.PrintStream;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import edu.monmouth.shape.Rectangle;
import edu.monmouth.shape.Circle;


public class Lab2 {

	public static void main(String[] args) {
		// verify 1 cmd line arg is present
		
		if (args.length != Lab2Constants.REQUIRED_ARGS) {
			System.err.println("Incorrect number of command line arguments.");
			System.exit(Lab2Constants.ERROR_CODE);
		}
		
		
		// redirect stdout & stderr to smd line arg
		
		try {
            PrintStream output = new PrintStream(args[Lab2Constants.FILE_INDEX]);
            System.setOut(output);
            System.setErr(output);
        }
        catch (FileNotFoundException e) {
            System.err.println("Error opening output file");
            System.exit(Lab2Constants.ERROR_CODE);
        }
		
		
		
		Circle c1 = new Circle("c1", 100);
		Circle c2 = new Circle("c2", 2);
		Circle c3 = new Circle("c3", 30);
		Circle c4 = new Circle("c4", 408);
		Circle c5 = new Circle("c5", 5);
		Circle c6 = new Circle("c3", 5);
		Circle c7 = new Circle("c4", 8);
		Rectangle r1 = new Rectangle("r1", 10, 12);
		Rectangle r3 = new Rectangle("r3", 3, 3);
		Rectangle r4 = new Rectangle("r4", 4, 32);
		Rectangle r5 = new Rectangle("r5", 5, 1); 
		Rectangle r0 = new Rectangle("r0", 10, 12);
		Rectangle r2 = new Rectangle("r2", 2, 20);
		
		
		
		// create List that houses Circle objects
		
		List<Circle> circles = new LinkedList<Circle>();
		
		// insert Circle objects into List
		
		circles.add(c1);
		circles.add(c2);
		circles.add(c3);
		circles.add(c4);
		circles.add(c5);
		circles.add(c6);
		circles.add(c7);

		
		// iterate thru List 3 ways
		
		System.out.println("\nCircles Enhanced for loop: ");
		
		for (Circle c : circles) {
			System.out.println(c);
		}
		
		
		System.out.println("\nCircles Iterator w/ While Loop: ");
		
		Iterator<Circle> circleIterator = circles.iterator();
		
		while(circleIterator.hasNext()) {
			System.out.println(circleIterator.next());
		}
		
		
		System.out.println("\nCircles For Loop: ");
		
		for (int i = 0; i < circles.size(); i++) {
			System.out.println(circles.get(i));
		}
		
		
		
		
		
		
		
		// sort List
		
		Collections.sort(circles);
		
		// iterate thru List verifying Circle objects are in ascending order
		
		System.out.println("\nSorted circles: ");
		
		for (Circle c : circles) {
			System.out.println(c);
		}
		
		// create List that houses Rectangle objects
		
		List<Rectangle> rectangles = new LinkedList<Rectangle>();

		
		// insert Rectangle objects into List
		
		rectangles.add(r1);
		rectangles.add(r3);
		rectangles.add(r4);
		rectangles.add(r5);
		rectangles.add(r0);
		rectangles.add(r2);
		
		// iterate thru List 3 ways
		
		System.out.println("\nRectangles Enhanced for loop:");

        for (Rectangle r : rectangles) {
            System.out.println(r);
        }

        
        System.out.println("\nRectangles Iterator w/ While Loop: ");

        Iterator<Rectangle> rectangleIterator = rectangles.iterator();

        while (rectangleIterator.hasNext()) {
            System.out.println(rectangleIterator.next());
        }

        
        System.out.println("\nRectangles For Loop: ");

        for (int i = 0; i < rectangles.size(); i++) {
            System.out.println(rectangles.get(i));
        }
		
		
		// sort List
        
        Collections.sort(rectangles);
        
		// iterate thru List verifying Rectangle objects are in ascending order
        
        System.out.println("\nSorted Rectangles: ");
				
        for (Rectangle r : rectangles) {
            System.out.println(r);
        }
        
        
		Circle findThisCircle = new Circle("cx", 98);
		Rectangle findThisRectangle = new Rectangle("r4", 4, 4);
		
		// using binary search algo, search their respective Lists
		
		int circleResult = Collections.binarySearch(circles, findThisCircle);
        int rectangleResult = Collections.binarySearch(rectangles, findThisRectangle);
		
		
		// print out if they are found
        
        System.out.println("Binary Search Results: ");

        if (circleResult >= 0) {
            System.out.println("Circle was found");
        }
        else {
            System.out.println("Circle was not found");
        }

        if (rectangleResult >= 0) {
            System.out.println("Rectangle was found");
        }
        else {
            System.out.println("Rectangle was not found");
        }
    }
        
        
	
	
	

}
