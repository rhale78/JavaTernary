package TrinaryALU;

import Trinary.*;

class TrinaryNot
{
    private TrinaryNot()
    {
    }
    
    public static TritStatus not(Trit value)
    {
        // 2 (-)  -  0
        // 0 (0)  -  +
        // 1 (+)  -  0

        if (value.toBalanced().equals("-"))
        {
            return new TritStatus("0");
        }
        else if (value.toBalanced().equals("+"))
        {
            return new TritStatus("0");
        }
        return new TritStatus("+");
    }
}
