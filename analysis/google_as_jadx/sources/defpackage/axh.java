package defpackage;
/* compiled from: PG */
/* renamed from: axh  reason: default package */
/* loaded from: classes.dex */
final class axh extends agz {
    public axh(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
    }
}
