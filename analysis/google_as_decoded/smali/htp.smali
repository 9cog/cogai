.class final Lhtp;
.super Landroid/hardware/camera2/CameraDevice$StateCallback;
.source "PG"


# instance fields
.field final a:Lhtm;

.field final synthetic b:Lhts;


# direct methods
.method public constructor <init>(Lhts;Lhtm;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhtp;->b:Lhts;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/hardware/camera2/CameraDevice$StateCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lhtp;->a:Lhtm;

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

.method private final a(Landroid/hardware/camera2/CameraDevice;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p1, v0}, Landroid/hardware/camera2/CameraDevice;->createCaptureRequest(I)Landroid/hardware/camera2/CaptureRequest$Builder;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, p0, Lhtp;->b:Lhts;

    .line 7
    .line 8
    iget-object v2, v2, Lhts;->o:Lhtt;

    .line 9
    .line 10
    invoke-static {v2}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Lhtt;

    .line 15
    .line 16
    invoke-interface {v2}, Lhtt;->a()Landroid/view/Surface;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Landroid/hardware/camera2/CaptureRequest$Builder;->addTarget(Landroid/view/Surface;)V

    .line 21
    .line 22
    .line 23
    iget-object v3, p0, Lhtp;->a:Lhtm;

    .line 24
    .line 25
    iget-wide v3, v3, Lhtm;->b:J

    .line 26
    .line 27
    const-wide/16 v5, -0x1

    .line 28
    .line 29
    cmp-long v3, v3, v5

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    sget-object v3, Landroid/hardware/camera2/CaptureRequest;->CONTROL_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 35
    .line 36
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v1, v3, v5}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    sget-object v3, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 44
    .line 45
    invoke-virtual {v1, v3, v5}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    sget-object v3, Landroid/hardware/camera2/CaptureRequest;->SENSOR_EXPOSURE_TIME:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 49
    .line 50
    iget-object v5, p0, Lhtp;->a:Lhtm;

    .line 51
    .line 52
    iget-wide v5, v5, Lhtm;->b:J

    .line 53
    .line 54
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v1, v3, v5}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    sget-object v3, Landroid/hardware/camera2/CaptureRequest;->COLOR_CORRECTION_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 62
    .line 63
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v1, v3, v0}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    iget-object v0, p0, Lhtp;->a:Lhtm;

    .line 71
    .line 72
    iget v0, v0, Lhtm;->c:I

    .line 73
    .line 74
    const/4 v3, -0x1

    .line 75
    if-eq v0, v3, :cond_1

    .line 76
    .line 77
    sget-object v0, Landroid/hardware/camera2/CaptureRequest;->CONTROL_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 78
    .line 79
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v1, v0, v3}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    sget-object v0, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 87
    .line 88
    invoke-virtual {v1, v0, v3}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object v0, Landroid/hardware/camera2/CaptureRequest;->SENSOR_SENSITIVITY:Landroid/hardware/camera2/CaptureRequest$Key;

    .line 92
    .line 93
    iget-object v3, p0, Lhtp;->a:Lhtm;

    .line 94
    .line 95
    iget v3, v3, Lhtm;->c:I

    .line 96
    .line 97
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {v1, v0, v3}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_1
    iget-object v0, p0, Lhtp;->a:Lhtm;

    .line 105
    .line 106
    iget-object v0, v0, Lhtm;->f:Lkzi;

    .line 107
    .line 108
    new-instance v0, Lhto;

    .line 109
    .line 110
    iget-object v3, p0, Lhtp;->b:Lhts;

    .line 111
    .line 112
    invoke-virtual {v1}, Landroid/hardware/camera2/CaptureRequest$Builder;->build()Landroid/hardware/camera2/CaptureRequest;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-direct {v0, v3, v1}, Lhto;-><init>(Lhts;Landroid/hardware/camera2/CaptureRequest;)V

    .line 117
    .line 118
    .line 119
    sget-boolean v1, Lhts;->h:Z

    .line 120
    .line 121
    if-eqz v1, :cond_3

    .line 122
    .line 123
    new-instance v1, Landroid/hardware/camera2/params/OutputConfiguration;

    .line 124
    .line 125
    invoke-direct {v1, v2}, Landroid/hardware/camera2/params/OutputConfiguration;-><init>(Landroid/view/Surface;)V

    .line 126
    .line 127
    .line 128
    sget-boolean v2, Lhts;->i:Z

    .line 129
    .line 130
    if-eqz v2, :cond_2

    .line 131
    .line 132
    iget-object v2, p0, Lhtp;->a:Lhtm;

    .line 133
    .line 134
    iget-object v2, v2, Lhtm;->g:Lkzi;

    .line 135
    .line 136
    invoke-virtual {v2}, Lkzi;->e()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_2

    .line 141
    .line 142
    iget-object v2, p0, Lhtp;->a:Lhtm;

    .line 143
    .line 144
    iget-object v2, v2, Lhtm;->g:Lkzi;

    .line 145
    .line 146
    invoke-virtual {v2}, Lkzi;->b()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    check-cast v2, Ljava/lang/Long;

    .line 151
    .line 152
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 153
    .line 154
    .line 155
    const-wide/16 v2, 0x0

    .line 156
    .line 157
    invoke-virtual {v1, v2, v3}, Landroid/hardware/camera2/params/OutputConfiguration;->setStreamUseCase(J)V

    .line 158
    .line 159
    .line 160
    :cond_2
    new-instance v2, Landroid/hardware/camera2/params/SessionConfiguration;

    .line 161
    .line 162
    invoke-static {v1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    iget-object p0, p0, Lhtp;->b:Lhts;

    .line 167
    .line 168
    iget-object p0, p0, Lhts;->j:Ljava/util/concurrent/Executor;

    .line 169
    .line 170
    invoke-direct {v2, v4, v1, p0, v0}, Landroid/hardware/camera2/params/SessionConfiguration;-><init>(ILjava/util/List;Ljava/util/concurrent/Executor;Landroid/hardware/camera2/CameraCaptureSession$StateCallback;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1, v2}, Landroid/hardware/camera2/CameraDevice;->createCaptureSession(Landroid/hardware/camera2/params/SessionConfiguration;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_3
    invoke-static {v2}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    const/4 v1, 0x0

    .line 182
    invoke-virtual {p1, p0, v0, v1}, Landroid/hardware/camera2/CameraDevice;->createCaptureSession(Ljava/util/List;Landroid/hardware/camera2/CameraCaptureSession$StateCallback;Landroid/os/Handler;)V
    :try_end_0
    .catch Landroid/hardware/camera2/CameraAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :catch_0
    move-exception p0

    .line 187
    move-object v6, p0

    .line 188
    sget-object p0, Lhts;->g:Llph;

    .line 189
    .line 190
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const-string v3, "createCameraPreviewSession"

    .line 195
    .line 196
    const/16 v4, 0x1b4

    .line 197
    .line 198
    const-string v1, "Lost arbitration - can\'t open the camera."

    .line 199
    .line 200
    const-string v2, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback"

    .line 201
    .line 202
    const-string v5, "CameraCapturerImpl.java"

    .line 203
    .line 204
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 205
    .line 206
    .line 207
    return-void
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
.end method


# virtual methods
.method public final onClosed(Landroid/hardware/camera2/CameraDevice;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lhtp;->b:Lhts;

    .line 2
    .line 3
    iget-object p1, p1, Lhts;->k:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    sget-object v0, Lhts;->g:Llph;

    .line 7
    .line 8
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Llpe;

    .line 13
    .line 14
    const-string v1, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback"

    .line 15
    .line 16
    const-string v2, "onClosed"

    .line 17
    .line 18
    const-string v3, "CameraCapturerImpl.java"

    .line 19
    .line 20
    const/16 v4, 0x179

    .line 21
    .line 22
    invoke-interface {v0, v1, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llpe;

    .line 27
    .line 28
    const-string v1, "Camera closed"

    .line 29
    .line 30
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lhtp;->b:Lhts;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lhts;->n:Landroid/hardware/camera2/CameraDevice;

    .line 37
    .line 38
    sget-object v0, Lhtr;->c:Lhtr;

    .line 39
    .line 40
    iput-object v0, p0, Lhts;->l:Lhtr;

    .line 41
    .line 42
    monitor-exit p1

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p0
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

.method public final onDisconnected(Landroid/hardware/camera2/CameraDevice;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lhtp;->b:Lhts;

    .line 2
    .line 3
    iget-object v0, v0, Lhts;->k:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    sget-object v1, Lhts;->g:Llph;

    .line 7
    .line 8
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Llpe;

    .line 13
    .line 14
    const-string v2, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback"

    .line 15
    .line 16
    const-string v3, "onDisconnected"

    .line 17
    .line 18
    const-string v4, "CameraCapturerImpl.java"

    .line 19
    .line 20
    const/16 v5, 0x162

    .line 21
    .line 22
    invoke-interface {v1, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Llpe;

    .line 27
    .line 28
    const-string v2, "Camera disconnected"

    .line 29
    .line 30
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lhtp;->b:Lhts;

    .line 34
    .line 35
    iget-object v2, v1, Lhts;->n:Landroid/hardware/camera2/CameraDevice;

    .line 36
    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/hardware/camera2/CameraDevice;->close()V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lhtp;->b:Lhts;

    .line 43
    .line 44
    sget-object p1, Lhtr;->c:Lhtr;

    .line 45
    .line 46
    iput-object p1, p0, Lhts;->l:Lhtr;

    .line 47
    .line 48
    iget-object p0, p0, Lhts;->o:Lhtt;

    .line 49
    .line 50
    invoke-interface {p0}, Lhtt;->d()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-virtual {v1}, Lhts;->a()V

    .line 55
    .line 56
    .line 57
    :goto_0
    monitor-exit v0

    .line 58
    return-void

    .line 59
    :catchall_0
    move-exception p0

    .line 60
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p0
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final onError(Landroid/hardware/camera2/CameraDevice;I)V
    .locals 5

    .line 1
    sget-object v0, Lhts;->g:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onError"

    .line 10
    .line 11
    const/16 v2, 0x172

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback"

    .line 14
    .line 15
    const-string v4, "CameraCapturerImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "Camera error: %d"

    .line 24
    .line 25
    invoke-interface {v0, v1, p2}, Llpe;->t(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lhtp;->onDisconnected(Landroid/hardware/camera2/CameraDevice;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final onOpened(Landroid/hardware/camera2/CameraDevice;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lhtp;->b:Lhts;

    .line 2
    .line 3
    iget-object v0, v0, Lhts;->k:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    sget-object v1, Lhts;->g:Llph;

    .line 7
    .line 8
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Llpe;

    .line 13
    .line 14
    const-string v2, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback"

    .line 15
    .line 16
    const-string v3, "onOpened"

    .line 17
    .line 18
    const-string v4, "CameraCapturerImpl.java"

    .line 19
    .line 20
    const/16 v5, 0x14f

    .line 21
    .line 22
    invoke-interface {v1, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Llpe;

    .line 27
    .line 28
    const-string v2, "Camera opened"

    .line 29
    .line 30
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lhtp;->b:Lhts;

    .line 34
    .line 35
    iget-object v1, v1, Lhts;->l:Lhtr;

    .line 36
    .line 37
    sget-object v2, Lhtr;->b:Lhtr;

    .line 38
    .line 39
    if-ne v1, v2, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/hardware/camera2/CameraDevice;->close()V

    .line 42
    .line 43
    .line 44
    monitor-exit v0

    .line 45
    return-void

    .line 46
    :cond_0
    sget-object v2, Lhtr;->c:Lhtr;

    .line 47
    .line 48
    if-ne v1, v2, :cond_1

    .line 49
    .line 50
    sget-object v1, Lhts;->g:Llph;

    .line 51
    .line 52
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Llpe;

    .line 57
    .line 58
    const-string v2, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback"

    .line 59
    .line 60
    const-string v3, "onOpened"

    .line 61
    .line 62
    const-string v4, "CameraCapturerImpl.java"

    .line 63
    .line 64
    const/16 v5, 0x156

    .line 65
    .line 66
    invoke-interface {v1, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Llpe;

    .line 71
    .line 72
    const-string v2, "We should not be in the CLOSED state here."

    .line 73
    .line 74
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Lhtp;->b:Lhts;

    .line 78
    .line 79
    sget-object v2, Lhtr;->a:Lhtr;

    .line 80
    .line 81
    iput-object v2, v1, Lhts;->l:Lhtr;

    .line 82
    .line 83
    :cond_1
    iget-object v1, p0, Lhtp;->b:Lhts;

    .line 84
    .line 85
    iput-object p1, v1, Lhts;->n:Landroid/hardware/camera2/CameraDevice;

    .line 86
    .line 87
    invoke-direct {p0, p1}, Lhtp;->a(Landroid/hardware/camera2/CameraDevice;)V

    .line 88
    .line 89
    .line 90
    monitor-exit v0

    .line 91
    return-void

    .line 92
    :catchall_0
    move-exception p0

    .line 93
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    throw p0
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
.end method
