package defpackage;
/* compiled from: PG */
/* renamed from: avr  reason: default package */
/* loaded from: classes.dex */
final class avr extends afs {
    public avr(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    protected final String a() {
        return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
    }

    @Override // defpackage.afs
    protected final /* bridge */ /* synthetic */ void c(akg akgVar, Object obj) {
        csx csxVar = (csx) obj;
        akgVar.g(1, (String) csxVar.b);
        akgVar.g(2, (String) csxVar.a);
    }
}
