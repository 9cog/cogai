.class final Lfgc;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Lfgd;


# direct methods
.method public constructor <init>(Lfgd;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfgc;->c:Lfgd;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lokh;

    .line 2
    .line 3
    check-cast p2, Loei;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Locn;->a:Locn;

    .line 10
    .line 11
    check-cast p0, Lfgc;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lfgc;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Lfgc;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lfgc;->a:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_4

    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, Lfgc;->a:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_1

    .line 23
    .line 24
    :cond_1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lfgc;->c:Lfgd;

    .line 28
    .line 29
    iget-object v1, p1, Lfgd;->f:Lhdy;

    .line 30
    .line 31
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lexb;

    .line 36
    .line 37
    iget-boolean v1, v1, Lexb;->x:Z

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-object p1, p1, Lfgd;->g:Lj$/util/Optional;

    .line 42
    .line 43
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object p1, p0, Lfgc;->c:Lfgd;

    .line 47
    .line 48
    iget-object v1, p1, Lfgd;->j:Lpaq;

    .line 49
    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    iget-object p1, p1, Lfgd;->i:Ljava/util/Map;

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_7

    .line 59
    .line 60
    :cond_3
    iget-object v1, p0, Lfgc;->c:Lfgd;

    .line 61
    .line 62
    iput-object v1, p0, Lfgc;->a:Ljava/lang/Object;

    .line 63
    .line 64
    iput v2, p0, Lfgc;->b:I

    .line 65
    .line 66
    const-string p1, "refraction/refraction_model.tflite"

    .line 67
    .line 68
    :try_start_0
    iget-object v3, v1, Lfgd;->d:Landroid/content/Context;

    .line 69
    .line 70
    invoke-virtual {v3}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v3, p1}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string v3, "openFd(...)"

    .line 79
    .line 80
    invoke-static {p1, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v3, Ljava/io/FileInputStream;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-direct {v3, v4}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-static {v3}, Lj$/nio/channels/DesugarChannels;->convertMaybeLegacyFileChannelFromLibrary(Ljava/nio/channels/FileChannel;)Ljava/nio/channels/FileChannel;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    const-string v4, "getChannel(...)"

    .line 101
    .line 102
    invoke-static {v3, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 106
    .line 107
    .line 108
    move-result-wide v6

    .line 109
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getDeclaredLength()J

    .line 110
    .line 111
    .line 112
    move-result-wide v8

    .line 113
    sget-object v5, Ljava/nio/channels/FileChannel$MapMode;->READ_ONLY:Ljava/nio/channels/FileChannel$MapMode;

    .line 114
    .line 115
    move-object v4, v3

    .line 116
    invoke-virtual/range {v4 .. v9}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    const-string v5, "map(...)"

    .line 121
    .line 122
    invoke-static {v4, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Ljava/nio/channels/FileChannel;->close()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->close()V

    .line 129
    .line 130
    .line 131
    new-instance p1, Lpap;

    .line 132
    .line 133
    invoke-direct {p1}, Lpap;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-static {v4, p1}, Lobr;->bi(Ljava/nio/ByteBuffer;Lpap;)Lpaq;

    .line 137
    .line 138
    .line 139
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 140
    goto :goto_0

    .line 141
    :catch_0
    move-exception p1

    .line 142
    sget-object v3, Lfli;->a:Llph;

    .line 143
    .line 144
    invoke-virtual {v3}, Llns;->g()Lloq;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    check-cast v3, Llpe;

    .line 149
    .line 150
    invoke-interface {v3, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Llpe;

    .line 155
    .line 156
    const-string v3, "Refraction: Failed to load model"

    .line 157
    .line 158
    invoke-interface {p1, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const/4 p1, 0x0

    .line 162
    :goto_0
    if-eq p1, v0, :cond_8

    .line 163
    .line 164
    :goto_1
    check-cast p1, Lpaq;

    .line 165
    .line 166
    sget-object v3, Lfgd;->a:Lj$/time/Duration;

    .line 167
    .line 168
    check-cast v1, Lfgd;

    .line 169
    .line 170
    iput-object p1, v1, Lfgd;->j:Lpaq;

    .line 171
    .line 172
    iget-object p1, p0, Lfgc;->c:Lfgd;

    .line 173
    .line 174
    iput-object p1, p0, Lfgc;->a:Ljava/lang/Object;

    .line 175
    .line 176
    const/4 v1, 0x2

    .line 177
    iput v1, p0, Lfgc;->b:I

    .line 178
    .line 179
    sget-object v1, Lodd;->a:Lodd;

    .line 180
    .line 181
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 182
    .line 183
    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 184
    .line 185
    .line 186
    const-string v4, "refraction/refraction_vocab.txt"

    .line 187
    .line 188
    :try_start_1
    new-instance v5, Ljava/io/BufferedReader;

    .line 189
    .line 190
    new-instance v6, Ljava/io/InputStreamReader;

    .line 191
    .line 192
    iget-object v7, p1, Lfgd;->d:Landroid/content/Context;

    .line 193
    .line 194
    invoke-virtual {v7}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    invoke-virtual {v7, v4}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-direct {v6, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 203
    .line 204
    .line 205
    invoke-direct {v5, v6}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 206
    .line 207
    .line 208
    invoke-virtual {v5}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    const/4 v6, 0x0

    .line 213
    :goto_2
    if-eqz v4, :cond_4

    .line 214
    .line 215
    new-instance v7, Ljava/lang/Integer;

    .line 216
    .line 217
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v3, v4, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v5}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    add-int/2addr v6, v2

    .line 228
    goto :goto_2

    .line 229
    :cond_4
    invoke-virtual {v5}, Ljava/io/BufferedReader;->close()V

    .line 230
    .line 231
    .line 232
    invoke-interface {v3}, Ljava/util/Map;->size()I

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    const/16 v5, 0xc8

    .line 237
    .line 238
    if-eq v4, v5, :cond_5

    .line 239
    .line 240
    sget-object v3, Lfli;->a:Llph;

    .line 241
    .line 242
    invoke-virtual {v3}, Llns;->g()Lloq;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    check-cast v3, Llpe;

    .line 247
    .line 248
    const-string v4, "Refraction: Vocab file was incomplete or corrupt"

    .line 249
    .line 250
    invoke-interface {v3, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    goto :goto_3

    .line 254
    :cond_5
    move-object v1, v3

    .line 255
    goto :goto_3

    .line 256
    :catch_1
    move-exception v3

    .line 257
    sget-object v4, Lfli;->a:Llph;

    .line 258
    .line 259
    invoke-virtual {v4}, Llns;->g()Lloq;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    check-cast v4, Llpe;

    .line 264
    .line 265
    invoke-interface {v4, v3}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    check-cast v3, Llpe;

    .line 270
    .line 271
    const-string v4, "Refraction: Failed to load vocab"

    .line 272
    .line 273
    invoke-interface {v3, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    :goto_3
    if-eq v1, v0, :cond_8

    .line 277
    .line 278
    move-object v0, p1

    .line 279
    move-object p1, v1

    .line 280
    :goto_4
    check-cast p1, Ljava/util/Map;

    .line 281
    .line 282
    sget-object v1, Lfgd;->a:Lj$/time/Duration;

    .line 283
    .line 284
    check-cast v0, Lfgd;

    .line 285
    .line 286
    iput-object p1, v0, Lfgd;->i:Ljava/util/Map;

    .line 287
    .line 288
    iget-object p0, p0, Lfgc;->c:Lfgd;

    .line 289
    .line 290
    sget-object p1, Lbgp;->a:Lbgp;

    .line 291
    .line 292
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    sget-object v0, Lmrz;->Y:Lmrz;

    .line 297
    .line 298
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 299
    .line 300
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    if-nez v1, :cond_6

    .line 305
    .line 306
    invoke-virtual {p1}, Lmns;->o()V

    .line 307
    .line 308
    .line 309
    :cond_6
    iget-object p0, p0, Lfgd;->h:Legr;

    .line 310
    .line 311
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 312
    .line 313
    check-cast v1, Lbgp;

    .line 314
    .line 315
    iget v0, v0, Lmrz;->bu:I

    .line 316
    .line 317
    iput v0, v1, Lbgp;->c:I

    .line 318
    .line 319
    iget v0, v1, Lbgp;->b:I

    .line 320
    .line 321
    or-int/2addr v0, v2

    .line 322
    iput v0, v1, Lbgp;->b:I

    .line 323
    .line 324
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    check-cast p1, Lbgp;

    .line 329
    .line 330
    invoke-interface {p0, p1}, Legr;->s(Lbgp;)V

    .line 331
    .line 332
    .line 333
    :cond_7
    sget-object p0, Locn;->a:Locn;

    .line 334
    .line 335
    return-object p0

    .line 336
    :cond_8
    return-object v0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 0

    .line 1
    new-instance p1, Lfgc;

    .line 2
    .line 3
    iget-object p0, p0, Lfgc;->c:Lfgd;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lfgc;-><init>(Lfgd;Loei;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
