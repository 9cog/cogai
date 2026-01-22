package defpackage;
/* compiled from: PG */
/* renamed from: npx  reason: default package */
/* loaded from: classes.dex */
final class npx implements Runnable {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public npx(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ((npz) this.a).b.b();
        } else {
            ((npy) this.a).c.ag();
        }
    }
}
