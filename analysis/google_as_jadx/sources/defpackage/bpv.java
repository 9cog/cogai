package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bpv  reason: default package */
/* loaded from: classes.dex */
public final class bpv {
    public final int a;
    public final int b;
    public final lgq c;
    public final Bundle d;
    private final Object e;

    public bpv() {
        throw null;
    }

    public static bpv a(int i, int i2, lgq lgqVar, Object obj, Bundle bundle) {
        lgq lgqVar2;
        Bundle bundle2;
        bpu bpuVar = new bpu();
        bpuVar.a(Bundle.EMPTY);
        bpuVar.a = i;
        bpuVar.b = i2;
        bpuVar.f = (byte) 3;
        if (lgqVar != null) {
            bpuVar.c = lgqVar;
            bpuVar.d = obj;
            bpuVar.a(bundle);
            if (bpuVar.f == 3 && (lgqVar2 = bpuVar.c) != null && (bundle2 = bpuVar.e) != null) {
                return new bpv(bpuVar.a, bpuVar.b, lgqVar2, bpuVar.d, bundle2);
            }
            StringBuilder sb = new StringBuilder();
            if ((bpuVar.f & 1) == 0) {
                sb.append(" startIndex");
            }
            if ((bpuVar.f & 2) == 0) {
                sb.append(" endIndex");
            }
            if (bpuVar.c == null) {
                sb.append(" entityConfidence");
            }
            if (bpuVar.e == null) {
                sb.append(" extras");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        throw new NullPointerException("Null entityConfidence");
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpv) {
            bpv bpvVar = (bpv) obj;
            if (this.a == bpvVar.a && this.b == bpvVar.b && hie.T(this.c, bpvVar.c) && ((obj2 = this.e) != null ? obj2.equals(bpvVar.e) : bpvVar.e == null) && this.d.equals(bpvVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
        Object obj = this.e;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return this.d.hashCode() ^ (((hashCode2 * (-721379959)) ^ hashCode) * 1000003);
    }

    public final String toString() {
        Bundle bundle = this.d;
        Object obj = this.e;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(obj);
        String valueOf3 = String.valueOf(bundle);
        return "AiaiTextLink{startIndex=" + this.a + ", endIndex=" + this.b + ", entityConfidence=" + valueOf + ", urlSpan=null, systemRepresentation=" + valueOf2 + ", extras=" + valueOf3 + "}";
    }

    public bpv(int i, int i2, lgq lgqVar, Object obj, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = lgqVar;
        this.e = obj;
        this.d = bundle;
    }
}
