package defpackage;

import android.widget.PopupWindow;
/* compiled from: PG */
/* renamed from: fp  reason: default package */
/* loaded from: classes.dex */
final class fp implements PopupWindow.OnDismissListener {
    final /* synthetic */ fq a;

    public fp(fq fqVar) {
        this.a = fqVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
