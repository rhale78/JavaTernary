class BinaryClock implements Runnable
{
    boolean running=false;
    boolean cleared=false;
    
    boolean state=false;
    
    int speed=1000;
    
    public void run()
    {
        do
        {
            try
            {
                Thread.sleep(speed);
                Thread.yield();
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
            
            if(running==true)
            {
                state=!state;
                System.out.println(state);
            }
            if(state==true)
            {
                cleared=true;
            }
        }while(running);
    }

    /**
     * Getter for property cleared.
     * @return Value of property cleared.
     */
    public boolean isCleared()
    {
        return cleared;
    }    
    
    /**
     * Setter for property cleared.
     * @param cleared New value of property cleared.
     */
    public void setCleared(boolean cleared)
    {
        this.cleared = cleared;
    }
    
    /**
     * Getter for property running.
     * @return Value of property running.
     */
    public boolean isRunning()
    {
        return running;
    }
    
    /**
     * Setter for property running.
     * @param running New value of property running.
     */
    public void setRunning(boolean running)
    {
        this.running = running;
    }
    
    /**
     * Getter for property speed.
     * @return Value of property speed.
     */
    public int getSpeed()
    {
        return speed;
    }
    
    /**
     * Setter for property speed.
     * @param speed New value of property speed.
     */
    public void setSpeed(int speed)
    {
        this.speed = speed;
    }
    
    /**
     * Getter for property state.
     * @return Value of property state.
     */
    synchronized public boolean isState()
    {
        return state;
    }
    
    /**
     * Setter for property state.
     * @param state New value of property state.
     */
    public void setState(boolean state)
    {
        this.state = state;
    }
}
