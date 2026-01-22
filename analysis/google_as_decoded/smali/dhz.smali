.class public final Ldhz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldhx;


# static fields
.field private static final b:Llph;


# instance fields
.field public final a:Losh;

.field private final c:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldhz;->b:Llph;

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

.method public constructor <init>(Landroid/content/Context;Losh;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ldhz;->a:Losh;

    .line 5
    .line 6
    iput-object p1, p0, Ldhz;->c:Landroid/content/Context;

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
.method public final a(Lchu;ZZ)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-virtual {p1}, Lchu;->j()Lchq;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lchq;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    if-eq v0, p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ldhz;->b(Lchu;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    if-eqz p3, :cond_2

    .line 20
    .line 21
    check-cast p1, Lchj;

    .line 22
    .line 23
    iget-object p0, p0, Ldhz;->a:Losh;

    .line 24
    .line 25
    iget-object p2, p1, Lchj;->a:Lchz;

    .line 26
    .line 27
    iget-object p3, p1, Lchj;->c:Lj$/util/Optional;

    .line 28
    .line 29
    iget-object p1, p1, Lchj;->b:Ljava/util/Locale;

    .line 30
    .line 31
    iget-object v0, p0, Losh;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Ljava/util/EnumMap;

    .line 34
    .line 35
    invoke-virtual {p0, v0, p2, p1}, Losh;->l(Ljava/util/EnumMap;Lchz;Ljava/util/Locale;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p3}, Lj$/util/Optional;->isPresent()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Losh;->a:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-virtual {p3}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    check-cast p3, Lchz;

    .line 52
    .line 53
    check-cast v0, Ljava/util/EnumMap;

    .line 54
    .line 55
    invoke-virtual {p0, v0, p3, p1}, Losh;->l(Ljava/util/EnumMap;Lchz;Ljava/util/Locale;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    iget-object p0, p0, Losh;->e:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p0, Landroid/content/Context;

    .line 62
    .line 63
    const v0, 0x7f13008c

    .line 64
    .line 65
    .line 66
    invoke-static {p0, p1, v0}, Lws;->t(Landroid/content/Context;Ljava/util/Locale;I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    filled-new-array {p2, p3}, [Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    iget-object p0, p0, Losh;->e:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p0, Landroid/content/Context;

    .line 82
    .line 83
    const p1, 0x7f13008d

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    :goto_0
    return-object p0

    .line 99
    :cond_2
    const-string p0, ""

    .line 100
    .line 101
    return-object p0

    .line 102
    :cond_3
    check-cast p1, Lchp;

    .line 103
    .line 104
    iget-object v0, p1, Lchp;->a:Ljava/lang/String;

    .line 105
    .line 106
    new-instance v1, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p1, Lchp;->f:Lj$/util/Optional;

    .line 112
    .line 113
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 114
    .line 115
    invoke-virtual {v0, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Ljava/util/Locale;

    .line 120
    .line 121
    iget-object v2, p1, Lchp;->f:Lj$/util/Optional;

    .line 122
    .line 123
    invoke-virtual {v2}, Lj$/util/Optional;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_4

    .line 128
    .line 129
    sget-object v2, Ldhz;->b:Llph;

    .line 130
    .line 131
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Llpe;

    .line 136
    .line 137
    const-string v3, "expressiveCaptionFormat"

    .line 138
    .line 139
    const/16 v4, 0x51

    .line 140
    .line 141
    const-string v5, "com/google/android/apps/miphone/aiai/captions/ui/formatter/impl/CaptionsFormatterImpl"

    .line 142
    .line 143
    const-string v6, "CaptionsFormatterImpl.java"

    .line 144
    .line 145
    invoke-interface {v2, v5, v3, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    check-cast v2, Llpe;

    .line 150
    .line 151
    const-string v3, "expressiveCaptionFormat(): fallback locale to en-US"

    .line 152
    .line 153
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    :cond_4
    if-eqz p2, :cond_6

    .line 157
    .line 158
    iget-object p2, p1, Lchp;->d:Lj$/util/Optional;

    .line 159
    .line 160
    invoke-virtual {p2}, Lj$/util/Optional;->isPresent()Z

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    if-eqz p2, :cond_6

    .line 165
    .line 166
    iget-object p2, p1, Lchp;->d:Lj$/util/Optional;

    .line 167
    .line 168
    invoke-virtual {p2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    move-object v2, p2

    .line 173
    check-cast v2, Llmc;

    .line 174
    .line 175
    iget v2, v2, Llmc;->c:I

    .line 176
    .line 177
    const/4 v3, 0x0

    .line 178
    :goto_1
    if-ge v3, v2, :cond_6

    .line 179
    .line 180
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    check-cast v4, Lchd;

    .line 185
    .line 186
    iget v5, v4, Lchd;->c:I

    .line 187
    .line 188
    const/4 v6, 0x2

    .line 189
    if-ne v5, v6, :cond_5

    .line 190
    .line 191
    iget v5, v4, Lchd;->a:I

    .line 192
    .line 193
    iget v4, v4, Lchd;->b:I

    .line 194
    .line 195
    invoke-virtual {v1, v5, v4}, Ljava/lang/StringBuilder;->substring(II)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    invoke-virtual {v6, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    invoke-virtual {v1, v5, v4, v6}, Ljava/lang/StringBuilder;->replace(IILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_6
    if-eqz p3, :cond_7

    .line 210
    .line 211
    iget-object p1, p1, Lchp;->e:Lj$/util/Optional;

    .line 212
    .line 213
    new-instance p2, Ldhy;

    .line 214
    .line 215
    invoke-direct {p2, p0, v1, v0}, Ldhy;-><init>(Ldhz;Ljava/lang/StringBuilder;Ljava/util/Locale;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1, p2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 219
    .line 220
    .line 221
    :cond_7
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    return-object p0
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

.method public final b(Lchu;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lchu;->j()Lchq;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lchq;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_4

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 p0, 0x3

    .line 18
    if-eq v0, p0, :cond_1

    .line 19
    .line 20
    const/4 p0, 0x4

    .line 21
    if-eq v0, p0, :cond_0

    .line 22
    .line 23
    const-string p0, ""

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    check-cast p1, Lchs;

    .line 27
    .line 28
    iget-object p0, p1, Lchs;->a:Ljava/lang/String;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    check-cast p1, Lchl;

    .line 32
    .line 33
    iget-object p0, p1, Lchl;->a:Ljava/lang/String;

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_2
    check-cast p1, Lchh;

    .line 37
    .line 38
    invoke-virtual {p1}, Lchh;->b()Lj$/util/Optional;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    iget-object p0, p0, Ldhz;->c:Landroid/content/Context;

    .line 49
    .line 50
    invoke-virtual {p1}, Lchh;->e()Ljava/util/Locale;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p1}, Lchh;->d()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p1}, Lchh;->b()Lj$/util/Optional;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    filled-new-array {v1, p1}, [Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const v1, 0x7f1300ac

    .line 71
    .line 72
    .line 73
    invoke-static {p0, v0, v1, p1}, Lws;->u(Landroid/content/Context;Ljava/util/Locale;I[Ljava/lang/Object;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    iget-object p0, p0, Ldhz;->c:Landroid/content/Context;

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p1}, Lchh;->d()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const v0, 0x7f1300ad

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    :goto_0
    return-object p0

    .line 100
    :cond_4
    check-cast p1, Lchj;

    .line 101
    .line 102
    iget-object p0, p0, Ldhz;->a:Losh;

    .line 103
    .line 104
    iget-object v0, p1, Lchj;->a:Lchz;

    .line 105
    .line 106
    iget-object p1, p1, Lchj;->b:Ljava/util/Locale;

    .line 107
    .line 108
    iget-object v1, p0, Losh;->d:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v1, Ljava/util/EnumMap;

    .line 111
    .line 112
    invoke-virtual {p0, v1, v0, p1}, Losh;->l(Ljava/util/EnumMap;Lchz;Ljava/util/Locale;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_5
    check-cast p1, Lchp;

    .line 118
    .line 119
    iget-object p0, p1, Lchp;->a:Ljava/lang/String;

    .line 120
    .line 121
    return-object p0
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
.end method
