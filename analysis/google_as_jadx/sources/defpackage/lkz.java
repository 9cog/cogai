package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lkz  reason: default package */
/* loaded from: classes.dex */
public final class lkz extends lkx {
    final Map a;
    final pac b;

    public lkz(Map map, pac pacVar) {
        this.a = map;
        this.b = pacVar;
    }

    @Override // defpackage.lkx
    public final Iterator a() {
        Iterator it = this.a.entrySet().iterator();
        pac pacVar = this.b;
        hgz.at(pacVar);
        return new lin(it, new lkr(pacVar));
    }

    @Override // defpackage.lkx, java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2 = this.a.get(obj);
        if (obj2 == null && !this.a.containsKey(obj)) {
            return null;
        }
        return this.b.b(obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.a.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (this.a.containsKey(obj)) {
            return this.b.b(this.a.remove(obj));
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new lla(this);
    }
}
