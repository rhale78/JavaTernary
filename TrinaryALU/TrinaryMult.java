package TrinaryALU;


import Trinary.*;

class TrinaryMult
{
    private TrinaryMult()
    {
    }
    
    public static TritStatus mult(Trit valueA, Trit valueB)
    {
        if (valueA.toBalanced().equals("0"))
        {
            if (valueB.toBalanced().equals("0"))
            {
                return new TritStatus("");
            }
            else if (valueB.toBalanced().equals("+"))
            {
                return new TritStatus("");
            }
            else if(valueB.toBalanced().equals("-"))
            {
                return new TritStatus("");
            }
            else
            {
            }
        }
        else if (valueA.toBalanced().equals("+"))
        {
            if (valueB.toBalanced().equals("0"))
            {
                return new TritStatus("");
            }
            else if (valueB.toBalanced().equals("+"))
            {
                return new TritStatus("");
            }
            else if(valueB.toBalanced().equals("-"))
            {
                return new TritStatus("");
            }

            else
            {
            }
        }
        else if(valueA.toBalanced().equals("-"))
        {
            if (valueB.toBalanced().equals("0"))
            {
                return new TritStatus("");
            }
            else if (valueB.toBalanced().equals("+"))
            {
                return new TritStatus("");
            }
            else if(valueB.toBalanced().equals("-"))
            {
                return new TritStatus("");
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

