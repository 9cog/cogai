package defpackage;
/* compiled from: PG */
/* renamed from: arc  reason: default package */
/* loaded from: classes.dex */
public final class arc extends aij {
    public static final arc c = new arc();

    private arc() {
        super(7, 8);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
