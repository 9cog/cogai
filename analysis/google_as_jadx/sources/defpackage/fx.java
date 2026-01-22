package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fx  reason: default package */
/* loaded from: classes.dex */
public final class fx implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ fz a;

    public fx(fz fzVar) {
        this.a = fzVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.a.u()) {
            fz fzVar = this.a;
            if (!fzVar.a.q) {
                View view = fzVar.c;
                if (view != null && view.isShown()) {
                    this.a.a.s();
                } else {
                    this.a.k();
                }
            }
        }
    }
}
