import Trinary.*;

class RegisterSet
{
    static final int registerSegments=3;
    static final int extraRegisters=27-(registerSegments*4+10);
    
    Tryte[] ax;
    Tryte[] bx;
    Tryte[] cx;
    Tryte[] dx;
    
    Tryte cs;
    Tryte ds;
    Tryte ss;
    Tryte es;
    
    Tryte ip;
    Tryte sp;
    Tryte bp;
    Tryte si;
    Tryte di;
    
    Tryte flags;
    
    Tryte[] extra;
    
    Tryte mar;
    Tryte mbr;
    
    RegisterSet()
    {
        try
        {
            ax=new DataTryte[registerSegments];
            bx=new DataTryte[registerSegments];
            cx=new DataTryte[registerSegments];
            dx=new DataTryte[registerSegments];

            cs=new AddressTryte();
            ds=new AddressTryte();
            ss=new AddressTryte();
            es=new AddressTryte();

            ip=new AddressTryte();
            sp=new AddressTryte();
            bp=new AddressTryte();
            si=new AddressTryte();
            di=new AddressTryte();

            flags=new DataTryte();

            extra=new DataTryte[extraRegisters];

            mar=new AddressTryte();
            mbr=new DataTryte();

            for(int j=0;j<registerSegments;j++)
            {
                ax[j]=new DataTryte();
                bx[j]=new DataTryte();
                cx[j]=new DataTryte();
                dx[j]=new DataTryte();
            }

            for(int j=0;j<extraRegisters;j++)
            {
                extra[j]=new DataTryte();
            }
        }
        catch(Exception e)
        {
        }
    }
    
    /**
     * Getter for property ax.
     * @return Value of property ax.
     */
    public Trinary.Tryte[] getAx()
    {
        return this.ax;
    }
    
    /**
     * Setter for property ax.
     * @param ax New value of property ax.
     */
    public void setAx(Trinary.Tryte[] ax)
    {
        this.ax = ax;
    }
    
    /**
     * Getter for property bp.
     * @return Value of property bp.
     */
    public Trinary.Tryte getBp()
    {
        return bp;
    }
    
    /**
     * Setter for property bp.
     * @param bp New value of property bp.
     */
    public void setBp(Trinary.Tryte bp)
    {
        this.bp = bp;
    }
    
    /**
     * Getter for property bx.
     * @return Value of property bx.
     */
    public Trinary.Tryte[] getBx()
    {
        return this.bx;
    }
    
    /**
     * Setter for property bx.
     * @param bx New value of property bx.
     */
    public void setBx(Trinary.Tryte[] bx)
    {
        this.bx = bx;
    }
    
    /**
     * Getter for property cs.
     * @return Value of property cs.
     */
    public Trinary.Tryte getCs()
    {
        return cs;
    }
    
    /**
     * Setter for property cs.
     * @param cs New value of property cs.
     */
    public void setCs(Trinary.Tryte cs)
    {
        this.cs = cs;
    }
    
    /**
     * Getter for property cx.
     * @return Value of property cx.
     */
    public Trinary.Tryte[] getCx()
    {
        return this.cx;
    }
    
    /**
     * Setter for property cx.
     * @param cx New value of property cx.
     */
    public void setCx(Trinary.Tryte[] cx)
    {
        this.cx = cx;
    }
    
    /**
     * Getter for property di.
     * @return Value of property di.
     */
    public Trinary.Tryte getDi()
    {
        return di;
    }
    
    /**
     * Setter for property di.
     * @param di New value of property di.
     */
    public void setDi(Trinary.Tryte di)
    {
        this.di = di;
    }
    
    /**
     * Getter for property ds.
     * @return Value of property ds.
     */
    public Trinary.Tryte getDs()
    {
        return ds;
    }
    
    /**
     * Setter for property ds.
     * @param ds New value of property ds.
     */
    public void setDs(Trinary.Tryte ds)
    {
        this.ds = ds;
    }
    
    /**
     * Getter for property dx.
     * @return Value of property dx.
     */
    public Trinary.Tryte[] getDx()
    {
        return this.dx;
    }
    
    /**
     * Setter for property dx.
     * @param dx New value of property dx.
     */
    public void setDx(Trinary.Tryte[] dx)
    {
        this.dx = dx;
    }
    
    /**
     * Getter for property es.
     * @return Value of property es.
     */
    public Trinary.Tryte getEs()
    {
        return es;
    }
    
    /**
     * Setter for property es.
     * @param es New value of property es.
     */
    public void setEs(Trinary.Tryte es)
    {
        this.es = es;
    }
    
    /**
     * Getter for property extra.
     * @return Value of property extra.
     */
    public Trinary.Tryte[] getExtra()
    {
        return this.extra;
    }
    
    /**
     * Setter for property extra.
     * @param extra New value of property extra.
     */
    public void setExtra(Trinary.Tryte[] extra)
    {
        this.extra = extra;
    }
    
    /**
     * Getter for property flags.
     * @return Value of property flags.
     */
    public Trinary.Tryte getFlags()
    {
        return flags;
    }
    
    /**
     * Setter for property flags.
     * @param flags New value of property flags.
     */
    public void setFlags(Trinary.Tryte flags)
    {
        this.flags = flags;
    }
    
    /**
     * Getter for property ip.
     * @return Value of property ip.
     */
    public Trinary.Tryte getIp()
    {
        return ip;
    }
    
    /**
     * Setter for property ip.
     * @param ip New value of property ip.
     */
    public void setIp(Trinary.Tryte ip)
    {
        this.ip = ip;
    }
    
    /**
     * Getter for property mar.
     * @return Value of property mar.
     */
    public Trinary.Tryte getMar()
    {
        return mar;
    }
    
    /**
     * Setter for property mar.
     * @param mar New value of property mar.
     */
    public void setMar(Trinary.Tryte mar)
    {
        this.mar = mar;
    }
    
    /**
     * Getter for property mbr.
     * @return Value of property mbr.
     */
    public Trinary.Tryte getMbr()
    {
        return mbr;
    }
    
    /**
     * Setter for property mbr.
     * @param mbr New value of property mbr.
     */
    public void setMbr(Trinary.Tryte mbr)
    {
        this.mbr = mbr;
    }
    
    /**
     * Getter for property si.
     * @return Value of property si.
     */
    public Trinary.Tryte getSi()
    {
        return si;
    }
    
    /**
     * Setter for property si.
     * @param si New value of property si.
     */
    public void setSi(Trinary.Tryte si)
    {
        this.si = si;
    }
    
    /**
     * Getter for property sp.
     * @return Value of property sp.
     */
    public Trinary.Tryte getSp()
    {
        return sp;
    }
    
    /**
     * Setter for property sp.
     * @param sp New value of property sp.
     */
    public void setSp(Trinary.Tryte sp)
    {
        this.sp = sp;
    }
    
    /**
     * Getter for property ss.
     * @return Value of property ss.
     */
    public Trinary.Tryte getSs()
    {
        return ss;
    }
    
    /**
     * Setter for property ss.
     * @param ss New value of property ss.
     */
    public void setSs(Trinary.Tryte ss)
    {
        this.ss = ss;
    }
    
}
