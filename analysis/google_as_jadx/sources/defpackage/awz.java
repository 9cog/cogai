package defpackage;
/* compiled from: PG */
/* renamed from: awz  reason: default package */
/* loaded from: classes.dex */
final class awz extends agz {
    public awz(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET stop_reason=? WHERE id=?";
    }
}
