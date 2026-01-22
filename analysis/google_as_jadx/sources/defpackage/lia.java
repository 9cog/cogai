package defpackage;

import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lia  reason: default package */
/* loaded from: classes.dex */
public final class lia extends lhj {
    public final lic a() {
        Map map = this.a;
        if (map == null) {
            return lfm.a;
        }
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return lfm.a;
        }
        lgu lguVar = new lgu(entrySet.size());
        int i = 0;
        for (Map.Entry entry : entrySet) {
            Object key = entry.getKey();
            lhz G = lhz.G(((lhx) entry.getValue()).f());
            if (!G.isEmpty()) {
                lguVar.h(key, G);
                i += G.size();
            }
        }
        return new lic(lguVar.b(), i);
    }

    public final void b(Object obj, Object obj2) {
        super.f(obj, obj2);
    }

    @Override // defpackage.lhj
    public final lgg c(int i) {
        return lhz.E(i);
    }

    @Override // defpackage.lhj
    public final int h(Iterable iterable) {
        if (!(iterable instanceof Set)) {
            return 4;
        }
        return Math.max(4, ((Set) iterable).size());
    }

    public final void i(Object obj, Iterable iterable) {
        super.g(obj, iterable);
    }
}
