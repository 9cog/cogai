package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: awk  reason: default package */
/* loaded from: classes.dex */
public final class awk extends agz {
    public awk(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "DELETE from WorkProgress where work_spec_id=?";
    }
}
