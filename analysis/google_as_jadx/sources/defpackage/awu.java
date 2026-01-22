package defpackage;
/* compiled from: PG */
/* renamed from: awu  reason: default package */
/* loaded from: classes.dex */
final class awu extends agz {
    public awu(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
    }
}
