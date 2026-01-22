package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fid  reason: default package */
/* loaded from: classes.dex */
public final class fid extends ofb implements ofx {
    final /* synthetic */ fil a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fid(fil filVar, oei oeiVar) {
        super(2, oeiVar);
        this.a = filVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fid) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        fli.a.l().L("Deletion job: DB1:%b, DB2:%b, Model1:%b, Model2:%b", Boolean.valueOf(this.a.a.deleteDatabase("reflection_gel_events.db")), Boolean.valueOf(this.a.a.deleteDatabase("reflection_app_launch_example_store.db")), Boolean.valueOf(this.a.a.deleteFile("reflection_gel.engine")), Boolean.valueOf(this.a.a.deleteFile("backup_reflection_gel.engine")));
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fid(this.a, oeiVar);
    }
}
