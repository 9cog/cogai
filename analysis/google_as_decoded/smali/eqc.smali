.class public final Leqc;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field final synthetic a:Leps;

.field final synthetic b:Leqe;


# direct methods
.method public constructor <init>(Leqe;Leps;)V
    .locals 0

    .line 1
    iput-object p2, p0, Leqc;->a:Leps;

    .line 2
    .line 3
    iput-object p1, p0, Leqc;->b:Leqe;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final a(Ljava/lang/String;Lkbg;)V
    .locals 5

    .line 1
    sget-object v0, Leqe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onRequestFailed"

    .line 10
    .line 11
    const/16 v2, 0x43

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$1"

    .line 14
    .line 15
    const-string v4, "SurveyManagerImpl.java"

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
    const-string v1, "onRequestFailed triggerId = %s, errorType = %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1, p2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Leqc;->a:Leps;

    .line 29
    .line 30
    iget-object p0, p0, Leps;->b:Landroid/app/Activity;

    .line 31
    .line 32
    const/4 p1, 0x4

    .line 33
    invoke-static {p0, p1}, Leqe;->a(Landroid/app/Activity;I)V

    .line 34
    .line 35
    .line 36
    return-void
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

.method public final b(Lkbs;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v0, v0, Leqc;->a:Leps;

    .line 6
    .line 7
    iget-object v2, v0, Leps;->b:Landroid/app/Activity;

    .line 8
    .line 9
    if-eqz v2, :cond_47

    .line 10
    .line 11
    sget-object v3, Lkbe;->b:Lkbe;

    .line 12
    .line 13
    sget-object v4, Lkbd;->a:Lkbd;

    .line 14
    .line 15
    const/16 v5, 0x154

    .line 16
    .line 17
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget v7, v0, Leps;->f:I

    .line 25
    .line 26
    sget-object v8, Lkbd;->c:Lkbd;

    .line 27
    .line 28
    if-eqz v8, :cond_0

    .line 29
    .line 30
    move-object v4, v8

    .line 31
    :cond_0
    new-instance v8, Lpac;

    .line 32
    .line 33
    const/4 v9, 0x0

    .line 34
    invoke-direct {v8, v0, v9}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 35
    .line 36
    .line 37
    sget-object v9, Lkbk;->a:Lkbk;

    .line 38
    .line 39
    new-instance v10, Lkcs;

    .line 40
    .line 41
    invoke-direct {v10}, Lkcs;-><init>()V

    .line 42
    .line 43
    .line 44
    sget-object v11, Lkbk;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 45
    .line 46
    monitor-enter v11

    .line 47
    :try_start_0
    sget-object v0, Lmtw;->a:Lmtw;

    .line 48
    .line 49
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 50
    .line 51
    .line 52
    move-result-object v12

    .line 53
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    iget-object v0, v12, Lmns;->b:Lmnz;

    .line 57
    .line 58
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    invoke-virtual {v12}, Lmns;->o()V

    .line 65
    .line 66
    .line 67
    :cond_1
    iget-object v0, v12, Lmns;->b:Lmnz;

    .line 68
    .line 69
    check-cast v0, Lmtw;

    .line 70
    .line 71
    iget v6, v0, Lmtw;->b:I

    .line 72
    .line 73
    const/4 v13, 0x1

    .line 74
    or-int/2addr v6, v13

    .line 75
    iput v6, v0, Lmtw;->b:I

    .line 76
    .line 77
    iput v5, v0, Lmtw;->c:I

    .line 78
    .line 79
    sget-object v0, Lkcr;->c:Lkgj;

    .line 80
    .line 81
    sget-object v0, Lkcr;->b:Landroid/content/Context;

    .line 82
    .line 83
    invoke-static {}, Lkcr;->d()V

    .line 84
    .line 85
    .line 86
    const/4 v6, 0x4

    .line 87
    const/4 v15, 0x2

    .line 88
    if-eqz v4, :cond_6

    .line 89
    .line 90
    invoke-virtual {v4}, Lkbd;->ordinal()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    if-eq v0, v13, :cond_3

    .line 97
    .line 98
    if-eq v0, v15, :cond_2

    .line 99
    .line 100
    const/4 v0, 0x0

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    move v0, v15

    .line 103
    goto :goto_0

    .line 104
    :cond_3
    move v0, v6

    .line 105
    goto :goto_0

    .line 106
    :cond_4
    const/4 v0, 0x3

    .line 107
    :goto_0
    iget-object v5, v12, Lmns;->b:Lmnz;

    .line 108
    .line 109
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-nez v5, :cond_5

    .line 114
    .line 115
    invoke-virtual {v12}, Lmns;->o()V

    .line 116
    .line 117
    .line 118
    :cond_5
    iget-object v5, v12, Lmns;->b:Lmnz;

    .line 119
    .line 120
    check-cast v5, Lmtw;

    .line 121
    .line 122
    invoke-static {v0}, La;->I(I)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    iput v0, v5, Lmtw;->e:I

    .line 127
    .line 128
    iget v0, v5, Lmtw;->b:I

    .line 129
    .line 130
    or-int/2addr v0, v15

    .line 131
    iput v0, v5, Lmtw;->b:I

    .line 132
    .line 133
    :cond_6
    if-eqz v3, :cond_a

    .line 134
    .line 135
    invoke-virtual {v3}, Lkbe;->ordinal()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_8

    .line 140
    .line 141
    if-eq v0, v13, :cond_7

    .line 142
    .line 143
    const/4 v0, 0x0

    .line 144
    goto :goto_1

    .line 145
    :cond_7
    const/4 v0, 0x3

    .line 146
    goto :goto_1

    .line 147
    :cond_8
    move v0, v6

    .line 148
    :goto_1
    iget-object v5, v12, Lmns;->b:Lmnz;

    .line 149
    .line 150
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    if-nez v5, :cond_9

    .line 155
    .line 156
    invoke-virtual {v12}, Lmns;->o()V

    .line 157
    .line 158
    .line 159
    :cond_9
    iget-object v5, v12, Lmns;->b:Lmnz;

    .line 160
    .line 161
    check-cast v5, Lmtw;

    .line 162
    .line 163
    invoke-static {v0}, La;->I(I)I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    iput v0, v5, Lmtw;->f:I

    .line 168
    .line 169
    iget v0, v5, Lmtw;->b:I

    .line 170
    .line 171
    or-int/2addr v0, v6

    .line 172
    iput v0, v5, Lmtw;->b:I

    .line 173
    .line 174
    :cond_a
    sget-object v0, Lkbk;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_b

    .line 181
    .line 182
    sget-wide v3, Lkcu;->a:J

    .line 183
    .line 184
    sget-object v0, Lkbc;->h:Lkbc;

    .line 185
    .line 186
    invoke-virtual {v9, v0, v1}, Lkbk;->d(Lkbc;Lkbs;)V

    .line 187
    .line 188
    .line 189
    const/16 v0, 0x8

    .line 190
    .line 191
    invoke-virtual {v12, v0}, Lmns;->ad(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Lmtw;

    .line 199
    .line 200
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 201
    .line 202
    .line 203
    monitor-exit v11

    .line 204
    return-void

    .line 205
    :cond_b
    iput-object v1, v9, Lkbk;->d:Lkbs;

    .line 206
    .line 207
    sget-object v0, Lkbt;->b:Lkbt;

    .line 208
    .line 209
    iget-object v5, v9, Lkbk;->c:Lkbl;

    .line 210
    .line 211
    invoke-virtual/range {p1 .. p1}, Lkbs;->a()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v16

    .line 215
    if-nez v16, :cond_c

    .line 216
    .line 217
    sget-wide v16, Lkcu;->a:J

    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_c
    iget-object v15, v5, Lkbl;->d:Ljava/util/Map;

    .line 221
    .line 222
    invoke-virtual/range {p1 .. p1}, Lkbs;->a()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v13

    .line 226
    invoke-interface {v15, v13, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    iget-object v5, v5, Lkbl;->e:Ljava/util/Map;

    .line 230
    .line 231
    invoke-virtual/range {p1 .. p1}, Lkbs;->a()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v13

    .line 235
    invoke-interface {v5, v13, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    :goto_2
    iget-object v0, v9, Lkbk;->c:Lkbl;

    .line 239
    .line 240
    invoke-virtual/range {p1 .. p1}, Lkbs;->a()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    iget-object v0, v0, Lkbl;->f:Ljava/util/Map;

    .line 245
    .line 246
    invoke-interface {v0, v5, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    iput-object v8, v9, Lkbk;->l:Lpac;

    .line 250
    .line 251
    iget-object v0, v9, Lkbk;->k:Lhnd;

    .line 252
    .line 253
    iget-wide v14, v1, Lkbs;->e:J

    .line 254
    .line 255
    sget-wide v18, Lkcu;->a:J

    .line 256
    .line 257
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v0}, Lj$/time/Instant;->toEpochMilli()J

    .line 262
    .line 263
    .line 264
    move-result-wide v18

    .line 265
    sub-long v18, v18, v14

    .line 266
    .line 267
    sget-wide v13, Lkcu;->a:J

    .line 268
    .line 269
    cmp-long v0, v18, v13

    .line 270
    .line 271
    const/16 v8, 0x9

    .line 272
    .line 273
    if-lez v0, :cond_d

    .line 274
    .line 275
    const-string v0, "SurveyController"

    .line 276
    .line 277
    const-string v3, "Cancelling show request since SurveyData was expired."

    .line 278
    .line 279
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 280
    .line 281
    .line 282
    sget-object v0, Lkbc;->i:Lkbc;

    .line 283
    .line 284
    invoke-virtual {v9, v0, v1}, Lkbk;->d(Lkbc;Lkbs;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v12, v8}, Lmns;->ad(I)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    check-cast v0, Lmtw;

    .line 295
    .line 296
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 297
    .line 298
    .line 299
    monitor-exit v11

    .line 300
    return-void

    .line 301
    :cond_d
    invoke-virtual {v2}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    iget-wide v13, v9, Lkbk;->i:J

    .line 305
    .line 306
    iget-wide v5, v1, Lkbs;->e:J

    .line 307
    .line 308
    cmp-long v0, v13, v5

    .line 309
    .line 310
    if-gtz v0, :cond_46

    .line 311
    .line 312
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    if-eqz v0, :cond_e

    .line 317
    .line 318
    const-string v0, "SurveyController"

    .line 319
    .line 320
    const-string v3, "Cancelling show request since activity was finishing."

    .line 321
    .line 322
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 323
    .line 324
    .line 325
    sget-object v0, Lkbc;->b:Lkbc;

    .line 326
    .line 327
    invoke-virtual {v9, v0, v1}, Lkbk;->d(Lkbc;Lkbs;)V

    .line 328
    .line 329
    .line 330
    const/4 v1, 0x4

    .line 331
    invoke-virtual {v12, v1}, Lmns;->ad(I)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    check-cast v0, Lmtw;

    .line 339
    .line 340
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 341
    .line 342
    .line 343
    monitor-exit v11

    .line 344
    return-void

    .line 345
    :cond_e
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    if-eqz v0, :cond_f

    .line 350
    .line 351
    const-string v0, "SurveyController"

    .line 352
    .line 353
    const-string v3, "Cancelling show request since activity was destroyed."

    .line 354
    .line 355
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 356
    .line 357
    .line 358
    sget-object v0, Lkbc;->a:Lkbc;

    .line 359
    .line 360
    invoke-virtual {v9, v0, v1}, Lkbk;->d(Lkbc;Lkbs;)V

    .line 361
    .line 362
    .line 363
    const/4 v1, 0x3

    .line 364
    invoke-virtual {v12, v1}, Lmns;->ad(I)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Lmtw;

    .line 372
    .line 373
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 374
    .line 375
    .line 376
    monitor-exit v11

    .line 377
    return-void

    .line 378
    :cond_f
    iget-object v0, v1, Lkbs;->b:Lmwn;

    .line 379
    .line 380
    const/4 v6, 0x7

    .line 381
    if-nez v0, :cond_10

    .line 382
    .line 383
    const-string v0, "SurveyController"

    .line 384
    .line 385
    const-string v3, "Survey payload was null."

    .line 386
    .line 387
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 388
    .line 389
    .line 390
    goto :goto_3

    .line 391
    :cond_10
    iget-object v0, v0, Lmwn;->g:Lmoo;

    .line 392
    .line 393
    invoke-interface {v0}, Lmoo;->size()I

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    if-nez v0, :cond_13

    .line 398
    .line 399
    const-string v0, "SurveyController"

    .line 400
    .line 401
    iget-object v3, v1, Lkbs;->a:Ljava/lang/String;

    .line 402
    .line 403
    const-string v4, "Survey contains no questions. Survey trigger id: "

    .line 404
    .line 405
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v3

    .line 413
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 414
    .line 415
    .line 416
    iget-object v0, v1, Lkbs;->d:Ljava/lang/String;

    .line 417
    .line 418
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    if-nez v0, :cond_11

    .line 423
    .line 424
    const-string v0, "SurveyController"

    .line 425
    .line 426
    iget-object v3, v1, Lkbs;->d:Ljava/lang/String;

    .line 427
    .line 428
    const-string v4, "No survey available reason: "

    .line 429
    .line 430
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v3

    .line 434
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 439
    .line 440
    .line 441
    :cond_11
    iget-object v0, v1, Lkbs;->f:Llgq;

    .line 442
    .line 443
    if-eqz v0, :cond_12

    .line 444
    .line 445
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 446
    .line 447
    .line 448
    move-result v0

    .line 449
    if-nez v0, :cond_12

    .line 450
    .line 451
    const-string v0, "SurveyController"

    .line 452
    .line 453
    iget-object v3, v1, Lkbs;->f:Llgq;

    .line 454
    .line 455
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    const-string v4, "Backend errors are: "

    .line 460
    .line 461
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v3

    .line 465
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v3

    .line 469
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 470
    .line 471
    .line 472
    :cond_12
    :goto_3
    sget-object v0, Lkbc;->g:Lkbc;

    .line 473
    .line 474
    invoke-virtual {v9, v0, v1}, Lkbk;->d(Lkbc;Lkbs;)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v12, v6}, Lmns;->ad(I)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    check-cast v0, Lmtw;

    .line 485
    .line 486
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 487
    .line 488
    .line 489
    monitor-exit v11

    .line 490
    return-void

    .line 491
    :cond_13
    sget-object v0, Lkcr;->c:Lkgj;

    .line 492
    .line 493
    sget-object v0, Lkcr;->b:Landroid/content/Context;

    .line 494
    .line 495
    invoke-static {}, Lkcr;->d()V

    .line 496
    .line 497
    .line 498
    invoke-static {v2}, Lkcu;->m(Landroid/content/Context;)Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    if-nez v0, :cond_1f

    .line 503
    .line 504
    iget-object v0, v1, Lkbs;->b:Lmwn;

    .line 505
    .line 506
    iget-object v0, v0, Lmwn;->d:Lmvt;

    .line 507
    .line 508
    if-nez v0, :cond_14

    .line 509
    .line 510
    sget-object v0, Lmvt;->b:Lmvt;

    .line 511
    .line 512
    :cond_14
    new-instance v8, Lmoh;

    .line 513
    .line 514
    iget-object v0, v0, Lmvt;->f:Lmof;

    .line 515
    .line 516
    sget-object v13, Lmvt;->a:Lmog;

    .line 517
    .line 518
    invoke-direct {v8, v0, v13}, Lmoh;-><init>(Lmof;Lmog;)V

    .line 519
    .line 520
    .line 521
    if-nez v4, :cond_15

    .line 522
    .line 523
    goto :goto_7

    .line 524
    :cond_15
    invoke-virtual {v4}, Lkbd;->ordinal()I

    .line 525
    .line 526
    .line 527
    move-result v0

    .line 528
    if-eqz v0, :cond_17

    .line 529
    .line 530
    const/4 v13, 0x1

    .line 531
    if-eq v0, v13, :cond_16

    .line 532
    .line 533
    const/4 v13, 0x2

    .line 534
    if-eq v0, v13, :cond_18

    .line 535
    .line 536
    goto :goto_7

    .line 537
    :cond_16
    sget-object v0, Lmvs;->c:Lmvs;

    .line 538
    .line 539
    invoke-interface {v8, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    goto :goto_4

    .line 544
    :cond_17
    sget-object v0, Lmvs;->b:Lmvs;

    .line 545
    .line 546
    invoke-interface {v8, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 547
    .line 548
    .line 549
    move-result v0

    .line 550
    :goto_4
    if-eqz v0, :cond_1e

    .line 551
    .line 552
    :cond_18
    iget-object v0, v1, Lkbs;->b:Lmwn;

    .line 553
    .line 554
    iget-object v0, v0, Lmwn;->e:Lmvx;

    .line 555
    .line 556
    if-nez v0, :cond_19

    .line 557
    .line 558
    sget-object v0, Lmvx;->b:Lmvx;

    .line 559
    .line 560
    :cond_19
    new-instance v8, Lmoh;

    .line 561
    .line 562
    iget-object v0, v0, Lmvx;->f:Lmof;

    .line 563
    .line 564
    sget-object v13, Lmvx;->a:Lmog;

    .line 565
    .line 566
    invoke-direct {v8, v0, v13}, Lmoh;-><init>(Lmof;Lmog;)V

    .line 567
    .line 568
    .line 569
    if-nez v3, :cond_1a

    .line 570
    .line 571
    goto :goto_6

    .line 572
    :cond_1a
    invoke-virtual {v3}, Lkbe;->ordinal()I

    .line 573
    .line 574
    .line 575
    move-result v0

    .line 576
    if-eqz v0, :cond_1c

    .line 577
    .line 578
    const/4 v13, 0x1

    .line 579
    if-eq v0, v13, :cond_1b

    .line 580
    .line 581
    goto :goto_6

    .line 582
    :cond_1b
    sget-object v0, Lmvw;->b:Lmvw;

    .line 583
    .line 584
    invoke-interface {v8, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    move-result v0

    .line 588
    goto :goto_5

    .line 589
    :cond_1c
    sget-object v0, Lmvw;->c:Lmvw;

    .line 590
    .line 591
    invoke-interface {v8, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 592
    .line 593
    .line 594
    move-result v0

    .line 595
    :goto_5
    if-eqz v0, :cond_1d

    .line 596
    .line 597
    goto :goto_8

    .line 598
    :cond_1d
    :goto_6
    sget-object v0, Lkbc;->e:Lkbc;

    .line 599
    .line 600
    invoke-virtual {v9, v0, v1}, Lkbk;->d(Lkbc;Lkbs;)V

    .line 601
    .line 602
    .line 603
    const/16 v0, 0xb

    .line 604
    .line 605
    invoke-virtual {v12, v0}, Lmns;->ad(I)V

    .line 606
    .line 607
    .line 608
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    check-cast v0, Lmtw;

    .line 613
    .line 614
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 615
    .line 616
    .line 617
    monitor-exit v11

    .line 618
    return-void

    .line 619
    :cond_1e
    :goto_7
    sget-object v0, Lkbc;->d:Lkbc;

    .line 620
    .line 621
    invoke-virtual {v9, v0, v1}, Lkbk;->d(Lkbc;Lkbs;)V

    .line 622
    .line 623
    .line 624
    const/16 v0, 0xa

    .line 625
    .line 626
    invoke-virtual {v12, v0}, Lmns;->ad(I)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    check-cast v0, Lmtw;

    .line 634
    .line 635
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 636
    .line 637
    .line 638
    monitor-exit v11

    .line 639
    return-void

    .line 640
    :cond_1f
    :goto_8
    const-string v0, ""

    .line 641
    .line 642
    iput-object v0, v9, Lkbk;->e:Ljava/lang/String;

    .line 643
    .line 644
    sget v0, Llgq;->d:I

    .line 645
    .line 646
    sget-object v0, Llmc;->a:Llgq;

    .line 647
    .line 648
    iput-object v0, v9, Lkbk;->f:Llgq;

    .line 649
    .line 650
    iget-object v0, v9, Lkbk;->c:Lkbl;

    .line 651
    .line 652
    invoke-virtual/range {p1 .. p1}, Lkbs;->a()Ljava/lang/String;

    .line 653
    .line 654
    .line 655
    move-result-object v8

    .line 656
    iget-object v13, v9, Lkbk;->f:Llgq;

    .line 657
    .line 658
    iget-object v0, v0, Lkbl;->b:Ljava/util/Map;

    .line 659
    .line 660
    invoke-interface {v0, v8, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    iget-object v8, v1, Lkbs;->b:Lmwn;

    .line 664
    .line 665
    iget-object v13, v1, Lkbs;->a:Ljava/lang/String;

    .line 666
    .line 667
    invoke-virtual/range {p1 .. p1}, Lkbs;->a()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    new-instance v14, Lkbo;

    .line 672
    .line 673
    invoke-direct {v14}, Lkbo;-><init>()V

    .line 674
    .line 675
    .line 676
    iget-object v5, v9, Lkbk;->e:Ljava/lang/String;

    .line 677
    .line 678
    iput-object v5, v14, Lkbo;->b:Ljava/lang/String;

    .line 679
    .line 680
    invoke-static {}, Lkcr;->a()Z

    .line 681
    .line 682
    .line 683
    move-result v5

    .line 684
    if-eqz v5, :cond_20

    .line 685
    .line 686
    iget-object v5, v9, Lkbk;->c:Lkbl;

    .line 687
    .line 688
    iget-object v5, v5, Lkbl;->b:Ljava/util/Map;

    .line 689
    .line 690
    invoke-interface {v5, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    check-cast v0, Llgq;

    .line 695
    .line 696
    goto :goto_9

    .line 697
    :cond_20
    iget-object v0, v9, Lkbk;->f:Llgq;

    .line 698
    .line 699
    :goto_9
    if-eqz v0, :cond_2a

    .line 700
    .line 701
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 702
    .line 703
    .line 704
    move-result v5

    .line 705
    if-nez v5, :cond_2a

    .line 706
    .line 707
    sget-object v5, Lmwq;->a:Lmwq;

    .line 708
    .line 709
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 710
    .line 711
    .line 712
    move-result-object v5

    .line 713
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 714
    .line 715
    .line 716
    move-result v15

    .line 717
    const/4 v6, 0x0

    .line 718
    :goto_a
    if-ge v6, v15, :cond_25

    .line 719
    .line 720
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v20

    .line 724
    move-object/from16 v21, v0

    .line 725
    .line 726
    move-object/from16 v0, v20

    .line 727
    .line 728
    check-cast v0, Lvq;

    .line 729
    .line 730
    sget-object v20, Lmwp;->a:Lmwp;

    .line 731
    .line 732
    move/from16 v22, v15

    .line 733
    .line 734
    invoke-virtual/range {v20 .. v20}, Lmnz;->createBuilder()Lmns;

    .line 735
    .line 736
    .line 737
    move-result-object v15

    .line 738
    move/from16 v20, v7

    .line 739
    .line 740
    iget-object v7, v0, Lvq;->a:Ljava/lang/Object;

    .line 741
    .line 742
    check-cast v7, Ljava/lang/String;

    .line 743
    .line 744
    move-object/from16 v23, v3

    .line 745
    .line 746
    iget-object v3, v15, Lmns;->b:Lmnz;

    .line 747
    .line 748
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    if-nez v3, :cond_21

    .line 753
    .line 754
    invoke-virtual {v15}, Lmns;->o()V

    .line 755
    .line 756
    .line 757
    :cond_21
    iget-object v3, v15, Lmns;->b:Lmnz;

    .line 758
    .line 759
    move-object/from16 v24, v4

    .line 760
    .line 761
    move-object v4, v3

    .line 762
    check-cast v4, Lmwp;

    .line 763
    .line 764
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 765
    .line 766
    .line 767
    iput-object v7, v4, Lmwp;->b:Ljava/lang/String;

    .line 768
    .line 769
    iget-object v0, v0, Lvq;->b:Ljava/lang/Object;

    .line 770
    .line 771
    check-cast v0, Ljava/lang/String;

    .line 772
    .line 773
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 774
    .line 775
    .line 776
    move-result v3

    .line 777
    if-nez v3, :cond_22

    .line 778
    .line 779
    invoke-virtual {v15}, Lmns;->o()V

    .line 780
    .line 781
    .line 782
    :cond_22
    iget-object v3, v15, Lmns;->b:Lmnz;

    .line 783
    .line 784
    check-cast v3, Lmwp;

    .line 785
    .line 786
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 787
    .line 788
    .line 789
    iput-object v0, v3, Lmwp;->c:Ljava/lang/String;

    .line 790
    .line 791
    invoke-virtual {v15}, Lmns;->j()Lmnz;

    .line 792
    .line 793
    .line 794
    move-result-object v0

    .line 795
    check-cast v0, Lmwp;

    .line 796
    .line 797
    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 798
    .line 799
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 800
    .line 801
    .line 802
    move-result v3

    .line 803
    if-nez v3, :cond_23

    .line 804
    .line 805
    invoke-virtual {v5}, Lmns;->o()V

    .line 806
    .line 807
    .line 808
    :cond_23
    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 809
    .line 810
    check-cast v3, Lmwq;

    .line 811
    .line 812
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 813
    .line 814
    .line 815
    iget-object v4, v3, Lmwq;->b:Lmoo;

    .line 816
    .line 817
    invoke-interface {v4}, Lmoo;->c()Z

    .line 818
    .line 819
    .line 820
    move-result v7

    .line 821
    if-nez v7, :cond_24

    .line 822
    .line 823
    invoke-static {v4}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 824
    .line 825
    .line 826
    move-result-object v4

    .line 827
    iput-object v4, v3, Lmwq;->b:Lmoo;

    .line 828
    .line 829
    :cond_24
    iget-object v3, v3, Lmwq;->b:Lmoo;

    .line 830
    .line 831
    invoke-interface {v3, v0}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 832
    .line 833
    .line 834
    add-int/lit8 v6, v6, 0x1

    .line 835
    .line 836
    move/from16 v7, v20

    .line 837
    .line 838
    move-object/from16 v0, v21

    .line 839
    .line 840
    move/from16 v15, v22

    .line 841
    .line 842
    move-object/from16 v3, v23

    .line 843
    .line 844
    move-object/from16 v4, v24

    .line 845
    .line 846
    goto/16 :goto_a

    .line 847
    .line 848
    :cond_25
    move-object/from16 v23, v3

    .line 849
    .line 850
    move-object/from16 v24, v4

    .line 851
    .line 852
    move/from16 v20, v7

    .line 853
    .line 854
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 855
    .line 856
    .line 857
    move-result-object v0

    .line 858
    const-string v3, "Unknown"
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 859
    .line 860
    if-eqz v0, :cond_27

    .line 861
    .line 862
    :try_start_1
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    move-result-object v4

    .line 866
    const/4 v6, 0x0

    .line 867
    invoke-virtual {v0, v4, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    if-eqz v0, :cond_27

    .line 872
    .line 873
    iget-object v4, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 874
    .line 875
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 876
    .line 877
    .line 878
    move-result v4

    .line 879
    if-nez v4, :cond_26

    .line 880
    .line 881
    iget-object v3, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 882
    .line 883
    goto :goto_b

    .line 884
    :cond_26
    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 885
    .line 886
    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v3
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 890
    goto :goto_b

    .line 891
    :catch_0
    move-exception v0

    .line 892
    :try_start_2
    const-string v4, "SurveyUtils"

    .line 893
    .line 894
    const-string v6, "Exception while retrieving application information."

    .line 895
    .line 896
    invoke-static {v4, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 897
    .line 898
    .line 899
    :cond_27
    :goto_b
    sget-object v0, Lmwr;->a:Lmwr;

    .line 900
    .line 901
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 906
    .line 907
    .line 908
    move-result-object v4

    .line 909
    check-cast v4, Lmwq;

    .line 910
    .line 911
    iget-object v5, v0, Lmns;->b:Lmnz;

    .line 912
    .line 913
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 914
    .line 915
    .line 916
    move-result v5

    .line 917
    if-nez v5, :cond_28

    .line 918
    .line 919
    invoke-virtual {v0}, Lmns;->o()V

    .line 920
    .line 921
    .line 922
    :cond_28
    iget-object v5, v0, Lmns;->b:Lmnz;

    .line 923
    .line 924
    move-object v6, v5

    .line 925
    check-cast v6, Lmwr;

    .line 926
    .line 927
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 928
    .line 929
    .line 930
    iput-object v4, v6, Lmwr;->c:Lmwq;

    .line 931
    .line 932
    iget v4, v6, Lmwr;->b:I

    .line 933
    .line 934
    const/4 v7, 0x1

    .line 935
    or-int/2addr v4, v7

    .line 936
    iput v4, v6, Lmwr;->b:I

    .line 937
    .line 938
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 939
    .line 940
    .line 941
    move-result v4

    .line 942
    if-nez v4, :cond_29

    .line 943
    .line 944
    invoke-virtual {v0}, Lmns;->o()V

    .line 945
    .line 946
    .line 947
    :cond_29
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 948
    .line 949
    check-cast v4, Lmwr;

    .line 950
    .line 951
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 952
    .line 953
    .line 954
    iput-object v3, v4, Lmwr;->d:Ljava/lang/String;

    .line 955
    .line 956
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 957
    .line 958
    .line 959
    move-result-object v0

    .line 960
    check-cast v0, Lmwr;

    .line 961
    .line 962
    iput-object v0, v14, Lkbo;->c:Lmwr;

    .line 963
    .line 964
    goto :goto_c

    .line 965
    :cond_2a
    move-object/from16 v23, v3

    .line 966
    .line 967
    move-object/from16 v24, v4

    .line 968
    .line 969
    move/from16 v20, v7

    .line 970
    .line 971
    :goto_c
    invoke-static {}, Lkcr;->a()Z

    .line 972
    .line 973
    .line 974
    move-result v0

    .line 975
    if-eqz v0, :cond_2c

    .line 976
    .line 977
    iget-object v0, v9, Lkbk;->c:Lkbl;

    .line 978
    .line 979
    iget-object v0, v0, Lkbl;->c:Ljava/util/Map;

    .line 980
    .line 981
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    check-cast v0, Ljava/lang/Long;

    .line 986
    .line 987
    if-nez v0, :cond_2b

    .line 988
    .line 989
    const-wide/16 v3, 0x0

    .line 990
    .line 991
    goto :goto_d

    .line 992
    :cond_2b
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 993
    .line 994
    .line 995
    move-result-wide v3

    .line 996
    goto :goto_d

    .line 997
    :cond_2c
    iget-wide v3, v9, Lkbk;->g:J

    .line 998
    .line 999
    :goto_d
    iput-wide v3, v14, Lkbo;->d:J

    .line 1000
    .line 1001
    iget-object v0, v9, Lkbk;->h:Ljava/lang/String;

    .line 1002
    .line 1003
    iput-object v0, v14, Lkbo;->f:Ljava/lang/String;

    .line 1004
    .line 1005
    invoke-static {v2}, Lkcu;->m(Landroid/content/Context;)Z

    .line 1006
    .line 1007
    .line 1008
    move-result v0

    .line 1009
    if-eqz v0, :cond_44

    .line 1010
    .line 1011
    iget-object v0, v8, Lmwn;->c:Lmwj;

    .line 1012
    .line 1013
    if-nez v0, :cond_2d

    .line 1014
    .line 1015
    sget-object v0, Lmwj;->a:Lmwj;

    .line 1016
    .line 1017
    :cond_2d
    iget-boolean v0, v0, Lmwj;->b:Z

    .line 1018
    .line 1019
    if-eqz v0, :cond_2e

    .line 1020
    .line 1021
    const-string v0, "WearPayloadValidator"

    .line 1022
    .line 1023
    const-string v1, "Invitation card is not supported for wear surveys."

    .line 1024
    .line 1025
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1026
    .line 1027
    .line 1028
    :goto_e
    const/4 v3, 0x7

    .line 1029
    goto/16 :goto_1a

    .line 1030
    .line 1031
    :cond_2e
    iget-object v0, v8, Lmwn;->g:Lmoo;

    .line 1032
    .line 1033
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v0

    .line 1037
    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1038
    .line 1039
    .line 1040
    move-result v3

    .line 1041
    if-eqz v3, :cond_43

    .line 1042
    .line 1043
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v3

    .line 1047
    check-cast v3, Lmwt;

    .line 1048
    .line 1049
    iget v4, v3, Lmwt;->i:I

    .line 1050
    .line 1051
    invoke-static {v4}, Lmic;->J(I)I

    .line 1052
    .line 1053
    .line 1054
    move-result v5

    .line 1055
    const/4 v6, 0x5

    .line 1056
    const/4 v7, 0x6

    .line 1057
    if-nez v5, :cond_2f

    .line 1058
    .line 1059
    goto :goto_10

    .line 1060
    :cond_2f
    const/4 v13, 0x3

    .line 1061
    if-eq v5, v13, :cond_38

    .line 1062
    .line 1063
    :goto_10
    invoke-static {v4}, Lmic;->J(I)I

    .line 1064
    .line 1065
    .line 1066
    move-result v13

    .line 1067
    if-nez v13, :cond_30

    .line 1068
    .line 1069
    goto :goto_11

    .line 1070
    :cond_30
    if-ne v13, v6, :cond_31

    .line 1071
    .line 1072
    goto :goto_14

    .line 1073
    :cond_31
    :goto_11
    const-string v0, "WearPayloadValidator"

    .line 1074
    .line 1075
    const-string v1, "Question type %s is not supported for wear surveys."

    .line 1076
    .line 1077
    invoke-static {v4}, Lmic;->J(I)I

    .line 1078
    .line 1079
    .line 1080
    move-result v3

    .line 1081
    if-nez v3, :cond_32

    .line 1082
    .line 1083
    goto :goto_12

    .line 1084
    :cond_32
    const/4 v4, 0x2

    .line 1085
    if-eq v3, v4, :cond_37

    .line 1086
    .line 1087
    const/4 v4, 0x3

    .line 1088
    if-eq v3, v4, :cond_36

    .line 1089
    .line 1090
    const/4 v4, 0x4

    .line 1091
    if-eq v3, v4, :cond_35

    .line 1092
    .line 1093
    if-eq v3, v6, :cond_34

    .line 1094
    .line 1095
    if-eq v3, v7, :cond_33

    .line 1096
    .line 1097
    :goto_12
    const-string v3, "UNRECOGNIZED"

    .line 1098
    .line 1099
    goto :goto_13

    .line 1100
    :cond_33
    const-string v3, "QUESTION_TYPE_OPEN_TEXT"

    .line 1101
    .line 1102
    goto :goto_13

    .line 1103
    :cond_34
    const-string v3, "QUESTION_TYPE_RATING"

    .line 1104
    .line 1105
    goto :goto_13

    .line 1106
    :cond_35
    const-string v3, "QUESTION_TYPE_MULTI_SELECT"

    .line 1107
    .line 1108
    goto :goto_13

    .line 1109
    :cond_36
    const-string v3, "QUESTION_TYPE_SINGLE_SELECT"

    .line 1110
    .line 1111
    goto :goto_13

    .line 1112
    :cond_37
    const-string v3, "QUESTION_TYPE_UNKNOWN"

    .line 1113
    .line 1114
    :goto_13
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v3

    .line 1118
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v1

    .line 1122
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1123
    .line 1124
    .line 1125
    goto :goto_e

    .line 1126
    :cond_38
    :goto_14
    invoke-static {v4}, Lmic;->J(I)I

    .line 1127
    .line 1128
    .line 1129
    move-result v4

    .line 1130
    if-eqz v4, :cond_42

    .line 1131
    .line 1132
    if-ne v4, v6, :cond_42

    .line 1133
    .line 1134
    iget v4, v3, Lmwt;->c:I

    .line 1135
    .line 1136
    if-ne v4, v7, :cond_39

    .line 1137
    .line 1138
    iget-object v4, v3, Lmwt;->d:Ljava/lang/Object;

    .line 1139
    .line 1140
    check-cast v4, Lmwv;

    .line 1141
    .line 1142
    goto :goto_15

    .line 1143
    :cond_39
    sget-object v4, Lmwv;->a:Lmwv;

    .line 1144
    .line 1145
    :goto_15
    iget v4, v4, Lmwv;->b:I

    .line 1146
    .line 1147
    invoke-static {v4}, Lmic;->J(I)I

    .line 1148
    .line 1149
    .line 1150
    move-result v4

    .line 1151
    if-nez v4, :cond_3a

    .line 1152
    .line 1153
    goto :goto_16

    .line 1154
    :cond_3a
    if-eq v4, v7, :cond_42

    .line 1155
    .line 1156
    :goto_16
    const-string v0, "WearPayloadValidator"

    .line 1157
    .line 1158
    const-string v1, "Rating type %s is not supported for wear surveys."

    .line 1159
    .line 1160
    iget v4, v3, Lmwt;->c:I

    .line 1161
    .line 1162
    if-ne v4, v7, :cond_3b

    .line 1163
    .line 1164
    iget-object v3, v3, Lmwt;->d:Ljava/lang/Object;

    .line 1165
    .line 1166
    check-cast v3, Lmwv;

    .line 1167
    .line 1168
    goto :goto_17

    .line 1169
    :cond_3b
    sget-object v3, Lmwv;->a:Lmwv;

    .line 1170
    .line 1171
    :goto_17
    iget v3, v3, Lmwv;->b:I

    .line 1172
    .line 1173
    invoke-static {v3}, Lmic;->J(I)I

    .line 1174
    .line 1175
    .line 1176
    move-result v3

    .line 1177
    if-nez v3, :cond_3c

    .line 1178
    .line 1179
    goto :goto_18

    .line 1180
    :cond_3c
    const/4 v4, 0x2

    .line 1181
    if-eq v3, v4, :cond_41

    .line 1182
    .line 1183
    const/4 v5, 0x3

    .line 1184
    if-eq v3, v5, :cond_40

    .line 1185
    .line 1186
    const/4 v13, 0x4

    .line 1187
    if-eq v3, v13, :cond_3f

    .line 1188
    .line 1189
    if-eq v3, v6, :cond_3e

    .line 1190
    .line 1191
    if-eq v3, v7, :cond_3d

    .line 1192
    .line 1193
    :goto_18
    const-string v3, "UNRECOGNIZED"

    .line 1194
    .line 1195
    goto :goto_19

    .line 1196
    :cond_3d
    const-string v3, "RATING_TYPE_THUMBS_UP_THUMBS_DOWN"

    .line 1197
    .line 1198
    goto :goto_19

    .line 1199
    :cond_3e
    const-string v3, "RATING_TYPE_NUMBERS"

    .line 1200
    .line 1201
    goto :goto_19

    .line 1202
    :cond_3f
    const-string v3, "RATING_TYPE_STARS"

    .line 1203
    .line 1204
    goto :goto_19

    .line 1205
    :cond_40
    const-string v3, "RATING_TYPE_SMILEYS"

    .line 1206
    .line 1207
    goto :goto_19

    .line 1208
    :cond_41
    const-string v3, "RATING_TYPE_UNKNOWN"

    .line 1209
    .line 1210
    :goto_19
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v3

    .line 1214
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v1

    .line 1218
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1219
    .line 1220
    .line 1221
    goto/16 :goto_e

    .line 1222
    .line 1223
    :goto_1a
    invoke-virtual {v12, v3}, Lmns;->ad(I)V

    .line 1224
    .line 1225
    .line 1226
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v0

    .line 1230
    check-cast v0, Lmtw;

    .line 1231
    .line 1232
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 1233
    .line 1234
    .line 1235
    monitor-exit v11

    .line 1236
    return-void

    .line 1237
    :cond_42
    const/4 v5, 0x3

    .line 1238
    goto/16 :goto_f

    .line 1239
    .line 1240
    :cond_43
    invoke-static {}, Lkbk;->b()V

    .line 1241
    .line 1242
    .line 1243
    iget-object v0, v1, Lkbs;->a:Ljava/lang/String;

    .line 1244
    .line 1245
    iget-object v1, v1, Lkbs;->c:Lmxc;

    .line 1246
    .line 1247
    new-instance v3, Landroid/content/Intent;

    .line 1248
    .line 1249
    invoke-direct {v3}, Landroid/content/Intent;-><init>()V

    .line 1250
    .line 1251
    .line 1252
    const-string v4, "com.google.android.libraries.surveys.internal.wear.view.SurveyWearActivity"

    .line 1253
    .line 1254
    invoke-virtual {v3, v2, v4}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 1255
    .line 1256
    .line 1257
    const-string v4, "TriggerId"

    .line 1258
    .line 1259
    invoke-virtual {v3, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 1260
    .line 1261
    .line 1262
    const-string v0, "SurveyPayload"

    .line 1263
    .line 1264
    invoke-virtual {v8}, Lmmh;->toByteArray()[B

    .line 1265
    .line 1266
    .line 1267
    move-result-object v4

    .line 1268
    invoke-virtual {v3, v0, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;

    .line 1269
    .line 1270
    .line 1271
    const-string v0, "SurveySession"

    .line 1272
    .line 1273
    invoke-virtual {v1}, Lmmh;->toByteArray()[B

    .line 1274
    .line 1275
    .line 1276
    move-result-object v1

    .line 1277
    invoke-virtual {v3, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;

    .line 1278
    .line 1279
    .line 1280
    const-string v0, "Answer"

    .line 1281
    .line 1282
    invoke-virtual {v3, v0, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 1283
    .line 1284
    .line 1285
    invoke-virtual {v2, v3}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 1286
    .line 1287
    .line 1288
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v0

    .line 1292
    check-cast v0, Lmtw;

    .line 1293
    .line 1294
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 1295
    .line 1296
    .line 1297
    monitor-exit v11

    .line 1298
    return-void

    .line 1299
    :cond_44
    invoke-static {}, Lkbk;->b()V

    .line 1300
    .line 1301
    .line 1302
    iget-object v0, v9, Lkbk;->j:Ljava/lang/String;

    .line 1303
    .line 1304
    move-object v3, v2

    .line 1305
    check-cast v3, Lah;

    .line 1306
    .line 1307
    invoke-virtual {v3}, Lah;->bj()Lbd;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v3

    .line 1311
    const-string v4, "com.google.android.libraries.surveys.internal.PromptDialogFragment"

    .line 1312
    .line 1313
    invoke-virtual {v3, v4}, Lbd;->e(Ljava/lang/String;)Lac;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v4

    .line 1317
    if-nez v4, :cond_45

    .line 1318
    .line 1319
    const-string v4, "com.google.android.libraries.surveys.internal.view.PromptDialogFragment"

    .line 1320
    .line 1321
    iget-object v5, v1, Lkbs;->a:Ljava/lang/String;

    .line 1322
    .line 1323
    iget-object v1, v1, Lkbs;->c:Lmxc;

    .line 1324
    .line 1325
    new-instance v6, Landroid/os/Bundle;

    .line 1326
    .line 1327
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 1328
    .line 1329
    .line 1330
    const-string v7, "TriggerId"

    .line 1331
    .line 1332
    invoke-virtual {v6, v7, v5}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1333
    .line 1334
    .line 1335
    const-string v5, "SurveyPayload"

    .line 1336
    .line 1337
    invoke-virtual {v8}, Lmmh;->toByteArray()[B

    .line 1338
    .line 1339
    .line 1340
    move-result-object v7

    .line 1341
    invoke-virtual {v6, v5, v7}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 1342
    .line 1343
    .line 1344
    const-string v5, "SurveySession"

    .line 1345
    .line 1346
    invoke-virtual {v1}, Lmmh;->toByteArray()[B

    .line 1347
    .line 1348
    .line 1349
    move-result-object v1

    .line 1350
    invoke-virtual {v6, v5, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 1351
    .line 1352
    .line 1353
    const-string v1, "Answer"

    .line 1354
    .line 1355
    invoke-virtual {v6, v1, v14}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 1356
    .line 1357
    .line 1358
    const-string v1, "LogoResId"

    .line 1359
    .line 1360
    const/4 v5, 0x0

    .line 1361
    invoke-virtual {v6, v1, v5}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 1362
    .line 1363
    .line 1364
    const-string v1, "SurveyCompletionCode"

    .line 1365
    .line 1366
    move-object/from16 v8, v24

    .line 1367
    .line 1368
    invoke-virtual {v6, v1, v8}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 1369
    .line 1370
    .line 1371
    const-string v1, "SurveyPromptCode"

    .line 1372
    .line 1373
    move-object/from16 v5, v23

    .line 1374
    .line 1375
    invoke-virtual {v6, v1, v5}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 1376
    .line 1377
    .line 1378
    const-string v1, "SurveyActivityClassName"

    .line 1379
    .line 1380
    invoke-virtual {v6, v1, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1381
    .line 1382
    .line 1383
    const-string v0, "keepNextButtonForLastQuestion"

    .line 1384
    .line 1385
    const/4 v1, 0x1

    .line 1386
    invoke-virtual {v6, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 1387
    .line 1388
    .line 1389
    const-string v0, "isCarDisplayFullyReachable"

    .line 1390
    .line 1391
    invoke-virtual {v6, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 1392
    .line 1393
    .line 1394
    const-string v0, "isCarDisplayRightOfUser"

    .line 1395
    .line 1396
    invoke-virtual {v6, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 1397
    .line 1398
    .line 1399
    invoke-static {v2, v4, v6}, Lac;->B(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Lac;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v0

    .line 1403
    new-instance v1, Ld;

    .line 1404
    .line 1405
    invoke-direct {v1, v3}, Ld;-><init>(Lbd;)V

    .line 1406
    .line 1407
    .line 1408
    const-string v3, "com.google.android.libraries.surveys.internal.PromptDialogFragment"

    .line 1409
    .line 1410
    move/from16 v4, v20

    .line 1411
    .line 1412
    invoke-virtual {v1, v4, v0, v3}, Lbp;->s(ILac;Ljava/lang/String;)V

    .line 1413
    .line 1414
    .line 1415
    invoke-virtual {v1}, Lbp;->j()V

    .line 1416
    .line 1417
    .line 1418
    goto :goto_1b

    .line 1419
    :cond_45
    const-string v0, "SurveyNavigator"

    .line 1420
    .line 1421
    const-string v1, "PromptDialog was already open, bailing out."

    .line 1422
    .line 1423
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1424
    .line 1425
    .line 1426
    :goto_1b
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v0

    .line 1430
    check-cast v0, Lmtw;

    .line 1431
    .line 1432
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 1433
    .line 1434
    .line 1435
    monitor-exit v11

    .line 1436
    return-void

    .line 1437
    :cond_46
    sget-object v0, Lkcr;->c:Lkgj;

    .line 1438
    .line 1439
    sget-object v0, Lkcr;->b:Landroid/content/Context;

    .line 1440
    .line 1441
    invoke-static {}, Lkcr;->d()V

    .line 1442
    .line 1443
    .line 1444
    const-string v0, "SurveyController"

    .line 1445
    .line 1446
    const-string v3, "Cancelling show request since SurveyData was older than oldest valid trigger request."

    .line 1447
    .line 1448
    invoke-static {v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1449
    .line 1450
    .line 1451
    sget-object v0, Lkbc;->i:Lkbc;

    .line 1452
    .line 1453
    invoke-virtual {v9, v0, v1}, Lkbk;->d(Lkbc;Lkbs;)V

    .line 1454
    .line 1455
    .line 1456
    invoke-virtual {v12, v8}, Lmns;->ad(I)V

    .line 1457
    .line 1458
    .line 1459
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 1460
    .line 1461
    .line 1462
    move-result-object v0

    .line 1463
    check-cast v0, Lmtw;

    .line 1464
    .line 1465
    invoke-virtual {v9, v0, v10, v2}, Lkbk;->c(Lmtw;Lkcs;Landroid/content/Context;)V

    .line 1466
    .line 1467
    .line 1468
    monitor-exit v11

    .line 1469
    return-void

    .line 1470
    :catchall_0
    move-exception v0

    .line 1471
    monitor-exit v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 1472
    throw v0

    .line 1473
    :cond_47
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1474
    .line 1475
    const-string v1, "Client activity is not set."

    .line 1476
    .line 1477
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1478
    .line 1479
    .line 1480
    throw v0
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method
