.class public final Lbvj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lecz;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbvj;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lbvj;->a:Ljava/lang/Object;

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
.method public final a()I
    .locals 2

    .line 1
    iget v0, p0, Lbvj;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    iget-object p0, p0, Lbvj;->a:Ljava/lang/Object;

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, Ledc;->a()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_0
    check-cast p0, Labs;

    .line 16
    .line 17
    invoke-virtual {p0}, Labs;->w()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_1
    iget-object p0, p0, Lbvj;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Labs;

    .line 25
    .line 26
    invoke-virtual {p0}, Labs;->w()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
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
.end method

.method public final synthetic b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, Lbvj;->b:I

    .line 2
    .line 3
    const-string v1, "model"

    .line 4
    .line 5
    if-eqz v0, :cond_11

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v0, v2, :cond_d

    .line 9
    .line 10
    check-cast p1, Lgav;

    .line 11
    .line 12
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p1, Lgav;->e:Lgbh;

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    sget-object p1, Lgbh;->a:Lgbh;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lbvj;->a:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-interface {p0}, Ledc;->b()Lede;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object v0, Lbvy;->a:Ljava/lang/Boolean;

    .line 28
    .line 29
    iget-object v0, p1, Lgbh;->c:Lmoo;

    .line 30
    .line 31
    invoke-static {v0, p0}, Ldor;->o(Ljava/util/Collection;Lede;)Llhz;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-static {p0}, Ldor;->g(Ljava/util/Collection;)Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    iget p0, p1, Lgbh;->b:I

    .line 48
    .line 49
    and-int/lit8 v0, p0, 0x1

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    iget v0, p1, Lgbh;->d:I

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 v0, 0x3

    .line 57
    :goto_0
    move v6, v0

    .line 58
    and-int/lit8 v0, p0, 0x2

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    iget v0, p1, Lgbh;->e:I

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v0, 0x5

    .line 66
    :goto_1
    move v7, v0

    .line 67
    and-int/lit8 v0, p0, 0x4

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    iget v0, p1, Lgbh;->f:F

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    const/4 v0, 0x0

    .line 75
    :goto_2
    move v8, v0

    .line 76
    and-int/lit8 p0, p0, 0x20

    .line 77
    .line 78
    if-eqz p0, :cond_4

    .line 79
    .line 80
    iget p0, p1, Lgbh;->g:I

    .line 81
    .line 82
    invoke-static {p0}, Lgbj;->b(I)Lgbj;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-nez p0, :cond_5

    .line 87
    .line 88
    sget-object p0, Lgbj;->a:Lgbj;

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_4
    sget-object p0, Lgbj;->a:Lgbj;

    .line 92
    .line 93
    :cond_5
    :goto_3
    move-object v9, p0

    .line 94
    if-eqz v9, :cond_c

    .line 95
    .line 96
    iget-boolean v10, p1, Lgbh;->h:Z

    .line 97
    .line 98
    iget-object p0, p1, Lgbh;->i:Lmoo;

    .line 99
    .line 100
    invoke-static {p0}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-static {p0}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 105
    .line 106
    .line 107
    move-result-object v11

    .line 108
    iget p0, p1, Lgbh;->b:I

    .line 109
    .line 110
    and-int/lit16 p0, p0, 0x80

    .line 111
    .line 112
    if-eqz p0, :cond_6

    .line 113
    .line 114
    iget-boolean v2, p1, Lgbh;->j:Z

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_6
    sget-object p0, Lbvy;->a:Ljava/lang/Boolean;

    .line 118
    .line 119
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 120
    .line 121
    .line 122
    :goto_4
    move v12, v2

    .line 123
    if-eqz v4, :cond_8

    .line 124
    .line 125
    if-eqz v5, :cond_8

    .line 126
    .line 127
    if-nez v11, :cond_7

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_7
    new-instance p0, Lbvy;

    .line 131
    .line 132
    move-object v3, p0

    .line 133
    invoke-direct/range {v3 .. v12}, Lbvy;-><init>(Llhz;Llhz;IIFLgbj;ZLlhz;Z)V

    .line 134
    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_8
    :goto_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    if-nez v4, :cond_9

    .line 143
    .line 144
    const-string p1, " targets"

    .line 145
    .line 146
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    :cond_9
    if-nez v5, :cond_a

    .line 150
    .line 151
    const-string p1, " targetPackages"

    .line 152
    .line 153
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    :cond_a
    if-nez v11, :cond_b

    .line 157
    .line 158
    const-string p1, " languagesSupported"

    .line 159
    .line 160
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 164
    .line 165
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    const-string v0, "Missing required properties:"

    .line 170
    .line 171
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p1

    .line 179
    :cond_c
    new-instance p0, Ljava/lang/NullPointerException;

    .line 180
    .line 181
    const-string p1, "Null uiMode"

    .line 182
    .line 183
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p0

    .line 187
    :cond_d
    check-cast p1, Lgav;

    .line 188
    .line 189
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    iget-object v0, p1, Lgav;->d:Lgba;

    .line 193
    .line 194
    if-nez v0, :cond_e

    .line 195
    .line 196
    sget-object v0, Lgba;->b:Lgba;

    .line 197
    .line 198
    :cond_e
    iget-object p0, p0, Lbvj;->a:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast p0, Labs;

    .line 201
    .line 202
    invoke-virtual {p0, v0}, Labs;->x(Lgba;)Lbvw;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    iget-object p0, p0, Lbvw;->d:Lecm;

    .line 207
    .line 208
    if-eqz p0, :cond_10

    .line 209
    .line 210
    iget-object p1, p1, Lgav;->f:Lmoo;

    .line 211
    .line 212
    const-string v0, "getLocalesSupportedList(...)"

    .line 213
    .line 214
    invoke-static {p1, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-static {p1}, Lhgz;->D(Ljava/util/Collection;)Llhz;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    if-eqz p1, :cond_f

    .line 222
    .line 223
    new-instance v0, Lbvq;

    .line 224
    .line 225
    invoke-direct {v0, p0, p1}, Lbvq;-><init>(Lecm;Llhz;)V

    .line 226
    .line 227
    .line 228
    return-object v0

    .line 229
    :cond_f
    new-instance p0, Ljava/lang/NullPointerException;

    .line 230
    .line 231
    const-string p1, "Null supportedLocales"

    .line 232
    .line 233
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw p0

    .line 237
    :cond_10
    new-instance p0, Ljava/lang/NullPointerException;

    .line 238
    .line 239
    const-string p1, "Null target"

    .line 240
    .line 241
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw p0

    .line 245
    :cond_11
    check-cast p1, Lgav;

    .line 246
    .line 247
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    iget-object p1, p1, Lgav;->d:Lgba;

    .line 251
    .line 252
    if-nez p1, :cond_12

    .line 253
    .line 254
    sget-object p1, Lgba;->b:Lgba;

    .line 255
    .line 256
    :cond_12
    iget-object p0, p0, Lbvj;->a:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast p0, Labs;

    .line 259
    .line 260
    invoke-virtual {p0, p1}, Labs;->x(Lgba;)Lbvw;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    return-object p0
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
.end method
