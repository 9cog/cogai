.class public final Levu;
.super Laij;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x3

    .line 3
    invoke-direct {p0, v0, v1}, Laij;-><init>(II)V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final b(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "CREATE TABLE IF NOT EXISTS `_new_pnb_aggregation_event` (`pnb_aggregation_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `query` TEXT NOT NULL, `search_counts` INTEGER NOT NULL, `week_number` INTEGER NOT NULL, `day_of_week` INTEGER NOT NULL, `docId` TEXT NOT NULL, `docType` TEXT NOT NULL, `clicks` INTEGER NOT NULL, `position_adjusted_impressions` REAL NOT NULL)"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "INSERT INTO `_new_pnb_aggregation_event` (`pnb_aggregation_event_id`,`trigger_time`,`query`,`search_counts`,`week_number`,`day_of_week`,`docId`,`docType`,`clicks`,`position_adjusted_impressions`) SELECT `pnb_aggregation_event_id`,`trigger_time`,`query`,`search_counts`,`week_number`,`day_of_week`,`docId`,`docType`,`clicks`,`position_adjusted_impressions` FROM `pnb_aggregation_event`"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "DROP TABLE `pnb_aggregation_event`"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "ALTER TABLE `_new_pnb_aggregation_event` RENAME TO `pnb_aggregation_event`"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pnb_aggregation_event_query_week_number_day_of_week_docId_docType` ON `pnb_aggregation_event` (`query`, `week_number`, `day_of_week`, `docId`, `docType`)"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
