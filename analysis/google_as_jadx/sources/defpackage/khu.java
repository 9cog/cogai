package defpackage;

import android.view.View;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: khu  reason: default package */
/* loaded from: classes.dex */
public final class khu implements wd {
    final /* synthetic */ CollapsingToolbarLayout a;

    public khu(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.a = collapsingToolbarLayout;
    }

    @Override // defpackage.wd
    public final xn a(View view, xn xnVar) {
        xn xnVar2;
        CollapsingToolbarLayout collapsingToolbarLayout = this.a;
        if (true != collapsingToolbarLayout.getFitsSystemWindows()) {
            xnVar2 = null;
        } else {
            xnVar2 = xnVar;
        }
        if (!Objects.equals(collapsingToolbarLayout.f, xnVar2)) {
            collapsingToolbarLayout.f = xnVar2;
            collapsingToolbarLayout.requestLayout();
        }
        return xnVar.k();
    }
}
