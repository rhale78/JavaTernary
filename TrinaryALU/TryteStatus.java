package TrinaryALU;

import Trinary.*;

public class TryteStatus
{
    Tryte tryte;
    Trit status;

    TryteStatus(Tryte tryte, Trit status)
    {
        setTryte(tryte);
        setStatus(status);
    }
    
    TryteStatus(String tryte, String status)
    {
        setTryte(tryte);
        setStatus(status);
    }

    TryteStatus(Tryte tryte)
    {
        setTryte(tryte);
        setStatus("0");
    }

    TryteStatus(String tryte)
    {
        setTryte(tryte);
        setStatus("0");
    }
    
    public Tryte getTryte()
    {
        return tryte;
    }
    
    public Trit getStatus()
    {
        return status;
    }
    
    public void setTryte(Tryte tryte)
    {
        this.tryte=tryte;
    }
    
    public void setTryte(String tryte)
    {
        try
        {
            this.tryte=new DataTryte(tryte);
        }
        catch(Exception e)
        {
        }
    }
    
    public void setStatus(Trit status)
    {
        this.status=status;
    }
    
    public void setStatus(String status)
    {
        try
        {
            this.status=new Trit(status);
        }
        catch(Exception e)
        {
        }
    }
}