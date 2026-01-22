.class public final Lfet;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfdc;


# static fields
.field public static final synthetic f:I


# instance fields
.field public final a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public b:Leyk;

.field public c:Ljava/util/List;

.field public d:Z

.field public final e:Lfjp;

.field private final g:Lofi;

.field private final h:Leyu;

.field private final i:Lhdy;

.field private final j:Lj$/util/Optional;

.field private final k:Lfil;

.field private final l:Lj$/util/Optional;

.field private final m:Lobx;

.field private final n:Lobx;

.field private o:Ljava/util/List;

.field private final p:Lj$/time/Instant;

.field private q:Ljava/util/List;

.field private final r:Lj$/time/Instant;

.field private s:Ljava/util/List;

.field private final t:Lj$/time/Instant;

.field private u:Lfen;

.field private v:I

.field private final w:Lfhy;

.field private final x:Lfau;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [Lkxe;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    sget-object v2, Lkxe;->b:Lkxe;

    .line 6
    .line 7
    aput-object v2, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    sget-object v2, Lkxe;->d:Lkxe;

    .line 11
    .line 12
    aput-object v2, v0, v1

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    sget-object v2, Lkxe;->e:Lkxe;

    .line 16
    .line 17
    aput-object v2, v0, v1

    .line 18
    .line 19
    invoke-static {v0}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    return-void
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
.end method

.method public constructor <init>(Llxu;Lofi;Lfhy;Lfaj;Lfam;Lfjp;Leyu;Lhdy;Landroid/content/Context;Lfau;Lj$/util/Optional;Lfil;Lebm;Lj$/util/Optional;Lnco;)V
    .locals 14

    move-object v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p10

    move-object/from16 v9, p11

    move-object/from16 v10, p12

    move-object/from16 v11, p14

    const-string v12, "timeSource"

    move-object v13, p1

    invoke-static {p1, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "numAvailableHotseatPredictionSpots"

    invoke-static {v1, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "sessionManager"

    invoke-static {v2, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "echoBroadcastReceiver"

    invoke-static {v3, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "onPackageChangedListener"

    invoke-static {v4, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "systemRequest"

    invoke-static {v5, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "eventBuffer"

    invoke-static {v6, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "configReader"

    invoke-static {v7, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "context"

    move-object/from16 v13, p9

    invoke-static {v13, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "predictorScorer"

    invoke-static {v8, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "peoplePromoter"

    invoke-static {v9, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "echoSettingsRepository"

    invoke-static {v10, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "buildInfo"

    move-object/from16 v13, p13

    invoke-static {v13, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "mediaAppProvider"

    invoke-static {v11, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "predictionTrigger"

    move-object/from16 v13, p15

    invoke-static {v13, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lfet;->g:Lofi;

    iput-object v2, v0, Lfet;->w:Lfhy;

    iput-object v5, v0, Lfet;->e:Lfjp;

    iput-object v6, v0, Lfet;->h:Leyu;

    iput-object v7, v0, Lfet;->i:Lhdy;

    iput-object v8, v0, Lfet;->x:Lfau;

    iput-object v9, v0, Lfet;->j:Lj$/util/Optional;

    iput-object v10, v0, Lfet;->k:Lfil;

    iput-object v11, v0, Lfet;->l:Lj$/util/Optional;

    new-instance v1, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v1, v0, Lfet;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    new-instance v1, Lfes;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lfes;-><init>(Lfet;I)V

    new-instance v2, Locf;

    invoke-direct {v2, v1}, Locf;-><init>(Lofi;)V

    iput-object v2, v0, Lfet;->m:Lobx;

    new-instance v1, Lfes;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lfes;-><init>(Lfet;I)V

    new-instance v5, Locf;

    invoke-direct {v5, v1}, Locf;-><init>(Lofi;)V

    iput-object v5, v0, Lfet;->n:Lobx;

    sget-object v1, Lodc;->a:Lodc;

    iput-object v1, v0, Lfet;->o:Ljava/util/List;

    .line 2
    sget-object v1, Lj$/time/Instant;->EPOCH:Lj$/time/Instant;

    const-string v5, "EPOCH"

    invoke-static {v1, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, Lfet;->p:Lj$/time/Instant;

    sget-object v1, Lodc;->a:Lodc;

    iput-object v1, v0, Lfet;->q:Ljava/util/List;

    sget-object v1, Lj$/time/Instant;->EPOCH:Lj$/time/Instant;

    .line 3
    invoke-static {v1, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, Lfet;->r:Lj$/time/Instant;

    sget-object v1, Lodc;->a:Lodc;

    iput-object v1, v0, Lfet;->s:Ljava/util/List;

    sget-object v1, Lj$/time/Instant;->EPOCH:Lj$/time/Instant;

    .line 4
    invoke-static {v1, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, Lfet;->t:Lj$/time/Instant;

    new-instance v1, Leyj;

    .line 5
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    move-result-object v5

    const-string v6, "instant(...)"

    .line 6
    invoke-static {v5, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v5}, Leyj;-><init>(Lj$/time/Instant;)V

    iput-object v1, v0, Lfet;->b:Leyk;

    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Lfet;->c:Ljava/util/List;

    .line 8
    sget-object v1, Lfen;->a:Lfen;

    iput-object v1, v0, Lfet;->u:Lfen;

    const/4 v1, -0x1

    iput v1, v0, Lfet;->v:I

    const-string v1, "echo_pref_key_hotseat_shortcut_suggestions_enabled"

    .line 9
    invoke-virtual {v10, v1, v2}, Lfil;->c(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, v0, Lfet;->d:Z

    sget-object v1, Lfad;->e:Lfad;

    new-instance v2, Lfek;

    invoke-direct {v2, p0}, Lfek;-><init>(Lfet;)V

    .line 10
    invoke-virtual {v3, v1, v2}, Lfaj;->a(Lfad;Loft;)V

    new-instance v1, Lfel;

    invoke-direct {v1, p0}, Lfel;-><init>(Lfet;)V

    .line 11
    invoke-virtual {v4, v1}, Lfam;->a(Lfal;)V

    new-instance v1, Lfem;

    invoke-direct {v1, p0}, Lfem;-><init>(Lfet;)V

    .line 12
    invoke-virtual {v10, v1}, Lfil;->h(Lofx;)V

    return-void
.end method

.method private final b()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lfet;->m:Lobx;

    .line 2
    .line 3
    invoke-interface {p0}, Lobx;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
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

.method private final c(Lewx;)Ljava/util/List;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p1, Lewx;->b:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    move-object v4, v3

    .line 28
    check-cast v4, Lewi;

    .line 29
    .line 30
    invoke-direct {p0}, Lfet;->b()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-static {v5, v4}, Lobr;->az(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-static {v1}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    const-string v4, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.commons.EchoAppTarget"

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lewi;

    .line 70
    .line 71
    invoke-static {v3, v4}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    invoke-static {v2}, Lobr;->au(Ljava/util/Collection;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object p1, p1, Lewx;->b:Ljava/util/List;

    .line 83
    .line 84
    new-instance v2, Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    :cond_3
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_4

    .line 98
    .line 99
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    move-object v5, v3

    .line 104
    check-cast v5, Lewi;

    .line 105
    .line 106
    invoke-direct {p0}, Lfet;->d()Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-static {v6, v5}, Lobr;->az(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-eqz v5, :cond_3

    .line 115
    .line 116
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_4
    new-instance p0, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-static {v2}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-eqz v2, :cond_5

    .line 138
    .line 139
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v2, Lewi;

    .line 144
    .line 145
    invoke-static {v2, v4}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-interface {p0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_5
    invoke-static {p0}, Lobr;->au(Ljava/util/Collection;)Ljava/util/List;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-static {v1}, Lobr;->X(Ljava/util/List;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, Lewi;

    .line 161
    .line 162
    invoke-static {p0}, Lobr;->X(Ljava/util/List;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    check-cast v2, Lewi;

    .line 167
    .line 168
    if-eqz p1, :cond_6

    .line 169
    .line 170
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    :cond_6
    if-eqz v2, :cond_7

    .line 174
    .line 175
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    :cond_7
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 179
    .line 180
    .line 181
    invoke-interface {v0, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 182
    .line 183
    .line 184
    return-object v0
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
.end method

.method private final d()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lfet;->n:Lobx;

    .line 2
    .line 3
    invoke-interface {p0}, Lobx;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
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

.method private static final f(Lllh;Ljava/util/Map;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lewi;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-interface {p0, v2, v1}, Lllh;->q(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 53
    .line 54
    .line 55
    return-void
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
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
.end method


# virtual methods
.method public final a(Lfen;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lfet;->u:Lfen;

    .line 2
    .line 3
    sget-object p1, Lohg;->a:Lohf;

    .line 4
    .line 5
    const v0, 0x5f5e100

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lohg;->b(I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lfet;->v:I

    .line 13
    .line 14
    return-void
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

.method public final e(Lewx;)Lewx;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "<this>"

    .line 6
    .line 7
    const-string v3, "predictionUpdate"

    .line 8
    .line 9
    invoke-static {v1, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v4, v0, Lfet;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 13
    .line 14
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    const/4 v7, 0x0

    .line 23
    if-nez v6, :cond_0

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v6, v7

    .line 31
    :goto_0
    move v8, v7

    .line 32
    :goto_1
    if-ge v8, v6, :cond_1

    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v8, v8, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 45
    .line 46
    .line 47
    :try_start_0
    iget-object v8, v0, Lfet;->c:Ljava/util/List;

    .line 48
    .line 49
    new-instance v9, Lfer;

    .line 50
    .line 51
    invoke-direct {v9}, Lfer;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v10, Lfej;

    .line 55
    .line 56
    invoke-direct {v10, v9, v7}, Lfej;-><init>(Loft;I)V

    .line 57
    .line 58
    .line 59
    invoke-static {v8, v10}, Lj$/util/Collection$-EL;->removeIf(Ljava/util/Collection;Ljava/util/function/Predicate;)Z

    .line 60
    .line 61
    .line 62
    iget-object v8, v0, Lfet;->c:Ljava/util/List;

    .line 63
    .line 64
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    const/4 v9, 0x6

    .line 69
    const/4 v10, 0x1

    .line 70
    if-lt v8, v9, :cond_f

    .line 71
    .line 72
    iget-object v8, v0, Lfet;->c:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    add-int/lit8 v11, v11, -0x3

    .line 79
    .line 80
    invoke-static {v8, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    if-ltz v11, :cond_e

    .line 84
    .line 85
    if-nez v11, :cond_2

    .line 86
    .line 87
    invoke-static {v8}, Lobr;->as(Ljava/lang/Iterable;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    goto/16 :goto_7

    .line 92
    .line 93
    :cond_2
    instance-of v12, v8, Ljava/util/Collection;

    .line 94
    .line 95
    if-eqz v12, :cond_9

    .line 96
    .line 97
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 98
    .line 99
    .line 100
    move-result v12

    .line 101
    sub-int/2addr v12, v11

    .line 102
    if-gtz v12, :cond_3

    .line 103
    .line 104
    sget-object v2, Lodc;->a:Lodc;

    .line 105
    .line 106
    goto/16 :goto_7

    .line 107
    .line 108
    :cond_3
    if-ne v12, v10, :cond_7

    .line 109
    .line 110
    invoke-static {v8, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    instance-of v2, v8, Ljava/util/List;

    .line 114
    .line 115
    if-eqz v2, :cond_4

    .line 116
    .line 117
    invoke-static {v8}, Lobr;->aj(Ljava/util/List;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    goto :goto_3

    .line 122
    :cond_4
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    if-eqz v8, :cond_6

    .line 131
    .line 132
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v11

    .line 140
    if-eqz v11, :cond_5

    .line 141
    .line 142
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    goto :goto_2

    .line 147
    :cond_5
    move-object v2, v8

    .line 148
    :goto_3
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-static {v2}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    goto :goto_7

    .line 157
    :cond_6
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 158
    .line 159
    const-string v1, "Collection is empty."

    .line 160
    .line 161
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw v0

    .line 165
    :cond_7
    new-instance v2, Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-direct {v2, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 168
    .line 169
    .line 170
    instance-of v12, v8, Ljava/util/List;

    .line 171
    .line 172
    if-eqz v12, :cond_a

    .line 173
    .line 174
    instance-of v12, v8, Ljava/util/RandomAccess;

    .line 175
    .line 176
    if-eqz v12, :cond_8

    .line 177
    .line 178
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 179
    .line 180
    .line 181
    move-result v12

    .line 182
    :goto_4
    if-ge v11, v12, :cond_d

    .line 183
    .line 184
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v13

    .line 188
    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    add-int/lit8 v11, v11, 0x1

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_8
    invoke-interface {v8, v11}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    :goto_5
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 199
    .line 200
    .line 201
    move-result v11

    .line 202
    if-eqz v11, :cond_d

    .line 203
    .line 204
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v11

    .line 208
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_9
    new-instance v2, Ljava/util/ArrayList;

    .line 213
    .line 214
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 215
    .line 216
    .line 217
    :cond_a
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 218
    .line 219
    .line 220
    move-result-object v8

    .line 221
    move v12, v7

    .line 222
    :goto_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    if-eqz v13, :cond_c

    .line 227
    .line 228
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v13

    .line 232
    if-lt v12, v11, :cond_b

    .line 233
    .line 234
    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_b
    add-int/lit8 v12, v12, 0x1

    .line 239
    .line 240
    goto :goto_6

    .line 241
    :cond_c
    invoke-static {v2}, Lobr;->R(Ljava/util/List;)Ljava/util/List;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    :cond_d
    :goto_7
    invoke-static {v2}, Lobr;->au(Ljava/util/Collection;)Ljava/util/List;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    iput-object v2, v0, Lfet;->c:Ljava/util/List;

    .line 250
    .line 251
    goto :goto_8

    .line 252
    :cond_e
    const-string v0, "Requested element count "

    .line 253
    .line 254
    const-string v1, " is less than zero."

    .line 255
    .line 256
    invoke-static {v11, v0, v1}, La;->ar(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 261
    .line 262
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 266
    :cond_f
    :goto_8
    move v2, v7

    .line 267
    :goto_9
    if-ge v2, v6, :cond_10

    .line 268
    .line 269
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 270
    .line 271
    .line 272
    add-int/lit8 v2, v2, 0x1

    .line 273
    .line 274
    goto :goto_9

    .line 275
    :cond_10
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 276
    .line 277
    .line 278
    iget-object v2, v1, Lewx;->a:Ljava/lang/String;

    .line 279
    .line 280
    const-string v4, "hotseat"

    .line 281
    .line 282
    invoke-static {v2, v4}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-eqz v2, :cond_11

    .line 287
    .line 288
    iget-object v2, v0, Lfet;->g:Lofi;

    .line 289
    .line 290
    invoke-interface {v2}, Lofi;->a()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    check-cast v2, Ljava/lang/Number;

    .line 295
    .line 296
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 297
    .line 298
    .line 299
    move-result v2

    .line 300
    goto :goto_a

    .line 301
    :cond_11
    iget-object v2, v0, Lfet;->w:Lfhy;

    .line 302
    .line 303
    iget-object v4, v1, Lewx;->a:Ljava/lang/String;

    .line 304
    .line 305
    invoke-virtual {v2, v4}, Lfhy;->a(Ljava/lang/String;)I

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    :goto_a
    invoke-static {v2}, Lfha;->g(I)I

    .line 310
    .line 311
    .line 312
    move-result v4

    .line 313
    if-nez v4, :cond_12

    .line 314
    .line 315
    return-object v1

    .line 316
    :cond_12
    iget-object v4, v0, Lfet;->u:Lfen;

    .line 317
    .line 318
    sget-object v5, Lfen;->a:Lfen;

    .line 319
    .line 320
    invoke-virtual {v4}, Lfen;->ordinal()I

    .line 321
    .line 322
    .line 323
    move-result v4

    .line 324
    const-string v5, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.commons.EchoAppTarget"

    .line 325
    .line 326
    packed-switch v4, :pswitch_data_0

    .line 327
    .line 328
    .line 329
    sget-object v3, Lodc;->a:Lodc;

    .line 330
    .line 331
    goto/16 :goto_1c

    .line 332
    .line 333
    :pswitch_0
    iget-object v3, v0, Lfet;->i:Lhdy;

    .line 334
    .line 335
    invoke-interface {v3}, Lhdy;->f()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    check-cast v3, Lexb;

    .line 340
    .line 341
    iget-boolean v3, v3, Lexb;->z:Z

    .line 342
    .line 343
    sget-object v3, Lodc;->a:Lodc;

    .line 344
    .line 345
    goto/16 :goto_1c

    .line 346
    .line 347
    :pswitch_1
    iget-object v3, v0, Lfet;->i:Lhdy;

    .line 348
    .line 349
    invoke-interface {v3}, Lhdy;->f()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    check-cast v3, Lexb;

    .line 354
    .line 355
    iget-boolean v3, v3, Lexb;->N:Z

    .line 356
    .line 357
    if-nez v3, :cond_13

    .line 358
    .line 359
    sget-object v3, Lodc;->a:Lodc;

    .line 360
    .line 361
    goto/16 :goto_1c

    .line 362
    .line 363
    :cond_13
    iget-object v3, v0, Lfet;->r:Lj$/time/Instant;

    .line 364
    .line 365
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 366
    .line 367
    .line 368
    move-result-object v4

    .line 369
    invoke-static {v3, v4}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    sget-object v4, Lfen;->f:Lfen;

    .line 374
    .line 375
    invoke-virtual {v4}, Lfen;->a()Lj$/time/Duration;

    .line 376
    .line 377
    .line 378
    move-result-object v4

    .line 379
    invoke-virtual {v3, v4}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    if-lez v3, :cond_14

    .line 384
    .line 385
    sget-object v3, Lodc;->a:Lodc;

    .line 386
    .line 387
    iput-object v3, v0, Lfet;->q:Ljava/util/List;

    .line 388
    .line 389
    sget-object v3, Lfen;->a:Lfen;

    .line 390
    .line 391
    invoke-virtual {v0, v3}, Lfet;->a(Lfen;)V

    .line 392
    .line 393
    .line 394
    sget-object v3, Lodc;->a:Lodc;

    .line 395
    .line 396
    goto/16 :goto_1c

    .line 397
    .line 398
    :cond_14
    iget-object v3, v1, Lewx;->b:Ljava/util/List;

    .line 399
    .line 400
    new-instance v4, Ljava/util/ArrayList;

    .line 401
    .line 402
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 403
    .line 404
    .line 405
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    :cond_15
    :goto_b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 410
    .line 411
    .line 412
    move-result v6

    .line 413
    if-eqz v6, :cond_16

    .line 414
    .line 415
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v6

    .line 419
    move-object v8, v6

    .line 420
    check-cast v8, Lewi;

    .line 421
    .line 422
    iget-object v10, v0, Lfet;->q:Ljava/util/List;

    .line 423
    .line 424
    invoke-static {v10, v8}, Lobr;->az(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result v8

    .line 428
    if-eqz v8, :cond_15

    .line 429
    .line 430
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    goto :goto_b

    .line 434
    :cond_16
    new-instance v3, Ljava/util/ArrayList;

    .line 435
    .line 436
    invoke-static {v4}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 437
    .line 438
    .line 439
    move-result v6

    .line 440
    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 441
    .line 442
    .line 443
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 444
    .line 445
    .line 446
    move-result-object v4

    .line 447
    :goto_c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 448
    .line 449
    .line 450
    move-result v6

    .line 451
    if-eqz v6, :cond_32

    .line 452
    .line 453
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v6

    .line 457
    check-cast v6, Lewi;

    .line 458
    .line 459
    invoke-static {v6, v5}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    goto :goto_c

    .line 466
    :pswitch_2
    iget-object v3, v0, Lfet;->p:Lj$/time/Instant;

    .line 467
    .line 468
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    invoke-static {v3, v4}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    sget-object v4, Lfen;->e:Lfen;

    .line 477
    .line 478
    invoke-virtual {v4}, Lfen;->a()Lj$/time/Duration;

    .line 479
    .line 480
    .line 481
    move-result-object v4

    .line 482
    invoke-virtual {v3, v4}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 483
    .line 484
    .line 485
    move-result v3

    .line 486
    if-lez v3, :cond_17

    .line 487
    .line 488
    sget-object v3, Lodc;->a:Lodc;

    .line 489
    .line 490
    iput-object v3, v0, Lfet;->o:Ljava/util/List;

    .line 491
    .line 492
    :cond_17
    iget-object v3, v0, Lfet;->o:Ljava/util/List;

    .line 493
    .line 494
    goto/16 :goto_1c

    .line 495
    .line 496
    :pswitch_3
    iget-object v3, v0, Lfet;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 497
    .line 498
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 499
    .line 500
    .line 501
    move-result-object v3

    .line 502
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 503
    .line 504
    .line 505
    :try_start_1
    iget-object v4, v0, Lfet;->c:Ljava/util/List;

    .line 506
    .line 507
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 508
    .line 509
    .line 510
    move-result v4

    .line 511
    if-nez v4, :cond_19

    .line 512
    .line 513
    iget-object v4, v0, Lfet;->c:Ljava/util/List;

    .line 514
    .line 515
    invoke-static {v4}, Lobr;->aj(Ljava/util/List;)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    check-cast v4, Lfeo;

    .line 520
    .line 521
    iget-object v4, v4, Lfeo;->b:Lj$/time/Instant;

    .line 522
    .line 523
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 524
    .line 525
    .line 526
    move-result-object v5

    .line 527
    invoke-static {v4, v5}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 528
    .line 529
    .line 530
    move-result-object v4

    .line 531
    sget-object v5, Lfen;->d:Lfen;

    .line 532
    .line 533
    invoke-virtual {v5}, Lfen;->a()Lj$/time/Duration;

    .line 534
    .line 535
    .line 536
    move-result-object v5

    .line 537
    invoke-virtual {v4, v5}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 538
    .line 539
    .line 540
    move-result v4

    .line 541
    if-lez v4, :cond_18

    .line 542
    .line 543
    goto :goto_d

    .line 544
    :cond_18
    iget-object v4, v0, Lfet;->c:Ljava/util/List;

    .line 545
    .line 546
    invoke-static {v4}, Lobr;->aj(Ljava/util/List;)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v4

    .line 550
    check-cast v4, Lfeo;

    .line 551
    .line 552
    iget-object v4, v4, Lfeo;->a:Lewi;

    .line 553
    .line 554
    invoke-static {v4}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 555
    .line 556
    .line 557
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 558
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 559
    .line 560
    .line 561
    goto :goto_e

    .line 562
    :cond_19
    :goto_d
    :try_start_2
    sget-object v4, Lodc;->a:Lodc;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 563
    .line 564
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 565
    .line 566
    .line 567
    :goto_e
    move-object v3, v4

    .line 568
    goto/16 :goto_1c

    .line 569
    .line 570
    :catchall_0
    move-exception v0

    .line 571
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 572
    .line 573
    .line 574
    throw v0

    .line 575
    :pswitch_4
    invoke-static {v1, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    iget-object v3, v0, Lfet;->b:Leyk;

    .line 579
    .line 580
    instance-of v4, v3, Leyj;

    .line 581
    .line 582
    if-nez v4, :cond_2c

    .line 583
    .line 584
    instance-of v4, v3, Leyi;

    .line 585
    .line 586
    if-eqz v4, :cond_1a

    .line 587
    .line 588
    check-cast v3, Leyi;

    .line 589
    .line 590
    iget-object v3, v3, Leyi;->a:Lj$/time/Instant;

    .line 591
    .line 592
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 593
    .line 594
    .line 595
    move-result-object v4

    .line 596
    invoke-static {v3, v4}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    sget-object v4, Lfen;->c:Lfen;

    .line 601
    .line 602
    invoke-virtual {v4}, Lfen;->a()Lj$/time/Duration;

    .line 603
    .line 604
    .line 605
    move-result-object v4

    .line 606
    invoke-virtual {v3, v4}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 607
    .line 608
    .line 609
    move-result v3

    .line 610
    if-lez v3, :cond_1a

    .line 611
    .line 612
    goto/16 :goto_18

    .line 613
    .line 614
    :cond_1a
    iget-object v3, v0, Lfet;->i:Lhdy;

    .line 615
    .line 616
    invoke-interface {v3}, Lhdy;->f()Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v3

    .line 620
    check-cast v3, Lexb;

    .line 621
    .line 622
    iget-boolean v3, v3, Lexb;->A:Z

    .line 623
    .line 624
    if-eqz v3, :cond_1b

    .line 625
    .line 626
    iget-object v3, v0, Lfet;->l:Lj$/util/Optional;

    .line 627
    .line 628
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    .line 629
    .line 630
    .line 631
    :cond_1b
    invoke-direct/range {p0 .. p0}, Lfet;->b()Ljava/util/List;

    .line 632
    .line 633
    .line 634
    move-result-object v3

    .line 635
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 636
    .line 637
    .line 638
    move-result v3

    .line 639
    if-eqz v3, :cond_1c

    .line 640
    .line 641
    invoke-direct/range {p0 .. p0}, Lfet;->d()Ljava/util/List;

    .line 642
    .line 643
    .line 644
    move-result-object v3

    .line 645
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 646
    .line 647
    .line 648
    move-result v3

    .line 649
    if-eqz v3, :cond_1c

    .line 650
    .line 651
    sget-object v3, Lodc;->a:Lodc;

    .line 652
    .line 653
    goto/16 :goto_1c

    .line 654
    .line 655
    :cond_1c
    iget-object v3, v0, Lfet;->i:Lhdy;

    .line 656
    .line 657
    invoke-interface {v3}, Lhdy;->f()Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    move-result-object v3

    .line 661
    check-cast v3, Lexb;

    .line 662
    .line 663
    iget-boolean v3, v3, Lexb;->y:Z

    .line 664
    .line 665
    if-nez v3, :cond_1d

    .line 666
    .line 667
    invoke-direct/range {p0 .. p1}, Lfet;->c(Lewx;)Ljava/util/List;

    .line 668
    .line 669
    .line 670
    move-result-object v3

    .line 671
    goto/16 :goto_1c

    .line 672
    .line 673
    :cond_1d
    new-instance v3, Lldv;

    .line 674
    .line 675
    invoke-direct {v3}, Lldv;-><init>()V

    .line 676
    .line 677
    .line 678
    new-instance v4, Ljava/util/HashMap;

    .line 679
    .line 680
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 681
    .line 682
    .line 683
    new-instance v5, Leyj;

    .line 684
    .line 685
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 686
    .line 687
    .line 688
    move-result-object v6

    .line 689
    const-string v8, "instant(...)"

    .line 690
    .line 691
    invoke-static {v6, v8}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    invoke-direct {v5, v6}, Leyj;-><init>(Lj$/time/Instant;)V

    .line 695
    .line 696
    .line 697
    iget-object v6, v0, Lfet;->h:Leyu;

    .line 698
    .line 699
    invoke-interface {v6}, Leyu;->c()Ljava/util/List;

    .line 700
    .line 701
    .line 702
    move-result-object v6

    .line 703
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 704
    .line 705
    .line 706
    move-result-object v6

    .line 707
    move v11, v7

    .line 708
    move v12, v11

    .line 709
    move v13, v12

    .line 710
    const/4 v14, 0x0

    .line 711
    :goto_f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 712
    .line 713
    .line 714
    move-result v15

    .line 715
    const/high16 v16, 0x3f800000    # 1.0f

    .line 716
    .line 717
    if-eqz v15, :cond_25

    .line 718
    .line 719
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 720
    .line 721
    .line 722
    move-result-object v15

    .line 723
    check-cast v15, Lewl;

    .line 724
    .line 725
    instance-of v9, v15, Leyk;

    .line 726
    .line 727
    if-eqz v9, :cond_21

    .line 728
    .line 729
    invoke-static {v3, v4}, Lfet;->f(Lllh;Ljava/util/Map;)V

    .line 730
    .line 731
    .line 732
    move-object v5, v15

    .line 733
    check-cast v5, Leyk;

    .line 734
    .line 735
    invoke-virtual {v5}, Leyk;->b()Lj$/time/Instant;

    .line 736
    .line 737
    .line 738
    move-result-object v5

    .line 739
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 740
    .line 741
    .line 742
    move-result-object v9

    .line 743
    invoke-static {v5, v9}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 744
    .line 745
    .line 746
    move-result-object v5

    .line 747
    invoke-virtual {v5}, Lj$/time/Duration;->toDays()J

    .line 748
    .line 749
    .line 750
    move-result-wide v12

    .line 751
    const-wide/16 v17, 0x0

    .line 752
    .line 753
    cmp-long v5, v12, v17

    .line 754
    .line 755
    const-wide/16 v17, 0x4

    .line 756
    .line 757
    if-ltz v5, :cond_1e

    .line 758
    .line 759
    cmp-long v5, v12, v17

    .line 760
    .line 761
    if-gez v5, :cond_1e

    .line 762
    .line 763
    move/from16 v14, v16

    .line 764
    .line 765
    goto :goto_11

    .line 766
    :cond_1e
    cmp-long v5, v12, v17

    .line 767
    .line 768
    const-wide/16 v17, 0x8

    .line 769
    .line 770
    if-ltz v5, :cond_1f

    .line 771
    .line 772
    cmp-long v5, v12, v17

    .line 773
    .line 774
    if-gez v5, :cond_1f

    .line 775
    .line 776
    const v5, 0x3f666666    # 0.9f

    .line 777
    .line 778
    .line 779
    :goto_10
    move v14, v5

    .line 780
    goto :goto_11

    .line 781
    :cond_1f
    cmp-long v5, v12, v17

    .line 782
    .line 783
    const v9, 0x3f333333    # 0.7f

    .line 784
    .line 785
    .line 786
    if-ltz v5, :cond_20

    .line 787
    .line 788
    const-wide/16 v17, 0xc

    .line 789
    .line 790
    cmp-long v5, v12, v17

    .line 791
    .line 792
    if-gez v5, :cond_20

    .line 793
    .line 794
    const v5, 0x3f4ccccd    # 0.8f

    .line 795
    .line 796
    .line 797
    goto :goto_10

    .line 798
    :cond_20
    move v14, v9

    .line 799
    :goto_11
    move v12, v7

    .line 800
    move v13, v12

    .line 801
    move-object v5, v15

    .line 802
    const/4 v9, 0x6

    .line 803
    goto :goto_f

    .line 804
    :cond_21
    move-object v9, v5

    .line 805
    check-cast v9, Leyk;

    .line 806
    .line 807
    invoke-virtual {v9}, Leyk;->b()Lj$/time/Instant;

    .line 808
    .line 809
    .line 810
    move-result-object v7

    .line 811
    invoke-interface {v15}, Lewl;->b()Lj$/time/Instant;

    .line 812
    .line 813
    .line 814
    move-result-object v8

    .line 815
    invoke-static {v7, v8}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 816
    .line 817
    .line 818
    move-result-object v7

    .line 819
    invoke-virtual {v7}, Lj$/time/Duration;->toMillis()J

    .line 820
    .line 821
    .line 822
    move-result-wide v7

    .line 823
    instance-of v10, v15, Lewk;

    .line 824
    .line 825
    if-eqz v10, :cond_24

    .line 826
    .line 827
    instance-of v9, v9, Leyj;

    .line 828
    .line 829
    if-nez v9, :cond_24

    .line 830
    .line 831
    const-wide/32 v9, 0xdbba0

    .line 832
    .line 833
    .line 834
    cmp-long v16, v7, v9

    .line 835
    .line 836
    if-gtz v16, :cond_24

    .line 837
    .line 838
    const-string v9, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.commons.EchoAppTargetEvent"

    .line 839
    .line 840
    invoke-static {v15, v9}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 841
    .line 842
    .line 843
    check-cast v15, Lewk;

    .line 844
    .line 845
    add-int/lit8 v12, v12, 0x1

    .line 846
    .line 847
    const/4 v9, 0x1

    .line 848
    if-ne v12, v9, :cond_22

    .line 849
    .line 850
    add-int/lit8 v11, v11, 0x1

    .line 851
    .line 852
    const/4 v9, 0x1

    .line 853
    goto :goto_12

    .line 854
    :cond_22
    move v9, v12

    .line 855
    :goto_12
    iget-object v10, v15, Lewk;->c:Lewi;

    .line 856
    .line 857
    invoke-virtual {v4, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 858
    .line 859
    .line 860
    move-result v10

    .line 861
    if-nez v10, :cond_24

    .line 862
    .line 863
    add-int/lit8 v13, v13, 0x1

    .line 864
    .line 865
    const-wide/32 v19, 0xdbba0

    .line 866
    .line 867
    .line 868
    div-long v7, v7, v19

    .line 869
    .line 870
    long-to-int v7, v7

    .line 871
    const/4 v8, 0x1

    .line 872
    add-int/2addr v7, v8

    .line 873
    add-int/2addr v9, v13

    .line 874
    if-eqz v9, :cond_24

    .line 875
    .line 876
    int-to-float v7, v7

    .line 877
    const/4 v8, 0x0

    .line 878
    cmpg-float v10, v7, v8

    .line 879
    .line 880
    if-nez v10, :cond_23

    .line 881
    .line 882
    goto :goto_13

    .line 883
    :cond_23
    iget-object v10, v15, Lewk;->c:Lewi;

    .line 884
    .line 885
    int-to-float v9, v9

    .line 886
    mul-float/2addr v9, v7

    .line 887
    div-float v7, v14, v9

    .line 888
    .line 889
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 890
    .line 891
    .line 892
    move-result-object v7

    .line 893
    invoke-interface {v4, v10, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 894
    .line 895
    .line 896
    goto :goto_13

    .line 897
    :cond_24
    const/4 v8, 0x0

    .line 898
    :goto_13
    const/4 v7, 0x0

    .line 899
    const/4 v9, 0x6

    .line 900
    const/4 v10, 0x1

    .line 901
    goto/16 :goto_f

    .line 902
    .line 903
    :cond_25
    const/4 v8, 0x0

    .line 904
    invoke-static {v3, v4}, Lfet;->f(Lllh;Ljava/util/Map;)V

    .line 905
    .line 906
    .line 907
    int-to-float v4, v11

    .line 908
    new-instance v5, Ljava/util/HashMap;

    .line 909
    .line 910
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 911
    .line 912
    .line 913
    invoke-interface {v3}, Lllh;->r()Llln;

    .line 914
    .line 915
    .line 916
    move-result-object v6

    .line 917
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 918
    .line 919
    .line 920
    move-result-object v6

    .line 921
    :goto_14
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 922
    .line 923
    .line 924
    move-result v7

    .line 925
    if-eqz v7, :cond_27

    .line 926
    .line 927
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 928
    .line 929
    .line 930
    move-result-object v7

    .line 931
    check-cast v7, Lewi;

    .line 932
    .line 933
    invoke-virtual {v3, v7}, Llcu;->d(Ljava/lang/Object;)Ljava/util/List;

    .line 934
    .line 935
    .line 936
    move-result-object v9

    .line 937
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 938
    .line 939
    .line 940
    move-result-object v9

    .line 941
    move v10, v8

    .line 942
    :goto_15
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 943
    .line 944
    .line 945
    move-result v11

    .line 946
    if-eqz v11, :cond_26

    .line 947
    .line 948
    div-float v11, v16, v4

    .line 949
    .line 950
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 951
    .line 952
    .line 953
    move-result-object v12

    .line 954
    check-cast v12, Ljava/lang/Float;

    .line 955
    .line 956
    invoke-static {v12}, Logo;->b(Ljava/lang/Object;)V

    .line 957
    .line 958
    .line 959
    invoke-virtual {v12}, Ljava/lang/Float;->floatValue()F

    .line 960
    .line 961
    .line 962
    move-result v12

    .line 963
    mul-float/2addr v11, v12

    .line 964
    add-float/2addr v10, v11

    .line 965
    goto :goto_15

    .line 966
    :cond_26
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 967
    .line 968
    .line 969
    move-result-object v9

    .line 970
    invoke-interface {v5, v7, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    goto :goto_14

    .line 974
    :cond_27
    invoke-static {v5}, Lobr;->K(Ljava/util/Map;)Ljava/util/List;

    .line 975
    .line 976
    .line 977
    move-result-object v3

    .line 978
    new-instance v4, Lfep;

    .line 979
    .line 980
    const/4 v5, 0x1

    .line 981
    invoke-direct {v4, v5}, Lfep;-><init>(I)V

    .line 982
    .line 983
    .line 984
    invoke-static {v3, v4}, Lobr;->ap(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 985
    .line 986
    .line 987
    move-result-object v3

    .line 988
    new-instance v4, Ljava/util/ArrayList;

    .line 989
    .line 990
    invoke-static {v3}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 991
    .line 992
    .line 993
    move-result v5

    .line 994
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 995
    .line 996
    .line 997
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 998
    .line 999
    .line 1000
    move-result-object v3

    .line 1001
    :goto_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v5

    .line 1005
    if-eqz v5, :cond_28

    .line 1006
    .line 1007
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v5

    .line 1011
    check-cast v5, Locb;

    .line 1012
    .line 1013
    iget-object v5, v5, Locb;->a:Ljava/lang/Object;

    .line 1014
    .line 1015
    check-cast v5, Lewi;

    .line 1016
    .line 1017
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1018
    .line 1019
    .line 1020
    goto :goto_16

    .line 1021
    :cond_28
    new-instance v3, Ljava/util/ArrayList;

    .line 1022
    .line 1023
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1024
    .line 1025
    .line 1026
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v4

    .line 1030
    :cond_29
    :goto_17
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1031
    .line 1032
    .line 1033
    move-result v5

    .line 1034
    if-eqz v5, :cond_2b

    .line 1035
    .line 1036
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v5

    .line 1040
    move-object v6, v5

    .line 1041
    check-cast v6, Lewi;

    .line 1042
    .line 1043
    invoke-direct/range {p0 .. p0}, Lfet;->b()Ljava/util/List;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v7

    .line 1047
    invoke-interface {v7, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 1048
    .line 1049
    .line 1050
    move-result v7

    .line 1051
    if-nez v7, :cond_2a

    .line 1052
    .line 1053
    invoke-direct/range {p0 .. p0}, Lfet;->d()Ljava/util/List;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v7

    .line 1057
    invoke-interface {v7, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 1058
    .line 1059
    .line 1060
    move-result v6

    .line 1061
    if-eqz v6, :cond_29

    .line 1062
    .line 1063
    :cond_2a
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1064
    .line 1065
    .line 1066
    goto :goto_17

    .line 1067
    :cond_2b
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 1068
    .line 1069
    .line 1070
    move-result v4

    .line 1071
    if-eqz v4, :cond_32

    .line 1072
    .line 1073
    invoke-direct/range {p0 .. p1}, Lfet;->c(Lewx;)Ljava/util/List;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v3

    .line 1077
    goto/16 :goto_1c

    .line 1078
    .line 1079
    :cond_2c
    :goto_18
    sget-object v3, Lodc;->a:Lodc;

    .line 1080
    .line 1081
    goto/16 :goto_1c

    .line 1082
    .line 1083
    :pswitch_5
    invoke-static {v1, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1084
    .line 1085
    .line 1086
    iget-object v3, v0, Lfet;->t:Lj$/time/Instant;

    .line 1087
    .line 1088
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v4

    .line 1092
    invoke-static {v3, v4}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v3

    .line 1096
    sget-object v4, Lfen;->b:Lfen;

    .line 1097
    .line 1098
    invoke-virtual {v4}, Lfen;->a()Lj$/time/Duration;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v4

    .line 1102
    invoke-virtual {v3, v4}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 1103
    .line 1104
    .line 1105
    move-result v3

    .line 1106
    if-lez v3, :cond_2d

    .line 1107
    .line 1108
    sget-object v3, Lodc;->a:Lodc;

    .line 1109
    .line 1110
    iput-object v3, v0, Lfet;->s:Ljava/util/List;

    .line 1111
    .line 1112
    goto/16 :goto_1c

    .line 1113
    .line 1114
    :cond_2d
    iget-object v3, v0, Lfet;->s:Ljava/util/List;

    .line 1115
    .line 1116
    new-instance v4, Ljava/util/ArrayList;

    .line 1117
    .line 1118
    invoke-static {v3}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 1119
    .line 1120
    .line 1121
    move-result v3

    .line 1122
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1123
    .line 1124
    .line 1125
    invoke-static {v4}, Lobr;->F(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 1126
    .line 1127
    .line 1128
    move-result-object v3

    .line 1129
    iget-object v4, v1, Lewx;->b:Ljava/util/List;

    .line 1130
    .line 1131
    new-instance v6, Ljava/util/ArrayList;

    .line 1132
    .line 1133
    invoke-static {v4}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 1134
    .line 1135
    .line 1136
    move-result v7

    .line 1137
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 1138
    .line 1139
    .line 1140
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v4

    .line 1144
    :goto_19
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1145
    .line 1146
    .line 1147
    move-result v7

    .line 1148
    if-eqz v7, :cond_2e

    .line 1149
    .line 1150
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v7

    .line 1154
    check-cast v7, Lewi;

    .line 1155
    .line 1156
    invoke-static {v7, v5}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1157
    .line 1158
    .line 1159
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1160
    .line 1161
    .line 1162
    goto :goto_19

    .line 1163
    :cond_2e
    invoke-static {v6}, Lobr;->au(Ljava/util/Collection;)Ljava/util/List;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v4

    .line 1167
    new-instance v5, Ljava/util/ArrayList;

    .line 1168
    .line 1169
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 1170
    .line 1171
    .line 1172
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v4

    .line 1176
    :cond_2f
    :goto_1a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1177
    .line 1178
    .line 1179
    move-result v6

    .line 1180
    if-eqz v6, :cond_31

    .line 1181
    .line 1182
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v6

    .line 1186
    check-cast v6, Lewi;

    .line 1187
    .line 1188
    iget-object v7, v6, Lewi;->b:Ljava/lang/String;

    .line 1189
    .line 1190
    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v7

    .line 1194
    check-cast v7, Lewi;

    .line 1195
    .line 1196
    if-eqz v7, :cond_30

    .line 1197
    .line 1198
    iget-object v9, v6, Lewi;->a:Levx;

    .line 1199
    .line 1200
    iget-object v10, v6, Lewi;->b:Ljava/lang/String;

    .line 1201
    .line 1202
    iget-object v11, v6, Lewi;->c:Ljava/lang/String;

    .line 1203
    .line 1204
    iget v12, v6, Lewi;->d:I

    .line 1205
    .line 1206
    iget-object v13, v6, Lewi;->e:Landroid/content/pm/ShortcutInfo;

    .line 1207
    .line 1208
    iget v6, v6, Lewi;->f:F

    .line 1209
    .line 1210
    iget v7, v7, Lewi;->f:F

    .line 1211
    .line 1212
    mul-float v14, v6, v7

    .line 1213
    .line 1214
    new-instance v6, Lewi;

    .line 1215
    .line 1216
    move-object v8, v6

    .line 1217
    invoke-direct/range {v8 .. v14}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;F)V

    .line 1218
    .line 1219
    .line 1220
    goto :goto_1b

    .line 1221
    :cond_30
    const/4 v6, 0x0

    .line 1222
    :goto_1b
    if-eqz v6, :cond_2f

    .line 1223
    .line 1224
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1225
    .line 1226
    .line 1227
    goto :goto_1a

    .line 1228
    :cond_31
    new-instance v3, Lfep;

    .line 1229
    .line 1230
    const/4 v4, 0x0

    .line 1231
    invoke-direct {v3, v4}, Lfep;-><init>(I)V

    .line 1232
    .line 1233
    .line 1234
    invoke-static {v5, v3}, Lobr;->ap(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v3

    .line 1238
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 1239
    .line 1240
    .line 1241
    move-result v5

    .line 1242
    if-nez v5, :cond_32

    .line 1243
    .line 1244
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v5

    .line 1248
    check-cast v5, Lewi;

    .line 1249
    .line 1250
    sget-object v4, Lfli;->a:Llph;

    .line 1251
    .line 1252
    invoke-virtual {v4}, Llpf;->l()Lloq;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v4

    .line 1256
    iget-object v5, v5, Lewi;->b:Ljava/lang/String;

    .line 1257
    .line 1258
    const-string v6, "getEntityInteractionAppsForPromotion: %s"

    .line 1259
    .line 1260
    invoke-interface {v4, v6, v5}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1261
    .line 1262
    .line 1263
    :cond_32
    :goto_1c
    iget-boolean v4, v0, Lfet;->d:Z

    .line 1264
    .line 1265
    if-eqz v4, :cond_33

    .line 1266
    .line 1267
    iget-object v4, v0, Lfet;->i:Lhdy;

    .line 1268
    .line 1269
    invoke-interface {v4}, Lhdy;->f()Ljava/lang/Object;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v4

    .line 1273
    check-cast v4, Lexb;

    .line 1274
    .line 1275
    iget-boolean v4, v4, Lexb;->C:Z

    .line 1276
    .line 1277
    if-eqz v4, :cond_33

    .line 1278
    .line 1279
    iget-object v4, v0, Lfet;->j:Lj$/util/Optional;

    .line 1280
    .line 1281
    invoke-virtual {v4}, Lj$/util/Optional;->isPresent()Z

    .line 1282
    .line 1283
    .line 1284
    :cond_33
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 1285
    .line 1286
    .line 1287
    move-result v4

    .line 1288
    if-eqz v4, :cond_34

    .line 1289
    .line 1290
    iget-object v2, v0, Lfet;->x:Lfau;

    .line 1291
    .line 1292
    invoke-virtual {v2}, Lfau;->b()V

    .line 1293
    .line 1294
    .line 1295
    sget-object v2, Lfen;->a:Lfen;

    .line 1296
    .line 1297
    invoke-virtual {v0, v2}, Lfet;->a(Lfen;)V

    .line 1298
    .line 1299
    .line 1300
    return-object v1

    .line 1301
    :cond_34
    new-instance v4, Ljava/util/ArrayList;

    .line 1302
    .line 1303
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 1304
    .line 1305
    .line 1306
    iget-object v5, v1, Lewx;->b:Ljava/util/List;

    .line 1307
    .line 1308
    invoke-static {v2}, Lfha;->g(I)I

    .line 1309
    .line 1310
    .line 1311
    move-result v6

    .line 1312
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1313
    .line 1314
    .line 1315
    move-result v7

    .line 1316
    invoke-static {v7, v6}, Ljava/lang/Math;->min(II)I

    .line 1317
    .line 1318
    .line 1319
    move-result v6

    .line 1320
    if-le v6, v2, :cond_35

    .line 1321
    .line 1322
    goto :goto_1f

    .line 1323
    :cond_35
    const/4 v7, 0x0

    .line 1324
    invoke-interface {v3, v7, v6}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 1325
    .line 1326
    .line 1327
    move-result-object v3

    .line 1328
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v3

    .line 1332
    :goto_1d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1333
    .line 1334
    .line 1335
    move-result v8

    .line 1336
    if-eqz v8, :cond_38

    .line 1337
    .line 1338
    sub-int v8, v2, v6

    .line 1339
    .line 1340
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v9

    .line 1344
    add-int/lit8 v10, v7, 0x1

    .line 1345
    .line 1346
    if-gez v7, :cond_36

    .line 1347
    .line 1348
    invoke-static {}, Lobr;->T()V

    .line 1349
    .line 1350
    .line 1351
    :cond_36
    check-cast v9, Lewi;

    .line 1352
    .line 1353
    invoke-interface {v5, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 1354
    .line 1355
    .line 1356
    move-result v11

    .line 1357
    if-eqz v11, :cond_37

    .line 1358
    .line 1359
    invoke-interface {v5, v9}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 1360
    .line 1361
    .line 1362
    move-result v11

    .line 1363
    if-ge v11, v8, :cond_37

    .line 1364
    .line 1365
    new-instance v7, Locb;

    .line 1366
    .line 1367
    sget-object v8, Lbge;->b:Lbge;

    .line 1368
    .line 1369
    invoke-direct {v7, v9, v8}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1370
    .line 1371
    .line 1372
    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1373
    .line 1374
    .line 1375
    goto :goto_1e

    .line 1376
    :cond_37
    invoke-interface {v5, v9}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 1377
    .line 1378
    .line 1379
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1380
    .line 1381
    .line 1382
    move-result v11

    .line 1383
    add-int/2addr v8, v7

    .line 1384
    invoke-static {v11, v8}, Ljava/lang/Math;->min(II)I

    .line 1385
    .line 1386
    .line 1387
    move-result v7

    .line 1388
    invoke-interface {v5, v7, v9}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 1389
    .line 1390
    .line 1391
    new-instance v7, Locb;

    .line 1392
    .line 1393
    sget-object v8, Lbge;->c:Lbge;

    .line 1394
    .line 1395
    invoke-direct {v7, v9, v8}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1396
    .line 1397
    .line 1398
    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1399
    .line 1400
    .line 1401
    :goto_1e
    move v7, v10

    .line 1402
    goto :goto_1d

    .line 1403
    :cond_38
    :goto_1f
    iget-object v2, v0, Lfet;->x:Lfau;

    .line 1404
    .line 1405
    iget-object v3, v0, Lfet;->u:Lfen;

    .line 1406
    .line 1407
    invoke-virtual {v3}, Lfen;->ordinal()I

    .line 1408
    .line 1409
    .line 1410
    move-result v3

    .line 1411
    const/4 v5, 0x2

    .line 1412
    if-eq v3, v5, :cond_3c

    .line 1413
    .line 1414
    const/4 v5, 0x3

    .line 1415
    if-eq v3, v5, :cond_3b

    .line 1416
    .line 1417
    const/4 v5, 0x4

    .line 1418
    if-eq v3, v5, :cond_3a

    .line 1419
    .line 1420
    const/4 v5, 0x6

    .line 1421
    if-eq v3, v5, :cond_39

    .line 1422
    .line 1423
    sget-object v3, Lbgf;->a:Lbgf;

    .line 1424
    .line 1425
    goto :goto_20

    .line 1426
    :cond_39
    sget-object v3, Lbgf;->k:Lbgf;

    .line 1427
    .line 1428
    goto :goto_20

    .line 1429
    :cond_3a
    sget-object v3, Lbgf;->j:Lbgf;

    .line 1430
    .line 1431
    goto :goto_20

    .line 1432
    :cond_3b
    sget-object v3, Lbgf;->i:Lbgf;

    .line 1433
    .line 1434
    goto :goto_20

    .line 1435
    :cond_3c
    sget-object v3, Lbgf;->h:Lbgf;

    .line 1436
    .line 1437
    :goto_20
    iget-object v5, v1, Lewx;->a:Ljava/lang/String;

    .line 1438
    .line 1439
    iget v0, v0, Lfet;->v:I

    .line 1440
    .line 1441
    const-string v6, "source"

    .line 1442
    .line 1443
    invoke-static {v3, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1444
    .line 1445
    .line 1446
    const-string v6, "uiSurface"

    .line 1447
    .line 1448
    invoke-static {v5, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1449
    .line 1450
    .line 1451
    invoke-virtual {v2}, Lfau;->b()V

    .line 1452
    .line 1453
    .line 1454
    iget-object v2, v2, Lfau;->f:Ljava/lang/Object;

    .line 1455
    .line 1456
    new-instance v6, Lfas;

    .line 1457
    .line 1458
    invoke-direct {v6, v3, v5}, Lfas;-><init>(Lbgf;Ljava/lang/String;)V

    .line 1459
    .line 1460
    .line 1461
    new-instance v7, Lfaq;

    .line 1462
    .line 1463
    invoke-direct {v7, v5, v3, v0, v4}, Lfaq;-><init>(Ljava/lang/String;Lbgf;ILjava/util/List;)V

    .line 1464
    .line 1465
    .line 1466
    invoke-interface {v2, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1467
    .line 1468
    .line 1469
    return-object v1

    .line 1470
    :catchall_1
    move-exception v0

    .line 1471
    :goto_21
    if-ge v7, v6, :cond_3d

    .line 1472
    .line 1473
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 1474
    .line 1475
    .line 1476
    add-int/lit8 v7, v7, 0x1

    .line 1477
    .line 1478
    goto :goto_21

    .line 1479
    :cond_3d
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 1480
    .line 1481
    .line 1482
    throw v0

    .line 1483
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method
