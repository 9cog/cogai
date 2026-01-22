.class public final synthetic Ldzz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhpw;


# instance fields
.field public final synthetic a:Leae;


# direct methods
.method public synthetic constructor <init>(Leae;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldzz;->a:Leae;

    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final synthetic a()V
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

.method public final b(Lnaa;)V
    .locals 10

    .line 1
    iget v0, p1, Lnaa;->b:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    iget-object p0, p0, Ldzz;->a:Leae;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x2

    .line 9
    if-eqz v1, :cond_b

    .line 10
    .line 11
    iget-object v0, p0, Leae;->b:Ldza;

    .line 12
    .line 13
    iget-object v1, p0, Leae;->e:Ldzr;

    .line 14
    .line 15
    sget-object v4, Ldzh;->a:Llph;

    .line 16
    .line 17
    iget-object v4, p1, Lnaa;->d:Lmzz;

    .line 18
    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    sget-object v4, Lmzz;->a:Lmzz;

    .line 22
    .line 23
    :cond_0
    iget v5, v4, Lmzz;->b:I

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    if-ne v5, v2, :cond_1

    .line 27
    .line 28
    move v7, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v7, v6

    .line 31
    :goto_0
    if-eqz v7, :cond_2

    .line 32
    .line 33
    iget-object v5, v4, Lmzz;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v5, Lmzk;

    .line 36
    .line 37
    iget-object v5, v5, Lmzk;->c:Lmoo;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    if-ne v5, v3, :cond_3

    .line 41
    .line 42
    iget-object v5, v4, Lmzz;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v5, Lmzw;

    .line 45
    .line 46
    iget-object v5, v5, Lmzw;->c:Lmoo;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    sget v5, Llgq;->d:I

    .line 50
    .line 51
    sget-object v5, Llmc;->a:Llgq;

    .line 52
    .line 53
    :goto_1
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    if-nez v8, :cond_8

    .line 58
    .line 59
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    xor-int/lit8 v6, v7, 0x1

    .line 70
    .line 71
    iget-object v1, v1, Ldzr;->a:Lluc;

    .line 72
    .line 73
    iget-wide v8, v1, Lluc;->a:J

    .line 74
    .line 75
    if-eqz v7, :cond_5

    .line 76
    .line 77
    iget v1, v4, Lmzz;->b:I

    .line 78
    .line 79
    if-ne v1, v2, :cond_4

    .line 80
    .line 81
    iget-object v1, v4, Lmzz;->c:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v1, Lmzk;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    sget-object v1, Lmzk;->a:Lmzk;

    .line 87
    .line 88
    :goto_2
    iget-object v1, v1, Lmzk;->f:Lnaf;

    .line 89
    .line 90
    if-nez v1, :cond_7

    .line 91
    .line 92
    sget-object v1, Lnaf;->a:Lnaf;

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_5
    iget v1, v4, Lmzz;->b:I

    .line 96
    .line 97
    if-ne v1, v3, :cond_6

    .line 98
    .line 99
    iget-object v1, v4, Lmzz;->c:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v1, Lmzw;

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_6
    sget-object v1, Lmzw;->a:Lmzw;

    .line 105
    .line 106
    :goto_3
    iget-object v1, v1, Lmzw;->e:Lnaf;

    .line 107
    .line 108
    if-nez v1, :cond_7

    .line 109
    .line 110
    sget-object v1, Lnaf;->a:Lnaf;

    .line 111
    .line 112
    :cond_7
    :goto_4
    sget-wide v2, Ldzh;->b:D

    .line 113
    .line 114
    long-to-double v7, v8

    .line 115
    mul-double/2addr v2, v7

    .line 116
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MICROSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 117
    .line 118
    iget-wide v8, v1, Lnaf;->d:J

    .line 119
    .line 120
    invoke-virtual {v7, v8, v9}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 121
    .line 122
    .line 123
    move-result-wide v7

    .line 124
    long-to-double v7, v7

    .line 125
    sub-double/2addr v2, v7

    .line 126
    double-to-long v1, v2

    .line 127
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    new-instance v2, Ldyz;

    .line 136
    .line 137
    invoke-direct {v2, v5, v6, v1}, Ldyz;-><init>(Ljava/lang/String;ZLj$/util/Optional;)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v0, v2, v4}, Ldza;->a(Ldyz;Lmzz;)V

    .line 141
    .line 142
    .line 143
    :cond_8
    iget-object v0, p0, Leae;->b:Ldza;

    .line 144
    .line 145
    iget-object v1, p0, Leae;->o:Ljava/util/Locale;

    .line 146
    .line 147
    iget-object p1, p1, Lnaa;->d:Lmzz;

    .line 148
    .line 149
    if-nez p1, :cond_9

    .line 150
    .line 151
    sget-object p1, Lmzz;->a:Lmzz;

    .line 152
    .line 153
    :cond_9
    iget-object p1, p1, Lmzz;->f:Ljava/lang/String;

    .line 154
    .line 155
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-nez p1, :cond_a

    .line 164
    .line 165
    invoke-virtual {v1, v2}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-nez p1, :cond_a

    .line 170
    .line 171
    sget-object p1, Ldzh;->a:Llph;

    .line 172
    .line 173
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    check-cast p1, Llpe;

    .line 178
    .line 179
    const-string v3, "checkLocaleChanged"

    .line 180
    .line 181
    const/16 v4, 0x60

    .line 182
    .line 183
    const-string v5, "com/google/android/apps/miphone/aiai/common/asr/AsrUtils"

    .line 184
    .line 185
    const-string v6, "AsrUtils.java"

    .line 186
    .line 187
    invoke-interface {p1, v5, v3, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    check-cast p1, Llpe;

    .line 192
    .line 193
    const-string v3, "checkLocaleChanged(): recogntion locale changed from %s to %s"

    .line 194
    .line 195
    invoke-interface {p1, v3, v1, v2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    sget-object p1, Ldzi;->b:Ldzi;

    .line 199
    .line 200
    new-instance v1, Ldzj;

    .line 201
    .line 202
    invoke-direct {v1, v2, p1}, Ldzj;-><init>(Ljava/util/Locale;Ldzi;)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v0, v1}, Ldza;->c(Ldzj;)V

    .line 206
    .line 207
    .line 208
    move-object v1, v2

    .line 209
    :cond_a
    iput-object v1, p0, Leae;->o:Ljava/util/Locale;

    .line 210
    .line 211
    return-void

    .line 212
    :cond_b
    const/high16 v1, 0x1000000

    .line 213
    .line 214
    and-int/2addr v1, v0

    .line 215
    if-eqz v1, :cond_11

    .line 216
    .line 217
    iget-object v0, p0, Leae;->b:Ldza;

    .line 218
    .line 219
    iget-object v1, p0, Leae;->i:Llhz;

    .line 220
    .line 221
    iget-object p0, p0, Leae;->j:Lj$/util/Optional;

    .line 222
    .line 223
    sget-object v4, Ldzh;->a:Llph;

    .line 224
    .line 225
    iget-object p1, p1, Lnaa;->j:Lmzs;

    .line 226
    .line 227
    if-nez p1, :cond_c

    .line 228
    .line 229
    sget-object p1, Lmzs;->a:Lmzs;

    .line 230
    .line 231
    :cond_c
    invoke-virtual {p0}, Lj$/util/Optional;->isEmpty()Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    if-nez v4, :cond_d

    .line 236
    .line 237
    invoke-static {p1}, Ldzh;->c(Lmzs;)Z

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    if-eqz v4, :cond_d

    .line 242
    .line 243
    iget v4, p1, Lmzs;->b:I

    .line 244
    .line 245
    and-int/2addr v2, v4

    .line 246
    if-eqz v2, :cond_d

    .line 247
    .line 248
    invoke-static {v1, p1}, Ldzh;->b(Llhz;Lmzs;)Lj$/util/Optional;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v2}, Lj$/util/Optional;->isEmpty()Z

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    if-nez v4, :cond_d

    .line 257
    .line 258
    iget v4, p1, Lmzs;->d:I

    .line 259
    .line 260
    invoke-static {p1}, Ldzh;->a(Lmzs;)Ldzi;

    .line 261
    .line 262
    .line 263
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    check-cast p0, Ldzk;

    .line 271
    .line 272
    invoke-virtual {v2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    check-cast v2, Ljava/util/Locale;

    .line 277
    .line 278
    invoke-interface {p0}, Ldzk;->d()V

    .line 279
    .line 280
    .line 281
    :cond_d
    invoke-static {p1}, Ldzh;->c(Lmzs;)Z

    .line 282
    .line 283
    .line 284
    move-result p0

    .line 285
    if-eqz p0, :cond_13

    .line 286
    .line 287
    iget p0, p1, Lmzs;->b:I

    .line 288
    .line 289
    and-int/lit8 v2, p0, 0x1

    .line 290
    .line 291
    if-eqz v2, :cond_f

    .line 292
    .line 293
    iget v2, p1, Lmzs;->d:I

    .line 294
    .line 295
    invoke-static {v2}, Ldor;->B(I)I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-nez v2, :cond_e

    .line 300
    .line 301
    goto :goto_5

    .line 302
    :cond_e
    const/4 v4, 0x4

    .line 303
    if-ne v2, v4, :cond_f

    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_f
    :goto_5
    and-int/2addr p0, v3

    .line 307
    if-eqz p0, :cond_13

    .line 308
    .line 309
    iget p0, p1, Lmzs;->f:I

    .line 310
    .line 311
    invoke-static {p0}, Ldor;->B(I)I

    .line 312
    .line 313
    .line 314
    move-result p0

    .line 315
    if-nez p0, :cond_10

    .line 316
    .line 317
    goto :goto_7

    .line 318
    :cond_10
    if-ne p0, v3, :cond_13

    .line 319
    .line 320
    :goto_6
    invoke-static {v1, p1}, Ldzh;->b(Llhz;Lmzs;)Lj$/util/Optional;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    invoke-virtual {p0}, Lj$/util/Optional;->isEmpty()Z

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    if-nez v1, :cond_13

    .line 329
    .line 330
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    check-cast p0, Ljava/util/Locale;

    .line 335
    .line 336
    invoke-static {p1}, Ldzh;->a(Lmzs;)Ldzi;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    new-instance v1, Ldzj;

    .line 341
    .line 342
    invoke-direct {v1, p0, p1}, Ldzj;-><init>(Ljava/util/Locale;Ldzi;)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v0, v1}, Ldza;->c(Ldzj;)V

    .line 346
    .line 347
    .line 348
    return-void

    .line 349
    :cond_11
    and-int/lit8 p0, v0, 0x8

    .line 350
    .line 351
    if-eqz p0, :cond_13

    .line 352
    .line 353
    sget-object p0, Ldzh;->a:Llph;

    .line 354
    .line 355
    iget-object p0, p1, Lnaa;->e:Lmzj;

    .line 356
    .line 357
    if-nez p0, :cond_12

    .line 358
    .line 359
    sget-object p0, Lmzj;->a:Lmzj;

    .line 360
    .line 361
    :cond_12
    iget p0, p0, Lmzj;->c:I

    .line 362
    .line 363
    :cond_13
    :goto_7
    return-void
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

.method public final synthetic c()V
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

.method public final synthetic d(Lhqk;)V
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
