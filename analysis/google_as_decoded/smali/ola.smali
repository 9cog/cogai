.class public abstract Lola;
.super Loky;
.source "PG"

# interfaces
.implements Loko;


# instance fields
.field private final a:Loiz;

.field public final e:Lojc;

.field public final f:Lojc;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Loky;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lojd;->a:Lojd;

    .line 5
    .line 6
    new-instance v1, Lojc;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v2, v0}, Lojc;-><init>(Ljava/lang/Object;Logl;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lola;->e:Lojc;

    .line 13
    .line 14
    sget-object v0, Lojd;->a:Lojd;

    .line 15
    .line 16
    new-instance v1, Lojc;

    .line 17
    .line 18
    invoke-direct {v1, v2, v0}, Lojc;-><init>(Ljava/lang/Object;Logl;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lola;->f:Lojc;

    .line 22
    .line 23
    new-instance v1, Loiz;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v1, v2, v0}, Loiz;-><init>(ZLogl;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lola;->a:Loiz;

    .line 30
    .line 31
    return-void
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

.method private final y()V
    .locals 9

    .line 1
    iget-object v0, p0, Lola;->f:Lojc;

    .line 2
    .line 3
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lokz;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {v0}, Lorx;->g()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_3

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    :cond_0
    monitor-enter v0

    .line 20
    :try_start_0
    invoke-virtual {v0}, Lorx;->b()Lory;

    .line 21
    .line 22
    .line 23
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    const/4 v4, 0x0

    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    monitor-exit v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :try_start_1
    check-cast v3, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;

    .line 30
    .line 31
    iget-wide v5, v3, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;->b:J

    .line 32
    .line 33
    sub-long v5, v1, v5

    .line 34
    .line 35
    const-wide/16 v7, 0x0

    .line 36
    .line 37
    cmp-long v5, v5, v7

    .line 38
    .line 39
    if-ltz v5, :cond_2

    .line 40
    .line 41
    invoke-direct {p0, v3}, Lola;->z(Ljava/lang/Runnable;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-virtual {v0, v3}, Lorx;->d(I)Lory;

    .line 49
    .line 50
    .line 51
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    move-object v4, v3

    .line 53
    :cond_2
    monitor-exit v0

    .line 54
    :goto_0
    check-cast v4, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;

    .line 55
    .line 56
    if-nez v4, :cond_0

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :catchall_0
    move-exception p0

    .line 60
    monitor-exit v0

    .line 61
    throw p0

    .line 62
    :cond_3
    :goto_1
    return-void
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method private final z(Ljava/lang/Runnable;)Z
    .locals 5

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lola;->e:Lojc;

    .line 2
    .line 3
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {p0}, Lola;->w()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    return v2

    .line 13
    :cond_1
    const/4 v1, 0x1

    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lola;->e:Lojc;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v0, v2, p1}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return v1

    .line 26
    :cond_2
    instance-of v3, v0, Lork;

    .line 27
    .line 28
    if-eqz v3, :cond_5

    .line 29
    .line 30
    move-object v3, v0

    .line 31
    check-cast v3, Lork;

    .line 32
    .line 33
    invoke-virtual {v3, p1}, Lork;->a(Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_4

    .line 38
    .line 39
    if-eq v4, v1, :cond_3

    .line 40
    .line 41
    return v2

    .line 42
    :cond_3
    iget-object v1, p0, Lola;->e:Lojc;

    .line 43
    .line 44
    invoke-virtual {v3}, Lork;->c()Lork;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v0, v2}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    return v1

    .line 53
    :cond_5
    sget-object v3, Lolb;->b:Lorr;

    .line 54
    .line 55
    if-ne v0, v3, :cond_6

    .line 56
    .line 57
    return v2

    .line 58
    :cond_6
    new-instance v2, Lork;

    .line 59
    .line 60
    const/16 v3, 0x8

    .line 61
    .line 62
    invoke-direct {v2, v3, v1}, Lork;-><init>(IZ)V

    .line 63
    .line 64
    .line 65
    move-object v3, v0

    .line 66
    check-cast v3, Ljava/lang/Runnable;

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Lork;->a(Ljava/lang/Object;)I

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, p1}, Lork;->a(Ljava/lang/Object;)I

    .line 72
    .line 73
    .line 74
    iget-object v3, p0, Lola;->e:Lojc;

    .line 75
    .line 76
    invoke-virtual {v3, v0, v2}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_0

    .line 81
    .line 82
    return v1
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method


# virtual methods
.method public final a(Loeo;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lola;->h(Ljava/lang/Runnable;)V

    .line 2
    .line 3
    .line 4
    return-void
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

.method public final c(JLkotlinx/coroutines/CancellableContinuationImpl;)V
    .locals 3

    .line 1
    invoke-static {p1, p2}, Lolb;->a(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v0, p1, v0

    .line 11
    .line 12
    if-gez v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    add-long/2addr p1, v0

    .line 19
    new-instance v2, Lkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;

    .line 20
    .line 21
    invoke-direct {v2, p0, p1, p2, p3}, Lkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;-><init>(Lola;JLkotlinx/coroutines/CancellableContinuationImpl;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0, v1, v2}, Lola;->v(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p3, v2}, Logo;->s(Lkotlinx/coroutines/CancellableContinuationImpl;Loku;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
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

.method public g(JLjava/lang/Runnable;Loeo;)Loku;
    .locals 0

    .line 1
    sget-object p0, Lokm;->a:Loko;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, Loko;->g(JLjava/lang/Runnable;Loeo;)Loku;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public h(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lola;->y()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lola;->z(Ljava/lang/Runnable;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Loky;->r()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    sget-object p0, Lkotlinx/coroutines/DefaultExecutor;->a:Lkotlinx/coroutines/DefaultExecutor;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lola;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public j()V
    .locals 6

    .line 1
    sget-object v0, Lomh;->a:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    sget-object v0, Lomh;->a:Ljava/lang/ThreadLocal;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lola;->a:Loiz;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    iput v2, v0, Loiz;->a:I

    .line 13
    .line 14
    sget-boolean v0, Lokk;->a:Z

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lola;->e:Lojc;

    .line 17
    .line 18
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lola;->e:Lojc;

    .line 23
    .line 24
    sget-object v3, Lolb;->b:Lorr;

    .line 25
    .line 26
    invoke-virtual {v0, v1, v3}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    instance-of v3, v0, Lork;

    .line 34
    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    check-cast v0, Lork;

    .line 38
    .line 39
    invoke-virtual {v0}, Lork;->d()Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    sget-object v3, Lolb;->b:Lorr;

    .line 44
    .line 45
    if-ne v0, v3, :cond_3

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    new-instance v3, Lork;

    .line 49
    .line 50
    const/16 v4, 0x8

    .line 51
    .line 52
    invoke-direct {v3, v4, v2}, Lork;-><init>(IZ)V

    .line 53
    .line 54
    .line 55
    move-object v4, v0

    .line 56
    check-cast v4, Ljava/lang/Runnable;

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Lork;->a(Ljava/lang/Object;)I

    .line 59
    .line 60
    .line 61
    iget-object v4, p0, Lola;->e:Lojc;

    .line 62
    .line 63
    invoke-virtual {v4, v0, v3}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_0

    .line 68
    .line 69
    :cond_4
    :goto_0
    invoke-virtual {p0}, Loky;->k()J

    .line 70
    .line 71
    .line 72
    move-result-wide v2

    .line 73
    const-wide/16 v4, 0x0

    .line 74
    .line 75
    cmp-long v0, v2, v4

    .line 76
    .line 77
    if-lez v0, :cond_4

    .line 78
    .line 79
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 80
    .line 81
    .line 82
    move-result-wide v2

    .line 83
    :goto_1
    iget-object v0, p0, Lola;->f:Lojc;

    .line 84
    .line 85
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v0, Lokz;

    .line 88
    .line 89
    if-eqz v0, :cond_7

    .line 90
    .line 91
    monitor-enter v0

    .line 92
    :try_start_0
    invoke-virtual {v0}, Lorx;->a()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-lez v4, :cond_5

    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    invoke-virtual {v0, v4}, Lorx;->d(I)Lory;

    .line 100
    .line 101
    .line 102
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    goto :goto_2

    .line 104
    :cond_5
    move-object v4, v1

    .line 105
    :goto_2
    monitor-exit v0

    .line 106
    check-cast v4, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;

    .line 107
    .line 108
    if-nez v4, :cond_6

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_6
    invoke-virtual {p0, v2, v3, v4}, Loky;->i(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :catchall_0
    move-exception p0

    .line 116
    monitor-exit v0

    .line 117
    throw p0

    .line 118
    :cond_7
    :goto_3
    return-void
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final k()J
    .locals 7

    .line 1
    invoke-virtual {p0}, Loky;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-wide v1

    .line 10
    :cond_0
    invoke-direct {p0}, Lola;->y()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lola;->e:Lojc;

    .line 14
    .line 15
    :cond_1
    :goto_0
    iget-object v3, v0, Lojc;->a:Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    if-nez v3, :cond_2

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_2
    instance-of v5, v3, Lork;

    .line 22
    .line 23
    if-eqz v5, :cond_4

    .line 24
    .line 25
    move-object v4, v3

    .line 26
    check-cast v4, Lork;

    .line 27
    .line 28
    invoke-virtual {v4}, Lork;->b()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    sget-object v6, Lork;->a:Lorr;

    .line 33
    .line 34
    if-eq v5, v6, :cond_3

    .line 35
    .line 36
    move-object v4, v5

    .line 37
    check-cast v4, Ljava/lang/Runnable;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_3
    iget-object v5, p0, Lola;->e:Lojc;

    .line 41
    .line 42
    invoke-virtual {v4}, Lork;->c()Lork;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v5, v3, v4}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_4
    sget-object v5, Lolb;->b:Lorr;

    .line 51
    .line 52
    if-ne v3, v5, :cond_5

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_5
    iget-object v5, p0, Lola;->e:Lojc;

    .line 56
    .line 57
    invoke-virtual {v5, v3, v4}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_1

    .line 62
    .line 63
    move-object v4, v3

    .line 64
    check-cast v4, Ljava/lang/Runnable;

    .line 65
    .line 66
    :goto_1
    if-nez v4, :cond_e

    .line 67
    .line 68
    iget-object v0, p0, Loky;->d:Locz;

    .line 69
    .line 70
    const-wide v3, 0x7fffffffffffffffL

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    if-nez v0, :cond_6

    .line 76
    .line 77
    :goto_2
    move-wide v5, v3

    .line 78
    goto :goto_3

    .line 79
    :cond_6
    invoke-virtual {v0}, Locz;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_7
    move-wide v5, v1

    .line 87
    :goto_3
    cmp-long v0, v5, v1

    .line 88
    .line 89
    if-nez v0, :cond_8

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_8
    iget-object v0, p0, Lola;->e:Lojc;

    .line 93
    .line 94
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 95
    .line 96
    if-eqz v0, :cond_b

    .line 97
    .line 98
    instance-of v5, v0, Lork;

    .line 99
    .line 100
    if-eqz v5, :cond_9

    .line 101
    .line 102
    check-cast v0, Lork;

    .line 103
    .line 104
    invoke-virtual {v0}, Lork;->e()Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-nez v0, :cond_b

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_9
    sget-object p0, Lolb;->b:Lorr;

    .line 112
    .line 113
    if-ne v0, p0, :cond_a

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_a
    return-wide v1

    .line 117
    :cond_b
    iget-object p0, p0, Lola;->f:Lojc;

    .line 118
    .line 119
    iget-object p0, p0, Lojc;->a:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast p0, Lokz;

    .line 122
    .line 123
    if-eqz p0, :cond_d

    .line 124
    .line 125
    invoke-virtual {p0}, Lorx;->c()Lory;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;

    .line 130
    .line 131
    if-nez p0, :cond_c

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_c
    iget-wide v3, p0, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;->b:J

    .line 135
    .line 136
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 137
    .line 138
    .line 139
    move-result-wide v5

    .line 140
    sub-long/2addr v3, v5

    .line 141
    invoke-static {v3, v4, v1, v2}, Logl;->k(JJ)J

    .line 142
    .line 143
    .line 144
    move-result-wide v0

    .line 145
    return-wide v0

    .line 146
    :cond_d
    :goto_4
    move-wide v1, v3

    .line 147
    :goto_5
    return-wide v1

    .line 148
    :cond_e
    invoke-interface {v4}, Ljava/lang/Runnable;->run()V

    .line 149
    .line 150
    .line 151
    return-wide v1
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method protected final u(JLjava/lang/Runnable;)Loku;
    .locals 3

    .line 1
    invoke-static {p1, p2}, Lolb;->a(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v0, p1, v0

    .line 11
    .line 12
    if-gez v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    add-long/2addr p1, v0

    .line 19
    new-instance v2, Lkotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;

    .line 20
    .line 21
    invoke-direct {v2, p1, p2, p3}, Lkotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;-><init>(JLjava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0, v1, v2}, Lola;->v(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object v2, Lolz;->a:Lolz;

    .line 29
    .line 30
    :goto_0
    return-object v2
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

.method public final v(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lola;->w()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lola;->f:Lojc;

    .line 9
    .line 10
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lokz;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lola;->f:Lojc;

    .line 18
    .line 19
    new-instance v2, Lokz;

    .line 20
    .line 21
    invoke-direct {v2, p1, p2}, Lokz;-><init>(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lola;->f:Lojc;

    .line 28
    .line 29
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    check-cast v0, Lokz;

    .line 35
    .line 36
    :cond_1
    monitor-enter p3

    .line 37
    :try_start_0
    iget-object v2, p3, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;->_heap:Ljava/lang/Object;

    .line 38
    .line 39
    sget-object v3, Lolb;->a:Lorr;

    .line 40
    .line 41
    if-eq v2, v3, :cond_b

    .line 42
    .line 43
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 44
    :try_start_1
    invoke-virtual {v0}, Lorx;->b()Lory;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;

    .line 49
    .line 50
    invoke-virtual {p0}, Lola;->w()Z

    .line 51
    .line 52
    .line 53
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 57
    monitor-exit p3

    .line 58
    :goto_0
    invoke-virtual {p0, p1, p2, p3}, Loky;->i(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    const-wide/16 v3, 0x0

    .line 63
    .line 64
    if-nez v2, :cond_3

    .line 65
    .line 66
    :try_start_3
    iput-wide p1, v0, Lokz;->a:J

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    iget-wide v5, v2, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;->b:J

    .line 70
    .line 71
    sub-long v7, v5, p1

    .line 72
    .line 73
    cmp-long v2, v7, v3

    .line 74
    .line 75
    if-ltz v2, :cond_4

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    move-wide p1, v5

    .line 79
    :goto_1
    iget-wide v5, v0, Lokz;->a:J

    .line 80
    .line 81
    sub-long v7, p1, v5

    .line 82
    .line 83
    cmp-long v2, v7, v3

    .line 84
    .line 85
    if-lez v2, :cond_5

    .line 86
    .line 87
    iput-wide p1, v0, Lokz;->a:J

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    move-wide p1, v5

    .line 91
    :goto_2
    iget-wide v5, p3, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;->b:J

    .line 92
    .line 93
    sub-long/2addr v5, p1

    .line 94
    cmp-long v2, v5, v3

    .line 95
    .line 96
    if-gez v2, :cond_6

    .line 97
    .line 98
    iput-wide p1, p3, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;->b:J

    .line 99
    .line 100
    :cond_6
    sget-boolean p1, Lokk;->a:Z

    .line 101
    .line 102
    invoke-interface {p3, v0}, Lory;->d(Lorx;)V

    .line 103
    .line 104
    .line 105
    iget-object p1, v0, Lorx;->b:[Lory;

    .line 106
    .line 107
    if-nez p1, :cond_7

    .line 108
    .line 109
    const/4 p1, 0x4

    .line 110
    new-array p1, p1, [Lory;

    .line 111
    .line 112
    iput-object p1, v0, Lorx;->b:[Lory;

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_7
    invoke-virtual {v0}, Lorx;->a()I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    array-length v2, p1

    .line 120
    if-lt p2, v2, :cond_8

    .line 121
    .line 122
    invoke-virtual {v0}, Lorx;->a()I

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    add-int/2addr p2, p2

    .line 127
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    const-string p2, "copyOf(...)"

    .line 132
    .line 133
    invoke-static {p1, p2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    check-cast p1, [Lory;

    .line 137
    .line 138
    iput-object p1, v0, Lorx;->b:[Lory;

    .line 139
    .line 140
    :cond_8
    :goto_3
    invoke-virtual {v0}, Lorx;->a()I

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    add-int/lit8 v2, p2, 0x1

    .line 145
    .line 146
    invoke-virtual {v0, v2}, Lorx;->e(I)V

    .line 147
    .line 148
    .line 149
    aput-object p3, p1, p2

    .line 150
    .line 151
    invoke-interface {p3, p2}, Lory;->e(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, p2}, Lorx;->f(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 155
    .line 156
    .line 157
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 158
    monitor-exit p3

    .line 159
    iget-object p1, p0, Lola;->f:Lojc;

    .line 160
    .line 161
    iget-object p1, p1, Lojc;->a:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast p1, Lokz;

    .line 164
    .line 165
    if-eqz p1, :cond_9

    .line 166
    .line 167
    invoke-virtual {p1}, Lorx;->c()Lory;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    move-object v1, p1

    .line 172
    check-cast v1, Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;

    .line 173
    .line 174
    :cond_9
    if-ne v1, p3, :cond_a

    .line 175
    .line 176
    invoke-virtual {p0}, Loky;->r()V

    .line 177
    .line 178
    .line 179
    :cond_a
    return-void

    .line 180
    :catchall_0
    move-exception p0

    .line 181
    :try_start_5
    monitor-exit v0

    .line 182
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 183
    :cond_b
    monitor-exit p3

    .line 184
    return-void

    .line 185
    :catchall_1
    move-exception p0

    .line 186
    monitor-exit p3

    .line 187
    throw p0
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method

.method public final w()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lola;->a:Loiz;

    .line 2
    .line 3
    invoke-virtual {p0}, Loiz;->b()Z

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

.method protected final x()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Loky;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lola;->f:Lojc;

    .line 10
    .line 11
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lokz;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Lorx;->g()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return v1

    .line 25
    :cond_2
    :goto_0
    iget-object p0, p0, Lola;->e:Lojc;

    .line 26
    .line 27
    iget-object p0, p0, Lojc;->a:Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    if-nez p0, :cond_3

    .line 31
    .line 32
    move v1, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    instance-of v2, p0, Lork;

    .line 35
    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    check-cast p0, Lork;

    .line 39
    .line 40
    invoke-virtual {p0}, Lork;->e()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    goto :goto_1

    .line 45
    :cond_4
    sget-object v2, Lolb;->b:Lorr;

    .line 46
    .line 47
    if-eq p0, v2, :cond_5

    .line 48
    .line 49
    :goto_1
    return v1

    .line 50
    :cond_5
    return v0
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
