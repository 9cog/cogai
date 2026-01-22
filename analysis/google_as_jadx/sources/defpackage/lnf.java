package defpackage;

import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lnf  reason: default package */
/* loaded from: classes.dex */
public final class lnf extends lkx {
    final Object a;
    Map b;
    final /* synthetic */ lnj c;

    public lnf(lnj lnjVar, Object obj) {
        this.c = lnjVar;
        hgz.at(obj);
        this.a = obj;
    }

    @Override // defpackage.lkx
    public final Iterator a() {
        c();
        Map map = this.b;
        if (map == null) {
            return liq.a;
        }
        return new lnd(this, map.entrySet().iterator());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        c();
        Map map = this.b;
        if (map != null && map.isEmpty()) {
            lnj lnjVar = this.c;
            lnjVar.b.remove(this.a);
            this.b = null;
        }
    }

    final void c() {
        Map map = this.b;
        if (map != null) {
            if (map.isEmpty()) {
                lnj lnjVar = this.c;
                if (!lnjVar.b.containsKey(this.a)) {
                    return;
                }
            } else {
                return;
            }
        }
        lnj lnjVar2 = this.c;
        this.b = (Map) lnjVar2.b.get(this.a);
    }

    @Override // defpackage.lkx, java.util.AbstractMap, java.util.Map
    public final void clear() {
        c();
        Map map = this.b;
        if (map != null) {
            map.clear();
        }
        b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map;
        c();
        if (obj != null && (map = this.b) != null && hie.M(map, obj)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map map;
        c();
        if (obj != null && (map = this.b) != null) {
            return hie.H(map, obj);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        hgz.at(obj);
        hgz.at(obj2);
        Map map = this.b;
        if (map != null && !map.isEmpty()) {
            return this.b.put(obj, obj2);
        }
        return this.c.k(this.a, obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        c();
        Map map = this.b;
        if (map == null) {
            return null;
        }
        Object I = hie.I(map, obj);
        b();
        return I;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        c();
        Map map = this.b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
