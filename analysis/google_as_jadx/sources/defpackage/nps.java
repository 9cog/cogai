package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nps  reason: default package */
/* loaded from: classes.dex */
public final class nps implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public nps(Object obj, Object obj2, int i) {
        this.c = i;
        this.a = obj2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((npy) this.a).c.af(this.b);
                        return;
                    }
                    ((npy) this.b).c.ae((niy) this.a);
                    return;
                }
                ((npz) this.a).b.d(this.b);
                return;
            }
            ((npz) this.a).g(nkf.e.f(((StringBuilder) this.b).toString()), true);
            return;
        }
        nkf nkfVar = (nkf) this.a;
        Throwable th = nkfVar.p;
        ((npz) this.b).b.a(nkfVar.o, th);
    }

    public nps(Object obj, Object obj2, int i, byte[] bArr) {
        this.c = i;
        this.b = obj2;
        this.a = obj;
    }
}
