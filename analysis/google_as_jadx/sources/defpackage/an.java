package defpackage;

import android.view.View;
import android.view.ViewGroup;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: an  reason: default package */
/* loaded from: classes.dex */
public final class an implements View.OnAttachStateChangeListener {
    final /* synthetic */ bn a;
    final /* synthetic */ ao b;

    public an(ao aoVar, bn bnVar) {
        this.b = aoVar;
        this.a = bnVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        bn bnVar = this.a;
        bnVar.d();
        cf.c((ViewGroup) bnVar.a.P.getParent(), this.b.a).g();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
