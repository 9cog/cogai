package z;

import android.graphics.Bitmap;
import java.util.Objects;
/* loaded from: classes.dex */
public class i implements h0.b0<h0.c0<Bitmap>, h0.c0<Bitmap>> {

    /* renamed from: a  reason: collision with root package name */
    private final h0.z f16561a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(h0.z zVar) {
        this.f16561a = zVar;
    }

    @Override // h0.b0
    /* renamed from: a */
    public h0.c0<Bitmap> apply(h0.c0<Bitmap> c0Var) {
        androidx.camera.core.o a10 = this.f16561a.e(new h0.w(new j0(c0Var), 1)).a();
        Objects.requireNonNull(a10);
        Bitmap a11 = g0.b.a(a10.e(), a10.getWidth(), a10.getHeight());
        androidx.camera.core.impl.utils.h d10 = c0Var.d();
        Objects.requireNonNull(d10);
        return h0.c0.j(a11, d10, c0Var.b(), c0Var.f(), c0Var.g(), c0Var.a());
    }
}
