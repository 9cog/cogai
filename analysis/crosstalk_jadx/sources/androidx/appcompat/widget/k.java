package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.a2;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: b  reason: collision with root package name */
    private static final PorterDuff.Mode f1197b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    private static k f1198c;

    /* renamed from: a  reason: collision with root package name */
    private a2 f1199a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements a2.f {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1200a = {h.e.R, h.e.P, h.e.f9165a};

        /* renamed from: b  reason: collision with root package name */
        private final int[] f1201b = {h.e.f9179o, h.e.B, h.e.f9184t, h.e.f9180p, h.e.f9181q, h.e.f9183s, h.e.f9182r};

        /* renamed from: c  reason: collision with root package name */
        private final int[] f1202c = {h.e.O, h.e.Q, h.e.f9175k, h.e.K, h.e.L, h.e.M, h.e.N};

        /* renamed from: d  reason: collision with root package name */
        private final int[] f1203d = {h.e.f9187w, h.e.f9173i, h.e.f9186v};

        /* renamed from: e  reason: collision with root package name */
        private final int[] f1204e = {h.e.J, h.e.S};

        /* renamed from: f  reason: collision with root package name */
        private final int[] f1205f = {h.e.f9167c, h.e.f9171g, h.e.f9168d, h.e.f9172h};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i10) {
            int c10 = g2.c(context, h.a.f9137w);
            return new ColorStateList(new int[][]{g2.f1161b, g2.f1164e, g2.f1162c, g2.f1168i}, new int[]{g2.b(context, h.a.f9135u), androidx.core.graphics.a.g(c10, i10), androidx.core.graphics.a.g(c10, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, g2.c(context, h.a.f9134t));
        }

        private ColorStateList j(Context context) {
            return h(context, g2.c(context, h.a.f9135u));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            int i10 = h.a.f9139y;
            ColorStateList e10 = g2.e(context, i10);
            if (e10 == null || !e10.isStateful()) {
                iArr[0] = g2.f1161b;
                iArr2[0] = g2.b(context, i10);
                iArr[1] = g2.f1165f;
                iArr2[1] = g2.c(context, h.a.f9136v);
                iArr[2] = g2.f1168i;
                iArr2[2] = g2.c(context, i10);
            } else {
                int[] iArr3 = g2.f1161b;
                iArr[0] = iArr3;
                iArr2[0] = e10.getColorForState(iArr3, 0);
                iArr[1] = g2.f1165f;
                iArr2[1] = g2.c(context, h.a.f9136v);
                iArr[2] = g2.f1168i;
                iArr2[2] = e10.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(a2 a2Var, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable j10 = a2Var.j(context, h.e.F);
            Drawable j11 = a2Var.j(context, h.e.G);
            if ((j10 instanceof BitmapDrawable) && j10.getIntrinsicWidth() == dimensionPixelSize && j10.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) j10;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j10.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j10.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((j11 instanceof BitmapDrawable) && j11.getIntrinsicWidth() == dimensionPixelSize && j11.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j11;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j11.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j11.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, 16908288);
            layerDrawable.setId(1, 16908303);
            layerDrawable.setId(2, 16908301);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            if (m1.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = k.f1197b;
            }
            drawable.setColorFilter(k.e(i10, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[RETURN] */
        @Override // androidx.appcompat.widget.a2.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean a(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z9;
            PorterDuff.Mode mode = k.f1197b;
            int i12 = 16842801;
            if (f(this.f1200a, i10)) {
                i12 = h.a.f9138x;
            } else if (f(this.f1202c, i10)) {
                i12 = h.a.f9136v;
            } else if (f(this.f1203d, i10)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else if (i10 == h.e.f9185u) {
                i12 = 16842800;
                i11 = Math.round(40.8f);
                z9 = true;
                if (z9) {
                    if (m1.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(k.e(g2.c(context, i12), mode));
                    if (i11 != -1) {
                        drawable.setAlpha(i11);
                    }
                    return true;
                }
                return false;
            } else if (i10 != h.e.f9176l) {
                i11 = -1;
                z9 = false;
                i12 = 0;
                if (z9) {
                }
            }
            i11 = -1;
            z9 = true;
            if (z9) {
            }
        }

        @Override // androidx.appcompat.widget.a2.f
        public PorterDuff.Mode b(int i10) {
            if (i10 == h.e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.a2.f
        public Drawable c(a2 a2Var, Context context, int i10) {
            int i11;
            if (i10 == h.e.f9174j) {
                return new LayerDrawable(new Drawable[]{a2Var.j(context, h.e.f9173i), a2Var.j(context, h.e.f9175k)});
            }
            if (i10 == h.e.f9189y) {
                i11 = h.d.f9158i;
            } else if (i10 == h.e.f9188x) {
                i11 = h.d.f9159j;
            } else if (i10 != h.e.f9190z) {
                return null;
            } else {
                i11 = h.d.f9160k;
            }
            return l(a2Var, context, i11);
        }

        @Override // androidx.appcompat.widget.a2.f
        public ColorStateList d(Context context, int i10) {
            if (i10 == h.e.f9177m) {
                return i.a.a(context, h.c.f9146e);
            }
            if (i10 == h.e.I) {
                return i.a.a(context, h.c.f9149h);
            }
            if (i10 == h.e.H) {
                return k(context);
            }
            if (i10 == h.e.f9170f) {
                return j(context);
            }
            if (i10 == h.e.f9166b) {
                return g(context);
            }
            if (i10 == h.e.f9169e) {
                return i(context);
            }
            if (i10 == h.e.D || i10 == h.e.E) {
                return i.a.a(context, h.c.f9148g);
            }
            if (f(this.f1201b, i10)) {
                return g2.e(context, h.a.f9138x);
            }
            if (f(this.f1204e, i10)) {
                return i.a.a(context, h.c.f9145d);
            }
            if (f(this.f1205f, i10)) {
                return i.a.a(context, h.c.f9144c);
            }
            if (i10 == h.e.A) {
                return i.a.a(context, h.c.f9147f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.a2.f
        public boolean e(Context context, int i10, Drawable drawable) {
            Drawable findDrawableByLayerId;
            int c10;
            if (i10 == h.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(16908288);
                int i11 = h.a.f9138x;
                m(findDrawableByLayerId2, g2.c(context, i11), k.f1197b);
                m(layerDrawable.findDrawableByLayerId(16908303), g2.c(context, i11), k.f1197b);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                c10 = g2.c(context, h.a.f9136v);
            } else if (i10 != h.e.f9189y && i10 != h.e.f9188x && i10 != h.e.f9190z) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m(layerDrawable2.findDrawableByLayerId(16908288), g2.b(context, h.a.f9138x), k.f1197b);
                Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(16908303);
                int i12 = h.a.f9136v;
                m(findDrawableByLayerId3, g2.c(context, i12), k.f1197b);
                findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(16908301);
                c10 = g2.c(context, i12);
            }
            m(findDrawableByLayerId, c10, k.f1197b);
            return true;
        }
    }

    public static synchronized k b() {
        k kVar;
        synchronized (k.class) {
            if (f1198c == null) {
                h();
            }
            kVar = f1198c;
        }
        return kVar;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter l10;
        synchronized (k.class) {
            l10 = a2.l(i10, mode);
        }
        return l10;
    }

    public static synchronized void h() {
        synchronized (k.class) {
            if (f1198c == null) {
                k kVar = new k();
                f1198c = kVar;
                kVar.f1199a = a2.h();
                f1198c.f1199a.u(new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void i(Drawable drawable, j2 j2Var, int[] iArr) {
        a2.w(drawable, j2Var, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f1199a.j(context, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable d(Context context, int i10, boolean z9) {
        return this.f1199a.k(context, i10, z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList f(Context context, int i10) {
        return this.f1199a.m(context, i10);
    }

    public synchronized void g(Context context) {
        this.f1199a.s(context);
    }
}
