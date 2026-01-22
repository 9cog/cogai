.class public final synthetic Lhyq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lhzv;Lhvs;Lhvj;I)V
    .locals 0

    .line 1
    iput p4, p0, Lhyq;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhyq;->a:Ljava/lang/Object;

    iput-object p2, p0, Lhyq;->c:Ljava/lang/Object;

    iput-object p3, p0, Lhyq;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lhzv;Lhvs;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lhyq;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhyq;->c:Ljava/lang/Object;

    iput-object p2, p0, Lhyq;->b:Ljava/lang/Object;

    iput-object p3, p0, Lhyq;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lhzv;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p4, p0, Lhyq;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhyq;->c:Ljava/lang/Object;

    iput-object p2, p0, Lhyq;->a:Ljava/lang/Object;

    iput-object p3, p0, Lhyq;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lhzv;Ljava/util/List;Ljava/lang/Object;I)V
    .locals 0

    .line 4
    iput p4, p0, Lhyq;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhyq;->b:Ljava/lang/Object;

    iput-object p2, p0, Lhyq;->a:Ljava/lang/Object;

    iput-object p3, p0, Lhyq;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lhzv;Lmnz;Lmnz;I)V
    .locals 0

    .line 5
    iput p4, p0, Lhyq;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhyq;->a:Ljava/lang/Object;

    iput-object p2, p0, Lhyq;->b:Ljava/lang/Object;

    iput-object p3, p0, Lhyq;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lhyq;->d:I

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x5

    .line 8
    const/16 v5, 0x40c

    .line 9
    .line 10
    const-string v6, "FileGroupManager"

    .line 11
    .line 12
    const/4 v7, 0x2

    .line 13
    const/16 v8, 0x8

    .line 14
    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x1

    .line 17
    packed-switch v1, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p1

    .line 21
    .line 22
    check-cast v1, Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-object v2, v0, Lhyq;->c:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v3, v0, Lhyq;->a:Ljava/lang/Object;

    .line 31
    .line 32
    if-nez v1, :cond_23

    .line 33
    .line 34
    check-cast v2, Lhvs;

    .line 35
    .line 36
    iget-object v0, v2, Lhvs;->c:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v1, v2, Lhvs;->e:Ljava/lang/String;

    .line 39
    .line 40
    filled-new-array {v6, v0, v1}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "%s: Failed to remove the downloaded version for group: \'%s\'; account: \'%s\'"

    .line 45
    .line 46
    invoke-static {v1, v0}, Liey;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    check-cast v3, Lhzv;

    .line 50
    .line 51
    iget-object v0, v3, Lhzv;->b:Liet;

    .line 52
    .line 53
    invoke-interface {v0, v5}, Liet;->k(I)V

    .line 54
    .line 55
    .line 56
    new-instance v0, Ljava/io/IOException;

    .line 57
    .line 58
    iget-object v1, v2, Lhvs;->c:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v2, "Failed to remove downloaded group: "

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    goto/16 :goto_d

    .line 78
    .line 79
    :pswitch_0
    move-object/from16 v1, p1

    .line 80
    .line 81
    check-cast v1, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_0

    .line 88
    .line 89
    iget-object v1, v0, Lhyq;->c:Ljava/lang/Object;

    .line 90
    .line 91
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v1, Lhvs;

    .line 94
    .line 95
    iget-object v2, v1, Lhvs;->c:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v3, v1, Lhvs;->e:Ljava/lang/String;

    .line 98
    .line 99
    filled-new-array {v6, v2, v3}, [Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const-string v3, "%s: Failed to remove pending version for group: \'%s\'; account: \'%s\'"

    .line 104
    .line 105
    invoke-static {v3, v2}, Liey;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    check-cast v0, Lhzv;

    .line 109
    .line 110
    iget-object v0, v0, Lhzv;->b:Liet;

    .line 111
    .line 112
    invoke-interface {v0, v5}, Liet;->k(I)V

    .line 113
    .line 114
    .line 115
    new-instance v0, Ljava/io/IOException;

    .line 116
    .line 117
    iget-object v1, v1, Lhvs;->c:Ljava/lang/String;

    .line 118
    .line 119
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    const-string v2, "Failed to remove pending group: "

    .line 124
    .line 125
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    goto :goto_0

    .line 137
    :cond_0
    iget-object v0, v0, Lhyq;->b:Ljava/lang/Object;

    .line 138
    .line 139
    invoke-static {v0}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 140
    .line 141
    .line 142
    sget-object v0, Lmai;->a:Lman;

    .line 143
    .line 144
    :goto_0
    return-object v0

    .line 145
    :pswitch_1
    move-object/from16 v1, p1

    .line 146
    .line 147
    check-cast v1, Ljava/lang/Boolean;

    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_2

    .line 154
    .line 155
    iget-object v1, v0, Lhyq;->c:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v1, Lmnz;

    .line 158
    .line 159
    invoke-virtual {v1}, Lmnz;->toBuilder()Lmns;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 164
    .line 165
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-nez v6, :cond_1

    .line 170
    .line 171
    invoke-virtual {v5}, Lmns;->o()V

    .line 172
    .line 173
    .line 174
    :cond_1
    iget-object v6, v0, Lhyq;->b:Ljava/lang/Object;

    .line 175
    .line 176
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 177
    .line 178
    iget-object v10, v5, Lmns;->b:Lmnz;

    .line 179
    .line 180
    check-cast v10, Lhvs;

    .line 181
    .line 182
    iget v11, v10, Lhvs;->b:I

    .line 183
    .line 184
    or-int/2addr v8, v11

    .line 185
    iput v8, v10, Lhvs;->b:I

    .line 186
    .line 187
    iput-boolean v9, v10, Lhvs;->f:Z

    .line 188
    .line 189
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    check-cast v5, Lhvs;

    .line 194
    .line 195
    move-object v8, v0

    .line 196
    check-cast v8, Lhzv;

    .line 197
    .line 198
    iget-object v9, v8, Lhzv;->c:Lhzw;

    .line 199
    .line 200
    invoke-interface {v9, v5}, Lhzw;->g(Lhvs;)Lman;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    invoke-static {v9}, Lihe;->d(Lman;)Lihe;

    .line 205
    .line 206
    .line 207
    move-result-object v10

    .line 208
    new-instance v11, Lhyq;

    .line 209
    .line 210
    move-object v12, v6

    .line 211
    check-cast v12, Lhvj;

    .line 212
    .line 213
    const/16 v13, 0x9

    .line 214
    .line 215
    invoke-direct {v11, v8, v5, v12, v13}, Lhyq;-><init>(Lhzv;Lhvs;Lhvj;I)V

    .line 216
    .line 217
    .line 218
    iget-object v5, v8, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 219
    .line 220
    invoke-virtual {v10, v11, v5}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    new-instance v10, Lhyt;

    .line 225
    .line 226
    invoke-direct {v10, v0, v3}, Lhyt;-><init>(Ljava/lang/Object;I)V

    .line 227
    .line 228
    .line 229
    iget-object v3, v8, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 230
    .line 231
    invoke-virtual {v5, v10, v3}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    new-instance v5, Lhyt;

    .line 236
    .line 237
    invoke-direct {v5, v6, v4}, Lhyt;-><init>(Ljava/lang/Object;I)V

    .line 238
    .line 239
    .line 240
    iget-object v4, v8, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 241
    .line 242
    invoke-virtual {v3, v5, v4}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    new-instance v4, Lhyv;

    .line 247
    .line 248
    invoke-direct {v4, v0, v9, v2}, Lhyv;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 249
    .line 250
    .line 251
    iget-object v0, v8, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 252
    .line 253
    invoke-virtual {v3, v4, v0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    new-instance v2, Lhyq;

    .line 258
    .line 259
    check-cast v6, Lmnz;

    .line 260
    .line 261
    invoke-direct {v2, v8, v6, v1, v7}, Lhyq;-><init>(Lhzv;Lmnz;Lmnz;I)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v8, v0, v2}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    return-object v0

    .line 269
    :cond_2
    new-instance v0, Ljava/io/IOException;

    .line 270
    .line 271
    const-string v1, "Subscribing to group failed"

    .line 272
    .line 273
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw v0

    .line 277
    :pswitch_2
    move-object/from16 v1, p1

    .line 278
    .line 279
    check-cast v1, Ljava/util/List;

    .line 280
    .line 281
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    :goto_1
    iget-object v2, v0, Lhyq;->a:Ljava/lang/Object;

    .line 286
    .line 287
    iget-object v3, v0, Lhyq;->b:Ljava/lang/Object;

    .line 288
    .line 289
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    if-eqz v4, :cond_3

    .line 294
    .line 295
    iget-object v4, v0, Lhyq;->c:Ljava/lang/Object;

    .line 296
    .line 297
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    check-cast v5, Lhvs;

    .line 302
    .line 303
    check-cast v3, Lhzv;

    .line 304
    .line 305
    iget-object v6, v3, Lhzv;->c:Lhzw;

    .line 306
    .line 307
    invoke-interface {v6, v5}, Lhzw;->g(Lhvs;)Lman;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    new-instance v8, Lhyv;

    .line 312
    .line 313
    const/16 v9, 0xb

    .line 314
    .line 315
    invoke-direct {v8, v4, v5, v9}, Lhyv;-><init>(Ljava/lang/Object;Lmnz;I)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v3, v6, v8}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    goto :goto_1

    .line 326
    :cond_3
    invoke-static {v2}, Lgsc;->H(Ljava/lang/Iterable;)Lggp;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    new-instance v1, Lhyx;

    .line 331
    .line 332
    invoke-direct {v1, v7}, Lhyx;-><init>(I)V

    .line 333
    .line 334
    .line 335
    check-cast v3, Lhzv;

    .line 336
    .line 337
    iget-object v2, v3, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 338
    .line 339
    invoke-virtual {v0, v1, v2}, Lggp;->m(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    return-object v0

    .line 344
    :pswitch_3
    move-object/from16 v1, p1

    .line 345
    .line 346
    check-cast v1, Lhvj;

    .line 347
    .line 348
    iget-object v2, v0, Lhyq;->b:Ljava/lang/Object;

    .line 349
    .line 350
    check-cast v2, Lhvs;

    .line 351
    .line 352
    iget-object v4, v2, Lhvs;->c:Ljava/lang/String;

    .line 353
    .line 354
    sget v4, Liey;->a:I

    .line 355
    .line 356
    sget-object v4, Llwo;->a:Llwo;

    .line 357
    .line 358
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    .line 359
    .line 360
    .line 361
    move-result-object v4

    .line 362
    iget-object v5, v1, Lhvj;->d:Ljava/lang/String;

    .line 363
    .line 364
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 365
    .line 366
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 367
    .line 368
    .line 369
    move-result v6

    .line 370
    if-nez v6, :cond_4

    .line 371
    .line 372
    invoke-virtual {v4}, Lmns;->o()V

    .line 373
    .line 374
    .line 375
    :cond_4
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 376
    .line 377
    move-object v8, v6

    .line 378
    check-cast v8, Llwo;

    .line 379
    .line 380
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    .line 383
    iget v11, v8, Llwo;->b:I

    .line 384
    .line 385
    or-int/2addr v11, v10

    .line 386
    iput v11, v8, Llwo;->b:I

    .line 387
    .line 388
    iput-object v5, v8, Llwo;->c:Ljava/lang/String;

    .line 389
    .line 390
    iget-object v5, v1, Lhvj;->e:Ljava/lang/String;

    .line 391
    .line 392
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 393
    .line 394
    .line 395
    move-result v6

    .line 396
    if-nez v6, :cond_5

    .line 397
    .line 398
    invoke-virtual {v4}, Lmns;->o()V

    .line 399
    .line 400
    .line 401
    :cond_5
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 402
    .line 403
    move-object v8, v6

    .line 404
    check-cast v8, Llwo;

    .line 405
    .line 406
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 407
    .line 408
    .line 409
    iget v11, v8, Llwo;->b:I

    .line 410
    .line 411
    or-int/2addr v3, v11

    .line 412
    iput v3, v8, Llwo;->b:I

    .line 413
    .line 414
    iput-object v5, v8, Llwo;->e:Ljava/lang/String;

    .line 415
    .line 416
    iget v3, v1, Lhvj;->f:I

    .line 417
    .line 418
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 419
    .line 420
    .line 421
    move-result v5

    .line 422
    if-nez v5, :cond_6

    .line 423
    .line 424
    invoke-virtual {v4}, Lmns;->o()V

    .line 425
    .line 426
    .line 427
    :cond_6
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 428
    .line 429
    move-object v6, v5

    .line 430
    check-cast v6, Llwo;

    .line 431
    .line 432
    iget v8, v6, Llwo;->b:I

    .line 433
    .line 434
    or-int/2addr v7, v8

    .line 435
    iput v7, v6, Llwo;->b:I

    .line 436
    .line 437
    iput v3, v6, Llwo;->d:I

    .line 438
    .line 439
    iget-wide v6, v1, Lhvj;->s:J

    .line 440
    .line 441
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 442
    .line 443
    .line 444
    move-result v3

    .line 445
    if-nez v3, :cond_7

    .line 446
    .line 447
    invoke-virtual {v4}, Lmns;->o()V

    .line 448
    .line 449
    .line 450
    :cond_7
    iget-object v3, v4, Lmns;->b:Lmnz;

    .line 451
    .line 452
    move-object v5, v3

    .line 453
    check-cast v5, Llwo;

    .line 454
    .line 455
    iget v8, v5, Llwo;->b:I

    .line 456
    .line 457
    or-int/lit8 v8, v8, 0x40

    .line 458
    .line 459
    iput v8, v5, Llwo;->b:I

    .line 460
    .line 461
    iput-wide v6, v5, Llwo;->i:J

    .line 462
    .line 463
    iget-object v5, v1, Lhvj;->t:Ljava/lang/String;

    .line 464
    .line 465
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    if-nez v3, :cond_8

    .line 470
    .line 471
    invoke-virtual {v4}, Lmns;->o()V

    .line 472
    .line 473
    .line 474
    :cond_8
    iget-object v3, v0, Lhyq;->a:Ljava/lang/Object;

    .line 475
    .line 476
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 477
    .line 478
    check-cast v6, Llwo;

    .line 479
    .line 480
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 481
    .line 482
    .line 483
    iget v7, v6, Llwo;->b:I

    .line 484
    .line 485
    or-int/lit16 v7, v7, 0x80

    .line 486
    .line 487
    iput v7, v6, Llwo;->b:I

    .line 488
    .line 489
    iput-object v5, v6, Llwo;->j:Ljava/lang/String;

    .line 490
    .line 491
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    .line 492
    .line 493
    .line 494
    move-result-object v4

    .line 495
    check-cast v4, Llwo;

    .line 496
    .line 497
    sget-object v5, Llxg;->a:Llxg;

    .line 498
    .line 499
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 500
    .line 501
    .line 502
    move-result-object v5

    .line 503
    check-cast v3, Lkzi;

    .line 504
    .line 505
    invoke-virtual {v3}, Lkzi;->b()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    check-cast v3, Llxj;

    .line 510
    .line 511
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 512
    .line 513
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 514
    .line 515
    .line 516
    move-result v6

    .line 517
    if-nez v6, :cond_9

    .line 518
    .line 519
    invoke-virtual {v5}, Lmns;->o()V

    .line 520
    .line 521
    .line 522
    :cond_9
    iget-object v0, v0, Lhyq;->c:Ljava/lang/Object;

    .line 523
    .line 524
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 525
    .line 526
    check-cast v6, Llxg;

    .line 527
    .line 528
    invoke-virtual {v3}, Llxj;->a()I

    .line 529
    .line 530
    .line 531
    move-result v3

    .line 532
    iput v3, v6, Llxg;->c:I

    .line 533
    .line 534
    iget v3, v6, Llxg;->b:I

    .line 535
    .line 536
    or-int/2addr v3, v10

    .line 537
    iput v3, v6, Llxg;->b:I

    .line 538
    .line 539
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    check-cast v3, Llxg;

    .line 544
    .line 545
    check-cast v0, Lhzv;

    .line 546
    .line 547
    iget-object v5, v0, Lhzv;->b:Liet;

    .line 548
    .line 549
    invoke-interface {v5, v4, v3}, Liet;->j(Llwo;Llxg;)V

    .line 550
    .line 551
    .line 552
    iget-object v3, v1, Lhvj;->o:Lmoo;

    .line 553
    .line 554
    invoke-interface {v3}, Lmoo;->size()I

    .line 555
    .line 556
    .line 557
    move-result v3

    .line 558
    invoke-virtual {v0, v1, v9, v3}, Lhzv;->o(Lhvj;II)Lman;

    .line 559
    .line 560
    .line 561
    move-result-object v3

    .line 562
    new-instance v4, Lhyq;

    .line 563
    .line 564
    const/16 v5, 0x12

    .line 565
    .line 566
    invoke-direct {v4, v0, v2, v1, v5}, Lhyq;-><init>(Lhzv;Lhvs;Lhvj;I)V

    .line 567
    .line 568
    .line 569
    invoke-virtual {v0, v3, v4}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    return-object v0

    .line 574
    :pswitch_4
    move-object/from16 v1, p1

    .line 575
    .line 576
    check-cast v1, Lkzi;

    .line 577
    .line 578
    invoke-virtual {v1}, Lkzi;->e()Z

    .line 579
    .line 580
    .line 581
    move-result v2

    .line 582
    iget-object v3, v0, Lhyq;->c:Ljava/lang/Object;

    .line 583
    .line 584
    if-nez v2, :cond_a

    .line 585
    .line 586
    check-cast v3, Lhvs;

    .line 587
    .line 588
    iget-object v0, v3, Lhvs;->c:Ljava/lang/String;

    .line 589
    .line 590
    sget v0, Liey;->a:I

    .line 591
    .line 592
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    goto/16 :goto_2

    .line 601
    .line 602
    :cond_a
    iget-object v2, v0, Lhyq;->b:Ljava/lang/Object;

    .line 603
    .line 604
    move-object v4, v2

    .line 605
    check-cast v4, Lhvj;

    .line 606
    .line 607
    invoke-static {v4}, Lhjl;->p(Lhvj;)Z

    .line 608
    .line 609
    .line 610
    move-result v5

    .line 611
    if-eqz v5, :cond_c

    .line 612
    .line 613
    sget v5, Lltd;->b:I

    .line 614
    .line 615
    sget-object v5, Lltc;->a:Llta;

    .line 616
    .line 617
    invoke-interface {v5}, Llta;->c()Lltb;

    .line 618
    .line 619
    .line 620
    move-result-object v5

    .line 621
    iget-object v6, v4, Lhvj;->t:Ljava/lang/String;

    .line 622
    .line 623
    invoke-interface {v5, v6}, Lltb;->i(Ljava/lang/CharSequence;)V

    .line 624
    .line 625
    .line 626
    const-string v6, "|"

    .line 627
    .line 628
    invoke-interface {v5, v6}, Lltb;->i(Ljava/lang/CharSequence;)V

    .line 629
    .line 630
    .line 631
    move-object v7, v3

    .line 632
    check-cast v7, Lhvs;

    .line 633
    .line 634
    iget-object v7, v7, Lhvs;->e:Ljava/lang/String;

    .line 635
    .line 636
    invoke-interface {v5, v7}, Lltb;->i(Ljava/lang/CharSequence;)V

    .line 637
    .line 638
    .line 639
    invoke-interface {v5, v6}, Lltb;->i(Ljava/lang/CharSequence;)V

    .line 640
    .line 641
    .line 642
    iget-wide v6, v4, Lhvj;->s:J

    .line 643
    .line 644
    move-object v11, v5

    .line 645
    check-cast v11, Llsp;

    .line 646
    .line 647
    iget-object v12, v11, Llsp;->a:Ljava/nio/ByteBuffer;

    .line 648
    .line 649
    invoke-virtual {v12, v6, v7}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 650
    .line 651
    .line 652
    invoke-virtual {v11, v8}, Llsp;->d(I)V

    .line 653
    .line 654
    .line 655
    invoke-interface {v5}, Lltb;->n()Llsz;

    .line 656
    .line 657
    .line 658
    move-result-object v5

    .line 659
    invoke-virtual {v5}, Llsz;->toString()Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v5

    .line 663
    iget-object v4, v4, Lhvj;->d:Ljava/lang/String;

    .line 664
    .line 665
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v4

    .line 669
    const-string v5, "%s_%s"

    .line 670
    .line 671
    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    move-result-object v4

    .line 675
    check-cast v2, Lmnz;

    .line 676
    .line 677
    invoke-virtual {v2}, Lmnz;->toBuilder()Lmns;

    .line 678
    .line 679
    .line 680
    move-result-object v2

    .line 681
    iget-object v5, v2, Lmns;->b:Lmnz;

    .line 682
    .line 683
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 684
    .line 685
    .line 686
    move-result v5

    .line 687
    if-nez v5, :cond_b

    .line 688
    .line 689
    invoke-virtual {v2}, Lmns;->o()V

    .line 690
    .line 691
    .line 692
    :cond_b
    iget-object v5, v2, Lmns;->b:Lmnz;

    .line 693
    .line 694
    check-cast v5, Lhvj;

    .line 695
    .line 696
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 697
    .line 698
    .line 699
    iget v6, v5, Lhvj;->b:I

    .line 700
    .line 701
    const/high16 v7, 0x80000

    .line 702
    .line 703
    or-int/2addr v6, v7

    .line 704
    iput v6, v5, Lhvj;->b:I

    .line 705
    .line 706
    iput-object v4, v5, Lhvj;->w:Ljava/lang/String;

    .line 707
    .line 708
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 709
    .line 710
    .line 711
    move-result-object v2

    .line 712
    check-cast v2, Lhvj;

    .line 713
    .line 714
    :cond_c
    move-object v4, v3

    .line 715
    check-cast v4, Lmnz;

    .line 716
    .line 717
    invoke-virtual {v4}, Lmnz;->toBuilder()Lmns;

    .line 718
    .line 719
    .line 720
    move-result-object v4

    .line 721
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 722
    .line 723
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 724
    .line 725
    .line 726
    move-result v5

    .line 727
    if-nez v5, :cond_d

    .line 728
    .line 729
    invoke-virtual {v4}, Lmns;->o()V

    .line 730
    .line 731
    .line 732
    :cond_d
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 733
    .line 734
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 735
    .line 736
    check-cast v5, Lhvs;

    .line 737
    .line 738
    iget v6, v5, Lhvs;->b:I

    .line 739
    .line 740
    or-int/2addr v6, v8

    .line 741
    iput v6, v5, Lhvs;->b:I

    .line 742
    .line 743
    iput-boolean v9, v5, Lhvs;->f:Z

    .line 744
    .line 745
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    .line 746
    .line 747
    .line 748
    move-result-object v4

    .line 749
    check-cast v4, Lhvs;

    .line 750
    .line 751
    check-cast v0, Lhzv;

    .line 752
    .line 753
    iget-object v5, v0, Lhzv;->c:Lhzw;

    .line 754
    .line 755
    invoke-interface {v5, v4}, Lhzw;->g(Lhvs;)Lman;

    .line 756
    .line 757
    .line 758
    move-result-object v4

    .line 759
    new-instance v5, Lhyt;

    .line 760
    .line 761
    invoke-direct {v5, v2, v10}, Lhyt;-><init>(Ljava/lang/Object;I)V

    .line 762
    .line 763
    .line 764
    invoke-virtual {v0, v4, v5}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 765
    .line 766
    .line 767
    move-result-object v2

    .line 768
    new-instance v4, Lhyq;

    .line 769
    .line 770
    check-cast v3, Lhvs;

    .line 771
    .line 772
    const/16 v5, 0x10

    .line 773
    .line 774
    invoke-direct {v4, v0, v3, v1, v5}, Lhyq;-><init>(Lhzv;Lhvs;Ljava/lang/Object;I)V

    .line 775
    .line 776
    .line 777
    invoke-virtual {v0, v2, v4}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 778
    .line 779
    .line 780
    move-result-object v0

    .line 781
    :goto_2
    return-object v0

    .line 782
    :pswitch_5
    move-object/from16 v1, p1

    .line 783
    .line 784
    check-cast v1, Ljava/lang/Boolean;

    .line 785
    .line 786
    iget-object v1, v0, Lhyq;->c:Ljava/lang/Object;

    .line 787
    .line 788
    check-cast v1, Lmnz;

    .line 789
    .line 790
    invoke-virtual {v1}, Lmnz;->toBuilder()Lmns;

    .line 791
    .line 792
    .line 793
    move-result-object v2

    .line 794
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 795
    .line 796
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 797
    .line 798
    .line 799
    move-result v3

    .line 800
    if-nez v3, :cond_e

    .line 801
    .line 802
    invoke-virtual {v2}, Lmns;->o()V

    .line 803
    .line 804
    .line 805
    :cond_e
    iget-object v3, v0, Lhyq;->b:Ljava/lang/Object;

    .line 806
    .line 807
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 808
    .line 809
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 810
    .line 811
    check-cast v4, Lhvs;

    .line 812
    .line 813
    iget v5, v4, Lhvs;->b:I

    .line 814
    .line 815
    or-int/2addr v5, v8

    .line 816
    iput v5, v4, Lhvs;->b:I

    .line 817
    .line 818
    iput-boolean v9, v4, Lhvs;->f:Z

    .line 819
    .line 820
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 821
    .line 822
    .line 823
    move-result-object v2

    .line 824
    check-cast v2, Lhvs;

    .line 825
    .line 826
    check-cast v0, Lhzv;

    .line 827
    .line 828
    iget-object v4, v0, Lhzv;->c:Lhzw;

    .line 829
    .line 830
    invoke-interface {v4, v2}, Lhzw;->g(Lhvs;)Lman;

    .line 831
    .line 832
    .line 833
    move-result-object v2

    .line 834
    new-instance v4, Lhyq;

    .line 835
    .line 836
    check-cast v3, Lmnz;

    .line 837
    .line 838
    const/16 v5, 0xc

    .line 839
    .line 840
    invoke-direct {v4, v0, v3, v1, v5}, Lhyq;-><init>(Lhzv;Lmnz;Lmnz;I)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v0, v2, v4}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 844
    .line 845
    .line 846
    move-result-object v0

    .line 847
    return-object v0

    .line 848
    :pswitch_6
    move-object/from16 v1, p1

    .line 849
    .line 850
    check-cast v1, Lhvt;

    .line 851
    .line 852
    if-nez v1, :cond_f

    .line 853
    .line 854
    sget-object v1, Lhvt;->a:Lhvt;

    .line 855
    .line 856
    :cond_f
    iget-boolean v1, v1, Lhvt;->b:Z

    .line 857
    .line 858
    if-eqz v1, :cond_10

    .line 859
    .line 860
    const/4 v0, 0x0

    .line 861
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 862
    .line 863
    .line 864
    move-result-object v0

    .line 865
    return-object v0

    .line 866
    :cond_10
    iget-object v1, v0, Lhyq;->b:Ljava/lang/Object;

    .line 867
    .line 868
    iget-object v2, v0, Lhyq;->c:Ljava/lang/Object;

    .line 869
    .line 870
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 871
    .line 872
    check-cast v2, Lhvs;

    .line 873
    .line 874
    iget-object v3, v2, Lhvs;->c:Ljava/lang/String;

    .line 875
    .line 876
    iget-object v2, v2, Lhvs;->d:Ljava/lang/String;

    .line 877
    .line 878
    sget v2, Liey;->a:I

    .line 879
    .line 880
    check-cast v0, Lhzv;

    .line 881
    .line 882
    iget-object v0, v0, Lhzv;->b:Liet;

    .line 883
    .line 884
    check-cast v1, Lhvj;

    .line 885
    .line 886
    const/16 v2, 0x41f

    .line 887
    .line 888
    invoke-static {v2, v0, v1}, Lhzv;->A(ILiet;Lhvj;)V

    .line 889
    .line 890
    .line 891
    new-instance v0, Lhxy;

    .line 892
    .line 893
    invoke-direct {v0}, Lhxy;-><init>()V

    .line 894
    .line 895
    .line 896
    throw v0

    .line 897
    :pswitch_7
    move-object/from16 v1, p1

    .line 898
    .line 899
    check-cast v1, Lhvj;

    .line 900
    .line 901
    iget-object v2, v0, Lhyq;->b:Ljava/lang/Object;

    .line 902
    .line 903
    if-eqz v1, :cond_11

    .line 904
    .line 905
    check-cast v2, Lhvj;

    .line 906
    .line 907
    invoke-static {v2, v1}, Lhzv;->a(Lhvj;Lhvj;)Lkzi;

    .line 908
    .line 909
    .line 910
    move-result-object v0

    .line 911
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 912
    .line 913
    .line 914
    move-result-object v0

    .line 915
    goto :goto_3

    .line 916
    :cond_11
    iget-object v1, v0, Lhyq;->c:Ljava/lang/Object;

    .line 917
    .line 918
    check-cast v1, Lmnz;

    .line 919
    .line 920
    invoke-virtual {v1}, Lmnz;->toBuilder()Lmns;

    .line 921
    .line 922
    .line 923
    move-result-object v1

    .line 924
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 925
    .line 926
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 927
    .line 928
    .line 929
    move-result v3

    .line 930
    if-nez v3, :cond_12

    .line 931
    .line 932
    invoke-virtual {v1}, Lmns;->o()V

    .line 933
    .line 934
    .line 935
    :cond_12
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 936
    .line 937
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 938
    .line 939
    check-cast v3, Lhvs;

    .line 940
    .line 941
    iget v4, v3, Lhvs;->b:I

    .line 942
    .line 943
    or-int/2addr v4, v8

    .line 944
    iput v4, v3, Lhvs;->b:I

    .line 945
    .line 946
    iput-boolean v10, v3, Lhvs;->f:Z

    .line 947
    .line 948
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 949
    .line 950
    .line 951
    move-result-object v1

    .line 952
    check-cast v1, Lhvs;

    .line 953
    .line 954
    check-cast v0, Lhzv;

    .line 955
    .line 956
    iget-object v3, v0, Lhzv;->c:Lhzw;

    .line 957
    .line 958
    invoke-interface {v3, v1}, Lhzw;->g(Lhvs;)Lman;

    .line 959
    .line 960
    .line 961
    move-result-object v1

    .line 962
    new-instance v3, Lhyt;

    .line 963
    .line 964
    const/4 v4, 0x3

    .line 965
    invoke-direct {v3, v2, v4}, Lhyt;-><init>(Ljava/lang/Object;I)V

    .line 966
    .line 967
    .line 968
    invoke-virtual {v0, v1, v3}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 969
    .line 970
    .line 971
    move-result-object v0

    .line 972
    :goto_3
    return-object v0

    .line 973
    :pswitch_8
    move-object/from16 v1, p1

    .line 974
    .line 975
    check-cast v1, Ljava/lang/Void;

    .line 976
    .line 977
    iget-object v1, v0, Lhyq;->a:Ljava/lang/Object;

    .line 978
    .line 979
    check-cast v1, Lhzv;

    .line 980
    .line 981
    iget-object v2, v1, Lhzv;->c:Lhzw;

    .line 982
    .line 983
    iget-object v3, v0, Lhyq;->c:Ljava/lang/Object;

    .line 984
    .line 985
    check-cast v3, Lhvs;

    .line 986
    .line 987
    invoke-interface {v2, v3}, Lhzw;->g(Lhvs;)Lman;

    .line 988
    .line 989
    .line 990
    move-result-object v2

    .line 991
    invoke-static {v2}, Lihe;->d(Lman;)Lihe;

    .line 992
    .line 993
    .line 994
    move-result-object v2

    .line 995
    new-instance v4, Lhzr;

    .line 996
    .line 997
    invoke-direct {v4, v9}, Lhzr;-><init>(I)V

    .line 998
    .line 999
    .line 1000
    iget-object v5, v1, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 1001
    .line 1002
    invoke-virtual {v2, v4, v5}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v2

    .line 1006
    iget-object v0, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1007
    .line 1008
    new-instance v4, Lhzq;

    .line 1009
    .line 1010
    check-cast v0, Lhvj;

    .line 1011
    .line 1012
    invoke-direct {v4, v1, v3, v0, v7}, Lhzq;-><init>(Lhzv;Lhvs;Lhvj;I)V

    .line 1013
    .line 1014
    .line 1015
    iget-object v0, v1, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 1016
    .line 1017
    invoke-virtual {v2, v4, v0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v0

    .line 1021
    new-instance v4, Lhyq;

    .line 1022
    .line 1023
    invoke-direct {v4, v1, v3, v2, v10}, Lhyq;-><init>(Lhzv;Lhvs;Ljava/lang/Object;I)V

    .line 1024
    .line 1025
    .line 1026
    iget-object v1, v1, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 1027
    .line 1028
    invoke-virtual {v0, v4, v1}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v0

    .line 1032
    return-object v0

    .line 1033
    :pswitch_9
    move-object/from16 v1, p1

    .line 1034
    .line 1035
    check-cast v1, Lhvj;

    .line 1036
    .line 1037
    iget-object v2, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1038
    .line 1039
    if-eqz v1, :cond_14

    .line 1040
    .line 1041
    iget v1, v1, Lhvj;->f:I

    .line 1042
    .line 1043
    move-object v3, v2

    .line 1044
    check-cast v3, Lmns;

    .line 1045
    .line 1046
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 1047
    .line 1048
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 1049
    .line 1050
    .line 1051
    move-result v4

    .line 1052
    if-nez v4, :cond_13

    .line 1053
    .line 1054
    invoke-virtual {v3}, Lmns;->o()V

    .line 1055
    .line 1056
    .line 1057
    :cond_13
    iget-object v3, v3, Lmns;->b:Lmnz;

    .line 1058
    .line 1059
    check-cast v3, Llwo;

    .line 1060
    .line 1061
    sget-object v4, Llwo;->a:Llwo;

    .line 1062
    .line 1063
    iget v4, v3, Llwo;->b:I

    .line 1064
    .line 1065
    or-int/2addr v4, v7

    .line 1066
    iput v4, v3, Llwo;->b:I

    .line 1067
    .line 1068
    iput v1, v3, Llwo;->d:I

    .line 1069
    .line 1070
    :cond_14
    iget-object v1, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1071
    .line 1072
    iget-object v0, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1073
    .line 1074
    check-cast v1, Lhuu;

    .line 1075
    .line 1076
    iget-object v3, v1, Lhuu;->a:Lhut;

    .line 1077
    .line 1078
    iget v3, v3, Lhut;->aF:I

    .line 1079
    .line 1080
    invoke-static {v3}, Llre;->q(I)I

    .line 1081
    .line 1082
    .line 1083
    move-result v3

    .line 1084
    check-cast v2, Lmns;

    .line 1085
    .line 1086
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v2

    .line 1090
    check-cast v2, Llwo;

    .line 1091
    .line 1092
    iget v1, v1, Lhuu;->b:I

    .line 1093
    .line 1094
    add-int/lit8 v1, v1, -0x1

    .line 1095
    .line 1096
    check-cast v0, Lhzv;

    .line 1097
    .line 1098
    iget-object v0, v0, Lhzv;->b:Liet;

    .line 1099
    .line 1100
    invoke-static {v1}, Llre;->s(I)I

    .line 1101
    .line 1102
    .line 1103
    move-result v1

    .line 1104
    invoke-interface {v0, v3, v2, v1}, Liet;->q(ILlwo;I)V

    .line 1105
    .line 1106
    .line 1107
    sget-object v0, Lmai;->a:Lman;

    .line 1108
    .line 1109
    return-object v0

    .line 1110
    :pswitch_a
    move-object/from16 v1, p1

    .line 1111
    .line 1112
    check-cast v1, Lhvj;

    .line 1113
    .line 1114
    iget-object v1, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1115
    .line 1116
    check-cast v1, Lhzv;

    .line 1117
    .line 1118
    iget-object v1, v1, Lhzv;->c:Lhzw;

    .line 1119
    .line 1120
    iget-object v2, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1121
    .line 1122
    iget-object v0, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1123
    .line 1124
    check-cast v0, Lhvs;

    .line 1125
    .line 1126
    check-cast v2, Lhvj;

    .line 1127
    .line 1128
    invoke-interface {v1, v0, v2}, Lhzw;->l(Lhvs;Lhvj;)Lman;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v0

    .line 1132
    return-object v0

    .line 1133
    :pswitch_b
    move-object/from16 v1, p1

    .line 1134
    .line 1135
    check-cast v1, Lhvj;

    .line 1136
    .line 1137
    iget-object v2, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1138
    .line 1139
    iget-object v3, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1140
    .line 1141
    sget-object v5, Lmai;->a:Lman;

    .line 1142
    .line 1143
    if-eqz v1, :cond_17

    .line 1144
    .line 1145
    iget v6, v1, Lhvj;->r:I

    .line 1146
    .line 1147
    invoke-static {v6}, Lgsc;->m(I)I

    .line 1148
    .line 1149
    .line 1150
    move-result v6

    .line 1151
    if-nez v6, :cond_15

    .line 1152
    .line 1153
    goto :goto_4

    .line 1154
    :cond_15
    if-eq v6, v10, :cond_16

    .line 1155
    .line 1156
    move-object v6, v3

    .line 1157
    check-cast v6, Lhzv;

    .line 1158
    .line 1159
    iget-object v7, v6, Lhzv;->g:Lkzi;

    .line 1160
    .line 1161
    invoke-virtual {v7}, Lkzi;->e()Z

    .line 1162
    .line 1163
    .line 1164
    move-result v7

    .line 1165
    if-eqz v7, :cond_16

    .line 1166
    .line 1167
    iget-object v5, v6, Lhzv;->g:Lkzi;

    .line 1168
    .line 1169
    invoke-virtual {v5}, Lkzi;->b()Ljava/lang/Object;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v5

    .line 1173
    check-cast v5, Llab;

    .line 1174
    .line 1175
    invoke-interface {v5}, Llab;->a()Ljava/lang/Object;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v5

    .line 1179
    check-cast v5, Lihm;

    .line 1180
    .line 1181
    invoke-interface {v5}, Lihm;->a()Lman;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v5

    .line 1185
    :cond_16
    :goto_4
    move-object v11, v5

    .line 1186
    iget-object v0, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1187
    .line 1188
    new-instance v12, Lhza;

    .line 1189
    .line 1190
    move-object v7, v0

    .line 1191
    check-cast v7, Lhvs;

    .line 1192
    .line 1193
    move-object v0, v3

    .line 1194
    check-cast v0, Lhzv;

    .line 1195
    .line 1196
    move-object v8, v2

    .line 1197
    check-cast v8, Lhvs;

    .line 1198
    .line 1199
    const/4 v10, 0x0

    .line 1200
    move-object v5, v12

    .line 1201
    move-object v6, v0

    .line 1202
    move-object v9, v1

    .line 1203
    invoke-direct/range {v5 .. v10}, Lhza;-><init>(Lhzv;Lhvs;Lhvs;Lhvj;I)V

    .line 1204
    .line 1205
    .line 1206
    invoke-virtual {v0, v11, v12}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v5

    .line 1210
    :cond_17
    new-instance v0, Lhyq;

    .line 1211
    .line 1212
    check-cast v3, Lhzv;

    .line 1213
    .line 1214
    check-cast v2, Lhvs;

    .line 1215
    .line 1216
    invoke-direct {v0, v3, v2, v1, v4}, Lhyq;-><init>(Lhzv;Lhvs;Lhvj;I)V

    .line 1217
    .line 1218
    .line 1219
    invoke-virtual {v3, v5, v0}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v0

    .line 1223
    return-object v0

    .line 1224
    :pswitch_c
    move-object/from16 v1, p1

    .line 1225
    .line 1226
    check-cast v1, Ligc;

    .line 1227
    .line 1228
    iget-object v2, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1229
    .line 1230
    check-cast v2, Lhvh;

    .line 1231
    .line 1232
    iget-object v3, v2, Lhvh;->c:Ljava/lang/String;

    .line 1233
    .line 1234
    iget-object v3, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1235
    .line 1236
    check-cast v3, Lhvj;

    .line 1237
    .line 1238
    iget-object v4, v3, Lhvj;->d:Ljava/lang/String;

    .line 1239
    .line 1240
    sget v4, Liey;->a:I

    .line 1241
    .line 1242
    iget v1, v1, Ligc;->a:I

    .line 1243
    .line 1244
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1245
    .line 1246
    check-cast v0, Lhzv;

    .line 1247
    .line 1248
    iget-object v0, v0, Lhzv;->b:Liet;

    .line 1249
    .line 1250
    invoke-static {v0, v3, v2, v1}, Lhzv;->B(Liet;Lhvj;Lhvh;I)V

    .line 1251
    .line 1252
    .line 1253
    sget-object v0, Lmai;->a:Lman;

    .line 1254
    .line 1255
    return-object v0

    .line 1256
    :pswitch_d
    move-object/from16 v1, p1

    .line 1257
    .line 1258
    check-cast v1, Lhvy;

    .line 1259
    .line 1260
    iget-object v2, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1261
    .line 1262
    iget-object v3, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1263
    .line 1264
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1265
    .line 1266
    check-cast v0, Lhzv;

    .line 1267
    .line 1268
    check-cast v3, Lhvh;

    .line 1269
    .line 1270
    check-cast v2, Lhvj;

    .line 1271
    .line 1272
    invoke-virtual {v0, v1, v3, v2}, Lhzv;->f(Lhvy;Lhvh;Lhvj;)Lman;

    .line 1273
    .line 1274
    .line 1275
    move-result-object v0

    .line 1276
    return-object v0

    .line 1277
    :pswitch_e
    move-object/from16 v1, p1

    .line 1278
    .line 1279
    check-cast v1, Ljava/lang/Void;

    .line 1280
    .line 1281
    iget-object v1, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1282
    .line 1283
    move-object v2, v1

    .line 1284
    check-cast v2, Lmnz;

    .line 1285
    .line 1286
    invoke-virtual {v2}, Lmnz;->toBuilder()Lmns;

    .line 1287
    .line 1288
    .line 1289
    move-result-object v2

    .line 1290
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 1291
    .line 1292
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 1293
    .line 1294
    .line 1295
    move-result v3

    .line 1296
    if-nez v3, :cond_18

    .line 1297
    .line 1298
    invoke-virtual {v2}, Lmns;->o()V

    .line 1299
    .line 1300
    .line 1301
    :cond_18
    iget-object v3, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1302
    .line 1303
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1304
    .line 1305
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 1306
    .line 1307
    check-cast v4, Lhvs;

    .line 1308
    .line 1309
    iget v5, v4, Lhvs;->b:I

    .line 1310
    .line 1311
    or-int/2addr v5, v8

    .line 1312
    iput v5, v4, Lhvs;->b:I

    .line 1313
    .line 1314
    iput-boolean v10, v4, Lhvs;->f:Z

    .line 1315
    .line 1316
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v2

    .line 1320
    move-object v6, v2

    .line 1321
    check-cast v6, Lhvs;

    .line 1322
    .line 1323
    check-cast v0, Lhzv;

    .line 1324
    .line 1325
    iget-object v2, v0, Lhzv;->c:Lhzw;

    .line 1326
    .line 1327
    invoke-interface {v2, v6}, Lhzw;->g(Lhvs;)Lman;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v2

    .line 1331
    new-instance v10, Lhza;

    .line 1332
    .line 1333
    move-object v8, v3

    .line 1334
    check-cast v8, Lhvj;

    .line 1335
    .line 1336
    move-object v7, v1

    .line 1337
    check-cast v7, Lhvs;

    .line 1338
    .line 1339
    const/16 v9, 0xb

    .line 1340
    .line 1341
    move-object v4, v10

    .line 1342
    move-object v5, v0

    .line 1343
    invoke-direct/range {v4 .. v9}, Lhza;-><init>(Lhzv;Lhvs;Lhvs;Lhvj;I)V

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v0, v2, v10}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v0

    .line 1350
    return-object v0

    .line 1351
    :pswitch_f
    move-object/from16 v1, p1

    .line 1352
    .line 1353
    check-cast v1, Llgy;

    .line 1354
    .line 1355
    iget-object v2, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1356
    .line 1357
    iget-object v3, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1358
    .line 1359
    iget-object v0, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1360
    .line 1361
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v2

    .line 1365
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1366
    .line 1367
    .line 1368
    move-result v4

    .line 1369
    if-eqz v4, :cond_1a

    .line 1370
    .line 1371
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v4

    .line 1375
    check-cast v4, Lhvh;

    .line 1376
    .line 1377
    :try_start_0
    move-object v5, v3

    .line 1378
    check-cast v5, Llgy;

    .line 1379
    .line 1380
    invoke-virtual {v5, v4}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v5

    .line 1384
    check-cast v5, Landroid/net/Uri;

    .line 1385
    .line 1386
    invoke-static {v5}, Lhgz;->at(Ljava/lang/Object;)V

    .line 1387
    .line 1388
    .line 1389
    invoke-virtual {v1, v4}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v4

    .line 1393
    check-cast v4, Landroid/net/Uri;

    .line 1394
    .line 1395
    invoke-static {v4}, Lhgz;->at(Ljava/lang/Object;)V

    .line 1396
    .line 1397
    .line 1398
    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v6

    .line 1402
    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 1403
    .line 1404
    .line 1405
    move-result-object v7

    .line 1406
    const-string v8, "/"

    .line 1407
    .line 1408
    invoke-virtual {v7, v8}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 1409
    .line 1410
    .line 1411
    move-result v7

    .line 1412
    invoke-virtual {v6, v9, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1413
    .line 1414
    .line 1415
    move-result-object v6

    .line 1416
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v6

    .line 1420
    move-object v7, v0

    .line 1421
    check-cast v7, Lhzv;

    .line 1422
    .line 1423
    iget-object v7, v7, Lhzv;->j:Lnzn;

    .line 1424
    .line 1425
    invoke-virtual {v7, v6}, Lnzn;->o(Landroid/net/Uri;)Z

    .line 1426
    .line 1427
    .line 1428
    move-result v7

    .line 1429
    if-nez v7, :cond_19

    .line 1430
    .line 1431
    move-object v7, v0

    .line 1432
    check-cast v7, Lhzv;

    .line 1433
    .line 1434
    iget-object v7, v7, Lhzv;->j:Lnzn;

    .line 1435
    .line 1436
    invoke-virtual {v7, v6}, Lnzn;->k(Landroid/net/Uri;)V

    .line 1437
    .line 1438
    .line 1439
    :cond_19
    move-object v6, v0

    .line 1440
    check-cast v6, Lhzv;

    .line 1441
    .line 1442
    iget-object v6, v6, Lhzv;->a:Landroid/content/Context;

    .line 1443
    .line 1444
    invoke-static {v6, v5, v4}, Ligo;->b(Landroid/content/Context;Landroid/net/Uri;Landroid/net/Uri;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1445
    .line 1446
    .line 1447
    goto :goto_5

    .line 1448
    :catch_0
    move-exception v0

    .line 1449
    invoke-static {}, Lhuu;->a()Lkob;

    .line 1450
    .line 1451
    .line 1452
    move-result-object v1

    .line 1453
    sget-object v2, Lhut;->O:Lhut;

    .line 1454
    .line 1455
    iput-object v2, v1, Lkob;->d:Ljava/lang/Object;

    .line 1456
    .line 1457
    const-string v2, "Unable to create symlink"

    .line 1458
    .line 1459
    iput-object v2, v1, Lkob;->c:Ljava/lang/Object;

    .line 1460
    .line 1461
    iput-object v0, v1, Lkob;->b:Ljava/lang/Object;

    .line 1462
    .line 1463
    invoke-virtual {v1}, Lkob;->a()Lhuu;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v0

    .line 1467
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v0

    .line 1471
    goto :goto_6

    .line 1472
    :cond_1a
    sget-object v0, Lmai;->a:Lman;

    .line 1473
    .line 1474
    :goto_6
    return-object v0

    .line 1475
    :pswitch_10
    move-object/from16 v1, p1

    .line 1476
    .line 1477
    check-cast v1, Ljava/lang/Exception;

    .line 1478
    .line 1479
    iget-object v3, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1480
    .line 1481
    check-cast v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 1482
    .line 1483
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 1484
    .line 1485
    .line 1486
    move-result-object v3

    .line 1487
    check-cast v3, Lhvj;

    .line 1488
    .line 1489
    if-nez v3, :cond_1b

    .line 1490
    .line 1491
    sget-object v3, Lhvj;->a:Lhvj;

    .line 1492
    .line 1493
    :cond_1b
    iget-object v4, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1494
    .line 1495
    iget-object v0, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1496
    .line 1497
    instance-of v5, v1, Lhuu;

    .line 1498
    .line 1499
    sget-object v7, Lmai;->a:Lman;

    .line 1500
    .line 1501
    if-eqz v5, :cond_1c

    .line 1502
    .line 1503
    move-object v13, v1

    .line 1504
    check-cast v13, Lhuu;

    .line 1505
    .line 1506
    iget-object v5, v13, Lhuu;->a:Lhut;

    .line 1507
    .line 1508
    sget v5, Liey;->a:I

    .line 1509
    .line 1510
    new-instance v5, Lhza;

    .line 1511
    .line 1512
    move-object v6, v0

    .line 1513
    check-cast v6, Lhzv;

    .line 1514
    .line 1515
    move-object v12, v4

    .line 1516
    check-cast v12, Lhvs;

    .line 1517
    .line 1518
    const/4 v15, 0x3

    .line 1519
    move-object v10, v5

    .line 1520
    move-object v11, v6

    .line 1521
    move-object v14, v3

    .line 1522
    invoke-direct/range {v10 .. v15}, Lhza;-><init>(Lhzv;Lhvs;Lhuu;Lhvj;I)V

    .line 1523
    .line 1524
    .line 1525
    invoke-virtual {v6, v7, v5}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 1526
    .line 1527
    .line 1528
    move-result-object v7

    .line 1529
    goto :goto_9

    .line 1530
    :cond_1c
    instance-of v5, v1, Lhuj;

    .line 1531
    .line 1532
    if-eqz v5, :cond_1e

    .line 1533
    .line 1534
    sget v5, Liey;->a:I

    .line 1535
    .line 1536
    move-object v5, v1

    .line 1537
    check-cast v5, Lhuj;

    .line 1538
    .line 1539
    iget-object v5, v5, Lhuj;->a:Llgq;

    .line 1540
    .line 1541
    move-object v8, v5

    .line 1542
    check-cast v8, Llmc;

    .line 1543
    .line 1544
    iget v8, v8, Llmc;->c:I

    .line 1545
    .line 1546
    :goto_7
    if-ge v9, v8, :cond_1e

    .line 1547
    .line 1548
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1549
    .line 1550
    .line 1551
    move-result-object v10

    .line 1552
    check-cast v10, Ljava/lang/Throwable;

    .line 1553
    .line 1554
    instance-of v11, v10, Lhuu;

    .line 1555
    .line 1556
    if-nez v11, :cond_1d

    .line 1557
    .line 1558
    const-string v10, "%s: Expecting DownloadException\'s in AggregateException"

    .line 1559
    .line 1560
    invoke-static {v10, v6}, Liey;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1561
    .line 1562
    .line 1563
    move-object/from16 p1, v3

    .line 1564
    .line 1565
    goto :goto_8

    .line 1566
    :cond_1d
    move-object v13, v10

    .line 1567
    check-cast v13, Lhuu;

    .line 1568
    .line 1569
    new-instance v15, Lhza;

    .line 1570
    .line 1571
    move-object v14, v0

    .line 1572
    check-cast v14, Lhzv;

    .line 1573
    .line 1574
    move-object v12, v4

    .line 1575
    check-cast v12, Lhvs;

    .line 1576
    .line 1577
    const/16 v16, 0x4

    .line 1578
    .line 1579
    move-object v10, v15

    .line 1580
    move-object v11, v14

    .line 1581
    move-object v2, v14

    .line 1582
    move-object v14, v3

    .line 1583
    move-object/from16 p1, v3

    .line 1584
    .line 1585
    move-object v3, v15

    .line 1586
    move/from16 v15, v16

    .line 1587
    .line 1588
    invoke-direct/range {v10 .. v15}, Lhza;-><init>(Lhzv;Lhvs;Lhuu;Lhvj;I)V

    .line 1589
    .line 1590
    .line 1591
    invoke-virtual {v2, v7, v3}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 1592
    .line 1593
    .line 1594
    move-result-object v7

    .line 1595
    :goto_8
    add-int/lit8 v9, v9, 0x1

    .line 1596
    .line 1597
    move-object/from16 v3, p1

    .line 1598
    .line 1599
    const/4 v2, 0x6

    .line 1600
    goto :goto_7

    .line 1601
    :cond_1e
    :goto_9
    new-instance v2, Lhyt;

    .line 1602
    .line 1603
    const/4 v3, 0x6

    .line 1604
    invoke-direct {v2, v1, v3}, Lhyt;-><init>(Ljava/lang/Object;I)V

    .line 1605
    .line 1606
    .line 1607
    check-cast v0, Lhzv;

    .line 1608
    .line 1609
    invoke-virtual {v0, v7, v2}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v0

    .line 1613
    return-object v0

    .line 1614
    :pswitch_11
    move-object/from16 v1, p1

    .line 1615
    .line 1616
    check-cast v1, Ljava/lang/Void;

    .line 1617
    .line 1618
    iget-object v1, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1619
    .line 1620
    check-cast v1, Lhzv;

    .line 1621
    .line 1622
    iget-object v2, v1, Lhzv;->g:Lkzi;

    .line 1623
    .line 1624
    invoke-virtual {v2}, Lkzi;->e()Z

    .line 1625
    .line 1626
    .line 1627
    move-result v2

    .line 1628
    if-eqz v2, :cond_20

    .line 1629
    .line 1630
    iget-object v2, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1631
    .line 1632
    check-cast v2, Lhvj;

    .line 1633
    .line 1634
    iget v3, v2, Lhvj;->r:I

    .line 1635
    .line 1636
    invoke-static {v3}, Lgsc;->m(I)I

    .line 1637
    .line 1638
    .line 1639
    move-result v3

    .line 1640
    if-nez v3, :cond_1f

    .line 1641
    .line 1642
    goto :goto_a

    .line 1643
    :cond_1f
    if-eq v3, v10, :cond_20

    .line 1644
    .line 1645
    iget-object v0, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1646
    .line 1647
    iget-object v1, v1, Lhzv;->g:Lkzi;

    .line 1648
    .line 1649
    invoke-virtual {v1}, Lkzi;->b()Ljava/lang/Object;

    .line 1650
    .line 1651
    .line 1652
    move-result-object v1

    .line 1653
    check-cast v1, Llab;

    .line 1654
    .line 1655
    invoke-interface {v1}, Llab;->a()Ljava/lang/Object;

    .line 1656
    .line 1657
    .line 1658
    move-result-object v1

    .line 1659
    check-cast v1, Lihm;

    .line 1660
    .line 1661
    iget v2, v2, Lhvj;->r:I

    .line 1662
    .line 1663
    check-cast v0, Lhvs;

    .line 1664
    .line 1665
    iget-object v0, v0, Lhvs;->c:Ljava/lang/String;

    .line 1666
    .line 1667
    invoke-interface {v1}, Lihm;->b()Lman;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v0

    .line 1671
    goto :goto_b

    .line 1672
    :cond_20
    :goto_a
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v0

    .line 1676
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 1677
    .line 1678
    .line 1679
    move-result-object v0

    .line 1680
    :goto_b
    return-object v0

    .line 1681
    :pswitch_12
    move-object/from16 v1, p1

    .line 1682
    .line 1683
    check-cast v1, Ljava/lang/Boolean;

    .line 1684
    .line 1685
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1686
    .line 1687
    .line 1688
    move-result v1

    .line 1689
    if-nez v1, :cond_21

    .line 1690
    .line 1691
    iget-object v1, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1692
    .line 1693
    iget-object v0, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1694
    .line 1695
    check-cast v0, Lhzv;

    .line 1696
    .line 1697
    iget-object v0, v0, Lhzv;->b:Liet;

    .line 1698
    .line 1699
    invoke-interface {v0, v5}, Liet;->k(I)V

    .line 1700
    .line 1701
    .line 1702
    new-instance v0, Ljava/io/IOException;

    .line 1703
    .line 1704
    check-cast v1, Lhvs;

    .line 1705
    .line 1706
    iget-object v1, v1, Lhvs;->c:Ljava/lang/String;

    .line 1707
    .line 1708
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1709
    .line 1710
    .line 1711
    move-result-object v1

    .line 1712
    const-string v2, "Failed to write updated group: "

    .line 1713
    .line 1714
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1715
    .line 1716
    .line 1717
    move-result-object v1

    .line 1718
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1719
    .line 1720
    .line 1721
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 1722
    .line 1723
    .line 1724
    move-result-object v0

    .line 1725
    goto :goto_c

    .line 1726
    :cond_21
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1727
    .line 1728
    :goto_c
    return-object v0

    .line 1729
    :pswitch_13
    move-object/from16 v1, p1

    .line 1730
    .line 1731
    check-cast v1, Ljava/lang/Boolean;

    .line 1732
    .line 1733
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1734
    .line 1735
    .line 1736
    move-result v1

    .line 1737
    if-nez v1, :cond_22

    .line 1738
    .line 1739
    iget-object v1, v0, Lhyq;->c:Ljava/lang/Object;

    .line 1740
    .line 1741
    iget-object v2, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1742
    .line 1743
    iget-object v0, v0, Lhyq;->a:Ljava/lang/Object;

    .line 1744
    .line 1745
    check-cast v2, Lhvh;

    .line 1746
    .line 1747
    iget-object v3, v2, Lhvh;->c:Ljava/lang/String;

    .line 1748
    .line 1749
    check-cast v1, Lhvj;

    .line 1750
    .line 1751
    iget-object v4, v1, Lhvj;->d:Ljava/lang/String;

    .line 1752
    .line 1753
    filled-new-array {v6, v3, v4}, [Ljava/lang/Object;

    .line 1754
    .line 1755
    .line 1756
    move-result-object v3

    .line 1757
    const-string v4, "%s: Failed to set new state for file %s, filegroup %s"

    .line 1758
    .line 1759
    invoke-static {v4, v3}, Liey;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1760
    .line 1761
    .line 1762
    check-cast v0, Lhzv;

    .line 1763
    .line 1764
    iget-object v0, v0, Lhzv;->b:Liet;

    .line 1765
    .line 1766
    const/16 v3, 0xe

    .line 1767
    .line 1768
    invoke-static {v0, v1, v2, v3}, Lhzv;->B(Liet;Lhvj;Lhvh;I)V

    .line 1769
    .line 1770
    .line 1771
    :cond_22
    sget-object v0, Lmai;->a:Lman;

    .line 1772
    .line 1773
    return-object v0

    .line 1774
    :cond_23
    iget-object v0, v0, Lhyq;->b:Ljava/lang/Object;

    .line 1775
    .line 1776
    move-object v1, v3

    .line 1777
    check-cast v1, Lhzv;

    .line 1778
    .line 1779
    iget-object v4, v1, Lhzv;->c:Lhzw;

    .line 1780
    .line 1781
    check-cast v0, Lhvj;

    .line 1782
    .line 1783
    invoke-interface {v4, v0}, Lhzw;->a(Lhvj;)Lman;

    .line 1784
    .line 1785
    .line 1786
    move-result-object v0

    .line 1787
    new-instance v4, Lhyv;

    .line 1788
    .line 1789
    check-cast v2, Lmnz;

    .line 1790
    .line 1791
    invoke-direct {v4, v3, v2, v10}, Lhyv;-><init>(Ljava/lang/Object;Lmnz;I)V

    .line 1792
    .line 1793
    .line 1794
    invoke-virtual {v1, v0, v4}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 1795
    .line 1796
    .line 1797
    move-result-object v0

    .line 1798
    :goto_d
    return-object v0

    .line 1799
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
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
