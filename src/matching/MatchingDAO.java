package matching;
import database.DatabaseConnection;
import item.Item;
import java.sql.*;
import java.util.*;
public class MatchingDAO {
 public Item findItem(int id,String type) throws SQLException {
  String q="SELECT item_id,item_name,description,category,item_color,location,item_date,status FROM items WHERE item_id=? AND item_type=? AND status='OPEN'";
  try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,id);p.setString(2,type);try(ResultSet r=p.executeQuery()){if(!r.next())return null;return new Item(r.getInt("item_id"),r.getString("item_name"),r.getString("description"),r.getString("category"),r.getString("item_color"),r.getString("location"),r.getString("item_date"),r.getString("status"));}}
 }
 public List<Item> findOpenFoundItems() throws SQLException {
  List<Item> out=new ArrayList<>(); String q="SELECT item_id,item_name,description,category,item_color,location,item_date,status FROM items WHERE item_type='FOUND' AND status='OPEN'";
  try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(q);ResultSet r=p.executeQuery()){while(r.next())out.add(new Item(r.getInt("item_id"),r.getString("item_name"),r.getString("description"),r.getString("category"),r.getString("item_color"),r.getString("location"),r.getString("item_date"),r.getString("status")));} return out;
 }
 public void saveMatch(MatchResult m) throws SQLException {
  String q="INSERT INTO matches(lost_item_id,found_item_id,match_score,match_status) VALUES(?,?,?,'SUGGESTED') ON DUPLICATE KEY UPDATE match_score=VALUES(match_score),match_status='SUGGESTED'";
  try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,m.getLostItemId());p.setInt(2,m.getFoundItemId());p.setInt(3,m.getMatchScore());p.executeUpdate();}
 }
 public List<MatchResult> findMatches(int lostId) throws SQLException {
  List<MatchResult> out=new ArrayList<>();String q="SELECT lost_item_id,found_item_id,match_score,match_status FROM matches WHERE lost_item_id=? AND match_score>=? ORDER BY match_score DESC";
  try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,lostId);p.setInt(2,new MatchCriteria().getMinimumScore());try(ResultSet r=p.executeQuery()){while(r.next())out.add(new MatchResult(r.getInt(1),r.getInt(2),r.getInt(3),r.getString(4)));}}return out;
 }
 public int findOwnerId(int itemId) throws SQLException {String q="SELECT user_id FROM items WHERE item_id=? AND item_type='LOST'";try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,itemId);try(ResultSet r=p.executeQuery()){return r.next()?r.getInt(1):-1;}}}
 public boolean isOpenFoundItem(int itemId) throws SQLException {String q="SELECT 1 FROM items WHERE item_id=? AND item_type='FOUND' AND status='OPEN'";try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,itemId);try(ResultSet r=p.executeQuery()){return r.next();}}}
 public boolean isEligibleMatch(int lostId,int foundId) throws SQLException {String q="SELECT 1 FROM matches WHERE lost_item_id=? AND found_item_id=? AND match_score>=? AND match_status='SUGGESTED'";try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,lostId);p.setInt(2,foundId);p.setInt(3,new MatchCriteria().getMinimumScore());try(ResultSet r=p.executeQuery()){return r.next();}}}
}
