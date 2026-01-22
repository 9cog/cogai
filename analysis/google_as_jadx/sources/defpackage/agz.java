package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: agz  reason: default package */
/* loaded from: classes.dex */
public abstract class agz {
    private final agp a;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final obx c = new ocf(new agy(this));

    public agz(agp agpVar) {
        this.a = agpVar;
    }

    private final akg b() {
        return (akg) this.c.a();
    }

    protected abstract String a();

    public final akg d() {
        this.a.n();
        if (this.b.compareAndSet(false, true)) {
            return b();
        }
        return e();
    }

    public final akg e() {
        agp agpVar = this.a;
        agpVar.n();
        agpVar.o();
        return agpVar.e().b().k(a());
    }

    public final void f(akg akgVar) {
        ogo.e(akgVar, "statement");
        if (akgVar == b()) {
            this.b.set(false);
        }
    }
}
