package defpackage;

import java.io.File;
/* compiled from: PG */
/* renamed from: ipk  reason: default package */
/* loaded from: classes.dex */
public final class ipk {
    public final ily a;
    public final File b;
    private final ikz c;
    private final ilg d;
    private final iog e;
    private final ioh f;
    private long g = -1;
    private iog h;

    /* JADX WARN: Type inference failed for: r0v7, types: [ioh, java.lang.Object] */
    public ipk(jgx jgxVar) {
        this.a = (ily) jgxVar.b;
        this.b = (File) jgxVar.e;
        this.e = (iog) jgxVar.f;
        this.f = jgxVar.d;
        this.c = (ikz) jgxVar.a;
        Object obj = jgxVar.c;
        this.d = (ilg) (obj == null ? ilg.a : obj);
    }

    public final int a() {
        return this.c.c(c().a());
    }

    public final long b() {
        long j = this.g;
        if (j < 0) {
            long a = this.d.a(this.b);
            this.g = a;
            return a;
        }
        return j;
    }

    public final iog c() {
        if (this.h == null) {
            iog iogVar = this.e;
            if (iogVar == null) {
                ioh iohVar = this.f;
                hgz.at(iohVar);
                iogVar = iohVar.a(this.a);
            }
            hgz.at(iogVar);
            this.h = iogVar;
        }
        return this.h;
    }

    public final String toString() {
        return this.a.toString();
    }
}
