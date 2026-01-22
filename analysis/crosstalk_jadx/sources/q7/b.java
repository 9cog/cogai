package q7;

import kotlin.jvm.internal.k;
import q7.g;
import q7.g.b;
import y7.l;
/* loaded from: classes.dex */
public abstract class b<B extends g.b, E extends B> implements g.c<E> {

    /* renamed from: e  reason: collision with root package name */
    private final l<g.b, E> f14056e;

    /* renamed from: f  reason: collision with root package name */
    private final g.c<?> f14057f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [y7.l<q7.g$b, E extends B>, y7.l<? super q7.g$b, ? extends E extends B>, java.lang.Object] */
    public b(g.c<B> baseKey, l<? super g.b, ? extends E> safeCast) {
        k.e(baseKey, "baseKey");
        k.e(safeCast, "safeCast");
        this.f14056e = safeCast;
        this.f14057f = baseKey instanceof b ? (g.c<B>) ((b) baseKey).f14057f : baseKey;
    }

    public final boolean a(g.c<?> key) {
        k.e(key, "key");
        return key == this || this.f14057f == key;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lq7/g$b;)TE; */
    public final g.b b(g.b element) {
        k.e(element, "element");
        return (g.b) this.f14056e.invoke(element);
    }
}
