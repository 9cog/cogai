.class final Lejp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# direct methods
.method public static final b(Llwk;)Lbhp;
    .locals 7

    .line 1
    sget-object v0, Lbhp;->a:Lbhp;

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
    check-cast v2, Lbhp;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget v3, v2, Lbhp;->b:I

    .line 34
    .line 35
    or-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    iput v3, v2, Lbhp;->b:I

    .line 38
    .line 39
    iput-object v1, v2, Lbhp;->c:Ljava/lang/String;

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
    check-cast v3, Lbhp;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget v4, v3, Lbhp;->b:I

    .line 68
    .line 69
    or-int/2addr v4, v2

    .line 70
    iput v4, v3, Lbhp;->b:I

    .line 71
    .line 72
    iput-object v1, v3, Lbhp;->d:Ljava/lang/String;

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
    check-cast v1, Lbhp;

    .line 96
    .line 97
    iget v5, v1, Lbhp;->b:I

    .line 98
    .line 99
    or-int/lit8 v5, v5, 0x4

    .line 100
    .line 101
    iput v5, v1, Lbhp;->b:I

    .line 102
    .line 103
    iput-wide v3, v1, Lbhp;->e:J

    .line 104
    .line 105
    :cond_5
    iget v1, p0, Llwk;->b:I

    .line 106
    .line 107
    const/16 v3, 0x8

    .line 108
    .line 109
    and-int/2addr v1, v3

    .line 110
    if-eqz v1, :cond_7

    .line 111
    .line 112
    iget-wide v4, p0, Llwk;->h:J

    .line 113
    .line 114
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 115
    .line 116
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_6

    .line 121
    .line 122
    invoke-virtual {v0}, Lmns;->o()V

    .line 123
    .line 124
    .line 125
    :cond_6
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 126
    .line 127
    check-cast v1, Lbhp;

    .line 128
    .line 129
    iget v6, v1, Lbhp;->b:I

    .line 130
    .line 131
    or-int/2addr v6, v3

    .line 132
    iput v6, v1, Lbhp;->b:I

    .line 133
    .line 134
    iput-wide v4, v1, Lbhp;->f:J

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
    iget-wide v4, p0, Llwk;->i:J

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
    check-cast v1, Lbhp;

    .line 158
    .line 159
    iget v6, v1, Lbhp;->b:I

    .line 160
    .line 161
    or-int/lit8 v6, v6, 0x10

    .line 162
    .line 163
    iput v6, v1, Lbhp;->b:I

    .line 164
    .line 165
    iput-wide v4, v1, Lbhp;->g:J

    .line 166
    .line 167
    :cond_9
    sget-object v1, Lejw;->a:Lkyv;

    .line 168
    .line 169
    iget v4, p0, Llwk;->c:I

    .line 170
    .line 171
    if-ne v4, v3, :cond_a

    .line 172
    .line 173
    iget-object v4, p0, Llwk;->d:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v4, Llwe;

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_a
    sget-object v4, Llwe;->a:Llwe;

    .line 179
    .line 180
    :goto_0
    iget v5, v4, Llwe;->b:I

    .line 181
    .line 182
    if-ne v5, v2, :cond_b

    .line 183
    .line 184
    iget-object v4, v4, Llwe;->c:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v4, Llwd;

    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_b
    sget-object v4, Llwd;->a:Llwd;

    .line 190
    .line 191
    :goto_1
    iget v4, v4, Llwd;->c:I

    .line 192
    .line 193
    invoke-static {v4}, Llwb;->b(I)Llwb;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    if-nez v4, :cond_c

    .line 198
    .line 199
    sget-object v4, Llwb;->a:Llwb;

    .line 200
    .line 201
    :cond_c
    invoke-virtual {v1, v4}, Lkyv;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    check-cast v1, Lmss;

    .line 206
    .line 207
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 208
    .line 209
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    if-nez v4, :cond_d

    .line 214
    .line 215
    invoke-virtual {v0}, Lmns;->o()V

    .line 216
    .line 217
    .line 218
    :cond_d
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 219
    .line 220
    move-object v5, v4

    .line 221
    check-cast v5, Lbhp;

    .line 222
    .line 223
    iget v1, v1, Lmss;->k:I

    .line 224
    .line 225
    iput v1, v5, Lbhp;->h:I

    .line 226
    .line 227
    iget v1, v5, Lbhp;->b:I

    .line 228
    .line 229
    or-int/lit8 v1, v1, 0x20

    .line 230
    .line 231
    iput v1, v5, Lbhp;->b:I

    .line 232
    .line 233
    iget v1, p0, Llwk;->c:I

    .line 234
    .line 235
    if-ne v1, v3, :cond_e

    .line 236
    .line 237
    iget-object p0, p0, Llwk;->d:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast p0, Llwe;

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_e
    sget-object p0, Llwe;->a:Llwe;

    .line 243
    .line 244
    :goto_2
    iget v1, p0, Llwe;->b:I

    .line 245
    .line 246
    if-ne v1, v2, :cond_f

    .line 247
    .line 248
    iget-object p0, p0, Llwe;->c:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast p0, Llwd;

    .line 251
    .line 252
    goto :goto_3

    .line 253
    :cond_f
    sget-object p0, Llwd;->a:Llwd;

    .line 254
    .line 255
    :goto_3
    iget-wide v1, p0, Llwd;->d:J

    .line 256
    .line 257
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 258
    .line 259
    .line 260
    move-result p0

    .line 261
    if-nez p0, :cond_10

    .line 262
    .line 263
    invoke-virtual {v0}, Lmns;->o()V

    .line 264
    .line 265
    .line 266
    :cond_10
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 267
    .line 268
    check-cast p0, Lbhp;

    .line 269
    .line 270
    iget v3, p0, Lbhp;->b:I

    .line 271
    .line 272
    or-int/lit8 v3, v3, 0x40

    .line 273
    .line 274
    iput v3, p0, Lbhp;->b:I

    .line 275
    .line 276
    iput-wide v1, p0, Lbhp;->i:J

    .line 277
    .line 278
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    check-cast p0, Lbhp;

    .line 283
    .line 284
    return-object p0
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
