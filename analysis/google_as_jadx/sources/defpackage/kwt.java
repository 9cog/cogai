package defpackage;
/* compiled from: PG */
/* renamed from: kwt  reason: default package */
/* loaded from: classes.dex */
public final class kwt implements lzc {
    final /* synthetic */ kwl a;
    final /* synthetic */ lzc b;

    public kwt(kwl kwlVar, lzc lzcVar) {
        this.a = kwlVar;
        this.b = lzcVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        kwl f = kvr.f(kvr.e(), this.a);
        try {
            man a = this.b.a(obj);
            if (a != null) {
                return a;
            }
            throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
        } finally {
        }
    }

    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
