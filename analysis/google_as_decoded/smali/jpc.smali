.class public final synthetic Ljpc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljpm;

.field public final synthetic b:Ljkw;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljpm;Ljkw;I)V
    .locals 0

    .line 1
    iput p3, p0, Ljpc;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljpc;->a:Ljpm;

    .line 7
    .line 8
    iput-object p2, p0, Ljpc;->b:Ljkw;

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
    .locals 11

    .line 1
    iget v0, p0, Ljpc;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    const-string v1, "com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator"

    .line 6
    .line 7
    const-string v2, "ZipfileLanguagePackPopulator.java"

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v0, v3, :cond_7

    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    if-eq v0, v4, :cond_0

    .line 14
    .line 15
    check-cast p1, Ljava/lang/Void;

    .line 16
    .line 17
    iget-object p1, p0, Ljpc;->a:Ljpm;

    .line 18
    .line 19
    iget-object p1, p1, Ljpm;->h:Ljoh;

    .line 20
    .line 21
    iget-object p0, p0, Ljpc;->b:Ljkw;

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Ljoh;->a(Ljkw;)Lman;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    check-cast p1, Ljava/lang/Void;

    .line 29
    .line 30
    iget-object p1, p0, Ljpc;->b:Ljkw;

    .line 31
    .line 32
    iget-object v0, p1, Ljkw;->a:Ljava/util/Locale;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget p1, p1, Ljkw;->b:I

    .line 39
    .line 40
    invoke-static {v0, p1}, Ljor;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object v0, Ljpb;->a:Llph;

    .line 45
    .line 46
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Llpe;

    .line 51
    .line 52
    const-string v5, "getFileGroupStatus"

    .line 53
    .line 54
    const/16 v6, 0x1a2

    .line 55
    .line 56
    invoke-interface {v0, v1, v5, v6, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Llpe;

    .line 61
    .line 62
    const-string v1, "MDD.getFileGroup(%s)"

    .line 63
    .line 64
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, Ljpc;->a:Ljpm;

    .line 68
    .line 69
    iget-object p0, p0, Ljpm;->b:Ljpb;

    .line 70
    .line 71
    iget-object p0, p0, Ljpb;->f:Lnco;

    .line 72
    .line 73
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Lhwb;

    .line 78
    .line 79
    new-instance v0, Lhva;

    .line 80
    .line 81
    const/4 v1, 0x0

    .line 82
    invoke-direct {v0, v1}, Lhva;-><init>([B)V

    .line 83
    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-virtual {v0, v1}, Lhva;->a(Z)V

    .line 87
    .line 88
    .line 89
    iput-boolean v3, v0, Lhva;->e:Z

    .line 90
    .line 91
    iget-byte v1, v0, Lhva;->f:B

    .line 92
    .line 93
    or-int/2addr v1, v4

    .line 94
    int-to-byte v1, v1

    .line 95
    iput-byte v1, v0, Lhva;->f:B

    .line 96
    .line 97
    if-eqz p1, :cond_6

    .line 98
    .line 99
    iput-object p1, v0, Lhva;->a:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v0, v3}, Lhva;->a(Z)V

    .line 102
    .line 103
    .line 104
    iget-byte p1, v0, Lhva;->f:B

    .line 105
    .line 106
    const/4 v1, 0x3

    .line 107
    if-ne p1, v1, :cond_2

    .line 108
    .line 109
    iget-object v6, v0, Lhva;->a:Ljava/lang/String;

    .line 110
    .line 111
    if-nez v6, :cond_1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_1
    new-instance p1, Lhvb;

    .line 115
    .line 116
    iget-object v7, v0, Lhva;->b:Lkzi;

    .line 117
    .line 118
    iget-object v8, v0, Lhva;->c:Lkzi;

    .line 119
    .line 120
    iget-boolean v9, v0, Lhva;->d:Z

    .line 121
    .line 122
    iget-boolean v10, v0, Lhva;->e:Z

    .line 123
    .line 124
    move-object v5, p1

    .line 125
    invoke-direct/range {v5 .. v10}, Lhvb;-><init>(Ljava/lang/String;Lkzi;Lkzi;ZZ)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p0, p1}, Lhwb;->e(Lhvb;)Lman;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0

    .line 133
    :cond_2
    :goto_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    iget-object p1, v0, Lhva;->a:Ljava/lang/String;

    .line 139
    .line 140
    if-nez p1, :cond_3

    .line 141
    .line 142
    const-string p1, " groupName"

    .line 143
    .line 144
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    :cond_3
    iget-byte p1, v0, Lhva;->f:B

    .line 148
    .line 149
    and-int/2addr p1, v3

    .line 150
    if-nez p1, :cond_4

    .line 151
    .line 152
    const-string p1, " preserveZipDirectories"

    .line 153
    .line 154
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    :cond_4
    iget-byte p1, v0, Lhva;->f:B

    .line 158
    .line 159
    and-int/2addr p1, v4

    .line 160
    if-nez p1, :cond_5

    .line 161
    .line 162
    const-string p1, " verifyIsolatedStructure"

    .line 163
    .line 164
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 168
    .line 169
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    const-string v0, "Missing required properties:"

    .line 174
    .line 175
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw p1

    .line 183
    :cond_6
    new-instance p0, Ljava/lang/NullPointerException;

    .line 184
    .line 185
    const-string p1, "Null groupName"

    .line 186
    .line 187
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw p0

    .line 191
    :cond_7
    check-cast p1, Ljava/lang/Void;

    .line 192
    .line 193
    iget-object p1, p0, Ljpc;->b:Ljkw;

    .line 194
    .line 195
    iget-object v0, p1, Ljkw;->a:Ljava/util/Locale;

    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    iget p1, p1, Ljkw;->b:I

    .line 202
    .line 203
    invoke-static {v0, p1}, Ljor;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-static {}, Lhxl;->a()Lhxk;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v0, p1}, Lhxk;->b(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0}, Lhxk;->a()Lhxl;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    sget-object v3, Ljpb;->a:Llph;

    .line 219
    .line 220
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    check-cast v3, Llpe;

    .line 225
    .line 226
    const-string v4, "deleteLanguagePack"

    .line 227
    .line 228
    const/16 v5, 0x199

    .line 229
    .line 230
    invoke-interface {v3, v1, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    check-cast v1, Llpe;

    .line 235
    .line 236
    const-string v2, "MDD.removeFileGroup(%s)"

    .line 237
    .line 238
    invoke-interface {v1, v2, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    iget-object p0, p0, Ljpc;->a:Ljpm;

    .line 242
    .line 243
    iget-object p0, p0, Ljpm;->b:Ljpb;

    .line 244
    .line 245
    iget-object p0, p0, Ljpb;->f:Lnco;

    .line 246
    .line 247
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    check-cast p0, Lhwb;

    .line 252
    .line 253
    invoke-interface {p0, v0}, Lhwb;->g(Lhxl;)Lman;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    return-object p0

    .line 258
    :cond_8
    check-cast p1, Ljava/lang/Boolean;

    .line 259
    .line 260
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    iget-object v0, p0, Ljpc;->b:Ljkw;

    .line 265
    .line 266
    const-string v1, "deletePackage"

    .line 267
    .line 268
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl"

    .line 269
    .line 270
    const-string v3, "ZipfileLanguagePackSourceImpl.java"

    .line 271
    .line 272
    if-eqz p1, :cond_9

    .line 273
    .line 274
    sget-object p1, Ljpm;->a:Llph;

    .line 275
    .line 276
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    check-cast p1, Llpe;

    .line 281
    .line 282
    const/16 v4, 0x11c

    .line 283
    .line 284
    invoke-interface {p1, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    check-cast p1, Llpe;

    .line 289
    .line 290
    const-string v1, "Zipfile LP successfully removed from MDD: %s"

    .line 291
    .line 292
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    goto :goto_1

    .line 296
    :cond_9
    sget-object p1, Ljpm;->a:Llph;

    .line 297
    .line 298
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    check-cast p1, Llpe;

    .line 303
    .line 304
    const/16 v4, 0x11e

    .line 305
    .line 306
    invoke-interface {p1, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    check-cast p1, Llpe;

    .line 311
    .line 312
    const-string v1, "Zipfile LP not successfully removed from MDD. Did FileGroup exist? Descriptor: %s"

    .line 313
    .line 314
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    :goto_1
    iget-object p0, p0, Ljpc;->a:Ljpm;

    .line 318
    .line 319
    iget-object p0, p0, Ljpm;->b:Ljpb;

    .line 320
    .line 321
    invoke-virtual {p0}, Ljpb;->b()Lman;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    return-object p0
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
