.class public final Lbxv;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Lbxu;

.field private final b:Lboe;

.field private final c:I

.field private final d:Llhz;

.field private e:Lbqi;


# direct methods
.method public constructor <init>(Lboe;ILlhz;)V
    .locals 1

    .line 1
    const-string v0, "autofillServiceProxy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetPackages"

    .line 7
    .line 8
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lbxv;->b:Lboe;

    .line 15
    .line 16
    iput p2, p0, Lbxv;->c:I

    .line 17
    .line 18
    iput-object p3, p0, Lbxv;->d:Llhz;

    .line 19
    .line 20
    return-void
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
.method public final declared-synchronized a()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, Lbxv;->a:Lbxu;

    .line 4
    .line 5
    iput-object v0, p0, Lbxv;->e:Lbqi;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    throw v0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final declared-synchronized b(Lbqi;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lbxv;->a:Lbxu;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lbxu;->a(Lbqi;)Lbxu;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iput-object v0, p0, Lbxv;->a:Lbxu;

    .line 13
    .line 14
    iput-object p1, p0, Lbxv;->e:Lbqi;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    throw p1
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final declared-synchronized c(Lfww;)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "conversation"

    .line 3
    .line 4
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, Lfww;->i:Lj$/time/Instant;

    .line 8
    .line 9
    invoke-virtual {v0}, Lj$/time/Instant;->toEpochMilli()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    long-to-int v0, v0

    .line 14
    const-string v1, "autofill onConversationTurn"

    .line 15
    .line 16
    invoke-static {v1, v0}, Landroid/os/Trace;->endAsyncSection(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lfvv;->g:Lfvv;

    .line 20
    .line 21
    iget-object v1, p1, Lfww;->h:Lfvv;

    .line 22
    .line 23
    if-ne v1, v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lbxv;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :cond_0
    :try_start_1
    iget v0, p0, Lbxv;->c:I

    .line 31
    .line 32
    iget-object v1, p1, Lfww;->g:Ljava/util/Set;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_5

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lfvj;

    .line 49
    .line 50
    instance-of v3, v2, Lfvg;

    .line 51
    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    iget-object v1, p1, Lfww;->c:Ljava/util/List;

    .line 55
    .line 56
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    new-instance v3, Lbxs;

    .line 61
    .line 62
    invoke-direct {v3}, Lbxs;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v3, Lbxr;

    .line 70
    .line 71
    const/4 v4, 0x3

    .line 72
    invoke-direct {v3, v4}, Lbxr;-><init>(I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    new-instance v3, Lbxt;

    .line 80
    .line 81
    invoke-direct {v3}, Lbxt;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-static {v3}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    new-instance v4, Lbxr;

    .line 89
    .line 90
    const/4 v5, 0x4

    .line 91
    invoke-direct {v4, v5}, Lbxr;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-static {v3, v4}, Lj$/util/stream/Collectors;->collectingAndThen(Lj$/util/stream/Collector;Ljava/util/function/Function;)Lj$/util/stream/Collector;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Llgq;

    .line 103
    .line 104
    invoke-virtual {v1}, Llgq;->size()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-ge v0, v3, :cond_2

    .line 109
    .line 110
    if-lez v0, :cond_2

    .line 111
    .line 112
    invoke-virtual {v1}, Llgq;->size()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    sub-int/2addr v3, v0

    .line 117
    invoke-virtual {v1}, Llgq;->size()I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    invoke-virtual {v1, v3, v0}, Llgq;->b(II)Llgq;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    :cond_2
    new-instance v0, Ldgg;

    .line 126
    .line 127
    const/4 v3, 0x0

    .line 128
    invoke-direct {v0, v3, v3, v3}, Ldgg;-><init>([B[B[B)V

    .line 129
    .line 130
    .line 131
    check-cast v2, Lfvg;

    .line 132
    .line 133
    iget-object v2, v2, Lfvg;->b:Landroid/content/ComponentName;

    .line 134
    .line 135
    invoke-virtual {v0, v2}, Ldgg;->k(Landroid/content/ComponentName;)V

    .line 136
    .line 137
    .line 138
    iget-object v2, p1, Lfww;->i:Lj$/time/Instant;

    .line 139
    .line 140
    invoke-virtual {v0, v2}, Ldgg;->j(Lj$/time/Instant;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v1}, Ldgg;->m(Llgq;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    new-instance v2, Lbxr;

    .line 151
    .line 152
    const/4 v3, 0x0

    .line 153
    invoke-direct {v2, v3}, Lbxr;-><init>(I)V

    .line 154
    .line 155
    .line 156
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    const-string v2, "\n"

    .line 161
    .line 162
    invoke-static {v2}, Lj$/util/stream/Collectors;->joining(Ljava/lang/CharSequence;)Lj$/util/stream/Collector;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    check-cast v1, Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {v0, v1}, Ldgg;->n(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    iget-object v1, p1, Lfww;->c:Ljava/util/List;

    .line 176
    .line 177
    if-eqz v1, :cond_4

    .line 178
    .line 179
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_3

    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_3
    iget-object p1, p1, Lfww;->c:Ljava/util/List;

    .line 187
    .line 188
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    check-cast p1, Lfxj;

    .line 193
    .line 194
    iget-object p1, p1, Lfxj;->a:Ljava/lang/String;

    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_4
    :goto_0
    const-string p1, ""

    .line 198
    .line 199
    :goto_1
    invoke-virtual {v0, p1}, Ldgg;->l(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0}, Ldgg;->i()Lbxu;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    goto :goto_2

    .line 211
    :cond_5
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    :goto_2
    const-string v0, "fromConversationFragment(...)"

    .line 216
    .line 217
    invoke-static {p1, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-static {p1}, Logy;->e(Lj$/util/Optional;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    check-cast p1, Lbxu;

    .line 225
    .line 226
    if-nez p1, :cond_6

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_6
    iget-object v0, p0, Lbxv;->d:Llhz;

    .line 230
    .line 231
    iget-object v1, p1, Lbxu;->b:Landroid/content/ComponentName;

    .line 232
    .line 233
    invoke-virtual {v1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-virtual {v0, v1}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_9

    .line 242
    .line 243
    iget-object v0, p0, Lbxv;->a:Lbxu;

    .line 244
    .line 245
    if-eqz v0, :cond_8

    .line 246
    .line 247
    iget-object v1, v0, Lbxu;->c:Lj$/util/Optional;

    .line 248
    .line 249
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    if-eqz v1, :cond_7

    .line 254
    .line 255
    invoke-virtual {p1, v0}, Lbxu;->b(Lbxu;)Ljava/lang/Boolean;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    if-eqz v1, :cond_7

    .line 264
    .line 265
    iget-object v1, v0, Lbxu;->c:Lj$/util/Optional;

    .line 266
    .line 267
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    check-cast v1, Lbqi;

    .line 272
    .line 273
    invoke-virtual {p1, v1}, Lbxu;->a(Lbqi;)Lbxu;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    :cond_7
    iget-object v1, p0, Lbxv;->e:Lbqi;

    .line 278
    .line 279
    if-eqz v1, :cond_8

    .line 280
    .line 281
    invoke-virtual {p1, v0}, Lbxu;->b(Lbxu;)Ljava/lang/Boolean;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    if-eqz v2, :cond_8

    .line 290
    .line 291
    iget-object v2, p1, Lbxu;->d:Llgq;

    .line 292
    .line 293
    iget-object v3, v0, Lbxu;->d:Llgq;

    .line 294
    .line 295
    invoke-static {v2, v3}, Lhie;->T(Ljava/util/List;Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    if-nez v2, :cond_8

    .line 307
    .line 308
    iget-object v2, p0, Lbxv;->b:Lboe;

    .line 309
    .line 310
    iget-object v0, v0, Lbxu;->b:Landroid/content/ComponentName;

    .line 311
    .line 312
    const-string v3, "componentName(...)"

    .line 313
    .line 314
    invoke-static {v0, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    invoke-interface {v2, v0, v1}, Lboe;->b(Landroid/content/ComponentName;Lbqi;)V

    .line 318
    .line 319
    .line 320
    :cond_8
    iput-object p1, p0, Lbxv;->a:Lbxu;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 321
    .line 322
    monitor-exit p0

    .line 323
    return-void

    .line 324
    :cond_9
    :goto_3
    monitor-exit p0

    .line 325
    return-void

    .line 326
    :catchall_0
    move-exception p1

    .line 327
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 328
    throw p1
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
.end method
