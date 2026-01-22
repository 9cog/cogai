.class public final Lgxr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrk;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final a:Llph;


# instance fields
.field private final b:Llgs;

.field private final c:Lgzc;

.field private final d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflh;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgxr;->a:Llph;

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

.method public constructor <init>(Lgzc;Lhdy;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2}, Lgwx;->b(Lgzc;Lhdy;)Llgs;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lgxr;->b:Llgs;

    .line 9
    .line 10
    iput-object p1, p0, Lgxr;->c:Lgzc;

    .line 11
    .line 12
    invoke-interface {p2}, Lhdy;->f()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lgvy;

    .line 17
    .line 18
    iget-boolean p1, p1, Lgvy;->d:Z

    .line 19
    .line 20
    iput-boolean p1, p0, Lgxr;->d:Z

    .line 21
    .line 22
    return-void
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
.method public final synthetic a(Lbqq;Lbqj;Ldyt;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lbrc;->d()Lbqu;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v1, v1, Lbqu;->b:Landroid/content/ComponentName;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2}, Lbrc;->d()Lbqu;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-object v2, v2, Lbqu;->b:Landroid/content/ComponentName;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget-object v3, v0, Lgxr;->c:Lgzc;

    .line 34
    .line 35
    invoke-virtual {v3, v1, v2}, Lgzc;->c(Ljava/lang/String;Ljava/lang/String;)Lj$/util/Optional;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-virtual {v3, v4}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Lmfp;

    .line 45
    .line 46
    const-string v7, "annotate"

    .line 47
    .line 48
    const-string v8, "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor"

    .line 49
    .line 50
    const-string v9, "MessageAggregatorSupervisor.java"

    .line 51
    .line 52
    if-nez v3, :cond_0

    .line 53
    .line 54
    sget-object v0, Lgxr;->a:Llph;

    .line 55
    .line 56
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Llpe;

    .line 61
    .line 62
    const/16 v3, 0x45

    .line 63
    .line 64
    invoke-interface {v0, v8, v7, v3, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Llpe;

    .line 69
    .line 70
    const-string v3, "[MessageAggregatorSupervisor] No rules match package %s, activity %s."

    .line 71
    .line 72
    invoke-interface {v0, v3, v1, v2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_0
    iget v2, v3, Lmfp;->b:I

    .line 77
    .line 78
    and-int/lit8 v5, v2, 0x20

    .line 79
    .line 80
    if-eqz v5, :cond_1

    .line 81
    .line 82
    iget-object v4, v3, Lmfp;->i:Ljava/lang/String;

    .line 83
    .line 84
    :cond_1
    move-object v10, v4

    .line 85
    and-int/lit16 v4, v2, 0x80

    .line 86
    .line 87
    if-eqz v4, :cond_2

    .line 88
    .line 89
    iget-boolean v4, v3, Lmfp;->k:Z

    .line 90
    .line 91
    if-eqz v4, :cond_2

    .line 92
    .line 93
    const/4 v13, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_2
    const/4 v13, 0x0

    .line 96
    :goto_0
    and-int/lit8 v4, v2, 0x40

    .line 97
    .line 98
    if-eqz v4, :cond_3

    .line 99
    .line 100
    iget-boolean v4, v3, Lmfp;->j:Z

    .line 101
    .line 102
    if-eqz v4, :cond_3

    .line 103
    .line 104
    const/4 v14, 0x1

    .line 105
    goto :goto_1

    .line 106
    :cond_3
    const/4 v14, 0x0

    .line 107
    :goto_1
    const/high16 v4, 0x10000

    .line 108
    .line 109
    and-int/2addr v2, v4

    .line 110
    if-eqz v2, :cond_4

    .line 111
    .line 112
    iget-boolean v2, v3, Lmfp;->r:Z

    .line 113
    .line 114
    if-eqz v2, :cond_4

    .line 115
    .line 116
    const/4 v4, 0x1

    .line 117
    goto :goto_2

    .line 118
    :cond_4
    const/4 v4, 0x0

    .line 119
    :goto_2
    iget-object v2, v0, Lgxr;->b:Llgs;

    .line 120
    .line 121
    invoke-virtual {v2, v1}, Llhp;->p(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-nez v2, :cond_5

    .line 126
    .line 127
    sget-object v0, Lgxr;->a:Llph;

    .line 128
    .line 129
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const/16 v2, 0x53

    .line 134
    .line 135
    invoke-interface {v0, v8, v7, v2, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Llpe;

    .line 140
    .line 141
    const-string v2, "MessageAggregatorSupervisor not evaluating event because package %s is not supported"

    .line 142
    .line 143
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :cond_5
    const-string v2, "MAS"

    .line 148
    .line 149
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    new-instance v2, Liru;

    .line 153
    .line 154
    invoke-direct {v2, v6}, Liru;-><init>(Lbqq;)V

    .line 155
    .line 156
    .line 157
    iget v5, v3, Lmfp;->b:I

    .line 158
    .line 159
    and-int/lit16 v5, v5, 0x200

    .line 160
    .line 161
    if-eqz v5, :cond_6

    .line 162
    .line 163
    const/4 v5, 0x1

    .line 164
    goto :goto_3

    .line 165
    :cond_6
    const/4 v5, 0x0

    .line 166
    :goto_3
    iget-object v15, v3, Lmfp;->l:Lmfr;

    .line 167
    .line 168
    if-nez v15, :cond_7

    .line 169
    .line 170
    sget-object v15, Lmfr;->a:Lmfr;

    .line 171
    .line 172
    :cond_7
    new-instance v11, Llhx;

    .line 173
    .line 174
    invoke-direct {v11}, Llhx;-><init>()V

    .line 175
    .line 176
    .line 177
    iget-object v12, v0, Lgxr;->b:Llgs;

    .line 178
    .line 179
    invoke-virtual {v12, v1}, Llgs;->a(Ljava/lang/Object;)Llgq;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    new-instance v12, Lgxk;

    .line 188
    .line 189
    invoke-direct {v12, v2}, Lgxk;-><init>(Liru;)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v1, v12}, Lj$/util/stream/Stream;->flatMap(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    new-instance v2, Lgxl;

    .line 197
    .line 198
    invoke-direct {v2, v5, v15}, Lgxl;-><init>(ZLmfr;)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-static {v11}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    new-instance v2, Lgxm;

    .line 209
    .line 210
    invoke-direct {v2, v11}, Lgxm;-><init>(Llhx;)V

    .line 211
    .line 212
    .line 213
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v11}, Llhx;->g()Llhz;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-virtual {v1}, Llgh;->w()Llgq;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-nez v2, :cond_28

    .line 229
    .line 230
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    new-instance v5, Lgxn;

    .line 235
    .line 236
    const/4 v11, 0x0

    .line 237
    invoke-direct {v5, v11}, Lgxn;-><init>(I)V

    .line 238
    .line 239
    .line 240
    invoke-interface {v2, v5}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    sget-object v5, Lled;->a:Lj$/util/stream/Collector;

    .line 245
    .line 246
    invoke-interface {v2, v5}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    check-cast v2, Llgq;

    .line 251
    .line 252
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    new-instance v5, Lgxn;

    .line 257
    .line 258
    const/4 v11, 0x2

    .line 259
    invoke-direct {v5, v11}, Lgxn;-><init>(I)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v1, v5}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    sget-object v5, Lled;->a:Lj$/util/stream/Collector;

    .line 267
    .line 268
    invoke-interface {v1, v5}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    check-cast v1, Llgq;

    .line 273
    .line 274
    invoke-virtual {v2}, Llgq;->isEmpty()Z

    .line 275
    .line 276
    .line 277
    move-result v5

    .line 278
    if-nez v5, :cond_b

    .line 279
    .line 280
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    if-eqz v5, :cond_b

    .line 285
    .line 286
    invoke-static/range {p1 .. p1}, Lgyo;->c(Lbqq;)Lgyo;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    invoke-static {v5}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    new-instance v12, Lgxo;

    .line 295
    .line 296
    const/4 v15, 0x0

    .line 297
    invoke-direct {v12, v15}, Lgxo;-><init>(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v5, v12}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    sget-object v12, Lgyn;->a:Lgyn;

    .line 305
    .line 306
    invoke-virtual {v5, v12}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    check-cast v5, Lgyn;

    .line 311
    .line 312
    iget-object v12, v5, Lgyn;->b:Llgq;

    .line 313
    .line 314
    invoke-virtual {v12}, Llgq;->isEmpty()Z

    .line 315
    .line 316
    .line 317
    move-result v15

    .line 318
    if-eqz v15, :cond_8

    .line 319
    .line 320
    invoke-virtual {v2}, Llgq;->isEmpty()Z

    .line 321
    .line 322
    .line 323
    move-result v12

    .line 324
    if-nez v12, :cond_9

    .line 325
    .line 326
    goto :goto_4

    .line 327
    :cond_8
    invoke-virtual {v2}, Llgq;->size()I

    .line 328
    .line 329
    .line 330
    move-result v15

    .line 331
    invoke-virtual {v12}, Llgq;->size()I

    .line 332
    .line 333
    .line 334
    move-result v12

    .line 335
    if-le v15, v12, :cond_9

    .line 336
    .line 337
    :goto_4
    const/4 v12, 0x1

    .line 338
    goto :goto_5

    .line 339
    :cond_9
    const/4 v12, 0x0

    .line 340
    :goto_5
    if-eqz v12, :cond_a

    .line 341
    .line 342
    sget-object v15, Lgxr;->a:Llph;

    .line 343
    .line 344
    invoke-virtual {v15}, Llpf;->l()Lloq;

    .line 345
    .line 346
    .line 347
    move-result-object v15

    .line 348
    const-string v11, "processZeroStateTurns"

    .line 349
    .line 350
    move-object/from16 v16, v7

    .line 351
    .line 352
    const/16 v7, 0x1ba

    .line 353
    .line 354
    invoke-interface {v15, v8, v11, v7, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    check-cast v7, Llpe;

    .line 359
    .line 360
    const-string v11, "Zero State New Message Received"

    .line 361
    .line 362
    invoke-interface {v7, v11}, Llpe;->s(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    goto :goto_6

    .line 366
    :cond_a
    move-object/from16 v16, v7

    .line 367
    .line 368
    :goto_6
    sget-object v7, Lgyo;->d:Ldyt;

    .line 369
    .line 370
    invoke-static {v2}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 371
    .line 372
    .line 373
    move-result-object v11

    .line 374
    iget-object v5, v5, Lgyn;->c:Ljava/lang/String;

    .line 375
    .line 376
    new-instance v15, Lgyn;

    .line 377
    .line 378
    invoke-direct {v15, v11, v5}, Lgyn;-><init>(Llgq;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    new-instance v5, Lgyo;

    .line 382
    .line 383
    invoke-direct {v5, v15}, Lgyo;-><init>(Lgyn;)V

    .line 384
    .line 385
    .line 386
    invoke-interface {v6, v7, v5}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 387
    .line 388
    .line 389
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 390
    .line 391
    .line 392
    move-result-object v5

    .line 393
    move-object/from16 v7, p2

    .line 394
    .line 395
    check-cast v7, Lbqx;

    .line 396
    .line 397
    move v11, v13

    .line 398
    move v15, v14

    .line 399
    iget-wide v13, v7, Lbqx;->b:J

    .line 400
    .line 401
    invoke-static {v13, v14}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 402
    .line 403
    .line 404
    move-result-object v7

    .line 405
    const/4 v13, 0x0

    .line 406
    invoke-static {v5, v7, v13, v13, v10}, Lgvp;->a(Lbrc;Lj$/time/Instant;ZZLjava/lang/String;)Lgvp;

    .line 407
    .line 408
    .line 409
    move-result-object v5

    .line 410
    new-instance v7, Lgvt;

    .line 411
    .line 412
    invoke-direct {v7, v5, v2, v12, v13}, Lgvt;-><init>(Lgvp;Llgq;ZZ)V

    .line 413
    .line 414
    .line 415
    sget-object v2, Lgvt;->d:Ldyt;

    .line 416
    .line 417
    invoke-interface {v6, v2, v7}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 418
    .line 419
    .line 420
    goto :goto_7

    .line 421
    :cond_b
    move-object/from16 v16, v7

    .line 422
    .line 423
    move v11, v13

    .line 424
    move v15, v14

    .line 425
    :goto_7
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 426
    .line 427
    .line 428
    move-result v2

    .line 429
    if-nez v2, :cond_28

    .line 430
    .line 431
    iget-boolean v0, v0, Lgxr;->d:Z

    .line 432
    .line 433
    invoke-static/range {p1 .. p1}, Lgyo;->b(Lbqq;)Lgyo;

    .line 434
    .line 435
    .line 436
    move-result-object v2

    .line 437
    invoke-static {v2}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    new-instance v5, Lgxo;

    .line 442
    .line 443
    const/4 v7, 0x0

    .line 444
    invoke-direct {v5, v7}, Lgxo;-><init>(I)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v2, v5}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    sget-object v5, Lgyn;->a:Lgyn;

    .line 452
    .line 453
    invoke-virtual {v2, v5}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    move-object v12, v2

    .line 458
    check-cast v12, Lgyn;

    .line 459
    .line 460
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    sget-object v5, Lgyo;->b:Ldyt;

    .line 465
    .line 466
    invoke-interface {v6, v2, v5}, Lbqq;->c(Lbrc;Ldyt;)Ldyw;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    check-cast v2, Lgyo;

    .line 471
    .line 472
    invoke-static {v2}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    new-instance v5, Lgxo;

    .line 477
    .line 478
    invoke-direct {v5, v7}, Lgxo;-><init>(I)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v2, v5}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    sget-object v5, Lgyn;->a:Lgyn;

    .line 486
    .line 487
    invoke-virtual {v2, v5}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v2

    .line 491
    move-object v13, v2

    .line 492
    check-cast v13, Lgyn;

    .line 493
    .line 494
    invoke-static/range {p1 .. p1}, Lgyo;->a(Lbqq;)Lgyo;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    invoke-static {v2}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 499
    .line 500
    .line 501
    move-result-object v2

    .line 502
    new-instance v5, Lgxo;

    .line 503
    .line 504
    invoke-direct {v5, v7}, Lgxo;-><init>(I)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v2, v5}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 508
    .line 509
    .line 510
    move-result-object v2

    .line 511
    sget-object v5, Lgyn;->a:Lgyn;

    .line 512
    .line 513
    invoke-virtual {v2, v5}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    move-object v14, v2

    .line 518
    check-cast v14, Lgyn;

    .line 519
    .line 520
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    sget-object v5, Lgyo;->e:Ldyt;

    .line 525
    .line 526
    invoke-interface {v6, v2, v5}, Lbqq;->c(Lbrc;Ldyt;)Ldyw;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    check-cast v2, Lgyo;

    .line 531
    .line 532
    invoke-static {v2}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 533
    .line 534
    .line 535
    move-result-object v2

    .line 536
    new-instance v5, Lgxo;

    .line 537
    .line 538
    invoke-direct {v5, v7}, Lgxo;-><init>(I)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v2, v5}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    sget-object v5, Lgyn;->a:Lgyn;

    .line 546
    .line 547
    invoke-virtual {v2, v5}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    move-object v7, v2

    .line 552
    check-cast v7, Lgyn;

    .line 553
    .line 554
    iget-boolean v2, v3, Lmfp;->w:Z

    .line 555
    .line 556
    if-eqz v2, :cond_c

    .line 557
    .line 558
    if-eqz v0, :cond_c

    .line 559
    .line 560
    const/4 v5, 0x1

    .line 561
    goto :goto_8

    .line 562
    :cond_c
    const/4 v5, 0x0

    .line 563
    :goto_8
    iget v0, v3, Lmfp;->b:I

    .line 564
    .line 565
    const/high16 v2, 0x80000

    .line 566
    .line 567
    and-int/2addr v0, v2

    .line 568
    const-string v2, "processAllMessageTurns"

    .line 569
    .line 570
    if-eqz v0, :cond_18

    .line 571
    .line 572
    invoke-virtual {v1}, Llgq;->size()I

    .line 573
    .line 574
    .line 575
    move-result v0

    .line 576
    move-object/from16 v17, v10

    .line 577
    .line 578
    const/4 v10, 0x1

    .line 579
    if-le v0, v10, :cond_17

    .line 580
    .line 581
    sget-object v0, Lgxr;->a:Llph;

    .line 582
    .line 583
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 584
    .line 585
    .line 586
    move-result-object v0

    .line 587
    const/16 v10, 0xc3

    .line 588
    .line 589
    invoke-interface {v0, v8, v2, v10, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    check-cast v0, Llpe;

    .line 594
    .line 595
    const-string v10, "[MessageAggregatorSupervisor] Using Alignment algorithm for message turns"

    .line 596
    .line 597
    invoke-interface {v0, v10}, Llpe;->s(Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 601
    .line 602
    .line 603
    move-result v0

    .line 604
    move/from16 v19, v11

    .line 605
    .line 606
    const/high16 v6, -0x80000000

    .line 607
    .line 608
    const/4 v10, 0x0

    .line 609
    const v11, 0x7fffffff

    .line 610
    .line 611
    .line 612
    :goto_9
    if-ge v10, v0, :cond_f

    .line 613
    .line 614
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v20

    .line 618
    move/from16 v21, v0

    .line 619
    .line 620
    move-object/from16 v0, v20

    .line 621
    .line 622
    check-cast v0, Lgvs;

    .line 623
    .line 624
    move-object/from16 v20, v13

    .line 625
    .line 626
    iget v13, v0, Lgvs;->g:I

    .line 627
    .line 628
    move-object/from16 v22, v7

    .line 629
    .line 630
    const/high16 v7, -0x80000000

    .line 631
    .line 632
    if-eq v13, v7, :cond_d

    .line 633
    .line 634
    invoke-static {v13, v11}, Ljava/lang/Math;->min(II)I

    .line 635
    .line 636
    .line 637
    move-result v11

    .line 638
    :cond_d
    iget v0, v0, Lgvs;->h:I

    .line 639
    .line 640
    const v13, 0x7fffffff

    .line 641
    .line 642
    .line 643
    if-eq v0, v13, :cond_e

    .line 644
    .line 645
    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    .line 646
    .line 647
    .line 648
    move-result v6

    .line 649
    :cond_e
    add-int/lit8 v10, v10, 0x1

    .line 650
    .line 651
    move-object/from16 v13, v20

    .line 652
    .line 653
    move/from16 v0, v21

    .line 654
    .line 655
    move-object/from16 v7, v22

    .line 656
    .line 657
    goto :goto_9

    .line 658
    :cond_f
    move-object/from16 v22, v7

    .line 659
    .line 660
    move-object/from16 v20, v13

    .line 661
    .line 662
    sget-object v0, Lgxr;->a:Llph;

    .line 663
    .line 664
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 665
    .line 666
    .line 667
    move-result-object v7

    .line 668
    const/16 v10, 0xd4

    .line 669
    .line 670
    invoke-interface {v7, v8, v2, v10, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 671
    .line 672
    .line 673
    move-result-object v7

    .line 674
    check-cast v7, Llpe;

    .line 675
    .line 676
    const-string v10, "[MessageAggregatorSupervisor] MinLeft = %d, maxRight = %d"

    .line 677
    .line 678
    invoke-interface {v7, v10, v11, v6}, Llpe;->x(Ljava/lang/String;II)V

    .line 679
    .line 680
    .line 681
    iget v7, v3, Lmfp;->b:I

    .line 682
    .line 683
    const/high16 v10, 0x100000

    .line 684
    .line 685
    and-int/2addr v7, v10

    .line 686
    if-eqz v7, :cond_10

    .line 687
    .line 688
    iget-boolean v3, v3, Lmfp;->v:Z

    .line 689
    .line 690
    if-eqz v3, :cond_10

    .line 691
    .line 692
    const/4 v3, 0x1

    .line 693
    goto :goto_a

    .line 694
    :cond_10
    const/4 v3, 0x0

    .line 695
    :goto_a
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 696
    .line 697
    .line 698
    move-result-object v7

    .line 699
    invoke-static {v7}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    .line 700
    .line 701
    .line 702
    move-result v7

    .line 703
    const/4 v10, 0x1

    .line 704
    if-ne v7, v10, :cond_11

    .line 705
    .line 706
    if-eqz v3, :cond_11

    .line 707
    .line 708
    const/4 v3, 0x1

    .line 709
    goto :goto_b

    .line 710
    :cond_11
    const/4 v3, 0x0

    .line 711
    :goto_b
    if-eqz v3, :cond_12

    .line 712
    .line 713
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 714
    .line 715
    .line 716
    move-result-object v0

    .line 717
    const/16 v7, 0xda

    .line 718
    .line 719
    invoke-interface {v0, v8, v2, v7, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    check-cast v0, Llpe;

    .line 724
    .line 725
    const-string v7, "[MessageAggregatorSupervisor] Switching to RTL Mode"

    .line 726
    .line 727
    invoke-interface {v0, v7}, Llpe;->s(Ljava/lang/String;)V

    .line 728
    .line 729
    .line 730
    :cond_12
    new-instance v0, Ljava/util/ArrayList;

    .line 731
    .line 732
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 733
    .line 734
    .line 735
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 736
    .line 737
    .line 738
    move-result v7

    .line 739
    const/4 v10, 0x0

    .line 740
    :goto_c
    if-ge v10, v7, :cond_16

    .line 741
    .line 742
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v13

    .line 746
    check-cast v13, Lgvs;

    .line 747
    .line 748
    move/from16 p0, v7

    .line 749
    .line 750
    iget-boolean v7, v13, Lgvs;->e:Z

    .line 751
    .line 752
    sget-object v18, Lgxr;->a:Llph;

    .line 753
    .line 754
    move/from16 v21, v7

    .line 755
    .line 756
    invoke-virtual/range {v18 .. v18}, Llpf;->m()Lloq;

    .line 757
    .line 758
    .line 759
    move-result-object v7

    .line 760
    move-object/from16 v23, v14

    .line 761
    .line 762
    const/16 v14, 0xe0

    .line 763
    .line 764
    invoke-interface {v7, v8, v2, v14, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 765
    .line 766
    .line 767
    move-result-object v7

    .line 768
    check-cast v7, Llpe;

    .line 769
    .line 770
    iget-boolean v14, v13, Lgvs;->e:Z

    .line 771
    .line 772
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 773
    .line 774
    .line 775
    move-result-object v14

    .line 776
    move-object/from16 v24, v1

    .line 777
    .line 778
    const-string v1, "[MessageAggregatorSupervisor][Reported: %s]"

    .line 779
    .line 780
    invoke-interface {v7, v1, v14}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 781
    .line 782
    .line 783
    iget v1, v13, Lgvs;->g:I

    .line 784
    .line 785
    if-ne v1, v11, :cond_13

    .line 786
    .line 787
    iget v7, v13, Lgvs;->h:I

    .line 788
    .line 789
    if-eq v7, v6, :cond_13

    .line 790
    .line 791
    const/4 v1, 0x0

    .line 792
    goto :goto_d

    .line 793
    :cond_13
    iget v7, v13, Lgvs;->h:I

    .line 794
    .line 795
    if-ne v7, v6, :cond_14

    .line 796
    .line 797
    if-eq v1, v11, :cond_14

    .line 798
    .line 799
    const/4 v1, 0x1

    .line 800
    goto :goto_d

    .line 801
    :cond_14
    move/from16 v1, v21

    .line 802
    .line 803
    :goto_d
    const-string v7, "[MessageAggregatorSupervisor][Updated: ] %s"

    .line 804
    .line 805
    if-eqz v3, :cond_15

    .line 806
    .line 807
    xor-int/lit8 v1, v1, 0x1

    .line 808
    .line 809
    invoke-virtual {v13, v1}, Lgvs;->a(Z)Lgvs;

    .line 810
    .line 811
    .line 812
    move-result-object v13

    .line 813
    invoke-interface {v0, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 814
    .line 815
    .line 816
    invoke-virtual/range {v18 .. v18}, Llpf;->m()Lloq;

    .line 817
    .line 818
    .line 819
    move-result-object v13

    .line 820
    const/16 v14, 0xec

    .line 821
    .line 822
    invoke-interface {v13, v8, v2, v14, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 823
    .line 824
    .line 825
    move-result-object v13

    .line 826
    check-cast v13, Llpe;

    .line 827
    .line 828
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 829
    .line 830
    .line 831
    move-result-object v1

    .line 832
    invoke-interface {v13, v7, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 833
    .line 834
    .line 835
    goto :goto_e

    .line 836
    :cond_15
    invoke-virtual {v13, v1}, Lgvs;->a(Z)Lgvs;

    .line 837
    .line 838
    .line 839
    move-result-object v13

    .line 840
    invoke-interface {v0, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 841
    .line 842
    .line 843
    invoke-virtual/range {v18 .. v18}, Llpf;->m()Lloq;

    .line 844
    .line 845
    .line 846
    move-result-object v13

    .line 847
    const/16 v14, 0xef

    .line 848
    .line 849
    invoke-interface {v13, v8, v2, v14, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 850
    .line 851
    .line 852
    move-result-object v13

    .line 853
    check-cast v13, Llpe;

    .line 854
    .line 855
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 856
    .line 857
    .line 858
    move-result-object v1

    .line 859
    invoke-interface {v13, v7, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 860
    .line 861
    .line 862
    :goto_e
    add-int/lit8 v10, v10, 0x1

    .line 863
    .line 864
    move/from16 v7, p0

    .line 865
    .line 866
    move-object/from16 v14, v23

    .line 867
    .line 868
    move-object/from16 v1, v24

    .line 869
    .line 870
    goto/16 :goto_c

    .line 871
    .line 872
    :cond_16
    move-object/from16 v23, v14

    .line 873
    .line 874
    invoke-static {v0}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 875
    .line 876
    .line 877
    move-result-object v0

    .line 878
    iget-object v1, v12, Lgyn;->b:Llgq;

    .line 879
    .line 880
    move-object v6, v2

    .line 881
    move-object/from16 v2, p1

    .line 882
    .line 883
    move v3, v15

    .line 884
    invoke-static/range {v0 .. v5}, Lgyl;->e(Llgq;Llgq;Lbqq;ZZZ)Llgq;

    .line 885
    .line 886
    .line 887
    move-result-object v0

    .line 888
    goto :goto_10

    .line 889
    :cond_17
    move-object/from16 v24, v1

    .line 890
    .line 891
    move-object v6, v2

    .line 892
    move-object/from16 v22, v7

    .line 893
    .line 894
    goto :goto_f

    .line 895
    :cond_18
    move-object/from16 v24, v1

    .line 896
    .line 897
    move-object v6, v2

    .line 898
    move-object/from16 v22, v7

    .line 899
    .line 900
    move-object/from16 v17, v10

    .line 901
    .line 902
    :goto_f
    move/from16 v19, v11

    .line 903
    .line 904
    move-object/from16 v20, v13

    .line 905
    .line 906
    move-object/from16 v23, v14

    .line 907
    .line 908
    iget-object v1, v12, Lgyn;->b:Llgq;

    .line 909
    .line 910
    move-object/from16 v0, v24

    .line 911
    .line 912
    move-object/from16 v2, p1

    .line 913
    .line 914
    move v3, v15

    .line 915
    invoke-static/range {v0 .. v5}, Lgyl;->e(Llgq;Llgq;Lbqq;ZZZ)Llgq;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    :goto_10
    if-eqz v0, :cond_27

    .line 920
    .line 921
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 922
    .line 923
    .line 924
    move-result v1

    .line 925
    if-eqz v1, :cond_19

    .line 926
    .line 927
    goto/16 :goto_17

    .line 928
    .line 929
    :cond_19
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 930
    .line 931
    .line 932
    move-result-object v1

    .line 933
    invoke-interface {v1}, Lbrc;->k()Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v1

    .line 937
    new-instance v2, Lgyn;

    .line 938
    .line 939
    invoke-direct {v2, v0, v1}, Lgyn;-><init>(Llgq;Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    invoke-virtual {v2, v12}, Lgyn;->a(Lgyn;)Z

    .line 943
    .line 944
    .line 945
    move-result v1

    .line 946
    if-eqz v1, :cond_1a

    .line 947
    .line 948
    sget-object v0, Lgxr;->a:Llph;

    .line 949
    .line 950
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 951
    .line 952
    .line 953
    move-result-object v0

    .line 954
    const/16 v1, 0x10e

    .line 955
    .line 956
    invoke-interface {v0, v8, v6, v1, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 957
    .line 958
    .line 959
    move-result-object v0

    .line 960
    check-cast v0, Llpe;

    .line 961
    .line 962
    const-string v1, "[MessageAggregatorSupervisor] Identical MessageState captured."

    .line 963
    .line 964
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 965
    .line 966
    .line 967
    goto/16 :goto_18

    .line 968
    .line 969
    :cond_1a
    move-object/from16 v1, v23

    .line 970
    .line 971
    iget-object v3, v1, Lgyn;->b:Llgq;

    .line 972
    .line 973
    invoke-static {v3}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 974
    .line 975
    .line 976
    move-result-object v3

    .line 977
    new-instance v4, Lgxp;

    .line 978
    .line 979
    invoke-direct {v4}, Lgxp;-><init>()V

    .line 980
    .line 981
    .line 982
    invoke-static {v4}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 983
    .line 984
    .line 985
    move-result-object v4

    .line 986
    invoke-interface {v3, v4}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    move-result-object v3

    .line 990
    check-cast v3, Ljava/util/List;

    .line 991
    .line 992
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 993
    .line 994
    .line 995
    move-result v4

    .line 996
    if-eqz v4, :cond_1c

    .line 997
    .line 998
    :cond_1b
    const/4 v4, 0x0

    .line 999
    const/4 v7, 0x1

    .line 1000
    goto/16 :goto_12

    .line 1001
    .line 1002
    :cond_1c
    invoke-static {v0}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v4

    .line 1006
    check-cast v4, Lgvs;

    .line 1007
    .line 1008
    invoke-static {v3}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v5

    .line 1012
    check-cast v5, Lgvs;

    .line 1013
    .line 1014
    invoke-static {v3}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v7

    .line 1018
    new-instance v10, Lgxi;

    .line 1019
    .line 1020
    move v12, v15

    .line 1021
    const/4 v11, 0x1

    .line 1022
    invoke-direct {v10, v4, v12, v11}, Lgxi;-><init>(Lgvs;ZI)V

    .line 1023
    .line 1024
    .line 1025
    invoke-interface {v7, v10}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 1026
    .line 1027
    .line 1028
    move-result v7

    .line 1029
    if-eqz v7, :cond_1f

    .line 1030
    .line 1031
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1032
    .line 1033
    .line 1034
    move-result v7

    .line 1035
    add-int/lit8 v7, v7, -0x1

    .line 1036
    .line 1037
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1038
    .line 1039
    .line 1040
    move-result v10

    .line 1041
    invoke-static {v7, v10}, Ljava/lang/Math;->min(II)I

    .line 1042
    .line 1043
    .line 1044
    move-result v7

    .line 1045
    if-lez v7, :cond_1d

    .line 1046
    .line 1047
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1048
    .line 1049
    .line 1050
    move-result v10

    .line 1051
    sub-int/2addr v10, v7

    .line 1052
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1053
    .line 1054
    .line 1055
    move-result v11

    .line 1056
    invoke-interface {v3, v10, v11}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v10

    .line 1060
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1061
    .line 1062
    .line 1063
    move-result v11

    .line 1064
    add-int/lit8 v11, v11, -0x1

    .line 1065
    .line 1066
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1067
    .line 1068
    .line 1069
    move-result v13

    .line 1070
    add-int/lit8 v13, v13, -0x1

    .line 1071
    .line 1072
    sub-int/2addr v11, v7

    .line 1073
    invoke-interface {v0, v11, v13}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v7

    .line 1077
    invoke-static {v10, v7, v12}, Lgwx;->c(Ljava/util/List;Ljava/util/List;Z)Z

    .line 1078
    .line 1079
    .line 1080
    move-result v7

    .line 1081
    if-eqz v7, :cond_1d

    .line 1082
    .line 1083
    const/4 v7, 0x1

    .line 1084
    goto :goto_11

    .line 1085
    :cond_1d
    const/4 v7, 0x0

    .line 1086
    :goto_11
    if-nez v7, :cond_1e

    .line 1087
    .line 1088
    invoke-virtual {v4, v5, v12}, Lgvs;->f(Lgvs;Z)Z

    .line 1089
    .line 1090
    .line 1091
    move-result v4

    .line 1092
    if-nez v4, :cond_1e

    .line 1093
    .line 1094
    const/4 v4, 0x1

    .line 1095
    goto :goto_12

    .line 1096
    :cond_1e
    const/4 v4, 0x0

    .line 1097
    goto :goto_12

    .line 1098
    :cond_1f
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v4

    .line 1102
    new-instance v7, Lgxi;

    .line 1103
    .line 1104
    const/4 v10, 0x0

    .line 1105
    invoke-direct {v7, v5, v12, v10}, Lgxi;-><init>(Lgvs;ZI)V

    .line 1106
    .line 1107
    .line 1108
    invoke-interface {v4, v7}, Lj$/util/stream/Stream;->noneMatch(Ljava/util/function/Predicate;)Z

    .line 1109
    .line 1110
    .line 1111
    move-result v4

    .line 1112
    if-eqz v4, :cond_1b

    .line 1113
    .line 1114
    const/4 v4, 0x1

    .line 1115
    const/4 v7, 0x0

    .line 1116
    :goto_12
    new-instance v5, Lgyq;

    .line 1117
    .line 1118
    invoke-direct {v5, v7, v4}, Lgyq;-><init>(ZZ)V

    .line 1119
    .line 1120
    .line 1121
    iget-boolean v4, v5, Lgyq;->a:Z

    .line 1122
    .line 1123
    iget-boolean v5, v5, Lgyq;->b:Z

    .line 1124
    .line 1125
    sget-object v7, Lgxr;->a:Llph;

    .line 1126
    .line 1127
    invoke-virtual {v7}, Llpf;->l()Lloq;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v10

    .line 1131
    const/16 v11, 0x11c

    .line 1132
    .line 1133
    invoke-interface {v10, v8, v6, v11, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v10

    .line 1137
    check-cast v10, Llpe;

    .line 1138
    .line 1139
    const-string v11, "[MessageAggregatorSupervisor] isScroll %s, hasNewMessage %s"

    .line 1140
    .line 1141
    invoke-interface {v10, v11, v5, v4}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 1142
    .line 1143
    .line 1144
    new-instance v10, Lgxq;

    .line 1145
    .line 1146
    invoke-direct {v10}, Lgxq;-><init>()V

    .line 1147
    .line 1148
    .line 1149
    invoke-static {v0, v10}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 1150
    .line 1151
    .line 1152
    if-eqz v4, :cond_20

    .line 1153
    .line 1154
    invoke-interface {v3}, Ljava/util/List;->clear()V

    .line 1155
    .line 1156
    .line 1157
    invoke-interface {v3, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1158
    .line 1159
    .line 1160
    :cond_20
    iget-object v10, v2, Lgyn;->b:Llgq;

    .line 1161
    .line 1162
    invoke-static {v10}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v10

    .line 1166
    new-instance v11, Lgyf;

    .line 1167
    .line 1168
    const/4 v12, 0x0

    .line 1169
    invoke-direct {v11, v12}, Lgyf;-><init>(I)V

    .line 1170
    .line 1171
    .line 1172
    invoke-interface {v10, v11}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v10

    .line 1176
    new-instance v11, Lgyc;

    .line 1177
    .line 1178
    const/4 v12, 0x4

    .line 1179
    invoke-direct {v11, v12}, Lgyc;-><init>(I)V

    .line 1180
    .line 1181
    .line 1182
    invoke-interface {v10, v11}, Lj$/util/stream/Stream;->sorted(Ljava/util/Comparator;)Lj$/util/stream/Stream;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v10

    .line 1186
    new-instance v11, Lgyg;

    .line 1187
    .line 1188
    invoke-direct {v11}, Lgyg;-><init>()V

    .line 1189
    .line 1190
    .line 1191
    invoke-static {v11}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v11

    .line 1195
    invoke-interface {v10, v11}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v10

    .line 1199
    check-cast v10, Ljava/util/ArrayList;

    .line 1200
    .line 1201
    iget-object v11, v2, Lgyn;->b:Llgq;

    .line 1202
    .line 1203
    invoke-static {v11}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v11

    .line 1207
    new-instance v12, Lgyf;

    .line 1208
    .line 1209
    const/4 v13, 0x1

    .line 1210
    invoke-direct {v12, v13}, Lgyf;-><init>(I)V

    .line 1211
    .line 1212
    .line 1213
    invoke-interface {v11, v12}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v11

    .line 1217
    new-instance v12, Lgyc;

    .line 1218
    .line 1219
    invoke-direct {v12, v13}, Lgyc;-><init>(I)V

    .line 1220
    .line 1221
    .line 1222
    invoke-interface {v11, v12}, Lj$/util/stream/Stream;->sorted(Ljava/util/Comparator;)Lj$/util/stream/Stream;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v11

    .line 1226
    new-instance v12, Lgyg;

    .line 1227
    .line 1228
    invoke-direct {v12}, Lgyg;-><init>()V

    .line 1229
    .line 1230
    .line 1231
    invoke-static {v12}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v12

    .line 1235
    invoke-interface {v11, v12}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v11

    .line 1239
    check-cast v11, Ljava/util/ArrayList;

    .line 1240
    .line 1241
    move-object/from16 v12, v22

    .line 1242
    .line 1243
    iget-object v13, v12, Lgyn;->b:Llgq;

    .line 1244
    .line 1245
    invoke-static {v10, v11, v13}, Lgyl;->d(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Llgq;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v13

    .line 1249
    if-nez v5, :cond_21

    .line 1250
    .line 1251
    move-object/from16 v14, v20

    .line 1252
    .line 1253
    iget-object v15, v14, Lgyn;->b:Llgq;

    .line 1254
    .line 1255
    invoke-static {v10, v11, v15}, Lgyl;->d(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Llgq;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v10

    .line 1259
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 1260
    .line 1261
    .line 1262
    move-result-object v11

    .line 1263
    invoke-interface {v11}, Lbrc;->k()Ljava/lang/String;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v11

    .line 1267
    new-instance v15, Lgyn;

    .line 1268
    .line 1269
    invoke-direct {v15, v10, v11}, Lgyn;-><init>(Llgq;Ljava/lang/String;)V

    .line 1270
    .line 1271
    .line 1272
    invoke-virtual {v15, v14}, Lgyn;->a(Lgyn;)Z

    .line 1273
    .line 1274
    .line 1275
    move-result v11

    .line 1276
    if-nez v11, :cond_21

    .line 1277
    .line 1278
    sget-object v11, Lgyo;->b:Ldyt;

    .line 1279
    .line 1280
    new-instance v14, Lgyo;

    .line 1281
    .line 1282
    invoke-direct {v14, v15}, Lgyo;-><init>(Lgyn;)V

    .line 1283
    .line 1284
    .line 1285
    move-object/from16 v15, p1

    .line 1286
    .line 1287
    invoke-interface {v15, v11, v14}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 1288
    .line 1289
    .line 1290
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v11

    .line 1294
    move-object/from16 v14, p2

    .line 1295
    .line 1296
    check-cast v14, Lbqx;

    .line 1297
    .line 1298
    move-object/from16 p0, v0

    .line 1299
    .line 1300
    move-object/from16 v23, v1

    .line 1301
    .line 1302
    iget-wide v0, v14, Lbqx;->b:J

    .line 1303
    .line 1304
    invoke-static {v0, v1}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v0

    .line 1308
    move-object/from16 v22, v12

    .line 1309
    .line 1310
    move-object/from16 v14, v17

    .line 1311
    .line 1312
    move/from16 v12, v19

    .line 1313
    .line 1314
    const/4 v1, 0x0

    .line 1315
    invoke-static {v11, v0, v12, v1, v14}, Lgvp;->a(Lbrc;Lj$/time/Instant;ZZLjava/lang/String;)Lgvp;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v0

    .line 1319
    new-instance v11, Lgvt;

    .line 1320
    .line 1321
    invoke-direct {v11, v0, v10, v4, v1}, Lgvt;-><init>(Lgvp;Llgq;ZZ)V

    .line 1322
    .line 1323
    .line 1324
    sget-object v0, Lgvt;->b:Ldyt;

    .line 1325
    .line 1326
    invoke-interface {v15, v0, v11}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 1327
    .line 1328
    .line 1329
    sget-object v0, Lgvt;->b:Ldyt;

    .line 1330
    .line 1331
    invoke-interface {v15, v0, v11}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 1332
    .line 1333
    .line 1334
    goto :goto_13

    .line 1335
    :cond_21
    move-object/from16 v15, p1

    .line 1336
    .line 1337
    move-object/from16 p0, v0

    .line 1338
    .line 1339
    move-object/from16 v23, v1

    .line 1340
    .line 1341
    move-object/from16 v22, v12

    .line 1342
    .line 1343
    move-object/from16 v14, v17

    .line 1344
    .line 1345
    move/from16 v12, v19

    .line 1346
    .line 1347
    const/4 v1, 0x0

    .line 1348
    :goto_13
    invoke-static {v3}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v0

    .line 1352
    if-eqz v12, :cond_25

    .line 1353
    .line 1354
    invoke-static {v13}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v3

    .line 1358
    new-instance v10, Lgxo;

    .line 1359
    .line 1360
    const/4 v11, 0x1

    .line 1361
    invoke-direct {v10, v11}, Lgxo;-><init>(I)V

    .line 1362
    .line 1363
    .line 1364
    invoke-interface {v3, v10}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v3

    .line 1368
    invoke-interface {v3}, Lj$/util/stream/Stream;->distinct()Lj$/util/stream/Stream;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v3

    .line 1372
    new-instance v10, Lgxp;

    .line 1373
    .line 1374
    invoke-direct {v10}, Lgxp;-><init>()V

    .line 1375
    .line 1376
    .line 1377
    invoke-static {v10}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v10

    .line 1381
    invoke-interface {v3, v10}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v3

    .line 1385
    check-cast v3, Ljava/util/List;

    .line 1386
    .line 1387
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1388
    .line 1389
    .line 1390
    move-result v10

    .line 1391
    const/4 v11, 0x2

    .line 1392
    if-gt v10, v11, :cond_22

    .line 1393
    .line 1394
    invoke-static {v3}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v10

    .line 1398
    new-instance v11, Lgxn;

    .line 1399
    .line 1400
    const/4 v1, 0x1

    .line 1401
    invoke-direct {v11, v1}, Lgxn;-><init>(I)V

    .line 1402
    .line 1403
    .line 1404
    invoke-interface {v10, v11}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v1

    .line 1408
    invoke-interface {v1}, Lj$/util/stream/Stream;->count()J

    .line 1409
    .line 1410
    .line 1411
    move-result-wide v10

    .line 1412
    const-wide/16 v17, 0x1

    .line 1413
    .line 1414
    cmp-long v1, v10, v17

    .line 1415
    .line 1416
    if-nez v1, :cond_22

    .line 1417
    .line 1418
    const/4 v11, 0x1

    .line 1419
    goto :goto_14

    .line 1420
    :cond_22
    const/4 v11, 0x0

    .line 1421
    :goto_14
    new-instance v1, Lgxb;

    .line 1422
    .line 1423
    invoke-direct {v1}, Lgxb;-><init>()V

    .line 1424
    .line 1425
    .line 1426
    invoke-virtual {v1, v11}, Lgxb;->b(Z)V

    .line 1427
    .line 1428
    .line 1429
    if-eqz v11, :cond_23

    .line 1430
    .line 1431
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1432
    .line 1433
    .line 1434
    move-result v3

    .line 1435
    const/4 v10, 0x1

    .line 1436
    if-ne v3, v10, :cond_23

    .line 1437
    .line 1438
    move v11, v10

    .line 1439
    goto :goto_15

    .line 1440
    :cond_23
    const/4 v11, 0x0

    .line 1441
    :goto_15
    invoke-virtual {v1, v11}, Lgxb;->c(Z)V

    .line 1442
    .line 1443
    .line 1444
    invoke-virtual {v1}, Lgxb;->a()Lgxc;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v1

    .line 1448
    iget-boolean v3, v1, Lgxc;->a:Z

    .line 1449
    .line 1450
    xor-int/lit8 v10, v3, 0x1

    .line 1451
    .line 1452
    if-nez v3, :cond_24

    .line 1453
    .line 1454
    invoke-virtual {v7}, Llpf;->l()Lloq;

    .line 1455
    .line 1456
    .line 1457
    move-result-object v3

    .line 1458
    const/16 v11, 0x15c

    .line 1459
    .line 1460
    invoke-interface {v3, v8, v6, v11, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1461
    .line 1462
    .line 1463
    move-result-object v3

    .line 1464
    check-cast v3, Llpe;

    .line 1465
    .line 1466
    const-string v6, "[MessageAggregatorSupervisor]  In a Group Conversation"

    .line 1467
    .line 1468
    invoke-interface {v3, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 1469
    .line 1470
    .line 1471
    :cond_24
    iget-boolean v1, v1, Lgxc;->b:Z

    .line 1472
    .line 1473
    if-eqz v1, :cond_26

    .line 1474
    .line 1475
    const/4 v12, 0x0

    .line 1476
    goto :goto_16

    .line 1477
    :cond_25
    const/4 v10, 0x0

    .line 1478
    :cond_26
    :goto_16
    sget-object v1, Lgyo;->a:Ldyt;

    .line 1479
    .line 1480
    new-instance v3, Lgyo;

    .line 1481
    .line 1482
    invoke-direct {v3, v2}, Lgyo;-><init>(Lgyn;)V

    .line 1483
    .line 1484
    .line 1485
    invoke-interface {v15, v1, v3}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 1486
    .line 1487
    .line 1488
    sget-object v1, Lgyo;->c:Ldyt;

    .line 1489
    .line 1490
    invoke-static {v0}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v2

    .line 1494
    move-object/from16 v3, v23

    .line 1495
    .line 1496
    iget-object v3, v3, Lgyn;->c:Ljava/lang/String;

    .line 1497
    .line 1498
    new-instance v6, Lgyn;

    .line 1499
    .line 1500
    invoke-direct {v6, v2, v3}, Lgyn;-><init>(Llgq;Ljava/lang/String;)V

    .line 1501
    .line 1502
    .line 1503
    new-instance v2, Lgyo;

    .line 1504
    .line 1505
    invoke-direct {v2, v6}, Lgyo;-><init>(Lgyn;)V

    .line 1506
    .line 1507
    .line 1508
    invoke-interface {v15, v1, v2}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 1509
    .line 1510
    .line 1511
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v1

    .line 1515
    move-object/from16 v2, p2

    .line 1516
    .line 1517
    check-cast v2, Lbqx;

    .line 1518
    .line 1519
    move-object/from16 p3, v8

    .line 1520
    .line 1521
    move-object v3, v9

    .line 1522
    iget-wide v8, v2, Lbqx;->b:J

    .line 1523
    .line 1524
    invoke-static {v8, v9}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 1525
    .line 1526
    .line 1527
    move-result-object v6

    .line 1528
    invoke-static {v1, v6, v12, v10, v14}, Lgvp;->a(Lbrc;Lj$/time/Instant;ZZLjava/lang/String;)Lgvp;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v1

    .line 1532
    new-instance v6, Lgvt;

    .line 1533
    .line 1534
    move-object/from16 v8, p0

    .line 1535
    .line 1536
    invoke-direct {v6, v1, v8, v4, v5}, Lgvt;-><init>(Lgvp;Llgq;ZZ)V

    .line 1537
    .line 1538
    .line 1539
    sget-object v1, Lgvt;->a:Ldyt;

    .line 1540
    .line 1541
    invoke-interface {v15, v1, v6}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 1542
    .line 1543
    .line 1544
    move-object/from16 v1, v22

    .line 1545
    .line 1546
    iget-object v1, v1, Lgyn;->c:Ljava/lang/String;

    .line 1547
    .line 1548
    sget-object v6, Lgyo;->e:Ldyt;

    .line 1549
    .line 1550
    new-instance v8, Lgyn;

    .line 1551
    .line 1552
    invoke-direct {v8, v13, v1}, Lgyn;-><init>(Llgq;Ljava/lang/String;)V

    .line 1553
    .line 1554
    .line 1555
    new-instance v1, Lgyo;

    .line 1556
    .line 1557
    invoke-direct {v1, v8}, Lgyo;-><init>(Lgyn;)V

    .line 1558
    .line 1559
    .line 1560
    invoke-interface {v15, v6, v1}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 1561
    .line 1562
    .line 1563
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 1564
    .line 1565
    .line 1566
    move-result-object v1

    .line 1567
    iget-wide v8, v2, Lbqx;->b:J

    .line 1568
    .line 1569
    invoke-static {v8, v9}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 1570
    .line 1571
    .line 1572
    move-result-object v6

    .line 1573
    invoke-static {v1, v6, v12, v10, v14}, Lgvp;->a(Lbrc;Lj$/time/Instant;ZZLjava/lang/String;)Lgvp;

    .line 1574
    .line 1575
    .line 1576
    move-result-object v1

    .line 1577
    new-instance v6, Lgvt;

    .line 1578
    .line 1579
    invoke-direct {v6, v1, v13, v4, v5}, Lgvt;-><init>(Lgvp;Llgq;ZZ)V

    .line 1580
    .line 1581
    .line 1582
    sget-object v1, Lgvt;->e:Ldyt;

    .line 1583
    .line 1584
    invoke-interface {v15, v1, v6}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 1585
    .line 1586
    .line 1587
    sget-object v1, Lgvt;->e:Ldyt;

    .line 1588
    .line 1589
    invoke-interface {v15, v1, v6}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 1590
    .line 1591
    .line 1592
    invoke-interface/range {p1 .. p1}, Lbqq;->a()Lbrc;

    .line 1593
    .line 1594
    .line 1595
    move-result-object v1

    .line 1596
    iget-wide v8, v2, Lbqx;->b:J

    .line 1597
    .line 1598
    invoke-static {v8, v9}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v2

    .line 1602
    invoke-static {v1, v2, v12, v10, v14}, Lgvp;->a(Lbrc;Lj$/time/Instant;ZZLjava/lang/String;)Lgvp;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v1

    .line 1606
    new-instance v2, Lgvt;

    .line 1607
    .line 1608
    invoke-direct {v2, v1, v0, v4, v5}, Lgvt;-><init>(Lgvp;Llgq;ZZ)V

    .line 1609
    .line 1610
    .line 1611
    sget-object v0, Lgvt;->c:Ldyt;

    .line 1612
    .line 1613
    invoke-interface {v15, v0, v2}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 1614
    .line 1615
    .line 1616
    sget-object v0, Lgvt;->c:Ldyt;

    .line 1617
    .line 1618
    invoke-interface {v15, v0, v2}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 1619
    .line 1620
    .line 1621
    invoke-virtual {v7}, Llpf;->l()Lloq;

    .line 1622
    .line 1623
    .line 1624
    move-result-object v0

    .line 1625
    const/16 v1, 0x83

    .line 1626
    .line 1627
    move-object/from16 v4, p3

    .line 1628
    .line 1629
    move-object/from16 v2, v16

    .line 1630
    .line 1631
    invoke-interface {v0, v4, v2, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1632
    .line 1633
    .line 1634
    move-result-object v0

    .line 1635
    check-cast v0, Llpe;

    .line 1636
    .line 1637
    const-string v1, "[MessageAggregatorSupervisor] Successfully processed MessageTurns"

    .line 1638
    .line 1639
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 1640
    .line 1641
    .line 1642
    goto :goto_18

    .line 1643
    :cond_27
    :goto_17
    move-object v4, v8

    .line 1644
    move-object v3, v9

    .line 1645
    sget-object v0, Lgxr;->a:Llph;

    .line 1646
    .line 1647
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 1648
    .line 1649
    .line 1650
    move-result-object v0

    .line 1651
    const/16 v1, 0x105

    .line 1652
    .line 1653
    invoke-interface {v0, v4, v6, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1654
    .line 1655
    .line 1656
    move-result-object v0

    .line 1657
    check-cast v0, Llpe;

    .line 1658
    .line 1659
    const-string v1, "[MessageAggregatorSupervisor] MessageTurns should never be empty."

    .line 1660
    .line 1661
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 1662
    .line 1663
    .line 1664
    :cond_28
    :goto_18
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 1665
    .line 1666
    .line 1667
    return-void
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
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
.end method

.method public final synthetic b()V
    .locals 0

    .line 1
    invoke-static {p0}, Lwr;->u(Lbre;)V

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
