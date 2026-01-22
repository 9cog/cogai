.class public final Lnen;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lneo;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lneo;

    .line 5
    .line 6
    invoke-direct {v0}, Lneo;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lnen;->b:Lneo;

    .line 10
    .line 11
    iput-object p1, p0, Lnen;->a:Ljin;

    .line 12
    .line 13
    return-void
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
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lnen;->b:Lneo;

    .line 2
    .line 3
    new-instance v1, Lneo;

    .line 4
    .line 5
    invoke-direct {v1}, Lneo;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lnen;->b:Lneo;

    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Attention"

    .line 2
    .line 3
    return-object p0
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
.end method

.method public final c()[Ljava/lang/String;
    .locals 17

    .line 1
    const-string v15, "Attention__proximity_sensor_enabled"

    .line 2
    .line 3
    const-string v16, "Attention__sensors_only_budget_millis"

    .line 4
    .line 5
    const-string v0, "Attention__accel_sensor_collection_enabled"

    .line 6
    .line 7
    const-string v1, "Attention__accel_sensor_enabled"

    .line 8
    .line 9
    const-string v2, "Attention__accel_sensor_max_extension_millis"

    .line 10
    .line 11
    const-string v3, "Attention__accel_sensor_threshold_mss"

    .line 12
    .line 13
    const-string v4, "Attention__capture_interval_millis"

    .line 14
    .line 15
    const-string v5, "Attention__enabled"

    .line 16
    .line 17
    const-string v6, "Attention__face_pose_num_frames"

    .line 18
    .line 19
    const-string v7, "Attention__margin_horizontal_px"

    .line 20
    .line 21
    const-string v8, "Attention__margin_vertical_px"

    .line 22
    .line 23
    const-string v9, "Attention__max_face_pose_request_duration_millis"

    .line 24
    .line 25
    const-string v10, "Attention__max_request_duration_millis"

    .line 26
    .line 27
    const-string v11, "Attention__max_yaw_allowed_degrees"

    .line 28
    .line 29
    const-string v12, "Attention__min_delay_between_requests_millis"

    .line 30
    .line 31
    const-string v13, "Attention__min_number_of_frames_required_for_single_check"

    .line 32
    .line 33
    const-string v14, "Attention__num_frames"

    .line 34
    .line 35
    filled-new-array/range {v0 .. v16}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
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

.method public final bridge synthetic d()V
    .locals 8

    .line 1
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 2
    .line 3
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 4
    .line 5
    const-string v2, "Attention__accel_sensor_collection_enabled"

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput-boolean v0, v1, Lneo;->a:Z

    .line 13
    .line 14
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 15
    .line 16
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 17
    .line 18
    const-string v2, "Attention__accel_sensor_enabled"

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput-boolean v0, v1, Lneo;->b:Z

    .line 26
    .line 27
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 28
    .line 29
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 30
    .line 31
    const-wide/32 v5, 0x1d4c0

    .line 32
    .line 33
    .line 34
    const-string v2, "Attention__accel_sensor_max_extension_millis"

    .line 35
    .line 36
    invoke-interface {v0, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 37
    .line 38
    .line 39
    move-result-wide v5

    .line 40
    iput-wide v5, v1, Lneo;->c:J

    .line 41
    .line 42
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 43
    .line 44
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 45
    .line 46
    const-wide v5, 0x3fc999999999999aL    # 0.2

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    const-string v2, "Attention__accel_sensor_threshold_mss"

    .line 52
    .line 53
    invoke-interface {v0, v2, v5, v6}, Ljin;->c(Ljava/lang/String;D)D

    .line 54
    .line 55
    .line 56
    move-result-wide v5

    .line 57
    iput-wide v5, v1, Lneo;->d:D

    .line 58
    .line 59
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 60
    .line 61
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 62
    .line 63
    const-wide/16 v5, 0x96

    .line 64
    .line 65
    const-string v2, "Attention__capture_interval_millis"

    .line 66
    .line 67
    invoke-interface {v0, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 68
    .line 69
    .line 70
    move-result-wide v5

    .line 71
    iput-wide v5, v1, Lneo;->e:J

    .line 72
    .line 73
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 74
    .line 75
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 76
    .line 77
    const-string v2, "Attention__enabled"

    .line 78
    .line 79
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput-boolean v0, v1, Lneo;->f:Z

    .line 84
    .line 85
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 86
    .line 87
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 88
    .line 89
    const-wide/16 v2, 0x5

    .line 90
    .line 91
    const-string v5, "Attention__face_pose_num_frames"

    .line 92
    .line 93
    invoke-interface {v0, v5, v2, v3}, Ljin;->d(Ljava/lang/String;J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v2

    .line 97
    iput-wide v2, v1, Lneo;->g:J

    .line 98
    .line 99
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 100
    .line 101
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 102
    .line 103
    const-string v2, "Attention__margin_horizontal_px"

    .line 104
    .line 105
    const-wide/16 v5, 0x3e8

    .line 106
    .line 107
    invoke-interface {v0, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 108
    .line 109
    .line 110
    move-result-wide v2

    .line 111
    iput-wide v2, v1, Lneo;->h:J

    .line 112
    .line 113
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 114
    .line 115
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 116
    .line 117
    const-string v2, "Attention__margin_vertical_px"

    .line 118
    .line 119
    invoke-interface {v0, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 120
    .line 121
    .line 122
    move-result-wide v2

    .line 123
    iput-wide v2, v1, Lneo;->i:J

    .line 124
    .line 125
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 126
    .line 127
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 128
    .line 129
    const-string v2, "Attention__max_face_pose_request_duration_millis"

    .line 130
    .line 131
    invoke-interface {v0, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 132
    .line 133
    .line 134
    move-result-wide v2

    .line 135
    iput-wide v2, v1, Lneo;->j:J

    .line 136
    .line 137
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 138
    .line 139
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 140
    .line 141
    const-wide/16 v2, 0xfa0

    .line 142
    .line 143
    const-string v7, "Attention__max_request_duration_millis"

    .line 144
    .line 145
    invoke-interface {v0, v7, v2, v3}, Ljin;->d(Ljava/lang/String;J)J

    .line 146
    .line 147
    .line 148
    move-result-wide v2

    .line 149
    iput-wide v2, v1, Lneo;->k:J

    .line 150
    .line 151
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 152
    .line 153
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 154
    .line 155
    const-wide/16 v2, 0xf

    .line 156
    .line 157
    const-string v7, "Attention__max_yaw_allowed_degrees"

    .line 158
    .line 159
    invoke-interface {v0, v7, v2, v3}, Ljin;->d(Ljava/lang/String;J)J

    .line 160
    .line 161
    .line 162
    move-result-wide v2

    .line 163
    iput-wide v2, v1, Lneo;->l:J

    .line 164
    .line 165
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 166
    .line 167
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 168
    .line 169
    const-string v2, "Attention__min_delay_between_requests_millis"

    .line 170
    .line 171
    invoke-interface {v0, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 172
    .line 173
    .line 174
    move-result-wide v2

    .line 175
    iput-wide v2, v1, Lneo;->m:J

    .line 176
    .line 177
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 178
    .line 179
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 180
    .line 181
    const-wide/16 v2, 0x7

    .line 182
    .line 183
    const-string v5, "Attention__min_number_of_frames_required_for_single_check"

    .line 184
    .line 185
    invoke-interface {v0, v5, v2, v3}, Ljin;->d(Ljava/lang/String;J)J

    .line 186
    .line 187
    .line 188
    move-result-wide v2

    .line 189
    iput-wide v2, v1, Lneo;->n:J

    .line 190
    .line 191
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 192
    .line 193
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 194
    .line 195
    const-wide/16 v2, 0xa

    .line 196
    .line 197
    const-string v5, "Attention__num_frames"

    .line 198
    .line 199
    invoke-interface {v0, v5, v2, v3}, Ljin;->d(Ljava/lang/String;J)J

    .line 200
    .line 201
    .line 202
    move-result-wide v2

    .line 203
    iput-wide v2, v1, Lneo;->o:J

    .line 204
    .line 205
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 206
    .line 207
    iget-object v1, p0, Lnen;->b:Lneo;

    .line 208
    .line 209
    const-string v2, "Attention__proximity_sensor_enabled"

    .line 210
    .line 211
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    iput-boolean v0, v1, Lneo;->p:Z

    .line 216
    .line 217
    iget-object v0, p0, Lnen;->a:Ljin;

    .line 218
    .line 219
    iget-object p0, p0, Lnen;->b:Lneo;

    .line 220
    .line 221
    const-wide/16 v1, 0x64

    .line 222
    .line 223
    const-string v3, "Attention__sensors_only_budget_millis"

    .line 224
    .line 225
    invoke-interface {v0, v3, v1, v2}, Ljin;->d(Ljava/lang/String;J)J

    .line 226
    .line 227
    .line 228
    move-result-wide v0

    .line 229
    iput-wide v0, p0, Lneo;->q:J

    .line 230
    .line 231
    return-void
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
