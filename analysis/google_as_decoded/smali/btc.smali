.class final Lbtc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/hardware/SensorEventListener;


# instance fields
.field final synthetic a:Lbtd;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lbtd;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbtc;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lbtc;->a:Lbtd;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final onAccuracyChanged(Landroid/hardware/Sensor;I)V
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

.method public final onSensorChanged(Landroid/hardware/SensorEvent;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lbtc;->b:I

    .line 6
    .line 7
    const-string v3, "onCheckAttention"

    .line 8
    .line 9
    const-string v4, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 10
    .line 11
    const-string v5, "AttentionCheckService.java"

    .line 12
    .line 13
    const-string v6, "onSensorChanged"

    .line 14
    .line 15
    const-string v7, "SensorMonitorImpl.java"

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    iget-object v2, v1, Landroid/hardware/SensorEvent;->sensor:Landroid/hardware/Sensor;

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/hardware/Sensor;->getType()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/16 v9, 0x8

    .line 27
    .line 28
    if-eq v2, v9, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v1, v1, Landroid/hardware/SensorEvent;->values:[F

    .line 32
    .line 33
    aget v1, v1, v8

    .line 34
    .line 35
    const v2, 0x3dcccccd    # 0.1f

    .line 36
    .line 37
    .line 38
    cmpg-float v1, v1, v2

    .line 39
    .line 40
    if-gez v1, :cond_1

    .line 41
    .line 42
    sget-object v1, Lbtd;->a:Llph;

    .line 43
    .line 44
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "com/google/android/apps/miphone/aiai/attention/sensors/impl/SensorMonitorImpl$1"

    .line 49
    .line 50
    const/16 v9, 0x5d

    .line 51
    .line 52
    invoke-interface {v1, v2, v6, v9, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Llpe;

    .line 57
    .line 58
    const-string v2, "isProximityNear detected!"

    .line 59
    .line 60
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, v0, Lbtc;->a:Lbtd;

    .line 64
    .line 65
    iget-object v0, v0, Lbtd;->e:Lpac;

    .line 66
    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    sget-object v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 70
    .line 71
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Llpe;

    .line 76
    .line 77
    const/16 v2, 0x12f

    .line 78
    .line 79
    invoke-interface {v1, v4, v3, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Llpe;

    .line 84
    .line 85
    const-string v2, "proximity!"

    .line 86
    .line 87
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object v0, v0, Lpac;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 93
    .line 94
    iput v8, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->t:I

    .line 95
    .line 96
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->u:Lbtm;

    .line 97
    .line 98
    const/4 v2, -0x2

    .line 99
    iput v2, v1, Lbtm;->b:I

    .line 100
    .line 101
    invoke-virtual {v0, v8}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->d(I)V

    .line 102
    .line 103
    .line 104
    :cond_1
    :goto_0
    return-void

    .line 105
    :cond_2
    iget-object v2, v1, Landroid/hardware/SensorEvent;->sensor:Landroid/hardware/Sensor;

    .line 106
    .line 107
    invoke-virtual {v2}, Landroid/hardware/Sensor;->getType()I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    const/4 v9, 0x1

    .line 112
    if-eq v2, v9, :cond_3

    .line 113
    .line 114
    return-void

    .line 115
    :cond_3
    iget-object v2, v0, Lbtc;->a:Lbtd;

    .line 116
    .line 117
    iget-object v2, v2, Lbtd;->b:Lbtb;

    .line 118
    .line 119
    iget-object v1, v1, Landroid/hardware/SensorEvent;->values:[F

    .line 120
    .line 121
    array-length v10, v1

    .line 122
    const-string v11, "isMotion"

    .line 123
    .line 124
    const-string v12, "com/google/android/apps/miphone/aiai/attention/sensors/impl/InHandsMotionDetector"

    .line 125
    .line 126
    const-string v13, "InHandsMotionDetector.java"

    .line 127
    .line 128
    const/4 v14, 0x2

    .line 129
    if-ge v10, v14, :cond_4

    .line 130
    .line 131
    sget-object v1, Lbtb;->a:Llph;

    .line 132
    .line 133
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Llpe;

    .line 138
    .line 139
    const/16 v2, 0x25

    .line 140
    .line 141
    invoke-interface {v1, v12, v11, v2, v13}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    check-cast v1, Llpe;

    .line 146
    .line 147
    const-string v2, "Wrong input. Expecting 3 values, but received: %s"

    .line 148
    .line 149
    invoke-interface {v1, v2, v10}, Llpe;->t(Ljava/lang/String;I)V

    .line 150
    .line 151
    .line 152
    goto/16 :goto_1

    .line 153
    .line 154
    :cond_4
    iget-boolean v10, v2, Lbtb;->c:Z

    .line 155
    .line 156
    if-nez v10, :cond_5

    .line 157
    .line 158
    iput-boolean v9, v2, Lbtb;->c:Z

    .line 159
    .line 160
    invoke-virtual {v2, v1}, Lbtb;->a([F)V

    .line 161
    .line 162
    .line 163
    goto/16 :goto_1

    .line 164
    .line 165
    :cond_5
    aget v8, v1, v8

    .line 166
    .line 167
    iget v10, v2, Lbtb;->d:F

    .line 168
    .line 169
    sub-float/2addr v8, v10

    .line 170
    float-to-double v14, v8

    .line 171
    move-object v8, v3

    .line 172
    move-object v10, v4

    .line 173
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 174
    .line 175
    invoke-static {v14, v15, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 176
    .line 177
    .line 178
    move-result-wide v14

    .line 179
    aget v16, v1, v9

    .line 180
    .line 181
    iget v9, v2, Lbtb;->e:F

    .line 182
    .line 183
    sub-float v9, v16, v9

    .line 184
    .line 185
    move-object/from16 v16, v8

    .line 186
    .line 187
    float-to-double v8, v9

    .line 188
    invoke-static {v8, v9, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 189
    .line 190
    .line 191
    move-result-wide v8

    .line 192
    add-double/2addr v14, v8

    .line 193
    const/4 v8, 0x2

    .line 194
    aget v8, v1, v8

    .line 195
    .line 196
    iget v9, v2, Lbtb;->f:F

    .line 197
    .line 198
    sub-float/2addr v8, v9

    .line 199
    float-to-double v8, v8

    .line 200
    invoke-static {v8, v9, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 201
    .line 202
    .line 203
    move-result-wide v3

    .line 204
    add-double/2addr v14, v3

    .line 205
    sget-object v3, Lbtb;->a:Llph;

    .line 206
    .line 207
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    const/16 v4, 0x32

    .line 212
    .line 213
    invoke-interface {v3, v12, v11, v4, v13}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    check-cast v3, Llpe;

    .line 218
    .line 219
    invoke-static {v14, v15}, Ljava/lang/Math;->sqrt(D)D

    .line 220
    .line 221
    .line 222
    move-result-wide v8

    .line 223
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    const-string v8, "[Accel sensor changed] distance: %s"

    .line 228
    .line 229
    invoke-interface {v3, v8, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    iget-wide v3, v2, Lbtb;->b:D

    .line 233
    .line 234
    invoke-virtual {v2, v1}, Lbtb;->a([F)V

    .line 235
    .line 236
    .line 237
    iput-wide v14, v2, Lbtb;->g:D

    .line 238
    .line 239
    cmpl-double v1, v14, v3

    .line 240
    .line 241
    if-lez v1, :cond_7

    .line 242
    .line 243
    sget-object v1, Lbtd;->a:Llph;

    .line 244
    .line 245
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    const-string v2, "com/google/android/apps/miphone/aiai/attention/sensors/impl/SensorMonitorImpl$2"

    .line 250
    .line 251
    const/16 v3, 0x73

    .line 252
    .line 253
    invoke-interface {v1, v2, v6, v3, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    check-cast v1, Llpe;

    .line 258
    .line 259
    const-string v2, "In-hands motion detected!"

    .line 260
    .line 261
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    iget-object v1, v0, Lbtc;->a:Lbtd;

    .line 265
    .line 266
    iget-object v1, v1, Lbtd;->d:Lpac;

    .line 267
    .line 268
    if-eqz v1, :cond_7

    .line 269
    .line 270
    iget-object v1, v1, Lpac;->a:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 273
    .line 274
    iget-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 275
    .line 276
    iget-boolean v2, v2, Lbsx;->g:Z

    .line 277
    .line 278
    if-eqz v2, :cond_6

    .line 279
    .line 280
    sget-object v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 281
    .line 282
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    check-cast v2, Llpe;

    .line 287
    .line 288
    const/16 v3, 0x14a

    .line 289
    .line 290
    move-object/from16 v4, v16

    .line 291
    .line 292
    invoke-interface {v2, v10, v4, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    check-cast v2, Llpe;

    .line 297
    .line 298
    const-string v3, "InHandsMotion!"

    .line 299
    .line 300
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    iget v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->t:I

    .line 304
    .line 305
    const/4 v3, 0x1

    .line 306
    add-int/2addr v2, v3

    .line 307
    iput v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->t:I

    .line 308
    .line 309
    iget-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->u:Lbtm;

    .line 310
    .line 311
    const/4 v4, -0x3

    .line 312
    iput v4, v2, Lbtm;->b:I

    .line 313
    .line 314
    invoke-virtual {v1, v3}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->d(I)V

    .line 315
    .line 316
    .line 317
    :cond_6
    iget-object v1, v0, Lbtc;->a:Lbtd;

    .line 318
    .line 319
    const/4 v2, 0x0

    .line 320
    iput-object v2, v1, Lbtd;->d:Lpac;

    .line 321
    .line 322
    :cond_7
    :goto_1
    iget-object v0, v0, Lbtc;->a:Lbtd;

    .line 323
    .line 324
    iget-wide v1, v0, Lbtd;->c:D

    .line 325
    .line 326
    iget-object v3, v0, Lbtd;->b:Lbtb;

    .line 327
    .line 328
    iget-wide v3, v3, Lbtb;->g:D

    .line 329
    .line 330
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(DD)D

    .line 331
    .line 332
    .line 333
    move-result-wide v1

    .line 334
    iput-wide v1, v0, Lbtd;->c:D

    .line 335
    .line 336
    return-void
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
