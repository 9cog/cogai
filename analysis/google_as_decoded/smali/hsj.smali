.class public final Lhsj;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:Llob;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/concurrent/threadpool/ProcSchedStatUtils"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lhsj;->a:Llob;

    .line 8
    .line 9
    return-void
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

.method public static a(Ljava/io/File;)Lhsk;
    .locals 18

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->isDirectory()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lhsk;->a:Lhsk;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/16 v0, 0x3e

    .line 15
    .line 16
    new-array v2, v0, [B

    .line 17
    .line 18
    :try_start_0
    new-instance v3, Ljava/io/FileInputStream;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 19
    .line 20
    move-object/from16 v4, p0

    .line 21
    .line 22
    :try_start_1
    invoke-direct {v3, v4}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/text/ParseException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 23
    .line 24
    .line 25
    :try_start_2
    sget v5, Lltz;->a:I

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static {v5, v0, v0}, Lhgz;->al(III)V

    .line 29
    .line 30
    .line 31
    move v6, v5

    .line 32
    :goto_0
    if-ge v6, v0, :cond_2

    .line 33
    .line 34
    rsub-int/lit8 v7, v6, 0x3e

    .line 35
    .line 36
    invoke-virtual {v3, v2, v6, v7}, Ljava/io/InputStream;->read([BII)I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    const/4 v8, -0x1

    .line 41
    if-ne v7, v8, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    add-int/2addr v6, v7

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    :goto_1
    const-wide/16 v9, -0x1

    .line 47
    .line 48
    move v0, v5

    .line 49
    move-wide v12, v9

    .line 50
    move-wide v14, v12

    .line 51
    const-wide/16 v16, 0x0

    .line 52
    .line 53
    move v9, v0

    .line 54
    move v10, v9

    .line 55
    :goto_2
    if-ge v0, v6, :cond_6

    .line 56
    .line 57
    add-int/lit8 v11, v0, 0x1

    .line 58
    .line 59
    aget-byte v0, v2, v0

    .line 60
    .line 61
    const/16 v5, 0x20

    .line 62
    .line 63
    const/4 v7, 0x1

    .line 64
    if-ne v0, v5, :cond_4

    .line 65
    .line 66
    if-eqz v9, :cond_6

    .line 67
    .line 68
    if-nez v10, :cond_3

    .line 69
    .line 70
    move-wide/from16 v12, v16

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    if-ne v10, v7, :cond_6

    .line 74
    .line 75
    move-wide/from16 v14, v16

    .line 76
    .line 77
    :goto_3
    add-int/lit8 v10, v10, 0x1

    .line 78
    .line 79
    move v0, v11

    .line 80
    const/4 v5, 0x0

    .line 81
    const/4 v9, 0x0

    .line 82
    const-wide/16 v16, 0x0

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    const/16 v5, 0x30

    .line 86
    .line 87
    if-lt v0, v5, :cond_6

    .line 88
    .line 89
    const/16 v5, 0x39

    .line 90
    .line 91
    if-le v0, v5, :cond_5

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_5
    const-wide v8, 0xcccccccccccccccL

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    cmp-long v5, v16, v8

    .line 100
    .line 101
    if-gtz v5, :cond_6

    .line 102
    .line 103
    const-wide/16 v8, 0xa

    .line 104
    .line 105
    mul-long v16, v16, v8

    .line 106
    .line 107
    add-int/lit8 v0, v0, -0x30

    .line 108
    .line 109
    int-to-long v8, v0

    .line 110
    add-long v16, v16, v8

    .line 111
    .line 112
    move v9, v7

    .line 113
    move v0, v11

    .line 114
    const/4 v5, 0x0

    .line 115
    goto :goto_2

    .line 116
    :cond_6
    :goto_4
    const/4 v0, 0x2

    .line 117
    if-ne v10, v0, :cond_7

    .line 118
    .line 119
    new-instance v0, Lhsk;

    .line 120
    .line 121
    move-object v11, v0

    .line 122
    invoke-direct/range {v11 .. v17}, Lhsk;-><init>(JJJ)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 123
    .line 124
    .line 125
    :try_start_3
    invoke-virtual {v3}, Ljava/io/FileInputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/text/ParseException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 126
    .line 127
    .line 128
    goto :goto_7

    .line 129
    :cond_7
    :try_start_4
    new-instance v0, Ljava/text/ParseException;

    .line 130
    .line 131
    const-string v2, "Failed to parse SchedStat"

    .line 132
    .line 133
    invoke-direct {v0, v2, v10}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 134
    .line 135
    .line 136
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 137
    :catchall_0
    move-exception v0

    .line 138
    move-object v2, v0

    .line 139
    :try_start_5
    invoke-virtual {v3}, Ljava/io/FileInputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 140
    .line 141
    .line 142
    goto :goto_5

    .line 143
    :catchall_1
    move-exception v0

    .line 144
    move-object v3, v0

    .line 145
    :try_start_6
    invoke-virtual {v2, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    :goto_5
    throw v2
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catch Ljava/text/ParseException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 149
    :catch_0
    move-exception v0

    .line 150
    goto :goto_6

    .line 151
    :catchall_2
    move-exception v0

    .line 152
    goto :goto_8

    .line 153
    :catch_1
    move-exception v0

    .line 154
    move-object/from16 v4, p0

    .line 155
    .line 156
    :goto_6
    :try_start_7
    sget-object v2, Lhsj;->a:Llob;

    .line 157
    .line 158
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    check-cast v2, Llnz;

    .line 163
    .line 164
    invoke-interface {v2, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Llnz;

    .line 169
    .line 170
    const-string v2, "com/google/android/libraries/concurrent/threadpool/ProcSchedStatUtils"

    .line 171
    .line 172
    const-string v3, "getThreadSchedStat"

    .line 173
    .line 174
    const-string v5, "ProcSchedStatUtils.java"

    .line 175
    .line 176
    const/16 v6, 0x57

    .line 177
    .line 178
    invoke-interface {v0, v2, v3, v6, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Llnz;

    .line 183
    .line 184
    const-string v2, "Failed to read SchedStat for thread %s"

    .line 185
    .line 186
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-interface {v0, v2, v3}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    sget-object v0, Lhsk;->a:Lhsk;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 194
    .line 195
    :goto_7
    invoke-static {v1}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 196
    .line 197
    .line 198
    return-object v0

    .line 199
    :goto_8
    invoke-static {v1}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 200
    .line 201
    .line 202
    throw v0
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
