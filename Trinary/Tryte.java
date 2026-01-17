/*
 * Tryte.java
 *
 * Created on September 4, 2004, 11:04 AM
 */

package Trinary;

/**
 *
 * @author  Randy
 */
public interface Tryte
{
    public int getBitStorageSize();
    public int getTritSize();
    public String toString();
    public String toBalanced();
    public String toUnbalanced();
    public double getByteStorageSize();
    public double getTryteSize();
    public double getBitEquivalentSize();
    public double getByteEquivalentSize();
    public double getBinaryMax();
    public double getTrinaryMax();
    public long toDecimal();
}
