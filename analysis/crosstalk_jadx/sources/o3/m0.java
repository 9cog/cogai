package o3;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a  reason: collision with root package name */
    private static final SimpleDateFormat f12310a;

    /* renamed from: b  reason: collision with root package name */
    private static final SimpleDateFormat f12311b;

    /* renamed from: c  reason: collision with root package name */
    private static final StringBuilder f12312c;

    static {
        Locale locale = Locale.ROOT;
        f12310a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        f12311b = new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        f12312c = new StringBuilder(33);
    }

    public static String a(long j10) {
        return j10 >= 0 ? f12310a.format(new Date(j10)) : Long.toString(j10);
    }

    public static String b(long j10) {
        String sb;
        StringBuilder sb2 = f12312c;
        synchronized (sb2) {
            sb2.setLength(0);
            c(j10, sb2);
            sb = sb2.toString();
        }
        return sb;
    }

    public static StringBuilder c(long j10, StringBuilder sb) {
        int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
        if (i10 == 0) {
            sb.append("0s");
            return sb;
        }
        sb.ensureCapacity(sb.length() + 27);
        boolean z9 = false;
        if (i10 < 0) {
            sb.append("-");
            if (j10 != Long.MIN_VALUE) {
                j10 = -j10;
            } else {
                j10 = Long.MAX_VALUE;
                z9 = true;
            }
        }
        if (j10 >= 86400000) {
            sb.append(j10 / 86400000);
            sb.append("d");
            j10 %= 86400000;
        }
        if (true == z9) {
            j10 = 25975808;
        }
        if (j10 >= 3600000) {
            sb.append(j10 / 3600000);
            sb.append("h");
            j10 %= 3600000;
        }
        if (j10 >= 60000) {
            sb.append(j10 / 60000);
            sb.append("m");
            j10 %= 60000;
        }
        if (j10 >= 1000) {
            sb.append(j10 / 1000);
            sb.append("s");
            j10 %= 1000;
        }
        if (j10 > 0) {
            sb.append(j10);
            sb.append("ms");
        }
        return sb;
    }
}
