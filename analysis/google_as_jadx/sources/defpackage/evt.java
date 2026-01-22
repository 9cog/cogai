package defpackage;
/* compiled from: PG */
/* renamed from: evt  reason: default package */
/* loaded from: classes.dex */
public final class evt extends aij {
    public evt() {
        super(1, 2);
    }

    @Override // defpackage.aij
    public final void b(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `pnb_aggregation_event` (`pnb_aggregation_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `query` TEXT NOT NULL, `search_counts` INTEGER NOT NULL, `week_number` INTEGER NOT NULL, `day_of_week` INTEGER NOT NULL, `docId` TEXT NOT NULL, `docType` TEXT NOT NULL, `clicks` INTEGER NOT NULL, `position_adjusted_impressions` REAL NOT NULL)");
    }
}
