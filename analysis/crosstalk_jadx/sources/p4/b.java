package p4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f12598a = true;

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f12599b = {16842919};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f12600c = {16843623, 16842908};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f12601d = {16842908};

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f12602e = {16843623};

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f12603f = {16842913, 16842919};

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f12604g = {16842913, 16843623, 16842908};

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f12605h = {16842913, 16842908};

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f12606i = {16842913, 16843623};

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f12607j = {16842913};

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f12608k = {16842910, 16842919};

    /* renamed from: l  reason: collision with root package name */
    static final String f12609l = b.class.getSimpleName();

    /* loaded from: classes.dex */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static Drawable b(Context context, int i10) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(g4.a.g(context, x3.b.f16117f, ColorStateList.valueOf(0)), null, new InsetDrawable((Drawable) gradientDrawable, i10, i10, i10, i10));
        }
    }

    private b() {
    }

    public static Drawable a(Context context, int i10) {
        return a.b(context, i10);
    }

    public static ColorStateList b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 22 && i10 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f12608k, 0)) != 0) {
                Log.w(f12609l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
            }
            return colorStateList;
        }
        return ColorStateList.valueOf(0);
    }

    public static boolean c(int[] iArr) {
        boolean z9 = false;
        boolean z10 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z9 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z10 = true;
            }
        }
        return z9 && z10;
    }
}
