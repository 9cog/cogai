package defpackage;
/* compiled from: PG */
/* renamed from: awx  reason: default package */
/* loaded from: classes.dex */
final class awx extends agz {
    public awx(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }
}
