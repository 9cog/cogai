package defpackage;
/* compiled from: PG */
/* renamed from: axe  reason: default package */
/* loaded from: classes.dex */
final class axe extends agz {
    public axe(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
    }
}
