package defpackage;
/* compiled from: PG */
/* renamed from: obd  reason: default package */
/* loaded from: classes.dex */
public final class obd implements njw {
    public final obb a;

    public obd(obb obbVar) {
        this.a = obbVar;
    }

    @Override // defpackage.njw
    public final nxl a(njv njvVar, niy niyVar) {
        hgz.ab(((nwl) njvVar).b.a.a(), "asyncUnaryRequestCall is only for clientSendsOneMessage methods");
        oba obaVar = new oba(njvVar);
        int i = obq.a;
        ((nwl) njvVar).a.g(2);
        return new obc(this, obaVar, njvVar);
    }
}
