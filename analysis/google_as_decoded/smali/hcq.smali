.class public final Lhcq;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field private final b:Lnzn;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmi;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lhcq;->a:Llph;

    .line 4
    .line 5
    return-void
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
.end method

.method public constructor <init>(Lnzn;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhcq;->b:Lnzn;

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
.method public final a()Lhcp;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v0, v0, Lhcq;->b:Lnzn;

    .line 4
    .line 5
    iget-object v1, v0, Lnzn;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lhba;

    .line 12
    .line 13
    iget-boolean v1, v1, Lhba;->e:Z

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, Lnzn;->a:Ljava/lang/Object;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v1, v0, Lnzn;->c:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v3, Lhcs;

    .line 28
    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-direct {v3, v0, v4}, Lhcs;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v3, Lhcr;

    .line 38
    .line 39
    invoke-direct {v3}, Lhcr;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->flatMap(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    sget-object v3, Lled;->b:Lj$/util/stream/Collector;

    .line 47
    .line 48
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Llhz;

    .line 53
    .line 54
    iget-object v0, v0, Lnzn;->a:Ljava/lang/Object;

    .line 55
    .line 56
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v3, Lhcs;

    .line 61
    .line 62
    invoke-direct {v3, v1, v2}, Lhcs;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v3}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sget-object v1, Lled;->b:Lj$/util/stream/Collector;

    .line 70
    .line 71
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Ljava/util/Set;

    .line 76
    .line 77
    :goto_0
    sget v1, Llgq;->d:I

    .line 78
    .line 79
    new-instance v1, Llgl;

    .line 80
    .line 81
    invoke-direct {v1}, Llgl;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_1

    .line 93
    .line 94
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    check-cast v3, Lbrj;

    .line 99
    .line 100
    invoke-interface {v3}, Lbrj;->a()Lbri;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v1, v3}, Llgl;->h(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_1
    invoke-virtual {v1}, Llgl;->g()Llgq;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    new-instance v1, Lhcp;

    .line 113
    .line 114
    invoke-direct {v1, v0}, Lhcp;-><init>(Llgq;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1}, Lhcp;->b()V

    .line 118
    .line 119
    .line 120
    sget-object v0, Lhcq;->a:Llph;

    .line 121
    .line 122
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const/16 v3, 0x2b

    .line 127
    .line 128
    const-string v4, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/AnnotatorProcessorFactory"

    .line 129
    .line 130
    const-string v5, "createAnnotatorProcessor"

    .line 131
    .line 132
    const-string v6, "AnnotatorProcessorFactory.java"

    .line 133
    .line 134
    invoke-interface {v0, v4, v5, v3, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Llpe;

    .line 139
    .line 140
    iget-object v3, v1, Lhcp;->b:Llgy;

    .line 141
    .line 142
    new-instance v7, Ljava/io/StringWriter;

    .line 143
    .line 144
    invoke-direct {v7}, Ljava/io/StringWriter;-><init>()V

    .line 145
    .line 146
    .line 147
    new-instance v8, Ljava/io/PrintWriter;

    .line 148
    .line 149
    invoke-direct {v8, v7}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 150
    .line 151
    .line 152
    const-string v9, "\n\n"

    .line 153
    .line 154
    invoke-virtual {v8, v9}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v10, "--------"

    .line 158
    .line 159
    invoke-virtual {v8, v10}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v8, v9}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    new-instance v9, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    new-instance v10, Ljava/util/HashSet;

    .line 171
    .line 172
    invoke-direct {v10}, Ljava/util/HashSet;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3}, Llgy;->p()Llhz;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    invoke-static {v11}, Llgq;->x(Ljava/lang/Iterable;)Llgq;

    .line 180
    .line 181
    .line 182
    move-result-object v11

    .line 183
    move-object v12, v11

    .line 184
    check-cast v12, Llmc;

    .line 185
    .line 186
    iget v12, v12, Llmc;->c:I

    .line 187
    .line 188
    move v13, v2

    .line 189
    :goto_2
    const-string v14, "\n"

    .line 190
    .line 191
    if-ge v13, v12, :cond_6

    .line 192
    .line 193
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v15

    .line 197
    check-cast v15, Ljava/lang/String;

    .line 198
    .line 199
    sget-object v2, Llmc;->a:Llgq;

    .line 200
    .line 201
    invoke-virtual {v3, v15, v2}, Llgy;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    check-cast v2, Llgq;

    .line 206
    .line 207
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 208
    .line 209
    .line 210
    move-result v15

    .line 211
    move-object/from16 v16, v3

    .line 212
    .line 213
    const/4 v3, 0x0

    .line 214
    :goto_3
    add-int/lit8 v17, v13, 0x1

    .line 215
    .line 216
    if-ge v3, v15, :cond_5

    .line 217
    .line 218
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v17

    .line 222
    move-object/from16 v18, v2

    .line 223
    .line 224
    move-object/from16 v2, v17

    .line 225
    .line 226
    check-cast v2, Lbrg;

    .line 227
    .line 228
    invoke-interface {v10, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v17

    .line 232
    if-eqz v17, :cond_2

    .line 233
    .line 234
    move-object/from16 v25, v1

    .line 235
    .line 236
    move-object/from16 v19, v10

    .line 237
    .line 238
    move-object/from16 v20, v11

    .line 239
    .line 240
    move/from16 v21, v12

    .line 241
    .line 242
    :goto_4
    move/from16 v23, v13

    .line 243
    .line 244
    move/from16 v24, v15

    .line 245
    .line 246
    goto/16 :goto_7

    .line 247
    .line 248
    :cond_2
    invoke-interface {v10, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-object/from16 v19, v10

    .line 252
    .line 253
    iget-object v10, v2, Lbrg;->b:Lbql;

    .line 254
    .line 255
    iget-object v10, v10, Lbql;->a:Llgq;

    .line 256
    .line 257
    move-object/from16 v20, v11

    .line 258
    .line 259
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 260
    .line 261
    .line 262
    move-result v11

    .line 263
    move/from16 v21, v12

    .line 264
    .line 265
    const/4 v12, 0x0

    .line 266
    :goto_5
    if-ge v12, v11, :cond_4

    .line 267
    .line 268
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v17

    .line 272
    move-object/from16 v22, v10

    .line 273
    .line 274
    move-object/from16 v10, v17

    .line 275
    .line 276
    check-cast v10, Ldyt;

    .line 277
    .line 278
    iget-object v10, v10, Ldyt;->b:Ljava/lang/String;

    .line 279
    .line 280
    invoke-virtual {v8, v10}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    move/from16 v17, v11

    .line 284
    .line 285
    iget-object v11, v2, Lbrg;->a:Lbre;

    .line 286
    .line 287
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    move-result-object v11

    .line 291
    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v11

    .line 295
    move/from16 v23, v13

    .line 296
    .line 297
    iget-object v13, v2, Lbrg;->a:Lbre;

    .line 298
    .line 299
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    move-result-object v13

    .line 303
    invoke-virtual {v13}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v13

    .line 307
    move/from16 v24, v15

    .line 308
    .line 309
    new-instance v15, Ljava/lang/StringBuilder;

    .line 310
    .line 311
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    move-object/from16 v25, v1

    .line 318
    .line 319
    const-string v1, " [ id = \"googlegreen dark\" URL = \"http://cs/?q="

    .line 320
    .line 321
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    const-string v1, "\" target = \"_parent\"]"

    .line 328
    .line 329
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v8, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    const-string v1, " -> "

    .line 343
    .line 344
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    iget-object v10, v2, Lbrg;->c:Lbrf;

    .line 354
    .line 355
    iget-object v10, v10, Lbrf;->b:Llgq;

    .line 356
    .line 357
    const/4 v11, 0x0

    .line 358
    :goto_6
    move-object v15, v10

    .line 359
    check-cast v15, Llmc;

    .line 360
    .line 361
    iget v15, v15, Llmc;->c:I

    .line 362
    .line 363
    add-int/lit8 v26, v12, 0x1

    .line 364
    .line 365
    if-ge v11, v15, :cond_3

    .line 366
    .line 367
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v15

    .line 371
    check-cast v15, Ldyt;

    .line 372
    .line 373
    iget-object v15, v15, Ldyt;->b:Ljava/lang/String;

    .line 374
    .line 375
    invoke-virtual {v8, v15}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v9, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    add-int/lit8 v11, v11, 0x1

    .line 391
    .line 392
    goto :goto_6

    .line 393
    :cond_3
    move/from16 v11, v17

    .line 394
    .line 395
    move-object/from16 v10, v22

    .line 396
    .line 397
    move/from16 v13, v23

    .line 398
    .line 399
    move/from16 v15, v24

    .line 400
    .line 401
    move-object/from16 v1, v25

    .line 402
    .line 403
    move/from16 v12, v26

    .line 404
    .line 405
    goto/16 :goto_5

    .line 406
    .line 407
    :cond_4
    move-object/from16 v25, v1

    .line 408
    .line 409
    goto/16 :goto_4

    .line 410
    .line 411
    :goto_7
    add-int/lit8 v3, v3, 0x1

    .line 412
    .line 413
    move-object/from16 v2, v18

    .line 414
    .line 415
    move-object/from16 v10, v19

    .line 416
    .line 417
    move-object/from16 v11, v20

    .line 418
    .line 419
    move/from16 v12, v21

    .line 420
    .line 421
    move/from16 v13, v23

    .line 422
    .line 423
    move/from16 v15, v24

    .line 424
    .line 425
    move-object/from16 v1, v25

    .line 426
    .line 427
    goto/16 :goto_3

    .line 428
    .line 429
    :cond_5
    move-object/from16 v3, v16

    .line 430
    .line 431
    move/from16 v13, v17

    .line 432
    .line 433
    const/4 v2, 0x0

    .line 434
    goto/16 :goto_2

    .line 435
    .line 436
    :cond_6
    move-object/from16 v25, v1

    .line 437
    .line 438
    const-string v1, ""

    .line 439
    .line 440
    invoke-virtual {v8, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v1

    .line 447
    invoke-virtual {v8, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v8, v14}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v7}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    const-string v2, "Annotator Graph:\n%s"

    .line 458
    .line 459
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    sget-object v0, Lhcq;->a:Llph;

    .line 463
    .line 464
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    const/16 v2, 0x2e

    .line 469
    .line 470
    invoke-interface {v1, v4, v5, v2, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 471
    .line 472
    .line 473
    move-result-object v1

    .line 474
    check-cast v1, Llpe;

    .line 475
    .line 476
    move-object/from16 v2, v25

    .line 477
    .line 478
    iget-object v3, v2, Lhcp;->c:Lecm;

    .line 479
    .line 480
    iget-object v3, v3, Lecm;->b:Llhz;

    .line 481
    .line 482
    invoke-static {v3}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 483
    .line 484
    .line 485
    move-result-object v3

    .line 486
    const-string v7, ","

    .line 487
    .line 488
    invoke-static {v7, v3}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    const-string v8, "Allowlisted packages: %s"

    .line 493
    .line 494
    invoke-interface {v1, v8, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    const/16 v1, 0x31

    .line 502
    .line 503
    invoke-interface {v0, v4, v5, v1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    check-cast v0, Llpe;

    .line 508
    .line 509
    iget-object v1, v2, Lhcp;->b:Llgy;

    .line 510
    .line 511
    invoke-virtual {v1}, Llgy;->p()Llhz;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    invoke-static {v7, v1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    const-string v3, "Annotators: Keys = %s"

    .line 520
    .line 521
    invoke-interface {v0, v3, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 522
    .line 523
    .line 524
    return-object v2
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method
