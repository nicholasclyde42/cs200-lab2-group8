// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public class Member implements Serializable {
 public final String memberId; public String name,address,city,state,zipCode; public String memberStatus;
 public Member(String id,String name,String address,String city,String state,String zip) { this.memberId=id; this.name=name; this.address=address; this.city=city; this.state=state; this.zipCode=zip; memberStatus="Active"; }
 public String toString() { return memberId+" | "+name+" | "+address+", "+city+", "+state+" "+zipCode; }
}
