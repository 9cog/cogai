.class public final synthetic Lhyh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Lhym;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(Lhym;Ljava/util/List;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhyh;->a:Lhym;

    .line 5
    .line 6
    iput-object p2, p0, Lhyh;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lhyh;->c:Ljava/util/Set;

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


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Lhyh;->b:Ljava/util/List;

    .line 2
    .line 3
    check-cast p1, Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :cond_0
    iget-object v0, p0, Lhyh;->c:Ljava/util/Set;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_12

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lhvj;

    .line 25
    .line 26
    iget-object v2, v1, Lhvj;->o:Lmoo;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    iget-object v3, p0, Lhyh;->a:Lhym;

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Lhvh;

    .line 45
    .line 46
    iget v5, v1, Lhvj;->j:I

    .line 47
    .line 48
    invoke-static {v5}, La;->C(I)I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    const/4 v6, 0x1

    .line 53
    if-nez v5, :cond_1

    .line 54
    .line 55
    move v5, v6

    .line 56
    :cond_1
    iget-object v3, v3, Lhym;->a:Landroid/content/Context;

    .line 57
    .line 58
    sget-object v7, Lhvw;->a:Lhvw;

    .line 59
    .line 60
    invoke-virtual {v7}, Lmnz;->createBuilder()Lmns;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    invoke-static {v4}, Lhjl;->l(Lhvh;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-static {v3}, Lhgz;->g(Landroid/content/Context;)Lian;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v3}, Lian;->ordinal()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    const/4 v9, 0x2

    .line 77
    if-eqz v3, :cond_c

    .line 78
    .line 79
    if-eq v3, v6, :cond_5

    .line 80
    .line 81
    if-eq v3, v9, :cond_2

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_2
    add-int/lit8 v5, v5, -0x1

    .line 86
    .line 87
    iget-object v3, v7, Lmns;->b:Lmnz;

    .line 88
    .line 89
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-nez v3, :cond_3

    .line 94
    .line 95
    invoke-virtual {v7}, Lmns;->o()V

    .line 96
    .line 97
    .line 98
    :cond_3
    iget-object v3, v7, Lmns;->b:Lmnz;

    .line 99
    .line 100
    move-object v4, v3

    .line 101
    check-cast v4, Lhvw;

    .line 102
    .line 103
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    iget v6, v4, Lhvw;->b:I

    .line 107
    .line 108
    or-int/lit8 v6, v6, 0x4

    .line 109
    .line 110
    iput v6, v4, Lhvw;->b:I

    .line 111
    .line 112
    iput-object v8, v4, Lhvw;->e:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-nez v3, :cond_4

    .line 119
    .line 120
    invoke-virtual {v7}, Lmns;->o()V

    .line 121
    .line 122
    .line 123
    :cond_4
    iget-object v3, v7, Lmns;->b:Lmnz;

    .line 124
    .line 125
    check-cast v3, Lhvw;

    .line 126
    .line 127
    iput v5, v3, Lhvw;->f:I

    .line 128
    .line 129
    iget v4, v3, Lhvw;->b:I

    .line 130
    .line 131
    or-int/lit8 v4, v4, 0x8

    .line 132
    .line 133
    iput v4, v3, Lhvw;->b:I

    .line 134
    .line 135
    goto/16 :goto_1

    .line 136
    .line 137
    :cond_5
    add-int/lit8 v5, v5, -0x1

    .line 138
    .line 139
    iget-object v3, v4, Lhvh;->d:Ljava/lang/String;

    .line 140
    .line 141
    iget-object v10, v7, Lmns;->b:Lmnz;

    .line 142
    .line 143
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    if-nez v10, :cond_6

    .line 148
    .line 149
    invoke-virtual {v7}, Lmns;->o()V

    .line 150
    .line 151
    .line 152
    :cond_6
    iget-object v10, v7, Lmns;->b:Lmnz;

    .line 153
    .line 154
    move-object v11, v10

    .line 155
    check-cast v11, Lhvw;

    .line 156
    .line 157
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    iget v12, v11, Lhvw;->b:I

    .line 161
    .line 162
    or-int/2addr v6, v12

    .line 163
    iput v6, v11, Lhvw;->b:I

    .line 164
    .line 165
    iput-object v3, v11, Lhvw;->c:Ljava/lang/String;

    .line 166
    .line 167
    iget-wide v11, v4, Lhvh;->e:J

    .line 168
    .line 169
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-nez v3, :cond_7

    .line 174
    .line 175
    invoke-virtual {v7}, Lmns;->o()V

    .line 176
    .line 177
    .line 178
    :cond_7
    iget-object v3, v7, Lmns;->b:Lmnz;

    .line 179
    .line 180
    move-object v6, v3

    .line 181
    check-cast v6, Lhvw;

    .line 182
    .line 183
    iget v10, v6, Lhvw;->b:I

    .line 184
    .line 185
    or-int/2addr v9, v10

    .line 186
    iput v9, v6, Lhvw;->b:I

    .line 187
    .line 188
    iput-wide v11, v6, Lhvw;->d:J

    .line 189
    .line 190
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-nez v3, :cond_8

    .line 195
    .line 196
    invoke-virtual {v7}, Lmns;->o()V

    .line 197
    .line 198
    .line 199
    :cond_8
    iget-object v3, v7, Lmns;->b:Lmnz;

    .line 200
    .line 201
    move-object v6, v3

    .line 202
    check-cast v6, Lhvw;

    .line 203
    .line 204
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    iget v9, v6, Lhvw;->b:I

    .line 208
    .line 209
    or-int/lit8 v9, v9, 0x4

    .line 210
    .line 211
    iput v9, v6, Lhvw;->b:I

    .line 212
    .line 213
    iput-object v8, v6, Lhvw;->e:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    if-nez v3, :cond_9

    .line 220
    .line 221
    invoke-virtual {v7}, Lmns;->o()V

    .line 222
    .line 223
    .line 224
    :cond_9
    iget-object v3, v7, Lmns;->b:Lmnz;

    .line 225
    .line 226
    check-cast v3, Lhvw;

    .line 227
    .line 228
    iput v5, v3, Lhvw;->f:I

    .line 229
    .line 230
    iget v5, v3, Lhvw;->b:I

    .line 231
    .line 232
    or-int/lit8 v5, v5, 0x8

    .line 233
    .line 234
    iput v5, v3, Lhvw;->b:I

    .line 235
    .line 236
    iget v3, v4, Lhvh;->b:I

    .line 237
    .line 238
    and-int/lit8 v3, v3, 0x20

    .line 239
    .line 240
    if-eqz v3, :cond_11

    .line 241
    .line 242
    iget-object v3, v4, Lhvh;->h:Lncm;

    .line 243
    .line 244
    if-nez v3, :cond_a

    .line 245
    .line 246
    sget-object v3, Lncm;->a:Lncm;

    .line 247
    .line 248
    :cond_a
    iget-object v4, v7, Lmns;->b:Lmnz;

    .line 249
    .line 250
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    if-nez v4, :cond_b

    .line 255
    .line 256
    invoke-virtual {v7}, Lmns;->o()V

    .line 257
    .line 258
    .line 259
    :cond_b
    iget-object v4, v7, Lmns;->b:Lmnz;

    .line 260
    .line 261
    check-cast v4, Lhvw;

    .line 262
    .line 263
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 264
    .line 265
    .line 266
    iput-object v3, v4, Lhvw;->g:Lncm;

    .line 267
    .line 268
    iget v3, v4, Lhvw;->b:I

    .line 269
    .line 270
    or-int/lit8 v3, v3, 0x10

    .line 271
    .line 272
    iput v3, v4, Lhvw;->b:I

    .line 273
    .line 274
    goto :goto_1

    .line 275
    :cond_c
    add-int/lit8 v5, v5, -0x1

    .line 276
    .line 277
    iget-object v3, v4, Lhvh;->d:Ljava/lang/String;

    .line 278
    .line 279
    iget-object v10, v7, Lmns;->b:Lmnz;

    .line 280
    .line 281
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    .line 282
    .line 283
    .line 284
    move-result v10

    .line 285
    if-nez v10, :cond_d

    .line 286
    .line 287
    invoke-virtual {v7}, Lmns;->o()V

    .line 288
    .line 289
    .line 290
    :cond_d
    iget-object v10, v7, Lmns;->b:Lmnz;

    .line 291
    .line 292
    move-object v11, v10

    .line 293
    check-cast v11, Lhvw;

    .line 294
    .line 295
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    iget v12, v11, Lhvw;->b:I

    .line 299
    .line 300
    or-int/2addr v6, v12

    .line 301
    iput v6, v11, Lhvw;->b:I

    .line 302
    .line 303
    iput-object v3, v11, Lhvw;->c:Ljava/lang/String;

    .line 304
    .line 305
    iget-wide v3, v4, Lhvh;->e:J

    .line 306
    .line 307
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    .line 308
    .line 309
    .line 310
    move-result v6

    .line 311
    if-nez v6, :cond_e

    .line 312
    .line 313
    invoke-virtual {v7}, Lmns;->o()V

    .line 314
    .line 315
    .line 316
    :cond_e
    iget-object v6, v7, Lmns;->b:Lmnz;

    .line 317
    .line 318
    move-object v10, v6

    .line 319
    check-cast v10, Lhvw;

    .line 320
    .line 321
    iget v11, v10, Lhvw;->b:I

    .line 322
    .line 323
    or-int/2addr v9, v11

    .line 324
    iput v9, v10, Lhvw;->b:I

    .line 325
    .line 326
    iput-wide v3, v10, Lhvw;->d:J

    .line 327
    .line 328
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 329
    .line 330
    .line 331
    move-result v3

    .line 332
    if-nez v3, :cond_f

    .line 333
    .line 334
    invoke-virtual {v7}, Lmns;->o()V

    .line 335
    .line 336
    .line 337
    :cond_f
    iget-object v3, v7, Lmns;->b:Lmnz;

    .line 338
    .line 339
    move-object v4, v3

    .line 340
    check-cast v4, Lhvw;

    .line 341
    .line 342
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    iget v6, v4, Lhvw;->b:I

    .line 346
    .line 347
    or-int/lit8 v6, v6, 0x4

    .line 348
    .line 349
    iput v6, v4, Lhvw;->b:I

    .line 350
    .line 351
    iput-object v8, v4, Lhvw;->e:Ljava/lang/String;

    .line 352
    .line 353
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 354
    .line 355
    .line 356
    move-result v3

    .line 357
    if-nez v3, :cond_10

    .line 358
    .line 359
    invoke-virtual {v7}, Lmns;->o()V

    .line 360
    .line 361
    .line 362
    :cond_10
    iget-object v3, v7, Lmns;->b:Lmnz;

    .line 363
    .line 364
    check-cast v3, Lhvw;

    .line 365
    .line 366
    iput v5, v3, Lhvw;->f:I

    .line 367
    .line 368
    iget v4, v3, Lhvw;->b:I

    .line 369
    .line 370
    or-int/lit8 v4, v4, 0x8

    .line 371
    .line 372
    iput v4, v3, Lhvw;->b:I

    .line 373
    .line 374
    :cond_11
    :goto_1
    invoke-virtual {v7}, Lmns;->j()Lmnz;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    check-cast v3, Lhvw;

    .line 379
    .line 380
    invoke-interface {v0, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    goto/16 :goto_0

    .line 384
    .line 385
    :cond_12
    return-object v0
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
.end method
