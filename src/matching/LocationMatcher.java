package matching;
import item.Item;
import java.util.Locale;
public class LocationMatcher {
 public boolean matches(Item a,Item b){ if(a==null||b==null||a.getLocation()==null||b.getLocation()==null)return false;
  String x=norm(a.getLocation()),y=norm(b.getLocation()); return !x.isEmpty()&&(x.equals(y)||x.contains(y)||y.contains(x)); }
 private String norm(String s){return s.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+"," ");}
}
