.class public final Lfdt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfdc;


# instance fields
.field private final a:Lfjp;

.field private final b:Lfhy;


# direct methods
.method public constructor <init>(Lfjp;Lfhy;)V
    .locals 1

    .line 1
    const-string v0, "systemRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sessionManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lfdt;->a:Lfjp;

    .line 15
    .line 16
    iput-object p2, p0, Lfdt;->b:Lfhy;

    .line 17
    .line 18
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


# virtual methods
.method public final e(Lewx;)Lewx;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "predictionUpdate"

    .line 6
    .line 7
    invoke-static {v1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lewd;->h:Llgq;

    .line 11
    .line 12
    iget-object v3, v1, Lewx;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Llgq;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_14

    .line 19
    .line 20
    iget-object v2, v1, Lewx;->a:Ljava/lang/String;

    .line 21
    .line 22
    const-string v3, "hotseat"

    .line 23
    .line 24
    invoke-static {v2, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x1

    .line 29
    if-eq v3, v2, :cond_0

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/16 v2, 0xa

    .line 34
    .line 35
    :goto_0
    iget-object v4, v0, Lfdt;->b:Lfhy;

    .line 36
    .line 37
    iget-object v5, v1, Lewx;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v4, v5}, Lfhy;->a(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    add-int/2addr v4, v2

    .line 44
    iget-object v0, v0, Lfdt;->a:Lfjp;

    .line 45
    .line 46
    iget-object v2, v1, Lewx;->b:Ljava/util/List;

    .line 47
    .line 48
    new-instance v5, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_2

    .line 62
    .line 63
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    instance-of v7, v6, Lewi;

    .line 68
    .line 69
    if-eqz v7, :cond_1

    .line 70
    .line 71
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    invoke-static {v5}, Lobr;->as(Ljava/lang/Iterable;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const-string v5, "echoAppTargets"

    .line 80
    .line 81
    invoke-static {v2, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 85
    .line 86
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v6, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    iget-object v7, v0, Lfjp;->c:Lhdy;

    .line 95
    .line 96
    invoke-interface {v7}, Lhdy;->f()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    check-cast v7, Lfjw;

    .line 101
    .line 102
    iget-boolean v7, v7, Lfjw;->f:Z

    .line 103
    .line 104
    if-eqz v7, :cond_3

    .line 105
    .line 106
    invoke-virtual {v0}, Lfjp;->b()Landroid/os/UserHandle;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    if-eqz v7, :cond_3

    .line 111
    .line 112
    iget-object v9, v0, Lfjp;->a:Landroid/os/UserManager;

    .line 113
    .line 114
    invoke-virtual {v9, v7}, Landroid/os/UserManager;->isQuietModeEnabled(Landroid/os/UserHandle;)Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_3

    .line 119
    .line 120
    move v7, v3

    .line 121
    goto :goto_2

    .line 122
    :cond_3
    const/4 v7, 0x0

    .line 123
    :goto_2
    new-instance v9, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-static {v2}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 130
    .line 131
    .line 132
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v10

    .line 136
    :goto_3
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v11

    .line 140
    if-eqz v11, :cond_4

    .line 141
    .line 142
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    check-cast v11, Lewi;

    .line 147
    .line 148
    iget v11, v11, Lewi;->d:I

    .line 149
    .line 150
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v11

    .line 154
    invoke-interface {v9, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_4
    invoke-static {v9}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    new-instance v10, Ljava/util/ArrayList;

    .line 163
    .line 164
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    :cond_5
    :goto_4
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v11

    .line 175
    if-eqz v11, :cond_6

    .line 176
    .line 177
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    check-cast v11, Ljava/lang/Number;

    .line 182
    .line 183
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 184
    .line 185
    .line 186
    move-result v11

    .line 187
    invoke-virtual {v0, v11}, Lfjp;->a(I)Landroid/os/UserHandle;

    .line 188
    .line 189
    .line 190
    move-result-object v11

    .line 191
    if-eqz v11, :cond_5

    .line 192
    .line 193
    invoke-interface {v10, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_6
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    :goto_5
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 202
    .line 203
    .line 204
    move-result v10

    .line 205
    const/4 v11, 0x0

    .line 206
    if-eqz v10, :cond_7

    .line 207
    .line 208
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    check-cast v10, Landroid/os/UserHandle;

    .line 213
    .line 214
    invoke-virtual {v10}, Landroid/os/UserHandle;->getIdentifier()I

    .line 215
    .line 216
    .line 217
    move-result v12

    .line 218
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    .line 220
    .line 221
    move-result-object v12

    .line 222
    iget-object v13, v0, Lfjp;->b:Landroid/content/pm/LauncherApps;

    .line 223
    .line 224
    invoke-virtual {v13, v11, v10}, Landroid/content/pm/LauncherApps;->getActivityList(Ljava/lang/String;Landroid/os/UserHandle;)Ljava/util/List;

    .line 225
    .line 226
    .line 227
    move-result-object v10

    .line 228
    invoke-interface {v5, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_7
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    :cond_8
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 237
    .line 238
    .line 239
    move-result v9

    .line 240
    if-eqz v9, :cond_13

    .line 241
    .line 242
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v9

    .line 246
    check-cast v9, Lewi;

    .line 247
    .line 248
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 249
    .line 250
    .line 251
    move-result v10

    .line 252
    if-lt v10, v4, :cond_9

    .line 253
    .line 254
    goto/16 :goto_b

    .line 255
    .line 256
    :cond_9
    iget v10, v9, Lewi;->d:I

    .line 257
    .line 258
    invoke-virtual {v0, v10}, Lfjp;->a(I)Landroid/os/UserHandle;

    .line 259
    .line 260
    .line 261
    move-result-object v10

    .line 262
    if-eqz v10, :cond_8

    .line 263
    .line 264
    iget-object v12, v0, Lfjp;->b:Landroid/content/pm/LauncherApps;

    .line 265
    .line 266
    iget-object v13, v9, Lewi;->b:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v12, v13, v10}, Landroid/content/pm/LauncherApps;->shouldHideFromSuggestions(Ljava/lang/String;Landroid/os/UserHandle;)Z

    .line 269
    .line 270
    .line 271
    move-result v10

    .line 272
    if-nez v10, :cond_8

    .line 273
    .line 274
    iget-object v10, v0, Lfjp;->c:Lhdy;

    .line 275
    .line 276
    invoke-interface {v10}, Lhdy;->f()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v10

    .line 280
    check-cast v10, Lfjw;

    .line 281
    .line 282
    iget-boolean v10, v10, Lfjw;->f:Z

    .line 283
    .line 284
    if-eqz v10, :cond_a

    .line 285
    .line 286
    invoke-virtual {v0}, Lfjp;->b()Landroid/os/UserHandle;

    .line 287
    .line 288
    .line 289
    move-result-object v10

    .line 290
    if-eqz v10, :cond_a

    .line 291
    .line 292
    iget v12, v9, Lewi;->d:I

    .line 293
    .line 294
    invoke-virtual {v10}, Landroid/os/UserHandle;->getIdentifier()I

    .line 295
    .line 296
    .line 297
    move-result v10

    .line 298
    if-ne v12, v10, :cond_a

    .line 299
    .line 300
    move v10, v3

    .line 301
    goto :goto_7

    .line 302
    :cond_a
    const/4 v10, 0x0

    .line 303
    :goto_7
    iget v12, v9, Lewi;->d:I

    .line 304
    .line 305
    invoke-virtual {v0, v12}, Lfjp;->e(I)Z

    .line 306
    .line 307
    .line 308
    move-result v12

    .line 309
    if-nez v12, :cond_b

    .line 310
    .line 311
    if-nez v10, :cond_b

    .line 312
    .line 313
    invoke-interface {v6, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    goto :goto_6

    .line 317
    :cond_b
    iget-object v12, v9, Lewi;->a:Levx;

    .line 318
    .line 319
    sget-object v13, Levx;->c:Levx;

    .line 320
    .line 321
    if-ne v12, v13, :cond_d

    .line 322
    .line 323
    iget-object v12, v9, Lewi;->b:Ljava/lang/String;

    .line 324
    .line 325
    iget v13, v9, Lewi;->d:I

    .line 326
    .line 327
    const/4 v14, 0x0

    .line 328
    invoke-virtual {v0, v12, v13, v14}, Lfjp;->c(Ljava/lang/String;IF)Lewi;

    .line 329
    .line 330
    .line 331
    move-result-object v12

    .line 332
    if-eqz v12, :cond_c

    .line 333
    .line 334
    iget-object v12, v12, Lewi;->c:Ljava/lang/String;

    .line 335
    .line 336
    if-nez v12, :cond_e

    .line 337
    .line 338
    :cond_c
    const-string v12, ""

    .line 339
    .line 340
    goto :goto_8

    .line 341
    :cond_d
    iget-object v12, v9, Lewi;->c:Ljava/lang/String;

    .line 342
    .line 343
    :cond_e
    :goto_8
    iget v13, v9, Lewi;->d:I

    .line 344
    .line 345
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 346
    .line 347
    .line 348
    move-result-object v13

    .line 349
    invoke-interface {v5, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v13

    .line 353
    check-cast v13, Ljava/util/List;

    .line 354
    .line 355
    if-eqz v13, :cond_8

    .line 356
    .line 357
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 358
    .line 359
    .line 360
    move-result-object v13

    .line 361
    :goto_9
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 362
    .line 363
    .line 364
    move-result v14

    .line 365
    if-eqz v14, :cond_10

    .line 366
    .line 367
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v14

    .line 371
    move-object v15, v14

    .line 372
    check-cast v15, Landroid/content/pm/LauncherActivityInfo;

    .line 373
    .line 374
    invoke-virtual {v15}, Landroid/content/pm/LauncherActivityInfo;->getComponentName()Landroid/content/ComponentName;

    .line 375
    .line 376
    .line 377
    move-result-object v16

    .line 378
    invoke-virtual/range {v16 .. v16}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    iget-object v8, v9, Lewi;->b:Ljava/lang/String;

    .line 383
    .line 384
    invoke-static {v3, v8}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v3

    .line 388
    if-eqz v3, :cond_f

    .line 389
    .line 390
    invoke-virtual {v15}, Landroid/content/pm/LauncherActivityInfo;->getComponentName()Landroid/content/ComponentName;

    .line 391
    .line 392
    .line 393
    move-result-object v3

    .line 394
    invoke-virtual {v3}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v3

    .line 398
    invoke-static {v3, v12}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result v3

    .line 402
    if-eqz v3, :cond_f

    .line 403
    .line 404
    goto :goto_a

    .line 405
    :cond_f
    const/4 v3, 0x1

    .line 406
    goto :goto_9

    .line 407
    :cond_10
    move-object v14, v11

    .line 408
    :goto_a
    check-cast v14, Landroid/content/pm/LauncherActivityInfo;

    .line 409
    .line 410
    if-eqz v14, :cond_12

    .line 411
    .line 412
    invoke-virtual {v14}, Landroid/content/pm/LauncherActivityInfo;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    iget v3, v3, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 417
    .line 418
    const/high16 v8, 0x40000000    # 2.0f

    .line 419
    .line 420
    and-int/2addr v3, v8

    .line 421
    if-nez v3, :cond_12

    .line 422
    .line 423
    if-eqz v10, :cond_11

    .line 424
    .line 425
    if-nez v7, :cond_12

    .line 426
    .line 427
    :cond_11
    invoke-interface {v6, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    :cond_12
    const/4 v3, 0x1

    .line 431
    goto/16 :goto_6

    .line 432
    .line 433
    :cond_13
    :goto_b
    iget-object v0, v1, Lewx;->b:Ljava/util/List;

    .line 434
    .line 435
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 436
    .line 437
    .line 438
    iget-object v0, v1, Lewx;->b:Ljava/util/List;

    .line 439
    .line 440
    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 441
    .line 442
    .line 443
    :cond_14
    return-object v1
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
