.class public final synthetic Lfbr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lfce;Ljava/util/Map;I)V
    .locals 0

    .line 1
    iput p3, p0, Lfbr;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfbr;->b:Ljava/lang/Object;

    iput-object p2, p0, Lfbr;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Lfbr;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfbr;->a:Ljava/lang/Object;

    iput-object p2, p0, Lfbr;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 10

    .line 1
    iget v0, p0, Lfbr;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    check-cast p1, Lcom/google/android/apps/miphone/aiai/people/common/shortcut/Shortcut;

    .line 12
    .line 13
    iget-object v0, p0, Lfbr;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lfcd;

    .line 16
    .line 17
    iget v1, v0, Lfcd;->b:F

    .line 18
    .line 19
    const v2, 0x3f733333    # 0.95f

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v2}, Lfce;->c(FF)F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iput v1, v0, Lfcd;->b:F

    .line 27
    .line 28
    iget-object p0, p0, Lfbr;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, Lfce;

    .line 31
    .line 32
    iget-object p0, p0, Lfce;->l:Lhdy;

    .line 33
    .line 34
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lggi;

    .line 39
    .line 40
    iget-boolean p0, p0, Lggi;->b:Z

    .line 41
    .line 42
    sget-object v1, Lflu;->a:Llph;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/google/android/apps/miphone/aiai/people/common/shortcut/Shortcut;->getShortcutId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {p1}, Lcom/google/android/apps/miphone/aiai/people/common/shortcut/Shortcut;->getAppId()Lgaq;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object p1, p1, Lgaq;->a:Ljava/lang/String;

    .line 53
    .line 54
    iget v0, v0, Lfcd;->b:F

    .line 55
    .line 56
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    filled-new-array {v2, p1, v0}, [Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v0, "Promoted priority conversation shortcut, Id: %s, packageName:%s, new score:%.2f"

    .line 65
    .line 66
    invoke-static {p0, v1, v0, p1}, Lgbt;->c(ZLlph;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_0
    check-cast p1, Lewq;

    .line 71
    .line 72
    iget-object v0, p1, Lewq;->b:Lewi;

    .line 73
    .line 74
    invoke-static {v0}, Lfce;->f(Lewi;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v2, p0, Lfbr;->a:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Lfcc;

    .line 85
    .line 86
    iget-object v2, p1, Lewq;->f:Lewz;

    .line 87
    .line 88
    sget-object v3, Lewz;->c:Lewz;

    .line 89
    .line 90
    invoke-virtual {v3, v2}, Lewz;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_1

    .line 95
    .line 96
    iget-object p0, p0, Lfbr;->b:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_1
    iget p0, v0, Lfcc;->b:I

    .line 103
    .line 104
    add-int/2addr p0, v1

    .line 105
    iput p0, v0, Lfcc;->b:I

    .line 106
    .line 107
    :goto_0
    iget-object p0, v0, Lfcc;->d:Ljava/lang/Object;

    .line 108
    .line 109
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_2
    check-cast p1, Lfcd;

    .line 114
    .line 115
    iget-object v0, p1, Lfcd;->a:Lewi;

    .line 116
    .line 117
    invoke-static {v0}, Lfce;->f(Lewi;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    iget-object v1, p0, Lfbr;->a:Ljava/lang/Object;

    .line 122
    .line 123
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Lfcc;

    .line 128
    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    iget-object p0, p0, Lfbr;->b:Ljava/lang/Object;

    .line 132
    .line 133
    iget v1, p1, Lfcd;->b:F

    .line 134
    .line 135
    iput v1, v0, Lfcc;->a:F

    .line 136
    .line 137
    check-cast p0, Lfce;

    .line 138
    .line 139
    iget-object p0, p0, Lfce;->l:Lhdy;

    .line 140
    .line 141
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    check-cast p0, Lggi;

    .line 146
    .line 147
    iget-boolean p0, p0, Lggi;->b:Z

    .line 148
    .line 149
    sget-object v0, Lflu;->a:Llph;

    .line 150
    .line 151
    iget-object v1, p1, Lfcd;->a:Lewi;

    .line 152
    .line 153
    invoke-virtual {v1}, Lewi;->d()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    iget p1, p1, Lfcd;->b:F

    .line 158
    .line 159
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    filled-new-array {v1, p1}, [Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    const-string v1, "Direct share component: %s, base score:%.2f"

    .line 168
    .line 169
    invoke-static {p0, v0, v1, p1}, Lgbt;->c(ZLlph;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    :cond_3
    return-void

    .line 173
    :cond_4
    check-cast p1, Lewi;

    .line 174
    .line 175
    invoke-static {p1}, Lfce;->f(Lewi;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    iget-object v1, p0, Lfbr;->a:Ljava/lang/Object;

    .line 180
    .line 181
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-nez v2, :cond_5

    .line 186
    .line 187
    iget-object p0, p0, Lfbr;->b:Ljava/lang/Object;

    .line 188
    .line 189
    new-instance v2, Lfcc;

    .line 190
    .line 191
    invoke-direct {v2}, Lfcc;-><init>()V

    .line 192
    .line 193
    .line 194
    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    iget-object v5, p1, Lewi;->b:Ljava/lang/String;

    .line 198
    .line 199
    new-instance v2, Lewi;

    .line 200
    .line 201
    sget-object v4, Levx;->b:Levx;

    .line 202
    .line 203
    invoke-static {p1}, Lfce;->e(Lewi;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    iget v7, p1, Lewi;->d:I

    .line 208
    .line 209
    const/4 v8, 0x0

    .line 210
    const/4 v9, 0x0

    .line 211
    move-object v3, v2

    .line 212
    invoke-direct/range {v3 .. v9}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;F)V

    .line 213
    .line 214
    .line 215
    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    :cond_5
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    check-cast p0, Lfcc;

    .line 223
    .line 224
    iget-object p0, p0, Lfcc;->c:Ljava/lang/Object;

    .line 225
    .line 226
    new-instance v0, Lfcd;

    .line 227
    .line 228
    const/4 v1, 0x0

    .line 229
    invoke-direct {v0, p1, v1}, Lfcd;-><init>(Lewi;F)V

    .line 230
    .line 231
    .line 232
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 2

    .line 1
    iget v0, p0, Lfbr;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_2
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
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
.end method
