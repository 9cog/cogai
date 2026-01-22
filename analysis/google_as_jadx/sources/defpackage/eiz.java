package defpackage;
/* compiled from: PG */
/* renamed from: eiz  reason: default package */
/* loaded from: classes.dex */
public final class eiz implements mep {
    private final hhj a;
    private final mdg b;
    private final hdy c;

    public eiz(hhj hhjVar, mdg mdgVar, hdy hdyVar) {
        this.a = hhjVar;
        this.b = mdgVar;
        this.c = hdyVar;
    }

    @Override // defpackage.mep
    public final meq a() {
        if (((eox) this.c.f()).f) {
            return this.a.a();
        }
        return this.b.a();
    }
}
