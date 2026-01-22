package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kmv  reason: default package */
/* loaded from: classes.dex */
public final class kmv extends hk {
    private static final int[][] a = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    private ColorStateList b;
    private boolean c;

    public kmv(Context context, AttributeSet attributeSet) {
        super(kpc.a(context, attributeSet, R.attr.radioButtonStyle, 2132019575), attributeSet);
        Context context2 = getContext();
        TypedArray b = kla.b(context2, attributeSet, kmw.a, R.attr.radioButtonStyle, 2132019575);
        if (b.hasValue(0)) {
            setButtonTintList(knj.l(context2, b, 0));
        }
        this.c = b.getBoolean(1, false);
        b.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.c && getButtonTintList() == null) {
            this.c = true;
            if (this.b == null) {
                int g = kjt.g(this, R.attr.colorControlActivated);
                int g2 = kjt.g(this, R.attr.colorOnSurface);
                int g3 = kjt.g(this, R.attr.colorSurface);
                int[][] iArr = a;
                int length = iArr.length;
                this.b = new ColorStateList(iArr, new int[]{kjt.i(g3, g, 1.0f), kjt.i(g3, g2, 0.54f), kjt.i(g3, g2, 0.38f), kjt.i(g3, g2, 0.38f)});
            }
            setButtonTintList(this.b);
        }
    }
}
