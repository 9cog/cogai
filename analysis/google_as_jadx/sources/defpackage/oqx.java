package defpackage;

import kotlinx.coroutines.internal.DispatchedContinuation;
/* compiled from: PG */
/* renamed from: oqx  reason: default package */
/* loaded from: classes.dex */
public final class oqx {
    public static final orr a = new orr("UNDEFINED");
    public static final orr b = new orr("REUSABLE_CLAIMED");

    public static final void a(oei oeiVar, Object obj) {
        omk omkVar;
        if (oeiVar instanceof DispatchedContinuation) {
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) oeiVar;
            Object aa = ogy.aa(obj);
            if (dispatchedContinuation.a.b(dispatchedContinuation.e())) {
                dispatchedContinuation.c = aa;
                dispatchedContinuation.e = 1;
                dispatchedContinuation.a.a(dispatchedContinuation.e(), dispatchedContinuation);
                return;
            }
            boolean z = okk.a;
            ThreadLocal threadLocal = omh.a;
            oky a2 = omh.a();
            if (a2.o()) {
                dispatchedContinuation.c = aa;
                dispatchedContinuation.e = 1;
                a2.m(dispatchedContinuation);
                return;
            }
            a2.n(true);
            try {
                olm olmVar = (olm) dispatchedContinuation.e().get(olm.c);
                if (olmVar != null && !olmVar.t()) {
                    dispatchedContinuation.bN(obr.j(olmVar.p()));
                } else {
                    oei oeiVar2 = dispatchedContinuation.b;
                    Object obj2 = dispatchedContinuation.d;
                    oeo e = oeiVar2.e();
                    Object b2 = oru.b(e, obj2);
                    if (b2 != oru.a) {
                        omkVar = okb.c(oeiVar2, e, b2);
                    } else {
                        omkVar = null;
                    }
                    dispatchedContinuation.b.bN(obj);
                    if (omkVar == null || omkVar.S()) {
                        oru.c(e, b2);
                    }
                }
                do {
                } while (a2.q());
                return;
            } catch (Throwable th) {
                try {
                    dispatchedContinuation.F(th);
                    return;
                } finally {
                    a2.l(true);
                }
            }
        }
        oeiVar.bN(obj);
    }
}
