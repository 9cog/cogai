.class public final synthetic Lfsz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfsz;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget p0, p0, Lfsz;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lfow;

    .line 9
    .line 10
    invoke-static {p1}, Ldoz;->aa(Lfow;)Lfsn;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast p1, Lfpa;

    .line 16
    .line 17
    new-instance p0, Lfsq;

    .line 18
    .line 19
    invoke-direct {p0}, Lfsq;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p1, Lfpa;->c:Lmoo;

    .line 23
    .line 24
    new-instance v1, Lfsz;

    .line 25
    .line 26
    const/4 v2, 0x6

    .line 27
    invoke-direct {v1, v2}, Lfsz;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v1}, Lhie;->S(Ljava/util/List;Lkza;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, Lfsq;->b(Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p1, Lfpa;->d:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lfsq;->c(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p1, Lfpa;->e:Lmof;

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lfsq;->a(Ljava/util/List;)V

    .line 45
    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_1
    check-cast p1, Lfov;

    .line 49
    .line 50
    new-instance p0, Lfsm;

    .line 51
    .line 52
    invoke-direct {p0}, Lfsm;-><init>()V

    .line 53
    .line 54
    .line 55
    iget-object v0, p1, Lfov;->c:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lfsm;->c(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p1, Lfov;->d:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Lfsm;->b(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p1, Lfov;->e:Lfou;

    .line 66
    .line 67
    if-nez v0, :cond_0

    .line 68
    .line 69
    sget-object v0, Lfou;->a:Lfou;

    .line 70
    .line 71
    :cond_0
    invoke-static {v0}, Ldoz;->Z(Lfou;)Lfsl;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p0, v0}, Lfsm;->d(Lfsl;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p1, Lfov;->f:Lmoo;

    .line 79
    .line 80
    new-instance v1, Lfsz;

    .line 81
    .line 82
    const/4 v2, 0x4

    .line 83
    invoke-direct {v1, v2}, Lfsz;-><init>(I)V

    .line 84
    .line 85
    .line 86
    invoke-static {v0, v1}, Lhie;->S(Ljava/util/List;Lkza;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p0, v0}, Lfsm;->a(Ljava/util/List;)V

    .line 91
    .line 92
    .line 93
    iget-boolean v0, p1, Lfov;->g:Z

    .line 94
    .line 95
    iput-boolean v0, p0, Lfsm;->i:Z

    .line 96
    .line 97
    iget-object p1, p1, Lfov;->h:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {p0, p1}, Lfsm;->e(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_2
    check-cast p1, Lfpf;

    .line 104
    .line 105
    new-instance p0, Lfsu;

    .line 106
    .line 107
    invoke-direct {p0}, Lfsu;-><init>()V

    .line 108
    .line 109
    .line 110
    iget-object v0, p1, Lfpf;->c:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {p0, v0}, Lfsu;->c(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget v0, p1, Lfpf;->d:I

    .line 116
    .line 117
    invoke-static {v0}, Ldor;->D(I)I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-nez v0, :cond_1

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_1
    move v1, v0

    .line 125
    :goto_0
    add-int/lit8 v1, v1, -0x1

    .line 126
    .line 127
    invoke-static {v1}, Lfss;->d(I)I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    invoke-virtual {p0, v0}, Lfsu;->e(I)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p1, Lfpf;->e:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {p0, v0}, Lfsu;->d(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget v0, p1, Lfpf;->f:I

    .line 140
    .line 141
    iput v0, p0, Lfsu;->f:I

    .line 142
    .line 143
    iget v0, p1, Lfpf;->g:F

    .line 144
    .line 145
    iput v0, p0, Lfsu;->g:F

    .line 146
    .line 147
    iget-wide v0, p1, Lfpf;->h:J

    .line 148
    .line 149
    iput-wide v0, p0, Lfsu;->h:J

    .line 150
    .line 151
    iget-boolean v0, p1, Lfpf;->i:Z

    .line 152
    .line 153
    iput-boolean v0, p0, Lfsu;->i:Z

    .line 154
    .line 155
    iget-object v0, p1, Lfpf;->j:Lfpe;

    .line 156
    .line 157
    if-nez v0, :cond_2

    .line 158
    .line 159
    sget-object v0, Lfpe;->a:Lfpe;

    .line 160
    .line 161
    :cond_2
    invoke-static {v0}, Ldoz;->ac(Lfpe;)Lfst;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {p0, v0}, Lfsu;->b(Lfst;)V

    .line 166
    .line 167
    .line 168
    iget-object p1, p1, Lfpf;->k:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {p0, p1}, Lfsu;->a(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    return-object p0

    .line 174
    :pswitch_3
    check-cast p1, Lfow;

    .line 175
    .line 176
    invoke-static {p1}, Ldoz;->aa(Lfow;)Lfsn;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    return-object p0

    .line 181
    :pswitch_4
    check-cast p1, Lfnp;

    .line 182
    .line 183
    new-instance p0, Lfrl;

    .line 184
    .line 185
    invoke-direct {p0}, Lfrl;-><init>()V

    .line 186
    .line 187
    .line 188
    iget-object v2, p1, Lfnp;->c:Lmoo;

    .line 189
    .line 190
    new-instance v3, Lfsz;

    .line 191
    .line 192
    const/16 v4, 0xa

    .line 193
    .line 194
    invoke-direct {v3, v4}, Lfsz;-><init>(I)V

    .line 195
    .line 196
    .line 197
    invoke-static {v2, v3}, Lhie;->S(Ljava/util/List;Lkza;)Ljava/util/List;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    invoke-virtual {p0, v2}, Lfrl;->a(Ljava/util/List;)V

    .line 202
    .line 203
    .line 204
    iget-object v2, p1, Lfnp;->d:Lmoo;

    .line 205
    .line 206
    new-instance v3, Lfsz;

    .line 207
    .line 208
    invoke-direct {v3, v0}, Lfsz;-><init>(I)V

    .line 209
    .line 210
    .line 211
    invoke-static {v2, v3}, Lhie;->S(Ljava/util/List;Lkza;)Ljava/util/List;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {p0, v2}, Lfrl;->b(Ljava/util/List;)V

    .line 216
    .line 217
    .line 218
    iget-object v2, p1, Lfnp;->e:Ljava/lang/String;

    .line 219
    .line 220
    iput-object v2, p0, Lfrl;->f:Ljava/lang/String;

    .line 221
    .line 222
    if-eqz v2, :cond_3

    .line 223
    .line 224
    move v0, v1

    .line 225
    :cond_3
    iput-boolean v0, p0, Lfrl;->e:Z

    .line 226
    .line 227
    iget v0, p1, Lfnp;->f:I

    .line 228
    .line 229
    iput v0, p0, Lfrl;->g:I

    .line 230
    .line 231
    iget-object p1, p1, Lfnp;->g:Lmoo;

    .line 232
    .line 233
    new-instance v0, Lfsz;

    .line 234
    .line 235
    const/4 v2, 0x2

    .line 236
    invoke-direct {v0, v2}, Lfsz;-><init>(I)V

    .line 237
    .line 238
    .line 239
    invoke-static {p1, v0}, Lhie;->S(Ljava/util/List;Lkza;)Ljava/util/List;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    iput-object p1, p0, Lfrl;->i:Ljava/util/List;

    .line 244
    .line 245
    iput-boolean v1, p0, Lfrl;->h:Z

    .line 246
    .line 247
    return-object p0

    .line 248
    :pswitch_5
    check-cast p1, Lfou;

    .line 249
    .line 250
    invoke-static {p1}, Ldoz;->Z(Lfou;)Lfsl;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    return-object p0

    .line 255
    :pswitch_6
    check-cast p1, Lfpd;

    .line 256
    .line 257
    new-instance p0, Lfss;

    .line 258
    .line 259
    invoke-direct {p0}, Lfss;-><init>()V

    .line 260
    .line 261
    .line 262
    iget-object v2, p1, Lfpd;->c:Ljava/lang/String;

    .line 263
    .line 264
    iput-object v2, p0, Lfss;->b:Ljava/lang/String;

    .line 265
    .line 266
    if-eqz v2, :cond_4

    .line 267
    .line 268
    move v2, v1

    .line 269
    goto :goto_1

    .line 270
    :cond_4
    move v2, v0

    .line 271
    :goto_1
    iput-boolean v2, p0, Lfss;->a:Z

    .line 272
    .line 273
    iget-object p1, p1, Lfpd;->d:Ljava/lang/String;

    .line 274
    .line 275
    iput-object p1, p0, Lfss;->d:Ljava/lang/String;

    .line 276
    .line 277
    if-eqz p1, :cond_5

    .line 278
    .line 279
    move v0, v1

    .line 280
    :cond_5
    iput-boolean v0, p0, Lfss;->c:Z

    .line 281
    .line 282
    return-object p0

    .line 283
    :pswitch_7
    check-cast p1, Lfns;

    .line 284
    .line 285
    new-instance p0, Lfrn;

    .line 286
    .line 287
    invoke-direct {p0}, Lfrn;-><init>()V

    .line 288
    .line 289
    .line 290
    iget-object v2, p1, Lfns;->c:Lfnl;

    .line 291
    .line 292
    if-nez v2, :cond_6

    .line 293
    .line 294
    sget-object v2, Lfnl;->a:Lfnl;

    .line 295
    .line 296
    :cond_6
    new-instance v3, Lfss;

    .line 297
    .line 298
    invoke-direct {v3}, Lfss;-><init>()V

    .line 299
    .line 300
    .line 301
    iget-object v4, v2, Lfnl;->c:Ljava/lang/String;

    .line 302
    .line 303
    iput-object v4, v3, Lfss;->b:Ljava/lang/String;

    .line 304
    .line 305
    if-eqz v4, :cond_7

    .line 306
    .line 307
    move v4, v1

    .line 308
    goto :goto_2

    .line 309
    :cond_7
    move v4, v0

    .line 310
    :goto_2
    iput-boolean v4, v3, Lfss;->a:Z

    .line 311
    .line 312
    iget-object v2, v2, Lfnl;->d:Ljava/lang/String;

    .line 313
    .line 314
    iput-object v2, v3, Lfss;->d:Ljava/lang/String;

    .line 315
    .line 316
    if-eqz v2, :cond_8

    .line 317
    .line 318
    move v2, v1

    .line 319
    goto :goto_3

    .line 320
    :cond_8
    move v2, v0

    .line 321
    :goto_3
    iput-boolean v2, v3, Lfss;->c:Z

    .line 322
    .line 323
    iput-object v3, p0, Lfrn;->e:Lfss;

    .line 324
    .line 325
    iput-boolean v1, p0, Lfrn;->a:Z

    .line 326
    .line 327
    iget-object v2, p1, Lfns;->d:Lfnm;

    .line 328
    .line 329
    if-nez v2, :cond_9

    .line 330
    .line 331
    sget-object v2, Lfnm;->a:Lfnm;

    .line 332
    .line 333
    :cond_9
    new-instance v3, Lfsw;

    .line 334
    .line 335
    invoke-direct {v3}, Lfsw;-><init>()V

    .line 336
    .line 337
    .line 338
    iget-object v4, v2, Lfnm;->c:Ljava/lang/String;

    .line 339
    .line 340
    iput-object v4, v3, Lfsw;->f:Ljava/lang/Object;

    .line 341
    .line 342
    if-eqz v4, :cond_a

    .line 343
    .line 344
    move v4, v1

    .line 345
    goto :goto_4

    .line 346
    :cond_a
    move v4, v0

    .line 347
    :goto_4
    iput-boolean v4, v3, Lfsw;->c:Z

    .line 348
    .line 349
    iget-object v4, v2, Lfnm;->d:Lfno;

    .line 350
    .line 351
    if-nez v4, :cond_b

    .line 352
    .line 353
    sget-object v4, Lfno;->a:Lfno;

    .line 354
    .line 355
    :cond_b
    new-instance v5, Lmjc;

    .line 356
    .line 357
    const/4 v6, 0x0

    .line 358
    invoke-direct {v5, v6}, Lmjc;-><init>([B)V

    .line 359
    .line 360
    .line 361
    iget-object v4, v4, Lfno;->c:Ljava/lang/String;

    .line 362
    .line 363
    iput-object v4, v5, Lmjc;->b:Ljava/lang/Object;

    .line 364
    .line 365
    if-eqz v4, :cond_c

    .line 366
    .line 367
    move v4, v1

    .line 368
    goto :goto_5

    .line 369
    :cond_c
    move v4, v0

    .line 370
    :goto_5
    iput-boolean v4, v5, Lmjc;->a:Z

    .line 371
    .line 372
    iput-object v5, v3, Lfsw;->e:Ljava/lang/Object;

    .line 373
    .line 374
    iput-boolean v1, v3, Lfsw;->b:Z

    .line 375
    .line 376
    iget v2, v2, Lfnm;->e:I

    .line 377
    .line 378
    invoke-static {v2}, La;->C(I)I

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    if-nez v2, :cond_d

    .line 383
    .line 384
    move v2, v1

    .line 385
    :cond_d
    add-int/lit8 v2, v2, -0x1

    .line 386
    .line 387
    invoke-static {v2}, Ldor;->O(I)I

    .line 388
    .line 389
    .line 390
    move-result v2

    .line 391
    iput v2, v3, Lfsw;->d:I

    .line 392
    .line 393
    if-eqz v2, :cond_e

    .line 394
    .line 395
    move v2, v1

    .line 396
    goto :goto_6

    .line 397
    :cond_e
    move v2, v0

    .line 398
    :goto_6
    iput-boolean v2, v3, Lfsw;->a:Z

    .line 399
    .line 400
    iput-object v3, p0, Lfrn;->f:Lfsw;

    .line 401
    .line 402
    iput-boolean v1, p0, Lfrn;->b:Z

    .line 403
    .line 404
    iget-object v2, p1, Lfns;->e:Lfnr;

    .line 405
    .line 406
    if-nez v2, :cond_f

    .line 407
    .line 408
    sget-object v2, Lfnr;->a:Lfnr;

    .line 409
    .line 410
    :cond_f
    new-instance v3, Lmjc;

    .line 411
    .line 412
    invoke-direct {v3, v6}, Lmjc;-><init>([B)V

    .line 413
    .line 414
    .line 415
    iget-object v2, v2, Lfnr;->c:Ljava/lang/String;

    .line 416
    .line 417
    iput-object v2, v3, Lmjc;->b:Ljava/lang/Object;

    .line 418
    .line 419
    if-eqz v2, :cond_10

    .line 420
    .line 421
    move v0, v1

    .line 422
    :cond_10
    iput-boolean v0, v3, Lmjc;->a:Z

    .line 423
    .line 424
    iput-object v3, p0, Lfrn;->g:Lmjc;

    .line 425
    .line 426
    iput-boolean v1, p0, Lfrn;->c:Z

    .line 427
    .line 428
    iget p1, p1, Lfns;->f:F

    .line 429
    .line 430
    iput p1, p0, Lfrn;->d:F

    .line 431
    .line 432
    return-object p0

    .line 433
    :pswitch_8
    check-cast p1, Lfoz;

    .line 434
    .line 435
    new-instance p0, Lfsp;

    .line 436
    .line 437
    invoke-direct {p0}, Lfsp;-><init>()V

    .line 438
    .line 439
    .line 440
    iget-object v2, p1, Lfoz;->c:Ljava/lang/String;

    .line 441
    .line 442
    invoke-virtual {p0, v2}, Lfsp;->e(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    iget-object v2, p1, Lfoz;->d:Lmoo;

    .line 446
    .line 447
    new-instance v3, Lfsz;

    .line 448
    .line 449
    const/16 v4, 0x8

    .line 450
    .line 451
    invoke-direct {v3, v4}, Lfsz;-><init>(I)V

    .line 452
    .line 453
    .line 454
    invoke-static {v2, v3}, Lhie;->S(Ljava/util/List;Lkza;)Ljava/util/List;

    .line 455
    .line 456
    .line 457
    move-result-object v2

    .line 458
    invoke-virtual {p0, v2}, Lfsp;->a(Ljava/util/List;)V

    .line 459
    .line 460
    .line 461
    iget-object v2, p1, Lfoz;->e:Lmoo;

    .line 462
    .line 463
    new-instance v3, Lfsz;

    .line 464
    .line 465
    const/16 v4, 0x9

    .line 466
    .line 467
    invoke-direct {v3, v4}, Lfsz;-><init>(I)V

    .line 468
    .line 469
    .line 470
    invoke-static {v2, v3}, Lhie;->S(Ljava/util/List;Lkza;)Ljava/util/List;

    .line 471
    .line 472
    .line 473
    move-result-object v2

    .line 474
    invoke-virtual {p0, v2}, Lfsp;->d(Ljava/util/List;)V

    .line 475
    .line 476
    .line 477
    iget-object v2, p1, Lfoz;->f:Ljava/lang/String;

    .line 478
    .line 479
    invoke-virtual {p0, v2}, Lfsp;->g(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    iget-object v2, p1, Lfoz;->g:Ljava/lang/String;

    .line 483
    .line 484
    invoke-virtual {p0, v2}, Lfsp;->c(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    iget-object v2, p1, Lfoz;->h:Ljava/lang/String;

    .line 488
    .line 489
    invoke-virtual {p0, v2}, Lfsp;->b(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    iget-object v2, p1, Lfoz;->i:Ljava/lang/String;

    .line 493
    .line 494
    invoke-virtual {p0, v2}, Lfsp;->h(Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    iget v2, p1, Lfoz;->j:F

    .line 498
    .line 499
    iput v2, p0, Lfsp;->o:F

    .line 500
    .line 501
    iget v2, p1, Lfoz;->k:I

    .line 502
    .line 503
    iput v2, p0, Lfsp;->p:I

    .line 504
    .line 505
    iget v2, p1, Lfoz;->l:I

    .line 506
    .line 507
    iput v2, p0, Lfsp;->q:I

    .line 508
    .line 509
    iget-boolean v2, p1, Lfoz;->m:Z

    .line 510
    .line 511
    iput-boolean v2, p0, Lfsp;->r:Z

    .line 512
    .line 513
    iget v2, p1, Lfoz;->n:I

    .line 514
    .line 515
    iput v2, p0, Lfsp;->s:I

    .line 516
    .line 517
    iget v2, p1, Lfoz;->o:I

    .line 518
    .line 519
    iput v2, p0, Lfsp;->t:I

    .line 520
    .line 521
    iget v2, p1, Lfoz;->p:I

    .line 522
    .line 523
    iput v2, p0, Lfsp;->u:I

    .line 524
    .line 525
    iget v2, p1, Lfoz;->q:I

    .line 526
    .line 527
    iput v2, p0, Lfsp;->v:I

    .line 528
    .line 529
    iget-object v2, p1, Lfoz;->r:Ljava/lang/String;

    .line 530
    .line 531
    invoke-virtual {p0, v2}, Lfsp;->f(Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    iget v2, p1, Lfoz;->s:I

    .line 535
    .line 536
    invoke-static {v2}, Ldor;->ac(I)I

    .line 537
    .line 538
    .line 539
    move-result v2

    .line 540
    if-nez v2, :cond_11

    .line 541
    .line 542
    move v2, v1

    .line 543
    :cond_11
    add-int/lit8 v2, v2, -0x1

    .line 544
    .line 545
    invoke-static {v2}, Ldoz;->aA(I)I

    .line 546
    .line 547
    .line 548
    move-result v2

    .line 549
    invoke-virtual {p0, v2}, Lfsp;->i(I)V

    .line 550
    .line 551
    .line 552
    iget-boolean v2, p1, Lfoz;->t:Z

    .line 553
    .line 554
    iput-boolean v2, p0, Lfsp;->z:Z

    .line 555
    .line 556
    iget-object p1, p1, Lfoz;->u:Lmoo;

    .line 557
    .line 558
    iput-object p1, p0, Lfsp;->B:Ljava/util/List;

    .line 559
    .line 560
    if-eqz p1, :cond_12

    .line 561
    .line 562
    move v0, v1

    .line 563
    :cond_12
    iput-boolean v0, p0, Lfsp;->A:Z

    .line 564
    .line 565
    return-object p0

    .line 566
    :pswitch_9
    check-cast p1, Lfnt;

    .line 567
    .line 568
    new-instance p0, Lfro;

    .line 569
    .line 570
    invoke-direct {p0}, Lfro;-><init>()V

    .line 571
    .line 572
    .line 573
    iget-object v0, p1, Lfnt;->c:Lmof;

    .line 574
    .line 575
    invoke-virtual {p0, v0}, Lfro;->c(Ljava/util/List;)V

    .line 576
    .line 577
    .line 578
    iget-object v0, p1, Lfnt;->d:Ljava/lang/String;

    .line 579
    .line 580
    invoke-virtual {p0, v0}, Lfro;->a(Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    iget-boolean v0, p1, Lfnt;->e:Z

    .line 584
    .line 585
    iput-boolean v0, p0, Lfro;->e:Z

    .line 586
    .line 587
    iget v0, p1, Lfnt;->f:I

    .line 588
    .line 589
    iput v0, p0, Lfro;->f:I

    .line 590
    .line 591
    iget-object v0, p1, Lfnt;->g:Ljava/lang/String;

    .line 592
    .line 593
    invoke-virtual {p0, v0}, Lfro;->b(Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    iget v0, p1, Lfnt;->h:I

    .line 597
    .line 598
    invoke-static {v0}, Ldor;->ac(I)I

    .line 599
    .line 600
    .line 601
    move-result v0

    .line 602
    if-nez v0, :cond_13

    .line 603
    .line 604
    goto :goto_7

    .line 605
    :cond_13
    move v1, v0

    .line 606
    :goto_7
    add-int/lit8 v1, v1, -0x1

    .line 607
    .line 608
    invoke-static {v1}, Ldoz;->aA(I)I

    .line 609
    .line 610
    .line 611
    move-result v0

    .line 612
    invoke-virtual {p0, v0}, Lfro;->d(I)V

    .line 613
    .line 614
    .line 615
    iget p1, p1, Lfnt;->i:I

    .line 616
    .line 617
    iput p1, p0, Lfro;->j:I

    .line 618
    .line 619
    return-object p0

    .line 620
    nop

    .line 621
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method
