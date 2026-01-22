.class final Lblu;
.super Laij;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x5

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
    .locals 3

    .line 1
    invoke-interface {p1}, Lajm;->d()V

    .line 2
    .line 3
    .line 4
    const-string p0, "ALTER TABLE actions  ADD COLUMN vertical TEXT"

    .line 5
    .line 6
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string p0, "ALTER TABLE actions  ADD COLUMN is_random INTEGER NOT NULL DEFAULT 1"

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p0, "ALTER TABLE actions   ADD COLUMN selections TEXT"

    .line 15
    .line 16
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Lajm;->h()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Lajm;->f()V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lblv;->a:Llph;

    .line 26
    .line 27
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llpe;

    .line 32
    .line 33
    const-string p1, "migrate"

    .line 34
    .line 35
    const/16 v0, 0x1e

    .line 36
    .line 37
    const-string v1, "com/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabaseMigrator$1"

    .line 38
    .line 39
    const-string v2, "ActionDatabaseMigrator.java"

    .line 40
    .line 41
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Llpe;

    .line 46
    .line 47
    const-string p1, "Database successfully migrated from schema v4 to v5"

    .line 48
    .line 49
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void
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
