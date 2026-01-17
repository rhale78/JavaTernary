import Trinary.*;
import TrinaryALU.*;

import java.util.*;

class TrinaryCPU implements Runnable
{
    MemoryChip ram;
    MemoryChip rom;
    MemoryChip video;

    RegisterSet registers;
    
    TrinaryALU alu;
    
    Stack stack;
    
    BinaryClock clock;
    Thread clockThread;
    
    int tmp;
    TrinaryCPU()
    {
        ram=new MemoryChip(12,6,"ram");
        rom=new MemoryChip(12,6,"rom");
        video=new MemoryChip(12,6,"vid");
        /*
        registers=new RegisterSet();
        
        alu=new TrinaryALU();
        
        stack=new Stack();
        
        clock=new BinaryClock();
        
        clockThread=new Thread(clock);
        clockThread.start();*/
    }
    
    public void run()
    {
        /*clock.setRunning(true);
        do
        {
            if(clock.isRunning())
            {
                if(clock.isCleared()==true)
                {
                    clock.setCleared(false);
                    fetchInstruction();
                    executeInstruction();
                    Thread.yield();
                }
            }
        }while(true);*/
    }    

    private void fetchInstruction()
    {
        System.out.println("Fetch");
    }
    
    private void executeInstruction()
    {
        System.out.println("Execute");
    }
}
