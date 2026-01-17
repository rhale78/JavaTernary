package TrinaryALU;


import Trinary.*;

class TrinarySub
{
    private TrinarySub()
    {
    }
    
    public static TritStatus sub(Trit valueA, Trit valueB)
    {
        //Invert B
        //add A and Invert B
        
        TritStatus invertedBs=TrinaryInverter.invert(valueB);
        Trit invertedB=invertedBs.getTrit();
        TritALU alu=new TritALU();
        alu.setOp("add");
        return alu.doOperation(valueA,invertedB);
    }
}

