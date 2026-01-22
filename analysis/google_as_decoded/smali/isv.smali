.class final Lisv;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/List;

.field public final c:Ljava/util/Set;

.field public d:Z

.field public e:Lman;

.field public final f:Lism;

.field private g:Lman;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/Set;Lism;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lisv;->d:Z

    .line 6
    .line 7
    sget-object v0, Lmai;->a:Lman;

    .line 8
    .line 9
    iput-object v0, p0, Lisv;->e:Lman;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lisv;->g:Lman;

    .line 13
    .line 14
    iput-object p1, p0, Lisv;->a:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, Lisv;->b:Ljava/util/List;

    .line 17
    .line 18
    iput-object p3, p0, Lisv;->c:Ljava/util/Set;

    .line 19
    .line 20
    iput-object p4, p0, Lisv;->f:Lism;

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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method final declared-synchronized a()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lisv;->d:Z

    .line 4
    .line 5
    iget-object v0, p0, Lisv;->g:Lman;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-interface {v0, v1}, Lman;->cancel(Z)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-void

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v0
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
.end method

.method final declared-synchronized b(Lisv;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p1, p1, Lisv;->g:Lman;

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lisv;->c(Lman;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :cond_0
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw p1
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

.method final declared-synchronized c(Lman;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lisv;->e:Lman;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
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

.method public final declared-synchronized d(Lman;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lisv;->g:Lman;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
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

.method public final e(Ljava/util/Collection;ZLips;Lmaq;Liot;Lpac;Losh;)Lman;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p7

    .line 6
    .line 7
    sget-object v3, Lilj;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/16 v4, 0xe9

    .line 14
    .line 15
    const-string v5, "com/google/android/libraries/micore/superpacks/packs/PacksRequest"

    .line 16
    .line 17
    const-string v6, "requestNewPacks"

    .line 18
    .line 19
    const-string v7, "PacksRequest.java"

    .line 20
    .line 21
    invoke-interface {v3, v5, v6, v4, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Llpe;

    .line 26
    .line 27
    const-string v4, "Start Requesting %d slices."

    .line 28
    .line 29
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    invoke-interface {v3, v4, v8}, Llpe;->t(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    if-eqz p2, :cond_3

    .line 37
    .line 38
    new-instance v14, Ljava/util/HashSet;

    .line 39
    .line 40
    invoke-direct {v14}, Ljava/util/HashSet;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    :cond_0
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v9

    .line 51
    if-eqz v9, :cond_2

    .line 52
    .line 53
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    check-cast v9, Liny;

    .line 58
    .line 59
    invoke-virtual {v9}, Liny;->f()Lino;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    invoke-virtual {v9}, Lino;->o()Lily;

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    invoke-virtual {v1, v10}, Lips;->g(Lily;)Ljava/io/File;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-virtual {v10}, Ljava/io/File;->exists()Z

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    invoke-virtual {v9}, Lino;->o()Lily;

    .line 76
    .line 77
    .line 78
    move-result-object v11

    .line 79
    check-cast v11, Likq;

    .line 80
    .line 81
    iget-object v11, v11, Likq;->a:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v1, v11}, Lips;->b(Ljava/lang/String;)Likz;

    .line 84
    .line 85
    .line 86
    move-result-object v11

    .line 87
    invoke-static {}, Lipx;->g()Lipw;

    .line 88
    .line 89
    .line 90
    move-result-object v12

    .line 91
    const/4 v13, 0x2

    .line 92
    invoke-virtual {v12, v13}, Lipw;->d(I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v9}, Lino;->o()Lily;

    .line 96
    .line 97
    .line 98
    move-result-object v13

    .line 99
    invoke-virtual {v9}, Lino;->k()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v15

    .line 103
    sget v16, Liln;->a:I

    .line 104
    .line 105
    invoke-virtual {v12, v13}, Lipw;->c(Lily;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v9}, Lino;->d()J

    .line 109
    .line 110
    .line 111
    move-result-wide v3

    .line 112
    invoke-virtual {v12, v3, v4}, Lipw;->e(J)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v12}, Lipw;->a()Lipx;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-interface {v14, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    if-nez v10, :cond_0

    .line 123
    .line 124
    invoke-static {v13, v15}, Liln;->a(Lily;Ljava/lang/String;)Lily;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v9}, Lino;->o()Lily;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {v12, v4}, Lipw;->c(Lily;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v9}, Lino;->b()I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    invoke-virtual {v12, v4}, Lipw;->b(I)V

    .line 140
    .line 141
    .line 142
    iput-object v11, v12, Lipw;->a:Likz;

    .line 143
    .line 144
    if-nez v15, :cond_1

    .line 145
    .line 146
    invoke-virtual {v12, v3}, Lipw;->c(Lily;)V

    .line 147
    .line 148
    .line 149
    const-wide/16 v10, 0x0

    .line 150
    .line 151
    invoke-virtual {v12, v10, v11}, Lipw;->e(J)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v12}, Lipw;->a()Lipx;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-interface {v14, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_1
    const-wide/16 v10, 0x0

    .line 163
    .line 164
    invoke-virtual {v12, v3}, Lipw;->c(Lily;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v9}, Lino;->c()J

    .line 168
    .line 169
    .line 170
    move-result-wide v3

    .line 171
    invoke-virtual {v12, v3, v4}, Lipw;->e(J)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v12}, Lipw;->a()Lipx;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-interface {v14, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    invoke-static {v13}, Liln;->b(Lily;)Lily;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {v12, v3}, Lipw;->c(Lily;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v12, v10, v11}, Lipw;->e(J)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v12}, Lipw;->a()Lipx;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-interface {v14, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto/16 :goto_0

    .line 199
    .line 200
    :cond_2
    sget-object v3, Lilj;->a:Llph;

    .line 201
    .line 202
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    const/16 v4, 0xfd

    .line 207
    .line 208
    invoke-interface {v3, v5, v6, v4, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    move-object v8, v3

    .line 213
    check-cast v8, Llpe;

    .line 214
    .line 215
    invoke-interface {v14}, Ljava/util/Set;->size()I

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v10

    .line 223
    iget-object v11, v0, Lisv;->a:Ljava/lang/String;

    .line 224
    .line 225
    new-instance v3, Liss;

    .line 226
    .line 227
    invoke-direct {v3, v14}, Liss;-><init>(Ljava/util/Set;)V

    .line 228
    .line 229
    .line 230
    invoke-interface {v3}, Llab;->a()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v12

    .line 234
    const-string v9, "Attempting %d reservations for %s for %d bytes: %s"

    .line 235
    .line 236
    move-object v13, v14

    .line 237
    invoke-interface/range {v8 .. v13}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    new-instance v3, Ljava/util/ArrayList;

    .line 241
    .line 242
    invoke-direct {v3, v14}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, v3}, Lips;->o(Ljava/util/List;)V

    .line 246
    .line 247
    .line 248
    :cond_3
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    const/4 v4, 0x0

    .line 257
    if-eqz v3, :cond_5

    .line 258
    .line 259
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    check-cast v3, Liny;

    .line 264
    .line 265
    invoke-virtual {v3}, Liny;->f()Lino;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v3}, Lino;->o()Lily;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    invoke-virtual {v3}, Lino;->k()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    new-instance v6, Lios;

    .line 278
    .line 279
    invoke-direct {v6, v5, v3}, Lios;-><init>(Lily;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    iget-object v3, v0, Lisv;->a:Ljava/lang/String;

    .line 283
    .line 284
    :try_start_0
    move-object/from16 v5, p5

    .line 285
    .line 286
    check-cast v5, Lipe;

    .line 287
    .line 288
    iget-object v5, v5, Lipe;->a:Liod;

    .line 289
    .line 290
    invoke-interface {v5}, Liod;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    new-instance v7, Landroid/content/ContentValues;

    .line 295
    .line 296
    const/4 v8, 0x3

    .line 297
    invoke-direct {v7, v8}, Landroid/content/ContentValues;-><init>(I)V

    .line 298
    .line 299
    .line 300
    const-string v8, "parent_id"

    .line 301
    .line 302
    invoke-virtual {v7, v8, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    const-string v8, "pack_name"

    .line 306
    .line 307
    iget-object v9, v6, Lios;->a:Lily;

    .line 308
    .line 309
    invoke-virtual {v9}, Lily;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    invoke-virtual {v7, v8, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    const-string v8, "packing_scheme"

    .line 317
    .line 318
    iget-object v6, v6, Lios;->b:Ljava/lang/String;

    .line 319
    .line 320
    invoke-virtual {v7, v8, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    const-string v6, "pending_packs"

    .line 324
    .line 325
    invoke-virtual {v5, v6, v4, v7}, Landroid/database/sqlite/SQLiteDatabase;->replaceOrThrow(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 326
    .line 327
    .line 328
    move-result-wide v4

    .line 329
    const-wide/16 v6, 0x0

    .line 330
    .line 331
    cmp-long v8, v4, v6

    .line 332
    .line 333
    if-ltz v8, :cond_4

    .line 334
    .line 335
    goto :goto_1

    .line 336
    :cond_4
    move-object/from16 v0, p5

    .line 337
    .line 338
    check-cast v0, Lipe;

    .line 339
    .line 340
    iget-object v0, v0, Lipe;->a:Liod;

    .line 341
    .line 342
    new-instance v1, Ljava/io/IOException;

    .line 343
    .line 344
    new-instance v2, Ljava/lang/StringBuilder;

    .line 345
    .line 346
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 347
    .line 348
    .line 349
    const-string v6, "SqlitePendingPacks#add, SQL replace returned < 0, parentId: "

    .line 350
    .line 351
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    const-string v6, " rowId: "

    .line 358
    .line 359
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    invoke-interface {v0, v1}, Liod;->a(Ljava/io/IOException;)V

    .line 373
    .line 374
    .line 375
    throw v1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 376
    :catch_0
    move-exception v0

    .line 377
    move-object/from16 v1, p5

    .line 378
    .line 379
    check-cast v1, Lipe;

    .line 380
    .line 381
    iget-object v1, v1, Lipe;->a:Liod;

    .line 382
    .line 383
    const-string v2, "SqlitePendingPacks#add, SQL replace failed, parentId: "

    .line 384
    .line 385
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    new-instance v3, Ljava/io/IOException;

    .line 390
    .line 391
    invoke-direct {v3, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 392
    .line 393
    .line 394
    invoke-interface {v1, v3}, Liod;->a(Ljava/io/IOException;)V

    .line 395
    .line 396
    .line 397
    throw v3

    .line 398
    :cond_5
    new-instance v0, Ljava/util/ArrayList;

    .line 399
    .line 400
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    .line 401
    .line 402
    .line 403
    move-result v1

    .line 404
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 405
    .line 406
    .line 407
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 412
    .line 413
    .line 414
    move-result v3

    .line 415
    const/4 v5, 0x0

    .line 416
    if-eqz v3, :cond_13

    .line 417
    .line 418
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    move-object v7, v3

    .line 423
    check-cast v7, Liny;

    .line 424
    .line 425
    invoke-virtual {v7}, Liny;->f()Lino;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    invoke-virtual/range {p6 .. p6}, Lpac;->n()Ljava/lang/Iterable;

    .line 430
    .line 431
    .line 432
    move-result-object v6

    .line 433
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 434
    .line 435
    .line 436
    move-result-object v6

    .line 437
    :cond_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 438
    .line 439
    .line 440
    move-result v8

    .line 441
    const-string v9, "create"

    .line 442
    .line 443
    const-string v10, "com/google/android/libraries/micore/superpacks/packs/FetchContext"

    .line 444
    .line 445
    const-string v11, "FetchContext.java"

    .line 446
    .line 447
    if-eqz v8, :cond_7

    .line 448
    .line 449
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v8

    .line 453
    check-cast v8, Linj;

    .line 454
    .line 455
    invoke-interface {v8, v3}, Linj;->b(Lino;)Ling;

    .line 456
    .line 457
    .line 458
    move-result-object v12

    .line 459
    if-eqz v12, :cond_6

    .line 460
    .line 461
    sget-object v6, Lilj;->a:Llph;

    .line 462
    .line 463
    invoke-virtual {v6}, Llpf;->l()Lloq;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    const/16 v13, 0x42

    .line 468
    .line 469
    invoke-interface {v6, v10, v9, v13, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 470
    .line 471
    .line 472
    move-result-object v6

    .line 473
    check-cast v6, Llpe;

    .line 474
    .line 475
    invoke-interface {v8}, Linj;->a()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v13

    .line 479
    const-string v14, "Found fetcher for %s: %s"

    .line 480
    .line 481
    invoke-interface {v6, v14, v3, v13}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    goto :goto_3

    .line 485
    :cond_7
    move-object v8, v4

    .line 486
    move-object v12, v8

    .line 487
    :goto_3
    if-eqz v8, :cond_12

    .line 488
    .line 489
    invoke-static {v12}, Lhgz;->at(Ljava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    iget-object v6, v12, Ling;->b:Ljava/lang/String;

    .line 493
    .line 494
    if-eqz v6, :cond_b

    .line 495
    .line 496
    invoke-virtual/range {p6 .. p6}, Lpac;->o()Ljava/lang/Iterable;

    .line 497
    .line 498
    .line 499
    move-result-object v13

    .line 500
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 501
    .line 502
    .line 503
    move-result-object v13

    .line 504
    :cond_8
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 505
    .line 506
    .line 507
    move-result v14

    .line 508
    if-eqz v14, :cond_9

    .line 509
    .line 510
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v14

    .line 514
    check-cast v14, Litd;

    .line 515
    .line 516
    invoke-static {v6}, Litd;->f(Ljava/lang/String;)Z

    .line 517
    .line 518
    .line 519
    move-result v15

    .line 520
    if-eqz v15, :cond_8

    .line 521
    .line 522
    sget-object v13, Lilj;->a:Llph;

    .line 523
    .line 524
    invoke-virtual {v13}, Llpf;->l()Lloq;

    .line 525
    .line 526
    .line 527
    move-result-object v13

    .line 528
    const/16 v15, 0x53

    .line 529
    .line 530
    invoke-interface {v13, v10, v9, v15, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 531
    .line 532
    .line 533
    move-result-object v13

    .line 534
    check-cast v13, Llpe;

    .line 535
    .line 536
    const-string v15, "ZipUnpacker"

    .line 537
    .line 538
    const-string v4, "Found unpacker for %s: %s"

    .line 539
    .line 540
    invoke-interface {v13, v4, v3, v15}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    goto :goto_4

    .line 544
    :cond_9
    const/4 v14, 0x0

    .line 545
    :goto_4
    if-eqz v14, :cond_a

    .line 546
    .line 547
    goto :goto_5

    .line 548
    :cond_a
    new-instance v0, Lisk;

    .line 549
    .line 550
    invoke-direct {v0, v3, v6}, Lisk;-><init>(Lino;Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    throw v0

    .line 554
    :cond_b
    const/4 v14, 0x0

    .line 555
    :goto_5
    invoke-virtual {v3}, Lino;->h()Llgq;

    .line 556
    .line 557
    .line 558
    move-result-object v4

    .line 559
    move-object v6, v4

    .line 560
    check-cast v6, Llmc;

    .line 561
    .line 562
    iget v6, v6, Llmc;->c:I

    .line 563
    .line 564
    const/4 v13, 0x0

    .line 565
    :goto_6
    if-ge v5, v6, :cond_10

    .line 566
    .line 567
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v15

    .line 571
    check-cast v15, Ljava/lang/String;

    .line 572
    .line 573
    invoke-virtual/range {p6 .. p6}, Lpac;->p()Ljava/lang/Iterable;

    .line 574
    .line 575
    .line 576
    move-result-object v16

    .line 577
    invoke-interface/range {v16 .. v16}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 578
    .line 579
    .line 580
    move-result-object v16

    .line 581
    :goto_7
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 582
    .line 583
    .line 584
    move-result v17

    .line 585
    if-eqz v17, :cond_d

    .line 586
    .line 587
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object v17

    .line 591
    check-cast v17, Liqn;

    .line 592
    .line 593
    if-eqz v15, :cond_c

    .line 594
    .line 595
    invoke-static {v15}, Lhgz;->p(Ljava/lang/String;)Liqo;

    .line 596
    .line 597
    .line 598
    move-result-object v18

    .line 599
    if-eqz v18, :cond_c

    .line 600
    .line 601
    sget-object v16, Lilj;->a:Llph;

    .line 602
    .line 603
    move-object/from16 p0, v1

    .line 604
    .line 605
    invoke-virtual/range {v16 .. v16}, Llpf;->m()Lloq;

    .line 606
    .line 607
    .line 608
    move-result-object v1

    .line 609
    move-object/from16 p3, v4

    .line 610
    .line 611
    const/16 v4, 0x67

    .line 612
    .line 613
    invoke-interface {v1, v10, v9, v4, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 614
    .line 615
    .line 616
    move-result-object v1

    .line 617
    check-cast v1, Llpe;

    .line 618
    .line 619
    const-string v4, "ChecksumValidator"

    .line 620
    .line 621
    move/from16 v18, v6

    .line 622
    .line 623
    const-string v6, "Found validator for %s: %s"

    .line 624
    .line 625
    invoke-interface {v1, v6, v3, v4}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 626
    .line 627
    .line 628
    move-object/from16 v1, v17

    .line 629
    .line 630
    goto :goto_8

    .line 631
    :cond_c
    move-object/from16 p0, v1

    .line 632
    .line 633
    move-object/from16 p3, v4

    .line 634
    .line 635
    move/from16 v18, v6

    .line 636
    .line 637
    move-object/from16 v1, p0

    .line 638
    .line 639
    move-object/from16 v4, p3

    .line 640
    .line 641
    move/from16 v6, v18

    .line 642
    .line 643
    goto :goto_7

    .line 644
    :cond_d
    move-object/from16 p0, v1

    .line 645
    .line 646
    move-object/from16 p3, v4

    .line 647
    .line 648
    move/from16 v18, v6

    .line 649
    .line 650
    const/4 v1, 0x0

    .line 651
    :goto_8
    if-eqz v1, :cond_f

    .line 652
    .line 653
    if-nez v13, :cond_e

    .line 654
    .line 655
    new-instance v13, Llgu;

    .line 656
    .line 657
    invoke-direct {v13}, Llgu;-><init>()V

    .line 658
    .line 659
    .line 660
    :cond_e
    invoke-virtual {v13, v15, v1}, Llgu;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 661
    .line 662
    .line 663
    add-int/lit8 v5, v5, 0x1

    .line 664
    .line 665
    move-object/from16 v1, p0

    .line 666
    .line 667
    move-object/from16 v4, p3

    .line 668
    .line 669
    move/from16 v6, v18

    .line 670
    .line 671
    goto :goto_6

    .line 672
    :cond_f
    new-instance v0, Lisl;

    .line 673
    .line 674
    invoke-direct {v0, v3, v15}, Lisl;-><init>(Lino;Ljava/lang/String;)V

    .line 675
    .line 676
    .line 677
    throw v0

    .line 678
    :cond_10
    move-object/from16 p0, v1

    .line 679
    .line 680
    if-nez v13, :cond_11

    .line 681
    .line 682
    sget-object v1, Llmh;->a:Llgy;

    .line 683
    .line 684
    goto :goto_9

    .line 685
    :cond_11
    invoke-virtual {v13}, Llgu;->b()Llgy;

    .line 686
    .line 687
    .line 688
    move-result-object v1

    .line 689
    :goto_9
    move-object v11, v1

    .line 690
    invoke-virtual {v3}, Lino;->o()Lily;

    .line 691
    .line 692
    .line 693
    move-result-object v1

    .line 694
    check-cast v1, Likq;

    .line 695
    .line 696
    iget-object v1, v1, Likq;->a:Ljava/lang/String;

    .line 697
    .line 698
    move-object/from16 v4, p6

    .line 699
    .line 700
    invoke-virtual {v4, v1}, Lpac;->m(Ljava/lang/String;)Likz;

    .line 701
    .line 702
    .line 703
    move-result-object v1

    .line 704
    new-instance v3, Liqj;

    .line 705
    .line 706
    move-object v6, v3

    .line 707
    move-object v9, v12

    .line 708
    move-object v10, v14

    .line 709
    move-object v12, v1

    .line 710
    invoke-direct/range {v6 .. v12}, Liqj;-><init>(Liny;Linj;Ling;Litd;Llgy;Likz;)V

    .line 711
    .line 712
    .line 713
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 714
    .line 715
    .line 716
    move-object/from16 v1, p0

    .line 717
    .line 718
    const/4 v4, 0x0

    .line 719
    goto/16 :goto_2

    .line 720
    .line 721
    :cond_12
    new-instance v0, Lisj;

    .line 722
    .line 723
    invoke-direct {v0, v3}, Lisj;-><init>(Lino;)V

    .line 724
    .line 725
    .line 726
    throw v0

    .line 727
    :cond_13
    new-instance v1, Ljava/util/HashMap;

    .line 728
    .line 729
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 730
    .line 731
    .line 732
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 733
    .line 734
    .line 735
    move-result-object v0

    .line 736
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 737
    .line 738
    .line 739
    move-result v3

    .line 740
    if-eqz v3, :cond_15

    .line 741
    .line 742
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v3

    .line 746
    check-cast v3, Lirl;

    .line 747
    .line 748
    invoke-virtual {v3}, Lirl;->d()Liny;

    .line 749
    .line 750
    .line 751
    move-result-object v4

    .line 752
    invoke-virtual {v4}, Liny;->f()Lino;

    .line 753
    .line 754
    .line 755
    move-result-object v4

    .line 756
    invoke-virtual {v3}, Lirl;->d()Liny;

    .line 757
    .line 758
    .line 759
    move-result-object v6

    .line 760
    invoke-virtual {v6}, Liny;->f()Lino;

    .line 761
    .line 762
    .line 763
    move-result-object v7

    .line 764
    invoke-virtual {v7}, Lino;->o()Lily;

    .line 765
    .line 766
    .line 767
    move-result-object v7

    .line 768
    sget-object v8, Lilj;->c:Llph;

    .line 769
    .line 770
    invoke-virtual {v8}, Llpf;->l()Lloq;

    .line 771
    .line 772
    .line 773
    move-result-object v8

    .line 774
    const/16 v9, 0xf2

    .line 775
    .line 776
    const-string v10, "com/google/android/libraries/micore/superpacks/packs/FetchPipeline"

    .line 777
    .line 778
    const-string v11, "request"

    .line 779
    .line 780
    const-string v12, "FetchPipeline.java"

    .line 781
    .line 782
    invoke-interface {v8, v10, v11, v9, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 783
    .line 784
    .line 785
    move-result-object v8

    .line 786
    check-cast v8, Llpe;

    .line 787
    .line 788
    const-string v9, "Fetch pipeline requesting slice %s"

    .line 789
    .line 790
    invoke-interface {v8, v9, v6}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 791
    .line 792
    .line 793
    iget-object v6, v2, Losh;->c:Ljava/lang/Object;

    .line 794
    .line 795
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    move-result-object v6

    .line 799
    check-cast v6, Liru;

    .line 800
    .line 801
    const/4 v8, 0x1

    .line 802
    if-eqz v6, :cond_14

    .line 803
    .line 804
    sget-object v9, Lilj;->c:Llph;

    .line 805
    .line 806
    invoke-virtual {v9}, Llpf;->l()Lloq;

    .line 807
    .line 808
    .line 809
    move-result-object v9

    .line 810
    const/16 v13, 0xf7

    .line 811
    .line 812
    invoke-interface {v9, v10, v11, v13, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 813
    .line 814
    .line 815
    move-result-object v9

    .line 816
    check-cast v9, Llpe;

    .line 817
    .line 818
    const-string v10, "There is a pending fetch request for %s"

    .line 819
    .line 820
    invoke-interface {v9, v10, v7}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 821
    .line 822
    .line 823
    iget-object v9, v6, Liru;->b:Ljava/lang/Object;

    .line 824
    .line 825
    invoke-interface {v9, v8}, Lman;->cancel(Z)Z

    .line 826
    .line 827
    .line 828
    iget-object v6, v6, Liru;->c:Ljava/lang/Object;

    .line 829
    .line 830
    check-cast v6, Lilb;

    .line 831
    .line 832
    invoke-virtual {v6}, Lilb;->b()V

    .line 833
    .line 834
    .line 835
    :cond_14
    new-instance v6, Liru;

    .line 836
    .line 837
    invoke-direct {v6, v3}, Liru;-><init>(Lirl;)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v2, v6}, Losh;->f(Liru;)Lman;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    new-array v8, v8, [Lman;

    .line 845
    .line 846
    aput-object v3, v8, v5

    .line 847
    .line 848
    invoke-static {v8}, Lmgb;->T([Lman;)Lngw;

    .line 849
    .line 850
    .line 851
    move-result-object v8

    .line 852
    new-instance v9, Lirm;

    .line 853
    .line 854
    invoke-direct {v9, v2, v7, v3}, Lirm;-><init>(Losh;Lily;Lman;)V

    .line 855
    .line 856
    .line 857
    iget-object v3, v2, Losh;->a:Ljava/lang/Object;

    .line 858
    .line 859
    invoke-virtual {v8, v9, v3}, Lngw;->b(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 860
    .line 861
    .line 862
    move-result-object v3

    .line 863
    iput-object v3, v6, Liru;->b:Ljava/lang/Object;

    .line 864
    .line 865
    iget-object v8, v2, Losh;->c:Ljava/lang/Object;

    .line 866
    .line 867
    invoke-interface {v8, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 868
    .line 869
    .line 870
    invoke-static {v3}, Lmgb;->J(Lman;)Lman;

    .line 871
    .line 872
    .line 873
    move-result-object v3

    .line 874
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 875
    .line 876
    .line 877
    goto/16 :goto_a

    .line 878
    .line 879
    :cond_15
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    invoke-static {v0}, Lmgb;->S(Ljava/lang/Iterable;)Lngw;

    .line 884
    .line 885
    .line 886
    move-result-object v0

    .line 887
    new-instance v2, List;

    .line 888
    .line 889
    move-object/from16 v3, p1

    .line 890
    .line 891
    invoke-direct {v2, v3, v1}, List;-><init>(Ljava/util/Collection;Ljava/util/Map;)V

    .line 892
    .line 893
    .line 894
    move-object/from16 v1, p4

    .line 895
    .line 896
    invoke-virtual {v0, v2, v1}, Lngw;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 897
    .line 898
    .line 899
    move-result-object v0

    .line 900
    return-object v0
.end method
