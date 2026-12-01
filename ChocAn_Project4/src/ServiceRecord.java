// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public record ServiceRecord(LocalDate serviceDate, LocalDateTime dateTime, String memberId,String memberName,String providerId,String providerName,String serviceCode,String serviceName,int feeCents,String comments) implements Serializable {}
