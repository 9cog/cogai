package defpackage;

import android.support.v7.widget.ActionBarOverlayLayout;
/* compiled from: PG */
/* renamed from: gg  reason: default package */
/* loaded from: classes.dex */
public final class gg implements Runnable {
    final /* synthetic */ ActionBarOverlayLayout a;
    private final /* synthetic */ int b;

    public gg(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.b = i;
        this.a = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            this.a.b();
            this.a.i = this.a.c.animate().translationY(0.0f).setListener(this.a.j);
            return;
        }
        this.a.b();
        this.a.i = this.a.c.animate().translationY(-this.a.c.getHeight()).setListener(this.a.j);
    }
}
