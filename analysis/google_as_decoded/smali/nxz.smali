.class final Lnxz;
.super Lnyb;
.source "PG"


# instance fields
.field final synthetic a:Lnyc;


# direct methods
.method public constructor <init>(Lnyc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnxz;->a:Lnyc;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lnyb;-><init>(Lnyc;)V

    .line 4
    .line 5
    .line 6
    sget p0, Lobq;->a:I

    .line 7
    .line 8
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    new-instance v0, Loyj;

    .line 2
    .line 3
    invoke-direct {v0}, Loyj;-><init>()V

    .line 4
    .line 5
    .line 6
    sget v1, Lobq;->a:I

    .line 7
    .line 8
    iget-object v1, p0, Lnxz;->a:Lnyc;

    .line 9
    .line 10
    iget-object v1, v1, Lnyc;->a:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    iget-object v2, p0, Lnxz;->a:Lnyc;

    .line 14
    .line 15
    iget-object v2, v2, Lnyc;->b:Loyj;

    .line 16
    .line 17
    iget-wide v3, v2, Loyj;->b:J

    .line 18
    .line 19
    invoke-virtual {v0, v2, v3, v4}, Loyj;->bV(Loyj;J)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Lnxz;->a:Lnyc;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    iput-boolean v3, v2, Lnyc;->e:Z

    .line 26
    .line 27
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-object v1, p0, Lnxz;->a:Lnyc;

    .line 29
    .line 30
    iget-object v1, v1, Lnyc;->f:Lozg;

    .line 31
    .line 32
    iget-wide v2, v0, Loyj;->b:J

    .line 33
    .line 34
    invoke-interface {v1, v0, v2, v3}, Lozg;->bV(Loyj;J)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lnxz;->a:Lnyc;

    .line 38
    .line 39
    iget-object p0, p0, Lnyc;->f:Lozg;

    .line 40
    .line 41
    invoke-interface {p0}, Lozg;->flush()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw p0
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
