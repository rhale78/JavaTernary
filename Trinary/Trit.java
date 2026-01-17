package Trinary;

import java.lang.*;
import Trinary.BalanceConvert;


public class Trit implements Size, BalanceConvert
{
    private static boolean balanced=true;
    
    private boolean leftvalue=false;
    private boolean rightvalue=false;
    
    public Trit() throws TritValueInvalidException
    {
        set("0");
    }
    
    public Trit(String value) throws TritValueInvalidException
    {
        set(value);
    }
    
    public static void setBalanced(boolean balancedvalue)
    {
        balanced=balancedvalue;
    }
    
    public static boolean getBalanced()
    {
        return balanced;
    }
    
    public void set(String value) throws TritValueInvalidException
    {
        if(balanced)
        {
            if(value.equals("0")||value.equals("-")||value.equals("+"))
            {
                setValue(value);
            }
            else if (value.equals("1")||value.equals("2"))
            {
                try
                {
                    int to=Integer.parseInt(value);
                    if(to==1||to==0||to==2)
                    {
                        setValue(to);
                    }
                }
                catch(NumberFormatException e)
                {
                }
            }
            else
            {
                throw new TritValueInvalidException("Invalid value attempted="+value);
            }
        }
        else
        {
            try
            {
                int to=Integer.parseInt(value);
                if(to==1||to==0||to==2)
                {
                    setValue(to);
                }
                else if (value.equals("0")||value.equals("-")||value.equals("+"))
                {
                    setValue(value);
                }
                else
                {
                    throw new TritValueInvalidException("Invalid value attempted="+to);
                }
            }
            catch(NumberFormatException e)
            {
                e.printStackTrace();
            }
        }
    }
    
    public String get()
    {
        if(balanced==true)
        {
            return toBalanced();
        }
        else
        {
            return toUnbalanced();
        }
    }
    
    private void setValue(int value)
    {
        if(value==0)
        {
            setValue("0");
        }
        else if (value==1)
        {
            setValue("+");
        }
        else if (value==2)
        {
            setValue("-");
        }
    }
    
    private void setValue(String value)
    {
        value=value.trim();
        if(value.equals("-"))
        {
            leftvalue=true;
            rightvalue=false;
        }
        else if (value.equals("0"))
        {
            leftvalue=false;
            rightvalue=false;
        }
        else if (value.equals("+"))
        {
            leftvalue=false;
            rightvalue=true;
        }
    }
    
    public int getBitStorageSize()
    {
        return 2;
    }    
    
    public int getTritSize()
    {
        return 1;
    }

    public String toString()
    {
        return get();
    }
    
    public String toBalanced()
    {
        if(leftvalue==true&&rightvalue==false)
        {
            return "-";
        }
        if(leftvalue==false&&rightvalue==false)
        {
            return "0";
        }
        if(leftvalue==false&&rightvalue==true)
        {
            return "+";
        }
        return "";
    }
    
    public String toUnbalanced()
    {
        if(leftvalue==true&&rightvalue==false)
        {
            return "2";
        }
        if(leftvalue==false&&rightvalue==false)
        {
            return "0";
        }
        if(leftvalue==false&&rightvalue==true)
        {
            return "1";
        }
        return "";
    }
    
    public double getByteStorageSize()
    {
        return 1.0/8.0*getBitStorageSize();
    }
    
    public double getTryteSize()
    {
        return 1.0/DataTryte.getWordSize();
    }
    
    public double getBitEquivalentSize()
    {
        return (Math.log(3)/Math.log(2));
    }
    
    public double getByteEquivalentSize()
    {
        return 1.0/8.0*getBitEquivalentSize();
    }
    
    public double getBinaryMax()
    {
        return Math.pow(2.0, 1.0)-1.0;
    }
    
    public double getTrinaryMax()
    {
        return Math.pow(3.0, 1.0)-1.0;
    }
}
