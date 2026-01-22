package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: eay  reason: default package */
/* loaded from: classes.dex */
public final class eay {
    public final boolean a;
    public final Optional b;
    private final long c;
    private final long d;

    public eay() {
        throw null;
    }

    public static eay a() {
        return new eay(true, Optional.empty(), 0L, 0L);
    }

    public final boolean b(long j) {
        if (j >= this.c && j <= this.d) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eay) {
            eay eayVar = (eay) obj;
            if (this.a == eayVar.a && this.b.equals(eayVar.b) && this.c == eayVar.c && this.d == eayVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        long j = this.c;
        long j2 = this.d;
        return ((((int) (j ^ (j >>> 32))) ^ ((((i ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003)) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        String obj = this.b.toString();
        return "ClearDataRequest{clearAll=" + this.a + ", clearByPackage=" + obj + ", startTimeMs=" + this.c + ", endTimeMs=" + this.d + "}";
    }

    public eay(boolean z, Optional optional, long j, long j2) {
        this.a = z;
        if (optional == null) {
            throw new NullPointerException("Null clearByPackage");
        }
        this.b = optional;
        this.c = j;
        this.d = j2;
    }
}
