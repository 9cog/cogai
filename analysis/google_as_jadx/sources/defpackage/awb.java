package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: awb  reason: default package */
/* loaded from: classes.dex */
public final class awb extends agz {
    public awb(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
    }
}
