package defpackage;
/* compiled from: PG */
/* renamed from: kli  reason: default package */
/* loaded from: classes.dex */
final class kli implements Runnable {
    final /* synthetic */ kll a;
    private final /* synthetic */ int b;

    public kli(kll kllVar, int i) {
        this.b = i;
        this.a = kllVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            this.a.e();
            return;
        }
        kll kllVar = this.a;
        ((kmg) kllVar.getCurrentDrawable()).m(false, false, true);
        if (kllVar.getProgressDrawable() == null || !kllVar.getProgressDrawable().isVisible()) {
            if (kllVar.getIndeterminateDrawable() != null && kllVar.getIndeterminateDrawable().isVisible()) {
                return;
            }
            kllVar.setVisibility(4);
        }
    }
}
