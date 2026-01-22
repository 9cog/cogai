.class public final synthetic Lgxd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:Lgxh;

.field public final synthetic b:Liru;

.field public final synthetic c:Licq;


# direct methods
.method public synthetic constructor <init>(Lgxh;Liru;Licq;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgxd;->a:Lgxh;

    .line 5
    .line 6
    iput-object p2, p0, Lgxd;->b:Liru;

    .line 7
    .line 8
    iput-object p3, p0, Lgxd;->c:Licq;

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
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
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

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lhdg;

    .line 6
    .line 7
    new-instance v2, Ljava/util/EnumMap;

    .line 8
    .line 9
    const-class v3, Lmft;

    .line 10
    .line 11
    invoke-direct {v2, v3}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iget-object v3, v0, Lgxd;->b:Liru;

    .line 15
    .line 16
    iget-object v4, v3, Liru;->c:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-static {v4, v1}, Licq;->i(Lbqq;Lhdg;)Lgvq;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    iget-object v5, v0, Lgxd;->a:Lgxh;

    .line 23
    .line 24
    iget-object v6, v5, Lgxh;->a:Lmft;

    .line 25
    .line 26
    invoke-interface {v2, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    iget-object v4, v5, Lgxh;->b:Llhz;

    .line 30
    .line 31
    invoke-virtual {v4}, Llhz;->br()Llnq;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v9, 0x0

    .line 41
    if-eqz v7, :cond_11

    .line 42
    .line 43
    iget-object v7, v0, Lgxd;->c:Licq;

    .line 44
    .line 45
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    check-cast v10, Lmft;

    .line 50
    .line 51
    sget-object v11, Lmft;->e:Lmft;

    .line 52
    .line 53
    invoke-virtual {v10, v11}, Lmft;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v11

    .line 57
    const-wide v12, 0x7fffffffffffffffL

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    if-eqz v11, :cond_4

    .line 63
    .line 64
    new-instance v9, Ljava/util/PriorityQueue;

    .line 65
    .line 66
    new-instance v11, Lgzm;

    .line 67
    .line 68
    invoke-direct {v11, v3}, Lgzm;-><init>(Liru;)V

    .line 69
    .line 70
    .line 71
    new-instance v14, Lgzn;

    .line 72
    .line 73
    invoke-direct {v14}, Lgzn;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-static {v11, v14}, Lj$/util/Comparator$-CC;->comparing(Ljava/util/function/Function;Ljava/util/Comparator;)Ljava/util/Comparator;

    .line 77
    .line 78
    .line 79
    move-result-object v11

    .line 80
    const/16 v14, 0x64

    .line 81
    .line 82
    invoke-direct {v9, v14, v11}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v10}, Liru;->a(Lmft;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v11

    .line 89
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v11

    .line 93
    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v14

    .line 97
    if-eqz v14, :cond_2

    .line 98
    .line 99
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v14

    .line 103
    check-cast v14, Lhdg;

    .line 104
    .line 105
    invoke-virtual {v7, v1, v14}, Licq;->f(Lhdg;Lhdg;)J

    .line 106
    .line 107
    .line 108
    move-result-wide v15

    .line 109
    iget-object v0, v3, Liru;->c:Ljava/lang/Object;

    .line 110
    .line 111
    invoke-static {v0, v1}, Lgrx;->e(Lbqq;Lhdg;)Lmfm;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iget v0, v0, Lmfm;->e:F

    .line 116
    .line 117
    move-object/from16 p1, v4

    .line 118
    .line 119
    iget-object v4, v3, Liru;->c:Ljava/lang/Object;

    .line 120
    .line 121
    invoke-static {v4, v14}, Lgrx;->e(Lbqq;Lhdg;)Lmfm;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    iget v4, v4, Lmfm;->e:F

    .line 126
    .line 127
    cmp-long v17, v15, v12

    .line 128
    .line 129
    if-gez v17, :cond_0

    .line 130
    .line 131
    move-object v8, v14

    .line 132
    move-wide v12, v15

    .line 133
    goto :goto_2

    .line 134
    :cond_0
    if-nez v17, :cond_1

    .line 135
    .line 136
    const-wide/32 v17, 0x7fffffff

    .line 137
    .line 138
    .line 139
    cmp-long v15, v15, v17

    .line 140
    .line 141
    if-eqz v15, :cond_1

    .line 142
    .line 143
    cmpg-float v0, v4, v0

    .line 144
    .line 145
    if-gez v0, :cond_1

    .line 146
    .line 147
    invoke-virtual {v9, v14}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    :cond_1
    :goto_2
    move-object/from16 v0, p0

    .line 151
    .line 152
    move-object/from16 v4, p1

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_2
    move-object/from16 p1, v4

    .line 156
    .line 157
    if-eqz v8, :cond_f

    .line 158
    .line 159
    iget-object v0, v3, Liru;->c:Ljava/lang/Object;

    .line 160
    .line 161
    invoke-static {v0, v1}, Lgrx;->e(Lbqq;Lhdg;)Lmfm;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    iget v0, v0, Lmfm;->e:F

    .line 166
    .line 167
    iget-object v4, v3, Liru;->c:Ljava/lang/Object;

    .line 168
    .line 169
    invoke-static {v4, v8}, Lgrx;->e(Lbqq;Lhdg;)Lmfm;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    iget v4, v4, Lmfm;->e:F

    .line 174
    .line 175
    cmpg-float v0, v4, v0

    .line 176
    .line 177
    if-gez v0, :cond_3

    .line 178
    .line 179
    invoke-virtual {v9, v8}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    :cond_3
    invoke-virtual {v9}, Ljava/util/PriorityQueue;->isEmpty()Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-nez v0, :cond_f

    .line 187
    .line 188
    invoke-virtual {v9}, Ljava/util/PriorityQueue;->remove()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    move-object v8, v0

    .line 193
    check-cast v8, Lhdg;

    .line 194
    .line 195
    goto/16 :goto_8

    .line 196
    .line 197
    :cond_4
    move-object/from16 p1, v4

    .line 198
    .line 199
    sget-object v0, Lmft;->l:Lmft;

    .line 200
    .line 201
    invoke-virtual {v10, v0}, Lmft;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_6

    .line 206
    .line 207
    invoke-virtual {v3, v10}, Liru;->a(Lmft;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-nez v0, :cond_6

    .line 216
    .line 217
    invoke-virtual {v3, v10}, Liru;->a(Lmft;)Ljava/util/List;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    new-instance v4, Lgzl;

    .line 226
    .line 227
    invoke-direct {v4}, Lgzl;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v0, v4}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    sget v4, Llgq;->d:I

    .line 235
    .line 236
    sget-object v4, Lled;->a:Lj$/util/stream/Collector;

    .line 237
    .line 238
    invoke-interface {v0, v4}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    check-cast v0, Llgq;

    .line 243
    .line 244
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    if-eqz v4, :cond_5

    .line 249
    .line 250
    invoke-virtual {v3, v10}, Liru;->a(Lmft;)Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    goto :goto_3

    .line 259
    :cond_5
    invoke-virtual {v0, v9}, Llgq;->get(I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    :goto_3
    move-object v8, v0

    .line 264
    check-cast v8, Lhdg;

    .line 265
    .line 266
    goto/16 :goto_8

    .line 267
    .line 268
    :cond_6
    sget-object v0, Lmft;->r:Lmft;

    .line 269
    .line 270
    invoke-virtual {v10, v0}, Lmft;->equals(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_7

    .line 275
    .line 276
    invoke-virtual {v3, v10}, Liru;->a(Lmft;)Ljava/util/List;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-nez v0, :cond_7

    .line 285
    .line 286
    invoke-virtual {v3, v10}, Liru;->a(Lmft;)Ljava/util/List;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    move-object v8, v0

    .line 295
    check-cast v8, Lhdg;

    .line 296
    .line 297
    goto/16 :goto_8

    .line 298
    .line 299
    :cond_7
    sget-object v0, Lmft;->s:Lmft;

    .line 300
    .line 301
    invoke-virtual {v10, v0}, Lmft;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-nez v0, :cond_b

    .line 306
    .line 307
    sget-object v0, Lmft;->t:Lmft;

    .line 308
    .line 309
    invoke-virtual {v10, v0}, Lmft;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    if-eqz v0, :cond_8

    .line 314
    .line 315
    goto :goto_5

    .line 316
    :cond_8
    invoke-virtual {v3, v10}, Liru;->a(Lmft;)Ljava/util/List;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    :cond_9
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 325
    .line 326
    .line 327
    move-result v4

    .line 328
    if-eqz v4, :cond_f

    .line 329
    .line 330
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    check-cast v4, Lhdg;

    .line 335
    .line 336
    invoke-virtual {v7, v1, v4}, Licq;->f(Lhdg;Lhdg;)J

    .line 337
    .line 338
    .line 339
    move-result-wide v14

    .line 340
    cmp-long v9, v14, v12

    .line 341
    .line 342
    if-gez v9, :cond_a

    .line 343
    .line 344
    move-object v8, v4

    .line 345
    :cond_a
    if-gez v9, :cond_9

    .line 346
    .line 347
    move-wide v12, v14

    .line 348
    goto :goto_4

    .line 349
    :cond_b
    :goto_5
    invoke-virtual {v3, v10}, Liru;->a(Lmft;)Ljava/util/List;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    :cond_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 358
    .line 359
    .line 360
    move-result v4

    .line 361
    if-eqz v4, :cond_f

    .line 362
    .line 363
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    check-cast v4, Lhdg;

    .line 368
    .line 369
    iget-object v7, v3, Liru;->a:Ljava/lang/Object;

    .line 370
    .line 371
    if-eqz v4, :cond_c

    .line 372
    .line 373
    if-eqz v1, :cond_c

    .line 374
    .line 375
    invoke-virtual {v4}, Lhdg;->c()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v11

    .line 379
    move-object v13, v1

    .line 380
    move v12, v9

    .line 381
    :goto_6
    const/4 v14, 0x4

    .line 382
    if-ge v12, v14, :cond_e

    .line 383
    .line 384
    if-eqz v13, :cond_d

    .line 385
    .line 386
    invoke-virtual {v13}, Lhdg;->c()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v13

    .line 390
    move-object v14, v7

    .line 391
    check-cast v14, Licq;

    .line 392
    .line 393
    invoke-virtual {v14, v13}, Licq;->g(Ljava/lang/String;)Lhdg;

    .line 394
    .line 395
    .line 396
    move-result-object v13

    .line 397
    goto :goto_7

    .line 398
    :cond_d
    move-object v13, v8

    .line 399
    :goto_7
    add-int/lit8 v12, v12, 0x1

    .line 400
    .line 401
    goto :goto_6

    .line 402
    :cond_e
    if-eqz v13, :cond_c

    .line 403
    .line 404
    invoke-virtual {v13}, Lhdg;->b()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v7

    .line 408
    if-eqz v7, :cond_c

    .line 409
    .line 410
    invoke-virtual {v13}, Lhdg;->b()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v7

    .line 414
    invoke-virtual {v7, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    move-result v7

    .line 418
    if-eqz v7, :cond_c

    .line 419
    .line 420
    move-object v8, v4

    .line 421
    :cond_f
    :goto_8
    if-eqz v8, :cond_10

    .line 422
    .line 423
    iget-object v0, v3, Liru;->c:Ljava/lang/Object;

    .line 424
    .line 425
    invoke-static {v0, v8}, Licq;->i(Lbqq;Lhdg;)Lgvq;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    invoke-interface {v2, v10, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    :cond_10
    move-object/from16 v0, p0

    .line 433
    .line 434
    move-object/from16 v4, p1

    .line 435
    .line 436
    goto/16 :goto_0

    .line 437
    .line 438
    :cond_11
    invoke-static {v2}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    iget-object v2, v5, Lgxh;->c:Lmfp;

    .line 443
    .line 444
    iget-object v4, v5, Lgxh;->d:Lhdy;

    .line 445
    .line 446
    sget-object v5, Lgww;->a:Lj$/time/format/DateTimeFormatter;

    .line 447
    .line 448
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v5

    .line 452
    move-object v12, v5

    .line 453
    check-cast v12, Lgvq;

    .line 454
    .line 455
    if-nez v12, :cond_12

    .line 456
    .line 457
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    goto/16 :goto_12

    .line 462
    .line 463
    :cond_12
    sget-object v5, Lmft;->l:Lmft;

    .line 464
    .line 465
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v5

    .line 469
    check-cast v5, Lgvq;

    .line 470
    .line 471
    if-nez v5, :cond_13

    .line 472
    .line 473
    sget-object v5, Lgvq;->a:Lgvq;

    .line 474
    .line 475
    :cond_13
    move-object v10, v5

    .line 476
    sget-object v5, Lmft;->p:Lmft;

    .line 477
    .line 478
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v5

    .line 482
    check-cast v5, Lgvq;

    .line 483
    .line 484
    sget-object v7, Lmft;->e:Lmft;

    .line 485
    .line 486
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v7

    .line 490
    check-cast v7, Lgvq;

    .line 491
    .line 492
    if-eqz v2, :cond_14

    .line 493
    .line 494
    iget-object v11, v2, Lmfp;->m:Ljava/lang/String;

    .line 495
    .line 496
    goto :goto_9

    .line 497
    :cond_14
    move-object v11, v8

    .line 498
    :goto_9
    if-eqz v5, :cond_15

    .line 499
    .line 500
    iget-object v8, v5, Lgvq;->c:Ljava/lang/String;

    .line 501
    .line 502
    :cond_15
    invoke-virtual {v6}, Lmft;->ordinal()I

    .line 503
    .line 504
    .line 505
    move-result v5

    .line 506
    const-string v13, "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/Aggregators"

    .line 507
    .line 508
    const-string v14, "Aggregators.java"

    .line 509
    .line 510
    const/4 v15, 0x1

    .line 511
    if-eq v5, v15, :cond_1c

    .line 512
    .line 513
    const/4 v9, 0x3

    .line 514
    if-eq v5, v9, :cond_1b

    .line 515
    .line 516
    const/16 v7, 0x14

    .line 517
    .line 518
    if-eq v5, v7, :cond_19

    .line 519
    .line 520
    const/16 v7, 0x16

    .line 521
    .line 522
    if-eq v5, v7, :cond_1c

    .line 523
    .line 524
    const/16 v7, 0xd

    .line 525
    .line 526
    if-eq v5, v7, :cond_18

    .line 527
    .line 528
    const/16 v7, 0xe

    .line 529
    .line 530
    if-eq v5, v7, :cond_17

    .line 531
    .line 532
    :cond_16
    :goto_a
    const/4 v5, 0x0

    .line 533
    goto/16 :goto_c

    .line 534
    .line 535
    :cond_17
    invoke-static {v11}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 536
    .line 537
    .line 538
    move-result v5

    .line 539
    if-nez v5, :cond_16

    .line 540
    .line 541
    if-eqz v8, :cond_1c

    .line 542
    .line 543
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 544
    .line 545
    .line 546
    move-result v5

    .line 547
    if-eqz v5, :cond_16

    .line 548
    .line 549
    goto :goto_b

    .line 550
    :cond_18
    invoke-static {v11}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 551
    .line 552
    .line 553
    move-result v5

    .line 554
    if-nez v5, :cond_1c

    .line 555
    .line 556
    if-eqz v8, :cond_16

    .line 557
    .line 558
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    if-eqz v5, :cond_16

    .line 563
    .line 564
    goto :goto_b

    .line 565
    :cond_19
    sget-object v5, Lmft;->s:Lmft;

    .line 566
    .line 567
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v5

    .line 571
    check-cast v5, Lgvq;

    .line 572
    .line 573
    sget-object v7, Lmft;->t:Lmft;

    .line 574
    .line 575
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v7

    .line 579
    check-cast v7, Lgvq;

    .line 580
    .line 581
    const-string v8, "isSentMessage"

    .line 582
    .line 583
    if-eqz v7, :cond_1a

    .line 584
    .line 585
    sget-object v5, Lgww;->b:Llph;

    .line 586
    .line 587
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 588
    .line 589
    .line 590
    move-result-object v5

    .line 591
    const/16 v7, 0x111

    .line 592
    .line 593
    invoke-interface {v5, v13, v8, v7, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 594
    .line 595
    .line 596
    move-result-object v5

    .line 597
    check-cast v5, Llpe;

    .line 598
    .line 599
    const-string v7, "[Aggregators] Correcting Sent Text into Received Message"

    .line 600
    .line 601
    invoke-interface {v5, v7}, Llpe;->s(Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    goto :goto_a

    .line 605
    :cond_1a
    if-eqz v5, :cond_1c

    .line 606
    .line 607
    sget-object v5, Lgww;->b:Llph;

    .line 608
    .line 609
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 610
    .line 611
    .line 612
    move-result-object v5

    .line 613
    const/16 v7, 0x115

    .line 614
    .line 615
    invoke-interface {v5, v13, v8, v7, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 616
    .line 617
    .line 618
    move-result-object v5

    .line 619
    check-cast v5, Llpe;

    .line 620
    .line 621
    const-string v7, "[Aggregators] Correcting Received Text into Sent Message"

    .line 622
    .line 623
    invoke-interface {v5, v7}, Llpe;->s(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    goto :goto_b

    .line 627
    :cond_1b
    if-eqz v7, :cond_1c

    .line 628
    .line 629
    sget-object v5, Lgvq;->a:Lgvq;

    .line 630
    .line 631
    if-eq v10, v5, :cond_1c

    .line 632
    .line 633
    iget-object v5, v10, Lgvq;->c:Ljava/lang/String;

    .line 634
    .line 635
    iget-object v7, v7, Lgvq;->c:Ljava/lang/String;

    .line 636
    .line 637
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 638
    .line 639
    invoke-virtual {v7, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object v7

    .line 643
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 644
    .line 645
    invoke-virtual {v5, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 646
    .line 647
    .line 648
    move-result-object v5

    .line 649
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 650
    .line 651
    .line 652
    move-result v5

    .line 653
    if-nez v5, :cond_16

    .line 654
    .line 655
    :cond_1c
    :goto_b
    move v5, v15

    .line 656
    :goto_c
    sget-object v7, Lmft;->r:Lmft;

    .line 657
    .line 658
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    move-result-object v7

    .line 662
    check-cast v7, Lgvq;

    .line 663
    .line 664
    if-eqz v2, :cond_1d

    .line 665
    .line 666
    iget-object v8, v2, Lmfp;->s:Lmoo;

    .line 667
    .line 668
    if-eqz v7, :cond_1d

    .line 669
    .line 670
    iget-object v9, v7, Lgvq;->c:Ljava/lang/String;

    .line 671
    .line 672
    if-eqz v9, :cond_1d

    .line 673
    .line 674
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 675
    .line 676
    .line 677
    move-result v9

    .line 678
    if-nez v9, :cond_1d

    .line 679
    .line 680
    invoke-static {v8}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 681
    .line 682
    .line 683
    move-result-object v8

    .line 684
    new-instance v9, Lgwu;

    .line 685
    .line 686
    invoke-direct {v9, v7}, Lgwu;-><init>(Lgvq;)V

    .line 687
    .line 688
    .line 689
    invoke-interface {v8, v9}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 690
    .line 691
    .line 692
    move-result v7

    .line 693
    if-eqz v7, :cond_1d

    .line 694
    .line 695
    move/from16 v17, v15

    .line 696
    .line 697
    goto :goto_d

    .line 698
    :cond_1d
    const/16 v17, 0x0

    .line 699
    .line 700
    :goto_d
    iget-object v7, v12, Lgvq;->c:Ljava/lang/String;

    .line 701
    .line 702
    invoke-interface {v4}, Lhdy;->f()Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v4

    .line 706
    check-cast v4, Lgvy;

    .line 707
    .line 708
    iget-boolean v4, v4, Lgvy;->e:Z

    .line 709
    .line 710
    if-eqz v4, :cond_1e

    .line 711
    .line 712
    iget-object v4, v2, Lmfp;->c:Lmoo;

    .line 713
    .line 714
    invoke-static {v4}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 715
    .line 716
    .line 717
    move-result-object v4

    .line 718
    new-instance v8, Lgwv;

    .line 719
    .line 720
    invoke-direct {v8, v15}, Lgwv;-><init>(I)V

    .line 721
    .line 722
    .line 723
    invoke-interface {v4, v8}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 724
    .line 725
    .line 726
    move-result-object v4

    .line 727
    invoke-interface {v4}, Lj$/util/stream/Stream;->findFirst()Lj$/util/Optional;

    .line 728
    .line 729
    .line 730
    move-result-object v4

    .line 731
    new-instance v8, Lgwt;

    .line 732
    .line 733
    invoke-direct {v8, v15}, Lgwt;-><init>(I)V

    .line 734
    .line 735
    .line 736
    invoke-virtual {v4, v8}, Lj$/util/Optional;->flatMap(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 737
    .line 738
    .line 739
    move-result-object v4

    .line 740
    new-instance v8, Lgwt;

    .line 741
    .line 742
    const/4 v9, 0x0

    .line 743
    invoke-direct {v8, v9}, Lgwt;-><init>(I)V

    .line 744
    .line 745
    .line 746
    invoke-virtual {v4, v8}, Lj$/util/Optional;->flatMap(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 747
    .line 748
    .line 749
    move-result-object v4

    .line 750
    invoke-virtual {v4}, Lj$/util/Optional;->isPresent()Z

    .line 751
    .line 752
    .line 753
    move-result v8

    .line 754
    if-eqz v8, :cond_1e

    .line 755
    .line 756
    iget-object v1, v1, Lhdg;->b:Lbrb;

    .line 757
    .line 758
    invoke-virtual {v1}, Lbrb;->z()Ljava/lang/CharSequence;

    .line 759
    .line 760
    .line 761
    move-result-object v1

    .line 762
    if-eqz v1, :cond_1e

    .line 763
    .line 764
    invoke-virtual {v4}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v4

    .line 768
    check-cast v4, Lmfh;

    .line 769
    .line 770
    iget-object v4, v4, Lmfh;->c:Ljava/lang/String;

    .line 771
    .line 772
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 773
    .line 774
    .line 775
    move-result-object v1

    .line 776
    invoke-virtual {v1, v7}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 777
    .line 778
    .line 779
    move-result v7

    .line 780
    if-ltz v7, :cond_1e

    .line 781
    .line 782
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 783
    .line 784
    .line 785
    move-result v8

    .line 786
    if-ge v7, v8, :cond_1e

    .line 787
    .line 788
    const/4 v8, 0x0

    .line 789
    invoke-virtual {v1, v8, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 790
    .line 791
    .line 792
    move-result-object v1

    .line 793
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 794
    .line 795
    .line 796
    move-result-object v1

    .line 797
    invoke-virtual {v1, v4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 798
    .line 799
    .line 800
    move-result v4

    .line 801
    if-ltz v4, :cond_1f

    .line 802
    .line 803
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 804
    .line 805
    .line 806
    move-result v7

    .line 807
    if-ge v4, v7, :cond_1f

    .line 808
    .line 809
    invoke-virtual {v1, v8, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 810
    .line 811
    .line 812
    move-result-object v1

    .line 813
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 814
    .line 815
    .line 816
    move-result-object v1

    .line 817
    invoke-static {v1}, Lgvq;->a(Ljava/lang/String;)Lgvq;

    .line 818
    .line 819
    .line 820
    move-result-object v1

    .line 821
    goto :goto_f

    .line 822
    :cond_1e
    const/4 v8, 0x0

    .line 823
    :cond_1f
    if-eqz v5, :cond_20

    .line 824
    .line 825
    iget-boolean v1, v2, Lmfp;->p:Z

    .line 826
    .line 827
    if-nez v1, :cond_20

    .line 828
    .line 829
    const-string v1, "User"

    .line 830
    .line 831
    invoke-static {v1}, Lgvq;->a(Ljava/lang/String;)Lgvq;

    .line 832
    .line 833
    .line 834
    move-result-object v1

    .line 835
    goto :goto_f

    .line 836
    :cond_20
    sget-object v1, Lmft;->n:Lmft;

    .line 837
    .line 838
    invoke-virtual {v6, v1}, Lmft;->equals(Ljava/lang/Object;)Z

    .line 839
    .line 840
    .line 841
    move-result v1

    .line 842
    if-eqz v1, :cond_21

    .line 843
    .line 844
    sget-object v1, Lmft;->p:Lmft;

    .line 845
    .line 846
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 847
    .line 848
    .line 849
    move-result-object v1

    .line 850
    check-cast v1, Lgvq;

    .line 851
    .line 852
    goto :goto_e

    .line 853
    :cond_21
    sget-object v1, Lmft;->e:Lmft;

    .line 854
    .line 855
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 856
    .line 857
    .line 858
    move-result-object v1

    .line 859
    check-cast v1, Lgvq;

    .line 860
    .line 861
    :goto_e
    if-nez v1, :cond_22

    .line 862
    .line 863
    sget-object v1, Lmft;->l:Lmft;

    .line 864
    .line 865
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v1

    .line 869
    check-cast v1, Lgvq;

    .line 870
    .line 871
    :cond_22
    if-nez v1, :cond_23

    .line 872
    .line 873
    sget-object v1, Lgvq;->a:Lgvq;

    .line 874
    .line 875
    :cond_23
    :goto_f
    sget-object v4, Lmft;->h:Lmft;

    .line 876
    .line 877
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 878
    .line 879
    .line 880
    move-result-object v4

    .line 881
    check-cast v4, Lgvq;

    .line 882
    .line 883
    if-nez v4, :cond_24

    .line 884
    .line 885
    sget-object v4, Lmft;->g:Lmft;

    .line 886
    .line 887
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v4

    .line 891
    check-cast v4, Lgvq;

    .line 892
    .line 893
    :cond_24
    if-nez v4, :cond_25

    .line 894
    .line 895
    sget-object v4, Lmft;->f:Lmft;

    .line 896
    .line 897
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v4

    .line 901
    check-cast v4, Lgvq;

    .line 902
    .line 903
    :cond_25
    if-nez v4, :cond_26

    .line 904
    .line 905
    sget-object v4, Llxv;->a:Lj$/time/ZoneId;

    .line 906
    .line 907
    invoke-static {v4}, Lj$/time/LocalDateTime;->now(Lj$/time/ZoneId;)Lj$/time/LocalDateTime;

    .line 908
    .line 909
    .line 910
    move-result-object v4

    .line 911
    sget-object v7, Lgww;->a:Lj$/time/format/DateTimeFormatter;

    .line 912
    .line 913
    invoke-virtual {v4, v7}, Lj$/time/LocalDateTime;->format(Lj$/time/format/DateTimeFormatter;)Ljava/lang/String;

    .line 914
    .line 915
    .line 916
    move-result-object v4

    .line 917
    invoke-static {v4}, Lgvq;->a(Ljava/lang/String;)Lgvq;

    .line 918
    .line 919
    .line 920
    move-result-object v4

    .line 921
    :cond_26
    sget-object v7, Lmft;->v:Lmft;

    .line 922
    .line 923
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    check-cast v0, Lgvq;

    .line 928
    .line 929
    if-nez v0, :cond_27

    .line 930
    .line 931
    sget-object v0, Lgvq;->a:Lgvq;

    .line 932
    .line 933
    :cond_27
    move-object v11, v0

    .line 934
    const v0, 0x7fffffff

    .line 935
    .line 936
    .line 937
    const/high16 v7, -0x80000000

    .line 938
    .line 939
    if-eqz v2, :cond_2c

    .line 940
    .line 941
    iget v9, v2, Lmfp;->b:I

    .line 942
    .line 943
    const/high16 v15, 0x80000

    .line 944
    .line 945
    and-int/2addr v9, v15

    .line 946
    if-eqz v9, :cond_2c

    .line 947
    .line 948
    iget v2, v2, Lmfp;->u:I

    .line 949
    .line 950
    sget-object v9, Lgww;->b:Llph;

    .line 951
    .line 952
    invoke-virtual {v9}, Llpf;->m()Lloq;

    .line 953
    .line 954
    .line 955
    move-result-object v9

    .line 956
    const/16 v15, 0x69

    .line 957
    .line 958
    const-string v8, "getAlignment"

    .line 959
    .line 960
    invoke-interface {v9, v13, v8, v15, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 961
    .line 962
    .line 963
    move-result-object v9

    .line 964
    check-cast v9, Llpe;

    .line 965
    .line 966
    const-string v15, "[Aggregators] [Parent Number: %d]"

    .line 967
    .line 968
    invoke-interface {v9, v15, v2}, Llpe;->t(Ljava/lang/String;I)V

    .line 969
    .line 970
    .line 971
    sget-object v9, Lmft;->b:Lmft;

    .line 972
    .line 973
    invoke-virtual {v6, v9}, Lmft;->equals(Ljava/lang/Object;)Z

    .line 974
    .line 975
    .line 976
    move-result v9

    .line 977
    if-nez v9, :cond_28

    .line 978
    .line 979
    sget-object v9, Lmft;->c:Lmft;

    .line 980
    .line 981
    invoke-virtual {v6, v9}, Lmft;->equals(Ljava/lang/Object;)Z

    .line 982
    .line 983
    .line 984
    move-result v6

    .line 985
    if-eqz v6, :cond_2b

    .line 986
    .line 987
    :cond_28
    iget-object v3, v3, Liru;->c:Ljava/lang/Object;

    .line 988
    .line 989
    invoke-interface {v3}, Lbqq;->a()Lbrc;

    .line 990
    .line 991
    .line 992
    move-result-object v3

    .line 993
    invoke-interface {v3}, Lbrc;->e()Lbra;

    .line 994
    .line 995
    .line 996
    move-result-object v3

    .line 997
    iget-object v6, v12, Lgvq;->b:Lj$/util/Optional;

    .line 998
    .line 999
    if-eqz v6, :cond_2b

    .line 1000
    .line 1001
    invoke-virtual {v6}, Lj$/util/Optional;->isPresent()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v6

    .line 1005
    if-eqz v6, :cond_2b

    .line 1006
    .line 1007
    iget-object v6, v12, Lgvq;->b:Lj$/util/Optional;

    .line 1008
    .line 1009
    invoke-virtual {v6}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v6

    .line 1013
    check-cast v6, Lhdg;

    .line 1014
    .line 1015
    invoke-virtual {v6}, Lhdg;->b()Ljava/lang/String;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v6

    .line 1019
    invoke-interface {v3, v6}, Lbra;->c(Ljava/lang/String;)Lhdg;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v6

    .line 1023
    const/4 v9, 0x0

    .line 1024
    :goto_10
    if-ge v9, v2, :cond_29

    .line 1025
    .line 1026
    if-eqz v6, :cond_29

    .line 1027
    .line 1028
    invoke-virtual {v6}, Lhdg;->c()Ljava/lang/String;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v6

    .line 1032
    invoke-interface {v3, v6}, Lbra;->c(Ljava/lang/String;)Lhdg;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v6

    .line 1036
    add-int/lit8 v9, v9, 0x1

    .line 1037
    .line 1038
    goto :goto_10

    .line 1039
    :cond_29
    if-eqz v6, :cond_2a

    .line 1040
    .line 1041
    iget-object v0, v6, Lhdg;->b:Lbrb;

    .line 1042
    .line 1043
    invoke-virtual {v0}, Lbrb;->e()I

    .line 1044
    .line 1045
    .line 1046
    move-result v7

    .line 1047
    invoke-virtual {v0}, Lbrb;->e()I

    .line 1048
    .line 1049
    .line 1050
    move-result v2

    .line 1051
    invoke-virtual {v0}, Lbrb;->q()I

    .line 1052
    .line 1053
    .line 1054
    move-result v0

    .line 1055
    add-int/2addr v0, v2

    .line 1056
    :cond_2a
    sget-object v2, Lgww;->b:Llph;

    .line 1057
    .line 1058
    invoke-virtual {v2}, Llpf;->m()Lloq;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v2

    .line 1062
    const/16 v3, 0x82

    .line 1063
    .line 1064
    invoke-interface {v2, v13, v8, v3, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v2

    .line 1068
    check-cast v2, Llpe;

    .line 1069
    .line 1070
    iget-object v3, v12, Lgvq;->c:Ljava/lang/String;

    .line 1071
    .line 1072
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v6

    .line 1076
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v8

    .line 1080
    const-string v9, "[Aggregators][Alignment][Node: %s][Left: %d][Right: %d]"

    .line 1081
    .line 1082
    invoke-interface {v2, v9, v3, v6, v8}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1083
    .line 1084
    .line 1085
    new-instance v2, Ljsc;

    .line 1086
    .line 1087
    invoke-direct {v2}, Ljsc;-><init>()V

    .line 1088
    .line 1089
    .line 1090
    invoke-virtual {v2, v7}, Ljsc;->d(I)V

    .line 1091
    .line 1092
    .line 1093
    invoke-virtual {v2, v0}, Ljsc;->e(I)V

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v2}, Ljsc;->c()Lgwy;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v0

    .line 1100
    goto :goto_11

    .line 1101
    :cond_2b
    new-instance v2, Ljsc;

    .line 1102
    .line 1103
    invoke-direct {v2}, Ljsc;-><init>()V

    .line 1104
    .line 1105
    .line 1106
    invoke-virtual {v2, v7}, Ljsc;->d(I)V

    .line 1107
    .line 1108
    .line 1109
    invoke-virtual {v2, v0}, Ljsc;->e(I)V

    .line 1110
    .line 1111
    .line 1112
    invoke-virtual {v2}, Ljsc;->c()Lgwy;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v0

    .line 1116
    goto :goto_11

    .line 1117
    :cond_2c
    new-instance v2, Ljsc;

    .line 1118
    .line 1119
    invoke-direct {v2}, Ljsc;-><init>()V

    .line 1120
    .line 1121
    .line 1122
    invoke-virtual {v2, v7}, Ljsc;->d(I)V

    .line 1123
    .line 1124
    .line 1125
    invoke-virtual {v2, v0}, Ljsc;->e(I)V

    .line 1126
    .line 1127
    .line 1128
    invoke-virtual {v2}, Ljsc;->c()Lgwy;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v0

    .line 1132
    :goto_11
    iget v2, v0, Lgwy;->a:I

    .line 1133
    .line 1134
    iget v0, v0, Lgwy;->b:I

    .line 1135
    .line 1136
    const/16 v16, 0x1

    .line 1137
    .line 1138
    move-object v13, v1

    .line 1139
    move-object v14, v4

    .line 1140
    move v15, v5

    .line 1141
    move/from16 v18, v2

    .line 1142
    .line 1143
    move/from16 v19, v0

    .line 1144
    .line 1145
    invoke-static/range {v10 .. v19}, Lgvs;->i(Lgvq;Lgvq;Lgvq;Lgvq;Lgvq;ZIZII)Lgvs;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v0

    .line 1149
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v0

    .line 1153
    :goto_12
    return-object v0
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

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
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
