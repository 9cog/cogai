.class public final Lfao;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ljava/util/Map;

.field public static final b:Ljava/util/Map;

.field public static final c:Ljava/util/Map;

.field public static final d:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v1, v0, [Locb;

    .line 3
    .line 4
    sget-object v2, Lffu;->a:Lffu;

    .line 5
    .line 6
    sget-object v3, Lbgf;->c:Lbgf;

    .line 7
    .line 8
    new-instance v4, Locb;

    .line 9
    .line 10
    invoke-direct {v4, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    aput-object v4, v1, v2

    .line 15
    .line 16
    sget-object v3, Lffu;->c:Lffu;

    .line 17
    .line 18
    sget-object v4, Lbgf;->b:Lbgf;

    .line 19
    .line 20
    new-instance v5, Locb;

    .line 21
    .line 22
    invoke-direct {v5, v3, v4}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    aput-object v5, v1, v3

    .line 27
    .line 28
    sget-object v5, Lffu;->d:Lffu;

    .line 29
    .line 30
    new-instance v6, Locb;

    .line 31
    .line 32
    invoke-direct {v6, v5, v4}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 v5, 0x2

    .line 36
    aput-object v6, v1, v5

    .line 37
    .line 38
    sget-object v6, Lffu;->e:Lffu;

    .line 39
    .line 40
    new-instance v7, Locb;

    .line 41
    .line 42
    invoke-direct {v7, v6, v4}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    const/4 v4, 0x3

    .line 46
    aput-object v7, v1, v4

    .line 47
    .line 48
    sget-object v6, Lffu;->h:Lffu;

    .line 49
    .line 50
    sget-object v7, Lbgf;->e:Lbgf;

    .line 51
    .line 52
    new-instance v8, Locb;

    .line 53
    .line 54
    invoke-direct {v8, v6, v7}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    const/4 v6, 0x4

    .line 58
    aput-object v8, v1, v6

    .line 59
    .line 60
    sget-object v7, Lffu;->f:Lffu;

    .line 61
    .line 62
    sget-object v8, Lbgf;->d:Lbgf;

    .line 63
    .line 64
    new-instance v9, Locb;

    .line 65
    .line 66
    invoke-direct {v9, v7, v8}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/4 v7, 0x5

    .line 70
    aput-object v9, v1, v7

    .line 71
    .line 72
    sget-object v8, Lffu;->g:Lffu;

    .line 73
    .line 74
    sget-object v9, Lbgf;->f:Lbgf;

    .line 75
    .line 76
    new-instance v10, Locb;

    .line 77
    .line 78
    invoke-direct {v10, v8, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const/4 v8, 0x6

    .line 82
    aput-object v10, v1, v8

    .line 83
    .line 84
    invoke-static {v1}, Lobr;->D([Locb;)Ljava/util/Map;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    sput-object v1, Lfao;->a:Ljava/util/Map;

    .line 89
    .line 90
    sget-object v1, Lffe;->a:Lffe;

    .line 91
    .line 92
    sget-object v9, Lbgf;->g:Lbgf;

    .line 93
    .line 94
    new-instance v10, Locb;

    .line 95
    .line 96
    invoke-direct {v10, v1, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v1, v10, Locb;->a:Ljava/lang/Object;

    .line 100
    .line 101
    iget-object v9, v10, Locb;->b:Ljava/lang/Object;

    .line 102
    .line 103
    invoke-static {v1, v9}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const-string v9, "singletonMap(...)"

    .line 108
    .line 109
    invoke-static {v1, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    sput-object v1, Lfao;->b:Ljava/util/Map;

    .line 113
    .line 114
    new-array v1, v4, [Locb;

    .line 115
    .line 116
    sget-object v9, Lbgg;->b:Lbgg;

    .line 117
    .line 118
    new-instance v10, Locb;

    .line 119
    .line 120
    const-string v11, "home"

    .line 121
    .line 122
    invoke-direct {v10, v11, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    aput-object v10, v1, v2

    .line 126
    .line 127
    sget-object v9, Lbgg;->c:Lbgg;

    .line 128
    .line 129
    new-instance v10, Locb;

    .line 130
    .line 131
    const-string v11, "overview"

    .line 132
    .line 133
    invoke-direct {v10, v11, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    aput-object v10, v1, v3

    .line 137
    .line 138
    sget-object v9, Lbgg;->d:Lbgg;

    .line 139
    .line 140
    new-instance v10, Locb;

    .line 141
    .line 142
    const-string v11, "hotseat"

    .line 143
    .line 144
    invoke-direct {v10, v11, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    aput-object v10, v1, v5

    .line 148
    .line 149
    invoke-static {v1}, Lobr;->D([Locb;)Ljava/util/Map;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    sput-object v1, Lfao;->c:Ljava/util/Map;

    .line 154
    .line 155
    const/16 v1, 0x11

    .line 156
    .line 157
    new-array v1, v1, [Locb;

    .line 158
    .line 159
    sget-object v9, Lewe;->b:Lewe;

    .line 160
    .line 161
    iget-object v9, v9, Lewe;->s:Ljava/lang/String;

    .line 162
    .line 163
    sget-object v10, Lbgc;->b:Lbgc;

    .line 164
    .line 165
    new-instance v11, Locb;

    .line 166
    .line 167
    invoke-direct {v11, v9, v10}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    aput-object v11, v1, v2

    .line 171
    .line 172
    sget-object v2, Lewe;->c:Lewe;

    .line 173
    .line 174
    iget-object v2, v2, Lewe;->s:Ljava/lang/String;

    .line 175
    .line 176
    sget-object v9, Lbgc;->c:Lbgc;

    .line 177
    .line 178
    new-instance v10, Locb;

    .line 179
    .line 180
    invoke-direct {v10, v2, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    aput-object v10, v1, v3

    .line 184
    .line 185
    sget-object v2, Lewe;->d:Lewe;

    .line 186
    .line 187
    iget-object v2, v2, Lewe;->s:Ljava/lang/String;

    .line 188
    .line 189
    sget-object v3, Lbgc;->d:Lbgc;

    .line 190
    .line 191
    new-instance v9, Locb;

    .line 192
    .line 193
    invoke-direct {v9, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    aput-object v9, v1, v5

    .line 197
    .line 198
    sget-object v2, Lewe;->e:Lewe;

    .line 199
    .line 200
    iget-object v2, v2, Lewe;->s:Ljava/lang/String;

    .line 201
    .line 202
    sget-object v3, Lbgc;->e:Lbgc;

    .line 203
    .line 204
    new-instance v5, Locb;

    .line 205
    .line 206
    invoke-direct {v5, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    aput-object v5, v1, v4

    .line 210
    .line 211
    sget-object v2, Lewe;->f:Lewe;

    .line 212
    .line 213
    iget-object v2, v2, Lewe;->s:Ljava/lang/String;

    .line 214
    .line 215
    sget-object v3, Lbgc;->f:Lbgc;

    .line 216
    .line 217
    new-instance v4, Locb;

    .line 218
    .line 219
    invoke-direct {v4, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    aput-object v4, v1, v6

    .line 223
    .line 224
    sget-object v2, Lewe;->g:Lewe;

    .line 225
    .line 226
    iget-object v2, v2, Lewe;->s:Ljava/lang/String;

    .line 227
    .line 228
    sget-object v3, Lbgc;->g:Lbgc;

    .line 229
    .line 230
    new-instance v4, Locb;

    .line 231
    .line 232
    invoke-direct {v4, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    aput-object v4, v1, v7

    .line 236
    .line 237
    sget-object v2, Lewe;->h:Lewe;

    .line 238
    .line 239
    iget-object v2, v2, Lewe;->s:Ljava/lang/String;

    .line 240
    .line 241
    sget-object v3, Lbgc;->h:Lbgc;

    .line 242
    .line 243
    new-instance v4, Locb;

    .line 244
    .line 245
    invoke-direct {v4, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    aput-object v4, v1, v8

    .line 249
    .line 250
    sget-object v2, Lewe;->i:Lewe;

    .line 251
    .line 252
    iget-object v2, v2, Lewe;->s:Ljava/lang/String;

    .line 253
    .line 254
    sget-object v3, Lbgc;->i:Lbgc;

    .line 255
    .line 256
    new-instance v4, Locb;

    .line 257
    .line 258
    invoke-direct {v4, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    aput-object v4, v1, v0

    .line 262
    .line 263
    sget-object v0, Lewe;->j:Lewe;

    .line 264
    .line 265
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 266
    .line 267
    sget-object v2, Lbgc;->j:Lbgc;

    .line 268
    .line 269
    new-instance v3, Locb;

    .line 270
    .line 271
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    const/16 v0, 0x8

    .line 275
    .line 276
    aput-object v3, v1, v0

    .line 277
    .line 278
    sget-object v0, Lewe;->k:Lewe;

    .line 279
    .line 280
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 281
    .line 282
    sget-object v2, Lbgc;->k:Lbgc;

    .line 283
    .line 284
    new-instance v3, Locb;

    .line 285
    .line 286
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    const/16 v0, 0x9

    .line 290
    .line 291
    aput-object v3, v1, v0

    .line 292
    .line 293
    sget-object v0, Lewe;->l:Lewe;

    .line 294
    .line 295
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 296
    .line 297
    sget-object v2, Lbgc;->l:Lbgc;

    .line 298
    .line 299
    new-instance v3, Locb;

    .line 300
    .line 301
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    const/16 v0, 0xa

    .line 305
    .line 306
    aput-object v3, v1, v0

    .line 307
    .line 308
    sget-object v0, Lewe;->m:Lewe;

    .line 309
    .line 310
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 311
    .line 312
    sget-object v2, Lbgc;->m:Lbgc;

    .line 313
    .line 314
    new-instance v3, Locb;

    .line 315
    .line 316
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    const/16 v0, 0xb

    .line 320
    .line 321
    aput-object v3, v1, v0

    .line 322
    .line 323
    sget-object v0, Lewe;->n:Lewe;

    .line 324
    .line 325
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 326
    .line 327
    sget-object v2, Lbgc;->n:Lbgc;

    .line 328
    .line 329
    new-instance v3, Locb;

    .line 330
    .line 331
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    const/16 v0, 0xc

    .line 335
    .line 336
    aput-object v3, v1, v0

    .line 337
    .line 338
    sget-object v0, Lewe;->o:Lewe;

    .line 339
    .line 340
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 341
    .line 342
    sget-object v2, Lbgc;->o:Lbgc;

    .line 343
    .line 344
    new-instance v3, Locb;

    .line 345
    .line 346
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    const/16 v0, 0xd

    .line 350
    .line 351
    aput-object v3, v1, v0

    .line 352
    .line 353
    sget-object v0, Lewe;->p:Lewe;

    .line 354
    .line 355
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 356
    .line 357
    sget-object v2, Lbgc;->p:Lbgc;

    .line 358
    .line 359
    new-instance v3, Locb;

    .line 360
    .line 361
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    const/16 v0, 0xe

    .line 365
    .line 366
    aput-object v3, v1, v0

    .line 367
    .line 368
    sget-object v0, Lewe;->r:Lewe;

    .line 369
    .line 370
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 371
    .line 372
    sget-object v2, Lbgc;->r:Lbgc;

    .line 373
    .line 374
    new-instance v3, Locb;

    .line 375
    .line 376
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    const/16 v0, 0xf

    .line 380
    .line 381
    aput-object v3, v1, v0

    .line 382
    .line 383
    sget-object v0, Lewe;->q:Lewe;

    .line 384
    .line 385
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 386
    .line 387
    sget-object v2, Lbgc;->q:Lbgc;

    .line 388
    .line 389
    new-instance v3, Locb;

    .line 390
    .line 391
    invoke-direct {v3, v0, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    const/16 v0, 0x10

    .line 395
    .line 396
    aput-object v3, v1, v0

    .line 397
    .line 398
    invoke-static {v1}, Lobr;->D([Locb;)Ljava/util/Map;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    sput-object v0, Lfao;->d:Ljava/util/Map;

    .line 403
    .line 404
    return-void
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
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method
