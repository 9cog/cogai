.class public final Ljyo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljxh;


# instance fields
.field public a:Z

.field private final b:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ljyo;->b:Z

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
.method public final bridge synthetic a(Lmby;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p1, Lmby;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p1, Lmby;->f:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Landroid/net/Uri;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, ".lock"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, ""

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-boolean v1, p0, Ljyo;->a:Z

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x1

    .line 45
    const/4 v4, 0x0

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    iget-object v1, p1, Lmby;->e:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-interface {v1}, Ljyx;->r()Ljxv;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v1, v5}, Ljxv;->b(Ljava/lang/String;)Ljava/util/concurrent/Semaphore;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Ljava/util/concurrent/Semaphore;->tryAcquire()Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eq v3, v5, :cond_0

    .line 67
    .line 68
    move-object v1, v4

    .line 69
    :cond_0
    new-instance v5, Ljxu;

    .line 70
    .line 71
    invoke-direct {v5, v1}, Ljxu;-><init>(Ljava/util/concurrent/Semaphore;)V

    .line 72
    .line 73
    .line 74
    :try_start_0
    iget-object v1, v5, Ljxu;->a:Ljava/util/concurrent/Semaphore;

    .line 75
    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    new-instance v1, Ljxt;

    .line 79
    .line 80
    invoke-virtual {v5}, Ljxu;->a()Ljava/util/concurrent/Semaphore;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-direct {v1, v6, v2}, Ljxt;-><init>(Ljava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5}, Ljxu;->close()V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    invoke-virtual {v5}, Ljxu;->close()V

    .line 92
    .line 93
    .line 94
    move-object v1, v4

    .line 95
    goto :goto_1

    .line 96
    :catchall_0
    move-exception p0

    .line 97
    :try_start_1
    invoke-virtual {v5}, Ljxu;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :catchall_1
    move-exception p1

    .line 102
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 103
    .line 104
    .line 105
    :goto_0
    throw p0

    .line 106
    :cond_2
    iget-object v1, p1, Lmby;->e:Ljava/lang/Object;

    .line 107
    .line 108
    invoke-interface {v1}, Ljyx;->r()Ljxv;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-virtual {v1, v5}, Ljxv;->b(Ljava/lang/String;)Ljava/util/concurrent/Semaphore;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    :try_start_2
    invoke-virtual {v1}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1

    .line 121
    .line 122
    .line 123
    new-instance v5, Ljxu;

    .line 124
    .line 125
    invoke-direct {v5, v1}, Ljxu;-><init>(Ljava/util/concurrent/Semaphore;)V

    .line 126
    .line 127
    .line 128
    :try_start_3
    new-instance v1, Ljxt;

    .line 129
    .line 130
    invoke-virtual {v5}, Ljxu;->a()Ljava/util/concurrent/Semaphore;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-direct {v1, v6, v2}, Ljxt;-><init>(Ljava/lang/Object;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_8

    .line 135
    .line 136
    .line 137
    invoke-virtual {v5}, Ljxu;->close()V

    .line 138
    .line 139
    .line 140
    :goto_1
    new-instance v2, Ljxx;

    .line 141
    .line 142
    invoke-direct {v2, v1}, Ljxx;-><init>(Ljava/io/Closeable;)V

    .line 143
    .line 144
    .line 145
    :try_start_4
    iget-object v1, v2, Ljxx;->a:Ljava/io/Closeable;

    .line 146
    .line 147
    if-nez v1, :cond_3

    .line 148
    .line 149
    goto/16 :goto_8

    .line 150
    .line 151
    :cond_3
    iget-boolean v1, p0, Ljyo;->b:Z

    .line 152
    .line 153
    if-eqz v1, :cond_4

    .line 154
    .line 155
    iget-object v1, p1, Lmby;->c:Ljava/lang/Object;

    .line 156
    .line 157
    new-instance v5, Ljyp;

    .line 158
    .line 159
    invoke-direct {v5}, Ljyp;-><init>()V

    .line 160
    .line 161
    .line 162
    check-cast v1, Lnzn;

    .line 163
    .line 164
    invoke-virtual {v1, v0, v5}, Lnzn;->j(Landroid/net/Uri;Ljxh;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Ljava/io/Closeable;

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_4
    iget-object v1, p1, Lmby;->e:Ljava/lang/Object;

    .line 172
    .line 173
    invoke-interface {v1, v0}, Ljyx;->h(Landroid/net/Uri;)Ljava/io/OutputStream;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    :goto_2
    new-instance v1, Ljxx;

    .line 178
    .line 179
    invoke-direct {v1, v0}, Ljxx;-><init>(Ljava/io/Closeable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 180
    .line 181
    .line 182
    :try_start_5
    iget-object v0, v1, Ljxx;->a:Ljava/io/Closeable;

    .line 183
    .line 184
    instance-of v5, v0, Ljxp;

    .line 185
    .line 186
    if-eqz v5, :cond_5

    .line 187
    .line 188
    check-cast v0, Ljxp;

    .line 189
    .line 190
    invoke-interface {v0}, Ljxp;->a()Ljava/nio/channels/FileChannel;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    :goto_3
    move-object v5, v0

    .line 195
    goto :goto_4

    .line 196
    :cond_5
    instance-of v5, v0, Ljava/io/RandomAccessFile;

    .line 197
    .line 198
    if-eqz v5, :cond_b

    .line 199
    .line 200
    check-cast v0, Ljava/io/RandomAccessFile;

    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-static {v0}, Lj$/nio/channels/DesugarChannels;->convertMaybeLegacyFileChannelFromLibrary(Ljava/nio/channels/FileChannel;)Ljava/nio/channels/FileChannel;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    goto :goto_3

    .line 211
    :goto_4
    iget-boolean v0, p0, Ljyo;->a:Z

    .line 212
    .line 213
    if-eqz v0, :cond_7

    .line 214
    .line 215
    iget-object p1, p1, Lmby;->e:Ljava/lang/Object;

    .line 216
    .line 217
    invoke-interface {p1}, Ljyx;->r()Ljxv;

    .line 218
    .line 219
    .line 220
    iget-boolean v10, p0, Ljyo;->b:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 221
    .line 222
    const-wide/16 v6, 0x0

    .line 223
    .line 224
    const-wide v8, 0x7fffffffffffffffL

    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    :try_start_6
    invoke-virtual/range {v5 .. v10}, Ljava/nio/channels/FileChannel;->tryLock(JJZ)Ljava/nio/channels/FileLock;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    if-nez p0, :cond_6

    .line 234
    .line 235
    goto :goto_5

    .line 236
    :cond_6
    new-instance p1, Ljxt;

    .line 237
    .line 238
    invoke-direct {p1, p0, v3}, Ljxt;-><init>(Ljava/lang/Object;I)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 239
    .line 240
    .line 241
    goto :goto_6

    .line 242
    :catch_0
    :goto_5
    move-object p1, v4

    .line 243
    goto :goto_6

    .line 244
    :cond_7
    :try_start_7
    iget-object p1, p1, Lmby;->e:Ljava/lang/Object;

    .line 245
    .line 246
    invoke-interface {p1}, Ljyx;->r()Ljxv;

    .line 247
    .line 248
    .line 249
    iget-boolean p0, p0, Ljyo;->b:Z

    .line 250
    .line 251
    invoke-static {v5, p0}, Ljxv;->a(Ljava/nio/channels/FileChannel;Z)Lkzi;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    invoke-virtual {p1}, Lkzi;->e()Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_8

    .line 260
    .line 261
    invoke-virtual {p1}, Lkzi;->b()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    goto :goto_6

    .line 266
    :cond_8
    sget-object p1, Ljxv;->a:Ljava/lang/Long;

    .line 267
    .line 268
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 269
    .line 270
    .line 271
    sget-object p1, Ljxv;->b:Ljava/lang/Long;

    .line 272
    .line 273
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 274
    .line 275
    .line 276
    invoke-static {v3}, Lhgz;->aa(Z)V

    .line 277
    .line 278
    .line 279
    invoke-static {v3}, Lhgz;->aa(Z)V

    .line 280
    .line 281
    .line 282
    new-instance p1, Ljyc;

    .line 283
    .line 284
    invoke-direct {p1}, Ljyc;-><init>()V

    .line 285
    .line 286
    .line 287
    :cond_9
    invoke-virtual {p1}, Ljyc;->a()Ljava/lang/Long;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 292
    .line 293
    .line 294
    move-result-wide v6

    .line 295
    invoke-static {v6, v7}, Landroid/os/SystemClock;->sleep(J)V

    .line 296
    .line 297
    .line 298
    invoke-static {v5, p0}, Ljxv;->a(Ljava/nio/channels/FileChannel;Z)Lkzi;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {v0}, Lkzi;->e()Z

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    if-eqz v3, :cond_9

    .line 307
    .line 308
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    :goto_6
    new-instance p0, Ljxx;

    .line 313
    .line 314
    invoke-direct {p0, p1}, Ljxx;-><init>(Ljava/io/Closeable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 315
    .line 316
    .line 317
    :try_start_8
    iget-object p1, p0, Ljxx;->a:Ljava/io/Closeable;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 318
    .line 319
    if-nez p1, :cond_a

    .line 320
    .line 321
    :try_start_9
    invoke-virtual {p0}, Ljxx;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 322
    .line 323
    .line 324
    :goto_7
    :try_start_a
    invoke-virtual {v1}, Ljxx;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 325
    .line 326
    .line 327
    goto :goto_8

    .line 328
    :cond_a
    :try_start_b
    invoke-virtual {v2}, Ljxx;->a()Ljava/io/Closeable;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    invoke-virtual {v1}, Ljxx;->a()Ljava/io/Closeable;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    invoke-virtual {p0}, Ljxx;->a()Ljava/io/Closeable;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    new-instance v4, Ljyn;

    .line 341
    .line 342
    invoke-direct {v4, p1, v0, v3}, Ljyn;-><init>(Ljava/io/Closeable;Ljava/io/Closeable;Ljava/io/Closeable;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 343
    .line 344
    .line 345
    :try_start_c
    invoke-virtual {p0}, Ljxx;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 346
    .line 347
    .line 348
    goto :goto_7

    .line 349
    :goto_8
    invoke-virtual {v2}, Ljxx;->close()V

    .line 350
    .line 351
    .line 352
    return-object v4

    .line 353
    :catchall_2
    move-exception p1

    .line 354
    :try_start_d
    invoke-virtual {p0}, Ljxx;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    .line 355
    .line 356
    .line 357
    goto :goto_9

    .line 358
    :catchall_3
    move-exception p0

    .line 359
    :try_start_e
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 360
    .line 361
    .line 362
    :goto_9
    throw p1

    .line 363
    :cond_b
    new-instance p0, Ljava/io/IOException;

    .line 364
    .line 365
    const-string p1, "Lock stream not convertible to FileChannel"

    .line 366
    .line 367
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    throw p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 371
    :catchall_4
    move-exception p0

    .line 372
    :try_start_f
    invoke-virtual {v1}, Ljxx;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 373
    .line 374
    .line 375
    goto :goto_a

    .line 376
    :catchall_5
    move-exception p1

    .line 377
    :try_start_10
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 378
    .line 379
    .line 380
    :goto_a
    throw p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    .line 381
    :catchall_6
    move-exception p0

    .line 382
    :try_start_11
    invoke-virtual {v2}, Ljxx;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    .line 383
    .line 384
    .line 385
    goto :goto_b

    .line 386
    :catchall_7
    move-exception p1

    .line 387
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 388
    .line 389
    .line 390
    :goto_b
    throw p0

    .line 391
    :catchall_8
    move-exception p0

    .line 392
    :try_start_12
    invoke-virtual {v5}, Ljxu;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 393
    .line 394
    .line 395
    goto :goto_c

    .line 396
    :catchall_9
    move-exception p1

    .line 397
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 398
    .line 399
    .line 400
    :goto_c
    throw p0

    .line 401
    :catch_1
    move-exception p0

    .line 402
    new-instance p1, Ljava/io/InterruptedIOException;

    .line 403
    .line 404
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object p0

    .line 408
    const-string v0, "semaphore not acquired: "

    .line 409
    .line 410
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object p0

    .line 414
    invoke-direct {p1, p0}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw p1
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
