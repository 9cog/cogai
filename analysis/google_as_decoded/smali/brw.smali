.class public final synthetic Lbrw;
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
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;Landroid/app/contentsuggestions/ClassificationsRequest;Landroid/app/contentsuggestions/ContentSuggestionsManager$ClassificationsCallback;I)V
    .locals 0

    .line 1
    iput p4, p0, Lbrw;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbrw;->a:Ljava/lang/Object;

    iput-object p2, p0, Lbrw;->b:Ljava/lang/Object;

    iput-object p3, p0, Lbrw;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;Landroid/app/contentsuggestions/SelectionsRequest;Landroid/app/contentsuggestions/ContentSuggestionsManager$SelectionsCallback;I)V
    .locals 0

    .line 2
    iput p4, p0, Lbrw;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbrw;->a:Ljava/lang/Object;

    iput-object p2, p0, Lbrw;->c:Ljava/lang/Object;

    iput-object p3, p0, Lbrw;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;Ljava/lang/String;Landroid/os/Bundle;I)V
    .locals 0

    .line 3
    iput p4, p0, Lbrw;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbrw;->c:Ljava/lang/Object;

    iput-object p2, p0, Lbrw;->a:Ljava/lang/Object;

    iput-object p3, p0, Lbrw;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Lbrw;->d:I

    .line 2
    .line 3
    const-string v1, "AiAiContentSuggestionsService.java"

    .line 4
    .line 5
    const-string v2, "com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService"

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v0, v3, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, Lbrw;->b:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v3, p0, Lbrw;->c:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object p0, p0, Lbrw;->a:Ljava/lang/Object;

    .line 17
    .line 18
    :try_start_0
    move-object v4, v3

    .line 19
    check-cast v4, Landroid/app/contentsuggestions/SelectionsRequest;

    .line 20
    .line 21
    invoke-virtual {v4}, Landroid/app/contentsuggestions/SelectionsRequest;->getExtras()Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->a:Llph;

    .line 28
    .line 29
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Llpe;

    .line 34
    .line 35
    const-string v3, "onSuggestContentSelections"

    .line 36
    .line 37
    const/16 v4, 0x5c

    .line 38
    .line 39
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Llpe;

    .line 44
    .line 45
    const-string v1, "Suggest content selections request.getExtras() is null"

    .line 46
    .line 47
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    move-object v1, v3

    .line 52
    check-cast v1, Landroid/app/contentsuggestions/SelectionsRequest;

    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/app/contentsuggestions/SelectionsRequest;->getExtras()Landroid/os/Bundle;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    const-string v2, "is_robin_request"

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-virtual {v1, v2, v4}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    move-object v2, p0

    .line 66
    check-cast v2, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;

    .line 67
    .line 68
    iget-object v2, v2, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->c:Lnco;

    .line 69
    .line 70
    invoke-interface {v2}, Lnco;->a()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Lj$/util/Optional;

    .line 75
    .line 76
    invoke-virtual {v2}, Lj$/util/Optional;->isPresent()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    if-nez v1, :cond_1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    move-object v0, p0

    .line 86
    check-cast v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;

    .line 87
    .line 88
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->c:Lnco;

    .line 89
    .line 90
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lj$/util/Optional;

    .line 95
    .line 96
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Lbox;

    .line 101
    .line 102
    invoke-interface {v0}, Lbox;->a()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_2
    :goto_0
    move-object v1, p0

    .line 107
    check-cast v1, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;

    .line 108
    .line 109
    iget-object v1, v1, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->b:Lnco;

    .line 110
    .line 111
    invoke-interface {v1}, Lnco;->a()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Lgby;

    .line 116
    .line 117
    check-cast v3, Landroid/app/contentsuggestions/SelectionsRequest;

    .line 118
    .line 119
    invoke-virtual {v3}, Landroid/app/contentsuggestions/SelectionsRequest;->getExtras()Landroid/os/Bundle;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    new-instance v3, Lfrc;

    .line 124
    .line 125
    invoke-direct {v3, v0}, Lfrc;-><init>(Landroid/app/contentsuggestions/ContentSuggestionsManager$SelectionsCallback;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v1, v2, v3}, Lgby;->d(Landroid/os/Bundle;Lfrc;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :catch_0
    move-exception v0

    .line 133
    move-object v7, v0

    .line 134
    check-cast p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;

    .line 135
    .line 136
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->d:Lnco;

    .line 137
    .line 138
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Legv;

    .line 143
    .line 144
    const-string v0, "Overview.onSuggestContentSelections.RemoteException"

    .line 145
    .line 146
    invoke-interface {p0, v0}, Legv;->b(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    sget-object p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->a:Llph;

    .line 150
    .line 151
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    const-string v4, "onSuggestContentSelections"

    .line 156
    .line 157
    const/16 v5, 0x72

    .line 158
    .line 159
    const-string v2, "Unknown error in suggestContentSelections"

    .line 160
    .line 161
    const-string v3, "com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService"

    .line 162
    .line 163
    const-string v6, "AiAiContentSuggestionsService.java"

    .line 164
    .line 165
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_3
    iget-object v0, p0, Lbrw;->b:Ljava/lang/Object;

    .line 170
    .line 171
    iget-object v1, p0, Lbrw;->a:Ljava/lang/Object;

    .line 172
    .line 173
    iget-object p0, p0, Lbrw;->c:Ljava/lang/Object;

    .line 174
    .line 175
    :try_start_1
    move-object v2, p0

    .line 176
    check-cast v2, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;

    .line 177
    .line 178
    iget-object v2, v2, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->b:Lnco;

    .line 179
    .line 180
    invoke-interface {v2}, Lnco;->a()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    check-cast v2, Lgby;

    .line 185
    .line 186
    check-cast v1, Ljava/lang/String;

    .line 187
    .line 188
    check-cast v0, Landroid/os/Bundle;

    .line 189
    .line 190
    invoke-interface {v2, v1, v0}, Lgby;->a(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :catch_1
    move-exception v0

    .line 195
    move-object v7, v0

    .line 196
    check-cast p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;

    .line 197
    .line 198
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->d:Lnco;

    .line 199
    .line 200
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    check-cast p0, Legv;

    .line 205
    .line 206
    const-string v0, "Overview.onNotifyInteraction.RemoteException"

    .line 207
    .line 208
    invoke-interface {p0, v0}, Legv;->b(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    sget-object p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->a:Llph;

    .line 212
    .line 213
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    const-string v4, "onNotifyInteraction"

    .line 218
    .line 219
    const/16 v5, 0x9c

    .line 220
    .line 221
    const-string v2, "Unknown error in notifyInteraction"

    .line 222
    .line 223
    const-string v3, "com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService"

    .line 224
    .line 225
    const-string v6, "AiAiContentSuggestionsService.java"

    .line 226
    .line 227
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :cond_4
    iget-object v0, p0, Lbrw;->c:Ljava/lang/Object;

    .line 232
    .line 233
    iget-object v3, p0, Lbrw;->b:Ljava/lang/Object;

    .line 234
    .line 235
    iget-object p0, p0, Lbrw;->a:Ljava/lang/Object;

    .line 236
    .line 237
    :try_start_2
    move-object v4, v3

    .line 238
    check-cast v4, Landroid/app/contentsuggestions/ClassificationsRequest;

    .line 239
    .line 240
    invoke-virtual {v4}, Landroid/app/contentsuggestions/ClassificationsRequest;->getExtras()Landroid/os/Bundle;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    if-nez v4, :cond_5

    .line 245
    .line 246
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->a:Llph;

    .line 247
    .line 248
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    check-cast v0, Llpe;

    .line 253
    .line 254
    const-string v3, "onClassifyContentSelections"

    .line 255
    .line 256
    const/16 v4, 0x80

    .line 257
    .line 258
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    check-cast v0, Llpe;

    .line 263
    .line 264
    const-string v1, "Classify content selections request.getExtras() is null"

    .line 265
    .line 266
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :cond_5
    move-object v1, p0

    .line 271
    check-cast v1, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;

    .line 272
    .line 273
    iget-object v1, v1, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->b:Lnco;

    .line 274
    .line 275
    invoke-interface {v1}, Lnco;->a()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    check-cast v1, Lgby;

    .line 280
    .line 281
    check-cast v3, Landroid/app/contentsuggestions/ClassificationsRequest;

    .line 282
    .line 283
    invoke-virtual {v3}, Landroid/app/contentsuggestions/ClassificationsRequest;->getExtras()Landroid/os/Bundle;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    new-instance v3, Lfrd;

    .line 288
    .line 289
    invoke-direct {v3, v0}, Lfrd;-><init>(Landroid/app/contentsuggestions/ContentSuggestionsManager$ClassificationsCallback;)V

    .line 290
    .line 291
    .line 292
    invoke-interface {v1, v2, v3}, Lgby;->c(Landroid/os/Bundle;Lfrd;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :catch_2
    move-exception v0

    .line 297
    move-object v7, v0

    .line 298
    check-cast p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;

    .line 299
    .line 300
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->d:Lnco;

    .line 301
    .line 302
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object p0

    .line 306
    check-cast p0, Legv;

    .line 307
    .line 308
    const-string v0, "Overview.onClassifyContentSelections.RemoteException"

    .line 309
    .line 310
    invoke-interface {p0, v0}, Legv;->b(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    sget-object p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->a:Llph;

    .line 314
    .line 315
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    const-string v4, "onClassifyContentSelections"

    .line 320
    .line 321
    const/16 v5, 0x8d

    .line 322
    .line 323
    const-string v2, "Unknown error in classifyContentSelections"

    .line 324
    .line 325
    const-string v3, "com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService"

    .line 326
    .line 327
    const-string v6, "AiAiContentSuggestionsService.java"

    .line 328
    .line 329
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 330
    .line 331
    .line 332
    return-void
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
