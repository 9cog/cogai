package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ogj  reason: default package */
/* loaded from: classes.dex */
public final class ogj implements ohn, ogi {
    public static final Map a;
    public static final HashMap b;
    public static final Map c;
    private static final HashMap d;
    private static final HashMap e;
    private final Class f;

    static {
        List P = obr.P(ofi.class, oft.class, ofx.class, ofy.class, ofz.class, oga.class, ogb.class, ogc.class, ogd.class, oge.class, ofj.class, ofk.class, ofl.class, ofm.class, ofn.class, ofo.class, ofp.class, ofq.class, ofr.class, ofs.class, ofu.class, ofv.class, ofw.class);
        ArrayList arrayList = new ArrayList(obr.aC(P));
        int i = 0;
        for (Object obj : P) {
            int i2 = i + 1;
            if (i < 0) {
                obr.T();
            }
            arrayList.add(new ocb((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        a = obr.F(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        d = hashMap;
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        e = hashMap2;
        HashMap hashMap3 = new HashMap();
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
        ogo.d(values, "<get-values>(...)");
        for (String str : values) {
            ogo.b(str);
            String R = ogy.R(str);
            ocb ocbVar = new ocb("kotlin.jvm.internal." + R + "CompanionObject", String.valueOf(str).concat(".Companion"));
            hashMap3.put(ocbVar.a, ocbVar.b);
        }
        for (Map.Entry entry : a.entrySet()) {
            int intValue = ((Number) entry.getValue()).intValue();
            String name = ((Class) entry.getKey()).getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        b = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(obr.B(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), ogy.R((String) entry2.getValue()));
        }
        c = linkedHashMap;
    }

    public ogj(Class cls) {
        ogo.e(cls, "jClass");
        this.f = cls;
    }

    @Override // defpackage.ogi
    public final Class a() {
        return this.f;
    }

    @Override // defpackage.ohn
    public final String b() {
        String str;
        Class cls = this.f;
        ogo.e(cls, "jClass");
        String str2 = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) b.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            if (str2 == null) {
                return "kotlin.Array";
            }
            return str2;
        }
        String str3 = (String) b.get(cls.getName());
        if (str3 == null) {
            return cls.getCanonicalName();
        }
        return str3;
    }

    @Override // defpackage.ohn
    public final String c() {
        String str;
        Class cls = this.f;
        ogo.e(cls, "jClass");
        String str2 = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                ogo.b(simpleName);
                String s = ogy.s(simpleName, String.valueOf(enclosingMethod.getName()).concat("$"), simpleName);
                if (s != null) {
                    return s;
                }
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                ogo.b(simpleName);
                return ogy.s(simpleName, String.valueOf(enclosingConstructor.getName()).concat("$"), simpleName);
            }
            ogo.b(simpleName);
            ogo.e(simpleName, "<this>");
            ogo.e(simpleName, "missingDelimiterValue");
            int E = ogy.E(simpleName, '$', 0, 6);
            if (E != -1) {
                String substring = simpleName.substring(E + 1, simpleName.length());
                ogo.d(substring, "substring(...)");
                return substring;
            }
            return simpleName;
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) c.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            if (str2 == null) {
                return "Array";
            }
            return str2;
        } else {
            String str3 = (String) c.get(cls.getName());
            if (str3 == null) {
                return cls.getSimpleName();
            }
            return str3;
        }
    }

    @Override // defpackage.ohn
    public final boolean d(Object obj) {
        Class cls = this.f;
        ogo.e(cls, "jClass");
        Map map = a;
        ogo.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return ogy.b(obj, num.intValue());
        }
        if (cls.isPrimitive()) {
            cls = ogl.z(ogl.A(cls));
        }
        return cls.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ogj) && ogo.i(ogl.z(this), ogl.z((ohn) obj))) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ohn
    public final int hashCode() {
        return ogl.z(this).hashCode();
    }

    public final String toString() {
        Class cls = this.f;
        Objects.toString(cls);
        return String.valueOf(cls).concat(" (Kotlin reflection is not available)");
    }
}
