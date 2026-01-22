package defpackage;
/* compiled from: PG */
/* renamed from: ddh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ddh implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ ddh(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    lpe lpeVar = (lpe) ((lpe) ddi.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/TriggerIpc$1", "onDone", 137, "TriggerIpc.java");
                    cxe cxeVar = (cxe) this.a;
                    cxl cxlVar = cxeVar.c.e;
                    if (cxlVar != null) {
                        obj = cxlVar.b;
                    } else {
                        obj = "NONE";
                    }
                    lpeVar.v("TriggerIPC::onDone. Current source: %s", obj);
                    ddi ddiVar = cxeVar.c;
                    if (ddiVar.d == null) {
                        ((lpe) ((lpe) ddi.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/TriggerIpc$1", "onDone", 142, "TriggerIpc.java")).s("TriggerIPC::onDone. Service is already unbound");
                        return;
                    }
                    cxl cxlVar2 = ddiVar.e;
                    if (cxlVar2 != null && cxeVar.a != cxlVar2.e) {
                        ((lpe) ((lpe) ddi.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/TriggerIpc$1", "onDone", 147, "TriggerIpc.java")).s("TriggerIPC::onDone. The new session is activated - skipping the call.");
                        return;
                    } else {
                        ddiVar.a();
                        return;
                    }
                }
                cxo cxoVar = ((ddi) this.a).d;
                if (cxoVar != null) {
                    ((lpe) ((lpe) cyc.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "postStopSession", 81, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::postStopSession()");
                    cyc cycVar = (cyc) cxoVar;
                    cycVar.f.a(cycVar.a(new cia() { // from class: cxy
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.cia
                        public final void a(Object obj2) {
                            if (r1 != 0) {
                                obj2.e();
                            } else {
                                obj2.h();
                            }
                        }
                    }), "SessionServiceBinding::postStopSession()", null, cycVar.g);
                    return;
                }
                return;
            }
            ((ddi) this.a).a();
            return;
        }
        cxo cxoVar2 = ((ddi) this.a).d;
        if (cxoVar2 != null) {
            ((lpe) ((lpe) cyc.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "postPauseSession", 92, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::postPauseSession()");
            cyc cycVar2 = (cyc) cxoVar2;
            cycVar2.f.a(cycVar2.a(new cia() { // from class: cxy
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.cia
                public final void a(Object obj2) {
                    if (r1 != 0) {
                        obj2.e();
                    } else {
                        obj2.h();
                    }
                }
            }), "SessionServiceBinding::postPauseSession()", null, cycVar2.g);
        }
    }
}
