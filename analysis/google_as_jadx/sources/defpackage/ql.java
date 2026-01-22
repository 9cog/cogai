package defpackage;
/* compiled from: PG */
/* renamed from: ql  reason: default package */
/* loaded from: classes.dex */
final class ql extends qe {
    @Override // defpackage.qe
    public final void a(qm qmVar, qm qmVar2) {
        qmVar.next = qmVar2;
    }

    @Override // defpackage.qe
    public final void b(qm qmVar, Thread thread) {
        qmVar.thread = thread;
    }

    @Override // defpackage.qe
    public final boolean c(qn qnVar, qi qiVar, qi qiVar2) {
        synchronized (qnVar) {
            if (qnVar.listeners == qiVar) {
                qnVar.listeners = qiVar2;
                return true;
            }
            return false;
        }
    }

    @Override // defpackage.qe
    public final boolean d(qn qnVar, Object obj, Object obj2) {
        synchronized (qnVar) {
            if (qnVar.value == obj) {
                qnVar.value = obj2;
                return true;
            }
            return false;
        }
    }

    @Override // defpackage.qe
    public final boolean e(qn qnVar, qm qmVar, qm qmVar2) {
        synchronized (qnVar) {
            if (qnVar.waiters == qmVar) {
                qnVar.waiters = qmVar2;
                return true;
            }
            return false;
        }
    }
}
