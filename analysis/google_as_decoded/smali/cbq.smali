.class public final Lcbq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcaj;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Legr;

.field private final c:Lfqf;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcbq;->a:Llph;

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

.method public constructor <init>(Lfqf;Legr;)V
    .locals 1

    .line 1
    const-string v0, "packageAllowlist"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "intelligenceLogger"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcbq;->c:Lfqf;

    .line 15
    .line 16
    iput-object p2, p0, Lcbq;->b:Legr;

    .line 17
    .line 18
    return-void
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

.method private final c(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p0, p0, Lcbq;->c:Lfqf;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lfqf;->c(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    const-string p0, "NON-LOGGABLE"

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    :goto_0
    return-object p1
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a(Lcax;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "scoredRequest"

    .line 6
    .line 7
    invoke-static {v1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, Lcax;->a:Lcav;

    .line 11
    .line 12
    iget-object v3, v2, Lcav;->d:Lcah;

    .line 13
    .line 14
    invoke-virtual {v3}, Lcah;->c()Llhz;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v3, Lcag;

    .line 19
    .line 20
    iget-object v3, v3, Lcag;->b:Lbol;

    .line 21
    .line 22
    invoke-virtual {v3}, Lbol;->c()Llgq;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Llgq;->size()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    sget-object v5, Lbgo;->a:Lbgo;

    .line 31
    .line 32
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const-string v6, "builder"

    .line 37
    .line 38
    invoke-static {v5, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v7, v1, Lcax;->a:Lcav;

    .line 42
    .line 43
    iget v8, v7, Lcav;->b:I

    .line 44
    .line 45
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 46
    .line 47
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 48
    .line 49
    .line 50
    move-result v9

    .line 51
    if-nez v9, :cond_0

    .line 52
    .line 53
    invoke-virtual {v5}, Lmns;->o()V

    .line 54
    .line 55
    .line 56
    :cond_0
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 57
    .line 58
    check-cast v9, Lbgo;

    .line 59
    .line 60
    iget v10, v9, Lbgo;->b:I

    .line 61
    .line 62
    const/4 v11, 0x1

    .line 63
    or-int/2addr v10, v11

    .line 64
    iput v10, v9, Lbgo;->b:I

    .line 65
    .line 66
    iput v8, v9, Lbgo;->c:I

    .line 67
    .line 68
    invoke-static {v7}, Logo;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v7}, Lwr;->r(Lcav;)J

    .line 72
    .line 73
    .line 74
    move-result-wide v8

    .line 75
    iget-object v10, v5, Lmns;->b:Lmnz;

    .line 76
    .line 77
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    if-nez v10, :cond_1

    .line 82
    .line 83
    invoke-virtual {v5}, Lmns;->o()V

    .line 84
    .line 85
    .line 86
    :cond_1
    iget-object v10, v5, Lmns;->b:Lmnz;

    .line 87
    .line 88
    check-cast v10, Lbgo;

    .line 89
    .line 90
    iget v12, v10, Lbgo;->b:I

    .line 91
    .line 92
    const/4 v13, 0x2

    .line 93
    or-int/2addr v12, v13

    .line 94
    iput v12, v10, Lbgo;->b:I

    .line 95
    .line 96
    iput-wide v8, v10, Lbgo;->d:J

    .line 97
    .line 98
    iget-object v8, v7, Lcav;->c:Lboq;

    .line 99
    .line 100
    iget-object v8, v8, Lboq;->a:Ljava/lang/String;

    .line 101
    .line 102
    invoke-direct {v0, v8}, Lcbq;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 107
    .line 108
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    if-nez v9, :cond_2

    .line 113
    .line 114
    invoke-virtual {v5}, Lmns;->o()V

    .line 115
    .line 116
    .line 117
    :cond_2
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 118
    .line 119
    check-cast v9, Lbgo;

    .line 120
    .line 121
    iget v10, v9, Lbgo;->b:I

    .line 122
    .line 123
    const/4 v12, 0x4

    .line 124
    or-int/2addr v10, v12

    .line 125
    iput v10, v9, Lbgo;->b:I

    .line 126
    .line 127
    iput-object v8, v9, Lbgo;->e:Ljava/lang/String;

    .line 128
    .line 129
    const-string v8, "<this>"

    .line 130
    .line 131
    invoke-static {v7, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object v9, v7, Lcav;->d:Lcah;

    .line 135
    .line 136
    check-cast v9, Lcag;

    .line 137
    .line 138
    iget-object v9, v9, Lcag;->b:Lbol;

    .line 139
    .line 140
    invoke-virtual {v9}, Lbol;->d()Z

    .line 141
    .line 142
    .line 143
    move-result v9

    .line 144
    if-nez v9, :cond_3

    .line 145
    .line 146
    sget-object v9, Lmsh;->c:Lmsh;

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_3
    iget-object v9, v7, Lcav;->e:Lcau;

    .line 150
    .line 151
    if-nez v9, :cond_4

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_4
    invoke-virtual {v9}, Lcau;->ordinal()I

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    if-eq v9, v11, :cond_6

    .line 159
    .line 160
    if-eq v9, v13, :cond_5

    .line 161
    .line 162
    :goto_0
    sget-object v9, Lmsh;->e:Lmsh;

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_5
    sget-object v9, Lmsh;->f:Lmsh;

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_6
    sget-object v9, Lmsh;->g:Lmsh;

    .line 169
    .line 170
    :goto_1
    const-string v10, "value"

    .line 171
    .line 172
    invoke-static {v9, v10}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    iget-object v14, v5, Lmns;->b:Lmnz;

    .line 176
    .line 177
    invoke-virtual {v14}, Lmnz;->isMutable()Z

    .line 178
    .line 179
    .line 180
    move-result v14

    .line 181
    if-nez v14, :cond_7

    .line 182
    .line 183
    invoke-virtual {v5}, Lmns;->o()V

    .line 184
    .line 185
    .line 186
    :cond_7
    iget-object v14, v5, Lmns;->b:Lmnz;

    .line 187
    .line 188
    check-cast v14, Lbgo;

    .line 189
    .line 190
    iget v9, v9, Lmsh;->h:I

    .line 191
    .line 192
    iput v9, v14, Lbgo;->g:I

    .line 193
    .line 194
    iget v9, v14, Lbgo;->b:I

    .line 195
    .line 196
    or-int/lit8 v9, v9, 0x10

    .line 197
    .line 198
    iput v9, v14, Lbgo;->b:I

    .line 199
    .line 200
    iget-object v9, v1, Lcax;->b:Llhz;

    .line 201
    .line 202
    sget-object v14, Lcbn;->a:Llge;

    .line 203
    .line 204
    invoke-static {v9}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    new-instance v14, Lcbl;

    .line 209
    .line 210
    const/4 v15, 0x0

    .line 211
    invoke-direct {v14, v15}, Lcbl;-><init>(I)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v9, v14}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    const-wide/16 v16, 0x0

    .line 219
    .line 220
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 221
    .line 222
    .line 223
    move-result-object v14

    .line 224
    new-instance v12, Lcbm;

    .line 225
    .line 226
    invoke-direct {v12, v15}, Lcbm;-><init>(I)V

    .line 227
    .line 228
    .line 229
    invoke-interface {v9, v14, v12}, Lj$/util/stream/Stream;->reduce(Ljava/lang/Object;Ljava/util/function/BinaryOperator;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v9

    .line 233
    check-cast v9, Ljava/lang/Long;

    .line 234
    .line 235
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 236
    .line 237
    .line 238
    move-result-wide v13

    .line 239
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 240
    .line 241
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 242
    .line 243
    .line 244
    move-result v9

    .line 245
    if-nez v9, :cond_8

    .line 246
    .line 247
    invoke-virtual {v5}, Lmns;->o()V

    .line 248
    .line 249
    .line 250
    :cond_8
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 251
    .line 252
    move-object v12, v9

    .line 253
    check-cast v12, Lbgo;

    .line 254
    .line 255
    iget v15, v12, Lbgo;->b:I

    .line 256
    .line 257
    or-int/lit8 v15, v15, 0x20

    .line 258
    .line 259
    iput v15, v12, Lbgo;->b:I

    .line 260
    .line 261
    iput-wide v13, v12, Lbgo;->h:J

    .line 262
    .line 263
    iget-wide v12, v7, Lcav;->g:J

    .line 264
    .line 265
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 266
    .line 267
    .line 268
    move-result v9

    .line 269
    if-nez v9, :cond_9

    .line 270
    .line 271
    invoke-virtual {v5}, Lmns;->o()V

    .line 272
    .line 273
    .line 274
    :cond_9
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 275
    .line 276
    move-object v14, v9

    .line 277
    check-cast v14, Lbgo;

    .line 278
    .line 279
    iget v15, v14, Lbgo;->b:I

    .line 280
    .line 281
    or-int/lit8 v15, v15, 0x40

    .line 282
    .line 283
    iput v15, v14, Lbgo;->b:I

    .line 284
    .line 285
    iput-wide v12, v14, Lbgo;->i:J

    .line 286
    .line 287
    int-to-long v12, v3

    .line 288
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    if-nez v3, :cond_a

    .line 293
    .line 294
    invoke-virtual {v5}, Lmns;->o()V

    .line 295
    .line 296
    .line 297
    :cond_a
    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 298
    .line 299
    check-cast v3, Lbgo;

    .line 300
    .line 301
    iget v9, v3, Lbgo;->b:I

    .line 302
    .line 303
    or-int/lit16 v9, v9, 0x200

    .line 304
    .line 305
    iput v9, v3, Lbgo;->b:I

    .line 306
    .line 307
    iput-wide v12, v3, Lbgo;->l:J

    .line 308
    .line 309
    iget-object v3, v7, Lcav;->i:Lcai;

    .line 310
    .line 311
    iget-object v3, v3, Lcai;->a:Ljava/util/Map;

    .line 312
    .line 313
    sget-object v9, Lgax;->k:Lgax;

    .line 314
    .line 315
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    check-cast v3, Lmsf;

    .line 320
    .line 321
    if-eqz v3, :cond_c

    .line 322
    .line 323
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 324
    .line 325
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 326
    .line 327
    .line 328
    move-result v9

    .line 329
    if-nez v9, :cond_b

    .line 330
    .line 331
    invoke-virtual {v5}, Lmns;->o()V

    .line 332
    .line 333
    .line 334
    :cond_b
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 335
    .line 336
    check-cast v9, Lbgo;

    .line 337
    .line 338
    iget v3, v3, Lmsf;->p:I

    .line 339
    .line 340
    iput v3, v9, Lbgo;->j:I

    .line 341
    .line 342
    iget v3, v9, Lbgo;->b:I

    .line 343
    .line 344
    or-int/lit16 v3, v3, 0x80

    .line 345
    .line 346
    iput v3, v9, Lbgo;->b:I

    .line 347
    .line 348
    :cond_c
    iget-object v3, v7, Lcav;->i:Lcai;

    .line 349
    .line 350
    iget-object v3, v3, Lcai;->a:Ljava/util/Map;

    .line 351
    .line 352
    sget-object v9, Lgax;->e:Lgax;

    .line 353
    .line 354
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    check-cast v3, Lmsf;

    .line 359
    .line 360
    if-eqz v3, :cond_e

    .line 361
    .line 362
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 363
    .line 364
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 365
    .line 366
    .line 367
    move-result v9

    .line 368
    if-nez v9, :cond_d

    .line 369
    .line 370
    invoke-virtual {v5}, Lmns;->o()V

    .line 371
    .line 372
    .line 373
    :cond_d
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 374
    .line 375
    check-cast v9, Lbgo;

    .line 376
    .line 377
    iget v3, v3, Lmsf;->p:I

    .line 378
    .line 379
    iput v3, v9, Lbgo;->k:I

    .line 380
    .line 381
    iget v3, v9, Lbgo;->b:I

    .line 382
    .line 383
    or-int/lit16 v3, v3, 0x100

    .line 384
    .line 385
    iput v3, v9, Lbgo;->b:I

    .line 386
    .line 387
    :cond_e
    iget-object v3, v7, Lcav;->i:Lcai;

    .line 388
    .line 389
    iget-object v3, v3, Lcai;->a:Ljava/util/Map;

    .line 390
    .line 391
    sget-object v9, Lgax;->l:Lgax;

    .line 392
    .line 393
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    check-cast v3, Lmsf;

    .line 398
    .line 399
    const/high16 v9, 0x10000

    .line 400
    .line 401
    if-eqz v3, :cond_10

    .line 402
    .line 403
    iget-object v12, v5, Lmns;->b:Lmnz;

    .line 404
    .line 405
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 406
    .line 407
    .line 408
    move-result v12

    .line 409
    if-nez v12, :cond_f

    .line 410
    .line 411
    invoke-virtual {v5}, Lmns;->o()V

    .line 412
    .line 413
    .line 414
    :cond_f
    iget-object v12, v5, Lmns;->b:Lmnz;

    .line 415
    .line 416
    check-cast v12, Lbgo;

    .line 417
    .line 418
    iget v3, v3, Lmsf;->p:I

    .line 419
    .line 420
    iput v3, v12, Lbgo;->s:I

    .line 421
    .line 422
    iget v3, v12, Lbgo;->b:I

    .line 423
    .line 424
    or-int/2addr v3, v9

    .line 425
    iput v3, v12, Lbgo;->b:I

    .line 426
    .line 427
    :cond_10
    iget-object v3, v7, Lcav;->i:Lcai;

    .line 428
    .line 429
    iget-object v3, v3, Lcai;->b:Ljava/util/Map;

    .line 430
    .line 431
    sget-object v12, Lgax;->k:Lgax;

    .line 432
    .line 433
    invoke-interface {v3, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    check-cast v3, Ljava/lang/Integer;

    .line 438
    .line 439
    const/4 v12, 0x0

    .line 440
    if-eqz v3, :cond_11

    .line 441
    .line 442
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 443
    .line 444
    .line 445
    move-result v3

    .line 446
    if-lez v3, :cond_11

    .line 447
    .line 448
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 449
    .line 450
    .line 451
    move-result-object v12

    .line 452
    :cond_11
    if-eqz v12, :cond_13

    .line 453
    .line 454
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 455
    .line 456
    .line 457
    move-result v3

    .line 458
    int-to-long v12, v3

    .line 459
    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 460
    .line 461
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    if-nez v3, :cond_12

    .line 466
    .line 467
    invoke-virtual {v5}, Lmns;->o()V

    .line 468
    .line 469
    .line 470
    :cond_12
    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 471
    .line 472
    check-cast v3, Lbgo;

    .line 473
    .line 474
    iget v14, v3, Lbgo;->b:I

    .line 475
    .line 476
    or-int/lit16 v14, v14, 0x400

    .line 477
    .line 478
    iput v14, v3, Lbgo;->b:I

    .line 479
    .line 480
    iput-wide v12, v3, Lbgo;->m:J

    .line 481
    .line 482
    :cond_13
    iget-object v3, v7, Lcav;->j:Lcan;

    .line 483
    .line 484
    const v7, 0x8000

    .line 485
    .line 486
    .line 487
    if-eqz v3, :cond_19

    .line 488
    .line 489
    iget-object v12, v5, Lmns;->b:Lmnz;

    .line 490
    .line 491
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 492
    .line 493
    .line 494
    move-result v12

    .line 495
    if-nez v12, :cond_14

    .line 496
    .line 497
    invoke-virtual {v5}, Lmns;->o()V

    .line 498
    .line 499
    .line 500
    :cond_14
    iget-object v12, v5, Lmns;->b:Lmnz;

    .line 501
    .line 502
    move-object v13, v12

    .line 503
    check-cast v13, Lbgo;

    .line 504
    .line 505
    iget v14, v13, Lbgo;->b:I

    .line 506
    .line 507
    or-int/lit16 v14, v14, 0x800

    .line 508
    .line 509
    iput v14, v13, Lbgo;->b:I

    .line 510
    .line 511
    iget v14, v3, Lcan;->b:I

    .line 512
    .line 513
    int-to-long v14, v14

    .line 514
    iput-wide v14, v13, Lbgo;->n:J

    .line 515
    .line 516
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 517
    .line 518
    .line 519
    move-result v12

    .line 520
    if-nez v12, :cond_15

    .line 521
    .line 522
    invoke-virtual {v5}, Lmns;->o()V

    .line 523
    .line 524
    .line 525
    :cond_15
    iget v12, v3, Lcan;->c:I

    .line 526
    .line 527
    iget-object v13, v5, Lmns;->b:Lmnz;

    .line 528
    .line 529
    move-object v14, v13

    .line 530
    check-cast v14, Lbgo;

    .line 531
    .line 532
    iget v15, v14, Lbgo;->b:I

    .line 533
    .line 534
    or-int/lit16 v15, v15, 0x1000

    .line 535
    .line 536
    iput v15, v14, Lbgo;->b:I

    .line 537
    .line 538
    move-object v15, v10

    .line 539
    int-to-long v9, v12

    .line 540
    iput-wide v9, v14, Lbgo;->o:J

    .line 541
    .line 542
    iget v9, v3, Lcan;->d:I

    .line 543
    .line 544
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    .line 545
    .line 546
    .line 547
    move-result v10

    .line 548
    if-nez v10, :cond_16

    .line 549
    .line 550
    invoke-virtual {v5}, Lmns;->o()V

    .line 551
    .line 552
    .line 553
    :cond_16
    int-to-long v9, v9

    .line 554
    iget-object v12, v5, Lmns;->b:Lmnz;

    .line 555
    .line 556
    move-object v13, v12

    .line 557
    check-cast v13, Lbgo;

    .line 558
    .line 559
    iget v14, v13, Lbgo;->b:I

    .line 560
    .line 561
    or-int/lit16 v14, v14, 0x2000

    .line 562
    .line 563
    iput v14, v13, Lbgo;->b:I

    .line 564
    .line 565
    iput-wide v9, v13, Lbgo;->p:J

    .line 566
    .line 567
    iget v9, v3, Lcan;->e:I

    .line 568
    .line 569
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 570
    .line 571
    .line 572
    move-result v10

    .line 573
    if-nez v10, :cond_17

    .line 574
    .line 575
    invoke-virtual {v5}, Lmns;->o()V

    .line 576
    .line 577
    .line 578
    :cond_17
    int-to-long v9, v9

    .line 579
    iget-object v12, v5, Lmns;->b:Lmnz;

    .line 580
    .line 581
    move-object v13, v12

    .line 582
    check-cast v13, Lbgo;

    .line 583
    .line 584
    iget v14, v13, Lbgo;->b:I

    .line 585
    .line 586
    or-int/lit16 v14, v14, 0x4000

    .line 587
    .line 588
    iput v14, v13, Lbgo;->b:I

    .line 589
    .line 590
    iput-wide v9, v13, Lbgo;->q:J

    .line 591
    .line 592
    iget v3, v3, Lcan;->f:I

    .line 593
    .line 594
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 595
    .line 596
    .line 597
    move-result v9

    .line 598
    if-nez v9, :cond_18

    .line 599
    .line 600
    invoke-virtual {v5}, Lmns;->o()V

    .line 601
    .line 602
    .line 603
    :cond_18
    int-to-long v9, v3

    .line 604
    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 605
    .line 606
    check-cast v3, Lbgo;

    .line 607
    .line 608
    iget v12, v3, Lbgo;->b:I

    .line 609
    .line 610
    or-int/2addr v12, v7

    .line 611
    iput v12, v3, Lbgo;->b:I

    .line 612
    .line 613
    iput-wide v9, v3, Lbgo;->r:J

    .line 614
    .line 615
    goto :goto_2

    .line 616
    :cond_19
    move-object v15, v10

    .line 617
    :goto_2
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 618
    .line 619
    .line 620
    move-result-object v3

    .line 621
    const-string v5, "build(...)"

    .line 622
    .line 623
    invoke-static {v3, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    check-cast v3, Lbgo;

    .line 627
    .line 628
    iget-object v9, v0, Lcbq;->b:Legr;

    .line 629
    .line 630
    invoke-interface {v9, v3}, Legr;->n(Lbgo;)V

    .line 631
    .line 632
    .line 633
    sget-object v9, Lcbq;->a:Llph;

    .line 634
    .line 635
    invoke-virtual {v9}, Llpf;->m()Lloq;

    .line 636
    .line 637
    .line 638
    move-result-object v9

    .line 639
    const-string v10, "WestworldDataLogger logged request: %s"

    .line 640
    .line 641
    invoke-interface {v9, v10, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 642
    .line 643
    .line 644
    invoke-virtual {v4}, Llhz;->br()Llnq;

    .line 645
    .line 646
    .line 647
    move-result-object v3

    .line 648
    const-string v4, "iterator(...)"

    .line 649
    .line 650
    invoke-static {v3, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    :goto_3
    invoke-virtual {v3}, Llnq;->hasNext()Z

    .line 654
    .line 655
    .line 656
    move-result v4

    .line 657
    if-eqz v4, :cond_34

    .line 658
    .line 659
    invoke-virtual {v3}, Llnq;->next()Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v4

    .line 663
    const-string v9, "next(...)"

    .line 664
    .line 665
    invoke-static {v4, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 666
    .line 667
    .line 668
    check-cast v4, Lboa;

    .line 669
    .line 670
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 671
    .line 672
    .line 673
    iget-object v9, v1, Lcax;->c:Llgy;

    .line 674
    .line 675
    invoke-virtual {v9, v4}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v9

    .line 679
    check-cast v9, Lcal;

    .line 680
    .line 681
    if-eqz v9, :cond_1a

    .line 682
    .line 683
    iget-boolean v9, v9, Lcal;->b:Z

    .line 684
    .line 685
    goto :goto_4

    .line 686
    :cond_1a
    const/4 v9, 0x0

    .line 687
    :goto_4
    iget-object v10, v2, Lcav;->d:Lcah;

    .line 688
    .line 689
    check-cast v10, Lcag;

    .line 690
    .line 691
    iget-object v10, v10, Lcag;->a:Lbol;

    .line 692
    .line 693
    invoke-virtual {v10, v4}, Lbol;->g(Lboa;)Lj$/util/Optional;

    .line 694
    .line 695
    .line 696
    move-result-object v10

    .line 697
    const-string v12, "candidateEvaluation(...)"

    .line 698
    .line 699
    invoke-static {v10, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 700
    .line 701
    .line 702
    sget-object v13, Lboh;->b:Lboh;

    .line 703
    .line 704
    invoke-static {v10, v13}, Logy;->d(Lj$/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    move-result-object v10

    .line 708
    check-cast v10, Lboh;

    .line 709
    .line 710
    iget-object v13, v2, Lcav;->d:Lcah;

    .line 711
    .line 712
    check-cast v13, Lcag;

    .line 713
    .line 714
    iget-object v13, v13, Lcag;->b:Lbol;

    .line 715
    .line 716
    invoke-virtual {v13, v4}, Lbol;->g(Lboa;)Lj$/util/Optional;

    .line 717
    .line 718
    .line 719
    move-result-object v13

    .line 720
    invoke-static {v13, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 721
    .line 722
    .line 723
    sget-object v12, Lboh;->b:Lboh;

    .line 724
    .line 725
    invoke-static {v13, v12}, Logy;->d(Lj$/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 726
    .line 727
    .line 728
    move-result-object v12

    .line 729
    move-object v13, v12

    .line 730
    check-cast v13, Lboh;

    .line 731
    .line 732
    iget-boolean v14, v13, Lboh;->c:Z

    .line 733
    .line 734
    sget-object v12, Lbgn;->a:Lbgn;

    .line 735
    .line 736
    invoke-virtual {v12}, Lmnz;->createBuilder()Lmns;

    .line 737
    .line 738
    .line 739
    move-result-object v12

    .line 740
    invoke-static {v12, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 741
    .line 742
    .line 743
    move-object/from16 v18, v8

    .line 744
    .line 745
    invoke-static {v2}, Lwr;->r(Lcav;)J

    .line 746
    .line 747
    .line 748
    move-result-wide v7

    .line 749
    iget-object v11, v12, Lmns;->b:Lmnz;

    .line 750
    .line 751
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    .line 752
    .line 753
    .line 754
    move-result v11

    .line 755
    if-nez v11, :cond_1b

    .line 756
    .line 757
    invoke-virtual {v12}, Lmns;->o()V

    .line 758
    .line 759
    .line 760
    :cond_1b
    iget-object v11, v12, Lmns;->b:Lmnz;

    .line 761
    .line 762
    check-cast v11, Lbgn;

    .line 763
    .line 764
    iget v1, v11, Lbgn;->b:I

    .line 765
    .line 766
    const/16 v19, 0x1

    .line 767
    .line 768
    or-int/lit8 v1, v1, 0x1

    .line 769
    .line 770
    iput v1, v11, Lbgn;->b:I

    .line 771
    .line 772
    iput-wide v7, v11, Lbgn;->c:J

    .line 773
    .line 774
    iget-object v1, v4, Lboa;->c:Lboq;

    .line 775
    .line 776
    iget-object v1, v1, Lboq;->a:Ljava/lang/String;

    .line 777
    .line 778
    invoke-direct {v0, v1}, Lcbq;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 779
    .line 780
    .line 781
    move-result-object v1

    .line 782
    iget-object v7, v12, Lmns;->b:Lmnz;

    .line 783
    .line 784
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 785
    .line 786
    .line 787
    move-result v7

    .line 788
    if-nez v7, :cond_1c

    .line 789
    .line 790
    invoke-virtual {v12}, Lmns;->o()V

    .line 791
    .line 792
    .line 793
    :cond_1c
    iget-object v7, v12, Lmns;->b:Lmnz;

    .line 794
    .line 795
    check-cast v7, Lbgn;

    .line 796
    .line 797
    iget v8, v7, Lbgn;->b:I

    .line 798
    .line 799
    const/4 v11, 0x2

    .line 800
    or-int/2addr v8, v11

    .line 801
    move-object v11, v12

    .line 802
    iput v8, v7, Lbgn;->b:I

    .line 803
    .line 804
    iput-object v1, v7, Lbgn;->d:Ljava/lang/String;

    .line 805
    .line 806
    iget-object v1, v4, Lboa;->b:Lbnz;

    .line 807
    .line 808
    iget-object v1, v1, Lbnz;->b:Ljava/lang/String;

    .line 809
    .line 810
    invoke-static {v1}, Lwq;->k(Ljava/lang/String;)Lmsi;

    .line 811
    .line 812
    .line 813
    move-result-object v1

    .line 814
    move-object v7, v15

    .line 815
    invoke-static {v1, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 816
    .line 817
    .line 818
    iget-object v8, v11, Lmns;->b:Lmnz;

    .line 819
    .line 820
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 821
    .line 822
    .line 823
    move-result v8

    .line 824
    if-nez v8, :cond_1d

    .line 825
    .line 826
    invoke-virtual {v11}, Lmns;->o()V

    .line 827
    .line 828
    .line 829
    :cond_1d
    iget-object v8, v11, Lmns;->b:Lmnz;

    .line 830
    .line 831
    check-cast v8, Lbgn;

    .line 832
    .line 833
    iget v1, v1, Lmsi;->W:I

    .line 834
    .line 835
    iput v1, v8, Lbgn;->e:I

    .line 836
    .line 837
    iget v1, v8, Lbgn;->b:I

    .line 838
    .line 839
    const/4 v15, 0x4

    .line 840
    or-int/2addr v1, v15

    .line 841
    iput v1, v8, Lbgn;->b:I

    .line 842
    .line 843
    iget-object v1, v4, Lboa;->d:Lgax;

    .line 844
    .line 845
    const-string v8, "candidateProviderType(...)"

    .line 846
    .line 847
    invoke-static {v1, v8}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 848
    .line 849
    .line 850
    move-object/from16 v8, v18

    .line 851
    .line 852
    invoke-static {v1, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 853
    .line 854
    .line 855
    invoke-virtual {v1}, Lgax;->ordinal()I

    .line 856
    .line 857
    .line 858
    move-result v1

    .line 859
    const/4 v12, 0x1

    .line 860
    if-eq v1, v12, :cond_21

    .line 861
    .line 862
    if-eq v1, v15, :cond_20

    .line 863
    .line 864
    const/16 v12, 0xa

    .line 865
    .line 866
    if-eq v1, v12, :cond_1f

    .line 867
    .line 868
    const/16 v12, 0xb

    .line 869
    .line 870
    if-eq v1, v12, :cond_1e

    .line 871
    .line 872
    sget-object v1, Lmrt;->a:Lmrt;

    .line 873
    .line 874
    goto :goto_5

    .line 875
    :cond_1e
    sget-object v1, Lmrt;->j:Lmrt;

    .line 876
    .line 877
    goto :goto_5

    .line 878
    :cond_1f
    sget-object v1, Lmrt;->i:Lmrt;

    .line 879
    .line 880
    goto :goto_5

    .line 881
    :cond_20
    sget-object v1, Lmrt;->h:Lmrt;

    .line 882
    .line 883
    goto :goto_5

    .line 884
    :cond_21
    sget-object v1, Lmrt;->e:Lmrt;

    .line 885
    .line 886
    :goto_5
    invoke-static {v1, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 887
    .line 888
    .line 889
    iget-object v12, v11, Lmns;->b:Lmnz;

    .line 890
    .line 891
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 892
    .line 893
    .line 894
    move-result v12

    .line 895
    if-nez v12, :cond_22

    .line 896
    .line 897
    invoke-virtual {v11}, Lmns;->o()V

    .line 898
    .line 899
    .line 900
    :cond_22
    iget-object v12, v11, Lmns;->b:Lmnz;

    .line 901
    .line 902
    move-object v15, v12

    .line 903
    check-cast v15, Lbgn;

    .line 904
    .line 905
    iget v1, v1, Lmrt;->k:I

    .line 906
    .line 907
    iput v1, v15, Lbgn;->f:I

    .line 908
    .line 909
    iget v1, v15, Lbgn;->b:I

    .line 910
    .line 911
    or-int/lit8 v1, v1, 0x8

    .line 912
    .line 913
    iput v1, v15, Lbgn;->b:I

    .line 914
    .line 915
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 916
    .line 917
    .line 918
    move-result v1

    .line 919
    if-nez v1, :cond_23

    .line 920
    .line 921
    invoke-virtual {v11}, Lmns;->o()V

    .line 922
    .line 923
    .line 924
    :cond_23
    iget-object v1, v11, Lmns;->b:Lmnz;

    .line 925
    .line 926
    check-cast v1, Lbgn;

    .line 927
    .line 928
    iget v12, v1, Lbgn;->b:I

    .line 929
    .line 930
    or-int/lit8 v12, v12, 0x10

    .line 931
    .line 932
    iput v12, v1, Lbgn;->b:I

    .line 933
    .line 934
    iput-boolean v9, v1, Lbgn;->g:Z

    .line 935
    .line 936
    const-string v1, "candidate"

    .line 937
    .line 938
    invoke-static {v4, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 939
    .line 940
    .line 941
    const-string v1, "requestData"

    .line 942
    .line 943
    invoke-static {v2, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 944
    .line 945
    .line 946
    if-nez v14, :cond_24

    .line 947
    .line 948
    sget-object v1, Lmrv;->b:Lmrv;

    .line 949
    .line 950
    :goto_6
    const/4 v9, 0x1

    .line 951
    const/4 v12, 0x2

    .line 952
    goto :goto_7

    .line 953
    :cond_24
    iget-object v1, v2, Lcav;->e:Lcau;

    .line 954
    .line 955
    if-nez v1, :cond_25

    .line 956
    .line 957
    sget-object v1, Lmrv;->a:Lmrv;

    .line 958
    .line 959
    goto :goto_6

    .line 960
    :cond_25
    invoke-virtual {v1}, Lcau;->ordinal()I

    .line 961
    .line 962
    .line 963
    move-result v1

    .line 964
    if-eqz v1, :cond_28

    .line 965
    .line 966
    const/4 v9, 0x1

    .line 967
    const/4 v12, 0x2

    .line 968
    if-eq v1, v9, :cond_27

    .line 969
    .line 970
    if-ne v1, v12, :cond_26

    .line 971
    .line 972
    sget-object v1, Lmrv;->f:Lmrv;

    .line 973
    .line 974
    goto :goto_7

    .line 975
    :cond_26
    new-instance v0, Lobz;

    .line 976
    .line 977
    invoke-direct {v0}, Lobz;-><init>()V

    .line 978
    .line 979
    .line 980
    throw v0

    .line 981
    :cond_27
    iget-object v1, v2, Lcav;->h:Lboa;

    .line 982
    .line 983
    invoke-static {v4, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 984
    .line 985
    .line 986
    move-result v1

    .line 987
    if-eqz v1, :cond_29

    .line 988
    .line 989
    sget-object v1, Lmrv;->e:Lmrv;

    .line 990
    .line 991
    goto :goto_7

    .line 992
    :cond_28
    const/4 v9, 0x1

    .line 993
    const/4 v12, 0x2

    .line 994
    :cond_29
    sget-object v1, Lmrv;->d:Lmrv;

    .line 995
    .line 996
    :goto_7
    invoke-static {v1, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 997
    .line 998
    .line 999
    iget-object v15, v11, Lmns;->b:Lmnz;

    .line 1000
    .line 1001
    invoke-virtual {v15}, Lmnz;->isMutable()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v15

    .line 1005
    if-nez v15, :cond_2a

    .line 1006
    .line 1007
    invoke-virtual {v11}, Lmns;->o()V

    .line 1008
    .line 1009
    .line 1010
    :cond_2a
    iget-object v15, v11, Lmns;->b:Lmnz;

    .line 1011
    .line 1012
    check-cast v15, Lbgn;

    .line 1013
    .line 1014
    iget v1, v1, Lmrv;->g:I

    .line 1015
    .line 1016
    iput v1, v15, Lbgn;->i:I

    .line 1017
    .line 1018
    iget v1, v15, Lbgn;->b:I

    .line 1019
    .line 1020
    or-int/lit8 v1, v1, 0x40

    .line 1021
    .line 1022
    iput v1, v15, Lbgn;->b:I

    .line 1023
    .line 1024
    iget-object v1, v13, Lboh;->d:Lj$/util/Optional;

    .line 1025
    .line 1026
    const-string v15, "rank(...)"

    .line 1027
    .line 1028
    invoke-static {v1, v15}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1029
    .line 1030
    .line 1031
    const v17, 0x7fffffff

    .line 1032
    .line 1033
    .line 1034
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v9

    .line 1038
    invoke-static {v1, v9}, Logy;->d(Lj$/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v1

    .line 1042
    check-cast v1, Ljava/lang/Number;

    .line 1043
    .line 1044
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 1045
    .line 1046
    .line 1047
    move-result v1

    .line 1048
    iget-object v12, v11, Lmns;->b:Lmnz;

    .line 1049
    .line 1050
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 1051
    .line 1052
    .line 1053
    move-result v12

    .line 1054
    if-nez v12, :cond_2b

    .line 1055
    .line 1056
    invoke-virtual {v11}, Lmns;->o()V

    .line 1057
    .line 1058
    .line 1059
    :cond_2b
    iget-object v12, v11, Lmns;->b:Lmnz;

    .line 1060
    .line 1061
    check-cast v12, Lbgn;

    .line 1062
    .line 1063
    move-object/from16 v18, v3

    .line 1064
    .line 1065
    iget v3, v12, Lbgn;->b:I

    .line 1066
    .line 1067
    or-int/lit16 v3, v3, 0x80

    .line 1068
    .line 1069
    iput v3, v12, Lbgn;->b:I

    .line 1070
    .line 1071
    iput v1, v12, Lbgn;->j:I

    .line 1072
    .line 1073
    iget-object v1, v10, Lboh;->d:Lj$/util/Optional;

    .line 1074
    .line 1075
    invoke-static {v1, v15}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1076
    .line 1077
    .line 1078
    invoke-static {v1, v9}, Logy;->d(Lj$/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v1

    .line 1082
    check-cast v1, Ljava/lang/Number;

    .line 1083
    .line 1084
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 1085
    .line 1086
    .line 1087
    move-result v1

    .line 1088
    iget-object v3, v11, Lmns;->b:Lmnz;

    .line 1089
    .line 1090
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 1091
    .line 1092
    .line 1093
    move-result v3

    .line 1094
    if-nez v3, :cond_2c

    .line 1095
    .line 1096
    invoke-virtual {v11}, Lmns;->o()V

    .line 1097
    .line 1098
    .line 1099
    :cond_2c
    iget-object v3, v11, Lmns;->b:Lmnz;

    .line 1100
    .line 1101
    check-cast v3, Lbgn;

    .line 1102
    .line 1103
    iget v9, v3, Lbgn;->b:I

    .line 1104
    .line 1105
    or-int/lit16 v9, v9, 0x100

    .line 1106
    .line 1107
    iput v9, v3, Lbgn;->b:I

    .line 1108
    .line 1109
    iput v1, v3, Lbgn;->k:I

    .line 1110
    .line 1111
    iget-object v1, v2, Lcav;->d:Lcah;

    .line 1112
    .line 1113
    check-cast v1, Lcag;

    .line 1114
    .line 1115
    iget-object v1, v1, Lcag;->a:Lbol;

    .line 1116
    .line 1117
    invoke-virtual {v1, v4}, Lbol;->g(Lboa;)Lj$/util/Optional;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v1

    .line 1121
    sget-object v3, Lboh;->b:Lboh;

    .line 1122
    .line 1123
    invoke-virtual {v1, v3}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v1

    .line 1127
    check-cast v1, Lboh;

    .line 1128
    .line 1129
    iget-object v1, v1, Lboh;->f:Llhz;

    .line 1130
    .line 1131
    const-string v3, "getScenarios(...)"

    .line 1132
    .line 1133
    invoke-static {v1, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1134
    .line 1135
    .line 1136
    invoke-static {v1}, Lobr;->ah(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v1

    .line 1140
    check-cast v1, Lgbe;

    .line 1141
    .line 1142
    if-nez v1, :cond_2d

    .line 1143
    .line 1144
    sget-object v1, Lgbe;->a:Lgbe;

    .line 1145
    .line 1146
    :cond_2d
    invoke-static {v1, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1147
    .line 1148
    .line 1149
    iget-object v3, v11, Lmns;->b:Lmnz;

    .line 1150
    .line 1151
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 1152
    .line 1153
    .line 1154
    move-result v3

    .line 1155
    if-nez v3, :cond_2e

    .line 1156
    .line 1157
    invoke-virtual {v11}, Lmns;->o()V

    .line 1158
    .line 1159
    .line 1160
    :cond_2e
    iget-object v3, v11, Lmns;->b:Lmnz;

    .line 1161
    .line 1162
    check-cast v3, Lbgn;

    .line 1163
    .line 1164
    iget v1, v1, Lgbe;->B:I

    .line 1165
    .line 1166
    iput v1, v3, Lbgn;->m:I

    .line 1167
    .line 1168
    iget v1, v3, Lbgn;->b:I

    .line 1169
    .line 1170
    or-int/lit16 v1, v1, 0x400

    .line 1171
    .line 1172
    iput v1, v3, Lbgn;->b:I

    .line 1173
    .line 1174
    iget-object v1, v10, Lboh;->e:Llhz;

    .line 1175
    .line 1176
    invoke-static {v1}, Lcbn;->a(Llhz;)J

    .line 1177
    .line 1178
    .line 1179
    move-result-wide v20

    .line 1180
    iget-object v1, v13, Lboh;->e:Llhz;

    .line 1181
    .line 1182
    invoke-static {v1}, Lcbn;->a(Llhz;)J

    .line 1183
    .line 1184
    .line 1185
    move-result-wide v22

    .line 1186
    move-object v3, v2

    .line 1187
    or-long v1, v20, v22

    .line 1188
    .line 1189
    iget-object v9, v11, Lmns;->b:Lmnz;

    .line 1190
    .line 1191
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 1192
    .line 1193
    .line 1194
    move-result v9

    .line 1195
    if-nez v9, :cond_2f

    .line 1196
    .line 1197
    invoke-virtual {v11}, Lmns;->o()V

    .line 1198
    .line 1199
    .line 1200
    :cond_2f
    iget-object v9, v11, Lmns;->b:Lmnz;

    .line 1201
    .line 1202
    move-object v12, v9

    .line 1203
    check-cast v12, Lbgn;

    .line 1204
    .line 1205
    iget v15, v12, Lbgn;->b:I

    .line 1206
    .line 1207
    or-int/lit16 v15, v15, 0x800

    .line 1208
    .line 1209
    iput v15, v12, Lbgn;->b:I

    .line 1210
    .line 1211
    iput-wide v1, v12, Lbgn;->n:J

    .line 1212
    .line 1213
    iget-boolean v1, v10, Lboh;->c:Z

    .line 1214
    .line 1215
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 1216
    .line 1217
    .line 1218
    move-result v2

    .line 1219
    if-nez v2, :cond_30

    .line 1220
    .line 1221
    invoke-virtual {v11}, Lmns;->o()V

    .line 1222
    .line 1223
    .line 1224
    :cond_30
    iget-object v2, v11, Lmns;->b:Lmnz;

    .line 1225
    .line 1226
    move-object v9, v2

    .line 1227
    check-cast v9, Lbgn;

    .line 1228
    .line 1229
    iget v10, v9, Lbgn;->b:I

    .line 1230
    .line 1231
    or-int/lit16 v10, v10, 0x1000

    .line 1232
    .line 1233
    iput v10, v9, Lbgn;->b:I

    .line 1234
    .line 1235
    iput-boolean v1, v9, Lbgn;->o:Z

    .line 1236
    .line 1237
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 1238
    .line 1239
    .line 1240
    move-result v1

    .line 1241
    if-nez v1, :cond_31

    .line 1242
    .line 1243
    invoke-virtual {v11}, Lmns;->o()V

    .line 1244
    .line 1245
    .line 1246
    :cond_31
    iget-object v1, v11, Lmns;->b:Lmnz;

    .line 1247
    .line 1248
    check-cast v1, Lbgn;

    .line 1249
    .line 1250
    iget v2, v1, Lbgn;->b:I

    .line 1251
    .line 1252
    or-int/lit16 v2, v2, 0x2000

    .line 1253
    .line 1254
    iput v2, v1, Lbgn;->b:I

    .line 1255
    .line 1256
    iput-boolean v14, v1, Lbgn;->p:Z

    .line 1257
    .line 1258
    iget-object v1, v13, Lboh;->g:Lj$/util/Optional;

    .line 1259
    .line 1260
    const-string v2, "processingDurationMillis(...)"

    .line 1261
    .line 1262
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1263
    .line 1264
    .line 1265
    const-wide v9, 0x7fffffffffffffffL

    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v2

    .line 1274
    invoke-static {v1, v2}, Logy;->d(Lj$/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v1

    .line 1278
    check-cast v1, Ljava/lang/Number;

    .line 1279
    .line 1280
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 1281
    .line 1282
    .line 1283
    move-result-wide v1

    .line 1284
    iget-object v9, v11, Lmns;->b:Lmnz;

    .line 1285
    .line 1286
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 1287
    .line 1288
    .line 1289
    move-result v9

    .line 1290
    if-nez v9, :cond_32

    .line 1291
    .line 1292
    invoke-virtual {v11}, Lmns;->o()V

    .line 1293
    .line 1294
    .line 1295
    :cond_32
    iget-object v9, v11, Lmns;->b:Lmnz;

    .line 1296
    .line 1297
    check-cast v9, Lbgn;

    .line 1298
    .line 1299
    iget v10, v9, Lbgn;->b:I

    .line 1300
    .line 1301
    const v12, 0x8000

    .line 1302
    .line 1303
    .line 1304
    or-int/2addr v10, v12

    .line 1305
    iput v10, v9, Lbgn;->b:I

    .line 1306
    .line 1307
    iput-wide v1, v9, Lbgn;->r:J

    .line 1308
    .line 1309
    iget-object v1, v4, Lboa;->b:Lbnz;

    .line 1310
    .line 1311
    iget-object v1, v1, Lbnz;->a:Ljava/lang/String;

    .line 1312
    .line 1313
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 1314
    .line 1315
    .line 1316
    move-result v1

    .line 1317
    int-to-long v1, v1

    .line 1318
    iget-object v4, v11, Lmns;->b:Lmnz;

    .line 1319
    .line 1320
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 1321
    .line 1322
    .line 1323
    move-result v4

    .line 1324
    if-nez v4, :cond_33

    .line 1325
    .line 1326
    invoke-virtual {v11}, Lmns;->o()V

    .line 1327
    .line 1328
    .line 1329
    :cond_33
    iget-object v4, v11, Lmns;->b:Lmnz;

    .line 1330
    .line 1331
    check-cast v4, Lbgn;

    .line 1332
    .line 1333
    iget v9, v4, Lbgn;->b:I

    .line 1334
    .line 1335
    const/high16 v10, 0x10000

    .line 1336
    .line 1337
    or-int/2addr v9, v10

    .line 1338
    iput v9, v4, Lbgn;->b:I

    .line 1339
    .line 1340
    iput-wide v1, v4, Lbgn;->s:J

    .line 1341
    .line 1342
    invoke-virtual {v11}, Lmns;->j()Lmnz;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v1

    .line 1346
    invoke-static {v1, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1347
    .line 1348
    .line 1349
    check-cast v1, Lbgn;

    .line 1350
    .line 1351
    iget-object v2, v0, Lcbq;->b:Legr;

    .line 1352
    .line 1353
    invoke-interface {v2, v1}, Legr;->m(Lbgn;)V

    .line 1354
    .line 1355
    .line 1356
    sget-object v2, Lcbq;->a:Llph;

    .line 1357
    .line 1358
    invoke-virtual {v2}, Llpf;->m()Lloq;

    .line 1359
    .line 1360
    .line 1361
    move-result-object v2

    .line 1362
    const-string v4, "WestworldDataLogger logged candidate: %s"

    .line 1363
    .line 1364
    invoke-interface {v2, v4, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1365
    .line 1366
    .line 1367
    move-object/from16 v1, p1

    .line 1368
    .line 1369
    move-object v2, v3

    .line 1370
    move-object v15, v7

    .line 1371
    move v7, v12

    .line 1372
    move-object/from16 v3, v18

    .line 1373
    .line 1374
    const/4 v11, 0x1

    .line 1375
    goto/16 :goto_3

    .line 1376
    .line 1377
    :cond_34
    return-void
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

.method public final b()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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
