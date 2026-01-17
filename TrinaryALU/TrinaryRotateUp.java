package TrinaryALU;

import Trinary.*;

class TrinaryRotateUp
{
    private TrinaryRotateUp()
    {
    }
    
    public static TritStatus rotateUp(Trit value)
    {
        // 2 (-)  -  0
        // 0 (0)  -  +
        // 1 (+)  -  -

        if (value.toBalanced().equals("+"))
        {
            return new TritStatus("-","+");
        }
        else if (value.toBalanced().equals("0"))
        {
            return new TritStatus("+");
        }
        return new TritStatus("0");
    }
}




