package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: kcy  reason: default package */
/* loaded from: classes.dex */
public final class kcy implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ogo.e(view, "v");
        view.removeOnAttachStateChangeListener(this);
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ogo.e(view, "v");
    }
}
