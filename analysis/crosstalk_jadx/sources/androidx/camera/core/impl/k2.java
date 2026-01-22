package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.h;
/* loaded from: classes.dex */
public abstract class k2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Range<Integer> f2344a = new Range<>(0, 0);

    /* loaded from: classes.dex */
    public static abstract class a {
        public abstract k2 a();

        public abstract a b(x.z zVar);

        public abstract a c(Range<Integer> range);

        public abstract a d(t0 t0Var);

        public abstract a e(Size size);
    }

    public static a a(Size size) {
        return new h.b().e(size).c(f2344a).b(x.z.f16056d);
    }

    public abstract x.z b();

    public abstract Range<Integer> c();

    public abstract t0 d();

    public abstract Size e();

    public abstract a f();
}
