package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
/* compiled from: PG */
/* renamed from: khp  reason: default package */
/* loaded from: classes.dex */
public final class khp extends vu {
    final /* synthetic */ AppBarLayout a;
    final /* synthetic */ CoordinatorLayout b;
    final /* synthetic */ AppBarLayout.BaseBehavior d;

    public khp(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
        this.a = appBarLayout;
        this.b = coordinatorLayout;
        this.d = baseBehavior;
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        View am;
        super.c(view, xqVar);
        xqVar.o(ScrollView.class.getName());
        if (this.a.f() != 0 && (am = AppBarLayout.BaseBehavior.am(this.b)) != null) {
            AppBarLayout appBarLayout = this.a;
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (((khs) appBarLayout.getChildAt(i).getLayoutParams()).a != 0) {
                    if (this.d.ag() != (-this.a.f())) {
                        xqVar.h(xp.b);
                        xqVar.t(true);
                    }
                    if (this.d.ag() != 0) {
                        if (am.canScrollVertically(-1)) {
                            if ((-this.a.b()) != 0) {
                                xqVar.h(xp.c);
                                xqVar.t(true);
                                return;
                            }
                            return;
                        }
                        xqVar.h(xp.c);
                        xqVar.t(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // defpackage.vu
    public final boolean i(View view, int i, Bundle bundle) {
        if (i == 4096) {
            this.a.i(false);
            return true;
        } else if (i == 8192) {
            if (this.d.ag() != 0) {
                View am = AppBarLayout.BaseBehavior.am(this.b);
                if (am.canScrollVertically(-1)) {
                    int i2 = -this.a.b();
                    if (i2 != 0) {
                        this.d.an(this.b, this.a, am, i2, new int[]{0, 0});
                        return true;
                    }
                } else {
                    this.a.i(true);
                    return true;
                }
            }
            return false;
        } else {
            return super.i(view, i, bundle);
        }
    }
}
