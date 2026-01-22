.class final Liuf;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Liuh;

.field public final b:Liug;

.field public c:J


# direct methods
.method public constructor <init>(Liuh;Liug;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Liuf;->c:J

    .line 7
    .line 8
    iput-object p1, p0, Liuf;->a:Liuh;

    .line 9
    .line 10
    iput-object p2, p0, Liuf;->b:Liug;

    .line 11
    .line 12
    return-void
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
.method public final a(Limh;Ljava/lang/Object;)V
    .locals 5

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "finishJob"

    .line 10
    .line 11
    const/16 v2, 0xa1

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/micore/superpacks/scheduling/DownloadJob"

    .line 14
    .line 15
    const-string v4, "DownloadJob.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    iget-wide v3, p0, Liuf;->c:J

    .line 28
    .line 29
    sub-long/2addr v1, v3

    .line 30
    const-string v3, "<==== Finishing job %s, %d ms. elapsed since start"

    .line 31
    .line 32
    invoke-interface {v0, v3, p1, v1, v2}, Llpe;->F(Ljava/lang/String;Ljava/lang/Object;J)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lilh;->a()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Limh;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Liuf;->b:Liug;

    .line 42
    .line 43
    invoke-interface {p0, p2}, Liug;->a(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method final b(Limh;ZLjava/lang/Object;)V
    .locals 9

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onStartJob"

    .line 10
    .line 11
    const/16 v2, 0x2d

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/micore/superpacks/scheduling/DownloadJob"

    .line 14
    .line 15
    const-string v4, "DownloadJob.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "====> Starting job %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    iput-wide v0, p0, Liuf;->c:J

    .line 33
    .line 34
    invoke-static {}, Lilh;->a()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Limh;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lilh;->a()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Limh;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Liuf;->a:Liuh;

    .line 47
    .line 48
    iget-object v6, v0, Liuh;->a:Livr;

    .line 49
    .line 50
    iget-object v7, v0, Liuh;->e:Lidq;

    .line 51
    .line 52
    new-instance v8, Liuc;

    .line 53
    .line 54
    move-object v1, v8

    .line 55
    move-object v2, p0

    .line 56
    move-object v3, p1

    .line 57
    move v4, p2

    .line 58
    move-object v5, p3

    .line 59
    invoke-direct/range {v1 .. v7}, Liuc;-><init>(Liuf;Limh;ZLjava/lang/Object;Livr;Lidq;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, v0, Liuh;->c:Lmar;

    .line 63
    .line 64
    invoke-interface {v0, v8}, Lmar;->b(Ljava/util/concurrent/Callable;)Lman;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    new-instance v2, Liud;

    .line 69
    .line 70
    invoke-direct {v2, p0, p2, p1, p3}, Liud;-><init>(Liuf;ZLimh;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const-class v3, Ljava/lang/Throwable;

    .line 74
    .line 75
    invoke-static {v1, v3, v2, v0}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    new-instance v2, Liue;

    .line 80
    .line 81
    invoke-direct {v2, p0, p2, p1, p3}, Liue;-><init>(Liuf;ZLimh;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-static {v1, v2, v0}, Lgsc;->l(Lman;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 85
    .line 86
    .line 87
    return-void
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

.method final c(Limh;)V
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Liuf;->c:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    sget-object p0, Lilj;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Llpe;

    .line 15
    .line 16
    const-string v2, "DownloadJob.java"

    .line 17
    .line 18
    const-string v3, "com/google/android/libraries/micore/superpacks/scheduling/DownloadJob"

    .line 19
    .line 20
    const-string v4, "onStopJob"

    .line 21
    .line 22
    const/16 v5, 0x81

    .line 23
    .line 24
    invoke-interface {p0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Llpe;

    .line 29
    .line 30
    const-string v2, "<<<<< Stopping job %s, %d ms. elapsed since start"

    .line 31
    .line 32
    invoke-interface {p0, v2, p1, v0, v1}, Llpe;->F(Ljava/lang/String;Ljava/lang/Object;J)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lilh;->a()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Limh;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    sget-object p0, Livl;->b:Ljava/lang/Object;

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_0
    sget-object v0, Livl;->f:Lizc;

    .line 45
    .line 46
    iget-object v1, v0, Lizc;->b:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1}, Lizc;->c(Limh;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_0

    .line 64
    .line 65
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lity;

    .line 70
    .line 71
    sget-object v2, Litq;->c:Litq;

    .line 72
    .line 73
    iget-object v3, v0, Lizc;->a:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v3, Lilm;

    .line 76
    .line 77
    invoke-virtual {v1, v2, v3}, Lity;->a(Litq;Lilm;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    monitor-exit p0

    .line 82
    return-void

    .line 83
    :catchall_0
    move-exception p1

    .line 84
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    throw p1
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
