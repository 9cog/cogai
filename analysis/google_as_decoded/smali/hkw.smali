.class public final Lhkw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/Handler$Callback;


# static fields
.field public static final a:Lcom/google/android/gms/common/api/Status;

.field public static final b:Lcom/google/android/gms/common/api/Status;

.field public static final c:Ljava/lang/Object;

.field private static m:Lhkw;


# instance fields
.field public d:J

.field public final e:Landroid/content/Context;

.field public final f:Lhiy;

.field public final g:Lhmg;

.field public final h:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final i:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final j:Ljava/util/Map;

.field public final k:Landroid/os/Handler;

.field public volatile l:Z

.field private final n:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const-string v2, "Sign-out occurred while this API call was in progress."

    .line 5
    .line 6
    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lhkw;->a:Lcom/google/android/gms/common/api/Status;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 12
    .line 13
    const-string v2, "The user must be signed in to make this API call."

    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lhkw;->b:Lcom/google/android/gms/common/api/Status;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/Object;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lhkw;->c:Ljava/lang/Object;

    .line 26
    .line 27
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method private constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lhiy;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x2710

    .line 5
    .line 6
    iput-wide v0, p0, Lhkw;->d:J

    .line 7
    .line 8
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lhkw;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    .line 16
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lhkw;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    .line 24
    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    .line 25
    .line 26
    const/4 v3, 0x5

    .line 27
    const/high16 v4, 0x3f400000    # 0.75f

    .line 28
    .line 29
    invoke-direct {v0, v3, v4, v1}, Lj$/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lhkw;->j:Ljava/util/Map;

    .line 33
    .line 34
    new-instance v0, Lpv;

    .line 35
    .line 36
    invoke-direct {v0}, Lpv;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lhkw;->n:Ljava/util/Set;

    .line 40
    .line 41
    iput-boolean v1, p0, Lhkw;->l:Z

    .line 42
    .line 43
    iput-object p1, p0, Lhkw;->e:Landroid/content/Context;

    .line 44
    .line 45
    new-instance v0, Lhng;

    .line 46
    .line 47
    invoke-direct {v0, p2, p0}, Lhng;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lhkw;->k:Landroid/os/Handler;

    .line 51
    .line 52
    iput-object p3, p0, Lhkw;->f:Lhiy;

    .line 53
    .line 54
    new-instance p2, Lhmg;

    .line 55
    .line 56
    invoke-direct {p2, p3}, Lhmg;-><init>(Lhiz;)V

    .line 57
    .line 58
    .line 59
    iput-object p2, p0, Lhkw;->g:Lhmg;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    sget-object p2, Lhnb;->b:Ljava/lang/Boolean;

    .line 66
    .line 67
    if-nez p2, :cond_0

    .line 68
    .line 69
    const-string p2, "android.hardware.type.automotive"

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    sput-object p1, Lhnb;->b:Ljava/lang/Boolean;

    .line 80
    .line 81
    :cond_0
    sget-object p1, Lhnb;->b:Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_1

    .line 88
    .line 89
    iput-boolean v2, p0, Lhkw;->l:Z

    .line 90
    .line 91
    :cond_1
    const/4 p0, 0x6

    .line 92
    invoke-virtual {v0, p0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {v0, p0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 97
    .line 98
    .line 99
    return-void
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
.end method

.method public static a(Lhki;Lhis;)Lcom/google/android/gms/common/api/Status;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    iget-object p0, p0, Lhki;->a:Licq;

    .line 4
    .line 5
    iget-object p0, p0, Licq;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v3, "API: "

    .line 14
    .line 15
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p0, Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, " is not available on this device. Connection failed with: "

    .line 24
    .line 25
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    iget-object v1, p1, Lhis;->d:Landroid/app/PendingIntent;

    .line 36
    .line 37
    const/16 v2, 0x11

    .line 38
    .line 39
    invoke-direct {v0, v2, p0, v1, p1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lhis;)V

    .line 40
    .line 41
    .line 42
    return-object v0
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public static b(Landroid/content/Context;)Lhkw;
    .locals 5

    .line 1
    sget-object v0, Lhkw;->c:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lhkw;->m:Lhkw;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    sget-object v1, Lhmb;->a:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    :try_start_1
    sget-object v2, Lhmb;->b:Landroid/os/HandlerThread;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    monitor-exit v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v2, Landroid/os/HandlerThread;

    .line 18
    .line 19
    const-string v3, "GoogleApiHandler"

    .line 20
    .line 21
    const/16 v4, 0x9

    .line 22
    .line 23
    invoke-direct {v2, v3, v4}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    sput-object v2, Lhmb;->b:Landroid/os/HandlerThread;

    .line 27
    .line 28
    sget-object v2, Lhmb;->b:Landroid/os/HandlerThread;

    .line 29
    .line 30
    invoke-virtual {v2}, Landroid/os/HandlerThread;->start()V

    .line 31
    .line 32
    .line 33
    sget-object v2, Lhmb;->b:Landroid/os/HandlerThread;

    .line 34
    .line 35
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_0
    :try_start_2
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Lhkw;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    sget-object v3, Lhiy;->a:Lhiy;

    .line 47
    .line 48
    invoke-direct {v2, p0, v1, v3}, Lhkw;-><init>(Landroid/content/Context;Landroid/os/Looper;Lhiy;)V

    .line 49
    .line 50
    .line 51
    sput-object v2, Lhkw;->m:Lhkw;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catchall_0
    move-exception p0

    .line 55
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 56
    :try_start_4
    throw p0

    .line 57
    :cond_1
    :goto_1
    sget-object p0, Lhkw;->m:Lhkw;

    .line 58
    .line 59
    monitor-exit v0

    .line 60
    return-object p0

    .line 61
    :catchall_1
    move-exception p0

    .line 62
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 63
    throw p0
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method private final e(Lhjr;)Lhks;
    .locals 2

    .line 1
    iget-object v0, p0, Lhkw;->j:Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p1, Lhjr;->d:Lhki;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lhks;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lhks;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, Lhks;-><init>(Lhkw;Lhjr;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lhkw;->j:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {v0}, Lhks;->p()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, Lhkw;->n:Ljava/util/Set;

    .line 30
    .line 31
    invoke-interface {p0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v0}, Lhks;->d()V

    .line 35
    .line 36
    .line 37
    return-object v0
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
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


# virtual methods
.method public final c(Lhis;I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Lhkw;->d(Lhis;I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lhkw;->k:Landroid/os/Handler;

    .line 8
    .line 9
    const/4 v0, 0x5

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v0, p2, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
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

.method final d(Lhis;I)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lhkw;->e:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lhnd;->M(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object p0, p0, Lhkw;->f:Lhiy;

    .line 12
    .line 13
    invoke-virtual {p1}, Lhis;->a()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p1, Lhis;->d:Landroid/app/PendingIntent;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget v1, p1, Lhis;->c:I

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {p0, v0, v1, v3}, Lhiz;->e(Landroid/content/Context;ILjava/lang/String;)Landroid/app/PendingIntent;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :goto_0
    if-eqz v1, :cond_2

    .line 30
    .line 31
    iget p1, p1, Lhis;->c:I

    .line 32
    .line 33
    const-class v3, Lcom/google/android/gms/common/api/GoogleApiActivity;

    .line 34
    .line 35
    new-instance v4, Landroid/content/Intent;

    .line 36
    .line 37
    invoke-direct {v4, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 38
    .line 39
    .line 40
    const-string v3, "pending_intent"

    .line 41
    .line 42
    invoke-virtual {v4, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 43
    .line 44
    .line 45
    const-string v1, "failing_client_id"

    .line 46
    .line 47
    invoke-virtual {v4, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 48
    .line 49
    .line 50
    const-string p2, "notify_manager"

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    invoke-virtual {v4, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    const/high16 p2, 0xa000000

    .line 57
    .line 58
    invoke-static {v0, v2, v4, p2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p0, v0, p1, p2}, Lhiy;->a(Landroid/content/Context;ILandroid/app/PendingIntent;)V

    .line 63
    .line 64
    .line 65
    move v2, v1

    .line 66
    :cond_2
    :goto_1
    return v2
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
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 8

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const-wide/32 v1, 0x493e0

    .line 4
    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x1

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget p0, p1, Landroid/os/Message;->what:I

    .line 13
    .line 14
    new-instance p1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v0, "Unknown message id: "

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "GoogleApiManager"

    .line 29
    .line 30
    invoke-static {p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    return v3

    .line 34
    :pswitch_0
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Lhky;

    .line 37
    .line 38
    iget-wide v0, p0, Lhky;->c:J

    .line 39
    .line 40
    iget p1, p0, Lhky;->b:I

    .line 41
    .line 42
    iget-object p0, p0, Lhky;->a:Lhmn;

    .line 43
    .line 44
    throw v4

    .line 45
    :pswitch_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Lhkt;

    .line 48
    .line 49
    iget-object v0, p0, Lhkw;->j:Ljava/util/Map;

    .line 50
    .line 51
    iget-object v1, p1, Lhkt;->a:Lhki;

    .line 52
    .line 53
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_13

    .line 58
    .line 59
    iget-object p0, p0, Lhkw;->j:Ljava/util/Map;

    .line 60
    .line 61
    iget-object v0, p1, Lhkt;->a:Lhki;

    .line 62
    .line 63
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Lhks;

    .line 68
    .line 69
    iget-object v0, p0, Lhks;->g:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_13

    .line 76
    .line 77
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 78
    .line 79
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 80
    .line 81
    const/16 v1, 0xf

    .line 82
    .line 83
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 87
    .line 88
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 89
    .line 90
    const/16 v1, 0x10

    .line 91
    .line 92
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p1, Lhkt;->b:Lhiv;

    .line 96
    .line 97
    iget-object v0, p0, Lhks;->a:Ljava/util/Queue;

    .line 98
    .line 99
    new-instance v1, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-interface {v0}, Ljava/util/Queue;->size()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lhks;->a:Ljava/util/Queue;

    .line 109
    .line 110
    invoke-interface {v0}, Ljava/util/Queue;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_2

    .line 119
    .line 120
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    check-cast v2, Lhkh;

    .line 125
    .line 126
    instance-of v4, v2, Lhkd;

    .line 127
    .line 128
    if-eqz v4, :cond_0

    .line 129
    .line 130
    move-object v4, v2

    .line 131
    check-cast v4, Lhkd;

    .line 132
    .line 133
    invoke-virtual {v4, p0}, Lhkd;->b(Lhks;)[Lhiv;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    if-eqz v4, :cond_0

    .line 138
    .line 139
    move v6, v3

    .line 140
    :goto_1
    if-gtz v6, :cond_0

    .line 141
    .line 142
    aget-object v7, v4, v6

    .line 143
    .line 144
    invoke-static {v7, p1}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    if-eqz v7, :cond_1

    .line 149
    .line 150
    if-ltz v6, :cond_0

    .line 151
    .line 152
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    :goto_2
    if-ge v3, v0, :cond_13

    .line 164
    .line 165
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    check-cast v2, Lhkh;

    .line 170
    .line 171
    iget-object v4, p0, Lhks;->a:Ljava/util/Queue;

    .line 172
    .line 173
    invoke-interface {v4, v2}, Ljava/util/Queue;->remove(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    new-instance v4, Lhkc;

    .line 177
    .line 178
    invoke-direct {v4, p1}, Lhkc;-><init>(Lhiv;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v4}, Lhkh;->e(Ljava/lang/Exception;)V

    .line 182
    .line 183
    .line 184
    add-int/lit8 v3, v3, 0x1

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :pswitch_2
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast p1, Lhkt;

    .line 190
    .line 191
    iget-object v0, p0, Lhkw;->j:Ljava/util/Map;

    .line 192
    .line 193
    iget-object v1, p1, Lhkt;->a:Lhki;

    .line 194
    .line 195
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_13

    .line 200
    .line 201
    iget-object p0, p0, Lhkw;->j:Ljava/util/Map;

    .line 202
    .line 203
    iget-object v0, p1, Lhkt;->a:Lhki;

    .line 204
    .line 205
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    check-cast p0, Lhks;

    .line 210
    .line 211
    iget-object v0, p0, Lhks;->g:Ljava/util/List;

    .line 212
    .line 213
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    if-eqz p1, :cond_13

    .line 218
    .line 219
    iget-boolean p1, p0, Lhks;->f:Z

    .line 220
    .line 221
    if-nez p1, :cond_13

    .line 222
    .line 223
    iget-object p1, p0, Lhks;->b:Lhjo;

    .line 224
    .line 225
    invoke-interface {p1}, Lhjo;->f()Z

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-nez p1, :cond_3

    .line 230
    .line 231
    invoke-virtual {p0}, Lhks;->d()V

    .line 232
    .line 233
    .line 234
    goto/16 :goto_9

    .line 235
    .line 236
    :cond_3
    invoke-virtual {p0}, Lhks;->g()V

    .line 237
    .line 238
    .line 239
    goto/16 :goto_9

    .line 240
    .line 241
    :pswitch_3
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 242
    .line 243
    check-cast p0, Lhjl;

    .line 244
    .line 245
    throw v4

    .line 246
    :pswitch_4
    iget-object v0, p0, Lhkw;->j:Ljava/util/Map;

    .line 247
    .line 248
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 249
    .line 250
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_13

    .line 255
    .line 256
    iget-object p0, p0, Lhkw;->j:Ljava/util/Map;

    .line 257
    .line 258
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 259
    .line 260
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    check-cast p0, Lhks;

    .line 265
    .line 266
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 267
    .line 268
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 269
    .line 270
    invoke-static {p1}, Lgrx;->k(Landroid/os/Handler;)V

    .line 271
    .line 272
    .line 273
    iget-object p1, p0, Lhks;->b:Lhjo;

    .line 274
    .line 275
    invoke-interface {p1}, Lhjo;->f()Z

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    if-eqz p1, :cond_13

    .line 280
    .line 281
    iget-object p1, p0, Lhks;->d:Ljava/util/Map;

    .line 282
    .line 283
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    if-eqz p1, :cond_13

    .line 288
    .line 289
    iget-object p1, p0, Lhks;->i:Licq;

    .line 290
    .line 291
    iget-object v0, p1, Licq;->b:Ljava/lang/Object;

    .line 292
    .line 293
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    if-eqz v0, :cond_5

    .line 298
    .line 299
    iget-object p1, p1, Licq;->a:Ljava/lang/Object;

    .line 300
    .line 301
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 302
    .line 303
    .line 304
    move-result p1

    .line 305
    if-nez p1, :cond_4

    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_4
    iget-object p0, p0, Lhks;->b:Lhjo;

    .line 309
    .line 310
    const-string p1, "Timing out service connection."

    .line 311
    .line 312
    invoke-interface {p0, p1}, Lhjo;->e(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    goto/16 :goto_9

    .line 316
    .line 317
    :cond_5
    :goto_3
    invoke-virtual {p0}, Lhks;->m()V

    .line 318
    .line 319
    .line 320
    goto/16 :goto_9

    .line 321
    .line 322
    :pswitch_5
    iget-object v0, p0, Lhkw;->j:Ljava/util/Map;

    .line 323
    .line 324
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 325
    .line 326
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_13

    .line 331
    .line 332
    iget-object p0, p0, Lhkw;->j:Ljava/util/Map;

    .line 333
    .line 334
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 335
    .line 336
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    check-cast p0, Lhks;

    .line 341
    .line 342
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 343
    .line 344
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 345
    .line 346
    invoke-static {p1}, Lgrx;->k(Landroid/os/Handler;)V

    .line 347
    .line 348
    .line 349
    iget-boolean p1, p0, Lhks;->f:Z

    .line 350
    .line 351
    if-eqz p1, :cond_13

    .line 352
    .line 353
    invoke-virtual {p0}, Lhks;->o()V

    .line 354
    .line 355
    .line 356
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 357
    .line 358
    iget-object v0, p1, Lhkw;->f:Lhiy;

    .line 359
    .line 360
    iget-object p1, p1, Lhkw;->e:Landroid/content/Context;

    .line 361
    .line 362
    invoke-virtual {v0, p1}, Lhiz;->b(Landroid/content/Context;)I

    .line 363
    .line 364
    .line 365
    move-result p1

    .line 366
    const/16 v0, 0x12

    .line 367
    .line 368
    if-ne p1, v0, :cond_6

    .line 369
    .line 370
    const-string p1, "Connection timed out waiting for Google Play services update to complete."

    .line 371
    .line 372
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 373
    .line 374
    const/16 v1, 0x15

    .line 375
    .line 376
    invoke-direct {v0, v1, p1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    .line 377
    .line 378
    .line 379
    goto :goto_4

    .line 380
    :cond_6
    const-string p1, "API failed to connect while resuming due to an unknown error."

    .line 381
    .line 382
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 383
    .line 384
    const/16 v1, 0x16

    .line 385
    .line 386
    invoke-direct {v0, v1, p1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    .line 387
    .line 388
    .line 389
    :goto_4
    invoke-virtual {p0, v0}, Lhks;->f(Lcom/google/android/gms/common/api/Status;)V

    .line 390
    .line 391
    .line 392
    iget-object p0, p0, Lhks;->b:Lhjo;

    .line 393
    .line 394
    const-string p1, "Timing out connection while resuming."

    .line 395
    .line 396
    invoke-interface {p0, p1}, Lhjo;->e(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    goto/16 :goto_9

    .line 400
    .line 401
    :pswitch_6
    iget-object p1, p0, Lhkw;->n:Ljava/util/Set;

    .line 402
    .line 403
    new-instance v0, Lpu;

    .line 404
    .line 405
    check-cast p1, Lpv;

    .line 406
    .line 407
    invoke-direct {v0, p1}, Lpu;-><init>(Lpv;)V

    .line 408
    .line 409
    .line 410
    :cond_7
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 411
    .line 412
    .line 413
    move-result p1

    .line 414
    if-eqz p1, :cond_8

    .line 415
    .line 416
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object p1

    .line 420
    check-cast p1, Lhki;

    .line 421
    .line 422
    iget-object v1, p0, Lhkw;->j:Ljava/util/Map;

    .line 423
    .line 424
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object p1

    .line 428
    check-cast p1, Lhks;

    .line 429
    .line 430
    if-eqz p1, :cond_7

    .line 431
    .line 432
    invoke-virtual {p1}, Lhks;->n()V

    .line 433
    .line 434
    .line 435
    goto :goto_5

    .line 436
    :cond_8
    iget-object p0, p0, Lhkw;->n:Ljava/util/Set;

    .line 437
    .line 438
    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 439
    .line 440
    .line 441
    goto/16 :goto_9

    .line 442
    .line 443
    :pswitch_7
    iget-object v0, p0, Lhkw;->j:Ljava/util/Map;

    .line 444
    .line 445
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 446
    .line 447
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 448
    .line 449
    .line 450
    move-result v0

    .line 451
    if-eqz v0, :cond_13

    .line 452
    .line 453
    iget-object p0, p0, Lhkw;->j:Ljava/util/Map;

    .line 454
    .line 455
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 456
    .line 457
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object p0

    .line 461
    check-cast p0, Lhks;

    .line 462
    .line 463
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 464
    .line 465
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 466
    .line 467
    invoke-static {p1}, Lgrx;->k(Landroid/os/Handler;)V

    .line 468
    .line 469
    .line 470
    iget-boolean p1, p0, Lhks;->f:Z

    .line 471
    .line 472
    if-eqz p1, :cond_13

    .line 473
    .line 474
    invoke-virtual {p0}, Lhks;->d()V

    .line 475
    .line 476
    .line 477
    goto/16 :goto_9

    .line 478
    .line 479
    :pswitch_8
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 480
    .line 481
    check-cast p1, Lhjr;

    .line 482
    .line 483
    invoke-direct {p0, p1}, Lhkw;->e(Lhjr;)Lhks;

    .line 484
    .line 485
    .line 486
    goto/16 :goto_9

    .line 487
    .line 488
    :pswitch_9
    iget-object p1, p0, Lhkw;->e:Landroid/content/Context;

    .line 489
    .line 490
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 491
    .line 492
    .line 493
    move-result-object p1

    .line 494
    instance-of p1, p1, Landroid/app/Application;

    .line 495
    .line 496
    if-eqz p1, :cond_13

    .line 497
    .line 498
    iget-object p1, p0, Lhkw;->e:Landroid/content/Context;

    .line 499
    .line 500
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 501
    .line 502
    .line 503
    move-result-object p1

    .line 504
    check-cast p1, Landroid/app/Application;

    .line 505
    .line 506
    sget-object v0, Lhkj;->a:Lhkj;

    .line 507
    .line 508
    monitor-enter v0

    .line 509
    :try_start_0
    sget-object v3, Lhkj;->a:Lhkj;

    .line 510
    .line 511
    iget-boolean v6, v3, Lhkj;->e:Z

    .line 512
    .line 513
    if-nez v6, :cond_9

    .line 514
    .line 515
    invoke-virtual {p1, v3}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 516
    .line 517
    .line 518
    sget-object v3, Lhkj;->a:Lhkj;

    .line 519
    .line 520
    invoke-virtual {p1, v3}, Landroid/app/Application;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 521
    .line 522
    .line 523
    sget-object p1, Lhkj;->a:Lhkj;

    .line 524
    .line 525
    iput-boolean v5, p1, Lhkj;->e:Z

    .line 526
    .line 527
    :cond_9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 528
    sget-object p1, Lhkj;->a:Lhkj;

    .line 529
    .line 530
    new-instance v0, Lpac;

    .line 531
    .line 532
    invoke-direct {v0, p0, v4}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 533
    .line 534
    .line 535
    monitor-enter p1

    .line 536
    :try_start_1
    iget-object v3, p1, Lhkj;->d:Ljava/util/ArrayList;

    .line 537
    .line 538
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 542
    sget-object p1, Lhkj;->a:Lhkj;

    .line 543
    .line 544
    iget-object v0, p1, Lhkj;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 545
    .line 546
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 547
    .line 548
    .line 549
    move-result v0

    .line 550
    if-nez v0, :cond_b

    .line 551
    .line 552
    sget-object v0, Lhnc;->a:Ljava/lang/Boolean;

    .line 553
    .line 554
    if-nez v0, :cond_a

    .line 555
    .line 556
    invoke-static {}, Landroid/os/Process;->isIsolated()Z

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    sput-object v0, Lhnc;->a:Ljava/lang/Boolean;

    .line 565
    .line 566
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 567
    .line 568
    .line 569
    move-result v0

    .line 570
    if-nez v0, :cond_13

    .line 571
    .line 572
    new-instance v0, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 573
    .line 574
    invoke-direct {v0}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 575
    .line 576
    .line 577
    invoke-static {v0}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 578
    .line 579
    .line 580
    iget-object v3, p1, Lhkj;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 581
    .line 582
    invoke-virtual {v3, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 583
    .line 584
    .line 585
    move-result v3

    .line 586
    if-nez v3, :cond_b

    .line 587
    .line 588
    iget v0, v0, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 589
    .line 590
    const/16 v3, 0x64

    .line 591
    .line 592
    if-le v0, v3, :cond_b

    .line 593
    .line 594
    iget-object v0, p1, Lhkj;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 595
    .line 596
    invoke-virtual {v0, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 597
    .line 598
    .line 599
    :cond_b
    iget-object p1, p1, Lhkj;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 600
    .line 601
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 602
    .line 603
    .line 604
    move-result p1

    .line 605
    if-nez p1, :cond_13

    .line 606
    .line 607
    iput-wide v1, p0, Lhkw;->d:J

    .line 608
    .line 609
    goto/16 :goto_9

    .line 610
    .line 611
    :catchall_0
    move-exception p0

    .line 612
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 613
    throw p0

    .line 614
    :catchall_1
    move-exception p0

    .line 615
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 616
    throw p0

    .line 617
    :pswitch_a
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 618
    .line 619
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 620
    .line 621
    check-cast p1, Lhis;

    .line 622
    .line 623
    iget-object p0, p0, Lhkw;->j:Ljava/util/Map;

    .line 624
    .line 625
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 626
    .line 627
    .line 628
    move-result-object p0

    .line 629
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 630
    .line 631
    .line 632
    move-result-object p0

    .line 633
    :cond_c
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 634
    .line 635
    .line 636
    move-result v1

    .line 637
    if-eqz v1, :cond_d

    .line 638
    .line 639
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v1

    .line 643
    check-cast v1, Lhks;

    .line 644
    .line 645
    iget v2, v1, Lhks;->e:I

    .line 646
    .line 647
    if-ne v2, v0, :cond_c

    .line 648
    .line 649
    move-object v4, v1

    .line 650
    :cond_d
    if-eqz v4, :cond_f

    .line 651
    .line 652
    iget p0, p1, Lhis;->c:I

    .line 653
    .line 654
    const/16 v0, 0xd

    .line 655
    .line 656
    if-ne p0, v0, :cond_e

    .line 657
    .line 658
    new-instance p0, Lcom/google/android/gms/common/api/Status;

    .line 659
    .line 660
    sget-object v0, Lhjk;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 661
    .line 662
    iget-object p1, p1, Lhis;->e:Ljava/lang/String;

    .line 663
    .line 664
    new-instance v0, Ljava/lang/StringBuilder;

    .line 665
    .line 666
    const-string v1, "Error resolution was canceled by the user, original error message: CANCELED: "

    .line 667
    .line 668
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 672
    .line 673
    .line 674
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object p1

    .line 678
    const/16 v0, 0x11

    .line 679
    .line 680
    invoke-direct {p0, v0, p1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v4, p0}, Lhks;->f(Lcom/google/android/gms/common/api/Status;)V

    .line 684
    .line 685
    .line 686
    goto/16 :goto_9

    .line 687
    .line 688
    :cond_e
    iget-object p0, v4, Lhks;->c:Lhki;

    .line 689
    .line 690
    invoke-static {p0, p1}, Lhkw;->a(Lhki;Lhis;)Lcom/google/android/gms/common/api/Status;

    .line 691
    .line 692
    .line 693
    move-result-object p0

    .line 694
    invoke-virtual {v4, p0}, Lhks;->f(Lcom/google/android/gms/common/api/Status;)V

    .line 695
    .line 696
    .line 697
    goto/16 :goto_9

    .line 698
    .line 699
    :cond_f
    const-string p0, "Could not find API instance "

    .line 700
    .line 701
    const-string p1, " while trying to fail enqueued calls."

    .line 702
    .line 703
    invoke-static {v0, p0, p1}, La;->ar(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 704
    .line 705
    .line 706
    move-result-object p0

    .line 707
    new-instance p1, Ljava/lang/Exception;

    .line 708
    .line 709
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 710
    .line 711
    .line 712
    const-string v0, "GoogleApiManager"

    .line 713
    .line 714
    invoke-static {v0, p0, p1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 715
    .line 716
    .line 717
    goto/16 :goto_9

    .line 718
    .line 719
    :pswitch_b
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 720
    .line 721
    check-cast p1, Lhla;

    .line 722
    .line 723
    iget-object v0, p0, Lhkw;->j:Ljava/util/Map;

    .line 724
    .line 725
    iget-object v1, p1, Lhla;->c:Ljava/lang/Object;

    .line 726
    .line 727
    check-cast v1, Lhjr;

    .line 728
    .line 729
    iget-object v1, v1, Lhjr;->d:Lhki;

    .line 730
    .line 731
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object v0

    .line 735
    check-cast v0, Lhks;

    .line 736
    .line 737
    if-nez v0, :cond_10

    .line 738
    .line 739
    iget-object v0, p1, Lhla;->c:Ljava/lang/Object;

    .line 740
    .line 741
    check-cast v0, Lhjr;

    .line 742
    .line 743
    invoke-direct {p0, v0}, Lhkw;->e(Lhjr;)Lhks;

    .line 744
    .line 745
    .line 746
    move-result-object v0

    .line 747
    :cond_10
    invoke-virtual {v0}, Lhks;->p()Z

    .line 748
    .line 749
    .line 750
    move-result v1

    .line 751
    if-eqz v1, :cond_11

    .line 752
    .line 753
    iget-object p0, p0, Lhkw;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 754
    .line 755
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 756
    .line 757
    .line 758
    move-result p0

    .line 759
    iget v1, p1, Lhla;->a:I

    .line 760
    .line 761
    if-eq p0, v1, :cond_11

    .line 762
    .line 763
    iget-object p0, p1, Lhla;->b:Ljava/lang/Object;

    .line 764
    .line 765
    sget-object p1, Lhkw;->a:Lcom/google/android/gms/common/api/Status;

    .line 766
    .line 767
    check-cast p0, Lhkh;

    .line 768
    .line 769
    invoke-virtual {p0, p1}, Lhkh;->d(Lcom/google/android/gms/common/api/Status;)V

    .line 770
    .line 771
    .line 772
    invoke-virtual {v0}, Lhks;->n()V

    .line 773
    .line 774
    .line 775
    goto :goto_9

    .line 776
    :cond_11
    iget-object p0, p1, Lhla;->b:Ljava/lang/Object;

    .line 777
    .line 778
    check-cast p0, Lhkh;

    .line 779
    .line 780
    invoke-virtual {v0, p0}, Lhks;->e(Lhkh;)V

    .line 781
    .line 782
    .line 783
    goto :goto_9

    .line 784
    :pswitch_c
    iget-object p0, p0, Lhkw;->j:Ljava/util/Map;

    .line 785
    .line 786
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 787
    .line 788
    .line 789
    move-result-object p0

    .line 790
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 791
    .line 792
    .line 793
    move-result-object p0

    .line 794
    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 795
    .line 796
    .line 797
    move-result p1

    .line 798
    if-eqz p1, :cond_13

    .line 799
    .line 800
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object p1

    .line 804
    check-cast p1, Lhks;

    .line 805
    .line 806
    invoke-virtual {p1}, Lhks;->c()V

    .line 807
    .line 808
    .line 809
    invoke-virtual {p1}, Lhks;->d()V

    .line 810
    .line 811
    .line 812
    goto :goto_6

    .line 813
    :pswitch_d
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 814
    .line 815
    check-cast p0, Lhie;

    .line 816
    .line 817
    throw v4

    .line 818
    :pswitch_e
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 819
    .line 820
    check-cast p1, Ljava/lang/Boolean;

    .line 821
    .line 822
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 823
    .line 824
    .line 825
    move-result p1

    .line 826
    if-eq v5, p1, :cond_12

    .line 827
    .line 828
    goto :goto_7

    .line 829
    :cond_12
    const-wide/16 v1, 0x2710

    .line 830
    .line 831
    :goto_7
    iput-wide v1, p0, Lhkw;->d:J

    .line 832
    .line 833
    iget-object p1, p0, Lhkw;->k:Landroid/os/Handler;

    .line 834
    .line 835
    const/16 v0, 0xc

    .line 836
    .line 837
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 838
    .line 839
    .line 840
    iget-object p1, p0, Lhkw;->j:Ljava/util/Map;

    .line 841
    .line 842
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 843
    .line 844
    .line 845
    move-result-object p1

    .line 846
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 847
    .line 848
    .line 849
    move-result-object p1

    .line 850
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 851
    .line 852
    .line 853
    move-result v1

    .line 854
    if-eqz v1, :cond_13

    .line 855
    .line 856
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    check-cast v1, Lhki;

    .line 861
    .line 862
    iget-object v2, p0, Lhkw;->k:Landroid/os/Handler;

    .line 863
    .line 864
    invoke-virtual {v2, v0, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 865
    .line 866
    .line 867
    move-result-object v1

    .line 868
    iget-wide v3, p0, Lhkw;->d:J

    .line 869
    .line 870
    invoke-virtual {v2, v1, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 871
    .line 872
    .line 873
    goto :goto_8

    .line 874
    :cond_13
    :goto_9
    :pswitch_f
    return v5

    .line 875
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_b
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_b
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_f
        :pswitch_0
        :pswitch_f
    .end packed-switch
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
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
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method
