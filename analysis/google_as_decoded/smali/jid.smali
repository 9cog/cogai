.class public final synthetic Ljid;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, Ljhe;

    .line 2
    .line 3
    sget-object p0, Ljif;->a:Ljif;

    .line 4
    .line 5
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljif;

    .line 16
    .line 17
    goto/16 :goto_7

    .line 18
    .line 19
    :cond_0
    iget-object v0, p1, Ljhe;->f:Lmoo;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x1

    .line 30
    const/4 v3, 0x4

    .line 31
    const/4 v4, 0x2

    .line 32
    if-eqz v1, :cond_1a

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljhf;

    .line 39
    .line 40
    sget-object v5, Ljig;->a:Ljig;

    .line 41
    .line 42
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    iget-object v6, v1, Ljhf;->e:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 49
    .line 50
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-nez v7, :cond_1

    .line 55
    .line 56
    invoke-virtual {v5}, Lmns;->o()V

    .line 57
    .line 58
    .line 59
    :cond_1
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 60
    .line 61
    move-object v8, v7

    .line 62
    check-cast v8, Ljig;

    .line 63
    .line 64
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget v9, v8, Ljig;->b:I

    .line 68
    .line 69
    or-int/2addr v9, v2

    .line 70
    iput v9, v8, Ljig;->b:I

    .line 71
    .line 72
    iput-object v6, v8, Ljig;->e:Ljava/lang/String;

    .line 73
    .line 74
    iget v6, v1, Ljhf;->c:I

    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    const/4 v9, 0x6

    .line 78
    const/4 v10, 0x5

    .line 79
    const/4 v11, 0x3

    .line 80
    if-eqz v6, :cond_7

    .line 81
    .line 82
    if-eq v6, v2, :cond_6

    .line 83
    .line 84
    if-eq v6, v4, :cond_5

    .line 85
    .line 86
    if-eq v6, v11, :cond_4

    .line 87
    .line 88
    if-eq v6, v3, :cond_3

    .line 89
    .line 90
    if-eq v6, v10, :cond_2

    .line 91
    .line 92
    move v12, v8

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    move v12, v10

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    move v12, v3

    .line 97
    goto :goto_1

    .line 98
    :cond_4
    move v12, v11

    .line 99
    goto :goto_1

    .line 100
    :cond_5
    move v12, v4

    .line 101
    goto :goto_1

    .line 102
    :cond_6
    move v12, v2

    .line 103
    goto :goto_1

    .line 104
    :cond_7
    move v12, v9

    .line 105
    :goto_1
    if-eqz v12, :cond_19

    .line 106
    .line 107
    add-int/lit8 v12, v12, -0x1

    .line 108
    .line 109
    if-eqz v12, :cond_14

    .line 110
    .line 111
    if-eq v12, v2, :cond_11

    .line 112
    .line 113
    if-eq v12, v4, :cond_e

    .line 114
    .line 115
    if-eq v12, v11, :cond_b

    .line 116
    .line 117
    if-ne v12, v3, :cond_a

    .line 118
    .line 119
    if-ne v6, v10, :cond_8

    .line 120
    .line 121
    iget-object v1, v1, Ljhf;->d:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v1, Lmmy;

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_8
    sget-object v1, Lmmy;->b:Lmmy;

    .line 127
    .line 128
    :goto_2
    iget-object v2, v5, Lmns;->b:Lmnz;

    .line 129
    .line 130
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-nez v2, :cond_9

    .line 135
    .line 136
    invoke-virtual {v5}, Lmns;->o()V

    .line 137
    .line 138
    .line 139
    :cond_9
    iget-object v2, v5, Lmns;->b:Lmnz;

    .line 140
    .line 141
    check-cast v2, Ljig;

    .line 142
    .line 143
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    iput v9, v2, Ljig;->c:I

    .line 147
    .line 148
    iput-object v1, v2, Ljig;->d:Ljava/lang/Object;

    .line 149
    .line 150
    goto/16 :goto_6

    .line 151
    .line 152
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    const-string p1, "No known flag type"

    .line 155
    .line 156
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_b
    if-ne v6, v3, :cond_c

    .line 161
    .line 162
    iget-object v1, v1, Ljhf;->d:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v1, Ljava/lang/String;

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_c
    const-string v1, ""

    .line 168
    .line 169
    :goto_3
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-nez v2, :cond_d

    .line 174
    .line 175
    invoke-virtual {v5}, Lmns;->o()V

    .line 176
    .line 177
    .line 178
    :cond_d
    iget-object v2, v5, Lmns;->b:Lmnz;

    .line 179
    .line 180
    check-cast v2, Ljig;

    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    iput v10, v2, Ljig;->c:I

    .line 186
    .line 187
    iput-object v1, v2, Ljig;->d:Ljava/lang/Object;

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_e
    if-ne v6, v11, :cond_f

    .line 191
    .line 192
    iget-object v1, v1, Ljhf;->d:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v1, Ljava/lang/Double;

    .line 195
    .line 196
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 197
    .line 198
    .line 199
    move-result-wide v1

    .line 200
    goto :goto_4

    .line 201
    :cond_f
    const-wide/16 v1, 0x0

    .line 202
    .line 203
    :goto_4
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 204
    .line 205
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    if-nez v4, :cond_10

    .line 210
    .line 211
    invoke-virtual {v5}, Lmns;->o()V

    .line 212
    .line 213
    .line 214
    :cond_10
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 215
    .line 216
    check-cast v4, Ljig;

    .line 217
    .line 218
    iput v3, v4, Ljig;->c:I

    .line 219
    .line 220
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    iput-object v1, v4, Ljig;->d:Ljava/lang/Object;

    .line 225
    .line 226
    goto :goto_6

    .line 227
    :cond_11
    if-ne v6, v4, :cond_12

    .line 228
    .line 229
    iget-object v1, v1, Ljhf;->d:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast v1, Ljava/lang/Boolean;

    .line 232
    .line 233
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 234
    .line 235
    .line 236
    move-result v8

    .line 237
    :cond_12
    iget-object v1, v5, Lmns;->b:Lmnz;

    .line 238
    .line 239
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    if-nez v1, :cond_13

    .line 244
    .line 245
    invoke-virtual {v5}, Lmns;->o()V

    .line 246
    .line 247
    .line 248
    :cond_13
    iget-object v1, v5, Lmns;->b:Lmnz;

    .line 249
    .line 250
    check-cast v1, Ljig;

    .line 251
    .line 252
    iput v11, v1, Ljig;->c:I

    .line 253
    .line 254
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    iput-object v2, v1, Ljig;->d:Ljava/lang/Object;

    .line 259
    .line 260
    goto :goto_6

    .line 261
    :cond_14
    if-ne v6, v2, :cond_15

    .line 262
    .line 263
    iget-object v1, v1, Ljhf;->d:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v1, Ljava/lang/Long;

    .line 266
    .line 267
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 268
    .line 269
    .line 270
    move-result-wide v1

    .line 271
    goto :goto_5

    .line 272
    :cond_15
    const-wide/16 v1, 0x0

    .line 273
    .line 274
    :goto_5
    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 275
    .line 276
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    if-nez v3, :cond_16

    .line 281
    .line 282
    invoke-virtual {v5}, Lmns;->o()V

    .line 283
    .line 284
    .line 285
    :cond_16
    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 286
    .line 287
    check-cast v3, Ljig;

    .line 288
    .line 289
    iput v4, v3, Ljig;->c:I

    .line 290
    .line 291
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    iput-object v1, v3, Ljig;->d:Ljava/lang/Object;

    .line 296
    .line 297
    :goto_6
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    check-cast v1, Ljig;

    .line 302
    .line 303
    iget-object v2, p0, Lmns;->b:Lmnz;

    .line 304
    .line 305
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    if-nez v2, :cond_17

    .line 310
    .line 311
    invoke-virtual {p0}, Lmns;->o()V

    .line 312
    .line 313
    .line 314
    :cond_17
    iget-object v2, p0, Lmns;->b:Lmnz;

    .line 315
    .line 316
    check-cast v2, Ljif;

    .line 317
    .line 318
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    iget-object v3, v2, Ljif;->g:Lmoo;

    .line 322
    .line 323
    invoke-interface {v3}, Lmoo;->c()Z

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    if-nez v4, :cond_18

    .line 328
    .line 329
    invoke-static {v3}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    iput-object v3, v2, Ljif;->g:Lmoo;

    .line 334
    .line 335
    :cond_18
    iget-object v2, v2, Ljif;->g:Lmoo;

    .line 336
    .line 337
    invoke-interface {v2, v1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    goto/16 :goto_0

    .line 341
    .line 342
    :cond_19
    const/4 p0, 0x0

    .line 343
    throw p0

    .line 344
    :cond_1a
    iget-object v0, p1, Ljhe;->e:Ljava/lang/String;

    .line 345
    .line 346
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 347
    .line 348
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 349
    .line 350
    .line 351
    move-result v1

    .line 352
    if-nez v1, :cond_1b

    .line 353
    .line 354
    invoke-virtual {p0}, Lmns;->o()V

    .line 355
    .line 356
    .line 357
    :cond_1b
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 358
    .line 359
    move-object v5, v1

    .line 360
    check-cast v5, Ljif;

    .line 361
    .line 362
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 363
    .line 364
    .line 365
    iget v6, v5, Ljif;->b:I

    .line 366
    .line 367
    or-int/2addr v3, v6

    .line 368
    iput v3, v5, Ljif;->b:I

    .line 369
    .line 370
    iput-object v0, v5, Ljif;->e:Ljava/lang/String;

    .line 371
    .line 372
    iget-object v0, p1, Ljhe;->c:Ljava/lang/String;

    .line 373
    .line 374
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    if-nez v1, :cond_1c

    .line 379
    .line 380
    invoke-virtual {p0}, Lmns;->o()V

    .line 381
    .line 382
    .line 383
    :cond_1c
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 384
    .line 385
    move-object v3, v1

    .line 386
    check-cast v3, Ljif;

    .line 387
    .line 388
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 389
    .line 390
    .line 391
    iget v5, v3, Ljif;->b:I

    .line 392
    .line 393
    or-int/2addr v2, v5

    .line 394
    iput v2, v3, Ljif;->b:I

    .line 395
    .line 396
    iput-object v0, v3, Ljif;->c:Ljava/lang/String;

    .line 397
    .line 398
    iget-wide v2, p1, Ljhe;->i:J

    .line 399
    .line 400
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    if-nez v0, :cond_1d

    .line 405
    .line 406
    invoke-virtual {p0}, Lmns;->o()V

    .line 407
    .line 408
    .line 409
    :cond_1d
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 410
    .line 411
    move-object v1, v0

    .line 412
    check-cast v1, Ljif;

    .line 413
    .line 414
    iget v5, v1, Ljif;->b:I

    .line 415
    .line 416
    or-int/lit8 v5, v5, 0x8

    .line 417
    .line 418
    iput v5, v1, Ljif;->b:I

    .line 419
    .line 420
    iput-wide v2, v1, Ljif;->f:J

    .line 421
    .line 422
    iget v1, p1, Ljhe;->b:I

    .line 423
    .line 424
    and-int/2addr v1, v4

    .line 425
    if-eqz v1, :cond_1f

    .line 426
    .line 427
    iget-object p1, p1, Ljhe;->d:Lmmy;

    .line 428
    .line 429
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 430
    .line 431
    .line 432
    move-result v0

    .line 433
    if-nez v0, :cond_1e

    .line 434
    .line 435
    invoke-virtual {p0}, Lmns;->o()V

    .line 436
    .line 437
    .line 438
    :cond_1e
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 439
    .line 440
    check-cast v0, Ljif;

    .line 441
    .line 442
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 443
    .line 444
    .line 445
    iget v1, v0, Ljif;->b:I

    .line 446
    .line 447
    or-int/2addr v1, v4

    .line 448
    iput v1, v0, Ljif;->b:I

    .line 449
    .line 450
    iput-object p1, v0, Ljif;->d:Lmmy;

    .line 451
    .line 452
    :cond_1f
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 453
    .line 454
    .line 455
    move-result-object p0

    .line 456
    check-cast p0, Ljif;

    .line 457
    .line 458
    :goto_7
    return-object p0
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
.end method
