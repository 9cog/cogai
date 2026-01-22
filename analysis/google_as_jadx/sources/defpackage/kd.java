package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kd  reason: default package */
/* loaded from: classes.dex */
public final class kd implements Runnable {
    final /* synthetic */ ke a;
    private final /* synthetic */ int b;

    public kd(ke keVar, int i) {
        this.b = i;
        this.a = keVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            this.a.q();
            return;
        }
        je jeVar = this.a.e;
        if (jeVar != null && jeVar.isAttachedToWindow() && this.a.e.getCount() > this.a.e.getChildCount()) {
            int childCount = this.a.e.getChildCount();
            ke keVar = this.a;
            if (childCount <= keVar.k) {
                keVar.r.setInputMethodMode(2);
                this.a.s();
            }
        }
    }
}
