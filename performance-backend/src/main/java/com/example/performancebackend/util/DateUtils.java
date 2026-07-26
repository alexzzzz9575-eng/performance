package com.example.performancebackend.util;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class DateUtils {

    public static Date stringToDate(String time) {
        Date date = null;
        if(time != null && "".equals(time) == false) {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime localDateTime = LocalDateTime.parse(time, fmt);
            date = Date.from( localDateTime.atZone(ZoneId.of("Asia/Shanghai")).toInstant());
        }
        return date;
    }

    public static String dateToString(Date time) {
        String date = null;
        if(time != null) {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime localDateTime =
                    time.toInstant()
                    .atZone(ZoneId.of("Asia/Shanghai")).toLocalDateTime();
            date = localDateTime.format(fmt);
        }
        return date;
    }

    public static String dateToStringWithPattern(Date time, String pattern) {
        String date = null;
        if(time != null) {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern(pattern);
            LocalDateTime localDateTime = time.toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalDateTime();
            date = localDateTime.format(fmt);
        }
        return date;
    }

    public static List<String> getRangeTime(Date startTime, Date endTime, String format) {
        List<String> returnList = new ArrayList<>();
        try{
            GregorianCalendar calendar = new GregorianCalendar();
            calendar.setTime(startTime);
            SimpleDateFormat f = new SimpleDateFormat(format);

            calendar.set(Calendar.HOUR_OF_DAY,calendar.getActualMinimum(Calendar.HOUR_OF_DAY));
            calendar.set(Calendar.MINUTE,calendar.getActualMinimum(Calendar.MINUTE));
            calendar.set(Calendar.SECOND,calendar.getActualMinimum(Calendar.SECOND));
            calendar.set(Calendar.MILLISECOND,calendar.getActualMinimum(Calendar.MILLISECOND));
            while (endTime.compareTo(calendar.getTime())>=0) {
                        returnList.add(f.format(calendar.getTime()));
                        calendar.add(Calendar.DAY_OF_YEAR, 1);
            }

        } catch (Exception e){

        }
        return returnList;
    }

    public static boolean isWithinNDaysSimple(int n,Date inputDate) {
        long nDaysInMillis = n * 24 * 60 * 60 * 1000L;
        return (inputDate.getTime() - System.currentTimeMillis()) < nDaysInMillis;
    }

}
