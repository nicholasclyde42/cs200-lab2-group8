// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public class EFTRecords {public String generate(List<ServiceRecord> records){Map<String,Long> totals=new TreeMap<>();Map<String,String> names=new HashMap<>();for(ServiceRecord r:records){totals.merge(r.providerId(),(long)r.feeCents(),Long::sum);names.put(r.providerId(),r.providerName());}StringBuilder b=new StringBuilder("Provider | Number | Amount\n");totals.forEach((id,cents)->b.append(String.format("%s | %s | %.2f%n",names.get(id),id,cents/100.0)));return b.toString();}}
