package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
/* compiled from: PG */
/* renamed from: ddi  reason: default package */
/* loaded from: classes.dex */
public final class ddi {
    public static final lph a = flc.a;
    public final ExecutorService b;
    public final Executor c;
    public cxo d;
    public cxl e;
    public final bdy f;

    public ddi(bdy bdyVar, ExecutorService executorService) {
        this.f = bdyVar;
        this.b = executorService;
        this.c = new mbb(executorService);
    }

    public final void a() {
        boolean z;
        lpe lpeVar = (lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/TriggerIpc", "releaseServiceBinding", 114, "TriggerIpc.java");
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        lpeVar.v("TriggerIPC::releaseServiceBinding. Active binding: %s", Boolean.valueOf(z));
        cxo cxoVar = this.d;
        if (cxoVar != null) {
            cyc cycVar = (cyc) cxoVar;
            if (cycVar.h) {
                ((lpe) ((lpe) cyc.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "release", 116, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::release(): Unbinding service");
                cycVar.c();
            } else {
                ((lpe) ((lpe) cyc.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "release", 119, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::release(): Service was not bound");
            }
            cycVar.b();
            this.d = null;
            this.e = null;
        }
    }

    public final void b() {
        this.c.execute(new ddh(this, 1));
    }
}
