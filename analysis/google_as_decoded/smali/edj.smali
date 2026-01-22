.class public final Ledj;
.super Lhdv;
.source "PG"


# instance fields
.field public final a:Ledn;

.field private final b:Ledl;


# direct methods
.method public constructor <init>(Ledn;Ledl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhdv;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ledj;->a:Ledn;

    .line 5
    .line 6
    iput-object p2, p0, Ledj;->b:Ledl;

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
.end method


# virtual methods
.method public final declared-synchronized a()Ljava/lang/Object;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ledj;->a:Ledn;

    .line 3
    .line 4
    iget-object v1, p0, Ledj;->b:Ledl;

    .line 5
    .line 6
    invoke-virtual {v0}, Lhdv;->f()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v1, v0}, Ledl;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    monitor-exit p0

    .line 15
    return-object v0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
.end method
