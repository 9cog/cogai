package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: otp  reason: default package */
/* loaded from: classes.dex */
public final class otp {
    public final otj a;
    public final String b;
    public final oth c;
    public final otq d;
    public final Map e;
    public osq f;

    public otp(otj otjVar, String str, oth othVar, otq otqVar, Map map) {
        ogo.e(str, "method");
        ogo.e(map, "tags");
        this.a = otjVar;
        this.b = str;
        this.c = othVar;
        this.d = otqVar;
        this.e = map;
    }

    public final String a(String str) {
        return this.c.b(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        if (this.c.a() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : this.c) {
                int i2 = i + 1;
                if (i < 0) {
                    obr.T();
                }
                ocb ocbVar = (ocb) obj;
                String str = (String) ocbVar.a;
                String str2 = (String) ocbVar.b;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        if (!this.e.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.e);
        }
        sb.append('}');
        return sb.toString();
    }
}
