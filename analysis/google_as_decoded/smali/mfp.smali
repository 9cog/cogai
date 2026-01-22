.class public final Lmfp;
.super Lmnz;
.source "PG"

# interfaces
.implements Lmpl;


# static fields
.field public static final a:Lmfp;

.field private static volatile x:Lmpr;


# instance fields
.field public b:I

.field public c:Lmoo;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:I

.field public g:I

.field public h:Lmoo;

.field public i:Ljava/lang/String;

.field public j:Z

.field public k:Z

.field public l:Lmfr;

.field public m:Ljava/lang/String;

.field public n:Z

.field public o:Ljava/lang/String;

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Lmoo;

.field public t:Lmfi;

.field public u:I

.field public v:Z

.field public w:Z

.field private y:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lmfp;

    .line 2
    .line 3
    invoke-direct {v0}, Lmfp;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lmfp;->a:Lmfp;

    .line 7
    .line 8
    const-class v1, Lmfp;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lmnz;->registerDefaultInstance(Ljava/lang/Class;Lmnz;)V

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

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lmnz;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lmfp;->emptyProtobufList()Lmoo;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lmfp;->c:Lmoo;

    .line 9
    .line 10
    const-string v0, ""

    .line 11
    .line 12
    iput-object v0, p0, Lmfp;->d:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {}, Lmfp;->emptyProtobufList()Lmoo;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Lmfp;->h:Lmoo;

    .line 19
    .line 20
    iput-object v0, p0, Lmfp;->i:Ljava/lang/String;

    .line 21
    .line 22
    iput-object v0, p0, Lmfp;->m:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v0, p0, Lmfp;->o:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {}, Lmnz;->emptyProtobufList()Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lmfp;->s:Lmoo;

    .line 31
    .line 32
    return-void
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


# virtual methods
.method protected final dynamicMethod(Lmny;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    invoke-virtual/range {p1 .. p1}, Lmny;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq v0, v1, :cond_6

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    if-eq v0, v1, :cond_5

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    if-eq v0, v1, :cond_4

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    if-eq v0, v1, :cond_3

    .line 18
    .line 19
    const/4 v1, 0x6

    .line 20
    if-ne v0, v1, :cond_2

    .line 21
    .line 22
    sget-object v0, Lmfp;->x:Lmpr;

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    const-class v1, Lmfp;

    .line 27
    .line 28
    monitor-enter v1

    .line 29
    :try_start_0
    sget-object v0, Lmfp;->x:Lmpr;

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    new-instance v0, Lmnt;

    .line 34
    .line 35
    sget-object v2, Lmfp;->a:Lmfp;

    .line 36
    .line 37
    invoke-direct {v0, v2}, Lmnt;-><init>(Lmnz;)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lmfp;->x:Lmpr;

    .line 41
    .line 42
    :cond_0
    monitor-exit v1

    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw v0

    .line 47
    :cond_1
    :goto_0
    return-object v0

    .line 48
    :cond_2
    const/4 v0, 0x0

    .line 49
    throw v0

    .line 50
    :cond_3
    sget-object v0, Lmfp;->a:Lmfp;

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lmns;

    .line 54
    .line 55
    sget-object v1, Lmfp;->a:Lmfp;

    .line 56
    .line 57
    invoke-direct {v0, v1}, Lmns;-><init>(Lmnz;)V

    .line 58
    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_5
    new-instance v0, Lmfp;

    .line 62
    .line 63
    invoke-direct {v0}, Lmfp;-><init>()V

    .line 64
    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_6
    const-string v1, "b"

    .line 68
    .line 69
    const-string v0, "\u0004\u0016\u0000\u0001\u0002\u001d\u0016\u0000\u0003\u0000\u0002\u001b\u0003\u1008\u0000\u0004\u1004\u0002\u0005\u1004\u0003\u0006\u001b\u0007\u1008\u0005\u0008\u1007\u0006\t\u1007\u0007\n\u1007\u0008\u000b\u1008\n\u000c\u1007\u000b\r\u1008\u000c\u000f\u1007\u000f\u0010\u1007\u0010\u0011\u001a\u0012\u1009\u0011\u0016\u1004\u0013\u0017\u1007\u0014\u0019\u1009\t\u001b\u1004\u0004\u001c\u1007\u000e\u001d\u1007\u0015"

    .line 70
    .line 71
    const-string v2, "c"

    .line 72
    .line 73
    const-class v3, Lmfc;

    .line 74
    .line 75
    const-string v4, "d"

    .line 76
    .line 77
    const-string v5, "e"

    .line 78
    .line 79
    const-string v6, "f"

    .line 80
    .line 81
    const-string v7, "h"

    .line 82
    .line 83
    const-class v8, Lmfg;

    .line 84
    .line 85
    const-string v9, "i"

    .line 86
    .line 87
    const-string v10, "j"

    .line 88
    .line 89
    const-string v11, "k"

    .line 90
    .line 91
    const-string v12, "y"

    .line 92
    .line 93
    const-string v13, "m"

    .line 94
    .line 95
    const-string v14, "n"

    .line 96
    .line 97
    const-string v15, "o"

    .line 98
    .line 99
    const-string v16, "q"

    .line 100
    .line 101
    const-string v17, "r"

    .line 102
    .line 103
    const-string v18, "s"

    .line 104
    .line 105
    const-string v19, "t"

    .line 106
    .line 107
    const-string v20, "u"

    .line 108
    .line 109
    const-string v21, "v"

    .line 110
    .line 111
    const-string v22, "l"

    .line 112
    .line 113
    const-string v23, "g"

    .line 114
    .line 115
    const-string v24, "p"

    .line 116
    .line 117
    const-string v25, "w"

    .line 118
    .line 119
    filled-new-array/range {v1 .. v25}, [Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    sget-object v2, Lmfp;->a:Lmfp;

    .line 124
    .line 125
    invoke-static {v2, v0, v1}, Lmfp;->newMessageInfo(Lmpk;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    return-object v0

    .line 130
    :cond_7
    const/4 v0, 0x1

    .line 131
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    return-object v0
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
