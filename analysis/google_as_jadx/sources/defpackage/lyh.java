package defpackage;
/* compiled from: PG */
/* renamed from: lyh  reason: default package */
/* loaded from: classes.dex */
final class lyh extends lya {
    @Override // defpackage.lya
    public final lye a(lyo lyoVar, lye lyeVar) {
        lye lyeVar2;
        synchronized (lyoVar) {
            lyeVar2 = lyoVar.listeners;
            if (lyeVar2 != lyeVar) {
                lyoVar.listeners = lyeVar;
            }
        }
        return lyeVar2;
    }

    @Override // defpackage.lya
    public final lyn b(lyo lyoVar, lyn lynVar) {
        lyn lynVar2;
        synchronized (lyoVar) {
            lynVar2 = lyoVar.waiters;
            if (lynVar2 != lynVar) {
                lyoVar.waiters = lynVar;
            }
        }
        return lynVar2;
    }

    @Override // defpackage.lya
    public final void c(lyn lynVar, lyn lynVar2) {
        lynVar.next = lynVar2;
    }

    @Override // defpackage.lya
    public final void d(lyn lynVar, Thread thread) {
        lynVar.thread = thread;
    }

    @Override // defpackage.lya
    public final boolean e(lyo lyoVar, lye lyeVar, lye lyeVar2) {
        synchronized (lyoVar) {
            if (lyoVar.listeners == lyeVar) {
                lyoVar.listeners = lyeVar2;
                return true;
            }
            return false;
        }
    }

    @Override // defpackage.lya
    public final boolean f(lyo lyoVar, Object obj, Object obj2) {
        synchronized (lyoVar) {
            if (lyoVar.value == obj) {
                lyoVar.value = obj2;
                return true;
            }
            return false;
        }
    }

    @Override // defpackage.lya
    public final boolean g(lyo lyoVar, lyn lynVar, lyn lynVar2) {
        synchronized (lyoVar) {
            if (lyoVar.waiters == lynVar) {
                lyoVar.waiters = lynVar2;
                return true;
            }
            return false;
        }
    }
}
