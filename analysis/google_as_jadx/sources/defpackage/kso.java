package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: kso  reason: default package */
/* loaded from: classes.dex */
public class kso extends AbstractMap implements Cloneable {
    Map a;
    final ksd b;

    public kso() {
        EnumSet noneOf = EnumSet.noneOf(ksn.class);
        this.a = new ksa();
        this.b = ksd.b(getClass(), noneOf.contains(ksn.a));
    }

    @Override // java.util.AbstractMap
    /* renamed from: b */
    public kso clone() {
        try {
            kso ksoVar = (kso) super.clone();
            kse.b(this, ksoVar);
            ksoVar.a = (Map) kse.a(this.a);
            return ksoVar;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException(e);
        }
    }

    public void c(String str, Object obj) {
        ksk c = this.b.c(str);
        if (c != null) {
            c.e(this, obj);
            return;
        }
        if (this.b.a) {
            str = str.toLowerCase(Locale.US);
        }
        this.a.put(str, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new ksm(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof kso)) {
            kso ksoVar = (kso) obj;
            if (super.equals(ksoVar) && Objects.equals(this.b, ksoVar.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        ksk c = this.b.c(str);
        if (c != null) {
            return c.d(this);
        }
        if (this.b.a) {
            str = str.toLowerCase(Locale.US);
        }
        return this.a.get(str);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        String str = (String) obj;
        ksk c = this.b.c(str);
        if (c != null) {
            Object d = c.d(this);
            c.e(this, obj2);
            return d;
        }
        if (this.b.a) {
            str = str.toLowerCase(Locale.US);
        }
        return this.a.put(str, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        if (this.b.c(str) == null) {
            if (this.b.a) {
                str = str.toLowerCase(Locale.US);
            }
            return this.a.remove(str);
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        String valueOf = String.valueOf(this.b.b);
        String abstractMap = super.toString();
        return "GenericData{classInfo=" + valueOf + ", " + abstractMap + "}";
    }
}
