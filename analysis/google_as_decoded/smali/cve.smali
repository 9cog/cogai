.class public final Lcve;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcuj;


# static fields
.field public static final synthetic r:I

.field private static final s:Llph;


# instance fields
.field public final a:Lcji;

.field public final b:Lcpc;

.field public final c:Ldci;

.field public final d:Ldzd;

.field public final e:Lj$/util/Optional;

.field public final f:Lceg;

.field public final g:Lj$/util/Optional;

.field public final h:Lcqm;

.field public final i:Lj$/util/Optional;

.field public final j:Landroid/content/Context;

.field public final k:Lmaq;

.field public final l:Lmar;

.field public final m:Ljava/util/concurrent/Executor;

.field public final n:Lj$/util/Optional;

.field public final o:Lj$/util/Optional;

.field public final p:Lj$/util/Optional;

.field public final q:Llxu;

.field private final t:Lcnt;

.field private final u:Lj$/util/Optional;

.field private v:Lcul;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcve;->s:Llph;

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

.method public constructor <init>(Lcji;Llxu;Lcpc;Ldci;Ldzd;Lj$/util/Optional;Lceg;Lj$/util/Optional;Lcnt;Lcqm;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Landroid/content/Context;Lmaq;Ljava/util/concurrent/Executor;Lmar;)V
    .locals 2

    .line 1
    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    iput-object v1, v0, Lcve;->a:Lcji;

    move-object v1, p2

    iput-object v1, v0, Lcve;->q:Llxu;

    move-object v1, p3

    iput-object v1, v0, Lcve;->b:Lcpc;

    move-object v1, p4

    iput-object v1, v0, Lcve;->c:Ldci;

    move-object v1, p5

    iput-object v1, v0, Lcve;->d:Ldzd;

    move-object v1, p6

    iput-object v1, v0, Lcve;->e:Lj$/util/Optional;

    move-object v1, p7

    iput-object v1, v0, Lcve;->f:Lceg;

    move-object v1, p8

    iput-object v1, v0, Lcve;->g:Lj$/util/Optional;

    move-object v1, p9

    iput-object v1, v0, Lcve;->t:Lcnt;

    move-object v1, p10

    iput-object v1, v0, Lcve;->h:Lcqm;

    move-object v1, p11

    iput-object v1, v0, Lcve;->i:Lj$/util/Optional;

    move-object v1, p12

    iput-object v1, v0, Lcve;->u:Lj$/util/Optional;

    move-object v1, p13

    iput-object v1, v0, Lcve;->n:Lj$/util/Optional;

    move-object/from16 v1, p14

    iput-object v1, v0, Lcve;->o:Lj$/util/Optional;

    move-object/from16 v1, p15

    iput-object v1, v0, Lcve;->p:Lj$/util/Optional;

    move-object/from16 v1, p16

    iput-object v1, v0, Lcve;->j:Landroid/content/Context;

    move-object/from16 v1, p17

    iput-object v1, v0, Lcve;->k:Lmaq;

    move-object/from16 v1, p18

    iput-object v1, v0, Lcve;->m:Ljava/util/concurrent/Executor;

    move-object/from16 v1, p19

    iput-object v1, v0, Lcve;->l:Lmar;

    return-void
.end method

.method private final b()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcve;->a:Lcji;

    .line 2
    .line 3
    invoke-interface {v0}, Lcji;->J()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcve;->u:Lj$/util/Optional;

    .line 10
    .line 11
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
    .line 18
.end method


# virtual methods
.method public final a(Lcuh;Lcrk;Lcxl;)Lcul;
    .locals 11

    .line 1
    iget-object v0, p0, Lcve;->v:Lcul;

    .line 2
    .line 3
    const-string v1, "start"

    .line 4
    .line 5
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsRunnerImpl"

    .line 6
    .line 7
    const-string v3, "CaptionsRunnerImpl.java"

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget-object v4, Lcve;->s:Llph;

    .line 12
    .line 13
    invoke-virtual {v4}, Llns;->e()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    check-cast v5, Llpe;

    .line 18
    .line 19
    const/16 v6, 0xaa

    .line 20
    .line 21
    invoke-interface {v5, v2, v1, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    check-cast v5, Llpe;

    .line 26
    .line 27
    invoke-interface {v0}, Lcul;->B()Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    invoke-interface {v0}, Lcul;->C()Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    const-string v8, "start(): Previous session status: \'closed = %s\' | \'closing = %s\'"

    .line 36
    .line 37
    invoke-interface {v5, v8, v6, v7}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0}, Lcul;->B()Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-nez v5, :cond_0

    .line 45
    .line 46
    invoke-interface {v0}, Lcul;->C()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-nez v5, :cond_0

    .line 51
    .line 52
    :try_start_0
    invoke-virtual {v4}, Llns;->h()Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Llpe;

    .line 57
    .line 58
    const/16 v5, 0xb1

    .line 59
    .line 60
    invoke-interface {v4, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Llpe;

    .line 65
    .line 66
    const-string v5, "CaptionsRunner::start(): There is an active session in progress - closing"

    .line 67
    .line 68
    invoke-interface {v4, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v0}, Lcul;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catch_0
    move-exception v0

    .line 76
    move-object v10, v0

    .line 77
    sget-object v0, Lcve;->s:Llph;

    .line 78
    .line 79
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    const-string v7, "start"

    .line 84
    .line 85
    const/16 v8, 0xb5

    .line 86
    .line 87
    const-string v5, "CaptionsRunner::start(): IO error closing the session"

    .line 88
    .line 89
    const-string v6, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsRunnerImpl"

    .line 90
    .line 91
    const-string v9, "CaptionsRunnerImpl.java"

    .line 92
    .line 93
    invoke-static/range {v4 .. v10}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 97
    iput-object v0, p0, Lcve;->v:Lcul;

    .line 98
    .line 99
    :cond_1
    iget-object v0, p3, Lcxl;->b:Lchv;

    .line 100
    .line 101
    invoke-static {v0}, Lchv;->a(Lchv;)Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-eqz v4, :cond_3

    .line 106
    .line 107
    invoke-direct {p0}, Lcve;->b()Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-eqz v5, :cond_2

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 115
    .line 116
    const-string p1, "start(): Call audio source is not supported."

    .line 117
    .line 118
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p0

    .line 122
    :cond_3
    :goto_1
    sget-object v5, Lcve;->s:Llph;

    .line 123
    .line 124
    invoke-virtual {v5}, Llns;->e()Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    check-cast v6, Llpe;

    .line 129
    .line 130
    const/16 v7, 0xc3

    .line 131
    .line 132
    invoke-interface {v6, v2, v1, v7, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    check-cast v6, Llpe;

    .line 137
    .line 138
    const-string v7, "start(): Creating new CaptionsSession for audio source: %s"

    .line 139
    .line 140
    invoke-interface {v6, v7, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iget-object v6, p0, Lcve;->t:Lcnt;

    .line 144
    .line 145
    invoke-interface {v6}, Lcnt;->y()V

    .line 146
    .line 147
    .line 148
    new-instance v6, Lcvc;

    .line 149
    .line 150
    invoke-direct {v6, p0, v0, p2}, Lcvc;-><init>(Lcve;Lchv;Lcrk;)V

    .line 151
    .line 152
    .line 153
    const/4 p2, 0x0

    .line 154
    if-eqz v4, :cond_4

    .line 155
    .line 156
    invoke-direct {p0}, Lcve;->b()Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_4

    .line 161
    .line 162
    invoke-virtual {v5}, Llns;->e()Lloq;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    check-cast v0, Llpe;

    .line 167
    .line 168
    const/16 v5, 0xd1

    .line 169
    .line 170
    invoke-interface {v0, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    check-cast v0, Llpe;

    .line 175
    .line 176
    const-string v1, "start(): Creating new CallSession."

    .line 177
    .line 178
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, Lcve;->u:Lj$/util/Optional;

    .line 182
    .line 183
    iget-object v1, p0, Lcve;->j:Landroid/content/Context;

    .line 184
    .line 185
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-interface {v0, p1, v6, v1, p3}, Lcuc;->a(Lcuh;Lcub;Landroid/content/Context;Lcxl;)Lcul;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    goto :goto_2

    .line 194
    :cond_4
    invoke-interface {v6, p1, p2}, Lcub;->a(Lcuh;Z)Lcul;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    :goto_2
    iget-object v0, p0, Lcve;->a:Lcji;

    .line 199
    .line 200
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 201
    .line 202
    invoke-interface {v0}, Lcji;->T()Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-eqz v0, :cond_5

    .line 207
    .line 208
    iget-object v0, p0, Lcve;->o:Lj$/util/Optional;

    .line 209
    .line 210
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 211
    .line 212
    .line 213
    iget-object v0, p3, Lcxl;->l:Lj$/util/Optional;

    .line 214
    .line 215
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_5

    .line 220
    .line 221
    iget-object v0, p3, Lcxl;->l:Lj$/util/Optional;

    .line 222
    .line 223
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    check-cast v0, Ljava/lang/String;

    .line 228
    .line 229
    invoke-static {v0}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    :cond_5
    iget-object p3, p3, Lcxl;->c:Lj$/util/Optional;

    .line 234
    .line 235
    const/4 v0, 0x1

    .line 236
    if-nez v4, :cond_6

    .line 237
    .line 238
    iget-object v2, p0, Lcve;->a:Lcji;

    .line 239
    .line 240
    invoke-interface {v2}, Lcji;->u()Ljava/util/Set;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    invoke-static {v2}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    new-instance v3, Lcvd;

    .line 248
    .line 249
    invoke-direct {v3, v2}, Lcvd;-><init>(Ljava/util/Set;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p3, v3}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 253
    .line 254
    .line 255
    move-result-object p3

    .line 256
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-virtual {p3, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p3

    .line 264
    check-cast p3, Ljava/lang/Boolean;

    .line 265
    .line 266
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 267
    .line 268
    .line 269
    move-result p3

    .line 270
    if-eqz p3, :cond_7

    .line 271
    .line 272
    :cond_6
    move p2, v0

    .line 273
    :cond_7
    invoke-interface {p1, v0, v1, p2}, Lcul;->x(ZLjava/util/Locale;Z)V

    .line 274
    .line 275
    .line 276
    iput-object p1, p0, Lcve;->v:Lcul;

    .line 277
    .line 278
    return-object p1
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
