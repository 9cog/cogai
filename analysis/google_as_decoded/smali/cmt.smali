.class final Lcmt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/util/Locale;

.field final synthetic b:Lcre;

.field final synthetic c:Lj$/util/Optional;

.field final synthetic d:Lcmw;


# direct methods
.method public constructor <init>(Lcmw;Ljava/util/Locale;Lcre;Lj$/util/Optional;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcmt;->a:Ljava/util/Locale;

    .line 2
    .line 3
    iput-object p3, p0, Lcmt;->b:Lcre;

    .line 4
    .line 5
    iput-object p4, p0, Lcmt;->c:Lj$/util/Optional;

    .line 6
    .line 7
    iput-object p1, p0, Lcmt;->d:Lcmw;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 6

    .line 1
    new-instance v0, Loto;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Loto;-><init>([B[C)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcmt;->a:Ljava/util/Locale;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Loto;->o(Lj$/util/Optional;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcmt;->d:Lcmw;

    .line 21
    .line 22
    iget-object v1, v1, Lcmw;->d:Lcpd;

    .line 23
    .line 24
    iget-object v2, p0, Lcmt;->a:Ljava/util/Locale;

    .line 25
    .line 26
    invoke-interface {v1, v2}, Lcpd;->c(Ljava/util/Locale;)J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Loto;->n(Lj$/util/Optional;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v0}, Lcnw;->d(Ljava/lang/Throwable;Loto;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Loto;->l()Lcnr;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Lcmt;->d:Lcmw;

    .line 49
    .line 50
    iget-object v1, v1, Lcmw;->e:Lcnt;

    .line 51
    .line 52
    invoke-interface {v1, v0}, Lcnt;->k(Lcnr;)V

    .line 53
    .line 54
    .line 55
    instance-of v0, p1, Lcri;

    .line 56
    .line 57
    const-string v1, "onFailure"

    .line 58
    .line 59
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl$1"

    .line 60
    .line 61
    const-string v3, "PersistentLanguageManagerImpl.java"

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    move-object v0, p1

    .line 66
    check-cast v0, Lcri;

    .line 67
    .line 68
    iget-object v0, v0, Lcri;->a:Lcrg;

    .line 69
    .line 70
    sget-object v4, Lcrg;->b:Lcrg;

    .line 71
    .line 72
    invoke-virtual {v4, v0}, Lcrg;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_0

    .line 77
    .line 78
    sget-object p1, Lcmw;->a:Llph;

    .line 79
    .line 80
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Llpe;

    .line 85
    .line 86
    const/16 v0, 0x16f

    .line 87
    .line 88
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Llpe;

    .line 93
    .line 94
    const-string v0, "triggerLanguageResourcesDownload(): download was cancelled."

    .line 95
    .line 96
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget-object p0, p0, Lcmt;->c:Lj$/util/Optional;

    .line 100
    .line 101
    new-instance p1, Lcme;

    .line 102
    .line 103
    const/4 v0, 0x5

    .line 104
    invoke-direct {p1, v0}, Lcme;-><init>(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_0
    sget-object v4, Lcrg;->f:Lcrg;

    .line 112
    .line 113
    invoke-virtual {v4, v0}, Lcrg;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_1

    .line 118
    .line 119
    sget-object p1, Lcmw;->a:Llph;

    .line 120
    .line 121
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Llpe;

    .line 126
    .line 127
    const/16 v0, 0x177

    .line 128
    .line 129
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Llpe;

    .line 134
    .line 135
    const-string v0, "triggerLanguageResourcesDownload(): download was not triggered."

    .line 136
    .line 137
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object p1, p0, Lcmt;->c:Lj$/util/Optional;

    .line 141
    .line 142
    iget-object v0, p0, Lcmt;->a:Ljava/util/Locale;

    .line 143
    .line 144
    new-instance v1, Lcms;

    .line 145
    .line 146
    const/4 v2, 0x0

    .line 147
    invoke-direct {v1, p0, v0, v2}, Lcms;-><init>(Ljava/lang/Object;Ljava/util/Locale;I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_1
    iget-object v0, p0, Lcmt;->d:Lcmw;

    .line 155
    .line 156
    iget-object v4, p0, Lcmt;->a:Ljava/util/Locale;

    .line 157
    .line 158
    sget-object v5, Lcll;->b:Lcll;

    .line 159
    .line 160
    invoke-virtual {v0, v4, v5}, Lcmw;->r(Ljava/util/Locale;Lcll;)V

    .line 161
    .line 162
    .line 163
    sget-object v0, Lcmw;->a:Llph;

    .line 164
    .line 165
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Llpe;

    .line 170
    .line 171
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    check-cast p1, Llpe;

    .line 176
    .line 177
    const/16 v0, 0x184

    .line 178
    .line 179
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    check-cast p1, Llpe;

    .line 184
    .line 185
    iget-object v0, p0, Lcmt;->a:Ljava/util/Locale;

    .line 186
    .line 187
    const-string v1, "downloadLanguageResources(): failed to download resources for %s"

    .line 188
    .line 189
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iget-object p0, p0, Lcmt;->c:Lj$/util/Optional;

    .line 193
    .line 194
    new-instance p1, Lcme;

    .line 195
    .line 196
    const/4 v0, 0x6

    .line 197
    invoke-direct {p1, v0}, Lcme;-><init>(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 201
    .line 202
    .line 203
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Lcmt;->d:Lcmw;

    .line 4
    .line 5
    iget-object p1, p1, Lcmw;->n:Ljava/util/Map;

    .line 6
    .line 7
    iget-object v0, p0, Lcmt;->a:Ljava/util/Locale;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Lcll;->c:Lcll;

    .line 14
    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p1, p0, Lcmt;->d:Lcmw;

    .line 19
    .line 20
    iget-object v0, p0, Lcmt;->a:Ljava/util/Locale;

    .line 21
    .line 22
    sget-object v1, Lcll;->d:Lcll;

    .line 23
    .line 24
    invoke-virtual {p1, v0, v1}, Lcmw;->r(Ljava/util/Locale;Lcll;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcmt;->d:Lcmw;

    .line 28
    .line 29
    new-instance v0, Loto;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {v0, v1, v1}, Loto;-><init>([B[C)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcmt;->a:Ljava/util/Locale;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Loto;->o(Lj$/util/Optional;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcmt;->d:Lcmw;

    .line 49
    .line 50
    iget-object v2, p0, Lcmt;->a:Ljava/util/Locale;

    .line 51
    .line 52
    iget-object v1, v1, Lcmw;->d:Lcpd;

    .line 53
    .line 54
    invoke-interface {v1, v2}, Lcpd;->c(Ljava/util/Locale;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v1

    .line 58
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1}, Loto;->n(Lj$/util/Optional;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcmt;->d:Lcmw;

    .line 70
    .line 71
    iget-object v1, v1, Lcmw;->f:Lcji;

    .line 72
    .line 73
    invoke-interface {v1}, Lcji;->aj()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_1

    .line 78
    .line 79
    sget-object v1, Lcrh;->c:Lcrh;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    sget-object v1, Lcrh;->a:Lcrh;

    .line 83
    .line 84
    :goto_0
    iget-object p1, p1, Lcmw;->e:Lcnt;

    .line 85
    .line 86
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v0, v1}, Loto;->p(Lj$/util/Optional;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lcmt;->b:Lcre;

    .line 94
    .line 95
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Loto;->m(Lj$/util/Optional;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Loto;->l()Lcnr;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-interface {p1, v0}, Lcnt;->j(Lcnr;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, Lcmt;->c:Lj$/util/Optional;

    .line 110
    .line 111
    new-instance p1, Lcme;

    .line 112
    .line 113
    const/4 v0, 0x7

    .line 114
    invoke-direct {p1, v0}, Lcme;-><init>(I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 118
    .line 119
    .line 120
    return-void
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
.end method
