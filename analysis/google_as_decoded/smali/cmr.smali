.class public final synthetic Lcmr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/util/Locale;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcmw;Ljava/util/Locale;Lcll;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcmr;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcmr;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcmr;->a:Ljava/util/Locale;

    iput-object p3, p0, Lcmr;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcmw;Ljava/util/Locale;Lj$/util/Optional;I)V
    .locals 0

    .line 2
    iput p4, p0, Lcmr;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcmr;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcmr;->a:Ljava/util/Locale;

    iput-object p3, p0, Lcmr;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, Lcmr;->d:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl"

    .line 4
    .line 5
    const-string v2, "PersistentLanguageManagerImpl.java"

    .line 6
    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Void;

    .line 10
    .line 11
    iget-object p1, p0, Lcmr;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lcmw;

    .line 14
    .line 15
    iget-object v0, p1, Lcmw;->n:Ljava/util/Map;

    .line 16
    .line 17
    iget-object v3, p0, Lcmr;->a:Ljava/util/Locale;

    .line 18
    .line 19
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcll;

    .line 24
    .line 25
    iget-object p0, p0, Lcmr;->b:Ljava/lang/Object;

    .line 26
    .line 27
    const/4 v4, 0x3

    .line 28
    const-string v5, "triggerLanguageResourcesDelete"

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    sget-object p1, Lcmw;->a:Llph;

    .line 34
    .line 35
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Llpe;

    .line 40
    .line 41
    const/16 v0, 0x1a8

    .line 42
    .line 43
    invoke-interface {p1, v1, v5, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Llpe;

    .line 48
    .line 49
    const-string v0, "deleteLanguageResources(): resources for %s do not exist."

    .line 50
    .line 51
    invoke-interface {p1, v0, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance p1, Lcme;

    .line 55
    .line 56
    invoke-direct {p1, v4}, Lcme;-><init>(I)V

    .line 57
    .line 58
    .line 59
    check-cast p0, Lj$/util/Optional;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    goto/16 :goto_1

    .line 69
    .line 70
    :cond_0
    sget-object v7, Lcll;->b:Lcll;

    .line 71
    .line 72
    if-ne v0, v7, :cond_1

    .line 73
    .line 74
    sget-object p0, Lcmw;->a:Llph;

    .line 75
    .line 76
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Llpe;

    .line 81
    .line 82
    const/16 p1, 0x1b0

    .line 83
    .line 84
    invoke-interface {p0, v1, v5, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Llpe;

    .line 89
    .line 90
    const-string p1, "deleteLanguageResources(): resources for %s have already been deleted."

    .line 91
    .line 92
    invoke-interface {p0, p1, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :cond_1
    sget-object v7, Lcll;->d:Lcll;

    .line 102
    .line 103
    const/4 v8, 0x1

    .line 104
    if-ne v0, v7, :cond_2

    .line 105
    .line 106
    new-array v0, v8, [Lcll;

    .line 107
    .line 108
    aput-object v7, v0, v6

    .line 109
    .line 110
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    iget-object v7, p1, Lcmw;->n:Ljava/util/Map;

    .line 115
    .line 116
    invoke-interface {v7}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-static {v7}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    new-instance v9, Lcmj;

    .line 125
    .line 126
    invoke-direct {v9, p1, v0, v6}, Lcmj;-><init>(Lcmw;Ljava/lang/Object;I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v7, v9}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    new-instance v7, Lcml;

    .line 134
    .line 135
    invoke-direct {v7}, Lcml;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-static {v7}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    invoke-interface {v0, v7}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    check-cast v0, Ljava/util/Set;

    .line 147
    .line 148
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-gt v0, v8, :cond_2

    .line 153
    .line 154
    sget-object p1, Lcmw;->a:Llph;

    .line 155
    .line 156
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, Llpe;

    .line 161
    .line 162
    const/16 v0, 0x1ba

    .line 163
    .line 164
    invoke-interface {p1, v1, v5, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    check-cast p1, Llpe;

    .line 169
    .line 170
    const-string v0, "deleteLanguageResources(): trying to delete the only downloaded language."

    .line 171
    .line 172
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    new-instance p1, Lcme;

    .line 176
    .line 177
    invoke-direct {p1, v4}, Lcme;-><init>(I)V

    .line 178
    .line 179
    .line 180
    check-cast p0, Lj$/util/Optional;

    .line 181
    .line 182
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    goto :goto_1

    .line 190
    :cond_2
    iget-object p0, p1, Lcmw;->f:Lcji;

    .line 191
    .line 192
    invoke-interface {p0}, Lcji;->S()Z

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    if-nez p0, :cond_4

    .line 197
    .line 198
    invoke-virtual {p1}, Lcmw;->g()Ljava/util/Locale;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-virtual {p0, v3}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    if-eqz p0, :cond_4

    .line 207
    .line 208
    invoke-virtual {p1}, Lcmw;->g()Ljava/util/Locale;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 213
    .line 214
    invoke-virtual {p0, v0}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-nez v0, :cond_3

    .line 219
    .line 220
    iget-object v0, p1, Lcmw;->n:Ljava/util/Map;

    .line 221
    .line 222
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 223
    .line 224
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    sget-object v1, Lcll;->d:Lcll;

    .line 229
    .line 230
    if-ne v0, v1, :cond_3

    .line 231
    .line 232
    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 233
    .line 234
    invoke-virtual {p1, p0}, Lcmw;->k(Ljava/util/Locale;)V

    .line 235
    .line 236
    .line 237
    goto :goto_0

    .line 238
    :cond_3
    iget-object v0, p1, Lcmw;->n:Ljava/util/Map;

    .line 239
    .line 240
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    new-instance v1, Lcmj;

    .line 249
    .line 250
    invoke-direct {v1, p1, p0, v8}, Lcmj;-><init>(Lcmw;Ljava/lang/Object;I)V

    .line 251
    .line 252
    .line 253
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    invoke-interface {p0}, Lj$/util/stream/Stream;->findFirst()Lj$/util/Optional;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-eqz v0, :cond_4

    .line 266
    .line 267
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    check-cast p0, Ljava/util/Locale;

    .line 272
    .line 273
    invoke-virtual {p1, p0}, Lcmw;->k(Ljava/util/Locale;)V

    .line 274
    .line 275
    .line 276
    :cond_4
    :goto_0
    sget-object p0, Lcll;->b:Lcll;

    .line 277
    .line 278
    invoke-virtual {p1, v3, p0}, Lcmw;->r(Ljava/util/Locale;Lcll;)V

    .line 279
    .line 280
    .line 281
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    :goto_1
    return-object p0

    .line 286
    :cond_5
    check-cast p1, Ljava/lang/Void;

    .line 287
    .line 288
    iget-object p1, p0, Lcmr;->b:Ljava/lang/Object;

    .line 289
    .line 290
    check-cast p1, Lcmw;

    .line 291
    .line 292
    iget-object v0, p1, Lcmw;->n:Ljava/util/Map;

    .line 293
    .line 294
    iget-object v3, p0, Lcmr;->a:Ljava/util/Locale;

    .line 295
    .line 296
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    const-string v4, "updateLanguageState"

    .line 301
    .line 302
    if-nez v0, :cond_6

    .line 303
    .line 304
    sget-object p0, Lcmw;->a:Llph;

    .line 305
    .line 306
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    check-cast p0, Llpe;

    .line 311
    .line 312
    const/16 p1, 0xca

    .line 313
    .line 314
    invoke-interface {p0, v1, v4, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 315
    .line 316
    .line 317
    move-result-object p0

    .line 318
    check-cast p0, Llpe;

    .line 319
    .line 320
    const-string p1, "updateLanguageState(): language %s does not exist."

    .line 321
    .line 322
    invoke-interface {p0, p1, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    goto :goto_2

    .line 326
    :cond_6
    iget-object p0, p0, Lcmr;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iget-object v0, p1, Lcmw;->n:Ljava/util/Map;

    .line 329
    .line 330
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    if-eq v0, p0, :cond_7

    .line 335
    .line 336
    sget-object v0, Lcmw;->a:Llph;

    .line 337
    .line 338
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    const/16 v5, 0xd0

    .line 343
    .line 344
    invoke-interface {v0, v1, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    check-cast v0, Llpe;

    .line 349
    .line 350
    iget-object v1, p1, Lcmw;->n:Ljava/util/Map;

    .line 351
    .line 352
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    const-string v2, "updateLanguageState(%s), State:%s -> %s"

    .line 357
    .line 358
    invoke-interface {v0, v2, v3, v1, p0}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    check-cast p0, Lcll;

    .line 362
    .line 363
    invoke-virtual {p1, v3, p0}, Lcmw;->r(Ljava/util/Locale;Lcll;)V

    .line 364
    .line 365
    .line 366
    :cond_7
    :goto_2
    const/4 p0, 0x0

    .line 367
    return-object p0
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
