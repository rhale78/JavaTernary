package TrinaryALU;

import Trinary.*;

class TrinaryInverter
{
    private TrinaryInverter()
    {
    }
    
    public static TritStatus invert(Trit value)
    {
        // 2 (-)  -  +
        // 0 (0)  -  0
        // 1 (+)  -  -
        
        if (value.toBalanced().equals("+"))
        {
            return new TritStatus("-");
        }
        else if (value.toBalanced().equals("-"))
        {
            return new TritStatus("+");
        }
        return new TritStatus("0");
    }
}


