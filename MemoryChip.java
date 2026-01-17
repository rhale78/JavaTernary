import Trinary.*;
import TrinaryALU.*;
import java.io.*;

public class MemoryChip
{
    static final String writeMode="rwd";
    
    static String memoryDirectory="C:\\Trinary Simulator\\";
    static int chipIndex=0;
    
    int addressSize;
    int tryteSize;

    String filename;
    String type;
    
    RandomAccessFile memFile;
    
    MemoryChip()
    {
        this(9,6,"Ram");
    }
    
    MemoryChip(int addressSize, int tryteSize, String type)
    {
        chipIndex=chipIndex+1;
        
        this.addressSize=addressSize;
        this.tryteSize=tryteSize;
        this.type=type;
        
        openMemory();
    }
    
    private void openMemory()
    {
        File memdir=new File(memoryDirectory);
        
        if(memdir.exists())
        {
            if(memdir.isDirectory())
            {
                filename=type+addressSize+"x"+tryteSize+"."+chipIndex;
                filename=memoryDirectory+filename;
                File memory=new File(filename);
                if(memory.exists())
                {
                    if(type.equalsIgnoreCase("ram"))
                    {
                        setupMemory();
                    }
                    try
                    {
                        memFile=new RandomAccessFile(filename,writeMode);
                    }
                    catch(Exception e)
                    {
                        System.out.println("Couldn't create memory file:"+filename);
                        System.exit(1);
                    }
                }
                else
                {
                    setupMemory();
                }
            }
        }
        else
        {
            memdir.mkdirs();
        }
    }
    
    public void finalize()
    {
        try
        {
            memFile.close();
        }
        catch(Exception e)
        {
        }
    }
    
    private void setupMemory()
    {
        String zeroMemoryFilename=type+addressSize+"x"+tryteSize+"."+chipIndex;
        zeroMemoryFilename=memoryDirectory+zeroMemoryFilename;
        File zeroMemory=new File(zeroMemoryFilename);
        
        long startTime=System.currentTimeMillis();
        System.out.println(startTime);
        
        if(!zeroMemory.exists())
        {
            //RandomAccessFile zero;
            BufferedWriter zero;
            System.out.println(System.currentTimeMillis());
            System.out.println("Start memory creation: chip "+chipIndex);
            try{zero=new BufferedWriter(new FileWriter(zeroMemory));}
            catch(Exception f){return;}
            for(long j=0;j<(long)Math.pow(3.0, (double)addressSize);j++)
            {
                for(int k=0;k<tryteSize;k++)
                {
                    try
                    {
                        zero.write('0');
                    }
                    catch(Exception e)
                    {
                    }
                }
            }
            try
            {
                zero.close();
                memFile=new RandomAccessFile(filename,writeMode);
            }
            catch(Exception e)
            {
            }
            System.out.println("Finished memory creation: chip "+chipIndex);
            System.out.println(System.currentTimeMillis()-startTime/1000);
            startTime=System.currentTimeMillis();
        }
    }
    
    public void writeTryte(long address, DataTryte tryte)
    {
        address=convertAddress(address);
        
        if(tryte.getWordSize()!=tryteSize)
        {
            return;
        }
        
        try
        {
            long effectiveAddr=address*tryteSize;
            if(memFile.getFilePointer()!=effectiveAddr)
            {
                memFile.seek(effectiveAddr);
            }
        
            String tmp=tryte.toString();
            memFile.write(tmp.charAt(0));
        
            for(int j=1;j<tryteSize;j++)
            {
                effectiveAddr=address*tryteSize+j;
                if(memFile.getFilePointer()!=effectiveAddr)
                {
                    memFile.seek(effectiveAddr);
                }
                memFile.write(tmp.charAt(j));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        try
        {
            memFile.close();
            memFile=new RandomAccessFile(filename,writeMode);
        }
        catch(Exception e)
        {
        }
    }
    
    public void writeTryte(AddressTryte address, DataTryte data)
    {
        long decimalAddress=address.toDecimal();
        writeTryte(decimalAddress,data);
    }
    
    public DataTryte readTryte(long address)
    {
        address=convertAddress(address);
        
        String tmp=null;
        try
        {
            long effectiveAddr=address*tryteSize;
            if(memFile.getFilePointer()!=effectiveAddr)
            {
                memFile.seek(effectiveAddr);
            }
        
            tmp=new String();
        
            for(int j=0;j<tryteSize;j++)
            {
                effectiveAddr=address*tryteSize+j;
                if(memFile.getFilePointer()!=effectiveAddr)
                {
                    memFile.seek(effectiveAddr);
                }
                tmp=tmp+(char)memFile.readByte();
            }
            return new DataTryte(tmp);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }
    
    public DataTryte readTryte(AddressTryte address)
    {
        long decimalAddress=address.toDecimal();
        return readTryte(decimalAddress);
    }
    
    private long convertAddress(long address)
    {
        double t=Math.pow(3.0, addressSize);
        t=(t/2.0)+.5d;
        long offset=(long)t-1;
        System.out.println(address+"    "+(address+offset)+"  "+offset);
        return address+offset;
    }
}
