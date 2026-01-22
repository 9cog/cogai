.class public final synthetic Lcdv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lcdz;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcdz;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcdv;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcdv;->a:Lcdz;

    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    iget v1, v0, Lcdv;->b:I

    .line 3
    .line 4
    if-eqz v1, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v1, v2, :cond_1

    .line 8
    .line 9
    move-object/from16 v1, p1

    .line 10
    .line 11
    check-cast v1, Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, v0, Lcdv;->a:Lcdz;

    .line 14
    .line 15
    :try_start_0
    iget-object v2, v0, Lcdz;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    sget-object v0, Lmai;->a:Lman;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v2, "aiai_native"

    .line 27
    .line 28
    invoke-static {v2}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, v0, Lcdz;->b:Lcea;

    .line 32
    .line 33
    iget-object v0, v0, Lcdz;->j:Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {v2, v0, v1}, Lcea;->b(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    sget-object v0, Lmai;->a:Lman;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception v0

    .line 42
    new-instance v1, Lcdn;

    .line 43
    .line 44
    const-string v2, "Failed to initialize Emotion Recognition session"

    .line 45
    .line 46
    const/4 v3, 0x3

    .line 47
    invoke-direct {v1, v2, v0, v3}, Lcdn;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 48
    .line 49
    .line 50
    invoke-static {v1}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_0
    return-object v0

    .line 55
    :cond_1
    move-object/from16 v1, p1

    .line 56
    .line 57
    check-cast v1, Ljava/lang/Void;

    .line 58
    .line 59
    iget-object v0, v0, Lcdv;->a:Lcdz;

    .line 60
    .line 61
    iget-object v0, v0, Lcdz;->b:Lcea;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcea;->close()V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lmai;->a:Lman;

    .line 67
    .line 68
    return-object v0

    .line 69
    :cond_2
    move-object/from16 v1, p1

    .line 70
    .line 71
    check-cast v1, Ljava/lang/Void;

    .line 72
    .line 73
    iget-object v1, v0, Lcdv;->a:Lcdz;

    .line 74
    .line 75
    :try_start_1
    sget-object v0, Lj$/time/Duration;->ZERO:Lj$/time/Duration;

    .line 76
    .line 77
    const/16 v2, 0x1900

    .line 78
    .line 79
    new-array v10, v2, [B

    .line 80
    .line 81
    const/4 v11, 0x0

    .line 82
    move-object v12, v0

    .line 83
    :goto_1
    move v0, v11

    .line 84
    :cond_3
    iget-object v3, v1, Lcdz;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 85
    .line 86
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-nez v3, :cond_9

    .line 91
    .line 92
    iget-object v3, v1, Lcdz;->c:Ljava/io/InputStream;

    .line 93
    .line 94
    rsub-int v4, v0, 0x1900

    .line 95
    .line 96
    invoke-virtual {v3, v10, v0, v4}, Ljava/io/InputStream;->read([BII)I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    const/4 v4, -0x1

    .line 101
    if-ne v3, v4, :cond_4

    .line 102
    .line 103
    sget-object v0, Lcdz;->a:Llph;

    .line 104
    .line 105
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Llpe;

    .line 110
    .line 111
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl"

    .line 112
    .line 113
    const-string v3, "runEmotionRecognition"

    .line 114
    .line 115
    const-string v4, "EmotionRecognitionSessionImpl.java"

    .line 116
    .line 117
    const/16 v5, 0x9b

    .line 118
    .line 119
    invoke-interface {v0, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Llpe;

    .line 124
    .line 125
    const-string v2, "runEmotionRecognition(): reached end of inputStream"

    .line 126
    .line 127
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    goto/16 :goto_6

    .line 131
    .line 132
    :cond_4
    add-int/2addr v0, v3

    .line 133
    if-ne v0, v2, :cond_3

    .line 134
    .line 135
    iget-object v0, v1, Lcdz;->b:Lcea;

    .line 136
    .line 137
    move-object v3, v0

    .line 138
    check-cast v3, Lcdt;

    .line 139
    .line 140
    iget-object v13, v3, Lcdt;->f:Ljava/lang/Object;

    .line 141
    .line 142
    monitor-enter v13
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 143
    :try_start_2
    move-object v3, v0

    .line 144
    check-cast v3, Lcdt;

    .line 145
    .line 146
    iget-object v3, v3, Lcdt;->e:Lcom/google/mediapipe/framework/Graph;

    .line 147
    .line 148
    if-nez v3, :cond_5

    .line 149
    .line 150
    monitor-exit v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 151
    goto/16 :goto_4

    .line 152
    .line 153
    :cond_5
    const/4 v14, 0x0

    .line 154
    :try_start_3
    move-object v3, v0

    .line 155
    check-cast v3, Lcdt;

    .line 156
    .line 157
    iget-object v3, v3, Lcdt;->g:Lcom/google/mediapipe/framework/PacketCreator;

    .line 158
    .line 159
    iget-object v4, v3, Lcom/google/mediapipe/framework/PacketCreator;->a:Lcom/google/mediapipe/framework/Graph;

    .line 160
    .line 161
    invoke-virtual {v4}, Lcom/google/mediapipe/framework/Graph;->a()J

    .line 162
    .line 163
    .line 164
    move-result-wide v4

    .line 165
    const/4 v8, 0x1

    .line 166
    const/16 v9, 0xc80

    .line 167
    .line 168
    const/4 v7, 0x0

    .line 169
    move-object v6, v10

    .line 170
    invoke-virtual/range {v3 .. v9}, Lcom/google/mediapipe/framework/PacketCreator;->nativeCreateAudioPacket(J[BIII)J

    .line 171
    .line 172
    .line 173
    move-result-wide v3

    .line 174
    invoke-static {v3, v4}, Lcom/google/mediapipe/framework/Packet;->create(J)Lcom/google/mediapipe/framework/Packet;

    .line 175
    .line 176
    .line 177
    move-result-object v14

    .line 178
    sget v3, Llxt;->b:I

    .line 179
    .line 180
    invoke-virtual {v12}, Lj$/time/Duration;->getSeconds()J

    .line 181
    .line 182
    .line 183
    move-result-wide v3

    .line 184
    const-wide v5, -0x8637bd05af6L

    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    cmp-long v3, v3, v5

    .line 190
    .line 191
    const-wide/32 v4, 0xf4240

    .line 192
    .line 193
    .line 194
    if-gez v3, :cond_6

    .line 195
    .line 196
    invoke-virtual {v12}, Lj$/time/Duration;->getSeconds()J

    .line 197
    .line 198
    .line 199
    move-result-wide v6

    .line 200
    const-wide/16 v8, 0x1

    .line 201
    .line 202
    add-long/2addr v6, v8

    .line 203
    invoke-static {v6, v7, v4, v5}, Lmgb;->ah(JJ)J

    .line 204
    .line 205
    .line 206
    move-result-wide v3

    .line 207
    invoke-virtual {v12}, Lj$/time/Duration;->getNano()I

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    div-int/lit16 v5, v5, 0x3e8

    .line 212
    .line 213
    const v6, -0xf4240

    .line 214
    .line 215
    .line 216
    add-int/2addr v5, v6

    .line 217
    int-to-long v5, v5

    .line 218
    invoke-static {v3, v4, v5, v6}, Lmgb;->ag(JJ)J

    .line 219
    .line 220
    .line 221
    move-result-wide v3

    .line 222
    goto :goto_2

    .line 223
    :cond_6
    invoke-virtual {v12}, Lj$/time/Duration;->getSeconds()J

    .line 224
    .line 225
    .line 226
    move-result-wide v6

    .line 227
    invoke-static {v6, v7, v4, v5}, Lmgb;->ah(JJ)J

    .line 228
    .line 229
    .line 230
    move-result-wide v3

    .line 231
    invoke-virtual {v12}, Lj$/time/Duration;->getNano()I

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    div-int/lit16 v5, v5, 0x3e8

    .line 236
    .line 237
    int-to-long v5, v5

    .line 238
    invoke-static {v3, v4, v5, v6}, Lmgb;->ag(JJ)J

    .line 239
    .line 240
    .line 241
    move-result-wide v3

    .line 242
    :goto_2
    check-cast v0, Lcdt;

    .line 243
    .line 244
    iget-object v0, v0, Lcdt;->e:Lcom/google/mediapipe/framework/Graph;

    .line 245
    .line 246
    if-eqz v0, :cond_7

    .line 247
    .line 248
    const-string v5, "input_audio"

    .line 249
    .line 250
    invoke-virtual {v0, v5, v14, v3, v4}, Lcom/google/mediapipe/framework/Graph;->b(Ljava/lang/String;Lcom/google/mediapipe/framework/Packet;J)V
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 251
    .line 252
    .line 253
    goto :goto_3

    .line 254
    :catchall_0
    move-exception v0

    .line 255
    goto :goto_5

    .line 256
    :catch_1
    move-exception v0

    .line 257
    move-object v9, v0

    .line 258
    :try_start_4
    sget-object v0, Lcdt;->a:Llph;

    .line 259
    .line 260
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    const-string v5, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer"

    .line 265
    .line 266
    const-string v6, "processAudioBytes"

    .line 267
    .line 268
    const-string v8, "CascadeEmotionRecognizer.java"

    .line 269
    .line 270
    const-string v4, "processAudioBytes(): Mediapipe error."

    .line 271
    .line 272
    const/16 v7, 0x60

    .line 273
    .line 274
    invoke-static/range {v3 .. v9}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 275
    .line 276
    .line 277
    if-eqz v14, :cond_7

    .line 278
    .line 279
    :try_start_5
    invoke-virtual {v14}, Lcom/google/mediapipe/framework/Packet;->release()V

    .line 280
    .line 281
    .line 282
    :cond_7
    :goto_3
    monitor-exit v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 283
    :goto_4
    :try_start_6
    sget-wide v3, Lchw;->c:D

    .line 284
    .line 285
    const-wide/high16 v5, 0x40b9000000000000L    # 6400.0

    .line 286
    .line 287
    mul-double/2addr v3, v5

    .line 288
    double-to-long v3, v3

    .line 289
    invoke-virtual {v12, v3, v4}, Lj$/time/Duration;->plusMillis(J)Lj$/time/Duration;

    .line 290
    .line 291
    .line 292
    move-result-object v12
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :goto_5
    if-eqz v14, :cond_8

    .line 296
    .line 297
    :try_start_7
    invoke-virtual {v14}, Lcom/google/mediapipe/framework/Packet;->release()V

    .line 298
    .line 299
    .line 300
    :cond_8
    throw v0

    .line 301
    :catchall_1
    move-exception v0

    .line 302
    monitor-exit v13
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 303
    :try_start_8
    throw v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    .line 304
    :catch_2
    move-exception v0

    .line 305
    :try_start_9
    iget-object v1, v1, Lcdz;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 306
    .line 307
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    if-eqz v1, :cond_a

    .line 312
    .line 313
    sget-object v0, Lcdz;->a:Llph;

    .line 314
    .line 315
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    check-cast v0, Llpe;

    .line 320
    .line 321
    const-string v1, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl"

    .line 322
    .line 323
    const-string v2, "runEmotionRecognition"

    .line 324
    .line 325
    const-string v3, "EmotionRecognitionSessionImpl.java"

    .line 326
    .line 327
    const/16 v4, 0xad

    .line 328
    .line 329
    invoke-interface {v0, v1, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    check-cast v0, Llpe;

    .line 334
    .line 335
    const-string v1, "runEmotionRecognition(): Session is closed"

    .line 336
    .line 337
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_9
    .catch Lcdn; {:try_start_9 .. :try_end_9} :catch_3

    .line 338
    .line 339
    .line 340
    :cond_9
    :goto_6
    sget-object v0, Lmai;->a:Lman;

    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_a
    :try_start_a
    new-instance v1, Lcdn;

    .line 344
    .line 345
    const-string v2, "Failed to process InputStream"

    .line 346
    .line 347
    const/4 v3, 0x4

    .line 348
    invoke-direct {v1, v2, v0, v3}, Lcdn;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 349
    .line 350
    .line 351
    throw v1
    :try_end_a
    .catch Lcdn; {:try_start_a .. :try_end_a} :catch_3

    .line 352
    :catch_3
    move-exception v0

    .line 353
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    :goto_7
    return-object v0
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
.end method
