package n5;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k5.r;
import k5.t;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class k implements x {

    /* renamed from: e  reason: collision with root package name */
    private final m5.c f11931e;

    /* renamed from: f  reason: collision with root package name */
    private final k5.d f11932f;

    /* renamed from: g  reason: collision with root package name */
    private final m5.d f11933g;

    /* renamed from: h  reason: collision with root package name */
    private final n5.e f11934h;

    /* renamed from: i  reason: collision with root package name */
    private final List<t> f11935i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends c {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f11936f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Method f11937g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ boolean f11938h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ w f11939i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ k5.e f11940j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ r5.a f11941k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f11942l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f11943m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Field field, boolean z9, boolean z10, boolean z11, Method method, boolean z12, w wVar, k5.e eVar, r5.a aVar, boolean z13, boolean z14) {
            super(str, field, z9, z10);
            this.f11936f = z11;
            this.f11937g = method;
            this.f11938h = z12;
            this.f11939i = wVar;
            this.f11940j = eVar;
            this.f11941k = aVar;
            this.f11942l = z13;
            this.f11943m = z14;
        }

        @Override // n5.k.c
        void a(s5.a aVar, int i10, Object[] objArr) {
            Object b10 = this.f11939i.b(aVar);
            if (b10 != null || !this.f11942l) {
                objArr[i10] = b10;
                return;
            }
            throw new k5.n("null is not allowed as value for record component '" + this.f11948c + "' of primitive type; at path " + aVar.p());
        }

        @Override // n5.k.c
        void b(s5.a aVar, Object obj) {
            Object b10 = this.f11939i.b(aVar);
            if (b10 == null && this.f11942l) {
                return;
            }
            if (this.f11936f) {
                k.b(obj, this.f11947b);
            } else if (this.f11943m) {
                String g10 = p5.a.g(this.f11947b, false);
                throw new k5.k("Cannot set value of 'static final' " + g10);
            }
            this.f11947b.set(obj, b10);
        }

        @Override // n5.k.c
        void c(s5.c cVar, Object obj) {
            Object obj2;
            if (this.f11949d) {
                if (this.f11936f) {
                    AccessibleObject accessibleObject = this.f11937g;
                    if (accessibleObject == null) {
                        accessibleObject = this.f11947b;
                    }
                    k.b(obj, accessibleObject);
                }
                Method method = this.f11937g;
                if (method != null) {
                    try {
                        obj2 = method.invoke(obj, new Object[0]);
                    } catch (InvocationTargetException e10) {
                        String g10 = p5.a.g(this.f11937g, false);
                        throw new k5.k("Accessor " + g10 + " threw exception", e10.getCause());
                    }
                } else {
                    obj2 = this.f11947b.get(obj);
                }
                if (obj2 == obj) {
                    return;
                }
                cVar.u(this.f11946a);
                (this.f11938h ? this.f11939i : new n(this.f11940j, this.f11939i, this.f11941k.d())).d(cVar, obj2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b<T, A> extends w<T> {

        /* renamed from: a  reason: collision with root package name */
        final Map<String, c> f11945a;

        b(Map<String, c> map) {
            this.f11945a = map;
        }

        @Override // k5.w
        public T b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            A e10 = e();
            try {
                aVar.b();
                while (aVar.u()) {
                    c cVar = this.f11945a.get(aVar.I());
                    if (cVar != null && cVar.f11950e) {
                        g(e10, aVar, cVar);
                    }
                    aVar.a0();
                }
                aVar.l();
                return f(e10);
            } catch (IllegalAccessException e11) {
                throw p5.a.e(e11);
            } catch (IllegalStateException e12) {
                throw new r(e12);
            }
        }

        @Override // k5.w
        public void d(s5.c cVar, T t9) {
            if (t9 == null) {
                cVar.y();
                return;
            }
            cVar.g();
            try {
                for (c cVar2 : this.f11945a.values()) {
                    cVar2.c(cVar, t9);
                }
                cVar.l();
            } catch (IllegalAccessException e10) {
                throw p5.a.e(e10);
            }
        }

        abstract A e();

        abstract T f(A a10);

        abstract void g(A a10, s5.a aVar, c cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final String f11946a;

        /* renamed from: b  reason: collision with root package name */
        final Field f11947b;

        /* renamed from: c  reason: collision with root package name */
        final String f11948c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f11949d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f11950e;

        protected c(String str, Field field, boolean z9, boolean z10) {
            this.f11946a = str;
            this.f11947b = field;
            this.f11948c = field.getName();
            this.f11949d = z9;
            this.f11950e = z10;
        }

        abstract void a(s5.a aVar, int i10, Object[] objArr);

        abstract void b(s5.a aVar, Object obj);

        abstract void c(s5.c cVar, Object obj);
    }

    /* loaded from: classes.dex */
    private static final class d<T> extends b<T, T> {

        /* renamed from: b  reason: collision with root package name */
        private final m5.i<T> f11951b;

        d(m5.i<T> iVar, Map<String, c> map) {
            super(map);
            this.f11951b = iVar;
        }

        @Override // n5.k.b
        T e() {
            return this.f11951b.a();
        }

        @Override // n5.k.b
        T f(T t9) {
            return t9;
        }

        @Override // n5.k.b
        void g(T t9, s5.a aVar, c cVar) {
            cVar.b(aVar, t9);
        }
    }

    /* loaded from: classes.dex */
    private static final class e<T> extends b<T, Object[]> {

        /* renamed from: e  reason: collision with root package name */
        static final Map<Class<?>, Object> f11952e = j();

        /* renamed from: b  reason: collision with root package name */
        private final Constructor<T> f11953b;

        /* renamed from: c  reason: collision with root package name */
        private final Object[] f11954c;

        /* renamed from: d  reason: collision with root package name */
        private final Map<String, Integer> f11955d;

        e(Class<T> cls, Map<String, c> map, boolean z9) {
            super(map);
            this.f11955d = new HashMap();
            Constructor<T> i10 = p5.a.i(cls);
            this.f11953b = i10;
            if (z9) {
                k.b(null, i10);
            } else {
                p5.a.l(i10);
            }
            String[] j10 = p5.a.j(cls);
            for (int i11 = 0; i11 < j10.length; i11++) {
                this.f11955d.put(j10[i11], Integer.valueOf(i11));
            }
            Class<?>[] parameterTypes = this.f11953b.getParameterTypes();
            this.f11954c = new Object[parameterTypes.length];
            for (int i12 = 0; i12 < parameterTypes.length; i12++) {
                this.f11954c[i12] = f11952e.get(parameterTypes[i12]);
            }
        }

        private static Map<Class<?>, Object> j() {
            HashMap hashMap = new HashMap();
            hashMap.put(Byte.TYPE, (byte) 0);
            hashMap.put(Short.TYPE, (short) 0);
            hashMap.put(Integer.TYPE, 0);
            hashMap.put(Long.TYPE, 0L);
            hashMap.put(Float.TYPE, Float.valueOf(0.0f));
            hashMap.put(Double.TYPE, Double.valueOf(0.0d));
            hashMap.put(Character.TYPE, (char) 0);
            hashMap.put(Boolean.TYPE, Boolean.FALSE);
            return hashMap;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n5.k.b
        /* renamed from: h */
        public Object[] e() {
            return (Object[]) this.f11954c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n5.k.b
        /* renamed from: i */
        public T f(Object[] objArr) {
            try {
                return this.f11953b.newInstance(objArr);
            } catch (IllegalAccessException e10) {
                throw p5.a.e(e10);
            } catch (IllegalArgumentException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + p5.a.c(this.f11953b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + p5.a.c(this.f11953b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + p5.a.c(this.f11953b) + "' with args " + Arrays.toString(objArr), e13.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n5.k.b
        /* renamed from: k */
        public void g(Object[] objArr, s5.a aVar, c cVar) {
            Integer num = this.f11955d.get(cVar.f11948c);
            if (num != null) {
                cVar.a(aVar, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + p5.a.c(this.f11953b) + "' for field with name '" + cVar.f11948c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public k(m5.c cVar, k5.d dVar, m5.d dVar2, n5.e eVar, List<t> list) {
        this.f11931e = cVar;
        this.f11932f = dVar;
        this.f11933g = dVar2;
        this.f11934h = eVar;
        this.f11935i = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <M extends AccessibleObject & Member> void b(Object obj, M m10) {
        if (Modifier.isStatic(m10.getModifiers())) {
            obj = null;
        }
        if (m5.l.a(m10, obj)) {
            return;
        }
        String g10 = p5.a.g(m10, true);
        throw new k5.k(g10 + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    private c d(k5.e eVar, Field field, Method method, String str, r5.a<?> aVar, boolean z9, boolean z10, boolean z11) {
        boolean a10 = m5.k.a(aVar.c());
        int modifiers = field.getModifiers();
        boolean z12 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        l5.b bVar = (l5.b) field.getAnnotation(l5.b.class);
        w<?> a11 = bVar != null ? this.f11934h.a(this.f11931e, eVar, aVar, bVar) : null;
        return new a(str, field, z9, z10, z11, method, a11 != null, a11 == null ? eVar.l(aVar) : a11, eVar, aVar, a10, z12);
    }

    private Map<String, c> e(k5.e eVar, r5.a<?> aVar, Class<?> cls, boolean z9, boolean z10) {
        boolean z11;
        Method method;
        c cVar;
        int i10;
        int i11;
        k kVar = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        r5.a<?> aVar2 = aVar;
        boolean z12 = z9;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            boolean z13 = true;
            boolean z14 = false;
            if (cls2 != cls && declaredFields.length > 0) {
                t.a b10 = m5.l.b(kVar.f11935i, cls2);
                if (b10 == t.a.BLOCK_ALL) {
                    throw new k5.k("ReflectionAccessFilter does not permit using reflection for " + cls2 + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z12 = b10 == t.a.BLOCK_INACCESSIBLE;
            }
            boolean z15 = z12;
            int length = declaredFields.length;
            int i12 = 0;
            while (i12 < length) {
                Field field = declaredFields[i12];
                boolean g10 = kVar.g(field, z13);
                boolean g11 = kVar.g(field, z14);
                if (g10 || g11) {
                    c cVar2 = null;
                    if (!z10) {
                        z11 = g11;
                        method = null;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        method = null;
                        z11 = false;
                    } else {
                        Method h10 = p5.a.h(cls2, field);
                        if (!z15) {
                            p5.a.l(h10);
                        }
                        if (h10.getAnnotation(l5.c.class) != null && field.getAnnotation(l5.c.class) == null) {
                            throw new k5.k("@SerializedName on " + p5.a.g(h10, z14) + " is not supported");
                        }
                        z11 = g11;
                        method = h10;
                    }
                    if (!z15 && method == null) {
                        p5.a.l(field);
                    }
                    Type o10 = m5.b.o(aVar2.d(), cls2, field.getGenericType());
                    List<String> f10 = kVar.f(field);
                    int size = f10.size();
                    int i13 = 0;
                    while (i13 < size) {
                        String str = f10.get(i13);
                        boolean z16 = i13 != 0 ? false : g10;
                        int i14 = i13;
                        c cVar3 = cVar2;
                        int i15 = size;
                        List<String> list = f10;
                        Field field2 = field;
                        int i16 = i12;
                        int i17 = length;
                        cVar2 = cVar3 == null ? (c) linkedHashMap.put(str, d(eVar, field, method, str, r5.a.b(o10), z16, z11, z15)) : cVar3;
                        i13 = i14 + 1;
                        g10 = z16;
                        i12 = i16;
                        size = i15;
                        f10 = list;
                        field = field2;
                        length = i17;
                    }
                    Field field3 = field;
                    i10 = i12;
                    i11 = length;
                    if (cVar2 != null) {
                        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + cVar.f11946a + "'; conflict is caused by fields " + p5.a.f(cVar.f11947b) + " and " + p5.a.f(field3));
                    }
                } else {
                    i10 = i12;
                    i11 = length;
                }
                i12 = i10 + 1;
                length = i11;
                z14 = false;
                z13 = true;
                kVar = this;
            }
            aVar2 = r5.a.b(m5.b.o(aVar2.d(), cls2, cls2.getGenericSuperclass()));
            cls2 = aVar2.c();
            kVar = this;
            z12 = z15;
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        l5.c cVar = (l5.c) field.getAnnotation(l5.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f11932f.g(field));
        }
        String value = cVar.value();
        String[] alternate = cVar.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        Collections.addAll(arrayList, alternate);
        return arrayList;
    }

    private boolean g(Field field, boolean z9) {
        return (this.f11933g.e(field.getType(), z9) || this.f11933g.i(field, z9)) ? false : true;
    }

    @Override // k5.x
    public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
        Class<? super T> c10 = aVar.c();
        if (Object.class.isAssignableFrom(c10)) {
            t.a b10 = m5.l.b(this.f11935i, c10);
            if (b10 != t.a.BLOCK_ALL) {
                boolean z9 = b10 == t.a.BLOCK_INACCESSIBLE;
                return p5.a.k(c10) ? new e(c10, e(eVar, aVar, c10, z9, true), z9) : new d(this.f11931e.b(aVar), e(eVar, aVar, c10, z9, false));
            }
            throw new k5.k("ReflectionAccessFilter does not permit using reflection for " + c10 + ". Register a TypeAdapter for this type or adjust the access filter.");
        }
        return null;
    }
}
