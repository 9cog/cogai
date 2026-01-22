.class public final Levj;
.super Laij;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x6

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
.method public final a(Lajm;)V
    .locals 0

    .line 1
    const-string p0, "CREATE TABLE IF NOT EXISTS `zero_state_blocked_target`(\n  `zero_state_blocked_target_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n  `trigger_time` INTEGER NOT NULL, \n  `docId` TEXT NOT NULL\n);"

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_zero_state_blocked_target_docId` \nON `zero_state_blocked_target` (`docId`);"

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
