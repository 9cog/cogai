.class public final synthetic Ldbm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ldbp;

.field public final synthetic b:Ldbo;


# direct methods
.method public synthetic constructor <init>(Ldbp;Ldbo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldbm;->a:Ldbp;

    .line 5
    .line 6
    iput-object p2, p0, Ldbm;->b:Ldbo;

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
.method public final onClick(Landroid/view/View;)V
    .locals 12

    .line 1
    iget-object p1, p0, Ldbm;->b:Ldbo;

    .line 2
    .line 3
    check-cast p1, Ldax;

    .line 4
    .line 5
    iget-object v0, p1, Ldax;->j:Ldbp;

    .line 6
    .line 7
    iget-object p0, p0, Ldbm;->a:Ldbp;

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1, p0}, Ldax;->f(Ldbp;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_5

    .line 18
    .line 19
    iget-object v1, p1, Ldax;->j:Ldbp;

    .line 20
    .line 21
    const-string v2, "onVoiceSelected"

    .line 22
    .line 23
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter"

    .line 24
    .line 25
    const-string v4, "TtsVoicesListAdapter.java"

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    invoke-virtual {v1, v5}, Ldbp;->D(Z)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object v1, Ldax;->d:Llph;

    .line 35
    .line 36
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Llpe;

    .line 41
    .line 42
    const/16 v5, 0x62

    .line 43
    .line 44
    invoke-interface {v1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Llpe;

    .line 49
    .line 50
    const-string v5, "TypingVoicesListAdapter::onVoiceSelected(). There was no selected voice..."

    .line 51
    .line 52
    invoke-interface {v1, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    const/4 v1, 0x1

    .line 56
    invoke-virtual {p0, v1}, Ldbp;->D(Z)V

    .line 57
    .line 58
    .line 59
    iput-object p0, p1, Ldax;->j:Ldbp;

    .line 60
    .line 61
    iget-object v1, p1, Ldax;->g:Ldbv;

    .line 62
    .line 63
    iget-object v5, p1, Ldax;->h:Ljava/util/Locale;

    .line 64
    .line 65
    sget-object v6, Ldhf;->a:Llph;

    .line 66
    .line 67
    invoke-virtual {v6}, Llns;->e()Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    check-cast v6, Llpe;

    .line 72
    .line 73
    const/16 v7, 0x49

    .line 74
    .line 75
    const-string v8, "com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl"

    .line 76
    .line 77
    const-string v9, "setDefaultVoiceForLocale"

    .line 78
    .line 79
    const-string v10, "TtsVoicesManagerNonPersistentImpl.java"

    .line 80
    .line 81
    invoke-interface {v6, v8, v9, v7, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    check-cast v6, Llpe;

    .line 86
    .line 87
    const-string v7, "TtsVoicesManagerNonPersistentImpl::setDefaultVoiceForLocale(): Locale: %s. Voice: %s"

    .line 88
    .line 89
    invoke-interface {v6, v7, v5, v0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v1, v1, Ldbv;->f:Ldgn;

    .line 93
    .line 94
    check-cast v1, Ldhf;

    .line 95
    .line 96
    iget-object v6, v1, Ldhf;->c:Ldgk;

    .line 97
    .line 98
    invoke-interface {v6}, Ldgk;->e()Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-nez v6, :cond_2

    .line 103
    .line 104
    sget-object v1, Ldhf;->a:Llph;

    .line 105
    .line 106
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Llpe;

    .line 111
    .line 112
    const/16 v5, 0x4e

    .line 113
    .line 114
    invoke-interface {v1, v8, v9, v5, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    check-cast v1, Llpe;

    .line 119
    .line 120
    const-string v5, "TtsVoicesManagerNonPersistentImpl::setDefaultVoiceForLocale(): synthesizer is not initialized."

    .line 121
    .line 122
    invoke-interface {v1, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_2
    iget-object v6, v1, Ldhf;->c:Ldgk;

    .line 127
    .line 128
    new-instance v7, Llmy;

    .line 129
    .line 130
    invoke-direct {v7, v5}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    const v11, 0x7fffffff

    .line 134
    .line 135
    .line 136
    invoke-interface {v6, v7, v11}, Ldgk;->a(Ljava/util/Collection;I)Llgy;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-virtual {v6, v5}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    check-cast v6, Llgq;

    .line 145
    .line 146
    if-eqz v6, :cond_4

    .line 147
    .line 148
    invoke-virtual {v6}, Llgq;->isEmpty()Z

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    if-nez v7, :cond_4

    .line 153
    .line 154
    invoke-virtual {v6, v0}, Llgq;->contains(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-nez v6, :cond_3

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_3
    iget-object v1, v1, Ldhf;->b:Lcpc;

    .line 162
    .line 163
    invoke-interface {v1, v5, v0}, Lcpc;->q(Ljava/util/Locale;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_4
    :goto_1
    sget-object v1, Ldhf;->a:Llph;

    .line 168
    .line 169
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    check-cast v1, Llpe;

    .line 174
    .line 175
    const/16 v6, 0x58

    .line 176
    .line 177
    invoke-interface {v1, v8, v9, v6, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    check-cast v1, Llpe;

    .line 182
    .line 183
    const-string v6, "TtsVoicesManagerNonPersistentImpl::setDefaultVoiceForLocale(): Voice %s is not valid for locale: %s!"

    .line 184
    .line 185
    invoke-interface {v1, v6, v0, v5}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :goto_2
    iget-object v1, p1, Ldax;->f:Lcnt;

    .line 189
    .line 190
    iget-object v5, p1, Ldax;->e:Landroid/content/Context;

    .line 191
    .line 192
    const v6, 0x7f1300f9

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    iget-object v6, p1, Ldax;->h:Ljava/util/Locale;

    .line 200
    .line 201
    iget-object v7, p1, Ldax;->i:Llgq;

    .line 202
    .line 203
    invoke-virtual {p0}, Llk;->b()I

    .line 204
    .line 205
    .line 206
    move-result p0

    .line 207
    invoke-virtual {v7, p0}, Llgq;->get(I)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    check-cast p0, Ljava/lang/String;

    .line 212
    .line 213
    invoke-static {v6}, Lclu;->e(Ljava/util/Locale;)Ljava/util/Locale;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    invoke-virtual {v6}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    sget-object v7, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 222
    .line 223
    invoke-virtual {v6, v7}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    add-int/lit8 v7, v7, -0x1

    .line 232
    .line 233
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    new-instance v7, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const-string v6, "-"

    .line 246
    .line 247
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v7, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    new-instance v6, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 260
    .line 261
    .line 262
    invoke-static {p0}, Ljava/nio/CharBuffer;->wrap(Ljava/lang/CharSequence;)Ljava/nio/CharBuffer;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-virtual {p0}, Ljava/nio/CharBuffer;->chars()Ljava/util/stream/IntStream;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    invoke-static {p0}, Lj$/util/stream/IntStream$VivifiedWrapper;->convert(Ljava/util/stream/IntStream;)Lj$/util/stream/IntStream;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    invoke-static {v6}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    new-instance v7, Lcyi;

    .line 278
    .line 279
    invoke-direct {v7, v6}, Lcyi;-><init>(Ljava/lang/StringBuilder;)V

    .line 280
    .line 281
    .line 282
    invoke-interface {p0, v7}, Lj$/util/stream/IntStream;->forEach(Ljava/util/function/IntConsumer;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 290
    .line 291
    .line 292
    move-result p0

    .line 293
    invoke-interface {v1, v5, p0}, Lcnt;->w(Ljava/lang/String;I)V

    .line 294
    .line 295
    .line 296
    sget-object p0, Ldax;->d:Llph;

    .line 297
    .line 298
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    check-cast p0, Llpe;

    .line 303
    .line 304
    const/16 v1, 0x70

    .line 305
    .line 306
    invoke-interface {p0, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    check-cast p0, Llpe;

    .line 311
    .line 312
    iget-object p1, p1, Ldax;->h:Ljava/util/Locale;

    .line 313
    .line 314
    const-string v1, "TypingVoicesListAdapter::onVoiceSelected(). New default voice: %s, Locale: %s"

    .line 315
    .line 316
    invoke-interface {p0, v1, v0, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    :cond_5
    :goto_3
    return-void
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
