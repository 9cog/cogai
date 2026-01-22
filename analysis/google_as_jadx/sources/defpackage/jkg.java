package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
/* compiled from: PG */
/* renamed from: jkg  reason: default package */
/* loaded from: classes.dex */
final class jkg {
    private static final SimpleDateFormat e = new SimpleDateFormat("MM-dd HH:mm:ss.SSS ");
    public final long a = System.currentTimeMillis();
    public final int b;
    public final String c;
    public final String d;

    public jkg(int i, String str, String str2) {
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(e.format(new Date(this.a)));
        int i = this.b;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    str = "E";
                } else {
                    str = "W";
                }
            } else {
                str = "I";
            }
        } else {
            str = "D";
        }
        sb.append(str);
        sb.append("/");
        sb.append(this.c);
        sb.append(": ");
        sb.append(this.d);
        return sb.toString();
    }
}
