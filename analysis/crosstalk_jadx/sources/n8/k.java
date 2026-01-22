package n8;

import i8.a1;
import i8.k2;
import i8.m2;
import i8.q1;
import java.util.concurrent.CancellationException;
import o7.k;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a */
    private static final h0 f12131a = new h0("UNDEFINED");

    /* renamed from: b */
    public static final h0 f12132b = new h0("REUSABLE_CLAIMED");

    public static final <T> void b(q7.d<? super T> dVar, Object obj, y7.l<? super Throwable, o7.r> lVar) {
        boolean z9;
        if (!(dVar instanceof j)) {
            dVar.resumeWith(obj);
            return;
        }
        j jVar = (j) dVar;
        Object c10 = i8.d0.c(obj, lVar);
        if (jVar.f12126h.Q(jVar.getContext())) {
            jVar.f12128j = c10;
            jVar.f9761g = 1;
            jVar.f12126h.P(jVar.getContext(), jVar);
            return;
        }
        a1 b10 = k2.f9731a.b();
        if (b10.Z()) {
            jVar.f12128j = c10;
            jVar.f9761g = 1;
            b10.V(jVar);
            return;
        }
        b10.X(true);
        try {
            q1 q1Var = (q1) jVar.getContext().b(q1.f9756b);
            if (q1Var == null || q1Var.a()) {
                z9 = false;
            } else {
                CancellationException n10 = q1Var.n();
                jVar.a(c10, n10);
                k.a aVar = o7.k.f12370e;
                jVar.resumeWith(o7.k.a(o7.l.a(n10)));
                z9 = true;
            }
            if (!z9) {
                q7.d<T> dVar2 = jVar.f12127i;
                Object obj2 = jVar.f12129k;
                q7.g context = dVar2.getContext();
                Object c11 = l0.c(context, obj2);
                m2<?> g10 = c11 != l0.f12134a ? i8.f0.g(dVar2, context, c11) : null;
                jVar.f12127i.resumeWith(obj);
                o7.r rVar = o7.r.f12379a;
                if (g10 == null || g10.J0()) {
                    l0.a(context, c11);
                }
            }
            do {
            } while (b10.c0());
        } finally {
            try {
            } finally {
            }
        }
    }

    public static /* synthetic */ void c(q7.d dVar, Object obj, y7.l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        b(dVar, obj, lVar);
    }
}
