package TrinaryALU;


import Trinary.*;

class TrinaryCenter
{
    private TrinaryCenter()
    {
    }
    
    public static TritStatus center(Trit valueA, Trit valueB)
    {
        //     0  +  -
        // 0   0  +  0
        // +   +  -  +
        // -   0  +  0
        
        if (valueA.toBalanced().equals("0"))
        {
            if (valueB.toBalanced().equals("0"))
            {
                return new TritStatus("0");
            }
            else if (valueB.toBalanced().equals("+"))
            {
                return new TritStatus("+");
            }
            else if(valueB.toBalanced().equals("-"))
            {
                return new TritStatus("0");
            }
            else
            {
            }
        }
        else if (valueA.toBalanced().equals("+"))
        {
            if (valueB.toBalanced().equals("0"))
            {
                return new TritStatus("+");
            }
            else if (valueB.toBalanced().equals("+"))
            {
                return new TritStatus("-");
            }
            else if(valueB.toBalanced().equals("-"))
            {
                return new TritStatus("+");
            }

            else
            {
            }
        }
        else if(valueA.toBalanced().equals("-"))
        {
            if (valueB.toBalanced().equals("0"))
            {
                return new TritStatus("0");
            }
            else if (valueB.toBalanced().equals("+"))
            {
                return new TritStatus("+");
            }
            else if(valueB.toBalanced().equals("-"))
            {
                return new TritStatus("0");
            }
            else
            {
            }
        }
        else
        {
        }
        return new TritStatus("0");
    }
}

