package defpackage;
/* compiled from: PG */
/* renamed from: nnp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nnp implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ nnp(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ((nns) this.a).b.e();
                    return;
                } else {
                    ((nnq) this.a).c.b();
                    return;
                }
            }
            ((nnq) this.a).c.e();
            return;
        }
        ((nnq) this.a).c.b();
    }
}
