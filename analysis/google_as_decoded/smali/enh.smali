.class public final Lenh;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Z

.field final synthetic e:Lenk;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lenk;ZLoei;I)V
    .locals 0

    .line 1
    iput p5, p0, Lenh;->f:I

    iput-object p1, p0, Lenh;->c:Ljava/lang/String;

    iput-object p2, p0, Lenh;->e:Lenk;

    iput-boolean p3, p0, Lenh;->d:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZLenk;Loei;I)V
    .locals 0

    .line 2
    iput p5, p0, Lenh;->f:I

    iput-object p1, p0, Lenh;->c:Ljava/lang/String;

    iput-boolean p2, p0, Lenh;->d:Z

    iput-object p3, p0, Lenh;->e:Lenk;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lenh;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Lenh;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lenh;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Lenh;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lenh;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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
    .locals 14

    .line 1
    iget v0, p0, Lenh;->f:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    sget-object v0, Loeq;->a:Loeq;

    .line 9
    .line 10
    iget v4, p0, Lenh;->b:I

    .line 11
    .line 12
    if-eqz v4, :cond_1

    .line 13
    .line 14
    if-eq v4, v3, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-object v3, p0, Lenh;->a:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lenh;->c:Ljava/lang/String;

    .line 30
    .line 31
    new-instance v12, Lelm;

    .line 32
    .line 33
    invoke-static {p1}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const/4 v9, 0x0

    .line 38
    const/16 v10, 0x1e

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v8, 0x0

    .line 43
    move-object v4, v12

    .line 44
    invoke-direct/range {v4 .. v10}, Lelm;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;I)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lenh;->e:Lenk;

    .line 48
    .line 49
    iget-object v6, p0, Lenh;->c:Ljava/lang/String;

    .line 50
    .line 51
    iget-boolean v7, p0, Lenh;->d:Z

    .line 52
    .line 53
    new-instance v13, Leng;

    .line 54
    .line 55
    const/4 v10, 0x1

    .line 56
    const/4 v11, 0x0

    .line 57
    move-object v4, v13

    .line 58
    move-object v5, p1

    .line 59
    move-object v8, v12

    .line 60
    invoke-direct/range {v4 .. v11}, Leng;-><init>(Lenk;Ljava/lang/String;ZLelm;Loei;I[B)V

    .line 61
    .line 62
    .line 63
    iput-object v12, p0, Lenh;->a:Ljava/lang/Object;

    .line 64
    .line 65
    iput v3, p0, Lenh;->b:I

    .line 66
    .line 67
    iget-object p1, p1, Lenk;->b:Lokn;

    .line 68
    .line 69
    invoke-static {p1, v13, p0}, Ldph;->f(Lokn;Lofx;Loei;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eq p1, v0, :cond_3

    .line 74
    .line 75
    move-object v3, v12

    .line 76
    :goto_0
    iget-object p1, p0, Lenh;->c:Ljava/lang/String;

    .line 77
    .line 78
    iput-object v2, p0, Lenh;->a:Ljava/lang/Object;

    .line 79
    .line 80
    iput v1, p0, Lenh;->b:I

    .line 81
    .line 82
    check-cast v3, Lelm;

    .line 83
    .line 84
    invoke-virtual {v3, p1, p0}, Lelm;->c(Ljava/lang/String;Loei;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-ne p1, v0, :cond_2

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    :goto_1
    return-object p1

    .line 92
    :cond_3
    :goto_2
    return-object v0

    .line 93
    :cond_4
    sget-object v0, Loeq;->a:Loeq;

    .line 94
    .line 95
    iget v4, p0, Lenh;->b:I

    .line 96
    .line 97
    if-eqz v4, :cond_6

    .line 98
    .line 99
    if-eq v4, v3, :cond_5

    .line 100
    .line 101
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_5
    iget-object v3, p0, Lenh;->a:Ljava/lang/Object;

    .line 106
    .line 107
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_6
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    sget-object p1, Lenk;->a:Llph;

    .line 115
    .line 116
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iget-object v4, p0, Lenh;->c:Ljava/lang/String;

    .line 121
    .line 122
    iget-boolean v5, p0, Lenh;->d:Z

    .line 123
    .line 124
    const-string v6, "Setting %s to %s"

    .line 125
    .line 126
    invoke-interface {p1, v6, v4, v5}, Llpe;->H(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p0, Lenh;->c:Ljava/lang/String;

    .line 130
    .line 131
    new-instance v11, Lelm;

    .line 132
    .line 133
    invoke-static {p1}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    const/4 v9, 0x0

    .line 138
    const/16 v10, 0x1e

    .line 139
    .line 140
    const/4 v6, 0x0

    .line 141
    const/4 v7, 0x0

    .line 142
    const/4 v8, 0x0

    .line 143
    move-object v4, v11

    .line 144
    invoke-direct/range {v4 .. v10}, Lelm;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;I)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lenh;->e:Lenk;

    .line 148
    .line 149
    iget-object v6, p0, Lenh;->c:Ljava/lang/String;

    .line 150
    .line 151
    iget-boolean v7, p0, Lenh;->d:Z

    .line 152
    .line 153
    new-instance v12, Leng;

    .line 154
    .line 155
    const/4 v10, 0x0

    .line 156
    move-object v4, v12

    .line 157
    move-object v5, p1

    .line 158
    move-object v8, v11

    .line 159
    invoke-direct/range {v4 .. v10}, Leng;-><init>(Lenk;Ljava/lang/String;ZLelm;Loei;I)V

    .line 160
    .line 161
    .line 162
    iput-object v11, p0, Lenh;->a:Ljava/lang/Object;

    .line 163
    .line 164
    iput v3, p0, Lenh;->b:I

    .line 165
    .line 166
    iget-object p1, p1, Lenk;->b:Lokn;

    .line 167
    .line 168
    invoke-static {p1, v12, p0}, Ldph;->f(Lokn;Lofx;Loei;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    if-eq p1, v0, :cond_8

    .line 173
    .line 174
    move-object v3, v11

    .line 175
    :goto_3
    iget-object p1, p0, Lenh;->c:Ljava/lang/String;

    .line 176
    .line 177
    filled-new-array {p1}, [Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    iput-object v2, p0, Lenh;->a:Ljava/lang/Object;

    .line 182
    .line 183
    iput v1, p0, Lenh;->b:I

    .line 184
    .line 185
    check-cast v3, Lelm;

    .line 186
    .line 187
    invoke-virtual {v3, p1, p0}, Lelm;->b([Ljava/lang/String;Loei;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    if-ne p0, v0, :cond_7

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_7
    :goto_4
    sget-object p0, Locn;->a:Locn;

    .line 195
    .line 196
    return-object p0

    .line 197
    :cond_8
    :goto_5
    return-object v0
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 12

    .line 1
    iget p1, p0, Lenh;->f:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lenh;

    .line 6
    .line 7
    iget-object v1, p0, Lenh;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lenh;->e:Lenk;

    .line 10
    .line 11
    iget-boolean v3, p0, Lenh;->d:Z

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    move-object v0, p1

    .line 15
    move-object v4, p2

    .line 16
    invoke-direct/range {v0 .. v5}, Lenh;-><init>(Ljava/lang/String;Lenk;ZLoei;I)V

    .line 17
    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    new-instance p1, Lenh;

    .line 21
    .line 22
    iget-object v7, p0, Lenh;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-boolean v8, p0, Lenh;->d:Z

    .line 25
    .line 26
    iget-object v9, p0, Lenh;->e:Lenk;

    .line 27
    .line 28
    const/4 v11, 0x0

    .line 29
    move-object v6, p1

    .line 30
    move-object v10, p2

    .line 31
    invoke-direct/range {v6 .. v11}, Lenh;-><init>(Ljava/lang/String;ZLenk;Loei;I)V

    .line 32
    .line 33
    .line 34
    return-object p1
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
