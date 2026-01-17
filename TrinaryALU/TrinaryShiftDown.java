package TrinaryALU;

import Trinary.*;

class TrinaryShiftDown
{
    private TrinaryShiftDown()
    {
    }
    
    public static TritStatus shiftDown(Trit value)
    {
        // 2 (-)  -  -
        // 0 (0)  -  -
        // 1 (+)  -  0

        if (value.toBalanced().equals("+"))
        {
            return new TritStatus("0");
        }
        else if (value.toBalanced().equals("0"))
        {
            return new TritStatus("-");
        }
        return new TritStatus("-","-");
    }
}




