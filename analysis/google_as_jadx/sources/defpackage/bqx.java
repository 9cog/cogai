package defpackage;

import android.graphics.Insets;
import android.graphics.Rect;
/* compiled from: PG */
/* renamed from: bqx  reason: default package */
/* loaded from: classes.dex */
public final class bqx implements bqj {
    public final bqw a;
    public final long b;
    public final bqp c;
    public final String d;
    public final String e;
    public final bqi f;
    public final bqi g;
    public final brb h;
    public final bqz i;
    public final Insets j;
    private final String k;
    private final Rect l;

    public bqx() {
        throw null;
    }

    public static bqv a() {
        bqv bqvVar = new bqv();
        bqvVar.c(bqw.EMPTY);
        bqvVar.b(-1L);
        return bqvVar;
    }

    public static boolean b(bqw bqwVar) {
        if (bqwVar != bqw.SESSION_CREATED && bqwVar != bqw.SESSION_DESTROYED && bqwVar != bqw.SESSION_RESUMED && bqwVar != bqw.SESSION_PAUSED) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        bqp bqpVar;
        String str;
        String str2;
        String str3;
        bqi bqiVar;
        bqi bqiVar2;
        brb brbVar;
        bqz bqzVar;
        Insets insets;
        Rect rect;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqx) {
            bqx bqxVar = (bqx) obj;
            if (this.a.equals(bqxVar.a) && this.b == bqxVar.b && ((bqpVar = this.c) != null ? bqpVar.equals(bqxVar.c) : bqxVar.c == null) && ((str = this.d) != null ? str.equals(bqxVar.d) : bqxVar.d == null) && ((str2 = this.e) != null ? str2.equals(bqxVar.e) : bqxVar.e == null) && ((str3 = this.k) != null ? str3.equals(bqxVar.k) : bqxVar.k == null) && ((bqiVar = this.f) != null ? bqiVar.equals(bqxVar.f) : bqxVar.f == null) && ((bqiVar2 = this.g) != null ? bqiVar2.equals(bqxVar.g) : bqxVar.g == null) && ((brbVar = this.h) != null ? brbVar.equals(bqxVar.h) : bqxVar.h == null) && ((bqzVar = this.i) != null ? bqzVar.equals(bqxVar.i) : bqxVar.i == null) && ((insets = this.j) != null ? insets.equals(bqxVar.j) : bqxVar.j == null) && ((rect = this.l) != null ? rect.equals(bqxVar.l) : bqxVar.l == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10 = this.a.hashCode() ^ 1000003;
        bqp bqpVar = this.c;
        int i = 0;
        if (bqpVar == null) {
            hashCode = 0;
        } else {
            hashCode = bqpVar.hashCode();
        }
        long j = this.b;
        int i2 = ((((hashCode10 * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ hashCode) * 1000003;
        String str = this.d;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        String str2 = this.e;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        String str3 = this.k;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        bqi bqiVar = this.f;
        if (bqiVar == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bqiVar.hashCode();
        }
        int i6 = (i5 ^ hashCode5) * 1000003;
        bqi bqiVar2 = this.g;
        if (bqiVar2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = bqiVar2.hashCode();
        }
        int i7 = (i6 ^ hashCode6) * 1000003;
        brb brbVar = this.h;
        if (brbVar == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = brbVar.hashCode();
        }
        int i8 = (i7 ^ hashCode7) * 1000003;
        bqz bqzVar = this.i;
        if (bqzVar == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bqzVar.hashCode();
        }
        int i9 = (i8 ^ hashCode8) * 1000003;
        Insets insets = this.j;
        if (insets == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = insets.hashCode();
        }
        int i10 = (i9 ^ hashCode9) * 1000003;
        Rect rect = this.l;
        if (rect != null) {
            i = rect.hashCode();
        }
        return i10 ^ i;
    }

    public final String toString() {
        Rect rect = this.l;
        Insets insets = this.j;
        bqz bqzVar = this.i;
        brb brbVar = this.h;
        bqi bqiVar = this.g;
        bqi bqiVar2 = this.f;
        bqp bqpVar = this.c;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(bqpVar);
        String valueOf3 = String.valueOf(bqiVar2);
        String valueOf4 = String.valueOf(bqiVar);
        String valueOf5 = String.valueOf(brbVar);
        String valueOf6 = String.valueOf(bqzVar);
        String valueOf7 = String.valueOf(insets);
        String valueOf8 = String.valueOf(rect);
        return "UpdateEvent{type=" + valueOf + ", timestampMillis=" + this.b + ", contextUpdate=" + valueOf2 + ", parentSessionId=" + this.d + ", nodeId=" + this.e + ", parentId=" + this.k + ", autofillId=" + valueOf3 + ", parentAutofillId=" + valueOf4 + ", propertyUpdate=" + valueOf5 + ", contentUpdate=" + valueOf6 + ", insets=" + valueOf7 + ", bounds=" + valueOf8 + "}";
    }

    public bqx(bqw bqwVar, long j, bqp bqpVar, String str, String str2, String str3, bqi bqiVar, bqi bqiVar2, brb brbVar, bqz bqzVar, Insets insets, Rect rect) {
        this.a = bqwVar;
        this.b = j;
        this.c = bqpVar;
        this.d = str;
        this.e = str2;
        this.k = str3;
        this.f = bqiVar;
        this.g = bqiVar2;
        this.h = brbVar;
        this.i = bqzVar;
        this.j = insets;
        this.l = rect;
    }
}
