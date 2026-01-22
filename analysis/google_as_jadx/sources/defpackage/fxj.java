package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fxj  reason: default package */
/* loaded from: classes.dex */
public final class fxj implements fxd {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final bqi f;
    public final int g;
    private final fvm h;
    private final String i;
    private final Instant j;
    private final String k;

    public fxj(fvm fvmVar, String str, String str2, String str3, boolean z, boolean z2, String str4, Instant instant, String str5, bqi bqiVar, int i) {
        ogo.e(fvmVar, "id");
        ogo.e(str, "title");
        ogo.e(str2, "contactName");
        ogo.e(str3, "text");
        ogo.e(str4, "timestamp");
        ogo.e(instant, "renderingTimestamp");
        this.h = fvmVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.i = str4;
        this.j = instant;
        this.k = str5;
        this.f = bqiVar;
        this.g = i;
    }

    public static /* synthetic */ fxj c(fxj fxjVar, String str, int i) {
        fvm fvmVar;
        String str2;
        String str3;
        String str4;
        boolean z;
        boolean z2;
        String str5;
        Instant instant;
        String str6;
        bqi bqiVar = null;
        if ((i & 1) != 0) {
            fvmVar = fxjVar.h;
        } else {
            fvmVar = null;
        }
        if ((i & 2) != 0) {
            str2 = fxjVar.a;
        } else {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = fxjVar.b;
        } else {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = fxjVar.c;
        } else {
            str4 = str;
        }
        if ((i & 16) != 0) {
            z = fxjVar.d;
        } else {
            z = false;
        }
        if ((i & 32) != 0) {
            z2 = fxjVar.e;
        } else {
            z2 = false;
        }
        if ((i & 64) != 0) {
            str5 = fxjVar.i;
        } else {
            str5 = null;
        }
        if ((i & 128) != 0) {
            instant = fxjVar.j;
        } else {
            instant = null;
        }
        if ((i & 256) != 0) {
            str6 = fxjVar.k;
        } else {
            str6 = null;
        }
        if ((i & 512) != 0) {
            bqiVar = fxjVar.f;
        }
        int i2 = fxjVar.g;
        ogo.e(fvmVar, "id");
        ogo.e(str2, "title");
        ogo.e(str3, "contactName");
        ogo.e(str4, "text");
        ogo.e(str5, "timestamp");
        ogo.e(instant, "renderingTimestamp");
        return new fxj(fvmVar, str2, str3, str4, z, z2, str5, instant, str6, bqiVar, i2);
    }

    @Override // defpackage.fxd
    public final /* synthetic */ fvq a() {
        return this.h;
    }

    public final String b() {
        String str = this.k;
        if (str == null) {
            return String.valueOf(hashCode());
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fxj)) {
            return false;
        }
        fxj fxjVar = (fxj) obj;
        if (ogo.i(this.h, fxjVar.h) && ogo.i(this.a, fxjVar.a) && ogo.i(this.b, fxjVar.b) && ogo.i(this.c, fxjVar.c) && this.d == fxjVar.d && this.e == fxjVar.e && ogo.i(this.i, fxjVar.i) && ogo.i(this.j, fxjVar.j) && ogo.i(this.k, fxjVar.k) && ogo.i(this.f, fxjVar.f) && this.g == fxjVar.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (((((((((((((this.h.hashCode() * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + a.g(this.d)) * 31) + a.g(this.e)) * 31) + this.i.hashCode()) * 31) + this.j.hashCode();
        String str = this.k;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = ((hashCode2 * 31) + hashCode) * 31;
        bqi bqiVar = this.f;
        if (bqiVar != null) {
            i = bqiVar.hashCode();
        }
        int i3 = this.g;
        a.Q(i3);
        return ((i2 + i) * 31) + i3;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Message(id=");
        sb.append(this.h);
        sb.append(", title=");
        sb.append(this.a);
        sb.append(", contactName=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", isSent=");
        sb.append(this.d);
        sb.append(", isNewMessage=");
        sb.append(this.e);
        sb.append(", timestamp=");
        sb.append(this.i);
        sb.append(", renderingTimestamp=");
        sb.append(this.j);
        sb.append(", signatureOverride=");
        sb.append(this.k);
        sb.append(", autofillId=");
        sb.append(this.f);
        sb.append(", messageActivity=");
        int i = this.g;
        if (i != 2) {
            if (i != 3) {
                str = "RECEIVED";
            } else {
                str = "SENT";
            }
        } else {
            str = "DEFAULT";
        }
        sb.append((Object) str);
        sb.append(")");
        return sb.toString();
    }
}
