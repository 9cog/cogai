package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Set;
/* loaded from: classes.dex */
public class f2 extends f1 {

    /* renamed from: c  reason: collision with root package name */
    private final b0 f2287c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f2288d;

    /* renamed from: e  reason: collision with root package name */
    private volatile Set<Integer> f2289e;

    public f2(b0 b0Var) {
        super(b0Var);
        this.f2288d = false;
        this.f2287c = b0Var;
    }

    @Override // androidx.camera.core.impl.f1, x.j
    public b5.a<Void> b(float f10) {
        return !l(0) ? b0.f.f(new IllegalStateException("Zoom is not supported")) : this.f2287c.b(f10);
    }

    @Override // androidx.camera.core.impl.f1, x.j
    public b5.a<Void> e(float f10) {
        return !l(0) ? b0.f.f(new IllegalStateException("Zoom is not supported")) : this.f2287c.e(f10);
    }

    @Override // androidx.camera.core.impl.f1, x.j
    public b5.a<Void> h(boolean z9) {
        return !l(6) ? b0.f.f(new IllegalStateException("Torch is not supported")) : this.f2287c.h(z9);
    }

    public void k(boolean z9, Set<Integer> set) {
        this.f2288d = z9;
        this.f2289e = set;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l(int... iArr) {
        if (!this.f2288d || this.f2289e == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return this.f2289e.containsAll(arrayList);
    }
}
