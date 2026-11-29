package matching;

public class MatchCriteria {
    private final int categoryWeight, colorWeight, locationWeight, dateWeight, minimumScore;
    public MatchCriteria(){ this(30,25,25,20,50); }
    public MatchCriteria(int categoryWeight,int colorWeight,int locationWeight,int dateWeight,int minimumScore){
        if(categoryWeight<0||colorWeight<0||locationWeight<0||dateWeight<0||categoryWeight+colorWeight+locationWeight+dateWeight!=100)
            throw new IllegalArgumentException("Matching weights must be non-negative and total 100.");
        if(minimumScore<0||minimumScore>100) throw new IllegalArgumentException("Minimum score must be 0..100.");
        this.categoryWeight=categoryWeight; this.colorWeight=colorWeight; this.locationWeight=locationWeight;
        this.dateWeight=dateWeight; this.minimumScore=minimumScore;
    }
    public int getCategoryWeight(){return categoryWeight;}
    public int getColorWeight(){return colorWeight;}
    public int getLocationWeight(){return locationWeight;}
    public int getDateWeight(){return dateWeight;}
    public int getMinimumScore(){return minimumScore;}
}
