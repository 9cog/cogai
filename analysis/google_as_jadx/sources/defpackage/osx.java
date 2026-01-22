package defpackage;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: osx  reason: default package */
/* loaded from: classes.dex */
public final class osx {
    public static final Pattern a = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern c = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    public final String e;
    public final String f;
    private final long g;
    private final String h;
    private final String i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;

    public osx(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = str;
        this.f = str2;
        this.g = j;
        this.h = str3;
        this.i = str4;
        this.j = z;
        this.k = z2;
        this.l = z3;
        this.m = z4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof osx) {
            osx osxVar = (osx) obj;
            if (ogo.i(osxVar.e, this.e) && ogo.i(osxVar.f, this.f) && osxVar.g == this.g && ogo.i(osxVar.h, this.h) && ogo.i(osxVar.i, this.i) && osxVar.j == this.j && osxVar.k == this.k && osxVar.l == this.l && osxVar.m == this.m) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((((this.e.hashCode() + 527) * 31) + this.f.hashCode()) * 31) + a.l(this.g)) * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
        boolean z = this.m;
        boolean z2 = this.l;
        return (((((((hashCode * 31) + a.g(this.j)) * 31) + a.g(this.k)) * 31) + a.g(z2)) * 31) + a.g(z);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append('=');
        sb.append(this.f);
        if (this.l) {
            if (this.g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String format = ((DateFormat) ouy.a.get()).format(new Date(this.g));
                ogo.d(format, "format(...)");
                sb.append(format);
            }
        }
        if (!this.m) {
            sb.append("; domain=");
            sb.append(this.h);
        }
        sb.append("; path=");
        sb.append(this.i);
        if (this.j) {
            sb.append("; secure");
        }
        if (this.k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
