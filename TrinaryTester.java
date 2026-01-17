import Trinary.*;
import TrinaryALU.*;
/*
 * TrinaryTester.java
 *
 * Created on July 22, 2004, 8:03 PM
 */

/**
 *
 * @author  Randy
 */
public class TrinaryTester
{
    
    /** Creates a new instance of TrinaryTester */
    public TrinaryTester()
    {
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        try
        {
            TrinaryCPU cpu=new TrinaryCPU();
            /*Thread cpuThread=new Thread(cpu);
            cpuThread.start();*/
            
            /*do{Thread.sleep(1);}while(true);*/
            
            MemoryChip mc=new MemoryChip(16,9,"Ram");
            AddressTryte t1=new AddressTryte("------");
            AddressTryte a=new AddressTryte("00000+");
/*
            TrinaryALU alu=new TrinaryALU();
            long a1=System.currentTimeMillis();
            double tmp=Math.pow(3.0,9.0);
            for(int k=0;k<(long)tmp;k++)
            {
                TryteStatus ts=alu.doOperation(t1,a,"add");
                t1=ts.getTryte();
                mc.writeTryte(k, t1);
            }
            System.out.println((System.currentTimeMillis()-a1)/1000);
            //mc.finalize();
            //mc=null;
            //mc=new MemoryChip(9,6,"Ram");
            
            a1=System.currentTimeMillis();
            tmp=Math.pow(3.0,9.0);
            for(int k=-9841;k<0;k++)
            {
                Tryte t2=mc.readTryte(k);
                //System.out.println(t2);
            }
            System.out.println((System.currentTimeMillis()-a1)/100);*/
            /*Tryte t[]=new Tryte[1594323];
            for(int j=0;j<1594323;j++)
            {
                t[j]=new Tryte();
                System.out.println(j);
                //java.lang.Thread.sleep(1);
            }
            do
            {
                java.lang.Thread.sleep(10);
            }while(true);
            
            //Tryte t=new Tryte();
            //t=new Tryte("00000+");
            //System.out.println(t);
            System.out.println(t.toUnbalanced());
            System.out.println("Trit size="+t.getTritSize());
            System.out.println("Tryte size="+t.getTryteSize());
            System.out.println("Bit equivalent="+t.getBitEquivalentSize());
            System.out.println("Byte equivalent="+t.getByteEquivalentSize());
            System.out.println("Bit storage size="+t.getBitStorageSize());
            System.out.println("Byte storage size="+t.getByteStorageSize());
            System.out.println("Max binary integer="+t.getBinaryMax());
            System.out.println("Max trinary integer="+t.getTrinaryMax());
            System.out.println("Trinary vs binary advantage="+t.getTrinaryMax()/t.getBinaryMax());
            TrinaryALU alu=new TrinaryALU();
            TryteStatus ts=alu.doOperation(t,"inv");
            System.out.println("inverse="+ts.getTryte());
            ts=alu.doOperation(t,"sup");
            System.out.println("shift up="+ts.getTryte());
            ts=alu.doOperation(t,"sdwn");
            System.out.println("shift down="+ts.getTryte());
            ts=alu.doOperation(t,"rup");
            System.out.println("rotate up="+ts.getTryte());
            ts=alu.doOperation(t,"rdwn");
            System.out.println("rotate down="+ts.getTryte());
            ts=alu.doOperation(t,"not");
            System.out.println("not="+ts.getTryte());
            
            Tryte t1=new Tryte("-++--000+");
            System.out.println(t1);
            ts=alu.doOperation(t,t1,"min");
            System.out.println("min="+ts.getTryte());
            ts=alu.doOperation(t,t1,"xmin");
            System.out.println("xmin="+ts.getTryte());
            ts=alu.doOperation(t,t1,"max");
            System.out.println("max="+ts.getTryte());
            ts=alu.doOperation(t,t1,"xmax");
            System.out.println("xmax="+ts.getTryte());
            ts=alu.doOperation(t,t1,"cntr");
            System.out.println("center="+ts.getTryte());
            ts=alu.doOperation(t,t1,"mag");
            System.out.println("magnitude="+ts.getTryte());
            */
            /*TrinaryALU alu=new TrinaryALU();
            Tryte t1=new Tryte("----");
            do
            {
                TryteStatus ts=alu.doOperation(t,t1,"add");
                t1=ts.getTryte();
                System.out.println(t1+"     "+t1.toDecimal());
                java.lang.Thread.sleep(1);
            }while(!t1.toString().equals("00000000000000000000000++++"));*/
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
