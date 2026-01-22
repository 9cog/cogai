package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: evb  reason: default package */
/* loaded from: classes.dex */
public final class evb {
    public Integer a;
    public final String b;
    public final int c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final String i;

    public evb(Integer num, String str, int i, long j, String str2, String str3, String str4, int i2, String str5) {
        ogo.e(str, "query");
        ogo.e(str2, "resultId");
        ogo.e(str3, "resultTypeName");
        ogo.e(str4, "packageName");
        ogo.e(str5, "location");
        this.a = num;
        this.b = str;
        this.c = i;
        this.d = j;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = i2;
        this.i = str5;
    }

    public final fhl a() {
        Instant ofEpochMilli = Instant.ofEpochMilli(this.d);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new fhl(ofEpochMilli, this.g, this.h, this.b, fhp.a(this.f), this.c, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof evb)) {
            return false;
        }
        evb evbVar = (evb) obj;
        if (ogo.i(this.a, evbVar.a) && ogo.i(this.b, evbVar.b) && this.c == evbVar.c && this.d == evbVar.d && ogo.i(this.e, evbVar.e) && ogo.i(this.f, evbVar.f) && ogo.i(this.g, evbVar.g) && this.h == evbVar.h && ogo.i(this.i, evbVar.i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode2 = (((((((((hashCode * 31) + this.b.hashCode()) * 31) + this.c) * 31) + a.l(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
        return (((((hashCode2 * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i.hashCode();
    }

    public final String toString() {
        Integer num = this.a;
        return "SearchEntity(id=" + num + ", query=" + this.b + ", actionType=" + this.c + ", triggerTime=" + this.d + ", resultId=" + this.e + ", resultTypeName=" + this.f + ", packageName=" + this.g + ", userId=" + this.h + ", location=" + this.i + ")";
    }

    public evb() {
        this(null, "", -1, 0L, "", "", "", 0, "");
    }
}
