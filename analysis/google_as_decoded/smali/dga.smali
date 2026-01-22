.class final Ldga;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field private final a:Ldfy;

.field private final b:Ljava/util/List;

.field private final c:Ldcg;


# direct methods
.method public constructor <init>(Ldfy;Ljava/util/List;Ldcg;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldga;->a:Ldfy;

    .line 5
    .line 6
    iput-object p2, p0, Ldga;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Ldga;->c:Ldcg;

    .line 9
    .line 10
    return-void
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
.end method


# virtual methods
.method public final bridge synthetic call()Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "start"

    .line 4
    .line 5
    const-string v3, "VoiceCallAudioRecorder.java"

    .line 6
    .line 7
    const-string v4, "com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioRecorder"

    .line 8
    .line 9
    const-string v5, "VoiceCallAudioTeeImpl.java"

    .line 10
    .line 11
    const-string v6, "runInternal"

    .line 12
    .line 13
    const-string v7, "com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$TeeCallable"

    .line 14
    .line 15
    new-instance v8, Lcib;

    .line 16
    .line 17
    invoke-direct {v8}, Lcib;-><init>()V

    .line 18
    .line 19
    .line 20
    :try_start_0
    sget-object v0, Ldgb;->a:Llph;

    .line 21
    .line 22
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llpe;

    .line 27
    .line 28
    const/16 v9, 0x80

    .line 29
    .line 30
    invoke-interface {v0, v7, v6, v9, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Llpe;

    .line 35
    .line 36
    const-string v9, "run(): Tee read loop starting"

    .line 37
    .line 38
    invoke-interface {v0, v9}, Llpe;->s(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/16 v9, 0x800

    .line 42
    .line 43
    new-array v10, v9, [B

    .line 44
    .line 45
    iget-object v11, v1, Ldga;->a:Ldfy;

    .line 46
    .line 47
    const/4 v13, 0x0

    .line 48
    :goto_0
    const/4 v14, 0x3

    .line 49
    if-ge v13, v14, :cond_f

    .line 50
    .line 51
    sget-object v0, Ldfy;->a:Llph;

    .line 52
    .line 53
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Llpe;

    .line 58
    .line 59
    const/16 v15, 0x38

    .line 60
    .line 61
    invoke-interface {v0, v4, v2, v15, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Llpe;

    .line 66
    .line 67
    const-string v15, "start(): Trying to start recording. Retry # %d"

    .line 68
    .line 69
    invoke-interface {v0, v15, v13}, Llpe;->t(Ljava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    sget-object v0, Ldfy;->b:Landroid/media/AudioFormat;

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/media/AudioFormat;->getSampleRate()I

    .line 75
    .line 76
    .line 77
    move-result v15

    .line 78
    invoke-virtual {v0}, Landroid/media/AudioFormat;->getChannelCount()I

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    const/4 v12, 0x2

    .line 83
    const/4 v14, 0x1

    .line 84
    if-eq v9, v14, :cond_1

    .line 85
    .line 86
    if-ne v9, v12, :cond_0

    .line 87
    .line 88
    const/16 v9, 0xc

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 92
    .line 93
    const-string v1, "Unsupported number of channels: "

    .line 94
    .line 95
    invoke-static {v9, v1}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw v0

    .line 103
    :cond_1
    const/16 v9, 0x10

    .line 104
    .line 105
    :goto_1
    invoke-virtual {v0}, Landroid/media/AudioFormat;->getEncoding()I

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    invoke-static {v15, v9, v14}, Landroid/media/AudioRecord;->getMinBufferSize(III)I

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    invoke-virtual {v0}, Landroid/media/AudioFormat;->getSampleRate()I

    .line 114
    .line 115
    .line 116
    move-result v14

    .line 117
    invoke-virtual {v0}, Landroid/media/AudioFormat;->getEncoding()I

    .line 118
    .line 119
    .line 120
    move-result v15

    .line 121
    if-eq v15, v12, :cond_3

    .line 122
    .line 123
    const/4 v12, 0x3

    .line 124
    if-ne v15, v12, :cond_2

    .line 125
    .line 126
    const/4 v12, 0x1

    .line 127
    goto :goto_2

    .line 128
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 129
    .line 130
    const-string v1, "Unsupported audio encoding: "

    .line 131
    .line 132
    invoke-static {v15, v1}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw v0

    .line 140
    :cond_3
    const/4 v12, 0x2

    .line 141
    :goto_2
    mul-int/2addr v14, v12

    .line 142
    invoke-virtual {v0}, Landroid/media/AudioFormat;->getChannelCount()I

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    mul-int/2addr v14, v12

    .line 147
    invoke-static {v9, v14}, Ljava/lang/Math;->max(II)I

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    iget v12, v11, Ldfy;->c:I

    .line 152
    .line 153
    new-instance v14, Landroid/media/AudioRecord$Builder;

    .line 154
    .line 155
    invoke-direct {v14}, Landroid/media/AudioRecord$Builder;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v14, v0}, Landroid/media/AudioRecord$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioRecord$Builder;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0, v12}, Landroid/media/AudioRecord$Builder;->setAudioSource(I)Landroid/media/AudioRecord$Builder;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v0, v9}, Landroid/media/AudioRecord$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioRecord$Builder;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v0}, Landroid/media/AudioRecord$Builder;->build()Landroid/media/AudioRecord;

    .line 171
    .line 172
    .line 173
    move-result-object v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 174
    :try_start_1
    invoke-virtual {v9}, Landroid/media/AudioRecord;->startRecording()V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 175
    .line 176
    .line 177
    :try_start_2
    invoke-virtual {v9}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    const/4 v12, 0x3

    .line 182
    if-ne v0, v12, :cond_e

    .line 183
    .line 184
    sget-object v0, Ldfy;->a:Llph;

    .line 185
    .line 186
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    const/16 v12, 0x47

    .line 191
    .line 192
    invoke-interface {v0, v4, v2, v12, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    check-cast v0, Llpe;

    .line 197
    .line 198
    const-string v2, "start(): Audio recording has been successfully started!"

    .line 199
    .line 200
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    iput-object v9, v11, Ldfy;->d:Landroid/media/AudioRecord;

    .line 204
    .line 205
    iget-object v0, v1, Ldga;->a:Ldfy;

    .line 206
    .line 207
    invoke-virtual {v0}, Ldfy;->a()Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-nez v0, :cond_5

    .line 212
    .line 213
    sget-object v0, Ldgb;->a:Llph;

    .line 214
    .line 215
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    check-cast v0, Llpe;

    .line 220
    .line 221
    const/16 v2, 0x86

    .line 222
    .line 223
    invoke-interface {v0, v7, v6, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    check-cast v0, Llpe;

    .line 228
    .line 229
    const-string v2, "run(): Failed to initialize audio recorder: %d"

    .line 230
    .line 231
    iget-object v9, v1, Ldga;->a:Ldfy;

    .line 232
    .line 233
    iget-object v9, v9, Ldfy;->d:Landroid/media/AudioRecord;

    .line 234
    .line 235
    if-eqz v9, :cond_4

    .line 236
    .line 237
    invoke-virtual {v9}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 238
    .line 239
    .line 240
    move-result v9

    .line 241
    goto :goto_3

    .line 242
    :cond_4
    const/4 v9, -0x1

    .line 243
    :goto_3
    invoke-interface {v0, v2, v9}, Llpe;->t(Ljava/lang/String;I)V

    .line 244
    .line 245
    .line 246
    :cond_5
    const/4 v0, 0x0

    .line 247
    :goto_4
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    if-nez v2, :cond_b

    .line 252
    .line 253
    iget-object v2, v1, Ldga;->a:Ldfy;

    .line 254
    .line 255
    invoke-virtual {v2}, Ldfy;->a()Z

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    if-eqz v2, :cond_b

    .line 260
    .line 261
    iget-object v2, v1, Ldga;->a:Ldfy;

    .line 262
    .line 263
    iget-object v2, v2, Ldfy;->d:Landroid/media/AudioRecord;

    .line 264
    .line 265
    invoke-static {v2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    const/4 v9, 0x0

    .line 269
    const/16 v12, 0x800

    .line 270
    .line 271
    invoke-virtual {v2, v10, v9, v12, v9}, Landroid/media/AudioRecord;->read([BIII)I

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    if-eqz v2, :cond_a

    .line 276
    .line 277
    if-nez v0, :cond_7

    .line 278
    .line 279
    const/4 v9, 0x0

    .line 280
    :goto_5
    if-ge v9, v2, :cond_a

    .line 281
    .line 282
    aget-byte v11, v10, v9

    .line 283
    .line 284
    if-eqz v11, :cond_6

    .line 285
    .line 286
    iget-object v0, v1, Ldga;->c:Ldcg;

    .line 287
    .line 288
    invoke-interface {v0}, Ldcg;->a()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 289
    .line 290
    .line 291
    goto :goto_6

    .line 292
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 293
    .line 294
    goto :goto_5

    .line 295
    :cond_7
    :goto_6
    :try_start_3
    iget-object v0, v1, Ldga;->b:Ljava/util/List;

    .line 296
    .line 297
    check-cast v0, Llgq;

    .line 298
    .line 299
    invoke-virtual {v0}, Llgq;->D()Llnr;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 304
    .line 305
    .line 306
    move-result v9

    .line 307
    if-eqz v9, :cond_8

    .line 308
    .line 309
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    check-cast v9, Ljava/io/OutputStream;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 314
    .line 315
    const/4 v14, 0x0

    .line 316
    :try_start_4
    invoke-virtual {v9, v10, v14, v2}, Ljava/io/OutputStream;->write([BII)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 317
    .line 318
    .line 319
    goto :goto_7

    .line 320
    :catch_0
    move-exception v0

    .line 321
    goto :goto_9

    .line 322
    :cond_8
    :goto_8
    const/4 v0, 0x1

    .line 323
    goto :goto_4

    .line 324
    :catch_1
    move-exception v0

    .line 325
    const/4 v14, 0x0

    .line 326
    :goto_9
    move-object/from16 v26, v0

    .line 327
    .line 328
    :try_start_5
    const-string v0, "Pipe closed"

    .line 329
    .line 330
    invoke-virtual/range {v26 .. v26}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    if-eqz v0, :cond_9

    .line 339
    .line 340
    sget-object v0, Ldgb;->a:Llph;

    .line 341
    .line 342
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    check-cast v0, Llpe;

    .line 347
    .line 348
    const/16 v2, 0xa4

    .line 349
    .line 350
    invoke-interface {v0, v7, v6, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    check-cast v0, Llpe;

    .line 355
    .line 356
    const-string v2, "run(): Pipe closed"

    .line 357
    .line 358
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    goto :goto_8

    .line 362
    :cond_9
    sget-object v0, Ldgb;->a:Llph;

    .line 363
    .line 364
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 365
    .line 366
    .line 367
    move-result-object v20

    .line 368
    const-string v22, "com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$TeeCallable"

    .line 369
    .line 370
    const-string v23, "runInternal"

    .line 371
    .line 372
    const-string v25, "VoiceCallAudioTeeImpl.java"

    .line 373
    .line 374
    const-string v21, "run(): IO error writing to pipe"

    .line 375
    .line 376
    const/16 v24, 0xa6

    .line 377
    .line 378
    invoke-static/range {v20 .. v26}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 379
    .line 380
    .line 381
    goto :goto_8

    .line 382
    :cond_a
    const/4 v14, 0x0

    .line 383
    goto/16 :goto_4

    .line 384
    .line 385
    :cond_b
    iget-object v0, v1, Ldga;->a:Ldfy;

    .line 386
    .line 387
    iget-object v1, v0, Ldfy;->d:Landroid/media/AudioRecord;

    .line 388
    .line 389
    const/4 v2, 0x0

    .line 390
    if-eqz v1, :cond_d

    .line 391
    .line 392
    sget-object v9, Ldfy;->a:Llph;

    .line 393
    .line 394
    invoke-virtual {v9}, Llns;->f()Lloq;

    .line 395
    .line 396
    .line 397
    move-result-object v9

    .line 398
    check-cast v9, Llpe;

    .line 399
    .line 400
    const-string v10, "stop"

    .line 401
    .line 402
    const/16 v11, 0x58

    .line 403
    .line 404
    invoke-interface {v9, v4, v10, v11, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    check-cast v3, Llpe;

    .line 409
    .line 410
    const-string v4, "stop(): Releasing audio record. State: %d."

    .line 411
    .line 412
    invoke-virtual {v1}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 413
    .line 414
    .line 415
    move-result v9

    .line 416
    invoke-interface {v3, v4, v9}, Llpe;->t(Ljava/lang/String;I)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v1}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 420
    .line 421
    .line 422
    move-result v3

    .line 423
    const/4 v4, 0x3

    .line 424
    if-ne v3, v4, :cond_c

    .line 425
    .line 426
    invoke-virtual {v1}, Landroid/media/AudioRecord;->stop()V

    .line 427
    .line 428
    .line 429
    :cond_c
    invoke-virtual {v1}, Landroid/media/AudioRecord;->release()V

    .line 430
    .line 431
    .line 432
    iput-object v2, v0, Ldfy;->d:Landroid/media/AudioRecord;

    .line 433
    .line 434
    :cond_d
    sget-object v0, Ldgb;->a:Llph;

    .line 435
    .line 436
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    check-cast v0, Llpe;

    .line 441
    .line 442
    const/16 v1, 0xac

    .line 443
    .line 444
    invoke-interface {v0, v7, v6, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    check-cast v0, Llpe;

    .line 449
    .line 450
    const-string v1, "run(): Tee read loop finished. Interrupted: %s."

    .line 451
    .line 452
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 457
    .line 458
    .line 459
    move-result-object v3

    .line 460
    invoke-interface {v0, v1, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 461
    .line 462
    .line 463
    invoke-virtual {v8}, Lcib;->close()V

    .line 464
    .line 465
    .line 466
    return-object v2

    .line 467
    :cond_e
    const/16 v12, 0x800

    .line 468
    .line 469
    const/4 v14, 0x0

    .line 470
    goto :goto_a

    .line 471
    :catch_2
    move-exception v0

    .line 472
    const/16 v12, 0x800

    .line 473
    .line 474
    const/4 v14, 0x0

    .line 475
    move-object/from16 v21, v0

    .line 476
    .line 477
    :try_start_6
    sget-object v0, Ldfy;->a:Llph;

    .line 478
    .line 479
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 480
    .line 481
    .line 482
    move-result-object v15

    .line 483
    const-string v17, "com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioRecorder"

    .line 484
    .line 485
    const-string v18, "start"

    .line 486
    .line 487
    const-string v20, "VoiceCallAudioRecorder.java"

    .line 488
    .line 489
    const-string v16, "start(): Unable to start recording!"

    .line 490
    .line 491
    const/16 v19, 0x41

    .line 492
    .line 493
    invoke-static/range {v15 .. v21}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 494
    .line 495
    .line 496
    :goto_a
    invoke-virtual {v9}, Landroid/media/AudioRecord;->release()V

    .line 497
    .line 498
    .line 499
    add-int/lit8 v13, v13, 0x1

    .line 500
    .line 501
    move v9, v12

    .line 502
    goto/16 :goto_0

    .line 503
    .line 504
    :cond_f
    new-instance v0, Ldcj;

    .line 505
    .line 506
    const-string v1, "Could not start recording on voice downlink!"

    .line 507
    .line 508
    invoke-direct {v0, v1}, Ldcj;-><init>(Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 512
    :catchall_0
    move-exception v0

    .line 513
    move-object v1, v0

    .line 514
    :try_start_7
    invoke-virtual {v8}, Lcib;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 515
    .line 516
    .line 517
    goto :goto_b

    .line 518
    :catchall_1
    move-exception v0

    .line 519
    move-object v2, v0

    .line 520
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 521
    .line 522
    .line 523
    :goto_b
    throw v1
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
