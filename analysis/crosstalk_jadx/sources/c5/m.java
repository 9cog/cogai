package c5;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public class m extends c5.a implements d5.a {

    /* renamed from: g  reason: collision with root package name */
    private static final j5.b<Set<Object>> f5878g = l.a();

    /* renamed from: a  reason: collision with root package name */
    private final Map<c<?>, j5.b<?>> f5879a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, j5.b<?>> f5880b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, v<?>> f5881c;

    /* renamed from: d  reason: collision with root package name */
    private final List<j5.b<h>> f5882d;

    /* renamed from: e  reason: collision with root package name */
    private final s f5883e;

    /* renamed from: f  reason: collision with root package name */
    private final AtomicReference<Boolean> f5884f;

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f5885a;

        /* renamed from: b  reason: collision with root package name */
        private final List<j5.b<h>> f5886b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private final List<c<?>> f5887c = new ArrayList();

        b(Executor executor) {
            this.f5885a = executor;
        }

        public b a(c<?> cVar) {
            this.f5887c.add(cVar);
            return this;
        }

        public b b(Collection<j5.b<h>> collection) {
            this.f5886b.addAll(collection);
            return this;
        }

        public m c() {
            return new m(this.f5885a, this.f5886b, this.f5887c);
        }
    }

    private m(Executor executor, Iterable<j5.b<h>> iterable, Collection<c<?>> collection) {
        this.f5879a = new HashMap();
        this.f5880b = new HashMap();
        this.f5881c = new HashMap();
        this.f5884f = new AtomicReference<>();
        s sVar = new s(executor);
        this.f5883e = sVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.l(sVar, s.class, i5.d.class, i5.c.class));
        arrayList.add(c.l(this, d5.a.class, new Class[0]));
        for (c<?> cVar : collection) {
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        this.f5882d = i(iterable);
        f(arrayList);
    }

    public static b e(Executor executor) {
        return new b(executor);
    }

    private void f(List<c<?>> list) {
        ArrayList<Runnable> arrayList = new ArrayList();
        synchronized (this) {
            Iterator<j5.b<h>> it = this.f5882d.iterator();
            while (it.hasNext()) {
                try {
                    h hVar = it.next().get();
                    if (hVar != null) {
                        list.addAll(hVar.a());
                        it.remove();
                    }
                } catch (t e10) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            if (this.f5879a.isEmpty()) {
                n.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f5879a.keySet());
                arrayList2.addAll(list);
                n.a(arrayList2);
            }
            for (c<?> cVar : list) {
                this.f5879a.put(cVar, new u(i.a(this, cVar)));
            }
            arrayList.addAll(o(list));
            arrayList.addAll(p());
            n();
        }
        for (Runnable runnable : arrayList) {
            runnable.run();
        }
        m();
    }

    private void g(Map<c<?>, j5.b<?>> map, boolean z9) {
        for (Map.Entry<c<?>, j5.b<?>> entry : map.entrySet()) {
            c<?> key = entry.getKey();
            j5.b<?> value = entry.getValue();
            if (key.h() || (key.i() && z9)) {
                value.get();
            }
        }
        this.f5883e.a();
    }

    private static <T> List<T> i(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        for (T t9 : iterable) {
            arrayList.add(t9);
        }
        return arrayList;
    }

    private void m() {
        Boolean bool = this.f5884f.get();
        if (bool != null) {
            g(this.f5879a, bool.booleanValue());
        }
    }

    private void n() {
        Map map;
        Class<?> b10;
        Object a10;
        for (c<?> cVar : this.f5879a.keySet()) {
            for (o oVar : cVar.c()) {
                if (oVar.f() && !this.f5881c.containsKey(oVar.b())) {
                    map = this.f5881c;
                    b10 = oVar.b();
                    a10 = v.b(Collections.emptySet());
                } else if (this.f5880b.containsKey(oVar.b())) {
                    continue;
                } else if (oVar.e()) {
                    throw new w(String.format("Unsatisfied dependency for component %s: %s", cVar, oVar.b()));
                } else {
                    if (!oVar.f()) {
                        map = this.f5880b;
                        b10 = oVar.b();
                        a10 = z.a();
                    }
                }
                map.put(b10, a10);
            }
        }
    }

    private List<Runnable> o(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (c<?> cVar : list) {
            if (cVar.j()) {
                j5.b<?> bVar = this.f5879a.get(cVar);
                for (Class<? super Object> cls : cVar.e()) {
                    if (this.f5880b.containsKey(cls)) {
                        arrayList.add(j.a((z) this.f5880b.get(cls), bVar));
                    } else {
                        this.f5880b.put(cls, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> p() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry<c<?>, j5.b<?>> entry : this.f5879a.entrySet()) {
            c<?> key = entry.getKey();
            if (!key.j()) {
                j5.b<?> value = entry.getValue();
                for (Class<? super Object> cls : key.e()) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (this.f5881c.containsKey(entry2.getKey())) {
                v<?> vVar = this.f5881c.get(entry2.getKey());
                for (j5.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(k.a(vVar, bVar));
                }
            } else {
                this.f5881c.put((Class) entry2.getKey(), v.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // c5.a, c5.d
    public /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // c5.d
    public synchronized <T> j5.b<T> b(Class<T> cls) {
        a0.c(cls, "Null interface requested.");
        return (j5.b<T>) this.f5880b.get(cls);
    }

    @Override // c5.d
    public synchronized <T> j5.b<Set<T>> c(Class<T> cls) {
        v<?> vVar = this.f5881c.get(cls);
        if (vVar != null) {
            return vVar;
        }
        return (j5.b<Set<T>>) f5878g;
    }

    @Override // c5.a, c5.d
    public /* bridge */ /* synthetic */ Set d(Class cls) {
        return super.d(cls);
    }

    public void h(boolean z9) {
        HashMap hashMap;
        if (b2.c.a(this.f5884f, null, Boolean.valueOf(z9))) {
            synchronized (this) {
                hashMap = new HashMap(this.f5879a);
            }
            g(hashMap, z9);
        }
    }
}
