.class public final Lfhx;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final synthetic a:I

.field private static final b:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    new-array v1, v0, [Locb;

    .line 4
    .line 5
    sget-object v2, Lfhu;->a:Lfhu;

    .line 6
    .line 7
    new-instance v3, Locb;

    .line 8
    .line 9
    const-string v4, "toast_contacts_enabled"

    .line 10
    .line 11
    invoke-direct {v3, v4, v2}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object v3, v1, v2

    .line 16
    .line 17
    sget-object v3, Lfhu;->b:Lfhu;

    .line 18
    .line 19
    new-instance v4, Locb;

    .line 20
    .line 21
    const-string v5, "toast_system_settings_enabled"

    .line 22
    .line 23
    invoke-direct {v4, v5, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    aput-object v4, v1, v3

    .line 28
    .line 29
    sget-object v4, Lfhu;->d:Lfhu;

    .line 30
    .line 31
    new-instance v5, Locb;

    .line 32
    .line 33
    const-string v6, "toast_play_enabled"

    .line 34
    .line 35
    invoke-direct {v5, v6, v4}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v4, 0x2

    .line 39
    aput-object v5, v1, v4

    .line 40
    .line 41
    sget-object v5, Lfhu;->c:Lfhu;

    .line 42
    .line 43
    new-instance v6, Locb;

    .line 44
    .line 45
    const-string v7, "toast_tips_enabled"

    .line 46
    .line 47
    invoke-direct {v6, v7, v5}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 v5, 0x3

    .line 51
    aput-object v6, v1, v5

    .line 52
    .line 53
    sget-object v6, Lfhu;->e:Lfhu;

    .line 54
    .line 55
    new-instance v7, Locb;

    .line 56
    .line 57
    const-string v8, "toast_clock_enabled"

    .line 58
    .line 59
    invoke-direct {v7, v8, v6}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const/4 v6, 0x4

    .line 63
    aput-object v7, v1, v6

    .line 64
    .line 65
    sget-object v7, Lfhu;->f:Lfhu;

    .line 66
    .line 67
    new-instance v8, Locb;

    .line 68
    .line 69
    const-string v9, "toast_wallet_enabled"

    .line 70
    .line 71
    invoke-direct {v8, v9, v7}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const/4 v7, 0x5

    .line 75
    aput-object v8, v1, v7

    .line 76
    .line 77
    sget-object v8, Lfhu;->g:Lfhu;

    .line 78
    .line 79
    new-instance v9, Locb;

    .line 80
    .line 81
    const-string v10, "toast_files_enabled"

    .line 82
    .line 83
    invoke-direct {v9, v10, v8}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    const/4 v8, 0x6

    .line 87
    aput-object v9, v1, v8

    .line 88
    .line 89
    sget-object v9, Lfhu;->h:Lfhu;

    .line 90
    .line 91
    new-instance v10, Locb;

    .line 92
    .line 93
    const-string v11, "toast_chrome_enabled"

    .line 94
    .line 95
    invoke-direct {v10, v11, v9}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    const/4 v9, 0x7

    .line 99
    aput-object v10, v1, v9

    .line 100
    .line 101
    sget-object v10, Lfhu;->i:Lfhu;

    .line 102
    .line 103
    new-instance v11, Locb;

    .line 104
    .line 105
    const-string v12, "toast_calendar_enabled"

    .line 106
    .line 107
    invoke-direct {v11, v12, v10}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    const/16 v10, 0x8

    .line 111
    .line 112
    aput-object v11, v1, v10

    .line 113
    .line 114
    sget-object v11, Lfhu;->j:Lfhu;

    .line 115
    .line 116
    new-instance v12, Locb;

    .line 117
    .line 118
    const-string v13, "toast_keep_enabled"

    .line 119
    .line 120
    invoke-direct {v12, v13, v11}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const/16 v11, 0x9

    .line 124
    .line 125
    aput-object v12, v1, v11

    .line 126
    .line 127
    sget-object v12, Lfhu;->k:Lfhu;

    .line 128
    .line 129
    new-instance v13, Locb;

    .line 130
    .line 131
    const-string v14, "toast_save_enabled"

    .line 132
    .line 133
    invoke-direct {v13, v14, v12}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    const/16 v12, 0xa

    .line 137
    .line 138
    aput-object v13, v1, v12

    .line 139
    .line 140
    sget-object v13, Lfhu;->l:Lfhu;

    .line 141
    .line 142
    new-instance v14, Locb;

    .line 143
    .line 144
    const-string v15, "toast_photos_enabled"

    .line 145
    .line 146
    invoke-direct {v14, v15, v13}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    const/16 v13, 0xb

    .line 150
    .line 151
    aput-object v14, v1, v13

    .line 152
    .line 153
    sget-object v14, Lfhu;->m:Lfhu;

    .line 154
    .line 155
    new-instance v15, Locb;

    .line 156
    .line 157
    const-string v0, "toast_youtube_enabled"

    .line 158
    .line 159
    invoke-direct {v15, v0, v14}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    const/16 v0, 0xc

    .line 163
    .line 164
    aput-object v15, v1, v0

    .line 165
    .line 166
    invoke-static {v1}, Lobr;->D([Locb;)Ljava/util/Map;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    sput-object v1, Lfhx;->b:Ljava/util/Map;

    .line 171
    .line 172
    const/16 v14, 0xf

    .line 173
    .line 174
    new-array v14, v14, [Locb;

    .line 175
    .line 176
    sget-object v15, Lfhu;->a:Lfhu;

    .line 177
    .line 178
    new-instance v0, Locb;

    .line 179
    .line 180
    const-string v13, "com.google.android.contacts"

    .line 181
    .line 182
    invoke-direct {v0, v13, v15}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    aput-object v0, v14, v2

    .line 186
    .line 187
    new-instance v0, Locb;

    .line 188
    .line 189
    const-string v2, "com.google.android.dialer"

    .line 190
    .line 191
    invoke-direct {v0, v2, v15}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    aput-object v0, v14, v3

    .line 195
    .line 196
    new-instance v0, Locb;

    .line 197
    .line 198
    const-string v2, "com.google.android.apps.messaging"

    .line 199
    .line 200
    invoke-direct {v0, v2, v15}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    aput-object v0, v14, v4

    .line 204
    .line 205
    sget-object v0, Lfhu;->b:Lfhu;

    .line 206
    .line 207
    new-instance v2, Locb;

    .line 208
    .line 209
    const-string v3, "com.android.settings"

    .line 210
    .line 211
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    aput-object v2, v14, v5

    .line 215
    .line 216
    sget-object v0, Lfhu;->d:Lfhu;

    .line 217
    .line 218
    new-instance v2, Locb;

    .line 219
    .line 220
    const-string v3, "com.android.vending"

    .line 221
    .line 222
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    aput-object v2, v14, v6

    .line 226
    .line 227
    sget-object v0, Lfhu;->c:Lfhu;

    .line 228
    .line 229
    new-instance v2, Locb;

    .line 230
    .line 231
    const-string v3, "com.google.android.apps.tips"

    .line 232
    .line 233
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    aput-object v2, v14, v7

    .line 237
    .line 238
    sget-object v0, Lfhu;->e:Lfhu;

    .line 239
    .line 240
    new-instance v2, Locb;

    .line 241
    .line 242
    const-string v3, "com.google.android.deskclock"

    .line 243
    .line 244
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    aput-object v2, v14, v8

    .line 248
    .line 249
    sget-object v0, Lfhu;->f:Lfhu;

    .line 250
    .line 251
    new-instance v2, Locb;

    .line 252
    .line 253
    const-string v3, "com.google.android.apps.walletnfcrel"

    .line 254
    .line 255
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    aput-object v2, v14, v9

    .line 259
    .line 260
    new-instance v2, Locb;

    .line 261
    .line 262
    const-string v3, "com.google.commerce.tapandpay.dev"

    .line 263
    .line 264
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    aput-object v2, v14, v10

    .line 268
    .line 269
    sget-object v0, Lfhu;->g:Lfhu;

    .line 270
    .line 271
    new-instance v2, Locb;

    .line 272
    .line 273
    const-string v3, "com.google.android.apps.nbu.files"

    .line 274
    .line 275
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    aput-object v2, v14, v11

    .line 279
    .line 280
    sget-object v0, Lfhu;->h:Lfhu;

    .line 281
    .line 282
    new-instance v2, Locb;

    .line 283
    .line 284
    const-string v3, "com.android.chrome"

    .line 285
    .line 286
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    aput-object v2, v14, v12

    .line 290
    .line 291
    sget-object v0, Lfhu;->i:Lfhu;

    .line 292
    .line 293
    new-instance v2, Locb;

    .line 294
    .line 295
    const-string v3, "com.google.android.calendar"

    .line 296
    .line 297
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    const/16 v0, 0xb

    .line 301
    .line 302
    aput-object v2, v14, v0

    .line 303
    .line 304
    sget-object v0, Lfhu;->j:Lfhu;

    .line 305
    .line 306
    new-instance v2, Locb;

    .line 307
    .line 308
    const-string v3, "com.google.android.keep"

    .line 309
    .line 310
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    const/16 v0, 0xc

    .line 314
    .line 315
    aput-object v2, v14, v0

    .line 316
    .line 317
    sget-object v0, Lfhu;->l:Lfhu;

    .line 318
    .line 319
    new-instance v2, Locb;

    .line 320
    .line 321
    const-string v3, "com.google.android.apps.photos"

    .line 322
    .line 323
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    const/16 v0, 0xd

    .line 327
    .line 328
    aput-object v2, v14, v0

    .line 329
    .line 330
    sget-object v0, Lfhu;->m:Lfhu;

    .line 331
    .line 332
    new-instance v2, Locb;

    .line 333
    .line 334
    const-string v3, "com.google.android.youtube"

    .line 335
    .line 336
    invoke-direct {v2, v3, v0}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    const/16 v0, 0xe

    .line 340
    .line 341
    aput-object v2, v14, v0

    .line 342
    .line 343
    invoke-static {v14}, Lobr;->D([Locb;)Ljava/util/Map;

    .line 344
    .line 345
    .line 346
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 347
    .line 348
    .line 349
    return-void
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
