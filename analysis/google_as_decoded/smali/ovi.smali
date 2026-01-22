.class final Lovi;
.super Lovg;
.source "PG"


# instance fields
.field final synthetic c:Lovm;

.field private final d:Lotj;

.field private e:J

.field private f:Z


# direct methods
.method public constructor <init>(Lovm;Lotj;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lovi;->c:Lovm;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lovg;-><init>(Lovm;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lovi;->d:Lotj;

    .line 7
    .line 8
    const-wide/16 p1, -0x1

    .line 9
    .line 10
    iput-wide p1, p0, Lovi;->e:J

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lovi;->f:Z

    .line 14
    .line 15
    return-void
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
.method public final b(Loyj;J)J
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lovg;->a:Z

    .line 4
    .line 5
    if-nez v1, :cond_19

    .line 6
    .line 7
    iget-boolean v1, v0, Lovi;->f:Z

    .line 8
    .line 9
    const-wide/16 v2, -0x1

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    move-wide v0, v2

    .line 14
    goto/16 :goto_a

    .line 15
    .line 16
    :cond_0
    iget-wide v4, v0, Lovi;->e:J

    .line 17
    .line 18
    const-wide/16 v6, 0x0

    .line 19
    .line 20
    cmp-long v1, v4, v6

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    cmp-long v1, v4, v2

    .line 25
    .line 26
    if-nez v1, :cond_14

    .line 27
    .line 28
    move-wide v4, v2

    .line 29
    :cond_1
    cmp-long v1, v4, v2

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-object v1, v0, Lovi;->c:Lovm;

    .line 34
    .line 35
    iget-object v1, v1, Lovm;->c:Loyl;

    .line 36
    .line 37
    invoke-interface {v1}, Loyl;->n()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    :cond_2
    :try_start_0
    iget-object v1, v0, Lovi;->c:Lovm;

    .line 41
    .line 42
    iget-object v1, v1, Lovm;->c:Loyl;

    .line 43
    .line 44
    move-object v4, v1

    .line 45
    check-cast v4, Lozc;

    .line 46
    .line 47
    const-wide/16 v8, 0x1

    .line 48
    .line 49
    invoke-virtual {v4, v8, v9}, Lozc;->x(J)V

    .line 50
    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    :goto_0
    add-int/lit8 v8, v5, 0x1

    .line 54
    .line 55
    move-object v9, v1

    .line 56
    check-cast v9, Lozc;

    .line 57
    .line 58
    int-to-long v10, v8

    .line 59
    invoke-virtual {v9, v10, v11}, Lozc;->A(J)Z

    .line 60
    .line 61
    .line 62
    move-result v9
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    const-string v10, "Expected leading [0-9a-fA-F] character but was 0x"

    .line 64
    .line 65
    const/16 v11, 0x46

    .line 66
    .line 67
    const/16 v12, 0x66

    .line 68
    .line 69
    const/16 v13, 0x41

    .line 70
    .line 71
    const/16 v14, 0x39

    .line 72
    .line 73
    const/16 v15, 0x61

    .line 74
    .line 75
    const/16 v2, 0x30

    .line 76
    .line 77
    if-eqz v9, :cond_8

    .line 78
    .line 79
    :try_start_1
    move-object v3, v1

    .line 80
    check-cast v3, Lozc;

    .line 81
    .line 82
    iget-object v3, v3, Lozc;->b:Loyj;

    .line 83
    .line 84
    int-to-long v6, v5

    .line 85
    invoke-virtual {v3, v6, v7}, Loyj;->c(J)B

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-lt v3, v2, :cond_3

    .line 90
    .line 91
    if-le v3, v14, :cond_5

    .line 92
    .line 93
    :cond_3
    if-lt v3, v15, :cond_4

    .line 94
    .line 95
    if-le v3, v12, :cond_5

    .line 96
    .line 97
    :cond_4
    if-lt v3, v13, :cond_6

    .line 98
    .line 99
    if-le v3, v11, :cond_5

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_5
    move v5, v8

    .line 103
    const-wide/16 v2, -0x1

    .line 104
    .line 105
    const-wide/16 v6, 0x0

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_6
    :goto_1
    if-eqz v5, :cond_7

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_7
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 112
    .line 113
    const/16 v1, 0x10

    .line 114
    .line 115
    invoke-static {v3, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    const-string v2, "toString(...)"

    .line 120
    .line 121
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v10, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw v0

    .line 136
    :cond_8
    :goto_2
    check-cast v1, Lozc;

    .line 137
    .line 138
    iget-object v1, v1, Lozc;->b:Loyj;

    .line 139
    .line 140
    iget-wide v5, v1, Loyj;->b:J

    .line 141
    .line 142
    const-wide/16 v7, 0x0

    .line 143
    .line 144
    cmp-long v3, v5, v7

    .line 145
    .line 146
    if-eqz v3, :cond_18

    .line 147
    .line 148
    const/4 v3, 0x0

    .line 149
    const-wide/16 v5, 0x0

    .line 150
    .line 151
    const/4 v7, 0x0

    .line 152
    :goto_3
    iget-object v8, v1, Loyj;->a:Lozd;

    .line 153
    .line 154
    invoke-static {v8}, Logo;->b(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object v9, v8, Lozd;->a:[B

    .line 158
    .line 159
    iget v4, v8, Lozd;->b:I

    .line 160
    .line 161
    iget v11, v8, Lozd;->c:I

    .line 162
    .line 163
    :goto_4
    if-ge v4, v11, :cond_e

    .line 164
    .line 165
    aget-byte v13, v9, v4

    .line 166
    .line 167
    if-lt v13, v2, :cond_9

    .line 168
    .line 169
    if-gt v13, v14, :cond_9

    .line 170
    .line 171
    add-int/lit8 v19, v13, -0x30

    .line 172
    .line 173
    :goto_5
    move/from16 v2, v19

    .line 174
    .line 175
    goto :goto_6

    .line 176
    :cond_9
    if-lt v13, v15, :cond_a

    .line 177
    .line 178
    if-gt v13, v12, :cond_a

    .line 179
    .line 180
    add-int/lit8 v19, v13, -0x57

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_a
    const/16 v2, 0x41

    .line 184
    .line 185
    if-lt v13, v2, :cond_c

    .line 186
    .line 187
    const/16 v2, 0x46

    .line 188
    .line 189
    if-gt v13, v2, :cond_c

    .line 190
    .line 191
    add-int/lit8 v18, v13, -0x37

    .line 192
    .line 193
    move/from16 v2, v18

    .line 194
    .line 195
    :goto_6
    const-wide/high16 v20, -0x1000000000000000L    # -3.105036184601418E231

    .line 196
    .line 197
    and-long v20, v5, v20

    .line 198
    .line 199
    const-wide/16 v16, 0x0

    .line 200
    .line 201
    cmp-long v18, v20, v16

    .line 202
    .line 203
    if-nez v18, :cond_b

    .line 204
    .line 205
    const/4 v13, 0x4

    .line 206
    shl-long/2addr v5, v13

    .line 207
    int-to-long v12, v2

    .line 208
    or-long/2addr v5, v12

    .line 209
    add-int/lit8 v3, v3, 0x1

    .line 210
    .line 211
    add-int/lit8 v4, v4, 0x1

    .line 212
    .line 213
    const/16 v2, 0x30

    .line 214
    .line 215
    const/16 v12, 0x66

    .line 216
    .line 217
    const/16 v13, 0x41

    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_b
    new-instance v0, Loyj;

    .line 221
    .line 222
    invoke-direct {v0}, Loyj;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, v5, v6}, Loyj;->Q(J)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0, v13}, Loyj;->I(I)V

    .line 229
    .line 230
    .line 231
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 232
    .line 233
    invoke-virtual {v0}, Loyj;->l()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    const-string v2, "Number too large: "

    .line 238
    .line 239
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-direct {v1, v0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw v1

    .line 247
    :cond_c
    const/4 v7, 0x1

    .line 248
    if-eqz v3, :cond_d

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_d
    shr-int/lit8 v0, v13, 0x4

    .line 252
    .line 253
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 254
    .line 255
    sget-object v2, Lozm;->a:[C

    .line 256
    .line 257
    and-int/lit8 v0, v0, 0xf

    .line 258
    .line 259
    aget-char v0, v2, v0

    .line 260
    .line 261
    and-int/lit8 v2, v13, 0xf

    .line 262
    .line 263
    sget-object v3, Lozm;->a:[C

    .line 264
    .line 265
    aget-char v2, v3, v2

    .line 266
    .line 267
    const/4 v3, 0x2

    .line 268
    new-array v3, v3, [C

    .line 269
    .line 270
    const/4 v4, 0x0

    .line 271
    aput-char v0, v3, v4

    .line 272
    .line 273
    aput-char v2, v3, v7

    .line 274
    .line 275
    new-instance v0, Ljava/lang/String;

    .line 276
    .line 277
    invoke-direct {v0, v3}, Ljava/lang/String;-><init>([C)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v10, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-direct {v1, v0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    throw v1

    .line 288
    :cond_e
    :goto_7
    if-ne v4, v11, :cond_f

    .line 289
    .line 290
    invoke-virtual {v8}, Lozd;->a()Lozd;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    iput-object v2, v1, Loyj;->a:Lozd;

    .line 295
    .line 296
    invoke-static {v8}, Loze;->b(Lozd;)V

    .line 297
    .line 298
    .line 299
    goto :goto_8

    .line 300
    :cond_f
    iput v4, v8, Lozd;->b:I

    .line 301
    .line 302
    :goto_8
    if-nez v7, :cond_11

    .line 303
    .line 304
    iget-object v2, v1, Loyj;->a:Lozd;

    .line 305
    .line 306
    if-nez v2, :cond_10

    .line 307
    .line 308
    goto :goto_9

    .line 309
    :cond_10
    const/16 v2, 0x30

    .line 310
    .line 311
    const/16 v11, 0x46

    .line 312
    .line 313
    const/16 v12, 0x66

    .line 314
    .line 315
    const/16 v13, 0x41

    .line 316
    .line 317
    goto/16 :goto_3

    .line 318
    .line 319
    :cond_11
    :goto_9
    iget-wide v7, v1, Loyj;->b:J

    .line 320
    .line 321
    int-to-long v2, v3

    .line 322
    sub-long/2addr v7, v2

    .line 323
    iput-wide v7, v1, Loyj;->b:J

    .line 324
    .line 325
    iput-wide v5, v0, Lovi;->e:J

    .line 326
    .line 327
    iget-object v1, v0, Lovi;->c:Lovm;

    .line 328
    .line 329
    iget-object v1, v1, Lovm;->c:Loyl;

    .line 330
    .line 331
    invoke-interface {v1}, Loyl;->n()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    invoke-static {v1}, Logy;->p(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    iget-wide v2, v0, Lovi;->e:J

    .line 344
    .line 345
    const-wide/16 v4, 0x0

    .line 346
    .line 347
    cmp-long v2, v2, v4

    .line 348
    .line 349
    if-ltz v2, :cond_17

    .line 350
    .line 351
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    if-lez v2, :cond_12

    .line 356
    .line 357
    const-string v2, ";"

    .line 358
    .line 359
    invoke-static {v1, v2}, Logy;->Q(Ljava/lang/String;Ljava/lang/String;)Z

    .line 360
    .line 361
    .line 362
    move-result v2
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 363
    if-eqz v2, :cond_17

    .line 364
    .line 365
    :cond_12
    iget-wide v1, v0, Lovi;->e:J

    .line 366
    .line 367
    const-wide/16 v3, 0x0

    .line 368
    .line 369
    cmp-long v1, v1, v3

    .line 370
    .line 371
    if-nez v1, :cond_13

    .line 372
    .line 373
    const/4 v1, 0x0

    .line 374
    iput-boolean v1, v0, Lovi;->f:Z

    .line 375
    .line 376
    iget-object v1, v0, Lovi;->c:Lovm;

    .line 377
    .line 378
    iget-object v2, v1, Lovm;->f:Lovf;

    .line 379
    .line 380
    invoke-virtual {v2}, Lovf;->b()Loth;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    iput-object v2, v1, Lovm;->g:Loth;

    .line 385
    .line 386
    iget-object v1, v0, Lovi;->c:Lovm;

    .line 387
    .line 388
    iget-object v1, v1, Lovm;->a:Lotm;

    .line 389
    .line 390
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    iget-object v2, v0, Lovi;->d:Lotj;

    .line 394
    .line 395
    iget-object v3, v0, Lovi;->c:Lovm;

    .line 396
    .line 397
    iget-object v3, v3, Lovm;->g:Loth;

    .line 398
    .line 399
    invoke-static {v3}, Logo;->b(Ljava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    iget-object v1, v1, Lotm;->i:Losz;

    .line 403
    .line 404
    invoke-static {v1, v2, v3}, Lova;->a(Losz;Lotj;Loth;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual/range {p0 .. p0}, Lovg;->c()V

    .line 408
    .line 409
    .line 410
    :cond_13
    iget-boolean v1, v0, Lovi;->f:Z

    .line 411
    .line 412
    if-eqz v1, :cond_16

    .line 413
    .line 414
    :cond_14
    const-wide/16 v1, 0x2000

    .line 415
    .line 416
    iget-wide v3, v0, Lovi;->e:J

    .line 417
    .line 418
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 419
    .line 420
    .line 421
    move-result-wide v1

    .line 422
    move-object/from16 v3, p1

    .line 423
    .line 424
    invoke-super {v0, v3, v1, v2}, Lovg;->b(Loyj;J)J

    .line 425
    .line 426
    .line 427
    move-result-wide v1

    .line 428
    const-wide/16 v3, -0x1

    .line 429
    .line 430
    cmp-long v3, v1, v3

    .line 431
    .line 432
    if-eqz v3, :cond_15

    .line 433
    .line 434
    iget-wide v3, v0, Lovi;->e:J

    .line 435
    .line 436
    sub-long/2addr v3, v1

    .line 437
    iput-wide v3, v0, Lovi;->e:J

    .line 438
    .line 439
    return-wide v1

    .line 440
    :cond_15
    iget-object v1, v0, Lovi;->c:Lovm;

    .line 441
    .line 442
    iget-object v1, v1, Lovm;->b:Loup;

    .line 443
    .line 444
    invoke-virtual {v1}, Loup;->e()V

    .line 445
    .line 446
    .line 447
    new-instance v1, Ljava/net/ProtocolException;

    .line 448
    .line 449
    const-string v2, "unexpected end of stream"

    .line 450
    .line 451
    invoke-direct {v1, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual/range {p0 .. p0}, Lovg;->c()V

    .line 455
    .line 456
    .line 457
    throw v1

    .line 458
    :cond_16
    const-wide/16 v0, -0x1

    .line 459
    .line 460
    :goto_a
    return-wide v0

    .line 461
    :cond_17
    :try_start_2
    new-instance v2, Ljava/net/ProtocolException;

    .line 462
    .line 463
    iget-wide v3, v0, Lovi;->e:J

    .line 464
    .line 465
    new-instance v0, Ljava/lang/StringBuilder;

    .line 466
    .line 467
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 468
    .line 469
    .line 470
    const-string v5, "expected chunk size and optional extensions but was \""

    .line 471
    .line 472
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 479
    .line 480
    .line 481
    const-string v1, "\""

    .line 482
    .line 483
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    invoke-direct {v2, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    throw v2

    .line 494
    :cond_18
    new-instance v0, Ljava/io/EOFException;

    .line 495
    .line 496
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 497
    .line 498
    .line 499
    throw v0
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0

    .line 500
    :catch_0
    move-exception v0

    .line 501
    new-instance v1, Ljava/net/ProtocolException;

    .line 502
    .line 503
    invoke-virtual {v0}, Ljava/lang/NumberFormatException;->getMessage()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    throw v1

    .line 511
    :cond_19
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 512
    .line 513
    const-string v1, "closed"

    .line 514
    .line 515
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    throw v0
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
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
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

.method public final close()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lovg;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Lovi;->f:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    invoke-static {p0, v0}, Loty;->D(Lozi;Ljava/util/concurrent/TimeUnit;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lovi;->c:Lovm;

    .line 19
    .line 20
    iget-object v0, v0, Lovm;->b:Loup;

    .line 21
    .line 22
    invoke-virtual {v0}, Loup;->e()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lovg;->c()V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, Lovg;->d()V

    .line 29
    .line 30
    .line 31
    return-void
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
