package defpackage;
/* compiled from: PG */
/* renamed from: nqf  reason: default package */
/* loaded from: classes.dex */
final class nqf implements Runnable {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public nqf(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((nqh) this.a).a.e();
                        return;
                    } else {
                        ((nqi) this.a).e.e();
                        return;
                    }
                }
                ((nqi) this.a).e.d();
                return;
            }
            ((nqi) this.a).e.f();
            return;
        }
        ((nqi) this.a).r();
    }
}
