.class final Lcvn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcuf;

.field final synthetic b:Lcvs;


# direct methods
.method public constructor <init>(Lcvs;Lcuf;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcvn;->a:Lcuf;

    .line 2
    .line 3
    iput-object p1, p0, Lcvn;->b:Lcvs;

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
    .locals 2

    .line 1
    new-instance v0, Lcug;

    .line 2
    .line 3
    const-string v1, "Failed to check if asr is running built in punctuations"

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcvn;->b:Lcvs;

    .line 9
    .line 10
    iget-object p0, p0, Lcvs;->g:Lcuh;

    .line 11
    .line 12
    invoke-interface {p0, v0}, Lcuh;->b(Lcug;)V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_2

    .line 8
    .line 9
    iget-object p1, p0, Lcvn;->a:Lcuf;

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lcux;

    .line 13
    .line 14
    iget-object v1, v0, Lcux;->c:Lcji;

    .line 15
    .line 16
    invoke-interface {v1}, Lcji;->X()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-object v1, v0, Lcux;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v2, v1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, Lcux;->v:Lj$/util/Optional;

    .line 37
    .line 38
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    :try_start_0
    move-object v0, p1

    .line 46
    check-cast v0, Lcux;

    .line 47
    .line 48
    iget-object v0, v0, Lcux;->f:Lcqm;

    .line 49
    .line 50
    invoke-interface {v0}, Lcqm;->a()Lcqn;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    move-object v1, p1

    .line 59
    check-cast v1, Lcux;

    .line 60
    .line 61
    iput-object v0, v1, Lcux;->v:Lj$/util/Optional;

    .line 62
    .line 63
    check-cast p1, Lcux;

    .line 64
    .line 65
    iget-object p1, p1, Lcux;->v:Lj$/util/Optional;

    .line 66
    .line 67
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p1}, Lcqn;->a()Lman;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance v0, Lcuv;

    .line 76
    .line 77
    invoke-direct {v0}, Lcuv;-><init>()V

    .line 78
    .line 79
    .line 80
    sget-object v1, Llzj;->a:Llzj;

    .line 81
    .line 82
    invoke-static {p1, v0, v1}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catch Lcql; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catch_0
    move-exception p1

    .line 87
    move-object v6, p1

    .line 88
    sget-object p1, Lcux;->a:Llph;

    .line 89
    .line 90
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v3, "activateExternalPunctuations"

    .line 95
    .line 96
    const/16 v4, 0x2b5

    .line 97
    .line 98
    const-string v1, "activateExternalPunctuations(): Failed to start punctuation session"

    .line 99
    .line 100
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 101
    .line 102
    const-string v5, "CaptionsEventFuserImpl.java"

    .line 103
    .line 104
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_1
    :goto_0
    sget-object p1, Lcux;->a:Llph;

    .line 109
    .line 110
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Llpe;

    .line 115
    .line 116
    const-string v0, "activateExternalPunctuations"

    .line 117
    .line 118
    const/16 v1, 0x29d

    .line 119
    .line 120
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 121
    .line 122
    const-string v3, "CaptionsEventFuserImpl.java"

    .line 123
    .line 124
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Llpe;

    .line 129
    .line 130
    const-string v0, "activateExternalPunctuations(): conditions to start external punctuations are not met"

    .line 131
    .line 132
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_2
    :goto_1
    iget-object p1, p0, Lcvn;->b:Lcvs;

    .line 136
    .line 137
    iget-object p1, p1, Lcvs;->o:Lcvr;

    .line 138
    .line 139
    invoke-virtual {p1}, Lcvr;->a()J

    .line 140
    .line 141
    .line 142
    move-result-wide v0

    .line 143
    sget-object p1, Lcvs;->a:Llph;

    .line 144
    .line 145
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Llpe;

    .line 150
    .line 151
    const-string v2, "onSuccess"

    .line 152
    .line 153
    const/16 v3, 0x2f8

    .line 154
    .line 155
    const-string v4, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl$3"

    .line 156
    .line 157
    const-string v5, "CaptionsSessionImpl.java"

    .line 158
    .line 159
    invoke-interface {p1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    check-cast p1, Llpe;

    .line 164
    .line 165
    const-string v2, "startAsr(): bytesWritten: %d"

    .line 166
    .line 167
    invoke-interface {p1, v2, v0, v1}, Llpe;->u(Ljava/lang/String;J)V

    .line 168
    .line 169
    .line 170
    iget-object p0, p0, Lcvn;->b:Lcvs;

    .line 171
    .line 172
    iget-object p0, p0, Lcvs;->r:Lcvx;

    .line 173
    .line 174
    if-eqz p0, :cond_3

    .line 175
    .line 176
    long-to-double v0, v0

    .line 177
    sget-wide v2, Lchw;->c:D

    .line 178
    .line 179
    mul-double/2addr v0, v2

    .line 180
    double-to-long v0, v0

    .line 181
    iput-wide v0, p0, Lcvx;->k:J

    .line 182
    .line 183
    sget-object p1, Lmzz;->a:Lmzz;

    .line 184
    .line 185
    iput-object p1, p0, Lcvx;->c:Lmzz;

    .line 186
    .line 187
    :cond_3
    return-void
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
.end method
