.class public final synthetic Lddj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;

.field public final synthetic b:Landroid/telecom/Call;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;Landroid/telecom/Call;I)V
    .locals 0

    .line 1
    iput p3, p0, Lddj;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lddj;->a:Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;

    .line 7
    .line 8
    iput-object p2, p0, Lddj;->b:Landroid/telecom/Call;

    .line 9
    .line 10
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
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
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Lddj;->c:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS"

    .line 4
    .line 5
    const-string v2, "CIS.java"

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Llpe;

    .line 16
    .line 17
    const/16 v3, 0x97

    .line 18
    .line 19
    const-string v4, "onCallRemoved"

    .line 20
    .line 21
    invoke-interface {v0, v1, v4, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v3, "CaptionsInCallService.onCallRemoved()"

    .line 28
    .line 29
    invoke-interface {v0, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lddj;->a:Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;

    .line 33
    .line 34
    iget-object v3, v0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->d:Ljava/util/Set;

    .line 35
    .line 36
    iget-object p0, p0, Lddj;->b:Landroid/telecom/Call;

    .line 37
    .line 38
    invoke-interface {v3, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_0

    .line 43
    .line 44
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

    .line 45
    .line 46
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Llpe;

    .line 51
    .line 52
    const/16 v0, 0x99

    .line 53
    .line 54
    invoke-interface {p0, v1, v4, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Llpe;

    .line 59
    .line 60
    const-string v0, "CaptionsInCallService.onCallRemoved() called for non active call"

    .line 61
    .line 62
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_0
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->b:Lddl;

    .line 67
    .line 68
    invoke-virtual {p0, v1}, Landroid/telecom/Call;->unregisterCallback(Landroid/telecom/Call$Callback;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->d:Ljava/util/Set;

    .line 72
    .line 73
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

    .line 78
    .line 79
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Llpe;

    .line 84
    .line 85
    const/16 v3, 0x83

    .line 86
    .line 87
    const-string v4, "onCallAdded"

    .line 88
    .line 89
    invoke-interface {v0, v1, v4, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Llpe;

    .line 94
    .line 95
    const-string v3, "CaptionsInCallService.onCallAdded()"

    .line 96
    .line 97
    invoke-interface {v0, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lddj;->b:Landroid/telecom/Call;

    .line 101
    .line 102
    invoke-virtual {v0}, Landroid/telecom/Call;->getDetails()Landroid/telecom/Call$Details;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    if-nez v3, :cond_2

    .line 107
    .line 108
    sget-object v3, Lddm;->a:Llph;

    .line 109
    .line 110
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    check-cast v3, Llpe;

    .line 115
    .line 116
    const-string v5, "getDetailsIntentExtras"

    .line 117
    .line 118
    const/16 v6, 0x1c

    .line 119
    .line 120
    const-string v7, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CallCompat"

    .line 121
    .line 122
    const-string v8, "CallCompat.java"

    .line 123
    .line 124
    invoke-interface {v3, v7, v5, v6, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    check-cast v3, Llpe;

    .line 129
    .line 130
    const-string v5, "getDetailsIntentExtras(): call details are null"

    .line 131
    .line 132
    invoke-interface {v3, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    const/4 v3, 0x0

    .line 136
    goto :goto_0

    .line 137
    :cond_2
    invoke-virtual {v3}, Landroid/telecom/Call$Details;->getIntentExtras()Landroid/os/Bundle;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    :goto_0
    const-string v5, "isFiVoipCall"

    .line 142
    .line 143
    if-nez v3, :cond_3

    .line 144
    .line 145
    sget-object v3, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

    .line 146
    .line 147
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Llpe;

    .line 152
    .line 153
    const/16 v4, 0xc0

    .line 154
    .line 155
    invoke-interface {v3, v1, v5, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    check-cast v1, Llpe;

    .line 160
    .line 161
    const-string v2, "CaptionsInCallService.isFiVoipCall: intent extra is null"

    .line 162
    .line 163
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_3
    const-string v6, "callid"

    .line 168
    .line 169
    invoke-virtual {v3, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 174
    .line 175
    .line 176
    move-result v6

    .line 177
    if-nez v6, :cond_4

    .line 178
    .line 179
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

    .line 180
    .line 181
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    const/16 v0, 0xcf

    .line 186
    .line 187
    invoke-interface {p0, v1, v5, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    check-cast p0, Llpe;

    .line 192
    .line 193
    const-string v0, "CaptionsInCallService.isFiVoipCall(): callid not empty: %s"

    .line 194
    .line 195
    invoke-interface {p0, v0, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->a:Llph;

    .line 199
    .line 200
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    check-cast p0, Llpe;

    .line 205
    .line 206
    const/16 v0, 0x86

    .line 207
    .line 208
    invoke-interface {p0, v1, v4, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    check-cast p0, Llpe;

    .line 213
    .line 214
    const-string v0, "CaptionsInCallService.onCallAdded(): call is not supported, skipping"

    .line 215
    .line 216
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :cond_4
    :goto_1
    iget-object p0, p0, Lddj;->a:Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;

    .line 221
    .line 222
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->d:Ljava/util/Set;

    .line 223
    .line 224
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS;->b:Lddl;

    .line 228
    .line 229
    invoke-virtual {v0, p0}, Landroid/telecom/Call;->registerCallback(Landroid/telecom/Call$Callback;)V

    .line 230
    .line 231
    .line 232
    return-void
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
