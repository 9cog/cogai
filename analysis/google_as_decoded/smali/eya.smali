.class public final Leya;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lbnv;

.field public final b:Lexo;

.field public final c:Lofi;

.field public final d:Lokh;

.field public final e:Lhdy;

.field public final f:Lj$/util/Optional;

.field public final g:Lhdy;

.field public final h:Lfjp;

.field public final i:Lfhy;

.field public final j:Ljzm;

.field private final k:Lehd;

.field private final l:Lebm;

.field private final m:Lj$/util/Optional;

.field private final n:Llxu;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lehd;Ljzm;Lbnv;Lfjp;Lfil;Lfhy;Lexo;Llxu;Lofi;Lokh;Lebm;Lhdy;Lj$/util/Optional;Lj$/util/Optional;Lhdy;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    move-object/from16 v9, p10

    move-object/from16 v10, p11

    move-object/from16 v11, p12

    move-object/from16 v12, p13

    move-object/from16 v13, p14

    move-object/from16 v14, p15

    move-object/from16 v15, p16

    const-string v0, "context"

    move-object/from16 v15, p1

    invoke-static {v15, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "activeUsersLogger"

    invoke-static {v1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modelCoordinator"

    invoke-static {v2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "uiSurfaceToBackendMapProvider"

    invoke-static {v3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "systemRequest"

    invoke-static {v4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "echoSettingsRepository"

    invoke-static {v5, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionManager"

    invoke-static {v6, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outputConnector"

    invoke-static {v7, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timeSource"

    invoke-static {v8, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isHotseatSuggestionsEnabled"

    invoke-static {v9, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "echoCoroutineScope"

    invoke-static {v10, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "buildInfo"

    invoke-static {v11, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configReader"

    invoke-static {v12, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "peopleModuleState"

    invoke-static {v13, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "postureManager"

    invoke-static {v14, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appPredictionConfigReader"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    iput-object v1, v0, Leya;->k:Lehd;

    iput-object v2, v0, Leya;->j:Ljzm;

    iput-object v3, v0, Leya;->a:Lbnv;

    iput-object v4, v0, Leya;->h:Lfjp;

    iput-object v6, v0, Leya;->i:Lfhy;

    iput-object v7, v0, Leya;->b:Lexo;

    iput-object v8, v0, Leya;->n:Llxu;

    iput-object v9, v0, Leya;->c:Lofi;

    iput-object v10, v0, Leya;->d:Lokh;

    iput-object v11, v0, Leya;->l:Lebm;

    iput-object v12, v0, Leya;->e:Lhdy;

    iput-object v13, v0, Leya;->f:Lj$/util/Optional;

    iput-object v14, v0, Leya;->m:Lj$/util/Optional;

    iput-object v15, v0, Leya;->g:Lhdy;

    new-instance v1, Lexr;

    invoke-direct {v1, v0}, Lexr;-><init>(Leya;)V

    invoke-virtual {v5, v1}, Lfil;->h(Lofx;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/app/prediction/AppPredictionSessionId;Landroid/app/prediction/AppTargetEvent;Loei;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p3, Lexs;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lexs;

    .line 7
    .line 8
    iget v1, v0, Lexs;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lexs;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lexs;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lexs;-><init>(Leya;Loei;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lexs;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Loeq;->a:Loeq;

    .line 28
    .line 29
    iget v2, v0, Lexs;->c:I

    .line 30
    .line 31
    const-string v3, "share"

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lexs;->f:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p2, v0, Lexs;->e:Landroid/app/prediction/AppTargetEvent;

    .line 41
    .line 42
    iget-object p1, v0, Lexs;->d:Leya;

    .line 43
    .line 44
    invoke-static {p3}, Lobr;->k(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object v4, p2

    .line 48
    move-object v10, p1

    .line 49
    move-object p1, p0

    .line 50
    move-object p0, v10

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p3}, Lobr;->k(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p3, p0, Leya;->i:Lfhy;

    .line 64
    .line 65
    invoke-virtual {p3, p1}, Lfhy;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_10

    .line 70
    .line 71
    invoke-static {p1, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    if-nez p3, :cond_3

    .line 76
    .line 77
    iget-object p3, p0, Leya;->g:Lhdy;

    .line 78
    .line 79
    invoke-interface {p3}, Lhdy;->f()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    check-cast p3, Lfjw;

    .line 84
    .line 85
    iget-boolean p3, p3, Lfjw;->d:Z

    .line 86
    .line 87
    if-eqz p3, :cond_10

    .line 88
    .line 89
    :cond_3
    sget-object p3, Lewd;->l:Ljava/util/List;

    .line 90
    .line 91
    invoke-interface {p3, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p3

    .line 95
    if-nez p3, :cond_4

    .line 96
    .line 97
    iget-object p3, p0, Leya;->e:Lhdy;

    .line 98
    .line 99
    invoke-interface {p3}, Lhdy;->f()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    check-cast p3, Lexb;

    .line 104
    .line 105
    iget-wide v5, p3, Lexb;->e:J

    .line 106
    .line 107
    iput-object p0, v0, Lexs;->d:Leya;

    .line 108
    .line 109
    iput-object p2, v0, Lexs;->e:Landroid/app/prediction/AppTargetEvent;

    .line 110
    .line 111
    iput-object p1, v0, Lexs;->f:Ljava/lang/String;

    .line 112
    .line 113
    iput v4, v0, Lexs;->c:I

    .line 114
    .line 115
    invoke-static {v5, v6, v0}, Lokl;->e(JLoei;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p3

    .line 119
    if-ne p3, v1, :cond_4

    .line 120
    .line 121
    return-object v1

    .line 122
    :cond_4
    move-object v4, p2

    .line 123
    :goto_1
    iget-object p2, p0, Leya;->i:Lfhy;

    .line 124
    .line 125
    invoke-virtual {p2}, Lfhy;->c()Ljava/util/Set;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    new-instance p3, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    :cond_5
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_6

    .line 143
    .line 144
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    move-object v1, v0

    .line 149
    check-cast v1, Ljava/lang/String;

    .line 150
    .line 151
    iget-object v2, p0, Leya;->i:Lfhy;

    .line 152
    .line 153
    invoke-virtual {v2, v1}, Lfhy;->f(Ljava/lang/String;)Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-nez v1, :cond_5

    .line 158
    .line 159
    invoke-interface {p3, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_6
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 168
    .line 169
    .line 170
    move-result p3

    .line 171
    if-eqz p3, :cond_7

    .line 172
    .line 173
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p3

    .line 177
    check-cast p3, Ljava/lang/String;

    .line 178
    .line 179
    iget-object v0, p0, Leya;->b:Lexo;

    .line 180
    .line 181
    invoke-interface {v0, p3}, Lexo;->b(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_7
    iget-object p2, p0, Leya;->n:Llxu;

    .line 186
    .line 187
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    const-string p2, "instant(...)"

    .line 192
    .line 193
    invoke-static {v6, p2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object v7, p0, Leya;->h:Lfjp;

    .line 197
    .line 198
    iget-object p2, p0, Leya;->m:Lj$/util/Optional;

    .line 199
    .line 200
    new-instance p3, Lexp;

    .line 201
    .line 202
    invoke-direct {p3}, Lexp;-><init>()V

    .line 203
    .line 204
    .line 205
    invoke-static {p2, p3}, Logy;->d(Lj$/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    check-cast p2, Lfey;

    .line 210
    .line 211
    invoke-interface {p2}, Lfey;->a()Leww;

    .line 212
    .line 213
    .line 214
    move-result-object v8

    .line 215
    iget-object v9, p0, Leya;->e:Lhdy;

    .line 216
    .line 217
    move-object v5, p1

    .line 218
    invoke-static/range {v4 .. v9}, Lewj;->a(Landroid/app/prediction/AppTargetEvent;Ljava/lang/String;Lj$/time/Instant;Lfjp;Leww;Lhdy;)Lewk;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    if-nez p2, :cond_8

    .line 223
    .line 224
    goto/16 :goto_8

    .line 225
    .line 226
    :cond_8
    iget-object p3, p0, Leya;->j:Ljzm;

    .line 227
    .line 228
    const-string v0, "uiSurface"

    .line 229
    .line 230
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    const v1, -0x6a8b6f23

    .line 238
    .line 239
    .line 240
    if-eq v0, v1, :cond_b

    .line 241
    .line 242
    const v1, -0x36059a58    # -2051253.0f

    .line 243
    .line 244
    .line 245
    if-eq v0, v1, :cond_a

    .line 246
    .line 247
    const v1, 0x6854fdf

    .line 248
    .line 249
    .line 250
    if-eq v0, v1, :cond_9

    .line 251
    .line 252
    goto :goto_6

    .line 253
    :cond_9
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_c

    .line 258
    .line 259
    iget-object p3, p3, Ljzm;->a:Ljava/lang/Object;

    .line 260
    .line 261
    invoke-interface {p3, p1, p2}, Lfjf;->h(Ljava/lang/String;Lewk;)V

    .line 262
    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_a
    const-string v0, "search"

    .line 266
    .line 267
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    if-eqz v0, :cond_c

    .line 272
    .line 273
    iget-object p1, p3, Ljzm;->d:Ljava/lang/Object;

    .line 274
    .line 275
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 284
    .line 285
    .line 286
    move-result p3

    .line 287
    if-eqz p3, :cond_d

    .line 288
    .line 289
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p3

    .line 293
    check-cast p3, Lfff;

    .line 294
    .line 295
    invoke-interface {p3}, Lfff;->g()V

    .line 296
    .line 297
    .line 298
    goto :goto_4

    .line 299
    :cond_b
    const-string v0, "smartspace"

    .line 300
    .line 301
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-eqz v0, :cond_c

    .line 306
    .line 307
    iget-object p1, p3, Ljzm;->b:Ljava/lang/Object;

    .line 308
    .line 309
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 318
    .line 319
    .line 320
    move-result p3

    .line 321
    if-eqz p3, :cond_d

    .line 322
    .line 323
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object p3

    .line 327
    check-cast p3, Lffd;

    .line 328
    .line 329
    invoke-interface {p3}, Lffd;->g()V

    .line 330
    .line 331
    .line 332
    goto :goto_5

    .line 333
    :cond_c
    :goto_6
    iget-object p3, p3, Ljzm;->e:Ljava/lang/Object;

    .line 334
    .line 335
    check-cast p3, Lfjv;

    .line 336
    .line 337
    invoke-virtual {p3, p1, p2}, Lfjv;->a(Ljava/lang/String;Lewk;)V

    .line 338
    .line 339
    .line 340
    :cond_d
    :goto_7
    iget p1, p2, Lewk;->b:I

    .line 341
    .line 342
    const/4 p3, 0x3

    .line 343
    if-eq p1, p3, :cond_e

    .line 344
    .line 345
    const/4 p3, 0x4

    .line 346
    if-ne p1, p3, :cond_f

    .line 347
    .line 348
    :cond_e
    iget-object p1, p0, Leya;->a:Lbnv;

    .line 349
    .line 350
    invoke-interface {p1}, Lbnv;->c()V

    .line 351
    .line 352
    .line 353
    :cond_f
    iget-object p1, p2, Lewk;->d:Ljava/lang/String;

    .line 354
    .line 355
    sget-object p2, Lewe;->h:Lewe;

    .line 356
    .line 357
    iget-object p2, p2, Lewe;->s:Ljava/lang/String;

    .line 358
    .line 359
    invoke-static {p1, p2}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result p1

    .line 363
    if-eqz p1, :cond_10

    .line 364
    .line 365
    iget-object p0, p0, Leya;->k:Lehd;

    .line 366
    .line 367
    sget-object p1, Lehc;->l:Lehc;

    .line 368
    .line 369
    invoke-interface {p0, p1}, Lehd;->b(Lehc;)V

    .line 370
    .line 371
    .line 372
    :cond_10
    :goto_8
    sget-object p0, Locn;->a:Locn;

    .line 373
    .line 374
    return-object p0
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
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method public final b(Loei;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Leya;->g:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lfjw;

    .line 8
    .line 9
    iget-boolean v0, v0, Lfjw;->d:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Leya;->i:Lfhy;

    .line 15
    .line 16
    invoke-virtual {v0}, Lfhy;->c()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/String;

    .line 44
    .line 45
    new-instance v3, Lexy;

    .line 46
    .line 47
    invoke-direct {v3, p0}, Lexy;-><init>(Leya;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v3, v2}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-static {v1, p1}, Logl;->v(Ljava/util/Collection;Loei;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    sget-object p1, Loeq;->a:Loeq;

    .line 63
    .line 64
    if-ne p0, p1, :cond_2

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_2
    :goto_1
    sget-object p0, Locn;->a:Locn;

    .line 68
    .line 69
    return-object p0
.end method

.method public final c(Ljava/lang/String;ZLoei;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, Lexz;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lexz;

    .line 7
    .line 8
    iget v1, v0, Lexz;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lexz;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lexz;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lexz;-><init>(Leya;Loei;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lexz;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Loeq;->a:Loeq;

    .line 28
    .line 29
    iget v2, v0, Lexz;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-boolean p2, v0, Lexz;->a:Z

    .line 37
    .line 38
    iget-object p1, v0, Lexz;->f:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p0, v0, Lexz;->e:Leya;

    .line 41
    .line 42
    invoke-static {p3}, Lobr;->k(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Lobr;->k(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p3, p0, Leya;->i:Lfhy;

    .line 58
    .line 59
    const-string v2, "uiSurface"

    .line 60
    .line 61
    invoke-static {p1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v2, p3, Lfhy;->a:Ljava/util/Map;

    .line 65
    .line 66
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 71
    .line 72
    if-nez v2, :cond_3

    .line 73
    .line 74
    iget-object v2, p3, Lfhy;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 75
    .line 76
    :cond_3
    invoke-virtual {v2, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 77
    .line 78
    .line 79
    iget-object p3, p0, Leya;->g:Lhdy;

    .line 80
    .line 81
    invoke-interface {p3}, Lhdy;->f()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    check-cast p3, Lfjw;

    .line 86
    .line 87
    iget-boolean p3, p3, Lfjw;->d:Z

    .line 88
    .line 89
    if-nez p3, :cond_4

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_4
    if-nez p2, :cond_5

    .line 93
    .line 94
    iget-object p3, p0, Leya;->b:Lexo;

    .line 95
    .line 96
    invoke-interface {p3, p1}, Lexo;->b(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    iput-object p0, v0, Lexz;->e:Leya;

    .line 101
    .line 102
    iput-object p1, v0, Lexz;->f:Ljava/lang/String;

    .line 103
    .line 104
    iput-boolean v3, v0, Lexz;->a:Z

    .line 105
    .line 106
    iput v3, v0, Lexz;->d:I

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Leya;->b(Loei;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p3

    .line 112
    if-ne p3, v1, :cond_6

    .line 113
    .line 114
    return-object v1

    .line 115
    :cond_6
    :goto_1
    const-string p3, "hotseat"

    .line 116
    .line 117
    invoke-static {p1, p3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_7

    .line 122
    .line 123
    if-eqz p2, :cond_7

    .line 124
    .line 125
    iget-object p0, p0, Leya;->l:Lebm;

    .line 126
    .line 127
    :cond_7
    :goto_2
    sget-object p0, Locn;->a:Locn;

    .line 128
    .line 129
    return-object p0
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
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method public final d(Landroid/app/prediction/AppPredictionContext;Landroid/app/prediction/AppPredictionSessionId;)V
    .locals 6

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sessionId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lfli;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Llpe;

    .line 18
    .line 19
    const-string v1, "AppPredictionInputConnectorImpl#createPredictionSession"

    .line 20
    .line 21
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/app/prediction/AppPredictionContext;->getUiSurface()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "getUiSurface(...)"

    .line 29
    .line 30
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/app/prediction/AppPredictionContext;->getPredictedTargetCount()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {p1}, Landroid/app/prediction/AppPredictionContext;->getExtras()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-nez v2, :cond_0

    .line 42
    .line 43
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 44
    .line 45
    :cond_0
    iget-object v3, p0, Leya;->i:Lfhy;

    .line 46
    .line 47
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const-string v4, "uiSurface"

    .line 51
    .line 52
    invoke-static {v0, v4}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v4, "extras"

    .line 56
    .line 57
    invoke-static {v2, v4}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v4, "preserve_previous_sessions"

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    invoke-virtual {v2, v4, v5}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_1

    .line 68
    .line 69
    sget-object v2, Lewd;->l:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    invoke-virtual {v3, v0}, Lfhy;->d(Ljava/lang/String;)Ljava/util/Set;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_1

    .line 90
    .line 91
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v3, v4}, Lfhy;->e(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    monitor-enter v3

    .line 100
    :try_start_0
    iget-object v2, v3, Lfhy;->d:Llmp;

    .line 101
    .line 102
    invoke-interface {v2, v0, p2}, Llmp;->q(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iput-boolean v5, v3, Lfhy;->e:Z

    .line 106
    .line 107
    if-lez v1, :cond_2

    .line 108
    .line 109
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    iget-object v1, v3, Lfhy;->c:Ljava/util/Map;

    .line 114
    .line 115
    invoke-interface {v1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    .line 117
    .line 118
    :cond_2
    monitor-exit v3

    .line 119
    iget-object p0, p0, Leya;->j:Ljzm;

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/app/prediction/AppPredictionContext;->getUiSurface()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    const-string v0, "getUiSurface(...)"

    .line 126
    .line 127
    invoke-static {p2, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/app/prediction/AppPredictionContext;->getExtras()Landroid/os/Bundle;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    const-string v0, "uiSurface"

    .line 135
    .line 136
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Ljzm;->e:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v0, Lfjv;

    .line 142
    .line 143
    iget-object v1, v0, Lfjv;->b:Lfcv;

    .line 144
    .line 145
    invoke-interface {v1, p2, p1}, Lfcv;->e(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 146
    .line 147
    .line 148
    iget-object v0, v0, Lfjv;->c:Lj$/util/Optional;

    .line 149
    .line 150
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 151
    .line 152
    .line 153
    iget-object p0, p0, Ljzm;->a:Ljava/lang/Object;

    .line 154
    .line 155
    invoke-interface {p0, p2, p1}, Lfjf;->e(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :catchall_0
    move-exception p0

    .line 160
    monitor-exit v3

    .line 161
    throw p0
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
.end method

.method public final e(Landroid/app/prediction/AppPredictionSessionId;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Leya;->i:Lfhy;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lfhy;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    const-string v0, "share"

    .line 12
    .line 13
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Leya;->j:Ljzm;

    .line 20
    .line 21
    iget-object p0, p0, Leya;->b:Lexo;

    .line 22
    .line 23
    new-instance v1, Lext;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v1, p0, v2, v3}, Lext;-><init>(Ljava/lang/Object;I[B)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1, v1}, Ljzm;->d(Ljava/lang/String;Loft;)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Locn;->a:Locn;

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    iget-object v0, p0, Leya;->g:Lhdy;

    .line 37
    .line 38
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lfjw;

    .line 43
    .line 44
    iget-boolean v0, v0, Lfjw;->d:Z

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    const-string v0, "overview"

    .line 49
    .line 50
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, Leya;->i:Lfhy;

    .line 57
    .line 58
    invoke-virtual {v1, p1}, Lfhy;->f(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_2

    .line 63
    .line 64
    iget-object v1, p0, Leya;->b:Lexo;

    .line 65
    .line 66
    invoke-interface {v1, p1}, Lexo;->b(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v1, "hotseat"

    .line 70
    .line 71
    invoke-static {p1, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_5

    .line 76
    .line 77
    :cond_2
    const-string v1, "home"

    .line 78
    .line 79
    invoke-static {p1, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    iget-object v2, p0, Leya;->c:Lofi;

    .line 86
    .line 87
    invoke-interface {v2}, Lofi;->a()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-nez v2, :cond_5

    .line 98
    .line 99
    :cond_3
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 104
    .line 105
    iget-object p1, p0, Leya;->i:Lfhy;

    .line 106
    .line 107
    invoke-virtual {p1, v1}, Lfhy;->f(Ljava/lang/String;)Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_5

    .line 112
    .line 113
    iget-object p0, p0, Leya;->b:Lexo;

    .line 114
    .line 115
    new-instance p1, Lewx;

    .line 116
    .line 117
    invoke-direct {p1, v0}, Lewx;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {p0, p1}, Lexo;->c(Lewx;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_4
    iget-object v0, p0, Leya;->j:Ljzm;

    .line 125
    .line 126
    iget-object p0, p0, Leya;->b:Lexo;

    .line 127
    .line 128
    new-instance v1, Lext;

    .line 129
    .line 130
    const/4 v2, 0x0

    .line 131
    invoke-direct {v1, p0, v2}, Lext;-><init>(Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, p1, v1}, Ljzm;->d(Ljava/lang/String;Loft;)V

    .line 135
    .line 136
    .line 137
    sget-object p0, Locn;->a:Locn;

    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_5
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 141
    .line 142
    return-object p0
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
