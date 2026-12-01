// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public class MemberReport extends Report { final String id,name; public MemberReport(List<ServiceRecord> r,LocalDate e,String id,String name){super(r,e);this.id=id;this.name=name;} public String generateReport(){StringBuilder b=new StringBuilder("Member: "+name+" ("+id+") Week ending "+end+"\n");for(ServiceRecord r:records)b.append(r.serviceDate()+" | "+r.providerName()+" | "+r.serviceName()+"\n");return b.toString();} }
