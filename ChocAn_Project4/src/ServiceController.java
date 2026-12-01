// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public class ServiceController { final ChocAnDataCenter data; final ProviderDirectory directory; public ServiceController(ChocAnDataCenter d,ProviderDirectory p){data=d;directory=p;} public boolean validateServiceCode(String code){return directory.findService(code)!=null;} public boolean recordService(String memberId,String providerId,String code,LocalDate date,String comments) throws IOException {Service s=directory.findService(code); if(s==null||!data.verifyNumber(providerId)||!data.validateMember(memberId).equals("Validated")||date.isAfter(LocalDate.now())||comments.length()>100)return false; data.storeServiceRecord(new ServiceRecord(date,LocalDateTime.now(),memberId,data.members.get(memberId).name,providerId,data.providers.get(providerId).name,code,s.name(),s.feeCents(),comments));return true;} }
