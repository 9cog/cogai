.class final Lcwj;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lcji;

.field public final c:Ljava/lang/Object;

.field public d:Lcud;

.field public final e:Lcwh;

.field public volatile f:Z

.field public volatile g:Z

.field public final h:Lchx;

.field public final i:Lchx;

.field public final j:Lchx;

.field public k:Ljava/util/Locale;

.field private final l:Lmar;

.field private final m:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcwj;->a:Llph;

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

.method public constructor <init>(Lcji;Lmar;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcwj;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/Object;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcwj;->c:Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lcwj;->f:Z

    .line 21
    .line 22
    iput-boolean v1, p0, Lcwj;->g:Z

    .line 23
    .line 24
    new-instance v2, Lchx;

    .line 25
    .line 26
    const/16 v3, 0x3c

    .line 27
    .line 28
    invoke-direct {v2, v3}, Lchx;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lcwj;->h:Lchx;

    .line 32
    .line 33
    new-instance v2, Lchx;

    .line 34
    .line 35
    const/4 v3, 0x5

    .line 36
    invoke-direct {v2, v3}, Lchx;-><init>(I)V

    .line 37
    .line 38
    .line 39
    iput-object v2, p0, Lcwj;->i:Lchx;

    .line 40
    .line 41
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 42
    .line 43
    iput-object v2, p0, Lcwj;->k:Ljava/util/Locale;

    .line 44
    .line 45
    iput-object p1, p0, Lcwj;->b:Lcji;

    .line 46
    .line 47
    iput-object p2, p0, Lcwj;->l:Lmar;

    .line 48
    .line 49
    new-instance v6, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 50
    .line 51
    invoke-direct {v6, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 52
    .line 53
    .line 54
    new-instance v10, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 55
    .line 56
    invoke-direct {v10, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 57
    .line 58
    .line 59
    new-instance v5, Ljava/util/concurrent/atomic/AtomicReference;

    .line 60
    .line 61
    const/4 p2, 0x0

    .line 62
    invoke-direct {v5, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance v9, Ljava/util/concurrent/atomic/AtomicReference;

    .line 66
    .line 67
    invoke-direct {v9, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    sget-object v4, Lcwi;->a:Lcwi;

    .line 71
    .line 72
    if-eqz v4, :cond_1

    .line 73
    .line 74
    invoke-interface {p1}, Lcji;->k()I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    sget-object v8, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 79
    .line 80
    if-eqz v8, :cond_0

    .line 81
    .line 82
    new-instance p2, Lcwh;

    .line 83
    .line 84
    move-object v3, p2

    .line 85
    invoke-direct/range {v3 .. v10}, Lcwh;-><init>(Lcwi;Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicBoolean;ILjava/util/concurrent/TimeUnit;Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 86
    .line 87
    .line 88
    iput-object p2, p0, Lcwj;->e:Lcwh;

    .line 89
    .line 90
    new-instance p2, Lchx;

    .line 91
    .line 92
    invoke-interface {p1}, Lcji;->j()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-direct {p2, p1}, Lchx;-><init>(I)V

    .line 97
    .line 98
    .line 99
    iput-object p2, p0, Lcwj;->j:Lchx;

    .line 100
    .line 101
    return-void

    .line 102
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 103
    .line 104
    const-string p1, "Null timeoutIntervalUnit"

    .line 105
    .line 106
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p0

    .line 110
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 111
    .line 112
    const-string p1, "Null controllerType"

    .line 113
    .line 114
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p0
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

.method private final e(Lcwh;)V
    .locals 6

    .line 1
    iget-object v0, p1, Lcwh;->a:Lcwi;

    .line 2
    .line 3
    sget-object v1, Lcwi;->a:Lcwi;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iput-boolean v2, p0, Lcwj;->f:Z

    .line 9
    .line 10
    :cond_0
    iget-object p0, p1, Lcwh;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lmap;

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    sget-object v0, Lcwj;->a:Llph;

    .line 22
    .line 23
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llpe;

    .line 28
    .line 29
    const-string v1, "cancelRestart"

    .line 30
    .line 31
    const/16 v3, 0x12d

    .line 32
    .line 33
    const-string v4, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine"

    .line 34
    .line 35
    const-string v5, "CaptionsModelsStateMachine.java"

    .line 36
    .line 37
    invoke-interface {v0, v4, v1, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Llpe;

    .line 42
    .line 43
    iget-object p1, p1, Lcwh;->a:Lcwi;

    .line 44
    .line 45
    const-string v1, "Canceling scheduled %s restart"

    .line 46
    .line 47
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p0, v2}, Lmap;->cancel(Z)Z

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void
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

.method private static f(Lcud;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcud;->a()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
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

.method private static g(Lcud;Ljava/util/Locale;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcud;->b(Ljava/util/Locale;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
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

.method private final h(Lcwh;)V
    .locals 11

    .line 1
    iget v6, p1, Lcwh;->d:I

    .line 2
    .line 3
    if-gtz v6, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Lcwj;->e(Lcwh;)V

    .line 7
    .line 8
    .line 9
    iget-object v7, p1, Lcwh;->e:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    iget-object v2, p1, Lcwh;->a:Lcwi;

    .line 12
    .line 13
    iget-object v8, p1, Lcwh;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    iget-object v9, p0, Lcwj;->l:Lmar;

    .line 16
    .line 17
    new-instance v10, Lcwg;

    .line 18
    .line 19
    move-object v0, v10

    .line 20
    move-object v1, p0

    .line 21
    move v3, v6

    .line 22
    move-object v4, v7

    .line 23
    move-object v5, p1

    .line 24
    invoke-direct/range {v0 .. v5}, Lcwg;-><init>(Lcwj;Lcwi;ILjava/util/concurrent/TimeUnit;Lcwh;)V

    .line 25
    .line 26
    .line 27
    int-to-long v0, v6

    .line 28
    invoke-interface {v9, v10, v0, v1, v7}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v8, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p1, Lcwh;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    invoke-direct {p0, p1}, Lcwj;->e(Lcwh;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    return-void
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
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcwj;->e:Lcwh;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcwj;->e(Lcwh;)V

    .line 4
    .line 5
    .line 6
    return-void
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
    .locals 4

    .line 1
    iget-object v0, p0, Lcwj;->j:Lchx;

    .line 2
    .line 3
    invoke-virtual {v0}, Lchx;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcwj;->c:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcwj;->e:Lcwh;

    .line 10
    .line 11
    iget-object v1, v1, Lcwh;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lcwj;->e:Lcwh;

    .line 21
    .line 22
    iget-object v1, v1, Lcwh;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {v1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lcwj;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    iget-object v1, p0, Lcwj;->d:Lcud;

    .line 40
    .line 41
    iget-object v3, p0, Lcwj;->k:Ljava/util/Locale;

    .line 42
    .line 43
    invoke-static {v1, v3}, Lcwj;->g(Lcud;Ljava/util/Locale;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    invoke-virtual {p0}, Lcwj;->a()V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lcwj;->e:Lcwh;

    .line 50
    .line 51
    iget-object v1, v1, Lcwh;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Lcud;

    .line 58
    .line 59
    invoke-static {v1}, Lcwj;->f(Lcud;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    iput-boolean v2, p0, Lcwj;->g:Z

    .line 64
    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    throw p0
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

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcwj;->c:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcwj;->e:Lcwh;

    .line 5
    .line 6
    iget-object v1, v1, Lcwh;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcwj;->e:Lcwh;

    .line 15
    .line 16
    iget-object v1, v1, Lcwh;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, Lcwj;->e:Lcwh;

    .line 26
    .line 27
    iget-object v1, v1, Lcwh;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcud;

    .line 34
    .line 35
    iget-object v2, p0, Lcwj;->k:Ljava/util/Locale;

    .line 36
    .line 37
    invoke-static {v1, v2}, Lcwj;->g(Lcud;Ljava/util/Locale;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcwj;->e:Lcwh;

    .line 41
    .line 42
    invoke-direct {p0, v1}, Lcwj;->h(Lcwh;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    monitor-exit v0

    .line 46
    return-void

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

.method public final d(Lcwh;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcwj;->c:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p1, Lcwh;->a:Lcwi;

    .line 5
    .line 6
    sget-object v2, Lcwi;->a:Lcwi;

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput-boolean v2, p0, Lcwj;->f:Z

    .line 12
    .line 13
    :cond_0
    iget-object v2, p1, Lcwh;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcud;

    .line 20
    .line 21
    iget-object v3, p1, Lcwh;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {v2}, Lcwj;->f(Lcud;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcwj;->k:Ljava/util/Locale;

    .line 36
    .line 37
    invoke-static {v2, v1}, Lcwj;->g(Lcud;Ljava/util/Locale;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0, p1}, Lcwj;->h(Lcwh;)V

    .line 41
    .line 42
    .line 43
    monitor-exit v0

    .line 44
    return-void

    .line 45
    :cond_2
    :goto_0
    sget-object p0, Lcwj;->a:Llph;

    .line 46
    .line 47
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Llpe;

    .line 52
    .line 53
    const-string p1, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine"

    .line 54
    .line 55
    const-string v2, "restartIfLoaded"

    .line 56
    .line 57
    const-string v3, "CaptionsModelsStateMachine.java"

    .line 58
    .line 59
    const/16 v4, 0x142

    .line 60
    .line 61
    invoke-interface {p0, p1, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Llpe;

    .line 66
    .line 67
    const-string p1, "restartIfLoaded(): %s not loaded, no need to restart"

    .line 68
    .line 69
    invoke-interface {p0, p1, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    monitor-exit v0

    .line 73
    return-void

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    throw p0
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
.end method
