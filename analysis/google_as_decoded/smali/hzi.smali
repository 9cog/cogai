.class public final synthetic Lhzi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lhvj;

.field public final synthetic c:Lggp;


# direct methods
.method public synthetic constructor <init>(ZLggp;Lhvj;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lhzi;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lhzi;->c:Lggp;

    .line 7
    .line 8
    iput-object p3, p0, Lhzi;->b:Lhvj;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-boolean p1, p0, Lhzi;->a:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_0

    .line 8
    .line 9
    :cond_0
    iget-object p1, p0, Lhzi;->b:Lhvj;

    .line 10
    .line 11
    iget-object p0, p0, Lhzi;->c:Lggp;

    .line 12
    .line 13
    const/16 v0, 0x3f1

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, Lggp;->t(ILhvj;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Llwo;->a:Llwo;

    .line 19
    .line 20
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p1, Lhvj;->e:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 27
    .line 28
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Lmns;->o()V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 38
    .line 39
    move-object v3, v2

    .line 40
    check-cast v3, Llwo;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    iget v4, v3, Llwo;->b:I

    .line 46
    .line 47
    or-int/lit8 v4, v4, 0x4

    .line 48
    .line 49
    iput v4, v3, Llwo;->b:I

    .line 50
    .line 51
    iput-object v1, v3, Llwo;->e:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v1, p1, Lhvj;->d:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_2

    .line 60
    .line 61
    invoke-virtual {v0}, Lmns;->o()V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 65
    .line 66
    move-object v3, v2

    .line 67
    check-cast v3, Llwo;

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iget v4, v3, Llwo;->b:I

    .line 73
    .line 74
    or-int/lit8 v4, v4, 0x1

    .line 75
    .line 76
    iput v4, v3, Llwo;->b:I

    .line 77
    .line 78
    iput-object v1, v3, Llwo;->c:Ljava/lang/String;

    .line 79
    .line 80
    iget v1, p1, Lhvj;->f:I

    .line 81
    .line 82
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-nez v2, :cond_3

    .line 87
    .line 88
    invoke-virtual {v0}, Lmns;->o()V

    .line 89
    .line 90
    .line 91
    :cond_3
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 92
    .line 93
    check-cast v2, Llwo;

    .line 94
    .line 95
    iget v3, v2, Llwo;->b:I

    .line 96
    .line 97
    or-int/lit8 v3, v3, 0x2

    .line 98
    .line 99
    iput v3, v2, Llwo;->b:I

    .line 100
    .line 101
    iput v1, v2, Llwo;->d:I

    .line 102
    .line 103
    iget-object v1, p1, Lhvj;->o:Lmoo;

    .line 104
    .line 105
    invoke-interface {v1}, Lmoo;->size()I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 110
    .line 111
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_4

    .line 116
    .line 117
    invoke-virtual {v0}, Lmns;->o()V

    .line 118
    .line 119
    .line 120
    :cond_4
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 121
    .line 122
    move-object v3, v2

    .line 123
    check-cast v3, Llwo;

    .line 124
    .line 125
    iget v4, v3, Llwo;->b:I

    .line 126
    .line 127
    or-int/lit8 v4, v4, 0x8

    .line 128
    .line 129
    iput v4, v3, Llwo;->b:I

    .line 130
    .line 131
    iput v1, v3, Llwo;->f:I

    .line 132
    .line 133
    iget-wide v3, p1, Lhvj;->s:J

    .line 134
    .line 135
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    if-nez v1, :cond_5

    .line 140
    .line 141
    invoke-virtual {v0}, Lmns;->o()V

    .line 142
    .line 143
    .line 144
    :cond_5
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 145
    .line 146
    move-object v2, v1

    .line 147
    check-cast v2, Llwo;

    .line 148
    .line 149
    iget v5, v2, Llwo;->b:I

    .line 150
    .line 151
    or-int/lit8 v5, v5, 0x40

    .line 152
    .line 153
    iput v5, v2, Llwo;->b:I

    .line 154
    .line 155
    iput-wide v3, v2, Llwo;->i:J

    .line 156
    .line 157
    iget-object v2, p1, Lhvj;->t:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-nez v1, :cond_6

    .line 164
    .line 165
    invoke-virtual {v0}, Lmns;->o()V

    .line 166
    .line 167
    .line 168
    :cond_6
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 169
    .line 170
    check-cast v1, Llwo;

    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    iget v3, v1, Llwo;->b:I

    .line 176
    .line 177
    or-int/lit16 v3, v3, 0x80

    .line 178
    .line 179
    iput v3, v1, Llwo;->b:I

    .line 180
    .line 181
    iput-object v2, v1, Llwo;->j:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Llwo;

    .line 188
    .line 189
    iget-object v1, p1, Lhvj;->c:Lhvi;

    .line 190
    .line 191
    if-nez v1, :cond_7

    .line 192
    .line 193
    sget-object v1, Lhvi;->a:Lhvi;

    .line 194
    .line 195
    :cond_7
    iget-wide v2, v1, Lhvi;->d:J

    .line 196
    .line 197
    iget-wide v4, v1, Lhvi;->f:J

    .line 198
    .line 199
    iget-wide v6, v1, Lhvi;->e:J

    .line 200
    .line 201
    sget-object v8, Llwt;->a:Llwt;

    .line 202
    .line 203
    invoke-virtual {v8}, Lmnz;->createBuilder()Lmns;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    iget v1, v1, Lhvi;->g:I

    .line 208
    .line 209
    iget-object v9, v8, Lmns;->b:Lmnz;

    .line 210
    .line 211
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 212
    .line 213
    .line 214
    move-result v9

    .line 215
    if-nez v9, :cond_8

    .line 216
    .line 217
    invoke-virtual {v8}, Lmns;->o()V

    .line 218
    .line 219
    .line 220
    :cond_8
    iget-object v9, v8, Lmns;->b:Lmnz;

    .line 221
    .line 222
    move-object v10, v9

    .line 223
    check-cast v10, Llwt;

    .line 224
    .line 225
    iget v11, v10, Llwt;->b:I

    .line 226
    .line 227
    or-int/lit8 v11, v11, 0x1

    .line 228
    .line 229
    iput v11, v10, Llwt;->b:I

    .line 230
    .line 231
    iput v1, v10, Llwt;->c:I

    .line 232
    .line 233
    sub-long v4, v6, v4

    .line 234
    .line 235
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-nez v1, :cond_9

    .line 240
    .line 241
    invoke-virtual {v8}, Lmns;->o()V

    .line 242
    .line 243
    .line 244
    :cond_9
    iget-object v1, v8, Lmns;->b:Lmnz;

    .line 245
    .line 246
    move-object v9, v1

    .line 247
    check-cast v9, Llwt;

    .line 248
    .line 249
    iget v10, v9, Llwt;->b:I

    .line 250
    .line 251
    or-int/lit8 v10, v10, 0x2

    .line 252
    .line 253
    iput v10, v9, Llwt;->b:I

    .line 254
    .line 255
    iput-wide v4, v9, Llwt;->d:J

    .line 256
    .line 257
    sub-long/2addr v6, v2

    .line 258
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-nez v1, :cond_a

    .line 263
    .line 264
    invoke-virtual {v8}, Lmns;->o()V

    .line 265
    .line 266
    .line 267
    :cond_a
    iget-object v1, v8, Lmns;->b:Lmnz;

    .line 268
    .line 269
    move-object v2, v1

    .line 270
    check-cast v2, Llwt;

    .line 271
    .line 272
    iget v3, v2, Llwt;->b:I

    .line 273
    .line 274
    or-int/lit8 v3, v3, 0x4

    .line 275
    .line 276
    iput v3, v2, Llwt;->b:I

    .line 277
    .line 278
    iput-wide v6, v2, Llwt;->e:J

    .line 279
    .line 280
    iget-object p1, p1, Lhvj;->c:Lhvi;

    .line 281
    .line 282
    if-nez p1, :cond_b

    .line 283
    .line 284
    sget-object p1, Lhvi;->a:Lhvi;

    .line 285
    .line 286
    :cond_b
    iget-boolean p1, p1, Lhvi;->i:Z

    .line 287
    .line 288
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    if-nez v1, :cond_c

    .line 293
    .line 294
    invoke-virtual {v8}, Lmns;->o()V

    .line 295
    .line 296
    .line 297
    :cond_c
    iget-object v1, v8, Lmns;->b:Lmnz;

    .line 298
    .line 299
    check-cast v1, Llwt;

    .line 300
    .line 301
    iget v2, v1, Llwt;->b:I

    .line 302
    .line 303
    or-int/lit8 v2, v2, 0x8

    .line 304
    .line 305
    iput v2, v1, Llwt;->b:I

    .line 306
    .line 307
    iput-boolean p1, v1, Llwt;->f:Z

    .line 308
    .line 309
    invoke-virtual {v8}, Lmns;->j()Lmnz;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    check-cast p1, Llwt;

    .line 314
    .line 315
    iget-object p0, p0, Lggp;->a:Ljava/lang/Object;

    .line 316
    .line 317
    invoke-interface {p0, v0, p1}, Liet;->f(Llwo;Llwt;)V

    .line 318
    .line 319
    .line 320
    :goto_0
    sget-object p0, Lhzu;->b:Lhzu;

    .line 321
    .line 322
    return-object p0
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
