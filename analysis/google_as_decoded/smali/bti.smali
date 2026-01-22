.class public final synthetic Lbti;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbti;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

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
.end method


# virtual methods
.method public final run()V
    .locals 22

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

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
    const-string v1, "onCreate"

    .line 10
    .line 11
    const/16 v2, 0xb5

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 14
    .line 15
    const-string v4, "AttentionCheckService.java"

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
    const-string v1, "AttentionCheckService.onCreate()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lhnd;->L()Lj$/time/Duration;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    move-object/from16 v2, p0

    .line 37
    .line 38
    iget-object v2, v2, Lbti;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 39
    .line 40
    iput-wide v0, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->s:J

    .line 41
    .line 42
    iget-object v0, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->b:Lhdy;

    .line 43
    .line 44
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lbsx;

    .line 49
    .line 50
    iput-object v0, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 51
    .line 52
    new-instance v0, Lhtl;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-direct {v0, v1}, Lhtl;-><init>([B)V

    .line 56
    .line 57
    .line 58
    const-wide/16 v3, 0x3e8

    .line 59
    .line 60
    invoke-virtual {v0, v3, v4}, Lhtl;->b(J)V

    .line 61
    .line 62
    .line 63
    const/16 v1, 0x1e0

    .line 64
    .line 65
    iput v1, v0, Lhtl;->d:I

    .line 66
    .line 67
    iget-short v3, v0, Lhtl;->l:S

    .line 68
    .line 69
    const/16 v4, 0x280

    .line 70
    .line 71
    iput v4, v0, Lhtl;->e:I

    .line 72
    .line 73
    or-int/lit8 v3, v3, 0x30

    .line 74
    .line 75
    int-to-short v3, v3

    .line 76
    iput-short v3, v0, Lhtl;->l:S

    .line 77
    .line 78
    sget-object v3, Lhtn;->d:Lhtj;

    .line 79
    .line 80
    invoke-virtual {v0, v3}, Lhtl;->a(Lhtj;)V

    .line 81
    .line 82
    .line 83
    const/4 v3, 0x0

    .line 84
    invoke-virtual {v0, v3}, Lhtl;->c(I)V

    .line 85
    .line 86
    .line 87
    sget v5, Lhtn;->f:I

    .line 88
    .line 89
    if-eqz v5, :cond_14

    .line 90
    .line 91
    const/4 v5, 0x1

    .line 92
    iput v5, v0, Lhtl;->m:I

    .line 93
    .line 94
    const-wide/16 v6, -0x1

    .line 95
    .line 96
    iput-wide v6, v0, Lhtl;->b:J

    .line 97
    .line 98
    iget-short v6, v0, Lhtl;->l:S

    .line 99
    .line 100
    or-int/lit8 v7, v6, 0x4

    .line 101
    .line 102
    int-to-short v7, v7

    .line 103
    iput-short v7, v0, Lhtl;->l:S

    .line 104
    .line 105
    sget-object v7, Lhtn;->b:Lkzi;

    .line 106
    .line 107
    if-eqz v7, :cond_13

    .line 108
    .line 109
    iput-object v7, v0, Lhtl;->f:Lkzi;

    .line 110
    .line 111
    sget-object v7, Lhtn;->c:Lkzi;

    .line 112
    .line 113
    if-eqz v7, :cond_12

    .line 114
    .line 115
    iput-object v7, v0, Lhtl;->g:Lkzi;

    .line 116
    .line 117
    const/4 v7, -0x1

    .line 118
    iput v7, v0, Lhtl;->c:I

    .line 119
    .line 120
    or-int/lit8 v7, v6, 0xe

    .line 121
    .line 122
    int-to-short v7, v7

    .line 123
    iput-short v7, v0, Lhtl;->l:S

    .line 124
    .line 125
    sget-object v7, Lhtn;->e:Lpj;

    .line 126
    .line 127
    if-eqz v7, :cond_11

    .line 128
    .line 129
    iput-object v7, v0, Lhtl;->i:Lpj;

    .line 130
    .line 131
    const/high16 v7, 0x3f800000    # 1.0f

    .line 132
    .line 133
    iput v7, v0, Lhtl;->j:F

    .line 134
    .line 135
    or-int/lit16 v6, v6, 0xce

    .line 136
    .line 137
    int-to-short v6, v6

    .line 138
    iput-short v6, v0, Lhtl;->l:S

    .line 139
    .line 140
    sget-object v6, Lhtj;->d:Lhtj;

    .line 141
    .line 142
    invoke-virtual {v0, v6}, Lhtl;->a(Lhtj;)V

    .line 143
    .line 144
    .line 145
    iget-object v6, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 146
    .line 147
    iget v6, v6, Lbsx;->c:I

    .line 148
    .line 149
    int-to-long v6, v6

    .line 150
    invoke-virtual {v0, v6, v7}, Lhtl;->b(J)V

    .line 151
    .line 152
    .line 153
    const/16 v6, 0x64

    .line 154
    .line 155
    invoke-virtual {v0, v6}, Lhtl;->c(I)V

    .line 156
    .line 157
    .line 158
    iget-short v6, v0, Lhtl;->l:S

    .line 159
    .line 160
    const/16 v7, 0x1ff

    .line 161
    .line 162
    if-ne v6, v7, :cond_4

    .line 163
    .line 164
    iget-object v6, v0, Lhtl;->h:Lhtj;

    .line 165
    .line 166
    if-eqz v6, :cond_4

    .line 167
    .line 168
    iget-object v7, v0, Lhtl;->i:Lpj;

    .line 169
    .line 170
    if-eqz v7, :cond_4

    .line 171
    .line 172
    iget v8, v0, Lhtl;->m:I

    .line 173
    .line 174
    if-nez v8, :cond_0

    .line 175
    .line 176
    goto/16 :goto_3

    .line 177
    .line 178
    :cond_0
    new-instance v15, Lhtm;

    .line 179
    .line 180
    iget-wide v9, v0, Lhtl;->a:J

    .line 181
    .line 182
    iget-wide v11, v0, Lhtl;->b:J

    .line 183
    .line 184
    iget v13, v0, Lhtl;->c:I

    .line 185
    .line 186
    iget v14, v0, Lhtl;->d:I

    .line 187
    .line 188
    iget v8, v0, Lhtl;->e:I

    .line 189
    .line 190
    iget-object v3, v0, Lhtl;->f:Lkzi;

    .line 191
    .line 192
    iget-object v5, v0, Lhtl;->g:Lkzi;

    .line 193
    .line 194
    iget v4, v0, Lhtl;->j:F

    .line 195
    .line 196
    iget v0, v0, Lhtl;->k:I

    .line 197
    .line 198
    move/from16 v16, v8

    .line 199
    .line 200
    move-object v8, v15

    .line 201
    move-object v1, v15

    .line 202
    move/from16 v15, v16

    .line 203
    .line 204
    move-object/from16 v16, v3

    .line 205
    .line 206
    move-object/from16 v17, v5

    .line 207
    .line 208
    move-object/from16 v18, v6

    .line 209
    .line 210
    move-object/from16 v19, v7

    .line 211
    .line 212
    move/from16 v20, v4

    .line 213
    .line 214
    move/from16 v21, v0

    .line 215
    .line 216
    invoke-direct/range {v8 .. v21}, Lhtm;-><init>(JJIIILkzi;Lkzi;Lhtj;Lpj;FI)V

    .line 217
    .line 218
    .line 219
    iget-wide v3, v1, Lhtm;->a:J

    .line 220
    .line 221
    const-wide/16 v5, 0xa

    .line 222
    .line 223
    cmp-long v0, v3, v5

    .line 224
    .line 225
    if-ltz v0, :cond_1

    .line 226
    .line 227
    const/4 v0, 0x1

    .line 228
    goto :goto_0

    .line 229
    :cond_1
    const/4 v0, 0x0

    .line 230
    :goto_0
    const-string v3, "intervalMillis must be at least 10"

    .line 231
    .line 232
    invoke-static {v0, v3}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    iget v0, v1, Lhtm;->d:I

    .line 236
    .line 237
    const/16 v3, 0x1e0

    .line 238
    .line 239
    if-lt v0, v3, :cond_2

    .line 240
    .line 241
    const/4 v0, 0x1

    .line 242
    goto :goto_1

    .line 243
    :cond_2
    const/4 v0, 0x0

    .line 244
    :goto_1
    const-string v3, "imageWidth must be at least 480"

    .line 245
    .line 246
    invoke-static {v0, v3}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    iget v0, v1, Lhtm;->e:I

    .line 250
    .line 251
    const/16 v3, 0x280

    .line 252
    .line 253
    if-lt v0, v3, :cond_3

    .line 254
    .line 255
    const/4 v3, 0x1

    .line 256
    goto :goto_2

    .line 257
    :cond_3
    const/4 v3, 0x0

    .line 258
    :goto_2
    const-string v0, "imageHeight must be at least 640"

    .line 259
    .line 260
    invoke-static {v3, v0}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    const-string v0, "oomOffset must be non-negative."

    .line 264
    .line 265
    const/4 v3, 0x1

    .line 266
    invoke-static {v3, v0}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    iput-object v1, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->m:Lhtm;

    .line 270
    .line 271
    invoke-static {}, Lhtd;->a()Lhtc;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    iget-object v1, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 276
    .line 277
    iget v1, v1, Lbsx;->p:I

    .line 278
    .line 279
    invoke-virtual {v0, v1}, Lhtc;->b(I)V

    .line 280
    .line 281
    .line 282
    iget-object v1, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 283
    .line 284
    iget v3, v1, Lbsx;->k:I

    .line 285
    .line 286
    iget v1, v1, Lbsx;->l:I

    .line 287
    .line 288
    invoke-static {v3, v1}, Lhtb;->a(II)Lhtb;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    iput-object v1, v0, Lhtc;->a:Lhtb;

    .line 293
    .line 294
    invoke-virtual {v0}, Lhtc;->a()Lhtd;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    iput-object v0, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->n:Lhtd;

    .line 299
    .line 300
    invoke-virtual {v2}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->getResources()Landroid/content/res/Resources;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-static {v0}, Lhty;->b(Landroid/content/res/Configuration;)Z

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    iput-boolean v0, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->y:Z

    .line 313
    .line 314
    iget-object v0, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->j:Lmar;

    .line 315
    .line 316
    new-instance v1, Lmbb;

    .line 317
    .line 318
    invoke-direct {v1, v0}, Lmbb;-><init>(Ljava/util/concurrent/Executor;)V

    .line 319
    .line 320
    .line 321
    iput-object v1, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->l:Ljava/util/concurrent/Executor;

    .line 322
    .line 323
    return-void

    .line 324
    :cond_4
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 325
    .line 326
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 327
    .line 328
    .line 329
    iget-short v2, v0, Lhtl;->l:S

    .line 330
    .line 331
    const/4 v3, 0x1

    .line 332
    and-int/2addr v2, v3

    .line 333
    if-nez v2, :cond_5

    .line 334
    .line 335
    const-string v2, " intervalMillis"

    .line 336
    .line 337
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    :cond_5
    iget-short v2, v0, Lhtl;->l:S

    .line 341
    .line 342
    and-int/lit8 v2, v2, 0x2

    .line 343
    .line 344
    if-nez v2, :cond_6

    .line 345
    .line 346
    const-string v2, " faceDetectionEnabled"

    .line 347
    .line 348
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    :cond_6
    iget-short v2, v0, Lhtl;->l:S

    .line 352
    .line 353
    and-int/lit8 v2, v2, 0x4

    .line 354
    .line 355
    if-nez v2, :cond_7

    .line 356
    .line 357
    const-string v2, " exposureNanoSec"

    .line 358
    .line 359
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    :cond_7
    iget-short v2, v0, Lhtl;->l:S

    .line 363
    .line 364
    and-int/lit8 v2, v2, 0x8

    .line 365
    .line 366
    if-nez v2, :cond_8

    .line 367
    .line 368
    const-string v2, " sensorISO"

    .line 369
    .line 370
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    :cond_8
    iget-short v2, v0, Lhtl;->l:S

    .line 374
    .line 375
    and-int/lit8 v2, v2, 0x10

    .line 376
    .line 377
    if-nez v2, :cond_9

    .line 378
    .line 379
    const-string v2, " imageWidth"

    .line 380
    .line 381
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    :cond_9
    iget-short v2, v0, Lhtl;->l:S

    .line 385
    .line 386
    and-int/lit8 v2, v2, 0x20

    .line 387
    .line 388
    if-nez v2, :cond_a

    .line 389
    .line 390
    const-string v2, " imageHeight"

    .line 391
    .line 392
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    :cond_a
    iget-object v2, v0, Lhtl;->h:Lhtj;

    .line 396
    .line 397
    if-nez v2, :cond_b

    .line 398
    .line 399
    const-string v2, " cameraType"

    .line 400
    .line 401
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    :cond_b
    iget-object v2, v0, Lhtl;->i:Lpj;

    .line 405
    .line 406
    if-nez v2, :cond_c

    .line 407
    .line 408
    const-string v2, " cameraSelector"

    .line 409
    .line 410
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    :cond_c
    iget-short v2, v0, Lhtl;->l:S

    .line 414
    .line 415
    and-int/lit8 v2, v2, 0x40

    .line 416
    .line 417
    if-nez v2, :cond_d

    .line 418
    .line 419
    const-string v2, " zoomLevel"

    .line 420
    .line 421
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    :cond_d
    iget-short v2, v0, Lhtl;->l:S

    .line 425
    .line 426
    and-int/lit16 v2, v2, 0x80

    .line 427
    .line 428
    if-nez v2, :cond_e

    .line 429
    .line 430
    const-string v2, " videoStabilization"

    .line 431
    .line 432
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    :cond_e
    iget v2, v0, Lhtl;->m:I

    .line 436
    .line 437
    if-nez v2, :cond_f

    .line 438
    .line 439
    const-string v2, " outputFormat"

    .line 440
    .line 441
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    :cond_f
    iget-short v0, v0, Lhtl;->l:S

    .line 445
    .line 446
    and-int/lit16 v0, v0, 0x100

    .line 447
    .line 448
    if-nez v0, :cond_10

    .line 449
    .line 450
    const-string v0, " oomOffset"

    .line 451
    .line 452
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 456
    .line 457
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    const-string v2, "Missing required properties:"

    .line 462
    .line 463
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    throw v0

    .line 471
    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    .line 472
    .line 473
    const-string v1, "Null cameraSelector"

    .line 474
    .line 475
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    throw v0

    .line 479
    :cond_12
    new-instance v0, Ljava/lang/NullPointerException;

    .line 480
    .line 481
    const-string v1, "Null streamUseCase"

    .line 482
    .line 483
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    throw v0

    .line 487
    :cond_13
    new-instance v0, Ljava/lang/NullPointerException;

    .line 488
    .line 489
    const-string v1, "Null autoExposureFpsRange"

    .line 490
    .line 491
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    throw v0

    .line 495
    :cond_14
    new-instance v0, Ljava/lang/NullPointerException;

    .line 496
    .line 497
    const-string v1, "Null outputFormat"

    .line 498
    .line 499
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    throw v0
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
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
