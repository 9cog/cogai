package j0;

import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.x1;
import c0.k;
import java.util.UUID;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e implements u2.a<d, f, e> {

    /* renamed from: a  reason: collision with root package name */
    private final u1 f10804a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e() {
        this(u1.V());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(u1 u1Var) {
        this.f10804a = u1Var;
        Class cls = (Class) u1Var.d(k.D, null);
        if (cls == null || cls.equals(d.class)) {
            d(d.class);
            return;
        }
        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
    }

    @Override // x.a0
    public t1 a() {
        return this.f10804a;
    }

    @Override // androidx.camera.core.impl.u2.a
    /* renamed from: c */
    public f b() {
        return new f(x1.T(this.f10804a));
    }

    public e d(Class<d> cls) {
        a().v(k.D, cls);
        if (a().d(k.C, null) == null) {
            e(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public e e(String str) {
        a().v(k.C, str);
        return this;
    }
}
