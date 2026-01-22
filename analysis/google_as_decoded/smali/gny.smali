.class public final synthetic Lgny;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lgoe;Landroid/service/textclassifier/TextClassifierService$Callback;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lgny;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgny;->a:Ljava/lang/Object;

    iput-object p2, p0, Lgny;->c:Ljava/lang/Object;

    iput-object p3, p0, Lgny;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lgoe;Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lgny;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgny;->b:Ljava/lang/Object;

    iput-object p2, p0, Lgny;->c:Ljava/lang/Object;

    iput-object p3, p0, Lgny;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lgoe;Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;I[B)V
    .locals 0

    .line 3
    iput p4, p0, Lgny;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgny;->a:Ljava/lang/Object;

    iput-object p2, p0, Lgny;->b:Ljava/lang/Object;

    iput-object p3, p0, Lgny;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lgoe;Ljava/lang/String;Ljava/lang/Throwable;I)V
    .locals 0

    .line 4
    iput p4, p0, Lgny;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgny;->c:Ljava/lang/Object;

    iput-object p2, p0, Lgny;->b:Ljava/lang/Object;

    iput-object p3, p0, Lgny;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Lgny;->d:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_9

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_6

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq v0, v3, :cond_4

    .line 11
    .line 12
    const/4 v4, 0x3

    .line 13
    if-eq v0, v4, :cond_2

    .line 14
    .line 15
    const/4 v4, 0x4

    .line 16
    if-eq v0, v4, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    if-eq v0, v2, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lgny;->b:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v2, p0, Lgny;->a:Ljava/lang/Object;

    .line 24
    .line 25
    new-instance v3, Lgoc;

    .line 26
    .line 27
    check-cast v2, Lgoe;

    .line 28
    .line 29
    invoke-direct {v3, v2, v0, v1}, Lgoc;-><init>(Lgoe;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lgny;->c:Ljava/lang/Object;

    .line 33
    .line 34
    const-string v0, "onGenerateLinks"

    .line 35
    .line 36
    invoke-virtual {v2, p0, v3, v0}, Lgoe;->q(Landroid/service/textclassifier/TextClassifierService$Callback;Ljava/util/concurrent/Callable;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-object v0, p0, Lgny;->b:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v1, p0, Lgny;->a:Ljava/lang/Object;

    .line 43
    .line 44
    new-instance v2, Lgoc;

    .line 45
    .line 46
    check-cast v1, Lgoe;

    .line 47
    .line 48
    invoke-direct {v2, v1, v0, v3}, Lgoc;-><init>(Lgoe;Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lgny;->c:Ljava/lang/Object;

    .line 52
    .line 53
    const-string v0, "onDetectLanguage"

    .line 54
    .line 55
    invoke-virtual {v1, p0, v2, v0}, Lgoe;->q(Landroid/service/textclassifier/TextClassifierService$Callback;Ljava/util/concurrent/Callable;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    iget-object v0, p0, Lgny;->b:Ljava/lang/Object;

    .line 60
    .line 61
    iget-object v1, p0, Lgny;->a:Ljava/lang/Object;

    .line 62
    .line 63
    new-instance v3, Lgoc;

    .line 64
    .line 65
    check-cast v1, Lgoe;

    .line 66
    .line 67
    invoke-direct {v3, v1, v0, v2}, Lgoc;-><init>(Lgoe;Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Lgny;->c:Ljava/lang/Object;

    .line 71
    .line 72
    const-string v0, "onSuggestConversationActions"

    .line 73
    .line 74
    invoke-virtual {v1, p0, v3, v0}, Lgoe;->q(Landroid/service/textclassifier/TextClassifierService$Callback;Ljava/util/concurrent/Callable;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    iget-object v0, p0, Lgny;->b:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lgoe;

    .line 81
    .line 82
    invoke-virtual {v0}, Lgoe;->r()V

    .line 83
    .line 84
    .line 85
    iget-object v0, v0, Lgoe;->h:Llgq;

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    :goto_0
    if-ge v1, v2, :cond_3

    .line 92
    .line 93
    iget-object v3, p0, Lgny;->a:Ljava/lang/Object;

    .line 94
    .line 95
    iget-object v4, p0, Lgny;->c:Ljava/lang/Object;

    .line 96
    .line 97
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    check-cast v5, Lgov;

    .line 102
    .line 103
    check-cast v4, Landroid/view/textclassifier/TextClassificationSessionId;

    .line 104
    .line 105
    invoke-interface {v5, v4, v3}, Lgov;->b(Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    add-int/lit8 v1, v1, 0x1

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    return-void

    .line 112
    :cond_4
    iget-object v0, p0, Lgny;->b:Ljava/lang/Object;

    .line 113
    .line 114
    if-eqz v0, :cond_5

    .line 115
    .line 116
    iget-object v2, p0, Lgny;->c:Ljava/lang/Object;

    .line 117
    .line 118
    iget-object p0, p0, Lgny;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast p0, Lgoe;

    .line 121
    .line 122
    iget-object v3, p0, Lgoe;->i:Lpz;

    .line 123
    .line 124
    invoke-virtual {v3, v0, v2}, Lpz;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    check-cast v0, Landroid/view/textclassifier/TextClassificationSessionId;

    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/view/textclassifier/TextClassificationSessionId;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    check-cast v2, Landroid/view/textclassifier/TextClassificationContext;

    .line 146
    .line 147
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassificationContext;->getPackageName()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    iget-object v5, p0, Lgoe;->e:Lbkp;

    .line 152
    .line 153
    invoke-interface {v5, v4, v2}, Lbkp;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0}, Landroid/view/textclassifier/TextClassificationSessionId;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    iget-object v2, p0, Lgoe;->e:Lbkp;

    .line 161
    .line 162
    const-string v4, "aiaitc-"

    .line 163
    .line 164
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-interface {v2, v0, v3}, Lbkp;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iget-object p0, p0, Lgoe;->g:Llgq;

    .line 172
    .line 173
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    :goto_1
    if-ge v1, v0, :cond_5

    .line 178
    .line 179
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    check-cast v2, Lgnx;

    .line 184
    .line 185
    invoke-interface {v2}, Lgnx;->a()V

    .line 186
    .line 187
    .line 188
    add-int/lit8 v1, v1, 0x1

    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_5
    return-void

    .line 192
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string v1, "AiaiTextClassifier."

    .line 195
    .line 196
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    iget-object v1, p0, Lgny;->b:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v1, Ljava/lang/String;

    .line 202
    .line 203
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v1, ".Failed"

    .line 207
    .line 208
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    iget-object v1, p0, Lgny;->c:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v1, Lgoe;

    .line 218
    .line 219
    iget-object v2, v1, Lgoe;->c:Legv;

    .line 220
    .line 221
    invoke-interface {v2, v0}, Legv;->b(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    iget-object v0, v1, Lgoe;->l:Lnzn;

    .line 225
    .line 226
    iget-object v1, v0, Lnzn;->b:Ljava/lang/Object;

    .line 227
    .line 228
    invoke-interface {v1}, Lfmj;->a()Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    iget-object p0, p0, Lgny;->a:Ljava/lang/Object;

    .line 233
    .line 234
    if-nez v1, :cond_7

    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_7
    iget-object v1, v0, Lnzn;->a:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v1, Ljava/util/Random;

    .line 240
    .line 241
    const/16 v2, 0x64

    .line 242
    .line 243
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    iget-object v0, v0, Lnzn;->c:Ljava/lang/Object;

    .line 248
    .line 249
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    check-cast v0, Lehv;

    .line 254
    .line 255
    iget v0, v0, Lehv;->a:I

    .line 256
    .line 257
    if-lt v1, v0, :cond_8

    .line 258
    .line 259
    :goto_2
    sget-object v0, Lfkx;->a:Llph;

    .line 260
    .line 261
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    move-object v7, p0

    .line 266
    check-cast v7, Ljava/lang/Throwable;

    .line 267
    .line 268
    const-string v4, "reportCrash"

    .line 269
    .line 270
    const/16 v5, 0x27

    .line 271
    .line 272
    const-string v2, "Today is your lucky day! SampledSilentFeedback decided not to crash."

    .line 273
    .line 274
    const-string v3, "com/google/android/apps/miphone/aiai/common/logging/feedback/impl/SampledSilentFeedback"

    .line 275
    .line 276
    const-string v6, "SampledSilentFeedback.java"

    .line 277
    .line 278
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    :cond_8
    new-instance v0, Leef;

    .line 283
    .line 284
    check-cast p0, Ljava/lang/Throwable;

    .line 285
    .line 286
    invoke-direct {v0, p0}, Leef;-><init>(Ljava/lang/Throwable;)V

    .line 287
    .line 288
    .line 289
    throw v0

    .line 290
    :cond_9
    iget-object v0, p0, Lgny;->a:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v0, Lgoe;

    .line 293
    .line 294
    invoke-virtual {v0}, Lgoe;->r()V

    .line 295
    .line 296
    .line 297
    iget-object v2, v0, Lgoe;->h:Llgq;

    .line 298
    .line 299
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    :goto_3
    iget-object v4, p0, Lgny;->c:Ljava/lang/Object;

    .line 304
    .line 305
    iget-object v5, p0, Lgny;->b:Ljava/lang/Object;

    .line 306
    .line 307
    if-ge v1, v3, :cond_a

    .line 308
    .line 309
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    check-cast v6, Lgov;

    .line 314
    .line 315
    check-cast v5, Landroid/view/textclassifier/TextClassificationSessionId;

    .line 316
    .line 317
    check-cast v4, Landroid/view/textclassifier/SelectionEvent;

    .line 318
    .line 319
    invoke-interface {v6, v5, v4}, Lgov;->a(Landroid/view/textclassifier/TextClassificationSessionId;Landroid/view/textclassifier/SelectionEvent;)V

    .line 320
    .line 321
    .line 322
    add-int/lit8 v1, v1, 0x1

    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_a
    if-eqz v5, :cond_b

    .line 326
    .line 327
    move-object p0, v4

    .line 328
    check-cast p0, Landroid/view/textclassifier/SelectionEvent;

    .line 329
    .line 330
    invoke-virtual {p0}, Landroid/view/textclassifier/SelectionEvent;->getEventType()I

    .line 331
    .line 332
    .line 333
    move-result p0

    .line 334
    const/16 v1, 0x69

    .line 335
    .line 336
    if-ne p0, v1, :cond_b

    .line 337
    .line 338
    iget-object p0, v0, Lgoe;->e:Lbkp;

    .line 339
    .line 340
    check-cast v5, Landroid/view/textclassifier/TextClassificationSessionId;

    .line 341
    .line 342
    invoke-virtual {v5}, Landroid/view/textclassifier/TextClassificationSessionId;->toString()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-interface {p0, v1}, Lbkp;->d(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    :cond_b
    iget-object p0, v0, Lgoe;->c:Legv;

    .line 350
    .line 351
    invoke-interface {p0}, Legv;->c()Ldph;

    .line 352
    .line 353
    .line 354
    check-cast v4, Landroid/view/textclassifier/SelectionEvent;

    .line 355
    .line 356
    invoke-virtual {v4}, Landroid/view/textclassifier/SelectionEvent;->getEventType()I

    .line 357
    .line 358
    .line 359
    sget-object p0, Lgoe;->a:Llph;

    .line 360
    .line 361
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 362
    .line 363
    .line 364
    move-result-object p0

    .line 365
    const-string v1, "onSelectionEvent"

    .line 366
    .line 367
    const/16 v2, 0xdb

    .line 368
    .line 369
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 370
    .line 371
    const-string v4, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 372
    .line 373
    invoke-interface {p0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 374
    .line 375
    .line 376
    move-result-object p0

    .line 377
    check-cast p0, Llpe;

    .line 378
    .line 379
    iget-object v0, v0, Lgoe;->c:Legv;

    .line 380
    .line 381
    const-string v1, "AiaiTextClassifier.SelectionEventByEventType: %s"

    .line 382
    .line 383
    invoke-interface {v0}, Legv;->c()Ldph;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    invoke-interface {p0, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    return-void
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
