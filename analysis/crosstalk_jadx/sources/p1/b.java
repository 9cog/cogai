package p1;

import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.h0;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class b implements g0.b {

    /* renamed from: a  reason: collision with root package name */
    private final f<?>[] f12516a;

    public b(f<?>... initializers) {
        k.e(initializers, "initializers");
        this.f12516a = initializers;
    }

    @Override // androidx.lifecycle.g0.b
    public /* synthetic */ f0 a(Class cls) {
        return h0.a(this, cls);
    }

    @Override // androidx.lifecycle.g0.b
    public <T extends f0> T b(Class<T> modelClass, a extras) {
        f<?>[] fVarArr;
        k.e(modelClass, "modelClass");
        k.e(extras, "extras");
        T t9 = null;
        for (f<?> fVar : this.f12516a) {
            if (k.a(fVar.a(), modelClass)) {
                Object invoke = fVar.b().invoke(extras);
                t9 = invoke instanceof f0 ? (T) invoke : null;
            }
        }
        if (t9 != null) {
            return t9;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
