.class public final synthetic Lgom;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Predicate;


# instance fields
.field public final synthetic a:Lgon;

.field public final synthetic b:Lbpx;


# direct methods
.method public synthetic constructor <init>(Lgon;Lbpx;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgom;->a:Lgon;

    .line 5
    .line 6
    iput-object p2, p0, Lgom;->b:Lbpx;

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
.method public final synthetic and(Ljava/util/function/Predicate;)Ljava/util/function/Predicate;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Predicate$-CC;->$default$and(Ljava/util/function/Predicate;Ljava/util/function/Predicate;)Ljava/util/function/Predicate;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final synthetic negate()Ljava/util/function/Predicate;
    .locals 0

    .line 1
    invoke-static {p0}, Lj$/util/function/Predicate$-CC;->$default$negate(Ljava/util/function/Predicate;)Ljava/util/function/Predicate;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final synthetic or(Ljava/util/function/Predicate;)Ljava/util/function/Predicate;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Predicate$-CC;->$default$or(Ljava/util/function/Predicate;Ljava/util/function/Predicate;)Ljava/util/function/Predicate;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final test(Ljava/lang/Object;)Z
    .locals 10

    .line 1
    check-cast p1, Lbpv;

    .line 2
    .line 3
    sget v0, Llgq;->d:I

    .line 4
    .line 5
    sget-object v0, Llmc;->a:Llgq;

    .line 6
    .line 7
    iget-object v1, p0, Lgom;->b:Lbpx;

    .line 8
    .line 9
    iget-object v1, v1, Lbpx;->b:Lbpj;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v1, Lbpj;->c:Llgh;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    move-object v0, v1

    .line 18
    :cond_0
    iget-object v1, p1, Lbpv;->c:Llgq;

    .line 19
    .line 20
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lgok;

    .line 25
    .line 26
    invoke-direct {v2}, Lgok;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-static {v2}, Lj$/util/Comparator$-CC;->comparingDouble(Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->max(Ljava/util/Comparator;)Lj$/util/Optional;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/4 v2, 0x0

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    goto/16 :goto_2

    .line 45
    .line 46
    :cond_1
    if-nez v0, :cond_2

    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_2
    iget-object p0, p0, Lgom;->a:Lgon;

    .line 51
    .line 52
    iget-object v1, p1, Lbpv;->c:Llgq;

    .line 53
    .line 54
    iget-object v3, p0, Lgon;->a:Lgnk;

    .line 55
    .line 56
    invoke-interface {v3}, Lgnk;->a()Llgy;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    sget-object v4, Lgpr;->b:Lgpr;

    .line 61
    .line 62
    sget-object v5, Lgnd;->a:Llph;

    .line 63
    .line 64
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const-string v5, "isValidByCollectionCutoff"

    .line 69
    .line 70
    const-string v6, "com/google/android/apps/miphone/aiai/textclassifier/common/EntityUtil"

    .line 71
    .line 72
    const-string v7, "EntityUtil.java"

    .line 73
    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    sget-object p0, Lgnd;->a:Llph;

    .line 77
    .line 78
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Llpe;

    .line 83
    .line 84
    const/16 p1, 0x34

    .line 85
    .line 86
    invoke-interface {p0, v6, v5, p1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    check-cast p0, Llpe;

    .line 91
    .line 92
    const-string p1, "isValidByCollectionCutoff scoreProvider#entityConfidence is empty"

    .line 93
    .line 94
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_2

    .line 98
    .line 99
    :cond_3
    iget-object p1, p1, Lbpv;->c:Llgq;

    .line 100
    .line 101
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    new-instance v1, Lgnc;

    .line 106
    .line 107
    invoke-direct {v1}, Lgnc;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-interface {p1, v1}, Lj$/util/stream/Stream;->max(Ljava/util/Comparator;)Lj$/util/Optional;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    const/4 v1, 0x0

    .line 115
    const-string v8, ""

    .line 116
    .line 117
    invoke-static {v8, v1}, Lbpg;->b(Ljava/lang/String;F)Lbpg;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {p1, v1}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Lbpg;

    .line 126
    .line 127
    iget-object v1, p1, Lbpg;->c:Llhz;

    .line 128
    .line 129
    invoke-virtual {v1}, Llhz;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_9

    .line 134
    .line 135
    iget-object v1, p1, Lbpg;->a:Ljava/lang/String;

    .line 136
    .line 137
    const-string v9, "entity"

    .line 138
    .line 139
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_4

    .line 144
    .line 145
    goto/16 :goto_1

    .line 146
    .line 147
    :cond_4
    iget-object p0, p1, Lbpg;->a:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v8, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-eqz p0, :cond_5

    .line 154
    .line 155
    sget-object p0, Lgnd;->a:Llph;

    .line 156
    .line 157
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    check-cast p0, Llpe;

    .line 162
    .line 163
    const/16 p1, 0x50

    .line 164
    .line 165
    invoke-interface {p0, v6, v5, p1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    check-cast p0, Llpe;

    .line 170
    .line 171
    const-string p1, "isValidByCollectionCutoff entity unknown"

    .line 172
    .line 173
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    goto/16 :goto_2

    .line 177
    .line 178
    :cond_5
    iget-object p0, p1, Lbpg;->a:Ljava/lang/String;

    .line 179
    .line 180
    invoke-interface {v3, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    const/4 v0, 0x1

    .line 185
    if-eqz p0, :cond_8

    .line 186
    .line 187
    iget-object p0, p1, Lbpg;->a:Ljava/lang/String;

    .line 188
    .line 189
    invoke-interface {v3, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    check-cast p0, Ljava/lang/Double;

    .line 194
    .line 195
    if-eqz p0, :cond_6

    .line 196
    .line 197
    iget v1, p1, Lbpg;->b:F

    .line 198
    .line 199
    invoke-virtual {p0}, Ljava/lang/Double;->floatValue()F

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    cmpl-float v1, v1, v3

    .line 204
    .line 205
    if-ltz v1, :cond_6

    .line 206
    .line 207
    move v2, v0

    .line 208
    :cond_6
    if-nez v2, :cond_b

    .line 209
    .line 210
    sget-object v0, Lgnd;->a:Llph;

    .line 211
    .line 212
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Llpe;

    .line 217
    .line 218
    const/16 v1, 0x56

    .line 219
    .line 220
    invoke-interface {v0, v6, v5, v1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    move-object v3, v0

    .line 225
    check-cast v3, Llpe;

    .line 226
    .line 227
    iget-object v5, p1, Lbpg;->a:Ljava/lang/String;

    .line 228
    .line 229
    iget p1, p1, Lbpg;->b:F

    .line 230
    .line 231
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    invoke-virtual {p0}, Ljava/lang/Double;->floatValue()F

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    if-nez p0, :cond_7

    .line 244
    .line 245
    const-string p0, "null"

    .line 246
    .line 247
    goto :goto_0

    .line 248
    :cond_7
    const-string p0, "not null"

    .line 249
    .line 250
    :goto_0
    move-object v6, p0

    .line 251
    const-string v4, "isValidByCollectionCutoff for [%s] did not pass cutoff. Cutoff is [%s], entityConfidence.score is [%f], cutoff.floatValue is [%s]"

    .line 252
    .line 253
    invoke-interface/range {v3 .. v8}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_8
    sget-object p0, Lgnd;->a:Llph;

    .line 258
    .line 259
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    const/16 p1, 0x61

    .line 264
    .line 265
    invoke-interface {p0, v6, v5, p1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    check-cast p0, Llpe;

    .line 270
    .line 271
    const-string p1, "isValidByCollectionCutoff fail lenient and pass through the data"

    .line 272
    .line 273
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    move v2, v0

    .line 277
    goto :goto_2

    .line 278
    :cond_9
    :goto_1
    iget-object v1, p1, Lbpg;->d:Llhz;

    .line 279
    .line 280
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-static {v0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    new-instance v3, Lgnb;

    .line 288
    .line 289
    invoke-direct {v3, v0}, Lgnb;-><init>(Llgh;)V

    .line 290
    .line 291
    .line 292
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_a

    .line 297
    .line 298
    iget-object p0, p0, Lgon;->b:Lgps;

    .line 299
    .line 300
    iget-object v0, p1, Lbpg;->c:Llhz;

    .line 301
    .line 302
    iget p1, p1, Lbpg;->b:F

    .line 303
    .line 304
    invoke-interface {p0, v0, v4, p1}, Lgps;->c(Ljava/util/Collection;Lgpr;F)Z

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    if-nez v2, :cond_b

    .line 309
    .line 310
    sget-object p0, Lgnd;->a:Llph;

    .line 311
    .line 312
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 313
    .line 314
    .line 315
    move-result-object p0

    .line 316
    check-cast p0, Llpe;

    .line 317
    .line 318
    const/16 p1, 0x47

    .line 319
    .line 320
    invoke-interface {p0, v6, v5, p1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    check-cast p0, Llpe;

    .line 325
    .line 326
    const-string p1, "isValidByCollectionCutoff below threshold"

    .line 327
    .line 328
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    goto :goto_2

    .line 332
    :cond_a
    sget-object p0, Lgnd;->a:Llph;

    .line 333
    .line 334
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 335
    .line 336
    .line 337
    move-result-object p0

    .line 338
    check-cast p0, Llpe;

    .line 339
    .line 340
    const/16 v0, 0x4b

    .line 341
    .line 342
    invoke-interface {p0, v6, v5, v0, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 343
    .line 344
    .line 345
    move-result-object p0

    .line 346
    check-cast p0, Llpe;

    .line 347
    .line 348
    iget-object p1, p1, Lbpg;->d:Llhz;

    .line 349
    .line 350
    const-string v0, "isValidByCollectionCutoff vertical not supported %s"

    .line 351
    .line 352
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :cond_b
    :goto_2
    return v2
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
