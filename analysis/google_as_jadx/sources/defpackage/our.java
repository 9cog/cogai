package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: our  reason: default package */
/* loaded from: classes.dex */
public final class our {
    public final long a;
    public final ouc b;
    public final ouq c;
    public final ConcurrentLinkedQueue d;

    public our(oue oueVar, TimeUnit timeUnit) {
        ogo.e(oueVar, "taskRunner");
        ogo.e(timeUnit, "timeUnit");
        this.a = timeUnit.toNanos(5L);
        this.b = oueVar.a();
        this.c = new ouq(this, String.valueOf(oty.e).concat(" ConnectionPool"));
        this.d = new ConcurrentLinkedQueue();
    }

    public final boolean a(osn osnVar, oum oumVar, List list, boolean z) {
        Iterator it = this.d.iterator();
        ogo.d(it, "iterator(...)");
        while (it.hasNext()) {
            oup oupVar = (oup) it.next();
            ogo.b(oupVar);
            synchronized (oupVar) {
                if (z) {
                    if (!oupVar.i()) {
                        continue;
                    }
                }
                if (oupVar.h(osnVar, list)) {
                    oumVar.e(oupVar);
                    return true;
                }
            }
        }
        return false;
    }
}
