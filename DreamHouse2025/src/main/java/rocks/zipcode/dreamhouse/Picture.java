package rocks.zipcode.dreamhouse;

/**
 * This class represents a simple picture. You can draw the picture using
 * the draw method. But wait, there's more: being an electronic picture, it
 * can be changed. You can set it to black-and-white display and back to
 * colors (only after it's been drawn, of course).
 *
 * This class was written as an early example for teaching Java with BlueJ.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 1.1  (24 May 2001)
 */
public class Picture
{
    private Square wall1;
    private Square window1;
    //private Triangle roof;
    private Circle sun;


    private Square wall2;
    private Square window2;
    //private Triangle roof;
    //private Circle sun;


    private Square wall3;
    private Square window3;
    //private Triangle roof;
    //private Circle sun;


    private Rectangle wall;
    


    /**
     * Constructor for objects of class Picture
     */
    public Picture()
    {
        // nothing to do... instance variables are automatically set to null
    }

    /**
     * Draw this picture.
     */
    public void draw()


    
    {
        wall1 = new Square();
        wall1.moveVertical(80);
        wall1.changeSize(100);
        wall1.makeVisible();

        window1 = new Square();
        window1.changeColor("white");
        window1.moveHorizontal(20);
        window1.moveVertical(100);
        window1.makeVisible();


        wall2 = new Square();
        wall2.moveVertical(80);
        wall2.moveHorizontal(100);
        wall2.changeSize(100);
        wall2.makeVisible();

        window2 = new Square();
        window2.changeColor("white");
        window2.moveHorizontal(120);
        window2.moveVertical(100);
        window2.makeVisible();


        wall3 = new Square();
        wall3.moveVertical(80);
        wall3.changeSize(100);
        wall3.makeVisible();
        
        window3 = new Square();
        window3.changeColor("white");
        window3.moveHorizontal(20);
        window3.moveVertical(100);
        window3.makeVisible();
        
        //roof = new Triangle();
        //roof.changeSize(50, 140);
        //roof.moveHorizontal(60);
        //roof.moveVertical(70);
        //roof.makeVisible();

        sun = new Circle();
        sun.changeColor("yellow");
        sun.moveHorizontal(180);
        sun.moveVertical(-10);
        sun.changeSize(60);
        sun.makeVisible();
    }

    /**
     * Change this picture to black/white display
     */
    public void setBlackAndWhite()
    {
        if(wall1 != null)   // only if it's painted already...
        {
            wall1.changeColor("black");
            window1.changeColor("white");
            //roof.changeColor("black");
            //sun.changeColor("black");
        }
    }

    /**
     * Change this picture to use color display
     */
    public void setColor()
    {
        if(wall1 != null)   // only if it's painted already...
        {
            wall1.changeColor("red");
            window1.changeColor("black");
            //roof.changeColor("green");
            //sun.changeColor("yellow");
        }
    }

}
