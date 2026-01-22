.class final Lejm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# direct methods
.method public static final b(Llwk;)Lbhm;
    .locals 6

    .line 1
    sget-object v0, Lbhm;->a:Lbhm;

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
    check-cast v2, Lbhm;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget v3, v2, Lbhm;->b:I

    .line 34
    .line 35
    or-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    iput v3, v2, Lbhm;->b:I

    .line 38
    .line 39
    iput-object v1, v2, Lbhm;->c:Ljava/lang/String;

    .line 40
    .line 41
    :cond_1
    iget v1, p0, Llwk;->b:I

    .line 42
    .line 43
    and-int/lit8 v1, v1, 0x2

    .line 44
    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    iget-object v1, p0, Llwk;->f:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 50
    .line 51
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_2

    .line 56
    .line 57
    invoke-virtual {v0}, Lmns;->o()V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 61
    .line 62
    check-cast v2, Lbhm;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget v3, v2, Lbhm;->b:I

    .line 68
    .line 69
    or-int/lit8 v3, v3, 0x2

    .line 70
    .line 71
    iput v3, v2, Lbhm;->b:I

    .line 72
    .line 73
    iput-object v1, v2, Lbhm;->d:Ljava/lang/String;

    .line 74
    .line 75
    :cond_3
    iget v1, p0, Llwk;->b:I

    .line 76
    .line 77
    and-int/lit8 v1, v1, 0x4

    .line 78
    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    iget-wide v1, p0, Llwk;->g:J

    .line 82
    .line 83
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 84
    .line 85
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-nez v3, :cond_4

    .line 90
    .line 91
    invoke-virtual {v0}, Lmns;->o()V

    .line 92
    .line 93
    .line 94
    :cond_4
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 95
    .line 96
    check-cast v3, Lbhm;

    .line 97
    .line 98
    iget v4, v3, Lbhm;->b:I

    .line 99
    .line 100
    or-int/lit8 v4, v4, 0x4

    .line 101
    .line 102
    iput v4, v3, Lbhm;->b:I

    .line 103
    .line 104
    iput-wide v1, v3, Lbhm;->e:J

    .line 105
    .line 106
    :cond_5
    iget v1, p0, Llwk;->b:I

    .line 107
    .line 108
    and-int/lit8 v1, v1, 0x8

    .line 109
    .line 110
    if-eqz v1, :cond_7

    .line 111
    .line 112
    iget-wide v1, p0, Llwk;->h:J

    .line 113
    .line 114
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 115
    .line 116
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-nez v3, :cond_6

    .line 121
    .line 122
    invoke-virtual {v0}, Lmns;->o()V

    .line 123
    .line 124
    .line 125
    :cond_6
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 126
    .line 127
    check-cast v3, Lbhm;

    .line 128
    .line 129
    iget v4, v3, Lbhm;->b:I

    .line 130
    .line 131
    or-int/lit8 v4, v4, 0x8

    .line 132
    .line 133
    iput v4, v3, Lbhm;->b:I

    .line 134
    .line 135
    iput-wide v1, v3, Lbhm;->f:J

    .line 136
    .line 137
    :cond_7
    iget v1, p0, Llwk;->b:I

    .line 138
    .line 139
    and-int/lit8 v1, v1, 0x10

    .line 140
    .line 141
    if-eqz v1, :cond_9

    .line 142
    .line 143
    iget-wide v1, p0, Llwk;->i:J

    .line 144
    .line 145
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 146
    .line 147
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-nez v3, :cond_8

    .line 152
    .line 153
    invoke-virtual {v0}, Lmns;->o()V

    .line 154
    .line 155
    .line 156
    :cond_8
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 157
    .line 158
    check-cast v3, Lbhm;

    .line 159
    .line 160
    iget v4, v3, Lbhm;->b:I

    .line 161
    .line 162
    or-int/lit8 v4, v4, 0x10

    .line 163
    .line 164
    iput v4, v3, Lbhm;->b:I

    .line 165
    .line 166
    iput-wide v1, v3, Lbhm;->g:J

    .line 167
    .line 168
    :cond_9
    iget v1, p0, Llwk;->c:I

    .line 169
    .line 170
    const/16 v2, 0x9

    .line 171
    .line 172
    if-ne v1, v2, :cond_a

    .line 173
    .line 174
    iget-object v1, p0, Llwk;->d:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v1, Llvz;

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_a
    sget-object v1, Llvz;->a:Llvz;

    .line 180
    .line 181
    :goto_0
    iget-wide v3, v1, Llvz;->e:J

    .line 182
    .line 183
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 184
    .line 185
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-nez v1, :cond_b

    .line 190
    .line 191
    invoke-virtual {v0}, Lmns;->o()V

    .line 192
    .line 193
    .line 194
    :cond_b
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 195
    .line 196
    check-cast v1, Lbhm;

    .line 197
    .line 198
    iget v5, v1, Lbhm;->b:I

    .line 199
    .line 200
    or-int/lit8 v5, v5, 0x20

    .line 201
    .line 202
    iput v5, v1, Lbhm;->b:I

    .line 203
    .line 204
    iput-wide v3, v1, Lbhm;->h:J

    .line 205
    .line 206
    iget v1, p0, Llwk;->c:I

    .line 207
    .line 208
    if-ne v1, v2, :cond_c

    .line 209
    .line 210
    iget-object p0, p0, Llwk;->d:Ljava/lang/Object;

    .line 211
    .line 212
    check-cast p0, Llvz;

    .line 213
    .line 214
    goto :goto_1

    .line 215
    :cond_c
    sget-object p0, Llvz;->a:Llvz;

    .line 216
    .line 217
    :goto_1
    iget v1, p0, Llvz;->c:I

    .line 218
    .line 219
    const/4 v2, 0x5

    .line 220
    if-ne v1, v2, :cond_d

    .line 221
    .line 222
    iget-object p0, p0, Llvz;->d:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast p0, Llvy;

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_d
    sget-object p0, Llvy;->a:Llvy;

    .line 228
    .line 229
    :goto_2
    iget p0, p0, Llvy;->c:I

    .line 230
    .line 231
    int-to-long v1, p0

    .line 232
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 233
    .line 234
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    if-nez p0, :cond_e

    .line 239
    .line 240
    invoke-virtual {v0}, Lmns;->o()V

    .line 241
    .line 242
    .line 243
    :cond_e
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 244
    .line 245
    check-cast p0, Lbhm;

    .line 246
    .line 247
    iget v3, p0, Lbhm;->b:I

    .line 248
    .line 249
    or-int/lit8 v3, v3, 0x40

    .line 250
    .line 251
    iput v3, p0, Lbhm;->b:I

    .line 252
    .line 253
    iput-wide v1, p0, Lbhm;->i:J

    .line 254
    .line 255
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    check-cast p0, Lbhm;

    .line 260
    .line 261
    return-object p0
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
