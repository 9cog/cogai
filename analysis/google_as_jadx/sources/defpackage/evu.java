package defpackage;
/* compiled from: PG */
/* renamed from: evu  reason: default package */
/* loaded from: classes.dex */
public final class evu extends aij {
    public evu() {
        super(2, 3);
    }

    @Override // defpackage.aij
    public final void b(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `_new_pnb_aggregation_event` (`pnb_aggregation_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `query` TEXT NOT NULL, `search_counts` INTEGER NOT NULL, `week_number` INTEGER NOT NULL, `day_of_week` INTEGER NOT NULL, `docId` TEXT NOT NULL, `docType` TEXT NOT NULL, `clicks` INTEGER NOT NULL, `position_adjusted_impressions` REAL NOT NULL)");
        wp.x(bdxVar, "INSERT INTO `_new_pnb_aggregation_event` (`pnb_aggregation_event_id`,`trigger_time`,`query`,`search_counts`,`week_number`,`day_of_week`,`docId`,`docType`,`clicks`,`position_adjusted_impressions`) SELECT `pnb_aggregation_event_id`,`trigger_time`,`query`,`search_counts`,`week_number`,`day_of_week`,`docId`,`docType`,`clicks`,`position_adjusted_impressions` FROM `pnb_aggregation_event`");
        wp.x(bdxVar, "DROP TABLE `pnb_aggregation_event`");
        wp.x(bdxVar, "ALTER TABLE `_new_pnb_aggregation_event` RENAME TO `pnb_aggregation_event`");
        wp.x(bdxVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pnb_aggregation_event_query_week_number_day_of_week_docId_docType` ON `pnb_aggregation_event` (`query`, `week_number`, `day_of_week`, `docId`, `docType`)");
    }
}
