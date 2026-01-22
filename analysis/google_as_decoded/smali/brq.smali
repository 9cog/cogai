.class public final synthetic Lbrq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;Ljava/io/PrintWriter;I)V
    .locals 0

    .line 1
    iput p3, p0, Lbrq;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbrq;->a:Ljava/lang/Object;

    iput-object p2, p0, Lbrq;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Lbrq;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbrq;->b:Ljava/lang/Object;

    iput-object p2, p0, Lbrq;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lbrq;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x3

    .line 7
    const-string v3, "com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService"

    .line 8
    .line 9
    const-string v4, "AiAiContentCaptureService.java"

    .line 10
    .line 11
    if-eq v0, v1, :cond_4

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    if-eq v0, v1, :cond_3

    .line 15
    .line 16
    if-eq v0, v2, :cond_0

    .line 17
    .line 18
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 19
    .line 20
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "onDestroyContentCaptureSession"

    .line 25
    .line 26
    const/16 v2, 0xbe

    .line 27
    .line 28
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Llpe;

    .line 33
    .line 34
    iget-object v1, p0, Lbrq;->a:Ljava/lang/Object;

    .line 35
    .line 36
    const-string v2, "Destroyed AiAiContentCaptureService session %s."

    .line 37
    .line 38
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lbrq;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 46
    .line 47
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lboy;

    .line 52
    .line 53
    check-cast v1, Landroid/view/contentcapture/ContentCaptureSessionId;

    .line 54
    .line 55
    invoke-interface {p0, v1}, Lboy;->e(Landroid/view/contentcapture/ContentCaptureSessionId;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    iget-object v0, p0, Lbrq;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 62
    .line 63
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->d:Lnco;

    .line 64
    .line 65
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Licq;

    .line 70
    .line 71
    iget-object p0, p0, Lbrq;->a:Ljava/lang/Object;

    .line 72
    .line 73
    const-string v1, "request"

    .line 74
    .line 75
    invoke-static {p0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, v0, Licq;->b:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v1, Lftc;

    .line 81
    .line 82
    iget-object v1, v1, Lftc;->a:Ljava/lang/Object;

    .line 83
    .line 84
    invoke-interface {v1}, Lopc;->c()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Ljas;

    .line 89
    .line 90
    iget-boolean v1, v1, Ljas;->c:Z

    .line 91
    .line 92
    if-eqz v1, :cond_1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_1
    iget-object v0, v0, Licq;->a:Ljava/lang/Object;

    .line 96
    .line 97
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_2

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Liza;

    .line 112
    .line 113
    move-object v2, p0

    .line 114
    check-cast v2, Landroid/view/contentcapture/DataRemovalRequest;

    .line 115
    .line 116
    invoke-interface {v1, v2}, Liza;->a(Landroid/view/contentcapture/DataRemovalRequest;)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_2
    :goto_1
    return-void

    .line 121
    :cond_3
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 122
    .line 123
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    const-string v1, "onActivityEvent"

    .line 128
    .line 129
    const/16 v2, 0x9d

    .line 130
    .line 131
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Llpe;

    .line 136
    .line 137
    iget-object v1, p0, Lbrq;->a:Ljava/lang/Object;

    .line 138
    .line 139
    const-string v2, "Activity Event AiAiContentCaptureService  %s."

    .line 140
    .line 141
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    iget-object p0, p0, Lbrq;->b:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 147
    .line 148
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 149
    .line 150
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Lboy;

    .line 155
    .line 156
    check-cast v1, Landroid/service/contentcapture/ActivityEvent;

    .line 157
    .line 158
    invoke-interface {v0, v1}, Lboy;->a(Landroid/service/contentcapture/ActivityEvent;)V

    .line 159
    .line 160
    .line 161
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->c:Lnco;

    .line 162
    .line 163
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    check-cast p0, Lhcj;

    .line 168
    .line 169
    iget-object v0, p0, Lhcj;->c:Ljava/util/concurrent/Executor;

    .line 170
    .line 171
    new-instance v1, Lhcg;

    .line 172
    .line 173
    invoke-direct {v1, p0}, Lhcg;-><init>(Lhcj;)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_4
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 181
    .line 182
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const-string v1, "onDataRemovalRequest"

    .line 187
    .line 188
    const/16 v5, 0xde

    .line 189
    .line 190
    invoke-interface {v0, v3, v1, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    check-cast v0, Llpe;

    .line 195
    .line 196
    const-string v1, "-- user data removal request"

    .line 197
    .line 198
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    iget-object v0, p0, Lbrq;->b:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 204
    .line 205
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 206
    .line 207
    invoke-interface {v1}, Lnco;->a()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    check-cast v1, Lboy;

    .line 212
    .line 213
    iget-object p0, p0, Lbrq;->a:Ljava/lang/Object;

    .line 214
    .line 215
    move-object v3, p0

    .line 216
    check-cast v3, Landroid/view/contentcapture/DataRemovalRequest;

    .line 217
    .line 218
    invoke-interface {v1, v3}, Lboy;->d(Landroid/view/contentcapture/DataRemovalRequest;)V

    .line 219
    .line 220
    .line 221
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->c:Lnco;

    .line 222
    .line 223
    invoke-interface {v1}, Lnco;->a()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    check-cast v1, Lhcj;

    .line 228
    .line 229
    iget-object v3, v1, Lhcj;->c:Ljava/util/concurrent/Executor;

    .line 230
    .line 231
    new-instance v4, Lhch;

    .line 232
    .line 233
    const/4 v5, 0x0

    .line 234
    invoke-direct {v4, v1, p0, v5}, Lhch;-><init>(Lhcj;Ljava/lang/Object;I)V

    .line 235
    .line 236
    .line 237
    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 238
    .line 239
    .line 240
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->e:Lnco;

    .line 241
    .line 242
    invoke-interface {v1}, Lnco;->a()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    check-cast v1, Ldph;

    .line 247
    .line 248
    new-instance v1, Lbrq;

    .line 249
    .line 250
    invoke-direct {v1, v0, p0, v2}, Lbrq;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;Ljava/lang/Object;I)V

    .line 251
    .line 252
    .line 253
    invoke-static {v1}, Ldph;->a(Ljava/lang/Runnable;)V

    .line 254
    .line 255
    .line 256
    return-void

    .line 257
    :cond_5
    iget-object v0, p0, Lbrq;->a:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 260
    .line 261
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 262
    .line 263
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    check-cast v0, Lboy;

    .line 268
    .line 269
    iget-object p0, p0, Lbrq;->b:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast p0, Ljava/io/PrintWriter;

    .line 272
    .line 273
    invoke-interface {v0, p0}, Lboy;->g(Ljava/io/PrintWriter;)V

    .line 274
    .line 275
    .line 276
    return-void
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
