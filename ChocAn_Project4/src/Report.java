// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public abstract class Report { protected final List<ServiceRecord> records; protected final LocalDate end; public Report(List<ServiceRecord> r,LocalDate e){records=r;end=e;} public abstract String generateReport(); protected String money(long cents){return String.format("$%.2f",cents/100.0);} protected long total(){return records.stream().mapToLong(ServiceRecord::feeCents).sum();} }
