package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kjr  reason: default package */
/* loaded from: classes.dex */
public final class kjr extends ct {
    public final Rect b;
    private Drawable c;

    public kjr(Context context) {
        this(context, 0);
    }

    private static int r(Context context) {
        TypedValue o = knj.o(context, R.attr.materialAlertDialogTheme);
        if (o == null) {
            return 0;
        }
        return o.data;
    }

    @Override // defpackage.ct
    public final cu b() {
        cu b = super.b();
        Window window = b.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.c;
        if (drawable instanceof knm) {
            int i = wt.a;
            ((knm) drawable).l(wn.a(decorView));
        }
        Drawable drawable2 = this.c;
        Rect rect = this.b;
        window.setBackgroundDrawable(new InsetDrawable(drawable2, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new kjq(b, this.b));
        return b;
    }

    public final void l(View view) {
        super.k(view);
    }

    public final void m(CharSequence charSequence) {
        super.d(charSequence);
    }

    public final void n(int i, DialogInterface.OnClickListener onClickListener) {
        super.e(i, onClickListener);
    }

    public final void o(int i, DialogInterface.OnClickListener onClickListener) {
        super.g(i, onClickListener);
    }

    public final void p(CharSequence charSequence) {
        super.i(charSequence);
    }

    public final void q() {
        super.j(R.layout.keyboard_attribution_dialog);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kjr(Context context, int i) {
        super(r0 != 0 ? new os(r4, r0) : r4, i == 0 ? r(context) : i);
        int r = r(context);
        Context a = kpc.a(context, null, R.attr.alertDialogStyle, 2132017630);
        Context a2 = a();
        Resources.Theme theme = a2.getTheme();
        TypedArray b = kla.b(a2, null, kjs.a, R.attr.alertDialogStyle, 2132017630);
        int dimensionPixelSize = b.getDimensionPixelSize(2, a2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = b.getDimensionPixelSize(3, a2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = b.getDimensionPixelSize(1, a2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = b.getDimensionPixelSize(0, a2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        b.recycle();
        int layoutDirection = a2.getResources().getConfiguration().getLayoutDirection();
        this.b = new Rect(layoutDirection == 1 ? dimensionPixelSize3 : dimensionPixelSize, dimensionPixelSize2, layoutDirection != 1 ? dimensionPixelSize3 : dimensionPixelSize, dimensionPixelSize4);
        int j = kjt.j(a2, knj.p(a2, R.attr.colorSurface, getClass().getCanonicalName()));
        TypedArray obtainStyledAttributes = a2.obtainStyledAttributes(null, kjs.a, R.attr.alertDialogStyle, 2132017630);
        int color = obtainStyledAttributes.getColor(4, j);
        obtainStyledAttributes.recycle();
        knm knmVar = new knm(a2, null, R.attr.alertDialogStyle, 2132017630);
        knmVar.j(a2);
        knmVar.m(ColorStateList.valueOf(color));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(16844145, typedValue, true);
        float dimension = typedValue.getDimension(a().getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= 0.0f) {
            knmVar.c(knmVar.a.a.e(dimension));
        }
        this.c = knmVar;
    }
}
