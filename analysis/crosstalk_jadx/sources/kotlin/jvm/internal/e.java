package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p7.d0;
import p7.e0;
/* loaded from: classes.dex */
public final class e implements f8.c<Object>, d {

    /* renamed from: f  reason: collision with root package name */
    public static final a f11454f = new a(null);

    /* renamed from: g  reason: collision with root package name */
    private static final Map<Class<? extends o7.c<?>>, Integer> f11455g;

    /* renamed from: h  reason: collision with root package name */
    private static final HashMap<String, String> f11456h;

    /* renamed from: i  reason: collision with root package name */
    private static final HashMap<String, String> f11457i;

    /* renamed from: j  reason: collision with root package name */
    private static final HashMap<String, String> f11458j;

    /* renamed from: k  reason: collision with root package name */
    private static final Map<String, String> f11459k;

    /* renamed from: e  reason: collision with root package name */
    private final Class<?> f11460e;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a(Class<?> jClass) {
            String str;
            Method enclosingMethod;
            String T;
            String U;
            String U2;
            k.e(jClass, "jClass");
            String str2 = null;
            if (!jClass.isAnonymousClass()) {
                if (jClass.isLocalClass()) {
                    String name = jClass.getSimpleName();
                    if (jClass.getEnclosingMethod() != null) {
                        k.d(name, "name");
                        U2 = h8.o.U(name, enclosingMethod.getName() + '$', null, 2, null);
                        if (U2 != null) {
                            return U2;
                        }
                    }
                    Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
                    k.d(name, "name");
                    if (enclosingConstructor == null) {
                        T = h8.o.T(name, '$', null, 2, null);
                        return T;
                    }
                    U = h8.o.U(name, enclosingConstructor.getName() + '$', null, 2, null);
                    return U;
                } else if (!jClass.isArray()) {
                    String str3 = (String) e.f11459k.get(jClass.getName());
                    return str3 == null ? jClass.getSimpleName() : str3;
                } else {
                    Class<?> componentType = jClass.getComponentType();
                    if (componentType.isPrimitive() && (str = (String) e.f11459k.get(componentType.getName())) != null) {
                        str2 = str + "Array";
                    }
                    if (str2 == null) {
                        return "Array";
                    }
                }
            }
            return str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List f10;
        int i10;
        Map<Class<? extends o7.c<?>>, Integer> j10;
        int a10;
        String W;
        String W2;
        int i11 = 0;
        f10 = p7.n.f(y7.a.class, y7.l.class, y7.p.class, y7.q.class, y7.r.class, y7.s.class, y7.t.class, y7.u.class, y7.v.class, y7.w.class, y7.b.class, y7.c.class, y7.d.class, y7.e.class, y7.f.class, y7.g.class, y7.h.class, y7.i.class, y7.j.class, y7.k.class, y7.m.class, y7.n.class, y7.o.class);
        i10 = p7.o.i(f10, 10);
        ArrayList arrayList = new ArrayList(i10);
        for (Object obj : f10) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                p7.n.h();
            }
            arrayList.add(o7.o.a((Class) obj, Integer.valueOf(i11)));
            i11 = i12;
        }
        j10 = e0.j(arrayList);
        f11455g = j10;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f11456h = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f11457i = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        k.d(values, "primitiveFqNames.values");
        for (String kotlinName : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            k.d(kotlinName, "kotlinName");
            W2 = h8.o.W(kotlinName, '.', null, 2, null);
            sb.append(W2);
            sb.append("CompanionObject");
            o7.j a11 = o7.o.a(sb.toString(), kotlinName + ".Companion");
            hashMap3.put(a11.c(), a11.d());
        }
        for (Map.Entry<Class<? extends o7.c<?>>, Integer> entry : f11455g.entrySet()) {
            int intValue = entry.getValue().intValue();
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + intValue);
        }
        f11458j = hashMap3;
        a10 = d0.a(hashMap3.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            W = h8.o.W((String) entry2.getValue(), '.', null, 2, null);
            linkedHashMap.put(key, W);
        }
        f11459k = linkedHashMap;
    }

    public e(Class<?> jClass) {
        k.e(jClass, "jClass");
        this.f11460e = jClass;
    }

    @Override // f8.c
    public String a() {
        return f11454f.a(b());
    }

    @Override // kotlin.jvm.internal.d
    public Class<?> b() {
        return this.f11460e;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && k.a(x7.a.b(this), x7.a.b((f8.c) obj));
    }

    public int hashCode() {
        return x7.a.b(this).hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}
