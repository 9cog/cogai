.class public final synthetic Libw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Licb;

.field public final synthetic b:Lhvk;

.field public final synthetic c:Lhvh;

.field public final synthetic d:Lhvw;

.field public final synthetic e:Lhvs;

.field public final synthetic f:I

.field public final synthetic g:J

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Lhvl;

.field public final synthetic j:I

.field public final synthetic k:Ljava/util/List;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field private final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Licb;Lhvw;Ljava/lang/String;Lhvh;Lhvk;Lhvs;IJLjava/lang/String;Lhvl;ILjava/util/List;Lmmm;I)V
    .locals 3

    .line 1
    move-object v0, p0

    move/from16 v1, p15

    iput v1, v0, Libw;->n:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    iput-object v1, v0, Libw;->a:Licb;

    move-object v1, p2

    iput-object v1, v0, Libw;->d:Lhvw;

    move-object v1, p3

    iput-object v1, v0, Libw;->m:Ljava/lang/Object;

    move-object v1, p4

    iput-object v1, v0, Libw;->c:Lhvh;

    move-object v1, p5

    iput-object v1, v0, Libw;->b:Lhvk;

    move-object v1, p6

    iput-object v1, v0, Libw;->e:Lhvs;

    move v1, p7

    iput v1, v0, Libw;->f:I

    move-wide v1, p8

    iput-wide v1, v0, Libw;->g:J

    move-object v1, p10

    iput-object v1, v0, Libw;->h:Ljava/lang/String;

    move-object v1, p11

    iput-object v1, v0, Libw;->i:Lhvl;

    move v1, p12

    iput v1, v0, Libw;->j:I

    move-object/from16 v1, p13

    iput-object v1, v0, Libw;->k:Ljava/util/List;

    move-object/from16 v1, p14

    iput-object v1, v0, Libw;->l:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Licb;Lman;Lhvk;Lhvh;Lhvw;Lhvs;IJLjava/lang/String;Lhvl;ILjava/util/List;Lmmm;I)V
    .locals 3

    .line 2
    move-object v0, p0

    move/from16 v1, p15

    iput v1, v0, Libw;->n:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    iput-object v1, v0, Libw;->a:Licb;

    move-object v1, p2

    iput-object v1, v0, Libw;->l:Ljava/lang/Object;

    move-object v1, p3

    iput-object v1, v0, Libw;->b:Lhvk;

    move-object v1, p4

    iput-object v1, v0, Libw;->c:Lhvh;

    move-object v1, p5

    iput-object v1, v0, Libw;->d:Lhvw;

    move-object v1, p6

    iput-object v1, v0, Libw;->e:Lhvs;

    move v1, p7

    iput v1, v0, Libw;->f:I

    move-wide v1, p8

    iput-wide v1, v0, Libw;->g:J

    move-object v1, p10

    iput-object v1, v0, Libw;->h:Ljava/lang/String;

    move-object v1, p11

    iput-object v1, v0, Libw;->i:Lhvl;

    move v1, p12

    iput v1, v0, Libw;->j:I

    move-object/from16 v1, p13

    iput-object v1, v0, Libw;->k:Ljava/util/List;

    move-object/from16 v1, p14

    iput-object v1, v0, Libw;->m:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Libw;->n:I

    .line 4
    .line 5
    if-eqz v1, :cond_3

    .line 6
    .line 7
    move-object/from16 v1, p1

    .line 8
    .line 9
    check-cast v1, Lhvy;

    .line 10
    .line 11
    iget v3, v1, Lhvy;->d:I

    .line 12
    .line 13
    invoke-static {v3}, Lhvr;->b(I)Lhvr;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    sget-object v3, Lhvr;->a:Lhvr;

    .line 20
    .line 21
    :cond_0
    sget-object v4, Lhvr;->e:Lhvr;

    .line 22
    .line 23
    if-ne v3, v4, :cond_1

    .line 24
    .line 25
    sget-object v0, Lmai;->a:Lman;

    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_1
    iget-object v6, v0, Libw;->d:Lhvw;

    .line 30
    .line 31
    invoke-virtual {v1}, Lmnz;->toBuilder()Lmns;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget v3, v6, Lhvw;->f:I

    .line 36
    .line 37
    invoke-static {v3}, La;->C(I)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move v2, v3

    .line 46
    :goto_0
    iget-object v3, v0, Libw;->l:Ljava/lang/Object;

    .line 47
    .line 48
    iget-object v14, v0, Libw;->k:Ljava/util/List;

    .line 49
    .line 50
    iget v13, v0, Libw;->j:I

    .line 51
    .line 52
    iget-object v12, v0, Libw;->i:Lhvl;

    .line 53
    .line 54
    iget-object v11, v0, Libw;->h:Ljava/lang/String;

    .line 55
    .line 56
    iget-wide v9, v0, Libw;->g:J

    .line 57
    .line 58
    iget v8, v0, Libw;->f:I

    .line 59
    .line 60
    iget-object v7, v0, Libw;->e:Lhvs;

    .line 61
    .line 62
    iget-object v4, v0, Libw;->b:Lhvk;

    .line 63
    .line 64
    iget-object v5, v0, Libw;->c:Lhvh;

    .line 65
    .line 66
    iget-object v15, v0, Libw;->m:Ljava/lang/Object;

    .line 67
    .line 68
    iget-object v0, v0, Libw;->a:Licb;

    .line 69
    .line 70
    move-object/from16 v16, v14

    .line 71
    .line 72
    iget-object v14, v5, Lhvh;->g:Ljava/lang/String;

    .line 73
    .line 74
    check-cast v15, Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0, v2, v15, v14}, Licb;->i(ILjava/lang/String;Ljava/lang/String;)Lman;

    .line 77
    .line 78
    .line 79
    move-result-object v14

    .line 80
    invoke-static {v14}, Lihe;->d(Lman;)Lihe;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    new-instance v15, Libp;

    .line 85
    .line 86
    move/from16 p1, v13

    .line 87
    .line 88
    const/4 v13, 0x4

    .line 89
    invoke-direct {v15, v0, v1, v6, v13}, Libp;-><init>(Licb;Lmns;Lhvw;I)V

    .line 90
    .line 91
    .line 92
    iget-object v1, v0, Licb;->j:Ljava/util/concurrent/Executor;

    .line 93
    .line 94
    invoke-virtual {v2, v15, v1}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 95
    .line 96
    .line 97
    move-result-object v15

    .line 98
    new-instance v13, Libw;

    .line 99
    .line 100
    move-object/from16 v17, v3

    .line 101
    .line 102
    check-cast v17, Lmmm;

    .line 103
    .line 104
    const/16 v18, 0x0

    .line 105
    .line 106
    move-object v1, v13

    .line 107
    move-object v2, v0

    .line 108
    move-object v3, v14

    .line 109
    move-object v14, v13

    .line 110
    move/from16 v13, p1

    .line 111
    .line 112
    move-object/from16 v19, v14

    .line 113
    .line 114
    move-object/from16 v14, v16

    .line 115
    .line 116
    move-object/from16 v20, v15

    .line 117
    .line 118
    move-object/from16 v15, v17

    .line 119
    .line 120
    move/from16 v16, v18

    .line 121
    .line 122
    invoke-direct/range {v1 .. v16}, Libw;-><init>(Licb;Lman;Lhvk;Lhvh;Lhvw;Lhvs;IJLjava/lang/String;Lhvl;ILjava/util/List;Lmmm;I)V

    .line 123
    .line 124
    .line 125
    iget-object v0, v0, Licb;->j:Ljava/util/concurrent/Executor;

    .line 126
    .line 127
    move-object/from16 v2, v19

    .line 128
    .line 129
    move-object/from16 v1, v20

    .line 130
    .line 131
    invoke-virtual {v1, v2, v0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    :goto_1
    return-object v0

    .line 136
    :cond_3
    move-object/from16 v1, p1

    .line 137
    .line 138
    check-cast v1, Ljava/lang/Boolean;

    .line 139
    .line 140
    iget-object v1, v0, Libw;->l:Ljava/lang/Object;

    .line 141
    .line 142
    invoke-static {v1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    move-object v10, v1

    .line 147
    check-cast v10, Landroid/net/Uri;

    .line 148
    .line 149
    iget-object v1, v0, Libw;->a:Licb;

    .line 150
    .line 151
    iget-object v3, v0, Libw;->c:Lhvh;

    .line 152
    .line 153
    iget-object v4, v0, Libw;->d:Lhvw;

    .line 154
    .line 155
    iget-object v5, v0, Libw;->e:Lhvs;

    .line 156
    .line 157
    iget v6, v0, Libw;->f:I

    .line 158
    .line 159
    iget-wide v7, v0, Libw;->g:J

    .line 160
    .line 161
    iget-object v9, v0, Libw;->h:Ljava/lang/String;

    .line 162
    .line 163
    iget-object v15, v0, Libw;->i:Lhvl;

    .line 164
    .line 165
    iget v14, v0, Libw;->j:I

    .line 166
    .line 167
    iget-object v13, v0, Libw;->k:Ljava/util/List;

    .line 168
    .line 169
    iget-object v12, v0, Libw;->m:Ljava/lang/Object;

    .line 170
    .line 171
    iget-object v11, v1, Licb;->d:Lkzi;

    .line 172
    .line 173
    invoke-virtual {v11}, Lkzi;->e()Z

    .line 174
    .line 175
    .line 176
    move-result v11

    .line 177
    if-eqz v11, :cond_6

    .line 178
    .line 179
    iget-object v0, v0, Libw;->b:Lhvk;

    .line 180
    .line 181
    if-nez v0, :cond_4

    .line 182
    .line 183
    goto/16 :goto_3

    .line 184
    .line 185
    :cond_4
    iget-object v11, v1, Licb;->a:Landroid/content/Context;

    .line 186
    .line 187
    iget-object v2, v1, Licb;->b:Licd;

    .line 188
    .line 189
    move/from16 v18, v14

    .line 190
    .line 191
    iget-object v14, v1, Licb;->l:Lnzn;

    .line 192
    .line 193
    new-instance v28, Lied;

    .line 194
    .line 195
    move-object/from16 v20, v11

    .line 196
    .line 197
    iget v11, v4, Lhvw;->f:I

    .line 198
    .line 199
    invoke-static {v11}, La;->C(I)I

    .line 200
    .line 201
    .line 202
    move-result v11

    .line 203
    if-nez v11, :cond_5

    .line 204
    .line 205
    const/16 v16, 0x1

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_5
    move/from16 v16, v11

    .line 209
    .line 210
    :goto_2
    iget-object v11, v1, Licb;->d:Lkzi;

    .line 211
    .line 212
    invoke-virtual {v11}, Lkzi;->b()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v11

    .line 216
    move-object/from16 v17, v11

    .line 217
    .line 218
    check-cast v17, Lhxn;

    .line 219
    .line 220
    iget-object v11, v1, Licb;->f:Liet;

    .line 221
    .line 222
    move-object/from16 v19, v11

    .line 223
    .line 224
    iget-object v11, v1, Licb;->i:Lkzi;

    .line 225
    .line 226
    move-object/from16 v25, v11

    .line 227
    .line 228
    iget-object v11, v1, Licb;->g:Lhuz;

    .line 229
    .line 230
    move-object/from16 v26, v11

    .line 231
    .line 232
    iget-object v11, v1, Licb;->j:Ljava/util/concurrent/Executor;

    .line 233
    .line 234
    move-object/from16 v27, v11

    .line 235
    .line 236
    move-object/from16 v11, v28

    .line 237
    .line 238
    move-object/from16 v29, v12

    .line 239
    .line 240
    move-object/from16 v12, v20

    .line 241
    .line 242
    move-object/from16 v30, v13

    .line 243
    .line 244
    move-object v13, v2

    .line 245
    move/from16 v2, v18

    .line 246
    .line 247
    move-object/from16 v31, v15

    .line 248
    .line 249
    move-object v15, v3

    .line 250
    move-object/from16 v18, v0

    .line 251
    .line 252
    move-object/from16 v20, v5

    .line 253
    .line 254
    move/from16 v21, v6

    .line 255
    .line 256
    move-wide/from16 v22, v7

    .line 257
    .line 258
    move-object/from16 v24, v9

    .line 259
    .line 260
    invoke-direct/range {v11 .. v27}, Lied;-><init>(Landroid/content/Context;Licd;Lnzn;Lhvh;ILhxn;Lhvk;Liet;Lhvs;IJLjava/lang/String;Lkzi;Lhuz;Ljava/util/concurrent/Executor;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v1, v5, v10}, Licb;->g(Lhvs;Landroid/net/Uri;)V

    .line 264
    .line 265
    .line 266
    iget-object v3, v1, Licb;->c:Lieq;

    .line 267
    .line 268
    iget-object v4, v4, Lhvw;->e:Ljava/lang/String;

    .line 269
    .line 270
    iget-object v11, v0, Lhvk;->c:Ljava/lang/String;

    .line 271
    .line 272
    iget v0, v0, Lhvk;->d:I

    .line 273
    .line 274
    int-to-long v12, v0

    .line 275
    move-object/from16 v18, v29

    .line 276
    .line 277
    check-cast v18, Lmmm;

    .line 278
    .line 279
    move-object/from16 v14, v31

    .line 280
    .line 281
    move-object/from16 v15, v28

    .line 282
    .line 283
    move/from16 v16, v2

    .line 284
    .line 285
    move-object/from16 v17, v30

    .line 286
    .line 287
    invoke-virtual/range {v3 .. v18}, Lieq;->a(Ljava/lang/String;Lhvs;IJLjava/lang/String;Landroid/net/Uri;Ljava/lang/String;JLhvl;Liep;ILjava/util/List;Lmmm;)Lman;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    goto :goto_5

    .line 292
    :cond_6
    :goto_3
    move-object/from16 v29, v12

    .line 293
    .line 294
    move-object/from16 v30, v13

    .line 295
    .line 296
    move v2, v14

    .line 297
    move-object/from16 v31, v15

    .line 298
    .line 299
    iget-object v12, v1, Licb;->b:Licd;

    .line 300
    .line 301
    iget-object v13, v1, Licb;->l:Lnzn;

    .line 302
    .line 303
    new-instance v0, Lieh;

    .line 304
    .line 305
    iget v11, v4, Lhvw;->f:I

    .line 306
    .line 307
    invoke-static {v11}, La;->C(I)I

    .line 308
    .line 309
    .line 310
    move-result v11

    .line 311
    if-nez v11, :cond_7

    .line 312
    .line 313
    const/4 v15, 0x1

    .line 314
    goto :goto_4

    .line 315
    :cond_7
    move v15, v11

    .line 316
    :goto_4
    iget-object v14, v1, Licb;->f:Liet;

    .line 317
    .line 318
    iget-object v11, v1, Licb;->g:Lhuz;

    .line 319
    .line 320
    move/from16 p0, v2

    .line 321
    .line 322
    iget-object v2, v1, Licb;->j:Ljava/util/concurrent/Executor;

    .line 323
    .line 324
    move-object/from16 v22, v11

    .line 325
    .line 326
    move-object v11, v0

    .line 327
    move-object/from16 v16, v14

    .line 328
    .line 329
    move-object v14, v3

    .line 330
    move-object/from16 v17, v5

    .line 331
    .line 332
    move/from16 v18, v6

    .line 333
    .line 334
    move-wide/from16 v19, v7

    .line 335
    .line 336
    move-object/from16 v21, v9

    .line 337
    .line 338
    move-object/from16 v23, v2

    .line 339
    .line 340
    invoke-direct/range {v11 .. v23}, Lieh;-><init>(Licd;Lnzn;Lhvh;ILiet;Lhvs;IJLjava/lang/String;Lhuz;Ljava/util/concurrent/Executor;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v1, v5, v10}, Licb;->g(Lhvs;Landroid/net/Uri;)V

    .line 344
    .line 345
    .line 346
    iget-object v1, v1, Licb;->c:Lieq;

    .line 347
    .line 348
    iget-object v4, v4, Lhvw;->e:Ljava/lang/String;

    .line 349
    .line 350
    iget-object v11, v3, Lhvh;->d:Ljava/lang/String;

    .line 351
    .line 352
    iget-wide v12, v3, Lhvh;->e:J

    .line 353
    .line 354
    move-object/from16 v18, v29

    .line 355
    .line 356
    check-cast v18, Lmmm;

    .line 357
    .line 358
    move-object v3, v1

    .line 359
    move-object/from16 v14, v31

    .line 360
    .line 361
    move-object v15, v0

    .line 362
    move/from16 v16, p0

    .line 363
    .line 364
    move-object/from16 v17, v30

    .line 365
    .line 366
    invoke-virtual/range {v3 .. v18}, Lieq;->a(Ljava/lang/String;Lhvs;IJLjava/lang/String;Landroid/net/Uri;Ljava/lang/String;JLhvl;Liep;ILjava/util/List;Lmmm;)Lman;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    :goto_5
    return-object v0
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
