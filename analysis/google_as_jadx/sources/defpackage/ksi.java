package defpackage;

import java.util.AbstractMap;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ksi  reason: default package */
/* loaded from: classes.dex */
public final class ksi extends AbstractMap {
    final Object a;
    final ksd b;

    public ksi(Object obj, boolean z) {
        this.a = obj;
        this.b = ksd.b(obj.getClass(), z);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Set entrySet() {
        return new ksh(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        ksk c;
        if ((obj instanceof String) && (c = this.b.c((String) obj)) != null) {
            return c.d(this.a);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Object put(Object obj, Object obj2) {
        String str = (String) obj;
        ksk c = this.b.c(str);
        a.x(c, "no field of key ".concat(String.valueOf(str)));
        Object d = c.d(this.a);
        hgz.at(obj2);
        c.e(this.a, obj2);
        return d;
    }
}
