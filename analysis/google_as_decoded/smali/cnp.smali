.class final Lcnp;
.super Lckp;
.source "PG"


# instance fields
.field final synthetic a:Lcnq;


# direct methods
.method public constructor <init>(Lcnq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcnp;->a:Lcnq;

    .line 2
    .line 3
    invoke-direct {p0}, Lckp;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final e(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcnp;->a:Lcnq;

    .line 6
    .line 7
    iget-object p0, p0, Lcnq;->g:Ljava/util/List;

    .line 8
    .line 9
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Lcnb;

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    invoke-direct {v0, p1, v1}, Lcnb;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 20
    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method

.method public final f(Z)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final g(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcno;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcno;-><init>(Lcnp;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcnp;->a:Lcnq;

    .line 7
    .line 8
    iget-object p1, p0, Lcnq;->f:Lmaq;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Lmaq;->a(Ljava/lang/Runnable;)Lman;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p0, p0, Lcnq;->v:Lbdy;

    .line 15
    .line 16
    sget-object v0, Lcnq;->a:Llph;

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0}, Lbdy;->g(Lman;Llph;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final h(Landroid/os/Bundle;)V
    .locals 9

    .line 1
    sget-object v0, Lcnq;->a:Llph;

    .line 2
    .line 3
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/os/Bundle;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_4

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v2}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    :try_start_0
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    const/4 v5, 0x1

    .line 37
    if-eq v4, v5, :cond_3

    .line 38
    .line 39
    const/4 v5, 0x2

    .line 40
    if-eq v4, v5, :cond_2

    .line 41
    .line 42
    const/4 v5, 0x3

    .line 43
    if-eq v4, v5, :cond_1

    .line 44
    .line 45
    sget-object v2, Lcll;->a:Lcll;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    sget-object v2, Lcll;->d:Lcll;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    sget-object v2, Lcll;->c:Lcll;

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    sget-object v2, Lcll;->b:Lcll;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catch_0
    move-exception v4

    .line 58
    sget-object v5, Lcnq;->a:Llph;

    .line 59
    .line 60
    invoke-virtual {v5}, Llns;->g()Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, Llpe;

    .line 65
    .line 66
    invoke-interface {v5, v4}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Llpe;

    .line 71
    .line 72
    const-string v5, "languageStateValueToEnum"

    .line 73
    .line 74
    const/16 v6, 0x2da

    .line 75
    .line 76
    const-string v7, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl"

    .line 77
    .line 78
    const-string v8, "RemoteLanguageManagerImpl.java"

    .line 79
    .line 80
    invoke-interface {v4, v7, v5, v6, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, Llpe;

    .line 85
    .line 86
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    const-string v5, "languageStateValueToEnum(): error while converting \'%s\' to language state."

    .line 91
    .line 92
    invoke-interface {v4, v5, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    sget-object v2, Lcll;->a:Lcll;

    .line 96
    .line 97
    :goto_1
    sget-object v4, Lcll;->a:Lcll;

    .line 98
    .line 99
    if-eq v2, v4, :cond_0

    .line 100
    .line 101
    invoke-virtual {v0, v3, v2}, Ljava/util/LinkedHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_4
    invoke-static {v0}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 110
    .line 111
    iget-object v0, v0, Lcnq;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 112
    .line 113
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Llgy;

    .line 118
    .line 119
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 120
    .line 121
    iget-object v1, v1, Lcnq;->c:Lcji;

    .line 122
    .line 123
    invoke-interface {v1}, Lcji;->S()Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-nez v1, :cond_5

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_5
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 131
    .line 132
    invoke-virtual {v1}, Lcnq;->q()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_6

    .line 137
    .line 138
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 139
    .line 140
    iget-object v1, v1, Lcnq;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    check-cast v1, Ljava/util/Locale;

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_6
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 150
    .line 151
    iget-object v1, v1, Lcnq;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    check-cast v1, Lj$/util/Optional;

    .line 158
    .line 159
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    check-cast v1, Ljava/util/Locale;

    .line 166
    .line 167
    :goto_2
    invoke-virtual {v0, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    sget-object v2, Lcll;->d:Lcll;

    .line 172
    .line 173
    if-ne v0, v2, :cond_8

    .line 174
    .line 175
    invoke-virtual {p1, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    sget-object v1, Lcll;->b:Lcll;

    .line 180
    .line 181
    if-ne v0, v1, :cond_8

    .line 182
    .line 183
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 184
    .line 185
    iget-object v0, v0, Lcnq;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 186
    .line 187
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Llgy;

    .line 192
    .line 193
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 194
    .line 195
    iget-object v1, v1, Lcnq;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 196
    .line 197
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {v0, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    sget-object v1, Lcll;->d:Lcll;

    .line 206
    .line 207
    if-ne v0, v1, :cond_7

    .line 208
    .line 209
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 210
    .line 211
    iget-object v1, v0, Lcnq;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 212
    .line 213
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    check-cast v1, Ljava/util/Locale;

    .line 218
    .line 219
    invoke-virtual {v0, v1}, Lcnq;->o(Ljava/util/Locale;)V

    .line 220
    .line 221
    .line 222
    goto :goto_3

    .line 223
    :cond_7
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 224
    .line 225
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 226
    .line 227
    invoke-virtual {v0, v1}, Lcnq;->o(Ljava/util/Locale;)V

    .line 228
    .line 229
    .line 230
    :cond_8
    :goto_3
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 231
    .line 232
    iget-object v0, v0, Lcnq;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    check-cast v0, Lj$/util/Optional;

    .line 239
    .line 240
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 241
    .line 242
    invoke-virtual {v1}, Lcnq;->q()Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    if-nez v1, :cond_9

    .line 247
    .line 248
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 249
    .line 250
    invoke-virtual {v1}, Lcnq;->q()Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-nez v1, :cond_9

    .line 255
    .line 256
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eqz v1, :cond_9

    .line 261
    .line 262
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {p1, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    sget-object v2, Lcll;->c:Lcll;

    .line 271
    .line 272
    if-ne v1, v2, :cond_9

    .line 273
    .line 274
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    if-eqz v1, :cond_9

    .line 279
    .line 280
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 281
    .line 282
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    check-cast v2, Ljava/util/Locale;

    .line 287
    .line 288
    sget-object v3, Ldzi;->h:Ldzi;

    .line 289
    .line 290
    invoke-virtual {v1, v2, v3}, Lcnq;->v(Ljava/util/Locale;Ldzi;)Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-eqz v1, :cond_9

    .line 295
    .line 296
    iget-object v1, p0, Lcnp;->a:Lcnq;

    .line 297
    .line 298
    sget-object v2, Ldzi;->h:Ldzi;

    .line 299
    .line 300
    invoke-virtual {v1, v0, v2}, Lcnq;->n(Lj$/util/Optional;Ldzi;)V

    .line 301
    .line 302
    .line 303
    :cond_9
    iget-object p0, p0, Lcnp;->a:Lcnq;

    .line 304
    .line 305
    new-instance v0, Lcnb;

    .line 306
    .line 307
    const/4 v1, 0x5

    .line 308
    invoke-direct {v0, p1, v1}, Lcnb;-><init>(Ljava/lang/Object;I)V

    .line 309
    .line 310
    .line 311
    iget-object p0, p0, Lcnq;->g:Ljava/util/List;

    .line 312
    .line 313
    invoke-static {p0, v0}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 314
    .line 315
    .line 316
    return-void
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

.method public final i(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 2
    .line 3
    iget-object v0, v0, Lcnq;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcnp;->a:Lcnq;

    .line 13
    .line 14
    iget-object v0, p0, Lcnq;->o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object p0, p0, Lcnq;->g:Ljava/util/List;

    .line 21
    .line 22
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance v1, Lcnm;

    .line 27
    .line 28
    invoke-direct {v1, p1, v0}, Lcnm;-><init>(Ljava/util/Locale;Z)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0, v1}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 32
    .line 33
    .line 34
    return-void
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
.end method

.method public final j(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 2
    .line 3
    iget-object v0, v0, Lcnq;->p:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcnn;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcnn;-><init>(Z)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcnp;->a:Lcnq;

    .line 14
    .line 15
    iget-object p0, p0, Lcnq;->g:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {p0, v0}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 18
    .line 19
    .line 20
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final k()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 2
    .line 3
    iget-object v0, v0, Lcnq;->o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcnd;

    .line 10
    .line 11
    const/4 v1, 0x5

    .line 12
    invoke-direct {v0, v1}, Lcnd;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcnp;->a:Lcnq;

    .line 16
    .line 17
    iget-object p0, p0, Lcnq;->g:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {p0, v0}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 20
    .line 21
    .line 22
    return-void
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
.end method

.method public final l()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 2
    .line 3
    iget-object v0, v0, Lcnq;->o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcnd;

    .line 10
    .line 11
    const/4 v1, 0x7

    .line 12
    invoke-direct {v0, v1}, Lcnd;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcnp;->a:Lcnq;

    .line 16
    .line 17
    iget-object p0, p0, Lcnq;->g:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {p0, v0}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 20
    .line 21
    .line 22
    return-void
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
.end method

.method public final m(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    sget-object v0, Lcnq;->a:Llph;

    .line 2
    .line 3
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/os/Bundle;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v2}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v3, v2}, Ljava/util/LinkedHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {v0}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 49
    .line 50
    iget-object v0, v0, Lcnq;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 51
    .line 52
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcnp;->a:Lcnq;

    .line 56
    .line 57
    invoke-virtual {p1}, Llgy;->o()Llhz;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Llhz;->br()Llnq;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Ljava/util/Map$Entry;

    .line 76
    .line 77
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Ljava/lang/Integer;

    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    const/4 v3, 0x2

    .line 88
    if-eq v2, v3, :cond_2

    .line 89
    .line 90
    const/4 v3, 0x1

    .line 91
    if-ne v2, v3, :cond_1

    .line 92
    .line 93
    :cond_2
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Ljava/util/Locale;

    .line 98
    .line 99
    iget-object v2, v0, Lcnq;->d:Lcpc;

    .line 100
    .line 101
    invoke-interface {v2, v1}, Lcpc;->S(Ljava/util/Locale;)V

    .line 102
    .line 103
    .line 104
    iget-object v2, v0, Lcnq;->d:Lcpc;

    .line 105
    .line 106
    invoke-interface {v2, v1}, Lcpc;->Q(Ljava/util/Locale;)V

    .line 107
    .line 108
    .line 109
    iget-object v2, v0, Lcnq;->d:Lcpc;

    .line 110
    .line 111
    invoke-interface {v2, v1}, Lcpc;->R(Ljava/util/Locale;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_3
    iget-object p0, p0, Lcnp;->a:Lcnq;

    .line 116
    .line 117
    iget-object p0, p0, Lcnq;->g:Ljava/util/List;

    .line 118
    .line 119
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    new-instance p1, Lcnd;

    .line 124
    .line 125
    const/4 v0, 0x6

    .line 126
    invoke-direct {p1, v0}, Lcnd;-><init>(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 130
    .line 131
    .line 132
    return-void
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
