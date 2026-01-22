.class public final Liqv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Liyk;


# instance fields
.field private final a:Ljava/io/File;

.field private final b:Ljava/io/File;

.field private final c:Liux;


# direct methods
.method public constructor <init>(Ljava/io/File;Ljava/lang/String;Liux;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Liqv;->c:Liux;

    .line 5
    .line 6
    iput-object p1, p0, Liqv;->a:Ljava/io/File;

    .line 7
    .line 8
    new-instance p3, Ljava/io/File;

    .line 9
    .line 10
    invoke-direct {p3, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iput-object p3, p0, Liqv;->b:Ljava/io/File;

    .line 14
    .line 15
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object p0, p0, Liqv;->b:Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/io/File;->length()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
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

.method public final b(Ljava/io/InputStream;JJ)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p2

    .line 4
    .line 5
    iget-object v3, v0, Liqv;->a:Ljava/io/File;

    .line 6
    .line 7
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-nez v3, :cond_1

    .line 12
    .line 13
    iget-object v3, v0, Liqv;->a:Ljava/io/File;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/io/File;->mkdirs()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 23
    .line 24
    const-string v1, "Error creating output directory"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_1
    :goto_0
    iget-object v3, v0, Liqv;->b:Ljava/io/File;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    cmp-long v3, v1, v3

    .line 37
    .line 38
    if-gtz v3, :cond_5

    .line 39
    .line 40
    const-wide/16 v3, 0x0

    .line 41
    .line 42
    cmp-long v5, v1, v3

    .line 43
    .line 44
    if-lez v5, :cond_2

    .line 45
    .line 46
    iget-object v5, v0, Liqv;->b:Ljava/io/File;

    .line 47
    .line 48
    sget-object v6, Loyt;->a:Ljava/util/logging/Logger;

    .line 49
    .line 50
    new-instance v6, Ljava/io/FileOutputStream;

    .line 51
    .line 52
    const/4 v7, 0x1

    .line 53
    invoke-direct {v6, v5, v7}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    .line 54
    .line 55
    .line 56
    invoke-static {v6}, Loyt;->a(Ljava/io/OutputStream;)Lozg;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iget-object v5, v0, Liqv;->b:Ljava/io/File;

    .line 62
    .line 63
    sget-object v6, Loyt;->a:Ljava/util/logging/Logger;

    .line 64
    .line 65
    new-instance v6, Ljava/io/FileOutputStream;

    .line 66
    .line 67
    const/4 v7, 0x0

    .line 68
    invoke-direct {v6, v5, v7}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    .line 69
    .line 70
    .line 71
    invoke-static {v6}, Loyt;->a(Ljava/io/OutputStream;)Lozg;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    :goto_1
    invoke-static/range {p1 .. p1}, Loyt;->c(Ljava/io/InputStream;)Lozi;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    new-instance v7, Lozc;

    .line 80
    .line 81
    invoke-direct {v7, v6}, Lozc;-><init>(Lozi;)V

    .line 82
    .line 83
    .line 84
    iget-object v6, v0, Liqv;->c:Liux;

    .line 85
    .line 86
    iget-object v8, v6, Liux;->b:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v8, Lkbj;

    .line 89
    .line 90
    iget-object v9, v8, Lkbj;->c:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v9, Lino;

    .line 93
    .line 94
    invoke-virtual {v9}, Lino;->o()Lily;

    .line 95
    .line 96
    .line 97
    move-result-object v11

    .line 98
    iget-object v9, v8, Lkbj;->c:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v9, Lino;

    .line 101
    .line 102
    invoke-virtual {v9}, Lino;->e()Linc;

    .line 103
    .line 104
    .line 105
    move-result-object v13

    .line 106
    iget-object v9, v8, Lkbj;->b:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v9, Ljava/io/File;

    .line 109
    .line 110
    invoke-virtual {v9}, Ljava/io/File;->length()J

    .line 111
    .line 112
    .line 113
    move-result-wide v14

    .line 114
    iget-object v8, v8, Lkbj;->a:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v8, Lirh;

    .line 117
    .line 118
    iget-object v8, v8, Lirh;->i:Liri;

    .line 119
    .line 120
    new-instance v9, Lirg;

    .line 121
    .line 122
    iget-object v6, v6, Liux;->a:Ljava/lang/Object;

    .line 123
    .line 124
    move-object v12, v6

    .line 125
    check-cast v12, Ljava/lang/String;

    .line 126
    .line 127
    const/16 v16, 0x1

    .line 128
    .line 129
    move-object v10, v9

    .line 130
    invoke-direct/range {v10 .. v16}, Lirg;-><init>(Lily;Ljava/lang/String;Ljava/lang/Object;JI)V

    .line 131
    .line 132
    .line 133
    iget-object v6, v8, Liri;->d:Lilm;

    .line 134
    .line 135
    invoke-virtual {v6, v9}, Lilm;->c(Lihn;)V

    .line 136
    .line 137
    .line 138
    :try_start_0
    new-instance v6, Loyj;

    .line 139
    .line 140
    invoke-direct {v6}, Loyj;-><init>()V

    .line 141
    .line 142
    .line 143
    move-wide v8, v3

    .line 144
    :goto_2
    invoke-interface {v7}, Loyl;->z()Z

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    if-nez v10, :cond_4

    .line 149
    .line 150
    const-wide/16 v10, 0x2000

    .line 151
    .line 152
    invoke-interface {v7, v6, v10, v11}, Loyl;->b(Loyj;J)J

    .line 153
    .line 154
    .line 155
    iget-wide v10, v6, Loyj;->b:J

    .line 156
    .line 157
    cmp-long v12, v10, v3

    .line 158
    .line 159
    if-lez v12, :cond_3

    .line 160
    .line 161
    invoke-interface {v5, v6, v10, v11}, Lozg;->bV(Loyj;J)V

    .line 162
    .line 163
    .line 164
    :cond_3
    add-long/2addr v8, v10

    .line 165
    iget-object v10, v0, Liqv;->c:Liux;

    .line 166
    .line 167
    add-long v14, v1, v8

    .line 168
    .line 169
    add-long v16, v1, p4

    .line 170
    .line 171
    iget-object v11, v10, Liux;->b:Ljava/lang/Object;

    .line 172
    .line 173
    iget-object v10, v10, Liux;->a:Ljava/lang/Object;

    .line 174
    .line 175
    move-object v12, v11

    .line 176
    check-cast v12, Lkbj;

    .line 177
    .line 178
    iget-object v12, v12, Lkbj;->a:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v12, Lirh;

    .line 181
    .line 182
    iget-object v12, v12, Lirh;->i:Liri;

    .line 183
    .line 184
    iget-object v13, v12, Liri;->d:Lilm;

    .line 185
    .line 186
    check-cast v11, Lkbj;

    .line 187
    .line 188
    iget-object v11, v11, Lkbj;->c:Ljava/lang/Object;

    .line 189
    .line 190
    new-instance v12, Lird;

    .line 191
    .line 192
    move-object/from16 v18, v11

    .line 193
    .line 194
    check-cast v18, Lino;

    .line 195
    .line 196
    check-cast v10, Ljava/lang/String;

    .line 197
    .line 198
    move-object v11, v12

    .line 199
    move-object v3, v12

    .line 200
    move-object/from16 v12, v18

    .line 201
    .line 202
    move-object v4, v13

    .line 203
    move-object v13, v10

    .line 204
    invoke-direct/range {v11 .. v17}, Lird;-><init>(Lino;Ljava/lang/String;JJ)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v4, v3}, Lilm;->c(Lihn;)V

    .line 208
    .line 209
    .line 210
    const-wide/16 v3, 0x0

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_4
    invoke-interface {v5}, Lozg;->flush()V

    .line 214
    .line 215
    .line 216
    iget-object v1, v0, Liqv;->b:Ljava/io/File;

    .line 217
    .line 218
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 219
    .line 220
    .line 221
    move-result-wide v1

    .line 222
    sget-object v3, Lilj;->a:Llph;

    .line 223
    .line 224
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    const-string v4, "com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter"

    .line 229
    .line 230
    const-string v6, "writeResponse"

    .line 231
    .line 232
    const-string v10, "DefaultResponseWriter.java"

    .line 233
    .line 234
    const/16 v11, 0x5a

    .line 235
    .line 236
    invoke-interface {v3, v4, v6, v11, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    check-cast v3, Llpe;

    .line 241
    .line 242
    const-string v4, "Wrote response to file: %s, size: %d, read: %d"

    .line 243
    .line 244
    iget-object v0, v0, Liqv;->b:Ljava/io/File;

    .line 245
    .line 246
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-interface {v3, v4, v0, v1, v2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 259
    .line 260
    .line 261
    :try_start_1
    invoke-interface {v5}, Lozg;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 262
    .line 263
    .line 264
    goto :goto_3

    .line 265
    :catch_0
    move-exception v0

    .line 266
    move-object v1, v0

    .line 267
    sget-object v0, Lilj;->a:Llph;

    .line 268
    .line 269
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 270
    .line 271
    .line 272
    move-result-object v8

    .line 273
    const-string v11, "writeResponse"

    .line 274
    .line 275
    const/16 v12, 0x62

    .line 276
    .line 277
    const-string v9, "Error closing download file"

    .line 278
    .line 279
    const-string v10, "com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter"

    .line 280
    .line 281
    const-string v13, "DefaultResponseWriter.java"

    .line 282
    .line 283
    move-object v14, v1

    .line 284
    invoke-static/range {v8 .. v14}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 285
    .line 286
    .line 287
    :goto_3
    :try_start_2
    invoke-interface {v7}, Loyl;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :catch_1
    move-exception v0

    .line 292
    move-object v1, v0

    .line 293
    sget-object v0, Lilj;->a:Llph;

    .line 294
    .line 295
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 296
    .line 297
    .line 298
    move-result-object v14

    .line 299
    const-string v17, "writeResponse"

    .line 300
    .line 301
    const/16 v18, 0x67

    .line 302
    .line 303
    const-string v15, "Error closing buffered source"

    .line 304
    .line 305
    const-string v16, "com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter"

    .line 306
    .line 307
    const-string v19, "DefaultResponseWriter.java"

    .line 308
    .line 309
    move-object/from16 v20, v1

    .line 310
    .line 311
    invoke-static/range {v14 .. v20}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :catchall_0
    move-exception v0

    .line 316
    move-object v1, v0

    .line 317
    :try_start_3
    invoke-interface {v5}, Lozg;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 318
    .line 319
    .line 320
    goto :goto_4

    .line 321
    :catch_2
    move-exception v0

    .line 322
    move-object v2, v0

    .line 323
    sget-object v0, Lilj;->a:Llph;

    .line 324
    .line 325
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    const-string v11, "writeResponse"

    .line 330
    .line 331
    const/16 v12, 0x62

    .line 332
    .line 333
    const-string v9, "Error closing download file"

    .line 334
    .line 335
    const-string v10, "com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter"

    .line 336
    .line 337
    const-string v13, "DefaultResponseWriter.java"

    .line 338
    .line 339
    move-object v14, v2

    .line 340
    invoke-static/range {v8 .. v14}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 341
    .line 342
    .line 343
    :goto_4
    :try_start_4
    invoke-interface {v7}, Loyl;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 344
    .line 345
    .line 346
    goto :goto_5

    .line 347
    :catch_3
    move-exception v0

    .line 348
    move-object v2, v0

    .line 349
    sget-object v0, Lilj;->a:Llph;

    .line 350
    .line 351
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 352
    .line 353
    .line 354
    move-result-object v14

    .line 355
    const-string v17, "writeResponse"

    .line 356
    .line 357
    const/16 v18, 0x67

    .line 358
    .line 359
    const-string v15, "Error closing buffered source"

    .line 360
    .line 361
    const-string v16, "com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter"

    .line 362
    .line 363
    const-string v19, "DefaultResponseWriter.java"

    .line 364
    .line 365
    move-object/from16 v20, v2

    .line 366
    .line 367
    invoke-static/range {v14 .. v20}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 368
    .line 369
    .line 370
    :goto_5
    throw v1

    .line 371
    :cond_5
    iget-object v0, v0, Liqv;->b:Ljava/io/File;

    .line 372
    .line 373
    new-instance v3, Ljava/io/IOException;

    .line 374
    .line 375
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 376
    .line 377
    .line 378
    move-result-wide v4

    .line 379
    new-instance v0, Ljava/lang/StringBuilder;

    .line 380
    .line 381
    const-string v6, "Given offsetBytes does not correspond with existing data: "

    .line 382
    .line 383
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    const-string v1, ", "

    .line 390
    .line 391
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-direct {v3, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    throw v3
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
.end method
