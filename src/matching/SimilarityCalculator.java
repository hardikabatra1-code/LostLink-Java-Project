package matching;
import item.Item;
public class SimilarityCalculator {
 private final MatchCriteria criteria; private final CategoryMatcher categoryMatcher;
 private final ColorMatcher colorMatcher; private final LocationMatcher locationMatcher; private final DateMatcher dateMatcher;
 public SimilarityCalculator(){this(new MatchCriteria());}
 public SimilarityCalculator(MatchCriteria criteria){this.criteria=criteria; categoryMatcher=new CategoryMatcher(); colorMatcher=new ColorMatcher(); locationMatcher=new LocationMatcher(); dateMatcher=new DateMatcher();}
 public int calculateScore(Item lost,Item found){ if(lost==null||found==null)return 0; int score=0;
  if(categoryMatcher.matches(lost,found))score+=criteria.getCategoryWeight();
  if(colorMatcher.matches(lost,found))score+=criteria.getColorWeight();
  if(locationMatcher.matches(lost,found))score+=criteria.getLocationWeight();
  if(dateMatcher.matches(lost,found))score+=criteria.getDateWeight(); return score; }
 public boolean isMatch(Item lost,Item found){return calculateScore(lost,found)>=criteria.getMinimumScore();}
 public int getMinimumScore(){return criteria.getMinimumScore();}
}
