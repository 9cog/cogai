.class final Lejn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# direct methods
.method public static final b(Llwk;)Lbhn;
    .locals 6

    .line 1
    sget-object v0, Lbhn;->a:Lbhn;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Llwk;->b:I

    .line 8
    .line 9
    and-int/lit8 v1, v1, 0x1

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, Llwk;->e:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 16
    .line 17
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lmns;->o()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 27
    .line 28
    check-cast v2, Lbhn;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget v3, v2, Lbhn;->b:I

    .line 34
    .line 35
    or-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    iput v3, v2, Lbhn;->b:I

    .line 38
    .line 39
    iput-object v1, v2, Lbhn;->c:Ljava/lang/String;

    .line 40
    .line 41
    :cond_1
    iget v1, p0, Llwk;->b:I

    .line 42
    .line 43
    const/4 v2, 0x2

    .line 44
    and-int/2addr v1, v2

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    iget-object v1, p0, Llwk;->f:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 50
    .line 51
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    invoke-virtual {v0}, Lmns;->o()V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 61
    .line 62
    check-cast v3, Lbhn;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget v4, v3, Lbhn;->b:I

    .line 68
    .line 69
    or-int/2addr v4, v2

    .line 70
    iput v4, v3, Lbhn;->b:I

    .line 71
    .line 72
    iput-object v1, v3, Lbhn;->d:Ljava/lang/String;

    .line 73
    .line 74
    :cond_3
    iget v1, p0, Llwk;->b:I

    .line 75
    .line 76
    and-int/lit8 v1, v1, 0x4

    .line 77
    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    iget-wide v3, p0, Llwk;->g:J

    .line 81
    .line 82
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 83
    .line 84
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-nez v1, :cond_4

    .line 89
    .line 90
    invoke-virtual {v0}, Lmns;->o()V

    .line 91
    .line 92
    .line 93
    :cond_4
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 94
    .line 95
    check-cast v1, Lbhn;

    .line 96
    .line 97
    iget v5, v1, Lbhn;->b:I

    .line 98
    .line 99
    or-int/lit8 v5, v5, 0x4

    .line 100
    .line 101
    iput v5, v1, Lbhn;->b:I

    .line 102
    .line 103
    iput-wide v3, v1, Lbhn;->e:J

    .line 104
    .line 105
    :cond_5
    iget v1, p0, Llwk;->b:I

    .line 106
    .line 107
    and-int/lit8 v1, v1, 0x8

    .line 108
    .line 109
    if-eqz v1, :cond_7

    .line 110
    .line 111
    iget-wide v3, p0, Llwk;->h:J

    .line 112
    .line 113
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 114
    .line 115
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-nez v1, :cond_6

    .line 120
    .line 121
    invoke-virtual {v0}, Lmns;->o()V

    .line 122
    .line 123
    .line 124
    :cond_6
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 125
    .line 126
    check-cast v1, Lbhn;

    .line 127
    .line 128
    iget v5, v1, Lbhn;->b:I

    .line 129
    .line 130
    or-int/lit8 v5, v5, 0x8

    .line 131
    .line 132
    iput v5, v1, Lbhn;->b:I

    .line 133
    .line 134
    iput-wide v3, v1, Lbhn;->f:J

    .line 135
    .line 136
    :cond_7
    iget v1, p0, Llwk;->b:I

    .line 137
    .line 138
    and-int/lit8 v1, v1, 0x10

    .line 139
    .line 140
    if-eqz v1, :cond_9

    .line 141
    .line 142
    iget-wide v3, p0, Llwk;->i:J

    .line 143
    .line 144
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 145
    .line 146
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-nez v1, :cond_8

    .line 151
    .line 152
    invoke-virtual {v0}, Lmns;->o()V

    .line 153
    .line 154
    .line 155
    :cond_8
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 156
    .line 157
    check-cast v1, Lbhn;

    .line 158
    .line 159
    iget v5, v1, Lbhn;->b:I

    .line 160
    .line 161
    or-int/lit8 v5, v5, 0x10

    .line 162
    .line 163
    iput v5, v1, Lbhn;->b:I

    .line 164
    .line 165
    iput-wide v3, v1, Lbhn;->g:J

    .line 166
    .line 167
    :cond_9
    sget-object v1, Lejw;->a:Lkyv;

    .line 168
    .line 169
    iget v3, p0, Llwk;->c:I

    .line 170
    .line 171
    const/4 v4, 0x7

    .line 172
    if-ne v3, v4, :cond_a

    .line 173
    .line 174
    iget-object v3, p0, Llwk;->d:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v3, Llwi;

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_a
    sget-object v3, Llwi;->a:Llwi;

    .line 180
    .line 181
    :goto_0
    iget v5, v3, Llwi;->b:I

    .line 182
    .line 183
    if-ne v5, v2, :cond_b

    .line 184
    .line 185
    iget-object v3, v3, Llwi;->c:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v3, Llwg;

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_b
    sget-object v3, Llwg;->a:Llwg;

    .line 191
    .line 192
    :goto_1
    iget v3, v3, Llwg;->c:I

    .line 193
    .line 194
    invoke-static {v3}, Llwb;->b(I)Llwb;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    if-nez v3, :cond_c

    .line 199
    .line 200
    sget-object v3, Llwb;->a:Llwb;

    .line 201
    .line 202
    :cond_c
    invoke-virtual {v1, v3}, Lkyv;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Lmss;

    .line 207
    .line 208
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 209
    .line 210
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-nez v3, :cond_d

    .line 215
    .line 216
    invoke-virtual {v0}, Lmns;->o()V

    .line 217
    .line 218
    .line 219
    :cond_d
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 220
    .line 221
    check-cast v3, Lbhn;

    .line 222
    .line 223
    iget v1, v1, Lmss;->k:I

    .line 224
    .line 225
    iput v1, v3, Lbhn;->h:I

    .line 226
    .line 227
    iget v1, v3, Lbhn;->b:I

    .line 228
    .line 229
    or-int/lit8 v1, v1, 0x20

    .line 230
    .line 231
    iput v1, v3, Lbhn;->b:I

    .line 232
    .line 233
    sget-object v1, Lejw;->b:Lkyv;

    .line 234
    .line 235
    iget v3, p0, Llwk;->c:I

    .line 236
    .line 237
    if-ne v3, v4, :cond_e

    .line 238
    .line 239
    iget-object p0, p0, Llwk;->d:Ljava/lang/Object;

    .line 240
    .line 241
    check-cast p0, Llwi;

    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_e
    sget-object p0, Llwi;->a:Llwi;

    .line 245
    .line 246
    :goto_2
    iget v3, p0, Llwi;->b:I

    .line 247
    .line 248
    if-ne v3, v2, :cond_f

    .line 249
    .line 250
    iget-object p0, p0, Llwi;->c:Ljava/lang/Object;

    .line 251
    .line 252
    check-cast p0, Llwg;

    .line 253
    .line 254
    goto :goto_3

    .line 255
    :cond_f
    sget-object p0, Llwg;->a:Llwg;

    .line 256
    .line 257
    :goto_3
    iget p0, p0, Llwg;->d:I

    .line 258
    .line 259
    invoke-static {p0}, Llwf;->b(I)Llwf;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    if-nez p0, :cond_10

    .line 264
    .line 265
    sget-object p0, Llwf;->a:Llwf;

    .line 266
    .line 267
    :cond_10
    invoke-virtual {v1, p0}, Lkyv;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    check-cast p0, Lmsq;

    .line 272
    .line 273
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 274
    .line 275
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-nez v1, :cond_11

    .line 280
    .line 281
    invoke-virtual {v0}, Lmns;->o()V

    .line 282
    .line 283
    .line 284
    :cond_11
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 285
    .line 286
    check-cast v1, Lbhn;

    .line 287
    .line 288
    iget p0, p0, Lmsq;->x:I

    .line 289
    .line 290
    iput p0, v1, Lbhn;->i:I

    .line 291
    .line 292
    iget p0, v1, Lbhn;->b:I

    .line 293
    .line 294
    or-int/lit8 p0, p0, 0x40

    .line 295
    .line 296
    iput p0, v1, Lbhn;->b:I

    .line 297
    .line 298
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    check-cast p0, Lbhn;

    .line 303
    .line 304
    return-object p0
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


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
    .line 4
    .line 5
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
