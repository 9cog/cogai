package defpackage;
/* compiled from: PG */
/* renamed from: bur  reason: default package */
/* loaded from: classes.dex */
public final class bur implements brj {
    final /* synthetic */ bum a;
    private final /* synthetic */ int b;

    public bur(bum bumVar, int i) {
        this.b = i;
        this.a = bumVar;
    }

    @Override // defpackage.brj
    public final bri a() {
        olm olmVar = null;
        if (this.b != 0) {
            bum bumVar = this.a;
            olm olmVar2 = bumVar.f;
            if (olmVar2 != null) {
                olmVar2.s(null);
            }
            bumVar.f = null;
            jbv jbvVar = (jbv) bumVar.e.a();
            if (jbvVar != null) {
                olmVar = jbvVar.a(bumVar.c, new bul(bumVar, 1));
            }
            bumVar.f = olmVar;
            final bum bumVar2 = this.a;
            return eqr.d(brm.PIPELINE_SETUP_AUTOFILL_APP_SWITCH_ANNOTATION_LISTENER, eqk.a, new bqk() { // from class: eqj
                @Override // defpackage.bqk
                public final void a(dyw dywVar) {
                    eqk eqkVar = (eqk) dywVar;
                    if (eqkVar != null) {
                        bod.this.a(eqkVar.b);
                    }
                }
            }).a();
        }
        bum bumVar3 = this.a;
        olm olmVar3 = bumVar3.g;
        if (olmVar3 != null) {
            olmVar3.s(null);
        }
        bumVar3.g = null;
        jcd jcdVar = (jcd) bumVar3.d.a();
        if (jcdVar != null) {
            olmVar = jcdVar.a(bumVar3.c, new bul(bumVar3, 0));
        }
        bumVar3.g = olmVar;
        final bum bumVar4 = this.a;
        return eqr.d(brm.PIPELINE_SETUP_AUTOFILL_OBSERVED_ENTITIES_ANNOTATION_LISTENER, ebh.a, new bqk() { // from class: ebg
            @Override // defpackage.bqk
            public final void a(dyw dywVar) {
                ebh ebhVar = (ebh) dywVar;
                if (ebhVar != null && !ebhVar.b.isEmpty()) {
                    bod.this.b(ebhVar.b);
                }
            }
        }).a();
    }

    @Override // defpackage.brj
    public final brm b() {
        if (this.b != 0) {
            return brm.PIPELINE_SETUP_AUTOFILL_APP_SWITCH_ANNOTATION_LISTENER;
        }
        return brm.PIPELINE_SETUP_AUTOFILL_OBSERVED_ENTITIES_ANNOTATION_LISTENER;
    }
}
