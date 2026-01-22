.class public final synthetic Lifj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# direct methods
.method public synthetic constructor <init>()V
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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    sget-object p0, Llxa;->a:Llxa;

    .line 4
    .line 5
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    move-wide v2, v0

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_c

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Lhvn;

    .line 27
    .line 28
    sget-object v5, Llwz;->a:Llwz;

    .line 29
    .line 30
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    sget-object v6, Llwo;->a:Llwo;

    .line 35
    .line 36
    invoke-virtual {v6}, Lmnz;->createBuilder()Lmns;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    iget-object v7, v4, Lhvn;->c:Lhvs;

    .line 41
    .line 42
    if-nez v7, :cond_0

    .line 43
    .line 44
    sget-object v7, Lhvs;->a:Lhvs;

    .line 45
    .line 46
    :cond_0
    iget-object v7, v7, Lhvs;->d:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 49
    .line 50
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-nez v8, :cond_1

    .line 55
    .line 56
    invoke-virtual {v6}, Lmns;->o()V

    .line 57
    .line 58
    .line 59
    :cond_1
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 60
    .line 61
    move-object v9, v8

    .line 62
    check-cast v9, Llwo;

    .line 63
    .line 64
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget v10, v9, Llwo;->b:I

    .line 68
    .line 69
    or-int/lit8 v10, v10, 0x4

    .line 70
    .line 71
    iput v10, v9, Llwo;->b:I

    .line 72
    .line 73
    iput-object v7, v9, Llwo;->e:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v7, v4, Lhvn;->c:Lhvs;

    .line 76
    .line 77
    if-nez v7, :cond_2

    .line 78
    .line 79
    sget-object v7, Lhvs;->a:Lhvs;

    .line 80
    .line 81
    :cond_2
    iget-object v7, v7, Lhvs;->c:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-nez v8, :cond_3

    .line 88
    .line 89
    invoke-virtual {v6}, Lmns;->o()V

    .line 90
    .line 91
    .line 92
    :cond_3
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 93
    .line 94
    move-object v9, v8

    .line 95
    check-cast v9, Llwo;

    .line 96
    .line 97
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    iget v10, v9, Llwo;->b:I

    .line 101
    .line 102
    or-int/lit8 v10, v10, 0x1

    .line 103
    .line 104
    iput v10, v9, Llwo;->b:I

    .line 105
    .line 106
    iput-object v7, v9, Llwo;->c:Ljava/lang/String;

    .line 107
    .line 108
    iget v7, v4, Lhvn;->f:I

    .line 109
    .line 110
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    if-nez v8, :cond_4

    .line 115
    .line 116
    invoke-virtual {v6}, Lmns;->o()V

    .line 117
    .line 118
    .line 119
    :cond_4
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 120
    .line 121
    move-object v9, v8

    .line 122
    check-cast v9, Llwo;

    .line 123
    .line 124
    iget v10, v9, Llwo;->b:I

    .line 125
    .line 126
    or-int/lit8 v10, v10, 0x2

    .line 127
    .line 128
    iput v10, v9, Llwo;->b:I

    .line 129
    .line 130
    iput v7, v9, Llwo;->d:I

    .line 131
    .line 132
    iget-wide v9, v4, Lhvn;->d:J

    .line 133
    .line 134
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 135
    .line 136
    .line 137
    move-result v7

    .line 138
    if-nez v7, :cond_5

    .line 139
    .line 140
    invoke-virtual {v6}, Lmns;->o()V

    .line 141
    .line 142
    .line 143
    :cond_5
    iget-object v7, v6, Lmns;->b:Lmnz;

    .line 144
    .line 145
    move-object v8, v7

    .line 146
    check-cast v8, Llwo;

    .line 147
    .line 148
    iget v11, v8, Llwo;->b:I

    .line 149
    .line 150
    or-int/lit8 v11, v11, 0x40

    .line 151
    .line 152
    iput v11, v8, Llwo;->b:I

    .line 153
    .line 154
    iput-wide v9, v8, Llwo;->i:J

    .line 155
    .line 156
    iget-object v8, v4, Lhvn;->e:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    if-nez v7, :cond_6

    .line 163
    .line 164
    invoke-virtual {v6}, Lmns;->o()V

    .line 165
    .line 166
    .line 167
    :cond_6
    iget-object v7, v6, Lmns;->b:Lmnz;

    .line 168
    .line 169
    check-cast v7, Llwo;

    .line 170
    .line 171
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    iget v9, v7, Llwo;->b:I

    .line 175
    .line 176
    or-int/lit16 v9, v9, 0x80

    .line 177
    .line 178
    iput v9, v7, Llwo;->b:I

    .line 179
    .line 180
    iput-object v8, v7, Llwo;->j:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {v6}, Lmns;->j()Lmnz;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    check-cast v6, Llwo;

    .line 187
    .line 188
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 189
    .line 190
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 191
    .line 192
    .line 193
    move-result v7

    .line 194
    if-nez v7, :cond_7

    .line 195
    .line 196
    invoke-virtual {v5}, Lmns;->o()V

    .line 197
    .line 198
    .line 199
    :cond_7
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 200
    .line 201
    move-object v8, v7

    .line 202
    check-cast v8, Llwz;

    .line 203
    .line 204
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    iput-object v6, v8, Llwz;->c:Llwo;

    .line 208
    .line 209
    iget v6, v8, Llwz;->b:I

    .line 210
    .line 211
    or-int/lit8 v6, v6, 0x1

    .line 212
    .line 213
    iput v6, v8, Llwz;->b:I

    .line 214
    .line 215
    iget-wide v8, v4, Lhvn;->h:J

    .line 216
    .line 217
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    if-nez v6, :cond_8

    .line 222
    .line 223
    invoke-virtual {v5}, Lmns;->o()V

    .line 224
    .line 225
    .line 226
    :cond_8
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 227
    .line 228
    move-object v7, v6

    .line 229
    check-cast v7, Llwz;

    .line 230
    .line 231
    iget v10, v7, Llwz;->b:I

    .line 232
    .line 233
    or-int/lit8 v10, v10, 0x2

    .line 234
    .line 235
    iput v10, v7, Llwz;->b:I

    .line 236
    .line 237
    iput-wide v8, v7, Llwz;->d:J

    .line 238
    .line 239
    iget-wide v7, v4, Lhvn;->g:J

    .line 240
    .line 241
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 242
    .line 243
    .line 244
    move-result v6

    .line 245
    if-nez v6, :cond_9

    .line 246
    .line 247
    invoke-virtual {v5}, Lmns;->o()V

    .line 248
    .line 249
    .line 250
    :cond_9
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 251
    .line 252
    check-cast v6, Llwz;

    .line 253
    .line 254
    iget v9, v6, Llwz;->b:I

    .line 255
    .line 256
    or-int/lit8 v9, v9, 0x4

    .line 257
    .line 258
    iput v9, v6, Llwz;->b:I

    .line 259
    .line 260
    iput-wide v7, v6, Llwz;->e:J

    .line 261
    .line 262
    iget-object v6, p0, Lmns;->b:Lmnz;

    .line 263
    .line 264
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    if-nez v6, :cond_a

    .line 269
    .line 270
    invoke-virtual {p0}, Lmns;->o()V

    .line 271
    .line 272
    .line 273
    :cond_a
    iget-object v6, p0, Lmns;->b:Lmnz;

    .line 274
    .line 275
    check-cast v6, Llxa;

    .line 276
    .line 277
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    check-cast v5, Llwz;

    .line 282
    .line 283
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    iget-object v7, v6, Llxa;->c:Lmoo;

    .line 287
    .line 288
    invoke-interface {v7}, Lmoo;->c()Z

    .line 289
    .line 290
    .line 291
    move-result v8

    .line 292
    if-nez v8, :cond_b

    .line 293
    .line 294
    invoke-static {v7}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    iput-object v7, v6, Llxa;->c:Lmoo;

    .line 299
    .line 300
    :cond_b
    iget-object v6, v6, Llxa;->c:Lmoo;

    .line 301
    .line 302
    invoke-interface {v6, v5}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    iget-wide v5, v4, Lhvn;->h:J

    .line 306
    .line 307
    add-long/2addr v0, v5

    .line 308
    iget-wide v4, v4, Lhvn;->g:J

    .line 309
    .line 310
    add-long/2addr v2, v4

    .line 311
    goto/16 :goto_0

    .line 312
    .line 313
    :cond_c
    iget-object p1, p0, Lmns;->b:Lmnz;

    .line 314
    .line 315
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 316
    .line 317
    .line 318
    move-result p1

    .line 319
    if-nez p1, :cond_d

    .line 320
    .line 321
    invoke-virtual {p0}, Lmns;->o()V

    .line 322
    .line 323
    .line 324
    :cond_d
    iget-object p1, p0, Lmns;->b:Lmnz;

    .line 325
    .line 326
    move-object v4, p1

    .line 327
    check-cast v4, Llxa;

    .line 328
    .line 329
    iget v5, v4, Llxa;->b:I

    .line 330
    .line 331
    or-int/lit8 v5, v5, 0x1

    .line 332
    .line 333
    iput v5, v4, Llxa;->b:I

    .line 334
    .line 335
    iput-wide v0, v4, Llxa;->d:J

    .line 336
    .line 337
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 338
    .line 339
    .line 340
    move-result p1

    .line 341
    if-nez p1, :cond_e

    .line 342
    .line 343
    invoke-virtual {p0}, Lmns;->o()V

    .line 344
    .line 345
    .line 346
    :cond_e
    iget-object p1, p0, Lmns;->b:Lmnz;

    .line 347
    .line 348
    check-cast p1, Llxa;

    .line 349
    .line 350
    iget v0, p1, Llxa;->b:I

    .line 351
    .line 352
    or-int/lit8 v0, v0, 0x2

    .line 353
    .line 354
    iput v0, p1, Llxa;->b:I

    .line 355
    .line 356
    iput-wide v2, p1, Llxa;->e:J

    .line 357
    .line 358
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    check-cast p0, Llxa;

    .line 363
    .line 364
    return-object p0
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
