.class public final synthetic Lhye;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lhym;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lhym;I)V
    .locals 0

    .line 1
    iput p2, p0, Lhye;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhye;->a:Lhym;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 13

    .line 1
    iget v0, p0, Lhye;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_b

    .line 5
    .line 6
    if-eq v0, v1, :cond_9

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x5

    .line 11
    if-eq v0, v2, :cond_8

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v0, v2, :cond_7

    .line 15
    .line 16
    const/4 v5, 0x4

    .line 17
    if-eq v0, v5, :cond_2

    .line 18
    .line 19
    if-eq v0, v4, :cond_1

    .line 20
    .line 21
    check-cast p1, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    iget-object p0, p0, Lhye;->a:Lhym;

    .line 30
    .line 31
    iget-object p0, p0, Lhym;->e:Liet;

    .line 32
    .line 33
    const/16 p1, 0x40c

    .line 34
    .line 35
    invoke-interface {p0, p1}, Liet;->k(I)V

    .line 36
    .line 37
    .line 38
    const-string p0, "%s: Failed to write back stale groups!"

    .line 39
    .line 40
    const-string p1, "ExpirationHandler"

    .line 41
    .line 42
    invoke-static {p0, p1}, Liey;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    sget-object p0, Lmai;->a:Lman;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 49
    .line 50
    iget-object p0, p0, Lhye;->a:Lhym;

    .line 51
    .line 52
    iget-object p1, p0, Lhym;->b:Lhzw;

    .line 53
    .line 54
    invoke-interface {p1}, Lhzw;->c()Lman;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    new-instance v0, Lhye;

    .line 59
    .line 60
    invoke-direct {v0, p0, v1}, Lhye;-><init>(Lhym;I)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lhym;->g:Ljava/util/concurrent/Executor;

    .line 64
    .line 65
    invoke-static {p1, v0, v1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    new-instance v0, Lhye;

    .line 70
    .line 71
    invoke-direct {v0, p0, v2}, Lhye;-><init>(Lhym;I)V

    .line 72
    .line 73
    .line 74
    iget-object p0, p0, Lhym;->g:Ljava/util/concurrent/Executor;

    .line 75
    .line 76
    invoke-static {p1, v0, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :cond_2
    check-cast p1, Ljava/util/List;

    .line 82
    .line 83
    new-instance v0, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    :cond_3
    :goto_0
    iget-object v1, p0, Lhye;->a:Lhym;

    .line 93
    .line 94
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_6

    .line 99
    .line 100
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Lhvj;

    .line 105
    .line 106
    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 107
    .line 108
    iget-object v5, v2, Lhvj;->c:Lhvi;

    .line 109
    .line 110
    if-nez v5, :cond_4

    .line 111
    .line 112
    sget-object v5, Lhvi;->a:Lhvi;

    .line 113
    .line 114
    :cond_4
    iget-wide v5, v5, Lhvi;->c:J

    .line 115
    .line 116
    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 117
    .line 118
    .line 119
    move-result-wide v4

    .line 120
    invoke-static {v2}, Lhjl;->h(Lhvj;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v6

    .line 124
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 125
    .line 126
    .line 127
    move-result-wide v4

    .line 128
    invoke-static {v4, v5}, Lhjl;->r(J)Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_5

    .line 133
    .line 134
    iget-object v5, v1, Lhym;->e:Liet;

    .line 135
    .line 136
    iget-object v7, v2, Lhvj;->d:Ljava/lang/String;

    .line 137
    .line 138
    iget v8, v2, Lhvj;->f:I

    .line 139
    .line 140
    iget-wide v9, v2, Lhvj;->s:J

    .line 141
    .line 142
    iget-object v11, v2, Lhvj;->t:Ljava/lang/String;

    .line 143
    .line 144
    const/16 v6, 0x41c

    .line 145
    .line 146
    invoke-interface/range {v5 .. v11}, Liet;->l(ILjava/lang/String;IJLjava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-static {v2}, Lhjl;->p(Lhvj;)Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-eqz v4, :cond_3

    .line 154
    .line 155
    iget-object v4, v1, Lhym;->a:Landroid/content/Context;

    .line 156
    .line 157
    iget-object v5, v1, Lhym;->f:Lkzi;

    .line 158
    .line 159
    iget-object v1, v1, Lhym;->j:Lnzn;

    .line 160
    .line 161
    invoke-static {v4, v5, v2, v1}, Lhjl;->y(Landroid/content/Context;Lkzi;Lhvj;Lnzn;)V

    .line 162
    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_5
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_6
    iget-object p0, v1, Lhym;->b:Lhzw;

    .line 170
    .line 171
    invoke-interface {p0}, Lhzw;->k()Lman;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    new-instance p1, Lhyf;

    .line 176
    .line 177
    invoke-direct {p1, v1, v0, v3}, Lhyf;-><init>(Lhym;Ljava/lang/Object;I)V

    .line 178
    .line 179
    .line 180
    iget-object v0, v1, Lhym;->g:Ljava/util/concurrent/Executor;

    .line 181
    .line 182
    invoke-static {p0, p1, v0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    return-object p0

    .line 187
    :cond_7
    iget-object p0, p0, Lhye;->a:Lhym;

    .line 188
    .line 189
    check-cast p1, Ljava/util/Set;

    .line 190
    .line 191
    iget-object v0, p0, Lhym;->d:Licd;

    .line 192
    .line 193
    invoke-interface {v0}, Licd;->c()Lman;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    new-instance v2, Lhyf;

    .line 198
    .line 199
    invoke-direct {v2, p0, p1, v1}, Lhyf;-><init>(Lhym;Ljava/lang/Object;I)V

    .line 200
    .line 201
    .line 202
    iget-object p0, p0, Lhym;->g:Ljava/util/concurrent/Executor;

    .line 203
    .line 204
    invoke-static {v0, v2, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    return-object p0

    .line 209
    :cond_8
    check-cast p1, Ljava/lang/Void;

    .line 210
    .line 211
    iget-object p0, p0, Lhye;->a:Lhym;

    .line 212
    .line 213
    iget-object p1, p0, Lhym;->b:Lhzw;

    .line 214
    .line 215
    invoke-interface {p1}, Lhzw;->c()Lman;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    new-instance v0, Lhye;

    .line 220
    .line 221
    invoke-direct {v0, p0, v3}, Lhye;-><init>(Lhym;I)V

    .line 222
    .line 223
    .line 224
    iget-object v1, p0, Lhym;->g:Ljava/util/concurrent/Executor;

    .line 225
    .line 226
    invoke-static {p1, v0, v1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    new-instance v0, Lhye;

    .line 231
    .line 232
    invoke-direct {v0, p0, v4}, Lhye;-><init>(Lhym;I)V

    .line 233
    .line 234
    .line 235
    iget-object p0, p0, Lhym;->g:Ljava/util/concurrent/Executor;

    .line 236
    .line 237
    invoke-static {p1, v0, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    return-object p0

    .line 242
    :cond_9
    check-cast p1, Ljava/util/List;

    .line 243
    .line 244
    new-instance v0, Ljava/util/HashSet;

    .line 245
    .line 246
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 247
    .line 248
    .line 249
    new-instance v1, Ljava/util/ArrayList;

    .line 250
    .line 251
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 252
    .line 253
    .line 254
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-eqz v2, :cond_a

    .line 263
    .line 264
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    check-cast v2, Licm;

    .line 269
    .line 270
    iget-object v2, v2, Licm;->b:Lhvj;

    .line 271
    .line 272
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    goto :goto_1

    .line 276
    :cond_a
    iget-object p0, p0, Lhye;->a:Lhym;

    .line 277
    .line 278
    iget-object p1, p0, Lhym;->b:Lhzw;

    .line 279
    .line 280
    invoke-interface {p1}, Lhzw;->e()Lman;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    new-instance v2, Lhyh;

    .line 285
    .line 286
    invoke-direct {v2, p0, v1, v0}, Lhyh;-><init>(Lhym;Ljava/util/List;Ljava/util/Set;)V

    .line 287
    .line 288
    .line 289
    iget-object p0, p0, Lhym;->g:Ljava/util/concurrent/Executor;

    .line 290
    .line 291
    invoke-static {p1, v2, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    return-object p0

    .line 296
    :cond_b
    check-cast p1, Ljava/util/List;

    .line 297
    .line 298
    new-instance v0, Ljava/util/ArrayList;

    .line 299
    .line 300
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 301
    .line 302
    .line 303
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    :cond_c
    :goto_2
    iget-object v2, p0, Lhye;->a:Lhym;

    .line 308
    .line 309
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    if-eqz v3, :cond_d

    .line 314
    .line 315
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    check-cast v3, Licm;

    .line 320
    .line 321
    iget-object v4, v3, Licm;->a:Lhvs;

    .line 322
    .line 323
    iget-object v3, v3, Licm;->b:Lhvj;

    .line 324
    .line 325
    invoke-static {v3}, Lhjl;->h(Lhvj;)J

    .line 326
    .line 327
    .line 328
    move-result-wide v5

    .line 329
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    sget v8, Liey;->a:I

    .line 334
    .line 335
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 336
    .line 337
    .line 338
    invoke-static {v5, v6}, Lhjl;->r(J)Z

    .line 339
    .line 340
    .line 341
    move-result v5

    .line 342
    if-eqz v5, :cond_c

    .line 343
    .line 344
    iget-object v6, v2, Lhym;->e:Liet;

    .line 345
    .line 346
    iget-object v8, v3, Lhvj;->d:Ljava/lang/String;

    .line 347
    .line 348
    iget v9, v3, Lhvj;->f:I

    .line 349
    .line 350
    iget-wide v10, v3, Lhvj;->s:J

    .line 351
    .line 352
    iget-object v12, v3, Lhvj;->t:Ljava/lang/String;

    .line 353
    .line 354
    const/16 v7, 0x41b

    .line 355
    .line 356
    invoke-interface/range {v6 .. v12}, Liet;->l(ILjava/lang/String;IJLjava/lang/String;)V

    .line 357
    .line 358
    .line 359
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    invoke-static {v3}, Lhjl;->p(Lhvj;)Z

    .line 363
    .line 364
    .line 365
    move-result v4

    .line 366
    if-eqz v4, :cond_c

    .line 367
    .line 368
    iget-object v4, v2, Lhym;->a:Landroid/content/Context;

    .line 369
    .line 370
    iget-object v5, v2, Lhym;->f:Lkzi;

    .line 371
    .line 372
    iget-object v2, v2, Lhym;->j:Lnzn;

    .line 373
    .line 374
    invoke-static {v4, v5, v3, v2}, Lhjl;->y(Landroid/content/Context;Lkzi;Lhvj;Lnzn;)V

    .line 375
    .line 376
    .line 377
    goto :goto_2

    .line 378
    :cond_d
    iget-object p0, v2, Lhym;->b:Lhzw;

    .line 379
    .line 380
    invoke-interface {p0, v0}, Lhzw;->j(Ljava/util/List;)Lman;

    .line 381
    .line 382
    .line 383
    move-result-object p0

    .line 384
    new-instance p1, Lhyk;

    .line 385
    .line 386
    invoke-direct {p1, v2, v1}, Lhyk;-><init>(Ljava/lang/Object;I)V

    .line 387
    .line 388
    .line 389
    iget-object v0, v2, Lhym;->g:Ljava/util/concurrent/Executor;

    .line 390
    .line 391
    invoke-static {p0, p1, v0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 392
    .line 393
    .line 394
    move-result-object p0

    .line 395
    return-object p0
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
