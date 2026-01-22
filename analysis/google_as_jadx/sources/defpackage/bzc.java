package defpackage;
/* compiled from: PG */
/* renamed from: bzc  reason: default package */
/* loaded from: classes.dex */
public final class bzc implements brj {
    final /* synthetic */ bzb a;

    public bzc(bzb bzbVar) {
        this.a = bzbVar;
    }

    @Override // defpackage.brj
    public final bri a() {
        bzb bzbVar = this.a;
        olm olmVar = bzbVar.h;
        if (olmVar != null) {
            olmVar.s(null);
        }
        olm olmVar2 = null;
        bzbVar.h = null;
        jcm jcmVar = (jcm) bzbVar.g.a();
        if (jcmVar != null) {
            olmVar2 = jcmVar.a(bzbVar.d, new bza(bzbVar));
        }
        bzbVar.h = olmVar2;
        final bzb bzbVar2 = this.a;
        return eqr.c(brm.PIPELINE_SETUP_AUTOFILL_SCREEN_CONTEXT_ANNOTATION_LISTENER, new bqk() { // from class: bzl
            @Override // defpackage.bqk
            public final void a(dyw dywVar) {
                man a;
                bzm bzmVar = (bzm) dywVar;
                if (bzmVar != null) {
                    byt bytVar = byt.this;
                    jcf jcfVar = bzmVar.d;
                    ogo.e(jcfVar, "event");
                    bzb bzbVar3 = (bzb) bytVar;
                    jch jchVar = (jch) bzbVar3.f.a();
                    if (jchVar != null && (a = jchVar.a(bzbVar3.c, jcfVar)) != null) {
                        lph lphVar = bzb.a;
                        ogo.d(lphVar, "logger");
                        doz.j(lphVar, a, "ScreenContextEvent", bzbVar3.e);
                    }
                }
            }
        }, bzm.a, bzm.b, bzm.c).a();
    }

    @Override // defpackage.brj
    public final brm b() {
        return brm.PIPELINE_SETUP_AUTOFILL_SCREEN_CONTEXT_ANNOTATION_LISTENER;
    }
}
