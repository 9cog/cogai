.class final Ldfm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ldfr;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ldfr;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldfm;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Ldfm;->a:Ldfr;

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
    .locals 3

    .line 1
    iget v0, p0, Ldfm;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcug;

    .line 9
    .line 10
    const-string v2, "Error starting call"

    .line 11
    .line 12
    invoke-direct {v0, v2, p1}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Ldfm;->a:Ldfr;

    .line 16
    .line 17
    iget-object p1, p1, Ldfr;->b:Lcuh;

    .line 18
    .line 19
    invoke-interface {p1, v0}, Lcuh;->b(Lcug;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Ldfm;->a:Ldfr;

    .line 23
    .line 24
    iget-object v0, p1, Ldfr;->s:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v0

    .line 27
    :try_start_0
    iget-object p0, p0, Ldfm;->a:Ldfr;

    .line 28
    .line 29
    iput-boolean v1, p0, Ldfr;->u:Z

    .line 30
    .line 31
    monitor-exit v0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p0

    .line 36
    :cond_0
    new-instance v0, Lcug;

    .line 37
    .line 38
    const-string v1, "Error shutting down CallSession"

    .line 39
    .line 40
    const/16 v2, 0x22

    .line 41
    .line 42
    invoke-direct {v0, v1, p1, v2}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Ldfm;->a:Ldfr;

    .line 46
    .line 47
    iget-object p0, p0, Ldfr;->b:Lcuh;

    .line 48
    .line 49
    invoke-interface {p0, v0}, Lcuh;->b(Lcug;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    new-instance v0, Lcug;

    .line 54
    .line 55
    const-string v1, "Error in playing the audio to upstream"

    .line 56
    .line 57
    invoke-direct {v0, v1, p1}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, p0, Ldfm;->a:Ldfr;

    .line 61
    .line 62
    iget-object p0, p0, Ldfr;->b:Lcuh;

    .line 63
    .line 64
    invoke-interface {p0, v0}, Lcuh;->b(Lcug;)V

    .line 65
    .line 66
    .line 67
    return-void
    .line 68
    .line 69
.end method

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Ldfm;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_b

    .line 5
    .line 6
    const-string v2, "onSuccess"

    .line 7
    .line 8
    const-string v3, "CallSessionImpl.java"

    .line 9
    .line 10
    if-eq v0, v1, :cond_a

    .line 11
    .line 12
    check-cast p1, Ljava/lang/Void;

    .line 13
    .line 14
    sget-object p1, Ldfr;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Llpe;

    .line 21
    .line 22
    const-string v0, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$4"

    .line 23
    .line 24
    const/16 v1, 0x209

    .line 25
    .line 26
    invoke-interface {p1, v0, v2, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Llpe;

    .line 31
    .line 32
    const-string v0, "CallSessionImpl::startCallAnsweredSession(): successfully started session."

    .line 33
    .line 34
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Ldfm;->a:Ldfr;

    .line 38
    .line 39
    iget-boolean p1, p0, Ldfr;->h:Z

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    iget-object p1, p0, Ldfr;->r:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    iget-object p1, p0, Ldfr;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Ljava/util/Locale;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    iget-object p1, p0, Ldfr;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Ljava/util/Locale;

    .line 67
    .line 68
    :goto_0
    sget-object v0, Lchq;->d:Lchq;

    .line 69
    .line 70
    invoke-static {v0}, Lchu;->f(Lchq;)Lchc;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lchk;

    .line 75
    .line 76
    iget-object v1, p0, Ldfr;->f:Landroid/content/Context;

    .line 77
    .line 78
    const v2, 0x7f1303dc

    .line 79
    .line 80
    .line 81
    invoke-static {v1, p1, v2}, Lws;->t(Landroid/content/Context;Ljava/util/Locale;I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-eqz v1, :cond_9

    .line 86
    .line 87
    iput-object v1, v0, Lchk;->b:Ljava/lang/String;

    .line 88
    .line 89
    if-eqz p1, :cond_8

    .line 90
    .line 91
    iput-object p1, v0, Lchk;->d:Ljava/util/Locale;

    .line 92
    .line 93
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-eqz p1, :cond_7

    .line 98
    .line 99
    iput-object p1, v0, Lchk;->c:Lj$/time/Instant;

    .line 100
    .line 101
    iget-object p1, v0, Lchk;->a:Lchq;

    .line 102
    .line 103
    if-eqz p1, :cond_2

    .line 104
    .line 105
    iget-object v1, v0, Lchk;->b:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v1, :cond_2

    .line 108
    .line 109
    iget-object v2, v0, Lchk;->c:Lj$/time/Instant;

    .line 110
    .line 111
    if-eqz v2, :cond_2

    .line 112
    .line 113
    iget-object v3, v0, Lchk;->d:Ljava/util/Locale;

    .line 114
    .line 115
    if-nez v3, :cond_1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_1
    new-instance v0, Lchl;

    .line 119
    .line 120
    invoke-direct {v0, p1, v1, v2, v3}, Lchl;-><init>(Lchq;Ljava/lang/String;Lj$/time/Instant;Ljava/util/Locale;)V

    .line 121
    .line 122
    .line 123
    iget-object p0, p0, Ldfr;->b:Lcuh;

    .line 124
    .line 125
    invoke-interface {p0, v0}, Lcuh;->a(Lchu;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_2
    :goto_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    iget-object p1, v0, Lchk;->a:Lchq;

    .line 135
    .line 136
    if-nez p1, :cond_3

    .line 137
    .line 138
    const-string p1, " type"

    .line 139
    .line 140
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    :cond_3
    iget-object p1, v0, Lchk;->b:Ljava/lang/String;

    .line 144
    .line 145
    if-nez p1, :cond_4

    .line 146
    .line 147
    const-string p1, " text"

    .line 148
    .line 149
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    :cond_4
    iget-object p1, v0, Lchk;->c:Lj$/time/Instant;

    .line 153
    .line 154
    if-nez p1, :cond_5

    .line 155
    .line 156
    const-string p1, " timestamp"

    .line 157
    .line 158
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    :cond_5
    iget-object p1, v0, Lchk;->d:Ljava/util/Locale;

    .line 162
    .line 163
    if-nez p1, :cond_6

    .line 164
    .line 165
    const-string p1, " language"

    .line 166
    .line 167
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 171
    .line 172
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    const-string v0, "Missing required properties:"

    .line 177
    .line 178
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p1

    .line 186
    :cond_7
    new-instance p0, Ljava/lang/NullPointerException;

    .line 187
    .line 188
    const-string p1, "Null timestamp"

    .line 189
    .line 190
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw p0

    .line 194
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 195
    .line 196
    const-string p1, "Null language"

    .line 197
    .line 198
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    throw p0

    .line 202
    :cond_9
    new-instance p0, Ljava/lang/NullPointerException;

    .line 203
    .line 204
    const-string p1, "Null text"

    .line 205
    .line 206
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw p0

    .line 210
    :cond_a
    check-cast p1, Ljava/lang/Void;

    .line 211
    .line 212
    sget-object p0, Ldfr;->a:Llph;

    .line 213
    .line 214
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    check-cast p0, Llpe;

    .line 219
    .line 220
    const-string p1, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$1"

    .line 221
    .line 222
    const/16 v0, 0xef

    .line 223
    .line 224
    invoke-interface {p0, p1, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    check-cast p0, Llpe;

    .line 229
    .line 230
    const-string p1, "CallSessionImpl::close(): successfully shut down services."

    .line 231
    .line 232
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :cond_b
    check-cast p1, Ljava/lang/Void;

    .line 237
    .line 238
    iget-object p0, p0, Ldfm;->a:Ldfr;

    .line 239
    .line 240
    iget-object p1, p0, Ldfr;->i:Lj$/util/Optional;

    .line 241
    .line 242
    new-instance v0, Ldfp;

    .line 243
    .line 244
    invoke-direct {v0, v1}, Ldfp;-><init>(I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    iput-object p1, p0, Ldfr;->i:Lj$/util/Optional;

    .line 252
    .line 253
    return-void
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
