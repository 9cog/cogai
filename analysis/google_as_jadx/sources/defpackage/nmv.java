package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: nmv  reason: default package */
/* loaded from: classes.dex */
public final class nmv extends nxl {
    public final AtomicReference a;
    private final ConcurrentLinkedQueue b;

    public nmv() {
        super(null, null);
        this.b = new ConcurrentLinkedQueue();
        this.a = new AtomicReference(null);
    }

    public final void a() {
        nxl nxlVar = (nxl) this.a.get();
        if (nxlVar == null) {
            return;
        }
        synchronized (this) {
            while (true) {
                nmu nmuVar = (nmu) this.b.poll();
                if (nmuVar != null) {
                    nmuVar.a(nxlVar);
                }
            }
        }
    }

    @Override // defpackage.nxl
    public final void b() {
        this.b.offer(new nms(3));
        a();
    }

    @Override // defpackage.nxl
    public final void c() {
        this.b.offer(new nms(0));
        a();
    }

    @Override // defpackage.nxl
    public final void d() {
        this.b.offer(new nms(1));
        a();
    }

    @Override // defpackage.nxl
    public final void e(final Object obj) {
        this.b.offer(new nmu() { // from class: nmt
            @Override // defpackage.nmu
            public final void a(nxl nxlVar) {
                nxlVar.e(obj);
            }
        });
        a();
    }

    @Override // defpackage.nxl
    public final void f() {
        this.b.offer(new nms(2));
        a();
    }
}
