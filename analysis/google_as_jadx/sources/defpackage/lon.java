package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
/* compiled from: PG */
/* renamed from: lon  reason: default package */
/* loaded from: classes.dex */
public abstract class lon {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    protected abstract Object a();

    public final Object b(lol lolVar, lpt lptVar) {
        Object obj = this.a.get(lolVar);
        if (obj != null) {
            return obj;
        }
        Object a = a();
        Object putIfAbsent = this.a.putIfAbsent(lolVar, a);
        if (putIfAbsent == null) {
            int i = ((log) lptVar).b;
            lom lomVar = null;
            for (int i2 = 0; i2 < i; i2++) {
                if (lof.f.equals(lptVar.c(i2))) {
                    Object e = lptVar.e(i2);
                    if (e instanceof lor) {
                        if (lomVar == null) {
                            lomVar = new lom(this, lolVar);
                        }
                        ((lor) e).a();
                    }
                }
            }
            return a;
        }
        return putIfAbsent;
    }
}
