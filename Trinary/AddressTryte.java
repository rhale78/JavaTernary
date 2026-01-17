package Trinary;

import Trinary.BalanceConvert;

public class AddressTryte implements Size, BalanceConvert, Tryte
{
    private static boolean balanced=true;
    
    private static int wordsize=9;
    
    private Trit tritArray[];
    
    public AddressTryte() throws TritValueInvalidException
    {
        initTritArray();
    }
    
    public AddressTryte(String value) throws TryteSizeException, TritValueInvalidException
    {
        initTritArray();
        
        value=value.trim();
        int valuelength=value.length();
        if(valuelength>wordsize)
        {
            throw new TryteSizeException("Maximum size="+wordsize+" attempted size="+valuelength);
        }
        
        for(int j=0;j<wordsize;j++)
        {
            if(j>valuelength-1)
            {
                tritArray[j]=new Trit("0");
            }
            else
            {
                char ch=value.charAt(valuelength-j-1);
                tritArray[j]=new Trit(ch+"");
            }
        }
    }
    
    private void initTritArray() throws TritValueInvalidException
    {
        tritArray=new Trit[wordsize];
        
        for(int j=0;j<wordsize;j++)
        {
            tritArray[j]=new Trit();
        }
    }
    
    public static void setBalanced(boolean balancedvalue)
    {
        balanced=balancedvalue;
        Trit.setBalanced(balanced);
    }
    
    public static boolean getBalanaced()
    {
        return balanced;
    }
    
    public static void setWordSize(int size) throws TryteSizeException
    {
        if(wordsize<1)
        {
            throw new TryteSizeException("Word size cannot be less than 1");
        }
        wordsize=size;
    }
    
    public static int getWordSize()
    {
        return wordsize;
    }
    
    public int getBitStorageSize()
    {
        Trit trit=null;
        try
        {
            trit=new Trit();
        }
        catch(Exception e)
        {
        }
        return wordsize*trit.getBitStorageSize();
    }
    
    public int getTritSize()
    {
        Trit trit=null;
        try
        {
            trit=new Trit();
        }
        catch(Exception e)
        {
        }
        return wordsize*trit.getTritSize();
    }
    
    public String toString()
    {
        String tmp="";
        for(int j=0;j<wordsize;j++)
        {
            tmp=tritArray[j].toString()+tmp;
        }
        return tmp;
    }
    
    public String toBalanced()
    {
        String tmp="";
        for(int j=0;j<wordsize;j++)
        {
            tmp=tritArray[j].toBalanced()+tmp;
        }
        return tmp;
    }
    
    public String toUnbalanced()
    {
        String tmp="";
        for(int j=0;j<wordsize;j++)
        {
            tmp=tritArray[j].toUnbalanced()+tmp;
        }
        return tmp;
    }
    
    public double getByteStorageSize()
    {
        Trit trit=null;
        try
        {
            trit=new Trit();
        }
        catch(Exception e)
        {
        }
        return trit.getByteStorageSize()*(double)wordsize;
    }
    
    public double getTryteSize()
    {
        return 1;
    }
    
    public double getBitEquivalentSize()
    {
        Trit trit=null;
        
        try
        {
            trit=new Trit();
        }
        catch(Exception e)
        {
        }
        return (double)(trit.getBitEquivalentSize()*(double)wordsize);
    }
    
    public double getByteEquivalentSize()
    {
        Trit trit=null;
        try
        {
            trit=new Trit();
        }
        catch(Exception e)
        {
        }
        return (double)(trit.getByteEquivalentSize()*(double)wordsize);
    }
    
    public double getBinaryMax()
    {
        return Math.pow(2.0, wordsize)-1.0;
    }
    
    public double getTrinaryMax()
    {
        return Math.pow(3.0,wordsize)-1.0;
    }   
    
    public long toDecimal()
    {
        double total=0.0;
        double interim=0.0;
        for(double j=(double)wordsize;j>0.0;j--)
        {
            int position=wordsize-(int)j;
            if(tritArray[position].toBalanced().equals("0"))
            {
                interim=0.0;
            }
            else if (tritArray[position].toBalanced().equals("+"))
            {
                interim=Math.pow(3.0,position);
            }
            else if (tritArray[position].toBalanced().equals("-"))
            {
                interim=-Math.pow(3.0,position);
            }
            total=total+interim;
        }
        return (long)total;
    }
}
