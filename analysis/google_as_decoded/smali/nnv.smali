.class final Lnnv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnxh;
.implements Lnpn;


# static fields
.field public static final a:Ljava/util/logging/Logger;

.field static final b:Z


# instance fields
.field public final c:I

.field public final d:Z

.field public e:Lnxi;

.field public f:Lnfs;

.field public g:Lnts;

.field public final h:J

.field public i:Z

.field public final j:Ljava/util/Set;

.field public k:Ljava/util/List;

.field public final l:Ljava/lang/Thread$UncaughtExceptionHandler;

.field public final m:Lnro;

.field private final n:Lnho;

.field private final o:Ljava/net/SocketAddress;

.field private final p:Ljava/lang/String;

.field private final q:Ljava/lang/String;

.field private r:I

.field private s:Lnud;

.field private t:Ljava/util/concurrent/ScheduledExecutorService;

.field private u:Z

.field private v:Lnkf;

.field private w:Lnfs;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lnnv;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lnnv;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    const-string v0, "GRPC_EXPERIMENTAL_SUPPORT_TRACING_MESSAGE_SIZES"

    .line 14
    .line 15
    invoke-static {v0}, Lnrh;->i(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sput-boolean v0, Lnnv;->b:Z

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

.method public constructor <init>(Ljava/net/SocketAddress;Ljava/lang/String;Lnfs;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/IdentityHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lnnv;->j:Ljava/util/Set;

    .line 14
    .line 15
    new-instance v0, Lnnl;

    .line 16
    .line 17
    invoke-direct {v0}, Lnnl;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lnnv;->l:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 21
    .line 22
    new-instance v0, Lnnm;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lnnm;-><init>(Lnnv;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lnnv;->m:Lnro;

    .line 28
    .line 29
    iput-object p1, p0, Lnnv;->o:Ljava/net/SocketAddress;

    .line 30
    .line 31
    const v0, 0x7fffffff

    .line 32
    .line 33
    .line 34
    iput v0, p0, Lnnv;->c:I

    .line 35
    .line 36
    iput-object p2, p0, Lnnv;->p:Ljava/lang/String;

    .line 37
    .line 38
    const-string p2, "inprocess"

    .line 39
    .line 40
    invoke-static {p2}, Lnrh;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iput-object p2, p0, Lnnv;->q:Ljava/lang/String;

    .line 45
    .line 46
    const-string p2, "eagAttrs"

    .line 47
    .line 48
    invoke-static {p3, p2}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    sget-object p2, Lnfs;->a:Lnfs;

    .line 52
    .line 53
    new-instance p2, Lnfq;

    .line 54
    .line 55
    sget-object v0, Lnfs;->a:Lnfs;

    .line 56
    .line 57
    invoke-direct {p2, v0}, Lnfq;-><init>(Lnfs;)V

    .line 58
    .line 59
    .line 60
    sget-object v0, Lnra;->a:Lnfr;

    .line 61
    .line 62
    sget-object v1, Lnjt;->c:Lnjt;

    .line 63
    .line 64
    invoke-virtual {p2, v0, v1}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    sget-object v0, Lnra;->b:Lnfr;

    .line 68
    .line 69
    invoke-virtual {p2, v0, p3}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sget-object p3, Lnhe;->a:Lnfr;

    .line 73
    .line 74
    invoke-virtual {p2, p3, p1}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    sget-object p3, Lnhe;->b:Lnfr;

    .line 78
    .line 79
    invoke-virtual {p2, p3, p1}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Lnfq;->a()Lnfs;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    iput-object p2, p0, Lnnv;->w:Lnfs;

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {p2, p1}, Lnho;->a(Ljava/lang/Class;Ljava/lang/String;)Lnho;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iput-object p1, p0, Lnnv;->n:Lnho;

    .line 101
    .line 102
    iput-boolean p4, p0, Lnnv;->d:Z

    .line 103
    .line 104
    const-wide/16 p1, -0x1

    .line 105
    .line 106
    iput-wide p1, p0, Lnnv;->h:J

    .line 107
    .line 108
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public static a(Lniy;)I
    .locals 5

    .line 1
    sget-object v0, Lnhq;->a:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p0}, Lniy;->i()[[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x0

    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    :goto_0
    array-length v3, p0

    .line 11
    if-ge v0, v3, :cond_0

    .line 12
    .line 13
    aget-object v3, p0, v0

    .line 14
    .line 15
    array-length v3, v3

    .line 16
    add-int/lit8 v3, v3, 0x20

    .line 17
    .line 18
    add-int/lit8 v4, v0, 0x1

    .line 19
    .line 20
    aget-object v4, p0, v4

    .line 21
    .line 22
    array-length v4, v4

    .line 23
    add-int/2addr v3, v4

    .line 24
    int-to-long v3, v3

    .line 25
    add-long/2addr v1, v3

    .line 26
    add-int/lit8 v0, v0, 0x2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-wide/32 v3, 0x7fffffff

    .line 30
    .line 31
    .line 32
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    long-to-int p0, v0

    .line 37
    return p0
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
.end method

.method public static e(Lnkf;Z)Lnkf;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    iget-object v0, p0, Lnkf;->o:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lnkf;->n:Lnkc;

    .line 8
    .line 9
    iget v1, v1, Lnkc;->r:I

    .line 10
    .line 11
    invoke-static {v1}, Lnkf;->c(I)Lnkf;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, v0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, Lnkf;->p:Ljava/lang/Throwable;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_1
    return-object v0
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
.method public final declared-synchronized b(Lnjc;Lniy;Lnfw;[Lngc;)Lnpb;
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p4}, Lnxr;->b([Lngc;)Lnxr;

    .line 3
    .line 4
    .line 5
    move-result-object v6

    .line 6
    iget-object p4, p0, Lnnv;->v:Lnkf;

    .line 7
    .line 8
    if-eqz p4, :cond_0

    .line 9
    .line 10
    new-instance p1, Lnnn;

    .line 11
    .line 12
    invoke-direct {p1, v6, p4}, Lnnn;-><init>(Lnxr;Lnkf;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-object p1

    .line 17
    :cond_0
    :try_start_1
    iget-object p4, p0, Lnnv;->q:Ljava/lang/String;

    .line 18
    .line 19
    sget-object v0, Lnrh;->j:Lniu;

    .line 20
    .line 21
    invoke-virtual {p2, v0, p4}, Lniy;->f(Lniu;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget p4, p0, Lnnv;->r:I

    .line 25
    .line 26
    const v0, 0x7fffffff

    .line 27
    .line 28
    .line 29
    if-eq p4, v0, :cond_1

    .line 30
    .line 31
    invoke-static {p2}, Lnnv;->a(Lniy;)I

    .line 32
    .line 33
    .line 34
    move-result p4

    .line 35
    iget v0, p0, Lnnv;->r:I

    .line 36
    .line 37
    if-le p4, v0, :cond_1

    .line 38
    .line 39
    sget-object p1, Lnkf;->g:Lnkf;

    .line 40
    .line 41
    sget-object p2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 42
    .line 43
    iget p3, p0, Lnnv;->r:I

    .line 44
    .line 45
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p4

    .line 53
    filled-new-array {p3, p4}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    const-string p4, "Request metadata larger than %d: %d"

    .line 58
    .line 59
    invoke-static {p2, p4, p3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, p2}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance p2, Lnnn;

    .line 68
    .line 69
    invoke-direct {p2, v6, p1}, Lnnn;-><init>(Lnxr;Lnkf;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-object p2

    .line 74
    :cond_1
    :try_start_2
    iget-object v5, p0, Lnnv;->p:Ljava/lang/String;

    .line 75
    .line 76
    new-instance p4, Lnnt;

    .line 77
    .line 78
    move-object v0, p4

    .line 79
    move-object v1, p0

    .line 80
    move-object v2, p1

    .line 81
    move-object v3, p2

    .line 82
    move-object v4, p3

    .line 83
    invoke-direct/range {v0 .. v6}, Lnnt;-><init>(Lnnv;Lnjc;Lniy;Lnfw;Ljava/lang/String;Lnxr;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p4, Lnnt;->a:Lnnq;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    .line 88
    monitor-exit p0

    .line 89
    return-object p1

    .line 90
    :catchall_0
    move-exception p1

    .line 91
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 92
    throw p1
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final c()Lnho;
    .locals 0

    .line 1
    iget-object p0, p0, Lnnv;->n:Lnho;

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
.end method

.method public final declared-synchronized d(Lnts;)Ljava/lang/Runnable;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lnnv;->g:Lnts;

    .line 3
    .line 4
    sget p1, Lnnh;->c:I

    .line 5
    .line 6
    iget-object p1, p0, Lnnv;->o:Ljava/net/SocketAddress;

    .line 7
    .line 8
    instance-of v0, p1, Lnnd;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p1, Lnnd;

    .line 14
    .line 15
    invoke-virtual {p1}, Lnnd;->a()Lnnh;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of v0, p1, Lnnk;

    .line 21
    .line 22
    if-nez v0, :cond_3

    .line 23
    .line 24
    move-object p1, v1

    .line 25
    :goto_0
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const v0, 0x7fffffff

    .line 28
    .line 29
    .line 30
    iput v0, p0, Lnnv;->r:I

    .line 31
    .line 32
    iget-object v0, p1, Lnnh;->b:Lnud;

    .line 33
    .line 34
    iput-object v0, p0, Lnnv;->s:Lnud;

    .line 35
    .line 36
    invoke-interface {v0}, Lnud;->a()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/util/concurrent/ScheduledExecutorService;

    .line 41
    .line 42
    iput-object v0, p0, Lnnv;->t:Ljava/util/concurrent/ScheduledExecutorService;

    .line 43
    .line 44
    iget-object v0, p1, Lnnh;->a:Ljava/util/List;

    .line 45
    .line 46
    iput-object v0, p0, Lnnv;->k:Ljava/util/List;

    .line 47
    .line 48
    invoke-virtual {p1, p0}, Lnnh;->a(Lnnv;)Lnxi;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lnnv;->e:Lnxi;

    .line 53
    .line 54
    :cond_1
    iget-object p1, p0, Lnnv;->e:Lnxi;

    .line 55
    .line 56
    if-nez p1, :cond_2

    .line 57
    .line 58
    iget-object p1, p0, Lnnv;->o:Ljava/net/SocketAddress;

    .line 59
    .line 60
    sget-object v0, Lnkf;->k:Lnkf;

    .line 61
    .line 62
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const-string v1, "Could not find server: "

    .line 71
    .line 72
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {v0, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Lnnv;->v:Lnkf;

    .line 81
    .line 82
    new-instance v0, Lnno;

    .line 83
    .line 84
    const/4 v1, 0x1

    .line 85
    invoke-direct {v0, p0, p1, v1}, Lnno;-><init>(Lnnv;Lnkf;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    monitor-exit p0

    .line 89
    return-object v0

    .line 90
    :cond_2
    :try_start_1
    sget-object p1, Lnfs;->a:Lnfs;

    .line 91
    .line 92
    new-instance p1, Lnfq;

    .line 93
    .line 94
    sget-object v0, Lnfs;->a:Lnfs;

    .line 95
    .line 96
    invoke-direct {p1, v0}, Lnfq;-><init>(Lnfs;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lnnv;->o:Ljava/net/SocketAddress;

    .line 100
    .line 101
    sget-object v2, Lnhe;->a:Lnfr;

    .line 102
    .line 103
    invoke-virtual {p1, v2, v0}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lnnv;->o:Ljava/net/SocketAddress;

    .line 107
    .line 108
    sget-object v2, Lnhe;->b:Lnfr;

    .line 109
    .line 110
    invoke-virtual {p1, v2, v0}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Lnfq;->a()Lnfs;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iget-object v0, p0, Lnnv;->e:Lnxi;

    .line 118
    .line 119
    invoke-interface {v0}, Lnxi;->c()V

    .line 120
    .line 121
    .line 122
    iput-object p1, p0, Lnnv;->f:Lnfs;

    .line 123
    .line 124
    iget-object p1, p0, Lnnv;->g:Lnts;

    .line 125
    .line 126
    iget-object v0, p0, Lnnv;->w:Lnfs;

    .line 127
    .line 128
    invoke-interface {p1}, Lnts;->e()V

    .line 129
    .line 130
    .line 131
    iput-object v0, p0, Lnnv;->w:Lnfs;

    .line 132
    .line 133
    iget-object p1, p0, Lnnv;->g:Lnts;

    .line 134
    .line 135
    invoke-interface {p1}, Lnts;->b()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 136
    .line 137
    .line 138
    monitor-exit p0

    .line 139
    return-object v1

    .line 140
    :cond_3
    :try_start_2
    check-cast p1, Lnnk;

    .line 141
    .line 142
    throw v1

    .line 143
    :catchall_0
    move-exception p1

    .line 144
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 145
    throw p1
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

.method public final declared-synchronized f()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lnkf;->k:Lnkf;

    .line 3
    .line 4
    const-string v1, "InProcessTransport shutdown by the server-side"

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lnnv;->o(Lnkf;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw v0
    .line 18
.end method

.method public final declared-synchronized g(Lnkf;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lnnv;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :try_start_1
    iput-boolean v0, p0, Lnnv;->i:Z

    .line 10
    .line 11
    iget-object v0, p0, Lnnv;->g:Lnts;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lnts;->c(Lnkf;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 20
    throw p1
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final declared-synchronized h()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lnnv;->u:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lnnv;->u:Z

    .line 9
    .line 10
    iget-object v0, p0, Lnnv;->t:Ljava/util/concurrent/ScheduledExecutorService;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lnnv;->s:Lnud;

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lnud;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lnnv;->t:Ljava/util/concurrent/ScheduledExecutorService;

    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lnnv;->g:Lnts;

    .line 23
    .line 24
    invoke-interface {v0}, Lnts;->d()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lnnv;->e:Lnxi;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-interface {v0}, Lnxi;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :cond_2
    :goto_0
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

.method public final declared-synchronized o(Lnkf;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lnnv;->i:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iput-object p1, p0, Lnnv;->v:Lnkf;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lnnv;->g(Lnkf;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lnnv;->j:Ljava/util/Set;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lnnv;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :cond_1
    :goto_0
    monitor-exit p0

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw p1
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
.end method

.method public final p(Lnkf;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lnnv;->o(Lnkf;)V

    .line 3
    .line 4
    .line 5
    iget-boolean v0, p0, Lnnv;->u:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    iget-object v1, p0, Lnnv;->j:Ljava/util/Set;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    const/4 v1, 0x0

    .line 24
    :goto_0
    if-ge v1, p0, :cond_1

    .line 25
    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lnnt;

    .line 31
    .line 32
    iget-object v2, v2, Lnnt;->a:Lnnq;

    .line 33
    .line 34
    invoke-virtual {v2, p1}, Lnnq;->c(Lnkf;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-void

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p1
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
.end method

.method public final r()Ljava/util/concurrent/ScheduledExecutorService;
    .locals 0

    .line 1
    iget-object p0, p0, Lnnv;->t:Ljava/util/concurrent/ScheduledExecutorService;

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
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p0}, Lhgz;->aA(Ljava/lang/Object;)Lkzh;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lnnv;->n:Lnho;

    .line 6
    .line 7
    const-string v2, "logId"

    .line 8
    .line 9
    iget-wide v3, v1, Lnho;->a:J

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, v4}, Lkzh;->f(Ljava/lang/String;J)V

    .line 12
    .line 13
    .line 14
    const-string v1, "address"

    .line 15
    .line 16
    iget-object p0, p0, Lnnv;->o:Ljava/net/SocketAddress;

    .line 17
    .line 18
    invoke-virtual {v0, v1, p0}, Lkzh;->b(Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lkzh;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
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
