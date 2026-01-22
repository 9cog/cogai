package defpackage;
/* compiled from: PG */
/* renamed from: axi  reason: default package */
/* loaded from: classes.dex */
final class axi extends agz {
    public axi(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
    }
}
