.class public final synthetic Libp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lmnz;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Licb;Lmns;Lhvw;I)V
    .locals 0

    .line 1
    iput p4, p0, Libp;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Libp;->b:Ljava/lang/Object;

    iput-object p2, p0, Libp;->a:Ljava/lang/Object;

    iput-object p3, p0, Libp;->c:Lmnz;

    return-void
.end method

.method public synthetic constructor <init>(Licb;Lmnz;Lmnz;I)V
    .locals 0

    .line 2
    iput p4, p0, Libp;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Libp;->a:Ljava/lang/Object;

    iput-object p2, p0, Libp;->b:Ljava/lang/Object;

    iput-object p3, p0, Libp;->c:Lmnz;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 6

    .line 1
    iget v0, p0, Libp;->d:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_a

    .line 5
    .line 6
    const/4 v2, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v0, v1, :cond_7

    .line 9
    .line 10
    if-eq v0, v3, :cond_3

    .line 11
    .line 12
    if-eq v0, v2, :cond_1

    .line 13
    .line 14
    check-cast p1, Landroid/net/Uri;

    .line 15
    .line 16
    iget-object p1, p0, Libp;->a:Ljava/lang/Object;

    .line 17
    .line 18
    sget-object v0, Lhvr;->c:Lhvr;

    .line 19
    .line 20
    check-cast p1, Lmns;

    .line 21
    .line 22
    iget-object v1, p1, Lmns;->b:Lmnz;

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
    invoke-virtual {p1}, Lmns;->o()V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v1, p0, Libp;->c:Lmnz;

    .line 34
    .line 35
    iget-object p0, p0, Libp;->b:Ljava/lang/Object;

    .line 36
    .line 37
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 38
    .line 39
    check-cast v2, Lhvy;

    .line 40
    .line 41
    sget-object v4, Lhvy;->a:Lhvy;

    .line 42
    .line 43
    iget v0, v0, Lhvr;->h:I

    .line 44
    .line 45
    iput v0, v2, Lhvy;->d:I

    .line 46
    .line 47
    iget v0, v2, Lhvy;->b:I

    .line 48
    .line 49
    or-int/2addr v0, v3

    .line 50
    iput v0, v2, Lhvy;->b:I

    .line 51
    .line 52
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lhvy;

    .line 57
    .line 58
    check-cast p0, Licb;

    .line 59
    .line 60
    iget-object p0, p0, Licb;->b:Licd;

    .line 61
    .line 62
    check-cast v1, Lhvw;

    .line 63
    .line 64
    invoke-interface {p0, v1, p1}, Licd;->h(Lhvw;Lhvy;)Lman;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_1
    check-cast p1, Lhuu;

    .line 70
    .line 71
    iget-object p1, p1, Lhuu;->a:Lhut;

    .line 72
    .line 73
    const-string v0, "%s: reVerifyFile lost or corrupted code %s"

    .line 74
    .line 75
    const-string v1, "SharedFileManager"

    .line 76
    .line 77
    invoke-static {v0, v1, p1}, Liey;->e(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Libp;->b:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p1, Lmnz;

    .line 83
    .line 84
    invoke-virtual {p1}, Lmnz;->toBuilder()Lmns;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    sget-object v0, Lhvr;->f:Lhvr;

    .line 89
    .line 90
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 91
    .line 92
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-nez v1, :cond_2

    .line 97
    .line 98
    invoke-virtual {p1}, Lmns;->o()V

    .line 99
    .line 100
    .line 101
    :cond_2
    iget-object v1, p0, Libp;->c:Lmnz;

    .line 102
    .line 103
    iget-object p0, p0, Libp;->a:Ljava/lang/Object;

    .line 104
    .line 105
    iget-object v4, p1, Lmns;->b:Lmnz;

    .line 106
    .line 107
    check-cast v4, Lhvy;

    .line 108
    .line 109
    iget v0, v0, Lhvr;->h:I

    .line 110
    .line 111
    iput v0, v4, Lhvy;->d:I

    .line 112
    .line 113
    iget v0, v4, Lhvy;->b:I

    .line 114
    .line 115
    or-int/2addr v0, v3

    .line 116
    iput v0, v4, Lhvy;->b:I

    .line 117
    .line 118
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Lhvy;

    .line 123
    .line 124
    check-cast p0, Licb;

    .line 125
    .line 126
    iget-object v0, p0, Licb;->b:Licd;

    .line 127
    .line 128
    check-cast v1, Lhvw;

    .line 129
    .line 130
    invoke-interface {v0, v1, p1}, Licd;->h(Lhvw;Lhvy;)Lman;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-static {p1}, Lihe;->d(Lman;)Lihe;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance v0, Libz;

    .line 139
    .line 140
    invoke-direct {v0, v2}, Libz;-><init>(I)V

    .line 141
    .line 142
    .line 143
    iget-object p0, p0, Licb;->j:Ljava/util/concurrent/Executor;

    .line 144
    .line 145
    invoke-virtual {p1, v0, p0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    return-object p0

    .line 150
    :cond_3
    check-cast p1, Landroid/net/Uri;

    .line 151
    .line 152
    if-eqz p1, :cond_6

    .line 153
    .line 154
    iget-object v0, p0, Libp;->b:Ljava/lang/Object;

    .line 155
    .line 156
    iget-object v1, p0, Libp;->a:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v0, Lhvy;

    .line 159
    .line 160
    iget-boolean v0, v0, Lhvy;->e:Z

    .line 161
    .line 162
    if-eqz v0, :cond_5

    .line 163
    .line 164
    check-cast v1, Licb;

    .line 165
    .line 166
    iget-object p0, v1, Licb;->l:Lnzn;

    .line 167
    .line 168
    invoke-virtual {p0, p1}, Lnzn;->o(Landroid/net/Uri;)Z

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    if-eqz p0, :cond_4

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_4
    invoke-static {}, Lhuu;->a()Lkob;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    sget-object p1, Lhut;->A:Lhut;

    .line 180
    .line 181
    iput-object p1, p0, Lkob;->d:Ljava/lang/Object;

    .line 182
    .line 183
    invoke-virtual {p0}, Lkob;->a()Lhuu;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    throw p0

    .line 188
    :cond_5
    iget-object p0, p0, Libp;->c:Lmnz;

    .line 189
    .line 190
    check-cast v1, Licb;

    .line 191
    .line 192
    iget-object v0, v1, Licb;->l:Lnzn;

    .line 193
    .line 194
    check-cast p0, Lhvh;

    .line 195
    .line 196
    iget-object v1, p0, Lhvh;->g:Ljava/lang/String;

    .line 197
    .line 198
    invoke-static {v0, p0, p1, v1}, Liei;->c(Lnzn;Lhvh;Landroid/net/Uri;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :goto_0
    sget-object p0, Lmai;->a:Lman;

    .line 202
    .line 203
    return-object p0

    .line 204
    :cond_6
    invoke-static {}, Lhuu;->a()Lkob;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    sget-object p1, Lhut;->A:Lhut;

    .line 209
    .line 210
    iput-object p1, p0, Lkob;->d:Ljava/lang/Object;

    .line 211
    .line 212
    invoke-virtual {p0}, Lkob;->a()Lhuu;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    throw p0

    .line 217
    :cond_7
    check-cast p1, Lhvy;

    .line 218
    .line 219
    iget v0, p1, Lhvy;->d:I

    .line 220
    .line 221
    invoke-static {v0}, Lhvr;->b(I)Lhvr;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    if-nez v0, :cond_8

    .line 226
    .line 227
    sget-object v0, Lhvr;->a:Lhvr;

    .line 228
    .line 229
    :cond_8
    sget-object v1, Lhvr;->e:Lhvr;

    .line 230
    .line 231
    if-eq v0, v1, :cond_9

    .line 232
    .line 233
    sget-object p0, Lmai;->a:Lman;

    .line 234
    .line 235
    goto :goto_1

    .line 236
    :cond_9
    iget-object v0, p0, Libp;->c:Lmnz;

    .line 237
    .line 238
    iget-object v1, p0, Libp;->b:Ljava/lang/Object;

    .line 239
    .line 240
    iget-object p0, p0, Libp;->a:Ljava/lang/Object;

    .line 241
    .line 242
    check-cast p0, Licb;

    .line 243
    .line 244
    move-object v4, v1

    .line 245
    check-cast v4, Lhvw;

    .line 246
    .line 247
    invoke-virtual {p0, v4}, Licb;->d(Lhvw;)Lman;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    invoke-static {v4}, Lihe;->d(Lman;)Lihe;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    new-instance v5, Libp;

    .line 256
    .line 257
    invoke-direct {v5, p0, p1, v0, v3}, Libp;-><init>(Licb;Lmnz;Lmnz;I)V

    .line 258
    .line 259
    .line 260
    iget-object v0, p0, Licb;->j:Ljava/util/concurrent/Executor;

    .line 261
    .line 262
    invoke-virtual {v4, v5, v0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    new-instance v3, Libp;

    .line 267
    .line 268
    check-cast v1, Lmnz;

    .line 269
    .line 270
    invoke-direct {v3, p0, p1, v1, v2}, Libp;-><init>(Licb;Lmnz;Lmnz;I)V

    .line 271
    .line 272
    .line 273
    iget-object p0, p0, Licb;->j:Ljava/util/concurrent/Executor;

    .line 274
    .line 275
    const-class p1, Lhuu;

    .line 276
    .line 277
    invoke-virtual {v0, p1, v3, p0}, Lihe;->b(Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    :goto_1
    return-object p0

    .line 282
    :cond_a
    iget-object v0, p0, Libp;->b:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast p1, Ljava/lang/String;

    .line 285
    .line 286
    check-cast v0, Lhvw;

    .line 287
    .line 288
    iget v0, v0, Lhvw;->f:I

    .line 289
    .line 290
    invoke-static {v0}, La;->C(I)I

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-nez v0, :cond_b

    .line 295
    .line 296
    goto :goto_2

    .line 297
    :cond_b
    move v1, v0

    .line 298
    :goto_2
    iget-object v0, p0, Libp;->c:Lmnz;

    .line 299
    .line 300
    iget-object p0, p0, Libp;->a:Ljava/lang/Object;

    .line 301
    .line 302
    check-cast v0, Lhvh;

    .line 303
    .line 304
    iget-object v0, v0, Lhvh;->g:Ljava/lang/String;

    .line 305
    .line 306
    check-cast p0, Licb;

    .line 307
    .line 308
    invoke-virtual {p0, v1, p1, v0}, Licb;->i(ILjava/lang/String;Ljava/lang/String;)Lman;

    .line 309
    .line 310
    .line 311
    move-result-object p0

    .line 312
    return-object p0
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
