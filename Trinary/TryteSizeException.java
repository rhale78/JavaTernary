package Trinary;

/*
 * TryteSizeException.java
 *
 * Created on July 22, 2004, 7:51 PM
 */

/**
 *
 * @author  Randy
 */
public class TryteSizeException extends java.lang.Exception
{
    
    /**
     * Creates a new instance of <code>TryteSizeException</code> without detail message.
     */
    public TryteSizeException()
    {
    }
    
    
    /**
     * Constructs an instance of <code>TryteSizeException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public TryteSizeException(String msg)
    {
        super(msg);
    }
}
