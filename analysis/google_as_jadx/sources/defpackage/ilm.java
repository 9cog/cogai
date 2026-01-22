package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ilm  reason: default package */
/* loaded from: classes.dex */
public final class ilm implements ilk {
    private final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    private final Executor b;

    public ilm(Executor executor) {
        this.b = executor;
    }

    @Override // defpackage.ilk
    public final void a(Object obj) {
        this.a.add(obj);
    }

    @Override // defpackage.ilk
    public final void b(Object obj) {
        this.a.remove(obj);
    }

    public final void c(final ihn ihnVar) {
        synchronized (this.a) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                final Object next = it.next();
                this.b.execute(new Runnable() { // from class: ill
                    @Override // java.lang.Runnable
                    public final void run() {
                        ihn.this.a(next);
                    }
                });
            }
        }
    }

    public final boolean d() {
        return this.a.isEmpty();
    }
}
