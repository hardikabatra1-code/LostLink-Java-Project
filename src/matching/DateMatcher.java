package matching;
import item.Item;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;
public class DateMatcher {
 public boolean matches(Item lost,Item found){ if(lost==null||found==null||lost.getItemDate()==null||found.getItemDate()==null)return false;
  try { long days=Math.abs(ChronoUnit.DAYS.between(LocalDate.parse(lost.getItemDate().trim()),LocalDate.parse(found.getItemDate().trim()))); return days<=2; }
  catch(DateTimeParseException ex){return false;} }
}
