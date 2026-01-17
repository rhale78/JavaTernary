package TrinaryALU;

import Trinary.*;

class TrinaryShiftUp
{
    private TrinaryShiftUp()
    {
    }
    
    public static TritStatus shiftUp(Trit value)
    {
        // 2 (-)  -  0
        // 0 (0)  -  +
        // 1 (+)  -  +
        
        if (value.toBalanced().equals("-"))
        {
            return new TritStatus("0");
        }
        else if (value.toBalanced().equals("0"))
        {
            return new TritStatus("+");
        }
        return new TritStatus("+","+");
    }
}




