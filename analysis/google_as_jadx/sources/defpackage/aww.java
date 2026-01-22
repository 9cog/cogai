package defpackage;
/* compiled from: PG */
/* renamed from: aww  reason: default package */
/* loaded from: classes.dex */
final class aww extends agz {
    public aww(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
    }
}
