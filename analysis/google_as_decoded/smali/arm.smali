.class public final Larm;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "Schedulers"

    .line 2
    .line 3
    invoke-static {v0}, Lapt;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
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
.end method

.method public static a(Laot;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V
    .locals 103

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "next_schedule_time_override"

    .line 4
    .line 5
    const-string v2, "generation"

    .line 6
    .line 7
    const-string v3, "period_count"

    .line 8
    .line 9
    const-string v4, "out_of_quota_policy"

    .line 10
    .line 11
    const-string v5, "run_in_foreground"

    .line 12
    .line 13
    const-string v6, "schedule_requested_at"

    .line 14
    .line 15
    const-string v7, "minimum_retention_duration"

    .line 16
    .line 17
    const-string v8, "last_enqueue_time"

    .line 18
    .line 19
    const-string v9, "backoff_delay_duration"

    .line 20
    .line 21
    const-string v10, "backoff_policy"

    .line 22
    .line 23
    const-string v11, "run_attempt_count"

    .line 24
    .line 25
    const-string v12, "flex_duration"

    .line 26
    .line 27
    const-string v13, "interval_duration"

    .line 28
    .line 29
    const-string v14, "initial_delay"

    .line 30
    .line 31
    const-string v15, "output"

    .line 32
    .line 33
    const-string v0, "input"

    .line 34
    .line 35
    move-object/from16 v16, v1

    .line 36
    .line 37
    const-string v1, "input_merger_class_name"

    .line 38
    .line 39
    move-object/from16 v17, v2

    .line 40
    .line 41
    const-string v2, "worker_class_name"

    .line 42
    .line 43
    move-object/from16 v18, v3

    .line 44
    .line 45
    const-string v3, "state"

    .line 46
    .line 47
    move-object/from16 v19, v4

    .line 48
    .line 49
    const-string v4, "id"

    .line 50
    .line 51
    if-eqz p2, :cond_12

    .line 52
    .line 53
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result v20

    .line 57
    if-nez v20, :cond_0

    .line 58
    .line 59
    goto/16 :goto_14

    .line 60
    .line 61
    :cond_0
    move-object/from16 v20, v5

    .line 62
    .line 63
    invoke-virtual/range {p1 .. p1}, Landroidx/work/impl/WorkDatabase;->E()Lawq;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual/range {p1 .. p1}, Lagp;->p()V

    .line 68
    .line 69
    .line 70
    move-object/from16 v21, v6

    .line 71
    .line 72
    :try_start_0
    const-string v6, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time"

    .line 73
    .line 74
    move-object/from16 v22, v7

    .line 75
    .line 76
    const/4 v7, 0x0

    .line 77
    invoke-static {v6, v7}, Lagx;->a(Ljava/lang/String;I)Lagx;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    move-object v7, v5

    .line 82
    check-cast v7, Laxj;

    .line 83
    .line 84
    iget-object v7, v7, Laxj;->a:Lagp;

    .line 85
    .line 86
    invoke-virtual {v7}, Lagp;->o()V

    .line 87
    .line 88
    .line 89
    move-object v7, v5

    .line 90
    check-cast v7, Laxj;

    .line 91
    .line 92
    iget-object v7, v7, Laxj;->a:Lagp;

    .line 93
    .line 94
    move-object/from16 v23, v5

    .line 95
    .line 96
    const/4 v5, 0x0

    .line 97
    invoke-static {v7, v6, v5}, Lwl;->p(Lagp;Lajt;Z)Landroid/database/Cursor;

    .line 98
    .line 99
    .line 100
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 101
    :try_start_1
    invoke-static {v7, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    move-object/from16 v24, v4

    .line 106
    .line 107
    invoke-static {v7, v3}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    move-object/from16 v25, v3

    .line 112
    .line 113
    invoke-static {v7, v2}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    move-object/from16 v26, v2

    .line 118
    .line 119
    invoke-static {v7, v1}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    move-object/from16 v27, v1

    .line 124
    .line 125
    invoke-static {v7, v0}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    move-object/from16 v28, v0

    .line 130
    .line 131
    invoke-static {v7, v15}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    move-object/from16 v29, v15

    .line 136
    .line 137
    invoke-static {v7, v14}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    move-result v15

    .line 141
    move-object/from16 v30, v14

    .line 142
    .line 143
    invoke-static {v7, v13}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    move-result v14

    .line 147
    move-object/from16 v31, v13

    .line 148
    .line 149
    invoke-static {v7, v12}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v13

    .line 153
    move-object/from16 v32, v12

    .line 154
    .line 155
    invoke-static {v7, v11}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    move-object/from16 v33, v11

    .line 160
    .line 161
    invoke-static {v7, v10}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    move-result v11

    .line 165
    move-object/from16 v34, v10

    .line 166
    .line 167
    invoke-static {v7, v9}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    move-result v10

    .line 171
    move-object/from16 v35, v9

    .line 172
    .line 173
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 177
    move-object/from16 v36, v8

    .line 178
    .line 179
    move-object/from16 v8, v22

    .line 180
    .line 181
    move-object/from16 v22, v6

    .line 182
    .line 183
    :try_start_2
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 184
    .line 185
    .line 186
    move-result v6

    .line 187
    move-object/from16 v37, v8

    .line 188
    .line 189
    move-object/from16 v8, v21

    .line 190
    .line 191
    move/from16 v21, v6

    .line 192
    .line 193
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    move-object/from16 v38, v8

    .line 198
    .line 199
    move-object/from16 v8, v20

    .line 200
    .line 201
    move/from16 v20, v6

    .line 202
    .line 203
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    move-object/from16 v39, v8

    .line 208
    .line 209
    move-object/from16 v8, v19

    .line 210
    .line 211
    move/from16 v19, v6

    .line 212
    .line 213
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    move-object/from16 v40, v8

    .line 218
    .line 219
    move-object/from16 v8, v18

    .line 220
    .line 221
    move/from16 v18, v6

    .line 222
    .line 223
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    move-object/from16 v41, v8

    .line 228
    .line 229
    move-object/from16 v8, v17

    .line 230
    .line 231
    move/from16 v17, v6

    .line 232
    .line 233
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    move-object/from16 v42, v8

    .line 238
    .line 239
    move-object/from16 v8, v16

    .line 240
    .line 241
    move/from16 v16, v6

    .line 242
    .line 243
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    move-object/from16 v43, v8

    .line 248
    .line 249
    const-string v8, "next_schedule_time_override_generation"

    .line 250
    .line 251
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 252
    .line 253
    .line 254
    move-result v8

    .line 255
    move/from16 v44, v8

    .line 256
    .line 257
    const-string v8, "stop_reason"

    .line 258
    .line 259
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 260
    .line 261
    .line 262
    move-result v8

    .line 263
    move/from16 v45, v8

    .line 264
    .line 265
    const-string v8, "trace_tag"

    .line 266
    .line 267
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 268
    .line 269
    .line 270
    move-result v8

    .line 271
    move/from16 v46, v8

    .line 272
    .line 273
    const-string v8, "required_network_type"

    .line 274
    .line 275
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 276
    .line 277
    .line 278
    move-result v8

    .line 279
    move/from16 v47, v8

    .line 280
    .line 281
    const-string v8, "required_network_request"

    .line 282
    .line 283
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 284
    .line 285
    .line 286
    move-result v8

    .line 287
    move/from16 v48, v8

    .line 288
    .line 289
    const-string v8, "requires_charging"

    .line 290
    .line 291
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 292
    .line 293
    .line 294
    move-result v8

    .line 295
    move/from16 v49, v8

    .line 296
    .line 297
    const-string v8, "requires_device_idle"

    .line 298
    .line 299
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 300
    .line 301
    .line 302
    move-result v8

    .line 303
    move/from16 v50, v8

    .line 304
    .line 305
    const-string v8, "requires_battery_not_low"

    .line 306
    .line 307
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 308
    .line 309
    .line 310
    move-result v8

    .line 311
    move/from16 v51, v8

    .line 312
    .line 313
    const-string v8, "requires_storage_not_low"

    .line 314
    .line 315
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 316
    .line 317
    .line 318
    move-result v8

    .line 319
    move/from16 v52, v8

    .line 320
    .line 321
    const-string v8, "trigger_content_update_delay"

    .line 322
    .line 323
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 324
    .line 325
    .line 326
    move-result v8

    .line 327
    move/from16 v53, v8

    .line 328
    .line 329
    const-string v8, "trigger_max_content_delay"

    .line 330
    .line 331
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 332
    .line 333
    .line 334
    move-result v8

    .line 335
    move/from16 v54, v8

    .line 336
    .line 337
    const-string v8, "content_uri_triggers"

    .line 338
    .line 339
    invoke-static {v7, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 340
    .line 341
    .line 342
    move-result v8

    .line 343
    move/from16 v55, v8

    .line 344
    .line 345
    new-instance v8, Ljava/util/ArrayList;

    .line 346
    .line 347
    move/from16 v56, v6

    .line 348
    .line 349
    invoke-interface {v7}, Landroid/database/Cursor;->getCount()I

    .line 350
    .line 351
    .line 352
    move-result v6

    .line 353
    invoke-direct {v8, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 354
    .line 355
    .line 356
    :goto_0
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 357
    .line 358
    .line 359
    move-result v6

    .line 360
    move-object/from16 v57, v8

    .line 361
    .line 362
    if-eqz v6, :cond_7

    .line 363
    .line 364
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v59

    .line 368
    invoke-interface {v7, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 369
    .line 370
    .line 371
    move-result v6

    .line 372
    invoke-static {v6}, Lwn;->J(I)Laqg;

    .line 373
    .line 374
    .line 375
    move-result-object v60

    .line 376
    invoke-interface {v7, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v61

    .line 380
    invoke-interface {v7, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v62

    .line 384
    invoke-interface {v7, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    invoke-static {v6}, Lapa;->a([B)Lapa;

    .line 389
    .line 390
    .line 391
    move-result-object v63

    .line 392
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 393
    .line 394
    .line 395
    move-result-object v6

    .line 396
    invoke-static {v6}, Lapa;->a([B)Lapa;

    .line 397
    .line 398
    .line 399
    move-result-object v64

    .line 400
    invoke-interface {v7, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 401
    .line 402
    .line 403
    move-result-wide v65

    .line 404
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 405
    .line 406
    .line 407
    move-result-wide v67

    .line 408
    invoke-interface {v7, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 409
    .line 410
    .line 411
    move-result-wide v69

    .line 412
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 413
    .line 414
    .line 415
    move-result v72

    .line 416
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 417
    .line 418
    .line 419
    move-result v6

    .line 420
    invoke-static {v6}, Lwn;->G(I)Laor;

    .line 421
    .line 422
    .line 423
    move-result-object v73

    .line 424
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 425
    .line 426
    .line 427
    move-result-wide v74

    .line 428
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 429
    .line 430
    .line 431
    move-result-wide v76

    .line 432
    move/from16 v6, v21

    .line 433
    .line 434
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 435
    .line 436
    .line 437
    move-result-wide v78

    .line 438
    move/from16 v8, v20

    .line 439
    .line 440
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 441
    .line 442
    .line 443
    move-result-wide v80

    .line 444
    move/from16 v20, v0

    .line 445
    .line 446
    move/from16 v0, v19

    .line 447
    .line 448
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 449
    .line 450
    .line 451
    move-result v19

    .line 452
    if-eqz v19, :cond_1

    .line 453
    .line 454
    move/from16 v19, v0

    .line 455
    .line 456
    move/from16 v0, v18

    .line 457
    .line 458
    const/16 v82, 0x1

    .line 459
    .line 460
    goto :goto_1

    .line 461
    :cond_1
    move/from16 v19, v0

    .line 462
    .line 463
    move/from16 v0, v18

    .line 464
    .line 465
    const/16 v82, 0x0

    .line 466
    .line 467
    :goto_1
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 468
    .line 469
    .line 470
    move-result v18

    .line 471
    invoke-static/range {v18 .. v18}, Lwn;->I(I)Laqd;

    .line 472
    .line 473
    .line 474
    move-result-object v83

    .line 475
    move/from16 v18, v0

    .line 476
    .line 477
    move/from16 v0, v17

    .line 478
    .line 479
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 480
    .line 481
    .line 482
    move-result v84

    .line 483
    move/from16 v17, v0

    .line 484
    .line 485
    move/from16 v0, v16

    .line 486
    .line 487
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 488
    .line 489
    .line 490
    move-result v85

    .line 491
    move/from16 v16, v0

    .line 492
    .line 493
    move/from16 v0, v56

    .line 494
    .line 495
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 496
    .line 497
    .line 498
    move-result-wide v86

    .line 499
    move/from16 v56, v0

    .line 500
    .line 501
    move/from16 v0, v44

    .line 502
    .line 503
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 504
    .line 505
    .line 506
    move-result v88

    .line 507
    move/from16 v44, v0

    .line 508
    .line 509
    move/from16 v0, v45

    .line 510
    .line 511
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 512
    .line 513
    .line 514
    move-result v89

    .line 515
    move/from16 v45, v0

    .line 516
    .line 517
    move/from16 v0, v46

    .line 518
    .line 519
    invoke-interface {v7, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 520
    .line 521
    .line 522
    move-result v46

    .line 523
    if-eqz v46, :cond_2

    .line 524
    .line 525
    const/16 v46, 0x0

    .line 526
    .line 527
    :goto_2
    move-object/from16 v90, v46

    .line 528
    .line 529
    move/from16 v46, v0

    .line 530
    .line 531
    move/from16 v0, v47

    .line 532
    .line 533
    goto :goto_3

    .line 534
    :cond_2
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v46

    .line 538
    goto :goto_2

    .line 539
    :goto_3
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 540
    .line 541
    .line 542
    move-result v47

    .line 543
    invoke-static/range {v47 .. v47}, Lwn;->H(I)Lapu;

    .line 544
    .line 545
    .line 546
    move-result-object v93

    .line 547
    move/from16 v47, v0

    .line 548
    .line 549
    move/from16 v0, v48

    .line 550
    .line 551
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 552
    .line 553
    .line 554
    move-result-object v48

    .line 555
    invoke-static/range {v48 .. v48}, Lwn;->K([B)Laxv;

    .line 556
    .line 557
    .line 558
    move-result-object v92

    .line 559
    move/from16 v48, v0

    .line 560
    .line 561
    move/from16 v0, v49

    .line 562
    .line 563
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 564
    .line 565
    .line 566
    move-result v49

    .line 567
    if-eqz v49, :cond_3

    .line 568
    .line 569
    move/from16 v49, v0

    .line 570
    .line 571
    move/from16 v0, v50

    .line 572
    .line 573
    const/16 v94, 0x1

    .line 574
    .line 575
    goto :goto_4

    .line 576
    :cond_3
    move/from16 v49, v0

    .line 577
    .line 578
    move/from16 v0, v50

    .line 579
    .line 580
    const/16 v94, 0x0

    .line 581
    .line 582
    :goto_4
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 583
    .line 584
    .line 585
    move-result v50

    .line 586
    if-eqz v50, :cond_4

    .line 587
    .line 588
    move/from16 v50, v0

    .line 589
    .line 590
    move/from16 v0, v51

    .line 591
    .line 592
    const/16 v95, 0x1

    .line 593
    .line 594
    goto :goto_5

    .line 595
    :cond_4
    move/from16 v50, v0

    .line 596
    .line 597
    move/from16 v0, v51

    .line 598
    .line 599
    const/16 v95, 0x0

    .line 600
    .line 601
    :goto_5
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 602
    .line 603
    .line 604
    move-result v51

    .line 605
    if-eqz v51, :cond_5

    .line 606
    .line 607
    move/from16 v51, v0

    .line 608
    .line 609
    move/from16 v0, v52

    .line 610
    .line 611
    const/16 v96, 0x1

    .line 612
    .line 613
    goto :goto_6

    .line 614
    :cond_5
    move/from16 v51, v0

    .line 615
    .line 616
    move/from16 v0, v52

    .line 617
    .line 618
    const/16 v96, 0x0

    .line 619
    .line 620
    :goto_6
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 621
    .line 622
    .line 623
    move-result v52

    .line 624
    if-eqz v52, :cond_6

    .line 625
    .line 626
    move/from16 v52, v0

    .line 627
    .line 628
    move/from16 v0, v53

    .line 629
    .line 630
    const/16 v97, 0x1

    .line 631
    .line 632
    goto :goto_7

    .line 633
    :cond_6
    move/from16 v52, v0

    .line 634
    .line 635
    move/from16 v0, v53

    .line 636
    .line 637
    const/16 v97, 0x0

    .line 638
    .line 639
    :goto_7
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 640
    .line 641
    .line 642
    move-result-wide v98

    .line 643
    move/from16 v53, v0

    .line 644
    .line 645
    move/from16 v0, v54

    .line 646
    .line 647
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 648
    .line 649
    .line 650
    move-result-wide v100

    .line 651
    move/from16 v54, v0

    .line 652
    .line 653
    move/from16 v0, v55

    .line 654
    .line 655
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 656
    .line 657
    .line 658
    move-result-object v21

    .line 659
    invoke-static/range {v21 .. v21}, Lwn;->L([B)Ljava/util/Set;

    .line 660
    .line 661
    .line 662
    move-result-object v102

    .line 663
    new-instance v71, Laow;

    .line 664
    .line 665
    move-object/from16 v91, v71

    .line 666
    .line 667
    invoke-direct/range {v91 .. v102}, Laow;-><init>(Laxv;Lapu;ZZZZJJLjava/util/Set;)V

    .line 668
    .line 669
    .line 670
    move/from16 v55, v0

    .line 671
    .line 672
    new-instance v0, Lawp;

    .line 673
    .line 674
    move-object/from16 v58, v0

    .line 675
    .line 676
    invoke-direct/range {v58 .. v90}, Lawp;-><init>(Ljava/lang/String;Laqg;Ljava/lang/String;Ljava/lang/String;Lapa;Lapa;JJJLaow;ILaor;JJJJZLaqd;IIJIILjava/lang/String;)V

    .line 677
    .line 678
    .line 679
    move/from16 v58, v1

    .line 680
    .line 681
    move-object/from16 v1, v57

    .line 682
    .line 683
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 684
    .line 685
    .line 686
    move/from16 v21, v6

    .line 687
    .line 688
    move/from16 v0, v20

    .line 689
    .line 690
    move/from16 v20, v8

    .line 691
    .line 692
    move-object v8, v1

    .line 693
    move/from16 v1, v58

    .line 694
    .line 695
    goto/16 :goto_0

    .line 696
    .line 697
    :cond_7
    move-object/from16 v1, v57

    .line 698
    .line 699
    :try_start_3
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 700
    .line 701
    .line 702
    invoke-virtual/range {v22 .. v22}, Lagx;->j()V

    .line 703
    .line 704
    .line 705
    move-object/from16 v0, p0

    .line 706
    .line 707
    move-object/from16 v2, v28

    .line 708
    .line 709
    iget-object v3, v0, Laot;->h:Laaw;

    .line 710
    .line 711
    move-object/from16 v3, v23

    .line 712
    .line 713
    invoke-static {v3, v1}, Larm;->b(Lawq;Ljava/util/List;)V

    .line 714
    .line 715
    .line 716
    iget v4, v0, Laot;->g:I

    .line 717
    .line 718
    const-string v4, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))"

    .line 719
    .line 720
    const/4 v5, 0x1

    .line 721
    invoke-static {v4, v5}, Lagx;->a(Ljava/lang/String;I)Lagx;

    .line 722
    .line 723
    .line 724
    move-result-object v4

    .line 725
    const-wide/16 v6, 0x14

    .line 726
    .line 727
    invoke-virtual {v4, v5, v6, v7}, Lagx;->e(IJ)V

    .line 728
    .line 729
    .line 730
    move-object v6, v3

    .line 731
    check-cast v6, Laxj;

    .line 732
    .line 733
    iget-object v6, v6, Laxj;->a:Lagp;

    .line 734
    .line 735
    invoke-virtual {v6}, Lagp;->o()V

    .line 736
    .line 737
    .line 738
    move-object v6, v3

    .line 739
    check-cast v6, Laxj;

    .line 740
    .line 741
    iget-object v6, v6, Laxj;->a:Lagp;

    .line 742
    .line 743
    const/4 v7, 0x0

    .line 744
    invoke-static {v6, v4, v7}, Lwl;->p(Lagp;Lajt;Z)Landroid/database/Cursor;

    .line 745
    .line 746
    .line 747
    move-result-object v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 748
    move-object/from16 v8, v24

    .line 749
    .line 750
    :try_start_4
    invoke-static {v6, v8}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 751
    .line 752
    .line 753
    move-result v8

    .line 754
    move-object/from16 v9, v25

    .line 755
    .line 756
    invoke-static {v6, v9}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 757
    .line 758
    .line 759
    move-result v9

    .line 760
    move-object/from16 v10, v26

    .line 761
    .line 762
    invoke-static {v6, v10}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 763
    .line 764
    .line 765
    move-result v10

    .line 766
    move-object/from16 v11, v27

    .line 767
    .line 768
    invoke-static {v6, v11}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 769
    .line 770
    .line 771
    move-result v11

    .line 772
    invoke-static {v6, v2}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 773
    .line 774
    .line 775
    move-result v2

    .line 776
    move-object/from16 v12, v29

    .line 777
    .line 778
    invoke-static {v6, v12}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 779
    .line 780
    .line 781
    move-result v12

    .line 782
    move-object/from16 v13, v30

    .line 783
    .line 784
    invoke-static {v6, v13}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 785
    .line 786
    .line 787
    move-result v13

    .line 788
    move-object/from16 v14, v31

    .line 789
    .line 790
    invoke-static {v6, v14}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 791
    .line 792
    .line 793
    move-result v14

    .line 794
    move-object/from16 v15, v32

    .line 795
    .line 796
    invoke-static {v6, v15}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 797
    .line 798
    .line 799
    move-result v15

    .line 800
    move-object/from16 v5, v33

    .line 801
    .line 802
    invoke-static {v6, v5}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 803
    .line 804
    .line 805
    move-result v5

    .line 806
    move-object/from16 v7, v34

    .line 807
    .line 808
    invoke-static {v6, v7}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 809
    .line 810
    .line 811
    move-result v7

    .line 812
    move-object/from16 v57, v1

    .line 813
    .line 814
    move-object/from16 v1, v35

    .line 815
    .line 816
    invoke-static {v6, v1}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 817
    .line 818
    .line 819
    move-result v1

    .line 820
    move-object/from16 v23, v3

    .line 821
    .line 822
    move-object/from16 v3, v36

    .line 823
    .line 824
    invoke-static {v6, v3}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 825
    .line 826
    .line 827
    move-result v3

    .line 828
    move-object/from16 v0, v37

    .line 829
    .line 830
    invoke-static {v6, v0}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 831
    .line 832
    .line 833
    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 834
    move-object/from16 v16, v4

    .line 835
    .line 836
    move-object/from16 v4, v38

    .line 837
    .line 838
    :try_start_5
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 839
    .line 840
    .line 841
    move-result v4

    .line 842
    move/from16 v17, v4

    .line 843
    .line 844
    move-object/from16 v4, v39

    .line 845
    .line 846
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 847
    .line 848
    .line 849
    move-result v4

    .line 850
    move/from16 v18, v4

    .line 851
    .line 852
    move-object/from16 v4, v40

    .line 853
    .line 854
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 855
    .line 856
    .line 857
    move-result v4

    .line 858
    move/from16 v19, v4

    .line 859
    .line 860
    move-object/from16 v4, v41

    .line 861
    .line 862
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 863
    .line 864
    .line 865
    move-result v4

    .line 866
    move/from16 v20, v4

    .line 867
    .line 868
    move-object/from16 v4, v42

    .line 869
    .line 870
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 871
    .line 872
    .line 873
    move-result v4

    .line 874
    move/from16 v22, v4

    .line 875
    .line 876
    move-object/from16 v4, v43

    .line 877
    .line 878
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 879
    .line 880
    .line 881
    move-result v4

    .line 882
    move/from16 v24, v4

    .line 883
    .line 884
    const-string v4, "next_schedule_time_override_generation"

    .line 885
    .line 886
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 887
    .line 888
    .line 889
    move-result v4

    .line 890
    move/from16 v25, v4

    .line 891
    .line 892
    const-string v4, "stop_reason"

    .line 893
    .line 894
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 895
    .line 896
    .line 897
    move-result v4

    .line 898
    move/from16 v26, v4

    .line 899
    .line 900
    const-string v4, "trace_tag"

    .line 901
    .line 902
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 903
    .line 904
    .line 905
    move-result v4

    .line 906
    move/from16 v27, v4

    .line 907
    .line 908
    const-string v4, "required_network_type"

    .line 909
    .line 910
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 911
    .line 912
    .line 913
    move-result v4

    .line 914
    move/from16 v28, v4

    .line 915
    .line 916
    const-string v4, "required_network_request"

    .line 917
    .line 918
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 919
    .line 920
    .line 921
    move-result v4

    .line 922
    move/from16 v29, v4

    .line 923
    .line 924
    const-string v4, "requires_charging"

    .line 925
    .line 926
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 927
    .line 928
    .line 929
    move-result v4

    .line 930
    move/from16 v30, v4

    .line 931
    .line 932
    const-string v4, "requires_device_idle"

    .line 933
    .line 934
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 935
    .line 936
    .line 937
    move-result v4

    .line 938
    move/from16 v31, v4

    .line 939
    .line 940
    const-string v4, "requires_battery_not_low"

    .line 941
    .line 942
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 943
    .line 944
    .line 945
    move-result v4

    .line 946
    move/from16 v32, v4

    .line 947
    .line 948
    const-string v4, "requires_storage_not_low"

    .line 949
    .line 950
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 951
    .line 952
    .line 953
    move-result v4

    .line 954
    move/from16 v33, v4

    .line 955
    .line 956
    const-string v4, "trigger_content_update_delay"

    .line 957
    .line 958
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 959
    .line 960
    .line 961
    move-result v4

    .line 962
    move/from16 v34, v4

    .line 963
    .line 964
    const-string v4, "trigger_max_content_delay"

    .line 965
    .line 966
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 967
    .line 968
    .line 969
    move-result v4

    .line 970
    move/from16 v35, v4

    .line 971
    .line 972
    const-string v4, "content_uri_triggers"

    .line 973
    .line 974
    invoke-static {v6, v4}, Labo;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 975
    .line 976
    .line 977
    move-result v4

    .line 978
    move/from16 v36, v4

    .line 979
    .line 980
    new-instance v4, Ljava/util/ArrayList;

    .line 981
    .line 982
    move/from16 v37, v0

    .line 983
    .line 984
    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    .line 985
    .line 986
    .line 987
    move-result v0

    .line 988
    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 989
    .line 990
    .line 991
    :goto_8
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    .line 992
    .line 993
    .line 994
    move-result v0

    .line 995
    if-eqz v0, :cond_e

    .line 996
    .line 997
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v59

    .line 1001
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 1002
    .line 1003
    .line 1004
    move-result v0

    .line 1005
    invoke-static {v0}, Lwn;->J(I)Laqg;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v60

    .line 1009
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v61

    .line 1013
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v62

    .line 1017
    invoke-interface {v6, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 1018
    .line 1019
    .line 1020
    move-result-object v0

    .line 1021
    invoke-static {v0}, Lapa;->a([B)Lapa;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v63

    .line 1025
    invoke-interface {v6, v12}, Landroid/database/Cursor;->getBlob(I)[B

    .line 1026
    .line 1027
    .line 1028
    move-result-object v0

    .line 1029
    invoke-static {v0}, Lapa;->a([B)Lapa;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v64

    .line 1033
    invoke-interface {v6, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 1034
    .line 1035
    .line 1036
    move-result-wide v65

    .line 1037
    invoke-interface {v6, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 1038
    .line 1039
    .line 1040
    move-result-wide v67

    .line 1041
    invoke-interface {v6, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 1042
    .line 1043
    .line 1044
    move-result-wide v69

    .line 1045
    invoke-interface {v6, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 1046
    .line 1047
    .line 1048
    move-result v72

    .line 1049
    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 1050
    .line 1051
    .line 1052
    move-result v0

    .line 1053
    invoke-static {v0}, Lwn;->G(I)Laor;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v73

    .line 1057
    invoke-interface {v6, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 1058
    .line 1059
    .line 1060
    move-result-wide v74

    .line 1061
    invoke-interface {v6, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 1062
    .line 1063
    .line 1064
    move-result-wide v76

    .line 1065
    move/from16 v0, v37

    .line 1066
    .line 1067
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 1068
    .line 1069
    .line 1070
    move-result-wide v78

    .line 1071
    move/from16 v37, v0

    .line 1072
    .line 1073
    move/from16 v0, v17

    .line 1074
    .line 1075
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 1076
    .line 1077
    .line 1078
    move-result-wide v80

    .line 1079
    move/from16 v17, v0

    .line 1080
    .line 1081
    move/from16 v0, v18

    .line 1082
    .line 1083
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1084
    .line 1085
    .line 1086
    move-result v18

    .line 1087
    if-eqz v18, :cond_8

    .line 1088
    .line 1089
    move/from16 v18, v0

    .line 1090
    .line 1091
    move/from16 v0, v19

    .line 1092
    .line 1093
    const/16 v82, 0x1

    .line 1094
    .line 1095
    goto :goto_9

    .line 1096
    :cond_8
    move/from16 v18, v0

    .line 1097
    .line 1098
    move/from16 v0, v19

    .line 1099
    .line 1100
    const/16 v82, 0x0

    .line 1101
    .line 1102
    :goto_9
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1103
    .line 1104
    .line 1105
    move-result v19

    .line 1106
    invoke-static/range {v19 .. v19}, Lwn;->I(I)Laqd;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v83

    .line 1110
    move/from16 v19, v0

    .line 1111
    .line 1112
    move/from16 v0, v20

    .line 1113
    .line 1114
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1115
    .line 1116
    .line 1117
    move-result v84

    .line 1118
    move/from16 v20, v0

    .line 1119
    .line 1120
    move/from16 v0, v22

    .line 1121
    .line 1122
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1123
    .line 1124
    .line 1125
    move-result v85

    .line 1126
    move/from16 v22, v0

    .line 1127
    .line 1128
    move/from16 v0, v24

    .line 1129
    .line 1130
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 1131
    .line 1132
    .line 1133
    move-result-wide v86

    .line 1134
    move/from16 v24, v0

    .line 1135
    .line 1136
    move/from16 v0, v25

    .line 1137
    .line 1138
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1139
    .line 1140
    .line 1141
    move-result v88

    .line 1142
    move/from16 v25, v0

    .line 1143
    .line 1144
    move/from16 v0, v26

    .line 1145
    .line 1146
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1147
    .line 1148
    .line 1149
    move-result v89

    .line 1150
    move/from16 v26, v0

    .line 1151
    .line 1152
    move/from16 v0, v27

    .line 1153
    .line 1154
    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 1155
    .line 1156
    .line 1157
    move-result v27

    .line 1158
    if-eqz v27, :cond_9

    .line 1159
    .line 1160
    const/16 v27, 0x0

    .line 1161
    .line 1162
    :goto_a
    move-object/from16 v90, v27

    .line 1163
    .line 1164
    move/from16 v27, v0

    .line 1165
    .line 1166
    move/from16 v0, v28

    .line 1167
    .line 1168
    goto :goto_b

    .line 1169
    :cond_9
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v27

    .line 1173
    goto :goto_a

    .line 1174
    :goto_b
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1175
    .line 1176
    .line 1177
    move-result v28

    .line 1178
    invoke-static/range {v28 .. v28}, Lwn;->H(I)Lapu;

    .line 1179
    .line 1180
    .line 1181
    move-result-object v40

    .line 1182
    move/from16 v28, v0

    .line 1183
    .line 1184
    move/from16 v0, v29

    .line 1185
    .line 1186
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 1187
    .line 1188
    .line 1189
    move-result-object v29

    .line 1190
    invoke-static/range {v29 .. v29}, Lwn;->K([B)Laxv;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v39

    .line 1194
    move/from16 v29, v0

    .line 1195
    .line 1196
    move/from16 v0, v30

    .line 1197
    .line 1198
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1199
    .line 1200
    .line 1201
    move-result v30

    .line 1202
    if-eqz v30, :cond_a

    .line 1203
    .line 1204
    move/from16 v30, v0

    .line 1205
    .line 1206
    move/from16 v0, v31

    .line 1207
    .line 1208
    const/16 v41, 0x1

    .line 1209
    .line 1210
    goto :goto_c

    .line 1211
    :cond_a
    move/from16 v30, v0

    .line 1212
    .line 1213
    move/from16 v0, v31

    .line 1214
    .line 1215
    const/16 v41, 0x0

    .line 1216
    .line 1217
    :goto_c
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1218
    .line 1219
    .line 1220
    move-result v31

    .line 1221
    if-eqz v31, :cond_b

    .line 1222
    .line 1223
    move/from16 v31, v0

    .line 1224
    .line 1225
    move/from16 v0, v32

    .line 1226
    .line 1227
    const/16 v42, 0x1

    .line 1228
    .line 1229
    goto :goto_d

    .line 1230
    :cond_b
    move/from16 v31, v0

    .line 1231
    .line 1232
    move/from16 v0, v32

    .line 1233
    .line 1234
    const/16 v42, 0x0

    .line 1235
    .line 1236
    :goto_d
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1237
    .line 1238
    .line 1239
    move-result v32

    .line 1240
    if-eqz v32, :cond_c

    .line 1241
    .line 1242
    move/from16 v32, v0

    .line 1243
    .line 1244
    move/from16 v0, v33

    .line 1245
    .line 1246
    const/16 v43, 0x1

    .line 1247
    .line 1248
    goto :goto_e

    .line 1249
    :cond_c
    move/from16 v32, v0

    .line 1250
    .line 1251
    move/from16 v0, v33

    .line 1252
    .line 1253
    const/16 v43, 0x0

    .line 1254
    .line 1255
    :goto_e
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 1256
    .line 1257
    .line 1258
    move-result v33

    .line 1259
    if-eqz v33, :cond_d

    .line 1260
    .line 1261
    move/from16 v33, v0

    .line 1262
    .line 1263
    move/from16 v0, v34

    .line 1264
    .line 1265
    const/16 v44, 0x1

    .line 1266
    .line 1267
    goto :goto_f

    .line 1268
    :cond_d
    move/from16 v33, v0

    .line 1269
    .line 1270
    move/from16 v0, v34

    .line 1271
    .line 1272
    const/16 v44, 0x0

    .line 1273
    .line 1274
    :goto_f
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 1275
    .line 1276
    .line 1277
    move-result-wide v45

    .line 1278
    move/from16 v34, v0

    .line 1279
    .line 1280
    move/from16 v0, v35

    .line 1281
    .line 1282
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 1283
    .line 1284
    .line 1285
    move-result-wide v47

    .line 1286
    move/from16 v35, v0

    .line 1287
    .line 1288
    move/from16 v0, v36

    .line 1289
    .line 1290
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 1291
    .line 1292
    .line 1293
    move-result-object v36

    .line 1294
    invoke-static/range {v36 .. v36}, Lwn;->L([B)Ljava/util/Set;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v49

    .line 1298
    new-instance v71, Laow;

    .line 1299
    .line 1300
    move-object/from16 v38, v71

    .line 1301
    .line 1302
    invoke-direct/range {v38 .. v49}, Laow;-><init>(Laxv;Lapu;ZZZZJJLjava/util/Set;)V

    .line 1303
    .line 1304
    .line 1305
    move/from16 v36, v0

    .line 1306
    .line 1307
    new-instance v0, Lawp;

    .line 1308
    .line 1309
    move-object/from16 v58, v0

    .line 1310
    .line 1311
    invoke-direct/range {v58 .. v90}, Lawp;-><init>(Ljava/lang/String;Laqg;Ljava/lang/String;Ljava/lang/String;Lapa;Lapa;JJJLaow;ILaor;JJJJZLaqd;IIJIILjava/lang/String;)V

    .line 1312
    .line 1313
    .line 1314
    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 1315
    .line 1316
    .line 1317
    goto/16 :goto_8

    .line 1318
    .line 1319
    :cond_e
    :try_start_6
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 1320
    .line 1321
    .line 1322
    invoke-virtual/range {v16 .. v16}, Lagx;->j()V

    .line 1323
    .line 1324
    .line 1325
    move-object/from16 v0, p0

    .line 1326
    .line 1327
    iget-object v0, v0, Laot;->h:Laaw;

    .line 1328
    .line 1329
    move-object/from16 v0, v23

    .line 1330
    .line 1331
    invoke-static {v0, v4}, Larm;->b(Lawq;Ljava/util/List;)V

    .line 1332
    .line 1333
    .line 1334
    move-object/from16 v1, v57

    .line 1335
    .line 1336
    invoke-interface {v4, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1337
    .line 1338
    .line 1339
    invoke-interface {v0}, Lawq;->k()Ljava/util/List;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v0

    .line 1343
    invoke-virtual/range {p1 .. p1}, Lagp;->s()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual/range {p1 .. p1}, Lagp;->q()V

    .line 1347
    .line 1348
    .line 1349
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1350
    .line 1351
    .line 1352
    move-result v1

    .line 1353
    if-lez v1, :cond_10

    .line 1354
    .line 1355
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1356
    .line 1357
    .line 1358
    move-result v1

    .line 1359
    new-array v1, v1, [Lawp;

    .line 1360
    .line 1361
    invoke-interface {v4, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v1

    .line 1365
    check-cast v1, [Lawp;

    .line 1366
    .line 1367
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v2

    .line 1371
    :cond_f
    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1372
    .line 1373
    .line 1374
    move-result v3

    .line 1375
    if-eqz v3, :cond_10

    .line 1376
    .line 1377
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v3

    .line 1381
    check-cast v3, Larj;

    .line 1382
    .line 1383
    invoke-interface {v3}, Larj;->d()Z

    .line 1384
    .line 1385
    .line 1386
    move-result v4

    .line 1387
    if-eqz v4, :cond_f

    .line 1388
    .line 1389
    invoke-interface {v3, v1}, Larj;->c([Lawp;)V

    .line 1390
    .line 1391
    .line 1392
    goto :goto_10

    .line 1393
    :cond_10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1394
    .line 1395
    .line 1396
    move-result v1

    .line 1397
    if-lez v1, :cond_12

    .line 1398
    .line 1399
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1400
    .line 1401
    .line 1402
    move-result v1

    .line 1403
    new-array v1, v1, [Lawp;

    .line 1404
    .line 1405
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v0

    .line 1409
    check-cast v0, [Lawp;

    .line 1410
    .line 1411
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v1

    .line 1415
    :cond_11
    :goto_11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1416
    .line 1417
    .line 1418
    move-result v2

    .line 1419
    if-eqz v2, :cond_12

    .line 1420
    .line 1421
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1422
    .line 1423
    .line 1424
    move-result-object v2

    .line 1425
    check-cast v2, Larj;

    .line 1426
    .line 1427
    invoke-interface {v2}, Larj;->d()Z

    .line 1428
    .line 1429
    .line 1430
    move-result v3

    .line 1431
    if-nez v3, :cond_11

    .line 1432
    .line 1433
    invoke-interface {v2, v0}, Larj;->c([Lawp;)V

    .line 1434
    .line 1435
    .line 1436
    goto :goto_11

    .line 1437
    :catchall_0
    move-exception v0

    .line 1438
    goto :goto_12

    .line 1439
    :catchall_1
    move-exception v0

    .line 1440
    move-object/from16 v16, v4

    .line 1441
    .line 1442
    :goto_12
    :try_start_7
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 1443
    .line 1444
    .line 1445
    invoke-virtual/range {v16 .. v16}, Lagx;->j()V

    .line 1446
    .line 1447
    .line 1448
    throw v0

    .line 1449
    :catchall_2
    move-exception v0

    .line 1450
    goto :goto_13

    .line 1451
    :catchall_3
    move-exception v0

    .line 1452
    move-object/from16 v22, v6

    .line 1453
    .line 1454
    :goto_13
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 1455
    .line 1456
    .line 1457
    invoke-virtual/range {v22 .. v22}, Lagx;->j()V

    .line 1458
    .line 1459
    .line 1460
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 1461
    :catchall_4
    move-exception v0

    .line 1462
    invoke-virtual/range {p1 .. p1}, Lagp;->q()V

    .line 1463
    .line 1464
    .line 1465
    throw v0

    .line 1466
    :cond_12
    :goto_14
    return-void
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
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
.end method

.method private static b(Lawq;Ljava/util/List;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lawp;

    .line 26
    .line 27
    iget-object v2, v2, Lawp;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {p0, v2, v0, v1}, Lawq;->l(Ljava/lang/String;J)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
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
