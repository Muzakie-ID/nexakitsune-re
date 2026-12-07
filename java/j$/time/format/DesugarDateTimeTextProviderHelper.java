package j$.time.format;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DesugarDateTimeTextProviderHelper {
    private static String computeStandaloneMonthName(int i4, String str, Locale locale) {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(timeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.set(0, i4, 0);
        return simpleDateFormat.format(calendar.getTime());
    }

    public static void fillWithStandaloneStyleMap(Map map, DateFormatSymbols dateFormatSymbols, Locale locale) {
        int length = dateFormatSymbols.getMonths().length;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (int i4 = 1; i4 < length; i4++) {
            String strComputeStandaloneMonthName = computeStandaloneMonthName(i4, "LLLL", locale);
            long j4 = i4;
            linkedHashMap.put(Long.valueOf(j4), strComputeStandaloneMonthName);
            linkedHashMap2.put(Long.valueOf(j4), firstCodePoint(strComputeStandaloneMonthName));
            linkedHashMap3.put(Long.valueOf(j4), computeStandaloneMonthName(i4, "LLL", locale));
        }
        if (length > 0) {
            long j5 = length;
            linkedHashMap.put(Long.valueOf(j5), "");
            linkedHashMap2.put(Long.valueOf(j5), "");
            linkedHashMap3.put(Long.valueOf(j5), "");
            map.put(TextStyle.FULL_STANDALONE, linkedHashMap);
            map.put(TextStyle.NARROW_STANDALONE, linkedHashMap2);
            map.put(TextStyle.SHORT_STANDALONE, linkedHashMap3);
        }
    }

    private static String firstCodePoint(String str) {
        return str.substring(0, Character.charCount(str.codePointAt(0)));
    }
}
