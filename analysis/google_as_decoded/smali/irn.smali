.class public final synthetic Lirn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lily;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field private final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Losh;Lily;Lily;Liru;Lily;Lino;I)V
    .locals 0

    .line 1
    iput p7, p0, Lirn;->g:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lirn;->b:Ljava/lang/Object;

    iput-object p2, p0, Lirn;->a:Lily;

    iput-object p3, p0, Lirn;->c:Ljava/lang/Object;

    iput-object p4, p0, Lirn;->d:Ljava/lang/Object;

    iput-object p5, p0, Lirn;->f:Ljava/lang/Object;

    iput-object p6, p0, Lirn;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Losh;Lily;Lily;Liru;Lino;Lily;I)V
    .locals 0

    .line 2
    iput p7, p0, Lirn;->g:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lirn;->b:Ljava/lang/Object;

    iput-object p2, p0, Lirn;->a:Lily;

    iput-object p3, p0, Lirn;->c:Ljava/lang/Object;

    iput-object p4, p0, Lirn;->d:Ljava/lang/Object;

    iput-object p5, p0, Lirn;->e:Ljava/lang/Object;

    iput-object p6, p0, Lirn;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Losh;Liru;Ljava/util/Iterator;Lino;Ljava/io/File;Lily;I)V
    .locals 0

    .line 3
    iput p7, p0, Lirn;->g:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lirn;->e:Ljava/lang/Object;

    iput-object p2, p0, Lirn;->f:Ljava/lang/Object;

    iput-object p3, p0, Lirn;->b:Ljava/lang/Object;

    iput-object p4, p0, Lirn;->c:Ljava/lang/Object;

    iput-object p5, p0, Lirn;->d:Ljava/lang/Object;

    iput-object p6, p0, Lirn;->a:Lily;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lirn;->g:I

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eq v1, v2, :cond_1

    .line 10
    .line 11
    move-object/from16 v1, p1

    .line 12
    .line 13
    check-cast v1, Ljava/lang/Void;

    .line 14
    .line 15
    iget-object v1, v0, Lirn;->f:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v9, v1

    .line 18
    check-cast v9, Liru;

    .line 19
    .line 20
    iget-object v1, v9, Liru;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lilb;

    .line 23
    .line 24
    invoke-virtual {v1}, Lilb;->a()V

    .line 25
    .line 26
    .line 27
    iget-object v5, v0, Lirn;->b:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    iget-object v8, v0, Lirn;->a:Lily;

    .line 36
    .line 37
    iget-object v1, v0, Lirn;->d:Ljava/lang/Object;

    .line 38
    .line 39
    iget-object v2, v0, Lirn;->c:Ljava/lang/Object;

    .line 40
    .line 41
    iget-object v0, v0, Lirn;->e:Ljava/lang/Object;

    .line 42
    .line 43
    move-object v4, v0

    .line 44
    check-cast v4, Losh;

    .line 45
    .line 46
    move-object v6, v2

    .line 47
    check-cast v6, Lino;

    .line 48
    .line 49
    move-object v7, v1

    .line 50
    check-cast v7, Ljava/io/File;

    .line 51
    .line 52
    invoke-virtual/range {v4 .. v9}, Losh;->g(Ljava/util/Iterator;Lino;Ljava/io/File;Lily;Liru;)Lman;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-static {v3}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    :goto_0
    return-object v0

    .line 62
    :cond_1
    move-object/from16 v1, p1

    .line 63
    .line 64
    check-cast v1, Ljava/lang/Void;

    .line 65
    .line 66
    iget-object v1, v0, Lirn;->c:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, Likq;

    .line 69
    .line 70
    iget-object v1, v1, Likq;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {}, Lilh;->a()V

    .line 73
    .line 74
    .line 75
    iget-object v1, v0, Lirn;->d:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v1, Liru;

    .line 78
    .line 79
    iget-object v1, v1, Liru;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v1, Lilb;

    .line 82
    .line 83
    invoke-virtual {v1}, Lilb;->a()V

    .line 84
    .line 85
    .line 86
    iget-object v1, v0, Lirn;->e:Ljava/lang/Object;

    .line 87
    .line 88
    iget-object v2, v0, Lirn;->f:Ljava/lang/Object;

    .line 89
    .line 90
    iget-object v4, v0, Lirn;->b:Ljava/lang/Object;

    .line 91
    .line 92
    iget-object v0, v0, Lirn;->a:Lily;

    .line 93
    .line 94
    check-cast v4, Losh;

    .line 95
    .line 96
    check-cast v2, Lily;

    .line 97
    .line 98
    check-cast v1, Lino;

    .line 99
    .line 100
    invoke-virtual {v4, v0, v2, v1}, Losh;->h(Lily;Lily;Lino;)V

    .line 101
    .line 102
    .line 103
    invoke-static {v3}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    return-object v0

    .line 108
    :cond_2
    move-object/from16 v1, p1

    .line 109
    .line 110
    check-cast v1, Ljava/lang/Void;

    .line 111
    .line 112
    iget-object v1, v0, Lirn;->d:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v1, Liru;

    .line 115
    .line 116
    iget-object v2, v1, Liru;->a:Ljava/lang/Object;

    .line 117
    .line 118
    iget-object v3, v0, Lirn;->b:Ljava/lang/Object;

    .line 119
    .line 120
    move-object v10, v3

    .line 121
    check-cast v10, Losh;

    .line 122
    .line 123
    iget-object v3, v10, Losh;->e:Ljava/lang/Object;

    .line 124
    .line 125
    iget-object v11, v0, Lirn;->a:Lily;

    .line 126
    .line 127
    check-cast v3, Lips;

    .line 128
    .line 129
    invoke-virtual {v3, v11}, Lips;->f(Lily;)Ljava/io/File;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    iget-object v5, v0, Lirn;->c:Ljava/lang/Object;

    .line 134
    .line 135
    move-object v12, v5

    .line 136
    check-cast v12, Lily;

    .line 137
    .line 138
    invoke-virtual {v3, v12}, Lips;->f(Lily;)Ljava/io/File;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    check-cast v2, Lirl;

    .line 143
    .line 144
    invoke-virtual {v2}, Lirl;->f()Litd;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    invoke-static {v5}, Lhgz;->at(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2}, Lirl;->b()Ling;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    iget-object v6, v6, Ling;->b:Ljava/lang/String;

    .line 156
    .line 157
    sget-object v7, Lilj;->c:Llph;

    .line 158
    .line 159
    invoke-virtual {v7}, Llpf;->l()Lloq;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    const-string v8, "com/google/android/libraries/micore/superpacks/packs/FetchPipeline"

    .line 164
    .line 165
    const/16 v9, 0x1fe

    .line 166
    .line 167
    const-string v13, "unpack"

    .line 168
    .line 169
    const-string v14, "FetchPipeline.java"

    .line 170
    .line 171
    invoke-interface {v7, v8, v13, v9, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    check-cast v7, Llpe;

    .line 176
    .line 177
    invoke-static {v4}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    invoke-static {v3}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    invoke-static {v5}, Lhfc;->p(Ljava/lang/Object;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v14

    .line 189
    const-string v15, "Unpacking fetched file %s to staged file %s with unpacker %s"

    .line 190
    .line 191
    invoke-interface {v7, v15, v8, v9, v14}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2}, Lirl;->d()Liny;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {v2}, Liny;->f()Lino;

    .line 199
    .line 200
    .line 201
    move-result-object v14

    .line 202
    invoke-virtual {v14}, Lino;->o()Lily;

    .line 203
    .line 204
    .line 205
    move-result-object v15

    .line 206
    move-object v2, v15

    .line 207
    check-cast v2, Likq;

    .line 208
    .line 209
    iget-object v2, v2, Likq;->b:Ljava/lang/String;

    .line 210
    .line 211
    invoke-static {}, Lilh;->a()V

    .line 212
    .line 213
    .line 214
    invoke-static {v6}, Lhgz;->at(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    sget-object v2, Lilj;->a:Llph;

    .line 218
    .line 219
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    const-string v7, "com/google/android/libraries/micore/superpacks/packs/ZipUnpacker"

    .line 224
    .line 225
    const/16 v8, 0x4b

    .line 226
    .line 227
    const-string v9, "ZipUnpacker.java"

    .line 228
    .line 229
    invoke-interface {v2, v7, v13, v8, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    check-cast v2, Llpe;

    .line 234
    .line 235
    invoke-static {v4}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    invoke-static {v3}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    const-string v9, "Unzipping %s from %s to %s"

    .line 244
    .line 245
    invoke-interface {v2, v9, v14, v7, v8}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    invoke-static {v6}, Litd;->f(Ljava/lang/String;)Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-eqz v2, :cond_3

    .line 253
    .line 254
    iget-object v13, v0, Lirn;->f:Ljava/lang/Object;

    .line 255
    .line 256
    iget-object v0, v0, Lirn;->e:Ljava/lang/Object;

    .line 257
    .line 258
    iget-object v2, v5, Litd;->a:Lnzn;

    .line 259
    .line 260
    invoke-virtual {v14}, Lino;->o()Lily;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    new-instance v7, Lisy;

    .line 265
    .line 266
    invoke-direct {v7, v4, v14, v3, v6}, Lisy;-><init>(Ljava/io/File;Lino;Ljava/io/File;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v2, v5, v7}, Lnzn;->v(Ljava/lang/Object;Limw;)Lman;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    new-instance v3, Liro;

    .line 274
    .line 275
    const/4 v9, 0x2

    .line 276
    move-object v4, v3

    .line 277
    move-object v5, v10

    .line 278
    move-object v6, v11

    .line 279
    move-object v7, v15

    .line 280
    move-object v8, v14

    .line 281
    invoke-direct/range {v4 .. v9}, Liro;-><init>(Losh;Lily;Lily;Lino;I)V

    .line 282
    .line 283
    .line 284
    iget-object v4, v10, Losh;->a:Ljava/lang/Object;

    .line 285
    .line 286
    const-class v5, Ljava/lang/Throwable;

    .line 287
    .line 288
    invoke-static {v2, v5, v3, v4}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    new-instance v8, Lirn;

    .line 293
    .line 294
    const/16 v16, 0x1

    .line 295
    .line 296
    move-object v2, v8

    .line 297
    move-object v3, v10

    .line 298
    move-object v4, v11

    .line 299
    move-object v5, v15

    .line 300
    move-object v6, v1

    .line 301
    move-object v7, v12

    .line 302
    move-object v11, v8

    .line 303
    move-object v8, v14

    .line 304
    move-object v14, v9

    .line 305
    move/from16 v9, v16

    .line 306
    .line 307
    invoke-direct/range {v2 .. v9}, Lirn;-><init>(Losh;Lily;Lily;Liru;Lily;Lino;I)V

    .line 308
    .line 309
    .line 310
    iget-object v2, v10, Losh;->a:Ljava/lang/Object;

    .line 311
    .line 312
    invoke-static {v14, v11, v2}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-static {v2}, Lmgb;->J(Lman;)Lman;

    .line 317
    .line 318
    .line 319
    move-result-object v8

    .line 320
    new-instance v9, Lirs;

    .line 321
    .line 322
    move-object v5, v0

    .line 323
    check-cast v5, Lino;

    .line 324
    .line 325
    move-object v7, v13

    .line 326
    check-cast v7, Lily;

    .line 327
    .line 328
    move-object v2, v9

    .line 329
    move-object v4, v1

    .line 330
    move-object v6, v12

    .line 331
    invoke-direct/range {v2 .. v7}, Lirs;-><init>(Losh;Liru;Lino;Lily;Lily;)V

    .line 332
    .line 333
    .line 334
    iget-object v0, v10, Losh;->a:Ljava/lang/Object;

    .line 335
    .line 336
    invoke-static {v8, v9, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    return-object v0

    .line 341
    :cond_3
    const-string v0, "Scheme not supported: "

    .line 342
    .line 343
    invoke-virtual {v0, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 348
    .line 349
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw v1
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
