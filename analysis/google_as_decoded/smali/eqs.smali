.class public final Leqs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrk;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Ljava/util/regex/Pattern;

.field private c:Landroid/content/ComponentName;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Leqs;->a:Llph;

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

.method public constructor <init>(Ljava/util/regex/Pattern;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Leqs;->b:Ljava/util/regex/Pattern;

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


# virtual methods
.method public final synthetic a(Lbqq;Lbqj;Ldyt;)V
    .locals 6

    .line 1
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-interface {p3}, Lbrc;->d()Lbqu;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    iget-object p3, p3, Lbqu;->b:Landroid/content/ComponentName;

    .line 10
    .line 11
    check-cast p2, Lbqx;

    .line 12
    .line 13
    iget-wide v0, p2, Lbqx;->b:J

    .line 14
    .line 15
    const-wide/16 v2, -0x1

    .line 16
    .line 17
    cmp-long v4, v0, v2

    .line 18
    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lbrc;->a()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    :cond_0
    cmp-long v2, v0, v2

    .line 30
    .line 31
    if-eqz v2, :cond_6

    .line 32
    .line 33
    iget-object v2, p2, Lbqx;->a:Lbqw;

    .line 34
    .line 35
    invoke-virtual {v2}, Lbqw;->ordinal()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x3

    .line 40
    if-eq v2, v3, :cond_2

    .line 41
    .line 42
    const/16 v3, 0x9

    .line 43
    .line 44
    if-eq v2, v3, :cond_1

    .line 45
    .line 46
    goto/16 :goto_0

    .line 47
    .line 48
    :cond_1
    iget-object p2, p2, Lbqx;->d:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_6

    .line 55
    .line 56
    :cond_2
    iget-object p2, p0, Leqs;->b:Ljava/util/regex/Pattern;

    .line 57
    .line 58
    invoke-virtual {p3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {p2, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->matches()Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    const-string v2, "annotate"

    .line 71
    .line 72
    const-string v3, "com/google/android/apps/miphone/aiai/common/visualcortex/annotators/AppSwitchAnnotator"

    .line 73
    .line 74
    const-string v4, "AppSwitchAnnotator.java"

    .line 75
    .line 76
    if-eqz p2, :cond_3

    .line 77
    .line 78
    sget-object p0, Leqs;->a:Llph;

    .line 79
    .line 80
    invoke-virtual {p0}, Llpf;->m()Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    const/16 p1, 0x26

    .line 85
    .line 86
    invoke-interface {p0, v3, v2, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    check-cast p0, Llpe;

    .line 91
    .line 92
    invoke-virtual {p3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p3}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-static {v0, v1}, Ldys;->a(J)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    const-string v0, "[AppSwitchAnnotator] Ignoring activity switch to %s/%s [%s]"

    .line 105
    .line 106
    invoke-interface {p0, v0, p1, p2, p3}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_3
    iget-object p2, p0, Leqs;->c:Landroid/content/ComponentName;

    .line 111
    .line 112
    invoke-virtual {p3, p2}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    if-nez p2, :cond_6

    .line 117
    .line 118
    sget-object p2, Leqs;->a:Llph;

    .line 119
    .line 120
    invoke-virtual {p2}, Llpf;->m()Lloq;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    const/16 v5, 0x31

    .line 125
    .line 126
    invoke-interface {p2, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    check-cast p2, Llpe;

    .line 131
    .line 132
    invoke-virtual {p3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {p3}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-static {v0, v1}, Ldys;->a(J)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    const-string v5, "[AppSwitchActivity] Observed activity switch to %s/%s [%s]"

    .line 145
    .line 146
    invoke-interface {p2, v5, v2, v3, v4}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    sget-object p2, Ljbo;->a:Ljbo;

    .line 150
    .line 151
    invoke-virtual {p2}, Lmnz;->createBuilder()Lmns;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-virtual {p3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    iget-object v3, p2, Lmns;->b:Lmnz;

    .line 160
    .line 161
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-nez v3, :cond_4

    .line 166
    .line 167
    invoke-virtual {p2}, Lmns;->o()V

    .line 168
    .line 169
    .line 170
    :cond_4
    iget-object v3, p2, Lmns;->b:Lmnz;

    .line 171
    .line 172
    move-object v4, v3

    .line 173
    check-cast v4, Ljbo;

    .line 174
    .line 175
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    iget v5, v4, Ljbo;->b:I

    .line 179
    .line 180
    or-int/lit8 v5, v5, 0x1

    .line 181
    .line 182
    iput v5, v4, Ljbo;->b:I

    .line 183
    .line 184
    iput-object v2, v4, Ljbo;->c:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-nez v2, :cond_5

    .line 191
    .line 192
    invoke-virtual {p2}, Lmns;->o()V

    .line 193
    .line 194
    .line 195
    :cond_5
    iget-object v2, p2, Lmns;->b:Lmnz;

    .line 196
    .line 197
    check-cast v2, Ljbo;

    .line 198
    .line 199
    iget v3, v2, Ljbo;->b:I

    .line 200
    .line 201
    or-int/lit8 v3, v3, 0x2

    .line 202
    .line 203
    iput v3, v2, Ljbo;->b:I

    .line 204
    .line 205
    iput-wide v0, v2, Ljbo;->d:J

    .line 206
    .line 207
    invoke-virtual {p2}, Lmns;->j()Lmnz;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    check-cast p2, Ljbo;

    .line 212
    .line 213
    new-instance v0, Leqk;

    .line 214
    .line 215
    invoke-direct {v0, p2}, Leqk;-><init>(Ljbo;)V

    .line 216
    .line 217
    .line 218
    sget-object p2, Leqk;->a:Ldyt;

    .line 219
    .line 220
    invoke-interface {p1, p2, v0}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 221
    .line 222
    .line 223
    iput-object p3, p0, Leqs;->c:Landroid/content/ComponentName;

    .line 224
    .line 225
    :cond_6
    :goto_0
    return-void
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
.end method

.method public final synthetic b()V
    .locals 0

    .line 1
    invoke-static {p0}, Lwr;->u(Lbre;)V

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
