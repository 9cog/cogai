.class final Leac;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lj$/util/Optional;

.field final synthetic b:Leae;


# direct methods
.method public constructor <init>(Leae;Lj$/util/Optional;)V
    .locals 0

    .line 1
    iput-object p2, p0, Leac;->a:Lj$/util/Optional;

    .line 2
    .line 3
    iput-object p1, p0, Leac;->b:Leae;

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object p0, p0, Leac;->b:Leae;

    .line 2
    .line 3
    iget-object v0, p0, Leae;->c:Leao;

    .line 4
    .line 5
    iget-object v0, v0, Leao;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ldzl;

    .line 12
    .line 13
    const-string v2, " model not available on device"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/16 v2, 0xd

    .line 20
    .line 21
    invoke-direct {v1, v0, p1, v2}, Ldzl;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Leae;->b:Ldza;

    .line 25
    .line 26
    invoke-interface {p0, v1}, Ldza;->b(Ldzl;)V

    .line 27
    .line 28
    .line 29
    return-void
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
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 9

    .line 1
    check-cast p1, Lmza;

    .line 2
    .line 3
    sget-object v0, Leae;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Llpe;

    .line 10
    .line 11
    const/16 v1, 0xa8

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$2"

    .line 14
    .line 15
    const-string v3, "onSuccess"

    .line 16
    .line 17
    const-string v4, "AsrSessionImpl.java"

    .line 18
    .line 19
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Llpe;

    .line 24
    .line 25
    iget-object v1, p0, Leac;->b:Leae;

    .line 26
    .line 27
    iget-object v1, v1, Leae;->c:Leao;

    .line 28
    .line 29
    const-string v5, "initAndRunModel(): %s model available on device - starting"

    .line 30
    .line 31
    iget-object v1, v1, Leao;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-interface {v0, v5, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget-object v0, Leae;->a:Llph;

    .line 37
    .line 38
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/16 v1, 0xab

    .line 43
    .line 44
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Llpe;

    .line 49
    .line 50
    iget-object v1, p1, Lmza;->e:Lmyz;

    .line 51
    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    sget-object v1, Lmyz;->a:Lmyz;

    .line 55
    .line 56
    :cond_0
    iget-object v1, v1, Lmyz;->m:Lmyx;

    .line 57
    .line 58
    if-nez v1, :cond_1

    .line 59
    .line 60
    sget-object v1, Lmyx;->a:Lmyx;

    .line 61
    .line 62
    :cond_1
    iget-object v1, v1, Lmyx;->c:Lmpf;

    .line 63
    .line 64
    invoke-static {v1}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const-string v2, "initAndRunModel(): %s languages\' models available for LangId on device"

    .line 73
    .line 74
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Leac;->b:Leae;

    .line 78
    .line 79
    iget-object p0, p0, Leac;->a:Lj$/util/Optional;

    .line 80
    .line 81
    const/16 v1, 0x11

    .line 82
    .line 83
    :try_start_0
    iget-object v2, v0, Leae;->k:Lj$/util/Optional;

    .line 84
    .line 85
    invoke-virtual {v2}, Lj$/util/Optional;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_2

    .line 90
    .line 91
    sget-object p0, Leae;->a:Llph;

    .line 92
    .line 93
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Llpe;

    .line 98
    .line 99
    const-string p1, "com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl"

    .line 100
    .line 101
    const-string v2, "runModel"

    .line 102
    .line 103
    const/16 v3, 0xc5

    .line 104
    .line 105
    invoke-interface {p0, p1, v2, v3, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    check-cast p0, Llpe;

    .line 110
    .line 111
    const-string p1, "runModel(): null recognizerFactory"

    .line 112
    .line 113
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    iget-object p0, v0, Leae;->b:Ldza;

    .line 117
    .line 118
    new-instance p1, Ldzl;

    .line 119
    .line 120
    const-string v2, "Null recognizer"

    .line 121
    .line 122
    invoke-direct {p1, v2, v1}, Ldzl;-><init>(Ljava/lang/String;I)V

    .line 123
    .line 124
    .line 125
    invoke-interface {p0, p1}, Ldza;->b(Ldzl;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_2
    iget-object v2, v0, Leae;->k:Lj$/util/Optional;

    .line 130
    .line 131
    invoke-virtual {v2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Lpac;

    .line 136
    .line 137
    iget-object v2, v2, Lpac;->a:Ljava/lang/Object;

    .line 138
    .line 139
    new-instance v3, Lcom/google/android/libraries/assistant/soda/Soda;

    .line 140
    .line 141
    move-object v4, v2

    .line 142
    check-cast v4, Leae;

    .line 143
    .line 144
    iget-object v4, v4, Leae;->h:Landroid/content/Context;

    .line 145
    .line 146
    new-instance v5, Ldzz;

    .line 147
    .line 148
    check-cast v2, Leae;

    .line 149
    .line 150
    invoke-direct {v5, v2}, Ldzz;-><init>(Leae;)V

    .line 151
    .line 152
    .line 153
    invoke-direct {v3, v4, v5}, Lcom/google/android/libraries/assistant/soda/Soda;-><init>(Landroid/content/Context;Lhpw;)V

    .line 154
    .line 155
    .line 156
    iput-object v3, v0, Leae;->l:Lcom/google/android/libraries/assistant/soda/Soda;

    .line 157
    .line 158
    iget-object v2, v0, Leae;->l:Lcom/google/android/libraries/assistant/soda/Soda;

    .line 159
    .line 160
    invoke-virtual {v2, p1}, Lcom/google/android/libraries/assistant/soda/Soda;->f(Lmza;)Lnar;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    iget v3, p1, Lnar;->c:I

    .line 165
    .line 166
    invoke-static {v3}, Lnat;->b(I)Lnat;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    if-nez v3, :cond_3

    .line 171
    .line 172
    sget-object v3, Lnat;->a:Lnat;

    .line 173
    .line 174
    :cond_3
    sget-object v4, Lnat;->a:Lnat;

    .line 175
    .line 176
    invoke-virtual {v3, v4}, Lnat;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-nez v3, :cond_5

    .line 181
    .line 182
    new-instance p0, Ldzl;

    .line 183
    .line 184
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 185
    .line 186
    const-string v3, "Failed to initialize Soda: %s"

    .line 187
    .line 188
    iget p1, p1, Lnar;->c:I

    .line 189
    .line 190
    invoke-static {p1}, Lnat;->b(I)Lnat;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    if-nez p1, :cond_4

    .line 195
    .line 196
    sget-object p1, Lnat;->a:Lnat;

    .line 197
    .line 198
    :cond_4
    invoke-virtual {p1}, Lnat;->name()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-static {v2, v3, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    const/16 v2, 0x10

    .line 211
    .line 212
    invoke-direct {p0, p1, v2}, Ldzl;-><init>(Ljava/lang/String;I)V

    .line 213
    .line 214
    .line 215
    throw p0

    .line 216
    :cond_5
    sget-object p1, Lnbd;->a:Lnbd;

    .line 217
    .line 218
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    check-cast p1, Lmnu;

    .line 223
    .line 224
    iget-object v3, p1, Lmns;->b:Lmnz;

    .line 225
    .line 226
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    if-nez v3, :cond_6

    .line 231
    .line 232
    invoke-virtual {p1}, Lmns;->o()V

    .line 233
    .line 234
    .line 235
    :cond_6
    iget-object v3, p1, Lmnu;->b:Lmnz;

    .line 236
    .line 237
    check-cast v3, Lnbd;

    .line 238
    .line 239
    invoke-static {v3}, Lnbd;->d(Lnbd;)V

    .line 240
    .line 241
    .line 242
    iget-object v3, p1, Lmns;->b:Lmnz;

    .line 243
    .line 244
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 245
    .line 246
    .line 247
    move-result v3

    .line 248
    if-nez v3, :cond_7

    .line 249
    .line 250
    invoke-virtual {p1}, Lmns;->o()V

    .line 251
    .line 252
    .line 253
    :cond_7
    iget-object v3, p1, Lmnu;->b:Lmnz;

    .line 254
    .line 255
    check-cast v3, Lnbd;

    .line 256
    .line 257
    invoke-static {v3}, Lnbd;->a(Lnbd;)V

    .line 258
    .line 259
    .line 260
    iget-object v3, v0, Leae;->c:Leao;

    .line 261
    .line 262
    iget-object v3, v3, Leao;->f:Ljava/util/function/Function;

    .line 263
    .line 264
    invoke-interface {v3, p1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    new-instance v3, Ldzy;

    .line 271
    .line 272
    invoke-direct {v3, p1}, Ldzy;-><init>(Lmnu;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {p0, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 276
    .line 277
    .line 278
    const/16 p0, 0x3e80

    .line 279
    .line 280
    const/4 v3, 0x1

    .line 281
    invoke-static {p1, p0, v3}, Lhql;->a(Lmnu;II)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    check-cast p0, Lnbd;

    .line 289
    .line 290
    iget-object p1, v0, Leae;->e:Ldzr;

    .line 291
    .line 292
    sget-object v3, Lkyi;->a:Lkyi;

    .line 293
    .line 294
    invoke-virtual {v2, p0, p1, v3}, Lcom/google/android/libraries/assistant/soda/Soda;->e(Lnbd;Ljava/io/InputStream;Lkzi;)Lman;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    new-instance p1, Lead;

    .line 299
    .line 300
    const/4 v2, 0x0

    .line 301
    invoke-direct {p1, v0, v2}, Lead;-><init>(Leae;I)V

    .line 302
    .line 303
    .line 304
    iget-object v2, v0, Leae;->d:Ljava/util/concurrent/Executor;

    .line 305
    .line 306
    invoke-static {p0, p1, v2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catch Ldzl; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :catchall_0
    move-exception p0

    .line 311
    sget-object p1, Leae;->a:Llph;

    .line 312
    .line 313
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    const-string v5, "runModel"

    .line 318
    .line 319
    const/16 v6, 0xf5

    .line 320
    .line 321
    const-string v3, "runModel(): Error on runRecognizer"

    .line 322
    .line 323
    const-string v4, "com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl"

    .line 324
    .line 325
    const-string v7, "AsrSessionImpl.java"

    .line 326
    .line 327
    move-object v8, p0

    .line 328
    invoke-static/range {v2 .. v8}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0}, Leae;->c()V

    .line 332
    .line 333
    .line 334
    iget-object p1, v0, Leae;->b:Ldza;

    .line 335
    .line 336
    new-instance v0, Ldzl;

    .line 337
    .line 338
    const-string v2, "Error on run recognizer"

    .line 339
    .line 340
    invoke-direct {v0, v2, p0, v1}, Ldzl;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 341
    .line 342
    .line 343
    invoke-interface {p1, v0}, Ldza;->b(Ldzl;)V

    .line 344
    .line 345
    .line 346
    return-void

    .line 347
    :catch_0
    move-exception p0

    .line 348
    invoke-virtual {v0}, Leae;->c()V

    .line 349
    .line 350
    .line 351
    iget-object p1, v0, Leae;->b:Ldza;

    .line 352
    .line 353
    invoke-interface {p1, p0}, Ldza;->b(Ldzl;)V

    .line 354
    .line 355
    .line 356
    return-void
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
