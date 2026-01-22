.class final Lgki;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lobe;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lobe;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgki;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lgki;->a:Lobe;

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 10

    .line 1
    iget v0, p0, Lgki;->b:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    if-eq v0, v2, :cond_3

    .line 8
    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    sget-object v0, Lgkj;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const-string v6, "onFailure"

    .line 21
    .line 22
    const/16 v7, 0x126

    .line 23
    .line 24
    const-string v4, "LanguagePack auto-update setting write request failed. Ignoring request."

    .line 25
    .line 26
    const-string v5, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$5"

    .line 27
    .line 28
    const-string v8, "LanguagePackDownloaderServiceImpl.java"

    .line 29
    .line 30
    move-object v9, p1

    .line 31
    invoke-static/range {v3 .. v9}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Lgko;->a:Lgko;

    .line 35
    .line 36
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 41
    .line 42
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    invoke-virtual {p1}, Lmns;->o()V

    .line 49
    .line 50
    .line 51
    :cond_0
    iget-object v0, p0, Lgki;->a:Lobe;

    .line 52
    .line 53
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 54
    .line 55
    check-cast v1, Lgko;

    .line 56
    .line 57
    iput v2, v1, Lgko;->c:I

    .line 58
    .line 59
    iget v3, v1, Lgko;->b:I

    .line 60
    .line 61
    or-int/2addr v2, v3

    .line 62
    iput v2, v1, Lgko;->b:I

    .line 63
    .line 64
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lgko;

    .line 69
    .line 70
    invoke-interface {v0, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 74
    .line 75
    invoke-interface {p0}, Lobe;->b()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_1
    sget-object v0, Lgkj;->a:Llph;

    .line 80
    .line 81
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v4, "onFailure"

    .line 86
    .line 87
    const/16 v5, 0x109

    .line 88
    .line 89
    const-string v2, "LanguagePack auto-update setting read request failed. Ignoring request."

    .line 90
    .line 91
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$4"

    .line 92
    .line 93
    const-string v6, "LanguagePackDownloaderServiceImpl.java"

    .line 94
    .line 95
    move-object v7, p1

    .line 96
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 100
    .line 101
    invoke-interface {p0, p1}, Lobe;->c(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_2
    sget-object v0, Lgkj;->a:Llph;

    .line 106
    .line 107
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    const-string v4, "onFailure"

    .line 112
    .line 113
    const/16 v5, 0xca

    .line 114
    .line 115
    const-string v2, "LanguagePack list request failed. Ignoring request."

    .line 116
    .line 117
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$3"

    .line 118
    .line 119
    const-string v6, "LanguagePackDownloaderServiceImpl.java"

    .line 120
    .line 121
    move-object v7, p1

    .line 122
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 123
    .line 124
    .line 125
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 126
    .line 127
    invoke-interface {p0, p1}, Lobe;->c(Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_3
    sget-object v0, Lgkj;->a:Llph;

    .line 132
    .line 133
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    const-string v6, "onFailure"

    .line 138
    .line 139
    const/16 v7, 0x6b

    .line 140
    .line 141
    const-string v4, "LanguagePack download failed. Ignoring download request."

    .line 142
    .line 143
    const-string v5, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$1"

    .line 144
    .line 145
    const-string v8, "LanguagePackDownloaderServiceImpl.java"

    .line 146
    .line 147
    move-object v9, p1

    .line 148
    invoke-static/range {v3 .. v9}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    sget-object p1, Lgjt;->a:Lgjt;

    .line 152
    .line 153
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    sget-object v0, Lgjv;->d:Lgjv;

    .line 158
    .line 159
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 160
    .line 161
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-nez v1, :cond_4

    .line 166
    .line 167
    invoke-virtual {p1}, Lmns;->o()V

    .line 168
    .line 169
    .line 170
    :cond_4
    iget-object v1, p0, Lgki;->a:Lobe;

    .line 171
    .line 172
    iget-object v3, p1, Lmns;->b:Lmnz;

    .line 173
    .line 174
    check-cast v3, Lgjt;

    .line 175
    .line 176
    iget v0, v0, Lgjv;->f:I

    .line 177
    .line 178
    iput v0, v3, Lgjt;->c:I

    .line 179
    .line 180
    iget v0, v3, Lgjt;->b:I

    .line 181
    .line 182
    or-int/2addr v0, v2

    .line 183
    iput v0, v3, Lgjt;->b:I

    .line 184
    .line 185
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    check-cast p1, Lgjt;

    .line 190
    .line 191
    invoke-interface {v1, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 195
    .line 196
    invoke-interface {p0}, Lobe;->b()V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_5
    sget-object v0, Lgkj;->a:Llph;

    .line 201
    .line 202
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    const-string v6, "onFailure"

    .line 207
    .line 208
    const/16 v7, 0x9b

    .line 209
    .line 210
    const-string v4, "LanguagePack uninstall failed. Ignoring download request."

    .line 211
    .line 212
    const-string v5, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$2"

    .line 213
    .line 214
    const-string v8, "LanguagePackDownloaderServiceImpl.java"

    .line 215
    .line 216
    move-object v9, p1

    .line 217
    invoke-static/range {v3 .. v9}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 218
    .line 219
    .line 220
    sget-object p1, Lgkq;->a:Lgkq;

    .line 221
    .line 222
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 227
    .line 228
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-nez v0, :cond_6

    .line 233
    .line 234
    invoke-virtual {p1}, Lmns;->o()V

    .line 235
    .line 236
    .line 237
    :cond_6
    iget-object v0, p0, Lgki;->a:Lobe;

    .line 238
    .line 239
    iget-object v3, p1, Lmns;->b:Lmnz;

    .line 240
    .line 241
    check-cast v3, Lgkq;

    .line 242
    .line 243
    iput v1, v3, Lgkq;->c:I

    .line 244
    .line 245
    iget v1, v3, Lgkq;->b:I

    .line 246
    .line 247
    or-int/2addr v1, v2

    .line 248
    iput v1, v3, Lgkq;->b:I

    .line 249
    .line 250
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    check-cast p1, Lgkq;

    .line 255
    .line 256
    invoke-interface {v0, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 260
    .line 261
    invoke-interface {p0}, Lobe;->b()V

    .line 262
    .line 263
    .line 264
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, Lgki;->b:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const-string v2, "onSuccess"

    .line 5
    .line 6
    const-string v3, "LanguagePackDownloaderServiceImpl.java"

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v0, :cond_6

    .line 10
    .line 11
    if-eq v0, v4, :cond_4

    .line 12
    .line 13
    const/4 v5, 0x2

    .line 14
    if-eq v0, v5, :cond_3

    .line 15
    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    check-cast p1, Ljava/lang/Void;

    .line 19
    .line 20
    sget-object p1, Lgko;->a:Lgko;

    .line 21
    .line 22
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 27
    .line 28
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1}, Lmns;->o()V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object v0, p0, Lgki;->a:Lobe;

    .line 38
    .line 39
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 40
    .line 41
    check-cast v1, Lgko;

    .line 42
    .line 43
    iput v5, v1, Lgko;->c:I

    .line 44
    .line 45
    iget v5, v1, Lgko;->b:I

    .line 46
    .line 47
    or-int/2addr v4, v5

    .line 48
    iput v4, v1, Lgko;->b:I

    .line 49
    .line 50
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lgko;

    .line 55
    .line 56
    invoke-interface {v0, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 60
    .line 61
    invoke-interface {p0}, Lobe;->b()V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lgkj;->a:Llph;

    .line 65
    .line 66
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Llpe;

    .line 71
    .line 72
    const-string p1, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$5"

    .line 73
    .line 74
    const/16 v0, 0x121

    .line 75
    .line 76
    invoke-interface {p0, p1, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Llpe;

    .line 81
    .line 82
    const-string p1, "Set Auto-update setting request completed."

    .line 83
    .line 84
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_1
    check-cast p1, Ljnl;

    .line 89
    .line 90
    sget-object v0, Lgjx;->a:Lgjx;

    .line 91
    .line 92
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 97
    .line 98
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_2

    .line 103
    .line 104
    invoke-virtual {v0}, Lmns;->o()V

    .line 105
    .line 106
    .line 107
    :cond_2
    iget-object v1, p0, Lgki;->a:Lobe;

    .line 108
    .line 109
    iget-object v5, v0, Lmns;->b:Lmnz;

    .line 110
    .line 111
    check-cast v5, Lgjx;

    .line 112
    .line 113
    iget p1, p1, Ljnl;->e:I

    .line 114
    .line 115
    iput p1, v5, Lgjx;->c:I

    .line 116
    .line 117
    iget p1, v5, Lgjx;->b:I

    .line 118
    .line 119
    or-int/2addr p1, v4

    .line 120
    iput p1, v5, Lgjx;->b:I

    .line 121
    .line 122
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    check-cast p1, Lgjx;

    .line 127
    .line 128
    invoke-interface {v1, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 132
    .line 133
    invoke-interface {p0}, Lobe;->b()V

    .line 134
    .line 135
    .line 136
    sget-object p0, Lgkj;->a:Llph;

    .line 137
    .line 138
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Llpe;

    .line 143
    .line 144
    const-string p1, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$4"

    .line 145
    .line 146
    const/16 v0, 0x104

    .line 147
    .line 148
    invoke-interface {p0, p1, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    check-cast p0, Llpe;

    .line 153
    .line 154
    const-string p1, "Get Auto-update setting request completed"

    .line 155
    .line 156
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_3
    iget-object v0, p0, Lgki;->a:Lobe;

    .line 161
    .line 162
    check-cast p1, Lgkm;

    .line 163
    .line 164
    invoke-interface {v0, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 168
    .line 169
    invoke-interface {p0}, Lobe;->b()V

    .line 170
    .line 171
    .line 172
    sget-object p0, Lgkj;->a:Llph;

    .line 173
    .line 174
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    check-cast p0, Llpe;

    .line 179
    .line 180
    const-string p1, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$3"

    .line 181
    .line 182
    const/16 v0, 0xc5

    .line 183
    .line 184
    invoke-interface {p0, p1, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    check-cast p0, Llpe;

    .line 189
    .line 190
    const-string p1, "QueryLanguagePacks request completed."

    .line 191
    .line 192
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :cond_4
    check-cast p1, Lgjv;

    .line 197
    .line 198
    sget-object v0, Lgjt;->a:Lgjt;

    .line 199
    .line 200
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 205
    .line 206
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    if-nez v1, :cond_5

    .line 211
    .line 212
    invoke-virtual {v0}, Lmns;->o()V

    .line 213
    .line 214
    .line 215
    :cond_5
    iget-object v1, p0, Lgki;->a:Lobe;

    .line 216
    .line 217
    iget-object v5, v0, Lmns;->b:Lmnz;

    .line 218
    .line 219
    check-cast v5, Lgjt;

    .line 220
    .line 221
    iget v6, p1, Lgjv;->f:I

    .line 222
    .line 223
    iput v6, v5, Lgjt;->c:I

    .line 224
    .line 225
    iget v6, v5, Lgjt;->b:I

    .line 226
    .line 227
    or-int/2addr v4, v6

    .line 228
    iput v4, v5, Lgjt;->b:I

    .line 229
    .line 230
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    check-cast v0, Lgjt;

    .line 235
    .line 236
    invoke-interface {v1, v0}, Lobe;->d(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 240
    .line 241
    invoke-interface {p0}, Lobe;->b()V

    .line 242
    .line 243
    .line 244
    sget-object p0, Lgkj;->a:Llph;

    .line 245
    .line 246
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    check-cast p0, Llpe;

    .line 251
    .line 252
    const-string v0, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$1"

    .line 253
    .line 254
    const/16 v1, 0x66

    .line 255
    .line 256
    invoke-interface {p0, v0, v2, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    check-cast p0, Llpe;

    .line 261
    .line 262
    iget p1, p1, Lgjv;->f:I

    .line 263
    .line 264
    const-string v0, "Download request completed: %d"

    .line 265
    .line 266
    invoke-interface {p0, v0, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :cond_6
    check-cast p1, Ljava/lang/Void;

    .line 271
    .line 272
    sget-object p1, Lgkq;->a:Lgkq;

    .line 273
    .line 274
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 279
    .line 280
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-nez v0, :cond_7

    .line 285
    .line 286
    invoke-virtual {p1}, Lmns;->o()V

    .line 287
    .line 288
    .line 289
    :cond_7
    iget-object v0, p0, Lgki;->a:Lobe;

    .line 290
    .line 291
    iget-object v5, p1, Lmns;->b:Lmnz;

    .line 292
    .line 293
    check-cast v5, Lgkq;

    .line 294
    .line 295
    iput v1, v5, Lgkq;->c:I

    .line 296
    .line 297
    iget v1, v5, Lgkq;->b:I

    .line 298
    .line 299
    or-int/2addr v1, v4

    .line 300
    iput v1, v5, Lgkq;->b:I

    .line 301
    .line 302
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    check-cast p1, Lgkq;

    .line 307
    .line 308
    invoke-interface {v0, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    iget-object p0, p0, Lgki;->a:Lobe;

    .line 312
    .line 313
    invoke-interface {p0}, Lobe;->b()V

    .line 314
    .line 315
    .line 316
    sget-object p0, Lgkj;->a:Llph;

    .line 317
    .line 318
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 319
    .line 320
    .line 321
    move-result-object p0

    .line 322
    check-cast p0, Llpe;

    .line 323
    .line 324
    const-string p1, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$2"

    .line 325
    .line 326
    const/16 v0, 0x96

    .line 327
    .line 328
    invoke-interface {p0, p1, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 329
    .line 330
    .line 331
    move-result-object p0

    .line 332
    check-cast p0, Llpe;

    .line 333
    .line 334
    const-string p1, "Uninstall request completed."

    .line 335
    .line 336
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    return-void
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
