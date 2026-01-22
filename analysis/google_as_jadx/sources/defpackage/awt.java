package defpackage;
/* compiled from: PG */
/* renamed from: awt  reason: default package */
/* loaded from: classes.dex */
final class awt extends agz {
    public awt(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
    }
}
