.class public final synthetic Ljpd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljpm;

.field public final synthetic b:Ljkw;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljpm;Ljkw;I)V
    .locals 0

    .line 1
    iput p3, p0, Ljpd;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljpd;->a:Ljpm;

    .line 7
    .line 8
    iput-object p2, p0, Ljpd;->b:Ljkw;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Ljpd;->c:I

    .line 2
    .line 3
    const-string v1, "com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl"

    .line 4
    .line 5
    const-string v2, "ZipfileLanguagePackSourceImpl.java"

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v0, v3, :cond_2

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    if-eq v0, v3, :cond_0

    .line 14
    .line 15
    check-cast p1, Lhug;

    .line 16
    .line 17
    sget-object p1, Ljpm;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Llpe;

    .line 24
    .line 25
    const-string v0, "installPackage"

    .line 26
    .line 27
    const/16 v3, 0xc6

    .line 28
    .line 29
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Llpe;

    .line 34
    .line 35
    iget-object v0, p0, Ljpd;->b:Ljkw;

    .line 36
    .line 37
    const-string v1, "LanguagePack downloaded (background) for %s"

    .line 38
    .line 39
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Ljpd;->a:Ljpm;

    .line 43
    .line 44
    iget-object p1, p0, Ljpm;->e:Ljir;

    .line 45
    .line 46
    sget-object v1, Ljjc;->t:Ljjr;

    .line 47
    .line 48
    invoke-interface {p1, v1}, Ljir;->a(Ljjn;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Ljpm;->f:Ljnt;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Ljnt;->b(Ljkw;)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_0
    check-cast p1, Lhug;

    .line 58
    .line 59
    iget-object v0, p0, Ljpd;->b:Ljkw;

    .line 60
    .line 61
    const-string v3, "getPackage"

    .line 62
    .line 63
    if-nez p1, :cond_1

    .line 64
    .line 65
    sget-object p0, Ljpm;->a:Llph;

    .line 66
    .line 67
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Llpe;

    .line 72
    .line 73
    const/16 p1, 0x13f

    .line 74
    .line 75
    invoke-interface {p0, v1, v3, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Llpe;

    .line 80
    .line 81
    const-string p1, "LanguagePack %s is not known by MDD. Caller probably made an error."

    .line 82
    .line 83
    invoke-interface {p0, p1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    new-instance p0, Ljla;

    .line 87
    .line 88
    sget-object p1, Lkyi;->a:Lkyi;

    .line 89
    .line 90
    invoke-direct {p0, v0, p1, p1}, Ljla;-><init>(Ljkw;Lkzi;Lkzi;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    iget-object p0, p0, Ljpd;->a:Ljpm;

    .line 95
    .line 96
    sget-object v4, Ljpm;->a:Llph;

    .line 97
    .line 98
    invoke-virtual {v4}, Llns;->f()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, Llpe;

    .line 103
    .line 104
    const/16 v5, 0x144

    .line 105
    .line 106
    invoke-interface {v4, v1, v3, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Llpe;

    .line 111
    .line 112
    const-string v2, "MDD.getFileGroup(%s) complete"

    .line 113
    .line 114
    iget-object v3, p1, Lhug;->c:Ljava/lang/String;

    .line 115
    .line 116
    invoke-interface {v1, v2, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    iget-object v1, p0, Ljpm;->e:Ljir;

    .line 120
    .line 121
    sget-object v2, Ljjc;->x:Ljjr;

    .line 122
    .line 123
    invoke-interface {v1, v2}, Ljir;->a(Ljjn;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0, p1}, Ljpm;->j(Ljkw;Lhug;)Ljla;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    :goto_0
    return-object p0

    .line 131
    :cond_2
    check-cast p1, Lhug;

    .line 132
    .line 133
    sget-object p1, Ljpm;->a:Llph;

    .line 134
    .line 135
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    check-cast p1, Llpe;

    .line 140
    .line 141
    const-string v0, "installPackageHelper"

    .line 142
    .line 143
    const/16 v3, 0xf7

    .line 144
    .line 145
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Llpe;

    .line 150
    .line 151
    iget-object v0, p0, Ljpd;->b:Ljkw;

    .line 152
    .line 153
    const-string v1, "LanguagePack downloaded (foreground) for %s"

    .line 154
    .line 155
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    iget-object p0, p0, Ljpd;->a:Ljpm;

    .line 159
    .line 160
    iget-object p1, p0, Ljpm;->e:Ljir;

    .line 161
    .line 162
    sget-object v1, Ljjc;->t:Ljjr;

    .line 163
    .line 164
    invoke-interface {p1, v1}, Ljir;->a(Ljjn;)V

    .line 165
    .line 166
    .line 167
    iget-object p0, p0, Ljpm;->f:Ljnt;

    .line 168
    .line 169
    invoke-virtual {p0, v0}, Ljnt;->b(Ljkw;)V

    .line 170
    .line 171
    .line 172
    return-object v0

    .line 173
    :cond_3
    check-cast p1, Ljava/lang/Void;

    .line 174
    .line 175
    sget-object p1, Ljpm;->a:Llph;

    .line 176
    .line 177
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    check-cast p1, Llpe;

    .line 182
    .line 183
    const-string v0, "deletePackage"

    .line 184
    .line 185
    const/16 v3, 0x128

    .line 186
    .line 187
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    check-cast p1, Llpe;

    .line 192
    .line 193
    iget-object v0, p0, Ljpd;->b:Ljkw;

    .line 194
    .line 195
    const-string v1, "LanguagePack deleted for %s"

    .line 196
    .line 197
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    iget-object p0, p0, Ljpd;->a:Ljpm;

    .line 201
    .line 202
    iget-object p1, p0, Ljpm;->e:Ljir;

    .line 203
    .line 204
    sget-object v1, Ljjc;->v:Ljjr;

    .line 205
    .line 206
    invoke-interface {p1, v1}, Ljir;->a(Ljjn;)V

    .line 207
    .line 208
    .line 209
    iget-object p0, p0, Ljpm;->f:Ljnt;

    .line 210
    .line 211
    iget-object p1, p0, Ljnt;->b:Lobt;

    .line 212
    .line 213
    check-cast p1, Lnee;

    .line 214
    .line 215
    iget-object p1, p1, Lnee;->a:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast p1, Ljava/util/Set;

    .line 218
    .line 219
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-eqz v1, :cond_4

    .line 224
    .line 225
    sget-object p0, Ljnt;->a:Llob;

    .line 226
    .line 227
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    sget-object p1, Llpi;->a:Llot;

    .line 232
    .line 233
    const-string v1, "LanguagePackCBTrigger"

    .line 234
    .line 235
    invoke-interface {p0, p1, v1}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    check-cast p0, Llnz;

    .line 240
    .line 241
    const-string p1, "onUninstallComplete"

    .line 242
    .line 243
    const/16 v1, 0x44

    .line 244
    .line 245
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger"

    .line 246
    .line 247
    const-string v3, "DownloaderCallbacksTrigger.java"

    .line 248
    .line 249
    invoke-interface {p0, v2, p1, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    check-cast p0, Llnz;

    .line 254
    .line 255
    invoke-virtual {v0}, Ljkw;->b()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    const-string v1, "No #onUninstallComplete callbacks registered. Uninstallation finished for %s"

    .line 260
    .line 261
    invoke-interface {p0, v1, p1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    goto :goto_1

    .line 265
    :cond_4
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    new-instance v1, Ljnr;

    .line 270
    .line 271
    const/4 v2, 0x0

    .line 272
    invoke-direct {v1, p0, v0, v2}, Ljnr;-><init>(Ljnt;Ljkw;I)V

    .line 273
    .line 274
    .line 275
    invoke-interface {p1, v1}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 276
    .line 277
    .line 278
    :goto_1
    return-object v0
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
