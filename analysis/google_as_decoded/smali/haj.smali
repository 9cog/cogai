.class public final synthetic Lhaj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Predicate;


# instance fields
.field public final synthetic a:Lhao;

.field public final synthetic b:Lhal;

.field public final synthetic c:Lhal;


# direct methods
.method public synthetic constructor <init>(Lhao;Lhal;Lhal;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhaj;->a:Lhao;

    .line 5
    .line 6
    iput-object p2, p0, Lhaj;->b:Lhal;

    .line 7
    .line 8
    iput-object p3, p0, Lhaj;->c:Lhal;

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
.method public final synthetic and(Ljava/util/function/Predicate;)Ljava/util/function/Predicate;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Predicate$-CC;->$default$and(Ljava/util/function/Predicate;Ljava/util/function/Predicate;)Ljava/util/function/Predicate;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final synthetic negate()Ljava/util/function/Predicate;
    .locals 0

    .line 1
    invoke-static {p0}, Lj$/util/function/Predicate$-CC;->$default$negate(Ljava/util/function/Predicate;)Ljava/util/function/Predicate;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
.end method

.method public final synthetic or(Ljava/util/function/Predicate;)Ljava/util/function/Predicate;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Predicate$-CC;->$default$or(Ljava/util/function/Predicate;Ljava/util/function/Predicate;)Ljava/util/function/Predicate;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final test(Ljava/lang/Object;)Z
    .locals 8

    .line 1
    check-cast p1, Lhal;

    .line 2
    .line 3
    iget-object v0, p1, Lhal;->e:Landroid/graphics/Rect;

    .line 4
    .line 5
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 6
    .line 7
    iget-object v1, p0, Lhaj;->b:Lhal;

    .line 8
    .line 9
    iget-object v1, v1, Lhal;->e:Landroid/graphics/Rect;

    .line 10
    .line 11
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v3, "selectMessages"

    .line 15
    .line 16
    const-string v4, "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer"

    .line 17
    .line 18
    const-string v5, "ViewTypeAnalyzer.java"

    .line 19
    .line 20
    if-gt v0, v1, :cond_0

    .line 21
    .line 22
    sget-object p0, Lhao;->a:Llph;

    .line 23
    .line 24
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const/16 v0, 0x14b

    .line 29
    .line 30
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Llpe;

    .line 35
    .line 36
    iget-object v0, p1, Lhal;->f:Lhdg;

    .line 37
    .line 38
    invoke-virtual {v0}, Lhdg;->b()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object p1, p1, Lhal;->f:Lhdg;

    .line 43
    .line 44
    invoke-virtual {p1}, Lhdg;->d()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string v1, "[ViewTypeAnalyzer] Messages must below title: %s, %s"

    .line 49
    .line 50
    invoke-interface {p0, v1, v0, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_1

    .line 54
    .line 55
    :cond_0
    iget-object v0, p0, Lhaj;->a:Lhao;

    .line 56
    .line 57
    iget-object v1, p1, Lhal;->e:Landroid/graphics/Rect;

    .line 58
    .line 59
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 60
    .line 61
    iget-object v6, p1, Lhal;->e:Landroid/graphics/Rect;

    .line 62
    .line 63
    iget v6, v6, Landroid/graphics/Rect;->right:I

    .line 64
    .line 65
    add-int/2addr v1, v6

    .line 66
    iget-object v6, v0, Lhao;->d:Landroid/graphics/Rect;

    .line 67
    .line 68
    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    sub-int/2addr v1, v6

    .line 73
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const/4 v6, 0x1

    .line 78
    if-gt v1, v6, :cond_1

    .line 79
    .line 80
    sget-object p0, Lhao;->a:Llph;

    .line 81
    .line 82
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const/16 v0, 0x158

    .line 87
    .line 88
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Llpe;

    .line 93
    .line 94
    iget-object v0, p1, Lhal;->f:Lhdg;

    .line 95
    .line 96
    invoke-virtual {v0}, Lhdg;->b()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object p1, p1, Lhal;->f:Lhdg;

    .line 101
    .line 102
    invoke-virtual {p1}, Lhdg;->d()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const-string v1, "[ViewTypeAnalyzer] Messages are not middle aligned: %s, %s"

    .line 107
    .line 108
    invoke-interface {p0, v1, v0, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto/16 :goto_1

    .line 112
    .line 113
    :cond_1
    iget-object v1, v0, Lhao;->e:Lmfj;

    .line 114
    .line 115
    sget-object v7, Lmfj;->c:Lmfj;

    .line 116
    .line 117
    if-ne v1, v7, :cond_2

    .line 118
    .line 119
    iget-object v1, p1, Lhal;->e:Landroid/graphics/Rect;

    .line 120
    .line 121
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 122
    .line 123
    iget v7, v0, Lhao;->f:I

    .line 124
    .line 125
    if-ge v1, v7, :cond_2

    .line 126
    .line 127
    sget-object p0, Lhao;->a:Llph;

    .line 128
    .line 129
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    const/16 v0, 0x161

    .line 134
    .line 135
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    check-cast p0, Llpe;

    .line 140
    .line 141
    iget-object v0, p1, Lhal;->f:Lhdg;

    .line 142
    .line 143
    invoke-virtual {v0}, Lhdg;->b()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    iget-object p1, p1, Lhal;->f:Lhdg;

    .line 148
    .line 149
    invoke-virtual {p1}, Lhdg;->d()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    const-string v1, "[ViewTypeAnalyzer] Messages should be in the conversation view: %s, %s"

    .line 154
    .line 155
    invoke-interface {p0, v1, v0, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_2
    iget-object v0, v0, Lhao;->e:Lmfj;

    .line 160
    .line 161
    sget-object v1, Lmfj;->b:Lmfj;

    .line 162
    .line 163
    if-ne v0, v1, :cond_3

    .line 164
    .line 165
    iget v0, p1, Lhal;->c:I

    .line 166
    .line 167
    const/4 v1, -0x1

    .line 168
    if-ne v0, v1, :cond_3

    .line 169
    .line 170
    iget v0, p1, Lhal;->b:I

    .line 171
    .line 172
    if-eq v0, v1, :cond_3

    .line 173
    .line 174
    sget-object p0, Lhao;->a:Llph;

    .line 175
    .line 176
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    const/16 v0, 0x16b

    .line 181
    .line 182
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    check-cast p0, Llpe;

    .line 187
    .line 188
    iget-object v0, p1, Lhal;->f:Lhdg;

    .line 189
    .line 190
    invoke-virtual {v0}, Lhdg;->b()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    iget-object p1, p1, Lhal;->f:Lhdg;

    .line 195
    .line 196
    invoke-virtual {p1}, Lhdg;->d()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    const-string v1, "[ViewTypeAnalyzer] If in single view, the depth to full width must exist and lower than the depth to root: %s, %s"

    .line 201
    .line 202
    invoke-interface {p0, v1, v0, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_3
    iget-object p0, p0, Lhaj;->c:Lhal;

    .line 207
    .line 208
    if-eqz p0, :cond_5

    .line 209
    .line 210
    iget-object v0, p1, Lhal;->e:Landroid/graphics/Rect;

    .line 211
    .line 212
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 213
    .line 214
    iget-object p0, p0, Lhal;->e:Landroid/graphics/Rect;

    .line 215
    .line 216
    iget p0, p0, Landroid/graphics/Rect;->top:I

    .line 217
    .line 218
    if-ge v0, p0, :cond_4

    .line 219
    .line 220
    goto :goto_0

    .line 221
    :cond_4
    sget-object p0, Lhao;->a:Llph;

    .line 222
    .line 223
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    const/16 v0, 0x175

    .line 228
    .line 229
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    check-cast p0, Llpe;

    .line 234
    .line 235
    iget-object v0, p1, Lhal;->f:Lhdg;

    .line 236
    .line 237
    invoke-virtual {v0}, Lhdg;->b()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    iget-object p1, p1, Lhal;->f:Lhdg;

    .line 242
    .line 243
    invoke-virtual {p1}, Lhdg;->d()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    const-string v1, "[ViewTypeAnalyzer] Messages must above the message edit box: %s, %s"

    .line 248
    .line 249
    invoke-interface {p0, v1, v0, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    return v2

    .line 253
    :cond_5
    :goto_0
    move v2, v6

    .line 254
    :goto_1
    return v2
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
