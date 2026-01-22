package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.t0;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class x1 implements t0 {
    protected static final Comparator<t0.a<?>> H;
    private static final x1 I;
    protected final TreeMap<t0.a<?>, Map<t0.c, Object>> G;

    static {
        Comparator<t0.a<?>> comparator = new Comparator() { // from class: androidx.camera.core.impl.w1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int U;
                U = x1.U((t0.a) obj, (t0.a) obj2);
                return U;
            }
        };
        H = comparator;
        I = new x1(new TreeMap(comparator));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x1(TreeMap<t0.a<?>, Map<t0.c, Object>> treeMap) {
        this.G = treeMap;
    }

    public static x1 S() {
        return I;
    }

    public static x1 T(t0 t0Var) {
        if (x1.class.equals(t0Var.getClass())) {
            return (x1) t0Var;
        }
        TreeMap treeMap = new TreeMap(H);
        for (t0.a<?> aVar : t0Var.c()) {
            Set<t0.c> C = t0Var.C(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (t0.c cVar : C) {
                arrayMap.put(cVar, t0Var.q(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new x1(treeMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int U(t0.a aVar, t0.a aVar2) {
        return aVar.c().compareTo(aVar2.c());
    }

    @Override // androidx.camera.core.impl.t0
    public t0.c B(t0.a<?> aVar) {
        Map<t0.c, Object> map = this.G.get(aVar);
        if (map != null) {
            return (t0.c) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.t0
    public Set<t0.c> C(t0.a<?> aVar) {
        Map<t0.c, Object> map = this.G.get(aVar);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.t0
    public <ValueT> ValueT a(t0.a<ValueT> aVar) {
        Map<t0.c, Object> map = this.G.get(aVar);
        if (map != null) {
            return (ValueT) map.get((t0.c) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.t0
    public boolean b(t0.a<?> aVar) {
        return this.G.containsKey(aVar);
    }

    @Override // androidx.camera.core.impl.t0
    public Set<t0.a<?>> c() {
        return Collections.unmodifiableSet(this.G.keySet());
    }

    @Override // androidx.camera.core.impl.t0
    public <ValueT> ValueT d(t0.a<ValueT> aVar, ValueT valuet) {
        try {
            return (ValueT) a(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001a  */
    @Override // androidx.camera.core.impl.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p(String str, t0.b bVar) {
        for (Map.Entry<t0.a<?>, Map<t0.c, Object>> entry : this.G.tailMap(t0.a.a(str, Void.class)).entrySet()) {
            if (!entry.getKey().c().startsWith(str) || !bVar.a(entry.getKey())) {
                return;
            }
            while (r0.hasNext()) {
            }
        }
    }

    @Override // androidx.camera.core.impl.t0
    public <ValueT> ValueT q(t0.a<ValueT> aVar, t0.c cVar) {
        Map<t0.c, Object> map = this.G.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        } else if (map.containsKey(cVar)) {
            return (ValueT) map.get(cVar);
        } else {
            throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
        }
    }
}
