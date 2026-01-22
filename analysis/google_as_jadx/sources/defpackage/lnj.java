package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lnj  reason: default package */
/* loaded from: classes.dex */
public class lnj extends ldu implements Serializable {
    private static final long serialVersionUID = 0;
    public final Map b;
    private transient Map c;

    public lnj(Map map) {
        this.b = map;
    }

    @Override // defpackage.ldu
    public final Object a(Object obj, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        return super.a(obj, obj2);
    }

    @Override // defpackage.ldu
    public final Iterator c() {
        return new lnc(this);
    }

    @Override // defpackage.ldu
    public final void f() {
        this.b.clear();
    }

    @Override // defpackage.ldu
    public final boolean g(Object obj) {
        if (obj != null && hie.M(this.b, obj)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.lnl
    public final int i() {
        int i = 0;
        for (Map map : this.b.values()) {
            i += map.size();
        }
        return i;
    }

    public final Object k(Object obj, Object obj2, Object obj3) {
        hgz.at(obj);
        hgz.at(obj2);
        hgz.at(obj3);
        Map map = (Map) this.b.get(obj);
        if (map == null) {
            Map map2 = this.b;
            map = lfx.b();
            map2.put(obj, map);
        }
        return map.put(obj2, obj3);
    }

    @Override // defpackage.lnl
    public final Map n() {
        Map map = this.c;
        if (map == null) {
            lnh lnhVar = new lnh(this);
            this.c = lnhVar;
            return lnhVar;
        }
        return map;
    }
}
