package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: bxq  reason: default package */
/* loaded from: classes.dex */
public final class bxq implements jad {
    public static final lph a = flb.a;
    private final Set b;
    private final dpt c;
    private ofi d;

    public bxq(iys iysVar, jay jayVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(jayVar, "conversationFragmentPolicy");
        this.b = obr.y(dpt.class);
        iyx iyxVar = new iyx(dpt.class, this, jayVar);
        lph lphVar = a;
        ogo.d(lphVar, "logger");
        this.c = (dpt) iysVar.b(iyxVar, doz.i(lphVar, "AutofillConversationListener"));
    }

    public final synchronized void a(okh okhVar, bxv bxvVar) {
        ofi ofiVar;
        ogo.e(okhVar, "scope");
        bxvVar.a();
        ofi ofiVar2 = this.d;
        if (ofiVar2 != null) {
            ofiVar2.a();
        }
        dpt dptVar = this.c;
        if (dptVar != null) {
            ofiVar = dptVar.a(new bxp(okhVar, this, bxvVar));
        } else {
            ofiVar = null;
        }
        this.d = ofiVar;
    }

    @Override // defpackage.jad
    public final /* synthetic */ Set c() {
        return hjl.x(this);
    }

    @Override // defpackage.jad
    public final Set d() {
        return this.b;
    }
}
