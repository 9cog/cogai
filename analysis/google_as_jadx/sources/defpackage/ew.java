package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ew  reason: default package */
/* loaded from: classes.dex */
public final class ew implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ fa a;

    public ew(fa faVar) {
        this.a = faVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.a.u() && this.a.b.size() > 0 && !((ke) ((hla) this.a.b.get(0)).c).q) {
            View view = this.a.d;
            if (view != null && view.isShown()) {
                for (hla hlaVar : this.a.b) {
                    ((ke) hlaVar.c).s();
                }
                return;
            }
            this.a.k();
        }
    }
}
