.class public final Ldjq;
.super Ldiv;
.source "PG"


# static fields
.field private static final b:Llph;


# instance fields
.field private c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldjq;->b:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Ldiu;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ldiv;-><init>(Ldiu;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Ldjq;->c:Z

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final c()V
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

.method public final d()V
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

.method public final declared-synchronized e()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Ldjq;->b:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    const-string v1, "CallCaptionsVisibilityManager.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionsVisibilityManager"

    .line 13
    .line 14
    const-string v3, "recordStreamStart"

    .line 15
    .line 16
    const/16 v4, 0x23

    .line 17
    .line 18
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "CallCaptionsVisibilityManager::recordStreamStart(). Active: %s. Visible: %s"

    .line 25
    .line 26
    iget-boolean v2, p0, Ldjq;->c:Z

    .line 27
    .line 28
    iget-boolean v3, p0, Ldjq;->a:Z

    .line 29
    .line 30
    invoke-interface {v0, v1, v2, v3}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Ldjq;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw v0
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

.method public final declared-synchronized f()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Ldjq;->b:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    const-string v1, "CallCaptionsVisibilityManager.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionsVisibilityManager"

    .line 13
    .line 14
    const-string v3, "recordStreamStop"

    .line 15
    .line 16
    const/16 v4, 0x2c

    .line 17
    .line 18
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "CallCaptionsVisibilityManager::recordStreamStop(). Active: %s. Visible: %s"

    .line 25
    .line 26
    iget-boolean v2, p0, Ldjq;->c:Z

    .line 27
    .line 28
    iget-boolean v3, p0, Ldjq;->a:Z

    .line 29
    .line 30
    invoke-interface {v0, v1, v2, v3}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Ldiv;->b()V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput-boolean v0, p0, Ldjq;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw v0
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

.method public final h()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Ldjq;->c:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-super {p0}, Ldiv;->h()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw v0
    .line 16
    .line 17
    .line 18
.end method

.method public final declared-synchronized i(I)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Ldjq;->c:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget-object p1, Ldjq;->b:Llph;

    .line 7
    .line 8
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Llpe;

    .line 13
    .line 14
    const-string v0, "CallCaptionsVisibilityManager.java"

    .line 15
    .line 16
    const-string v1, "com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionsVisibilityManager"

    .line 17
    .line 18
    const-string v2, "recordCaptionUpdate"

    .line 19
    .line 20
    const/16 v3, 0x38

    .line 21
    .line 22
    invoke-interface {p1, v1, v2, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Llpe;

    .line 27
    .line 28
    const-string v0, "CallCaptionsVisibilityManager::recordCaptionUpdate(): Ignoring caption update, call not active."

    .line 29
    .line 30
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :cond_0
    const/4 v0, 0x1

    .line 36
    if-ne p1, v0, :cond_1

    .line 37
    .line 38
    :try_start_1
    invoke-virtual {p0}, Ldiv;->g()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    .line 41
    monitor-exit p0

    .line 42
    return-void

    .line 43
    :cond_1
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    throw p1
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
.end method
