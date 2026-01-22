.class public final synthetic Liau;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Liba;Lhvs;I)V
    .locals 0

    .line 1
    iput p3, p0, Liau;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liau;->b:Ljava/lang/Object;

    iput-object p2, p0, Liau;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Liba;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Liau;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liau;->a:Ljava/lang/Object;

    iput-object p2, p0, Liau;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 7

    .line 1
    iget v0, p0, Liau;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_5

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eq v0, v2, :cond_1

    .line 11
    .line 12
    check-cast p1, Ljava/lang/Void;

    .line 13
    .line 14
    iget-object p1, p0, Liau;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lmnz;

    .line 17
    .line 18
    invoke-virtual {p1}, Lmnz;->toBuilder()Lmns;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 23
    .line 24
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Lmns;->o()V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object p0, p0, Liau;->b:Ljava/lang/Object;

    .line 34
    .line 35
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 36
    .line 37
    check-cast v1, Lhvs;

    .line 38
    .line 39
    iget v2, v1, Lhvs;->b:I

    .line 40
    .line 41
    const/16 v4, 0x8

    .line 42
    .line 43
    or-int/2addr v2, v4

    .line 44
    iput v2, v1, Lhvs;->b:I

    .line 45
    .line 46
    iput-boolean v3, v1, Lhvs;->f:Z

    .line 47
    .line 48
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lhvs;

    .line 53
    .line 54
    check-cast p0, Liba;

    .line 55
    .line 56
    iget-object p0, p0, Liba;->d:Lhzv;

    .line 57
    .line 58
    iget-object v1, p0, Lhzv;->c:Lhzw;

    .line 59
    .line 60
    invoke-interface {v1, v0}, Lhzw;->g(Lhvs;)Lman;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v2, Lhyq;

    .line 65
    .line 66
    invoke-direct {v2, p0, v0, p1, v4}, Lhyq;-><init>(Lhzv;Lmnz;Lmnz;I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v1, v2}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 75
    .line 76
    iget-object p1, p0, Liau;->b:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p1, Licm;

    .line 79
    .line 80
    iget-object v0, p1, Licm;->b:Lhvj;

    .line 81
    .line 82
    iget-object v2, v0, Lhvj;->c:Lhvi;

    .line 83
    .line 84
    if-nez v2, :cond_2

    .line 85
    .line 86
    sget-object v2, Lhvi;->a:Lhvi;

    .line 87
    .line 88
    :cond_2
    invoke-virtual {v2}, Lmnz;->toBuilder()Lmns;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 93
    .line 94
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-nez v4, :cond_3

    .line 99
    .line 100
    invoke-virtual {v2}, Lmns;->o()V

    .line 101
    .line 102
    .line 103
    :cond_3
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 104
    .line 105
    check-cast v4, Lhvi;

    .line 106
    .line 107
    iget v5, v4, Lhvi;->b:I

    .line 108
    .line 109
    or-int/lit8 v5, v5, 0x20

    .line 110
    .line 111
    iput v5, v4, Lhvi;->b:I

    .line 112
    .line 113
    iput-boolean v1, v4, Lhvi;->h:Z

    .line 114
    .line 115
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Lhvi;

    .line 120
    .line 121
    invoke-virtual {v0}, Lmnz;->toBuilder()Lmns;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 126
    .line 127
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-nez v4, :cond_4

    .line 132
    .line 133
    invoke-virtual {v0}, Lmns;->o()V

    .line 134
    .line 135
    .line 136
    :cond_4
    iget-object p0, p0, Liau;->a:Ljava/lang/Object;

    .line 137
    .line 138
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 139
    .line 140
    check-cast v4, Lhvj;

    .line 141
    .line 142
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    iput-object v2, v4, Lhvj;->c:Lhvi;

    .line 146
    .line 147
    iget v2, v4, Lhvj;->b:I

    .line 148
    .line 149
    or-int/2addr v1, v2

    .line 150
    iput v1, v4, Lhvj;->b:I

    .line 151
    .line 152
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Lhvj;

    .line 157
    .line 158
    iget-object p1, p1, Licm;->a:Lhvs;

    .line 159
    .line 160
    check-cast p0, Liba;

    .line 161
    .line 162
    iget-object v1, p0, Liba;->e:Lhzw;

    .line 163
    .line 164
    invoke-interface {v1, p1, v0}, Lhzw;->l(Lhvs;Lhvj;)Lman;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    new-instance v0, Liaq;

    .line 169
    .line 170
    invoke-direct {v0, v3}, Liaq;-><init>(I)V

    .line 171
    .line 172
    .line 173
    iget-object p0, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 174
    .line 175
    invoke-static {p1, v0, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0

    .line 180
    :cond_5
    check-cast p1, Ljava/lang/Void;

    .line 181
    .line 182
    iget-object p1, p0, Liau;->a:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast p1, Liba;

    .line 185
    .line 186
    iget-object v0, p1, Liba;->l:Lhuz;

    .line 187
    .line 188
    invoke-interface {v0}, Lhuz;->B()V

    .line 189
    .line 190
    .line 191
    iget-object v0, p1, Liba;->c:Liet;

    .line 192
    .line 193
    const/16 v1, 0x408

    .line 194
    .line 195
    invoke-interface {v0, v1}, Liet;->k(I)V

    .line 196
    .line 197
    .line 198
    iget-object p1, p1, Liba;->d:Lhzv;

    .line 199
    .line 200
    iget-object p0, p0, Liau;->b:Ljava/lang/Object;

    .line 201
    .line 202
    iget-object v0, p1, Lhzv;->c:Lhzw;

    .line 203
    .line 204
    invoke-interface {v0}, Lhzw;->d()Lman;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    new-instance v1, Lhyv;

    .line 209
    .line 210
    const/16 v2, 0xc

    .line 211
    .line 212
    invoke-direct {v1, p1, p0, v2}, Lhyv;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 213
    .line 214
    .line 215
    invoke-static {v1}, Lkwy;->c(Llzc;)Llzc;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    invoke-virtual {p1, v0, p0}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    return-object p0

    .line 224
    :cond_6
    check-cast p1, Lhzu;

    .line 225
    .line 226
    sget-object v0, Lhzu;->b:Lhzu;

    .line 227
    .line 228
    if-ne p1, v0, :cond_7

    .line 229
    .line 230
    iget-object p1, p0, Liau;->b:Ljava/lang/Object;

    .line 231
    .line 232
    iget-object p0, p0, Liau;->a:Ljava/lang/Object;

    .line 233
    .line 234
    invoke-static {p1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    check-cast p1, Lhvj;

    .line 239
    .line 240
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    iget-object v2, p1, Lhvj;->d:Ljava/lang/String;

    .line 244
    .line 245
    iget v3, p1, Lhvj;->f:I

    .line 246
    .line 247
    iget-wide v4, p1, Lhvj;->s:J

    .line 248
    .line 249
    iget-object v6, p1, Lhvj;->t:Ljava/lang/String;

    .line 250
    .line 251
    check-cast p0, Liba;

    .line 252
    .line 253
    iget-object v0, p0, Liba;->c:Liet;

    .line 254
    .line 255
    const/16 v1, 0x40a

    .line 256
    .line 257
    invoke-interface/range {v0 .. v6}, Liet;->l(ILjava/lang/String;IJLjava/lang/String;)V

    .line 258
    .line 259
    .line 260
    :cond_7
    sget-object p0, Lmai;->a:Lman;

    .line 261
    .line 262
    return-object p0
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
