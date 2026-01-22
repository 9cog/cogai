package u;

import android.util.Size;
import androidx.camera.core.impl.m2;
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private final t.o f15616a;

    public k() {
        this((t.o) t.l.a(t.o.class));
    }

    k(t.o oVar) {
        this.f15616a = oVar;
    }

    public Size a(Size size) {
        Size a10;
        t.o oVar = this.f15616a;
        if (oVar == null || (a10 = oVar.a(m2.b.PRIV)) == null) {
            return size;
        }
        return a10.getWidth() * a10.getHeight() > size.getWidth() * size.getHeight() ? a10 : size;
    }
}
