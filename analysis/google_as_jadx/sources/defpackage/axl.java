package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: axl  reason: default package */
/* loaded from: classes.dex */
public final class axl extends afs {
    public axl(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    protected final String a() {
        return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
    }

    @Override // defpackage.afs
    protected final /* bridge */ /* synthetic */ void c(akg akgVar, Object obj) {
        csx csxVar = (csx) obj;
        akgVar.g(1, (String) csxVar.b);
        akgVar.g(2, (String) csxVar.a);
    }
}
