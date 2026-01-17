package TrinaryALU;


import Trinary.*;

class TrinaryAdd
{
    private TrinaryAdd()
    {
    }
    
    public static TritStatus add(Trit valueA, Trit valueB)
    {
        // Sum
        //     -  0  +
        // -   +  -  0
        // 0   -  0  +
        // +   0  +  -

        // Carry
        //     -  0  +
        // -   -  0  0
        // 0   0  0  0
        // +   0  0  +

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
                return new TritStatus("-");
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
                return new TritStatus("-","+");
            }
            else if(valueB.toBalanced().equals("-"))
            {
                return new TritStatus("0");
            }

            else
            {
            }
        }
        else if(valueA.toBalanced().equals("-"))
        {
            if (valueB.toBalanced().equals("0"))
            {
                return new TritStatus("-");
            }
            else if (valueB.toBalanced().equals("+"))
            {
                return new TritStatus("0");
            }
            else if(valueB.toBalanced().equals("-"))
            {
                return new TritStatus("+","-");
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

