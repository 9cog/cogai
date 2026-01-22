.class final Leci;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ledg;


# instance fields
.field final synthetic a:Lecz;

.field final synthetic b:Lecj;

.field private c:I

.field private d:I

.field private e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lecj;Lecz;)V
    .locals 0

    .line 1
    iput-object p2, p0, Leci;->a:Lecz;

    .line 2
    .line 3
    iput-object p1, p0, Leci;->b:Lecj;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Leci;->c:I

    .line 10
    .line 11
    const/4 p1, -0x1

    .line 12
    iput p1, p0, Leci;->d:I

    .line 13
    .line 14
    return-void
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
.method public final declared-synchronized a()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Leci;->b:Lecj;

    .line 3
    .line 4
    invoke-virtual {v0}, Lecj;->f()I

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    throw v0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final declared-synchronized b()Ljava/lang/Object;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Leci;->a:Lecz;

    .line 3
    .line 4
    invoke-interface {v0}, Lecz;->a()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-object v1, p0, Leci;->e:Ljava/lang/Object;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget v1, p0, Leci;->c:I

    .line 13
    .line 14
    iget-object v2, p0, Leci;->b:Lecj;

    .line 15
    .line 16
    iget v2, v2, Lecj;->a:I

    .line 17
    .line 18
    if-lt v1, v2, :cond_0

    .line 19
    .line 20
    iget v1, p0, Leci;->d:I

    .line 21
    .line 22
    if-eq v1, v0, :cond_1

    .line 23
    .line 24
    :cond_0
    iget-object v1, p0, Leci;->a:Lecz;

    .line 25
    .line 26
    iget-object v2, p0, Leci;->b:Lecj;

    .line 27
    .line 28
    invoke-virtual {v2}, Lecj;->c()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v1, v2}, Lecz;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Leci;->e:Ljava/lang/Object;

    .line 37
    .line 38
    iget-object v1, p0, Leci;->b:Lecj;

    .line 39
    .line 40
    iget v1, v1, Lecj;->a:I

    .line 41
    .line 42
    iput v1, p0, Leci;->c:I

    .line 43
    .line 44
    iput v0, p0, Leci;->d:I

    .line 45
    .line 46
    :cond_1
    iget-object v0, p0, Leci;->e:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return-object v0

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    throw v0
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
