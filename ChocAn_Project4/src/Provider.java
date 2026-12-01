// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public class Provider implements Serializable {
 public final String providerNumber; public String name,address,city,state,zipCode; 
 public Provider(String id,String name,String address,String city,String state,String zip) { this.providerNumber=id; this.name=name; this.address=address; this.city=city; this.state=state; this.zipCode=zip;  }
 public String toString() { return providerNumber+" | "+name+" | "+address+", "+city+", "+state+" "+zipCode; }
}
