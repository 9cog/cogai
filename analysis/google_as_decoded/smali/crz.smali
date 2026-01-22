.class public final synthetic Lcrz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcrz;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcrz;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lcrz;->b:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl"

    .line 4
    .line 5
    const-string v2, "CaptionsResourceDownloaderImpl.java"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    if-eq v0, v4, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    check-cast p1, Ljava/lang/Boolean;

    .line 17
    .line 18
    sget-object v0, Lcsh;->a:Llph;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object p0, p0, Lcrz;->a:Ljava/lang/Object;

    .line 25
    .line 26
    new-instance v0, Lcsf;

    .line 27
    .line 28
    check-cast p0, Ljava/util/Locale;

    .line 29
    .line 30
    invoke-direct {v0, p0, p1}, Lcsf;-><init>(Ljava/util/Locale;Z)V

    .line 31
    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_0
    check-cast p1, Ljava/util/Set;

    .line 35
    .line 36
    iget-object p0, p0, Lcrz;->a:Ljava/lang/Object;

    .line 37
    .line 38
    sget-object v0, Lcsh;->a:Llph;

    .line 39
    .line 40
    invoke-interface {p0, p1}, Ljava/util/Set;->retainAll(Ljava/util/Collection;)Z

    .line 41
    .line 42
    .line 43
    invoke-static {p0}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_1
    check-cast p1, Lijj;

    .line 49
    .line 50
    sget-object v0, Lcsh;->a:Llph;

    .line 51
    .line 52
    iget-object p0, p0, Lcrz;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, Lcsg;

    .line 55
    .line 56
    iget-object p0, p0, Lcsg;->b:Lkzk;

    .line 57
    .line 58
    invoke-virtual {p1, p0}, Lijj;->h(Lkzk;)Llgq;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    move-object p1, p0

    .line 63
    check-cast p1, Llmc;

    .line 64
    .line 65
    iget p1, p1, Llmc;->c:I

    .line 66
    .line 67
    const-wide/16 v4, 0x0

    .line 68
    .line 69
    :goto_0
    if-ge v3, p1, :cond_2

    .line 70
    .line 71
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lino;

    .line 76
    .line 77
    sget-object v6, Lcsh;->a:Llph;

    .line 78
    .line 79
    invoke-virtual {v6}, Llpf;->l()Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    const-string v7, "getSuperpacksDownloadSize"

    .line 84
    .line 85
    const/16 v8, 0x106

    .line 86
    .line 87
    invoke-interface {v6, v1, v7, v8, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    check-cast v6, Llpe;

    .line 92
    .line 93
    invoke-virtual {v0}, Lino;->c()J

    .line 94
    .line 95
    .line 96
    move-result-wide v7

    .line 97
    invoke-virtual {v0}, Lino;->i()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    const-string v10, "Found size %d for pack %s"

    .line 102
    .line 103
    invoke-interface {v6, v10, v7, v8, v9}, Llpe;->D(Ljava/lang/String;JLjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Lino;->c()J

    .line 107
    .line 108
    .line 109
    move-result-wide v6

    .line 110
    add-long/2addr v4, v6

    .line 111
    add-int/lit8 v3, v3, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :cond_3
    check-cast p1, Lijj;

    .line 120
    .line 121
    iget-object p0, p0, Lcrz;->a:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast p0, Ljava/util/Locale;

    .line 124
    .line 125
    invoke-static {p0}, Lcsh;->l(Ljava/util/Locale;)Lcsg;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-static {p1, p0}, Lcsh;->j(Lijj;Lcsg;)Lijj;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-virtual {p0}, Lijj;->j()Ljava/util/Set;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-eqz p1, :cond_5

    .line 142
    .line 143
    sget-object p1, Lcsh;->a:Llph;

    .line 144
    .line 145
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Llpe;

    .line 150
    .line 151
    const-string v0, "checkSuperpacksLocaleAvailableToDownload"

    .line 152
    .line 153
    const/16 v4, 0x215

    .line 154
    .line 155
    invoke-interface {p1, v1, v0, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    check-cast p1, Llpe;

    .line 160
    .line 161
    check-cast p0, Lihw;

    .line 162
    .line 163
    iget-object v0, p0, Lihw;->a:Ljava/lang/String;

    .line 164
    .line 165
    iget p0, p0, Lihw;->b:I

    .line 166
    .line 167
    if-gez p0, :cond_4

    .line 168
    .line 169
    const-string p0, "Unknown"

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    :goto_1
    const-string v1, "No packs found in manifest of superpack \'%s\' (version %s)."

    .line 177
    .line 178
    invoke-interface {p1, v1, v0, p0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    goto :goto_2

    .line 186
    :cond_5
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    :goto_2
    return-object p0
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
