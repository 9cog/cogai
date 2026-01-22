package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lzq  reason: default package */
/* loaded from: classes.dex */
public final class lzq implements lzb {
    final /* synthetic */ lzs a;
    final /* synthetic */ lzb b;

    public lzq(lzs lzsVar, lzb lzbVar) {
        this.a = lzsVar;
        this.b = lzbVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        if (!this.a.compareAndSet(lzr.NOT_RUN, lzr.STARTED)) {
            return mgb.G();
        }
        return this.b.a();
    }

    public final String toString() {
        return this.b.toString();
    }
}
