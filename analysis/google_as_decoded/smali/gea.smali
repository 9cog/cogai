.class public final synthetic Lgea;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/libraries/barhopper/Barcode;

    .line 4
    .line 5
    sget-object v1, Lmlu;->a:Lmlu;

    .line 6
    .line 7
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget v2, v0, Lcom/google/android/libraries/barhopper/Barcode;->format:I

    .line 12
    .line 13
    const/16 v7, 0xa

    .line 14
    .line 15
    const/16 v8, 0x9

    .line 16
    .line 17
    const/4 v9, 0x7

    .line 18
    const/4 v10, 0x6

    .line 19
    const/4 v11, 0x5

    .line 20
    const/4 v12, 0x3

    .line 21
    const/16 v13, 0x8

    .line 22
    .line 23
    const/4 v14, 0x4

    .line 24
    const/4 v15, 0x2

    .line 25
    const/4 v3, 0x1

    .line 26
    if-eq v2, v3, :cond_1

    .line 27
    .line 28
    if-eq v2, v15, :cond_0

    .line 29
    .line 30
    sparse-switch v2, :sswitch_data_0

    .line 31
    .line 32
    .line 33
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    const-string v1, "Unknown barcode format: "

    .line 36
    .line 37
    invoke-static {v2, v1}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :sswitch_0
    const/16 v2, 0xe

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :sswitch_1
    const/16 v2, 0xd

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :sswitch_2
    const/16 v2, 0xc

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :sswitch_3
    const/16 v2, 0xb

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :sswitch_4
    move v2, v7

    .line 58
    goto :goto_0

    .line 59
    :sswitch_5
    move v2, v8

    .line 60
    goto :goto_0

    .line 61
    :sswitch_6
    move v2, v13

    .line 62
    goto :goto_0

    .line 63
    :sswitch_7
    move v2, v9

    .line 64
    goto :goto_0

    .line 65
    :sswitch_8
    move v2, v10

    .line 66
    goto :goto_0

    .line 67
    :sswitch_9
    move v2, v11

    .line 68
    goto :goto_0

    .line 69
    :sswitch_a
    move v2, v14

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    move v2, v12

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move v2, v15

    .line 74
    :goto_0
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 75
    .line 76
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_2

    .line 81
    .line 82
    invoke-virtual {v1}, Lmns;->o()V

    .line 83
    .line 84
    .line 85
    :cond_2
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 86
    .line 87
    check-cast v4, Lmlu;

    .line 88
    .line 89
    add-int/lit8 v2, v2, -0x1

    .line 90
    .line 91
    iput v2, v4, Lmlu;->c:I

    .line 92
    .line 93
    iget v2, v4, Lmlu;->b:I

    .line 94
    .line 95
    or-int/2addr v2, v3

    .line 96
    iput v2, v4, Lmlu;->b:I

    .line 97
    .line 98
    iget-object v2, v0, Lcom/google/android/libraries/barhopper/Barcode;->rawValue:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-static {v2}, Lmmy;->q([B)Lmmy;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 109
    .line 110
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-nez v4, :cond_3

    .line 115
    .line 116
    invoke-virtual {v1}, Lmns;->o()V

    .line 117
    .line 118
    .line 119
    :cond_3
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 120
    .line 121
    move-object v5, v4

    .line 122
    check-cast v5, Lmlu;

    .line 123
    .line 124
    iget v6, v5, Lmlu;->b:I

    .line 125
    .line 126
    or-int/2addr v6, v15

    .line 127
    iput v6, v5, Lmlu;->b:I

    .line 128
    .line 129
    iput-object v2, v5, Lmlu;->d:Lmmy;

    .line 130
    .line 131
    iget-object v2, v0, Lcom/google/android/libraries/barhopper/Barcode;->displayValue:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-nez v4, :cond_4

    .line 138
    .line 139
    invoke-virtual {v1}, Lmns;->o()V

    .line 140
    .line 141
    .line 142
    :cond_4
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 143
    .line 144
    move-object v5, v4

    .line 145
    check-cast v5, Lmlu;

    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    iget v6, v5, Lmlu;->b:I

    .line 151
    .line 152
    or-int/2addr v6, v14

    .line 153
    iput v6, v5, Lmlu;->b:I

    .line 154
    .line 155
    iput-object v2, v5, Lmlu;->e:Ljava/lang/String;

    .line 156
    .line 157
    iget v2, v0, Lcom/google/android/libraries/barhopper/Barcode;->valueFormat:I

    .line 158
    .line 159
    packed-switch v2, :pswitch_data_0

    .line 160
    .line 161
    .line 162
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 163
    .line 164
    const-string v1, "Unknown value format: "

    .line 165
    .line 166
    invoke-static {v2, v1}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw v0

    .line 174
    :pswitch_0
    const/16 v7, 0xe

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :pswitch_1
    const/16 v7, 0xd

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :pswitch_2
    const/16 v7, 0xc

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :pswitch_3
    const/16 v7, 0xb

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :pswitch_4
    move v7, v8

    .line 187
    goto :goto_1

    .line 188
    :pswitch_5
    move v7, v13

    .line 189
    goto :goto_1

    .line 190
    :pswitch_6
    move v7, v9

    .line 191
    goto :goto_1

    .line 192
    :pswitch_7
    move v7, v10

    .line 193
    goto :goto_1

    .line 194
    :pswitch_8
    move v7, v11

    .line 195
    goto :goto_1

    .line 196
    :pswitch_9
    move v7, v14

    .line 197
    goto :goto_1

    .line 198
    :pswitch_a
    move v7, v12

    .line 199
    goto :goto_1

    .line 200
    :pswitch_b
    move v7, v15

    .line 201
    :goto_1
    :pswitch_c
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-nez v2, :cond_5

    .line 206
    .line 207
    invoke-virtual {v1}, Lmns;->o()V

    .line 208
    .line 209
    .line 210
    :cond_5
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 211
    .line 212
    check-cast v2, Lmlu;

    .line 213
    .line 214
    add-int/lit8 v7, v7, -0x1

    .line 215
    .line 216
    iput v7, v2, Lmlu;->f:I

    .line 217
    .line 218
    iget v4, v2, Lmlu;->b:I

    .line 219
    .line 220
    or-int/lit8 v4, v4, 0x10

    .line 221
    .line 222
    iput v4, v2, Lmlu;->b:I

    .line 223
    .line 224
    iget-object v2, v0, Lcom/google/android/libraries/barhopper/Barcode;->cornerPoints:[Landroid/graphics/Point;

    .line 225
    .line 226
    array-length v4, v2

    .line 227
    const/4 v5, 0x0

    .line 228
    move v6, v5

    .line 229
    :goto_2
    if-ge v6, v4, :cond_a

    .line 230
    .line 231
    aget-object v7, v2, v6

    .line 232
    .line 233
    sget-object v8, Lmlz;->a:Lmlz;

    .line 234
    .line 235
    invoke-virtual {v8}, Lmnz;->createBuilder()Lmns;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    iget v9, v7, Landroid/graphics/Point;->x:I

    .line 240
    .line 241
    iget-object v10, v8, Lmns;->b:Lmnz;

    .line 242
    .line 243
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    .line 244
    .line 245
    .line 246
    move-result v10

    .line 247
    if-nez v10, :cond_6

    .line 248
    .line 249
    invoke-virtual {v8}, Lmns;->o()V

    .line 250
    .line 251
    .line 252
    :cond_6
    iget-object v10, v8, Lmns;->b:Lmnz;

    .line 253
    .line 254
    check-cast v10, Lmlz;

    .line 255
    .line 256
    iget v11, v10, Lmlz;->b:I

    .line 257
    .line 258
    or-int/2addr v11, v3

    .line 259
    iput v11, v10, Lmlz;->b:I

    .line 260
    .line 261
    iput v9, v10, Lmlz;->c:I

    .line 262
    .line 263
    iget v7, v7, Landroid/graphics/Point;->y:I

    .line 264
    .line 265
    iget-object v9, v8, Lmns;->b:Lmnz;

    .line 266
    .line 267
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 268
    .line 269
    .line 270
    move-result v9

    .line 271
    if-nez v9, :cond_7

    .line 272
    .line 273
    invoke-virtual {v8}, Lmns;->o()V

    .line 274
    .line 275
    .line 276
    :cond_7
    iget-object v9, v8, Lmns;->b:Lmnz;

    .line 277
    .line 278
    check-cast v9, Lmlz;

    .line 279
    .line 280
    iget v10, v9, Lmlz;->b:I

    .line 281
    .line 282
    or-int/2addr v10, v15

    .line 283
    iput v10, v9, Lmlz;->b:I

    .line 284
    .line 285
    iput v7, v9, Lmlz;->d:I

    .line 286
    .line 287
    invoke-virtual {v8}, Lmns;->j()Lmnz;

    .line 288
    .line 289
    .line 290
    move-result-object v7

    .line 291
    check-cast v7, Lmlz;

    .line 292
    .line 293
    iget-object v8, v1, Lmns;->b:Lmnz;

    .line 294
    .line 295
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 296
    .line 297
    .line 298
    move-result v8

    .line 299
    if-nez v8, :cond_8

    .line 300
    .line 301
    invoke-virtual {v1}, Lmns;->o()V

    .line 302
    .line 303
    .line 304
    :cond_8
    iget-object v8, v1, Lmns;->b:Lmnz;

    .line 305
    .line 306
    check-cast v8, Lmlu;

    .line 307
    .line 308
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    iget-object v9, v8, Lmlu;->h:Lmoo;

    .line 312
    .line 313
    invoke-interface {v9}, Lmoo;->c()Z

    .line 314
    .line 315
    .line 316
    move-result v10

    .line 317
    if-nez v10, :cond_9

    .line 318
    .line 319
    invoke-static {v9}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 320
    .line 321
    .line 322
    move-result-object v9

    .line 323
    iput-object v9, v8, Lmlu;->h:Lmoo;

    .line 324
    .line 325
    :cond_9
    iget-object v8, v8, Lmlu;->h:Lmoo;

    .line 326
    .line 327
    invoke-interface {v8, v7}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    add-int/lit8 v6, v6, 0x1

    .line 331
    .line 332
    goto :goto_2

    .line 333
    :cond_a
    iget-object v0, v0, Lcom/google/android/libraries/barhopper/Barcode;->boardingPass:Lcom/google/android/libraries/barhopper/Barcode$BoardingPass;

    .line 334
    .line 335
    if-eqz v0, :cond_19

    .line 336
    .line 337
    sget-object v2, Lmlw;->a:Lmlw;

    .line 338
    .line 339
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    iget-object v4, v0, Lcom/google/android/libraries/barhopper/Barcode$BoardingPass;->passengerName:Ljava/lang/String;

    .line 344
    .line 345
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 346
    .line 347
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 348
    .line 349
    .line 350
    move-result v6

    .line 351
    if-nez v6, :cond_b

    .line 352
    .line 353
    invoke-virtual {v2}, Lmns;->o()V

    .line 354
    .line 355
    .line 356
    :cond_b
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 357
    .line 358
    check-cast v6, Lmlw;

    .line 359
    .line 360
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 361
    .line 362
    .line 363
    iget v7, v6, Lmlw;->b:I

    .line 364
    .line 365
    or-int/2addr v7, v3

    .line 366
    iput v7, v6, Lmlw;->b:I

    .line 367
    .line 368
    iput-object v4, v6, Lmlw;->c:Ljava/lang/String;

    .line 369
    .line 370
    iget-object v0, v0, Lcom/google/android/libraries/barhopper/Barcode$BoardingPass;->flightSegment:[Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;

    .line 371
    .line 372
    array-length v4, v0

    .line 373
    :goto_3
    if-ge v5, v4, :cond_17

    .line 374
    .line 375
    aget-object v6, v0, v5

    .line 376
    .line 377
    sget-object v7, Lmlx;->a:Lmlx;

    .line 378
    .line 379
    invoke-virtual {v7}, Lmnz;->createBuilder()Lmns;

    .line 380
    .line 381
    .line 382
    move-result-object v7

    .line 383
    iget-object v8, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->pnrCode:Ljava/lang/String;

    .line 384
    .line 385
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 386
    .line 387
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 388
    .line 389
    .line 390
    move-result v9

    .line 391
    if-nez v9, :cond_c

    .line 392
    .line 393
    invoke-virtual {v7}, Lmns;->o()V

    .line 394
    .line 395
    .line 396
    :cond_c
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 397
    .line 398
    move-object v10, v9

    .line 399
    check-cast v10, Lmlx;

    .line 400
    .line 401
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 402
    .line 403
    .line 404
    iget v11, v10, Lmlx;->b:I

    .line 405
    .line 406
    or-int/2addr v11, v3

    .line 407
    iput v11, v10, Lmlx;->b:I

    .line 408
    .line 409
    iput-object v8, v10, Lmlx;->c:Ljava/lang/String;

    .line 410
    .line 411
    iget-object v8, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->origin:Ljava/lang/String;

    .line 412
    .line 413
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 414
    .line 415
    .line 416
    move-result v9

    .line 417
    if-nez v9, :cond_d

    .line 418
    .line 419
    invoke-virtual {v7}, Lmns;->o()V

    .line 420
    .line 421
    .line 422
    :cond_d
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 423
    .line 424
    move-object v10, v9

    .line 425
    check-cast v10, Lmlx;

    .line 426
    .line 427
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 428
    .line 429
    .line 430
    iget v11, v10, Lmlx;->b:I

    .line 431
    .line 432
    or-int/2addr v11, v15

    .line 433
    iput v11, v10, Lmlx;->b:I

    .line 434
    .line 435
    iput-object v8, v10, Lmlx;->d:Ljava/lang/String;

    .line 436
    .line 437
    iget-object v8, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->destination:Ljava/lang/String;

    .line 438
    .line 439
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 440
    .line 441
    .line 442
    move-result v9

    .line 443
    if-nez v9, :cond_e

    .line 444
    .line 445
    invoke-virtual {v7}, Lmns;->o()V

    .line 446
    .line 447
    .line 448
    :cond_e
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 449
    .line 450
    move-object v10, v9

    .line 451
    check-cast v10, Lmlx;

    .line 452
    .line 453
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 454
    .line 455
    .line 456
    iget v11, v10, Lmlx;->b:I

    .line 457
    .line 458
    or-int/2addr v11, v14

    .line 459
    iput v11, v10, Lmlx;->b:I

    .line 460
    .line 461
    iput-object v8, v10, Lmlx;->e:Ljava/lang/String;

    .line 462
    .line 463
    iget-object v8, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->carrier:Ljava/lang/String;

    .line 464
    .line 465
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 466
    .line 467
    .line 468
    move-result v9

    .line 469
    if-nez v9, :cond_f

    .line 470
    .line 471
    invoke-virtual {v7}, Lmns;->o()V

    .line 472
    .line 473
    .line 474
    :cond_f
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 475
    .line 476
    move-object v10, v9

    .line 477
    check-cast v10, Lmlx;

    .line 478
    .line 479
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 480
    .line 481
    .line 482
    iget v11, v10, Lmlx;->b:I

    .line 483
    .line 484
    or-int/2addr v11, v13

    .line 485
    iput v11, v10, Lmlx;->b:I

    .line 486
    .line 487
    iput-object v8, v10, Lmlx;->f:Ljava/lang/String;

    .line 488
    .line 489
    iget-object v8, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->flightNumber:Ljava/lang/String;

    .line 490
    .line 491
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 492
    .line 493
    .line 494
    move-result v9

    .line 495
    if-nez v9, :cond_10

    .line 496
    .line 497
    invoke-virtual {v7}, Lmns;->o()V

    .line 498
    .line 499
    .line 500
    :cond_10
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 501
    .line 502
    move-object v10, v9

    .line 503
    check-cast v10, Lmlx;

    .line 504
    .line 505
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 506
    .line 507
    .line 508
    iget v11, v10, Lmlx;->b:I

    .line 509
    .line 510
    or-int/lit8 v11, v11, 0x10

    .line 511
    .line 512
    iput v11, v10, Lmlx;->b:I

    .line 513
    .line 514
    iput-object v8, v10, Lmlx;->g:Ljava/lang/String;

    .line 515
    .line 516
    iget-object v8, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->dateOfFlightJulian:Ljava/lang/String;

    .line 517
    .line 518
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 519
    .line 520
    .line 521
    move-result v9

    .line 522
    if-nez v9, :cond_11

    .line 523
    .line 524
    invoke-virtual {v7}, Lmns;->o()V

    .line 525
    .line 526
    .line 527
    :cond_11
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 528
    .line 529
    move-object v10, v9

    .line 530
    check-cast v10, Lmlx;

    .line 531
    .line 532
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 533
    .line 534
    .line 535
    iget v11, v10, Lmlx;->b:I

    .line 536
    .line 537
    or-int/lit8 v11, v11, 0x20

    .line 538
    .line 539
    iput v11, v10, Lmlx;->b:I

    .line 540
    .line 541
    iput-object v8, v10, Lmlx;->h:Ljava/lang/String;

    .line 542
    .line 543
    iget-object v8, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->compartmentCode:Ljava/lang/String;

    .line 544
    .line 545
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 546
    .line 547
    .line 548
    move-result v9

    .line 549
    if-nez v9, :cond_12

    .line 550
    .line 551
    invoke-virtual {v7}, Lmns;->o()V

    .line 552
    .line 553
    .line 554
    :cond_12
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 555
    .line 556
    move-object v10, v9

    .line 557
    check-cast v10, Lmlx;

    .line 558
    .line 559
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 560
    .line 561
    .line 562
    iget v11, v10, Lmlx;->b:I

    .line 563
    .line 564
    or-int/lit8 v11, v11, 0x40

    .line 565
    .line 566
    iput v11, v10, Lmlx;->b:I

    .line 567
    .line 568
    iput-object v8, v10, Lmlx;->i:Ljava/lang/String;

    .line 569
    .line 570
    iget-object v8, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->seatNumber:Ljava/lang/String;

    .line 571
    .line 572
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 573
    .line 574
    .line 575
    move-result v9

    .line 576
    if-nez v9, :cond_13

    .line 577
    .line 578
    invoke-virtual {v7}, Lmns;->o()V

    .line 579
    .line 580
    .line 581
    :cond_13
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 582
    .line 583
    move-object v10, v9

    .line 584
    check-cast v10, Lmlx;

    .line 585
    .line 586
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 587
    .line 588
    .line 589
    iget v11, v10, Lmlx;->b:I

    .line 590
    .line 591
    or-int/lit16 v11, v11, 0x80

    .line 592
    .line 593
    iput v11, v10, Lmlx;->b:I

    .line 594
    .line 595
    iput-object v8, v10, Lmlx;->j:Ljava/lang/String;

    .line 596
    .line 597
    iget-object v6, v6, Lcom/google/android/libraries/barhopper/Barcode$FlightSegment;->selecteeIndicator:Ljava/lang/String;

    .line 598
    .line 599
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 600
    .line 601
    .line 602
    move-result v8

    .line 603
    if-nez v8, :cond_14

    .line 604
    .line 605
    invoke-virtual {v7}, Lmns;->o()V

    .line 606
    .line 607
    .line 608
    :cond_14
    iget-object v8, v7, Lmns;->b:Lmnz;

    .line 609
    .line 610
    check-cast v8, Lmlx;

    .line 611
    .line 612
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 613
    .line 614
    .line 615
    iget v9, v8, Lmlx;->b:I

    .line 616
    .line 617
    or-int/lit16 v9, v9, 0x100

    .line 618
    .line 619
    iput v9, v8, Lmlx;->b:I

    .line 620
    .line 621
    iput-object v6, v8, Lmlx;->k:Ljava/lang/String;

    .line 622
    .line 623
    invoke-virtual {v7}, Lmns;->j()Lmnz;

    .line 624
    .line 625
    .line 626
    move-result-object v6

    .line 627
    check-cast v6, Lmlx;

    .line 628
    .line 629
    iget-object v7, v2, Lmns;->b:Lmnz;

    .line 630
    .line 631
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 632
    .line 633
    .line 634
    move-result v7

    .line 635
    if-nez v7, :cond_15

    .line 636
    .line 637
    invoke-virtual {v2}, Lmns;->o()V

    .line 638
    .line 639
    .line 640
    :cond_15
    iget-object v7, v2, Lmns;->b:Lmnz;

    .line 641
    .line 642
    check-cast v7, Lmlw;

    .line 643
    .line 644
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 645
    .line 646
    .line 647
    iget-object v8, v7, Lmlw;->d:Lmoo;

    .line 648
    .line 649
    invoke-interface {v8}, Lmoo;->c()Z

    .line 650
    .line 651
    .line 652
    move-result v9

    .line 653
    if-nez v9, :cond_16

    .line 654
    .line 655
    invoke-static {v8}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 656
    .line 657
    .line 658
    move-result-object v8

    .line 659
    iput-object v8, v7, Lmlw;->d:Lmoo;

    .line 660
    .line 661
    :cond_16
    iget-object v7, v7, Lmlw;->d:Lmoo;

    .line 662
    .line 663
    invoke-interface {v7, v6}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 664
    .line 665
    .line 666
    add-int/lit8 v5, v5, 0x1

    .line 667
    .line 668
    goto/16 :goto_3

    .line 669
    .line 670
    :cond_17
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    check-cast v0, Lmlw;

    .line 675
    .line 676
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 677
    .line 678
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 679
    .line 680
    .line 681
    move-result v2

    .line 682
    if-nez v2, :cond_18

    .line 683
    .line 684
    invoke-virtual {v1}, Lmns;->o()V

    .line 685
    .line 686
    .line 687
    :cond_18
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 688
    .line 689
    check-cast v2, Lmlu;

    .line 690
    .line 691
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 692
    .line 693
    .line 694
    iput-object v0, v2, Lmlu;->g:Lmlw;

    .line 695
    .line 696
    iget v0, v2, Lmlu;->b:I

    .line 697
    .line 698
    or-int/lit16 v0, v0, 0x4000

    .line 699
    .line 700
    iput v0, v2, Lmlu;->b:I

    .line 701
    .line 702
    :cond_19
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 703
    .line 704
    .line 705
    move-result-object v0

    .line 706
    check-cast v0, Lmlu;

    .line 707
    .line 708
    return-object v0

    .line 709
    :sswitch_data_0
    .sparse-switch
        0x4 -> :sswitch_a
        0x8 -> :sswitch_9
        0x10 -> :sswitch_8
        0x20 -> :sswitch_7
        0x40 -> :sswitch_6
        0x80 -> :sswitch_5
        0x100 -> :sswitch_4
        0x200 -> :sswitch_3
        0x400 -> :sswitch_2
        0x800 -> :sswitch_1
        0x1000 -> :sswitch_0
    .end sparse-switch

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
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_c
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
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

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
