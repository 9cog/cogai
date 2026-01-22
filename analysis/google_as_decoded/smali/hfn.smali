.class public final Lhfn;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:J

.field public final synthetic b:Lhfp;


# direct methods
.method public constructor <init>(Lhfp;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lhfn;->b:Lhfp;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, Lhfn;->a:J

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
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    sget-object v0, Lhfp;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Llnz;

    .line 14
    .line 15
    const-string v0, "onClientError"

    .line 16
    .line 17
    const/16 v1, 0xe9

    .line 18
    .line 19
    const-string v2, "com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1"

    .line 20
    .line 21
    const-string v3, "AstreaHttpConnection.java"

    .line 22
    .line 23
    invoke-interface {p1, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Llnz;

    .line 28
    .line 29
    iget-object v0, p0, Lhfn;->b:Lhfp;

    .line 30
    .line 31
    const-string v1, "Client-side error while downloading from url=\'%s\'"

    .line 32
    .line 33
    invoke-static {v0}, Lhfp;->f(Lhfp;)Ljava/net/URL;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p1, v1, v0}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Lhfn;->b:Lhfp;

    .line 41
    .line 42
    invoke-virtual {p0}, Lhfp;->h()V

    .line 43
    .line 44
    .line 45
    return-void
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

.method public final b(Ljava/lang/Throwable;)V
    .locals 9

    .line 1
    sget-object v0, Lhfp;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Llnz;

    .line 14
    .line 15
    const/16 v1, 0xd0

    .line 16
    .line 17
    const-string v2, "com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1"

    .line 18
    .line 19
    const-string v3, "onError"

    .line 20
    .line 21
    const-string v4, "AstreaHttpConnection.java"

    .line 22
    .line 23
    invoke-interface {v0, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llnz;

    .line 28
    .line 29
    iget-object v1, p0, Lhfn;->b:Lhfp;

    .line 30
    .line 31
    const-string v5, "Service error while downloading from url=\'%s\'"

    .line 32
    .line 33
    invoke-static {v1}, Lhfp;->d(Lhfp;)Ljava/net/URL;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v0, v5, v1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    sget-object v0, Lhes;->a:Llob;

    .line 41
    .line 42
    invoke-static {p1}, Lnkf;->a(Ljava/lang/Throwable;)Lniy;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    sget-object v1, Lhes;->b:Lniu;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lniy;->b(Lniu;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_0

    .line 55
    .line 56
    sget-object v1, Lhes;->b:Lniu;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lniy;->b(Lniu;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lmvf;

    .line 63
    .line 64
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-static {p1}, Lnkf;->d(Ljava/lang/Throwable;)Lnkf;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v1, v0, Lnkf;->n:Lnkc;

    .line 74
    .line 75
    sget-object v5, Lnkc;->c:Lnkc;

    .line 76
    .line 77
    invoke-virtual {v5, v1}, Lnkc;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_1

    .line 82
    .line 83
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    goto :goto_0

    .line 88
    :cond_1
    iget-object v1, v0, Lnkf;->o:Ljava/lang/String;

    .line 89
    .line 90
    sget-object v5, Lmvf;->a:Lmvf;

    .line 91
    .line 92
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    iget-object v0, v0, Lnkf;->n:Lnkc;

    .line 97
    .line 98
    iget v0, v0, Lnkc;->r:I

    .line 99
    .line 100
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 101
    .line 102
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    if-nez v6, :cond_2

    .line 107
    .line 108
    invoke-virtual {v5}, Lmns;->o()V

    .line 109
    .line 110
    .line 111
    :cond_2
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 112
    .line 113
    move-object v7, v6

    .line 114
    check-cast v7, Lmvf;

    .line 115
    .line 116
    iput v0, v7, Lmvf;->b:I

    .line 117
    .line 118
    invoke-static {v1}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-nez v1, :cond_3

    .line 127
    .line 128
    invoke-virtual {v5}, Lmns;->o()V

    .line 129
    .line 130
    .line 131
    :cond_3
    iget-object v1, v5, Lmns;->b:Lmnz;

    .line 132
    .line 133
    check-cast v1, Lmvf;

    .line 134
    .line 135
    iput-object v0, v1, Lmvf;->c:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Lmvf;

    .line 142
    .line 143
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    :goto_0
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_6

    .line 152
    .line 153
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {}, Lcom/google/android/apps/miphone/astrea/http/api/proto/UnrecognizedUrlException;->getDefaultInstance()Lcom/google/android/apps/miphone/astrea/http/api/proto/UnrecognizedUrlException;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-interface {v1}, Lmpk;->getParserForType()Lmpr;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    check-cast v0, Lmvf;

    .line 178
    .line 179
    iget-object v0, v0, Lmvf;->d:Lmoo;

    .line 180
    .line 181
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    if-eqz v6, :cond_5

    .line 190
    .line 191
    const-string v6, "type.googleapis.com/"

    .line 192
    .line 193
    invoke-virtual {v6, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    check-cast v7, Lmmm;

    .line 202
    .line 203
    iget-object v8, v7, Lmmm;->b:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v8

    .line 209
    if-eqz v8, :cond_4

    .line 210
    .line 211
    :try_start_0
    iget-object v0, v7, Lmmm;->c:Lmmy;

    .line 212
    .line 213
    invoke-interface {v5, v0}, Lmpr;->d(Lmmy;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 218
    .line 219
    .line 220
    move-result-object v0
    :try_end_0
    .catch Lmor; {:try_start_0 .. :try_end_0} :catch_0

    .line 221
    goto :goto_1

    .line 222
    :catch_0
    move-exception v0

    .line 223
    sget-object v1, Lhes;->a:Llob;

    .line 224
    .line 225
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    check-cast v1, Llnz;

    .line 230
    .line 231
    invoke-interface {v1, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    check-cast v0, Llnz;

    .line 236
    .line 237
    const-string v1, "findDetail"

    .line 238
    .line 239
    const/16 v5, 0x59

    .line 240
    .line 241
    const-string v7, "com/google/android/apps/miphone/astrea/grpc/GrpcStatusProto"

    .line 242
    .line 243
    const-string v8, "GrpcStatusProto.java"

    .line 244
    .line 245
    invoke-interface {v0, v7, v1, v5, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    check-cast v0, Llnz;

    .line 250
    .line 251
    const-string v1, "Failed to parse %s."

    .line 252
    .line 253
    invoke-interface {v0, v1, v6}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    goto :goto_1

    .line 261
    :cond_5
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    :goto_1
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    if-eqz v0, :cond_6

    .line 270
    .line 271
    sget-object v0, Lhfp;->a:Llob;

    .line 272
    .line 273
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    check-cast v0, Llnz;

    .line 278
    .line 279
    const/16 v1, 0xd9

    .line 280
    .line 281
    invoke-interface {v0, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    check-cast v0, Llnz;

    .line 286
    .line 287
    const-string v1, "Found unrecognized url exception - setting failure as non-retriable."

    .line 288
    .line 289
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    iget-object v0, p0, Lhfn;->b:Lhfp;

    .line 293
    .line 294
    new-instance v1, Liyf;

    .line 295
    .line 296
    invoke-static {v0}, Lhfp;->e(Lhfp;)Ljava/net/URL;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    const-string v3, "Connection failed for url=[%s]"

    .line 305
    .line 306
    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    invoke-direct {v1, v2, p1}, Liyf;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 311
    .line 312
    .line 313
    iget-object v0, v0, Lhfp;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 314
    .line 315
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    :cond_6
    iget-object v0, p0, Lhfn;->b:Lhfp;

    .line 319
    .line 320
    new-instance v1, Ljava/io/IOException;

    .line 321
    .line 322
    invoke-direct {v1, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 323
    .line 324
    .line 325
    iget-object p1, v0, Lhfp;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 326
    .line 327
    invoke-static {p1, v1}, La;->r(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    iget-object p1, p0, Lhfn;->b:Lhfp;

    .line 331
    .line 332
    iget-object p1, p1, Lhfp;->g:Ljava/util/concurrent/CountDownLatch;

    .line 333
    .line 334
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 335
    .line 336
    .line 337
    iget-object p0, p0, Lhfn;->b:Lhfp;

    .line 338
    .line 339
    invoke-virtual {p0}, Lhfp;->h()V

    .line 340
    .line 341
    .line 342
    return-void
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
