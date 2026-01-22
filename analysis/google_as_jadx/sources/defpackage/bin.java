package defpackage;

import android.app.ActionBar;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.as.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
/* compiled from: PG */
/* renamed from: bin  reason: default package */
/* loaded from: classes.dex */
public class bin extends ah {
    private bio p;

    public final bio e() {
        if (this.p == null) {
            this.p = new bio(new pac(this, null));
        }
        return this.p;
    }

    @Override // defpackage.ni, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (bj().a() == 0) {
            finishAfterTransition();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, oft] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, oft] */
    @Override // defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        if (Build.VERSION.SDK_INT >= 35) {
            int i2 = nl.a;
            nz nzVar = nz.a;
            oa oaVar = new oa(0, 0, nzVar);
            oa oaVar2 = new oa(nl.a, nl.b, nzVar);
            View decorView = getWindow().getDecorView();
            ogo.d(decorView, "window.decorView");
            ?? r0 = oaVar.c;
            Resources resources = decorView.getResources();
            ogo.d(resources, "view.resources");
            boolean booleanValue = ((Boolean) r0.a(resources)).booleanValue();
            ?? r02 = oaVar2.c;
            Resources resources2 = decorView.getResources();
            ogo.d(resources2, "view.resources");
            boolean booleanValue2 = ((Boolean) r02.a(resources2)).booleanValue();
            np npVar = new np();
            Window window = getWindow();
            ogo.d(window, "window");
            npVar.ah(oaVar, oaVar2, window, decorView, booleanValue, booleanValue2);
            Window window2 = getWindow();
            ogo.d(window2, "window");
            npVar.ag(window2);
            View findViewById = findViewById(16908290);
            wd wdVar = new wd() { // from class: bip
                @Override // defpackage.wd
                public final xn a(View view, xn xnVar) {
                    ni niVar = ni.this;
                    um f = xnVar.f(143);
                    view.setPadding(f.b, niVar.getWindow().getDecorView().getRootWindowInsets().getInsets(1).top, f.d, f.e);
                    ViewGroup viewGroup = (ViewGroup) view;
                    viewGroup.setClipToPadding(false);
                    viewGroup.setClipChildren(false);
                    return xn.a;
                }
            };
            int i3 = wt.a;
            wn.i(findViewById, wdVar);
        }
        super.onCreate(bundle);
        if (bjd.a(this)) {
            setTheme(2132018676);
        }
        bio e = e();
        LayoutInflater layoutInflater = getLayoutInflater();
        boolean z = e.e;
        boolean a = bjd.a(this);
        e.f = a;
        if (true != a) {
            i = R.layout.collapsing_toolbar_base_layout;
        } else {
            i = R.layout.settingslib_expressive_collapsing_toolbar_base_layout;
        }
        View inflate = layoutInflater.inflate(i, (ViewGroup) null, false);
        if (inflate instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) inflate;
        }
        e.a = (CollapsingToolbarLayout) inflate.findViewById(R.id.collapsing_toolbar);
        e.b = (AppBarLayout) inflate.findViewById(R.id.app_bar);
        CollapsingToolbarLayout collapsingToolbarLayout = e.a;
        if (collapsingToolbarLayout != null) {
            kkt kktVar = collapsingToolbarLayout.a;
            kktVar.s = 1.1f;
            kktVar.t = 3;
            wp wpVar = new wp(null);
            if (kktVar.w != wpVar) {
                kktVar.w = wpVar;
                kktVar.g(true);
            }
        }
        AppBarLayout appBarLayout = e.b;
        if (appBarLayout != null) {
            AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
            ((AppBarLayout.BaseBehavior) behavior).b = new kjt((byte[]) null);
            ((td) appBarLayout.getLayoutParams()).b(behavior);
        }
        e.d = (FrameLayout) inflate.findViewById(R.id.content_frame);
        e.c = (Toolbar) inflate.findViewById(R.id.action_bar);
        pac pacVar = e.g;
        super.setActionBar(e.c);
        ActionBar actionBar = super.getActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setHomeButtonEnabled(true);
            if (e.f) {
                actionBar.setHomeAsUpIndicator(R.drawable.settingslib_expressive_icon_back);
            }
            actionBar.setDisplayShowTitleEnabled(true);
        }
        super.setContentView(inflate);
    }

    @Override // android.app.Activity
    public final boolean onNavigateUp() {
        if (bj().a() > 0) {
            bj().Z();
        }
        if (bj().a() == 0) {
            finishAfterTransition();
            return true;
        }
        return true;
    }

    @Override // defpackage.ni, android.app.Activity
    public final void setContentView(int i) {
        bio bioVar = this.p;
        ViewGroup viewGroup = bioVar == null ? (ViewGroup) findViewById(R.id.content_frame) : bioVar.d;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        LayoutInflater.from(this).inflate(i, viewGroup);
    }

    @Override // android.app.Activity
    public final void setTitle(int i) {
        setTitle(getText(i));
    }

    @Override // android.app.Activity
    public final void setTitle(CharSequence charSequence) {
        bio e = e();
        CollapsingToolbarLayout collapsingToolbarLayout = e.a;
        if (collapsingToolbarLayout != null) {
            collapsingToolbarLayout.e(charSequence);
        }
        super.setTitle(charSequence);
    }

    @Override // defpackage.ni, android.app.Activity
    public final void setContentView(View view) {
        bio bioVar = this.p;
        ViewGroup viewGroup = bioVar == null ? (ViewGroup) findViewById(R.id.content_frame) : bioVar.d;
        if (viewGroup != null) {
            viewGroup.addView(view);
        }
    }

    @Override // defpackage.ni, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        bio bioVar = this.p;
        ViewGroup viewGroup = bioVar == null ? (ViewGroup) findViewById(R.id.content_frame) : bioVar.d;
        if (viewGroup != null) {
            viewGroup.addView(view, layoutParams);
        }
    }
}
