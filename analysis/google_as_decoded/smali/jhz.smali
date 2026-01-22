.class public final synthetic Ljhz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljhr;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljgz;


# direct methods
.method public synthetic constructor <init>(Ljhr;Ljava/lang/String;Ljgz;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljhz;->a:Ljhr;

    .line 5
    .line 6
    iput-object p2, p0, Ljhz;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Ljhz;->c:Ljgz;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 12

    .line 1
    iget-object v6, p0, Ljhz;->a:Ljhr;

    .line 2
    .line 3
    iget-boolean v0, v6, Ljhr;->f:Z

    .line 4
    .line 5
    check-cast p1, Ljava/util/List;

    .line 6
    .line 7
    const-string v7, ""

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {v7}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    sget v0, Llgq;->d:I

    .line 16
    .line 17
    new-instance v8, Llgl;

    .line 18
    .line 19
    invoke-direct {v8}, Llgl;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :cond_1
    :goto_0
    iget-object v9, p0, Ljhz;->c:Ljgz;

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    iget-object v0, p0, Ljhz;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    move-object v4, v1

    .line 41
    check-cast v4, Ljava/lang/String;

    .line 42
    .line 43
    sget-object v1, Ljic;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 44
    .line 45
    new-instance v2, Lkzj;

    .line 46
    .line 47
    invoke-direct {v2, v0, v4}, Lkzj;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v1, v2}, Ljava/util/concurrent/ConcurrentMap;->containsKey(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    iget-boolean v1, v6, Ljhr;->d:Z

    .line 57
    .line 58
    new-instance v2, Lnzn;

    .line 59
    .line 60
    invoke-direct {v2, v9, v0, v4, v1}, Lnzn;-><init>(Ljgz;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    iget-boolean v0, v6, Ljhr;->e:Z

    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    iget-object v0, v9, Ljgz;->b:Landroid/content/Context;

    .line 68
    .line 69
    iget-object v1, v6, Ljhr;->c:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v0}, Ljhw;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0, v1, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move-object v0, v4

    .line 81
    :goto_1
    iget-object v1, v2, Lnzn;->c:Ljava/lang/Object;

    .line 82
    .line 83
    iget-object v3, v2, Lnzn;->a:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v1, Ljgz;

    .line 86
    .line 87
    invoke-virtual {v1}, Ljgz;->d()Lico;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object v1, v1, Lico;->a:Ljava/lang/Object;

    .line 95
    .line 96
    new-instance v5, Lnzi;

    .line 97
    .line 98
    const/4 v10, 0x0

    .line 99
    invoke-direct {v5, v10}, Lnzi;-><init>([B)V

    .line 100
    .line 101
    .line 102
    new-instance v10, Lhob;

    .line 103
    .line 104
    check-cast v3, Ljava/lang/String;

    .line 105
    .line 106
    invoke-direct {v10, v3, v0}, Lhob;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iput-object v10, v5, Lnzi;->b:Ljava/lang/Object;

    .line 110
    .line 111
    invoke-virtual {v5}, Lnzi;->d()Lhlf;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v1, Lhjr;

    .line 116
    .line 117
    invoke-virtual {v1, v0}, Lhjr;->b(Lhlf;)Lhpd;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    sget-object v1, Llzj;->a:Llzj;

    .line 122
    .line 123
    new-instance v3, Lhph;

    .line 124
    .line 125
    invoke-direct {v3}, Lhph;-><init>()V

    .line 126
    .line 127
    .line 128
    check-cast v0, Lhph;

    .line 129
    .line 130
    iget-object v5, v0, Lhph;->f:Lnvp;

    .line 131
    .line 132
    new-instance v10, Lhox;

    .line 133
    .line 134
    invoke-direct {v10, v1, v3}, Lhox;-><init>(Ljava/util/concurrent/Executor;Lhph;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v5, v10}, Lnvp;->c(Lhpe;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Lhph;->e()V

    .line 141
    .line 142
    .line 143
    invoke-static {v3}, Lico;->h(Lhpd;)Lman;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    new-instance v1, Ljid;

    .line 148
    .line 149
    invoke-direct {v1}, Ljid;-><init>()V

    .line 150
    .line 151
    .line 152
    iget-object v3, v2, Lnzn;->c:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v3, Ljgz;

    .line 155
    .line 156
    invoke-virtual {v3}, Ljgz;->b()Lmar;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-static {v0, v1, v3}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-static {v3}, Lmaf;->q(Lman;)Lmaf;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-static {v2}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    new-instance v1, Ljhx;

    .line 172
    .line 173
    invoke-direct {v1, v2}, Ljhx;-><init>(Lnzn;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v9}, Ljgz;->b()Lmar;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-static {v0, v1, v2}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 181
    .line 182
    .line 183
    move-result-object v10

    .line 184
    new-instance v11, Ljib;

    .line 185
    .line 186
    const/4 v5, 0x1

    .line 187
    move-object v0, v11

    .line 188
    move-object v1, v9

    .line 189
    move-object v2, v3

    .line 190
    move-object v3, v6

    .line 191
    invoke-direct/range {v0 .. v5}, Ljib;-><init>(Ljgz;Lman;Ljhr;Ljava/lang/String;I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v9}, Ljgz;->b()Lmar;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-static {v10, v11, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v8, v0}, Llgl;->h(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_0

    .line 206
    .line 207
    :cond_3
    invoke-virtual {v8}, Llgl;->g()Llgq;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    invoke-static {p0}, Lmgb;->S(Ljava/lang/Iterable;)Lngw;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    new-instance p1, Ljhy;

    .line 216
    .line 217
    invoke-direct {p1}, Ljhy;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v9}, Ljgz;->b()Lmar;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {p0, p1, v0}, Lngw;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    return-object p0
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
