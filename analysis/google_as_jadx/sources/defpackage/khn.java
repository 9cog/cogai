package defpackage;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: khn  reason: default package */
/* loaded from: classes.dex */
public final class khn implements wd {
    final /* synthetic */ AppBarLayout a;

    public khn(AppBarLayout appBarLayout) {
        this.a = appBarLayout;
    }

    @Override // defpackage.wd
    public final xn a(View view, xn xnVar) {
        xn xnVar2;
        AppBarLayout appBarLayout = this.a;
        if (true != appBarLayout.getFitsSystemWindows()) {
            xnVar2 = null;
        } else {
            xnVar2 = xnVar;
        }
        if (!Objects.equals(appBarLayout.c, xnVar2)) {
            appBarLayout.c = xnVar2;
            appBarLayout.k();
            appBarLayout.requestLayout();
        }
        return xnVar;
    }
}
