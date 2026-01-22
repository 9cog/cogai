.class final Lmdu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lobe;


# instance fields
.field final synthetic a:Lobe;

.field final synthetic b:Lmdv;


# direct methods
.method public constructor <init>(Lmdv;Lobe;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lmdu;->a:Lobe;

    .line 2
    .line 3
    iput-object p1, p0, Lmdu;->b:Lmdv;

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
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lmdu;->b:Lmdv;

    .line 2
    .line 3
    iget-object v0, v0, Lmdv;->c:Lmei;

    .line 4
    .line 5
    iget-object v0, v0, Lmei;->j:Liht;

    .line 6
    .line 7
    const-string v1, "Sending half-close to server"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Liht;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lmdu;->b:Lmdv;

    .line 13
    .line 14
    iget-object v0, v0, Lmdv;->c:Lmei;

    .line 15
    .line 16
    sget-object v1, Llvt;->c:Llvt;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lmei;->f(Llvt;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lmdu;->a:Lobe;

    .line 22
    .line 23
    invoke-interface {p0}, Lobe;->b()V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final c(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmdu;->b:Lmdv;

    .line 2
    .line 3
    iget-object v0, v0, Lmdv;->c:Lmei;

    .line 4
    .line 5
    iget-object v0, v0, Lmei;->j:Liht;

    .line 6
    .line 7
    const-string v1, "Sending error to server"

    .line 8
    .line 9
    invoke-virtual {v0, p1, v1}, Liht;->c(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lmdu;->b:Lmdv;

    .line 13
    .line 14
    iget-object v0, v0, Lmdv;->c:Lmei;

    .line 15
    .line 16
    sget-object v1, Llvt;->b:Llvt;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lmei;->f(Llvt;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lmdu;->a:Lobe;

    .line 22
    .line 23
    invoke-interface {p0, p1}, Lobe;->c(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final bridge synthetic d(Ljava/lang/Object;)V
    .locals 11

    .line 1
    check-cast p1, Lmfz;

    .line 2
    .line 3
    iget v0, p1, Lmfz;->b:I

    .line 4
    .line 5
    invoke-static {v0}, Lmfw;->a(I)Lmfw;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lmdu;->b:Lmdv;

    .line 14
    .line 15
    iget-object v1, v1, Lmdv;->c:Lmei;

    .line 16
    .line 17
    iget-object v1, v1, Lmei;->j:Liht;

    .line 18
    .line 19
    const-string v2, "Sending message to server: %s"

    .line 20
    .line 21
    invoke-virtual {v1, v2, v0}, Liht;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lmnz;->getSerializedSize()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    int-to-long v0, v0

    .line 29
    iget-object v2, p0, Lmdu;->b:Lmdv;

    .line 30
    .line 31
    iget-object v2, v2, Lmdv;->c:Lmei;

    .line 32
    .line 33
    iget-object v2, v2, Lmei;->d:Lmef;

    .line 34
    .line 35
    iget-wide v3, v2, Lmef;->c:J

    .line 36
    .line 37
    add-long/2addr v3, v0

    .line 38
    iput-wide v3, v2, Lmef;->c:J

    .line 39
    .line 40
    iget-object v0, p0, Lmdu;->a:Lobe;

    .line 41
    .line 42
    invoke-interface {v0, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, Llvs;->a:Llvs;

    .line 46
    .line 47
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget v1, p1, Lmfz;->b:I

    .line 52
    .line 53
    invoke-static {v1}, Lmfw;->a(I)Lmfw;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lmfw;->ordinal()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    const/4 v2, 0x2

    .line 62
    const/4 v3, 0x1

    .line 63
    if-eqz v1, :cond_a

    .line 64
    .line 65
    const/4 v4, 0x3

    .line 66
    if-eq v1, v3, :cond_8

    .line 67
    .line 68
    if-eq v1, v2, :cond_0

    .line 69
    .line 70
    goto/16 :goto_2

    .line 71
    .line 72
    :cond_0
    sget-object v1, Llvp;->a:Llvp;

    .line 73
    .line 74
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iget v5, p1, Lmfz;->b:I

    .line 79
    .line 80
    if-ne v5, v4, :cond_1

    .line 81
    .line 82
    iget-object v4, p1, Lmfz;->c:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v4, Lmfv;

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    sget-object v4, Lmfv;->a:Lmfv;

    .line 88
    .line 89
    :goto_0
    iget-object v4, v4, Lmfv;->b:Lmoo;

    .line 90
    .line 91
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    if-eqz v5, :cond_6

    .line 100
    .line 101
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    check-cast v5, Lmfu;

    .line 106
    .line 107
    sget-object v6, Llvo;->a:Llvo;

    .line 108
    .line 109
    invoke-virtual {v6}, Lmnz;->createBuilder()Lmns;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    iget v7, v5, Lmfu;->b:I

    .line 114
    .line 115
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 116
    .line 117
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    if-nez v8, :cond_2

    .line 122
    .line 123
    invoke-virtual {v6}, Lmns;->o()V

    .line 124
    .line 125
    .line 126
    :cond_2
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 127
    .line 128
    move-object v9, v8

    .line 129
    check-cast v9, Llvo;

    .line 130
    .line 131
    iget v10, v9, Llvo;->b:I

    .line 132
    .line 133
    or-int/2addr v10, v3

    .line 134
    iput v10, v9, Llvo;->b:I

    .line 135
    .line 136
    iput v7, v9, Llvo;->c:I

    .line 137
    .line 138
    iget v5, v5, Lmfu;->c:I

    .line 139
    .line 140
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-nez v7, :cond_3

    .line 145
    .line 146
    invoke-virtual {v6}, Lmns;->o()V

    .line 147
    .line 148
    .line 149
    :cond_3
    iget-object v7, v6, Lmns;->b:Lmnz;

    .line 150
    .line 151
    check-cast v7, Llvo;

    .line 152
    .line 153
    iget v8, v7, Llvo;->b:I

    .line 154
    .line 155
    or-int/2addr v8, v2

    .line 156
    iput v8, v7, Llvo;->b:I

    .line 157
    .line 158
    iput v5, v7, Llvo;->d:I

    .line 159
    .line 160
    iget-object v5, v1, Lmns;->b:Lmnz;

    .line 161
    .line 162
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    if-nez v5, :cond_4

    .line 167
    .line 168
    invoke-virtual {v1}, Lmns;->o()V

    .line 169
    .line 170
    .line 171
    :cond_4
    iget-object v5, v1, Lmns;->b:Lmnz;

    .line 172
    .line 173
    check-cast v5, Llvp;

    .line 174
    .line 175
    invoke-virtual {v6}, Lmns;->j()Lmnz;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    check-cast v6, Llvo;

    .line 180
    .line 181
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    iget-object v7, v5, Llvp;->b:Lmoo;

    .line 185
    .line 186
    invoke-interface {v7}, Lmoo;->c()Z

    .line 187
    .line 188
    .line 189
    move-result v8

    .line 190
    if-nez v8, :cond_5

    .line 191
    .line 192
    invoke-static {v7}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    iput-object v7, v5, Llvp;->b:Lmoo;

    .line 197
    .line 198
    :cond_5
    iget-object v5, v5, Llvp;->b:Lmoo;

    .line 199
    .line 200
    invoke-interface {v5, v6}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :cond_6
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 205
    .line 206
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-nez v2, :cond_7

    .line 211
    .line 212
    invoke-virtual {v0}, Lmns;->o()V

    .line 213
    .line 214
    .line 215
    :cond_7
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 216
    .line 217
    check-cast v2, Llvs;

    .line 218
    .line 219
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    check-cast v1, Llvp;

    .line 224
    .line 225
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    iput-object v1, v2, Llvs;->d:Ljava/lang/Object;

    .line 229
    .line 230
    const/4 v1, 0x4

    .line 231
    iput v1, v2, Llvs;->c:I

    .line 232
    .line 233
    goto :goto_2

    .line 234
    :cond_8
    sget-object v1, Llvr;->a:Llvr;

    .line 235
    .line 236
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 237
    .line 238
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-nez v2, :cond_9

    .line 243
    .line 244
    invoke-virtual {v0}, Lmns;->o()V

    .line 245
    .line 246
    .line 247
    :cond_9
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 248
    .line 249
    check-cast v2, Llvs;

    .line 250
    .line 251
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    iput-object v1, v2, Llvs;->d:Ljava/lang/Object;

    .line 255
    .line 256
    iput v4, v2, Llvs;->c:I

    .line 257
    .line 258
    goto :goto_2

    .line 259
    :cond_a
    sget-object v1, Llvq;->a:Llvq;

    .line 260
    .line 261
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 262
    .line 263
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 264
    .line 265
    .line 266
    move-result v4

    .line 267
    if-nez v4, :cond_b

    .line 268
    .line 269
    invoke-virtual {v0}, Lmns;->o()V

    .line 270
    .line 271
    .line 272
    :cond_b
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 273
    .line 274
    check-cast v4, Llvs;

    .line 275
    .line 276
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    iput-object v1, v4, Llvs;->d:Ljava/lang/Object;

    .line 280
    .line 281
    iput v2, v4, Llvs;->c:I

    .line 282
    .line 283
    :goto_2
    sget-object v1, Llwk;->a:Llwk;

    .line 284
    .line 285
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    sget-object v2, Llvv;->a:Llvv;

    .line 290
    .line 291
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-virtual {p1}, Lmnz;->getSerializedSize()I

    .line 296
    .line 297
    .line 298
    move-result p1

    .line 299
    int-to-long v4, p1

    .line 300
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 301
    .line 302
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    if-nez p1, :cond_c

    .line 307
    .line 308
    invoke-virtual {v0}, Lmns;->o()V

    .line 309
    .line 310
    .line 311
    :cond_c
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 312
    .line 313
    check-cast p1, Llvs;

    .line 314
    .line 315
    iget v6, p1, Llvs;->b:I

    .line 316
    .line 317
    or-int/2addr v6, v3

    .line 318
    iput v6, p1, Llvs;->b:I

    .line 319
    .line 320
    iput-wide v4, p1, Llvs;->e:J

    .line 321
    .line 322
    iget-object p1, v2, Lmns;->b:Lmnz;

    .line 323
    .line 324
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-nez p1, :cond_d

    .line 329
    .line 330
    invoke-virtual {v2}, Lmns;->o()V

    .line 331
    .line 332
    .line 333
    :cond_d
    iget-object p1, v2, Lmns;->b:Lmnz;

    .line 334
    .line 335
    check-cast p1, Llvv;

    .line 336
    .line 337
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    check-cast v0, Llvs;

    .line 342
    .line 343
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 344
    .line 345
    .line 346
    iput-object v0, p1, Llvv;->c:Ljava/lang/Object;

    .line 347
    .line 348
    iput v3, p1, Llvv;->b:I

    .line 349
    .line 350
    iget-object p1, v1, Lmns;->b:Lmnz;

    .line 351
    .line 352
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 353
    .line 354
    .line 355
    move-result p1

    .line 356
    if-nez p1, :cond_e

    .line 357
    .line 358
    invoke-virtual {v1}, Lmns;->o()V

    .line 359
    .line 360
    .line 361
    :cond_e
    iget-object p0, p0, Lmdu;->b:Lmdv;

    .line 362
    .line 363
    iget-object p1, v1, Lmns;->b:Lmnz;

    .line 364
    .line 365
    check-cast p1, Llwk;

    .line 366
    .line 367
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Llvv;

    .line 372
    .line 373
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    iput-object v0, p1, Llwk;->d:Ljava/lang/Object;

    .line 377
    .line 378
    const/16 v0, 0xa

    .line 379
    .line 380
    iput v0, p1, Llwk;->c:I

    .line 381
    .line 382
    iget-object p0, p0, Lmdv;->c:Lmei;

    .line 383
    .line 384
    invoke-virtual {p0, v1}, Lmei;->h(Lmns;)V

    .line 385
    .line 386
    .line 387
    return-void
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
