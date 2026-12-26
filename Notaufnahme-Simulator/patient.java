public class patient
{
    private String firstname = null;
    private String lastname = null;
    private int dringlichkeit = 0;
    private String pictureSource = "";

    public patient(String pFirstname, String pLastname)
    {
        firstname = pFirstname;
        lastname = pLastname;
    }

    public String getFirstname()
    {
        return this.firstname;
    }
    
    public String getLastname()
    {
        return this.lastname;
    }
    
    public void setDringlichkeit(int pDringlichkeit){
        dringlichkeit = pDringlichkeit;
    }
    
    public int getDringlichkeit(){
        return dringlichkeit;
    }
    
    public void setPictureSource(String pPictureSource){
        this.pictureSource = pPictureSource;
    }
    
    public String getPictureSource(){
        return this.pictureSource;
    }
}