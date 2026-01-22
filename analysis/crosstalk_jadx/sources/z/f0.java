package z;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a  reason: collision with root package name */
    private final n.g f16548a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f16549b;

    /* renamed from: c  reason: collision with root package name */
    private final int f16550c;

    /* renamed from: d  reason: collision with root package name */
    private final int f16551d;

    /* renamed from: e  reason: collision with root package name */
    private final Matrix f16552e;

    /* renamed from: f  reason: collision with root package name */
    private final n0 f16553f;

    /* renamed from: g  reason: collision with root package name */
    private final String f16554g;

    /* renamed from: h  reason: collision with root package name */
    private final List<Integer> f16555h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    final b5.a<Void> f16556i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(androidx.camera.core.impl.p0 p0Var, n.g gVar, Rect rect, int i10, int i11, Matrix matrix, n0 n0Var, b5.a<Void> aVar) {
        this.f16548a = gVar;
        this.f16551d = i11;
        this.f16550c = i10;
        this.f16549b = rect;
        this.f16552e = matrix;
        this.f16553f = n0Var;
        this.f16554g = String.valueOf(p0Var.hashCode());
        List<androidx.camera.core.impl.r0> a10 = p0Var.a();
        Objects.requireNonNull(a10);
        for (androidx.camera.core.impl.r0 r0Var : a10) {
            this.f16555h.add(Integer.valueOf(r0Var.getId()));
        }
        this.f16556i = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.a<Void> a() {
        return this.f16556i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Rect b() {
        return this.f16549b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f16551d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n.g d() {
        return this.f16548a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f16550c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Matrix f() {
        return this.f16552e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Integer> g() {
        return this.f16555h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String h() {
        return this.f16554g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i() {
        return this.f16553f.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        return d() == null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(x.j0 j0Var) {
        this.f16553f.b(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(n.h hVar) {
        this.f16553f.e(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(androidx.camera.core.o oVar) {
        this.f16553f.f(oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        this.f16553f.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(x.j0 j0Var) {
        this.f16553f.c(j0Var);
    }
}
