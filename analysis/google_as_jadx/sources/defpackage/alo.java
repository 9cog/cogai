package defpackage;

import android.graphics.Rect;
import android.view.View;
/* compiled from: PG */
/* renamed from: alo  reason: default package */
/* loaded from: classes.dex */
final class alo implements wd {
    final /* synthetic */ alw a;
    private final Rect b = new Rect();

    public alo(alw alwVar) {
        this.a = alwVar;
    }

    @Override // defpackage.wd
    public final xn a(View view, xn xnVar) {
        xn d = wt.d(view, xnVar);
        if (d.q()) {
            return d;
        }
        Rect rect = this.b;
        rect.left = d.b();
        rect.top = d.d();
        rect.right = d.c();
        rect.bottom = d.a();
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            xn c = wt.c(this.a.getChildAt(i), d);
            rect.left = Math.min(c.b(), rect.left);
            rect.top = Math.min(c.d(), rect.top);
            rect.right = Math.min(c.c(), rect.right);
            rect.bottom = Math.min(c.a(), rect.bottom);
        }
        xe xeVar = new xe(d);
        xeVar.c(um.b(rect.left, rect.top, rect.right, rect.bottom));
        return xeVar.a();
    }
}
