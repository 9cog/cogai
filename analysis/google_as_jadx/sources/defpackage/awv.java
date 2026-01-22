package defpackage;
/* compiled from: PG */
/* renamed from: awv  reason: default package */
/* loaded from: classes.dex */
final class awv extends agz {
    public awv(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
    }
}
