package defpackage;
/* compiled from: PG */
/* renamed from: axf  reason: default package */
/* loaded from: classes.dex */
final class axf extends agz {
    public axf(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
    }
}
