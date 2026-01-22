package n5;

import java.lang.reflect.Type;
import java.util.Collection;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class b implements x {

    /* renamed from: e  reason: collision with root package name */
    private final m5.c f11896e;

    /* loaded from: classes.dex */
    private static final class a<E> extends w<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        private final w<E> f11897a;

        /* renamed from: b  reason: collision with root package name */
        private final m5.i<? extends Collection<E>> f11898b;

        public a(k5.e eVar, Type type, w<E> wVar, m5.i<? extends Collection<E>> iVar) {
            this.f11897a = new n(eVar, wVar, type);
            this.f11898b = iVar;
        }

        @Override // k5.w
        /* renamed from: e */
        public Collection<E> b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            Collection<E> a10 = this.f11898b.a();
            aVar.a();
            while (aVar.u()) {
                a10.add(this.f11897a.b(aVar));
            }
            aVar.i();
            return a10;
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Collection<E> collection) {
            if (collection == null) {
                cVar.y();
                return;
            }
            cVar.c();
            for (E e10 : collection) {
                this.f11897a.d(cVar, e10);
            }
            cVar.i();
        }
    }

    public b(m5.c cVar) {
        this.f11896e = cVar;
    }

    @Override // k5.x
    public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
        Type d10 = aVar.d();
        Class<? super T> c10 = aVar.c();
        if (Collection.class.isAssignableFrom(c10)) {
            Type h10 = m5.b.h(d10, c10);
            return new a(eVar, h10, eVar.l(r5.a.b(h10)), this.f11896e.b(aVar));
        }
        return null;
    }
}
