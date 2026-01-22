package defpackage;

import j$.util.DesugarTimeZone;
import java.io.Serializable;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: ksj  reason: default package */
/* loaded from: classes.dex */
public final class ksj implements Serializable {
    private static final TimeZone a = DesugarTimeZone.getTimeZone("GMT");
    private static final long serialVersionUID = 1;
    private final boolean c = false;
    private final long b = 0;
    private final int d = TimeZone.getDefault().getOffset(0) / 60000;

    static {
        Pattern.compile("(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d{1,9})?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");
    }

    private static void b(StringBuilder sb, int i, int i2) {
        if (i < 0) {
            sb.append('-');
            i = -i;
        }
        int i3 = i;
        while (i3 > 0) {
            i3 /= 10;
            i2--;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            sb.append('0');
        }
        if (i != 0) {
            sb.append(i);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(a);
        gregorianCalendar.setTimeInMillis(this.d * 60000);
        b(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        b(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        b(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        b(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        b(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        b(sb, gregorianCalendar.get(13), 2);
        if (gregorianCalendar.isSet(14)) {
            sb.append('.');
            b(sb, gregorianCalendar.get(14), 3);
        }
        int i = this.d;
        if (i == 0) {
            sb.append('Z');
        } else {
            if (i > 0) {
                sb.append('+');
            } else {
                sb.append('-');
                i = -i;
            }
            b(sb, i / 60, 2);
            sb.append(':');
            b(sb, i % 60, 2);
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ksj)) {
            return false;
        }
        ksj ksjVar = (ksj) obj;
        boolean z = ksjVar.c;
        long j = ksjVar.b;
        if (this.d == ksjVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new long[]{0, 0, this.d});
    }

    public final String toString() {
        return a();
    }
}
