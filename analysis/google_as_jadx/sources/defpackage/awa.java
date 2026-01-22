package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: awa  reason: default package */
/* loaded from: classes.dex */
public final class awa extends afs {
    public awa(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    protected final String a() {
        return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
    }

    @Override // defpackage.afs
    protected final /* bridge */ /* synthetic */ void c(akg akgVar, Object obj) {
        avy avyVar = (avy) obj;
        akgVar.g(1, avyVar.a);
        akgVar.e(2, avyVar.b);
        akgVar.e(3, avyVar.c);
    }
}
