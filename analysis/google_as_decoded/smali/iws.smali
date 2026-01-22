.class public abstract Liws;
.super Landroid/app/Service;
.source "PG"


# static fields
.field private static final a:Ljava/util/concurrent/ExecutorService;

.field public static final synthetic e:I


# instance fields
.field public b:Landroid/os/RemoteCallbackList;

.field public final c:Livz;

.field public final d:Lpac;

.field private final f:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lnhh;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Lnhh;-><init>([B[B)V

    .line 5
    .line 6
    .line 7
    const-string v1, "superpacks-service-%d"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lnhh;->h(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newCachedThreadPool(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Liws;->a:Ljava/util/concurrent/ExecutorService;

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

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Lpac;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, v1}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Liws;->d:Lpac;

    .line 18
    .line 19
    new-instance v0, Livz;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Livz;-><init>(Liws;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Liws;->c:Livz;

    .line 25
    .line 26
    return-void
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

.method private final declared-synchronized b()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Liwh;

    .line 23
    .line 24
    iget-object v1, v1, Liwh;->a:Linq;

    .line 25
    .line 26
    invoke-virtual {v1}, Linq;->close()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Map;->clear()V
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
    move-exception v0

    .line 38
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw v0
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

.method private final declared-synchronized bg(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Liwh;

    .line 9
    .line 10
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Liwh;->a:Linq;

    .line 14
    .line 15
    invoke-virtual {v0}, Linq;->close()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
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
.end method


# virtual methods
.method protected abstract a()Likf;
.end method

.method public final e(Ljava/lang/String;)Linv;
    .locals 1

    .line 1
    const-string v0, "UnspecifiedLegacyClient"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Liws;->f(Ljava/lang/String;Ljava/lang/String;)Linv;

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
.end method

.method public final declared-synchronized f(Ljava/lang/String;Ljava/lang/String;)Linv;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v3, v1, Liws;->f:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x1

    .line 15
    if-eqz v3, :cond_3

    .line 16
    .line 17
    iget-object v3, v1, Liws;->f:Ljava/util/Map;

    .line 18
    .line 19
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Liwh;

    .line 24
    .line 25
    invoke-static {v3}, Lhgz;->at(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v5, v3, Liwh;->b:Ljava/util/Set;

    .line 29
    .line 30
    invoke-interface {v5}, Ljava/util/Set;->size()I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-ne v6, v4, :cond_0

    .line 35
    .line 36
    invoke-interface {v5, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    if-nez v6, :cond_1

    .line 41
    .line 42
    :cond_0
    iget-object v6, v3, Liwh;->a:Linq;

    .line 43
    .line 44
    iget-object v6, v6, Linq;->a:Llgy;

    .line 45
    .line 46
    invoke-virtual {v6}, Llgy;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_2

    .line 51
    .line 52
    :cond_1
    invoke-direct/range {p0 .. p1}, Liws;->bg(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-interface {v5, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    iget-object v0, v3, Liwh;->a:Linq;

    .line 60
    .line 61
    invoke-static {v0}, Linv;->b(Linq;)Linv;

    .line 62
    .line 63
    .line 64
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 65
    monitor-exit p0

    .line 66
    return-object v0

    .line 67
    :cond_3
    :goto_0
    const/4 v3, 0x0

    .line 68
    :try_start_1
    invoke-virtual/range {p0 .. p0}, Liws;->a()Likf;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    iget-object v6, v5, Likf;->h:Lioj;

    .line 73
    .line 74
    invoke-interface {v6, v2}, Lioj;->a(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    invoke-virtual {v5}, Likf;->g()V

    .line 79
    .line 80
    .line 81
    iget-object v7, v5, Likf;->b:Liox;

    .line 82
    .line 83
    invoke-interface {v7, v2, v4}, Liox;->a(Ljava/lang/String;Z)Liow;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    if-nez v7, :cond_4

    .line 88
    .line 89
    invoke-static {v3}, Linq;->c([B)Linq;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    goto/16 :goto_6

    .line 94
    .line 95
    :cond_4
    iget-object v8, v7, Liow;->a:Llgq;

    .line 96
    .line 97
    invoke-virtual {v8}, Llgq;->isEmpty()Z

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    if-eqz v8, :cond_5

    .line 102
    .line 103
    iget-object v4, v7, Liow;->b:[B

    .line 104
    .line 105
    invoke-static {v4}, Linq;->c([B)Linq;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    goto/16 :goto_6

    .line 110
    .line 111
    :cond_5
    iget-object v8, v7, Liow;->a:Llgq;

    .line 112
    .line 113
    invoke-virtual {v5, v2, v8}, Likf;->e(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-virtual {v5, v2, v8}, Likf;->k(Ljava/lang/String;Ljava/util/List;)V

    .line 118
    .line 119
    .line 120
    iget-object v5, v5, Likf;->d:Lism;

    .line 121
    .line 122
    iget-object v7, v7, Liow;->b:[B

    .line 123
    .line 124
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 125
    .line 126
    .line 127
    move-result v9

    .line 128
    if-eqz v9, :cond_6

    .line 129
    .line 130
    invoke-static {v7}, Linq;->c([B)Linq;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    goto/16 :goto_6

    .line 135
    .line 136
    :cond_6
    new-instance v9, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    :goto_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    if-eqz v11, :cond_7

    .line 150
    .line 151
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    check-cast v11, Lino;

    .line 156
    .line 157
    invoke-virtual {v11}, Lino;->o()Lily;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    sget v12, Liln;->a:I

    .line 162
    .line 163
    invoke-interface {v9, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_7
    iget-object v10, v5, Lism;->a:Lips;

    .line 168
    .line 169
    iget-object v11, v10, Lips;->b:Ljava/lang/Object;

    .line 170
    .line 171
    monitor-enter v11
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lilp; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 172
    :try_start_2
    invoke-interface {v9}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 173
    .line 174
    .line 175
    move-result-object v12

    .line 176
    :cond_8
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 177
    .line 178
    .line 179
    move-result v13

    .line 180
    if-eqz v13, :cond_9

    .line 181
    .line 182
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    check-cast v13, Lily;

    .line 187
    .line 188
    invoke-virtual {v10, v13}, Lips;->g(Lily;)Ljava/io/File;

    .line 189
    .line 190
    .line 191
    move-result-object v14

    .line 192
    invoke-virtual {v14}, Ljava/io/File;->exists()Z

    .line 193
    .line 194
    .line 195
    move-result v14

    .line 196
    if-nez v14, :cond_8

    .line 197
    .line 198
    sget-object v4, Lilj;->a:Llph;

    .line 199
    .line 200
    invoke-virtual {v4}, Llpf;->l()Lloq;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    const-string v9, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 205
    .line 206
    const-string v10, "getExistingFileRefs"

    .line 207
    .line 208
    const-string v12, "FileManager.java"

    .line 209
    .line 210
    const/16 v14, 0x15d

    .line 211
    .line 212
    invoke-interface {v4, v9, v10, v14, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    check-cast v4, Llpe;

    .line 217
    .line 218
    const-string v9, "File %s is not available"

    .line 219
    .line 220
    invoke-interface {v4, v9, v13}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    monitor-exit v11

    .line 228
    goto :goto_4

    .line 229
    :cond_9
    new-instance v12, Ljava/util/ArrayList;

    .line 230
    .line 231
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 232
    .line 233
    .line 234
    invoke-interface {v9}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 235
    .line 236
    .line 237
    move-result-object v9

    .line 238
    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 239
    .line 240
    .line 241
    move-result v13

    .line 242
    if-eqz v13, :cond_b

    .line 243
    .line 244
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v13

    .line 248
    check-cast v13, Lily;

    .line 249
    .line 250
    iget-object v14, v10, Lips;->b:Ljava/lang/Object;

    .line 251
    .line 252
    monitor-enter v14
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 253
    :try_start_3
    invoke-virtual {v13}, Lily;->b()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v15

    .line 257
    invoke-virtual {v10, v15}, Lips;->e(Ljava/lang/String;)Liqb;

    .line 258
    .line 259
    .line 260
    move-result-object v15

    .line 261
    invoke-virtual {v15}, Liqb;->a()V

    .line 262
    .line 263
    .line 264
    iget-object v15, v10, Lips;->i:Lipv;

    .line 265
    .line 266
    invoke-virtual {v10, v13}, Lips;->g(Lily;)Ljava/io/File;

    .line 267
    .line 268
    .line 269
    move-result-object v13

    .line 270
    iget-object v3, v15, Lipv;->a:Ljava/util/Map;

    .line 271
    .line 272
    monitor-enter v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 273
    :try_start_4
    iget-object v4, v15, Lipv;->a:Ljava/util/Map;

    .line 274
    .line 275
    invoke-interface {v4, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    check-cast v4, Lipu;

    .line 280
    .line 281
    if-nez v4, :cond_a

    .line 282
    .line 283
    new-instance v4, Lipu;

    .line 284
    .line 285
    invoke-direct {v4, v13}, Lipu;-><init>(Ljava/io/File;)V

    .line 286
    .line 287
    .line 288
    move-object/from16 v16, v9

    .line 289
    .line 290
    iget-object v9, v15, Lipv;->a:Ljava/util/Map;

    .line 291
    .line 292
    invoke-interface {v9, v13, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    const/4 v9, 0x1

    .line 296
    invoke-virtual {v15, v13, v9}, Lipv;->a(Ljava/io/File;I)V

    .line 297
    .line 298
    .line 299
    goto :goto_3

    .line 300
    :cond_a
    move-object/from16 v16, v9

    .line 301
    .line 302
    const/4 v9, 0x1

    .line 303
    :goto_3
    new-instance v13, Lipt;

    .line 304
    .line 305
    invoke-direct {v13, v15, v4}, Lipt;-><init>(Lipv;Lipu;)V

    .line 306
    .line 307
    .line 308
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 309
    :try_start_5
    monitor-exit v14
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 310
    :try_start_6
    invoke-interface {v12, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 311
    .line 312
    .line 313
    move v4, v9

    .line 314
    move-object/from16 v9, v16

    .line 315
    .line 316
    const/4 v3, 0x0

    .line 317
    goto :goto_2

    .line 318
    :catchall_0
    move-exception v0

    .line 319
    :try_start_7
    monitor-exit v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 320
    :try_start_8
    throw v0

    .line 321
    :catchall_1
    move-exception v0

    .line 322
    monitor-exit v14
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 323
    :try_start_9
    throw v0

    .line 324
    :cond_b
    invoke-static {v12}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    monitor-exit v11
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 329
    :goto_4
    :try_start_a
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 330
    .line 331
    .line 332
    move-result v3

    .line 333
    if-eqz v3, :cond_c

    .line 334
    .line 335
    sget-object v3, Lilj;->a:Llph;

    .line 336
    .line 337
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 338
    .line 339
    .line 340
    move-result-object v3

    .line 341
    const-string v4, "com/google/android/libraries/micore/superpacks/packs/Packs"

    .line 342
    .line 343
    const-string v5, "getPacks"

    .line 344
    .line 345
    const-string v8, "Packs.java"

    .line 346
    .line 347
    const/16 v9, 0xbc

    .line 348
    .line 349
    invoke-interface {v3, v4, v5, v9, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    check-cast v3, Llpe;

    .line 354
    .line 355
    const-string v4, "Not all packs are available, returning empty set"

    .line 356
    .line 357
    invoke-interface {v3, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    invoke-static {v7}, Linq;->c([B)Linq;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    goto :goto_6

    .line 365
    :cond_c
    new-instance v3, Llub;

    .line 366
    .line 367
    invoke-direct {v3}, Llub;-><init>()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_0
    .catch Lilp; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 368
    .line 369
    .line 370
    :try_start_b
    new-instance v9, Linp;

    .line 371
    .line 372
    new-instance v10, Ljava/util/HashMap;

    .line 373
    .line 374
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 375
    .line 376
    .line 377
    invoke-direct {v9, v10}, Linp;-><init>(Ljava/util/Map;)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v3, v9}, Llub;->c(Ljava/io/Closeable;)V

    .line 381
    .line 382
    .line 383
    const/4 v10, 0x0

    .line 384
    :goto_5
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 385
    .line 386
    .line 387
    move-result v11

    .line 388
    if-ge v10, v11, :cond_e

    .line 389
    .line 390
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v11

    .line 394
    check-cast v11, Lipt;

    .line 395
    .line 396
    invoke-virtual {v3, v11}, Llub;->c(Ljava/io/Closeable;)V

    .line 397
    .line 398
    .line 399
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v12

    .line 403
    check-cast v12, Lino;

    .line 404
    .line 405
    new-instance v13, Linl;

    .line 406
    .line 407
    invoke-virtual {v11}, Lipt;->c()Lipt;

    .line 408
    .line 409
    .line 410
    move-result-object v11

    .line 411
    invoke-direct {v13, v11, v12}, Linl;-><init>(Lipt;Lino;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v3, v13}, Llub;->c(Ljava/io/Closeable;)V

    .line 415
    .line 416
    .line 417
    iget-boolean v11, v9, Linp;->d:Z

    .line 418
    .line 419
    invoke-static {v11}, Lina;->o(Z)V

    .line 420
    .line 421
    .line 422
    iget-object v11, v13, Linl;->a:Lino;

    .line 423
    .line 424
    invoke-virtual {v11}, Lino;->i()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v11

    .line 428
    iget-object v12, v9, Linp;->a:Ljava/util/Map;

    .line 429
    .line 430
    invoke-virtual {v13}, Linl;->b()Linl;

    .line 431
    .line 432
    .line 433
    move-result-object v13

    .line 434
    invoke-static {v12, v11, v13}, Lj$/util/Map$-EL;->putIfAbsent(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v12

    .line 438
    if-eqz v12, :cond_d

    .line 439
    .line 440
    sget-object v12, Lilj;->a:Llph;

    .line 441
    .line 442
    invoke-virtual {v12}, Llpf;->l()Lloq;

    .line 443
    .line 444
    .line 445
    move-result-object v12

    .line 446
    const-string v13, "A pack has already been added named %s"

    .line 447
    .line 448
    invoke-interface {v12, v13, v11}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    :cond_d
    add-int/lit8 v10, v10, 0x1

    .line 452
    .line 453
    goto :goto_5

    .line 454
    :cond_e
    iget-object v4, v5, Lism;->i:Llgq;

    .line 455
    .line 456
    iput-object v4, v9, Linp;->b:Llgq;

    .line 457
    .line 458
    iput-object v7, v9, Linp;->c:[B

    .line 459
    .line 460
    new-instance v4, Linq;

    .line 461
    .line 462
    iget-object v5, v9, Linp;->a:Ljava/util/Map;

    .line 463
    .line 464
    invoke-static {v5}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 465
    .line 466
    .line 467
    move-result-object v5

    .line 468
    iget-object v7, v9, Linp;->b:Llgq;

    .line 469
    .line 470
    iget-object v8, v9, Linp;->c:[B

    .line 471
    .line 472
    invoke-direct {v4, v5, v7, v8}, Linq;-><init>(Llgy;Llgq;[B)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 473
    .line 474
    .line 475
    :try_start_c
    invoke-virtual {v3}, Llub;->close()V

    .line 476
    .line 477
    .line 478
    :goto_6
    sget-object v3, Lilj;->a:Llph;

    .line 479
    .line 480
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    const-string v5, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 485
    .line 486
    const-string v7, "openPacks"

    .line 487
    .line 488
    const-string v8, "Superpacks.java"

    .line 489
    .line 490
    const/16 v9, 0x1bf

    .line 491
    .line 492
    invoke-interface {v3, v5, v7, v9, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 493
    .line 494
    .line 495
    move-result-object v3

    .line 496
    check-cast v3, Llpe;

    .line 497
    .line 498
    const-string v5, "Opening packs %s for %s, version: %d"

    .line 499
    .line 500
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 501
    .line 502
    .line 503
    move-result-object v6

    .line 504
    invoke-interface {v3, v5, v4, v2, v6}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    invoke-static {}, Lilh;->a()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_0
    .catch Lilp; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 508
    .line 509
    .line 510
    :try_start_d
    new-instance v3, Ljava/util/HashSet;

    .line 511
    .line 512
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 513
    .line 514
    .line 515
    invoke-interface {v3, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    iget-object v0, v1, Liws;->f:Ljava/util/Map;

    .line 519
    .line 520
    new-instance v5, Liwh;

    .line 521
    .line 522
    invoke-direct {v5, v4, v3}, Liwh;-><init>(Linq;Ljava/util/Set;)V

    .line 523
    .line 524
    .line 525
    invoke-interface {v0, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    invoke-static {v4}, Linv;->b(Linq;)Linv;

    .line 529
    .line 530
    .line 531
    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 532
    monitor-exit p0

    .line 533
    return-object v0

    .line 534
    :catchall_2
    move-exception v0

    .line 535
    :try_start_e
    invoke-virtual {v3, v0}, Llub;->a(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 540
    :catchall_3
    move-exception v0

    .line 541
    :try_start_f
    invoke-virtual {v3}, Llub;->close()V

    .line 542
    .line 543
    .line 544
    throw v0
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_0
    .catch Lilp; {:try_start_f .. :try_end_f} :catch_0
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 545
    :catchall_4
    move-exception v0

    .line 546
    :try_start_10
    monitor-exit v11
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    .line 547
    :try_start_11
    throw v0
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_0
    .catch Lilp; {:try_start_11 .. :try_end_11} :catch_0
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    .line 548
    :catch_0
    move-exception v0

    .line 549
    :try_start_12
    sget-object v3, Lilj;->e:Llph;

    .line 550
    .line 551
    invoke-virtual {v3}, Llns;->g()Lloq;

    .line 552
    .line 553
    .line 554
    move-result-object v3

    .line 555
    check-cast v3, Llpe;

    .line 556
    .line 557
    invoke-interface {v3, v0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    check-cast v0, Llpe;

    .line 562
    .line 563
    const-string v3, "SuperpacksService.java"

    .line 564
    .line 565
    const-string v4, "com/google/android/libraries/micore/superpacks/service/SuperpacksService"

    .line 566
    .line 567
    const-string v5, "openPackSetForClient"

    .line 568
    .line 569
    const/16 v6, 0x137

    .line 570
    .line 571
    invoke-interface {v0, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    check-cast v0, Llpe;

    .line 576
    .line 577
    const-string v3, "Failed to open %s"

    .line 578
    .line 579
    invoke-interface {v0, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_5

    .line 580
    .line 581
    .line 582
    monitor-exit p0

    .line 583
    const/4 v1, 0x0

    .line 584
    return-object v1

    .line 585
    :catchall_5
    move-exception v0

    .line 586
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_5

    .line 587
    throw v0
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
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

.method public final declared-synchronized g(Ljava/lang/String;)Ljava/util/Map;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    .line 3
    .line 4
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Liws;->e(Ljava/lang/String;)Linv;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p1}, Linv;->e()Llhz;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Llhz;->br()Llnq;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1, v2}, Linv;->a(Ljava/lang/String;)Lins;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iget-object v3, v3, Lins;->b:Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    :goto_1
    monitor-exit p0

    .line 45
    return-object v0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw p1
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

.method public final declared-synchronized h(Ljava/lang/String;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Liwh;

    .line 17
    .line 18
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, Liwh;->b:Ljava/util/Set;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x1

    .line 28
    if-gt v1, v2, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    const-string v1, "UnspecifiedLegacyClient"

    .line 37
    .line 38
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    :cond_0
    sget-object v0, Lilj;->e:Llph;

    .line 45
    .line 46
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Llpe;

    .line 51
    .line 52
    const-string v1, "SuperpacksService.java"

    .line 53
    .line 54
    const-string v2, "com/google/android/libraries/micore/superpacks/service/SuperpacksService"

    .line 55
    .line 56
    const-string v3, "closePacks"

    .line 57
    .line 58
    const/16 v4, 0x14a

    .line 59
    .line 60
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Llpe;

    .line 65
    .line 66
    const-string v1, "%s is opened by other clients. It will stay open until all clients close it."

    .line 67
    .line 68
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    const-string v0, "UnspecifiedLegacyClient"

    .line 72
    .line 73
    invoke-virtual {p0, p1, v0}, Liws;->i(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    .line 75
    .line 76
    monitor-exit p0

    .line 77
    return-void

    .line 78
    :catchall_0
    move-exception p1

    .line 79
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    throw p1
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

.method public final declared-synchronized i(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Liws;->f:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Liwh;

    .line 17
    .line 18
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Liwh;->b:Ljava/util/Set;

    .line 22
    .line 23
    invoke-interface {v1, p2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    sget-object v2, Lilj;->e:Llph;

    .line 30
    .line 31
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Llpe;

    .line 36
    .line 37
    const-string v3, "SuperpacksService.java"

    .line 38
    .line 39
    const-string v4, "com/google/android/libraries/micore/superpacks/service/SuperpacksService"

    .line 40
    .line 41
    const-string v5, "closePacksForClient"

    .line 42
    .line 43
    const/16 v6, 0x15a

    .line 44
    .line 45
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Llpe;

    .line 50
    .line 51
    const-string v3, "%s is already not in the set of current clients for %s"

    .line 52
    .line 53
    invoke-interface {v2, v3, p2, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_1

    .line 61
    .line 62
    iget-object p2, v0, Liwh;->a:Linq;

    .line 63
    .line 64
    invoke-virtual {p2}, Linq;->close()V

    .line 65
    .line 66
    .line 67
    iget-object p2, p0, Liws;->f:Ljava/util/Map;

    .line 68
    .line 69
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :cond_1
    monitor-exit p0

    .line 75
    return-void

    .line 76
    :catchall_0
    move-exception p1

    .line 77
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    throw p1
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

.method public final declared-synchronized j(Linc;Limd;Livu;)V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p2}, Limd;->c()I

    .line 7
    .line 8
    .line 9
    move-result v5

    .line 10
    invoke-virtual {p2}, Limd;->b()I

    .line 11
    .line 12
    .line 13
    move-result v6

    .line 14
    invoke-virtual {p2}, Limd;->d()I

    .line 15
    .line 16
    .line 17
    move-result v7

    .line 18
    invoke-virtual {p2}, Limd;->a()I

    .line 19
    .line 20
    .line 21
    move-result v8

    .line 22
    invoke-virtual {p2}, Limd;->e()I

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    invoke-virtual {p2}, Limd;->i()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {p2}, Limd;->h()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v11

    .line 34
    new-instance v12, Lijp;

    .line 35
    .line 36
    move-object v1, v12

    .line 37
    move-object v2, v0

    .line 38
    move-object v3, p1

    .line 39
    move-object v10, p2

    .line 40
    invoke-direct/range {v1 .. v11}, Lijp;-><init>(Likf;Linc;Ljava/lang/String;IIIIILimd;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, v0, Likf;->f:Lmaq;

    .line 44
    .line 45
    invoke-static {v12, v1}, Lmgb;->N(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iget-object v2, v0, Likf;->i:Lilm;

    .line 50
    .line 51
    invoke-virtual {v2}, Lilm;->d()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    new-instance v2, Lijq;

    .line 59
    .line 60
    move-object v3, p1

    .line 61
    invoke-direct {v2, v0, p1, v1}, Lijq;-><init>(Likf;Linc;Lman;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, v0, Likf;->f:Lmaq;

    .line 65
    .line 66
    const-class v3, Ljava/lang/Throwable;

    .line 67
    .line 68
    invoke-static {v1, v3, v2, v0}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :goto_0
    new-instance v0, Liwr;

    .line 73
    .line 74
    const/4 v2, 0x1

    .line 75
    move-object/from16 v3, p3

    .line 76
    .line 77
    invoke-direct {v0, v3, v2}, Liwr;-><init>(Ljava/lang/Object;I)V

    .line 78
    .line 79
    .line 80
    sget-object v2, Liws;->a:Ljava/util/concurrent/ExecutorService;

    .line 81
    .line 82
    invoke-static {v1, v0, v2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return-void

    .line 87
    :catchall_0
    move-exception v0

    .line 88
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    throw v0
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final declared-synchronized k(Ljava/util/List;Livx;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0, p1}, Likf;->c(Ljava/util/Collection;)Lman;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Liwr;

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-direct {v0, p2, v1}, Liwr;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    sget-object p2, Liws;->a:Ljava/util/concurrent/ExecutorService;

    .line 17
    .line 18
    invoke-static {p1, v0, p2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw p1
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

.method public final declared-synchronized l(Ljava/lang/String;Likz;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0, p1, p2}, Likf;->h(Ljava/lang/String;Likz;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw p1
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

.method public final declared-synchronized m(Ljava/lang/String;I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0, p1, p2}, Likf;->i(Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw p1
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

.method public final declared-synchronized n(Ljava/lang/String;J)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Likf;->j(Ljava/lang/String;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw p1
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

.method public final declared-synchronized o(Ljava/lang/String;Lijf;Liwg;)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Liwq;

    .line 7
    .line 8
    invoke-direct {v1, p2}, Liwq;-><init>(Lijf;)V

    .line 9
    .line 10
    .line 11
    sget-object p2, Lilj;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p2}, Llpf;->l()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const-string v2, "Superpacks.java"

    .line 18
    .line 19
    const-string v3, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 20
    .line 21
    const-string v4, "registerSlicingStrategy"

    .line 22
    .line 23
    const/16 v5, 0x15c

    .line 24
    .line 25
    invoke-interface {p2, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Llpe;

    .line 30
    .line 31
    const-string v2, "Registering slicing strategy for %s: %s"

    .line 32
    .line 33
    invoke-interface {p2, v2, p1, v1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, v0, Likf;->c:Likh;

    .line 37
    .line 38
    invoke-virtual {p2, p1, v1}, Likh;->g(Ljava/lang/String;Lijg;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    sget-object v0, Lilx;->a:Lilx;

    .line 46
    .line 47
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    new-instance v2, Lijw;

    .line 52
    .line 53
    invoke-direct {v2, p2, p1, v0, v1}, Lijw;-><init>(Likf;Ljava/lang/String;J)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p2, Likf;->f:Lmaq;

    .line 57
    .line 58
    invoke-static {v2, v0}, Lmgb;->N(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const/4 v1, 0x1

    .line 63
    new-array v2, v1, [Lman;

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    aput-object v0, v2, v3

    .line 67
    .line 68
    invoke-static {v2}, Lmgb;->T([Lman;)Lngw;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    new-instance v4, Likc;

    .line 73
    .line 74
    invoke-direct {v4, p2, p1, v0, v1}, Likc;-><init>(Likf;Ljava/lang/String;Lman;I)V

    .line 75
    .line 76
    .line 77
    iget-object v5, p2, Likf;->f:Lmaq;

    .line 78
    .line 79
    invoke-virtual {v2, v4, v5}, Lngw;->b(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iget-object v4, p2, Likf;->i:Lilm;

    .line 84
    .line 85
    invoke-virtual {v4}, Lilm;->d()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    new-array v1, v1, [Lman;

    .line 93
    .line 94
    aput-object v2, v1, v3

    .line 95
    .line 96
    invoke-static {v1}, Lmgb;->T([Lman;)Lngw;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    new-instance v2, Likc;

    .line 101
    .line 102
    invoke-direct {v2, p2, v0, p1, v3}, Likc;-><init>(Likf;Lman;Ljava/lang/String;I)V

    .line 103
    .line 104
    .line 105
    iget-object p1, p2, Likf;->f:Lmaq;

    .line 106
    .line 107
    invoke-virtual {v1, v2, p1}, Lngw;->b(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    :goto_0
    new-instance p1, Liwr;

    .line 112
    .line 113
    invoke-direct {p1, p3, v3}, Liwr;-><init>(Ljava/lang/Object;I)V

    .line 114
    .line 115
    .line 116
    sget-object p2, Liws;->a:Ljava/util/concurrent/ExecutorService;

    .line 117
    .line 118
    invoke-static {v2, p1, p2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 119
    .line 120
    .line 121
    monitor-exit p0

    .line 122
    return-void

    .line 123
    :catchall_0
    move-exception p1

    .line 124
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 125
    throw p1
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
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    .line 1
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p1, p1, Likf;->i:Lilm;

    .line 6
    .line 7
    iget-object v0, p0, Liws;->d:Lpac;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lilk;->a(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Landroid/os/RemoteCallbackList;

    .line 13
    .line 14
    invoke-direct {p1}, Landroid/os/RemoteCallbackList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Liws;->b:Landroid/os/RemoteCallbackList;

    .line 18
    .line 19
    iget-object p0, p0, Liws;->c:Livz;

    .line 20
    .line 21
    return-object p0
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onUnbind(Landroid/content/Intent;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Liws;->b()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Likf;->i:Lilm;

    .line 9
    .line 10
    iget-object v1, p0, Liws;->d:Lpac;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lilk;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Liws;->b:Landroid/os/RemoteCallbackList;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/os/RemoteCallbackList;->kill()V

    .line 18
    .line 19
    .line 20
    invoke-super {p0, p1}, Landroid/app/Service;->onUnbind(Landroid/content/Intent;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
    .line 25
.end method
