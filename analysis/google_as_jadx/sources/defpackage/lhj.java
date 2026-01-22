package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lhj  reason: default package */
/* loaded from: classes.dex */
public class lhj {
    Map a;

    public lgg c(int i) {
        return lgq.e(i);
    }

    public final lhp d() {
        Map map = this.a;
        if (map == null) {
            return lfl.a;
        }
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return lfl.a;
        }
        lgu lguVar = new lgu(entrySet.size());
        int i = 0;
        for (Map.Entry entry : entrySet) {
            Object key = entry.getKey();
            lgq f = ((lgl) entry.getValue()).f();
            lguVar.h(key, f);
            i += ((lmc) f).c;
        }
        return new lgs(lguVar.b(), i);
    }

    final Map e() {
        Map map = this.a;
        if (map == null) {
            lem lemVar = new lem();
            this.a = lemVar;
            return lemVar;
        }
        return map;
    }

    public final void f(Object obj, Object obj2) {
        hgz.Q(obj, obj2);
        lgg lggVar = (lgg) e().get(obj);
        if (lggVar == null) {
            lggVar = c(4);
            e().put(obj, lggVar);
        }
        lggVar.c(obj2);
    }

    public final void g(Object obj, Iterable iterable) {
        if (obj != null) {
            Iterator it = iterable.iterator();
            if (it.hasNext()) {
                lgg lggVar = (lgg) e().get(obj);
                if (lggVar == null) {
                    lggVar = c(h(iterable));
                    e().put(obj, lggVar);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    hgz.Q(obj, next);
                    lggVar.c(next);
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null key in entry: null=".concat(hgz.x(iterable)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int h(Iterable iterable) {
        if (!(iterable instanceof Collection)) {
            return 4;
        }
        return Math.max(4, iterable.size());
    }
}
