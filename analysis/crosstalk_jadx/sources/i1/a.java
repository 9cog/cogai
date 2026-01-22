package i1;

import i1.d;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import p7.v;
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: a  reason: collision with root package name */
    private final Map<d.a<?>, Object> f9665a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f9666b;

    /* renamed from: i1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0137a extends l implements y7.l<Map.Entry<d.a<?>, Object>, CharSequence> {

        /* renamed from: e  reason: collision with root package name */
        public static final C0137a f9667e = new C0137a();

        C0137a() {
            super(1);
        }

        @Override // y7.l
        /* renamed from: a */
        public final CharSequence invoke(Map.Entry<d.a<?>, Object> entry) {
            k.e(entry, "entry");
            return "  " + entry.getKey().a() + " = " + entry.getValue();
        }
    }

    public a() {
        this(null, false, 3, null);
    }

    public a(Map<d.a<?>, Object> preferencesMap, boolean z9) {
        k.e(preferencesMap, "preferencesMap");
        this.f9665a = preferencesMap;
        this.f9666b = new AtomicBoolean(z9);
    }

    public /* synthetic */ a(Map map, boolean z9, int i10, kotlin.jvm.internal.g gVar) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z9);
    }

    @Override // i1.d
    public Map<d.a<?>, Object> a() {
        Map<d.a<?>, Object> unmodifiableMap = Collections.unmodifiableMap(this.f9665a);
        k.d(unmodifiableMap, "unmodifiableMap(preferencesMap)");
        return unmodifiableMap;
    }

    @Override // i1.d
    public <T> T b(d.a<T> key) {
        k.e(key, "key");
        return (T) this.f9665a.get(key);
    }

    public final void e() {
        if (!(!this.f9666b.get())) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return k.a(this.f9665a, ((a) obj).f9665a);
        }
        return false;
    }

    public final void f() {
        e();
        this.f9665a.clear();
    }

    public final void g() {
        this.f9666b.set(true);
    }

    public final void h(d.b<?>... pairs) {
        k.e(pairs, "pairs");
        e();
        for (d.b<?> bVar : pairs) {
            k(bVar.a(), bVar.b());
        }
    }

    public int hashCode() {
        return this.f9665a.hashCode();
    }

    public final <T> T i(d.a<T> key) {
        k.e(key, "key");
        e();
        return (T) this.f9665a.remove(key);
    }

    public final <T> void j(d.a<T> key, T t9) {
        k.e(key, "key");
        k(key, t9);
    }

    public final void k(d.a<?> key, Object obj) {
        Map<d.a<?>, Object> map;
        Set J;
        k.e(key, "key");
        e();
        if (obj == null) {
            i(key);
            return;
        }
        if (obj instanceof Set) {
            map = this.f9665a;
            J = v.J((Iterable) obj);
            obj = Collections.unmodifiableSet(J);
            k.d(obj, "unmodifiableSet(value.toSet())");
        } else {
            map = this.f9665a;
        }
        map.put(key, obj);
    }

    public String toString() {
        String v9;
        v9 = v.v(this.f9665a.entrySet(), ",\n", "{\n", "\n}", 0, null, C0137a.f9667e, 24, null);
        return v9;
    }
}
