package matching;
import item.Item;
import java.sql.SQLException;
import java.util.*;
public class MatchingEngine {
 private final MatchingDAO dao; private final SimilarityCalculator calculator;
 public MatchingEngine(){this(new MatchingDAO(),new SimilarityCalculator());}
 public MatchingEngine(MatchingDAO dao,SimilarityCalculator calculator){this.dao=dao;this.calculator=calculator;}
 public List<MatchResult> findMatches(int lostItemId) throws SQLException {
  Item lost=dao.findItem(lostItemId,"LOST"); if(lost==null)throw new IllegalArgumentException("Open lost item was not found.");
  List<MatchResult> results=new ArrayList<>();
  for(Item found:dao.findOpenFoundItems()){int score=calculator.calculateScore(lost,found);if(score>=calculator.getMinimumScore()){MatchResult result=new MatchResult(lostItemId,found.getItemId(),score,"SUGGESTED");dao.saveMatch(result);results.add(result);}}
  results.sort(Comparator.comparingInt(MatchResult::getMatchScore).reversed()); return results;
 }
}
