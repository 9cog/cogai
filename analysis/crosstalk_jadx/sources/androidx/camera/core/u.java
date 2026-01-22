package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import x.k0;
/* loaded from: classes.dex */
public final class u extends e {

    /* renamed from: h  reason: collision with root package name */
    private final Object f2574h;

    /* renamed from: i  reason: collision with root package name */
    private final k0 f2575i;

    /* renamed from: j  reason: collision with root package name */
    private Rect f2576j;

    /* renamed from: k  reason: collision with root package name */
    private final int f2577k;

    /* renamed from: l  reason: collision with root package name */
    private final int f2578l;

    public u(o oVar, Size size, k0 k0Var) {
        super(oVar);
        int height;
        this.f2574h = new Object();
        if (size == null) {
            this.f2577k = super.getWidth();
            height = super.getHeight();
        } else {
            this.f2577k = size.getWidth();
            height = size.getHeight();
        }
        this.f2578l = height;
        this.f2575i = k0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(o oVar, k0 k0Var) {
        this(oVar, null, k0Var);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o
    public int getHeight() {
        return this.f2578l;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o
    public int getWidth() {
        return this.f2577k;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o
    public void w(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f2574h) {
            this.f2576j = rect;
        }
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o
    public k0 x() {
        return this.f2575i;
    }
}
