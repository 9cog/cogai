package defpackage;

import android.view.ViewTreeObserver;
/* compiled from: PG */
/* renamed from: hs  reason: default package */
/* loaded from: classes.dex */
final class hs implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public hs(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.b != 0) {
            if (!((hy) this.a).b.u()) {
                ((hy) this.a).b();
            }
            ViewTreeObserver viewTreeObserver = ((hy) this.a).getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
                return;
            }
            return;
        }
        hy hyVar = ((hu) this.a).d;
        if (hyVar.isAttachedToWindow() && hyVar.getGlobalVisibleRect(((hu) this.a).c)) {
            ((hu) this.a).n();
            super/*ke*/.s();
            return;
        }
        ((ke) this.a).k();
    }
}
