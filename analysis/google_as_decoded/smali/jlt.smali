.class public final synthetic Ljlt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljlt;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljlt;->a:Ljava/lang/Object;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Ljlt;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_b

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_3

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    check-cast p1, Llhz;

    .line 12
    .line 13
    iget-object p0, p0, Ljlt;->a:Ljava/lang/Object;

    .line 14
    .line 15
    sget-object v0, Ljlv;->a:Llph;

    .line 16
    .line 17
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    new-instance v0, Ljlu;

    .line 22
    .line 23
    invoke-direct {v0, p1, v2}, Ljlu;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Lled;->b:Lj$/util/stream/Collector;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Llhz;

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    check-cast p1, Ljnp;

    .line 40
    .line 41
    new-instance v0, Llhx;

    .line 42
    .line 43
    invoke-direct {v0}, Llhx;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object p1, p1, Ljnp;->b:Lmoo;

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Ljlt;->a:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, Ljlv;

    .line 54
    .line 55
    iget-boolean p0, p0, Ljlv;->c:Z

    .line 56
    .line 57
    if-eqz p0, :cond_2

    .line 58
    .line 59
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    sget-object p1, Ljno;->b:Ljno;

    .line 68
    .line 69
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 74
    .line 75
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_1

    .line 80
    .line 81
    invoke-virtual {p1}, Lmns;->o()V

    .line 82
    .line 83
    .line 84
    :cond_1
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 85
    .line 86
    check-cast v1, Ljno;

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    iget v3, v1, Ljno;->c:I

    .line 92
    .line 93
    or-int/2addr v2, v3

    .line 94
    iput v2, v1, Ljno;->c:I

    .line 95
    .line 96
    iput-object p0, v1, Ljno;->d:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    check-cast p0, Ljno;

    .line 103
    .line 104
    invoke-virtual {v0, p0}, Llhx;->j(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_2
    invoke-virtual {v0}, Llhx;->g()Llhz;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    :cond_3
    check-cast p1, Llhz;

    .line 113
    .line 114
    sget-object v0, Ljlv;->a:Llph;

    .line 115
    .line 116
    new-instance v0, Ljava/util/HashMap;

    .line 117
    .line 118
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, Llhz;->br()Llnq;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-eqz v3, :cond_a

    .line 130
    .line 131
    iget-object v3, p0, Ljlt;->a:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    check-cast v4, Ljno;

    .line 138
    .line 139
    sget-object v5, Lkyi;->a:Lkyi;

    .line 140
    .line 141
    check-cast v3, Llhz;

    .line 142
    .line 143
    invoke-virtual {v3}, Llhz;->br()Llnq;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    :cond_4
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    const-string v7, "com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState"

    .line 152
    .line 153
    const-string v8, "LanguagePackRequestState.java"

    .line 154
    .line 155
    if-eqz v6, :cond_9

    .line 156
    .line 157
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    check-cast v6, Ljkw;

    .line 162
    .line 163
    iget v9, v4, Ljno;->c:I

    .line 164
    .line 165
    and-int/2addr v9, v2

    .line 166
    if-nez v9, :cond_5

    .line 167
    .line 168
    sget-object v9, Ljlv;->a:Llph;

    .line 169
    .line 170
    invoke-virtual {v9}, Llns;->h()Lloq;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    check-cast v9, Llpe;

    .line 175
    .line 176
    const-string v10, "isPackRelevantForRequest"

    .line 177
    .line 178
    const/16 v11, 0xc7

    .line 179
    .line 180
    invoke-interface {v9, v7, v10, v11, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    check-cast v7, Llpe;

    .line 185
    .line 186
    const-string v8, "Languagepack request is missing locale. This is probably a bug by the caller."

    .line 187
    .line 188
    invoke-interface {v7, v8}, Llpe;->s(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :cond_5
    iget v7, v4, Ljno;->c:I

    .line 192
    .line 193
    and-int/2addr v7, v2

    .line 194
    if-eqz v7, :cond_6

    .line 195
    .line 196
    iget-object v7, v4, Ljno;->d:Ljava/lang/String;

    .line 197
    .line 198
    iget-object v8, v6, Ljkw;->a:Ljava/util/Locale;

    .line 199
    .line 200
    invoke-virtual {v8}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v7

    .line 208
    if-eqz v7, :cond_4

    .line 209
    .line 210
    :cond_6
    iget v7, v4, Ljno;->c:I

    .line 211
    .line 212
    and-int/2addr v7, v1

    .line 213
    if-eqz v7, :cond_7

    .line 214
    .line 215
    iget-wide v7, v4, Ljno;->e:J

    .line 216
    .line 217
    iget v9, v6, Ljkw;->b:I

    .line 218
    .line 219
    int-to-long v9, v9

    .line 220
    cmp-long v7, v7, v9

    .line 221
    .line 222
    if-nez v7, :cond_4

    .line 223
    .line 224
    :cond_7
    invoke-virtual {v5}, Lkzi;->e()Z

    .line 225
    .line 226
    .line 227
    move-result v7

    .line 228
    if-eqz v7, :cond_8

    .line 229
    .line 230
    invoke-virtual {v5}, Lkzi;->b()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    check-cast v7, Ljkw;

    .line 235
    .line 236
    iget v7, v7, Ljkw;->b:I

    .line 237
    .line 238
    iget v8, v6, Ljkw;->b:I

    .line 239
    .line 240
    if-lt v7, v8, :cond_8

    .line 241
    .line 242
    invoke-virtual {v5}, Lkzi;->b()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    check-cast v7, Ljkw;

    .line 247
    .line 248
    iget v7, v7, Ljkw;->b:I

    .line 249
    .line 250
    iget v8, v6, Ljkw;->b:I

    .line 251
    .line 252
    if-ne v7, v8, :cond_4

    .line 253
    .line 254
    invoke-virtual {v6}, Ljkw;->c()Z

    .line 255
    .line 256
    .line 257
    move-result v7

    .line 258
    if-nez v7, :cond_4

    .line 259
    .line 260
    :cond_8
    invoke-static {v6}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    goto :goto_1

    .line 265
    :cond_9
    sget-object v3, Ljlv;->a:Llph;

    .line 266
    .line 267
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    check-cast v3, Llpe;

    .line 272
    .line 273
    const-string v6, "resolveDesiredLanguagePacks"

    .line 274
    .line 275
    const/16 v9, 0x72

    .line 276
    .line 277
    invoke-interface {v3, v7, v6, v9, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    check-cast v3, Llpe;

    .line 282
    .line 283
    const-string v6, "Assigning language pack %s for request %s"

    .line 284
    .line 285
    invoke-interface {v3, v6, v5, v4}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    goto/16 :goto_0

    .line 292
    .line 293
    :cond_a
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    new-instance p1, Ljlq;

    .line 302
    .line 303
    invoke-direct {p1}, Ljlq;-><init>()V

    .line 304
    .line 305
    .line 306
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    new-instance p1, Ljlr;

    .line 311
    .line 312
    invoke-direct {p1}, Ljlr;-><init>()V

    .line 313
    .line 314
    .line 315
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 316
    .line 317
    .line 318
    move-result-object p0

    .line 319
    invoke-interface {p0}, Lj$/util/stream/Stream;->distinct()Lj$/util/stream/Stream;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    sget-object p1, Lled;->b:Lj$/util/stream/Collector;

    .line 324
    .line 325
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object p0

    .line 329
    check-cast p0, Llhz;

    .line 330
    .line 331
    return-object p0

    .line 332
    :cond_b
    check-cast p1, Ljnp;

    .line 333
    .line 334
    sget-object v0, Ljlv;->a:Llph;

    .line 335
    .line 336
    sget-object v0, Ljnp;->a:Ljnp;

    .line 337
    .line 338
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    new-instance v1, Llhx;

    .line 343
    .line 344
    invoke-direct {v1}, Llhx;-><init>()V

    .line 345
    .line 346
    .line 347
    iget-object p1, p1, Ljnp;->b:Lmoo;

    .line 348
    .line 349
    invoke-virtual {v1, p1}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 350
    .line 351
    .line 352
    iget-object p0, p0, Ljlt;->a:Ljava/lang/Object;

    .line 353
    .line 354
    invoke-virtual {v1, p0}, Llhx;->j(Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v1}, Llhx;->g()Llhz;

    .line 358
    .line 359
    .line 360
    move-result-object p0

    .line 361
    invoke-virtual {p0}, Llgh;->w()Llgq;

    .line 362
    .line 363
    .line 364
    move-result-object p0

    .line 365
    invoke-virtual {v0, p0}, Lmns;->Z(Ljava/lang/Iterable;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 369
    .line 370
    .line 371
    move-result-object p0

    .line 372
    check-cast p0, Ljnp;

    .line 373
    .line 374
    return-object p0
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
