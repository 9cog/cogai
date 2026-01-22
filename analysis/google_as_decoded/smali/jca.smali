.class public final Ljca;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lizd;

.field public static final b:Lizd;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Logx;->a:I

    .line 2
    .line 3
    new-instance v0, Logj;

    .line 4
    .line 5
    const-class v1, Ljbw;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Ljbz;->a:Ljbz;

    .line 11
    .line 12
    const-string v2, "com.google.android.libraries.pcc.chronicle.datahub.autofill.ObservedEntity"

    .line 13
    .line 14
    invoke-static {v2, v0, v1}, Lhie;->m(Ljava/lang/String;Lohn;Loft;)Lizd;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Ljca;->a:Lizd;

    .line 19
    .line 20
    new-instance v0, Ljax;

    .line 21
    .line 22
    const-string v1, "source"

    .line 23
    .line 24
    filled-new-array {v1}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-class v0, Ljbw;

    .line 32
    .line 33
    const-class v1, Ljbw;

    .line 34
    .line 35
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    const-class v0, Ljcn;

    .line 42
    .line 43
    const-class v1, Ljcn;

    .line 44
    .line 45
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :cond_0
    new-instance v0, Ljax;

    .line 49
    .line 50
    const-string v1, "timestampMs"

    .line 51
    .line 52
    filled-new-array {v1}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-class v0, Ljbw;

    .line 60
    .line 61
    const-class v1, Ljbw;

    .line 62
    .line 63
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    const-class v0, Ljava/lang/Long;

    .line 70
    .line 71
    const-class v1, Ljava/lang/Long;

    .line 72
    .line 73
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    new-instance v0, Ljax;

    .line 77
    .line 78
    const-string v1, "entityName"

    .line 79
    .line 80
    filled-new-array {v1}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const-class v0, Ljbw;

    .line 88
    .line 89
    const-class v1, Ljbw;

    .line 90
    .line 91
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_2

    .line 96
    .line 97
    const-class v0, Ljava/lang/String;

    .line 98
    .line 99
    const-class v1, Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    :cond_2
    new-instance v0, Ljax;

    .line 105
    .line 106
    const-string v1, "entityType"

    .line 107
    .line 108
    filled-new-array {v1}, [Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const-class v0, Ljbw;

    .line 116
    .line 117
    const-class v1, Ljbw;

    .line 118
    .line 119
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_3

    .line 124
    .line 125
    const-class v0, Ljava/lang/String;

    .line 126
    .line 127
    const-class v1, Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    :cond_3
    new-instance v0, Ljax;

    .line 133
    .line 134
    const-string v1, "entityWebrefMid"

    .line 135
    .line 136
    filled-new-array {v1}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    const-class v0, Ljbw;

    .line 144
    .line 145
    const-class v1, Ljbw;

    .line 146
    .line 147
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_4

    .line 152
    .line 153
    const-class v0, Ljava/lang/String;

    .line 154
    .line 155
    const-class v1, Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    :cond_4
    new-instance v0, Logj;

    .line 161
    .line 162
    const-class v1, Ljcn;

    .line 163
    .line 164
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 165
    .line 166
    .line 167
    sget-object v1, Ljbz;->c:Ljbz;

    .line 168
    .line 169
    const-string v2, "com.google.android.libraries.pcc.chronicle.datahub.autofill.ViewId"

    .line 170
    .line 171
    invoke-static {v2, v0, v1}, Lhie;->m(Ljava/lang/String;Lohn;Loft;)Lizd;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    sput-object v0, Ljca;->b:Lizd;

    .line 176
    .line 177
    new-instance v0, Ljax;

    .line 178
    .line 179
    const-string v1, "packageName"

    .line 180
    .line 181
    filled-new-array {v1}, [Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    const-class v0, Ljcn;

    .line 189
    .line 190
    const-class v1, Ljcn;

    .line 191
    .line 192
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_5

    .line 197
    .line 198
    const-class v0, Ljava/lang/String;

    .line 199
    .line 200
    const-class v1, Ljava/lang/String;

    .line 201
    .line 202
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    :cond_5
    new-instance v0, Ljax;

    .line 206
    .line 207
    const-string v1, "activityName"

    .line 208
    .line 209
    filled-new-array {v1}, [Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    const-class v0, Ljcn;

    .line 217
    .line 218
    const-class v1, Ljcn;

    .line 219
    .line 220
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    if-eqz v0, :cond_6

    .line 225
    .line 226
    const-class v0, Ljava/lang/String;

    .line 227
    .line 228
    const-class v1, Ljava/lang/String;

    .line 229
    .line 230
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    :cond_6
    new-instance v0, Ljax;

    .line 234
    .line 235
    const-string v1, "resourceId"

    .line 236
    .line 237
    filled-new-array {v1}, [Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    const-class v0, Ljcn;

    .line 245
    .line 246
    const-class v1, Ljcn;

    .line 247
    .line 248
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_7

    .line 253
    .line 254
    const-class v0, Ljava/lang/String;

    .line 255
    .line 256
    const-class v1, Ljava/lang/String;

    .line 257
    .line 258
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    :cond_7
    return-void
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
