package defpackage;
/* compiled from: PG */
/* renamed from: nqe  reason: default package */
/* loaded from: classes.dex */
final class nqe implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ nqi b;
    private final /* synthetic */ int c;

    public nqe(nqi nqiVar, int i, int i2) {
        this.c = i2;
        this.a = i;
        this.b = nqiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                this.b.e.l(this.a);
                return;
            }
            this.b.e.g(this.a);
            return;
        }
        this.b.e.k(this.a);
    }
}
