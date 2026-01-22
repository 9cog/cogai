package defpackage;
/* compiled from: PG */
/* renamed from: awg  reason: default package */
/* loaded from: classes.dex */
final class awg extends afs {
    public awg(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    protected final String a() {
        return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
    }

    @Override // defpackage.afs
    protected final /* bridge */ /* synthetic */ void c(akg akgVar, Object obj) {
        csx csxVar = (csx) obj;
        akgVar.g(1, (String) csxVar.a);
        akgVar.g(2, (String) csxVar.b);
    }
}
