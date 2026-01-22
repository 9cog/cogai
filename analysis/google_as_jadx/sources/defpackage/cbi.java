package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cbi  reason: default package */
/* loaded from: classes.dex */
public final class cbi implements cap {
    public static final lph a = flb.a;
    public final cbb b;
    public final caz c;
    public final lhz d;
    private final maq e;

    public cbi(maq maqVar, cbb cbbVar, caz cazVar, Set set) {
        this.e = maqVar;
        this.b = cbbVar;
        this.c = cazVar;
        this.d = lhz.G(set);
    }

    @Override // defpackage.cap
    public final man a(eay eayVar) {
        return this.e.b(new Callable() { // from class: cbg
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ((lpe) cbi.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl", "clearDataInternal", 127, "LearningControllerImpl.java")).s("LearningControllerImpl#clearDataInternal");
                lnq it = cbi.this.d.iterator();
                while (it.hasNext()) {
                    ((caj) it.next()).b();
                }
                return true;
            }
        });
    }

    @Override // defpackage.cap
    public final void b(boq boqVar) {
        this.e.execute(new cbe(this, boqVar, 0));
    }

    @Override // defpackage.cap
    public final void c(final String str, final boq boqVar, final String str2, final String str3, final String str4, final cah cahVar, final long j, final long j2, final cai caiVar, final can canVar) {
        this.e.execute(new Runnable() { // from class: cbh
            @Override // java.lang.Runnable
            public final void run() {
                long j3 = j;
                Long valueOf = Long.valueOf(j3);
                boq boqVar2 = boqVar;
                String str5 = str2;
                ((lpe) cbi.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl", "onAutofillRequestedInternal", 148, "LearningControllerImpl.java")).K("Request processing duration: %d ms, slot: %s, autofillId: %s", valueOf, boqVar2, str5);
                String str6 = str3;
                long j4 = j2;
                cbi.this.b.c(str, boqVar2, str5, str6, str4, cahVar, j3, j4, caiVar, canVar);
            }
        });
    }

    @Override // defpackage.cap
    public final void d(List list) {
        this.e.execute(new cbe(this, list, 1));
    }

    @Override // defpackage.cap
    public final void e(bys bysVar) {
        this.e.execute(new cbe(this, bysVar, 2));
    }

    @Override // defpackage.cap
    public final void f(boq boqVar, String str, boa boaVar) {
        this.e.execute(new cbf(this, boqVar, str, boaVar, 0));
    }

    @Override // defpackage.cap
    public final void g(boq boqVar, String str, boa boaVar) {
        this.e.execute(new cbf(this, boqVar, str, boaVar, 1));
    }
}
