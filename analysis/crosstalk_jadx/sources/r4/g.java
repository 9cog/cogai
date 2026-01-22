package r4;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import r4.k;
import r4.l;
import r4.m;
/* loaded from: classes.dex */
public class g extends Drawable implements androidx.core.graphics.drawable.j, n {
    private static final String B = g.class.getSimpleName();
    private static final Paint C;
    private boolean A;

    /* renamed from: e  reason: collision with root package name */
    private c f15024e;

    /* renamed from: f  reason: collision with root package name */
    private final m.g[] f15025f;

    /* renamed from: g  reason: collision with root package name */
    private final m.g[] f15026g;

    /* renamed from: h  reason: collision with root package name */
    private final BitSet f15027h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f15028i;

    /* renamed from: j  reason: collision with root package name */
    private final Matrix f15029j;

    /* renamed from: k  reason: collision with root package name */
    private final Path f15030k;

    /* renamed from: l  reason: collision with root package name */
    private final Path f15031l;

    /* renamed from: m  reason: collision with root package name */
    private final RectF f15032m;

    /* renamed from: n  reason: collision with root package name */
    private final RectF f15033n;

    /* renamed from: o  reason: collision with root package name */
    private final Region f15034o;

    /* renamed from: p  reason: collision with root package name */
    private final Region f15035p;

    /* renamed from: q  reason: collision with root package name */
    private k f15036q;

    /* renamed from: r  reason: collision with root package name */
    private final Paint f15037r;

    /* renamed from: s  reason: collision with root package name */
    private final Paint f15038s;

    /* renamed from: t  reason: collision with root package name */
    private final q4.a f15039t;

    /* renamed from: u  reason: collision with root package name */
    private final l.b f15040u;

    /* renamed from: v  reason: collision with root package name */
    private final l f15041v;

    /* renamed from: w  reason: collision with root package name */
    private PorterDuffColorFilter f15042w;

    /* renamed from: x  reason: collision with root package name */
    private PorterDuffColorFilter f15043x;

    /* renamed from: y  reason: collision with root package name */
    private int f15044y;

    /* renamed from: z  reason: collision with root package name */
    private final RectF f15045z;

    /* loaded from: classes.dex */
    class a implements l.b {
        a() {
        }

        @Override // r4.l.b
        public void a(m mVar, Matrix matrix, int i10) {
            g.this.f15027h.set(i10 + 4, mVar.e());
            g.this.f15026g[i10] = mVar.f(matrix);
        }

        @Override // r4.l.b
        public void b(m mVar, Matrix matrix, int i10) {
            g.this.f15027h.set(i10, mVar.e());
            g.this.f15025f[i10] = mVar.f(matrix);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements k.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f15047a;

        b(float f10) {
            this.f15047a = f10;
        }

        @Override // r4.k.c
        public r4.c a(r4.c cVar) {
            return cVar instanceof i ? cVar : new r4.b(this.f15047a, cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class c extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        k f15049a;

        /* renamed from: b  reason: collision with root package name */
        j4.a f15050b;

        /* renamed from: c  reason: collision with root package name */
        ColorFilter f15051c;

        /* renamed from: d  reason: collision with root package name */
        ColorStateList f15052d;

        /* renamed from: e  reason: collision with root package name */
        ColorStateList f15053e;

        /* renamed from: f  reason: collision with root package name */
        ColorStateList f15054f;

        /* renamed from: g  reason: collision with root package name */
        ColorStateList f15055g;

        /* renamed from: h  reason: collision with root package name */
        PorterDuff.Mode f15056h;

        /* renamed from: i  reason: collision with root package name */
        Rect f15057i;

        /* renamed from: j  reason: collision with root package name */
        float f15058j;

        /* renamed from: k  reason: collision with root package name */
        float f15059k;

        /* renamed from: l  reason: collision with root package name */
        float f15060l;

        /* renamed from: m  reason: collision with root package name */
        int f15061m;

        /* renamed from: n  reason: collision with root package name */
        float f15062n;

        /* renamed from: o  reason: collision with root package name */
        float f15063o;

        /* renamed from: p  reason: collision with root package name */
        float f15064p;

        /* renamed from: q  reason: collision with root package name */
        int f15065q;

        /* renamed from: r  reason: collision with root package name */
        int f15066r;

        /* renamed from: s  reason: collision with root package name */
        int f15067s;

        /* renamed from: t  reason: collision with root package name */
        int f15068t;

        /* renamed from: u  reason: collision with root package name */
        boolean f15069u;

        /* renamed from: v  reason: collision with root package name */
        Paint.Style f15070v;

        public c(c cVar) {
            this.f15052d = null;
            this.f15053e = null;
            this.f15054f = null;
            this.f15055g = null;
            this.f15056h = PorterDuff.Mode.SRC_IN;
            this.f15057i = null;
            this.f15058j = 1.0f;
            this.f15059k = 1.0f;
            this.f15061m = 255;
            this.f15062n = 0.0f;
            this.f15063o = 0.0f;
            this.f15064p = 0.0f;
            this.f15065q = 0;
            this.f15066r = 0;
            this.f15067s = 0;
            this.f15068t = 0;
            this.f15069u = false;
            this.f15070v = Paint.Style.FILL_AND_STROKE;
            this.f15049a = cVar.f15049a;
            this.f15050b = cVar.f15050b;
            this.f15060l = cVar.f15060l;
            this.f15051c = cVar.f15051c;
            this.f15052d = cVar.f15052d;
            this.f15053e = cVar.f15053e;
            this.f15056h = cVar.f15056h;
            this.f15055g = cVar.f15055g;
            this.f15061m = cVar.f15061m;
            this.f15058j = cVar.f15058j;
            this.f15067s = cVar.f15067s;
            this.f15065q = cVar.f15065q;
            this.f15069u = cVar.f15069u;
            this.f15059k = cVar.f15059k;
            this.f15062n = cVar.f15062n;
            this.f15063o = cVar.f15063o;
            this.f15064p = cVar.f15064p;
            this.f15066r = cVar.f15066r;
            this.f15068t = cVar.f15068t;
            this.f15054f = cVar.f15054f;
            this.f15070v = cVar.f15070v;
            if (cVar.f15057i != null) {
                this.f15057i = new Rect(cVar.f15057i);
            }
        }

        public c(k kVar, j4.a aVar) {
            this.f15052d = null;
            this.f15053e = null;
            this.f15054f = null;
            this.f15055g = null;
            this.f15056h = PorterDuff.Mode.SRC_IN;
            this.f15057i = null;
            this.f15058j = 1.0f;
            this.f15059k = 1.0f;
            this.f15061m = 255;
            this.f15062n = 0.0f;
            this.f15063o = 0.0f;
            this.f15064p = 0.0f;
            this.f15065q = 0;
            this.f15066r = 0;
            this.f15067s = 0;
            this.f15068t = 0;
            this.f15069u = false;
            this.f15070v = Paint.Style.FILL_AND_STROKE;
            this.f15049a = kVar;
            this.f15050b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f15028i = true;
            return gVar;
        }
    }

    static {
        Paint paint = new Paint(1);
        C = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.e(context, attributeSet, i10, i11).m());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g(c cVar) {
        this.f15025f = new m.g[4];
        this.f15026g = new m.g[4];
        this.f15027h = new BitSet(8);
        this.f15029j = new Matrix();
        this.f15030k = new Path();
        this.f15031l = new Path();
        this.f15032m = new RectF();
        this.f15033n = new RectF();
        this.f15034o = new Region();
        this.f15035p = new Region();
        Paint paint = new Paint(1);
        this.f15037r = paint;
        Paint paint2 = new Paint(1);
        this.f15038s = paint2;
        this.f15039t = new q4.a();
        this.f15041v = Looper.getMainLooper().getThread() == Thread.currentThread() ? l.k() : new l();
        this.f15045z = new RectF();
        this.A = true;
        this.f15024e = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        h0();
        g0(getState());
        this.f15040u = new a();
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    private float E() {
        if (N()) {
            return this.f15038s.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean L() {
        c cVar = this.f15024e;
        int i10 = cVar.f15065q;
        return i10 != 1 && cVar.f15066r > 0 && (i10 == 2 || V());
    }

    private boolean M() {
        Paint.Style style = this.f15024e.f15070v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean N() {
        Paint.Style style = this.f15024e.f15070v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f15038s.getStrokeWidth() > 0.0f;
    }

    private void P() {
        super.invalidateSelf();
    }

    private void S(Canvas canvas) {
        if (L()) {
            canvas.save();
            U(canvas);
            if (this.A) {
                int width = (int) (this.f15045z.width() - getBounds().width());
                int height = (int) (this.f15045z.height() - getBounds().height());
                if (width < 0 || height < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap createBitmap = Bitmap.createBitmap(((int) this.f15045z.width()) + (this.f15024e.f15066r * 2) + width, ((int) this.f15045z.height()) + (this.f15024e.f15066r * 2) + height, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f10 = (getBounds().left - this.f15024e.f15066r) - width;
                float f11 = (getBounds().top - this.f15024e.f15066r) - height;
                canvas2.translate(-f10, -f11);
                n(canvas2);
                canvas.drawBitmap(createBitmap, f10, f11, (Paint) null);
                createBitmap.recycle();
            } else {
                n(canvas);
            }
            canvas.restore();
        }
    }

    private static int T(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void U(Canvas canvas) {
        canvas.translate(z(), A());
    }

    private PorterDuffColorFilter f(Paint paint, boolean z9) {
        if (z9) {
            int color = paint.getColor();
            int l10 = l(color);
            this.f15044y = l10;
            if (l10 != color) {
                return new PorterDuffColorFilter(l10, PorterDuff.Mode.SRC_IN);
            }
            return null;
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f15024e.f15058j != 1.0f) {
            this.f15029j.reset();
            Matrix matrix = this.f15029j;
            float f10 = this.f15024e.f15058j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f15029j);
        }
        path.computeBounds(this.f15045z, true);
    }

    private boolean g0(int[] iArr) {
        boolean z9;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f15024e.f15052d == null || color2 == (colorForState2 = this.f15024e.f15052d.getColorForState(iArr, (color2 = this.f15037r.getColor())))) {
            z9 = false;
        } else {
            this.f15037r.setColor(colorForState2);
            z9 = true;
        }
        if (this.f15024e.f15053e == null || color == (colorForState = this.f15024e.f15053e.getColorForState(iArr, (color = this.f15038s.getColor())))) {
            return z9;
        }
        this.f15038s.setColor(colorForState);
        return true;
    }

    private boolean h0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f15042w;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f15043x;
        c cVar = this.f15024e;
        this.f15042w = k(cVar.f15055g, cVar.f15056h, this.f15037r, true);
        c cVar2 = this.f15024e;
        this.f15043x = k(cVar2.f15054f, cVar2.f15056h, this.f15038s, false);
        c cVar3 = this.f15024e;
        if (cVar3.f15069u) {
            this.f15039t.d(cVar3.f15055g.getColorForState(getState(), 0));
        }
        return (w0.c.a(porterDuffColorFilter, this.f15042w) && w0.c.a(porterDuffColorFilter2, this.f15043x)) ? false : true;
    }

    private void i() {
        k y9 = C().y(new b(-E()));
        this.f15036q = y9;
        this.f15041v.d(y9, this.f15024e.f15059k, t(), this.f15031l);
    }

    private void i0() {
        float K = K();
        this.f15024e.f15066r = (int) Math.ceil(0.75f * K);
        this.f15024e.f15067s = (int) Math.ceil(K * 0.25f);
        h0();
        P();
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z9) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z9) {
            colorForState = l(colorForState);
        }
        this.f15044y = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z9) {
        return (colorStateList == null || mode == null) ? f(paint, z9) : j(colorStateList, mode, z9);
    }

    public static g m(Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(g4.a.c(context, x3.b.colorSurface, g.class.getSimpleName()));
        }
        g gVar = new g();
        gVar.O(context);
        gVar.Y(colorStateList);
        gVar.X(f10);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.f15027h.cardinality() > 0) {
            Log.w(B, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f15024e.f15067s != 0) {
            canvas.drawPath(this.f15030k, this.f15039t.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f15025f[i10].b(this.f15039t, this.f15024e.f15066r, canvas);
            this.f15026g[i10].b(this.f15039t, this.f15024e.f15066r, canvas);
        }
        if (this.A) {
            int z9 = z();
            int A = A();
            canvas.translate(-z9, -A);
            canvas.drawPath(this.f15030k, C);
            canvas.translate(z9, A);
        }
    }

    private void o(Canvas canvas) {
        q(canvas, this.f15037r, this.f15030k, this.f15024e.f15049a, s());
    }

    private void q(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
            return;
        }
        float a10 = kVar.t().a(rectF) * this.f15024e.f15059k;
        canvas.drawRoundRect(rectF, a10, a10, paint);
    }

    private RectF t() {
        this.f15033n.set(s());
        float E = E();
        this.f15033n.inset(E, E);
        return this.f15033n;
    }

    public int A() {
        c cVar = this.f15024e;
        return (int) (cVar.f15067s * Math.cos(Math.toRadians(cVar.f15068t)));
    }

    public int B() {
        return this.f15024e.f15066r;
    }

    public k C() {
        return this.f15024e.f15049a;
    }

    public ColorStateList D() {
        return this.f15024e.f15053e;
    }

    public float F() {
        return this.f15024e.f15060l;
    }

    public ColorStateList G() {
        return this.f15024e.f15055g;
    }

    public float H() {
        return this.f15024e.f15049a.r().a(s());
    }

    public float I() {
        return this.f15024e.f15049a.t().a(s());
    }

    public float J() {
        return this.f15024e.f15064p;
    }

    public float K() {
        return u() + J();
    }

    public void O(Context context) {
        this.f15024e.f15050b = new j4.a(context);
        i0();
    }

    public boolean Q() {
        j4.a aVar = this.f15024e.f15050b;
        return aVar != null && aVar.d();
    }

    public boolean R() {
        return this.f15024e.f15049a.u(s());
    }

    public boolean V() {
        return (R() || this.f15030k.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void W(r4.c cVar) {
        setShapeAppearanceModel(this.f15024e.f15049a.x(cVar));
    }

    public void X(float f10) {
        c cVar = this.f15024e;
        if (cVar.f15063o != f10) {
            cVar.f15063o = f10;
            i0();
        }
    }

    public void Y(ColorStateList colorStateList) {
        c cVar = this.f15024e;
        if (cVar.f15052d != colorStateList) {
            cVar.f15052d = colorStateList;
            onStateChange(getState());
        }
    }

    public void Z(float f10) {
        c cVar = this.f15024e;
        if (cVar.f15059k != f10) {
            cVar.f15059k = f10;
            this.f15028i = true;
            invalidateSelf();
        }
    }

    public void a0(int i10, int i11, int i12, int i13) {
        c cVar = this.f15024e;
        if (cVar.f15057i == null) {
            cVar.f15057i = new Rect();
        }
        this.f15024e.f15057i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void b0(float f10) {
        c cVar = this.f15024e;
        if (cVar.f15062n != f10) {
            cVar.f15062n = f10;
            i0();
        }
    }

    public void c0(float f10, int i10) {
        f0(f10);
        e0(ColorStateList.valueOf(i10));
    }

    public void d0(float f10, ColorStateList colorStateList) {
        f0(f10);
        e0(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f15037r.setColorFilter(this.f15042w);
        int alpha = this.f15037r.getAlpha();
        this.f15037r.setAlpha(T(alpha, this.f15024e.f15061m));
        this.f15038s.setColorFilter(this.f15043x);
        this.f15038s.setStrokeWidth(this.f15024e.f15060l);
        int alpha2 = this.f15038s.getAlpha();
        this.f15038s.setAlpha(T(alpha2, this.f15024e.f15061m));
        if (this.f15028i) {
            i();
            g(s(), this.f15030k);
            this.f15028i = false;
        }
        S(canvas);
        if (M()) {
            o(canvas);
        }
        if (N()) {
            r(canvas);
        }
        this.f15037r.setAlpha(alpha);
        this.f15038s.setAlpha(alpha2);
    }

    public void e0(ColorStateList colorStateList) {
        c cVar = this.f15024e;
        if (cVar.f15053e != colorStateList) {
            cVar.f15053e = colorStateList;
            onStateChange(getState());
        }
    }

    public void f0(float f10) {
        this.f15024e.f15060l = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f15024e.f15061m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f15024e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f15024e.f15065q == 2) {
            return;
        }
        if (R()) {
            outline.setRoundRect(getBounds(), H() * this.f15024e.f15059k);
            return;
        }
        g(s(), this.f15030k);
        i4.c.i(outline, this.f15030k);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f15024e.f15057i;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f15034o.set(getBounds());
        g(s(), this.f15030k);
        this.f15035p.setPath(this.f15030k, this.f15034o);
        this.f15034o.op(this.f15035p, Region.Op.DIFFERENCE);
        return this.f15034o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void h(RectF rectF, Path path) {
        l lVar = this.f15041v;
        c cVar = this.f15024e;
        lVar.e(cVar.f15049a, cVar.f15059k, rectF, this.f15040u, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f15028i = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f15024e.f15055g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f15024e.f15054f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f15024e.f15053e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f15024e.f15052d) != null && colorStateList4.isStateful())));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int l(int i10) {
        float K = K() + x();
        j4.a aVar = this.f15024e.f15050b;
        return aVar != null ? aVar.c(i10, K) : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f15024e = new c(this.f15024e);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f15028i = true;
        super.onBoundsChange(rect);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.n.b
    public boolean onStateChange(int[] iArr) {
        boolean z9 = g0(iArr) || h0();
        if (z9) {
            invalidateSelf();
        }
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f15024e.f15049a, rectF);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r(Canvas canvas) {
        q(canvas, this.f15038s, this.f15031l, this.f15036q, t());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public RectF s() {
        this.f15032m.set(getBounds());
        return this.f15032m;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f15024e;
        if (cVar.f15061m != i10) {
            cVar.f15061m = i10;
            P();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15024e.f15051c = colorFilter;
        P();
    }

    @Override // r4.n
    public void setShapeAppearanceModel(k kVar) {
        this.f15024e.f15049a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f15024e.f15055g = colorStateList;
        h0();
        P();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f15024e;
        if (cVar.f15056h != mode) {
            cVar.f15056h = mode;
            h0();
            P();
        }
    }

    public float u() {
        return this.f15024e.f15063o;
    }

    public ColorStateList v() {
        return this.f15024e.f15052d;
    }

    public float w() {
        return this.f15024e.f15059k;
    }

    public float x() {
        return this.f15024e.f15062n;
    }

    public int y() {
        return this.f15044y;
    }

    public int z() {
        c cVar = this.f15024e;
        return (int) (cVar.f15067s * Math.sin(Math.toRadians(cVar.f15068t)));
    }
}
