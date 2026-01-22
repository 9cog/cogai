.class public final Levl;
.super Laij;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x7

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    invoke-direct {p0, v0, v1}, Laij;-><init>(II)V

    .line 5
    .line 6
    .line 7
    return-void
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
    const-string p0, "CREATE TABLE IF NOT EXISTS `fa_score_p_corpus`(\n  `fa_score_p_corpus_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n  `trigger_time` INTEGER NOT NULL,\n  `result_type` INTEGER NOT NULL,\n  `query_length` INTEGER NOT NULL,\n  `probability` REAL NOT NULL\n);"

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_fa_score_p_corpus_result_type_query_length`\nON `fa_score_p_corpus` (`result_type`, `query_length`);"

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS `fa_score_p_query`(\n  `fa_score_p_query_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n  `trigger_time` INTEGER NOT NULL,\n  `result_type` INTEGER NOT NULL,\n  `query` TEXT NOT NULL,\n  `probability` REAL NOT NULL\n);"

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_fa_score_p_query_result_type_query`\nON `fa_score_p_query` (`result_type`, `query`);"

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method
