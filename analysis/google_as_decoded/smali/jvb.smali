.class public final synthetic Ljvb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljvb;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 2

    .line 1
    iget v0, p0, Ljvb;->a:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
    .line 23
    .line 24
    .line 25
.end method

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget p0, p0, Ljvb;->a:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p0, :cond_8

    .line 5
    .line 6
    if-eq p0, v0, :cond_7

    .line 7
    .line 8
    check-cast p1, Ljtq;

    .line 9
    .line 10
    iget-object p0, p1, Ljtq;->c:Lmoo;

    .line 11
    .line 12
    invoke-interface {p0}, Lmoo;->size()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    add-int/lit8 p0, p0, -0x1

    .line 17
    .line 18
    iget-object v1, p1, Ljtq;->c:Lmoo;

    .line 19
    .line 20
    invoke-interface {v1, p0}, Lmoo;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/lang/String;

    .line 25
    .line 26
    new-instance v1, Landroid/speech/RecognitionPart$Builder;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Landroid/speech/RecognitionPart$Builder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p1, Ljtq;->c:Lmoo;

    .line 32
    .line 33
    invoke-interface {p0}, Lmoo;->size()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    const/4 v2, 0x0

    .line 38
    const/4 v3, 0x2

    .line 39
    if-ne p0, v3, :cond_0

    .line 40
    .line 41
    iget-object p0, p1, Ljtq;->c:Lmoo;

    .line 42
    .line 43
    invoke-interface {p0, v2}, Lmoo;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v1, p0}, Landroid/speech/RecognitionPart$Builder;->setFormattedText(Ljava/lang/String;)Landroid/speech/RecognitionPart$Builder;

    .line 50
    .line 51
    .line 52
    :cond_0
    iget p0, p1, Ljtq;->b:I

    .line 53
    .line 54
    and-int/2addr p0, v0

    .line 55
    if-eqz p0, :cond_1

    .line 56
    .line 57
    iget-wide v4, p1, Ljtq;->d:J

    .line 58
    .line 59
    invoke-virtual {v1, v4, v5}, Landroid/speech/RecognitionPart$Builder;->setTimestampMillis(J)Landroid/speech/RecognitionPart$Builder;

    .line 60
    .line 61
    .line 62
    :cond_1
    iget p0, p1, Ljtq;->b:I

    .line 63
    .line 64
    and-int/2addr p0, v3

    .line 65
    if-eqz p0, :cond_6

    .line 66
    .line 67
    iget p0, p1, Ljtq;->e:I

    .line 68
    .line 69
    invoke-static {p0}, La;->B(I)I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_2

    .line 74
    .line 75
    move p0, v0

    .line 76
    :cond_2
    add-int/lit8 p0, p0, -0x1

    .line 77
    .line 78
    if-eqz p0, :cond_4

    .line 79
    .line 80
    if-eq p0, v0, :cond_5

    .line 81
    .line 82
    if-eq p0, v3, :cond_3

    .line 83
    .line 84
    const/4 v0, 0x3

    .line 85
    if-eq p0, v0, :cond_5

    .line 86
    .line 87
    const/4 v0, 0x4

    .line 88
    if-eq p0, v0, :cond_5

    .line 89
    .line 90
    const/4 v0, 0x5

    .line 91
    goto :goto_0

    .line 92
    :cond_3
    move v0, v3

    .line 93
    goto :goto_0

    .line 94
    :cond_4
    move v0, v2

    .line 95
    :cond_5
    :goto_0
    invoke-virtual {v1, v0}, Landroid/speech/RecognitionPart$Builder;->setConfidenceLevel(I)Landroid/speech/RecognitionPart$Builder;

    .line 96
    .line 97
    .line 98
    :cond_6
    invoke-virtual {v1}, Landroid/speech/RecognitionPart$Builder;->build()Landroid/speech/RecognitionPart;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :cond_7
    check-cast p1, Lmxq;

    .line 104
    .line 105
    iget p0, p1, Lmxq;->b:I

    .line 106
    .line 107
    iget v0, p1, Lmxq;->c:I

    .line 108
    .line 109
    new-instance v1, Ljava/util/ArrayList;

    .line 110
    .line 111
    iget-object p1, p1, Lmxq;->d:Lmoo;

    .line 112
    .line 113
    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 114
    .line 115
    .line 116
    new-instance p1, Ljss;

    .line 117
    .line 118
    invoke-direct {p1, p0, v0, v1}, Ljss;-><init>(IILjava/util/ArrayList;)V

    .line 119
    .line 120
    .line 121
    return-object p1

    .line 122
    :cond_8
    check-cast p1, Lmxr;

    .line 123
    .line 124
    iget-object p0, p1, Lmxr;->c:Lmoo;

    .line 125
    .line 126
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    new-instance p1, Ljvb;

    .line 131
    .line 132
    invoke-direct {p1, v0}, Ljvb;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    sget p1, Llgq;->d:I

    .line 140
    .line 141
    sget-object p1, Lled;->a:Lj$/util/stream/Collector;

    .line 142
    .line 143
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    check-cast p0, Llgq;

    .line 148
    .line 149
    sget p1, Ljsv;->b:I

    .line 150
    .line 151
    new-instance p1, Ljsv;

    .line 152
    .line 153
    invoke-direct {p1, p0}, Ljsv;-><init>(Llgq;)V

    .line 154
    .line 155
    .line 156
    new-instance p0, Landroid/os/Bundle;

    .line 157
    .line 158
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 159
    .line 160
    .line 161
    iget-object p1, p1, Ljsv;->a:Llgq;

    .line 162
    .line 163
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    new-instance v0, Ljst;

    .line 168
    .line 169
    invoke-direct {v0}, Ljst;-><init>()V

    .line 170
    .line 171
    .line 172
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    new-instance v0, Ljsu;

    .line 177
    .line 178
    invoke-direct {v0}, Ljsu;-><init>()V

    .line 179
    .line 180
    .line 181
    invoke-static {v0}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    check-cast p1, Ljava/util/ArrayList;

    .line 190
    .line 191
    const-string v0, "alternative_spans"

    .line 192
    .line 193
    invoke-virtual {p0, v0, p1}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 194
    .line 195
    .line 196
    return-object p0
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

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 2

    .line 1
    iget v0, p0, Ljvb;->a:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
    .line 23
    .line 24
    .line 25
.end method
