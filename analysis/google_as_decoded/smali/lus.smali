.class final Llus;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final a:I

.field b:Ljava/lang/Thread;

.field volatile c:Ljava/lang/Thread;

.field d:Llur;

.field e:I

.field f:J

.field volatile g:J

.field final synthetic h:Llut;

.field volatile i:I


# direct methods
.method public constructor <init>(Llut;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Llus;->h:Llut;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    iput p1, p0, Llus;->i:I

    .line 8
    .line 9
    iput p2, p0, Llus;->a:I

    .line 10
    .line 11
    return-void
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

.method private final d()V
    .locals 4

    .line 1
    iget-object v0, p0, Llus;->h:Llut;

    .line 2
    .line 3
    iget-boolean v0, v0, Llut;->j:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, Llus;->f:J

    .line 8
    .line 9
    const-wide/16 v2, 0x1

    .line 10
    .line 11
    add-long/2addr v0, v2

    .line 12
    iput-wide v0, p0, Llus;->f:J

    .line 13
    .line 14
    iput-wide v0, p0, Llus;->g:J

    .line 15
    .line 16
    :cond_0
    return-void
    .line 17
    .line 18
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Llus;->b:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Llus;->h:Llut;

    .line 6
    .line 7
    iget-object v0, v0, Llut;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Llus;->b:Ljava/lang/Thread;

    .line 14
    .line 15
    iput-object v0, p0, Llus;->c:Ljava/lang/Thread;

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    iput v0, p0, Llus;->i:I

    .line 19
    .line 20
    iget-object p0, p0, Llus;->h:Llut;

    .line 21
    .line 22
    iget-object p0, p0, Llut;->o:Ljava/util/concurrent/CountDownLatch;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 25
    .line 26
    .line 27
    return-void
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

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Llus;->h:Llut;

    .line 2
    .line 3
    iget-object v0, v0, Llut;->i:Ljava/util/concurrent/ThreadFactory;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Ljava/util/concurrent/ThreadFactory;->newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c(Llur;)V
    .locals 2

    .line 1
    iget v0, p0, Llus;->e:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Llus;->d:Llur;

    .line 7
    .line 8
    iput-object v1, p1, Llur;->a:Ljava/lang/Object;

    .line 9
    .line 10
    iget v1, p0, Llus;->a:I

    .line 11
    .line 12
    iput v1, p1, Llur;->b:I

    .line 13
    .line 14
    iput-object p1, p0, Llus;->d:Llur;

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    iput v0, p0, Llus;->e:I

    .line 19
    .line 20
    :cond_0
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final run()V
    .locals 11

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Llus;->b:Ljava/lang/Thread;

    .line 6
    .line 7
    iput-object v0, p0, Llus;->c:Ljava/lang/Thread;

    .line 8
    .line 9
    iget-object v0, p0, Llus;->h:Llut;

    .line 10
    .line 11
    iget-object v0, v0, Llut;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_10

    .line 18
    .line 19
    :cond_0
    :goto_0
    iget-object v0, p0, Llus;->h:Llut;

    .line 20
    .line 21
    iget-object v0, v0, Llut;->c:Lj$/util/concurrent/ConcurrentLinkedQueue;

    .line 22
    .line 23
    invoke-virtual {v0}, Lj$/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llur;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object v1, p0, Llus;->h:Llut;

    .line 32
    .line 33
    invoke-virtual {v1}, Llut;->a()V

    .line 34
    .line 35
    .line 36
    iget-object v1, v0, Llur;->a:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Ljava/lang/Runnable;

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Llus;->c(Llur;)V

    .line 41
    .line 42
    .line 43
    :try_start_0
    iget-object v0, p0, Llus;->h:Llut;

    .line 44
    .line 45
    iget-object v0, v0, Llut;->k:Ljava/lang/Runnable;

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    :try_start_1
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    .line 52
    .line 53
    :try_start_2
    iget-object v0, p0, Llus;->h:Llut;

    .line 54
    .line 55
    iget-object v0, v0, Llut;->l:Ljava/lang/Runnable;

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 58
    .line 59
    .line 60
    :try_start_3
    invoke-direct {p0}, Llus;->d()V
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/Error; {:try_start_3 .. :try_end_3} :catch_0

    .line 61
    .line 62
    .line 63
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Llus;->h:Llut;

    .line 67
    .line 68
    iget-boolean v0, v0, Llut;->g:Z

    .line 69
    .line 70
    if-eqz v0, :cond_0

    .line 71
    .line 72
    goto/16 :goto_6

    .line 73
    .line 74
    :catchall_0
    move-exception v0

    .line 75
    :try_start_4
    invoke-direct {p0}, Llus;->d()V

    .line 76
    .line 77
    .line 78
    throw v0
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/lang/Error; {:try_start_4 .. :try_end_4} :catch_0

    .line 79
    :catchall_1
    move-exception v0

    .line 80
    :try_start_5
    iget-object v1, p0, Llus;->h:Llut;

    .line 81
    .line 82
    iget-object v1, v1, Llut;->l:Ljava/lang/Runnable;

    .line 83
    .line 84
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 85
    .line 86
    .line 87
    :try_start_6
    invoke-direct {p0}, Llus;->d()V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :catchall_2
    move-exception v0

    .line 92
    invoke-direct {p0}, Llus;->d()V

    .line 93
    .line 94
    .line 95
    throw v0
    :try_end_6
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_0
    .catch Ljava/lang/Error; {:try_start_6 .. :try_end_6} :catch_0

    .line 96
    :catch_0
    move-exception v0

    .line 97
    iget-object v1, p0, Llus;->h:Llut;

    .line 98
    .line 99
    iget-object v1, v1, Llut;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_1

    .line 106
    .line 107
    invoke-virtual {p0}, Llus;->a()V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    invoke-virtual {p0}, Llus;->b()V

    .line 112
    .line 113
    .line 114
    :goto_1
    throw v0

    .line 115
    :cond_2
    const/4 v0, 0x2

    .line 116
    iput v0, p0, Llus;->i:I

    .line 117
    .line 118
    iget-object v1, p0, Llus;->h:Llut;

    .line 119
    .line 120
    const/4 v2, 0x0

    .line 121
    move-object v3, v2

    .line 122
    :cond_3
    iget-object v4, v1, Llut;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 123
    .line 124
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    check-cast v4, Llur;

    .line 129
    .line 130
    iget-object v5, v4, Llur;->a:Ljava/lang/Object;

    .line 131
    .line 132
    sget-object v6, Llut;->a:Ljava/lang/Object;

    .line 133
    .line 134
    const/4 v7, 0x0

    .line 135
    const/4 v8, 0x3

    .line 136
    const/4 v9, 0x1

    .line 137
    if-ne v5, v6, :cond_6

    .line 138
    .line 139
    iget v5, v4, Llur;->b:I

    .line 140
    .line 141
    if-nez v5, :cond_4

    .line 142
    .line 143
    move v1, v8

    .line 144
    goto :goto_4

    .line 145
    :cond_4
    iget-object v6, v1, Llut;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 146
    .line 147
    iget-object v10, v1, Llut;->n:[Llur;

    .line 148
    .line 149
    add-int/lit8 v5, v5, -0x1

    .line 150
    .line 151
    aget-object v5, v10, v5

    .line 152
    .line 153
    invoke-static {v6, v4, v5}, La;->s(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    if-eqz v4, :cond_3

    .line 158
    .line 159
    if-eqz v3, :cond_5

    .line 160
    .line 161
    invoke-virtual {p0, v3}, Llus;->c(Llur;)V

    .line 162
    .line 163
    .line 164
    :cond_5
    :goto_2
    move v1, v9

    .line 165
    goto :goto_4

    .line 166
    :cond_6
    sget-object v6, Llut;->b:Ljava/lang/Object;

    .line 167
    .line 168
    if-ne v5, v6, :cond_7

    .line 169
    .line 170
    iget v5, v4, Llur;->b:I

    .line 171
    .line 172
    if-lez v5, :cond_7

    .line 173
    .line 174
    iget-object v6, v1, Llut;->m:[Llur;

    .line 175
    .line 176
    add-int/lit8 v5, v5, -0x1

    .line 177
    .line 178
    iget-object v10, v1, Llut;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 179
    .line 180
    aget-object v5, v6, v5

    .line 181
    .line 182
    invoke-static {v10, v4, v5}, La;->s(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-eqz v4, :cond_3

    .line 187
    .line 188
    if-eqz v3, :cond_5

    .line 189
    .line 190
    invoke-virtual {p0, v3}, Llus;->c(Llur;)V

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_7
    if-nez v3, :cond_9

    .line 195
    .line 196
    iget-object v3, p0, Llus;->d:Llur;

    .line 197
    .line 198
    if-nez v3, :cond_8

    .line 199
    .line 200
    iget-object v3, p0, Llus;->h:Llut;

    .line 201
    .line 202
    new-instance v5, Llur;

    .line 203
    .line 204
    iget-object v3, v3, Llut;->m:[Llur;

    .line 205
    .line 206
    aget-object v3, v3, v7

    .line 207
    .line 208
    iget v6, p0, Llus;->a:I

    .line 209
    .line 210
    invoke-direct {v5, v3, v6}, Llur;-><init>(Ljava/lang/Object;I)V

    .line 211
    .line 212
    .line 213
    move-object v3, v5

    .line 214
    goto :goto_3

    .line 215
    :cond_8
    iget-object v5, v3, Llur;->a:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v5, Llur;

    .line 218
    .line 219
    iput-object v5, p0, Llus;->d:Llur;

    .line 220
    .line 221
    iget v5, p0, Llus;->e:I

    .line 222
    .line 223
    add-int/lit8 v5, v5, -0x1

    .line 224
    .line 225
    iput v5, p0, Llus;->e:I

    .line 226
    .line 227
    :cond_9
    :goto_3
    iput-object v4, v3, Llur;->a:Ljava/lang/Object;

    .line 228
    .line 229
    iget-object v5, v1, Llut;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 230
    .line 231
    invoke-static {v5, v4, v3}, La;->s(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    if-eqz v4, :cond_3

    .line 236
    .line 237
    move v1, v0

    .line 238
    :goto_4
    add-int/lit8 v1, v1, -0x1

    .line 239
    .line 240
    if-eqz v1, :cond_f

    .line 241
    .line 242
    if-eq v1, v0, :cond_d

    .line 243
    .line 244
    :goto_5
    iget-object v1, p0, Llus;->h:Llut;

    .line 245
    .line 246
    invoke-static {v1}, Ljava/util/concurrent/locks/LockSupport;->park(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    iget v1, p0, Llus;->i:I

    .line 250
    .line 251
    add-int/lit8 v3, v1, -0x1

    .line 252
    .line 253
    if-eqz v1, :cond_c

    .line 254
    .line 255
    if-eqz v3, :cond_b

    .line 256
    .line 257
    if-eq v3, v9, :cond_a

    .line 258
    .line 259
    if-eq v3, v0, :cond_e

    .line 260
    .line 261
    goto :goto_5

    .line 262
    :cond_a
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    or-int/2addr v7, v1

    .line 267
    goto :goto_5

    .line 268
    :cond_b
    if-eqz v7, :cond_0

    .line 269
    .line 270
    iget-object v0, p0, Llus;->b:Ljava/lang/Thread;

    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_0

    .line 276
    .line 277
    :cond_c
    throw v2

    .line 278
    :cond_d
    iput v8, p0, Llus;->i:I

    .line 279
    .line 280
    :cond_e
    :goto_6
    invoke-virtual {p0}, Llus;->a()V

    .line 281
    .line 282
    .line 283
    return-void

    .line 284
    :cond_f
    iput v9, p0, Llus;->i:I

    .line 285
    .line 286
    goto/16 :goto_0

    .line 287
    .line 288
    :cond_10
    invoke-virtual {p0}, Llus;->a()V

    .line 289
    .line 290
    .line 291
    return-void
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
