package matching;
import item.Item;
import java.util.Locale;
public class CategoryMatcher {
 public boolean matches(Item a,Item b){ return a!=null&&b!=null&&same(a.getCategory(),b.getCategory()); }
 private boolean same(String a,String b){return a!=null&&b!=null&&!a.trim().isEmpty()&&normalize(a).equals(normalize(b));}
 private String normalize(String s){return s.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+"," ");}
}
