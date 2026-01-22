.class public final Lhfp;
.super Ljava/net/HttpURLConnection;
.source "PG"


# static fields
.field public static final a:Llob;

.field private static final h:Llhz;


# instance fields
.field public final b:Ljava/util/concurrent/atomic/AtomicReference;

.field public volatile c:Lhfe;

.field public volatile d:Ljava/io/OutputStream;

.field public volatile e:[Landroid/os/ParcelFileDescriptor;

.field public final f:Ljava/util/concurrent/CountDownLatch;

.field public final g:Ljava/util/concurrent/CountDownLatch;

.field private final i:Lhdy;

.field private final j:Lhfi;

.field private volatile k:Ljava/io/InputStream;

.field private l:Lman;

.field private final m:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lhfp;->a:Llob;

    .line 8
    .line 9
    new-instance v0, Llmy;

    .line 10
    .line 11
    const-string v1, "content-length"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lhfp;->h:Llhz;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Lhfi;Ljava/net/URL;Lhdy;)V
    .locals 1

    .line 1
    invoke-direct {p0, p2}, Ljava/net/HttpURLConnection;-><init>(Ljava/net/URL;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lhfp;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lhfp;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    new-instance p2, Ljava/util/concurrent/CountDownLatch;

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-direct {p2, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lhfp;->f:Ljava/util/concurrent/CountDownLatch;

    .line 26
    .line 27
    new-instance p2, Ljava/util/concurrent/CountDownLatch;

    .line 28
    .line 29
    invoke-direct {p2, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, Lhfp;->g:Ljava/util/concurrent/CountDownLatch;

    .line 33
    .line 34
    iput-object p1, p0, Lhfp;->j:Lhfi;

    .line 35
    .line 36
    iput-object p3, p0, Lhfp;->i:Lhdy;

    .line 37
    .line 38
    return-void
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

.method public static synthetic a(Lhfp;)Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lhfp;->url:Ljava/net/URL;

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

.method public static synthetic b(Lhfp;)Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lhfp;->url:Ljava/net/URL;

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

.method public static synthetic c(Lhfp;)Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lhfp;->url:Ljava/net/URL;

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

.method static synthetic d(Lhfp;)Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lhfp;->url:Ljava/net/URL;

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

.method static synthetic e(Lhfp;)Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lhfp;->url:Ljava/net/URL;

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

.method static synthetic f(Lhfp;)Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lhfp;->url:Ljava/net/URL;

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


# virtual methods
.method public final declared-synchronized connect()V
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lhfp;->a:Llob;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llnz;

    .line 9
    .line 10
    const-string v1, "AstreaHttpConnection.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection"

    .line 13
    .line 14
    const-string v3, "connect"

    .line 15
    .line 16
    const/16 v4, 0x80

    .line 17
    .line 18
    invoke-interface {v0, v2, v3, v4, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llnz;

    .line 23
    .line 24
    const-string v1, "AstreaHttpConnection#connect"

    .line 25
    .line 26
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lhfp;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_d

    .line 36
    .line 37
    sget-object v0, Lhey;->a:Lhey;

    .line 38
    .line 39
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0}, Lhfp;->getURL()Ljava/net/URL;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 52
    .line 53
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_0

    .line 58
    .line 59
    invoke-virtual {v0}, Lmns;->o()V

    .line 60
    .line 61
    .line 62
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 63
    .line 64
    check-cast v2, Lhey;

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iget v3, v2, Lhey;->b:I

    .line 70
    .line 71
    const/4 v4, 0x1

    .line 72
    or-int/2addr v3, v4

    .line 73
    iput v3, v2, Lhey;->b:I

    .line 74
    .line 75
    iput-object v1, v2, Lhey;->c:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p0}, Lhfp;->getRequestProperties()Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_6

    .line 94
    .line 95
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Ljava/util/Map$Entry;

    .line 100
    .line 101
    sget-object v3, Lhfa;->a:Lhfa;

    .line 102
    .line 103
    invoke-virtual {v3}, Lmnz;->createBuilder()Lmns;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Ljava/lang/String;

    .line 112
    .line 113
    iget-object v6, v3, Lmns;->b:Lmnz;

    .line 114
    .line 115
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    if-nez v6, :cond_1

    .line 120
    .line 121
    invoke-virtual {v3}, Lmns;->o()V

    .line 122
    .line 123
    .line 124
    :cond_1
    iget-object v6, v3, Lmns;->b:Lmnz;

    .line 125
    .line 126
    check-cast v6, Lhfa;

    .line 127
    .line 128
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    iget v7, v6, Lhfa;->b:I

    .line 132
    .line 133
    or-int/2addr v7, v4

    .line 134
    iput v7, v6, Lhfa;->b:I

    .line 135
    .line 136
    iput-object v5, v6, Lhfa;->c:Ljava/lang/String;

    .line 137
    .line 138
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    check-cast v2, Ljava/lang/Iterable;

    .line 143
    .line 144
    iget-object v5, v3, Lmns;->b:Lmnz;

    .line 145
    .line 146
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-nez v5, :cond_2

    .line 151
    .line 152
    invoke-virtual {v3}, Lmns;->o()V

    .line 153
    .line 154
    .line 155
    :cond_2
    iget-object v5, v3, Lmns;->b:Lmnz;

    .line 156
    .line 157
    check-cast v5, Lhfa;

    .line 158
    .line 159
    iget-object v6, v5, Lhfa;->d:Lmoo;

    .line 160
    .line 161
    invoke-interface {v6}, Lmoo;->c()Z

    .line 162
    .line 163
    .line 164
    move-result v7

    .line 165
    if-nez v7, :cond_3

    .line 166
    .line 167
    invoke-static {v6}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    iput-object v6, v5, Lhfa;->d:Lmoo;

    .line 172
    .line 173
    :cond_3
    iget-object v5, v5, Lhfa;->d:Lmoo;

    .line 174
    .line 175
    invoke-static {v2, v5}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3}, Lmns;->j()Lmnz;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    check-cast v2, Lhfa;

    .line 183
    .line 184
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 185
    .line 186
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-nez v3, :cond_4

    .line 191
    .line 192
    invoke-virtual {v0}, Lmns;->o()V

    .line 193
    .line 194
    .line 195
    :cond_4
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 196
    .line 197
    check-cast v3, Lhey;

    .line 198
    .line 199
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    iget-object v5, v3, Lhey;->d:Lmoo;

    .line 203
    .line 204
    invoke-interface {v5}, Lmoo;->c()Z

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    if-nez v6, :cond_5

    .line 209
    .line 210
    invoke-static {v5}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    iput-object v5, v3, Lhey;->d:Lmoo;

    .line 215
    .line 216
    :cond_5
    iget-object v3, v3, Lhey;->d:Lmoo;

    .line 217
    .line 218
    invoke-interface {v3, v2}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_6
    iget-object v1, p0, Lhfp;->i:Lhdy;

    .line 224
    .line 225
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    check-cast v1, Lhfk;

    .line 230
    .line 231
    iget-boolean v1, v1, Lhfk;->a:Z

    .line 232
    .line 233
    const/4 v2, 0x0

    .line 234
    if-eqz v1, :cond_7

    .line 235
    .line 236
    invoke-static {}, Landroid/os/ParcelFileDescriptor;->createReliablePipe()[Landroid/os/ParcelFileDescriptor;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    goto :goto_1

    .line 241
    :cond_7
    move-object v1, v2

    .line 242
    :goto_1
    iput-object v1, p0, Lhfp;->e:[Landroid/os/ParcelFileDescriptor;

    .line 243
    .line 244
    iget-object v1, p0, Lhfp;->e:[Landroid/os/ParcelFileDescriptor;

    .line 245
    .line 246
    const/4 v3, 0x0

    .line 247
    if-eqz v1, :cond_8

    .line 248
    .line 249
    new-instance v1, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    .line 250
    .line 251
    iget-object v5, p0, Lhfp;->e:[Landroid/os/ParcelFileDescriptor;

    .line 252
    .line 253
    aget-object v5, v5, v3

    .line 254
    .line 255
    invoke-direct {v1, v5}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    .line 256
    .line 257
    .line 258
    iput-object v1, p0, Lhfp;->k:Ljava/io/InputStream;

    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_8
    new-instance v1, Ljava/io/PipedOutputStream;

    .line 262
    .line 263
    invoke-direct {v1}, Ljava/io/PipedOutputStream;-><init>()V

    .line 264
    .line 265
    .line 266
    iput-object v1, p0, Lhfp;->d:Ljava/io/OutputStream;

    .line 267
    .line 268
    new-instance v1, Ljava/io/PipedInputStream;

    .line 269
    .line 270
    iget-object v5, p0, Lhfp;->d:Ljava/io/OutputStream;

    .line 271
    .line 272
    check-cast v5, Ljava/io/PipedOutputStream;

    .line 273
    .line 274
    invoke-direct {v1, v5}, Ljava/io/PipedInputStream;-><init>(Ljava/io/PipedOutputStream;)V

    .line 275
    .line 276
    .line 277
    iput-object v1, p0, Lhfp;->k:Ljava/io/InputStream;

    .line 278
    .line 279
    iget-object v1, p0, Lhfp;->f:Ljava/util/concurrent/CountDownLatch;

    .line 280
    .line 281
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 282
    .line 283
    .line 284
    :goto_2
    iget-object v1, p0, Lhfp;->j:Lhfi;

    .line 285
    .line 286
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    check-cast v0, Lhey;

    .line 291
    .line 292
    iget-object v5, p0, Lhfp;->e:[Landroid/os/ParcelFileDescriptor;

    .line 293
    .line 294
    if-nez v5, :cond_9

    .line 295
    .line 296
    move-object v5, v2

    .line 297
    goto :goto_3

    .line 298
    :cond_9
    iget-object v5, p0, Lhfp;->e:[Landroid/os/ParcelFileDescriptor;

    .line 299
    .line 300
    aget-object v5, v5, v4

    .line 301
    .line 302
    :goto_3
    new-instance v6, Lhfn;

    .line 303
    .line 304
    invoke-direct {v6, p0}, Lhfn;-><init>(Lhfp;)V

    .line 305
    .line 306
    .line 307
    sget-object v7, Lhfi;->a:Llob;

    .line 308
    .line 309
    invoke-virtual {v7}, Llns;->c()Lloq;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    check-cast v7, Llnz;

    .line 314
    .line 315
    const-string v8, "HttpDownloaderClient.java"

    .line 316
    .line 317
    const-string v9, "com/google/android/apps/miphone/astrea/http/client/HttpDownloaderClient"

    .line 318
    .line 319
    const-string v10, "download"

    .line 320
    .line 321
    const/16 v11, 0x3f

    .line 322
    .line 323
    invoke-interface {v7, v9, v10, v11, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 324
    .line 325
    .line 326
    move-result-object v7

    .line 327
    check-cast v7, Llnz;

    .line 328
    .line 329
    iget-object v8, v0, Lhey;->c:Ljava/lang/String;

    .line 330
    .line 331
    const-string v9, "Preparing to start downloading from url=\'%s\'"

    .line 332
    .line 333
    invoke-interface {v7, v9, v8}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    if-eqz v5, :cond_a

    .line 337
    .line 338
    new-instance v7, Lniy;

    .line 339
    .line 340
    invoke-direct {v7}, Lniy;-><init>()V

    .line 341
    .line 342
    .line 343
    sget-object v8, Lher;->a:Lniu;

    .line 344
    .line 345
    invoke-virtual {v7, v8, v5}, Lniy;->f(Lniu;Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    iget-object v5, v1, Lhfi;->b:Lnfx;

    .line 349
    .line 350
    invoke-static {v5}, Lhfc;->a(Lnfx;)Loap;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    new-array v4, v4, [Lnga;

    .line 355
    .line 356
    new-instance v8, Loaz;

    .line 357
    .line 358
    invoke-direct {v8, v7}, Loaz;-><init>(Lniy;)V

    .line 359
    .line 360
    .line 361
    aput-object v8, v4, v3

    .line 362
    .line 363
    iget-object v3, v5, Loap;->a:Lnfx;

    .line 364
    .line 365
    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 366
    .line 367
    .line 368
    move-result-object v4

    .line 369
    invoke-static {v3, v4}, Logl;->S(Lnfx;Ljava/util/List;)Lnfx;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    iget-object v4, v5, Loap;->b:Lnfw;

    .line 374
    .line 375
    new-instance v5, Loap;

    .line 376
    .line 377
    invoke-direct {v5, v3, v4, v2}, Loap;-><init>(Lnfx;Lnfw;[C)V

    .line 378
    .line 379
    .line 380
    goto :goto_4

    .line 381
    :cond_a
    iget-object v2, v1, Lhfi;->b:Lnfx;

    .line 382
    .line 383
    invoke-static {v2}, Lhfc;->a(Lnfx;)Loap;

    .line 384
    .line 385
    .line 386
    move-result-object v5

    .line 387
    :goto_4
    new-instance v2, Lhff;

    .line 388
    .line 389
    invoke-direct {v2, v1, v0, v5, v6}, Lhff;-><init>(Lhfi;Lhey;Loap;Lhfn;)V

    .line 390
    .line 391
    .line 392
    invoke-static {v2}, Lkr;->y(Lqq;)Lman;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    iput-object v0, p0, Lhfp;->l:Lman;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 397
    .line 398
    :try_start_1
    sget-object v0, Lhfp;->a:Llob;

    .line 399
    .line 400
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    check-cast v1, Llnz;

    .line 405
    .line 406
    const-string v2, "com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection"

    .line 407
    .line 408
    const-string v3, "connect"

    .line 409
    .line 410
    const-string v4, "AstreaHttpConnection.java"

    .line 411
    .line 412
    const/16 v5, 0xf0

    .line 413
    .line 414
    invoke-interface {v1, v2, v3, v5, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    check-cast v1, Llnz;

    .line 419
    .line 420
    const-string v2, "awaiting headers"

    .line 421
    .line 422
    invoke-interface {v1, v2}, Llnz;->s(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {p0}, Lhfp;->getConnectTimeout()I

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    if-nez v1, :cond_b

    .line 430
    .line 431
    iget-object v1, p0, Lhfp;->g:Ljava/util/concurrent/CountDownLatch;

    .line 432
    .line 433
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->await()V

    .line 434
    .line 435
    .line 436
    goto :goto_5

    .line 437
    :cond_b
    iget-object v1, p0, Lhfp;->g:Ljava/util/concurrent/CountDownLatch;

    .line 438
    .line 439
    invoke-virtual {p0}, Lhfp;->getConnectTimeout()I

    .line 440
    .line 441
    .line 442
    move-result v2

    .line 443
    int-to-long v2, v2

    .line 444
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 445
    .line 446
    invoke-virtual {v1, v2, v3, v4}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 447
    .line 448
    .line 449
    move-result v1

    .line 450
    if-eqz v1, :cond_c

    .line 451
    .line 452
    :goto_5
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    check-cast v0, Llnz;

    .line 457
    .line 458
    const-string v1, "com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection"

    .line 459
    .line 460
    const-string v2, "connect"

    .line 461
    .line 462
    const-string v3, "AstreaHttpConnection.java"

    .line 463
    .line 464
    const/16 v4, 0xfb

    .line 465
    .line 466
    invoke-interface {v0, v1, v2, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    check-cast v0, Llnz;

    .line 471
    .line 472
    const-string v1, "awaiting headers done"

    .line 473
    .line 474
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 475
    .line 476
    .line 477
    :try_start_2
    invoke-virtual {p0}, Lhfp;->g()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 478
    .line 479
    .line 480
    monitor-exit p0

    .line 481
    return-void

    .line 482
    :cond_c
    :try_start_3
    invoke-virtual {p0}, Lhfp;->h()V

    .line 483
    .line 484
    .line 485
    new-instance v0, Ljava/io/IOException;

    .line 486
    .line 487
    const-string v1, "Timed out waiting for response for url=[%s]"

    .line 488
    .line 489
    iget-object v2, p0, Lhfp;->url:Ljava/net/URL;

    .line 490
    .line 491
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    throw v0
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 503
    :catch_0
    move-exception v0

    .line 504
    :try_start_4
    invoke-virtual {p0}, Lhfp;->h()V

    .line 505
    .line 506
    .line 507
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 508
    .line 509
    .line 510
    move-result-object v1

    .line 511
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 512
    .line 513
    .line 514
    new-instance v1, Ljava/io/IOException;

    .line 515
    .line 516
    iget-object v2, p0, Lhfp;->url:Ljava/net/URL;

    .line 517
    .line 518
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v2

    .line 522
    const-string v3, "Interrupted waiting for response: url=[%s]"

    .line 523
    .line 524
    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    invoke-direct {v1, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 529
    .line 530
    .line 531
    throw v1

    .line 532
    :cond_d
    new-instance v0, Ljava/io/IOException;

    .line 533
    .line 534
    const-string v1, "Already disconnected"

    .line 535
    .line 536
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 537
    .line 538
    .line 539
    throw v0

    .line 540
    :catchall_0
    move-exception v0

    .line 541
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 542
    throw v0
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method

.method public final disconnect()V
    .locals 5

    .line 1
    sget-object v0, Lhfp;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const-string v1, "AstreaHttpConnection.java"

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection"

    .line 12
    .line 13
    const-string v3, "disconnect"

    .line 14
    .line 15
    const/16 v4, 0x4f

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v4, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    const-string v1, "AstreaHttpConnection#disconnect [%s]"

    .line 24
    .line 25
    iget-object v2, p0, Lhfp;->url:Ljava/net/URL;

    .line 26
    .line 27
    invoke-interface {v0, v1, v2}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lhfp;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-object v0, p0, Lhfp;->g:Ljava/util/concurrent/CountDownLatch;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 43
    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_0
    iget-object v0, p0, Lhfp;->l:Lman;

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-interface {v0, v1}, Lman;->cancel(Z)Z

    .line 51
    .line 52
    .line 53
    :cond_1
    monitor-exit p0

    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw v0
    .line 58
    .line 59
.end method

.method public final g()V
    .locals 1

    .line 1
    iget-object v0, p0, Lhfp;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p0, p0, Lhfp;->b:Ljava/util/concurrent/atomic/AtomicReference;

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
    check-cast p0, Ljava/io/IOException;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :cond_1
    throw p0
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

.method public final getHeaderField(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p1}, Lknj;->s(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lhfp;->h:Llhz;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    iget-object v0, p0, Lhfp;->c:Lhfe;

    .line 15
    .line 16
    iget-object v0, v0, Lhfe;->c:Lmoo;

    .line 17
    .line 18
    invoke-interface {v0}, Lmoo;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    move v2, v1

    .line 24
    :goto_0
    if-ge v2, v0, :cond_3

    .line 25
    .line 26
    iget-object v3, p0, Lhfp;->c:Lhfe;

    .line 27
    .line 28
    iget-object v3, v3, Lhfe;->c:Lmoo;

    .line 29
    .line 30
    invoke-interface {v3, v2}, Lmoo;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lhfa;

    .line 35
    .line 36
    iget-object v4, v3, Lhfa;->d:Lmoo;

    .line 37
    .line 38
    invoke-interface {v4}, Lmoo;->size()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-lez v4, :cond_2

    .line 43
    .line 44
    iget-object v4, v3, Lhfa;->c:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {v4, p1}, Lknj;->u(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    iget-object p0, v3, Lhfa;->d:Lmoo;

    .line 54
    .line 55
    invoke-interface {p0, v1}, Lmoo;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljava/lang/String;

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 66
    return-object p0
    .line 67
    .line 68
    .line 69
.end method

.method public final getInputStream()Ljava/io/InputStream;
    .locals 2

    .line 1
    new-instance v0, Lhfo;

    .line 2
    .line 3
    iget-object v1, p0, Lhfp;->k:Ljava/io/InputStream;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lhfo;-><init>(Lhfp;Ljava/io/InputStream;)V

    .line 6
    .line 7
    .line 8
    return-object v0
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

.method public final getResponseCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lhfp;->c:Lhfe;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    iget-object p0, p0, Lhfp;->c:Lhfe;

    .line 8
    .line 9
    iget p0, p0, Lhfe;->b:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final h()V
    .locals 5

    .line 1
    iget-object v0, p0, Lhfp;->f:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lhfp;->d:Ljava/io/OutputStream;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    :try_start_0
    iget-object v0, p0, Lhfp;->d:Ljava/io/OutputStream;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catch_0
    move-exception v0

    .line 18
    sget-object v1, Lhfp;->a:Llob;

    .line 19
    .line 20
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Llnz;

    .line 25
    .line 26
    invoke-interface {v1, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Llnz;

    .line 31
    .line 32
    const-string v1, "tryCloseOutputPipe"

    .line 33
    .line 34
    const/16 v2, 0x14c

    .line 35
    .line 36
    const-string v3, "com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection"

    .line 37
    .line 38
    const-string v4, "AstreaHttpConnection.java"

    .line 39
    .line 40
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Llnz;

    .line 45
    .line 46
    iget-object p0, p0, Lhfp;->url:Ljava/net/URL;

    .line 47
    .line 48
    const-string v1, "Error while closing output stream for download (url=[%s])."

    .line 49
    .line 50
    invoke-interface {v0, v1, p0}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final usingProxy()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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
