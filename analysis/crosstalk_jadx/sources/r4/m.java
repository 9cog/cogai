package r4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class m {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public float f15116a;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public float f15117b;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public float f15118c;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public float f15119d;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public float f15120e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public float f15121f;

    /* renamed from: g  reason: collision with root package name */
    private final List<f> f15122g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<g> f15123h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private boolean f15124i;

    /* loaded from: classes.dex */
    class a extends g {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f15125c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Matrix f15126d;

        a(List list, Matrix matrix) {
            this.f15125c = list;
            this.f15126d = matrix;
        }

        @Override // r4.m.g
        public void a(Matrix matrix, q4.a aVar, int i10, Canvas canvas) {
            for (g gVar : this.f15125c) {
                gVar.a(this.f15126d, aVar, i10, canvas);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends g {

        /* renamed from: c  reason: collision with root package name */
        private final d f15128c;

        public b(d dVar) {
            this.f15128c = dVar;
        }

        @Override // r4.m.g
        public void a(Matrix matrix, q4.a aVar, int i10, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f15128c.k(), this.f15128c.o(), this.f15128c.l(), this.f15128c.j()), i10, this.f15128c.m(), this.f15128c.n());
        }
    }

    /* loaded from: classes.dex */
    static class c extends g {

        /* renamed from: c  reason: collision with root package name */
        private final e f15129c;

        /* renamed from: d  reason: collision with root package name */
        private final float f15130d;

        /* renamed from: e  reason: collision with root package name */
        private final float f15131e;

        public c(e eVar, float f10, float f11) {
            this.f15129c = eVar;
            this.f15130d = f10;
            this.f15131e = f11;
        }

        @Override // r4.m.g
        public void a(Matrix matrix, q4.a aVar, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f15129c.f15140c - this.f15131e, this.f15129c.f15139b - this.f15130d), 0.0f);
            this.f15143a.set(matrix);
            this.f15143a.preTranslate(this.f15130d, this.f15131e);
            this.f15143a.preRotate(c());
            aVar.b(canvas, this.f15143a, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f15129c.f15140c - this.f15131e) / (this.f15129c.f15139b - this.f15130d)));
        }
    }

    /* loaded from: classes.dex */
    public static class d extends f {

        /* renamed from: h  reason: collision with root package name */
        private static final RectF f15132h = new RectF();
        @Deprecated

        /* renamed from: b  reason: collision with root package name */
        public float f15133b;
        @Deprecated

        /* renamed from: c  reason: collision with root package name */
        public float f15134c;
        @Deprecated

        /* renamed from: d  reason: collision with root package name */
        public float f15135d;
        @Deprecated

        /* renamed from: e  reason: collision with root package name */
        public float f15136e;
        @Deprecated

        /* renamed from: f  reason: collision with root package name */
        public float f15137f;
        @Deprecated

        /* renamed from: g  reason: collision with root package name */
        public float f15138g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f15136e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f15133b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f15135d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f15137f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f15138g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f15134c;
        }

        private void p(float f10) {
            this.f15136e = f10;
        }

        private void q(float f10) {
            this.f15133b = f10;
        }

        private void r(float f10) {
            this.f15135d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            this.f15137f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f10) {
            this.f15138g = f10;
        }

        private void u(float f10) {
            this.f15134c = f10;
        }

        @Override // r4.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f15141a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f15132h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* loaded from: classes.dex */
    public static class e extends f {

        /* renamed from: b  reason: collision with root package name */
        private float f15139b;

        /* renamed from: c  reason: collision with root package name */
        private float f15140c;

        @Override // r4.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f15141a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f15139b, this.f15140c);
            path.transform(matrix);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {

        /* renamed from: a  reason: collision with root package name */
        protected final Matrix f15141a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class g {

        /* renamed from: b  reason: collision with root package name */
        static final Matrix f15142b = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        final Matrix f15143a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, q4.a aVar, int i10, Canvas canvas);

        public final void b(q4.a aVar, int i10, Canvas canvas) {
            a(f15142b, aVar, i10, canvas);
        }
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f10) {
        if (g() == f10) {
            return;
        }
        float g10 = ((f10 - g()) + 360.0f) % 360.0f;
        if (g10 > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(g10);
        this.f15123h.add(new b(dVar));
        p(f10);
    }

    private void c(g gVar, float f10, float f11) {
        b(f10);
        this.f15123h.add(gVar);
        p(f11);
    }

    private float g() {
        return this.f15120e;
    }

    private float h() {
        return this.f15121f;
    }

    private void p(float f10) {
        this.f15120e = f10;
    }

    private void q(float f10) {
        this.f15121f = f10;
    }

    private void r(float f10) {
        this.f15118c = f10;
    }

    private void s(float f10) {
        this.f15119d = f10;
    }

    private void t(float f10) {
        this.f15116a = f10;
    }

    private void u(float f10) {
        this.f15117b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f15122g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z9 = f15 < 0.0f;
        if (z9) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z9 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f15122g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f15122g.get(i10).a(matrix, path);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f15124i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f15123h), new Matrix(matrix));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f15118c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f15119d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float k() {
        return this.f15116a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float l() {
        return this.f15117b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.f15139b = f10;
        eVar.f15140c = f11;
        this.f15122g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f15122g.clear();
        this.f15123h.clear();
        this.f15124i = false;
    }
}
