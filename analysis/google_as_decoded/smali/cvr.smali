.class public final Lcvr;
.super Ljava/io/OutputStream;
.source "PG"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:I

.field public c:Lcvp;

.field public volatile d:Z

.field private final e:Z

.field private final f:Ljava/util/Queue;

.field private g:J


# direct methods
.method public constructor <init>(Lcvp;ZI)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayDeque;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcvr;->f:Ljava/util/Queue;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcvr;->a:Ljava/lang/Object;

    .line 17
    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    iput-wide v0, p0, Lcvr;->g:J

    .line 21
    .line 22
    iput-object p1, p0, Lcvr;->c:Lcvp;

    .line 23
    .line 24
    iput-boolean p2, p0, Lcvr;->e:Z

    .line 25
    .line 26
    iput p3, p0, Lcvr;->b:I

    .line 27
    .line 28
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final a()J
    .locals 6

    .line 1
    iget-object v0, p0, Lcvr;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcvr;->f:Ljava/util/Queue;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/Queue;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lcvr;->f:Ljava/util/Queue;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/Queue;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, [B

    .line 31
    .line 32
    array-length v4, v4

    .line 33
    int-to-long v4, v4

    .line 34
    add-long/2addr v2, v4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-wide v4, p0, Lcvr;->g:J

    .line 37
    .line 38
    sub-long/2addr v4, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iget-wide v4, p0, Lcvr;->g:J

    .line 41
    .line 42
    :goto_1
    const/4 v1, 0x1

    .line 43
    iput-boolean v1, p0, Lcvr;->d:Z

    .line 44
    .line 45
    monitor-exit v0

    .line 46
    return-wide v4

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    throw p0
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

.method public final b()Ljava/io/InputStream;
    .locals 0

    .line 1
    iget-object p0, p0, Lcvr;->c:Lcvp;

    .line 2
    .line 3
    iget-object p0, p0, Lcvp;->a:Ljava/io/PipedInputStream;

    .line 4
    .line 5
    return-object p0
    .line 6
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

.method public final close()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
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

.method public final write(I)V
    .locals 3

    int-to-byte p1, p1

    const/4 v0, 0x1

    .line 1
    new-array v1, v0, [B

    const/4 v2, 0x0

    aput-byte p1, v1, v2

    invoke-virtual {p0, v1, v2, v0}, Lcvr;->write([BII)V

    return-void
.end method

.method public final write([BII)V
    .locals 4

    .line 2
    iget-wide v0, p0, Lcvr;->g:J

    int-to-long v2, p3

    add-long/2addr v0, v2

    iput-wide v0, p0, Lcvr;->g:J

    iget-boolean v0, p0, Lcvr;->d:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcvr;->e:Z

    if-eqz v0, :cond_5

    :cond_0
    iget-object v0, p0, Lcvr;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcvr;->c:Lcvp;

    iget-object v1, v1, Lcvp;->b:Ljava/io/PipedOutputStream;

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-boolean v0, p0, Lcvr;->d:Z

    if-eqz v0, :cond_3

    :cond_1
    :goto_0
    iget-object v0, p0, Lcvr;->f:Ljava/util/Queue;

    .line 4
    invoke-interface {v0}, Ljava/util/Queue;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcvr;->f:Ljava/util/Queue;

    .line 5
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    array-length v3, v0

    .line 6
    invoke-virtual {v1, v0, v2, v3}, Ljava/io/OutputStream;->write([BII)V

    goto :goto_0

    .line 7
    :cond_2
    invoke-virtual {v1, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    return-void

    :cond_3
    iget-boolean p3, p0, Lcvr;->e:Z

    if-eqz p3, :cond_5

    iget-object p3, p0, Lcvr;->f:Ljava/util/Queue;

    .line 8
    invoke-interface {p3}, Ljava/util/Queue;->size()I

    move-result p3

    const/16 v0, 0xf

    if-ne p3, v0, :cond_4

    iget-object p3, p0, Lcvr;->f:Ljava/util/Queue;

    .line 9
    invoke-interface {p3}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    :cond_4
    iget-object p0, p0, Lcvr;->f:Ljava/util/Queue;

    .line 10
    array-length p3, p1

    add-int/2addr p3, p2

    invoke-static {p1, p2, p3}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object p1

    invoke-interface {p0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    :cond_5
    return-void

    :catchall_0
    move-exception p0

    .line 11
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method
