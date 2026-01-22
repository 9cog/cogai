package t3;

import android.location.Location;
import android.os.Bundle;
import android.os.SystemClock;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import o3.m0;
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private static final DecimalFormat f15508a;

    /* renamed from: b  reason: collision with root package name */
    private static final DecimalFormat f15509b;

    /* renamed from: c  reason: collision with root package name */
    private static final StringBuilder f15510c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f15511d = 0;

    static {
        Locale locale = Locale.ROOT;
        f15508a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        f15509b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        f15510c = new StringBuilder();
    }

    public static StringBuilder a(Location location, StringBuilder sb) {
        sb.ensureCapacity(100);
        if (location == null) {
            sb.append((String) null);
            return sb;
        }
        sb.append("{");
        sb.append(location.getProvider());
        sb.append(", ");
        if (androidx.core.location.j.m(location)) {
            sb.append("mock, ");
        }
        DecimalFormat decimalFormat = f15508a;
        sb.append(decimalFormat.format(location.getLatitude()));
        sb.append(",");
        sb.append(decimalFormat.format(location.getLongitude()));
        if (location.hasAccuracy()) {
            sb.append("±");
            sb.append(f15509b.format(location.getAccuracy()));
            sb.append("m");
        }
        if (location.hasAltitude()) {
            sb.append(", alt=");
            DecimalFormat decimalFormat2 = f15509b;
            sb.append(decimalFormat2.format(location.getAltitude()));
            if (androidx.core.location.j.l(location)) {
                sb.append("±");
                sb.append(decimalFormat2.format(androidx.core.location.j.i(location)));
            }
            sb.append("m");
        }
        if (location.hasSpeed()) {
            sb.append(", spd=");
            DecimalFormat decimalFormat3 = f15509b;
            sb.append(decimalFormat3.format(location.getSpeed()));
            if (androidx.core.location.j.k(location)) {
                sb.append("±");
                sb.append(decimalFormat3.format(androidx.core.location.j.h(location)));
            }
            sb.append("m/s");
        }
        if (location.hasBearing()) {
            sb.append(", brg=");
            DecimalFormat decimalFormat4 = f15509b;
            sb.append(decimalFormat4.format(location.getBearing()));
            if (androidx.core.location.j.j(location)) {
                sb.append("±");
                sb.append(decimalFormat4.format(androidx.core.location.j.b(location)));
            }
            sb.append("°");
        }
        Bundle extras = location.getExtras();
        String string = extras != null ? extras.getString("floorLabel") : null;
        if (string != null) {
            sb.append(", fl=");
            sb.append(string);
        }
        Bundle extras2 = location.getExtras();
        String string2 = extras2 != null ? extras2.getString("levelId") : null;
        if (string2 != null) {
            sb.append(", lv=");
            sb.append(string2);
        }
        long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        sb.append(", ert=");
        sb.append(m0.a(androidx.core.location.j.c(location) + currentTimeMillis));
        sb.append('}');
        return sb;
    }
}
