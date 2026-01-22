package defpackage;
/* compiled from: PG */
/* renamed from: npp  reason: default package */
/* loaded from: classes.dex */
abstract class npp implements Runnable {
    private final ngt a;

    /* JADX INFO: Access modifiers changed from: protected */
    public npp(ngt ngtVar) {
        this.a = ngtVar;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        ngt a = this.a.a();
        try {
            a();
        } finally {
            this.a.f(a);
        }
    }
}
