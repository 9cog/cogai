.class public final Lova;
.super Ljava/lang/Object;
.source "PG"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Loym;->a:Loym;

    .line 2
    .line 3
    const-string v0, "\"\\"

    .line 4
    .line 5
    invoke-static {v0}, Lobr;->bt(Ljava/lang/String;)Loym;

    .line 6
    .line 7
    .line 8
    const-string v0, "\t ,="

    .line 9
    .line 10
    invoke-static {v0}, Lobr;->bt(Ljava/lang/String;)Loym;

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

.method public static final a(Losz;Lotj;Loth;)V
    .locals 43

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const-string v1, "headers"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v2, Losz;->a:Losz;

    .line 9
    .line 10
    move-object/from16 v3, p0

    .line 11
    .line 12
    if-ne v3, v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_27

    .line 15
    .line 16
    :cond_0
    sget-object v2, Losx;->a:Ljava/util/regex/Pattern;

    .line 17
    .line 18
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual/range {p2 .. p2}, Loth;->a()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v3, 0x0

    .line 26
    move v4, v3

    .line 27
    const/4 v5, 0x0

    .line 28
    :goto_0
    const/4 v6, 0x2

    .line 29
    if-ge v4, v1, :cond_3

    .line 30
    .line 31
    invoke-virtual {v0, v4}, Loth;->c(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    const-string v8, "Set-Cookie"

    .line 36
    .line 37
    invoke-static {v8, v7}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_2

    .line 42
    .line 43
    if-nez v5, :cond_1

    .line 44
    .line 45
    new-instance v5, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-virtual {v0, v4}, Loth;->d(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    if-eqz v5, :cond_4

    .line 61
    .line 62
    invoke-static {v5}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    sget-object v0, Lodc;->a:Lodc;

    .line 71
    .line 72
    :goto_1
    move-object v1, v0

    .line 73
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    move v5, v3

    .line 78
    const/4 v7, 0x0

    .line 79
    :goto_2
    if-ge v5, v4, :cond_4d

    .line 80
    .line 81
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    move-object v8, v0

    .line 86
    check-cast v8, Ljava/lang/String;

    .line 87
    .line 88
    const-string v0, "setCookie"

    .line 89
    .line 90
    invoke-static {v8, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 94
    .line 95
    .line 96
    move-result-wide v9

    .line 97
    invoke-static {v8, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    const/16 v11, 0x3b

    .line 101
    .line 102
    const/4 v12, 0x6

    .line 103
    invoke-static {v8, v11, v3, v12}, Loty;->C(Ljava/lang/String;CII)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    const/16 v13, 0x3d

    .line 108
    .line 109
    invoke-static {v8, v13, v0, v6}, Loty;->C(Ljava/lang/String;CII)I

    .line 110
    .line 111
    .line 112
    move-result v14

    .line 113
    if-ne v14, v0, :cond_5

    .line 114
    .line 115
    :goto_3
    move-object/from16 v41, v1

    .line 116
    .line 117
    move v8, v3

    .line 118
    move/from16 v37, v4

    .line 119
    .line 120
    const/4 v0, 0x0

    .line 121
    move-object/from16 v1, p1

    .line 122
    .line 123
    goto/16 :goto_24

    .line 124
    .line 125
    :cond_5
    invoke-static {v8, v3, v14}, Loty;->m(Ljava/lang/String;II)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v16

    .line 129
    invoke-interface/range {v16 .. v16}, Ljava/lang/CharSequence;->length()I

    .line 130
    .line 131
    .line 132
    move-result v15

    .line 133
    if-nez v15, :cond_6

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_6
    invoke-static/range {v16 .. v16}, Loty;->c(Ljava/lang/String;)I

    .line 137
    .line 138
    .line 139
    move-result v15

    .line 140
    const/4 v2, -0x1

    .line 141
    if-eq v15, v2, :cond_7

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_7
    add-int/lit8 v14, v14, 0x1

    .line 145
    .line 146
    invoke-static {v8, v14, v0}, Loty;->m(Ljava/lang/String;II)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v17

    .line 150
    invoke-static/range {v17 .. v17}, Loty;->c(Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v14

    .line 154
    if-eq v14, v2, :cond_8

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_8
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 158
    .line 159
    .line 160
    move-result v14

    .line 161
    add-int/lit8 v0, v0, 0x1

    .line 162
    .line 163
    const-wide/16 v18, -0x1

    .line 164
    .line 165
    const-wide v20, 0xe677d21fdbffL

    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    const/4 v15, 0x1

    .line 171
    move/from16 v22, v3

    .line 172
    .line 173
    move/from16 v23, v22

    .line 174
    .line 175
    move/from16 v24, v23

    .line 176
    .line 177
    move/from16 v25, v15

    .line 178
    .line 179
    move-wide/from16 v26, v18

    .line 180
    .line 181
    move-wide/from16 v28, v20

    .line 182
    .line 183
    const/16 v30, 0x0

    .line 184
    .line 185
    const/16 v31, 0x0

    .line 186
    .line 187
    :goto_4
    const-wide v32, 0x7fffffffffffffffL

    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    const-string v12, "."

    .line 193
    .line 194
    const-wide/high16 v34, -0x8000000000000000L

    .line 195
    .line 196
    if-ge v0, v14, :cond_26

    .line 197
    .line 198
    invoke-static {v8, v11, v0, v14}, Loty;->a(Ljava/lang/String;CII)I

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    invoke-static {v8, v13, v0, v6}, Loty;->a(Ljava/lang/String;CII)I

    .line 203
    .line 204
    .line 205
    move-result v11

    .line 206
    invoke-static {v8, v0, v11}, Loty;->m(Ljava/lang/String;II)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-ge v11, v6, :cond_9

    .line 211
    .line 212
    add-int/lit8 v11, v11, 0x1

    .line 213
    .line 214
    invoke-static {v8, v11, v6}, Loty;->m(Ljava/lang/String;II)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    goto :goto_5

    .line 219
    :cond_9
    const-string v11, ""

    .line 220
    .line 221
    :goto_5
    const-string v13, "expires"

    .line 222
    .line 223
    invoke-static {v0, v13}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 224
    .line 225
    .line 226
    move-result v13

    .line 227
    const-string v2, "Failed requirement."

    .line 228
    .line 229
    if-eqz v13, :cond_1b

    .line 230
    .line 231
    :try_start_0
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    invoke-static {v11, v3, v0, v3}, Lokl;->q(Ljava/lang/String;IIZ)I

    .line 236
    .line 237
    .line 238
    move-result v12

    .line 239
    sget-object v13, Losx;->d:Ljava/util/regex/Pattern;

    .line 240
    .line 241
    invoke-virtual {v13, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 242
    .line 243
    .line 244
    move-result-object v13
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 245
    const/4 v3, -0x1

    .line 246
    const/16 v36, -0x1

    .line 247
    .line 248
    const/16 v37, -0x1

    .line 249
    .line 250
    const/16 v38, -0x1

    .line 251
    .line 252
    const/16 v39, -0x1

    .line 253
    .line 254
    const/16 v40, -0x1

    .line 255
    .line 256
    :goto_6
    if-ge v12, v0, :cond_12

    .line 257
    .line 258
    move-object/from16 v41, v1

    .line 259
    .line 260
    add-int/lit8 v1, v12, 0x1

    .line 261
    .line 262
    :try_start_1
    invoke-static {v11, v1, v0, v15}, Lokl;->q(Ljava/lang/String;IIZ)I

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    invoke-virtual {v13, v12, v1}, Ljava/util/regex/Matcher;->region(II)Ljava/util/regex/Matcher;
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_2

    .line 267
    .line 268
    .line 269
    const-string v12, "group(...)"

    .line 270
    .line 271
    const/4 v15, -0x1

    .line 272
    if-ne v3, v15, :cond_b

    .line 273
    .line 274
    :try_start_2
    sget-object v3, Losx;->d:Ljava/util/regex/Pattern;

    .line 275
    .line 276
    invoke-virtual {v13, v3}, Ljava/util/regex/Matcher;->usePattern(Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->matches()Z

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    if-eqz v3, :cond_a

    .line 285
    .line 286
    const/4 v3, 0x1

    .line 287
    invoke-virtual {v13, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v15

    .line 291
    invoke-static {v15, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    invoke-static {v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    move-result v3
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 298
    move/from16 v32, v3

    .line 299
    .line 300
    const/4 v15, 0x2

    .line 301
    :try_start_3
    invoke-virtual {v13, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v3
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_0

    .line 305
    :try_start_4
    invoke-static {v3, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 309
    .line 310
    .line 311
    move-result v3

    .line 312
    const/4 v15, 0x3

    .line 313
    invoke-virtual {v13, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v15

    .line 317
    invoke-static {v15, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-static {v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 321
    .line 322
    .line 323
    move-result v12

    .line 324
    move/from16 v39, v3

    .line 325
    .line 326
    move/from16 v40, v12

    .line 327
    .line 328
    move/from16 v3, v32

    .line 329
    .line 330
    move/from16 v15, v38

    .line 331
    .line 332
    move-object/from16 v38, v8

    .line 333
    .line 334
    goto :goto_8

    .line 335
    :catch_0
    move/from16 v37, v4

    .line 336
    .line 337
    move-object/from16 v38, v8

    .line 338
    .line 339
    move v4, v15

    .line 340
    goto/16 :goto_10

    .line 341
    .line 342
    :cond_a
    move/from16 v15, v38

    .line 343
    .line 344
    const/4 v3, -0x1

    .line 345
    const/16 v32, -0x1

    .line 346
    .line 347
    goto :goto_7

    .line 348
    :cond_b
    move/from16 v32, v3

    .line 349
    .line 350
    move v3, v15

    .line 351
    move/from16 v15, v38

    .line 352
    .line 353
    :goto_7
    if-ne v15, v3, :cond_d

    .line 354
    .line 355
    sget-object v3, Losx;->c:Ljava/util/regex/Pattern;

    .line 356
    .line 357
    invoke-virtual {v13, v3}, Ljava/util/regex/Matcher;->usePattern(Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->matches()Z

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-eqz v3, :cond_c

    .line 366
    .line 367
    const/4 v3, 0x1

    .line 368
    invoke-virtual {v13, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v15

    .line 372
    invoke-static {v15, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    invoke-static {v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 376
    .line 377
    .line 378
    move-result v3
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_2

    .line 379
    move v15, v3

    .line 380
    move-object/from16 v38, v8

    .line 381
    .line 382
    move/from16 v3, v32

    .line 383
    .line 384
    :goto_8
    move/from16 v42, v37

    .line 385
    .line 386
    move/from16 v37, v4

    .line 387
    .line 388
    move/from16 v4, v42

    .line 389
    .line 390
    goto/16 :goto_d

    .line 391
    .line 392
    :cond_c
    move/from16 v3, v37

    .line 393
    .line 394
    const/4 v15, -0x1

    .line 395
    move/from16 v37, v4

    .line 396
    .line 397
    const/4 v4, -0x1

    .line 398
    goto :goto_9

    .line 399
    :cond_d
    move/from16 v42, v4

    .line 400
    .line 401
    move v4, v3

    .line 402
    move/from16 v3, v37

    .line 403
    .line 404
    move/from16 v37, v42

    .line 405
    .line 406
    :goto_9
    if-ne v3, v4, :cond_f

    .line 407
    .line 408
    :try_start_5
    sget-object v3, Losx;->b:Ljava/util/regex/Pattern;

    .line 409
    .line 410
    invoke-virtual {v13, v3}, Ljava/util/regex/Matcher;->usePattern(Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->matches()Z

    .line 415
    .line 416
    .line 417
    move-result v3

    .line 418
    if-eqz v3, :cond_e

    .line 419
    .line 420
    const/4 v3, 0x1

    .line 421
    invoke-virtual {v13, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    invoke-static {v4, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 429
    .line 430
    const-string v12, "US"

    .line 431
    .line 432
    invoke-static {v3, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v4, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    const-string v4, "toLowerCase(...)"

    .line 440
    .line 441
    invoke-static {v3, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    sget-object v4, Losx;->b:Ljava/util/regex/Pattern;

    .line 445
    .line 446
    invoke-virtual {v4}, Ljava/util/regex/Pattern;->pattern()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v4

    .line 450
    const-string v12, "pattern(...)"

    .line 451
    .line 452
    invoke-static {v4, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/IllegalArgumentException; {:try_start_5 .. :try_end_5} :catch_3

    .line 453
    .line 454
    .line 455
    move-object/from16 v38, v8

    .line 456
    .line 457
    const/4 v8, 0x0

    .line 458
    const/4 v12, 0x6

    .line 459
    :try_start_6
    invoke-static {v4, v3, v8, v12}, Logy;->F(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 460
    .line 461
    .line 462
    move-result v3

    .line 463
    div-int/lit8 v3, v3, 0x4

    .line 464
    .line 465
    goto :goto_c

    .line 466
    :cond_e
    move-object/from16 v38, v8

    .line 467
    .line 468
    move/from16 v4, v36

    .line 469
    .line 470
    const/4 v3, -0x1

    .line 471
    const/4 v8, -0x1

    .line 472
    goto :goto_a

    .line 473
    :cond_f
    move-object/from16 v38, v8

    .line 474
    .line 475
    move v8, v4

    .line 476
    move/from16 v4, v36

    .line 477
    .line 478
    :goto_a
    if-ne v4, v8, :cond_11

    .line 479
    .line 480
    sget-object v4, Losx;->a:Ljava/util/regex/Pattern;

    .line 481
    .line 482
    invoke-virtual {v13, v4}, Ljava/util/regex/Matcher;->usePattern(Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 487
    .line 488
    .line 489
    move-result v4

    .line 490
    if-eqz v4, :cond_10

    .line 491
    .line 492
    const/4 v4, 0x1

    .line 493
    invoke-virtual {v13, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v8

    .line 497
    invoke-static {v8, v12}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 501
    .line 502
    .line 503
    move-result v4

    .line 504
    goto :goto_b

    .line 505
    :cond_10
    move v4, v3

    .line 506
    move/from16 v3, v32

    .line 507
    .line 508
    const/16 v36, -0x1

    .line 509
    .line 510
    goto :goto_d

    .line 511
    :cond_11
    :goto_b
    move/from16 v36, v4

    .line 512
    .line 513
    :goto_c
    move v4, v3

    .line 514
    move/from16 v3, v32

    .line 515
    .line 516
    :goto_d
    add-int/lit8 v1, v1, 0x1

    .line 517
    .line 518
    const/4 v8, 0x0

    .line 519
    invoke-static {v11, v1, v0, v8}, Lokl;->q(Ljava/lang/String;IIZ)I

    .line 520
    .line 521
    .line 522
    move-result v12

    .line 523
    move-object/from16 v8, v38

    .line 524
    .line 525
    move-object/from16 v1, v41

    .line 526
    .line 527
    move/from16 v38, v15

    .line 528
    .line 529
    const/4 v15, 0x1

    .line 530
    move/from16 v42, v37

    .line 531
    .line 532
    move/from16 v37, v4

    .line 533
    .line 534
    move/from16 v4, v42

    .line 535
    .line 536
    goto/16 :goto_6

    .line 537
    .line 538
    :cond_12
    move-object/from16 v41, v1

    .line 539
    .line 540
    move/from16 v0, v37

    .line 541
    .line 542
    move/from16 v15, v38

    .line 543
    .line 544
    move/from16 v37, v4

    .line 545
    .line 546
    move-object/from16 v38, v8

    .line 547
    .line 548
    move/from16 v4, v36

    .line 549
    .line 550
    const/16 v1, 0x46

    .line 551
    .line 552
    if-lt v4, v1, :cond_13

    .line 553
    .line 554
    const/16 v8, 0x64

    .line 555
    .line 556
    if-ge v4, v8, :cond_13

    .line 557
    .line 558
    add-int/lit16 v4, v4, 0x76c

    .line 559
    .line 560
    :cond_13
    if-ltz v4, :cond_14

    .line 561
    .line 562
    if-ge v4, v1, :cond_14

    .line 563
    .line 564
    add-int/lit16 v4, v4, 0x7d0

    .line 565
    .line 566
    :cond_14
    const/16 v1, 0x641

    .line 567
    .line 568
    if-lt v4, v1, :cond_1a

    .line 569
    .line 570
    const/4 v1, -0x1

    .line 571
    if-eq v0, v1, :cond_19

    .line 572
    .line 573
    if-lez v15, :cond_18

    .line 574
    .line 575
    const/16 v1, 0x20

    .line 576
    .line 577
    if-ge v15, v1, :cond_18

    .line 578
    .line 579
    if-ltz v3, :cond_17

    .line 580
    .line 581
    const/16 v1, 0x18

    .line 582
    .line 583
    if-ge v3, v1, :cond_17

    .line 584
    .line 585
    move/from16 v1, v39

    .line 586
    .line 587
    if-ltz v1, :cond_16

    .line 588
    .line 589
    const/16 v8, 0x3c

    .line 590
    .line 591
    if-ge v1, v8, :cond_16

    .line 592
    .line 593
    move/from16 v11, v40

    .line 594
    .line 595
    if-ltz v11, :cond_15

    .line 596
    .line 597
    if-ge v11, v8, :cond_15

    .line 598
    .line 599
    new-instance v2, Ljava/util/GregorianCalendar;

    .line 600
    .line 601
    sget-object v8, Loty;->d:Ljava/util/TimeZone;

    .line 602
    .line 603
    invoke-direct {v2, v8}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;)V

    .line 604
    .line 605
    .line 606
    const/4 v8, 0x0

    .line 607
    invoke-virtual {v2, v8}, Ljava/util/GregorianCalendar;->setLenient(Z)V

    .line 608
    .line 609
    .line 610
    const/4 v8, 0x1

    .line 611
    invoke-virtual {v2, v8, v4}, Ljava/util/GregorianCalendar;->set(II)V
    :try_end_6
    .catch Ljava/lang/IllegalArgumentException; {:try_start_6 .. :try_end_6} :catch_4

    .line 612
    .line 613
    .line 614
    add-int/lit8 v0, v0, -0x1

    .line 615
    .line 616
    const/4 v4, 0x2

    .line 617
    :try_start_7
    invoke-virtual {v2, v4, v0}, Ljava/util/GregorianCalendar;->set(II)V

    .line 618
    .line 619
    .line 620
    const/4 v0, 0x5

    .line 621
    invoke-virtual {v2, v0, v15}, Ljava/util/GregorianCalendar;->set(II)V

    .line 622
    .line 623
    .line 624
    const/16 v0, 0xb

    .line 625
    .line 626
    invoke-virtual {v2, v0, v3}, Ljava/util/GregorianCalendar;->set(II)V

    .line 627
    .line 628
    .line 629
    const/16 v0, 0xc

    .line 630
    .line 631
    invoke-virtual {v2, v0, v1}, Ljava/util/GregorianCalendar;->set(II)V

    .line 632
    .line 633
    .line 634
    const/16 v0, 0xd

    .line 635
    .line 636
    invoke-virtual {v2, v0, v11}, Ljava/util/GregorianCalendar;->set(II)V

    .line 637
    .line 638
    .line 639
    const/16 v0, 0xe

    .line 640
    .line 641
    const/4 v1, 0x0

    .line 642
    invoke-virtual {v2, v0, v1}, Ljava/util/GregorianCalendar;->set(II)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v2}, Ljava/util/GregorianCalendar;->getTimeInMillis()J

    .line 646
    .line 647
    .line 648
    move-result-wide v28

    .line 649
    goto/16 :goto_f

    .line 650
    .line 651
    :cond_15
    const/4 v4, 0x2

    .line 652
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 653
    .line 654
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 655
    .line 656
    .line 657
    throw v0

    .line 658
    :cond_16
    const/4 v4, 0x2

    .line 659
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 660
    .line 661
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    throw v0

    .line 665
    :cond_17
    const/4 v4, 0x2

    .line 666
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 667
    .line 668
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    throw v0

    .line 672
    :cond_18
    const/4 v4, 0x2

    .line 673
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 674
    .line 675
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 676
    .line 677
    .line 678
    throw v0

    .line 679
    :cond_19
    const/4 v4, 0x2

    .line 680
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 681
    .line 682
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 683
    .line 684
    .line 685
    throw v0

    .line 686
    :cond_1a
    const/4 v4, 0x2

    .line 687
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 688
    .line 689
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    throw v0
    :try_end_7
    .catch Ljava/lang/IllegalArgumentException; {:try_start_7 .. :try_end_7} :catch_6

    .line 693
    :catch_1
    move-object/from16 v41, v1

    .line 694
    .line 695
    :catch_2
    move/from16 v37, v4

    .line 696
    .line 697
    :catch_3
    move-object/from16 v38, v8

    .line 698
    .line 699
    :catch_4
    const/4 v4, 0x2

    .line 700
    goto/16 :goto_10

    .line 701
    .line 702
    :cond_1b
    move-object/from16 v41, v1

    .line 703
    .line 704
    move/from16 v37, v4

    .line 705
    .line 706
    move-object/from16 v38, v8

    .line 707
    .line 708
    const/4 v4, 0x2

    .line 709
    const-string v1, "max-age"

    .line 710
    .line 711
    invoke-static {v0, v1}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 712
    .line 713
    .line 714
    move-result v1

    .line 715
    if-eqz v1, :cond_1f

    .line 716
    .line 717
    :try_start_8
    invoke-static {v11}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 718
    .line 719
    .line 720
    move-result-wide v0
    :try_end_8
    .catch Ljava/lang/NumberFormatException; {:try_start_8 .. :try_end_8} :catch_5

    .line 721
    const-wide/16 v2, 0x0

    .line 722
    .line 723
    cmp-long v2, v0, v2

    .line 724
    .line 725
    if-gtz v2, :cond_1c

    .line 726
    .line 727
    :goto_e
    move-wide/from16 v26, v34

    .line 728
    .line 729
    goto :goto_f

    .line 730
    :cond_1c
    move-wide/from16 v26, v0

    .line 731
    .line 732
    goto :goto_f

    .line 733
    :catch_5
    move-exception v0

    .line 734
    move-object v1, v0

    .line 735
    :try_start_9
    new-instance v0, Loir;

    .line 736
    .line 737
    const-string v2, "-?\\d+"

    .line 738
    .line 739
    invoke-direct {v0, v2}, Loir;-><init>(Ljava/lang/String;)V

    .line 740
    .line 741
    .line 742
    invoke-virtual {v0, v11}, Loir;->a(Ljava/lang/CharSequence;)Z

    .line 743
    .line 744
    .line 745
    move-result v0

    .line 746
    if-eqz v0, :cond_1e

    .line 747
    .line 748
    const-string v0, "-"

    .line 749
    .line 750
    invoke-static {v11, v0}, Logy;->Q(Ljava/lang/String;Ljava/lang/String;)Z

    .line 751
    .line 752
    .line 753
    move-result v0

    .line 754
    if-eqz v0, :cond_1d

    .line 755
    .line 756
    goto :goto_e

    .line 757
    :cond_1d
    move-wide/from16 v26, v32

    .line 758
    .line 759
    :goto_f
    const/16 v24, 0x1

    .line 760
    .line 761
    goto :goto_10

    .line 762
    :cond_1e
    throw v1
    :try_end_9
    .catch Ljava/lang/NumberFormatException; {:try_start_9 .. :try_end_9} :catch_6

    .line 763
    :cond_1f
    const-string v1, "domain"

    .line 764
    .line 765
    invoke-static {v0, v1}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 766
    .line 767
    .line 768
    move-result v1

    .line 769
    if-eqz v1, :cond_22

    .line 770
    .line 771
    :try_start_a
    invoke-static {v11, v12}, Logy;->z(Ljava/lang/String;Ljava/lang/String;)Z

    .line 772
    .line 773
    .line 774
    move-result v0

    .line 775
    if-nez v0, :cond_21

    .line 776
    .line 777
    invoke-static {v11, v12}, Logy;->q(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v0

    .line 781
    invoke-static {v0}, Lnxl;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    if-eqz v0, :cond_20

    .line 786
    .line 787
    move-object/from16 v30, v0

    .line 788
    .line 789
    const/16 v25, 0x0

    .line 790
    .line 791
    goto :goto_10

    .line 792
    :cond_20
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 793
    .line 794
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 795
    .line 796
    .line 797
    throw v0

    .line 798
    :cond_21
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 799
    .line 800
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 801
    .line 802
    .line 803
    throw v0
    :try_end_a
    .catch Ljava/lang/IllegalArgumentException; {:try_start_a .. :try_end_a} :catch_6

    .line 804
    :cond_22
    const-string v1, "path"

    .line 805
    .line 806
    invoke-static {v0, v1}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 807
    .line 808
    .line 809
    move-result v1

    .line 810
    if-eqz v1, :cond_23

    .line 811
    .line 812
    move-object/from16 v31, v11

    .line 813
    .line 814
    goto :goto_10

    .line 815
    :cond_23
    const-string v1, "secure"

    .line 816
    .line 817
    invoke-static {v0, v1}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 818
    .line 819
    .line 820
    move-result v1

    .line 821
    if-eqz v1, :cond_24

    .line 822
    .line 823
    const/16 v22, 0x1

    .line 824
    .line 825
    goto :goto_10

    .line 826
    :cond_24
    const-string v1, "httponly"

    .line 827
    .line 828
    invoke-static {v0, v1}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 829
    .line 830
    .line 831
    move-result v0

    .line 832
    if-eqz v0, :cond_25

    .line 833
    .line 834
    const/16 v23, 0x1

    .line 835
    .line 836
    :catch_6
    :cond_25
    :goto_10
    add-int/lit8 v0, v6, 0x1

    .line 837
    .line 838
    move v6, v4

    .line 839
    move/from16 v4, v37

    .line 840
    .line 841
    move-object/from16 v8, v38

    .line 842
    .line 843
    move-object/from16 v1, v41

    .line 844
    .line 845
    const/4 v2, -0x1

    .line 846
    const/4 v3, 0x0

    .line 847
    const/16 v11, 0x3b

    .line 848
    .line 849
    const/4 v12, 0x6

    .line 850
    const/16 v13, 0x3d

    .line 851
    .line 852
    const/4 v15, 0x1

    .line 853
    goto/16 :goto_4

    .line 854
    .line 855
    :cond_26
    move-object/from16 v41, v1

    .line 856
    .line 857
    move/from16 v37, v4

    .line 858
    .line 859
    move v4, v6

    .line 860
    cmp-long v0, v26, v34

    .line 861
    .line 862
    if-nez v0, :cond_27

    .line 863
    .line 864
    move-object/from16 v1, p1

    .line 865
    .line 866
    move-wide/from16 v18, v34

    .line 867
    .line 868
    goto :goto_12

    .line 869
    :cond_27
    cmp-long v0, v26, v18

    .line 870
    .line 871
    if-eqz v0, :cond_2b

    .line 872
    .line 873
    const-wide v0, 0x20c49ba5e353f7L

    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    cmp-long v0, v26, v0

    .line 879
    .line 880
    if-gtz v0, :cond_28

    .line 881
    .line 882
    const-wide/16 v0, 0x3e8

    .line 883
    .line 884
    mul-long v32, v26, v0

    .line 885
    .line 886
    :cond_28
    add-long v32, v9, v32

    .line 887
    .line 888
    cmp-long v0, v32, v9

    .line 889
    .line 890
    if-ltz v0, :cond_2a

    .line 891
    .line 892
    cmp-long v0, v32, v20

    .line 893
    .line 894
    if-lez v0, :cond_29

    .line 895
    .line 896
    goto :goto_11

    .line 897
    :cond_29
    move-object/from16 v1, p1

    .line 898
    .line 899
    move-wide/from16 v18, v32

    .line 900
    .line 901
    goto :goto_12

    .line 902
    :cond_2a
    :goto_11
    move-object/from16 v1, p1

    .line 903
    .line 904
    move-wide/from16 v18, v20

    .line 905
    .line 906
    goto :goto_12

    .line 907
    :cond_2b
    move-object/from16 v1, p1

    .line 908
    .line 909
    move-wide/from16 v18, v28

    .line 910
    .line 911
    :goto_12
    iget-object v0, v1, Lotj;->c:Ljava/lang/String;

    .line 912
    .line 913
    const/16 v2, 0x2e

    .line 914
    .line 915
    move-object/from16 v3, v30

    .line 916
    .line 917
    if-nez v3, :cond_2c

    .line 918
    .line 919
    move-object v3, v0

    .line 920
    goto :goto_14

    .line 921
    :cond_2c
    invoke-static {v0, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 922
    .line 923
    .line 924
    move-result v6

    .line 925
    if-nez v6, :cond_2e

    .line 926
    .line 927
    invoke-static {v0, v3}, Logy;->z(Ljava/lang/String;Ljava/lang/String;)Z

    .line 928
    .line 929
    .line 930
    move-result v6

    .line 931
    if-eqz v6, :cond_2d

    .line 932
    .line 933
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 934
    .line 935
    .line 936
    move-result v6

    .line 937
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 938
    .line 939
    .line 940
    move-result v8

    .line 941
    sub-int/2addr v6, v8

    .line 942
    const/4 v8, -0x1

    .line 943
    add-int/2addr v6, v8

    .line 944
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 945
    .line 946
    .line 947
    move-result v6

    .line 948
    if-ne v6, v2, :cond_2d

    .line 949
    .line 950
    invoke-static {v0}, Loty;->s(Ljava/lang/String;)Z

    .line 951
    .line 952
    .line 953
    move-result v6

    .line 954
    if-eqz v6, :cond_2e

    .line 955
    .line 956
    :cond_2d
    :goto_13
    const/4 v0, 0x0

    .line 957
    const/4 v8, 0x0

    .line 958
    goto/16 :goto_24

    .line 959
    .line 960
    :cond_2e
    :goto_14
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 961
    .line 962
    .line 963
    move-result v0

    .line 964
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 965
    .line 966
    .line 967
    move-result v6

    .line 968
    if-eq v0, v6, :cond_47

    .line 969
    .line 970
    sget-object v0, Loxl;->c:Loxl;

    .line 971
    .line 972
    invoke-static {v3}, Ljava/net/IDN;->toUnicode(Ljava/lang/String;)Ljava/lang/String;

    .line 973
    .line 974
    .line 975
    move-result-object v6

    .line 976
    invoke-static {v6}, Logo;->b(Ljava/lang/Object;)V

    .line 977
    .line 978
    .line 979
    invoke-virtual {v0, v6}, Loxl;->a(Ljava/lang/String;)Ljava/util/List;

    .line 980
    .line 981
    .line 982
    move-result-object v6

    .line 983
    iget-object v8, v0, Loxl;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 984
    .line 985
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 986
    .line 987
    .line 988
    move-result v8

    .line 989
    if-nez v8, :cond_2f

    .line 990
    .line 991
    iget-object v8, v0, Loxl;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 992
    .line 993
    const/4 v9, 0x0

    .line 994
    const/4 v10, 0x1

    .line 995
    invoke-virtual {v8, v9, v10}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 996
    .line 997
    .line 998
    move-result v8

    .line 999
    if-eqz v8, :cond_2f

    .line 1000
    .line 1001
    invoke-virtual {v0}, Loxl;->b()V

    .line 1002
    .line 1003
    .line 1004
    goto :goto_15

    .line 1005
    :cond_2f
    :try_start_b
    iget-object v8, v0, Loxl;->e:Ljava/util/concurrent/CountDownLatch;

    .line 1006
    .line 1007
    invoke-virtual {v8}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_b
    .catch Ljava/lang/InterruptedException; {:try_start_b .. :try_end_b} :catch_7

    .line 1008
    .line 1009
    .line 1010
    goto :goto_15

    .line 1011
    :catch_7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v8

    .line 1015
    invoke-virtual {v8}, Ljava/lang/Thread;->interrupt()V

    .line 1016
    .line 1017
    .line 1018
    :goto_15
    iget-object v8, v0, Loxl;->f:[B

    .line 1019
    .line 1020
    if-eqz v8, :cond_46

    .line 1021
    .line 1022
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 1023
    .line 1024
    .line 1025
    move-result v8

    .line 1026
    new-array v9, v8, [[B

    .line 1027
    .line 1028
    const/4 v10, 0x0

    .line 1029
    :goto_16
    if-ge v10, v8, :cond_30

    .line 1030
    .line 1031
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v11

    .line 1035
    check-cast v11, Ljava/lang/String;

    .line 1036
    .line 1037
    sget-object v13, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1038
    .line 1039
    const-string v14, "UTF_8"

    .line 1040
    .line 1041
    invoke-static {v13, v14}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1042
    .line 1043
    .line 1044
    invoke-virtual {v11, v13}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1045
    .line 1046
    .line 1047
    move-result-object v11

    .line 1048
    const-string v13, "getBytes(...)"

    .line 1049
    .line 1050
    invoke-static {v11, v13}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1051
    .line 1052
    .line 1053
    aput-object v11, v9, v10

    .line 1054
    .line 1055
    add-int/lit8 v10, v10, 0x1

    .line 1056
    .line 1057
    goto :goto_16

    .line 1058
    :cond_30
    const/4 v10, 0x0

    .line 1059
    :goto_17
    const-string v11, "publicSuffixListBytes"

    .line 1060
    .line 1061
    if-ge v10, v8, :cond_33

    .line 1062
    .line 1063
    iget-object v13, v0, Loxl;->f:[B

    .line 1064
    .line 1065
    if-nez v13, :cond_31

    .line 1066
    .line 1067
    invoke-static {v11}, Logo;->h(Ljava/lang/String;)V

    .line 1068
    .line 1069
    .line 1070
    const/4 v13, 0x0

    .line 1071
    :cond_31
    invoke-static {v13, v9, v10}, Lnxl;->x([B[[BI)Ljava/lang/String;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v13

    .line 1075
    if-eqz v13, :cond_32

    .line 1076
    .line 1077
    const/4 v10, 0x1

    .line 1078
    goto :goto_18

    .line 1079
    :cond_32
    add-int/lit8 v10, v10, 0x1

    .line 1080
    .line 1081
    goto :goto_17

    .line 1082
    :cond_33
    const/4 v10, 0x1

    .line 1083
    const/4 v13, 0x0

    .line 1084
    :goto_18
    if-le v8, v10, :cond_36

    .line 1085
    .line 1086
    invoke-virtual {v9}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v10

    .line 1090
    check-cast v10, [[B

    .line 1091
    .line 1092
    array-length v14, v10

    .line 1093
    const/4 v15, -0x1

    .line 1094
    add-int/2addr v14, v15

    .line 1095
    const/4 v15, 0x0

    .line 1096
    :goto_19
    if-ge v15, v14, :cond_36

    .line 1097
    .line 1098
    sget-object v20, Loxl;->a:[B

    .line 1099
    .line 1100
    aput-object v20, v10, v15

    .line 1101
    .line 1102
    iget-object v4, v0, Loxl;->f:[B

    .line 1103
    .line 1104
    if-nez v4, :cond_34

    .line 1105
    .line 1106
    invoke-static {v11}, Logo;->h(Ljava/lang/String;)V

    .line 1107
    .line 1108
    .line 1109
    const/4 v4, 0x0

    .line 1110
    :cond_34
    invoke-static {v4, v10, v15}, Lnxl;->x([B[[BI)Ljava/lang/String;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v4

    .line 1114
    if-eqz v4, :cond_35

    .line 1115
    .line 1116
    goto :goto_1a

    .line 1117
    :cond_35
    add-int/lit8 v15, v15, 0x1

    .line 1118
    .line 1119
    const/4 v4, 0x2

    .line 1120
    goto :goto_19

    .line 1121
    :cond_36
    const/4 v4, 0x0

    .line 1122
    :goto_1a
    if-eqz v4, :cond_39

    .line 1123
    .line 1124
    add-int/lit8 v8, v8, -0x1

    .line 1125
    .line 1126
    const/4 v10, 0x0

    .line 1127
    :goto_1b
    if-ge v10, v8, :cond_39

    .line 1128
    .line 1129
    iget-object v11, v0, Loxl;->g:[B

    .line 1130
    .line 1131
    if-nez v11, :cond_37

    .line 1132
    .line 1133
    const-string v11, "publicSuffixExceptionListBytes"

    .line 1134
    .line 1135
    invoke-static {v11}, Logo;->h(Ljava/lang/String;)V

    .line 1136
    .line 1137
    .line 1138
    const/4 v11, 0x0

    .line 1139
    :cond_37
    invoke-static {v11, v9, v10}, Lnxl;->x([B[[BI)Ljava/lang/String;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v11

    .line 1143
    if-eqz v11, :cond_38

    .line 1144
    .line 1145
    goto :goto_1c

    .line 1146
    :cond_38
    add-int/lit8 v10, v10, 0x1

    .line 1147
    .line 1148
    goto :goto_1b

    .line 1149
    :cond_39
    const/4 v11, 0x0

    .line 1150
    :goto_1c
    if-eqz v11, :cond_3a

    .line 1151
    .line 1152
    const/4 v8, 0x1

    .line 1153
    new-array v4, v8, [C

    .line 1154
    .line 1155
    const/4 v8, 0x0

    .line 1156
    aput-char v2, v4, v8

    .line 1157
    .line 1158
    const-string v2, "!"

    .line 1159
    .line 1160
    invoke-virtual {v2, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v2

    .line 1164
    invoke-static {v2, v4}, Logy;->N(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v2

    .line 1168
    goto :goto_1e

    .line 1169
    :cond_3a
    if-nez v13, :cond_3b

    .line 1170
    .line 1171
    if-nez v4, :cond_3b

    .line 1172
    .line 1173
    sget-object v2, Loxl;->b:Ljava/util/List;

    .line 1174
    .line 1175
    goto :goto_1e

    .line 1176
    :cond_3b
    const/4 v8, 0x1

    .line 1177
    if-eqz v13, :cond_3c

    .line 1178
    .line 1179
    new-array v9, v8, [C

    .line 1180
    .line 1181
    const/4 v10, 0x0

    .line 1182
    aput-char v2, v9, v10

    .line 1183
    .line 1184
    invoke-static {v13, v9}, Logy;->N(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v9

    .line 1188
    if-nez v9, :cond_3d

    .line 1189
    .line 1190
    goto :goto_1d

    .line 1191
    :cond_3c
    const/4 v10, 0x0

    .line 1192
    :goto_1d
    sget-object v9, Lodc;->a:Lodc;

    .line 1193
    .line 1194
    :cond_3d
    if-eqz v4, :cond_3e

    .line 1195
    .line 1196
    new-array v11, v8, [C

    .line 1197
    .line 1198
    aput-char v2, v11, v10

    .line 1199
    .line 1200
    invoke-static {v4, v11}, Logy;->N(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v2

    .line 1204
    if-nez v2, :cond_3f

    .line 1205
    .line 1206
    :cond_3e
    sget-object v2, Lodc;->a:Lodc;

    .line 1207
    .line 1208
    :cond_3f
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 1209
    .line 1210
    .line 1211
    move-result v4

    .line 1212
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 1213
    .line 1214
    .line 1215
    move-result v8

    .line 1216
    if-gt v4, v8, :cond_40

    .line 1217
    .line 1218
    goto :goto_1e

    .line 1219
    :cond_40
    move-object v2, v9

    .line 1220
    :goto_1e
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 1221
    .line 1222
    .line 1223
    move-result v4

    .line 1224
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 1225
    .line 1226
    .line 1227
    move-result v8

    .line 1228
    if-ne v4, v8, :cond_41

    .line 1229
    .line 1230
    const/4 v4, 0x0

    .line 1231
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v8

    .line 1235
    check-cast v8, Ljava/lang/String;

    .line 1236
    .line 1237
    invoke-virtual {v8, v4}, Ljava/lang/String;->charAt(I)C

    .line 1238
    .line 1239
    .line 1240
    move-result v8

    .line 1241
    const/16 v9, 0x21

    .line 1242
    .line 1243
    if-eq v8, v9, :cond_42

    .line 1244
    .line 1245
    const/4 v0, 0x0

    .line 1246
    goto :goto_21

    .line 1247
    :cond_41
    const/4 v4, 0x0

    .line 1248
    :cond_42
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v8

    .line 1252
    check-cast v8, Ljava/lang/String;

    .line 1253
    .line 1254
    invoke-virtual {v8, v4}, Ljava/lang/String;->charAt(I)C

    .line 1255
    .line 1256
    .line 1257
    move-result v8

    .line 1258
    const/16 v4, 0x21

    .line 1259
    .line 1260
    if-ne v8, v4, :cond_43

    .line 1261
    .line 1262
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 1263
    .line 1264
    .line 1265
    move-result v4

    .line 1266
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 1267
    .line 1268
    .line 1269
    move-result v2

    .line 1270
    goto :goto_1f

    .line 1271
    :cond_43
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 1272
    .line 1273
    .line 1274
    move-result v4

    .line 1275
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 1276
    .line 1277
    .line 1278
    move-result v2

    .line 1279
    const/4 v6, 0x1

    .line 1280
    add-int/2addr v2, v6

    .line 1281
    :goto_1f
    sub-int/2addr v4, v2

    .line 1282
    invoke-virtual {v0, v3}, Loxl;->a(Ljava/lang/String;)Ljava/util/List;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v0

    .line 1286
    invoke-static {v0}, Lobr;->ay(Ljava/lang/Iterable;)Loib;

    .line 1287
    .line 1288
    .line 1289
    move-result-object v0

    .line 1290
    if-ltz v4, :cond_45

    .line 1291
    .line 1292
    if-nez v4, :cond_44

    .line 1293
    .line 1294
    goto :goto_20

    .line 1295
    :cond_44
    new-instance v2, Lohv;

    .line 1296
    .line 1297
    invoke-direct {v2, v0, v4}, Lohv;-><init>(Loib;I)V

    .line 1298
    .line 1299
    .line 1300
    move-object v0, v2

    .line 1301
    :goto_20
    invoke-static {v0, v12}, Logo;->q(Loib;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v0

    .line 1305
    :goto_21
    if-nez v0, :cond_47

    .line 1306
    .line 1307
    goto/16 :goto_13

    .line 1308
    .line 1309
    :cond_45
    const-string v0, "Requested element count "

    .line 1310
    .line 1311
    const-string v1, " is less than zero."

    .line 1312
    .line 1313
    invoke-static {v4, v0, v1}, La;->ar(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v0

    .line 1317
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1318
    .line 1319
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1320
    .line 1321
    .line 1322
    throw v1

    .line 1323
    :cond_46
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1324
    .line 1325
    const-string v1, "Unable to load publicsuffixes.gz resource from the classpath."

    .line 1326
    .line 1327
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1328
    .line 1329
    .line 1330
    throw v0

    .line 1331
    :cond_47
    const-string v0, "/"

    .line 1332
    .line 1333
    move-object/from16 v2, v31

    .line 1334
    .line 1335
    if-eqz v2, :cond_49

    .line 1336
    .line 1337
    invoke-static {v2, v0}, Logy;->Q(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1338
    .line 1339
    .line 1340
    move-result v4

    .line 1341
    if-nez v4, :cond_48

    .line 1342
    .line 1343
    goto :goto_22

    .line 1344
    :cond_48
    move-object/from16 v21, v2

    .line 1345
    .line 1346
    const/4 v8, 0x0

    .line 1347
    goto :goto_23

    .line 1348
    :cond_49
    :goto_22
    invoke-virtual/range {p1 .. p1}, Lotj;->b()Ljava/lang/String;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v2

    .line 1352
    const/16 v4, 0x2f

    .line 1353
    .line 1354
    const/4 v6, 0x6

    .line 1355
    const/4 v8, 0x0

    .line 1356
    invoke-static {v2, v4, v8, v6}, Logy;->G(Ljava/lang/CharSequence;CII)I

    .line 1357
    .line 1358
    .line 1359
    move-result v4

    .line 1360
    if-eqz v4, :cond_4a

    .line 1361
    .line 1362
    invoke-virtual {v2, v8, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1363
    .line 1364
    .line 1365
    move-result-object v0

    .line 1366
    const-string v2, "substring(...)"

    .line 1367
    .line 1368
    invoke-static {v0, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1369
    .line 1370
    .line 1371
    :cond_4a
    move-object/from16 v21, v0

    .line 1372
    .line 1373
    :goto_23
    new-instance v0, Losx;

    .line 1374
    .line 1375
    move-object v15, v0

    .line 1376
    move-object/from16 v20, v3

    .line 1377
    .line 1378
    invoke-direct/range {v15 .. v25}, Losx;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZZ)V

    .line 1379
    .line 1380
    .line 1381
    :goto_24
    if-nez v0, :cond_4b

    .line 1382
    .line 1383
    goto :goto_25

    .line 1384
    :cond_4b
    if-nez v7, :cond_4c

    .line 1385
    .line 1386
    new-instance v2, Ljava/util/ArrayList;

    .line 1387
    .line 1388
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1389
    .line 1390
    .line 1391
    move-object v7, v2

    .line 1392
    :cond_4c
    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1393
    .line 1394
    .line 1395
    :goto_25
    add-int/lit8 v5, v5, 0x1

    .line 1396
    .line 1397
    move v3, v8

    .line 1398
    move/from16 v4, v37

    .line 1399
    .line 1400
    move-object/from16 v1, v41

    .line 1401
    .line 1402
    const/4 v6, 0x2

    .line 1403
    goto/16 :goto_2

    .line 1404
    .line 1405
    :cond_4d
    if-eqz v7, :cond_4e

    .line 1406
    .line 1407
    invoke-static {v7}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v0

    .line 1411
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 1412
    .line 1413
    .line 1414
    goto :goto_26

    .line 1415
    :cond_4e
    sget-object v0, Lodc;->a:Lodc;

    .line 1416
    .line 1417
    :goto_26
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 1418
    .line 1419
    .line 1420
    move-result v1

    .line 1421
    if-nez v1, :cond_4f

    .line 1422
    .line 1423
    const-string v1, "cookies"

    .line 1424
    .line 1425
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1426
    .line 1427
    .line 1428
    :cond_4f
    :goto_27
    return-void
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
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

.method public static final b(Lots;)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lots;->a:Lotp;

    .line 2
    .line 3
    iget-object v0, v0, Lotp;->b:Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, "HEAD"

    .line 6
    .line 7
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_5

    .line 13
    .line 14
    iget v0, p0, Lots;->d:I

    .line 15
    .line 16
    const/16 v2, 0x64

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    if-lt v0, v2, :cond_0

    .line 20
    .line 21
    const/16 v2, 0xc8

    .line 22
    .line 23
    if-lt v0, v2, :cond_2

    .line 24
    .line 25
    :cond_0
    const/16 v2, 0xcc

    .line 26
    .line 27
    if-eq v0, v2, :cond_2

    .line 28
    .line 29
    const/16 v2, 0x130

    .line 30
    .line 31
    if-ne v0, v2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return v3

    .line 35
    :cond_2
    :goto_0
    invoke-static {p0}, Loty;->i(Lots;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v4

    .line 39
    const-wide/16 v6, -0x1

    .line 40
    .line 41
    cmp-long v0, v4, v6

    .line 42
    .line 43
    if-nez v0, :cond_4

    .line 44
    .line 45
    const-string v0, "Transfer-Encoding"

    .line 46
    .line 47
    invoke-static {p0, v0}, Lots;->a(Lots;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-string v0, "chunked"

    .line 52
    .line 53
    invoke-static {v0, p0}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_3

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    return v1

    .line 61
    :cond_4
    :goto_1
    return v3

    .line 62
    :cond_5
    return v1
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
