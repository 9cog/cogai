.class public final Lfgd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lffr;
.implements Lhel;


# static fields
.field public static final a:Lj$/time/Duration;

.field public static final b:Ljava/util/HashMap;

.field public static final c:Ljava/util/Map;

.field private static final k:Lj$/time/Duration;

.field private static final l:Lj$/time/Duration;

.field private static final m:Lj$/time/Duration;

.field private static final n:Lj$/time/Duration;

.field private static final o:Lj$/time/Duration;

.field private static final p:Lj$/time/Duration;

.field private static final q:Ljava/util/List;


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:Lokh;

.field public final f:Lhdy;

.field public final g:Lj$/util/Optional;

.field public final h:Legr;

.field public i:Ljava/util/Map;

.field public j:Lpaq;

.field private final r:Leyu;

.field private final s:Lffu;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    sget-object v0, Levx;->a:Levx;

    .line 2
    .line 3
    sget-object v0, Lewe;->q:Lewe;

    .line 4
    .line 5
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v0, Lewe;->q:Lewe;

    .line 8
    .line 9
    iget-object v0, v0, Lewe;->t:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v0, Lewe;->e:Lewe;

    .line 12
    .line 13
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v0, Lewe;->h:Lewe;

    .line 16
    .line 17
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 18
    .line 19
    sget-object v0, Lewe;->i:Lewe;

    .line 20
    .line 21
    iget-object v0, v0, Lewe;->s:Ljava/lang/String;

    .line 22
    .line 23
    const-wide/16 v0, 0xa

    .line 24
    .line 25
    invoke-static {v0, v1}, Lj$/time/Duration;->ofMinutes(J)Lj$/time/Duration;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "ofMinutes(...)"

    .line 30
    .line 31
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lfgd;->k:Lj$/time/Duration;

    .line 35
    .line 36
    const-wide/16 v2, 0x3c

    .line 37
    .line 38
    invoke-static {v2, v3}, Lj$/time/Duration;->ofMinutes(J)Lj$/time/Duration;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-static {v2, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v2, Lfgd;->l:Lj$/time/Duration;

    .line 46
    .line 47
    const-wide/16 v3, 0x4

    .line 48
    .line 49
    invoke-static {v3, v4}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-string v3, "ofHours(...)"

    .line 54
    .line 55
    invoke-static {v1, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    sput-object v1, Lfgd;->m:Lj$/time/Duration;

    .line 59
    .line 60
    const-wide/16 v4, 0x18

    .line 61
    .line 62
    invoke-static {v4, v5}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v4, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sput-object v4, Lfgd;->n:Lj$/time/Duration;

    .line 70
    .line 71
    const-wide/16 v5, 0x30

    .line 72
    .line 73
    invoke-static {v5, v6}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-static {v5, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    sput-object v5, Lfgd;->o:Lj$/time/Duration;

    .line 81
    .line 82
    const-wide/16 v6, 0x48

    .line 83
    .line 84
    invoke-static {v6, v7}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-static {v6, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sput-object v6, Lfgd;->p:Lj$/time/Duration;

    .line 92
    .line 93
    const-wide/16 v7, 0x60

    .line 94
    .line 95
    invoke-static {v7, v8}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    invoke-static {v7, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    sput-object v7, Lfgd;->a:Lj$/time/Duration;

    .line 103
    .line 104
    const/4 v3, 0x7

    .line 105
    new-array v8, v3, [Locb;

    .line 106
    .line 107
    new-instance v9, Locb;

    .line 108
    .line 109
    const-string v10, "prev_app_open_counts_10_mins"

    .line 110
    .line 111
    invoke-direct {v9, v10, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    const/4 v0, 0x0

    .line 115
    aput-object v9, v8, v0

    .line 116
    .line 117
    new-instance v9, Locb;

    .line 118
    .line 119
    const-string v10, "prev_app_open_counts_60_mins"

    .line 120
    .line 121
    invoke-direct {v9, v10, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    const/4 v2, 0x1

    .line 125
    aput-object v9, v8, v2

    .line 126
    .line 127
    new-instance v9, Locb;

    .line 128
    .line 129
    const-string v10, "prev_app_open_counts_4_hrs"

    .line 130
    .line 131
    invoke-direct {v9, v10, v1}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    const/4 v1, 0x2

    .line 135
    aput-object v9, v8, v1

    .line 136
    .line 137
    new-instance v9, Locb;

    .line 138
    .line 139
    const-string v10, "prev_app_open_counts_24_hrs"

    .line 140
    .line 141
    invoke-direct {v9, v10, v4}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    const/4 v4, 0x3

    .line 145
    aput-object v9, v8, v4

    .line 146
    .line 147
    new-instance v9, Locb;

    .line 148
    .line 149
    const-string v10, "prev_app_open_counts_48_hrs"

    .line 150
    .line 151
    invoke-direct {v9, v10, v5}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    const/4 v5, 0x4

    .line 155
    aput-object v9, v8, v5

    .line 156
    .line 157
    new-instance v9, Locb;

    .line 158
    .line 159
    const-string v10, "prev_app_open_counts_72_hrs"

    .line 160
    .line 161
    invoke-direct {v9, v10, v6}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    const/4 v6, 0x5

    .line 165
    aput-object v9, v8, v6

    .line 166
    .line 167
    new-instance v9, Locb;

    .line 168
    .line 169
    const-string v10, "prev_app_open_counts_96_hrs"

    .line 170
    .line 171
    invoke-direct {v9, v10, v7}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    const/4 v7, 0x6

    .line 175
    aput-object v9, v8, v7

    .line 176
    .line 177
    new-instance v9, Ljava/util/HashMap;

    .line 178
    .line 179
    invoke-static {v3}, Lobr;->B(I)I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    invoke-direct {v9, v3}, Ljava/util/HashMap;-><init>(I)V

    .line 184
    .line 185
    .line 186
    invoke-static {v9, v8}, Lobr;->J(Ljava/util/Map;[Locb;)V

    .line 187
    .line 188
    .line 189
    sput-object v9, Lfgd;->b:Ljava/util/HashMap;

    .line 190
    .line 191
    new-array v3, v7, [Locb;

    .line 192
    .line 193
    new-instance v7, Locb;

    .line 194
    .line 195
    const/16 v8, 0x18

    .line 196
    .line 197
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v8

    .line 201
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object v9

    .line 205
    invoke-direct {v7, v8, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    aput-object v7, v3, v0

    .line 209
    .line 210
    new-instance v0, Locb;

    .line 211
    .line 212
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    invoke-direct {v0, v8, v7}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    aput-object v0, v3, v2

    .line 220
    .line 221
    new-instance v0, Locb;

    .line 222
    .line 223
    const/16 v2, 0x30

    .line 224
    .line 225
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    invoke-direct {v0, v2, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    aput-object v0, v3, v1

    .line 233
    .line 234
    new-instance v0, Locb;

    .line 235
    .line 236
    invoke-direct {v0, v2, v7}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    aput-object v0, v3, v4

    .line 240
    .line 241
    new-instance v0, Locb;

    .line 242
    .line 243
    const/16 v2, 0x48

    .line 244
    .line 245
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-direct {v0, v2, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    aput-object v0, v3, v5

    .line 253
    .line 254
    new-instance v0, Locb;

    .line 255
    .line 256
    invoke-direct {v0, v2, v7}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    aput-object v0, v3, v6

    .line 260
    .line 261
    invoke-static {v3}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    sput-object v0, Lfgd;->q:Ljava/util/List;

    .line 266
    .line 267
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    invoke-static {v2}, Lobr;->B(I)I

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 276
    .line 277
    const/16 v4, 0x10

    .line 278
    .line 279
    invoke-static {v2, v4}, Logl;->i(II)I

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 284
    .line 285
    .line 286
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-eqz v2, :cond_0

    .line 295
    .line 296
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    move-object v4, v2

    .line 301
    check-cast v4, Locb;

    .line 302
    .line 303
    iget-object v5, v4, Locb;->a:Ljava/lang/Object;

    .line 304
    .line 305
    check-cast v5, Ljava/lang/Number;

    .line 306
    .line 307
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    iget-object v4, v4, Locb;->b:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v4, Ljava/lang/Number;

    .line 314
    .line 315
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 316
    .line 317
    .line 318
    move-result v4

    .line 319
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    filled-new-array {v5, v4}, [Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    invoke-static {v4, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    const-string v5, "prev_app_open_counts_periodic_%d_hrs_bkt_%d"

    .line 336
    .line 337
    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v4

    .line 341
    const-string v5, "format(...)"

    .line 342
    .line 343
    invoke-static {v4, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    goto :goto_0

    .line 350
    :cond_0
    sput-object v3, Lfgd;->c:Ljava/util/Map;

    .line 351
    .line 352
    sget-object v0, Lfgd;->b:Ljava/util/HashMap;

    .line 353
    .line 354
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    const-string v1, "<get-keys>(...)"

    .line 359
    .line 360
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    invoke-static {v0, v1}, Lobr;->z(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    const-string v1, "prev_app_open_reverse_cooccurrence_1_most_recent"

    .line 372
    .line 373
    const-string v2, "prev_app_valid_last_n_unique"

    .line 374
    .line 375
    const-string v3, "prev_app_open_recency_last_n_unique"

    .line 376
    .line 377
    const-string v4, "prev_app_open_deltas_ms_last_n_unique"

    .line 378
    .line 379
    const-string v5, "prev_app_open_cooccurrence_1_most_recent"

    .line 380
    .line 381
    filled-new-array {v3, v4, v5, v1, v2}, [Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    invoke-static {v1}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    invoke-static {v0, v1}, Lobr;->z(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 390
    .line 391
    .line 392
    return-void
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

.method public constructor <init>(Leyu;Llxu;Landroid/content/Context;Lfjp;Lokh;Lhdy;Lfcv;Lebm;Lj$/util/Optional;Lj$/util/Optional;Legr;)V
    .locals 1

    .line 1
    const-string v0, "eventBuffer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "timeSource"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "context"

    .line 12
    .line 13
    invoke-static {p3, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p2, "systemRequest"

    .line 17
    .line 18
    invoke-static {p4, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p2, "configReader"

    .line 22
    .line 23
    invoke-static {p6, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p2, "pinnedAppsManager"

    .line 27
    .line 28
    invoke-static {p7, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p2, "buildInfo"

    .line 32
    .line 33
    invoke-static {p8, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p2, "mddOptional"

    .line 37
    .line 38
    invoke-static {p9, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p2, "fileStorageOptional"

    .line 42
    .line 43
    invoke-static {p10, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p2, "intelligenceStatsLogger"

    .line 47
    .line 48
    invoke-static {p11, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lfgd;->r:Leyu;

    .line 55
    .line 56
    iput-object p3, p0, Lfgd;->d:Landroid/content/Context;

    .line 57
    .line 58
    iput-object p5, p0, Lfgd;->e:Lokh;

    .line 59
    .line 60
    iput-object p6, p0, Lfgd;->f:Lhdy;

    .line 61
    .line 62
    iput-object p9, p0, Lfgd;->g:Lj$/util/Optional;

    .line 63
    .line 64
    iput-object p11, p0, Lfgd;->h:Legr;

    .line 65
    .line 66
    sget-object p1, Lffu;->h:Lffu;

    .line 67
    .line 68
    iput-object p1, p0, Lfgd;->s:Lffu;

    .line 69
    .line 70
    sget-object p1, Lodd;->a:Lodd;

    .line 71
    .line 72
    iput-object p1, p0, Lfgd;->i:Ljava/util/Map;

    .line 73
    .line 74
    invoke-interface {p6, p0}, Lhdy;->g(Lhel;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p6}, Lhdy;->f()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Lexb;

    .line 82
    .line 83
    iget-boolean p1, p1, Lexb;->u:Z

    .line 84
    .line 85
    if-eqz p1, :cond_0

    .line 86
    .line 87
    invoke-direct {p0}, Lfgd;->c()V

    .line 88
    .line 89
    .line 90
    :cond_0
    return-void
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
.end method

.method private final c()V
    .locals 3

    .line 1
    new-instance v0, Lfgc;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lfgc;-><init>(Lfgd;Loei;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lfgd;->e:Lokh;

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    invoke-static {p0, v1, v1, v0, v2}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, Lfgd;->r:Leyu;

    .line 2
    .line 3
    invoke-interface {p0}, Leyu;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final b(Ljava/lang/String;)Lewx;
    .locals 2

    .line 1
    new-instance v0, Lewx;

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, p1, v1}, Lewx;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lfgd;->f:Lhdy;

    .line 12
    .line 13
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lexb;

    .line 18
    .line 19
    iget v1, v1, Lexb;->aa:I

    .line 20
    .line 21
    iget-object v1, p0, Lfgd;->f:Lhdy;

    .line 22
    .line 23
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lexb;

    .line 28
    .line 29
    iget-boolean v1, v1, Lexb;->u:Z

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    const-string v1, "hotseat"

    .line 34
    .line 35
    invoke-static {p1, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_0

    .line 40
    .line 41
    const-string v1, "home"

    .line 42
    .line 43
    invoke-static {p1, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    iget-object p0, p0, Lfgd;->f:Lhdy;

    .line 50
    .line 51
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Lexb;

    .line 56
    .line 57
    iget-boolean p0, p0, Lexb;->v:Z

    .line 58
    .line 59
    :cond_0
    return-object v0
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final d()Lffu;
    .locals 0

    .line 1
    iget-object p0, p0, Lfgd;->s:Lffu;

    .line 2
    .line 3
    return-object p0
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

.method public final e()V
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

.method public final f(JJ)V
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

.method public final g(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-static {p1}, La;->a(Ljava/lang/String;)V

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

.method public final j()V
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

.method public final synthetic k()V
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

.method public final l(Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p0, "uiSurface"

    .line 2
    .line 3
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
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

.method public final synthetic m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lexb;

    .line 2
    .line 3
    check-cast p2, Lexb;

    .line 4
    .line 5
    const-string v0, "value"

    .line 6
    .line 7
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p2, Lexb;->u:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-boolean v0, p1, Lexb;->u:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lfgd;->j:Lpaq;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lfgd;->i:Ljava/util/Map;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    :cond_0
    iget-boolean p2, p2, Lexb;->x:Z

    .line 31
    .line 32
    iget-boolean p1, p1, Lexb;->x:Z

    .line 33
    .line 34
    if-eq p2, p1, :cond_2

    .line 35
    .line 36
    :cond_1
    invoke-direct {p0}, Lfgd;->c()V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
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
