package defpackage;

import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentMap;
/* compiled from: PG */
/* renamed from: ksd  reason: default package */
/* loaded from: classes.dex */
public final class ksd {
    private static final ConcurrentMap c = new ConcurrentHashMap();
    private static final ConcurrentMap d = new ConcurrentHashMap();
    public final boolean a;
    final List b;
    private final IdentityHashMap e = new IdentityHashMap();

    private ksd(Class cls, boolean z) {
        boolean z2;
        Field[] declaredFields;
        List unmodifiableList;
        boolean z3;
        String str;
        Field field;
        this.a = z;
        if (z && cls.isEnum()) {
            z2 = false;
        } else {
            z2 = true;
        }
        hgz.ab(z2, "cannot ignore case on an enum: ".concat(cls.toString()));
        TreeSet treeSet = new TreeSet(new ksc());
        for (Field field2 : cls.getDeclaredFields()) {
            ksk b = ksk.b(field2);
            if (b != null) {
                String str2 = b.c;
                str2 = z ? str2.toLowerCase(Locale.US).intern() : str2;
                ksk kskVar = (ksk) this.e.get(str2);
                if (kskVar == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (true != z) {
                    str = "";
                } else {
                    str = "case-insensitive ";
                }
                if (kskVar == null) {
                    field = null;
                } else {
                    field = kskVar.b;
                }
                hgz.ag(z3, "two fields have the same %sname <%s>: %s and %s", str, str2, field2, field);
                this.e.put(str2, b);
                treeSet.add(str2);
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            ksd b2 = b(superclass, z);
            treeSet.addAll(b2.b);
            for (Map.Entry entry : b2.e.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!this.e.containsKey(str3)) {
                    this.e.put(str3, (ksk) entry.getValue());
                }
            }
        }
        if (treeSet.isEmpty()) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(new ArrayList(treeSet));
        }
        this.b = unmodifiableList;
    }

    public static ksd a(Class cls) {
        return b(cls, false);
    }

    public static ksd b(Class cls, boolean z) {
        ConcurrentMap concurrentMap;
        if (cls == null) {
            return null;
        }
        if (z) {
            concurrentMap = d;
        } else {
            concurrentMap = c;
        }
        ksd ksdVar = (ksd) concurrentMap.get(cls);
        if (ksdVar == null) {
            ksd ksdVar2 = new ksd(cls, z);
            ksd ksdVar3 = (ksd) concurrentMap.putIfAbsent(cls, ksdVar2);
            if (ksdVar3 == null) {
                return ksdVar2;
            }
            return ksdVar3;
        }
        return ksdVar;
    }

    public final ksk c(String str) {
        if (str != null) {
            if (this.a) {
                str = str.toLowerCase(Locale.US);
            }
            str = str.intern();
        }
        return (ksk) this.e.get(str);
    }
}
