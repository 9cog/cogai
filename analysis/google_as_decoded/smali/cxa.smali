.class public final Lcxa;
.super Ljava/io/OutputStream;
.source "PG"


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Lcwy;

.field public volatile c:Z

.field private final d:Z

.field private final e:Ljava/util/Queue;


# direct methods
.method public constructor <init>(Lcwy;Z)V
    .locals 1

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
    iput-object v0, p0, Lcxa;->e:Ljava/util/Queue;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcxa;->a:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object p1, p0, Lcxa;->b:Lcwy;

    .line 19
    .line 20
    iput-boolean p2, p0, Lcxa;->d:Z

    .line 21
    .line 22
    return-void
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
.method public final a()Ljava/io/InputStream;
    .locals 0

    .line 1
    iget-object p0, p0, Lcxa;->b:Lcwy;

    .line 2
    .line 3
    iget-object p0, p0, Lcwy;->a:Ljava/io/PipedInputStream;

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

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcxa;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lcxa;->c:Z

    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw p0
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

    invoke-virtual {p0, v1, v2, v0}, Lcxa;->write([BII)V

    return-void
.end method

.method public final write([BII)V
    .locals 4

    .line 2
    iget-boolean v0, p0, Lcxa;->c:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcxa;->d:Z

    if-eqz v0, :cond_5

    :cond_0
    iget-object v0, p0, Lcxa;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcxa;->b:Lcwy;

    iget-object v1, v1, Lcwy;->b:Ljava/io/PipedOutputStream;

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-boolean v0, p0, Lcxa;->c:Z

    if-eqz v0, :cond_3

    :cond_1
    :goto_0
    iget-object v0, p0, Lcxa;->e:Ljava/util/Queue;

    .line 4
    invoke-interface {v0}, Ljava/util/Queue;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcxa;->e:Ljava/util/Queue;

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
    iget-boolean p3, p0, Lcxa;->d:Z

    if-eqz p3, :cond_5

    iget-object p3, p0, Lcxa;->e:Ljava/util/Queue;

    .line 8
    invoke-interface {p3}, Ljava/util/Queue;->size()I

    move-result p3

    const/16 v0, 0xf

    if-ne p3, v0, :cond_4

    iget-object p3, p0, Lcxa;->e:Ljava/util/Queue;

    .line 9
    invoke-interface {p3}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    :cond_4
    iget-object p0, p0, Lcxa;->e:Ljava/util/Queue;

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
