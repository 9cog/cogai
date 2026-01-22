.class public final Lezs;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:Legr;

.field final synthetic b:J

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Legr;JLoei;I)V
    .locals 0

    .line 1
    iput p5, p0, Lezs;->c:I

    iput-object p1, p0, Lezs;->a:Legr;

    iput-wide p2, p0, Lezs;->b:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Legr;JLoei;I[B)V
    .locals 0

    .line 2
    iput p5, p0, Lezs;->c:I

    iput-object p1, p0, Lezs;->a:Legr;

    iput-wide p2, p0, Lezs;->b:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lezs;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Lezs;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lezs;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Lezs;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lezs;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lezs;->c:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lbgm;->a:Lbgm;

    .line 11
    .line 12
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 17
    .line 18
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Lmns;->o()V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 28
    .line 29
    move-object v3, v0

    .line 30
    check-cast v3, Lbgm;

    .line 31
    .line 32
    iput v2, v3, Lbgm;->c:I

    .line 33
    .line 34
    iget v4, v3, Lbgm;->b:I

    .line 35
    .line 36
    or-int/2addr v4, v2

    .line 37
    iput v4, v3, Lbgm;->b:I

    .line 38
    .line 39
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Lmns;->o()V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 49
    .line 50
    move-object v3, v0

    .line 51
    check-cast v3, Lbgm;

    .line 52
    .line 53
    iput v2, v3, Lbgm;->d:I

    .line 54
    .line 55
    iget v2, v3, Lbgm;->b:I

    .line 56
    .line 57
    or-int/2addr v1, v2

    .line 58
    iput v1, v3, Lbgm;->b:I

    .line 59
    .line 60
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p1}, Lmns;->o()V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-wide v0, p0, Lezs;->b:J

    .line 70
    .line 71
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 72
    .line 73
    check-cast v2, Lbgm;

    .line 74
    .line 75
    iget v3, v2, Lbgm;->b:I

    .line 76
    .line 77
    or-int/lit8 v3, v3, 0x4

    .line 78
    .line 79
    iput v3, v2, Lbgm;->b:I

    .line 80
    .line 81
    iput-wide v0, v2, Lbgm;->e:J

    .line 82
    .line 83
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lbgm;

    .line 88
    .line 89
    iget-object p0, p0, Lezs;->a:Legr;

    .line 90
    .line 91
    invoke-interface {p0, p1}, Legr;->l(Lbgm;)V

    .line 92
    .line 93
    .line 94
    sget-object p0, Locn;->a:Locn;

    .line 95
    .line 96
    return-object p0

    .line 97
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    sget-object p1, Lbgm;->a:Lbgm;

    .line 101
    .line 102
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 107
    .line 108
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_4

    .line 113
    .line 114
    invoke-virtual {p1}, Lmns;->o()V

    .line 115
    .line 116
    .line 117
    :cond_4
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 118
    .line 119
    move-object v3, v0

    .line 120
    check-cast v3, Lbgm;

    .line 121
    .line 122
    iput v2, v3, Lbgm;->c:I

    .line 123
    .line 124
    iget v4, v3, Lbgm;->b:I

    .line 125
    .line 126
    or-int/2addr v2, v4

    .line 127
    iput v2, v3, Lbgm;->b:I

    .line 128
    .line 129
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_5

    .line 134
    .line 135
    invoke-virtual {p1}, Lmns;->o()V

    .line 136
    .line 137
    .line 138
    :cond_5
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 139
    .line 140
    move-object v2, v0

    .line 141
    check-cast v2, Lbgm;

    .line 142
    .line 143
    iput v1, v2, Lbgm;->d:I

    .line 144
    .line 145
    iget v3, v2, Lbgm;->b:I

    .line 146
    .line 147
    or-int/2addr v1, v3

    .line 148
    iput v1, v2, Lbgm;->b:I

    .line 149
    .line 150
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-nez v0, :cond_6

    .line 155
    .line 156
    invoke-virtual {p1}, Lmns;->o()V

    .line 157
    .line 158
    .line 159
    :cond_6
    iget-wide v0, p0, Lezs;->b:J

    .line 160
    .line 161
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 162
    .line 163
    check-cast v2, Lbgm;

    .line 164
    .line 165
    iget v3, v2, Lbgm;->b:I

    .line 166
    .line 167
    or-int/lit8 v3, v3, 0x4

    .line 168
    .line 169
    iput v3, v2, Lbgm;->b:I

    .line 170
    .line 171
    iput-wide v0, v2, Lbgm;->e:J

    .line 172
    .line 173
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    check-cast p1, Lbgm;

    .line 178
    .line 179
    iget-object p0, p0, Lezs;->a:Legr;

    .line 180
    .line 181
    invoke-interface {p0, p1}, Legr;->l(Lbgm;)V

    .line 182
    .line 183
    .line 184
    sget-object p0, Locn;->a:Locn;

    .line 185
    .line 186
    return-object p0
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 13

    .line 1
    iget p1, p0, Lezs;->c:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lezs;

    .line 6
    .line 7
    iget-object v1, p0, Lezs;->a:Legr;

    .line 8
    .line 9
    iget-wide v2, p0, Lezs;->b:J

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    move-object v0, p1

    .line 14
    move-object v4, p2

    .line 15
    invoke-direct/range {v0 .. v6}, Lezs;-><init>(Legr;JLoei;I[B)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    new-instance p1, Lezs;

    .line 20
    .line 21
    iget-object v8, p0, Lezs;->a:Legr;

    .line 22
    .line 23
    iget-wide v9, p0, Lezs;->b:J

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    move-object v7, p1

    .line 27
    move-object v11, p2

    .line 28
    invoke-direct/range {v7 .. v12}, Lezs;-><init>(Legr;JLoei;I)V

    .line 29
    .line 30
    .line 31
    return-object p1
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
