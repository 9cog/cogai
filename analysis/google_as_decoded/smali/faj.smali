.class public final Lfaj;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# static fields
.field public static final synthetic c:I

.field private static final d:Llph;

.field private static final e:Ljava/util/Set;

.field private static final f:Ljava/util/Set;

.field private static final g:Ljava/util/Set;

.field private static final h:Ljava/util/Set;

.field private static final i:Ljava/util/Set;

.field private static final j:Ljava/util/Set;

.field private static final k:Ljava/util/Set;


# instance fields
.field public final a:Lnco;

.field public final b:Leyv;

.field private final l:Lj$/util/Optional;

.field private final m:Lnco;

.field private final n:Lokh;

.field private final o:Lhdy;

.field private final p:Lhdy;

.field private final q:Landroid/os/UserManager;

.field private final r:Lllh;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget-object v0, Lfli;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lfaj;->d:Llph;

    .line 4
    .line 5
    const-string v0, "android.intent.action.MANAGED_PROFILE_AVAILABLE"

    .line 6
    .line 7
    const-string v1, "android.intent.action.MANAGED_PROFILE_REMOVED"

    .line 8
    .line 9
    const-string v2, "android.intent.action.MANAGED_PROFILE_UNAVAILABLE"

    .line 10
    .line 11
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lfaj;->e:Ljava/util/Set;

    .line 20
    .line 21
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v2, 0x23

    .line 24
    .line 25
    if-lt v1, v2, :cond_0

    .line 26
    .line 27
    const-string v1, "android.intent.action.PROFILE_AVAILABLE"

    .line 28
    .line 29
    const-string v2, "android.intent.action.PROFILE_UNAVAILABLE"

    .line 30
    .line 31
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    sget-object v1, Lode;->a:Lode;

    .line 41
    .line 42
    :goto_0
    sput-object v1, Lfaj;->f:Ljava/util/Set;

    .line 43
    .line 44
    const-string v2, "android.intent.action.SCREEN_ON"

    .line 45
    .line 46
    const-string v3, "android.intent.action.SCREEN_OFF"

    .line 47
    .line 48
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    sput-object v2, Lfaj;->g:Ljava/util/Set;

    .line 57
    .line 58
    const-string v3, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 59
    .line 60
    const-string v4, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"

    .line 61
    .line 62
    const-string v5, "android.intent.action.HEADSET_PLUG"

    .line 63
    .line 64
    filled-new-array {v5, v3, v4}, [Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-static {v3}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    sput-object v3, Lfaj;->h:Ljava/util/Set;

    .line 73
    .line 74
    const-string v4, "android.net.wifi.STATE_CHANGE"

    .line 75
    .line 76
    const-string v5, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 77
    .line 78
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v4}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    sput-object v4, Lfaj;->i:Ljava/util/Set;

    .line 87
    .line 88
    const-string v5, "android.intent.action.LOCALE_CHANGED"

    .line 89
    .line 90
    invoke-static {v5}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    sput-object v5, Lfaj;->j:Ljava/util/Set;

    .line 95
    .line 96
    invoke-static {v0, v1}, Lobr;->z(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {v0, v2}, Lobr;->z(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-static {v0, v3}, Lobr;->z(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0, v4}, Lobr;->z(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v0, v5}, Lobr;->z(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sput-object v0, Lfaj;->k:Ljava/util/Set;

    .line 117
    .line 118
    return-void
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
.end method

.method public constructor <init>(Lj$/util/Optional;Lnco;Lnco;Leyv;Lokh;Lhdy;Lhdy;Landroid/os/UserManager;)V
    .locals 1

    .line 1
    const-string v0, "echoContextManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "predictionTrigger"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "predictionTriggerForUiSurface"

    .line 12
    .line 13
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "eventBufferAdmin"

    .line 17
    .line 18
    invoke-static {p4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "echoCoroutineScope"

    .line 22
    .line 23
    invoke-static {p5, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "configReader"

    .line 27
    .line 28
    invoke-static {p6, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "appPredictionConfigReader"

    .line 32
    .line 33
    invoke-static {p7, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lfaj;->l:Lj$/util/Optional;

    .line 40
    .line 41
    iput-object p2, p0, Lfaj;->a:Lnco;

    .line 42
    .line 43
    iput-object p3, p0, Lfaj;->m:Lnco;

    .line 44
    .line 45
    iput-object p4, p0, Lfaj;->b:Leyv;

    .line 46
    .line 47
    iput-object p5, p0, Lfaj;->n:Lokh;

    .line 48
    .line 49
    iput-object p6, p0, Lfaj;->o:Lhdy;

    .line 50
    .line 51
    iput-object p7, p0, Lfaj;->p:Lhdy;

    .line 52
    .line 53
    iput-object p8, p0, Lfaj;->q:Landroid/os/UserManager;

    .line 54
    .line 55
    new-instance p1, Llfz;

    .line 56
    .line 57
    invoke-direct {p1}, Llfz;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lfaj;->r:Lllh;

    .line 61
    .line 62
    return-void
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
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
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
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
    .line 501
    .line 502
.end method


# virtual methods
.method public final a(Lfad;Loft;)V
    .locals 1

    .line 1
    const-string v0, "broadcastType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lfaj;->r:Lllh;

    .line 7
    .line 8
    invoke-interface {p0, p1, p2}, Lllh;->q(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lfaj;->isInitialStickyBroadcast()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1e

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_e

    .line 10
    .line 11
    :cond_0
    sget-object v0, Lfaj;->k:Ljava/util/Set;

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lobr;->az(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1e

    .line 22
    .line 23
    iget-object v0, p0, Lfaj;->o:Lhdy;

    .line 24
    .line 25
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lexb;

    .line 30
    .line 31
    iget-boolean v0, v0, Lexb;->y:Z

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lfaj;->o:Lhdy;

    .line 36
    .line 37
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lexb;

    .line 42
    .line 43
    iget-boolean v0, v0, Lexb;->t:Z

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    :cond_1
    iget-object v0, p0, Lfaj;->l:Lj$/util/Optional;

    .line 48
    .line 49
    new-instance v1, Lfag;

    .line 50
    .line 51
    invoke-direct {v1, p2}, Lfag;-><init>(Landroid/content/Intent;)V

    .line 52
    .line 53
    .line 54
    new-instance v2, Lfae;

    .line 55
    .line 56
    invoke-direct {v2, v1}, Lfae;-><init>(Loft;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v1, "android.intent.action.PROFILE_AVAILABLE"

    .line 67
    .line 68
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    const-string v2, "android.intent.extra.USER"

    .line 73
    .line 74
    const-string v3, "android.intent.action.PROFILE_UNAVAILABLE"

    .line 75
    .line 76
    const/4 v4, 0x1

    .line 77
    if-nez v1, :cond_1b

    .line 78
    .line 79
    invoke-static {v0, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    goto/16 :goto_c

    .line 86
    .line 87
    :cond_3
    const-string v1, "android.intent.action.MANAGED_PROFILE_AVAILABLE"

    .line 88
    .line 89
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_5

    .line 94
    .line 95
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 96
    .line 97
    sget-object p2, Lfad;->b:Lfad;

    .line 98
    .line 99
    check-cast p1, Llds;

    .line 100
    .line 101
    invoke-virtual {p1, p2}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    if-eqz p2, :cond_4

    .line 114
    .line 115
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    check-cast p2, Loft;

    .line 120
    .line 121
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-interface {p2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_4
    iget-object p0, p0, Lfaj;->a:Lnco;

    .line 130
    .line 131
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    check-cast p0, Lofi;

    .line 136
    .line 137
    invoke-interface {p0}, Lofi;->a()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_5
    const-string v1, "android.intent.action.MANAGED_PROFILE_UNAVAILABLE"

    .line 142
    .line 143
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    const/4 v3, 0x0

    .line 148
    if-eqz v1, :cond_7

    .line 149
    .line 150
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 151
    .line 152
    sget-object p2, Lfad;->b:Lfad;

    .line 153
    .line 154
    check-cast p1, Llds;

    .line 155
    .line 156
    invoke-virtual {p1, p2}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    if-eqz p2, :cond_6

    .line 169
    .line 170
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    check-cast p2, Loft;

    .line 175
    .line 176
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-interface {p2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_6
    iget-object p0, p0, Lfaj;->a:Lnco;

    .line 185
    .line 186
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    check-cast p0, Lofi;

    .line 191
    .line 192
    invoke-interface {p0}, Lofi;->a()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :cond_7
    const-string v1, "android.intent.action.MANAGED_PROFILE_REMOVED"

    .line 197
    .line 198
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    const/4 v5, 0x0

    .line 203
    if-eqz v1, :cond_9

    .line 204
    .line 205
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 206
    .line 207
    sget-object v0, Lfad;->b:Lfad;

    .line 208
    .line 209
    check-cast p1, Llds;

    .line 210
    .line 211
    invoke-virtual {p1, v0}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    if-eqz v0, :cond_8

    .line 224
    .line 225
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    check-cast v0, Loft;

    .line 230
    .line 231
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-interface {v0, v1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    goto :goto_2

    .line 239
    :cond_8
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    check-cast p1, Landroid/os/UserHandle;

    .line 244
    .line 245
    if-eqz p1, :cond_1e

    .line 246
    .line 247
    iget-object p2, p0, Lfaj;->n:Lokh;

    .line 248
    .line 249
    invoke-virtual {p1}, Landroid/os/UserHandle;->getIdentifier()I

    .line 250
    .line 251
    .line 252
    move-result p1

    .line 253
    new-instance v0, Lfai;

    .line 254
    .line 255
    invoke-direct {v0, p0, p1, v5}, Lfai;-><init>(Lfaj;ILoei;)V

    .line 256
    .line 257
    .line 258
    const/4 p0, 0x3

    .line 259
    invoke-static {p2, v5, v5, v0, p0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 260
    .line 261
    .line 262
    return-void

    .line 263
    :cond_9
    const-string v1, "android.intent.action.SCREEN_ON"

    .line 264
    .line 265
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    const-string v2, "hotseat"

    .line 270
    .line 271
    if-eqz v1, :cond_b

    .line 272
    .line 273
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 274
    .line 275
    sget-object p2, Lfad;->c:Lfad;

    .line 276
    .line 277
    check-cast p1, Llds;

    .line 278
    .line 279
    invoke-virtual {p1, p2}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 288
    .line 289
    .line 290
    move-result p2

    .line 291
    if-eqz p2, :cond_a

    .line 292
    .line 293
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    check-cast p2, Loft;

    .line 298
    .line 299
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-interface {p2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    goto :goto_3

    .line 307
    :cond_a
    iget-object p0, p0, Lfaj;->m:Lnco;

    .line 308
    .line 309
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    check-cast p0, Loft;

    .line 314
    .line 315
    invoke-interface {p0, v2}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :cond_b
    const-string v1, "android.intent.action.SCREEN_OFF"

    .line 320
    .line 321
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    if-eqz v1, :cond_c

    .line 326
    .line 327
    iget-object p0, p0, Lfaj;->r:Lllh;

    .line 328
    .line 329
    sget-object p1, Lfad;->c:Lfad;

    .line 330
    .line 331
    check-cast p0, Llds;

    .line 332
    .line 333
    invoke-virtual {p0, p1}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 338
    .line 339
    .line 340
    move-result-object p0

    .line 341
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    if-eqz p1, :cond_1e

    .line 346
    .line 347
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    check-cast p1, Loft;

    .line 352
    .line 353
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 354
    .line 355
    .line 356
    move-result-object p2

    .line 357
    invoke-interface {p1, p2}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    goto :goto_4

    .line 361
    :cond_c
    const-string v1, "android.intent.action.HEADSET_PLUG"

    .line 362
    .line 363
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v1

    .line 367
    const/4 v6, -0x1

    .line 368
    if-eqz v1, :cond_10

    .line 369
    .line 370
    const-string p1, "state"

    .line 371
    .line 372
    invoke-virtual {p2, p1, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 373
    .line 374
    .line 375
    move-result p1

    .line 376
    if-eqz p1, :cond_e

    .line 377
    .line 378
    if-eq p1, v4, :cond_d

    .line 379
    .line 380
    goto/16 :goto_e

    .line 381
    .line 382
    :cond_d
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 383
    .line 384
    sget-object p2, Lfad;->e:Lfad;

    .line 385
    .line 386
    check-cast p1, Llds;

    .line 387
    .line 388
    invoke-virtual {p1, p2}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 397
    .line 398
    .line 399
    move-result p2

    .line 400
    if-eqz p2, :cond_f

    .line 401
    .line 402
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object p2

    .line 406
    check-cast p2, Loft;

    .line 407
    .line 408
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    invoke-interface {p2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    goto :goto_5

    .line 416
    :cond_e
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 417
    .line 418
    sget-object p2, Lfad;->e:Lfad;

    .line 419
    .line 420
    check-cast p1, Llds;

    .line 421
    .line 422
    invoke-virtual {p1, p2}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 423
    .line 424
    .line 425
    move-result-object p1

    .line 426
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 427
    .line 428
    .line 429
    move-result-object p1

    .line 430
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 431
    .line 432
    .line 433
    move-result p2

    .line 434
    if-eqz p2, :cond_f

    .line 435
    .line 436
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object p2

    .line 440
    check-cast p2, Loft;

    .line 441
    .line 442
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    invoke-interface {p2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    goto :goto_6

    .line 450
    :cond_f
    iget-object p0, p0, Lfaj;->a:Lnco;

    .line 451
    .line 452
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object p0

    .line 456
    check-cast p0, Lofi;

    .line 457
    .line 458
    invoke-interface {p0}, Lofi;->a()Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    return-void

    .line 462
    :cond_10
    const-string v1, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 463
    .line 464
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v1

    .line 468
    if-eqz v1, :cond_12

    .line 469
    .line 470
    const-string p1, "android.bluetooth.adapter.extra.STATE"

    .line 471
    .line 472
    const/high16 v0, -0x80000000

    .line 473
    .line 474
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 475
    .line 476
    .line 477
    move-result p1

    .line 478
    const/16 p2, 0xa

    .line 479
    .line 480
    if-ne p1, p2, :cond_1e

    .line 481
    .line 482
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 483
    .line 484
    sget-object p2, Lfad;->e:Lfad;

    .line 485
    .line 486
    check-cast p1, Llds;

    .line 487
    .line 488
    invoke-virtual {p1, p2}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 489
    .line 490
    .line 491
    move-result-object p1

    .line 492
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 493
    .line 494
    .line 495
    move-result-object p1

    .line 496
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 497
    .line 498
    .line 499
    move-result p2

    .line 500
    if-eqz p2, :cond_11

    .line 501
    .line 502
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object p2

    .line 506
    check-cast p2, Loft;

    .line 507
    .line 508
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-interface {p2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    goto :goto_7

    .line 516
    :cond_11
    iget-object p0, p0, Lfaj;->a:Lnco;

    .line 517
    .line 518
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object p0

    .line 522
    check-cast p0, Lofi;

    .line 523
    .line 524
    invoke-interface {p0}, Lofi;->a()Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    return-void

    .line 528
    :cond_12
    const-string v1, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"

    .line 529
    .line 530
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 531
    .line 532
    .line 533
    move-result v1

    .line 534
    const/4 v7, 0x2

    .line 535
    if-eqz v1, :cond_16

    .line 536
    .line 537
    const-string p1, "android.bluetooth.profile.extra.STATE"

    .line 538
    .line 539
    invoke-virtual {p2, p1, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 540
    .line 541
    .line 542
    move-result p1

    .line 543
    if-eqz p1, :cond_14

    .line 544
    .line 545
    if-eq p1, v7, :cond_13

    .line 546
    .line 547
    goto/16 :goto_e

    .line 548
    .line 549
    :cond_13
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 550
    .line 551
    sget-object p2, Lfad;->e:Lfad;

    .line 552
    .line 553
    check-cast p1, Llds;

    .line 554
    .line 555
    invoke-virtual {p1, p2}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 556
    .line 557
    .line 558
    move-result-object p1

    .line 559
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 560
    .line 561
    .line 562
    move-result-object p1

    .line 563
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 564
    .line 565
    .line 566
    move-result p2

    .line 567
    if-eqz p2, :cond_15

    .line 568
    .line 569
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object p2

    .line 573
    check-cast p2, Loft;

    .line 574
    .line 575
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    invoke-interface {p2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    goto :goto_8

    .line 583
    :cond_14
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 584
    .line 585
    sget-object p2, Lfad;->e:Lfad;

    .line 586
    .line 587
    check-cast p1, Llds;

    .line 588
    .line 589
    invoke-virtual {p1, p2}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 590
    .line 591
    .line 592
    move-result-object p1

    .line 593
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 594
    .line 595
    .line 596
    move-result-object p1

    .line 597
    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 598
    .line 599
    .line 600
    move-result p2

    .line 601
    if-eqz p2, :cond_15

    .line 602
    .line 603
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object p2

    .line 607
    check-cast p2, Loft;

    .line 608
    .line 609
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    invoke-interface {p2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    goto :goto_9

    .line 617
    :cond_15
    iget-object p0, p0, Lfaj;->a:Lnco;

    .line 618
    .line 619
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object p0

    .line 623
    check-cast p0, Lofi;

    .line 624
    .line 625
    invoke-interface {p0}, Lofi;->a()Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    return-void

    .line 629
    :cond_16
    sget-object p2, Lfaj;->i:Ljava/util/Set;

    .line 630
    .line 631
    invoke-static {p2, v0}, Lobr;->az(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    move-result p2

    .line 635
    if-eqz p2, :cond_1a

    .line 636
    .line 637
    if-eqz p1, :cond_17

    .line 638
    .line 639
    const-string p2, "wifi"

    .line 640
    .line 641
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    move-result-object p1

    .line 645
    goto :goto_a

    .line 646
    :cond_17
    move-object p1, v5

    .line 647
    :goto_a
    iget-object p2, p0, Lfaj;->o:Lhdy;

    .line 648
    .line 649
    check-cast p1, Landroid/net/wifi/WifiManager;

    .line 650
    .line 651
    invoke-interface {p2}, Lhdy;->f()Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object p2

    .line 655
    check-cast p2, Lexb;

    .line 656
    .line 657
    iget-boolean p2, p2, Lexb;->t:Z

    .line 658
    .line 659
    if-eqz p2, :cond_1e

    .line 660
    .line 661
    if-eqz p1, :cond_18

    .line 662
    .line 663
    invoke-virtual {p1}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 664
    .line 665
    .line 666
    move-result-object p1

    .line 667
    if-eqz p1, :cond_18

    .line 668
    .line 669
    invoke-virtual {p1}, Landroid/net/wifi/WifiInfo;->getSupplicantState()Landroid/net/wifi/SupplicantState;

    .line 670
    .line 671
    .line 672
    move-result-object v5

    .line 673
    :cond_18
    if-eqz v5, :cond_1e

    .line 674
    .line 675
    sget-object p1, Lfaf;->a:[I

    .line 676
    .line 677
    invoke-virtual {v5}, Landroid/net/wifi/SupplicantState;->ordinal()I

    .line 678
    .line 679
    .line 680
    move-result p2

    .line 681
    aget p1, p1, p2

    .line 682
    .line 683
    if-eq p1, v4, :cond_19

    .line 684
    .line 685
    if-eq p1, v7, :cond_19

    .line 686
    .line 687
    goto/16 :goto_e

    .line 688
    .line 689
    :cond_19
    iget-object p1, p0, Lfaj;->m:Lnco;

    .line 690
    .line 691
    invoke-interface {p1}, Lnco;->a()Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object p1

    .line 695
    check-cast p1, Loft;

    .line 696
    .line 697
    invoke-interface {p1, v2}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    iget-object p0, p0, Lfaj;->m:Lnco;

    .line 701
    .line 702
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object p0

    .line 706
    check-cast p0, Loft;

    .line 707
    .line 708
    const-string p1, "home"

    .line 709
    .line 710
    invoke-interface {p0, p1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    return-void

    .line 714
    :cond_1a
    const-string p1, "android.intent.action.LOCALE_CHANGED"

    .line 715
    .line 716
    invoke-static {v0, p1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 717
    .line 718
    .line 719
    move-result p1

    .line 720
    if-eqz p1, :cond_1e

    .line 721
    .line 722
    iget-object p0, p0, Lfaj;->r:Lllh;

    .line 723
    .line 724
    sget-object p1, Lfad;->f:Lfad;

    .line 725
    .line 726
    check-cast p0, Llds;

    .line 727
    .line 728
    invoke-virtual {p0, p1}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 729
    .line 730
    .line 731
    move-result-object p0

    .line 732
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 733
    .line 734
    .line 735
    move-result-object p0

    .line 736
    :goto_b
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 737
    .line 738
    .line 739
    move-result p1

    .line 740
    if-eqz p1, :cond_1e

    .line 741
    .line 742
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object p1

    .line 746
    check-cast p1, Loft;

    .line 747
    .line 748
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 749
    .line 750
    .line 751
    move-result-object p2

    .line 752
    invoke-interface {p1, p2}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    goto :goto_b

    .line 756
    :cond_1b
    :goto_c
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 757
    .line 758
    const/16 v0, 0x23

    .line 759
    .line 760
    if-lt p1, v0, :cond_1e

    .line 761
    .line 762
    iget-object p1, p0, Lfaj;->p:Lhdy;

    .line 763
    .line 764
    invoke-interface {p1}, Lhdy;->f()Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object p1

    .line 768
    check-cast p1, Lfjw;

    .line 769
    .line 770
    iget-boolean p1, p1, Lfjw;->f:Z

    .line 771
    .line 772
    if-eqz p1, :cond_1e

    .line 773
    .line 774
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 775
    .line 776
    .line 777
    move-result-object p1

    .line 778
    if-eqz p1, :cond_1e

    .line 779
    .line 780
    const-class v0, Landroid/os/UserHandle;

    .line 781
    .line 782
    invoke-virtual {p1, v2, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 783
    .line 784
    .line 785
    move-result-object p1

    .line 786
    check-cast p1, Landroid/os/UserHandle;

    .line 787
    .line 788
    if-eqz p1, :cond_1e

    .line 789
    .line 790
    iget-object v0, p0, Lfaj;->p:Lhdy;

    .line 791
    .line 792
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v0

    .line 796
    check-cast v0, Lfjw;

    .line 797
    .line 798
    iget-boolean v0, v0, Lfjw;->a:Z

    .line 799
    .line 800
    if-eqz v0, :cond_1c

    .line 801
    .line 802
    sget-object v0, Lfaj;->d:Llph;

    .line 803
    .line 804
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 805
    .line 806
    .line 807
    move-result-object v0

    .line 808
    check-cast v0, Llpe;

    .line 809
    .line 810
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v1

    .line 814
    const-string v2, "profile changed broadcast received, %s,  %s"

    .line 815
    .line 816
    invoke-interface {v0, v2, v1, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 817
    .line 818
    .line 819
    :cond_1c
    iget-object v0, p0, Lfaj;->q:Landroid/os/UserManager;

    .line 820
    .line 821
    invoke-virtual {v0, p1}, Landroid/os/UserManager;->getUserProperties(Landroid/os/UserHandle;)Landroid/content/pm/UserProperties;

    .line 822
    .line 823
    .line 824
    move-result-object p1

    .line 825
    const-string v0, "getUserProperties(...)"

    .line 826
    .line 827
    invoke-static {p1, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 828
    .line 829
    .line 830
    invoke-virtual {p1}, Landroid/content/pm/UserProperties;->getShowInQuietMode()I

    .line 831
    .line 832
    .line 833
    move-result p1

    .line 834
    if-ne p1, v4, :cond_1e

    .line 835
    .line 836
    iget-object p1, p0, Lfaj;->r:Lllh;

    .line 837
    .line 838
    sget-object v0, Lfad;->a:Lfad;

    .line 839
    .line 840
    check-cast p1, Llds;

    .line 841
    .line 842
    invoke-virtual {p1, v0}, Llds;->A(Ljava/lang/Object;)Ljava/util/Set;

    .line 843
    .line 844
    .line 845
    move-result-object p1

    .line 846
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 847
    .line 848
    .line 849
    move-result-object p1

    .line 850
    :goto_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 851
    .line 852
    .line 853
    move-result v0

    .line 854
    if-eqz v0, :cond_1d

    .line 855
    .line 856
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    check-cast v0, Loft;

    .line 861
    .line 862
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    move-result-object v1

    .line 866
    invoke-static {v1, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    move-result v1

    .line 870
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 871
    .line 872
    .line 873
    move-result-object v1

    .line 874
    invoke-interface {v0, v1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 875
    .line 876
    .line 877
    goto :goto_d

    .line 878
    :cond_1d
    iget-object p0, p0, Lfaj;->a:Lnco;

    .line 879
    .line 880
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object p0

    .line 884
    check-cast p0, Lofi;

    .line 885
    .line 886
    invoke-interface {p0}, Lofi;->a()Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    :cond_1e
    :goto_e
    return-void
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method
