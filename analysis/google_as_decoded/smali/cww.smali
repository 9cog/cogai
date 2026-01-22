.class final Lcww;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcud;


# instance fields
.field final synthetic a:Lcuf;

.field final synthetic b:Lcxb;


# direct methods
.method public constructor <init>(Lcxb;Lcuf;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcww;->a:Lcuf;

    .line 2
    .line 3
    iput-object p1, p0, Lcww;->b:Lcxb;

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
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcww;->b:Lcxb;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Lcxb;->G(Z)V

    .line 5
    .line 6
    .line 7
    return-void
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
.end method

.method public final b(Ljava/util/Locale;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcww;->b:Lcxb;

    .line 2
    .line 3
    iget-object v1, v0, Lcxb;->h:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object p0, p0, Lcww;->a:Lcuf;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v2, v0, Lcxb;->m:Ldze;

    .line 9
    .line 10
    if-nez v2, :cond_3

    .line 11
    .line 12
    invoke-virtual {v0}, Lcxb;->B()Z

    .line 13
    .line 14
    .line 15
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    :try_start_1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iput-object v2, v0, Lcxb;->o:Lj$/util/Optional;

    .line 25
    .line 26
    iget-object v2, v0, Lcxb;->c:Lcji;

    .line 27
    .line 28
    invoke-interface {v2}, Lcji;->al()V

    .line 29
    .line 30
    .line 31
    iget-object v2, v0, Lcxb;->c:Lcji;

    .line 32
    .line 33
    invoke-interface {v2}, Lcji;->aj()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    iget-object v2, v0, Lcxb;->e:Lj$/util/Optional;

    .line 40
    .line 41
    invoke-virtual {v2}, Lj$/util/Optional;->isPresent()Z

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object v2, v0, Lcxb;->d:Ldzd;

    .line 45
    .line 46
    iget-object v3, v0, Lcxb;->l:Lcxa;

    .line 47
    .line 48
    invoke-virtual {v3}, Lcxa;->a()Ljava/io/InputStream;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    iget-object v4, v0, Lcxb;->f:Lcrk;

    .line 53
    .line 54
    new-instance v5, Ldzb;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-direct {v5, v6}, Ldzb;-><init>([B)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, p1}, Ldzb;->d(Ljava/util/Locale;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, v0, Lcxb;->j:Lj$/util/Optional;

    .line 64
    .line 65
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    iget-object p1, v0, Lcxb;->j:Lj$/util/Optional;

    .line 72
    .line 73
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-interface {p1}, Lclx;->a()Lman;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, Lmaf;->q(Lman;)Lmaf;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance v6, Lcwp;

    .line 86
    .line 87
    invoke-direct {v6}, Lcwp;-><init>()V

    .line 88
    .line 89
    .line 90
    iget-object v7, v0, Lcxb;->i:Ljava/util/concurrent/ExecutorService;

    .line 91
    .line 92
    invoke-static {p1, v6, v7}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    goto :goto_0

    .line 97
    :cond_2
    sget-object p1, Llmi;->a:Llmi;

    .line 98
    .line 99
    invoke-static {p1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    :goto_0
    iput-object p1, v5, Ldzb;->a:Lman;

    .line 104
    .line 105
    iget-object p1, v0, Lcxb;->c:Lcji;

    .line 106
    .line 107
    invoke-interface {p1}, Lcji;->v()Ljava/util/Set;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-static {p1}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {v5, p1}, Ldzb;->b(Llhz;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, v0, Lcxb;->o:Lj$/util/Optional;

    .line 119
    .line 120
    invoke-virtual {v5, p1}, Ldzb;->c(Lj$/util/Optional;)V

    .line 121
    .line 122
    .line 123
    iget-object p1, v0, Lcxb;->b:Lcpc;

    .line 124
    .line 125
    invoke-interface {p1}, Lcpc;->z()Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-virtual {v5, p1}, Ldzb;->g(Z)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, Lcxb;->K()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    invoke-virtual {v5, p1}, Ldzb;->f(Z)V

    .line 137
    .line 138
    .line 139
    iget-object p1, v0, Lcxb;->c:Lcji;

    .line 140
    .line 141
    invoke-interface {p1}, Lcji;->Y()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    invoke-virtual {v5, p1}, Ldzb;->e(Z)V

    .line 146
    .line 147
    .line 148
    iget-object p1, v0, Lcxb;->c:Lcji;

    .line 149
    .line 150
    invoke-interface {p1}, Lcji;->Z()Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    invoke-virtual {v5, p1}, Ldzb;->h(Z)V

    .line 155
    .line 156
    .line 157
    const/4 p1, 0x0

    .line 158
    invoke-virtual {v5, p1}, Ldzb;->i(Z)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v5}, Ldzb;->a()Ldzc;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-interface {v2, v3, p0, v4, p1}, Ldzd;->a(Ljava/io/InputStream;Ldza;Ldzo;Ldzc;)Ldze;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    iput-object p1, v0, Lcxb;->m:Ldze;

    .line 170
    .line 171
    iget-object p1, v0, Lcxb;->m:Ldze;

    .line 172
    .line 173
    invoke-interface {p1}, Ldze;->a()Lman;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    new-instance v2, Lcwx;

    .line 178
    .line 179
    invoke-direct {v2, v0, p0}, Lcwx;-><init>(Lcxb;Lcuf;)V

    .line 180
    .line 181
    .line 182
    iget-object p0, v0, Lcxb;->i:Ljava/util/concurrent/ExecutorService;

    .line 183
    .line 184
    invoke-static {p1, v2, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_1
    .catch Ldzl; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :catch_0
    move-exception p0

    .line 189
    :try_start_2
    iget-object p1, v0, Lcxb;->g:Lcuh;

    .line 190
    .line 191
    new-instance v0, Lcug;

    .line 192
    .line 193
    const-string v2, "Failed to enable asr"

    .line 194
    .line 195
    iget v3, p0, Ldzl;->a:I

    .line 196
    .line 197
    invoke-static {v3}, Lcug;->b(I)I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    invoke-direct {v0, v2, p0, v3}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 202
    .line 203
    .line 204
    invoke-interface {p1, v0}, Lcuh;->b(Lcug;)V

    .line 205
    .line 206
    .line 207
    :goto_1
    monitor-exit v1

    .line 208
    return-void

    .line 209
    :cond_3
    :goto_2
    monitor-exit v1

    .line 210
    return-void

    .line 211
    :catchall_0
    move-exception p0

    .line 212
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 213
    throw p0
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
