.class public final Ldwy;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;

.field private static final b:Ljava/util/concurrent/Executor;

.field private static final c:Lndp;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lfkx;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldwy;->a:Llph;

    .line 4
    .line 5
    new-instance v0, Lndp;

    .line 6
    .line 7
    invoke-direct {v0}, Lndp;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Ldwy;->c:Lndp;

    .line 11
    .line 12
    new-instance v0, Lnhh;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1, v1}, Lnhh;-><init>([B[B)V

    .line 16
    .line 17
    .line 18
    const-string v1, "aiai-bounded-exs-%d"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lnhh;->h(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x5

    .line 24
    invoke-virtual {v0, v1}, Lnhh;->i(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Ldwy;->b:Ljava/util/concurrent/Executor;

    .line 36
    .line 37
    return-void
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

.method public static a(Ljava/lang/String;I)Lmar;
    .locals 3

    .line 1
    new-instance v0, Lduq;

    .line 2
    .line 3
    new-instance v1, Lnhh;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2, v2}, Lnhh;-><init>([B[B)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Ldvo;

    .line 10
    .line 11
    invoke-direct {v2, p0, p1}, Ldvo;-><init>(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    iput-object v2, v1, Lnhh;->c:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v1, p0}, Lnhh;->h(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Lnhh;->i(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Lduq;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, p0}, Ldwy;->j(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/String;)Lmar;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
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

.method public static b(Ljava/lang/Runnable;Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    instance-of v0, p0, Ljava/util/concurrent/Future;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Ljava/util/concurrent/Future;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {p0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception p0

    .line 20
    invoke-virtual {p0}, Ljava/util/concurrent/ExecutionException;->getCause()Ljava/lang/Throwable;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :catch_1
    :cond_0
    :goto_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    sget-object p0, Ldwy;->a:Llph;

    .line 27
    .line 28
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Llpe;

    .line 33
    .line 34
    invoke-interface {p0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Llpe;

    .line 39
    .line 40
    const-string p1, "onAfterExecute"

    .line 41
    .line 42
    const/16 v0, 0x27c

    .line 43
    .line 44
    const-string v1, "com/google/android/apps/miphone/aiai/common/AiAiExecutors"

    .line 45
    .line 46
    const-string v2, "AiAiExecutors.java"

    .line 47
    .line 48
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Llpe;

    .line 53
    .line 54
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v0, "Uncaught exception from thread %s"

    .line 63
    .line 64
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    return-void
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

.method public static c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ldvn;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, p2, v1}, Ldvn;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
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

.method public static d(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    const-string v0, "autofill"

    .line 2
    .line 3
    invoke-static {p1, p0, v0}, Ldwy;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;Ljava/lang/String;)V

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

.method public static e(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    sget-object v0, Ldvz;->a:Lmar;

    .line 2
    .line 3
    const-string v1, "minPriorityShared"

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Ldwy;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;Ljava/lang/String;)V

    .line 6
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

.method public static f(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    sget-object v0, Ldwa;->a:Lmar;

    .line 2
    .line 3
    const-string v1, "normPriorityShared"

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Ldwy;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;Ljava/lang/String;)V

    .line 6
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

.method public static g(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    sget-object v0, Ldwj;->a:Lmar;

    .line 2
    .line 3
    const-string v1, "screenContent"

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Ldwy;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;Ljava/lang/String;)V

    .line 6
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

.method public static h(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    sget-object v0, Ldwr;->a:Lmar;

    .line 2
    .line 3
    const-string v1, "textclassifier"

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Ldwy;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;Ljava/lang/String;)V

    .line 6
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

.method public static i(Ljava/lang/String;II)Lmar;
    .locals 3

    .line 1
    new-instance v0, Ldur;

    .line 2
    .line 3
    new-instance v1, Lnhh;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2, v2}, Lnhh;-><init>([B[B)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Ldvo;

    .line 10
    .line 11
    invoke-direct {v2, p0, p1}, Ldvo;-><init>(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    iput-object v2, v1, Lnhh;->c:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v1, p0}, Lnhh;->h(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Lnhh;->i(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p2, p1}, Ldur;-><init>(ILjava/util/concurrent/ThreadFactory;)V

    .line 27
    .line 28
    .line 29
    const-wide/16 p1, 0x3c

    .line 30
    .line 31
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 32
    .line 33
    invoke-virtual {v0, p1, p2, v1}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;->setKeepAliveTime(JLjava/util/concurrent/TimeUnit;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;->allowCoreThreadTimeOut(Z)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0, p0}, Ldwy;->j(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/String;)Lmar;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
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

.method private static j(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/String;)Lmar;
    .locals 4

    .line 1
    invoke-static {p0}, Lmgb;->C(Ljava/util/concurrent/ScheduledExecutorService;)Lmar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Ldwy;->c:Lndp;

    .line 6
    .line 7
    iget-object v0, v0, Lndp;->a:Ljava/lang/Object;

    .line 8
    .line 9
    new-instance v0, Leeg;

    .line 10
    .line 11
    new-instance v1, Leeo;

    .line 12
    .line 13
    sget-object v2, Ldwy;->b:Ljava/util/concurrent/Executor;

    .line 14
    .line 15
    sget-object v3, Lees;->a:Lees;

    .line 16
    .line 17
    invoke-direct {v1, v2, v3, p1}, Leeo;-><init>(Ljava/util/concurrent/Executor;Lhdy;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, p0, v1}, Leeg;-><init>(Lmar;Leem;)V

    .line 21
    .line 22
    .line 23
    return-object v0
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
