package q7;

import kotlin.jvm.internal.k;
import q7.g;
/* loaded from: classes.dex */
public interface e extends g.b {

    /* renamed from: d  reason: collision with root package name */
    public static final b f14061d = b.f14062e;

    /* loaded from: classes.dex */
    public static final class a {
        public static <E extends g.b> E a(e eVar, g.c<E> key) {
            k.e(key, "key");
            if (!(key instanceof q7.b)) {
                if (e.f14061d == key) {
                    k.c(eVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                    return eVar;
                }
                return null;
            }
            q7.b bVar = (q7.b) key;
            if (bVar.a(eVar.getKey())) {
                E e10 = (E) bVar.b(eVar);
                if (e10 instanceof g.b) {
                    return e10;
                }
                return null;
            }
            return null;
        }

        public static g b(e eVar, g.c<?> key) {
            k.e(key, "key");
            if (!(key instanceof q7.b)) {
                return e.f14061d == key ? h.f14064e : eVar;
            }
            q7.b bVar = (q7.b) key;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.f14064e;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements g.c<e> {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ b f14062e = new b();

        private b() {
        }
    }

    <T> d<T> G(d<? super T> dVar);

    void r(d<?> dVar);
}
