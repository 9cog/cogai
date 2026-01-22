.class public final Llrd;
.super Llqq;
.source "PG"


# static fields
.field public static final a:Ljava/util/Set;

.field public static final b:Llqa;

.field public static final c:Llrb;


# instance fields
.field private final d:Ljava/lang/String;

.field private final e:Ljava/util/logging/Level;

.field private final f:Ljava/util/Set;

.field private final g:Llqa;

.field private final h:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    new-array v1, v1, [Llot;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    sget-object v3, Llof;->a:Llot;

    .line 8
    .line 9
    aput-object v3, v1, v2

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    sget-object v3, Llpi;->a:Llot;

    .line 13
    .line 14
    aput-object v3, v1, v2

    .line 15
    .line 16
    sget-object v2, Llpj;->a:Llot;

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    aput-object v2, v1, v3

    .line 20
    .line 21
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Llrd;->a:Ljava/util/Set;

    .line 33
    .line 34
    invoke-static {v0}, Llqd;->a(Ljava/util/Set;)Llqa;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    sput-object v1, Llrd;->b:Llqa;

    .line 39
    .line 40
    new-instance v2, Llrb;

    .line 41
    .line 42
    sget-object v4, Ljava/util/logging/Level;->ALL:Ljava/util/logging/Level;

    .line 43
    .line 44
    invoke-direct {v2, v3, v4, v0, v1}, Llrb;-><init>(ILjava/util/logging/Level;Ljava/util/Set;Llqa;)V

    .line 45
    .line 46
    .line 47
    sput-object v2, Llrd;->c:Llrb;

    .line 48
    .line 49
    return-void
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

.method public constructor <init>(Ljava/lang/String;ILjava/util/logging/Level;Ljava/util/Set;Llqa;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llqq;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Llre;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Llrd;->d:Ljava/lang/String;

    .line 9
    .line 10
    const/4 p1, 0x2

    .line 11
    iput p1, p0, Llrd;->h:I

    .line 12
    .line 13
    iput-object p3, p0, Llrd;->e:Ljava/util/logging/Level;

    .line 14
    .line 15
    iput-object p4, p0, Llrd;->f:Ljava/util/Set;

    .line 16
    .line 17
    iput-object p5, p0, Llrd;->g:Llqa;

    .line 18
    .line 19
    return-void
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
    .line 501
    .line 502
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
.end method

.method public static c(Llpo;Ljava/lang/String;ILjava/util/logging/Level;Ljava/util/Set;Llqa;)V
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-interface/range {p0 .. p0}, Llpo;->l()Llpt;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Llpj;->a:Llot;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Llpt;->d(Llot;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Boolean;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_3b

    .line 22
    .line 23
    :cond_0
    invoke-static {}, Llqn;->f()Llpt;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface/range {p0 .. p0}, Llpo;->l()Llpt;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Llqk;->c:Llqk;

    .line 32
    .line 33
    invoke-virtual {v2}, Llpt;->b()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    sget-object v1, Llqk;->c:Llqk;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v4, 0x1c

    .line 43
    .line 44
    if-gt v3, v4, :cond_2

    .line 45
    .line 46
    new-instance v3, Llqi;

    .line 47
    .line 48
    invoke-direct {v3, v1, v2}, Llqi;-><init>(Llpt;Llpt;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    new-instance v3, Llqj;

    .line 53
    .line 54
    invoke-direct {v3, v1, v2}, Llqj;-><init>(Llpt;Llpt;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    move-object v1, v3

    .line 58
    :goto_1
    invoke-interface/range {p0 .. p0}, Llpo;->o()Ljava/util/logging/Level;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Ljava/util/logging/Level;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual/range {p3 .. p3}, Ljava/util/logging/Level;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    const/4 v4, 0x0

    .line 71
    if-ge v2, v3, :cond_3

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    goto :goto_2

    .line 75
    :cond_3
    move v2, v4

    .line 76
    :goto_2
    const/4 v3, 0x2

    .line 77
    if-nez v2, :cond_5

    .line 78
    .line 79
    sget v6, Llqo;->a:I

    .line 80
    .line 81
    invoke-interface/range {p0 .. p0}, Llpo;->m()Llqp;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    if-nez v6, :cond_5

    .line 86
    .line 87
    invoke-virtual {v1}, Llqk;->a()I

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    invoke-interface/range {p4 .. p4}, Ljava/util/Set;->size()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-gt v6, v7, :cond_5

    .line 96
    .line 97
    invoke-virtual {v1}, Llqk;->b()Ljava/util/Set;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    move-object/from16 v7, p4

    .line 102
    .line 103
    invoke-interface {v7, v6}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    if-nez v6, :cond_4

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_4
    invoke-interface/range {p0 .. p0}, Llpo;->n()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-static {v1}, Llpr;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    goto/16 :goto_17

    .line 119
    .line 120
    :cond_5
    :goto_3
    new-instance v6, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-interface/range {p0 .. p0}, Llpo;->f()Llok;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    invoke-static {v3, v7, v6}, Llre;->f(ILlok;Ljava/lang/StringBuilder;)Z

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    if-eqz v7, :cond_6

    .line 134
    .line 135
    const-string v7, " "

    .line 136
    .line 137
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    :cond_6
    if-eqz v2, :cond_7

    .line 141
    .line 142
    invoke-interface/range {p0 .. p0}, Llpo;->m()Llqp;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    if-eqz v2, :cond_7

    .line 147
    .line 148
    const-string v1, "(REDACTED) "

    .line 149
    .line 150
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-interface/range {p0 .. p0}, Llpo;->m()Llqp;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    iget-object v1, v1, Llqp;->b:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    goto/16 :goto_16

    .line 163
    .line 164
    :cond_7
    invoke-interface/range {p0 .. p0}, Llpo;->m()Llqp;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    if-eqz v2, :cond_36

    .line 169
    .line 170
    new-instance v2, Llrt;

    .line 171
    .line 172
    invoke-interface/range {p0 .. p0}, Llpo;->m()Llqp;

    .line 173
    .line 174
    .line 175
    move-result-object v7

    .line 176
    invoke-interface/range {p0 .. p0}, Llpo;->U()[Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    invoke-direct {v2, v7, v8, v6}, Llrt;-><init>(Llqp;[Ljava/lang/Object;Ljava/lang/StringBuilder;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2}, Llrt;->b()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    invoke-static {v7, v4}, Llrw;->b(Ljava/lang/String;I)I

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    move v10, v4

    .line 192
    const/4 v11, -0x1

    .line 193
    :goto_4
    if-ltz v8, :cond_33

    .line 194
    .line 195
    add-int/lit8 v12, v8, 0x1

    .line 196
    .line 197
    move v14, v4

    .line 198
    move v13, v12

    .line 199
    :goto_5
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 200
    .line 201
    .line 202
    move-result v15

    .line 203
    const-string v3, "unterminated parameter"

    .line 204
    .line 205
    if-ge v13, v15, :cond_32

    .line 206
    .line 207
    add-int/lit8 v15, v13, 0x1

    .line 208
    .line 209
    invoke-virtual {v7, v13}, Ljava/lang/String;->charAt(I)C

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    add-int/lit8 v5, v4, -0x30

    .line 214
    .line 215
    int-to-char v5, v5

    .line 216
    const/16 v9, 0xa

    .line 217
    .line 218
    if-ge v5, v9, :cond_9

    .line 219
    .line 220
    mul-int/lit8 v14, v14, 0xa

    .line 221
    .line 222
    add-int/2addr v14, v5

    .line 223
    const v3, 0xf4240

    .line 224
    .line 225
    .line 226
    if-ge v14, v3, :cond_8

    .line 227
    .line 228
    move v13, v15

    .line 229
    const/4 v3, 0x2

    .line 230
    const/4 v4, 0x0

    .line 231
    goto :goto_5

    .line 232
    :cond_8
    const-string v0, "index too large"

    .line 233
    .line 234
    invoke-static {v0, v7, v8, v15}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    throw v0

    .line 239
    :cond_9
    const/16 v5, 0x24

    .line 240
    .line 241
    const/16 v9, 0x30

    .line 242
    .line 243
    if-ne v4, v5, :cond_d

    .line 244
    .line 245
    sub-int v4, v13, v12

    .line 246
    .line 247
    if-eqz v4, :cond_c

    .line 248
    .line 249
    invoke-virtual {v7, v12}, Ljava/lang/String;->charAt(I)C

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    if-eq v4, v9, :cond_b

    .line 254
    .line 255
    add-int/lit8 v14, v14, -0x1

    .line 256
    .line 257
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    if-eq v15, v4, :cond_a

    .line 262
    .line 263
    add-int/lit8 v13, v13, 0x2

    .line 264
    .line 265
    invoke-virtual {v7, v15}, Ljava/lang/String;->charAt(I)C

    .line 266
    .line 267
    .line 268
    move v11, v14

    .line 269
    goto :goto_6

    .line 270
    :cond_a
    invoke-static {v3, v7, v8}, Llrv;->c(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    throw v0

    .line 275
    :cond_b
    const-string v0, "index has leading zero"

    .line 276
    .line 277
    invoke-static {v0, v7, v8, v15}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    throw v0

    .line 282
    :cond_c
    const-string v0, "missing index"

    .line 283
    .line 284
    invoke-static {v0, v7, v8, v15}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    throw v0

    .line 289
    :cond_d
    const/16 v5, 0x3c

    .line 290
    .line 291
    if-ne v4, v5, :cond_10

    .line 292
    .line 293
    const/4 v4, -0x1

    .line 294
    if-eq v11, v4, :cond_f

    .line 295
    .line 296
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    if-eq v15, v4, :cond_e

    .line 301
    .line 302
    add-int/lit8 v13, v13, 0x2

    .line 303
    .line 304
    invoke-virtual {v7, v15}, Ljava/lang/String;->charAt(I)C

    .line 305
    .line 306
    .line 307
    :goto_6
    move v12, v15

    .line 308
    const/4 v4, -0x1

    .line 309
    move v15, v13

    .line 310
    goto :goto_7

    .line 311
    :cond_e
    invoke-static {v3, v7, v8}, Llrv;->c(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    throw v0

    .line 316
    :cond_f
    const-string v0, "invalid relative parameter"

    .line 317
    .line 318
    invoke-static {v0, v7, v8, v15}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    throw v0

    .line 323
    :cond_10
    add-int/lit8 v4, v10, 0x1

    .line 324
    .line 325
    move v11, v10

    .line 326
    move v10, v4

    .line 327
    const/4 v4, -0x1

    .line 328
    :goto_7
    add-int/2addr v15, v4

    .line 329
    :goto_8
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 330
    .line 331
    .line 332
    move-result v4

    .line 333
    if-ge v15, v4, :cond_31

    .line 334
    .line 335
    invoke-virtual {v7, v15}, Ljava/lang/String;->charAt(I)C

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    and-int/lit8 v4, v4, -0x21

    .line 340
    .line 341
    add-int/lit8 v4, v4, -0x41

    .line 342
    .line 343
    int-to-char v4, v4

    .line 344
    const/16 v5, 0x1a

    .line 345
    .line 346
    if-ge v4, v5, :cond_30

    .line 347
    .line 348
    invoke-virtual {v7, v15}, Ljava/lang/String;->charAt(I)C

    .line 349
    .line 350
    .line 351
    move-result v3

    .line 352
    and-int/lit8 v4, v3, 0x20

    .line 353
    .line 354
    if-nez v4, :cond_11

    .line 355
    .line 356
    const/4 v5, 0x1

    .line 357
    goto :goto_9

    .line 358
    :cond_11
    const/4 v5, 0x0

    .line 359
    :goto_9
    sget-object v13, Llpl;->a:Llpl;

    .line 360
    .line 361
    const/16 v14, 0x20

    .line 362
    .line 363
    if-ne v12, v15, :cond_12

    .line 364
    .line 365
    if-nez v5, :cond_12

    .line 366
    .line 367
    sget-object v5, Llpl;->a:Llpl;

    .line 368
    .line 369
    :goto_a
    move/from16 v18, v10

    .line 370
    .line 371
    goto/16 :goto_e

    .line 372
    .line 373
    :cond_12
    const/4 v13, 0x1

    .line 374
    if-eq v13, v5, :cond_13

    .line 375
    .line 376
    const/4 v5, 0x0

    .line 377
    goto :goto_b

    .line 378
    :cond_13
    const/16 v5, 0x80

    .line 379
    .line 380
    :goto_b
    if-ne v12, v15, :cond_14

    .line 381
    .line 382
    new-instance v9, Llpl;

    .line 383
    .line 384
    const/4 v12, -0x1

    .line 385
    invoke-direct {v9, v5, v12, v12}, Llpl;-><init>(III)V

    .line 386
    .line 387
    .line 388
    move-object v5, v9

    .line 389
    goto :goto_a

    .line 390
    :cond_14
    add-int/lit8 v13, v12, 0x1

    .line 391
    .line 392
    invoke-virtual {v7, v12}, Ljava/lang/String;->charAt(I)C

    .line 393
    .line 394
    .line 395
    move-result v9

    .line 396
    move/from16 v18, v10

    .line 397
    .line 398
    const-string v10, "invalid flag"

    .line 399
    .line 400
    if-lt v9, v14, :cond_19

    .line 401
    .line 402
    const/16 v14, 0x30

    .line 403
    .line 404
    if-le v9, v14, :cond_15

    .line 405
    .line 406
    goto :goto_c

    .line 407
    :cond_15
    invoke-static {v9}, Llpl;->a(C)I

    .line 408
    .line 409
    .line 410
    move-result v17

    .line 411
    if-gez v17, :cond_17

    .line 412
    .line 413
    const/16 v14, 0x2e

    .line 414
    .line 415
    if-ne v9, v14, :cond_16

    .line 416
    .line 417
    new-instance v9, Llpl;

    .line 418
    .line 419
    invoke-static {v7, v13, v15}, Llpl;->b(Ljava/lang/String;II)I

    .line 420
    .line 421
    .line 422
    move-result v10

    .line 423
    const/4 v12, -0x1

    .line 424
    invoke-direct {v9, v5, v12, v10}, Llpl;-><init>(III)V

    .line 425
    .line 426
    .line 427
    move-object v5, v9

    .line 428
    goto :goto_e

    .line 429
    :cond_16
    invoke-static {v10, v7, v12}, Llrv;->a(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    throw v0

    .line 434
    :cond_17
    const/4 v9, 0x1

    .line 435
    shl-int v10, v9, v17

    .line 436
    .line 437
    and-int v9, v5, v10

    .line 438
    .line 439
    if-nez v9, :cond_18

    .line 440
    .line 441
    or-int/2addr v5, v10

    .line 442
    move v12, v13

    .line 443
    move/from16 v10, v18

    .line 444
    .line 445
    const/16 v9, 0x30

    .line 446
    .line 447
    const/16 v14, 0x20

    .line 448
    .line 449
    goto :goto_b

    .line 450
    :cond_18
    const-string v0, "repeated flag"

    .line 451
    .line 452
    invoke-static {v0, v7, v12}, Llrv;->a(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    throw v0

    .line 457
    :cond_19
    :goto_c
    const/16 v14, 0x39

    .line 458
    .line 459
    if-gt v9, v14, :cond_2f

    .line 460
    .line 461
    add-int/lit8 v9, v9, -0x30

    .line 462
    .line 463
    :goto_d
    if-ne v13, v15, :cond_1a

    .line 464
    .line 465
    new-instance v10, Llpl;

    .line 466
    .line 467
    const/4 v12, -0x1

    .line 468
    invoke-direct {v10, v5, v9, v12}, Llpl;-><init>(III)V

    .line 469
    .line 470
    .line 471
    move-object v5, v10

    .line 472
    goto :goto_e

    .line 473
    :cond_1a
    add-int/lit8 v10, v13, 0x1

    .line 474
    .line 475
    invoke-virtual {v7, v13}, Ljava/lang/String;->charAt(I)C

    .line 476
    .line 477
    .line 478
    move-result v14

    .line 479
    const/16 v0, 0x2e

    .line 480
    .line 481
    if-ne v14, v0, :cond_2c

    .line 482
    .line 483
    new-instance v0, Llpl;

    .line 484
    .line 485
    invoke-static {v7, v10, v15}, Llpl;->b(Ljava/lang/String;II)I

    .line 486
    .line 487
    .line 488
    move-result v10

    .line 489
    invoke-direct {v0, v5, v9, v10}, Llpl;-><init>(III)V

    .line 490
    .line 491
    .line 492
    move-object v5, v0

    .line 493
    :goto_e
    invoke-static {v3}, Llpk;->a(C)I

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    sget-object v9, Llpk;->k:[Llpk;

    .line 498
    .line 499
    aget-object v0, v9, v0

    .line 500
    .line 501
    if-eqz v4, :cond_1b

    .line 502
    .line 503
    goto :goto_f

    .line 504
    :cond_1b
    const/4 v4, 0x0

    .line 505
    if-eqz v0, :cond_1c

    .line 506
    .line 507
    iget v9, v0, Llpk;->n:I

    .line 508
    .line 509
    const/16 v10, 0x80

    .line 510
    .line 511
    and-int/2addr v9, v10

    .line 512
    if-nez v9, :cond_1d

    .line 513
    .line 514
    :cond_1c
    move-object v0, v4

    .line 515
    :cond_1d
    :goto_f
    add-int/lit8 v4, v15, 0x1

    .line 516
    .line 517
    if-eqz v0, :cond_20

    .line 518
    .line 519
    iget v3, v0, Llpk;->n:I

    .line 520
    .line 521
    iget-object v9, v0, Llpk;->m:Llpm;

    .line 522
    .line 523
    iget-boolean v9, v9, Llpm;->f:Z

    .line 524
    .line 525
    invoke-virtual {v5, v3, v9}, Llpl;->e(IZ)Z

    .line 526
    .line 527
    .line 528
    move-result v3

    .line 529
    if-eqz v3, :cond_1f

    .line 530
    .line 531
    sget-object v3, Llrq;->c:Ljava/util/Map;

    .line 532
    .line 533
    const/16 v3, 0xa

    .line 534
    .line 535
    if-ge v11, v3, :cond_1e

    .line 536
    .line 537
    invoke-virtual {v5}, Llpl;->c()Z

    .line 538
    .line 539
    .line 540
    move-result v3

    .line 541
    if-eqz v3, :cond_1e

    .line 542
    .line 543
    sget-object v3, Llrq;->c:Ljava/util/Map;

    .line 544
    .line 545
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    check-cast v0, [Llrq;

    .line 550
    .line 551
    const-string v3, "default parameter"

    .line 552
    .line 553
    invoke-static {v0, v3}, Llre;->m(Ljava/lang/Object;Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    aget-object v0, v0, v11

    .line 557
    .line 558
    goto :goto_10

    .line 559
    :cond_1e
    new-instance v3, Llrq;

    .line 560
    .line 561
    invoke-direct {v3, v11, v0, v5}, Llrq;-><init>(ILlpk;Llpl;)V

    .line 562
    .line 563
    .line 564
    move-object v0, v3

    .line 565
    :goto_10
    move-object v3, v0

    .line 566
    const/4 v0, 0x0

    .line 567
    goto :goto_13

    .line 568
    :cond_1f
    const-string v0, "invalid format specifier"

    .line 569
    .line 570
    invoke-static {v0, v7, v8, v4}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    throw v0

    .line 575
    :cond_20
    const/16 v0, 0x74

    .line 576
    .line 577
    const/16 v9, 0xa0

    .line 578
    .line 579
    const-string v10, "invalid format specification"

    .line 580
    .line 581
    if-eq v3, v0, :cond_25

    .line 582
    .line 583
    const/16 v0, 0x54

    .line 584
    .line 585
    if-ne v3, v0, :cond_21

    .line 586
    .line 587
    goto :goto_12

    .line 588
    :cond_21
    const/16 v0, 0x68

    .line 589
    .line 590
    if-eq v3, v0, :cond_23

    .line 591
    .line 592
    const/16 v0, 0x48

    .line 593
    .line 594
    if-ne v3, v0, :cond_22

    .line 595
    .line 596
    goto :goto_11

    .line 597
    :cond_22
    invoke-static {v10, v7, v8, v4}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    throw v0

    .line 602
    :cond_23
    :goto_11
    const/4 v0, 0x0

    .line 603
    invoke-virtual {v5, v9, v0}, Llpl;->e(IZ)Z

    .line 604
    .line 605
    .line 606
    move-result v3

    .line 607
    if-eqz v3, :cond_24

    .line 608
    .line 609
    new-instance v3, Llrr;

    .line 610
    .line 611
    invoke-direct {v3, v5, v11}, Llrr;-><init>(Llpl;I)V

    .line 612
    .line 613
    .line 614
    goto :goto_13

    .line 615
    :cond_24
    invoke-static {v10, v7, v8, v4}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    throw v0

    .line 620
    :cond_25
    :goto_12
    const/4 v0, 0x0

    .line 621
    invoke-virtual {v5, v9, v0}, Llpl;->e(IZ)Z

    .line 622
    .line 623
    .line 624
    move-result v3

    .line 625
    if-eqz v3, :cond_2b

    .line 626
    .line 627
    add-int/lit8 v15, v15, 0x2

    .line 628
    .line 629
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    if-gt v15, v3, :cond_2a

    .line 634
    .line 635
    invoke-virtual {v7, v4}, Ljava/lang/String;->charAt(I)C

    .line 636
    .line 637
    .line 638
    move-result v3

    .line 639
    sget-object v9, Llrn;->F:Ljava/util/Map;

    .line 640
    .line 641
    invoke-static {v3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 642
    .line 643
    .line 644
    move-result-object v3

    .line 645
    invoke-interface {v9, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v3

    .line 649
    check-cast v3, Llrn;

    .line 650
    .line 651
    if-eqz v3, :cond_29

    .line 652
    .line 653
    new-instance v4, Llro;

    .line 654
    .line 655
    invoke-direct {v4, v5, v11, v3}, Llro;-><init>(Llpl;ILlrn;)V

    .line 656
    .line 657
    .line 658
    move-object v3, v4

    .line 659
    move v4, v15

    .line 660
    :goto_13
    iget v5, v3, Llrp;->a:I

    .line 661
    .line 662
    const/16 v9, 0x20

    .line 663
    .line 664
    if-ge v5, v9, :cond_26

    .line 665
    .line 666
    iget v9, v2, Llrt;->a:I

    .line 667
    .line 668
    const/4 v10, 0x1

    .line 669
    shl-int v12, v10, v5

    .line 670
    .line 671
    or-int/2addr v9, v12

    .line 672
    iput v9, v2, Llrt;->a:I

    .line 673
    .line 674
    :cond_26
    iget v9, v2, Llrt;->b:I

    .line 675
    .line 676
    invoke-static {v9, v5}, Ljava/lang/Math;->max(II)I

    .line 677
    .line 678
    .line 679
    move-result v5

    .line 680
    iput v5, v2, Llrt;->b:I

    .line 681
    .line 682
    invoke-virtual {v2}, Llrt;->a()Llru;

    .line 683
    .line 684
    .line 685
    move-result-object v5

    .line 686
    invoke-virtual {v2}, Llrt;->b()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v9

    .line 690
    iget v10, v2, Llrt;->e:I

    .line 691
    .line 692
    iget-object v12, v2, Llrt;->d:Ljava/lang/StringBuilder;

    .line 693
    .line 694
    invoke-virtual {v5, v12, v9, v10, v8}, Llru;->a(Ljava/lang/StringBuilder;Ljava/lang/String;II)V

    .line 695
    .line 696
    .line 697
    iget-object v5, v2, Llrt;->c:[Ljava/lang/Object;

    .line 698
    .line 699
    iget v8, v3, Llrp;->a:I

    .line 700
    .line 701
    array-length v9, v5

    .line 702
    if-ge v8, v9, :cond_28

    .line 703
    .line 704
    aget-object v5, v5, v8

    .line 705
    .line 706
    if-eqz v5, :cond_27

    .line 707
    .line 708
    invoke-virtual {v3, v2, v5}, Llrp;->a(Llrt;Ljava/lang/Object;)V

    .line 709
    .line 710
    .line 711
    goto :goto_14

    .line 712
    :cond_27
    iget-object v3, v2, Llrt;->d:Ljava/lang/StringBuilder;

    .line 713
    .line 714
    const-string v5, "null"

    .line 715
    .line 716
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 717
    .line 718
    .line 719
    goto :goto_14

    .line 720
    :cond_28
    iget-object v3, v2, Llrt;->d:Ljava/lang/StringBuilder;

    .line 721
    .line 722
    const-string v5, "[ERROR: MISSING LOG ARGUMENT]"

    .line 723
    .line 724
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 725
    .line 726
    .line 727
    :goto_14
    iput v4, v2, Llrt;->e:I

    .line 728
    .line 729
    invoke-static {v7, v4}, Llrw;->b(Ljava/lang/String;I)I

    .line 730
    .line 731
    .line 732
    move-result v8

    .line 733
    move v4, v0

    .line 734
    move/from16 v10, v18

    .line 735
    .line 736
    const/4 v3, 0x2

    .line 737
    move-object/from16 v0, p1

    .line 738
    .line 739
    goto/16 :goto_4

    .line 740
    .line 741
    :cond_29
    const-string v0, "illegal date/time conversion"

    .line 742
    .line 743
    invoke-static {v0, v7, v4}, Llrv;->a(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 744
    .line 745
    .line 746
    move-result-object v0

    .line 747
    throw v0

    .line 748
    :cond_2a
    const-string v0, "truncated format specifier"

    .line 749
    .line 750
    invoke-static {v0, v7, v8}, Llrv;->a(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 751
    .line 752
    .line 753
    move-result-object v0

    .line 754
    throw v0

    .line 755
    :cond_2b
    invoke-static {v10, v7, v8, v4}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    throw v0

    .line 760
    :cond_2c
    const/16 v16, 0x80

    .line 761
    .line 762
    const/16 v17, 0x20

    .line 763
    .line 764
    const/16 v19, 0x0

    .line 765
    .line 766
    add-int/lit8 v14, v14, -0x30

    .line 767
    .line 768
    int-to-char v14, v14

    .line 769
    const/16 v0, 0xa

    .line 770
    .line 771
    if-ge v14, v0, :cond_2e

    .line 772
    .line 773
    mul-int/lit8 v9, v9, 0xa

    .line 774
    .line 775
    add-int/2addr v9, v14

    .line 776
    const v13, 0xf423f

    .line 777
    .line 778
    .line 779
    if-gt v9, v13, :cond_2d

    .line 780
    .line 781
    move-object/from16 v0, p1

    .line 782
    .line 783
    move v13, v10

    .line 784
    goto/16 :goto_d

    .line 785
    .line 786
    :cond_2d
    const-string v0, "width too large"

    .line 787
    .line 788
    invoke-static {v0, v7, v12, v15}, Llrv;->b(Ljava/lang/String;Ljava/lang/String;II)Llrv;

    .line 789
    .line 790
    .line 791
    move-result-object v0

    .line 792
    throw v0

    .line 793
    :cond_2e
    const-string v0, "invalid width character"

    .line 794
    .line 795
    invoke-static {v0, v7, v13}, Llrv;->a(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    throw v0

    .line 800
    :cond_2f
    invoke-static {v10, v7, v12}, Llrv;->a(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 801
    .line 802
    .line 803
    move-result-object v0

    .line 804
    throw v0

    .line 805
    :cond_30
    move/from16 v18, v10

    .line 806
    .line 807
    const/16 v0, 0xa

    .line 808
    .line 809
    const/16 v19, 0x0

    .line 810
    .line 811
    add-int/lit8 v15, v15, 0x1

    .line 812
    .line 813
    move-object/from16 v0, p1

    .line 814
    .line 815
    const/16 v9, 0x30

    .line 816
    .line 817
    goto/16 :goto_8

    .line 818
    .line 819
    :cond_31
    invoke-static {v3, v7, v8}, Llrv;->c(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 820
    .line 821
    .line 822
    move-result-object v0

    .line 823
    throw v0

    .line 824
    :cond_32
    invoke-static {v3, v7, v8}, Llrv;->c(Ljava/lang/String;Ljava/lang/String;I)Llrv;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    throw v0

    .line 829
    :cond_33
    iget v0, v2, Llrt;->a:I

    .line 830
    .line 831
    add-int/lit8 v3, v0, 0x1

    .line 832
    .line 833
    and-int/2addr v3, v0

    .line 834
    if-nez v3, :cond_35

    .line 835
    .line 836
    iget v3, v2, Llrt;->b:I

    .line 837
    .line 838
    const/16 v4, 0x1f

    .line 839
    .line 840
    if-le v3, v4, :cond_34

    .line 841
    .line 842
    const/4 v3, -0x1

    .line 843
    if-ne v0, v3, :cond_35

    .line 844
    .line 845
    :cond_34
    invoke-virtual {v2}, Llrt;->a()Llru;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    invoke-virtual {v2}, Llrt;->b()Ljava/lang/String;

    .line 850
    .line 851
    .line 852
    move-result-object v3

    .line 853
    iget v4, v2, Llrt;->e:I

    .line 854
    .line 855
    invoke-virtual {v2}, Llrt;->b()Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    move-result-object v5

    .line 859
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 860
    .line 861
    .line 862
    move-result v5

    .line 863
    iget-object v7, v2, Llrt;->d:Ljava/lang/StringBuilder;

    .line 864
    .line 865
    invoke-virtual {v0, v7, v3, v4, v5}, Llru;->a(Ljava/lang/StringBuilder;Ljava/lang/String;II)V

    .line 866
    .line 867
    .line 868
    iget-object v0, v2, Llrt;->d:Ljava/lang/StringBuilder;

    .line 869
    .line 870
    invoke-interface/range {p0 .. p0}, Llpo;->U()[Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v3

    .line 874
    array-length v3, v3

    .line 875
    iget v2, v2, Llrt;->b:I

    .line 876
    .line 877
    const/4 v4, 0x1

    .line 878
    add-int/2addr v2, v4

    .line 879
    if-le v3, v2, :cond_37

    .line 880
    .line 881
    const-string v2, " [ERROR: UNUSED LOG ARGUMENTS]"

    .line 882
    .line 883
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 884
    .line 885
    .line 886
    goto :goto_15

    .line 887
    :cond_35
    not-int v0, v0

    .line 888
    invoke-static {v0}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    .line 889
    .line 890
    .line 891
    move-result v0

    .line 892
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 893
    .line 894
    .line 895
    move-result-object v0

    .line 896
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 897
    .line 898
    .line 899
    move-result-object v0

    .line 900
    const-string v1, "unreferenced arguments [first missing index=%d]"

    .line 901
    .line 902
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 903
    .line 904
    .line 905
    move-result-object v0

    .line 906
    new-instance v1, Llrv;

    .line 907
    .line 908
    invoke-direct {v1, v0}, Llrv;-><init>(Ljava/lang/String;)V

    .line 909
    .line 910
    .line 911
    throw v1

    .line 912
    :cond_36
    invoke-interface/range {p0 .. p0}, Llpo;->n()Ljava/lang/Object;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    invoke-static {v0}, Llpr;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 917
    .line 918
    .line 919
    move-result-object v0

    .line 920
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 921
    .line 922
    .line 923
    :cond_37
    :goto_15
    sget v0, Llqo;->a:I

    .line 924
    .line 925
    new-instance v0, Llpn;

    .line 926
    .line 927
    invoke-direct {v0, v6}, Llpn;-><init>(Ljava/lang/StringBuilder;)V

    .line 928
    .line 929
    .line 930
    move-object/from16 v2, p5

    .line 931
    .line 932
    invoke-virtual {v1, v2, v0}, Llqk;->c(Llqa;Ljava/lang/Object;)V

    .line 933
    .line 934
    .line 935
    iget-boolean v1, v0, Llpn;->c:Z

    .line 936
    .line 937
    if-eqz v1, :cond_38

    .line 938
    .line 939
    iget-object v1, v0, Llpn;->b:Ljava/lang/StringBuilder;

    .line 940
    .line 941
    iget-object v0, v0, Llpn;->a:Ljava/lang/String;

    .line 942
    .line 943
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 944
    .line 945
    .line 946
    :cond_38
    :goto_16
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 947
    .line 948
    .line 949
    move-result-object v1

    .line 950
    :goto_17
    invoke-interface/range {p0 .. p0}, Llpo;->l()Llpt;

    .line 951
    .line 952
    .line 953
    move-result-object v0

    .line 954
    sget-object v2, Llof;->a:Llot;

    .line 955
    .line 956
    invoke-virtual {v0, v2}, Llpt;->d(Llot;)Ljava/lang/Object;

    .line 957
    .line 958
    .line 959
    move-result-object v0

    .line 960
    check-cast v0, Ljava/lang/Throwable;

    .line 961
    .line 962
    invoke-interface/range {p0 .. p0}, Llpo;->o()Ljava/util/logging/Level;

    .line 963
    .line 964
    .line 965
    move-result-object v2

    .line 966
    invoke-static {v2}, Llre;->d(Ljava/util/logging/Level;)I

    .line 967
    .line 968
    .line 969
    move-result v2

    .line 970
    const/4 v3, 0x2

    .line 971
    if-eq v2, v3, :cond_3b

    .line 972
    .line 973
    const/4 v3, 0x3

    .line 974
    if-eq v2, v3, :cond_3b

    .line 975
    .line 976
    const/4 v3, 0x4

    .line 977
    if-eq v2, v3, :cond_3a

    .line 978
    .line 979
    const/4 v3, 0x5

    .line 980
    if-eq v2, v3, :cond_39

    .line 981
    .line 982
    move-object/from16 v2, p1

    .line 983
    .line 984
    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 985
    .line 986
    .line 987
    return-void

    .line 988
    :cond_39
    move-object/from16 v2, p1

    .line 989
    .line 990
    invoke-static {v2, v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 991
    .line 992
    .line 993
    return-void

    .line 994
    :cond_3a
    move-object/from16 v2, p1

    .line 995
    .line 996
    invoke-static {v2, v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 997
    .line 998
    .line 999
    :cond_3b
    return-void
.end method


# virtual methods
.method public final a(Llpo;)V
    .locals 6

    .line 1
    iget-object v3, p0, Llrd;->e:Ljava/util/logging/Level;

    .line 2
    .line 3
    iget-object v4, p0, Llrd;->f:Ljava/util/Set;

    .line 4
    .line 5
    iget-object v5, p0, Llrd;->g:Llqa;

    .line 6
    .line 7
    iget-object v1, p0, Llrd;->d:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    move-object v0, p1

    .line 11
    invoke-static/range {v0 .. v5}, Llrd;->c(Llpo;Ljava/lang/String;ILjava/util/logging/Level;Ljava/util/Set;Llqa;)V

    .line 12
    .line 13
    .line 14
    return-void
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

.method public final b(Ljava/util/logging/Level;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Llrd;->d:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1}, Llre;->d(Ljava/util/logging/Level;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_1

    .line 12
    .line 13
    const-string p0, "all"

    .line 14
    .line 15
    invoke-static {p0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method
