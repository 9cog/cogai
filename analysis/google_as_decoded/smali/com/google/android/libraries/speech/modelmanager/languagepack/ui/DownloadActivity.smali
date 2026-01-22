.class public final Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;
.super Ljrk;
.source "PG"


# static fields
.field public static final p:Llob;


# instance fields
.field public q:Lmar;

.field public r:J

.field public s:Loan;

.field public t:Lnzn;

.field public u:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->p:Llob;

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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljrk;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 8

    .line 1
    sget-object v0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->p:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llnz;

    .line 8
    .line 9
    const/16 v2, 0x2d

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity"

    .line 12
    .line 13
    const-string v4, "onCreate"

    .line 14
    .line 15
    const-string v5, "DownloadActivity.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llnz;

    .line 22
    .line 23
    const-string v2, "#onCreate"

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llnz;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-super {p0, p1}, Ljrk;->onCreate(Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcx;->h()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->getIntent()Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "com.google.recognition.extra.DISPLAY_NAME"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_4

    .line 45
    .line 46
    const-string v2, "com.google.recognition.extra.DOWNLOAD_SIZE"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_4

    .line 53
    .line 54
    const-string v2, "com.google.recognition.extra.REQUEST_ID"

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-nez v6, :cond_0

    .line 61
    .line 62
    goto/16 :goto_1

    .line 63
    .line 64
    :cond_0
    if-nez p1, :cond_3

    .line 65
    .line 66
    iget-object p1, p0, Lch;->f:Laaz;

    .line 67
    .line 68
    new-instance v0, Lnzn;

    .line 69
    .line 70
    invoke-static {p0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    new-instance v3, Lkxu;

    .line 74
    .line 75
    const/4 v4, 0x1

    .line 76
    invoke-direct {v3, p0, v4}, Lkxu;-><init>(Lah;I)V

    .line 77
    .line 78
    .line 79
    new-instance v5, Lkxu;

    .line 80
    .line 81
    const/4 v6, 0x0

    .line 82
    invoke-direct {v5, p0, v6}, Lkxu;-><init>(Lah;I)V

    .line 83
    .line 84
    .line 85
    invoke-static {v5}, Lhgz;->W(Llab;)Llab;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    sget-object v7, Lkxs;->a:Lkxs;

    .line 90
    .line 91
    invoke-direct {v0, p1, v3, v5, v7}, Lnzn;-><init>(Laaz;Llab;Llab;Lkxs;)V

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->t:Lnzn;

    .line 95
    .line 96
    new-instance p1, Lpac;

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    invoke-direct {p1, p0, v0}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 100
    .line 101
    .line 102
    iput-object p1, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->u:Lpac;

    .line 103
    .line 104
    iget-object v0, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->t:Lnzn;

    .line 105
    .line 106
    const-string v3, "Use an R.id value as the callbackId"

    .line 107
    .line 108
    invoke-static {v4, v3}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, v0, Lnzn;->c:Ljava/lang/Object;

    .line 112
    .line 113
    invoke-interface {v0}, Llab;->a()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lkyb;

    .line 118
    .line 119
    invoke-static {}, Lkyb;->g()V

    .line 120
    .line 121
    .line 122
    iget-boolean v3, v0, Lkyb;->f:Z

    .line 123
    .line 124
    xor-int/2addr v3, v4

    .line 125
    const-string v5, "Callbacks must be registered in onCreate()."

    .line 126
    .line 127
    invoke-static {v3, v5}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object v3, v0, Lkyb;->a:Lqb;

    .line 131
    .line 132
    const v5, 0x7f0a0179

    .line 133
    .line 134
    .line 135
    invoke-static {v3, v5}, Lqc;->a(Lqb;I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    if-nez v3, :cond_1

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_1
    move v4, v6

    .line 143
    :goto_0
    const-string v3, "Callback already registered."

    .line 144
    .line 145
    invoke-static {v4, v3}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object v0, v0, Lkyb;->a:Lqb;

    .line 149
    .line 150
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v5, p1}, Lqb;->d(ILjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    const-wide/16 v3, 0x0

    .line 157
    .line 158
    invoke-virtual {v1, v2, v3, v4}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 159
    .line 160
    .line 161
    move-result-wide v2

    .line 162
    iput-wide v2, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->r:J

    .line 163
    .line 164
    new-instance p1, Ljri;

    .line 165
    .line 166
    invoke-direct {p1}, Ljri;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-eqz v0, :cond_2

    .line 174
    .line 175
    invoke-virtual {v0}, Landroid/os/Bundle;->isEmpty()Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-nez v1, :cond_2

    .line 180
    .line 181
    invoke-virtual {p1, v0}, Lac;->aa(Landroid/os/Bundle;)V

    .line 182
    .line 183
    .line 184
    :cond_2
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    const-string v0, "DownloadDialogFragment"

    .line 189
    .line 190
    invoke-virtual {p1, p0, v0}, Lw;->p(Lbd;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :cond_3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    check-cast p0, Llnz;

    .line 199
    .line 200
    const/16 p1, 0x3c

    .line 201
    .line 202
    invoke-interface {p0, v3, v4, p1, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    check-cast p0, Llnz;

    .line 207
    .line 208
    const-string p1, "Download dialog should have been created"

    .line 209
    .line 210
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :cond_4
    :goto_1
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    check-cast p1, Llnz;

    .line 219
    .line 220
    const/16 v0, 0x36

    .line 221
    .line 222
    invoke-interface {p1, v3, v4, v0, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    check-cast p1, Llnz;

    .line 227
    .line 228
    const-string v0, "Display name, download size and request id must be specified"

    .line 229
    .line 230
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0}, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->finish()V

    .line 234
    .line 235
    .line 236
    return-void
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

.method public final r()V
    .locals 6

    .line 1
    sget-object v0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->p:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const-string v1, "onCancelClicked"

    .line 10
    .line 11
    const/16 v2, 0x61

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity"

    .line 14
    .line 15
    const-string v4, "DownloadActivity.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    const-string v1, "#onCancelClicked"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Ljru;->a:Ljru;

    .line 29
    .line 30
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-wide v1, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->r:J

    .line 35
    .line 36
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 37
    .line 38
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_0

    .line 43
    .line 44
    invoke-virtual {v0}, Lmns;->o()V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 48
    .line 49
    move-object v4, v3

    .line 50
    check-cast v4, Ljru;

    .line 51
    .line 52
    iget v5, v4, Ljru;->b:I

    .line 53
    .line 54
    or-int/lit8 v5, v5, 0x1

    .line 55
    .line 56
    iput v5, v4, Ljru;->b:I

    .line 57
    .line 58
    iput-wide v1, v4, Ljru;->c:J

    .line 59
    .line 60
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, Lmns;->o()V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 70
    .line 71
    check-cast v1, Ljru;

    .line 72
    .line 73
    const/4 v2, 0x2

    .line 74
    iput v2, v1, Ljru;->d:I

    .line 75
    .line 76
    iget v3, v1, Ljru;->b:I

    .line 77
    .line 78
    or-int/2addr v2, v3

    .line 79
    iput v2, v1, Ljru;->b:I

    .line 80
    .line 81
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Ljru;

    .line 86
    .line 87
    iget-object v1, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->s:Loan;

    .line 88
    .line 89
    invoke-virtual {v1, v0}, Loan;->b(Ljru;)Lman;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    new-instance v2, Ljrg;

    .line 94
    .line 95
    invoke-direct {v2}, Ljrg;-><init>()V

    .line 96
    .line 97
    .line 98
    iget-object v3, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->q:Lmar;

    .line 99
    .line 100
    invoke-static {v1, v2, v3}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    iget-object v2, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->t:Lnzn;

    .line 105
    .line 106
    new-instance v3, Lbdy;

    .line 107
    .line 108
    const/4 v4, 0x0

    .line 109
    invoke-direct {v3, v1, v4}, Lbdy;-><init>(Ljava/lang/Object;[B)V

    .line 110
    .line 111
    .line 112
    iget-object p0, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->u:Lpac;

    .line 113
    .line 114
    new-instance v1, Lcom/google/protobuf/contrib/android/ProtoParsers$InternalDontUse;

    .line 115
    .line 116
    invoke-direct {v1, v4, v0}, Lcom/google/protobuf/contrib/android/ProtoParsers$InternalDontUse;-><init>([BLmpk;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2, v3, p0, v1}, Lnzn;->ad(Lbdy;Lpac;Landroid/os/Parcelable;)V

    .line 120
    .line 121
    .line 122
    return-void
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
.end method
