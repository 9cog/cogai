package c5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
class n {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final c5.c<?> f5888a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<b> f5889b = new HashSet();

        /* renamed from: c  reason: collision with root package name */
        private final Set<b> f5890c = new HashSet();

        b(c5.c<?> cVar) {
            this.f5888a = cVar;
        }

        void a(b bVar) {
            this.f5889b.add(bVar);
        }

        void b(b bVar) {
            this.f5890c.add(bVar);
        }

        c5.c<?> c() {
            return this.f5888a;
        }

        Set<b> d() {
            return this.f5889b;
        }

        boolean e() {
            return this.f5889b.isEmpty();
        }

        boolean f() {
            return this.f5890c.isEmpty();
        }

        void g(b bVar) {
            this.f5890c.remove(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final Class<?> f5891a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f5892b;

        private c(Class<?> cls, boolean z9) {
            this.f5891a = cls;
            this.f5892b = z9;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                return cVar.f5891a.equals(this.f5891a) && cVar.f5892b == this.f5892b;
            }
            return false;
        }

        public int hashCode() {
            return ((this.f5891a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f5892b).hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(List<c5.c<?>> list) {
        Set<b> c10 = c(list);
        Set<b> b10 = b(c10);
        int i10 = 0;
        while (!b10.isEmpty()) {
            b next = b10.iterator().next();
            b10.remove(next);
            i10++;
            for (b bVar : next.d()) {
                bVar.g(next);
                if (bVar.f()) {
                    b10.add(bVar);
                }
            }
        }
        if (i10 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : c10) {
            if (!bVar2.f() && !bVar2.e()) {
                arrayList.add(bVar2.c());
            }
        }
        throw new p(arrayList);
    }

    private static Set<b> b(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set<b> c(List<c5.c<?>> list) {
        Set<b> set;
        HashMap hashMap = new HashMap(list.size());
        for (c5.c<?> cVar : list) {
            b bVar = new b(cVar);
            for (Class<? super Object> cls : cVar.e()) {
                c cVar2 = new c(cls, !cVar.j());
                if (!hashMap.containsKey(cVar2)) {
                    hashMap.put(cVar2, new HashSet());
                }
                Set set2 = (Set) hashMap.get(cVar2);
                if (!set2.isEmpty() && !cVar2.f5892b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
                set2.add(bVar);
            }
        }
        for (Set<b> set3 : hashMap.values()) {
            for (b bVar2 : set3) {
                for (o oVar : bVar2.c().c()) {
                    if (oVar.d() && (set = (Set) hashMap.get(new c(oVar.b(), oVar.f()))) != null) {
                        for (b bVar3 : set) {
                            bVar2.a(bVar3);
                            bVar3.b(bVar2);
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Set set4 : hashMap.values()) {
            hashSet.addAll(set4);
        }
        return hashSet;
    }
}
