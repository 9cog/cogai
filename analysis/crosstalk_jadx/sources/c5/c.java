package c5;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public final class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Set<Class<? super T>> f5855a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<o> f5856b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5857c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5858d;

    /* renamed from: e  reason: collision with root package name */
    private final g<T> f5859e;

    /* renamed from: f  reason: collision with root package name */
    private final Set<Class<?>> f5860f;

    /* loaded from: classes.dex */
    public static class b<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Set<Class<? super T>> f5861a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<o> f5862b;

        /* renamed from: c  reason: collision with root package name */
        private int f5863c;

        /* renamed from: d  reason: collision with root package name */
        private int f5864d;

        /* renamed from: e  reason: collision with root package name */
        private g<T> f5865e;

        /* renamed from: f  reason: collision with root package name */
        private Set<Class<?>> f5866f;

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            HashSet hashSet = new HashSet();
            this.f5861a = hashSet;
            this.f5862b = new HashSet();
            this.f5863c = 0;
            this.f5864d = 0;
            this.f5866f = new HashSet();
            a0.c(cls, "Null interface");
            hashSet.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                a0.c(cls2, "Null interface");
            }
            Collections.addAll(this.f5861a, clsArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> e() {
            this.f5864d = 1;
            return this;
        }

        private void f(Class<?> cls) {
            a0.a(!this.f5861a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(o oVar) {
            a0.c(oVar, "Null dependency");
            f(oVar.b());
            this.f5862b.add(oVar);
            return this;
        }

        public c<T> c() {
            a0.d(this.f5865e != null, "Missing required property: factory.");
            return new c<>(new HashSet(this.f5861a), new HashSet(this.f5862b), this.f5863c, this.f5864d, this.f5865e, this.f5866f);
        }

        public b<T> d(g<T> gVar) {
            this.f5865e = (g) a0.c(gVar, "Null factory");
            return this;
        }
    }

    private c(Set<Class<? super T>> set, Set<o> set2, int i10, int i11, g<T> gVar, Set<Class<?>> set3) {
        this.f5855a = Collections.unmodifiableSet(set);
        this.f5856b = Collections.unmodifiableSet(set2);
        this.f5857c = i10;
        this.f5858d = i11;
        this.f5859e = gVar;
        this.f5860f = Collections.unmodifiableSet(set3);
    }

    public static <T> b<T> a(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> b(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> b<T> g(Class<T> cls) {
        return a(cls).e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object k(Object obj, d dVar) {
        return obj;
    }

    @SafeVarargs
    public static <T> c<T> l(T t9, Class<T> cls, Class<? super T>... clsArr) {
        return b(cls, clsArr).d(c5.b.b(t9)).c();
    }

    public Set<o> c() {
        return this.f5856b;
    }

    public g<T> d() {
        return this.f5859e;
    }

    public Set<Class<? super T>> e() {
        return this.f5855a;
    }

    public Set<Class<?>> f() {
        return this.f5860f;
    }

    public boolean h() {
        return this.f5857c == 1;
    }

    public boolean i() {
        return this.f5857c == 2;
    }

    public boolean j() {
        return this.f5858d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f5855a.toArray()) + ">{" + this.f5857c + ", type=" + this.f5858d + ", deps=" + Arrays.toString(this.f5856b.toArray()) + "}";
    }
}
