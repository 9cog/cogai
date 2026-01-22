.class final Leoi;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Leoj;


# direct methods
.method public constructor <init>(Leoj;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Leoi;->b:Leoj;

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
    check-cast p0, Leoi;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Leoi;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Leoi;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-eq v1, v3, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_8

    .line 16
    .line 17
    :cond_0
    :try_start_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto/16 :goto_7

    .line 23
    .line 24
    :cond_1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Leoi;->b:Leoj;

    .line 28
    .line 29
    iget-object v1, p1, Leoj;->c:Ljava/util/Map;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_2
    iget-object p1, p1, Leoj;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/4 v1, 0x3

    .line 41
    if-ge p1, v1, :cond_e

    .line 42
    .line 43
    :try_start_1
    invoke-static {}, Lhvd;->a()Lhvc;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1, v3}, Lhvc;->b(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Lhvc;->a()Lhvd;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v1, p0, Leoi;->b:Leoj;

    .line 55
    .line 56
    iget-object v1, v1, Leoj;->b:Lhwb;

    .line 57
    .line 58
    invoke-interface {v1, p1}, Lhwb;->f(Lhvd;)Lman;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v1, "getFileGroupsByFilter(...)"

    .line 63
    .line 64
    invoke-static {p1, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iput v3, p0, Leoi;->a:I

    .line 68
    .line 69
    invoke-static {p1, p0}, Logy;->ah(Lman;Loei;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, v0, :cond_3

    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_3
    :goto_0
    check-cast p1, Llgq;

    .line 77
    .line 78
    invoke-static {p1}, Logo;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    new-instance v1, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    :cond_4
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-eqz v3, :cond_c

    .line 95
    .line 96
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    check-cast v3, Lhug;

    .line 101
    .line 102
    iget v5, v3, Lhug;->g:I

    .line 103
    .line 104
    invoke-static {v5}, Ldor;->B(I)I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-nez v5, :cond_5

    .line 109
    .line 110
    :goto_2
    move-object v5, v4

    .line 111
    goto :goto_6

    .line 112
    :cond_5
    if-eq v5, v2, :cond_6

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_6
    iget-object v5, v3, Lhug;->h:Lmoo;

    .line 116
    .line 117
    const-string v6, "getFileList(...)"

    .line 118
    .line 119
    invoke-static {v5, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    :cond_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    if-eqz v6, :cond_a

    .line 131
    .line 132
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    check-cast v6, Lhue;

    .line 137
    .line 138
    iget-object v6, v6, Lhue;->d:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    invoke-virtual {v6}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    invoke-virtual {v6}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    const-string v8, "android"

    .line 153
    .line 154
    invoke-static {v7, v8}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v7

    .line 158
    if-eqz v7, :cond_9

    .line 159
    .line 160
    if-nez v6, :cond_8

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_8
    invoke-static {v6}, Leoj;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    goto :goto_4

    .line 168
    :cond_9
    :goto_3
    move-object v6, v4

    .line 169
    :goto_4
    if-eqz v6, :cond_7

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_a
    move-object v6, v4

    .line 173
    :goto_5
    if-nez v6, :cond_b

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_b
    new-instance v5, Locb;

    .line 177
    .line 178
    iget-object v7, v3, Lhug;->c:Ljava/lang/String;

    .line 179
    .line 180
    iget-wide v8, v3, Lhug;->i:J

    .line 181
    .line 182
    new-instance v3, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    const-string v7, "__"

    .line 191
    .line 192
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-direct {v5, v6, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :goto_6
    if-eqz v5, :cond_4

    .line 206
    .line 207
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_c
    invoke-static {v1}, Lobr;->F(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    iget-object v1, p0, Leoi;->b:Leoj;

    .line 216
    .line 217
    sget-object v3, Leoj;->a:Llph;

    .line 218
    .line 219
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    const-string v4, "Mdd file group map: %s"

    .line 224
    .line 225
    invoke-interface {v3, v4, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    iput-object p1, v1, Leoj;->c:Ljava/util/Map;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 229
    .line 230
    goto :goto_9

    .line 231
    :goto_7
    iget-object v1, p0, Leoi;->b:Leoj;

    .line 232
    .line 233
    iget-object v1, v1, Leoj;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 234
    .line 235
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    sget-object v3, Leoj;->a:Llph;

    .line 240
    .line 241
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    check-cast v3, Llpe;

    .line 246
    .line 247
    invoke-interface {v3, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    check-cast p1, Llpe;

    .line 252
    .line 253
    const-string v3, "Fail to get client file groups. Retry: %s times"

    .line 254
    .line 255
    invoke-interface {p1, v3, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 256
    .line 257
    .line 258
    iget-object p1, p0, Leoi;->b:Leoj;

    .line 259
    .line 260
    iput v2, p0, Leoi;->a:I

    .line 261
    .line 262
    invoke-virtual {p1, p0}, Leoj;->b(Loei;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    if-ne p1, v0, :cond_d

    .line 267
    .line 268
    return-object v0

    .line 269
    :cond_d
    :goto_8
    check-cast p1, Ljava/util/Map;

    .line 270
    .line 271
    :goto_9
    return-object p1

    .line 272
    :cond_e
    return-object v4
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 0

    .line 1
    new-instance p1, Leoi;

    .line 2
    .line 3
    iget-object p0, p0, Leoi;->b:Leoj;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Leoi;-><init>(Leoj;Loei;)V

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
