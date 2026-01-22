.class final Leqz;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lbqu;

.field public b:Lbqw;

.field public c:J

.field public d:J

.field public e:J


# direct methods
.method public constructor <init>(Lbqu;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lbqw;->g:Lbqw;

    .line 5
    .line 6
    iput-object v0, p0, Leqz;->b:Lbqw;

    .line 7
    .line 8
    const-wide v0, 0x7fffffffffffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v0, p0, Leqz;->c:J

    .line 14
    .line 15
    const-wide/16 v0, -0x1

    .line 16
    .line 17
    iput-wide v0, p0, Leqz;->d:J

    .line 18
    .line 19
    iput-wide v0, p0, Leqz;->e:J

    .line 20
    .line 21
    iput-object p1, p0, Leqz;->a:Lbqu;

    .line 22
    .line 23
    return-void
    .line 24
    .line 25
.end method

.method private static c(Lbqw;)Z
    .locals 1

    .line 1
    sget-object v0, Lbqw;->e:Lbqw;

    .line 2
    .line 3
    if-eq p0, v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lbqw;->d:Lbqw;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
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


# virtual methods
.method public final declared-synchronized a(Lbqw;J)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Leqz;->b:Lbqw;

    .line 3
    .line 4
    sget-object v1, Lbqw;->d:Lbqw;

    .line 5
    .line 6
    invoke-static {v0}, Leqz;->c(Lbqw;)Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iput-object p1, p0, Leqz;->b:Lbqw;

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    if-ne p1, v1, :cond_1

    .line 15
    .line 16
    :cond_0
    iput-wide p2, p0, Leqz;->d:J

    .line 17
    .line 18
    :cond_1
    if-nez v2, :cond_2

    .line 19
    .line 20
    invoke-static {p1}, Leqz;->c(Lbqw;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_4

    .line 25
    .line 26
    :cond_2
    iget-wide v0, p0, Leqz;->c:J

    .line 27
    .line 28
    cmp-long p1, p2, v0

    .line 29
    .line 30
    if-gez p1, :cond_3

    .line 31
    .line 32
    iput-wide p2, p0, Leqz;->c:J

    .line 33
    .line 34
    :cond_3
    iget-wide v0, p0, Leqz;->e:J

    .line 35
    .line 36
    cmp-long p1, p2, v0

    .line 37
    .line 38
    if-lez p1, :cond_4

    .line 39
    .line 40
    iput-wide p2, p0, Leqz;->e:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :cond_4
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw p1
    .line 49
    .line 50
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Leqz;->b:Lbqw;

    .line 2
    .line 3
    invoke-static {p0}, Leqz;->c(Lbqw;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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
