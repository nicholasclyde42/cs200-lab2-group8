`// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public class ChocAnDataCenter implements Serializable {
 final Map<String,Member> members=new LinkedHashMap<>(); final Map<String,Provider> providers=new LinkedHashMap<>(); final List<ServiceRecord> records=new ArrayList<>();
 public boolean verifyNumber(String id){return providers.containsKey(id);} public String validateMember(String id){Member m=members.get(id); return m==null?"Invalid number":m.memberStatus.equals("Active")?"Validated":"Member suspended";}
 public void storeServiceRecord(ServiceRecord r) throws IOException {records.add(r); try{save();}catch(IOException e){records.remove(records.size()-1);throw e;}}
 public void save() throws IOException {Path tmp=Path.of("chocan.tmp");try(ObjectOutputStream o=new ObjectOutputStream(Files.newOutputStream(tmp))){o.writeObject(this);} Files.move(tmp,Path.of("chocan.dat"),StandardCopyOption.REPLACE_EXISTING);}
 public static ChocAnDataCenter load() throws Exception {if(Files.exists(Path.of("chocan.dat")))try(ObjectInputStream i=new ObjectInputStream(Files.newInputStream(Path.of("chocan.dat")))){return (ChocAnDataCenter)i.readObject();} ChocAnDataCenter d=new ChocAnDataCenter();d.members.put("200000001",new Member("200000001","Demo Member","1 Main St","Tuscaloosa","AL","35401"));d.providers.put("100000001",new Provider("100000001","Demo Provider","2 Main St","Tuscaloosa","AL","35401"));return d;}
}
