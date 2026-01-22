.class public final Louw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lotk;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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


# virtual methods
.method public final a(Lovb;)Lots;
    .locals 13

    .line 1
    const-string p0, "Connection"

    .line 2
    .line 3
    const-string v0, "close"

    .line 4
    .line 5
    const-string v1, "request"

    .line 6
    .line 7
    const-string v2, "HTTP "

    .line 8
    .line 9
    iget-object v3, p1, Lovb;->f:Loyz;

    .line 10
    .line 11
    invoke-static {v3}, Logo;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p1, Lovb;->b:Lotp;

    .line 15
    .line 16
    iget-object v4, p1, Lotp;->d:Lotq;

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v5

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    :try_start_0
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4

    .line 25
    .line 26
    .line 27
    :try_start_1
    iget-object v9, v3, Loyz;->e:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v9, v3, Loyz;->c:Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v9, v3, Loyz;->g:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-interface {v9, p1}, Louz;->i(Lotp;)V

    .line 34
    .line 35
    .line 36
    iget-object v9, v3, Loyz;->e:Ljava/lang/Object;

    .line 37
    .line 38
    iget-object v10, v3, Loyz;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v10, Loum;

    .line 41
    .line 42
    check-cast v9, Lotd;

    .line 43
    .line 44
    invoke-virtual {v9, v10, p1}, Lotd;->a(Loum;Lotp;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3

    .line 45
    .line 46
    .line 47
    :try_start_2
    iget-object v9, p1, Lotp;->b:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v9}, Lnxl;->F(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-eqz v9, :cond_2

    .line 54
    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    const-string v9, "100-continue"

    .line 58
    .line 59
    const-string v10, "Expect"

    .line 60
    .line 61
    invoke-virtual {p1, v10}, Lotp;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    invoke-static {v9, v10}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v9
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_4

    .line 69
    if-eqz v9, :cond_0

    .line 70
    .line 71
    :try_start_3
    iget-object v9, v3, Loyz;->g:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-interface {v9}, Louz;->h()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 74
    .line 75
    .line 76
    const/4 v9, 0x1

    .line 77
    :try_start_4
    invoke-virtual {v3, v9}, Loyz;->a(Z)Lotr;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    goto :goto_0

    .line 82
    :catch_0
    move-exception v1

    .line 83
    iget-object v4, v3, Loyz;->e:Ljava/lang/Object;

    .line 84
    .line 85
    iget-object v4, v3, Loyz;->c:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-virtual {v3, v1}, Loyz;->d(Ljava/io/IOException;)V

    .line 88
    .line 89
    .line 90
    throw v1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4

    .line 91
    :cond_0
    move-object v9, v8

    .line 92
    :goto_0
    if-nez v9, :cond_1

    .line 93
    .line 94
    :try_start_5
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iput-boolean v7, v3, Loyz;->b:Z

    .line 98
    .line 99
    iget-object v1, p1, Lotp;->d:Lotq;

    .line 100
    .line 101
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1}, Lotq;->a()J

    .line 105
    .line 106
    .line 107
    move-result-wide v10

    .line 108
    iget-object v1, v3, Loyz;->e:Ljava/lang/Object;

    .line 109
    .line 110
    iget-object v1, v3, Loyz;->c:Ljava/lang/Object;

    .line 111
    .line 112
    iget-object v1, v3, Loyz;->g:Ljava/lang/Object;

    .line 113
    .line 114
    invoke-interface {v1, p1, v10, v11}, Louz;->d(Lotp;J)Lozg;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    new-instance v12, Loug;

    .line 119
    .line 120
    invoke-direct {v12, v3, v1, v10, v11}, Loug;-><init>(Loyz;Lozg;J)V

    .line 121
    .line 122
    .line 123
    invoke-static {v12}, Lobr;->br(Lozg;)Loyk;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v4, v1}, Lotq;->b(Loyk;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v1}, Loyk;->close()V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_1
    invoke-virtual {v3}, Loyz;->c()V

    .line 135
    .line 136
    .line 137
    iget-object v1, v3, Loyz;->f:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v1, Loup;

    .line 140
    .line 141
    invoke-virtual {v1}, Loup;->i()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-nez v1, :cond_3

    .line 146
    .line 147
    invoke-virtual {v3}, Loyz;->b()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :catch_1
    move-exception v1

    .line 152
    goto :goto_2

    .line 153
    :cond_2
    :try_start_6
    invoke-virtual {v3}, Loyz;->c()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 154
    .line 155
    .line 156
    move-object v9, v8

    .line 157
    :cond_3
    :goto_1
    :try_start_7
    iget-object v1, v3, Loyz;->g:Ljava/lang/Object;

    .line 158
    .line 159
    invoke-interface {v1}, Louz;->g()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    .line 160
    .line 161
    .line 162
    move-object v1, v8

    .line 163
    goto :goto_3

    .line 164
    :catch_2
    move-exception v1

    .line 165
    :try_start_8
    iget-object v4, v3, Loyz;->e:Ljava/lang/Object;

    .line 166
    .line 167
    iget-object v4, v3, Loyz;->c:Ljava/lang/Object;

    .line 168
    .line 169
    invoke-virtual {v3, v1}, Loyz;->d(Ljava/io/IOException;)V

    .line 170
    .line 171
    .line 172
    throw v1
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_1

    .line 173
    :catch_3
    move-exception v1

    .line 174
    :try_start_9
    iget-object v4, v3, Loyz;->e:Ljava/lang/Object;

    .line 175
    .line 176
    iget-object v4, v3, Loyz;->c:Ljava/lang/Object;

    .line 177
    .line 178
    invoke-virtual {v3, v1}, Loyz;->d(Ljava/io/IOException;)V

    .line 179
    .line 180
    .line 181
    throw v1
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4

    .line 182
    :catch_4
    move-exception v1

    .line 183
    move-object v9, v8

    .line 184
    :goto_2
    instance-of v4, v1, Lovn;

    .line 185
    .line 186
    if-nez v4, :cond_f

    .line 187
    .line 188
    iget-boolean v4, v3, Loyz;->a:Z

    .line 189
    .line 190
    if-eqz v4, :cond_e

    .line 191
    .line 192
    :goto_3
    if-nez v9, :cond_4

    .line 193
    .line 194
    :try_start_a
    invoke-virtual {v3, v7}, Loyz;->a(Z)Lotr;

    .line 195
    .line 196
    .line 197
    move-result-object v9

    .line 198
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    :cond_4
    invoke-virtual {v9, p1}, Lotr;->f(Lotp;)V

    .line 202
    .line 203
    .line 204
    iget-object v4, v3, Loyz;->f:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v4, Loup;

    .line 207
    .line 208
    iget-object v4, v4, Loup;->d:Lotg;

    .line 209
    .line 210
    iput-object v4, v9, Lotr;->b:Lotg;

    .line 211
    .line 212
    iput-wide v5, v9, Lotr;->g:J

    .line 213
    .line 214
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 215
    .line 216
    .line 217
    move-result-wide v10

    .line 218
    iput-wide v10, v9, Lotr;->h:J

    .line 219
    .line 220
    invoke-virtual {v9}, Lotr;->a()Lots;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    iget v9, v4, Lots;->d:I

    .line 225
    .line 226
    const/16 v10, 0x64

    .line 227
    .line 228
    if-ne v9, v10, :cond_5

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_5
    const/16 v10, 0x66

    .line 232
    .line 233
    if-lt v9, v10, :cond_6

    .line 234
    .line 235
    const/16 v10, 0xc8

    .line 236
    .line 237
    if-ge v9, v10, :cond_6

    .line 238
    .line 239
    :goto_4
    invoke-virtual {v3, v7}, Loyz;->a(Z)Lotr;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    invoke-static {v4}, Logo;->b(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v4, p1}, Lotr;->f(Lotp;)V

    .line 247
    .line 248
    .line 249
    iget-object p1, v3, Loyz;->f:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast p1, Loup;

    .line 252
    .line 253
    iget-object p1, p1, Loup;->d:Lotg;

    .line 254
    .line 255
    iput-object p1, v4, Lotr;->b:Lotg;

    .line 256
    .line 257
    iput-wide v5, v4, Lotr;->g:J

    .line 258
    .line 259
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 260
    .line 261
    .line 262
    move-result-wide v5

    .line 263
    iput-wide v5, v4, Lotr;->h:J

    .line 264
    .line 265
    invoke-virtual {v4}, Lotr;->a()Lots;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    iget v9, v4, Lots;->d:I

    .line 270
    .line 271
    :cond_6
    iget-object p1, v3, Loyz;->e:Ljava/lang/Object;

    .line 272
    .line 273
    iget-object v5, v3, Loyz;->c:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast v5, Loum;

    .line 276
    .line 277
    check-cast p1, Lotd;

    .line 278
    .line 279
    invoke-virtual {p1, v5, v4}, Lotd;->b(Loum;Lots;)V

    .line 280
    .line 281
    .line 282
    new-instance p1, Lotr;

    .line 283
    .line 284
    invoke-direct {p1, v4}, Lotr;-><init>(Lots;)V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_6

    .line 285
    .line 286
    .line 287
    :try_start_b
    const-string v5, "Content-Type"

    .line 288
    .line 289
    invoke-static {v4, v5}, Lots;->a(Lots;Ljava/lang/String;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    iget-object v5, v3, Loyz;->g:Ljava/lang/Object;

    .line 293
    .line 294
    invoke-interface {v5, v4}, Louz;->a(Lots;)J

    .line 295
    .line 296
    .line 297
    move-result-wide v5

    .line 298
    iget-object v7, v3, Loyz;->g:Ljava/lang/Object;

    .line 299
    .line 300
    invoke-interface {v7, v4}, Louz;->e(Lots;)Lozi;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    new-instance v7, Louh;

    .line 305
    .line 306
    invoke-direct {v7, v3, v4, v5, v6}, Louh;-><init>(Loyz;Lozi;J)V

    .line 307
    .line 308
    .line 309
    new-instance v4, Lovc;

    .line 310
    .line 311
    new-instance v10, Lozc;

    .line 312
    .line 313
    invoke-direct {v10, v7}, Lozc;-><init>(Lozi;)V

    .line 314
    .line 315
    .line 316
    invoke-direct {v4, v5, v6, v10}, Lovc;-><init>(JLoyl;)V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_5

    .line 317
    .line 318
    .line 319
    :try_start_c
    iput-object v4, p1, Lotr;->c:Lotu;

    .line 320
    .line 321
    invoke-virtual {p1}, Lotr;->a()Lots;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    iget-object v4, p1, Lots;->a:Lotp;

    .line 326
    .line 327
    invoke-virtual {v4, p0}, Lotp;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    invoke-static {v0, v4}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 332
    .line 333
    .line 334
    move-result v4

    .line 335
    if-nez v4, :cond_7

    .line 336
    .line 337
    invoke-static {p1, p0}, Lots;->a(Lots;Ljava/lang/String;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object p0

    .line 341
    invoke-static {v0, p0}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 342
    .line 343
    .line 344
    move-result p0

    .line 345
    if-eqz p0, :cond_8

    .line 346
    .line 347
    :cond_7
    invoke-virtual {v3}, Loyz;->b()V

    .line 348
    .line 349
    .line 350
    :cond_8
    const/16 p0, 0xcc

    .line 351
    .line 352
    if-eq v9, p0, :cond_9

    .line 353
    .line 354
    const/16 p0, 0xcd

    .line 355
    .line 356
    if-ne v9, p0, :cond_c

    .line 357
    .line 358
    move v9, p0

    .line 359
    :cond_9
    iget-object p0, p1, Lots;->g:Lotu;

    .line 360
    .line 361
    if-eqz p0, :cond_a

    .line 362
    .line 363
    invoke-virtual {p0}, Lotu;->a()J

    .line 364
    .line 365
    .line 366
    move-result-wide v3

    .line 367
    goto :goto_5

    .line 368
    :cond_a
    const-wide/16 v3, -0x1

    .line 369
    .line 370
    :goto_5
    const-wide/16 v5, 0x0

    .line 371
    .line 372
    cmp-long p0, v3, v5

    .line 373
    .line 374
    if-lez p0, :cond_c

    .line 375
    .line 376
    new-instance p0, Ljava/net/ProtocolException;

    .line 377
    .line 378
    iget-object p1, p1, Lots;->g:Lotu;

    .line 379
    .line 380
    if-eqz p1, :cond_b

    .line 381
    .line 382
    invoke-virtual {p1}, Lotu;->a()J

    .line 383
    .line 384
    .line 385
    move-result-wide v3

    .line 386
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 387
    .line 388
    .line 389
    move-result-object v8

    .line 390
    :cond_b
    new-instance p1, Ljava/lang/StringBuilder;

    .line 391
    .line 392
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {p1, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    const-string v0, " had non-zero Content-Length: "

    .line 399
    .line 400
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    invoke-direct {p0, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    throw p0

    .line 414
    :cond_c
    return-object p1

    .line 415
    :catch_5
    move-exception p0

    .line 416
    iget-object p1, v3, Loyz;->e:Ljava/lang/Object;

    .line 417
    .line 418
    iget-object p1, v3, Loyz;->c:Ljava/lang/Object;

    .line 419
    .line 420
    invoke-virtual {v3, p0}, Loyz;->d(Ljava/io/IOException;)V

    .line 421
    .line 422
    .line 423
    throw p0
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_6

    .line 424
    :catch_6
    move-exception p0

    .line 425
    if-eqz v1, :cond_d

    .line 426
    .line 427
    invoke-static {v1, p0}, Lobr;->m(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 428
    .line 429
    .line 430
    throw v1

    .line 431
    :cond_d
    throw p0

    .line 432
    :cond_e
    throw v1

    .line 433
    :cond_f
    throw v1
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
