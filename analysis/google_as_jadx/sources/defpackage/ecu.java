package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: ecu  reason: default package */
/* loaded from: classes.dex */
public final class ecu extends hdv {
    private final ekz a;
    private final hei b;
    private final ecn c;

    private ecu(ekz ekzVar, hei heiVar, ecn ecnVar) {
        this.a = ekzVar;
        this.b = heiVar;
        this.c = ecnVar;
    }

    public static ecu b(ekz ekzVar, hei heiVar, ecn ecnVar) {
        final ecu ecuVar = new ecu(ekzVar, heiVar, ecnVar);
        ecuVar.f();
        ecuVar.a.c().a(new eky() { // from class: ecs
            @Override // defpackage.eky
            public final void a(Object obj) {
                ecu.this.d();
            }
        });
        hei heiVar2 = ecuVar.b;
        ((hen) heiVar2).d.x(new hea() { // from class: ect
            @Override // defpackage.hea
            public final void a(List list) {
                ecu.this.d();
            }
        });
        return ecuVar;
    }

    @Override // defpackage.hdv
    public final synchronized Object a() {
        return this.c.a(this.a.d(), this.b);
    }
}
