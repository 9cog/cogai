package defpackage;
/* compiled from: PG */
/* renamed from: asc  reason: default package */
/* loaded from: classes.dex */
public final class asc extends aij {
    public asc() {
        super(17, 18);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        ajmVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
