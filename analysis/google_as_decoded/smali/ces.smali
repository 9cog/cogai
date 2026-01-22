.class public final synthetic Lces;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lcev;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcev;I)V
    .locals 0

    .line 1
    iput p2, p0, Lces;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lces;->a:Lcev;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 12

    .line 1
    const-string v0, "SoundRecognitionSessionImpl.java"

    .line 2
    .line 3
    const-string v1, "runSoundRecognition"

    .line 4
    .line 5
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionSessionImpl"

    .line 6
    .line 7
    iget v3, p0, Lces;->b:I

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v3, :cond_2

    .line 11
    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    .line 14
    iget-object p0, p0, Lces;->a:Lcev;

    .line 15
    .line 16
    :try_start_0
    iget-boolean v0, p0, Lcev;->h:Z

    .line 17
    .line 18
    iget-object v1, p0, Lcev;->e:Lcej;

    .line 19
    .line 20
    iget-object v2, p0, Lcev;->f:Lj$/util/Optional;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2}, Lj$/util/Optional;->isPresent()Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0, p1}, Lcej;->d(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :cond_0
    iput-object v1, p0, Lcev;->g:Lcej;

    .line 42
    .line 43
    iget-object v0, p0, Lcev;->g:Lcej;

    .line 44
    .line 45
    iget-object v1, p0, Lcev;->b:Lcef;

    .line 46
    .line 47
    invoke-interface {v1}, Lcef;->f()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-interface {v0, p1, v1}, Lcej;->c(Ljava/lang/String;Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    sget-object p0, Lmai;->a:Lman;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catch_0
    move-exception p1

    .line 58
    iget-object p0, p0, Lcev;->g:Lcej;

    .line 59
    .line 60
    instance-of p0, p0, Lceo;

    .line 61
    .line 62
    if-eq v4, p0, :cond_1

    .line 63
    .line 64
    const/4 p0, 0x4

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const/4 p0, 0x3

    .line 67
    :goto_0
    new-instance v0, Lceb;

    .line 68
    .line 69
    const-string v1, "Failed to initialize Sound Recognition session"

    .line 70
    .line 71
    invoke-direct {v0, v1, p1, p0}, Lceb;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 72
    .line 73
    .line 74
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    :goto_1
    return-object p0

    .line 79
    :cond_2
    check-cast p1, Ljava/lang/Void;

    .line 80
    .line 81
    iget-object p0, p0, Lces;->a:Lcev;

    .line 82
    .line 83
    :try_start_1
    iget-object p1, p0, Lcev;->g:Lcej;

    .line 84
    .line 85
    invoke-interface {p1}, Lcej;->a()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    new-array v3, p1, [B

    .line 90
    .line 91
    const/4 v5, 0x0

    .line 92
    const-wide/16 v6, 0x0

    .line 93
    .line 94
    :goto_2
    move v8, v5

    .line 95
    :cond_3
    iget-boolean v9, p0, Lcev;->l:Z

    .line 96
    .line 97
    if-nez v9, :cond_5

    .line 98
    .line 99
    iget-object v9, p0, Lcev;->c:Ljava/io/InputStream;

    .line 100
    .line 101
    sub-int v10, p1, v8

    .line 102
    .line 103
    invoke-virtual {v9, v3, v8, v10}, Ljava/io/InputStream;->read([BII)I

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    const/4 v10, -0x1

    .line 108
    if-ne v9, v10, :cond_4

    .line 109
    .line 110
    sget-object p1, Lcev;->a:Llph;

    .line 111
    .line 112
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Llpe;

    .line 117
    .line 118
    const/16 v3, 0xd4

    .line 119
    .line 120
    invoke-interface {p1, v2, v1, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Llpe;

    .line 125
    .line 126
    const-string v3, "runSoundRecognition(): Reached end of inputStream"

    .line 127
    .line 128
    invoke-interface {p1, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_4
    add-int/2addr v8, v9

    .line 133
    if-ne v8, p1, :cond_3

    .line 134
    .line 135
    sget-wide v8, Lchw;->c:D

    .line 136
    .line 137
    int-to-double v10, p1

    .line 138
    mul-double/2addr v10, v8

    .line 139
    double-to-long v8, v10

    .line 140
    add-long/2addr v8, v6

    .line 141
    iget-object v10, p0, Lcev;->g:Lcej;

    .line 142
    .line 143
    invoke-static {v6, v7}, Lj$/time/Duration;->ofMillis(J)Lj$/time/Duration;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    invoke-static {v8, v9}, Lj$/time/Duration;->ofMillis(J)Lj$/time/Duration;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-interface {v10, v3, v6, v7}, Lcej;->b([BLj$/time/Duration;Lj$/time/Duration;)Lcee;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    iget-object v7, p0, Lcev;->b:Lcef;

    .line 156
    .line 157
    invoke-interface {v7, v6}, Lcef;->e(Lcee;)V

    .line 158
    .line 159
    .line 160
    iget-object v6, p0, Lcev;->i:Lj$/util/Optional;

    .line 161
    .line 162
    invoke-virtual {v6}, Lj$/util/Optional;->isPresent()Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lceb; {:try_start_1 .. :try_end_1} :catch_1

    .line 163
    .line 164
    .line 165
    move-wide v6, v8

    .line 166
    goto :goto_2

    .line 167
    :catch_1
    move-exception p0

    .line 168
    goto :goto_5

    .line 169
    :catch_2
    move-exception p1

    .line 170
    :try_start_2
    iget-boolean v3, p0, Lcev;->l:Z

    .line 171
    .line 172
    if-eqz v3, :cond_6

    .line 173
    .line 174
    sget-object p0, Lcev;->a:Llph;

    .line 175
    .line 176
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    check-cast p0, Llpe;

    .line 181
    .line 182
    const/16 p1, 0xf6

    .line 183
    .line 184
    invoke-interface {p0, v2, v1, p1, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    check-cast p0, Llpe;

    .line 189
    .line 190
    const-string p1, "runSoundRecognition(): Session is closed"

    .line 191
    .line 192
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_2
    .catch Lceb; {:try_start_2 .. :try_end_2} :catch_1

    .line 193
    .line 194
    .line 195
    :cond_5
    :goto_3
    sget-object p0, Lmai;->a:Lman;

    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_6
    :try_start_3
    iget-object p0, p0, Lcev;->g:Lcej;

    .line 199
    .line 200
    instance-of p0, p0, Lceo;

    .line 201
    .line 202
    if-eq v4, p0, :cond_7

    .line 203
    .line 204
    const/4 p0, 0x6

    .line 205
    goto :goto_4

    .line 206
    :cond_7
    const/4 p0, 0x5

    .line 207
    :goto_4
    new-instance v0, Lceb;

    .line 208
    .line 209
    const-string v1, "Failed to process inputStream"

    .line 210
    .line 211
    invoke-direct {v0, v1, p1, p0}, Lceb;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 212
    .line 213
    .line 214
    throw v0
    :try_end_3
    .catch Lceb; {:try_start_3 .. :try_end_3} :catch_1

    .line 215
    :goto_5
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    :goto_6
    return-object p0
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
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
.end method
