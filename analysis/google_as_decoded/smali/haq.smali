.class public final Lhaq;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmh;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lhaq;->a:Llph;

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

.method public static a(Lmns;)Lmns;
    .locals 9

    .line 1
    sget-object v0, Lkgs;->a:Lkgs;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lkgw;->a:Lkgw;

    .line 8
    .line 9
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lmnu;

    .line 14
    .line 15
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 16
    .line 17
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Lmns;->o()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v2, v1, Lmnu;->b:Lmnz;

    .line 27
    .line 28
    check-cast v2, Lkgw;

    .line 29
    .line 30
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Lkha;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    iput-object p0, v2, Lkgw;->c:Lkha;

    .line 40
    .line 41
    iget p0, v2, Lkgw;->b:I

    .line 42
    .line 43
    or-int/lit16 p0, p0, 0x100

    .line 44
    .line 45
    iput p0, v2, Lkgw;->b:I

    .line 46
    .line 47
    sget-object p0, Lkgx;->a:Lkgx;

    .line 48
    .line 49
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    iget-object v2, p0, Lmns;->b:Lmnz;

    .line 54
    .line 55
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0}, Lmns;->o()V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v2, p0, Lmns;->b:Lmnz;

    .line 65
    .line 66
    check-cast v2, Lkgx;

    .line 67
    .line 68
    iget v3, v2, Lkgx;->b:I

    .line 69
    .line 70
    or-int/lit8 v3, v3, 0x10

    .line 71
    .line 72
    iput v3, v2, Lkgx;->b:I

    .line 73
    .line 74
    const/4 v3, 0x1

    .line 75
    iput-boolean v3, v2, Lkgx;->d:Z

    .line 76
    .line 77
    sget-object v2, Lkhe;->a:Lkhe;

    .line 78
    .line 79
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    sget-object v4, Lkhd;->a:Lkhd;

    .line 84
    .line 85
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 90
    .line 91
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-nez v5, :cond_2

    .line 96
    .line 97
    invoke-virtual {v4}, Lmns;->o()V

    .line 98
    .line 99
    .line 100
    :cond_2
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 101
    .line 102
    move-object v6, v5

    .line 103
    check-cast v6, Lkhd;

    .line 104
    .line 105
    iget v7, v6, Lkhd;->b:I

    .line 106
    .line 107
    or-int/2addr v7, v3

    .line 108
    iput v7, v6, Lkhd;->b:I

    .line 109
    .line 110
    const-string v7, "ScreenOcr"

    .line 111
    .line 112
    iput-object v7, v6, Lkhd;->c:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-nez v5, :cond_3

    .line 119
    .line 120
    invoke-virtual {v4}, Lmns;->o()V

    .line 121
    .line 122
    .line 123
    :cond_3
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 124
    .line 125
    check-cast v5, Lkhd;

    .line 126
    .line 127
    iget-object v6, v5, Lkhd;->d:Lmoo;

    .line 128
    .line 129
    invoke-interface {v6}, Lmoo;->c()Z

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    if-nez v8, :cond_4

    .line 134
    .line 135
    invoke-static {v6}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    iput-object v6, v5, Lkhd;->d:Lmoo;

    .line 140
    .line 141
    :cond_4
    iget-object v5, v5, Lkhd;->d:Lmoo;

    .line 142
    .line 143
    invoke-interface {v5, v7}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    iget-object v5, v2, Lmns;->b:Lmnz;

    .line 147
    .line 148
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    if-nez v5, :cond_5

    .line 153
    .line 154
    invoke-virtual {v2}, Lmns;->o()V

    .line 155
    .line 156
    .line 157
    :cond_5
    iget-object v5, v2, Lmns;->b:Lmnz;

    .line 158
    .line 159
    check-cast v5, Lkhe;

    .line 160
    .line 161
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    check-cast v4, Lkhd;

    .line 166
    .line 167
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v5}, Lkhe;->a()V

    .line 171
    .line 172
    .line 173
    iget-object v5, v5, Lkhe;->b:Lmoo;

    .line 174
    .line 175
    invoke-interface {v5, v4}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    iget-object v4, p0, Lmns;->b:Lmnz;

    .line 179
    .line 180
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-nez v4, :cond_6

    .line 185
    .line 186
    invoke-virtual {p0}, Lmns;->o()V

    .line 187
    .line 188
    .line 189
    :cond_6
    iget-object v4, p0, Lmns;->b:Lmnz;

    .line 190
    .line 191
    check-cast v4, Lkgx;

    .line 192
    .line 193
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    check-cast v2, Lkhe;

    .line 198
    .line 199
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    iput-object v2, v4, Lkgx;->c:Lkhe;

    .line 203
    .line 204
    iget v2, v4, Lkgx;->b:I

    .line 205
    .line 206
    or-int/lit8 v2, v2, 0x8

    .line 207
    .line 208
    iput v2, v4, Lkgx;->b:I

    .line 209
    .line 210
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 211
    .line 212
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    if-nez v2, :cond_7

    .line 217
    .line 218
    invoke-virtual {v1}, Lmns;->o()V

    .line 219
    .line 220
    .line 221
    :cond_7
    iget-object v2, v1, Lmnu;->b:Lmnz;

    .line 222
    .line 223
    check-cast v2, Lkgw;

    .line 224
    .line 225
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    check-cast p0, Lkgx;

    .line 230
    .line 231
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    iput-object p0, v2, Lkgw;->d:Lkgx;

    .line 235
    .line 236
    iget p0, v2, Lkgw;->b:I

    .line 237
    .line 238
    const v4, 0x8000

    .line 239
    .line 240
    .line 241
    or-int/2addr p0, v4

    .line 242
    iput p0, v2, Lkgw;->b:I

    .line 243
    .line 244
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 245
    .line 246
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 247
    .line 248
    .line 249
    move-result p0

    .line 250
    if-nez p0, :cond_8

    .line 251
    .line 252
    invoke-virtual {v0}, Lmns;->o()V

    .line 253
    .line 254
    .line 255
    :cond_8
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 256
    .line 257
    check-cast p0, Lkgs;

    .line 258
    .line 259
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    check-cast v1, Lkgw;

    .line 264
    .line 265
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 266
    .line 267
    .line 268
    iput-object v1, p0, Lkgs;->e:Lkgw;

    .line 269
    .line 270
    iget v1, p0, Lkgs;->b:I

    .line 271
    .line 272
    or-int/2addr v1, v3

    .line 273
    iput v1, p0, Lkgs;->b:I

    .line 274
    .line 275
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 276
    .line 277
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 278
    .line 279
    .line 280
    move-result p0

    .line 281
    if-nez p0, :cond_9

    .line 282
    .line 283
    invoke-virtual {v0}, Lmns;->o()V

    .line 284
    .line 285
    .line 286
    :cond_9
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 287
    .line 288
    check-cast p0, Lkgs;

    .line 289
    .line 290
    const/4 v1, 0x6

    .line 291
    iput v1, p0, Lkgs;->c:I

    .line 292
    .line 293
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    iput-object v1, p0, Lkgs;->d:Ljava/lang/Object;

    .line 298
    .line 299
    return-object v0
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

.method public static b(Ljava/lang/String;Ljava/lang/String;ZLmns;)Lmns;
    .locals 6

    .line 1
    sget-object v0, Lkha;->a:Lkha;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 8
    .line 9
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lmns;->o()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 19
    .line 20
    check-cast v1, Lkha;

    .line 21
    .line 22
    iget v2, v1, Lkha;->b:I

    .line 23
    .line 24
    or-int/lit8 v2, v2, 0x8

    .line 25
    .line 26
    iput v2, v1, Lkha;->b:I

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    iput-boolean v2, v1, Lkha;->d:Z

    .line 30
    .line 31
    sget-object v1, Lkgi;->a:Lkgi;

    .line 32
    .line 33
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 38
    .line 39
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Lmns;->o()V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 49
    .line 50
    move-object v4, v3

    .line 51
    check-cast v4, Lkgi;

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    iget v5, v4, Lkgi;->b:I

    .line 57
    .line 58
    or-int/2addr v5, v2

    .line 59
    iput v5, v4, Lkgi;->b:I

    .line 60
    .line 61
    iput-object p0, v4, Lkgi;->c:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-nez p0, :cond_2

    .line 68
    .line 69
    invoke-virtual {v1}, Lmns;->o()V

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object p0, v1, Lmns;->b:Lmnz;

    .line 73
    .line 74
    move-object v3, p0

    .line 75
    check-cast v3, Lkgi;

    .line 76
    .line 77
    iget v4, v3, Lkgi;->b:I

    .line 78
    .line 79
    or-int/lit8 v4, v4, 0x2

    .line 80
    .line 81
    iput v4, v3, Lkgi;->b:I

    .line 82
    .line 83
    iput-object p1, v3, Lkgi;->d:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-nez p0, :cond_3

    .line 90
    .line 91
    invoke-virtual {v1}, Lmns;->o()V

    .line 92
    .line 93
    .line 94
    :cond_3
    iget-object p0, v1, Lmns;->b:Lmnz;

    .line 95
    .line 96
    move-object p1, p0

    .line 97
    check-cast p1, Lkgi;

    .line 98
    .line 99
    iget v3, p1, Lkgi;->b:I

    .line 100
    .line 101
    or-int/lit16 v3, v3, 0x800

    .line 102
    .line 103
    iput v3, p1, Lkgi;->b:I

    .line 104
    .line 105
    iput-boolean p2, p1, Lkgi;->e:Z

    .line 106
    .line 107
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    if-nez p0, :cond_4

    .line 112
    .line 113
    invoke-virtual {v1}, Lmns;->o()V

    .line 114
    .line 115
    .line 116
    :cond_4
    iget-object p0, v1, Lmns;->b:Lmnz;

    .line 117
    .line 118
    move-object p1, p0

    .line 119
    check-cast p1, Lkgi;

    .line 120
    .line 121
    iget p2, p1, Lkgi;->b:I

    .line 122
    .line 123
    const/high16 v3, 0x400000

    .line 124
    .line 125
    or-int/2addr p2, v3

    .line 126
    iput p2, p1, Lkgi;->b:I

    .line 127
    .line 128
    const/16 p2, 0x3e8

    .line 129
    .line 130
    iput p2, p1, Lkgi;->f:I

    .line 131
    .line 132
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    if-nez p0, :cond_5

    .line 137
    .line 138
    invoke-virtual {v1}, Lmns;->o()V

    .line 139
    .line 140
    .line 141
    :cond_5
    iget-object p0, v1, Lmns;->b:Lmnz;

    .line 142
    .line 143
    check-cast p0, Lkgi;

    .line 144
    .line 145
    invoke-virtual {p3}, Lmns;->j()Lmnz;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Lkgh;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    iput-object p1, p0, Lkgi;->g:Lkgh;

    .line 155
    .line 156
    iget p1, p0, Lkgi;->b:I

    .line 157
    .line 158
    const/high16 p2, 0x1000000

    .line 159
    .line 160
    or-int/2addr p1, p2

    .line 161
    iput p1, p0, Lkgi;->b:I

    .line 162
    .line 163
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 164
    .line 165
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    if-nez p0, :cond_6

    .line 170
    .line 171
    invoke-virtual {v0}, Lmns;->o()V

    .line 172
    .line 173
    .line 174
    :cond_6
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 175
    .line 176
    check-cast p0, Lkha;

    .line 177
    .line 178
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    check-cast p1, Lkgi;

    .line 183
    .line 184
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    .line 186
    .line 187
    iput-object p1, p0, Lkha;->c:Lkgi;

    .line 188
    .line 189
    iget p1, p0, Lkha;->b:I

    .line 190
    .line 191
    or-int/2addr p1, v2

    .line 192
    iput p1, p0, Lkha;->b:I

    .line 193
    .line 194
    return-object v0
    .line 195
    .line 196
    .line 197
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
.end method
