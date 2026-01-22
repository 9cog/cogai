.class public final synthetic Ldmy;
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
.method public synthetic constructor <init>(Ldnk;Lj$/util/Optional;Ldzi;I)V
    .locals 0

    .line 1
    iput p4, p0, Ldmy;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldmy;->c:Ljava/lang/Object;

    iput-object p2, p0, Ldmy;->b:Ljava/lang/Object;

    iput-object p3, p0, Ldmy;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ldnn;Ljava/lang/Object;Ldnl;I)V
    .locals 0

    .line 2
    iput p4, p0, Ldmy;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldmy;->a:Ljava/lang/Object;

    iput-object p2, p0, Ldmy;->b:Ljava/lang/Object;

    iput-object p3, p0, Ldmy;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget v0, p0, Ldmy;->d:I

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_10

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v3, :cond_e

    .line 10
    .line 11
    sget-object v0, Ldnn;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/16 v4, 0x6d4

    .line 18
    .line 19
    const-string v5, "com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener"

    .line 20
    .line 21
    const-string v6, "onDetectedAudioLanguageChanged"

    .line 22
    .line 23
    const-string v7, "MultilangCaptionsBoxLayoutHelper.java"

    .line 24
    .line 25
    invoke-interface {v0, v5, v6, v4, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Llpe;

    .line 30
    .line 31
    iget-object v4, p0, Ldmy;->a:Ljava/lang/Object;

    .line 32
    .line 33
    iget-object v8, p0, Ldmy;->b:Ljava/lang/Object;

    .line 34
    .line 35
    const-string v9, "Detected language changed: %s (switch=%s)"

    .line 36
    .line 37
    invoke-interface {v0, v9, v8, v4}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    move-object v0, v8

    .line 41
    check-cast v0, Lj$/util/Optional;

    .line 42
    .line 43
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    if-eqz v9, :cond_0

    .line 48
    .line 49
    sget-object p0, Ldnn;->a:Llph;

    .line 50
    .line 51
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Llpe;

    .line 56
    .line 57
    const/16 v0, 0x6d8

    .line 58
    .line 59
    invoke-interface {p0, v5, v6, v0, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Llpe;

    .line 64
    .line 65
    const-string v0, "onDetectedLanguageChanged: language detection reset"

    .line 66
    .line 67
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_0
    iget-object p0, p0, Ldmy;->c:Ljava/lang/Object;

    .line 72
    .line 73
    sget-object v9, Ldzi;->h:Ldzi;

    .line 74
    .line 75
    if-ne v4, v9, :cond_2

    .line 76
    .line 77
    check-cast p0, Ldnk;

    .line 78
    .line 79
    iget-object v1, p0, Ldnk;->b:Ldnn;

    .line 80
    .line 81
    iget-object v1, v1, Ldnn;->j:Ldnm;

    .line 82
    .line 83
    invoke-virtual {v1}, Ldnm;->b()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_1

    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :cond_1
    iget-object v1, p0, Ldnk;->b:Ldnn;

    .line 92
    .line 93
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Ljava/util/Locale;

    .line 98
    .line 99
    iget-object p0, p0, Ldnk;->a:Ldnl;

    .line 100
    .line 101
    sget-object v2, Lcre;->a:Lcre;

    .line 102
    .line 103
    sget-object v3, Ldnm;->j:Ldnm;

    .line 104
    .line 105
    invoke-virtual {v1, v0, v2, p0, v3}, Ldnn;->S(Ljava/util/Locale;Lcre;Ldnl;Ldnm;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_2
    sget-object v9, Ldzi;->g:Ldzi;

    .line 110
    .line 111
    if-ne v4, v9, :cond_3

    .line 112
    .line 113
    move v9, v3

    .line 114
    goto :goto_0

    .line 115
    :cond_3
    move v9, v2

    .line 116
    :goto_0
    check-cast p0, Ldnk;

    .line 117
    .line 118
    iget-object v10, p0, Ldnk;->b:Ldnn;

    .line 119
    .line 120
    iget-object v10, v10, Ldnn;->j:Ldnm;

    .line 121
    .line 122
    invoke-virtual {v10}, Ldnm;->a()Z

    .line 123
    .line 124
    .line 125
    move-result v10

    .line 126
    if-eqz v10, :cond_4

    .line 127
    .line 128
    if-nez v9, :cond_4

    .line 129
    .line 130
    move v2, v3

    .line 131
    :cond_4
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v10

    .line 135
    check-cast v10, Ljava/util/Locale;

    .line 136
    .line 137
    iget-object v11, p0, Ldnk;->a:Ldnl;

    .line 138
    .line 139
    iget-object v11, v11, Ldnl;->e:Ljava/util/Locale;

    .line 140
    .line 141
    invoke-virtual {v10, v11}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    if-eqz v10, :cond_5

    .line 146
    .line 147
    if-eqz v2, :cond_8

    .line 148
    .line 149
    :cond_5
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    check-cast v2, Ljava/util/Locale;

    .line 154
    .line 155
    invoke-virtual {p0, v2, v9}, Ldnk;->e(Ljava/util/Locale;Z)V

    .line 156
    .line 157
    .line 158
    sget-object v2, Ldzi;->b:Ldzi;

    .line 159
    .line 160
    if-eq v4, v2, :cond_6

    .line 161
    .line 162
    sget-object v2, Ldzi;->f:Ldzi;

    .line 163
    .line 164
    if-eq v4, v2, :cond_6

    .line 165
    .line 166
    sget-object v2, Ldzi;->a:Ldzi;

    .line 167
    .line 168
    if-ne v4, v2, :cond_7

    .line 169
    .line 170
    :cond_6
    iget-object v2, p0, Ldnk;->b:Ldnn;

    .line 171
    .line 172
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Ljava/util/Locale;

    .line 177
    .line 178
    iget-object v2, v2, Ldnn;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 179
    .line 180
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    iget-object v0, p0, Ldnk;->b:Ldnn;

    .line 184
    .line 185
    iget-object v2, p0, Ldnk;->a:Ldnl;

    .line 186
    .line 187
    invoke-virtual {v0, v2}, Ldnn;->U(Ldnl;)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, Ldnk;->b:Ldnn;

    .line 191
    .line 192
    iget-object v2, p0, Ldnk;->a:Ldnl;

    .line 193
    .line 194
    invoke-virtual {v0, v2}, Ldnn;->V(Ldnl;)V

    .line 195
    .line 196
    .line 197
    :cond_7
    iget-object v0, p0, Ldnk;->b:Ldnn;

    .line 198
    .line 199
    iget-object v0, v0, Ldnn;->j:Ldnm;

    .line 200
    .line 201
    invoke-virtual {v0}, Ldnm;->b()Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_9

    .line 206
    .line 207
    sget-object v0, Ldzi;->b:Ldzi;

    .line 208
    .line 209
    if-eq v4, v0, :cond_9

    .line 210
    .line 211
    sget-object v0, Ldzi;->f:Ldzi;

    .line 212
    .line 213
    if-ne v4, v0, :cond_8

    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_8
    :goto_1
    return-void

    .line 217
    :cond_9
    :goto_2
    sget-object v0, Ldzi;->b:Ldzi;

    .line 218
    .line 219
    if-eq v4, v0, :cond_c

    .line 220
    .line 221
    sget-object v0, Ldzi;->f:Ldzi;

    .line 222
    .line 223
    if-ne v4, v0, :cond_a

    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_a
    sget-object v0, Ldzi;->g:Ldzi;

    .line 227
    .line 228
    if-ne v4, v0, :cond_b

    .line 229
    .line 230
    sget-object v0, Ldnn;->a:Llph;

    .line 231
    .line 232
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Llpe;

    .line 237
    .line 238
    const/16 v1, 0x70e

    .line 239
    .line 240
    invoke-interface {v0, v5, v6, v1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    check-cast v0, Llpe;

    .line 245
    .line 246
    const-string v1, "onDetectedLanguageChanged: %s, download required detected"

    .line 247
    .line 248
    invoke-interface {v0, v1, v8}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    iget-object v0, p0, Ldnk;->b:Ldnn;

    .line 252
    .line 253
    iget-object p0, p0, Ldnk;->a:Ldnl;

    .line 254
    .line 255
    invoke-virtual {v0, p0}, Ldnn;->U(Ldnl;)V

    .line 256
    .line 257
    .line 258
    iget-object v1, p0, Ldnl;->c:Ldkh;

    .line 259
    .line 260
    invoke-interface {v1}, Ldkh;->aj()V

    .line 261
    .line 262
    .line 263
    sget-object v1, Ldnm;->k:Ldnm;

    .line 264
    .line 265
    invoke-virtual {v0, v1, p0}, Ldnn;->P(Ldnm;Ldnl;)V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :cond_b
    sget-object p0, Ldnn;->a:Llph;

    .line 270
    .line 271
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    check-cast p0, Llpe;

    .line 276
    .line 277
    const/16 v0, 0x712

    .line 278
    .line 279
    invoke-interface {p0, v5, v6, v0, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    check-cast p0, Llpe;

    .line 284
    .line 285
    const-string v0, "onDetectedLanguageChanged: %s, unexpected switch state: %s"

    .line 286
    .line 287
    invoke-interface {p0, v0, v8, v4}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :cond_c
    :goto_3
    sget-object v0, Ldnn;->a:Llph;

    .line 292
    .line 293
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    check-cast v0, Llpe;

    .line 298
    .line 299
    const/16 v2, 0x70a

    .line 300
    .line 301
    invoke-interface {v0, v5, v6, v2, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    check-cast v0, Llpe;

    .line 306
    .line 307
    const-string v2, "onDetectedLanguageChanged: %s, autoswitch detected"

    .line 308
    .line 309
    invoke-interface {v0, v2, v8}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    iget-object v0, p0, Ldnk;->b:Ldnn;

    .line 313
    .line 314
    iget-object p0, p0, Ldnk;->a:Ldnl;

    .line 315
    .line 316
    iget-object v2, v0, Ldnn;->j:Ldnm;

    .line 317
    .line 318
    invoke-virtual {v2}, Ldnm;->ordinal()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    if-eq v2, v1, :cond_d

    .line 323
    .line 324
    const/16 v1, 0xa

    .line 325
    .line 326
    if-eq v2, v1, :cond_d

    .line 327
    .line 328
    invoke-virtual {v0, v3}, Ldnn;->N(Z)V

    .line 329
    .line 330
    .line 331
    return-void

    .line 332
    :cond_d
    invoke-virtual {v0, p0}, Ldnn;->O(Ldnl;)V

    .line 333
    .line 334
    .line 335
    return-void

    .line 336
    :cond_e
    iget-object v0, p0, Ldmy;->c:Ljava/lang/Object;

    .line 337
    .line 338
    move-object v8, v0

    .line 339
    check-cast v8, Ldnl;

    .line 340
    .line 341
    iget-object v0, v8, Ldnl;->d:Ldiv;

    .line 342
    .line 343
    invoke-static {v0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    new-instance v1, Ldmz;

    .line 347
    .line 348
    invoke-direct {v1, v0, v2}, Ldmz;-><init>(Ljava/lang/Object;I)V

    .line 349
    .line 350
    .line 351
    iget-object v0, p0, Ldmy;->b:Ljava/lang/Object;

    .line 352
    .line 353
    move-object v6, v0

    .line 354
    check-cast v6, Lj$/util/Optional;

    .line 355
    .line 356
    invoke-virtual {v6}, Lj$/util/Optional;->isPresent()Z

    .line 357
    .line 358
    .line 359
    move-result v0

    .line 360
    if-eqz v0, :cond_f

    .line 361
    .line 362
    invoke-virtual {v6}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    check-cast v0, Ljava/util/Locale;

    .line 367
    .line 368
    goto :goto_4

    .line 369
    :cond_f
    iget-object v0, v8, Ldnl;->e:Ljava/util/Locale;

    .line 370
    .line 371
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    :goto_4
    iget-object p0, p0, Ldmy;->a:Ljava/lang/Object;

    .line 375
    .line 376
    check-cast p0, Ldnn;

    .line 377
    .line 378
    iget-object v2, p0, Ldnn;->b:Lclx;

    .line 379
    .line 380
    invoke-interface {v2}, Lclx;->a()Lman;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    invoke-static {v2}, Lmaf;->q(Lman;)Lmaf;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    new-instance v9, Ldna;

    .line 389
    .line 390
    move-object v3, v9

    .line 391
    move-object v4, p0

    .line 392
    move-object v5, v0

    .line 393
    move-object v7, v1

    .line 394
    invoke-direct/range {v3 .. v8}, Ldna;-><init>(Ldnn;Ljava/util/Locale;Lj$/util/Optional;Ljava/lang/Runnable;Ldnl;)V

    .line 395
    .line 396
    .line 397
    iget-object v3, p0, Ldnn;->d:Ljava/util/concurrent/Executor;

    .line 398
    .line 399
    invoke-static {v2, v9, v3}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    new-instance v3, Ldnh;

    .line 404
    .line 405
    invoke-direct {v3, v1, v0}, Ldnh;-><init>(Ljava/lang/Runnable;Ljava/util/Locale;)V

    .line 406
    .line 407
    .line 408
    iget-object p0, p0, Ldnn;->d:Ljava/util/concurrent/Executor;

    .line 409
    .line 410
    invoke-static {v2, v3, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 411
    .line 412
    .line 413
    return-void

    .line 414
    :cond_10
    iget-object v0, p0, Ldmy;->a:Ljava/lang/Object;

    .line 415
    .line 416
    check-cast v0, Ldnn;

    .line 417
    .line 418
    iget-object v3, v0, Ldnn;->j:Ldnm;

    .line 419
    .line 420
    invoke-virtual {v3}, Ldnm;->ordinal()I

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    iget-object v4, p0, Ldmy;->c:Ljava/lang/Object;

    .line 425
    .line 426
    iget-object p0, p0, Ldmy;->b:Ljava/lang/Object;

    .line 427
    .line 428
    const/4 v5, 0x7

    .line 429
    if-eq v3, v5, :cond_12

    .line 430
    .line 431
    const/16 v5, 0x8

    .line 432
    .line 433
    if-eq v3, v5, :cond_12

    .line 434
    .line 435
    if-eq v3, v1, :cond_11

    .line 436
    .line 437
    const-string p0, "onDownloadSuccess"

    .line 438
    .line 439
    invoke-virtual {v0, p0}, Ldnn;->L(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    return-void

    .line 443
    :cond_11
    move-object v1, v4

    .line 444
    check-cast v1, Ldnl;

    .line 445
    .line 446
    iput-boolean v2, v1, Ldnl;->f:Z

    .line 447
    .line 448
    iget-object v1, v1, Ldnl;->a:Landroid/view/ViewGroup;

    .line 449
    .line 450
    check-cast p0, Ljava/util/Locale;

    .line 451
    .line 452
    invoke-static {v1, p0}, Ldnn;->ab(Landroid/view/ViewGroup;Ljava/util/Locale;)V

    .line 453
    .line 454
    .line 455
    goto :goto_5

    .line 456
    :cond_12
    check-cast p0, Ljava/util/Locale;

    .line 457
    .line 458
    move-object v1, v4

    .line 459
    check-cast v1, Ldnl;

    .line 460
    .line 461
    invoke-virtual {v0, p0, v1}, Ldnn;->Y(Ljava/util/Locale;Ldnl;)V

    .line 462
    .line 463
    .line 464
    :goto_5
    check-cast v4, Ldnl;

    .line 465
    .line 466
    invoke-virtual {v0, v4}, Ldnn;->I(Ldnl;)V

    .line 467
    .line 468
    .line 469
    return-void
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
