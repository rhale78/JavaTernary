package TrinaryALU;

import Trinary.*;

class TritStatus
{
    Trit trit;
    
    Trit status;
    
    TritStatus(Trit trit, Trit status)
    {
        setTrit(trit);
        setStatus(status);
    }
    
    TritStatus(String trit, String status)
    {
        setTrit(trit);
        setStatus(status);
    }

    TritStatus(Trit trit)
    {
        setTrit(trit);
        setStatus("0");
    }

    TritStatus(String trit)
    {
        setTrit(trit);
        setStatus("0");
    }
    
    public Trit getTrit()
    {
        return trit;
    }
    
    public Trit getStatus()
    {
        return status;
    }
    
    public void setTrit(Trit trit)
    {
        this.trit=trit;
    }
    
    public void setTrit(String trit)
    {
        try
        {
            this.trit=new Trit(trit);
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
