package n5;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import k5.r;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class h implements x {

    /* renamed from: e  reason: collision with root package name */
    private final m5.c f11916e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f11917f;

    /* loaded from: classes.dex */
    private final class a<K, V> extends w<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private final w<K> f11918a;

        /* renamed from: b  reason: collision with root package name */
        private final w<V> f11919b;

        /* renamed from: c  reason: collision with root package name */
        private final m5.i<? extends Map<K, V>> f11920c;

        public a(k5.e eVar, Type type, w<K> wVar, Type type2, w<V> wVar2, m5.i<? extends Map<K, V>> iVar) {
            this.f11918a = new n(eVar, wVar, type);
            this.f11919b = new n(eVar, wVar2, type2);
            this.f11920c = iVar;
        }

        private String e(k5.j jVar) {
            if (!jVar.w()) {
                if (jVar.u()) {
                    return "null";
                }
                throw new AssertionError();
            }
            k5.o o10 = jVar.o();
            if (o10.F()) {
                return String.valueOf(o10.B());
            }
            if (o10.D()) {
                return Boolean.toString(o10.x());
            }
            if (o10.G()) {
                return o10.C();
            }
            throw new AssertionError();
        }

        @Override // k5.w
        /* renamed from: f */
        public Map<K, V> b(s5.a aVar) {
            s5.b Q = aVar.Q();
            if (Q == s5.b.NULL) {
                aVar.K();
                return null;
            }
            Map<K, V> a10 = this.f11920c.a();
            if (Q == s5.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.u()) {
                    aVar.a();
                    K b10 = this.f11918a.b(aVar);
                    if (a10.put(b10, this.f11919b.b(aVar)) != null) {
                        throw new r("duplicate key: " + b10);
                    }
                    aVar.i();
                }
                aVar.i();
            } else {
                aVar.b();
                while (aVar.u()) {
                    m5.f.f11739a.a(aVar);
                    K b11 = this.f11918a.b(aVar);
                    if (a10.put(b11, this.f11919b.b(aVar)) != null) {
                        throw new r("duplicate key: " + b11);
                    }
                }
                aVar.l();
            }
            return a10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // k5.w
        /* renamed from: g */
        public void d(s5.c cVar, Map<K, V> map) {
            if (map == null) {
                cVar.y();
            } else if (!h.this.f11917f) {
                cVar.g();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.u(String.valueOf(entry.getKey()));
                    this.f11919b.d(cVar, entry.getValue());
                }
                cVar.l();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i10 = 0;
                boolean z9 = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    k5.j c10 = this.f11918a.c(entry2.getKey());
                    arrayList.add(c10);
                    arrayList2.add(entry2.getValue());
                    z9 |= c10.s() || c10.v();
                }
                if (!z9) {
                    cVar.g();
                    int size = arrayList.size();
                    while (i10 < size) {
                        cVar.u(e((k5.j) arrayList.get(i10)));
                        this.f11919b.d(cVar, arrayList2.get(i10));
                        i10++;
                    }
                    cVar.l();
                    return;
                }
                cVar.c();
                int size2 = arrayList.size();
                while (i10 < size2) {
                    cVar.c();
                    m5.m.b((k5.j) arrayList.get(i10), cVar);
                    this.f11919b.d(cVar, arrayList2.get(i10));
                    cVar.i();
                    i10++;
                }
                cVar.i();
            }
        }
    }

    public h(m5.c cVar, boolean z9) {
        this.f11916e = cVar;
        this.f11917f = z9;
    }

    private w<?> a(k5.e eVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? o.f11973f : eVar.l(r5.a.b(type));
    }

    @Override // k5.x
    public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
        Type d10 = aVar.d();
        Class<? super T> c10 = aVar.c();
        if (Map.class.isAssignableFrom(c10)) {
            Type[] j10 = m5.b.j(d10, c10);
            return new a(eVar, j10[0], a(eVar, j10[0]), j10[1], eVar.l(r5.a.b(j10[1])), this.f11916e.b(aVar));
        }
        return null;
    }
}
