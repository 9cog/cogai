.class public final Laqe;
.super Laqj;
.source "PG"


# direct methods
.method public constructor <init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    const-string v0, "repeatIntervalTimeUnit"

    invoke-static {p4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Laqj;-><init>(Ljava/lang/Class;)V

    iget-object p0, p0, Laqj;->b:Lawp;

    .line 2
    invoke-virtual {p4, p2, p3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lawp;->b(J)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Lj$/time/Duration;)V
    .locals 1

    const-string v0, "repeatInterval"

    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1}, Laqj;-><init>(Ljava/lang/Class;)V

    iget-object p0, p0, Laqj;->b:Lawp;

    .line 4
    invoke-static {p2}, Lwo;->v(Lj$/time/Duration;)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lawp;->b(J)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Lnzn;
    .locals 3

    .line 1
    iget-object v0, p0, Laqj;->b:Lawp;

    .line 2
    .line 3
    iget-boolean v1, v0, Lawp;->q:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Lnzn;

    .line 8
    .line 9
    iget-object v2, p0, Laqj;->a:Ljava/util/UUID;

    .line 10
    .line 11
    iget-object p0, p0, Laqj;->c:Ljava/util/Set;

    .line 12
    .line 13
    invoke-direct {v1, v2, v0, p0}, Lnzn;-><init>(Ljava/util/UUID;Lawp;Ljava/util/Set;)V

    .line 14
    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v0, "PeriodicWorkRequests cannot be expedited"

    .line 20
    .line 21
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
    .line 25
    .line 26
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
.end method
