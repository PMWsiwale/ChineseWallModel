public class SupplyingCompany  {



    public String getALLData(String companyName)
    {
       String sql="Select From " + companyName;

       return sql;
    }

    public String GetForMiddleManger(String companyName)
    {
        String sql="Select agreementPolicy, productsSypplied " + companyName;
        return sql;
    }

    public String GetForLowerManager(String companeyName)
    {
        String sql = " select products From " + companeyName;
        return sql;
    }

}
