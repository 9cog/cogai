package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: kle  reason: default package */
/* loaded from: classes.dex */
public final class kle implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        int i = wt.a;
        wl.i(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
