package recovery;
public class RecoveryRequest {
 public static final String PENDING="PENDING",VERIFIED="VERIFIED",REJECTED="REJECTED",COMPLETED="COMPLETED",CANCELLED="CANCELLED";
 private final int requestId,lostItemId,foundItemId,requesterUserId; private final String status;
 public RecoveryRequest(int requestId,int lostItemId,int foundItemId,int requesterUserId,String status){this.requestId=requestId;this.lostItemId=lostItemId;this.foundItemId=foundItemId;this.requesterUserId=requesterUserId;this.status=status;}
 public int getRequestId(){return requestId;} public int getLostItemId(){return lostItemId;} public int getFoundItemId(){return foundItemId;} public int getRequesterUserId(){return requesterUserId;} public String getStatus(){return status;}
}
