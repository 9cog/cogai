package defpackage;

import j$.util.Optional;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: boa  reason: default package */
/* loaded from: classes.dex */
public final class boa {
    public final String a;
    public final bnz b;
    public final boq c;
    public final gax d;
    public final int e;
    public final long f;
    public final Optional g;
    public final Optional h;
    public final Optional i;
    public final Optional j;
    private final Optional k;

    static {
        b(bnz.a("", ""), boq.d(""), gax.UNKNOWN, 0, 0L);
    }

    public boa() {
        throw null;
    }

    public static bny a() {
        bny bnyVar = new bny(null);
        String uuid = UUID.randomUUID().toString();
        if (uuid != null) {
            bnyVar.a = uuid;
            bnyVar.e();
            return bnyVar;
        }
        throw new NullPointerException("Null id");
    }

    public static boa b(bnz bnzVar, boq boqVar, gax gaxVar, int i, long j) {
        bny a = a();
        a.b = bnzVar;
        a.e();
        a.c = boqVar;
        a.b(gaxVar);
        a.c(i);
        a.d(j);
        return a.a();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof boa) {
            boa boaVar = (boa) obj;
            if (this.a.equals(boaVar.a) && this.b.equals(boaVar.b) && this.c.equals(boaVar.c) && this.d.equals(boaVar.d) && this.e == boaVar.e && this.f == boaVar.f && this.g.equals(boaVar.g) && this.h.equals(boaVar.h) && this.i.equals(boaVar.i) && this.k.equals(boaVar.k) && this.j.equals(boaVar.j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * (-721379959)) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
        long j = this.f;
        long j2 = j ^ (j >>> 32);
        int hashCode2 = (((((((((hashCode * 1000003) ^ this.e) * 1000003) ^ ((int) j2)) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
        return this.j.hashCode() ^ (((hashCode2 * 1000003) ^ this.k.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.j;
        Optional optional2 = this.k;
        Optional optional3 = this.i;
        Optional optional4 = this.h;
        Optional optional5 = this.g;
        gax gaxVar = this.d;
        boq boqVar = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(boqVar);
        String valueOf3 = String.valueOf(gaxVar);
        String valueOf4 = String.valueOf(optional5);
        String valueOf5 = String.valueOf(optional4);
        String valueOf6 = String.valueOf(optional3);
        String valueOf7 = String.valueOf(optional2);
        String valueOf8 = String.valueOf(optional);
        return "AutofillCandidate{id=" + this.a + ", entity=" + valueOf + ", templateIdx=0, source=" + valueOf2 + ", candidateProviderType=" + valueOf3 + ", count=" + this.e + ", latestTimestamp=" + this.f + ", attributionText=" + valueOf4 + ", startIcon=" + valueOf5 + ", actionOnSelect=" + valueOf6 + ", containsEntireClipdata=" + valueOf7 + ", presenter=" + valueOf8 + "}";
    }

    public boa(String str, bnz bnzVar, boq boqVar, gax gaxVar, int i, long j, Optional optional, Optional optional2, Optional optional3, Optional optional4, Optional optional5) {
        this.a = str;
        this.b = bnzVar;
        this.c = boqVar;
        this.d = gaxVar;
        this.e = i;
        this.f = j;
        this.g = optional;
        this.h = optional2;
        this.i = optional3;
        this.k = optional4;
        this.j = optional5;
    }
}
