package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bqc  reason: default package */
/* loaded from: classes.dex */
public final class bqc {
    public final int a;
    public final int b;
    public final String c;
    public final lgq d;
    private final lgq e;
    private final Object f;
    private final Bundle g;

    public bqc() {
        throw null;
    }

    public static bqb a() {
        bqb bqbVar = new bqb();
        int i = lgq.d;
        lgq lgqVar = lmc.a;
        if (lgqVar != null) {
            bqbVar.a = lgqVar;
            bqbVar.d(Bundle.EMPTY);
            return bqbVar;
        }
        throw new NullPointerException("Null hiddenEntityConfidence");
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqc) {
            bqc bqcVar = (bqc) obj;
            if (this.a == bqcVar.a && this.b == bqcVar.b && this.c.equals(bqcVar.c) && hie.T(this.d, bqcVar.d) && hie.T(this.e, bqcVar.e) && ((obj2 = this.f) != null ? obj2.equals(bqcVar.f) : bqcVar.f == null) && this.g.equals(bqcVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        Object obj = this.f;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return this.g.hashCode() ^ (((hashCode2 * (-721379959)) ^ hashCode) * 1000003);
    }

    public final String toString() {
        Bundle bundle = this.g;
        Object obj = this.f;
        lgq lgqVar = this.e;
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(lgqVar);
        String valueOf3 = String.valueOf(obj);
        String valueOf4 = String.valueOf(bundle);
        return "AiaiTextSelectionResponse{startIndex=" + this.a + ", endIndex=" + this.b + ", id=" + this.c + ", entityConfidence=" + valueOf + ", hiddenEntityConfidence=" + valueOf2 + ", textClassification=null, systemRepresentation=" + valueOf3 + ", extras=" + valueOf4 + "}";
    }

    public bqc(int i, int i2, String str, lgq lgqVar, lgq lgqVar2, Object obj, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = lgqVar;
        this.e = lgqVar2;
        this.f = obj;
        this.g = bundle;
    }
}
