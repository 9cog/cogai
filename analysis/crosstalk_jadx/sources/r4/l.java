package r4;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final m[] f15098a = new m[4];

    /* renamed from: b  reason: collision with root package name */
    private final Matrix[] f15099b = new Matrix[4];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix[] f15100c = new Matrix[4];

    /* renamed from: d  reason: collision with root package name */
    private final PointF f15101d = new PointF();

    /* renamed from: e  reason: collision with root package name */
    private final Path f15102e = new Path();

    /* renamed from: f  reason: collision with root package name */
    private final Path f15103f = new Path();

    /* renamed from: g  reason: collision with root package name */
    private final m f15104g = new m();

    /* renamed from: h  reason: collision with root package name */
    private final float[] f15105h = new float[2];

    /* renamed from: i  reason: collision with root package name */
    private final float[] f15106i = new float[2];

    /* renamed from: j  reason: collision with root package name */
    private final Path f15107j = new Path();

    /* renamed from: k  reason: collision with root package name */
    private final Path f15108k = new Path();

    /* renamed from: l  reason: collision with root package name */
    private boolean f15109l = true;

    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final l f15110a = new l();
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(m mVar, Matrix matrix, int i10);

        void b(m mVar, Matrix matrix, int i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final k f15111a;

        /* renamed from: b  reason: collision with root package name */
        public final Path f15112b;

        /* renamed from: c  reason: collision with root package name */
        public final RectF f15113c;

        /* renamed from: d  reason: collision with root package name */
        public final b f15114d;

        /* renamed from: e  reason: collision with root package name */
        public final float f15115e;

        c(k kVar, float f10, RectF rectF, b bVar, Path path) {
            this.f15114d = bVar;
            this.f15111a = kVar;
            this.f15115e = f10;
            this.f15113c = rectF;
            this.f15112b = path;
        }
    }

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f15098a[i10] = new m();
            this.f15099b[i10] = new Matrix();
            this.f15100c[i10] = new Matrix();
        }
    }

    private float a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    private void b(c cVar, int i10) {
        this.f15105h[0] = this.f15098a[i10].k();
        this.f15105h[1] = this.f15098a[i10].l();
        this.f15099b[i10].mapPoints(this.f15105h);
        Path path = cVar.f15112b;
        float[] fArr = this.f15105h;
        if (i10 == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.f15098a[i10].d(this.f15099b[i10], cVar.f15112b);
        b bVar = cVar.f15114d;
        if (bVar != null) {
            bVar.b(this.f15098a[i10], this.f15099b[i10], i10);
        }
    }

    private void c(c cVar, int i10) {
        m mVar;
        Matrix matrix;
        Path path;
        int i11 = (i10 + 1) % 4;
        this.f15105h[0] = this.f15098a[i10].i();
        this.f15105h[1] = this.f15098a[i10].j();
        this.f15099b[i10].mapPoints(this.f15105h);
        this.f15106i[0] = this.f15098a[i11].k();
        this.f15106i[1] = this.f15098a[i11].l();
        this.f15099b[i11].mapPoints(this.f15106i);
        float[] fArr = this.f15105h;
        float f10 = fArr[0];
        float[] fArr2 = this.f15106i;
        float max = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float i12 = i(cVar.f15113c, i10);
        this.f15104g.n(0.0f, 0.0f);
        f j10 = j(i10, cVar.f15111a);
        j10.d(max, i12, cVar.f15115e, this.f15104g);
        this.f15107j.reset();
        this.f15104g.d(this.f15100c[i10], this.f15107j);
        if (this.f15109l && (j10.c() || l(this.f15107j, i10) || l(this.f15107j, i11))) {
            Path path2 = this.f15107j;
            path2.op(path2, this.f15103f, Path.Op.DIFFERENCE);
            this.f15105h[0] = this.f15104g.k();
            this.f15105h[1] = this.f15104g.l();
            this.f15100c[i10].mapPoints(this.f15105h);
            Path path3 = this.f15102e;
            float[] fArr3 = this.f15105h;
            path3.moveTo(fArr3[0], fArr3[1]);
            mVar = this.f15104g;
            matrix = this.f15100c[i10];
            path = this.f15102e;
        } else {
            mVar = this.f15104g;
            matrix = this.f15100c[i10];
            path = cVar.f15112b;
        }
        mVar.d(matrix, path);
        b bVar = cVar.f15114d;
        if (bVar != null) {
            bVar.a(this.f15104g, this.f15100c[i10], i10);
        }
    }

    private void f(int i10, RectF rectF, PointF pointF) {
        float f10;
        float f11;
        if (i10 == 1) {
            f10 = rectF.right;
        } else if (i10 != 2) {
            f10 = i10 != 3 ? rectF.right : rectF.left;
            f11 = rectF.top;
            pointF.set(f10, f11);
        } else {
            f10 = rectF.left;
        }
        f11 = rectF.bottom;
        pointF.set(f10, f11);
    }

    private r4.c g(int i10, k kVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? kVar.t() : kVar.r() : kVar.j() : kVar.l();
    }

    private d h(int i10, k kVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? kVar.s() : kVar.q() : kVar.i() : kVar.k();
    }

    private float i(RectF rectF, int i10) {
        float centerX;
        float f10;
        float[] fArr = this.f15105h;
        m mVar = this.f15098a[i10];
        fArr[0] = mVar.f15118c;
        fArr[1] = mVar.f15119d;
        this.f15099b[i10].mapPoints(fArr);
        if (i10 == 1 || i10 == 3) {
            centerX = rectF.centerX();
            f10 = this.f15105h[0];
        } else {
            centerX = rectF.centerY();
            f10 = this.f15105h[1];
        }
        return Math.abs(centerX - f10);
    }

    private f j(int i10, k kVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? kVar.o() : kVar.p() : kVar.n() : kVar.h();
    }

    public static l k() {
        return a.f15110a;
    }

    private boolean l(Path path, int i10) {
        this.f15108k.reset();
        this.f15098a[i10].d(this.f15099b[i10], this.f15108k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f15108k.computeBounds(rectF, true);
        path.op(this.f15108k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private void m(c cVar, int i10) {
        h(i10, cVar.f15111a).b(this.f15098a[i10], 90.0f, cVar.f15115e, cVar.f15113c, g(i10, cVar.f15111a));
        float a10 = a(i10);
        this.f15099b[i10].reset();
        f(i10, cVar.f15113c, this.f15101d);
        Matrix matrix = this.f15099b[i10];
        PointF pointF = this.f15101d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f15099b[i10].preRotate(a10);
    }

    private void n(int i10) {
        this.f15105h[0] = this.f15098a[i10].i();
        this.f15105h[1] = this.f15098a[i10].j();
        this.f15099b[i10].mapPoints(this.f15105h);
        float a10 = a(i10);
        this.f15100c[i10].reset();
        Matrix matrix = this.f15100c[i10];
        float[] fArr = this.f15105h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f15100c[i10].preRotate(a10);
    }

    public void d(k kVar, float f10, RectF rectF, Path path) {
        e(kVar, f10, rectF, null, path);
    }

    public void e(k kVar, float f10, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f15102e.rewind();
        this.f15103f.rewind();
        this.f15103f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m(cVar, i10);
            n(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f15102e.close();
        if (this.f15102e.isEmpty()) {
            return;
        }
        path.op(this.f15102e, Path.Op.UNION);
    }
}
