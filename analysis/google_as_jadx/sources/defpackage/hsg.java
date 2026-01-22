package defpackage;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadFactory;
/* compiled from: PG */
/* renamed from: hsg  reason: default package */
/* loaded from: classes.dex */
public final class hsg implements ThreadFactory {
    public final Object a = new Object();
    public final Set b = Collections.newSetFromMap(new WeakHashMap());
    public final Set c = new pv();
    private final int d;

    public hsg(int i) {
        this.d = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        final hse hseVar;
        synchronized (this.a) {
            hseVar = new hse(this.d, runnable);
            this.b.add(hseVar);
            hseVar.a = new Runnable(this) { // from class: hsf
                public final /* synthetic */ hsg a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (r3 != 0) {
                        hse hseVar2 = hseVar;
                        hsg hsgVar = this.a;
                        synchronized (hsgVar.a) {
                            hsgVar.b.remove(hseVar2);
                            hsgVar.c.add(hseVar2);
                        }
                        return;
                    }
                    hse hseVar3 = hseVar;
                    hsg hsgVar2 = this.a;
                    synchronized (hsgVar2.a) {
                        hsgVar2.c.remove(hseVar3);
                    }
                }
            };
            hseVar.b = new Runnable(this) { // from class: hsf
                public final /* synthetic */ hsg a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (r3 != 0) {
                        hse hseVar2 = hseVar;
                        hsg hsgVar = this.a;
                        synchronized (hsgVar.a) {
                            hsgVar.b.remove(hseVar2);
                            hsgVar.c.add(hseVar2);
                        }
                        return;
                    }
                    hse hseVar3 = hseVar;
                    hsg hsgVar2 = this.a;
                    synchronized (hsgVar2.a) {
                        hsgVar2.c.remove(hseVar3);
                    }
                }
            };
        }
        return hseVar;
    }
}
