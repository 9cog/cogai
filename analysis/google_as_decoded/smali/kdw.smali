.class public final synthetic Lkdw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkes;


# instance fields
.field public final synthetic a:Lkeh;

.field public final synthetic b:Lmwt;


# direct methods
.method public synthetic constructor <init>(Lkeh;Lmwt;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkdw;->a:Lkeh;

    .line 5
    .line 6
    iput-object p2, p0, Lkdw;->b:Lmwt;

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
.method public final a(I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lkdw;->a:Lkeh;

    .line 2
    .line 3
    iget-object v1, v0, Lkeh;->b:Lkeg;

    .line 4
    .line 5
    invoke-interface {v1}, Lkeg;->getActivity()Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Lkeh;->a()Lkbm;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    sget-object v2, Lhfc;->e:Lpac;

    .line 19
    .line 20
    invoke-static {v2, v1}, Lpac;->Q(Lpac;Lkbm;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object p0, p0, Lkdw;->b:Lmwt;

    .line 24
    .line 25
    sget-object v1, Lmwe;->a:Lmwe;

    .line 26
    .line 27
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object v3, v0, Lkeh;->g:Lkbq;

    .line 36
    .line 37
    invoke-virtual {v3}, Lkbq;->c()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x1

    .line 42
    if-eqz v3, :cond_8

    .line 43
    .line 44
    sget-object v3, Lmwc;->a:Lmwc;

    .line 45
    .line 46
    invoke-virtual {v3}, Lmnz;->createBuilder()Lmns;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    iget-object v5, v3, Lmns;->b:Lmnz;

    .line 51
    .line 52
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-nez v5, :cond_2

    .line 57
    .line 58
    invoke-virtual {v3}, Lmns;->o()V

    .line 59
    .line 60
    .line 61
    :cond_2
    iget-object v5, v3, Lmns;->b:Lmnz;

    .line 62
    .line 63
    move-object v6, v5

    .line 64
    check-cast v6, Lmwc;

    .line 65
    .line 66
    iput p1, v6, Lmwc;->c:I

    .line 67
    .line 68
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-nez v5, :cond_3

    .line 73
    .line 74
    invoke-virtual {v3}, Lmns;->o()V

    .line 75
    .line 76
    .line 77
    :cond_3
    iget-object v5, v3, Lmns;->b:Lmnz;

    .line 78
    .line 79
    move-object v6, v5

    .line 80
    check-cast v6, Lmwc;

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    iput-object v2, v6, Lmwc;->d:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-nez v5, :cond_4

    .line 92
    .line 93
    invoke-virtual {v3}, Lmns;->o()V

    .line 94
    .line 95
    .line 96
    :cond_4
    iget-object v5, v3, Lmns;->b:Lmnz;

    .line 97
    .line 98
    check-cast v5, Lmwc;

    .line 99
    .line 100
    const/4 v6, 0x3

    .line 101
    invoke-static {v6}, La;->H(I)I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    iput v6, v5, Lmwc;->b:I

    .line 106
    .line 107
    invoke-virtual {v3}, Lmns;->j()Lmnz;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Lmwc;

    .line 112
    .line 113
    sget-object v5, Lmwb;->a:Lmwb;

    .line 114
    .line 115
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 120
    .line 121
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-nez v6, :cond_5

    .line 126
    .line 127
    invoke-virtual {v5}, Lmns;->o()V

    .line 128
    .line 129
    .line 130
    :cond_5
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 131
    .line 132
    check-cast v6, Lmwb;

    .line 133
    .line 134
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    iput-object v3, v6, Lmwb;->c:Lmwc;

    .line 138
    .line 139
    iget v3, v6, Lmwb;->b:I

    .line 140
    .line 141
    or-int/2addr v3, v4

    .line 142
    iput v3, v6, Lmwb;->b:I

    .line 143
    .line 144
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    check-cast v3, Lmwb;

    .line 149
    .line 150
    iget v5, p0, Lmwt;->e:I

    .line 151
    .line 152
    iget-object v6, v1, Lmns;->b:Lmnz;

    .line 153
    .line 154
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-nez v6, :cond_6

    .line 159
    .line 160
    invoke-virtual {v1}, Lmns;->o()V

    .line 161
    .line 162
    .line 163
    :cond_6
    iget-object v6, v1, Lmns;->b:Lmnz;

    .line 164
    .line 165
    move-object v7, v6

    .line 166
    check-cast v7, Lmwe;

    .line 167
    .line 168
    iput v5, v7, Lmwe;->d:I

    .line 169
    .line 170
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    if-nez v5, :cond_7

    .line 175
    .line 176
    invoke-virtual {v1}, Lmns;->o()V

    .line 177
    .line 178
    .line 179
    :cond_7
    iget-object v5, v1, Lmns;->b:Lmnz;

    .line 180
    .line 181
    check-cast v5, Lmwe;

    .line 182
    .line 183
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    iput-object v3, v5, Lmwe;->c:Ljava/lang/Object;

    .line 187
    .line 188
    const/4 v3, 0x4

    .line 189
    iput v3, v5, Lmwe;->b:I

    .line 190
    .line 191
    if-eqz v2, :cond_8

    .line 192
    .line 193
    sget-wide v2, Lkcu;->a:J

    .line 194
    .line 195
    :cond_8
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    check-cast v1, Lmwe;

    .line 200
    .line 201
    if-eqz v1, :cond_9

    .line 202
    .line 203
    iget-object v2, v0, Lkeh;->c:Lkbo;

    .line 204
    .line 205
    iput-object v1, v2, Lkbo;->a:Lmwe;

    .line 206
    .line 207
    :cond_9
    invoke-virtual {v0, p0}, Lkeh;->b(Lmwt;)V

    .line 208
    .line 209
    .line 210
    sget-object v1, Lkcr;->c:Lkgj;

    .line 211
    .line 212
    sget-object v1, Lkcr;->b:Landroid/content/Context;

    .line 213
    .line 214
    invoke-static {}, Lkcr;->d()V

    .line 215
    .line 216
    .line 217
    iget v1, v0, Lkeh;->m:I

    .line 218
    .line 219
    if-gt v1, v4, :cond_c

    .line 220
    .line 221
    new-instance v1, Lnze;

    .line 222
    .line 223
    const/4 v2, 0x0

    .line 224
    invoke-direct {v1, v2}, Lnze;-><init>([B)V

    .line 225
    .line 226
    .line 227
    sget-object v2, Lkeh;->a:Llgy;

    .line 228
    .line 229
    iget-object v3, v0, Lkeh;->f:Lmwn;

    .line 230
    .line 231
    iget-object v3, v3, Lmwn;->g:Lmoo;

    .line 232
    .line 233
    invoke-interface {v3}, Lmoo;->size()I

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    invoke-virtual {v1, v2, v3, p1, p0}, Lnze;->b(Llgy;IILmwt;)I

    .line 238
    .line 239
    .line 240
    move-result p0

    .line 241
    const/4 p1, -0x1

    .line 242
    if-ne p0, p1, :cond_a

    .line 243
    .line 244
    iput v4, v0, Lkeh;->m:I

    .line 245
    .line 246
    goto :goto_0

    .line 247
    :cond_a
    add-int/lit8 p1, p0, -0x1

    .line 248
    .line 249
    iget-object v1, v0, Lkeh;->f:Lmwn;

    .line 250
    .line 251
    iget-object v1, v1, Lmwn;->g:Lmoo;

    .line 252
    .line 253
    invoke-interface {v1}, Lmoo;->size()I

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    if-ne p1, v1, :cond_b

    .line 258
    .line 259
    move p0, p1

    .line 260
    :cond_b
    iput p0, v0, Lkeh;->m:I

    .line 261
    .line 262
    :cond_c
    :goto_0
    invoke-virtual {v0}, Lkeh;->c()V

    .line 263
    .line 264
    .line 265
    return-void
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
