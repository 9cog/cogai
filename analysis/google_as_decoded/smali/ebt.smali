.class public final Lebt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lned;


# direct methods
.method public static b(Landroid/content/Context;)Lebm;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "toUpperCase(...)"

    .line 4
    .line 5
    const-string v2, "US"

    .line 6
    .line 7
    const-string v3, "get(...)"

    .line 8
    .line 9
    const-string v4, "context"

    .line 10
    .line 11
    invoke-static {v0, v4}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v4}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v5, "com.google.android.as"

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    invoke-virtual {v0, v5, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 30
    .line 31
    .line 32
    move-result-wide v7

    .line 33
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 34
    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    const-string v0, ""

    .line 38
    .line 39
    :cond_0
    const-wide/32 v9, 0x3ffffff

    .line 40
    .line 41
    .line 42
    cmp-long v5, v7, v9

    .line 43
    .line 44
    if-lez v5, :cond_1

    .line 45
    .line 46
    new-instance v0, Lebm;

    .line 47
    .line 48
    sget-object v1, Lebs;->a:Lebs;

    .line 49
    .line 50
    invoke-direct {v0, v1, v4}, Lebm;-><init>(Lebs;Lebu;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_1
    new-instance v5, Lebm;

    .line 56
    .line 57
    sget-object v7, Lebs;->b:Lebs;

    .line 58
    .line 59
    const/16 v8, 0x2e

    .line 60
    .line 61
    invoke-static {v8}, Lmjx;->e(C)Lmjx;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    invoke-virtual {v8, v0}, Lmjx;->c(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v8, "splitToList(...)"

    .line 70
    .line 71
    invoke-static {v0, v8}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    const/4 v9, 0x5

    .line 79
    if-ne v8, v9, :cond_5

    .line 80
    .line 81
    invoke-static {}, Lebl;->values()[Lebl;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    invoke-static {v8}, Lj$/util/DesugarArrays;->stream([Ljava/lang/Object;)Lj$/util/stream/Stream;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    sget-object v9, Lebr;->b:Lebr;

    .line 90
    .line 91
    new-instance v10, Lebn;

    .line 92
    .line 93
    const/4 v11, 0x1

    .line 94
    invoke-direct {v10, v9, v11}, Lebn;-><init>(Loft;I)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v8, v10}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    new-instance v9, Lebq;

    .line 102
    .line 103
    invoke-direct {v9, v0, v11}, Lebq;-><init>(Ljava/util/List;I)V

    .line 104
    .line 105
    .line 106
    new-instance v10, Lebo;

    .line 107
    .line 108
    invoke-direct {v10, v9, v11}, Lebo;-><init>(Loft;I)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v8, v10}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-eqz v8, :cond_5

    .line 116
    .line 117
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    check-cast v8, Ljava/lang/String;

    .line 122
    .line 123
    invoke-static {v8}, Lmgb;->Z(Ljava/lang/String;)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    if-eqz v8, :cond_5

    .line 128
    .line 129
    invoke-static {}, Lebk;->values()[Lebk;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    invoke-static {v8}, Lj$/util/DesugarArrays;->stream([Ljava/lang/Object;)Lj$/util/stream/Stream;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    sget-object v9, Lebp;->a:Lebp;

    .line 138
    .line 139
    new-instance v10, Lebn;

    .line 140
    .line 141
    invoke-direct {v10, v9, v6}, Lebn;-><init>(Loft;I)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v8, v10}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    new-instance v9, Lebq;

    .line 149
    .line 150
    invoke-direct {v9, v0, v6}, Lebq;-><init>(Ljava/util/List;I)V

    .line 151
    .line 152
    .line 153
    new-instance v10, Lebo;

    .line 154
    .line 155
    invoke-direct {v10, v9, v6}, Lebo;-><init>(Loft;I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v8, v10}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-eqz v8, :cond_5

    .line 163
    .line 164
    invoke-static {}, Lebj;->values()[Lebj;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    invoke-static {v8}, Lj$/util/DesugarArrays;->stream([Ljava/lang/Object;)Lj$/util/stream/Stream;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    sget-object v9, Lebr;->a:Lebr;

    .line 173
    .line 174
    new-instance v10, Lebn;

    .line 175
    .line 176
    const/4 v12, 0x2

    .line 177
    invoke-direct {v10, v9, v12}, Lebn;-><init>(Loft;I)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v8, v10}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    new-instance v9, Lebq;

    .line 185
    .line 186
    invoke-direct {v9, v0, v12}, Lebq;-><init>(Ljava/util/List;I)V

    .line 187
    .line 188
    .line 189
    new-instance v10, Lebo;

    .line 190
    .line 191
    invoke-direct {v10, v9, v12}, Lebo;-><init>(Loft;I)V

    .line 192
    .line 193
    .line 194
    invoke-interface {v8, v10}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 195
    .line 196
    .line 197
    move-result v8

    .line 198
    if-eqz v8, :cond_5

    .line 199
    .line 200
    const/4 v8, 0x4

    .line 201
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v9

    .line 205
    check-cast v9, Ljava/lang/String;

    .line 206
    .line 207
    invoke-static {v9}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result v9

    .line 211
    if-nez v9, :cond_5

    .line 212
    .line 213
    new-instance v9, Lebu;

    .line 214
    .line 215
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v10

    .line 219
    invoke-static {v10, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    check-cast v10, Ljava/lang/String;

    .line 223
    .line 224
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 225
    .line 226
    invoke-static {v13, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v10, v13}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v10

    .line 233
    invoke-static {v10, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const-class v13, Lebl;

    .line 237
    .line 238
    invoke-static {v13, v10}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 239
    .line 240
    .line 241
    move-result-object v10

    .line 242
    move-object v14, v10

    .line 243
    check-cast v14, Lebl;

    .line 244
    .line 245
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v10

    .line 249
    check-cast v10, Ljava/lang/String;

    .line 250
    .line 251
    invoke-static {v10}, Lmgb;->Z(Ljava/lang/String;)Ljava/lang/Integer;

    .line 252
    .line 253
    .line 254
    move-result-object v10

    .line 255
    if-eqz v10, :cond_2

    .line 256
    .line 257
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 258
    .line 259
    .line 260
    move-result v6

    .line 261
    :cond_2
    move v15, v6

    .line 262
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    invoke-static {v6, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    check-cast v6, Ljava/lang/String;

    .line 270
    .line 271
    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 272
    .line 273
    invoke-static {v10, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v6, v10}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    invoke-static {v6, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    const-string v10, "repr"

    .line 284
    .line 285
    invoke-static {v6, v10}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 289
    .line 290
    const-string v11, "ROOT"

    .line 291
    .line 292
    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v6, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v10

    .line 299
    const-string v11, "toLowerCase(...)"

    .line 300
    .line 301
    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    const-string v11, "sysimg"

    .line 305
    .line 306
    invoke-static {v10, v11}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v11

    .line 310
    if-eqz v11, :cond_3

    .line 311
    .line 312
    sget-object v6, Lebk;->h:Lebk;

    .line 313
    .line 314
    :goto_0
    move-object/from16 v16, v6

    .line 315
    .line 316
    goto :goto_1

    .line 317
    :cond_3
    const-string v11, "playstore"

    .line 318
    .line 319
    invoke-static {v10, v11}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v10

    .line 323
    if-eqz v10, :cond_4

    .line 324
    .line 325
    sget-object v6, Lebk;->g:Lebk;

    .line 326
    .line 327
    goto :goto_0

    .line 328
    :cond_4
    const-class v10, Lebk;

    .line 329
    .line 330
    invoke-static {v10, v6}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 331
    .line 332
    .line 333
    move-result-object v6

    .line 334
    check-cast v6, Lebk;

    .line 335
    .line 336
    goto :goto_0

    .line 337
    :goto_1
    const/4 v6, 0x3

    .line 338
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v6

    .line 342
    invoke-static {v6, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    check-cast v6, Ljava/lang/String;

    .line 346
    .line 347
    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 348
    .line 349
    invoke-static {v10, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v6, v10}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-static {v2, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    const-class v1, Lebj;

    .line 360
    .line 361
    invoke-static {v1, v2}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    move-object/from16 v17, v1

    .line 366
    .line 367
    check-cast v17, Lebj;

    .line 368
    .line 369
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-static {v0, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    move-object/from16 v18, v0

    .line 377
    .line 378
    check-cast v18, Ljava/lang/String;

    .line 379
    .line 380
    move-object v13, v9

    .line 381
    invoke-direct/range {v13 .. v18}, Lebu;-><init>(Lebl;ILebk;Lebj;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    goto :goto_2

    .line 385
    :cond_5
    move-object v9, v4

    .line 386
    :goto_2
    invoke-direct {v5, v7, v9}, Lebm;-><init>(Lebs;Lebu;)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 387
    .line 388
    .line 389
    move-object v0, v5

    .line 390
    goto :goto_3

    .line 391
    :catch_0
    new-instance v0, Lebm;

    .line 392
    .line 393
    sget-object v1, Lebs;->a:Lebs;

    .line 394
    .line 395
    invoke-direct {v0, v1, v4}, Lebm;-><init>(Lebs;Lebu;)V

    .line 396
    .line 397
    .line 398
    :goto_3
    return-object v0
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
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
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
.end method
