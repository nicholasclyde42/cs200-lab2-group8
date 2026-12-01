// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public class ProviderDirectory { private final List<Service> serviceItems=List.of(new Service("100001","Nutrition consultation",5000),new Service("100002","Group counseling",3500),new Service("100003","Individual counseling",7500)); public List<Service> getDirectory(){return serviceItems.stream().sorted(Comparator.comparing(Service::name)).toList();} public Service findService(String code){return serviceItems.stream().filter(s->s.serviceCode().equals(code)).findFirst().orElse(null);} public String display(){StringBuilder b=new StringBuilder(); for(Service s:getDirectory()) b.append(String.format("%s | %s | $%.2f%n",s.serviceCode(),s.name(),s.getFee())); return b.toString();} }
