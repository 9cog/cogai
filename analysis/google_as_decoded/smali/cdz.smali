.class final Lcdz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcdr;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lcea;

.field public final c:Ljava/io/InputStream;

.field public final d:Lcdp;

.field public final e:Lcrk;

.field public final f:Lmar;

.field public final g:Lihp;

.field public h:Lman;

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final j:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcdz;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Ljava/io/InputStream;Lcdp;Lcrk;Lmar;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Ljava/lang/Void;

    .line 5
    .line 6
    invoke-static {v0}, Lihp;->a(Ljava/lang/Class;)Lihp;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcdz;->g:Lihp;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcdz;->h:Lman;

    .line 14
    .line 15
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcdz;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    iput-object p1, p0, Lcdz;->j:Landroid/content/Context;

    .line 24
    .line 25
    iput-object p2, p0, Lcdz;->c:Ljava/io/InputStream;

    .line 26
    .line 27
    iput-object p3, p0, Lcdz;->d:Lcdp;

    .line 28
    .line 29
    iput-object p5, p0, Lcdz;->f:Lmar;

    .line 30
    .line 31
    iput-object p4, p0, Lcdz;->e:Lcrk;

    .line 32
    .line 33
    new-instance p1, Lcdt;

    .line 34
    .line 35
    invoke-direct {p1, p3}, Lcdt;-><init>(Lcdp;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcdz;->b:Lcea;

    .line 39
    .line 40
    return-void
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
.end method


# virtual methods
.method public final a(Ldyz;Lmzz;)V
    .locals 12

    .line 1
    const-string p1, "Cannot determine the protobuf type name for class: "

    .line 2
    .line 3
    if-eqz p2, :cond_c

    .line 4
    .line 5
    iget v0, p2, Lmzz;->b:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v2, 0x1

    .line 12
    if-ne v0, v2, :cond_c

    .line 13
    .line 14
    move v0, v2

    .line 15
    :goto_0
    iget-object p0, p0, Lcdz;->b:Lcea;

    .line 16
    .line 17
    const-wide/16 v2, -0x1

    .line 18
    .line 19
    if-ne v0, v1, :cond_6

    .line 20
    .line 21
    iget-object v0, p2, Lmzz;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lmzw;

    .line 24
    .line 25
    iget-object v0, v0, Lmzw;->e:Lnaf;

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    sget-object v0, Lnaf;->a:Lnaf;

    .line 30
    .line 31
    :cond_1
    iget-wide v10, v0, Lnaf;->c:J

    .line 32
    .line 33
    move-object v0, p0

    .line 34
    check-cast v0, Lcdt;

    .line 35
    .line 36
    iget-wide v4, v0, Lcdt;->b:J

    .line 37
    .line 38
    cmp-long v2, v4, v2

    .line 39
    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    cmp-long v2, v10, v4

    .line 43
    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    sget-object v2, Lcdt;->a:Llph;

    .line 47
    .line 48
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Llpe;

    .line 53
    .line 54
    const-string v3, "CascadeEmotionRecognizer.java"

    .line 55
    .line 56
    const-string v4, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer"

    .line 57
    .line 58
    const-string v5, "onAsrRecognitionEvent"

    .line 59
    .line 60
    const/16 v6, 0x75

    .line 61
    .line 62
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    move-object v4, v2

    .line 67
    check-cast v4, Llpe;

    .line 68
    .line 69
    iget-wide v8, v0, Lcdt;->b:J

    .line 70
    .line 71
    const-string v5, "XENO  partial event start time mismatch: %d vs %d"

    .line 72
    .line 73
    move-wide v6, v10

    .line 74
    invoke-interface/range {v4 .. v9}, Llpe;->C(Ljava/lang/String;JJ)V

    .line 75
    .line 76
    .line 77
    iget-wide v2, v0, Lcdt;->b:J

    .line 78
    .line 79
    sub-long v2, v10, v2

    .line 80
    .line 81
    const-wide/32 v4, 0x989680

    .line 82
    .line 83
    .line 84
    cmp-long v2, v2, v4

    .line 85
    .line 86
    if-lez v2, :cond_3

    .line 87
    .line 88
    iget-wide v2, v0, Lcdt;->c:J

    .line 89
    .line 90
    sub-long v2, v10, v2

    .line 91
    .line 92
    const-wide/32 v4, 0xf4240

    .line 93
    .line 94
    .line 95
    cmp-long v2, v2, v4

    .line 96
    .line 97
    if-ltz v2, :cond_2

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    return-void

    .line 101
    :cond_3
    :goto_1
    iput-wide v10, v0, Lcdt;->b:J

    .line 102
    .line 103
    iget v2, p2, Lmzz;->b:I

    .line 104
    .line 105
    if-ne v2, v1, :cond_4

    .line 106
    .line 107
    iget-object v1, p2, Lmzz;->c:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v1, Lmzw;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    sget-object v1, Lmzw;->a:Lmzw;

    .line 113
    .line 114
    :goto_2
    iget-object v1, v1, Lmzw;->e:Lnaf;

    .line 115
    .line 116
    if-nez v1, :cond_5

    .line 117
    .line 118
    sget-object v1, Lnaf;->a:Lnaf;

    .line 119
    .line 120
    :cond_5
    iget-wide v1, v1, Lnaf;->d:J

    .line 121
    .line 122
    iput-wide v1, v0, Lcdt;->c:J

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_6
    move-object v0, p0

    .line 126
    check-cast v0, Lcdt;

    .line 127
    .line 128
    iput-wide v2, v0, Lcdt;->b:J

    .line 129
    .line 130
    :goto_3
    move-object v0, p0

    .line 131
    check-cast v0, Lcdt;

    .line 132
    .line 133
    iget-object v0, v0, Lcdt;->f:Ljava/lang/Object;

    .line 134
    .line 135
    monitor-enter v0

    .line 136
    :try_start_0
    move-object v1, p0

    .line 137
    check-cast v1, Lcdt;

    .line 138
    .line 139
    iget-object v1, v1, Lcdt;->e:Lcom/google/mediapipe/framework/Graph;

    .line 140
    .line 141
    if-nez v1, :cond_7

    .line 142
    .line 143
    check-cast p0, Lcdt;

    .line 144
    .line 145
    iget-object p0, p0, Lcdt;->d:Lcdp;

    .line 146
    .line 147
    invoke-static {}, Lcdo;->d()Lcdo;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-interface {p0, p1, p2}, Lcdp;->aU(Lcdo;Lmzz;)V

    .line 152
    .line 153
    .line 154
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 155
    return-void

    .line 156
    :cond_7
    const/4 v1, 0x0

    .line 157
    :try_start_1
    move-object v2, p0

    .line 158
    check-cast v2, Lcdt;

    .line 159
    .line 160
    iget-object v2, v2, Lcdt;->g:Lcom/google/mediapipe/framework/PacketCreator;

    .line 161
    .line 162
    sget-object v3, Lmlf;->a:Lnzl;

    .line 163
    .line 164
    new-instance v3, Lcom/google/mediapipe/framework/ProtoUtil$SerializedMessage;

    .line 165
    .line 166
    invoke-direct {v3}, Lcom/google/mediapipe/framework/ProtoUtil$SerializedMessage;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    sget-object v5, Lmlf;->a:Lnzl;

    .line 174
    .line 175
    iget-object v5, v5, Lnzl;->a:Ljava/lang/Object;

    .line 176
    .line 177
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    check-cast v4, Ljava/lang/String;

    .line 182
    .line 183
    iput-object v4, v3, Lcom/google/mediapipe/framework/ProtoUtil$SerializedMessage;->typeName:Ljava/lang/String;

    .line 184
    .line 185
    iget-object v4, v3, Lcom/google/mediapipe/framework/ProtoUtil$SerializedMessage;->typeName:Ljava/lang/String;

    .line 186
    .line 187
    if-eqz v4, :cond_9

    .line 188
    .line 189
    invoke-interface {p2}, Lmpk;->toByteArray()[B

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iput-object p1, v3, Lcom/google/mediapipe/framework/ProtoUtil$SerializedMessage;->value:[B

    .line 194
    .line 195
    iget-object p1, v2, Lcom/google/mediapipe/framework/PacketCreator;->a:Lcom/google/mediapipe/framework/Graph;

    .line 196
    .line 197
    invoke-virtual {p1}, Lcom/google/mediapipe/framework/Graph;->a()J

    .line 198
    .line 199
    .line 200
    move-result-wide p1

    .line 201
    invoke-virtual {v2, p1, p2, v3}, Lcom/google/mediapipe/framework/PacketCreator;->nativeCreateProto(JLcom/google/mediapipe/framework/ProtoUtil$SerializedMessage;)J

    .line 202
    .line 203
    .line 204
    move-result-wide p1

    .line 205
    invoke-static {p1, p2}, Lcom/google/mediapipe/framework/Packet;->create(J)Lcom/google/mediapipe/framework/Packet;

    .line 206
    .line 207
    .line 208
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 209
    :try_start_2
    move-object p2, p0

    .line 210
    check-cast p2, Lcdt;

    .line 211
    .line 212
    iget-object p2, p2, Lcdt;->e:Lcom/google/mediapipe/framework/Graph;

    .line 213
    .line 214
    if-eqz p2, :cond_8

    .line 215
    .line 216
    const-string v2, "asr_event"

    .line 217
    .line 218
    move-object v3, p0

    .line 219
    check-cast v3, Lcdt;

    .line 220
    .line 221
    iget-wide v3, v3, Lcdt;->h:J

    .line 222
    .line 223
    invoke-virtual {p2, v2, p1, v3, v4}, Lcom/google/mediapipe/framework/Graph;->b(Ljava/lang/String;Lcom/google/mediapipe/framework/Packet;J)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 224
    .line 225
    .line 226
    :cond_8
    :try_start_3
    move-object p1, p0

    .line 227
    check-cast p1, Lcdt;

    .line 228
    .line 229
    iget-wide p1, p1, Lcdt;->h:J

    .line 230
    .line 231
    const-wide/16 v2, 0x1

    .line 232
    .line 233
    add-long/2addr p1, v2

    .line 234
    check-cast p0, Lcdt;

    .line 235
    .line 236
    iput-wide p1, p0, Lcdt;->h:J

    .line 237
    .line 238
    goto :goto_5

    .line 239
    :catchall_0
    move-exception p0

    .line 240
    move-object v1, p1

    .line 241
    goto :goto_6

    .line 242
    :catch_0
    move-exception p0

    .line 243
    move-object v8, p0

    .line 244
    move-object v1, p1

    .line 245
    goto :goto_4

    .line 246
    :cond_9
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 247
    .line 248
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p2

    .line 256
    new-instance v2, Ljava/lang/StringBuilder;

    .line 257
    .line 258
    invoke-direct {v2, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    const-string p1, ". Have you called ProtoUtil.registerTypeName?"

    .line 265
    .line 266
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw p0
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 277
    :catchall_1
    move-exception p0

    .line 278
    goto :goto_6

    .line 279
    :catch_1
    move-exception p0

    .line 280
    move-object v8, p0

    .line 281
    :goto_4
    :try_start_4
    sget-object p0, Lcdt;->a:Llph;

    .line 282
    .line 283
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    const-string v4, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer"

    .line 288
    .line 289
    const-string v5, "onAsrRecognitionEvent"

    .line 290
    .line 291
    const-string v7, "CascadeEmotionRecognizer.java"

    .line 292
    .line 293
    const-string v3, "onAsrRecognitionEvent(): Mediapipe error."

    .line 294
    .line 295
    const/16 v6, 0xad

    .line 296
    .line 297
    invoke-static/range {v2 .. v8}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 298
    .line 299
    .line 300
    if-eqz v1, :cond_a

    .line 301
    .line 302
    :try_start_5
    invoke-virtual {v1}, Lcom/google/mediapipe/framework/Packet;->release()V

    .line 303
    .line 304
    .line 305
    :cond_a
    :goto_5
    monitor-exit v0

    .line 306
    return-void

    .line 307
    :goto_6
    if-eqz v1, :cond_b

    .line 308
    .line 309
    invoke-virtual {v1}, Lcom/google/mediapipe/framework/Packet;->release()V

    .line 310
    .line 311
    .line 312
    :cond_b
    throw p0

    .line 313
    :catchall_2
    move-exception p0

    .line 314
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 315
    throw p0

    .line 316
    :cond_c
    sget-object p0, Lcdt;->a:Llph;

    .line 317
    .line 318
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 319
    .line 320
    .line 321
    move-result-object p0

    .line 322
    check-cast p0, Llpe;

    .line 323
    .line 324
    const-string p1, "CascadeEmotionRecognizer.java"

    .line 325
    .line 326
    const-string p2, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer"

    .line 327
    .line 328
    const-string v0, "onAsrRecognitionEvent"

    .line 329
    .line 330
    const/16 v1, 0x6d

    .line 331
    .line 332
    invoke-interface {p0, p2, v0, v1, p1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    check-cast p0, Llpe;

    .line 337
    .line 338
    const-string p1, "Received null or empty RecognitionEvent."

    .line 339
    .line 340
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    return-void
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
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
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
.end method

.method public final b(Ldzl;)V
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
.end method

.method public final c(Ldzj;)V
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
.end method

.method public final close()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcdz;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcdz;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llpe;

    .line 16
    .line 17
    const-string v0, "close"

    .line 18
    .line 19
    const/16 v1, 0xba

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl"

    .line 22
    .line 23
    const-string v3, "EmotionRecognitionSessionImpl.java"

    .line 24
    .line 25
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llpe;

    .line 30
    .line 31
    const-string v0, "close(): Already closed emotion recognition session"

    .line 32
    .line 33
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget-object v0, p0, Lcdz;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 41
    .line 42
    .line 43
    :try_start_0
    iget-object v0, p0, Lcdz;->c:Ljava/io/InputStream;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcdz;->b:Lcea;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcea;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception v0

    .line 55
    move-object v8, v0

    .line 56
    sget-object v0, Lcdz;->a:Llph;

    .line 57
    .line 58
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    const-string v5, "close"

    .line 63
    .line 64
    const/16 v6, 0xc5

    .line 65
    .line 66
    const-string v3, "close(): failed to close emotion recognition session."

    .line 67
    .line 68
    const-string v4, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl"

    .line 69
    .line 70
    const-string v7, "EmotionRecognitionSessionImpl.java"

    .line 71
    .line 72
    invoke-static/range {v2 .. v8}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    iget-object v0, p0, Lcdz;->h:Lman;

    .line 76
    .line 77
    if-eqz v0, :cond_1

    .line 78
    .line 79
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v2, Lcdv;

    .line 84
    .line 85
    invoke-direct {v2, p0, v1}, Lcdv;-><init>(Lcdz;I)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcdz;->f:Lmar;

    .line 89
    .line 90
    invoke-static {v0, v2, v1}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object p0, p0, Lcdz;->f:Lmar;

    .line 95
    .line 96
    sget-object v1, Lcdz;->a:Llph;

    .line 97
    .line 98
    invoke-static {v0, v1, p0}, Lbdy;->h(Lman;Llph;Ljava/util/concurrent/Executor;)V

    .line 99
    .line 100
    .line 101
    :cond_1
    return-void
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
.end method
