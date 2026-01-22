.class public final synthetic Lcrt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lcre;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcsh;Lcre;Ljava/util/Locale;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcrt;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcrt;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcrt;->a:Lcre;

    iput-object p3, p0, Lcrt;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcsh;Lcsg;Lcre;I)V
    .locals 0

    .line 2
    iput p4, p0, Lcrt;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcrt;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcrt;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcrt;->a:Lcre;

    return-void
.end method

.method public synthetic constructor <init>(Lcsh;Ljava/util/Locale;Lcre;I)V
    .locals 0

    .line 3
    iput p4, p0, Lcrt;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcrt;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcrt;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcrt;->a:Lcre;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 10

    .line 1
    iget v0, p0, Lcrt;->d:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl"

    .line 4
    .line 5
    const-string v2, "CaptionsResourceDownloaderImpl.java"

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v0, v3, :cond_2

    .line 11
    .line 12
    check-cast p1, Ljava/util/Set;

    .line 13
    .line 14
    iget-object v0, p0, Lcrt;->b:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 v4, 0x0

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    sget-object p0, Lcsh;->a:Llph;

    .line 24
    .line 25
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llpe;

    .line 30
    .line 31
    const-string p1, "isLocaleAvailableToDownload"

    .line 32
    .line 33
    const/16 v3, 0x1fa

    .line 34
    .line 35
    invoke-interface {p0, v1, p1, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Llpe;

    .line 40
    .line 41
    check-cast v0, Ljava/util/Locale;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string v0, "Requested locale %s is not in the list of languages available for download."

    .line 48
    .line 49
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object p1, p0, Lcrt;->c:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p1, Lcsh;

    .line 64
    .line 65
    iget-object v1, p1, Lcsh;->d:Lcji;

    .line 66
    .line 67
    invoke-interface {v1}, Lcji;->aj()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_1

    .line 72
    .line 73
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    goto :goto_0

    .line 82
    :cond_1
    iget-object p0, p0, Lcrt;->a:Lcre;

    .line 83
    .line 84
    new-instance v1, Lcry;

    .line 85
    .line 86
    invoke-direct {v1, p1, p0, v4}, Lcry;-><init>(Lcsh;Lcre;I)V

    .line 87
    .line 88
    .line 89
    iget-object p0, p1, Lcsh;->f:Lmaq;

    .line 90
    .line 91
    invoke-static {v1, p0}, Lmgb;->N(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-static {p0}, Lmaf;->q(Lman;)Lmaf;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    new-instance v1, Lcrz;

    .line 100
    .line 101
    invoke-direct {v1, v0, v4}, Lcrz;-><init>(Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p1, Lcsh;->f:Lmaq;

    .line 105
    .line 106
    invoke-static {p0, v1, p1}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    :goto_0
    return-object p0

    .line 111
    :cond_2
    check-cast p1, Ljava/lang/Boolean;

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    iget-object v0, p0, Lcrt;->a:Lcre;

    .line 118
    .line 119
    if-nez p1, :cond_3

    .line 120
    .line 121
    new-instance p0, Lcri;

    .line 122
    .line 123
    sget-object p1, Lcrg;->d:Lcrg;

    .line 124
    .line 125
    sget-object v1, Lcrh;->a:Lcrh;

    .line 126
    .line 127
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const-string v2, "No resources available to download for the requested locale."

    .line 132
    .line 133
    invoke-direct {p0, v2, p1, v1, v0}, Lcri;-><init>(Ljava/lang/String;Lcrg;Lcrh;Lj$/util/Optional;)V

    .line 134
    .line 135
    .line 136
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    goto :goto_1

    .line 141
    :cond_3
    iget-object p1, p0, Lcrt;->b:Ljava/lang/Object;

    .line 142
    .line 143
    iget-object p0, p0, Lcrt;->c:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast p1, Ljava/util/Locale;

    .line 146
    .line 147
    invoke-static {p1}, Lcsh;->l(Ljava/util/Locale;)Lcsg;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    check-cast p0, Lcsh;

    .line 152
    .line 153
    invoke-virtual {p0, v0, p1}, Lcsh;->k(Lcre;Lcsg;)Lman;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    :goto_1
    return-object p0

    .line 158
    :cond_4
    iget-object v0, p0, Lcrt;->c:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast p1, Lijj;

    .line 161
    .line 162
    check-cast v0, Lcsg;

    .line 163
    .line 164
    invoke-static {p1, v0}, Lcsh;->j(Lijj;Lcsg;)Lijj;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    sget-object p1, Lcsh;->a:Llph;

    .line 169
    .line 170
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Llpe;

    .line 175
    .line 176
    const-string v0, "generateAndDownloadSuperpack"

    .line 177
    .line 178
    const/16 v3, 0x1d5

    .line 179
    .line 180
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    check-cast p1, Llpe;

    .line 185
    .line 186
    move-object v0, v8

    .line 187
    check-cast v0, Lihw;

    .line 188
    .line 189
    iget-object v1, v0, Lihw;->a:Ljava/lang/String;

    .line 190
    .line 191
    iget v2, v0, Lihw;->b:I

    .line 192
    .line 193
    if-gez v2, :cond_5

    .line 194
    .line 195
    const-string v2, "Unknown"

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_5
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    :goto_2
    iget-object v7, p0, Lcrt;->a:Lcre;

    .line 203
    .line 204
    iget-object p0, p0, Lcrt;->b:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast p0, Lcsh;

    .line 207
    .line 208
    iget-object v3, p0, Lcsh;->i:Lnxn;

    .line 209
    .line 210
    const-string v4, " ; "

    .line 211
    .line 212
    invoke-virtual {v3}, Lnxn;->b()Ljava/util/Set;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    invoke-static {v4, v3}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    const-string v4, "generateAndDownloadSuperpack(): Successfully created manifest of superpack \'%s\' (version %s), starting to download. Packs to skip: %s"

    .line 221
    .line 222
    invoke-interface {p1, v4, v1, v2, v3}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    iget-object p1, p0, Lcsh;->i:Lnxn;

    .line 226
    .line 227
    invoke-virtual {p1}, Lnxn;->b()Ljava/util/Set;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    new-instance p1, Lmbc;

    .line 232
    .line 233
    invoke-direct {p1}, Lmbc;-><init>()V

    .line 234
    .line 235
    .line 236
    iget-object v1, v0, Lihw;->a:Ljava/lang/String;

    .line 237
    .line 238
    iget v0, v0, Lihw;->b:I

    .line 239
    .line 240
    iget-object v4, p0, Lcsh;->c:Lctl;

    .line 241
    .line 242
    invoke-static {v1, v0}, Linc;->c(Ljava/lang/String;I)Linc;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    iget-object v0, v4, Lctl;->b:Liwp;

    .line 247
    .line 248
    invoke-static {}, Lctl;->c()Limc;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    sget-object v2, Lilx;->a:Lilx;

    .line 253
    .line 254
    new-instance v2, Lilw;

    .line 255
    .line 256
    invoke-direct {v2}, Lilw;-><init>()V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v2}, Lilw;->b()Llgu;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    const-string v5, "manifest_instance"

    .line 264
    .line 265
    invoke-virtual {v3, v5, v8}, Llgu;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v2}, Lilw;->a()Lilx;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    invoke-virtual {v1, v2}, Limc;->e(Lilx;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Limc;->a()Limd;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    new-instance v2, Lctg;

    .line 280
    .line 281
    move-object v3, v2

    .line 282
    move-object v5, p0

    .line 283
    move-object v6, p1

    .line 284
    invoke-direct/range {v3 .. v9}, Lctg;-><init>(Lctl;Linc;Lmbc;Lcre;Lijj;Ljava/util/Set;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, p0, v1, v2}, Liwp;->d(Linc;Limd;Lofx;)V

    .line 288
    .line 289
    .line 290
    return-object p1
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
