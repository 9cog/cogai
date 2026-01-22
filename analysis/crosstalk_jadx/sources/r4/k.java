package r4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
/* loaded from: classes.dex */
public class k {

    /* renamed from: m  reason: collision with root package name */
    public static final r4.c f15073m = new i(0.5f);

    /* renamed from: a  reason: collision with root package name */
    d f15074a;

    /* renamed from: b  reason: collision with root package name */
    d f15075b;

    /* renamed from: c  reason: collision with root package name */
    d f15076c;

    /* renamed from: d  reason: collision with root package name */
    d f15077d;

    /* renamed from: e  reason: collision with root package name */
    r4.c f15078e;

    /* renamed from: f  reason: collision with root package name */
    r4.c f15079f;

    /* renamed from: g  reason: collision with root package name */
    r4.c f15080g;

    /* renamed from: h  reason: collision with root package name */
    r4.c f15081h;

    /* renamed from: i  reason: collision with root package name */
    f f15082i;

    /* renamed from: j  reason: collision with root package name */
    f f15083j;

    /* renamed from: k  reason: collision with root package name */
    f f15084k;

    /* renamed from: l  reason: collision with root package name */
    f f15085l;

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private d f15086a;

        /* renamed from: b  reason: collision with root package name */
        private d f15087b;

        /* renamed from: c  reason: collision with root package name */
        private d f15088c;

        /* renamed from: d  reason: collision with root package name */
        private d f15089d;

        /* renamed from: e  reason: collision with root package name */
        private r4.c f15090e;

        /* renamed from: f  reason: collision with root package name */
        private r4.c f15091f;

        /* renamed from: g  reason: collision with root package name */
        private r4.c f15092g;

        /* renamed from: h  reason: collision with root package name */
        private r4.c f15093h;

        /* renamed from: i  reason: collision with root package name */
        private f f15094i;

        /* renamed from: j  reason: collision with root package name */
        private f f15095j;

        /* renamed from: k  reason: collision with root package name */
        private f f15096k;

        /* renamed from: l  reason: collision with root package name */
        private f f15097l;

        public b() {
            this.f15086a = h.b();
            this.f15087b = h.b();
            this.f15088c = h.b();
            this.f15089d = h.b();
            this.f15090e = new r4.a(0.0f);
            this.f15091f = new r4.a(0.0f);
            this.f15092g = new r4.a(0.0f);
            this.f15093h = new r4.a(0.0f);
            this.f15094i = h.c();
            this.f15095j = h.c();
            this.f15096k = h.c();
            this.f15097l = h.c();
        }

        public b(k kVar) {
            this.f15086a = h.b();
            this.f15087b = h.b();
            this.f15088c = h.b();
            this.f15089d = h.b();
            this.f15090e = new r4.a(0.0f);
            this.f15091f = new r4.a(0.0f);
            this.f15092g = new r4.a(0.0f);
            this.f15093h = new r4.a(0.0f);
            this.f15094i = h.c();
            this.f15095j = h.c();
            this.f15096k = h.c();
            this.f15097l = h.c();
            this.f15086a = kVar.f15074a;
            this.f15087b = kVar.f15075b;
            this.f15088c = kVar.f15076c;
            this.f15089d = kVar.f15077d;
            this.f15090e = kVar.f15078e;
            this.f15091f = kVar.f15079f;
            this.f15092g = kVar.f15080g;
            this.f15093h = kVar.f15081h;
            this.f15094i = kVar.f15082i;
            this.f15095j = kVar.f15083j;
            this.f15096k = kVar.f15084k;
            this.f15097l = kVar.f15085l;
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f15072a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f15023a;
            }
            return -1.0f;
        }

        public b A(float f10) {
            this.f15090e = new r4.a(f10);
            return this;
        }

        public b B(r4.c cVar) {
            this.f15090e = cVar;
            return this;
        }

        public b C(int i10, r4.c cVar) {
            return D(h.a(i10)).F(cVar);
        }

        public b D(d dVar) {
            this.f15087b = dVar;
            float n10 = n(dVar);
            if (n10 != -1.0f) {
                E(n10);
            }
            return this;
        }

        public b E(float f10) {
            this.f15091f = new r4.a(f10);
            return this;
        }

        public b F(r4.c cVar) {
            this.f15091f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f10) {
            return A(f10).E(f10).w(f10).s(f10);
        }

        public b p(r4.c cVar) {
            return B(cVar).F(cVar).x(cVar).t(cVar);
        }

        public b q(int i10, r4.c cVar) {
            return r(h.a(i10)).t(cVar);
        }

        public b r(d dVar) {
            this.f15089d = dVar;
            float n10 = n(dVar);
            if (n10 != -1.0f) {
                s(n10);
            }
            return this;
        }

        public b s(float f10) {
            this.f15093h = new r4.a(f10);
            return this;
        }

        public b t(r4.c cVar) {
            this.f15093h = cVar;
            return this;
        }

        public b u(int i10, r4.c cVar) {
            return v(h.a(i10)).x(cVar);
        }

        public b v(d dVar) {
            this.f15088c = dVar;
            float n10 = n(dVar);
            if (n10 != -1.0f) {
                w(n10);
            }
            return this;
        }

        public b w(float f10) {
            this.f15092g = new r4.a(f10);
            return this;
        }

        public b x(r4.c cVar) {
            this.f15092g = cVar;
            return this;
        }

        public b y(int i10, r4.c cVar) {
            return z(h.a(i10)).B(cVar);
        }

        public b z(d dVar) {
            this.f15086a = dVar;
            float n10 = n(dVar);
            if (n10 != -1.0f) {
                A(n10);
            }
            return this;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        r4.c a(r4.c cVar);
    }

    public k() {
        this.f15074a = h.b();
        this.f15075b = h.b();
        this.f15076c = h.b();
        this.f15077d = h.b();
        this.f15078e = new r4.a(0.0f);
        this.f15079f = new r4.a(0.0f);
        this.f15080g = new r4.a(0.0f);
        this.f15081h = new r4.a(0.0f);
        this.f15082i = h.c();
        this.f15083j = h.c();
        this.f15084k = h.c();
        this.f15085l = h.c();
    }

    private k(b bVar) {
        this.f15074a = bVar.f15086a;
        this.f15075b = bVar.f15087b;
        this.f15076c = bVar.f15088c;
        this.f15077d = bVar.f15089d;
        this.f15078e = bVar.f15090e;
        this.f15079f = bVar.f15091f;
        this.f15080g = bVar.f15092g;
        this.f15081h = bVar.f15093h;
        this.f15082i = bVar.f15094i;
        this.f15083j = bVar.f15095j;
        this.f15084k = bVar.f15096k;
        this.f15085l = bVar.f15097l;
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    private static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new r4.a(i12));
    }

    private static b d(Context context, int i10, int i11, r4.c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(x3.k.f16225m4);
        try {
            int i12 = obtainStyledAttributes.getInt(x3.k.f16233n4, 0);
            int i13 = obtainStyledAttributes.getInt(x3.k.f16257q4, i12);
            int i14 = obtainStyledAttributes.getInt(x3.k.f16265r4, i12);
            int i15 = obtainStyledAttributes.getInt(x3.k.f16249p4, i12);
            int i16 = obtainStyledAttributes.getInt(x3.k.f16241o4, i12);
            r4.c m10 = m(obtainStyledAttributes, x3.k.f16273s4, cVar);
            r4.c m11 = m(obtainStyledAttributes, x3.k.f16297v4, m10);
            r4.c m12 = m(obtainStyledAttributes, x3.k.f16305w4, m10);
            r4.c m13 = m(obtainStyledAttributes, x3.k.f16289u4, m10);
            return new b().y(i13, m11).C(i14, m12).u(i15, m13).q(i16, m(obtainStyledAttributes, x3.k.f16281t4, m10));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new r4.a(i12));
    }

    public static b g(Context context, AttributeSet attributeSet, int i10, int i11, r4.c cVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x3.k.f16256q3, i10, i11);
        int resourceId = obtainStyledAttributes.getResourceId(x3.k.f16264r3, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(x3.k.f16272s3, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static r4.c m(TypedArray typedArray, int i10, r4.c cVar) {
        TypedValue peekValue = typedArray.peekValue(i10);
        if (peekValue == null) {
            return cVar;
        }
        int i11 = peekValue.type;
        return i11 == 5 ? new r4.a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i11 == 6 ? new i(peekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public f h() {
        return this.f15084k;
    }

    public d i() {
        return this.f15077d;
    }

    public r4.c j() {
        return this.f15081h;
    }

    public d k() {
        return this.f15076c;
    }

    public r4.c l() {
        return this.f15080g;
    }

    public f n() {
        return this.f15085l;
    }

    public f o() {
        return this.f15083j;
    }

    public f p() {
        return this.f15082i;
    }

    public d q() {
        return this.f15074a;
    }

    public r4.c r() {
        return this.f15078e;
    }

    public d s() {
        return this.f15075b;
    }

    public r4.c t() {
        return this.f15079f;
    }

    public boolean u(RectF rectF) {
        boolean z9 = this.f15085l.getClass().equals(f.class) && this.f15083j.getClass().equals(f.class) && this.f15082i.getClass().equals(f.class) && this.f15084k.getClass().equals(f.class);
        float a10 = this.f15078e.a(rectF);
        return z9 && ((this.f15079f.a(rectF) > a10 ? 1 : (this.f15079f.a(rectF) == a10 ? 0 : -1)) == 0 && (this.f15081h.a(rectF) > a10 ? 1 : (this.f15081h.a(rectF) == a10 ? 0 : -1)) == 0 && (this.f15080g.a(rectF) > a10 ? 1 : (this.f15080g.a(rectF) == a10 ? 0 : -1)) == 0) && ((this.f15075b instanceof j) && (this.f15074a instanceof j) && (this.f15076c instanceof j) && (this.f15077d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f10) {
        return v().o(f10).m();
    }

    public k x(r4.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().B(cVar.a(r())).F(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }
}
