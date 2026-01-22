package defpackage;
/* compiled from: PG */
/* renamed from: aws  reason: default package */
/* loaded from: classes.dex */
final class aws extends agz {
    public aws(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
    }
}
