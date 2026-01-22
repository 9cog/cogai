.class public final Ljtd;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llob;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljtd;->a:Llob;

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

.method public static a(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)Lj$/util/Optional;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    invoke-static {p0}, Ljtd;->b(Landroid/content/Intent;)Lj$/util/Optional;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lj$/util/Optional;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    :goto_0
    invoke-static {p0}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    sget-object p0, Ljtd;->a:Llob;

    .line 31
    .line 32
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Llnz;

    .line 37
    .line 38
    const-string p1, "getLangIdConfig"

    .line 39
    .line 40
    const/16 p2, 0x238

    .line 41
    .line 42
    const-string v0, "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil"

    .line 43
    .line 44
    const-string v1, "IntentParsingUtil.java"

    .line 45
    .line 46
    invoke-interface {p0, v0, p1, p2, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Llnz;

    .line 51
    .line 52
    const-string p1, "Language detection can\'t be enabled when EXTRA_PREFER_OFFLINE is false"

    .line 53
    .line 54
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_2
    sget-object p1, Lmyt;->a:Lmyt;

    .line 63
    .line 64
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 69
    .line 70
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_3

    .line 75
    .line 76
    invoke-virtual {p1}, Lmns;->o()V

    .line 77
    .line 78
    .line 79
    :cond_3
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 80
    .line 81
    check-cast v0, Lmyt;

    .line 82
    .line 83
    invoke-static {v0}, Lmyt;->a(Lmyt;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-virtual {p0, p2}, Landroid/content/Intent;->getStringArrayListExtra(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-nez p2, :cond_4

    .line 103
    .line 104
    invoke-virtual {p1, p0}, Lmns;->ag(Ljava/lang/Iterable;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    check-cast p0, Lmyt;

    .line 112
    .line 113
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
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
.end method

.method public static b(Landroid/content/Intent;)Lj$/util/Optional;
    .locals 2

    .line 1
    sget v0, Lus;->a:I

    .line 2
    .line 3
    const-string v0, "android.speech.extra.ENABLE_LANGUAGE_SWITCH"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const-string v1, "android.speech.extra.LANGUAGE_SWITCH_ALLOWED_LANGUAGES"

    .line 12
    .line 13
    invoke-static {p0, v0, v1}, Ljtd;->e(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)Lj$/util/Optional;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const-string v0, "android.speech.extras.ENABLE_MULTILANG"

    .line 19
    .line 20
    const-string v1, "android.speech.extras.MULTILANG_ALLOWED_LANGUAGES"

    .line 21
    .line 22
    invoke-static {p0, v0, v1}, Ljtd;->e(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)Lj$/util/Optional;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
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
.end method

.method public static c(Landroid/content/Intent;)Ljava/lang/String;
    .locals 4

    .line 1
    sget v0, Lus;->a:I

    .line 2
    .line 3
    const-string v0, "android.speech.extra.SEGMENTED_SESSION"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p0, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    const-string v0, "android.speech.extra.AUDIO_SOURCE"

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    const-string v0, "android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS"

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    const-string v0, "android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS"

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    :cond_1
    return-object p0

    .line 44
    :cond_2
    sget-object p0, Ljtd;->a:Llob;

    .line 45
    .line 46
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Llnz;

    .line 51
    .line 52
    const-string v0, "getSegmentedSessionType"

    .line 53
    .line 54
    const/16 v1, 0x1f4

    .line 55
    .line 56
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil"

    .line 57
    .line 58
    const-string v3, "IntentParsingUtil.java"

    .line 59
    .line 60
    invoke-interface {p0, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Llnz;

    .line 65
    .line 66
    const-string v0, "Wrong value passed to EXTRA_SEGMENTED_SESSION; ignoring it"

    .line 67
    .line 68
    invoke-interface {p0, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string p0, ""

    .line 72
    .line 73
    return-object p0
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

.method public static d(Landroid/content/Intent;)Z
    .locals 2

    .line 1
    const-string v0, "android.speech.extra.PREFER_OFFLINE"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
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
.end method

.method private static e(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)Lj$/util/Optional;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-static/range {p0 .. p0}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const-string v3, "getMultilangConfig"

    .line 21
    .line 22
    const-string v4, "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil"

    .line 23
    .line 24
    const-string v5, "IntentParsingUtil.java"

    .line 25
    .line 26
    if-eqz v2, :cond_1a

    .line 27
    .line 28
    invoke-virtual/range {p0 .. p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v6, -0x1

    .line 33
    const/4 v7, 0x2

    .line 34
    const/4 v8, 0x1

    .line 35
    const/4 v9, 0x0

    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    :goto_0
    move v15, v9

    .line 39
    goto/16 :goto_5

    .line 40
    .line 41
    :cond_1
    sget v10, Lus;->a:I

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    const-string v11, "balanced"

    .line 48
    .line 49
    const-string v12, "high_precision"

    .line 50
    .line 51
    const v13, -0x72ba92f8

    .line 52
    .line 53
    .line 54
    const v14, -0x7f8c15df

    .line 55
    .line 56
    .line 57
    if-eq v10, v14, :cond_4

    .line 58
    .line 59
    if-eq v10, v13, :cond_3

    .line 60
    .line 61
    const v15, 0x7ce47a53

    .line 62
    .line 63
    .line 64
    if-eq v10, v15, :cond_2

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const-string v10, "quick_response"

    .line 68
    .line 69
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    if-eqz v10, :cond_5

    .line 74
    .line 75
    move v10, v7

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    if-eqz v10, :cond_5

    .line 82
    .line 83
    move v10, v8

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    invoke-virtual {v2, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    if-eqz v10, :cond_5

    .line 90
    .line 91
    move v10, v9

    .line 92
    goto :goto_2

    .line 93
    :cond_5
    :goto_1
    move v10, v6

    .line 94
    :goto_2
    if-eqz v10, :cond_b

    .line 95
    .line 96
    if-eq v10, v8, :cond_a

    .line 97
    .line 98
    const/4 v15, 0x3

    .line 99
    if-eq v10, v7, :cond_c

    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result v10

    .line 105
    if-eq v10, v14, :cond_8

    .line 106
    .line 107
    if-eq v10, v13, :cond_7

    .line 108
    .line 109
    const v11, 0xa0a3578

    .line 110
    .line 111
    .line 112
    if-eq v10, v11, :cond_6

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    const-string v10, "low_reaction_time"

    .line 116
    .line 117
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_9

    .line 122
    .line 123
    move v2, v7

    .line 124
    goto :goto_4

    .line 125
    :cond_7
    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_9

    .line 130
    .line 131
    move v2, v8

    .line 132
    goto :goto_4

    .line 133
    :cond_8
    invoke-virtual {v2, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-eqz v2, :cond_9

    .line 138
    .line 139
    move v2, v9

    .line 140
    goto :goto_4

    .line 141
    :cond_9
    :goto_3
    move v2, v6

    .line 142
    :goto_4
    if-eqz v2, :cond_b

    .line 143
    .line 144
    if-eq v2, v8, :cond_a

    .line 145
    .line 146
    if-eq v2, v7, :cond_c

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_a
    move v15, v7

    .line 150
    goto :goto_5

    .line 151
    :cond_b
    move v15, v8

    .line 152
    :cond_c
    :goto_5
    if-nez v15, :cond_d

    .line 153
    .line 154
    sget-object v0, Ljtd;->a:Llob;

    .line 155
    .line 156
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Llnz;

    .line 161
    .line 162
    const/16 v1, 0x283

    .line 163
    .line 164
    invoke-interface {v0, v4, v3, v1, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Llnz;

    .line 169
    .line 170
    const-string v1, "Wrong value passed to %s; ignoring it"

    .line 171
    .line 172
    move-object/from16 v2, p1

    .line 173
    .line 174
    invoke-interface {v0, v1, v2}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    return-object v0

    .line 182
    :cond_d
    sget-object v2, Ljth;->a:Ljth;

    .line 183
    .line 184
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 189
    .line 190
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-nez v3, :cond_e

    .line 195
    .line 196
    invoke-virtual {v2}, Lmns;->o()V

    .line 197
    .line 198
    .line 199
    :cond_e
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 200
    .line 201
    check-cast v3, Ljth;

    .line 202
    .line 203
    add-int/2addr v15, v6

    .line 204
    iput v15, v3, Ljth;->c:I

    .line 205
    .line 206
    iget v4, v3, Ljth;->b:I

    .line 207
    .line 208
    or-int/2addr v4, v8

    .line 209
    iput v4, v3, Ljth;->b:I

    .line 210
    .line 211
    invoke-static {}, Lus;->a()Z

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-eqz v3, :cond_f

    .line 216
    .line 217
    const-string v3, "android.speech.extra.LANGUAGE_SWITCH_MAX_SWITCHES"

    .line 218
    .line 219
    invoke-virtual {v0, v3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    if-eqz v4, :cond_f

    .line 224
    .line 225
    invoke-virtual {v0, v3, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    goto :goto_6

    .line 230
    :cond_f
    move v3, v9

    .line 231
    :goto_6
    const-string v4, "android.speech.extras.MULTILANG_MAX_NUM_OF_SWITCHES"

    .line 232
    .line 233
    invoke-virtual {v0, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 234
    .line 235
    .line 236
    move-result v5

    .line 237
    if-eqz v5, :cond_10

    .line 238
    .line 239
    invoke-virtual {v0, v4, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    :cond_10
    if-lez v3, :cond_12

    .line 244
    .line 245
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 246
    .line 247
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    if-nez v4, :cond_11

    .line 252
    .line 253
    invoke-virtual {v2}, Lmns;->o()V

    .line 254
    .line 255
    .line 256
    :cond_11
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 257
    .line 258
    check-cast v4, Ljth;

    .line 259
    .line 260
    iget v5, v4, Ljth;->b:I

    .line 261
    .line 262
    or-int/2addr v5, v7

    .line 263
    iput v5, v4, Ljth;->b:I

    .line 264
    .line 265
    iput v3, v4, Ljth;->e:I

    .line 266
    .line 267
    :cond_12
    invoke-static {}, Lus;->a()Z

    .line 268
    .line 269
    .line 270
    move-result v3

    .line 271
    if-eqz v3, :cond_13

    .line 272
    .line 273
    const-string v3, "android.speech.extra.LANGUAGE_SWITCH_INITIAL_ACTIVE_DURATION_TIME_MILLIS"

    .line 274
    .line 275
    invoke-virtual {v0, v3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    if-eqz v4, :cond_13

    .line 280
    .line 281
    invoke-virtual {v0, v3, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 282
    .line 283
    .line 284
    move-result v3

    .line 285
    goto :goto_7

    .line 286
    :cond_13
    move v3, v9

    .line 287
    :goto_7
    const-string v4, "android.speech.extras.MULTILANG_NO_SWITCH_AFTER_TIME_MS"

    .line 288
    .line 289
    invoke-virtual {v0, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 290
    .line 291
    .line 292
    move-result v5

    .line 293
    if-eqz v5, :cond_14

    .line 294
    .line 295
    invoke-virtual {v0, v4, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 296
    .line 297
    .line 298
    move-result v3

    .line 299
    :cond_14
    if-lez v3, :cond_16

    .line 300
    .line 301
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 302
    .line 303
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    if-nez v4, :cond_15

    .line 308
    .line 309
    invoke-virtual {v2}, Lmns;->o()V

    .line 310
    .line 311
    .line 312
    :cond_15
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 313
    .line 314
    check-cast v4, Ljth;

    .line 315
    .line 316
    iget v5, v4, Ljth;->b:I

    .line 317
    .line 318
    or-int/lit8 v5, v5, 0x4

    .line 319
    .line 320
    iput v5, v4, Ljth;->b:I

    .line 321
    .line 322
    iput v3, v4, Ljth;->f:I

    .line 323
    .line 324
    :cond_16
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    if-eqz v3, :cond_19

    .line 329
    .line 330
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringArrayListExtra(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    if-eqz v0, :cond_19

    .line 335
    .line 336
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-nez v1, :cond_19

    .line 341
    .line 342
    iget-object v1, v2, Lmns;->b:Lmnz;

    .line 343
    .line 344
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-nez v1, :cond_17

    .line 349
    .line 350
    invoke-virtual {v2}, Lmns;->o()V

    .line 351
    .line 352
    .line 353
    :cond_17
    iget-object v1, v2, Lmns;->b:Lmnz;

    .line 354
    .line 355
    check-cast v1, Ljth;

    .line 356
    .line 357
    iget-object v3, v1, Ljth;->d:Lmoo;

    .line 358
    .line 359
    invoke-interface {v3}, Lmoo;->c()Z

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    if-nez v4, :cond_18

    .line 364
    .line 365
    invoke-static {v3}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    iput-object v3, v1, Ljth;->d:Lmoo;

    .line 370
    .line 371
    :cond_18
    iget-object v1, v1, Ljth;->d:Lmoo;

    .line 372
    .line 373
    invoke-static {v0, v1}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 374
    .line 375
    .line 376
    :cond_19
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    check-cast v0, Ljth;

    .line 381
    .line 382
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    return-object v0

    .line 387
    :cond_1a
    sget-object v0, Ljtd;->a:Llob;

    .line 388
    .line 389
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    check-cast v0, Llnz;

    .line 394
    .line 395
    const/16 v1, 0x27d

    .line 396
    .line 397
    invoke-interface {v0, v4, v3, v1, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    check-cast v0, Llnz;

    .line 402
    .line 403
    const-string v1, "Language switch can\'t be enabled when EXTRA_PREFER_OFFLINE is false"

    .line 404
    .line 405
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    return-object v0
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
.end method
