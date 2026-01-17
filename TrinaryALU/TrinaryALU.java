package TrinaryALU;

import Trinary.*;

public class TrinaryALU
{
    static int wordSize=DataTryte.getWordSize();
    
    private TritALU alu[];
    
    public TrinaryALU()
    {
        alu=new TritALU[wordSize];
        
        for(int j=0;j<wordSize;j++)
        {
            alu[j]=new TritALU();
        }
        
        for(int j=0;j<wordSize;j++)
        {
            if(j==0)
            {
                alu[j].setNextALU(alu[j+1]);
            }
            else if(j==wordSize-1)
            {
                alu[j].setPreviousALU(alu[j-1]);
            }
            else
            {
                alu[j].setNextALU(alu[j+1]);
                alu[j].setPreviousALU(alu[j-1]);
            }
        }
    }
    
    public TryteStatus doOperation(Tryte valueA, Tryte valueB, String op)
    {
        TritALU.setOp(op);
        return performOperation(valueA, valueB, op);
    }
    
    public TryteStatus doOperation(Tryte valueA, String op)
    {
        TritALU.setOp(op);
        return performOperation(valueA, op);
    }
    
    private TryteStatus performOperation(Tryte valueA, Tryte valueB, String op)
    {
        if(op.equals("min"))
        {
            return executeSimpleOperation(valueA,valueB);
        }
        if(op.equals("xmin"))
        {
            return executeSimpleOperation(valueA,valueB);
        }
        if(op.equals("max"))
        {
            return executeSimpleOperation(valueA,valueB);
        }
        if(op.equals("xmax"))
        {
            return executeSimpleOperation(valueA,valueB);
        }
        if(op.equals("cntr"))
        {
            return executeSimpleOperation(valueA,valueB);
        }
        if(op.equals("mag"))
        {
            return executeSimpleOperation(valueA,valueB);
        }
        if(op.equals("add"))
        {
            return executeSimpleOperation(valueA,valueB);
        }
        if(op.equals("sub"))
        {
            return executeSimpleOperation(valueA,valueB);
        }
        if(op.equals("lt"))
        {
            TryteStatus st=executeComparisonOperation(valueA,valueB);
            if(st.getStatus().toBalanced().equals("-"))
            {
                return new TryteStatus("0","+");
            }
            else
            {
                return new TryteStatus("0","0");
            }   
        }
        if(op.equals("gt"))
        {
            TryteStatus st=executeComparisonOperation(valueA,valueB);
            if(st.getStatus().toBalanced().equals("+"))
            {
                return new TryteStatus("0","+");
            }
            else
            {
                return new TryteStatus("0","0");
            }   
        }
        if(op.equals("eq"))
        {
            TryteStatus st=executeComparisonOperation(valueA,valueB);
            if(st.getStatus().toBalanced().equals("0"))
            {
                return new TryteStatus("0","+");
            }
            else
            {
                return new TryteStatus("0","0");
            }   
        }
        
        if(op.equals("rlft"))
        {
            return executeLeftComplexOperation(valueA,valueB);
        }
        if(op.equals("rrght"))
        {
            return executeRightComplexOperation(valueA,valueB);
        }
        if(op.equals("slft"))
        {
            return executeLeftComplexOperation(valueA,valueB);
        }
        if(op.equals("srght"))
        {
            return executeRightComplexOperation(valueA,valueB);
        }
        return null;
    }
    
    private TryteStatus performOperation(Tryte valueA, String op)
    {
        //Simple Operations include any that do not transfer from trit to trit and
        //carries, overflow, etc don't matter
        if(op.equals("inv"))
        {
            return executeSimpleOperation(valueA);
        }
        if(op.equals("sup"))
        {
            return executeSimpleOperation(valueA);
        }
        if(op.equals("sdwn"))
        {
            return executeSimpleOperation(valueA);
        }
        if(op.equals("rup"))
        {
            return executeSimpleOperation(valueA);
        }
        if(op.equals("rdwn"))
        {
            return executeSimpleOperation(valueA);
        }
        if(op.equals("not"))
        {
            return executeSimpleOperation(valueA);
        }
        if(op.equals("rlft"))
        {
            return executeLeftComplexOperation(valueA);
        }
        if(op.equals("rrght"))
        {
            return executeRightComplexOperation(valueA);
        }
        if(op.equals("slft"))
        {
            return executeLeftComplexOperation(valueA);
        }
        if(op.equals("srght"))
        {
            return executeRightComplexOperation(valueA);
        }

        return null;
    }
    
    private TryteStatus executeSimpleOperation(Tryte valueA)
    {
        String tmp=new String();
        TritStatus ts=null;
        for(int j=0;j<wordSize;j++)
        {
            String trit=valueA.toBalanced().charAt(j)+"";
            try
            {
                ts=alu[j].doOperation(new Trit(trit));
                tmp=tmp+ts.getTrit();
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        try
        {
            return new TryteStatus(new DataTryte(tmp),ts.getStatus());
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    private TryteStatus executeSimpleOperation(Tryte valueA, Tryte valueB)
    {
        String tmp=new String();
        TritStatus ts=null;
        for(int j=wordSize-1;j>=0;j--)
        {
            String tritA=valueA.toBalanced().charAt(j)+"";
            String tritB=valueB.toBalanced().charAt(j)+"";
            try
            {
                ts=alu[j].doOperation(new Trit(tritA), new Trit(tritB));
                tmp=ts.getTrit()+tmp;
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        try
        {
            return new TryteStatus(new DataTryte(tmp),ts.getStatus());
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    private TryteStatus executeLeftComplexOperation(Tryte valueA)
    {
        String tmp=new String();
        TritStatus ts=null;
        for(int j=wordSize-1;j>=0;j--)
        {
            String tritA=valueA.toBalanced().charAt(j)+"";
            try
            {
                ts=alu[j].doOperation(new Trit(tritA));
                tmp=ts.getTrit()+tmp;
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        try
        {
            return new TryteStatus(new DataTryte(tmp),ts.getStatus());
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }
    
    private TryteStatus executeRightComplexOperation(Tryte valueA)
    {
        String tmp=new String();
        TritStatus ts=null;
        for(int j=0;j<wordSize;j++)
        {
            String tritA=valueA.toBalanced().charAt(j)+"";
            try
            {
                ts=alu[j].doOperation(new Trit(tritA));
                tmp=ts.getTrit()+tmp;
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        try
        {
            return new TryteStatus(new DataTryte(tmp),ts.getStatus());
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    
    private TryteStatus executeLeftComplexOperation(Tryte valueA, Tryte valueB)
    {
        String tmp=new String();
        TritStatus ts=null;
        for(int j=wordSize-1;j>=0;j--)
        {
            String tritA=valueA.toBalanced().charAt(j)+"";
            String tritB=valueB.toBalanced().charAt(j)+"";
            try
            {
                ts=alu[j].doOperation(new Trit(tritA), new Trit(tritB));
                tmp=ts.getTrit()+tmp;
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        try
        {
            return new TryteStatus(new DataTryte(tmp),ts.getStatus());
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }
    
    private TryteStatus executeRightComplexOperation(Tryte valueA, Tryte valueB)
    {
        String tmp=new String();
        TritStatus ts=null;
        for(int j=0;j<wordSize;j++)
        {
            String tritA=valueA.toBalanced().charAt(j)+"";
            String tritB=valueB.toBalanced().charAt(j)+"";
            try
            {
                ts=alu[j].doOperation(new Trit(tritA), new Trit(tritB));
                tmp=ts.getTrit()+tmp;
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        try
        {
            return new TryteStatus(new DataTryte(tmp),ts.getStatus());
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    private TryteStatus executeComparisonOperation(Tryte valueA, Tryte valueB)
    {
        TritStatus ts=null;
        for(int j=0;j<wordSize;j++)
        {
            String tritA=valueA.toBalanced().charAt(j)+"";
            String tritB=valueB.toBalanced().charAt(j)+"";

            TritALU.setOp("mag");
            try
            {
                ts=alu[j].doOperation(new Trit(tritA),new Trit(tritB));
                Trit tr=ts.getTrit();
                String trit=tr.toBalanced();
                if(trit.equals("+"))
                {
                    return new TryteStatus("0","+");
                }
                else if (trit.equals("-"))
                {
                    return new TryteStatus("0","-");
                }
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        try
        {
            return new TryteStatus("0");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return new TryteStatus("0");
    }
}


