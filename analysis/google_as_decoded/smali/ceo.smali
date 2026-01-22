.class public final Lceo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcej;


# static fields
.field private static final b:Llph;


# instance fields
.field final a:Ljava/util/List;

.field private c:Z

.field private final d:Ljava/lang/Object;

.field private e:[[F

.field private f:Ljava/io/FileInputStream;

.field private g:Lpaq;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lceo;->b:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(F)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lceo;->c:Z

    .line 8
    .line 9
    new-instance v2, Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v2, v0, Lceo;->d:Ljava/lang/Object;

    .line 15
    .line 16
    sget-object v2, Lchz;->a:Lchz;

    .line 17
    .line 18
    new-instance v3, Lcei;

    .line 19
    .line 20
    move/from16 v4, p1

    .line 21
    .line 22
    invoke-direct {v3, v2, v1, v4}, Lcei;-><init>(Lchz;IF)V

    .line 23
    .line 24
    .line 25
    sget-object v2, Lchz;->b:Lchz;

    .line 26
    .line 27
    new-instance v4, Lcei;

    .line 28
    .line 29
    const/16 v5, 0x10

    .line 30
    .line 31
    const v6, 0x3e071a7c

    .line 32
    .line 33
    .line 34
    invoke-direct {v4, v2, v5, v6}, Lcei;-><init>(Lchz;IF)V

    .line 35
    .line 36
    .line 37
    sget-object v2, Lchz;->c:Lchz;

    .line 38
    .line 39
    new-instance v5, Lcei;

    .line 40
    .line 41
    const/16 v6, 0x3f

    .line 42
    .line 43
    const v7, 0x3ccd0100

    .line 44
    .line 45
    .line 46
    invoke-direct {v5, v2, v6, v7}, Lcei;-><init>(Lchz;IF)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lchz;->d:Lchz;

    .line 50
    .line 51
    new-instance v6, Lcei;

    .line 52
    .line 53
    const/16 v7, 0x42

    .line 54
    .line 55
    const v8, 0x3d841ca4

    .line 56
    .line 57
    .line 58
    invoke-direct {v6, v2, v7, v8}, Lcei;-><init>(Lchz;IF)V

    .line 59
    .line 60
    .line 61
    sget-object v2, Lchz;->e:Lchz;

    .line 62
    .line 63
    new-instance v7, Lcei;

    .line 64
    .line 65
    const/16 v8, 0x43

    .line 66
    .line 67
    const v9, 0x3c26e800

    .line 68
    .line 69
    .line 70
    invoke-direct {v7, v2, v8, v9}, Lcei;-><init>(Lchz;IF)V

    .line 71
    .line 72
    .line 73
    sget-object v2, Lchz;->f:Lchz;

    .line 74
    .line 75
    new-instance v8, Lcei;

    .line 76
    .line 77
    const/16 v9, 0x89

    .line 78
    .line 79
    const v10, 0x3f6d04ee

    .line 80
    .line 81
    .line 82
    invoke-direct {v8, v2, v9, v10}, Lcei;-><init>(Lchz;IF)V

    .line 83
    .line 84
    .line 85
    sget-object v2, Lchz;->g:Lchz;

    .line 86
    .line 87
    new-instance v9, Lcei;

    .line 88
    .line 89
    const/16 v10, 0x1f4

    .line 90
    .line 91
    const v11, 0x3f666666    # 0.9f

    .line 92
    .line 93
    .line 94
    invoke-direct {v9, v2, v10, v11}, Lcei;-><init>(Lchz;IF)V

    .line 95
    .line 96
    .line 97
    sget-object v2, Lchz;->i:Lchz;

    .line 98
    .line 99
    new-instance v10, Lcei;

    .line 100
    .line 101
    const/16 v11, 0x189

    .line 102
    .line 103
    const v12, 0x3e99999a    # 0.3f

    .line 104
    .line 105
    .line 106
    invoke-direct {v10, v2, v11, v12}, Lcei;-><init>(Lchz;IF)V

    .line 107
    .line 108
    .line 109
    sget-object v2, Lchz;->j:Lchz;

    .line 110
    .line 111
    new-instance v11, Lcei;

    .line 112
    .line 113
    const/16 v13, 0x18a

    .line 114
    .line 115
    invoke-direct {v11, v2, v13, v12}, Lcei;-><init>(Lchz;IF)V

    .line 116
    .line 117
    .line 118
    sget-object v2, Lchz;->k:Lchz;

    .line 119
    .line 120
    new-instance v13, Lcei;

    .line 121
    .line 122
    const/16 v14, 0x184

    .line 123
    .line 124
    invoke-direct {v13, v2, v14, v12}, Lcei;-><init>(Lchz;IF)V

    .line 125
    .line 126
    .line 127
    sget-object v2, Lchz;->h:Lchz;

    .line 128
    .line 129
    new-instance v14, Lcei;

    .line 130
    .line 131
    const/16 v15, 0x185

    .line 132
    .line 133
    invoke-direct {v14, v2, v15, v12}, Lcei;-><init>(Lchz;IF)V

    .line 134
    .line 135
    .line 136
    sget-object v2, Lchz;->l:Lchz;

    .line 137
    .line 138
    new-instance v15, Lcei;

    .line 139
    .line 140
    const/16 v1, 0x1f5

    .line 141
    .line 142
    invoke-direct {v15, v2, v1, v12}, Lcei;-><init>(Lchz;IF)V

    .line 143
    .line 144
    .line 145
    const/16 v1, 0xc

    .line 146
    .line 147
    new-array v1, v1, [Lcei;

    .line 148
    .line 149
    sget-object v2, Lchz;->n:Lchz;

    .line 150
    .line 151
    new-instance v0, Lcei;

    .line 152
    .line 153
    move-object/from16 p1, v15

    .line 154
    .line 155
    const/16 v15, 0x9e

    .line 156
    .line 157
    invoke-direct {v0, v2, v15, v12}, Lcei;-><init>(Lchz;IF)V

    .line 158
    .line 159
    .line 160
    const/4 v2, 0x0

    .line 161
    aput-object v0, v1, v2

    .line 162
    .line 163
    sget-object v0, Lchz;->o:Lchz;

    .line 164
    .line 165
    new-instance v2, Lcei;

    .line 166
    .line 167
    const/16 v15, 0xa1

    .line 168
    .line 169
    invoke-direct {v2, v0, v15, v12}, Lcei;-><init>(Lchz;IF)V

    .line 170
    .line 171
    .line 172
    const/4 v0, 0x1

    .line 173
    aput-object v2, v1, v0

    .line 174
    .line 175
    sget-object v0, Lchz;->p:Lchz;

    .line 176
    .line 177
    new-instance v2, Lcei;

    .line 178
    .line 179
    const/16 v15, 0xb3

    .line 180
    .line 181
    invoke-direct {v2, v0, v15, v12}, Lcei;-><init>(Lchz;IF)V

    .line 182
    .line 183
    .line 184
    const/4 v0, 0x2

    .line 185
    aput-object v2, v1, v0

    .line 186
    .line 187
    sget-object v0, Lchz;->q:Lchz;

    .line 188
    .line 189
    new-instance v2, Lcei;

    .line 190
    .line 191
    const/16 v15, 0x187

    .line 192
    .line 193
    invoke-direct {v2, v0, v15, v12}, Lcei;-><init>(Lchz;IF)V

    .line 194
    .line 195
    .line 196
    const/4 v0, 0x3

    .line 197
    aput-object v2, v1, v0

    .line 198
    .line 199
    sget-object v0, Lchz;->m:Lchz;

    .line 200
    .line 201
    new-instance v2, Lcei;

    .line 202
    .line 203
    const/16 v12, 0x98

    .line 204
    .line 205
    const v15, 0x3d4ccccd    # 0.05f

    .line 206
    .line 207
    .line 208
    invoke-direct {v2, v0, v12, v15}, Lcei;-><init>(Lchz;IF)V

    .line 209
    .line 210
    .line 211
    const/4 v0, 0x4

    .line 212
    aput-object v2, v1, v0

    .line 213
    .line 214
    sget-object v0, Lchz;->r:Lchz;

    .line 215
    .line 216
    new-instance v2, Lcei;

    .line 217
    .line 218
    const/16 v12, 0x202

    .line 219
    .line 220
    const v15, 0x3e428f5c    # 0.19f

    .line 221
    .line 222
    .line 223
    invoke-direct {v2, v0, v12, v15}, Lcei;-><init>(Lchz;IF)V

    .line 224
    .line 225
    .line 226
    const/4 v0, 0x5

    .line 227
    aput-object v2, v1, v0

    .line 228
    .line 229
    sget-object v0, Lchz;->s:Lchz;

    .line 230
    .line 231
    new-instance v2, Lcei;

    .line 232
    .line 233
    const/16 v12, 0x46

    .line 234
    .line 235
    const v15, 0x3c23d70a    # 0.01f

    .line 236
    .line 237
    .line 238
    invoke-direct {v2, v0, v12, v15}, Lcei;-><init>(Lchz;IF)V

    .line 239
    .line 240
    .line 241
    const/4 v0, 0x6

    .line 242
    aput-object v2, v1, v0

    .line 243
    .line 244
    sget-object v0, Lchz;->t:Lchz;

    .line 245
    .line 246
    new-instance v2, Lcei;

    .line 247
    .line 248
    const/16 v12, 0x11d

    .line 249
    .line 250
    const v15, 0x3d75c28f    # 0.06f

    .line 251
    .line 252
    .line 253
    invoke-direct {v2, v0, v12, v15}, Lcei;-><init>(Lchz;IF)V

    .line 254
    .line 255
    .line 256
    const/4 v0, 0x7

    .line 257
    aput-object v2, v1, v0

    .line 258
    .line 259
    sget-object v0, Lchz;->u:Lchz;

    .line 260
    .line 261
    new-instance v2, Lcei;

    .line 262
    .line 263
    const/16 v12, 0x182

    .line 264
    .line 265
    const v15, 0x3dcccccd    # 0.1f

    .line 266
    .line 267
    .line 268
    invoke-direct {v2, v0, v12, v15}, Lcei;-><init>(Lchz;IF)V

    .line 269
    .line 270
    .line 271
    const/16 v0, 0x8

    .line 272
    .line 273
    aput-object v2, v1, v0

    .line 274
    .line 275
    sget-object v0, Lchz;->v:Lchz;

    .line 276
    .line 277
    new-instance v2, Lcei;

    .line 278
    .line 279
    const/16 v12, 0x29

    .line 280
    .line 281
    const v15, 0x3c23d70a    # 0.01f

    .line 282
    .line 283
    .line 284
    invoke-direct {v2, v0, v12, v15}, Lcei;-><init>(Lchz;IF)V

    .line 285
    .line 286
    .line 287
    const/16 v0, 0x9

    .line 288
    .line 289
    aput-object v2, v1, v0

    .line 290
    .line 291
    sget-object v0, Lchz;->w:Lchz;

    .line 292
    .line 293
    new-instance v2, Lcei;

    .line 294
    .line 295
    const/16 v12, 0xf

    .line 296
    .line 297
    const v15, 0x3da3d70a    # 0.08f

    .line 298
    .line 299
    .line 300
    invoke-direct {v2, v0, v12, v15}, Lcei;-><init>(Lchz;IF)V

    .line 301
    .line 302
    .line 303
    const/16 v0, 0xa

    .line 304
    .line 305
    aput-object v2, v1, v0

    .line 306
    .line 307
    sget-object v0, Lchz;->x:Lchz;

    .line 308
    .line 309
    new-instance v2, Lcei;

    .line 310
    .line 311
    const/16 v12, 0x147

    .line 312
    .line 313
    const v15, 0x3d4ccccd    # 0.05f

    .line 314
    .line 315
    .line 316
    invoke-direct {v2, v0, v12, v15}, Lcei;-><init>(Lchz;IF)V

    .line 317
    .line 318
    .line 319
    const/16 v0, 0xb

    .line 320
    .line 321
    aput-object v2, v1, v0

    .line 322
    .line 323
    move-object v12, v13

    .line 324
    move-object v13, v14

    .line 325
    move-object/from16 v14, p1

    .line 326
    .line 327
    move-object v15, v1

    .line 328
    invoke-static/range {v3 .. v15}, Llgq;->v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Llgq;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    move-object/from16 v1, p0

    .line 333
    .line 334
    iput-object v0, v1, Lceo;->a:Ljava/util/List;

    .line 335
    .line 336
    return-void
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
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    const/16 p0, 0x29e0

    .line 2
    .line 3
    return p0
    .line 4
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

.method public final b([BLj$/time/Duration;Lj$/time/Duration;)Lcee;
    .locals 5

    .line 1
    iget-object v0, p0, Lceo;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {p1}, La;->q([B)[F

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v2, p0, Lceo;->g:Lpaq;

    .line 9
    .line 10
    iget-object v3, p0, Lceo;->e:[[F

    .line 11
    .line 12
    invoke-virtual {v2, v1, v3}, Lpaq;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object v0, p0, Lceo;->e:[[F

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aget-object v0, v0, v1

    .line 20
    .line 21
    iget-boolean v1, p0, Lceo;->c:Z

    .line 22
    .line 23
    invoke-static {p1, v1}, La;->p([BZ)Lj$/util/Optional;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v1, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lceo;->a:Ljava/util/List;

    .line 33
    .line 34
    check-cast p0, Llgq;

    .line 35
    .line 36
    invoke-virtual {p0}, Llgq;->D()Llnr;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Lcei;

    .line 51
    .line 52
    iget v3, v2, Lcei;->b:I

    .line 53
    .line 54
    aget v3, v0, v3

    .line 55
    .line 56
    iget v4, v2, Lcei;->c:F

    .line 57
    .line 58
    cmpl-float v3, v3, v4

    .line 59
    .line 60
    if-ltz v3, :cond_0

    .line 61
    .line 62
    new-instance v3, Lcec;

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    invoke-direct {v3, v4}, Lcec;-><init>([B)V

    .line 66
    .line 67
    .line 68
    iget-object v4, v2, Lcei;->a:Lchz;

    .line 69
    .line 70
    invoke-virtual {v3, v4}, Lcec;->g(Lchz;)V

    .line 71
    .line 72
    .line 73
    iget v2, v2, Lcei;->b:I

    .line 74
    .line 75
    aget v2, v0, v2

    .line 76
    .line 77
    invoke-virtual {v3, v2}, Lcec;->i(F)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, p2}, Lcec;->k(Lj$/time/Duration;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, p3}, Lcec;->b(Lj$/time/Duration;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3}, Lcec;->a()Lced;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    invoke-static {v1}, Llgq;->x(Ljava/lang/Iterable;)Llgq;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0, p1}, Lcee;->a(Ljava/util/Collection;Lj$/util/Optional;)Lcee;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :catchall_0
    move-exception p0

    .line 104
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    throw p0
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
.end method

.method public final declared-synchronized c(Ljava/lang/String;Z)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "audio_set_320ms.tflite"

    .line 3
    .line 4
    new-instance v1, Ljava/io/File;

    .line 5
    .line 6
    invoke-direct {v1, p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Ljava/io/FileInputStream;

    .line 14
    .line 15
    new-instance v1, Ljava/io/File;

    .line 16
    .line 17
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lceo;->f:Ljava/io/FileInputStream;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lj$/nio/channels/DesugarChannels;->convertMaybeLegacyFileChannelFromLibrary(Ljava/nio/channels/FileChannel;)Ljava/nio/channels/FileChannel;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Ljava/nio/channels/FileChannel$MapMode;->READ_ONLY:Ljava/nio/channels/FileChannel$MapMode;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/nio/channels/FileChannel;->size()J

    .line 36
    .line 37
    .line 38
    move-result-wide v4

    .line 39
    const-wide/16 v2, 0x0

    .line 40
    .line 41
    invoke-virtual/range {v0 .. v5}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Lpap;

    .line 46
    .line 47
    invoke-direct {v0}, Lpap;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-static {p1, v0}, Lobr;->bi(Ljava/nio/ByteBuffer;Lpap;)Lpaq;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lceo;->g:Lpaq;

    .line 55
    .line 56
    const/4 p1, 0x2

    .line 57
    new-array p1, p1, [I

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    const/16 v1, 0x20f

    .line 61
    .line 62
    aput v1, p1, v0

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    aput v0, p1, v1

    .line 66
    .line 67
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 68
    .line 69
    invoke-static {v0, p1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, [[F

    .line 74
    .line 75
    iput-object p1, p0, Lceo;->e:[[F

    .line 76
    .line 77
    iput-boolean p2, p0, Lceo;->c:Z

    .line 78
    .line 79
    sget-object p1, Lceo;->b:Llph;

    .line 80
    .line 81
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Llpe;

    .line 86
    .line 87
    const-string p2, "DaredevilSoundRecognizer.java"

    .line 88
    .line 89
    const-string v0, "com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/DaredevilSoundRecognizer"

    .line 90
    .line 91
    const-string v1, "initialize"

    .line 92
    .line 93
    const/16 v2, 0x64

    .line 94
    .line 95
    invoke-interface {p1, v0, v1, v2, p2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Llpe;

    .line 100
    .line 101
    const-string p2, "DaredevilSoundRecognizer initialized"

    .line 102
    .line 103
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    .line 106
    monitor-exit p0

    .line 107
    return-void

    .line 108
    :catchall_0
    move-exception p1

    .line 109
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    throw p1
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

.method public final declared-synchronized close()V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lceo;->d:Ljava/lang/Object;

    .line 3
    .line 4
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    iget-object v1, p0, Lceo;->g:Lpaq;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lpaq;->close()V

    .line 10
    .line 11
    .line 12
    :cond_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    :try_start_2
    iget-object v0, p0, Lceo;->f:Ljava/io/FileInputStream;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/FileInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 18
    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :cond_1
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catch_0
    move-exception v0

    .line 25
    move-object v7, v0

    .line 26
    :try_start_3
    sget-object v0, Lceo;->b:Llph;

    .line 27
    .line 28
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "Failed to close model input stream"

    .line 33
    .line 34
    const-string v6, "DaredevilSoundRecognizer.java"

    .line 35
    .line 36
    const-string v3, "com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/DaredevilSoundRecognizer"

    .line 37
    .line 38
    const-string v4, "close"

    .line 39
    .line 40
    const/16 v5, 0x8e

    .line 41
    .line 42
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 43
    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return-void

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 49
    :try_start_5
    throw v1

    .line 50
    :catchall_1
    move-exception v0

    .line 51
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 52
    throw v0
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final d(Ljava/lang/String;)Z
    .locals 1

    .line 1
    new-instance p0, Ljava/io/File;

    .line 2
    .line 3
    const-string v0, "audio_set_320ms.tflite"

    .line 4
    .line 5
    invoke-direct {p0, p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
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
