.class public final Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;
.super Lepq;
.source "PG"


# instance fields
.field public q:Lept;

.field public r:Lepu;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lepq;-><init>()V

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
    .locals 10

    .line 1
    invoke-super {p0, p1}, Lepq;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->setTranslucent(Z)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->getWindow()Landroid/view/Window;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcx;->h()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->getIntent()Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "trigger_id"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->getIntent()Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "api_key"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_d

    .line 49
    .line 50
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_c

    .line 55
    .line 56
    const p1, 0x7f0d0024

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lni;->setContentView(I)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->q:Lept;

    .line 63
    .line 64
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->r:Lepu;

    .line 65
    .line 66
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    sget-object v2, Lkbk;->a:Lkbk;

    .line 70
    .line 71
    new-instance v2, Lkgj;

    .line 72
    .line 73
    invoke-direct {v2}, Lkgj;-><init>()V

    .line 74
    .line 75
    .line 76
    sget-object v3, Lkcr;->b:Landroid/content/Context;

    .line 77
    .line 78
    if-nez v3, :cond_1

    .line 79
    .line 80
    sget-object v3, Lkcr;->a:Ljava/lang/Object;

    .line 81
    .line 82
    monitor-enter v3

    .line 83
    :try_start_0
    sget-object v4, Lkcr;->b:Landroid/content/Context;

    .line 84
    .line 85
    if-nez v4, :cond_0

    .line 86
    .line 87
    sput-object p0, Lkcr;->b:Landroid/content/Context;

    .line 88
    .line 89
    :cond_0
    monitor-exit v3

    .line 90
    goto :goto_0

    .line 91
    :catchall_0
    move-exception p0

    .line 92
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    throw p0

    .line 94
    :cond_1
    :goto_0
    sput-object v2, Lkcr;->c:Lkgj;

    .line 95
    .line 96
    sget-wide v2, Lkcu;->a:J

    .line 97
    .line 98
    new-instance v2, Lbdy;

    .line 99
    .line 100
    const/4 v3, 0x0

    .line 101
    invoke-direct {v2, v0, v3}, Lbdy;-><init>(Ljava/lang/Object;[B)V

    .line 102
    .line 103
    .line 104
    sget-object v0, Lkcr;->c:Lkgj;

    .line 105
    .line 106
    sget-object v0, Lkcr;->b:Landroid/content/Context;

    .line 107
    .line 108
    invoke-static {}, Lkcr;->d()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sget-object v3, Lkcr;->c:Lkgj;

    .line 116
    .line 117
    sget-object v3, Lkcr;->b:Landroid/content/Context;

    .line 118
    .line 119
    const-string v3, "com.google.android.surveys.testapp,com.android.chrome,com.google.android.apps.chrome,com.google.android.apps.chrome.tests,com.chrome.canary,com.chrome.dev,com.chrome.beta,com.google.android.calendar,com.google.android.as,com.google.android.apps.docs.editors.docs,com.google.android.apps.docs.editors.slides,com.google.android.apps.docs.editors.sheets"

    .line 120
    .line 121
    invoke-static {v0, v3}, Lkcu;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_b

    .line 126
    .line 127
    sget-object v0, Lkbi;->a:Lkbi;

    .line 128
    .line 129
    iput-object v2, v0, Lkbi;->c:Lbdy;

    .line 130
    .line 131
    new-instance v0, Lhfc;

    .line 132
    .line 133
    invoke-direct {v0}, Lhfc;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-static {}, Llzt;->e()Llzt;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    iput-object v0, v2, Llzt;->a:Ljava/lang/Object;

    .line 141
    .line 142
    new-instance v3, Lhfc;

    .line 143
    .line 144
    invoke-direct {v3}, Lhfc;-><init>()V

    .line 145
    .line 146
    .line 147
    iget-object v4, p0, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->r:Lepu;

    .line 148
    .line 149
    if-eqz v4, :cond_a

    .line 150
    .line 151
    if-eqz v7, :cond_9

    .line 152
    .line 153
    if-eqz v8, :cond_8

    .line 154
    .line 155
    iget-object v9, p0, Lni;->h:Lol;

    .line 156
    .line 157
    if-eqz v9, :cond_7

    .line 158
    .line 159
    new-instance v0, Leps;

    .line 160
    .line 161
    move-object v2, v0

    .line 162
    move-object v5, p0

    .line 163
    move-object v6, p0

    .line 164
    invoke-direct/range {v2 .. v9}, Leps;-><init>(Lhfc;Lepu;Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lol;)V

    .line 165
    .line 166
    .line 167
    iget-object p0, v0, Leps;->a:Lepu;

    .line 168
    .line 169
    check-cast p0, Leqb;

    .line 170
    .line 171
    iget-object v2, p0, Leqb;->b:Ljava/util/List;

    .line 172
    .line 173
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 174
    .line 175
    .line 176
    iget-object v2, p0, Leqb;->c:Ljava/util/List;

    .line 177
    .line 178
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 179
    .line 180
    .line 181
    iget-object p0, p0, Leqb;->d:Ljava/util/List;

    .line 182
    .line 183
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 184
    .line 185
    .line 186
    iget-object p0, v0, Leps;->c:Landroid/content/Context;

    .line 187
    .line 188
    iget-object v2, v0, Leps;->d:Ljava/lang/String;

    .line 189
    .line 190
    if-eqz p0, :cond_6

    .line 191
    .line 192
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-nez v3, :cond_5

    .line 197
    .line 198
    new-instance v3, Leqc;

    .line 199
    .line 200
    check-cast p1, Leqe;

    .line 201
    .line 202
    invoke-direct {v3, p1, v0}, Leqc;-><init>(Leqe;Leps;)V

    .line 203
    .line 204
    .line 205
    iget-object p1, v0, Leps;->e:Ljava/lang/String;

    .line 206
    .line 207
    new-instance v0, Lmpe;

    .line 208
    .line 209
    invoke-direct {v0, p0, v2, v3, p1}, Lmpe;-><init>(Landroid/content/Context;Ljava/lang/String;Leqc;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    iget-object p0, v0, Lmpe;->c:Ljava/lang/Object;

    .line 213
    .line 214
    sget-object p1, Lkbk;->a:Lkbk;

    .line 215
    .line 216
    check-cast p0, Ljava/lang/String;

    .line 217
    .line 218
    invoke-static {p0}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    iput-object p0, p1, Lkbk;->h:Ljava/lang/String;

    .line 223
    .line 224
    iget-object p0, p1, Lkbk;->h:Ljava/lang/String;

    .line 225
    .line 226
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 227
    .line 228
    .line 229
    iget-object p0, p1, Lkbk;->h:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {p1, v0, p0}, Lkbk;->e(Lmpe;Ljava/lang/String;)Lkcj;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    sget-object v2, Lnek;->a:Lnek;

    .line 236
    .line 237
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    iget-object v3, p1, Lkbk;->h:Ljava/lang/String;

    .line 242
    .line 243
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 244
    .line 245
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    if-nez v4, :cond_2

    .line 250
    .line 251
    invoke-virtual {v2}, Lmns;->o()V

    .line 252
    .line 253
    .line 254
    :cond_2
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 255
    .line 256
    move-object v5, v4

    .line 257
    check-cast v5, Lnek;

    .line 258
    .line 259
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    iput-object v3, v5, Lnek;->b:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    if-nez v3, :cond_3

    .line 269
    .line 270
    invoke-virtual {v2}, Lmns;->o()V

    .line 271
    .line 272
    .line 273
    :cond_3
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 274
    .line 275
    check-cast v3, Lnek;

    .line 276
    .line 277
    const/4 v4, 0x4

    .line 278
    invoke-static {v4}, La;->H(I)I

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    iput v4, v3, Lnek;->c:I

    .line 283
    .line 284
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    check-cast v2, Lnek;

    .line 289
    .line 290
    const-string v3, "AIzaSyBmGDOmYcGmylWMKTdQxmf5vXWAuybv7qA"

    .line 291
    .line 292
    invoke-virtual {p1, v0, v3}, Lkbk;->e(Lmpe;Ljava/lang/String;)Lkcj;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    new-instance v4, Lkbj;

    .line 297
    .line 298
    invoke-direct {v4, p1, v0, p0}, Lkbj;-><init>(Lkbk;Lmpe;Lkcj;)V

    .line 299
    .line 300
    .line 301
    if-nez v2, :cond_4

    .line 302
    .line 303
    const-string p0, "NetworkCallerHttp"

    .line 304
    .line 305
    const-string p1, "Survey startup config request was null"

    .line 306
    .line 307
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :cond_4
    invoke-static {}, Lkbv;->a()Ljava/util/concurrent/Executor;

    .line 312
    .line 313
    .line 314
    move-result-object p0

    .line 315
    new-instance p1, Lkbz;

    .line 316
    .line 317
    invoke-direct {p1, v3, v2, v4, v1}, Lkbz;-><init>(Lkcj;Lnek;Lkbj;I)V

    .line 318
    .line 319
    .line 320
    invoke-interface {p0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 325
    .line 326
    const-string p1, "Trigger ID cannot be null or empty."

    .line 327
    .line 328
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    throw p0

    .line 332
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 333
    .line 334
    const-string p1, "Client context is not set."

    .line 335
    .line 336
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    throw p0

    .line 340
    :cond_7
    new-instance p0, Ljava/lang/NullPointerException;

    .line 341
    .line 342
    const-string p1, "Null activityResultRegistry"

    .line 343
    .line 344
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    throw p0

    .line 348
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 349
    .line 350
    const-string p1, "Null apiKey"

    .line 351
    .line 352
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    throw p0

    .line 356
    :cond_9
    new-instance p0, Ljava/lang/NullPointerException;

    .line 357
    .line 358
    const-string p1, "Null triggerId"

    .line 359
    .line 360
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    throw p0

    .line 364
    :cond_a
    new-instance p0, Ljava/lang/NullPointerException;

    .line 365
    .line 366
    const-string p1, "Null surveyManagerClient"

    .line 367
    .line 368
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw p0

    .line 372
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 373
    .line 374
    const-string p1, "Error, need to be on the allowed list to use the HttpClient."

    .line 375
    .line 376
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    throw p0

    .line 380
    :cond_c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 381
    .line 382
    const-string p1, "apiKey cannot be empty"

    .line 383
    .line 384
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw p0

    .line 388
    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 389
    .line 390
    const-string p1, "triggerId cannot be empty"

    .line 391
    .line 392
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    throw p0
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

.method protected final onPause()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0, v0}, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->overridePendingTransition(II)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Lepq;->onPause()V

    .line 12
    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method protected final onStart()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lcom/google/android/apps/miphone/aiai/common/survey/impl/SurveyActivity;->overridePendingTransition(II)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Lepq;->onStart()V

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
.end method
