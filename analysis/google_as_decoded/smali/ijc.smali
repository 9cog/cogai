.class public final Lijc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Limj;


# static fields
.field private static final a:Lilv;


# instance fields
.field private final b:Liib;

.field private final d:Lict;

.field private final e:Lidq;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Likp;

    .line 2
    .line 3
    const-wide/16 v1, -0x1

    .line 4
    .line 5
    invoke-direct {v0, v1, v2, v1, v2}, Likp;-><init>(JJ)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lijc;->a:Lilv;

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
.end method

.method public constructor <init>(Lidq;Lict;Liib;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lijc;->e:Lidq;

    .line 5
    .line 6
    iput-object p2, p0, Lijc;->d:Lict;

    .line 7
    .line 8
    iput-object p3, p0, Lijc;->b:Liib;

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

.method private static a(J)Ljava/lang/String;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p0, v0

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string p0, "?"

    .line 13
    .line 14
    :goto_0
    return-object p0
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
.method public final v(Ljava/io/PrintWriter;Z)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    :try_start_0
    iget-object v2, v0, Lijc;->e:Lidq;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-virtual {v2, v3}, Lidq;->b(Z)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const-string v4, "## Fetch progress status report"

    .line 20
    .line 21
    invoke-virtual {v1, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Limq;->a()Limp;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    const/16 v5, 0x7c

    .line 29
    .line 30
    invoke-virtual {v4, v5}, Limp;->b(C)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lina;->a()Limo;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const/4 v6, 0x0

    .line 38
    invoke-virtual {v5, v6}, Limo;->e(Z)V

    .line 39
    .line 40
    .line 41
    const-string v7, "id"

    .line 42
    .line 43
    iput-object v7, v4, Limp;->a:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v4}, Limp;->a()Limq;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-virtual {v5, v7}, Limo;->b(Limq;)V

    .line 50
    .line 51
    .line 52
    const-string v7, "progress"

    .line 53
    .line 54
    iput-object v7, v4, Limp;->a:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v4, v3}, Limp;->c(Z)V

    .line 57
    .line 58
    .line 59
    const/16 v7, 0x32

    .line 60
    .line 61
    invoke-virtual {v4, v7}, Limp;->e(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Limp;->a()Limq;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    invoke-virtual {v5, v7}, Limo;->b(Limq;)V

    .line 69
    .line 70
    .line 71
    const-string v7, "cur/total bytes"

    .line 72
    .line 73
    iput-object v7, v4, Limp;->a:Ljava/lang/String;

    .line 74
    .line 75
    const/16 v7, 0x10

    .line 76
    .line 77
    invoke-virtual {v4, v7}, Limp;->e(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4}, Limp;->a()Limq;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-virtual {v5, v7}, Limo;->b(Limq;)V

    .line 85
    .line 86
    .line 87
    const-string v7, "%"

    .line 88
    .line 89
    iput-object v7, v4, Limp;->a:Ljava/lang/String;

    .line 90
    .line 91
    const/16 v7, 0x8

    .line 92
    .line 93
    invoke-virtual {v4, v7}, Limp;->d(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4}, Limp;->a()Limq;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v5, v4}, Limo;->b(Limq;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 108
    .line 109
    .line 110
    move-result v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4

    .line 111
    if-eqz v4, :cond_15

    .line 112
    .line 113
    :try_start_1
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    check-cast v4, Liom;

    .line 118
    .line 119
    invoke-virtual {v4}, Liom;->l()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v7
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3

    .line 123
    :try_start_2
    invoke-static {v7}, Lily;->d(Ljava/lang/String;)Lily;

    .line 124
    .line 125
    .line 126
    move-result-object v8
    :try_end_2
    .catch Lils; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 127
    :try_start_3
    iget-object v9, v0, Lijc;->b:Liib;

    .line 128
    .line 129
    new-instance v10, Ljava/util/HashSet;

    .line 130
    .line 131
    invoke-direct {v10}, Ljava/util/HashSet;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-static {v10}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    new-instance v11, Lihz;

    .line 138
    .line 139
    invoke-direct {v11, v10, v6}, Lihz;-><init>(Ljava/util/HashSet;I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v9, v11}, Liib;->e(Lihn;)V

    .line 143
    .line 144
    .line 145
    iget-object v9, v0, Lijc;->b:Liib;

    .line 146
    .line 147
    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    :catch_0
    :cond_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v11
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    .line 155
    const/4 v12, 0x0

    .line 156
    if-eqz v11, :cond_2

    .line 157
    .line 158
    :try_start_4
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v11

    .line 162
    check-cast v11, Linc;

    .line 163
    .line 164
    invoke-virtual {v11}, Linc;->b()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v13

    .line 168
    move-object v14, v8

    .line 169
    check-cast v14, Likq;

    .line 170
    .line 171
    iget-object v14, v14, Likq;->a:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v13
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4

    .line 177
    if-eqz v13, :cond_1

    .line 178
    .line 179
    :try_start_5
    invoke-virtual {v11}, Linc;->b()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v13

    .line 183
    invoke-virtual {v11}, Linc;->a()I

    .line 184
    .line 185
    .line 186
    move-result v11

    .line 187
    invoke-virtual {v9, v13, v11, v3}, Liib;->b(Ljava/lang/String;IZ)Lijj;

    .line 188
    .line 189
    .line 190
    move-result-object v11
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Liiv; {:try_start_5 .. :try_end_5} :catch_0

    .line 191
    if-eqz v11, :cond_1

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_2
    move-object v11, v12

    .line 195
    :goto_1
    if-nez v11, :cond_3

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_3
    :try_start_6
    invoke-virtual {v11, v8}, Lijj;->g(Lily;)Lino;

    .line 199
    .line 200
    .line 201
    move-result-object v12
    :try_end_6
    .catch Ljava/lang/IllegalArgumentException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 202
    :catch_1
    :goto_2
    if-nez v12, :cond_4

    .line 203
    .line 204
    :try_start_7
    sget-object v8, Lijc;->a:Lilv;
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4

    .line 205
    .line 206
    move v0, v3

    .line 207
    move-object/from16 v17, v4

    .line 208
    .line 209
    goto/16 :goto_7

    .line 210
    .line 211
    :cond_4
    :try_start_8
    iget-object v8, v0, Lijc;->d:Lict;

    .line 212
    .line 213
    invoke-virtual {v12}, Lino;->o()Lily;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    invoke-virtual {v12}, Lino;->m()Z

    .line 218
    .line 219
    .line 220
    move-result v10
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_3

    .line 221
    if-eqz v10, :cond_5

    .line 222
    .line 223
    :try_start_9
    invoke-virtual {v12}, Lino;->d()J

    .line 224
    .line 225
    .line 226
    move-result-wide v15
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4

    .line 227
    move-wide v13, v15

    .line 228
    goto :goto_3

    .line 229
    :cond_5
    const-wide/16 v13, -0x1

    .line 230
    .line 231
    :goto_3
    :try_start_a
    sget v11, Liln;->a:I

    .line 232
    .line 233
    iget-object v11, v8, Lict;->a:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v11, Lips;

    .line 236
    .line 237
    invoke-virtual {v11, v9}, Lips;->g(Lily;)Ljava/io/File;

    .line 238
    .line 239
    .line 240
    move-result-object v11

    .line 241
    iget-object v6, v8, Lict;->b:Ljava/lang/Object;

    .line 242
    .line 243
    check-cast v6, Lilg;

    .line 244
    .line 245
    move-object/from16 v17, v4

    .line 246
    .line 247
    invoke-virtual {v6, v11}, Lilg;->a(Ljava/io/File;)J

    .line 248
    .line 249
    .line 250
    move-result-wide v3

    .line 251
    invoke-static {v11, v13, v14, v3, v4}, Lict;->a(Ljava/io/File;JJ)Z

    .line 252
    .line 253
    .line 254
    move-result v6
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_3

    .line 255
    if-eqz v6, :cond_6

    .line 256
    .line 257
    :try_start_b
    new-instance v6, Lijb;

    .line 258
    .line 259
    const/4 v8, 0x4

    .line 260
    invoke-direct {v6, v8, v3, v4}, Lijb;-><init>(IJ)V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_4

    .line 261
    .line 262
    .line 263
    :goto_4
    const/4 v0, 0x1

    .line 264
    goto :goto_6

    .line 265
    :cond_6
    :try_start_c
    invoke-static {v9}, Liln;->b(Lily;)Lily;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    iget-object v4, v8, Lict;->a:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast v4, Lips;

    .line 272
    .line 273
    invoke-virtual {v4, v3}, Lips;->g(Lily;)Ljava/io/File;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    iget-object v4, v8, Lict;->b:Ljava/lang/Object;

    .line 278
    .line 279
    check-cast v4, Lilg;

    .line 280
    .line 281
    invoke-virtual {v4, v3}, Lilg;->a(Ljava/io/File;)J

    .line 282
    .line 283
    .line 284
    move-result-wide v0

    .line 285
    invoke-static {v3, v13, v14, v0, v1}, Lict;->a(Ljava/io/File;JJ)Z

    .line 286
    .line 287
    .line 288
    move-result v3

    .line 289
    if-eqz v3, :cond_7

    .line 290
    .line 291
    new-instance v6, Lijb;

    .line 292
    .line 293
    const/4 v3, 0x3

    .line 294
    invoke-direct {v6, v3, v0, v1}, Lijb;-><init>(IJ)V

    .line 295
    .line 296
    .line 297
    goto :goto_4

    .line 298
    :cond_7
    invoke-virtual {v12}, Lino;->k()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-static {v9, v0}, Liln;->a(Lily;Ljava/lang/String;)Lily;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    iget-object v1, v8, Lict;->a:Ljava/lang/Object;

    .line 307
    .line 308
    check-cast v1, Lips;

    .line 309
    .line 310
    invoke-virtual {v1, v0}, Lips;->g(Lily;)Ljava/io/File;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    iget-object v1, v8, Lict;->b:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast v1, Lilg;

    .line 317
    .line 318
    invoke-virtual {v1, v0}, Lilg;->a(Ljava/io/File;)J

    .line 319
    .line 320
    .line 321
    move-result-wide v3

    .line 322
    if-eqz v10, :cond_8

    .line 323
    .line 324
    invoke-static {v12}, Lhgz;->m(Lino;)J

    .line 325
    .line 326
    .line 327
    move-result-wide v13

    .line 328
    goto :goto_5

    .line 329
    :cond_8
    const-wide/16 v13, -0x1

    .line 330
    .line 331
    :goto_5
    invoke-static {v0, v13, v14, v3, v4}, Lict;->a(Ljava/io/File;JJ)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-eqz v0, :cond_9

    .line 336
    .line 337
    new-instance v6, Lijb;

    .line 338
    .line 339
    const/4 v0, 0x2

    .line 340
    invoke-direct {v6, v0, v3, v4}, Lijb;-><init>(IJ)V

    .line 341
    .line 342
    .line 343
    goto :goto_4

    .line 344
    :cond_9
    new-instance v6, Lijb;

    .line 345
    .line 346
    const/4 v0, 0x1

    .line 347
    invoke-direct {v6, v0, v3, v4}, Lijb;-><init>(IJ)V

    .line 348
    .line 349
    .line 350
    :goto_6
    iget-wide v3, v6, Lijb;->a:J

    .line 351
    .line 352
    invoke-virtual {v12}, Lino;->d()J

    .line 353
    .line 354
    .line 355
    move-result-wide v8

    .line 356
    new-instance v1, Likp;

    .line 357
    .line 358
    invoke-direct {v1, v3, v4, v8, v9}, Likp;-><init>(JJ)V

    .line 359
    .line 360
    .line 361
    move-object v8, v1

    .line 362
    goto :goto_7

    .line 363
    :catch_2
    move v0, v3

    .line 364
    move-object/from16 v17, v4

    .line 365
    .line 366
    sget-object v8, Lijc;->a:Lilv;

    .line 367
    .line 368
    :goto_7
    if-eqz p2, :cond_a

    .line 369
    .line 370
    invoke-virtual/range {v17 .. v17}, Liom;->f()Lily;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    check-cast v1, Likq;

    .line 375
    .line 376
    iget-object v1, v1, Likq;->a:Ljava/lang/String;

    .line 377
    .line 378
    invoke-static {v1, v7}, Lina;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v7

    .line 382
    :cond_a
    move-object v1, v8

    .line 383
    check-cast v1, Likp;

    .line 384
    .line 385
    iget-object v1, v1, Likp;->c:Ljava/lang/String;

    .line 386
    .line 387
    if-nez v1, :cond_13

    .line 388
    .line 389
    monitor-enter v8
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_3

    .line 390
    :try_start_d
    move-object v1, v8

    .line 391
    check-cast v1, Likp;

    .line 392
    .line 393
    iget-object v1, v1, Likp;->c:Ljava/lang/String;

    .line 394
    .line 395
    if-nez v1, :cond_12

    .line 396
    .line 397
    invoke-virtual {v8}, Lilv;->c()F

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    const/high16 v3, 0x42a00000    # 80.0f

    .line 402
    .line 403
    mul-float/2addr v1, v3

    .line 404
    float-to-int v1, v1

    .line 405
    if-gez v1, :cond_b

    .line 406
    .line 407
    const-string v1, "?"

    .line 408
    .line 409
    goto :goto_a

    .line 410
    :cond_b
    const/16 v3, 0x50

    .line 411
    .line 412
    if-ne v1, v3, :cond_f

    .line 413
    .line 414
    move-object v1, v8

    .line 415
    check-cast v1, Likp;

    .line 416
    .line 417
    iget-object v1, v1, Likp;->d:Ljava/lang/String;

    .line 418
    .line 419
    if-nez v1, :cond_e

    .line 420
    .line 421
    monitor-enter v8
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 422
    :try_start_e
    move-object v1, v8

    .line 423
    check-cast v1, Likp;

    .line 424
    .line 425
    iget-object v1, v1, Likp;->d:Ljava/lang/String;

    .line 426
    .line 427
    if-nez v1, :cond_d

    .line 428
    .line 429
    invoke-static {v3}, Lilv;->e(I)Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    move-object v3, v8

    .line 434
    check-cast v3, Likp;

    .line 435
    .line 436
    iput-object v1, v3, Likp;->d:Ljava/lang/String;

    .line 437
    .line 438
    move-object v1, v8

    .line 439
    check-cast v1, Likp;

    .line 440
    .line 441
    iget-object v1, v1, Likp;->d:Ljava/lang/String;

    .line 442
    .line 443
    if-eqz v1, :cond_c

    .line 444
    .line 445
    goto :goto_8

    .line 446
    :cond_c
    new-instance v0, Ljava/lang/NullPointerException;

    .line 447
    .line 448
    const-string v1, "fullProgressBar() cannot return null"

    .line 449
    .line 450
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    throw v0

    .line 454
    :cond_d
    :goto_8
    monitor-exit v8

    .line 455
    goto :goto_9

    .line 456
    :catchall_0
    move-exception v0

    .line 457
    monitor-exit v8
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 458
    :try_start_f
    throw v0

    .line 459
    :cond_e
    :goto_9
    move-object v1, v8

    .line 460
    check-cast v1, Likp;

    .line 461
    .line 462
    iget-object v1, v1, Likp;->d:Ljava/lang/String;

    .line 463
    .line 464
    goto :goto_a

    .line 465
    :cond_f
    if-nez v1, :cond_10

    .line 466
    .line 467
    const-string v1, "o"

    .line 468
    .line 469
    goto :goto_a

    .line 470
    :cond_10
    invoke-static {v1}, Lilv;->e(I)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v1

    .line 474
    :goto_a
    move-object v3, v8

    .line 475
    check-cast v3, Likp;

    .line 476
    .line 477
    iput-object v1, v3, Likp;->c:Ljava/lang/String;

    .line 478
    .line 479
    move-object v1, v8

    .line 480
    check-cast v1, Likp;

    .line 481
    .line 482
    iget-object v1, v1, Likp;->c:Ljava/lang/String;

    .line 483
    .line 484
    if-eqz v1, :cond_11

    .line 485
    .line 486
    goto :goto_b

    .line 487
    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    .line 488
    .line 489
    const-string v1, "progressBar() cannot return null"

    .line 490
    .line 491
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    throw v0

    .line 495
    :cond_12
    :goto_b
    monitor-exit v8

    .line 496
    goto :goto_c

    .line 497
    :catchall_1
    move-exception v0

    .line 498
    monitor-exit v8
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 499
    :try_start_10
    throw v0

    .line 500
    :cond_13
    :goto_c
    move-object v1, v8

    .line 501
    check-cast v1, Likp;

    .line 502
    .line 503
    iget-object v1, v1, Likp;->c:Ljava/lang/String;

    .line 504
    .line 505
    move-object v3, v8

    .line 506
    check-cast v3, Likp;

    .line 507
    .line 508
    iget-wide v3, v3, Likp;->a:J

    .line 509
    .line 510
    invoke-static {v3, v4}, Lijc;->a(J)Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    move-object v4, v8

    .line 515
    check-cast v4, Likp;

    .line 516
    .line 517
    iget-wide v9, v4, Likp;->b:J

    .line 518
    .line 519
    invoke-static {v9, v10}, Lijc;->a(J)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v4

    .line 523
    new-instance v6, Ljava/lang/StringBuilder;

    .line 524
    .line 525
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 526
    .line 527
    .line 528
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    const-string v3, "/"

    .line 532
    .line 533
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    .line 535
    .line 536
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    invoke-virtual {v8}, Lilv;->c()F

    .line 544
    .line 545
    .line 546
    move-result v4

    .line 547
    const/high16 v6, 0x42c80000    # 100.0f

    .line 548
    .line 549
    mul-float/2addr v4, v6

    .line 550
    const/4 v6, 0x0

    .line 551
    cmpl-float v6, v4, v6

    .line 552
    .line 553
    if-ltz v6, :cond_14

    .line 554
    .line 555
    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 556
    .line 557
    const-string v8, "%.2f"

    .line 558
    .line 559
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 560
    .line 561
    .line 562
    move-result-object v4

    .line 563
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v4

    .line 567
    invoke-static {v6, v8, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v4

    .line 571
    goto :goto_d

    .line 572
    :cond_14
    const-string v4, "?"

    .line 573
    .line 574
    :goto_d
    filled-new-array {v7, v1, v3, v4}, [Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v1

    .line 578
    invoke-virtual {v5, v1}, Limo;->c([Ljava/lang/Object;)V

    .line 579
    .line 580
    .line 581
    move-object/from16 v1, p1

    .line 582
    .line 583
    move v3, v0

    .line 584
    const/4 v6, 0x0

    .line 585
    move-object/from16 v0, p0

    .line 586
    .line 587
    goto/16 :goto_0

    .line 588
    .line 589
    :cond_15
    invoke-virtual {v5}, Limo;->a()Limt;

    .line 590
    .line 591
    .line 592
    move-result-object v0
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_3

    .line 593
    move-object/from16 v1, p1

    .line 594
    .line 595
    :try_start_11
    invoke-virtual {v0, v1}, Limt;->m(Ljava/io/PrintWriter;)V
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_4

    .line 596
    .line 597
    .line 598
    return-void

    .line 599
    :catch_3
    move-exception v0

    .line 600
    move-object/from16 v1, p1

    .line 601
    .line 602
    goto :goto_e

    .line 603
    :catch_4
    move-exception v0

    .line 604
    :goto_e
    invoke-virtual {v0}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    const-string v2, "Error printing progress status report: %s\n"

    .line 613
    .line 614
    invoke-virtual {v1, v2, v0}, Ljava/io/PrintWriter;->printf(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 615
    .line 616
    .line 617
    return-void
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
