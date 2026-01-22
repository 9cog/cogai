.class final Leug;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "SELECT * FROM echo_notification_event ORDER BY trigger_time asc; "

    .line 2
    .line 3
    iput-object v0, p0, Leug;->a:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 42

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lbdx;

    .line 4
    .line 5
    const-string v1, "_connection"

    .line 6
    .line 7
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v1, v1, Leug;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :try_start_0
    const-string v0, "echo_notification_event_id"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const-string v2, "trigger_time"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const-string v3, "metrics_event_type"

    .line 31
    .line 32
    invoke-static {v1, v3}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const-string v4, "importance"

    .line 37
    .line 38
    invoke-static {v1, v4}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const-string v5, "reason"

    .line 43
    .line 44
    invoke-static {v1, v5}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const-string v6, "conversation_shortcut_id"

    .line 49
    .line 50
    invoke-static {v1, v6}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    const-string v7, "echo_app_target_id"

    .line 55
    .line 56
    invoke-static {v1, v7}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    const-string v8, "package_name"

    .line 61
    .line 62
    invoke-static {v1, v8}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    const-string v9, "class_name"

    .line 67
    .line 68
    invoke-static {v1, v9}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    const-string v10, "user_id"

    .line 73
    .line 74
    invoke-static {v1, v10}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    const-string v11, "app_target_type"

    .line 79
    .line 80
    invoke-static {v1, v11}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    const-string v12, "shortcut_metadata_id"

    .line 85
    .line 86
    invoke-static {v1, v12}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    const-string v13, "shortcut_id"

    .line 91
    .line 92
    invoke-static {v1, v13}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    const-string v14, "component_name"

    .line 97
    .line 98
    invoke-static {v1, v14}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result v14

    .line 102
    const-string v15, "short_label"

    .line 103
    .line 104
    invoke-static {v1, v15}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v15

    .line 108
    move/from16 p0, v15

    .line 109
    .line 110
    new-instance v15, Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 113
    .line 114
    .line 115
    :goto_0
    invoke-interface {v1}, Lajk;->m()Z

    .line 116
    .line 117
    .line 118
    move-result v16

    .line 119
    if-eqz v16, :cond_7

    .line 120
    .line 121
    invoke-interface {v1, v0}, Lajk;->l(I)Z

    .line 122
    .line 123
    .line 124
    move-result v16

    .line 125
    const/16 v17, 0x0

    .line 126
    .line 127
    if-eqz v16, :cond_0

    .line 128
    .line 129
    move/from16 p1, v14

    .line 130
    .line 131
    move-object/from16 v16, v15

    .line 132
    .line 133
    move-object/from16 v19, v17

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_0
    move/from16 p1, v14

    .line 137
    .line 138
    move-object/from16 v16, v15

    .line 139
    .line 140
    invoke-interface {v1, v0}, Lajk;->c(I)J

    .line 141
    .line 142
    .line 143
    move-result-wide v14

    .line 144
    long-to-int v14, v14

    .line 145
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v14

    .line 149
    move-object/from16 v19, v14

    .line 150
    .line 151
    :goto_1
    invoke-interface {v1, v2}, Lajk;->c(I)J

    .line 152
    .line 153
    .line 154
    move-result-wide v21

    .line 155
    invoke-interface {v1, v3}, Lajk;->c(I)J

    .line 156
    .line 157
    .line 158
    move-result-wide v14

    .line 159
    long-to-int v14, v14

    .line 160
    move v15, v2

    .line 161
    move/from16 v27, v3

    .line 162
    .line 163
    invoke-interface {v1, v4}, Lajk;->c(I)J

    .line 164
    .line 165
    .line 166
    move-result-wide v2

    .line 167
    long-to-int v2, v2

    .line 168
    move/from16 v28, v4

    .line 169
    .line 170
    invoke-interface {v1, v5}, Lajk;->c(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v3

    .line 174
    long-to-int v3, v3

    .line 175
    invoke-interface {v1, v6}, Lajk;->l(I)Z

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    if-eqz v4, :cond_1

    .line 180
    .line 181
    move-object/from16 v26, v17

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_1
    invoke-interface {v1, v6}, Lajk;->e(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    move-object/from16 v26, v4

    .line 189
    .line 190
    :goto_2
    invoke-interface {v1, v7}, Lajk;->l(I)Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-eqz v4, :cond_2

    .line 195
    .line 196
    move/from16 v29, v5

    .line 197
    .line 198
    move-object/from16 v31, v17

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_2
    move/from16 v29, v5

    .line 202
    .line 203
    invoke-interface {v1, v7}, Lajk;->c(I)J

    .line 204
    .line 205
    .line 206
    move-result-wide v4

    .line 207
    long-to-int v4, v4

    .line 208
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    move-object/from16 v31, v4

    .line 213
    .line 214
    :goto_3
    invoke-interface {v1, v8}, Lajk;->e(I)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v32

    .line 218
    invoke-interface {v1, v9}, Lajk;->e(I)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v33

    .line 222
    invoke-interface {v1, v10}, Lajk;->c(I)J

    .line 223
    .line 224
    .line 225
    move-result-wide v4

    .line 226
    long-to-int v4, v4

    .line 227
    move/from16 v37, v6

    .line 228
    .line 229
    invoke-interface {v1, v11}, Lajk;->c(I)J

    .line 230
    .line 231
    .line 232
    move-result-wide v5

    .line 233
    long-to-int v5, v5

    .line 234
    invoke-interface {v1, v12}, Lajk;->l(I)Z

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    if-eqz v6, :cond_3

    .line 239
    .line 240
    move/from16 v38, v7

    .line 241
    .line 242
    move-object/from16 v6, v17

    .line 243
    .line 244
    goto :goto_4

    .line 245
    :cond_3
    move/from16 v38, v7

    .line 246
    .line 247
    invoke-interface {v1, v12}, Lajk;->c(I)J

    .line 248
    .line 249
    .line 250
    move-result-wide v6

    .line 251
    long-to-int v6, v6

    .line 252
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    :goto_4
    invoke-interface {v1, v13}, Lajk;->l(I)Z

    .line 257
    .line 258
    .line 259
    move-result v7

    .line 260
    if-eqz v7, :cond_4

    .line 261
    .line 262
    move-object/from16 v7, v17

    .line 263
    .line 264
    :goto_5
    move/from16 v41, v0

    .line 265
    .line 266
    move/from16 v0, p1

    .line 267
    .line 268
    move/from16 p1, v41

    .line 269
    .line 270
    goto :goto_6

    .line 271
    :cond_4
    invoke-interface {v1, v13}, Lajk;->e(I)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    goto :goto_5

    .line 276
    :goto_6
    invoke-interface {v1, v0}, Lajk;->l(I)Z

    .line 277
    .line 278
    .line 279
    move-result v18

    .line 280
    if-eqz v18, :cond_5

    .line 281
    .line 282
    move/from16 v39, v0

    .line 283
    .line 284
    move-object/from16 v0, v17

    .line 285
    .line 286
    :goto_7
    move/from16 v41, v8

    .line 287
    .line 288
    move/from16 v8, p0

    .line 289
    .line 290
    move/from16 p0, v41

    .line 291
    .line 292
    goto :goto_8

    .line 293
    :cond_5
    invoke-interface {v1, v0}, Lajk;->e(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v18

    .line 297
    move/from16 v39, v0

    .line 298
    .line 299
    move-object/from16 v0, v18

    .line 300
    .line 301
    goto :goto_7

    .line 302
    :goto_8
    invoke-interface {v1, v8}, Lajk;->l(I)Z

    .line 303
    .line 304
    .line 305
    move-result v18

    .line 306
    if-eqz v18, :cond_6

    .line 307
    .line 308
    :goto_9
    move/from16 v40, v8

    .line 309
    .line 310
    move-object/from16 v8, v17

    .line 311
    .line 312
    move/from16 v17, v9

    .line 313
    .line 314
    goto :goto_a

    .line 315
    :cond_6
    invoke-interface {v1, v8}, Lajk;->e(I)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v17

    .line 319
    goto :goto_9

    .line 320
    :goto_a
    new-instance v9, Levf;

    .line 321
    .line 322
    invoke-direct {v9, v6, v7, v0, v8}, Levf;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    new-instance v20, Lete;

    .line 326
    .line 327
    move-object/from16 v30, v20

    .line 328
    .line 329
    move/from16 v34, v4

    .line 330
    .line 331
    move-object/from16 v35, v9

    .line 332
    .line 333
    move/from16 v36, v5

    .line 334
    .line 335
    invoke-direct/range {v30 .. v36}, Lete;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILevf;I)V

    .line 336
    .line 337
    .line 338
    new-instance v0, Leuk;

    .line 339
    .line 340
    move-object/from16 v18, v0

    .line 341
    .line 342
    move/from16 v23, v14

    .line 343
    .line 344
    move/from16 v24, v2

    .line 345
    .line 346
    move/from16 v25, v3

    .line 347
    .line 348
    invoke-direct/range {v18 .. v26}, Leuk;-><init>(Ljava/lang/Integer;Lete;JIIILjava/lang/String;)V

    .line 349
    .line 350
    .line 351
    move-object/from16 v2, v16

    .line 352
    .line 353
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 354
    .line 355
    .line 356
    move/from16 v8, p0

    .line 357
    .line 358
    move/from16 v0, p1

    .line 359
    .line 360
    move/from16 v9, v17

    .line 361
    .line 362
    move/from16 v3, v27

    .line 363
    .line 364
    move/from16 v4, v28

    .line 365
    .line 366
    move/from16 v5, v29

    .line 367
    .line 368
    move/from16 v6, v37

    .line 369
    .line 370
    move/from16 v7, v38

    .line 371
    .line 372
    move/from16 v14, v39

    .line 373
    .line 374
    move/from16 p0, v40

    .line 375
    .line 376
    move/from16 v41, v15

    .line 377
    .line 378
    move-object v15, v2

    .line 379
    move/from16 v2, v41

    .line 380
    .line 381
    goto/16 :goto_0

    .line 382
    .line 383
    :cond_7
    move-object v2, v15

    .line 384
    invoke-interface {v1}, Lajk;->j()V

    .line 385
    .line 386
    .line 387
    return-object v2

    .line 388
    :catchall_0
    move-exception v0

    .line 389
    invoke-interface {v1}, Lajk;->j()V

    .line 390
    .line 391
    .line 392
    throw v0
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
