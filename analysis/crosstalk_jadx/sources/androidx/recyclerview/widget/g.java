package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
/* loaded from: classes.dex */
public class g extends RecyclerView.z {

    /* renamed from: k  reason: collision with root package name */
    protected PointF f5118k;

    /* renamed from: l  reason: collision with root package name */
    private final DisplayMetrics f5119l;

    /* renamed from: n  reason: collision with root package name */
    private float f5121n;

    /* renamed from: i  reason: collision with root package name */
    protected final LinearInterpolator f5116i = new LinearInterpolator();

    /* renamed from: j  reason: collision with root package name */
    protected final DecelerateInterpolator f5117j = new DecelerateInterpolator();

    /* renamed from: m  reason: collision with root package name */
    private boolean f5120m = false;

    /* renamed from: o  reason: collision with root package name */
    protected int f5122o = 0;

    /* renamed from: p  reason: collision with root package name */
    protected int f5123p = 0;

    public g(Context context) {
        this.f5119l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f5120m) {
            this.f5121n = v(this.f5119l);
            this.f5120m = true;
        }
        return this.f5121n;
    }

    private int y(int i10, int i11) {
        int i12 = i10 - i11;
        if (i10 * i12 <= 0) {
            return 0;
        }
        return i12;
    }

    protected int B() {
        PointF pointF = this.f5118k;
        if (pointF != null) {
            float f10 = pointF.y;
            if (f10 != 0.0f) {
                return f10 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    protected void C(RecyclerView.z.a aVar) {
        PointF a10 = a(f());
        if (a10 == null || (a10.x == 0.0f && a10.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(a10);
        this.f5118k = a10;
        this.f5122o = (int) (a10.x * 10000.0f);
        this.f5123p = (int) (a10.y * 10000.0f);
        aVar.d((int) (this.f5122o * 1.2f), (int) (this.f5123p * 1.2f), (int) (x(ModuleDescriptor.MODULE_VERSION) * 1.2f), this.f5116i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void l(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f5122o = y(this.f5122o, i10);
        int y9 = y(this.f5123p, i11);
        this.f5123p = y9;
        if (this.f5122o == 0 && y9 == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void n() {
        this.f5123p = 0;
        this.f5122o = 0;
        this.f5118k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void o(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
        int t9 = t(view, z());
        int u9 = u(view, B());
        int w9 = w((int) Math.sqrt((t9 * t9) + (u9 * u9)));
        if (w9 > 0) {
            aVar.d(-t9, -u9, w9, this.f5117j);
        }
    }

    public int s(int i10, int i11, int i12, int i13, int i14) {
        if (i14 != -1) {
            if (i14 != 0) {
                if (i14 == 1) {
                    return i13 - i11;
                }
                throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            }
            int i15 = i12 - i10;
            if (i15 > 0) {
                return i15;
            }
            int i16 = i13 - i11;
            if (i16 < 0) {
                return i16;
            }
            return 0;
        }
        return i12 - i10;
    }

    public int t(View view, int i10) {
        RecyclerView.o e10 = e();
        if (e10 == null || !e10.p()) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return s(e10.V(view) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, e10.Y(view) + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, e10.j0(), e10.u0() - e10.k0(), i10);
    }

    public int u(View view, int i10) {
        RecyclerView.o e10 = e();
        if (e10 == null || !e10.q()) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return s(e10.Z(view) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, e10.T(view) + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin, e10.m0(), e10.b0() - e10.h0(), i10);
    }

    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int w(int i10) {
        return (int) Math.ceil(x(i10) / 0.3356d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int x(int i10) {
        return (int) Math.ceil(Math.abs(i10) * A());
    }

    protected int z() {
        PointF pointF = this.f5118k;
        if (pointF != null) {
            float f10 = pointF.x;
            if (f10 != 0.0f) {
                return f10 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
