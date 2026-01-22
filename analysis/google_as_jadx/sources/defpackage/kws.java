package defpackage;
/* compiled from: PG */
/* renamed from: kws  reason: default package */
/* loaded from: classes.dex */
public final class kws implements lzb {
    final /* synthetic */ kwl a;
    final /* synthetic */ lzb b;

    public kws(kwl kwlVar, lzb lzbVar) {
        this.a = kwlVar;
        this.b = lzbVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        nvp e = kvr.e();
        kwl f = kvr.f(e, this.a);
        try {
            man a = this.b.a();
            kvr.f(e, f);
            ogo.d(a, "wrapInTrace(...)");
            return a;
        } finally {
        }
    }

    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
