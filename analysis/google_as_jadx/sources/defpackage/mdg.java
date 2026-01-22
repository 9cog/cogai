package defpackage;
/* compiled from: PG */
/* renamed from: mdg  reason: default package */
/* loaded from: classes.dex */
public final class mdg implements mep {
    private static final mgb c = mdn.a;
    private final lai a;
    private final mgb b;

    public mdg(lai laiVar, mgb mgbVar) {
        hgz.at(laiVar);
        this.a = laiVar;
        this.b = mgbVar;
    }

    @Override // defpackage.mep
    /* renamed from: b */
    public final mdf a() {
        mdf mdfVar = new mdf();
        mdfVar.a = this.a;
        mdfVar.b = this.b;
        return mdfVar;
    }
}
