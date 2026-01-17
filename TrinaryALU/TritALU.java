package TrinaryALU;

import Trinary.*;

public class TritALU
{
    private TritALU first;
    private TritALU last;
    
    private TritALU next;
    private TritALU prev;
    
    private Trit carryOut;
    private Trit carryIn;
    
    private Trit value;
    
    private Trit inputA;
    private Trit inputB;
    
    private boolean invertA;
    private boolean invertB;
    
    static private String op;
    
    private Trit overUnderFlag;     //overflow(+)/underflow(-)
    
    TritALU()
    {
    }

    public void setNextALU(TritALU next)
    {
        this.next=next;
    }
    
    public void setPreviousALU(TritALU previous)
    {
        this.prev=previous;
    }
    
    public void setFirstALU(TritALU first)
    {
        this.first=first;
    }
    
    public void setLastALU(TritALU last)
    {
        this.last=last;
    }
    
    static public void setOp(String oper)
    {
        op=oper;
    }

    public TritStatus doOperation(Trit valueA, Trit valueB)
    {
        if(op.equals("min"))
        {
            return TrinaryMin.min(valueA,valueB);
        }
        if(op.equals("xmin"))
        {
            return TrinaryXMin.xmin(valueA,valueB);
        }
        if(op.equals("max"))
        {
            return TrinaryMax.max(valueA,valueB);
        }
        if(op.equals("xmax"))
        {
            return TrinaryXMax.xmax(valueA,valueB);
        }
        if(op.equals("cntr"))
        {
            return TrinaryCenter.center(valueA,valueB);
        }
        if(op.equals("mag"))
        {
            return TrinaryMagnitude.mag(valueA,valueB);
        }
        return advancedOperation(valueA,valueB);
    }
    
    public TritStatus doOperation(Trit valueA)
    {
        if(op.equals("inv"))
        {
            return TrinaryInverter.invert(valueA);
        }
        if(op.equals("sup"))
        {
            return TrinaryShiftUp.shiftUp(valueA);
        }
        if(op.equals("sdwn"))
        {
            return TrinaryShiftDown.shiftDown(valueA);
        }
        if(op.equals("rup"))
        {
            return TrinaryRotateUp.rotateUp(valueA);
        }
        if(op.equals("rdwn"))
        {
            return TrinaryRotateDown.rotateDown(valueA);
        }
        if(op.equals("not"))
        {
            return TrinaryNot.not(valueA);
        }

        if(op.equals("rlft"))
        {
            carryOut=valueA;
            valueA=carryIn;
            return new TritStatus(valueA);
        }
        if(op.equals("rrght"))
        {
            carryIn=valueA;
            valueA=carryOut;
            return new TritStatus(valueA);

        }
        if(op.equals("slft"))
        {
            carryOut=valueA;
            valueA=carryIn;
            return new TritStatus(valueA);
        }
        if(op.equals("srght"))
        {
            carryOut=valueA;
            valueA=carryIn;
            return new TritStatus(valueA);
        }

        return null;
    }

    private TritStatus advancedOperation(Trit valueA, Trit valueB)
    {
        if(op.equals("add"))
        {
            TritStatus ts1=null;
            if(carryIn!=null)
            {
                ts1=TrinaryAdd.add(carryIn,valueA);
                //System.out.println(carryIn+"    "+ts1.getTrit()+"   "+ts1.getStatus());
            }
            else
            {
                ts1=new TritStatus(valueA);
            }
            TritStatus ts2=TrinaryAdd.add(ts1.getTrit(),valueB);
            //System.out.println(ts2.getTrit()+"  "+ts2.getStatus());
            TritStatus ts3=TrinaryAdd.add(ts1.getStatus(),ts2.getStatus());     //add carries
            if(prev!=null)
            {
                prev.carryIn=ts3.getTrit();
            }
            else
            {
                overUnderFlag=ts3.getTrit();
            }
            return ts2;
        }
        
        if(op.equals("sub"))
        {
            Trit invertB=TrinaryInverter.invert(valueB).getTrit();
            TritStatus ts1=null;

            if(carryIn!=null)
            {
                ts1=TrinaryAdd.add(carryIn,valueA);
                //System.out.println(carryIn+"    "+ts1.getTrit()+"   "+ts1.getStatus());
            }
            else
            {
                ts1=new TritStatus(valueA);
            }
            TritStatus ts2=TrinaryAdd.add(ts1.getTrit(),invertB);
            //System.out.println(ts2.getTrit()+"  "+ts2.getStatus());
            TritStatus ts3=TrinaryAdd.add(ts1.getStatus(),ts2.getStatus());     //add carries
            if(prev!=null)
            {
                prev.carryIn=ts3.getTrit();
            }
            else
            {
                overUnderFlag=ts3.getTrit();
            }
            return ts2;
            
        }

        if(op.equals("mul"))
        {
            return TrinaryMult.mult(valueA,valueB);
        }
        if(op.equals("div"))
        {
            return TrinaryDiv.div(valueA,valueB);
        }
        return null;
    }
}
