// Author: TODO - identify actual contributor after review.
import java.util.*;
import java.time.*;
import java.io.*;
import java.nio.file.*;
public record Service(String serviceCode,String name,int feeCents) implements Serializable { public double getFee(){return feeCents/100.0;} }
