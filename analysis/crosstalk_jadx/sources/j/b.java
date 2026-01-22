package j;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
/* loaded from: classes.dex */
public class b extends Drawable implements Drawable.Callback {

    /* renamed from: e  reason: collision with root package name */
    private d f10736e;

    /* renamed from: f  reason: collision with root package name */
    private Rect f10737f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f10738g;

    /* renamed from: h  reason: collision with root package name */
    private Drawable f10739h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f10741j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f10743l;

    /* renamed from: m  reason: collision with root package name */
    private Runnable f10744m;

    /* renamed from: n  reason: collision with root package name */
    private long f10745n;

    /* renamed from: o  reason: collision with root package name */
    private long f10746o;

    /* renamed from: p  reason: collision with root package name */
    private c f10747p;

    /* renamed from: i  reason: collision with root package name */
    private int f10740i = 255;

    /* renamed from: k  reason: collision with root package name */
    private int f10742k = -1;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0151b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c implements Drawable.Callback {

        /* renamed from: e  reason: collision with root package name */
        private Drawable.Callback f10749e;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f10749e;
            this.f10749e = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f10749e = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            Drawable.Callback callback = this.f10749e;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j10);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f10749e;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* renamed from: a  reason: collision with root package name */
        final b f10750a;

        /* renamed from: b  reason: collision with root package name */
        Resources f10751b;

        /* renamed from: c  reason: collision with root package name */
        int f10752c;

        /* renamed from: d  reason: collision with root package name */
        int f10753d;

        /* renamed from: e  reason: collision with root package name */
        int f10754e;

        /* renamed from: f  reason: collision with root package name */
        SparseArray<Drawable.ConstantState> f10755f;

        /* renamed from: g  reason: collision with root package name */
        Drawable[] f10756g;

        /* renamed from: h  reason: collision with root package name */
        int f10757h;

        /* renamed from: i  reason: collision with root package name */
        boolean f10758i;

        /* renamed from: j  reason: collision with root package name */
        boolean f10759j;

        /* renamed from: k  reason: collision with root package name */
        Rect f10760k;

        /* renamed from: l  reason: collision with root package name */
        boolean f10761l;

        /* renamed from: m  reason: collision with root package name */
        boolean f10762m;

        /* renamed from: n  reason: collision with root package name */
        int f10763n;

        /* renamed from: o  reason: collision with root package name */
        int f10764o;

        /* renamed from: p  reason: collision with root package name */
        int f10765p;

        /* renamed from: q  reason: collision with root package name */
        int f10766q;

        /* renamed from: r  reason: collision with root package name */
        boolean f10767r;

        /* renamed from: s  reason: collision with root package name */
        int f10768s;

        /* renamed from: t  reason: collision with root package name */
        boolean f10769t;

        /* renamed from: u  reason: collision with root package name */
        boolean f10770u;

        /* renamed from: v  reason: collision with root package name */
        boolean f10771v;

        /* renamed from: w  reason: collision with root package name */
        boolean f10772w;

        /* renamed from: x  reason: collision with root package name */
        boolean f10773x;

        /* renamed from: y  reason: collision with root package name */
        boolean f10774y;

        /* renamed from: z  reason: collision with root package name */
        int f10775z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(d dVar, b bVar, Resources resources) {
            this.f10758i = false;
            this.f10761l = false;
            this.f10773x = true;
            this.A = 0;
            this.B = 0;
            this.f10750a = bVar;
            this.f10751b = resources != null ? resources : dVar != null ? dVar.f10751b : null;
            int f10 = b.f(resources, dVar != null ? dVar.f10752c : 0);
            this.f10752c = f10;
            if (dVar == null) {
                this.f10756g = new Drawable[10];
                this.f10757h = 0;
                return;
            }
            this.f10753d = dVar.f10753d;
            this.f10754e = dVar.f10754e;
            this.f10771v = true;
            this.f10772w = true;
            this.f10758i = dVar.f10758i;
            this.f10761l = dVar.f10761l;
            this.f10773x = dVar.f10773x;
            this.f10774y = dVar.f10774y;
            this.f10775z = dVar.f10775z;
            this.A = dVar.A;
            this.B = dVar.B;
            this.C = dVar.C;
            this.D = dVar.D;
            this.E = dVar.E;
            this.F = dVar.F;
            this.G = dVar.G;
            this.H = dVar.H;
            this.I = dVar.I;
            if (dVar.f10752c == f10) {
                if (dVar.f10759j) {
                    this.f10760k = dVar.f10760k != null ? new Rect(dVar.f10760k) : null;
                    this.f10759j = true;
                }
                if (dVar.f10762m) {
                    this.f10763n = dVar.f10763n;
                    this.f10764o = dVar.f10764o;
                    this.f10765p = dVar.f10765p;
                    this.f10766q = dVar.f10766q;
                    this.f10762m = true;
                }
            }
            if (dVar.f10767r) {
                this.f10768s = dVar.f10768s;
                this.f10767r = true;
            }
            if (dVar.f10769t) {
                this.f10770u = dVar.f10770u;
                this.f10769t = true;
            }
            Drawable[] drawableArr = dVar.f10756g;
            this.f10756g = new Drawable[drawableArr.length];
            this.f10757h = dVar.f10757h;
            SparseArray<Drawable.ConstantState> sparseArray = dVar.f10755f;
            this.f10755f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f10757h);
            int i10 = this.f10757h;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f10755f.put(i11, constantState);
                    } else {
                        this.f10756g[i11] = drawableArr[i11];
                    }
                }
            }
        }

        private void e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f10755f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f10756g[this.f10755f.keyAt(i10)] = s(this.f10755f.valueAt(i10).newDrawable(this.f10751b));
                }
                this.f10755f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                androidx.core.graphics.drawable.a.m(drawable, this.f10775z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f10750a);
            return mutate;
        }

        public final int a(Drawable drawable) {
            int i10 = this.f10757h;
            if (i10 >= this.f10756g.length) {
                o(i10, i10 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f10750a);
            this.f10756g[i10] = drawable;
            this.f10757h++;
            this.f10754e = drawable.getChangingConfigurations() | this.f10754e;
            p();
            this.f10760k = null;
            this.f10759j = false;
            this.f10762m = false;
            this.f10771v = false;
            return i10;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i10 = this.f10757h;
                Drawable[] drawableArr = this.f10756g;
                for (int i11 = 0; i11 < i10; i11++) {
                    Drawable drawable = drawableArr[i11];
                    if (drawable != null && androidx.core.graphics.drawable.a.b(drawable)) {
                        androidx.core.graphics.drawable.a.a(drawableArr[i11], theme);
                        this.f10754e |= drawableArr[i11].getChangingConfigurations();
                    }
                }
                y(C0151b.c(theme));
            }
        }

        public boolean c() {
            if (this.f10771v) {
                return this.f10772w;
            }
            e();
            this.f10771v = true;
            int i10 = this.f10757h;
            Drawable[] drawableArr = this.f10756g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getConstantState() == null) {
                    this.f10772w = false;
                    return false;
                }
            }
            this.f10772w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i10 = this.f10757h;
            Drawable[] drawableArr = this.f10756g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f10755f.get(i11);
                    if (constantState != null && C0151b.a(constantState)) {
                        return true;
                    }
                } else if (androidx.core.graphics.drawable.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f10762m = true;
            e();
            int i10 = this.f10757h;
            Drawable[] drawableArr = this.f10756g;
            this.f10764o = -1;
            this.f10763n = -1;
            this.f10766q = 0;
            this.f10765p = 0;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f10763n) {
                    this.f10763n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f10764o) {
                    this.f10764o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f10765p) {
                    this.f10765p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f10766q) {
                    this.f10766q = minimumHeight;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final int f() {
            return this.f10756g.length;
        }

        public final Drawable g(int i10) {
            int indexOfKey;
            Drawable drawable = this.f10756g[i10];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f10755f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i10)) < 0) {
                return null;
            }
            Drawable s9 = s(this.f10755f.valueAt(indexOfKey).newDrawable(this.f10751b));
            this.f10756g[i10] = s9;
            this.f10755f.removeAt(indexOfKey);
            if (this.f10755f.size() == 0) {
                this.f10755f = null;
            }
            return s9;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f10753d | this.f10754e;
        }

        public final int h() {
            return this.f10757h;
        }

        public final int i() {
            if (!this.f10762m) {
                d();
            }
            return this.f10764o;
        }

        public final int j() {
            if (!this.f10762m) {
                d();
            }
            return this.f10766q;
        }

        public final int k() {
            if (!this.f10762m) {
                d();
            }
            return this.f10765p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f10758i) {
                return null;
            }
            Rect rect2 = this.f10760k;
            if (rect2 != null || this.f10759j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i10 = this.f10757h;
            Drawable[] drawableArr = this.f10756g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i12 = rect3.left;
                    if (i12 > rect.left) {
                        rect.left = i12;
                    }
                    int i13 = rect3.top;
                    if (i13 > rect.top) {
                        rect.top = i13;
                    }
                    int i14 = rect3.right;
                    if (i14 > rect.right) {
                        rect.right = i14;
                    }
                    int i15 = rect3.bottom;
                    if (i15 > rect.bottom) {
                        rect.bottom = i15;
                    }
                }
            }
            this.f10759j = true;
            this.f10760k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f10762m) {
                d();
            }
            return this.f10763n;
        }

        public final int n() {
            if (this.f10767r) {
                return this.f10768s;
            }
            e();
            int i10 = this.f10757h;
            Drawable[] drawableArr = this.f10756g;
            int opacity = i10 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i11 = 1; i11 < i10; i11++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i11].getOpacity());
            }
            this.f10768s = opacity;
            this.f10767r = true;
            return opacity;
        }

        public void o(int i10, int i11) {
            Drawable[] drawableArr = new Drawable[i11];
            Drawable[] drawableArr2 = this.f10756g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i10);
            }
            this.f10756g = drawableArr;
        }

        void p() {
            this.f10767r = false;
            this.f10769t = false;
        }

        public final boolean q() {
            return this.f10761l;
        }

        abstract void r();

        public final void t(boolean z9) {
            this.f10761l = z9;
        }

        public final void u(int i10) {
            this.A = i10;
        }

        public final void v(int i10) {
            this.B = i10;
        }

        final boolean w(int i10, int i11) {
            int i12 = this.f10757h;
            Drawable[] drawableArr = this.f10756g;
            boolean z9 = false;
            for (int i13 = 0; i13 < i12; i13++) {
                Drawable drawable = drawableArr[i13];
                if (drawable != null) {
                    boolean m10 = Build.VERSION.SDK_INT >= 23 ? androidx.core.graphics.drawable.a.m(drawable, i10) : false;
                    if (i13 == i11) {
                        z9 = m10;
                    }
                }
            }
            this.f10775z = i10;
            return z9;
        }

        public final void x(boolean z9) {
            this.f10758i = z9;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f10751b = resources;
                int f10 = b.f(resources, this.f10752c);
                int i10 = this.f10752c;
                this.f10752c = f10;
                if (i10 != f10) {
                    this.f10762m = false;
                    this.f10759j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.f10747p == null) {
            this.f10747p = new c();
        }
        drawable.setCallback(this.f10747p.b(drawable.getCallback()));
        try {
            if (this.f10736e.A <= 0 && this.f10741j) {
                drawable.setAlpha(this.f10740i);
            }
            d dVar = this.f10736e;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    androidx.core.graphics.drawable.a.o(drawable, dVar.F);
                }
                d dVar2 = this.f10736e;
                if (dVar2.I) {
                    androidx.core.graphics.drawable.a.p(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f10736e.f10773x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
            }
            androidx.core.graphics.drawable.a.j(drawable, this.f10736e.C);
            Rect rect = this.f10737f;
            if (rect != null) {
                androidx.core.graphics.drawable.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f10747p.a());
        }
    }

    private boolean e() {
        return isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1;
    }

    static int f(Resources resources, int i10) {
        if (resources != null) {
            i10 = resources.getDisplayMetrics().densityDpi;
        }
        if (i10 == 0) {
            return 160;
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void a(boolean z9) {
        boolean z10;
        Drawable drawable;
        boolean z11 = true;
        this.f10741j = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f10738g;
        if (drawable2 != null) {
            long j10 = this.f10745n;
            if (j10 != 0) {
                if (j10 <= uptimeMillis) {
                    drawable2.setAlpha(this.f10740i);
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j10 - uptimeMillis) * 255)) / this.f10736e.A)) * this.f10740i) / 255);
                    z10 = true;
                    drawable = this.f10739h;
                    if (drawable != null) {
                        long j11 = this.f10746o;
                        if (j11 != 0) {
                            if (j11 > uptimeMillis) {
                                drawable.setAlpha(((((int) ((j11 - uptimeMillis) * 255)) / this.f10736e.B) * this.f10740i) / 255);
                                if (z9 && z11) {
                                    scheduleSelf(this.f10744m, uptimeMillis + 16);
                                    return;
                                }
                                return;
                            }
                            drawable.setVisible(false, false);
                            this.f10739h = null;
                        }
                        z11 = z10;
                        if (z9) {
                            return;
                        }
                        return;
                    }
                    this.f10746o = 0L;
                    z11 = z10;
                    if (z9) {
                    }
                }
            }
            z10 = false;
            drawable = this.f10739h;
            if (drawable != null) {
            }
            this.f10746o = 0L;
            z11 = z10;
            if (z9) {
            }
        }
        this.f10745n = 0L;
        z10 = false;
        drawable = this.f10739h;
        if (drawable != null) {
        }
        this.f10746o = 0L;
        z11 = z10;
        if (z9) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f10736e.b(theme);
    }

    d b() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f10742k;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f10736e.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f10739h;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean g(int i10) {
        Runnable runnable;
        if (i10 == this.f10742k) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f10736e.B > 0) {
            Drawable drawable = this.f10739h;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f10738g;
            if (drawable2 != null) {
                this.f10739h = drawable2;
                this.f10746o = this.f10736e.B + uptimeMillis;
            } else {
                this.f10739h = null;
                this.f10746o = 0L;
            }
        } else {
            Drawable drawable3 = this.f10738g;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i10 >= 0) {
            d dVar = this.f10736e;
            if (i10 < dVar.f10757h) {
                Drawable g10 = dVar.g(i10);
                this.f10738g = g10;
                this.f10742k = i10;
                if (g10 != null) {
                    int i11 = this.f10736e.A;
                    if (i11 > 0) {
                        this.f10745n = uptimeMillis + i11;
                    }
                    d(g10);
                }
                if (this.f10745n == 0 || this.f10746o != 0) {
                    runnable = this.f10744m;
                    if (runnable != null) {
                        this.f10744m = new a();
                    } else {
                        unscheduleSelf(runnable);
                    }
                    a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f10738g = null;
        this.f10742k = -1;
        if (this.f10745n == 0) {
        }
        runnable = this.f10744m;
        if (runnable != null) {
        }
        a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10740i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f10736e.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f10736e.c()) {
            this.f10736e.f10753d = getChangingConfigurations();
            return this.f10736e;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f10738g;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f10737f;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f10736e.q()) {
            return this.f10736e.i();
        }
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f10736e.q()) {
            return this.f10736e.m();
        }
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f10736e.q()) {
            return this.f10736e.j();
        }
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f10736e.q()) {
            return this.f10736e.k();
        }
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f10738g;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f10736e.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            C0151b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect l10 = this.f10736e.l();
        if (l10 != null) {
            rect.set(l10);
            padding = (l10.right | ((l10.left | l10.top) | l10.bottom)) != 0;
        } else {
            Drawable drawable = this.f10738g;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(d dVar) {
        this.f10736e = dVar;
        int i10 = this.f10742k;
        if (i10 >= 0) {
            Drawable g10 = dVar.g(i10);
            this.f10738g = g10;
            if (g10 != null) {
                d(g10);
            }
        }
        this.f10739h = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(Resources resources) {
        this.f10736e.y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f10736e;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable != this.f10738g || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f10736e.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z9;
        Drawable drawable = this.f10739h;
        boolean z10 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f10739h = null;
            z9 = true;
        } else {
            z9 = false;
        }
        Drawable drawable2 = this.f10738g;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f10741j) {
                this.f10738g.setAlpha(this.f10740i);
            }
        }
        if (this.f10746o != 0) {
            this.f10746o = 0L;
            z9 = true;
        }
        if (this.f10745n != 0) {
            this.f10745n = 0L;
        } else {
            z10 = z9;
        }
        if (z10) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f10743l && super.mutate() == this) {
            d b10 = b();
            b10.r();
            h(b10);
            this.f10743l = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f10739h;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f10738g;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        return this.f10736e.w(i10, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f10739h;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        Drawable drawable2 = this.f10738g;
        if (drawable2 != null) {
            return drawable2.setLevel(i10);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f10739h;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f10738g;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        if (drawable != this.f10738g || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f10741j && this.f10740i == i10) {
            return;
        }
        this.f10741j = true;
        this.f10740i = i10;
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            if (this.f10745n == 0) {
                drawable.setAlpha(i10);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z9) {
        d dVar = this.f10736e;
        if (dVar.C != z9) {
            dVar.C = z9;
            Drawable drawable = this.f10738g;
            if (drawable != null) {
                androidx.core.graphics.drawable.a.j(drawable, z9);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f10736e;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f10738g;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z9) {
        d dVar = this.f10736e;
        if (dVar.f10773x != z9) {
            dVar.f10773x = z9;
            Drawable drawable = this.f10738g;
            if (drawable != null) {
                drawable.setDither(z9);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.k(drawable, f10, f11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        Rect rect = this.f10737f;
        if (rect == null) {
            this.f10737f = new Rect(i10, i11, i12, i13);
        } else {
            rect.set(i10, i11, i12, i13);
        }
        Drawable drawable = this.f10738g;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.l(drawable, i10, i11, i12, i13);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f10736e;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            androidx.core.graphics.drawable.a.o(this.f10738g, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f10736e;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            androidx.core.graphics.drawable.a.p(this.f10738g, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        boolean visible = super.setVisible(z9, z10);
        Drawable drawable = this.f10739h;
        if (drawable != null) {
            drawable.setVisible(z9, z10);
        }
        Drawable drawable2 = this.f10738g;
        if (drawable2 != null) {
            drawable2.setVisible(z9, z10);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f10738g || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
