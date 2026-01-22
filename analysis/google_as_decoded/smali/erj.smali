.class final Lerj;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Lerm;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lerm;Loei;I)V
    .locals 0

    .line 1
    iput p3, p0, Lerj;->c:I

    iput-object p1, p0, Lerj;->b:Lerm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lerm;Loei;I[B)V
    .locals 0

    .line 2
    iput p3, p0, Lerj;->c:I

    iput-object p1, p0, Lerj;->b:Lerm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lerm;Loei;I[C)V
    .locals 0

    .line 3
    iput p3, p0, Lerj;->c:I

    iput-object p1, p0, Lerj;->b:Lerm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lerj;->c:I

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
    check-cast p1, Lokh;

    .line 9
    .line 10
    check-cast p2, Loei;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Locn;->a:Locn;

    .line 17
    .line 18
    check-cast p0, Lerj;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lerj;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    check-cast p1, Lokh;

    .line 26
    .line 27
    check-cast p2, Loei;

    .line 28
    .line 29
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object p1, Locn;->a:Locn;

    .line 34
    .line 35
    check-cast p0, Lerj;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lerj;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_1
    check-cast p1, Lokh;

    .line 43
    .line 44
    check-cast p2, Loei;

    .line 45
    .line 46
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object p1, Locn;->a:Locn;

    .line 51
    .line 52
    check-cast p0, Lerj;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lerj;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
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
.end method

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Lerj;->c:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_9

    .line 5
    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    sget-object v0, Loeq;->a:Loeq;

    .line 9
    .line 10
    iget v2, p0, Lerj;->a:I

    .line 11
    .line 12
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lerj;->b:Lerm;

    .line 19
    .line 20
    iput v1, p0, Lerj;->a:I

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Lerm;->a(Loei;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-ne p0, v0, :cond_1

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 33
    .line 34
    iget v2, p0, Lerj;->a:I

    .line 35
    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v1, :cond_3

    .line 39
    .line 40
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_5

    .line 44
    .line 45
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_4
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lerj;->b:Lerm;

    .line 53
    .line 54
    iput v1, p0, Lerj;->a:I

    .line 55
    .line 56
    invoke-virtual {p1, p0}, Lerm;->a(Loei;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-ne p1, v0, :cond_5

    .line 61
    .line 62
    goto/16 :goto_4

    .line 63
    .line 64
    :cond_5
    :goto_1
    iget-object p1, p0, Lerj;->b:Lerm;

    .line 65
    .line 66
    iget-object p1, p1, Lerm;->b:Lhdy;

    .line 67
    .line 68
    invoke-interface {p1}, Lhdy;->f()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lexb;

    .line 73
    .line 74
    iget-boolean p1, p1, Lexb;->P:Z

    .line 75
    .line 76
    if-eqz p1, :cond_8

    .line 77
    .line 78
    iget-object p1, p0, Lerj;->b:Lerm;

    .line 79
    .line 80
    const/4 v1, 0x2

    .line 81
    iput v1, p0, Lerj;->a:I

    .line 82
    .line 83
    monitor-enter p1

    .line 84
    :try_start_0
    iget-object p0, p1, Lerm;->f:Ljava/util/List;

    .line 85
    .line 86
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 87
    .line 88
    .line 89
    iget-object v1, p1, Lerm;->h:Lfjp;

    .line 90
    .line 91
    const-string v2, "getUserProfiles(...)"

    .line 92
    .line 93
    iget-object v3, v1, Lfjp;->a:Landroid/os/UserManager;

    .line 94
    .line 95
    invoke-virtual {v3}, Landroid/os/UserManager;->getUserProfiles()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-static {v3, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    new-instance v2, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_6

    .line 116
    .line 117
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    check-cast v4, Landroid/os/UserHandle;

    .line 122
    .line 123
    iget-object v5, v1, Lfjp;->d:Landroid/appwidget/AppWidgetManager;

    .line 124
    .line 125
    invoke-virtual {v5, v4}, Landroid/appwidget/AppWidgetManager;->getInstalledProvidersForProfile(Landroid/os/UserHandle;)Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    const-string v5, "getInstalledProvidersForProfile(...)"

    .line 130
    .line 131
    invoke-static {v4, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v2, v4}, Lobr;->aA(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 135
    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_6
    new-instance v1, Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-static {v2}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    if-eqz v3, :cond_7

    .line 156
    .line 157
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    check-cast v3, Landroid/appwidget/AppWidgetProviderInfo;

    .line 162
    .line 163
    sget-object v4, Lj$/time/Instant;->EPOCH:Lj$/time/Instant;

    .line 164
    .line 165
    invoke-static {v3, v4}, Lerm;->c(Landroid/appwidget/AppWidgetProviderInfo;Lj$/time/Instant;)Lerf;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_7
    invoke-interface {p0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 174
    .line 175
    .line 176
    monitor-exit p1

    .line 177
    sget-object p0, Locn;->a:Locn;

    .line 178
    .line 179
    if-ne p0, v0, :cond_8

    .line 180
    .line 181
    :goto_4
    return-object v0

    .line 182
    :catchall_0
    move-exception p0

    .line 183
    monitor-exit p1

    .line 184
    throw p0

    .line 185
    :cond_8
    :goto_5
    sget-object p0, Locn;->a:Locn;

    .line 186
    .line 187
    return-object p0

    .line 188
    :cond_9
    sget-object v0, Loeq;->a:Loeq;

    .line 189
    .line 190
    iget v2, p0, Lerj;->a:I

    .line 191
    .line 192
    if-eqz v2, :cond_a

    .line 193
    .line 194
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_a
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    iget-object p1, p0, Lerj;->b:Lerm;

    .line 202
    .line 203
    iput v1, p0, Lerj;->a:I

    .line 204
    .line 205
    invoke-virtual {p1, p0}, Lerm;->a(Loei;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    if-ne p0, v0, :cond_b

    .line 210
    .line 211
    return-object v0

    .line 212
    :cond_b
    :goto_6
    sget-object p0, Locn;->a:Locn;

    .line 213
    .line 214
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 2

    .line 1
    iget p1, p0, Lerj;->c:I

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    new-instance p1, Lerj;

    .line 10
    .line 11
    iget-object p0, p0, Lerj;->b:Lerm;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-direct {p1, p0, p2, v1, v0}, Lerj;-><init>(Lerm;Loei;I[C)V

    .line 15
    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance p1, Lerj;

    .line 19
    .line 20
    iget-object p0, p0, Lerj;->b:Lerm;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2, v1, v0}, Lerj;-><init>(Lerm;Loei;I[B)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_1
    new-instance p1, Lerj;

    .line 27
    .line 28
    iget-object p0, p0, Lerj;->b:Lerm;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-direct {p1, p0, p2, v0}, Lerj;-><init>(Lerm;Loei;I)V

    .line 32
    .line 33
    .line 34
    return-object p1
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
