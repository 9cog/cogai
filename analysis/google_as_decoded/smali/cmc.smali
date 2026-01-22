.class public final synthetic Lcmc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcmw;Lckc;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcmc;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcmc;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcmc;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcmw;Ljava/util/Locale;I)V
    .locals 0

    .line 2
    iput p3, p0, Lcmc;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcmc;->a:Ljava/lang/Object;

    iput-object p2, p0, Lcmc;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lcmc;->c:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl"

    .line 5
    .line 6
    const-string v3, "PersistentLanguageManagerImpl.java"

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v0, :cond_b

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    if-eq v0, v5, :cond_a

    .line 13
    .line 14
    const/4 v6, 0x2

    .line 15
    if-eq v0, v6, :cond_7

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    if-eq v0, v1, :cond_4

    .line 19
    .line 20
    check-cast p1, Ljava/lang/Void;

    .line 21
    .line 22
    iget-object p1, p0, Lcmc;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Lcmw;

    .line 25
    .line 26
    iget-object v0, p1, Lcmw;->o:Ljava/util/List;

    .line 27
    .line 28
    iget-object p0, p0, Lcmc;->a:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    iget-object v0, p1, Lcmw;->f:Lcji;

    .line 34
    .line 35
    invoke-interface {v0}, Lcji;->S()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1}, Lcmw;->g()Ljava/util/Locale;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    move-object v1, p0

    .line 46
    check-cast v1, Lckc;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lckc;->f(Ljava/util/Locale;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-virtual {p1}, Lcmw;->o()Llgy;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast p0, Lckc;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lckc;->aY(Llgy;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p1, Lcmw;->f:Lcji;

    .line 61
    .line 62
    invoke-interface {v0}, Lcji;->S()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    invoke-virtual {p1}, Lcmw;->t()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-virtual {p0, p1}, Lckc;->c(Z)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    invoke-virtual {p1}, Lcmw;->s()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_2

    .line 81
    .line 82
    iget-object v0, p1, Lcmw;->d:Lcpd;

    .line 83
    .line 84
    invoke-interface {v0, v6}, Lcpd;->p(Z)V

    .line 85
    .line 86
    .line 87
    :cond_2
    iget-object v0, p1, Lcmw;->d:Lcpd;

    .line 88
    .line 89
    invoke-interface {v0}, Lcpd;->v()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_3

    .line 94
    .line 95
    invoke-virtual {p0}, Lckc;->d()V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_3
    invoke-virtual {p0}, Lckc;->e()V

    .line 100
    .line 101
    .line 102
    :goto_0
    invoke-virtual {p1}, Lcmw;->t()Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    invoke-virtual {p0, p1}, Lckc;->c(Z)V

    .line 107
    .line 108
    .line 109
    :goto_1
    return-object v4

    .line 110
    :cond_4
    check-cast p1, Ljava/lang/Void;

    .line 111
    .line 112
    iget-object p1, p0, Lcmc;->a:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast p1, Lcmw;

    .line 115
    .line 116
    iget-object v0, p1, Lcmw;->n:Ljava/util/Map;

    .line 117
    .line 118
    iget-object p0, p0, Lcmc;->b:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Lcll;

    .line 125
    .line 126
    const-string v1, "triggerLanguageResourcesDownload"

    .line 127
    .line 128
    if-nez v0, :cond_5

    .line 129
    .line 130
    sget-object p1, Lcmw;->a:Llph;

    .line 131
    .line 132
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    check-cast p1, Llpe;

    .line 137
    .line 138
    const/16 v0, 0x123

    .line 139
    .line 140
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Llpe;

    .line 145
    .line 146
    const-string v0, "triggerLanguageResourcesDownload(): resources for %s do not exist."

    .line 147
    .line 148
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    goto :goto_2

    .line 156
    :cond_5
    sget-object v4, Lcll;->d:Lcll;

    .line 157
    .line 158
    if-ne v0, v4, :cond_6

    .line 159
    .line 160
    sget-object p1, Lcmw;->a:Llph;

    .line 161
    .line 162
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    check-cast p1, Llpe;

    .line 167
    .line 168
    const/16 v0, 0x129

    .line 169
    .line 170
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Llpe;

    .line 175
    .line 176
    const-string v0, "triggerLanguageResourcesDownload(): resources for %s are already available on the device."

    .line 177
    .line 178
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    goto :goto_2

    .line 186
    :cond_6
    sget-object v0, Lcll;->c:Lcll;

    .line 187
    .line 188
    check-cast p0, Ljava/util/Locale;

    .line 189
    .line 190
    invoke-virtual {p1, p0, v0}, Lcmw;->r(Ljava/util/Locale;Lcll;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    :goto_2
    return-object p0

    .line 198
    :cond_7
    check-cast p1, Ljava/lang/Boolean;

    .line 199
    .line 200
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {v0, p1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    if-eqz p1, :cond_9

    .line 207
    .line 208
    iget-object p1, p0, Lcmc;->b:Ljava/lang/Object;

    .line 209
    .line 210
    sget-object v0, Lcmw;->b:Ljava/lang/String;

    .line 211
    .line 212
    check-cast p1, Ljava/util/Locale;

    .line 213
    .line 214
    invoke-virtual {p1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-nez v0, :cond_8

    .line 223
    .line 224
    iget-object p0, p0, Lcmc;->a:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast p0, Lcmw;

    .line 227
    .line 228
    iget-object p0, p0, Lcmw;->d:Lcpd;

    .line 229
    .line 230
    invoke-interface {p0}, Lcpd;->f()Ljava/util/Set;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {p1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result p0

    .line 242
    if-eqz p0, :cond_9

    .line 243
    .line 244
    :cond_8
    sget-object p0, Lcll;->d:Lcll;

    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_9
    sget-object p0, Lcll;->b:Lcll;

    .line 248
    .line 249
    :goto_3
    return-object p0

    .line 250
    :cond_a
    iget-object v0, p0, Lcmc;->a:Ljava/lang/Object;

    .line 251
    .line 252
    check-cast v0, Lcmw;

    .line 253
    .line 254
    iget-object v0, v0, Lcmw;->n:Ljava/util/Map;

    .line 255
    .line 256
    check-cast p1, Lcll;

    .line 257
    .line 258
    iget-object p0, p0, Lcmc;->b:Ljava/lang/Object;

    .line 259
    .line 260
    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    return-object v4

    .line 264
    :cond_b
    check-cast p1, Ljava/lang/Void;

    .line 265
    .line 266
    iget-object p1, p0, Lcmc;->a:Ljava/lang/Object;

    .line 267
    .line 268
    check-cast p1, Lcmw;

    .line 269
    .line 270
    iget-object v0, p1, Lcmw;->n:Ljava/util/Map;

    .line 271
    .line 272
    iget-object p0, p0, Lcmc;->b:Ljava/lang/Object;

    .line 273
    .line 274
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    sget-object v5, Lcll;->d:Lcll;

    .line 279
    .line 280
    if-eq v0, v5, :cond_c

    .line 281
    .line 282
    sget-object p1, Lcmw;->a:Llph;

    .line 283
    .line 284
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    check-cast p1, Llpe;

    .line 289
    .line 290
    const-string v0, "setActiveLanguageAndUpdateListeners"

    .line 291
    .line 292
    const/16 v1, 0x8b

    .line 293
    .line 294
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    check-cast p1, Llpe;

    .line 299
    .line 300
    const-string v0, "setActiveLanguageAndUpdateListeners(): %s resources are missing, not set as active."

    .line 301
    .line 302
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    goto :goto_4

    .line 306
    :cond_c
    iget-object v0, p1, Lcmw;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 307
    .line 308
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    iget-object v0, p1, Lcmw;->d:Lcpd;

    .line 312
    .line 313
    move-object v2, p0

    .line 314
    check-cast v2, Ljava/util/Locale;

    .line 315
    .line 316
    invoke-virtual {v2}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    invoke-interface {v0, v2}, Lcpd;->n(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    iget-object v0, p1, Lcmw;->o:Ljava/util/List;

    .line 324
    .line 325
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    new-instance v2, Lcmf;

    .line 330
    .line 331
    invoke-direct {v2, p0, v1}, Lcmf;-><init>(Ljava/lang/Object;I)V

    .line 332
    .line 333
    .line 334
    invoke-static {v0, v2}, Lj$/util/Iterator$-EL;->forEachRemaining(Ljava/util/Iterator;Ljava/util/function/Consumer;)V

    .line 335
    .line 336
    .line 337
    iget-object p0, p1, Lcmw;->d:Lcpd;

    .line 338
    .line 339
    invoke-interface {p0}, Lcpd;->v()Z

    .line 340
    .line 341
    .line 342
    move-result p0

    .line 343
    if-eqz p0, :cond_d

    .line 344
    .line 345
    invoke-virtual {p1}, Lcmw;->s()Z

    .line 346
    .line 347
    .line 348
    move-result p0

    .line 349
    if-nez p0, :cond_d

    .line 350
    .line 351
    invoke-virtual {p1}, Lcmw;->j()V

    .line 352
    .line 353
    .line 354
    :cond_d
    :goto_4
    return-object v4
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
