.class public Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;
.super Lbtt;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field private final A:Lbty;

.field public b:Lhdy;

.field public c:Lbsx;

.field public d:Lnco;

.field public e:Lnco;

.field public f:Lnco;

.field public g:Lnco;

.field public h:Lbta;

.field public i:Lehd;

.field public j:Lmar;

.field public k:Leqg;

.field public l:Ljava/util/concurrent/Executor;

.field public m:Lhtm;

.field public n:Lhtd;

.field public o:Z

.field public p:J

.field public q:J

.field public r:I

.field public s:J

.field public t:I

.field public u:Lbtm;

.field public v:Ljava/util/concurrent/ScheduledFuture;

.field public w:Ljava/util/concurrent/ScheduledFuture;

.field public x:I

.field public y:Z

.field public z:Lbdy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfkz;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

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

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lbtt;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->o:Z

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->p:J

    .line 10
    .line 11
    iput-wide v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->q:J

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    iput v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->r:I

    .line 15
    .line 16
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->t:I

    .line 17
    .line 18
    new-instance v0, Lbty;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lbty;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->A:Lbty;

    .line 24
    .line 25
    return-void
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

.method private final h()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->o:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->w:Ljava/util/concurrent/ScheduledFuture;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/concurrent/ScheduledFuture;->isDone()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->w:Ljava/util/concurrent/ScheduledFuture;

    .line 15
    .line 16
    invoke-interface {v1, v0}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->h:Lbta;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 27
    .line 28
    iget-boolean v0, v0, Lbsx;->h:Z

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    sget-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 33
    .line 34
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Llpe;

    .line 39
    .line 40
    const-string v1, "finalizeTheCheckLocked"

    .line 41
    .line 42
    const/16 v2, 0x1d4

    .line 43
    .line 44
    const-string v3, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 45
    .line 46
    const-string v4, "AttentionCheckService.java"

    .line 47
    .line 48
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Llpe;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->h:Lbta;

    .line 55
    .line 56
    invoke-interface {v1}, Lbta;->a()D

    .line 57
    .line 58
    .line 59
    move-result-wide v1

    .line 60
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v2, "maxDistancedSquared: %s"

    .line 65
    .line 66
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->u:Lbtm;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->h:Lbta;

    .line 72
    .line 73
    invoke-interface {v1}, Lbta;->a()D

    .line 74
    .line 75
    .line 76
    move-result-wide v1

    .line 77
    double-to-float v1, v1

    .line 78
    iput v1, v0, Lbtm;->m:F

    .line 79
    .line 80
    :cond_1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->h:Lbta;

    .line 81
    .line 82
    invoke-interface {v0}, Lbta;->b()V

    .line 83
    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->h:Lbta;

    .line 87
    .line 88
    :cond_2
    return-void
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

.method private final declared-synchronized i(Lbdy;I)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    const-string v1, "AttentionCheckService.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 13
    .line 14
    const-string v3, "cancelWithReason"

    .line 15
    .line 16
    const/16 v4, 0x1ef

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
    const-string v1, "cancelWithReason: %s"

    .line 25
    .line 26
    invoke-interface {v0, v1, p2}, Llpe;->t(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->h()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lbdy;->a(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p1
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
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->l:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    new-instance v1, Lbtj;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lbtj;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->v:Ljava/util/concurrent/ScheduledFuture;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->v:Ljava/util/concurrent/ScheduledFuture;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->z:Lbdy;

    .line 13
    .line 14
    invoke-virtual {p0, v0, p1}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->f(Lbdy;I)V

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final declared-synchronized e(Lbdy;I)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    const-string v1, "AttentionCheckService.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 13
    .line 14
    const-string v3, "completeOrCancelWithReason"

    .line 15
    .line 16
    const/16 v4, 0x1de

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
    const-string v1, "completeOrCancelWithReason"

    .line 25
    .line 26
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->o:Z

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :cond_0
    :try_start_1
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->x:I

    .line 39
    .line 40
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 41
    .line 42
    iget v1, v1, Lbsx;->m:I

    .line 43
    .line 44
    if-le v0, v1, :cond_1

    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    invoke-virtual {p0, p1, p2}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->f(Lbdy;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    .line 49
    .line 50
    monitor-exit p0

    .line 51
    return-void

    .line 52
    :cond_1
    :try_start_2
    invoke-direct {p0, p1, p2}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->i(Lbdy;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    .line 54
    .line 55
    monitor-exit p0

    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 59
    throw p1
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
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

.method public final declared-synchronized f(Lbdy;I)V
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    const-string v1, "AttentionCheckService.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 13
    .line 14
    const-string v3, "reportSuccess"

    .line 15
    .line 16
    const/16 v4, 0x1b0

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
    const-string v1, "reportSuccess: %s"

    .line 25
    .line 26
    invoke-interface {v0, v1, p2}, Llpe;->t(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->h()V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lhnd;->L()Lj$/time/Duration;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    iput-wide v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->q:J

    .line 41
    .line 42
    iput p2, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->r:I

    .line 43
    .line 44
    invoke-static {}, Lhnd;->L()Lj$/time/Duration;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    iget-wide v2, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->p:J

    .line 53
    .line 54
    sub-long/2addr v0, v2

    .line 55
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->u:Lbtm;

    .line 56
    .line 57
    iget-object v3, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->n:Lhtd;

    .line 58
    .line 59
    sget-object v4, Lbgj;->a:Lbgj;

    .line 60
    .line 61
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    iget v5, v2, Lbtm;->a:I

    .line 66
    .line 67
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 68
    .line 69
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-nez v6, :cond_0

    .line 74
    .line 75
    invoke-virtual {v4}, Lmns;->o()V

    .line 76
    .line 77
    .line 78
    :cond_0
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 79
    .line 80
    move-object v7, v6

    .line 81
    check-cast v7, Lbgj;

    .line 82
    .line 83
    iget v8, v7, Lbgj;->b:I

    .line 84
    .line 85
    const/4 v9, 0x1

    .line 86
    or-int/2addr v8, v9

    .line 87
    iput v8, v7, Lbgj;->b:I

    .line 88
    .line 89
    iput v5, v7, Lbgj;->c:I

    .line 90
    .line 91
    iget v5, v2, Lbtm;->b:I

    .line 92
    .line 93
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-nez v6, :cond_1

    .line 98
    .line 99
    invoke-virtual {v4}, Lmns;->o()V

    .line 100
    .line 101
    .line 102
    :cond_1
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 103
    .line 104
    move-object v7, v6

    .line 105
    check-cast v7, Lbgj;

    .line 106
    .line 107
    iget v8, v7, Lbgj;->b:I

    .line 108
    .line 109
    or-int/lit8 v8, v8, 0x2

    .line 110
    .line 111
    iput v8, v7, Lbgj;->b:I

    .line 112
    .line 113
    iput v5, v7, Lbgj;->d:I

    .line 114
    .line 115
    iget v5, v2, Lbtm;->c:I

    .line 116
    .line 117
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-nez v6, :cond_2

    .line 122
    .line 123
    invoke-virtual {v4}, Lmns;->o()V

    .line 124
    .line 125
    .line 126
    :cond_2
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 127
    .line 128
    move-object v7, v6

    .line 129
    check-cast v7, Lbgj;

    .line 130
    .line 131
    iget v8, v7, Lbgj;->b:I

    .line 132
    .line 133
    or-int/lit8 v8, v8, 0x4

    .line 134
    .line 135
    iput v8, v7, Lbgj;->b:I

    .line 136
    .line 137
    iput v5, v7, Lbgj;->e:I

    .line 138
    .line 139
    iget v5, v2, Lbtm;->d:I

    .line 140
    .line 141
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-nez v6, :cond_3

    .line 146
    .line 147
    invoke-virtual {v4}, Lmns;->o()V

    .line 148
    .line 149
    .line 150
    :cond_3
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 151
    .line 152
    move-object v7, v6

    .line 153
    check-cast v7, Lbgj;

    .line 154
    .line 155
    iget v8, v7, Lbgj;->b:I

    .line 156
    .line 157
    const/16 v10, 0x8

    .line 158
    .line 159
    or-int/2addr v8, v10

    .line 160
    iput v8, v7, Lbgj;->b:I

    .line 161
    .line 162
    iput v5, v7, Lbgj;->f:I

    .line 163
    .line 164
    iget v5, v2, Lbtm;->e:I

    .line 165
    .line 166
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-nez v6, :cond_4

    .line 171
    .line 172
    invoke-virtual {v4}, Lmns;->o()V

    .line 173
    .line 174
    .line 175
    :cond_4
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 176
    .line 177
    move-object v7, v6

    .line 178
    check-cast v7, Lbgj;

    .line 179
    .line 180
    iget v8, v7, Lbgj;->b:I

    .line 181
    .line 182
    or-int/lit8 v8, v8, 0x10

    .line 183
    .line 184
    iput v8, v7, Lbgj;->b:I

    .line 185
    .line 186
    iput v5, v7, Lbgj;->g:I

    .line 187
    .line 188
    iget v5, v2, Lbtm;->f:I

    .line 189
    .line 190
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 191
    .line 192
    .line 193
    move-result v6

    .line 194
    if-nez v6, :cond_5

    .line 195
    .line 196
    invoke-virtual {v4}, Lmns;->o()V

    .line 197
    .line 198
    .line 199
    :cond_5
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 200
    .line 201
    move-object v7, v6

    .line 202
    check-cast v7, Lbgj;

    .line 203
    .line 204
    iget v8, v7, Lbgj;->b:I

    .line 205
    .line 206
    or-int/lit8 v8, v8, 0x20

    .line 207
    .line 208
    iput v8, v7, Lbgj;->b:I

    .line 209
    .line 210
    iput v5, v7, Lbgj;->h:I

    .line 211
    .line 212
    iget v5, v2, Lbtm;->g:I

    .line 213
    .line 214
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 215
    .line 216
    .line 217
    move-result v6

    .line 218
    if-nez v6, :cond_6

    .line 219
    .line 220
    invoke-virtual {v4}, Lmns;->o()V

    .line 221
    .line 222
    .line 223
    :cond_6
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 224
    .line 225
    move-object v7, v6

    .line 226
    check-cast v7, Lbgj;

    .line 227
    .line 228
    iget v8, v7, Lbgj;->b:I

    .line 229
    .line 230
    const/high16 v11, 0x40000

    .line 231
    .line 232
    or-int/2addr v8, v11

    .line 233
    iput v8, v7, Lbgj;->b:I

    .line 234
    .line 235
    iput v5, v7, Lbgj;->u:I

    .line 236
    .line 237
    iget v5, v2, Lbtm;->h:I

    .line 238
    .line 239
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 240
    .line 241
    .line 242
    move-result v6

    .line 243
    if-nez v6, :cond_7

    .line 244
    .line 245
    invoke-virtual {v4}, Lmns;->o()V

    .line 246
    .line 247
    .line 248
    :cond_7
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 249
    .line 250
    move-object v7, v6

    .line 251
    check-cast v7, Lbgj;

    .line 252
    .line 253
    iget v8, v7, Lbgj;->b:I

    .line 254
    .line 255
    const/high16 v11, 0x80000

    .line 256
    .line 257
    or-int/2addr v8, v11

    .line 258
    iput v8, v7, Lbgj;->b:I

    .line 259
    .line 260
    iput v5, v7, Lbgj;->v:I

    .line 261
    .line 262
    iget v5, v2, Lbtm;->i:I

    .line 263
    .line 264
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    if-nez v6, :cond_8

    .line 269
    .line 270
    invoke-virtual {v4}, Lmns;->o()V

    .line 271
    .line 272
    .line 273
    :cond_8
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 274
    .line 275
    move-object v7, v6

    .line 276
    check-cast v7, Lbgj;

    .line 277
    .line 278
    iget v8, v7, Lbgj;->b:I

    .line 279
    .line 280
    const/high16 v11, 0x100000

    .line 281
    .line 282
    or-int/2addr v8, v11

    .line 283
    iput v8, v7, Lbgj;->b:I

    .line 284
    .line 285
    iput v5, v7, Lbgj;->w:I

    .line 286
    .line 287
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 288
    .line 289
    .line 290
    move-result v5

    .line 291
    if-nez v5, :cond_9

    .line 292
    .line 293
    invoke-virtual {v4}, Lmns;->o()V

    .line 294
    .line 295
    .line 296
    :cond_9
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 297
    .line 298
    move-object v6, v5

    .line 299
    check-cast v6, Lbgj;

    .line 300
    .line 301
    iget v7, v6, Lbgj;->b:I

    .line 302
    .line 303
    or-int/lit8 v7, v7, 0x40

    .line 304
    .line 305
    iput v7, v6, Lbgj;->b:I

    .line 306
    .line 307
    iput-wide v0, v6, Lbgj;->i:J

    .line 308
    .line 309
    iget-object v0, v3, Lhtd;->a:Lhtb;

    .line 310
    .line 311
    iget v0, v0, Lhtb;->a:I

    .line 312
    .line 313
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-nez v1, :cond_a

    .line 318
    .line 319
    invoke-virtual {v4}, Lmns;->o()V

    .line 320
    .line 321
    .line 322
    :cond_a
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 323
    .line 324
    move-object v5, v1

    .line 325
    check-cast v5, Lbgj;

    .line 326
    .line 327
    iget v6, v5, Lbgj;->b:I

    .line 328
    .line 329
    or-int/lit16 v6, v6, 0x100

    .line 330
    .line 331
    iput v6, v5, Lbgj;->b:I

    .line 332
    .line 333
    iput v0, v5, Lbgj;->k:I

    .line 334
    .line 335
    iget-object v0, v3, Lhtd;->a:Lhtb;

    .line 336
    .line 337
    iget v0, v0, Lhtb;->b:I

    .line 338
    .line 339
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 340
    .line 341
    .line 342
    move-result v1

    .line 343
    if-nez v1, :cond_b

    .line 344
    .line 345
    invoke-virtual {v4}, Lmns;->o()V

    .line 346
    .line 347
    .line 348
    :cond_b
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 349
    .line 350
    move-object v3, v1

    .line 351
    check-cast v3, Lbgj;

    .line 352
    .line 353
    iget v5, v3, Lbgj;->b:I

    .line 354
    .line 355
    or-int/lit16 v5, v5, 0x200

    .line 356
    .line 357
    iput v5, v3, Lbgj;->b:I

    .line 358
    .line 359
    iput v0, v3, Lbgj;->l:I

    .line 360
    .line 361
    iget v0, v2, Lbtm;->m:F

    .line 362
    .line 363
    const/4 v3, 0x0

    .line 364
    cmpl-float v3, v0, v3

    .line 365
    .line 366
    if-eqz v3, :cond_d

    .line 367
    .line 368
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    if-nez v1, :cond_c

    .line 373
    .line 374
    invoke-virtual {v4}, Lmns;->o()V

    .line 375
    .line 376
    .line 377
    :cond_c
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 378
    .line 379
    check-cast v1, Lbgj;

    .line 380
    .line 381
    iget v3, v1, Lbgj;->b:I

    .line 382
    .line 383
    const/high16 v5, 0x2000000

    .line 384
    .line 385
    or-int/2addr v3, v5

    .line 386
    iput v3, v1, Lbgj;->b:I

    .line 387
    .line 388
    iput v0, v1, Lbgj;->B:F

    .line 389
    .line 390
    :cond_d
    iget-object v0, v2, Lbtm;->j:Lmrj;

    .line 391
    .line 392
    if-eqz v0, :cond_1a

    .line 393
    .line 394
    iget v0, v2, Lbtm;->k:I

    .line 395
    .line 396
    int-to-float v0, v0

    .line 397
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 398
    .line 399
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    if-nez v1, :cond_e

    .line 404
    .line 405
    invoke-virtual {v4}, Lmns;->o()V

    .line 406
    .line 407
    .line 408
    :cond_e
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 409
    .line 410
    move-object v3, v1

    .line 411
    check-cast v3, Lbgj;

    .line 412
    .line 413
    iget v5, v3, Lbgj;->b:I

    .line 414
    .line 415
    or-int/lit16 v5, v5, 0x800

    .line 416
    .line 417
    iput v5, v3, Lbgj;->b:I

    .line 418
    .line 419
    iput v0, v3, Lbgj;->n:F

    .line 420
    .line 421
    iget v0, v2, Lbtm;->l:I

    .line 422
    .line 423
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    if-nez v1, :cond_f

    .line 428
    .line 429
    invoke-virtual {v4}, Lmns;->o()V

    .line 430
    .line 431
    .line 432
    :cond_f
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 433
    .line 434
    move-object v3, v1

    .line 435
    check-cast v3, Lbgj;

    .line 436
    .line 437
    iget v5, v3, Lbgj;->b:I

    .line 438
    .line 439
    or-int/lit16 v5, v5, 0x1000

    .line 440
    .line 441
    iput v5, v3, Lbgj;->b:I

    .line 442
    .line 443
    iput v0, v3, Lbgj;->o:I

    .line 444
    .line 445
    iget-object v0, v2, Lbtm;->j:Lmrj;

    .line 446
    .line 447
    iget v0, v0, Lmrj;->f:F

    .line 448
    .line 449
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 450
    .line 451
    .line 452
    move-result v1

    .line 453
    if-nez v1, :cond_10

    .line 454
    .line 455
    invoke-virtual {v4}, Lmns;->o()V

    .line 456
    .line 457
    .line 458
    :cond_10
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 459
    .line 460
    move-object v3, v1

    .line 461
    check-cast v3, Lbgj;

    .line 462
    .line 463
    iget v5, v3, Lbgj;->b:I

    .line 464
    .line 465
    const v6, 0x8000

    .line 466
    .line 467
    .line 468
    or-int/2addr v5, v6

    .line 469
    iput v5, v3, Lbgj;->b:I

    .line 470
    .line 471
    iput v0, v3, Lbgj;->r:F

    .line 472
    .line 473
    iget-object v0, v2, Lbtm;->j:Lmrj;

    .line 474
    .line 475
    iget v0, v0, Lmrj;->d:F

    .line 476
    .line 477
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    if-nez v1, :cond_11

    .line 482
    .line 483
    invoke-virtual {v4}, Lmns;->o()V

    .line 484
    .line 485
    .line 486
    :cond_11
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 487
    .line 488
    move-object v3, v1

    .line 489
    check-cast v3, Lbgj;

    .line 490
    .line 491
    iget v5, v3, Lbgj;->b:I

    .line 492
    .line 493
    const/high16 v6, 0x10000

    .line 494
    .line 495
    or-int/2addr v5, v6

    .line 496
    iput v5, v3, Lbgj;->b:I

    .line 497
    .line 498
    iput v0, v3, Lbgj;->s:F

    .line 499
    .line 500
    iget-object v0, v2, Lbtm;->j:Lmrj;

    .line 501
    .line 502
    iget v0, v0, Lmrj;->e:F

    .line 503
    .line 504
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 505
    .line 506
    .line 507
    move-result v1

    .line 508
    if-nez v1, :cond_12

    .line 509
    .line 510
    invoke-virtual {v4}, Lmns;->o()V

    .line 511
    .line 512
    .line 513
    :cond_12
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 514
    .line 515
    check-cast v1, Lbgj;

    .line 516
    .line 517
    iget v3, v1, Lbgj;->b:I

    .line 518
    .line 519
    const/high16 v5, 0x20000

    .line 520
    .line 521
    or-int/2addr v3, v5

    .line 522
    iput v3, v1, Lbgj;->b:I

    .line 523
    .line 524
    iput v0, v1, Lbgj;->t:F

    .line 525
    .line 526
    iget-object v0, v2, Lbtm;->j:Lmrj;

    .line 527
    .line 528
    iget-object v0, v0, Lmrj;->h:Lmoo;

    .line 529
    .line 530
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    :cond_13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 535
    .line 536
    .line 537
    move-result v1

    .line 538
    if-eqz v1, :cond_1a

    .line 539
    .line 540
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    check-cast v1, Lmrf;

    .line 545
    .line 546
    iget v2, v1, Lmrf;->b:I

    .line 547
    .line 548
    invoke-static {v2}, Lmic;->P(I)I

    .line 549
    .line 550
    .line 551
    move-result v2

    .line 552
    const/4 v3, 0x0

    .line 553
    const-wide/high16 v5, 0x3fe0000000000000L    # 0.5

    .line 554
    .line 555
    if-nez v2, :cond_14

    .line 556
    .line 557
    goto :goto_2

    .line 558
    :cond_14
    if-ne v2, v10, :cond_17

    .line 559
    .line 560
    iget v2, v1, Lmrf;->c:F

    .line 561
    .line 562
    float-to-double v7, v2

    .line 563
    cmpl-double v2, v7, v5

    .line 564
    .line 565
    if-lez v2, :cond_15

    .line 566
    .line 567
    move v2, v9

    .line 568
    goto :goto_1

    .line 569
    :cond_15
    move v2, v3

    .line 570
    :goto_1
    iget-object v7, v4, Lmns;->b:Lmnz;

    .line 571
    .line 572
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 573
    .line 574
    .line 575
    move-result v7

    .line 576
    if-nez v7, :cond_16

    .line 577
    .line 578
    invoke-virtual {v4}, Lmns;->o()V

    .line 579
    .line 580
    .line 581
    :cond_16
    iget-object v7, v4, Lmns;->b:Lmnz;

    .line 582
    .line 583
    check-cast v7, Lbgj;

    .line 584
    .line 585
    iget v8, v7, Lbgj;->b:I

    .line 586
    .line 587
    const/high16 v11, 0x200000

    .line 588
    .line 589
    or-int/2addr v8, v11

    .line 590
    iput v8, v7, Lbgj;->b:I

    .line 591
    .line 592
    iput-boolean v2, v7, Lbgj;->x:Z

    .line 593
    .line 594
    :cond_17
    :goto_2
    iget v2, v1, Lmrf;->b:I

    .line 595
    .line 596
    invoke-static {v2}, Lmic;->P(I)I

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    if-eqz v2, :cond_13

    .line 601
    .line 602
    const/16 v7, 0x9

    .line 603
    .line 604
    if-ne v2, v7, :cond_13

    .line 605
    .line 606
    iget v1, v1, Lmrf;->c:F

    .line 607
    .line 608
    float-to-double v1, v1

    .line 609
    cmpl-double v1, v1, v5

    .line 610
    .line 611
    if-lez v1, :cond_18

    .line 612
    .line 613
    move v3, v9

    .line 614
    :cond_18
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 615
    .line 616
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 617
    .line 618
    .line 619
    move-result v1

    .line 620
    if-nez v1, :cond_19

    .line 621
    .line 622
    invoke-virtual {v4}, Lmns;->o()V

    .line 623
    .line 624
    .line 625
    :cond_19
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 626
    .line 627
    check-cast v1, Lbgj;

    .line 628
    .line 629
    iget v2, v1, Lbgj;->b:I

    .line 630
    .line 631
    const/high16 v5, 0x400000

    .line 632
    .line 633
    or-int/2addr v2, v5

    .line 634
    iput v2, v1, Lbgj;->b:I

    .line 635
    .line 636
    iput-boolean v3, v1, Lbgj;->y:Z

    .line 637
    .line 638
    goto :goto_0

    .line 639
    :cond_1a
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    .line 640
    .line 641
    .line 642
    move-result-object v0

    .line 643
    check-cast v0, Lbgj;

    .line 644
    .line 645
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->f:Lnco;

    .line 646
    .line 647
    invoke-interface {v1}, Lnco;->a()Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    check-cast v1, Legr;

    .line 652
    .line 653
    invoke-interface {v1, v0}, Legr;->d(Lbgj;)V

    .line 654
    .line 655
    .line 656
    sget-object v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 657
    .line 658
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 659
    .line 660
    .line 661
    move-result-object v1

    .line 662
    check-cast v1, Llpe;

    .line 663
    .line 664
    const-string v2, "AttentionCheckService.java"

    .line 665
    .line 666
    const-string v3, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 667
    .line 668
    const-string v4, "reportSuccess"

    .line 669
    .line 670
    const/16 v5, 0x1b9

    .line 671
    .line 672
    invoke-interface {v1, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 673
    .line 674
    .line 675
    move-result-object v1

    .line 676
    move-object v2, v1

    .line 677
    check-cast v2, Llpe;

    .line 678
    .line 679
    iget-wide v3, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->q:J

    .line 680
    .line 681
    iget-wide v5, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->p:J

    .line 682
    .line 683
    sub-long/2addr v3, v5

    .line 684
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 685
    .line 686
    .line 687
    move-result-object v4

    .line 688
    iget v1, v0, Lbgj;->c:I

    .line 689
    .line 690
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 691
    .line 692
    .line 693
    move-result-object v5

    .line 694
    iget v1, v0, Lbgj;->d:I

    .line 695
    .line 696
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 697
    .line 698
    .line 699
    move-result-object v6

    .line 700
    iget v1, v0, Lbgj;->g:I

    .line 701
    .line 702
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 703
    .line 704
    .line 705
    move-result-object v7

    .line 706
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 707
    .line 708
    .line 709
    move-result-object v8

    .line 710
    iget p2, v0, Lbgj;->t:F

    .line 711
    .line 712
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 713
    .line 714
    .line 715
    move-result-object v9

    .line 716
    iget p2, v0, Lbgj;->r:F

    .line 717
    .line 718
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 719
    .line 720
    .line 721
    move-result-object v10

    .line 722
    iget p2, v0, Lbgj;->s:F

    .line 723
    .line 724
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 725
    .line 726
    .line 727
    move-result-object v11

    .line 728
    const-string v3, "completed in %s ms using %s frames; %s frames had face detected, %s frames had gaze detected, %s frames had gaze on screen.\nLast face: yaw=%.1f, tilt=%.1f, roll=%.1f"

    .line 729
    .line 730
    invoke-interface/range {v2 .. v11}, Llpe;->P(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 731
    .line 732
    .line 733
    iget p2, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->r:I

    .line 734
    .line 735
    iget-wide v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->q:J

    .line 736
    .line 737
    invoke-virtual {p1, p2, v0, v1}, Lbdy;->b(IJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 738
    .line 739
    .line 740
    monitor-exit p0

    .line 741
    return-void

    .line 742
    :catchall_0
    move-exception p1

    .line 743
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 744
    throw p1
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->A:Lbty;

    .line 2
    .line 3
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->k:Leqg;

    .line 2
    .line 3
    const-string v1, "AttentionCheckService"

    .line 4
    .line 5
    const-string v2, "onConfigurationChanged"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbtk;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lbtk;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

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

.method public final onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Lbtt;->onCreate()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->k:Leqg;

    .line 5
    .line 6
    const-string v1, "AttentionCheckService"

    .line 7
    .line 8
    const-string v2, "onCreate"

    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    new-instance v1, Lbti;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lbti;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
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
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->k:Leqg;

    .line 2
    .line 3
    const-string v1, "AttentionCheckService"

    .line 4
    .line 5
    const-string v2, "onDestroy"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbtj;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v1, p0, v2}, Lbtj;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    invoke-super {p0}, Lbtt;->onDestroy()V

    .line 20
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
