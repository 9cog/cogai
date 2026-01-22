package p1;

import androidx.lifecycle.f0;
import kotlin.jvm.internal.k;
import y7.l;
/* loaded from: classes.dex */
public final class f<T extends f0> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f12519a;

    /* renamed from: b  reason: collision with root package name */
    private final l<a, T> f12520b;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Class<T> clazz, l<? super a, ? extends T> initializer) {
        k.e(clazz, "clazz");
        k.e(initializer, "initializer");
        this.f12519a = clazz;
        this.f12520b = initializer;
    }

    public final Class<T> a() {
        return this.f12519a;
    }

    public final l<a, T> b() {
        return this.f12520b;
    }
}
