package p1;

import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.k;
import y7.l;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final List<f<?>> f12517a = new ArrayList();

    public final <T extends f0> void a(f8.c<T> clazz, l<? super a, ? extends T> initializer) {
        k.e(clazz, "clazz");
        k.e(initializer, "initializer");
        this.f12517a.add(new f<>(x7.a.a(clazz), initializer));
    }

    public final g0.b b() {
        f[] fVarArr = (f[]) this.f12517a.toArray(new f[0]);
        return new b((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
