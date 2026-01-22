.class public final synthetic Lcbd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lcbi;


# direct methods
.method public synthetic constructor <init>(Lcbi;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcbd;->a:Lcbi;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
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
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lcao;

    .line 4
    .line 5
    iget-object v1, v0, Lcao;->a:Llgq;

    .line 6
    .line 7
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    move-object/from16 v3, p0

    .line 12
    .line 13
    iget-object v3, v3, Lcbd;->a:Lcbi;

    .line 14
    .line 15
    const-string v5, "evaluateInputSessionData"

    .line 16
    .line 17
    const-string v6, "com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator"

    .line 18
    .line 19
    const-string v7, "InputSessionDataEvaluator.java"

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    sget-object v0, Lcaz;->a:Llph;

    .line 24
    .line 25
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/16 v1, 0x3b

    .line 30
    .line 31
    invoke-interface {v0, v6, v5, v1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Llpe;

    .line 36
    .line 37
    const-string v1, "InputSessionDataEvaluator#evaluateInputSessionData: data.fillRequests() is empty."

    .line 38
    .line 39
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sget-object v0, Llmc;->a:Llgq;

    .line 43
    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_0
    move-object v2, v1

    .line 47
    check-cast v2, Llmc;

    .line 48
    .line 49
    iget v8, v2, Llmc;->c:I

    .line 50
    .line 51
    const-class v9, Lcaw;

    .line 52
    .line 53
    invoke-static {v9}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    const/4 v10, 0x1

    .line 58
    if-le v8, v10, :cond_1

    .line 59
    .line 60
    sget-object v8, Lcaz;->a:Llph;

    .line 61
    .line 62
    invoke-virtual {v8}, Llpf;->l()Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    const/16 v10, 0x41

    .line 67
    .line 68
    invoke-interface {v8, v6, v5, v10, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    check-cast v8, Llpe;

    .line 73
    .line 74
    iget v10, v2, Llmc;->c:I

    .line 75
    .line 76
    const-string v11, "InputSessionDataEvaluator#evaluateInputSessionData: input session with multiple (%d) Autofill requests."

    .line 77
    .line 78
    invoke-interface {v8, v11, v10}, Llpe;->t(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    sget-object v8, Lcaw;->a:Lcaw;

    .line 82
    .line 83
    invoke-interface {v9, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    :cond_1
    iget-object v0, v0, Lcao;->b:Lj$/util/Optional;

    .line 87
    .line 88
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    const-string v10, ""

    .line 93
    .line 94
    if-eqz v8, :cond_2

    .line 95
    .line 96
    sget-object v8, Lcaz;->a:Llph;

    .line 97
    .line 98
    invoke-virtual {v8}, Llpf;->m()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    const/16 v11, 0x4f

    .line 103
    .line 104
    invoke-interface {v8, v6, v5, v11, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    check-cast v8, Llpe;

    .line 109
    .line 110
    const-string v11, "InputSessionDataEvaluator#evaluateInputSessionData: input session not available."

    .line 111
    .line 112
    invoke-interface {v8, v11}, Llpe;->s(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    sget-object v8, Lcaw;->d:Lcaw;

    .line 116
    .line 117
    invoke-interface {v9, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_2
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    check-cast v8, Lbys;

    .line 126
    .line 127
    iget-object v8, v8, Lbys;->c:Ljava/util/Deque;

    .line 128
    .line 129
    const/4 v11, 0x0

    .line 130
    invoke-static {v8, v11}, Lhgz;->u(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    check-cast v8, Landroid/util/Pair;

    .line 135
    .line 136
    if-eqz v8, :cond_3

    .line 137
    .line 138
    iget-object v8, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v8, Ljava/lang/String;

    .line 141
    .line 142
    invoke-static {v8}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    :cond_3
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    check-cast v8, Lbys;

    .line 151
    .line 152
    iget-boolean v8, v8, Lbys;->g:Z

    .line 153
    .line 154
    if-eqz v8, :cond_4

    .line 155
    .line 156
    sget-object v8, Lcaz;->a:Llph;

    .line 157
    .line 158
    invoke-virtual {v8}, Llpf;->m()Lloq;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    const/16 v11, 0x5f

    .line 163
    .line 164
    invoke-interface {v8, v6, v5, v11, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    check-cast v8, Llpe;

    .line 169
    .line 170
    const-string v11, "InputSessionDataEvaluator#evaluateInputSessionData: text pasted interaction."

    .line 171
    .line 172
    invoke-interface {v8, v11}, Llpe;->s(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    sget-object v8, Lcaw;->f:Lcaw;

    .line 176
    .line 177
    invoke-interface {v9, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    :cond_4
    :goto_0
    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    .line 181
    .line 182
    .line 183
    move-result v8

    .line 184
    if-eqz v8, :cond_5

    .line 185
    .line 186
    sget-object v8, Lcaz;->a:Llph;

    .line 187
    .line 188
    invoke-virtual {v8}, Llpf;->m()Lloq;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    const/16 v11, 0x65

    .line 193
    .line 194
    invoke-interface {v8, v6, v5, v11, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    check-cast v8, Llpe;

    .line 199
    .line 200
    const-string v11, "InputSessionDataEvaluator#evaluateInputSessionData: no label."

    .line 201
    .line 202
    invoke-interface {v8, v11}, Llpe;->s(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    sget-object v8, Lcaw;->b:Lcaw;

    .line 206
    .line 207
    invoke-interface {v9, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    :cond_5
    invoke-static {v9}, Ljava/util/EnumSet;->copyOf(Ljava/util/Collection;)Ljava/util/EnumSet;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    sget-object v11, Lcaw;->e:Lcaw;

    .line 215
    .line 216
    invoke-virtual {v8, v11}, Ljava/util/EnumSet;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    new-instance v11, Llgl;

    .line 220
    .line 221
    invoke-direct {v11}, Llgl;-><init>()V

    .line 222
    .line 223
    .line 224
    iget v2, v2, Llmc;->c:I

    .line 225
    .line 226
    const/4 v12, 0x0

    .line 227
    :goto_1
    if-ge v12, v2, :cond_8

    .line 228
    .line 229
    iget-object v13, v3, Lcbi;->c:Lcaz;

    .line 230
    .line 231
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v14

    .line 235
    check-cast v14, Lcav;

    .line 236
    .line 237
    move-object/from16 p1, v5

    .line 238
    .line 239
    iget-wide v4, v14, Lcav;->a:J

    .line 240
    .line 241
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 242
    .line 243
    .line 244
    move-result v15

    .line 245
    if-eqz v15, :cond_7

    .line 246
    .line 247
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v15

    .line 251
    check-cast v15, Lbys;

    .line 252
    .line 253
    invoke-virtual {v15}, Lbys;->b()V

    .line 254
    .line 255
    .line 256
    iget-object v15, v15, Lbys;->f:Ljava/util/Map;

    .line 257
    .line 258
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    invoke-interface {v15, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    check-cast v4, Lbyr;

    .line 267
    .line 268
    if-eqz v4, :cond_7

    .line 269
    .line 270
    iget-boolean v4, v4, Lbyr;->a:Z

    .line 271
    .line 272
    if-nez v4, :cond_6

    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_6
    invoke-virtual {v13, v14, v10, v9}, Lcaz;->a(Lcav;Ljava/lang/String;Ljava/util/Set;)Lcax;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    invoke-virtual {v11, v4}, Llgl;->h(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    move-object/from16 v15, p1

    .line 283
    .line 284
    goto :goto_3

    .line 285
    :cond_7
    :goto_2
    sget-object v4, Lcaz;->a:Llph;

    .line 286
    .line 287
    invoke-virtual {v4}, Llpf;->m()Lloq;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    const/16 v5, 0x73

    .line 292
    .line 293
    move-object/from16 v15, p1

    .line 294
    .line 295
    invoke-interface {v4, v6, v15, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    check-cast v4, Llpe;

    .line 300
    .line 301
    const-string v5, "InputSessionDataEvaluator#evaluateInputSessionData: no user interaction."

    .line 302
    .line 303
    invoke-interface {v4, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v13, v14, v10, v8}, Lcaz;->a(Lcav;Ljava/lang/String;Ljava/util/Set;)Lcax;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    invoke-virtual {v11, v4}, Llgl;->h(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    :goto_3
    add-int/lit8 v12, v12, 0x1

    .line 314
    .line 315
    move-object v5, v15

    .line 316
    goto :goto_1

    .line 317
    :cond_8
    invoke-virtual {v11}, Llgl;->g()Llgq;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    :goto_4
    const/4 v4, 0x0

    .line 322
    :goto_5
    move-object v1, v0

    .line 323
    check-cast v1, Llmc;

    .line 324
    .line 325
    iget v1, v1, Llmc;->c:I

    .line 326
    .line 327
    if-ge v4, v1, :cond_a

    .line 328
    .line 329
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    check-cast v1, Lcax;

    .line 334
    .line 335
    sget-object v2, Lcbi;->a:Llph;

    .line 336
    .line 337
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    const-string v5, "sendDataToLogger"

    .line 342
    .line 343
    const/16 v6, 0xd5

    .line 344
    .line 345
    const-string v7, "com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl"

    .line 346
    .line 347
    const-string v8, "LearningControllerImpl.java"

    .line 348
    .line 349
    invoke-interface {v2, v7, v5, v6, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    check-cast v2, Llpe;

    .line 354
    .line 355
    const-string v5, "LearningControllerImpl#sendDataToLogger: ### %s"

    .line 356
    .line 357
    invoke-interface {v2, v5, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    iget-object v2, v3, Lcbi;->d:Llhz;

    .line 361
    .line 362
    invoke-virtual {v2}, Llhz;->br()Llnq;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    add-int/lit8 v6, v4, 0x1

    .line 371
    .line 372
    if-eqz v5, :cond_9

    .line 373
    .line 374
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v5

    .line 378
    check-cast v5, Lcaj;

    .line 379
    .line 380
    invoke-interface {v5, v1}, Lcaj;->a(Lcax;)V

    .line 381
    .line 382
    .line 383
    goto :goto_6

    .line 384
    :cond_9
    move v4, v6

    .line 385
    goto :goto_5

    .line 386
    :cond_a
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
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
.end method
