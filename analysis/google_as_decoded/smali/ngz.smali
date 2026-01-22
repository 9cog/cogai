.class public abstract Lngz;
.super Lnio;
.source "PG"


# direct methods
.method protected constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lnio;-><init>()V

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
.method public a()Lnim;
    .locals 26

    .line 1
    invoke-virtual/range {p0 .. p0}, Lngz;->b()Lnio;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move-object v2, v0

    .line 6
    check-cast v2, Lntm;

    .line 7
    .line 8
    iget-object v1, v2, Lntm;->x:Lnti;

    .line 9
    .line 10
    invoke-interface {v1}, Lnti;->a()Lnpg;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    iget-object v1, v2, Lntm;->k:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v4, v2, Lntm;->i:Lnjm;

    .line 17
    .line 18
    invoke-interface {v3}, Lnpg;->b()Ljava/util/Collection;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-static {v1, v4, v5}, Lntm;->e(Ljava/lang/String;Lnjm;Ljava/util/Collection;)Lpar;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v4, v1, Lpar;->a:Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v5, v1, Lpar;->b:Ljava/lang/Object;

    .line 29
    .line 30
    new-instance v10, Lnto;

    .line 31
    .line 32
    new-instance v11, Lntg;

    .line 33
    .line 34
    sget-object v6, Lnrh;->n:Lnxo;

    .line 35
    .line 36
    new-instance v7, Lnxq;

    .line 37
    .line 38
    invoke-direct {v7, v6}, Lnxq;-><init>(Lnxo;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, v1, Lpar;->a:Ljava/lang/Object;

    .line 42
    .line 43
    sget-object v8, Lnrh;->p:Llab;

    .line 44
    .line 45
    check-cast v1, Ljava/net/URI;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    iget-object v1, v2, Lntm;->h:Ljava/util/List;

    .line 51
    .line 52
    new-instance v9, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v9, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 55
    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    move v6, v1

    .line 59
    :goto_0
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v12

    .line 63
    const/4 v13, 0x0

    .line 64
    if-ge v6, v12, :cond_1

    .line 65
    .line 66
    invoke-interface {v9, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v12

    .line 70
    instance-of v12, v12, Lntl;

    .line 71
    .line 72
    if-nez v12, :cond_0

    .line 73
    .line 74
    add-int/lit8 v6, v6, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    invoke-interface {v9, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lntl;

    .line 82
    .line 83
    iget-object v0, v0, Lntl;->a:Lnin;

    .line 84
    .line 85
    throw v13

    .line 86
    :cond_1
    invoke-static {}, Logl;->P()V

    .line 87
    .line 88
    .line 89
    iget-boolean v6, v2, Lntm;->s:Z

    .line 90
    .line 91
    sget-object v6, Lntm;->e:Ljava/lang/reflect/Method;

    .line 92
    .line 93
    if-eqz v6, :cond_2

    .line 94
    .line 95
    :try_start_0
    move-object v12, v0

    .line 96
    check-cast v12, Lntm;

    .line 97
    .line 98
    iget-boolean v12, v12, Lntm;->t:Z

    .line 99
    .line 100
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object v12

    .line 104
    move-object v14, v0

    .line 105
    check-cast v14, Lntm;

    .line 106
    .line 107
    iget-boolean v14, v14, Lntm;->u:Z

    .line 108
    .line 109
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 110
    .line 111
    .line 112
    move-result-object v14

    .line 113
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 114
    .line 115
    .line 116
    move-result-object v15

    .line 117
    check-cast v0, Lntm;

    .line 118
    .line 119
    iget-boolean v0, v0, Lntm;->v:Z

    .line 120
    .line 121
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    filled-new-array {v12, v14, v15, v0}, [Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v6, v13, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Lnga;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :catch_0
    move-exception v0

    .line 137
    move-object/from16 v19, v0

    .line 138
    .line 139
    sget-object v14, Lntm;->a:Ljava/util/logging/Logger;

    .line 140
    .line 141
    sget-object v15, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 142
    .line 143
    const-string v17, "getEffectiveInterceptors"

    .line 144
    .line 145
    const-string v18, "Unable to apply census stats"

    .line 146
    .line 147
    const-string v16, "io.grpc.internal.ManagedChannelImplBuilder"

    .line 148
    .line 149
    invoke-virtual/range {v14 .. v19}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :catch_1
    move-exception v0

    .line 154
    move-object/from16 v25, v0

    .line 155
    .line 156
    sget-object v20, Lntm;->a:Ljava/util/logging/Logger;

    .line 157
    .line 158
    sget-object v21, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 159
    .line 160
    const-string v23, "getEffectiveInterceptors"

    .line 161
    .line 162
    const-string v24, "Unable to apply census stats"

    .line 163
    .line 164
    const-string v22, "io.grpc.internal.ManagedChannelImplBuilder"

    .line 165
    .line 166
    invoke-virtual/range {v20 .. v25}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    :cond_2
    :goto_1
    move-object v0, v13

    .line 170
    :goto_2
    if-eqz v0, :cond_3

    .line 171
    .line 172
    invoke-interface {v9, v1, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_3
    iget-boolean v0, v2, Lntm;->w:Z

    .line 176
    .line 177
    :try_start_1
    const-string v0, "nnc"

    .line 178
    .line 179
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    const-string v6, "getClientInterceptor"

    .line 184
    .line 185
    invoke-virtual {v0, v6, v13}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v0, v13, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    check-cast v0, Lnga;
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_2

    .line 194
    .line 195
    move-object v13, v0

    .line 196
    goto :goto_3

    .line 197
    :catch_2
    move-exception v0

    .line 198
    move-object/from16 v19, v0

    .line 199
    .line 200
    sget-object v14, Lntm;->a:Ljava/util/logging/Logger;

    .line 201
    .line 202
    sget-object v15, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 203
    .line 204
    const-string v17, "getEffectiveInterceptors"

    .line 205
    .line 206
    const-string v18, "Unable to apply census stats"

    .line 207
    .line 208
    const-string v16, "io.grpc.internal.ManagedChannelImplBuilder"

    .line 209
    .line 210
    invoke-virtual/range {v14 .. v19}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 211
    .line 212
    .line 213
    goto :goto_3

    .line 214
    :catch_3
    move-exception v0

    .line 215
    move-object/from16 v25, v0

    .line 216
    .line 217
    sget-object v20, Lntm;->a:Ljava/util/logging/Logger;

    .line 218
    .line 219
    sget-object v21, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 220
    .line 221
    const-string v23, "getEffectiveInterceptors"

    .line 222
    .line 223
    const-string v24, "Unable to apply census stats"

    .line 224
    .line 225
    const-string v22, "io.grpc.internal.ManagedChannelImplBuilder"

    .line 226
    .line 227
    invoke-virtual/range {v20 .. v25}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :catch_4
    move-exception v0

    .line 232
    move-object/from16 v19, v0

    .line 233
    .line 234
    sget-object v14, Lntm;->a:Ljava/util/logging/Logger;

    .line 235
    .line 236
    sget-object v15, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 237
    .line 238
    const-string v17, "getEffectiveInterceptors"

    .line 239
    .line 240
    const-string v18, "Unable to apply census stats"

    .line 241
    .line 242
    const-string v16, "io.grpc.internal.ManagedChannelImplBuilder"

    .line 243
    .line 244
    invoke-virtual/range {v14 .. v19}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :catch_5
    move-exception v0

    .line 249
    move-object/from16 v25, v0

    .line 250
    .line 251
    sget-object v20, Lntm;->a:Ljava/util/logging/Logger;

    .line 252
    .line 253
    sget-object v21, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 254
    .line 255
    const-string v23, "getEffectiveInterceptors"

    .line 256
    .line 257
    const-string v24, "Unable to apply census stats"

    .line 258
    .line 259
    const-string v22, "io.grpc.internal.ManagedChannelImplBuilder"

    .line 260
    .line 261
    invoke-virtual/range {v20 .. v25}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 262
    .line 263
    .line 264
    :goto_3
    if-eqz v13, :cond_4

    .line 265
    .line 266
    invoke-interface {v9, v1, v13}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    :cond_4
    sget-object v0, Lnxv;->a:Lnxv;

    .line 270
    .line 271
    check-cast v5, Lnjk;

    .line 272
    .line 273
    check-cast v4, Ljava/net/URI;

    .line 274
    .line 275
    move-object v1, v11

    .line 276
    move-object v6, v7

    .line 277
    move-object v7, v8

    .line 278
    move-object v8, v9

    .line 279
    move-object v9, v0

    .line 280
    invoke-direct/range {v1 .. v9}, Lntg;-><init>(Lntm;Lnpg;Ljava/net/URI;Lnjk;Lnud;Llab;Ljava/util/List;Lnxv;)V

    .line 281
    .line 282
    .line 283
    invoke-direct {v10, v11}, Lnto;-><init>(Lnim;)V

    .line 284
    .line 285
    .line 286
    return-object v10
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

.method public abstract b()Lnio;
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p0}, Lhgz;->aA(Ljava/lang/Object;)Lkzh;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "delegate"

    .line 6
    .line 7
    invoke-virtual {p0}, Lngz;->b()Lnio;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {v0, v1, p0}, Lkzh;->b(Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lkzh;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
