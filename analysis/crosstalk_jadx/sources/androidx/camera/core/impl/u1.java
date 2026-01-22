package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.t0;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
/* loaded from: classes.dex */
public final class u1 extends x1 implements t1 {
    private static final t0.c J = t0.c.OPTIONAL;

    private u1(TreeMap<t0.a<?>, Map<t0.c, Object>> treeMap) {
        super(treeMap);
    }

    public static u1 V() {
        return new u1(new TreeMap(x1.H));
    }

    public static u1 W(t0 t0Var) {
        TreeMap treeMap = new TreeMap(x1.H);
        for (t0.a<?> aVar : t0Var.c()) {
            Set<t0.c> C = t0Var.C(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (t0.c cVar : C) {
                arrayMap.put(cVar, t0Var.q(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new u1(treeMap);
    }

    public <ValueT> ValueT X(t0.a<ValueT> aVar) {
        return (ValueT) this.G.remove(aVar);
    }

    @Override // androidx.camera.core.impl.t1
    public <ValueT> void o(t0.a<ValueT> aVar, t0.c cVar, ValueT valuet) {
        Map<t0.c, Object> map = this.G.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.G.put(aVar, arrayMap);
            arrayMap.put(cVar, valuet);
            return;
        }
        t0.c cVar2 = (t0.c) Collections.min(map.keySet());
        if (Objects.equals(map.get(cVar2), valuet) || !s0.a(cVar2, cVar)) {
            map.put(cVar, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.c() + ", existing value (" + cVar2 + ")=" + map.get(cVar2) + ", conflicting (" + cVar + ")=" + valuet);
    }

    @Override // androidx.camera.core.impl.t1
    public <ValueT> void v(t0.a<ValueT> aVar, ValueT valuet) {
        o(aVar, J, valuet);
    }
}
