package defpackage;
/* compiled from: PG */
/* renamed from: avv  reason: default package */
/* loaded from: classes.dex */
final class avv extends afs {
    public avv(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    protected final String a() {
        return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
    }

    @Override // defpackage.afs
    protected final /* bridge */ /* synthetic */ void c(akg akgVar, Object obj) {
        avt avtVar = (avt) obj;
        akgVar.g(1, avtVar.a);
        akgVar.e(2, avtVar.b.longValue());
    }
}
