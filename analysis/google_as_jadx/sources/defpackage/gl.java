package defpackage;

import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gl  reason: default package */
/* loaded from: classes.dex */
public final class gl implements Runnable {
    final /* synthetic */ gq a;
    private final go b;

    public gl(gq gqVar, go goVar) {
        this.a = gqVar;
        this.b = goVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fe feVar;
        fg fgVar = this.a.c;
        if (fgVar != null && (feVar = fgVar.b) != null) {
            feVar.C(fgVar);
        }
        View view = (View) this.a.f;
        if (view != null && view.getWindowToken() != null && this.b.h()) {
            this.a.i = this.b;
        }
        this.a.k = null;
    }
}
