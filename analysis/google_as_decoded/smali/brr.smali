.class public final synthetic Lbrr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;Ljava/lang/Object;Landroid/view/contentcapture/ContentCaptureSessionId;I)V
    .locals 0

    .line 1
    iput p4, p0, Lbrr;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbrr;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    iput-object p2, p0, Lbrr;->b:Ljava/lang/Object;

    iput-object p3, p0, Lbrr;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lbrr;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbrr;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    iput-object p2, p0, Lbrr;->c:Ljava/lang/Object;

    iput-object p3, p0, Lbrr;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lbrr;->d:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService"

    .line 4
    .line 5
    const-string v2, "AiAiContentCaptureService.java"

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x1

    .line 11
    if-eq v0, v4, :cond_1

    .line 12
    .line 13
    if-eq v0, v3, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lbrr;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->c:Lnco;

    .line 18
    .line 19
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lhcj;

    .line 24
    .line 25
    iget-object v1, p0, Lbrr;->b:Ljava/lang/Object;

    .line 26
    .line 27
    iget-object p0, p0, Lbrr;->c:Ljava/lang/Object;

    .line 28
    .line 29
    new-instance v2, Lhcf;

    .line 30
    .line 31
    check-cast p0, Landroid/view/contentcapture/DataShareRequest;

    .line 32
    .line 33
    invoke-direct {v2, p0, v1}, Lhcf;-><init>(Landroid/view/contentcapture/DataShareRequest;Landroid/service/contentcapture/DataShareCallback;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, v0, Lhcj;->c:Ljava/util/concurrent/Executor;

    .line 37
    .line 38
    new-instance v1, Lhch;

    .line 39
    .line 40
    invoke-direct {v1, v0, v2, v4}, Lhch;-><init>(Lhcj;Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v3, "onCreateContentCaptureSession"

    .line 54
    .line 55
    const/16 v5, 0x79

    .line 56
    .line 57
    invoke-interface {v0, v1, v3, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Llpe;

    .line 62
    .line 63
    iget-object v1, p0, Lbrr;->b:Ljava/lang/Object;

    .line 64
    .line 65
    move-object v2, v1

    .line 66
    check-cast v2, Landroid/view/contentcapture/ContentCaptureContext;

    .line 67
    .line 68
    invoke-virtual {v2}, Landroid/view/contentcapture/ContentCaptureContext;->getParentSessionId()Landroid/view/contentcapture/ContentCaptureSessionId;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    new-instance v5, Lbrs;

    .line 73
    .line 74
    invoke-direct {v5, v1, v4}, Lbrs;-><init>(Ljava/lang/Object;I)V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Lbrr;->c:Ljava/lang/Object;

    .line 78
    .line 79
    const-string v4, "Created AiAiContentCaptureService session %s [parent=%s] with [locusId=%s]."

    .line 80
    .line 81
    invoke-interface {v0, v4, v1, v3, v5}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object p0, p0, Lbrr;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 85
    .line 86
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 87
    .line 88
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Lboy;

    .line 93
    .line 94
    check-cast v1, Landroid/view/contentcapture/ContentCaptureSessionId;

    .line 95
    .line 96
    invoke-interface {p0, v2, v1}, Lboy;->c(Landroid/view/contentcapture/ContentCaptureContext;Landroid/view/contentcapture/ContentCaptureSessionId;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 101
    .line 102
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-string v4, "onContentCaptureEvent"

    .line 107
    .line 108
    const/16 v5, 0x8e

    .line 109
    .line 110
    invoke-interface {v0, v1, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    move-object v4, v0

    .line 115
    check-cast v4, Llpe;

    .line 116
    .line 117
    new-instance v7, Lbrs;

    .line 118
    .line 119
    iget-object v0, p0, Lbrr;->b:Ljava/lang/Object;

    .line 120
    .line 121
    const/4 v1, 0x0

    .line 122
    invoke-direct {v7, v0, v1}, Lbrs;-><init>(Ljava/lang/Object;I)V

    .line 123
    .line 124
    .line 125
    new-instance v8, Lbrs;

    .line 126
    .line 127
    invoke-direct {v8, v0, v3}, Lbrs;-><init>(Ljava/lang/Object;I)V

    .line 128
    .line 129
    .line 130
    new-instance v9, Lbrs;

    .line 131
    .line 132
    const/4 v1, 0x3

    .line 133
    invoke-direct {v9, v0, v1}, Lbrs;-><init>(Ljava/lang/Object;I)V

    .line 134
    .line 135
    .line 136
    const-string v5, " -- Received event %s [locusId=%s] [viewNode=%s] with [text=%s]"

    .line 137
    .line 138
    move-object v6, v0

    .line 139
    invoke-interface/range {v4 .. v9}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object v1, p0, Lbrr;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 143
    .line 144
    iget-object v1, v1, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 145
    .line 146
    invoke-interface {v1}, Lnco;->a()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    check-cast v1, Lboy;

    .line 151
    .line 152
    iget-object p0, p0, Lbrr;->c:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast p0, Landroid/view/contentcapture/ContentCaptureSessionId;

    .line 155
    .line 156
    check-cast v0, Landroid/view/contentcapture/ContentCaptureEvent;

    .line 157
    .line 158
    invoke-interface {v1, p0, v0}, Lboy;->b(Landroid/view/contentcapture/ContentCaptureSessionId;Landroid/view/contentcapture/ContentCaptureEvent;)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_2
    iget-object v0, p0, Lbrr;->b:Ljava/lang/Object;

    .line 163
    .line 164
    const-string v3, "Activity snapshot obtained."

    .line 165
    .line 166
    const-string v4, "onActivitySnapshot"

    .line 167
    .line 168
    if-eqz v0, :cond_3

    .line 169
    .line 170
    check-cast v0, Landroid/service/contentcapture/SnapshotData;

    .line 171
    .line 172
    invoke-virtual {v0}, Landroid/service/contentcapture/SnapshotData;->getAssistContent()Landroid/app/assist/AssistContent;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    if-eqz v5, :cond_3

    .line 177
    .line 178
    invoke-virtual {v0}, Landroid/service/contentcapture/SnapshotData;->getAssistContent()Landroid/app/assist/AssistContent;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v0}, Landroid/app/assist/AssistContent;->getExtras()Landroid/os/Bundle;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const-string v5, "activity_start_assist_content"

    .line 187
    .line 188
    invoke-virtual {v0, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_3

    .line 193
    .line 194
    sget-object p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 195
    .line 196
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    check-cast p0, Llpe;

    .line 201
    .line 202
    const/16 v0, 0xd0

    .line 203
    .line 204
    invoke-interface {p0, v1, v4, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    check-cast p0, Llpe;

    .line 209
    .line 210
    invoke-interface {p0, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :cond_3
    iget-object v0, p0, Lbrr;->c:Ljava/lang/Object;

    .line 215
    .line 216
    iget-object p0, p0, Lbrr;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 217
    .line 218
    sget-object v5, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 219
    .line 220
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    const/16 v6, 0xd3

    .line 225
    .line 226
    invoke-interface {v5, v1, v4, v6, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    check-cast v1, Llpe;

    .line 231
    .line 232
    invoke-interface {v1, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 236
    .line 237
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    check-cast p0, Lboy;

    .line 242
    .line 243
    check-cast v0, Landroid/view/contentcapture/ContentCaptureSessionId;

    .line 244
    .line 245
    invoke-interface {p0, v0}, Lboy;->h(Landroid/view/contentcapture/ContentCaptureSessionId;)V

    .line 246
    .line 247
    .line 248
    return-void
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
