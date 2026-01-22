package m5;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import k5.t;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Type, k5.f<?>> f11703a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f11704b;

    /* renamed from: c  reason: collision with root package name */
    private final List<k5.t> f11705c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class a<T> implements m5.i<T> {
        a() {
        }

        @Override // m5.i
        public T a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class b<T> implements m5.i<T> {
        b() {
        }

        @Override // m5.i
        public T a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: m5.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0181c<T> implements m5.i<T> {
        C0181c() {
        }

        @Override // m5.i
        public T a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class d<T> implements m5.i<T> {
        d() {
        }

        @Override // m5.i
        public T a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class e<T> implements m5.i<T> {
        e() {
        }

        @Override // m5.i
        public T a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class f<T> implements m5.i<T> {
        f() {
        }

        @Override // m5.i
        public T a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class g<T> implements m5.i<T> {
        g() {
        }

        @Override // m5.i
        public T a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class h<T> implements m5.i<T> {
        h() {
        }

        @Override // m5.i
        public T a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class i<T> implements m5.i<T> {
        i() {
        }

        @Override // m5.i
        public T a() {
            return (T) new m5.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class j<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f11706a;

        j(Class cls) {
            this.f11706a = cls;
        }

        @Override // m5.i
        public T a() {
            try {
                return (T) m5.n.f11773a.d(this.f11706a);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to create instance of " + this.f11706a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    class k<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k5.f f11708a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f11709b;

        k(k5.f fVar, Type type) {
            this.f11708a = fVar;
            this.f11709b = type;
        }

        @Override // m5.i
        public T a() {
            return (T) this.f11708a.a(this.f11709b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class l<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f11711a;

        l(String str) {
            this.f11711a = str;
        }

        @Override // m5.i
        public T a() {
            throw new k5.k(this.f11711a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    class m<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k5.f f11713a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f11714b;

        m(k5.f fVar, Type type) {
            this.f11713a = fVar;
            this.f11714b = type;
        }

        @Override // m5.i
        public T a() {
            return (T) this.f11713a.a(this.f11714b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    class n<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f11716a;

        n(String str) {
            this.f11716a = str;
        }

        @Override // m5.i
        public T a() {
            throw new k5.k(this.f11716a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    class o<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f11718a;

        o(String str) {
            this.f11718a = str;
        }

        @Override // m5.i
        public T a() {
            throw new k5.k(this.f11718a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class p<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f11720a;

        p(Type type) {
            this.f11720a = type;
        }

        @Override // m5.i
        public T a() {
            Type type = this.f11720a;
            if (!(type instanceof ParameterizedType)) {
                throw new k5.k("Invalid EnumSet type: " + this.f11720a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new k5.k("Invalid EnumSet type: " + this.f11720a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class q<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f11721a;

        q(Type type) {
            this.f11721a = type;
        }

        @Override // m5.i
        public T a() {
            Type type = this.f11721a;
            if (!(type instanceof ParameterizedType)) {
                throw new k5.k("Invalid EnumMap type: " + this.f11721a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) new EnumMap((Class) type2);
            }
            throw new k5.k("Invalid EnumMap type: " + this.f11721a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class r<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f11722a;

        r(String str) {
            this.f11722a = str;
        }

        @Override // m5.i
        public T a() {
            throw new k5.k(this.f11722a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class s<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f11723a;

        s(String str) {
            this.f11723a = str;
        }

        @Override // m5.i
        public T a() {
            throw new k5.k(this.f11723a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public class t<T> implements m5.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Constructor f11724a;

        t(Constructor constructor) {
            this.f11724a = constructor;
        }

        @Override // m5.i
        public T a() {
            try {
                return (T) this.f11724a.newInstance(new Object[0]);
            } catch (IllegalAccessException e10) {
                throw p5.a.e(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Failed to invoke constructor '" + p5.a.c(this.f11724a) + "' with no args", e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to invoke constructor '" + p5.a.c(this.f11724a) + "' with no args", e12.getCause());
            }
        }
    }

    public c(Map<Type, k5.f<?>> map, boolean z9, List<k5.t> list) {
        this.f11703a = map;
        this.f11704b = z9;
        this.f11705c = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Class<?> cls) {
        StringBuilder sb;
        String str;
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            sb = new StringBuilder();
            str = "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ";
        } else if (!Modifier.isAbstract(modifiers)) {
            return null;
        } else {
            sb = new StringBuilder();
            str = "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ";
        }
        sb.append(str);
        sb.append(cls.getName());
        return sb.toString();
    }

    private static <T> m5.i<T> c(Class<? super T> cls, t.a aVar) {
        String m10;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        boolean z9 = false;
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            t.a aVar2 = t.a.ALLOW;
            if (aVar == aVar2 || (m5.l.a(declaredConstructor, null) && (aVar != t.a.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                z9 = true;
            }
            if (z9) {
                return (aVar != aVar2 || (m10 = p5.a.m(declaredConstructor)) == null) ? new t(declaredConstructor) : new s(m10);
            }
            return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static <T> m5.i<T> d(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new a() : Set.class.isAssignableFrom(cls) ? new b() : Queue.class.isAssignableFrom(cls) ? new C0181c() : new d();
        } else if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new e() : ConcurrentMap.class.isAssignableFrom(cls) ? new f() : SortedMap.class.isAssignableFrom(cls) ? new g() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(r5.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) ? new i() : new h();
        } else {
            return null;
        }
    }

    private static <T> m5.i<T> e(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    private <T> m5.i<T> f(Class<? super T> cls) {
        if (this.f11704b) {
            return new j(cls);
        }
        return new l("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public <T> m5.i<T> b(r5.a<T> aVar) {
        Type d10 = aVar.d();
        Class<? super T> c10 = aVar.c();
        k5.f<?> fVar = this.f11703a.get(d10);
        if (fVar != null) {
            return new k(fVar, d10);
        }
        k5.f<?> fVar2 = this.f11703a.get(c10);
        if (fVar2 != null) {
            return new m(fVar2, d10);
        }
        m5.i<T> e10 = e(d10, c10);
        if (e10 != null) {
            return e10;
        }
        t.a b10 = m5.l.b(this.f11705c, c10);
        m5.i<T> c11 = c(c10, b10);
        if (c11 != null) {
            return c11;
        }
        m5.i<T> d11 = d(d10, c10);
        if (d11 != null) {
            return d11;
        }
        String a10 = a(c10);
        if (a10 != null) {
            return new n(a10);
        }
        if (b10 == t.a.ALLOW) {
            return f(c10);
        }
        return new o("Unable to create instance of " + c10 + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f11703a.toString();
    }
}
