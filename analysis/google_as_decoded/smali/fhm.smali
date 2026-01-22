.class final Lfhm;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfhm;

.field public static final b:Lfhm;

.field public static final c:Lfhm;

.field public static final d:Lfhm;

.field public static final e:Lfhm;

.field public static final f:Lfhm;

.field public static final g:Lfhm;


# instance fields
.field private final synthetic h:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfhm;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Lfhm;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfhm;->g:Lfhm;

    .line 8
    .line 9
    new-instance v0, Lfhm;

    .line 10
    .line 11
    const/4 v1, 0x5

    .line 12
    invoke-direct {v0, v1}, Lfhm;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfhm;->f:Lfhm;

    .line 16
    .line 17
    new-instance v0, Lfhm;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-direct {v0, v1}, Lfhm;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lfhm;->e:Lfhm;

    .line 24
    .line 25
    new-instance v0, Lfhm;

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    invoke-direct {v0, v1}, Lfhm;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lfhm;->d:Lfhm;

    .line 32
    .line 33
    new-instance v0, Lfhm;

    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    invoke-direct {v0, v1}, Lfhm;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lfhm;->c:Lfhm;

    .line 40
    .line 41
    new-instance v0, Lfhm;

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-direct {v0, v1}, Lfhm;-><init>(I)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lfhm;->b:Lfhm;

    .line 48
    .line 49
    new-instance v0, Lfhm;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-direct {v0, v1}, Lfhm;-><init>(I)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lfhm;->a:Lfhm;

    .line 56
    .line 57
    return-void
    .line 58
    .line 59
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfhm;->h:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, Lfhm;->h:I

    .line 4
    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_4

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_3

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    if-eq v0, v1, :cond_2

    .line 15
    .line 16
    const/4 v1, 0x4

    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    const-string v2, "userId"

    .line 21
    .line 22
    const-string v3, "packageName"

    .line 23
    .line 24
    const-string v4, "resultId"

    .line 25
    .line 26
    const-string v5, "actionType"

    .line 27
    .line 28
    const-string v6, "query"

    .line 29
    .line 30
    const-string v7, "$this$dataTypeDescriptor"

    .line 31
    .line 32
    if-eq v0, v1, :cond_0

    .line 33
    .line 34
    move-object/from16 v0, p1

    .line 35
    .line 36
    check-cast v0, Lizc;

    .line 37
    .line 38
    invoke-static {v0, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v1, "triggerTime"

    .line 42
    .line 43
    sget-object v7, Lizo;->c:Lizo;

    .line 44
    .line 45
    invoke-virtual {v0, v1, v7}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 46
    .line 47
    .line 48
    sget-object v1, Lizx;->c:Lizx;

    .line 49
    .line 50
    invoke-virtual {v0, v3, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 51
    .line 52
    .line 53
    sget-object v1, Lizp;->c:Lizp;

    .line 54
    .line 55
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 56
    .line 57
    .line 58
    sget-object v1, Lizx;->c:Lizx;

    .line 59
    .line 60
    invoke-virtual {v0, v6, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 61
    .line 62
    .line 63
    new-instance v1, Lizm;

    .line 64
    .line 65
    const-string v28, "TEXT_HEADER_ROW"

    .line 66
    .line 67
    const-string v29, "ZERO_STATE_TOGGLE"

    .line 68
    .line 69
    const-string v6, "APPLICATION"

    .line 70
    .line 71
    const-string v7, "SHORTCUT"

    .line 72
    .line 73
    const-string v8, "PEOPLE"

    .line 74
    .line 75
    const-string v9, "ACTION"

    .line 76
    .line 77
    const-string v10, "SETTING"

    .line 78
    .line 79
    const-string v11, "PHOTO"

    .line 80
    .line 81
    const-string v12, "SLICE"

    .line 82
    .line 83
    const-string v13, "WIDGETS"

    .line 84
    .line 85
    const-string v14, "PLAY"

    .line 86
    .line 87
    const-string v15, "SUGGEST"

    .line 88
    .line 89
    const-string v16, "ASSISTANT"

    .line 90
    .line 91
    const-string v17, "CHROMETAB"

    .line 92
    .line 93
    const-string v18, "SESSION_INFO"

    .line 94
    .line 95
    const-string v19, "TIPS"

    .line 96
    .line 97
    const-string v20, "QS_TILE"

    .line 98
    .line 99
    const-string v21, "LEGACY_SHORTCUT"

    .line 100
    .line 101
    const-string v22, "WEB_SUGGEST"

    .line 102
    .line 103
    const-string v23, "NO_FULFILLMENT"

    .line 104
    .line 105
    const-string v24, "EDUCARD"

    .line 106
    .line 107
    const-string v25, "SYSTEM_POINTER"

    .line 108
    .line 109
    const-string v26, "VIDEO"

    .line 110
    .line 111
    const-string v27, "LOCATION"

    .line 112
    .line 113
    filled-new-array/range {v6 .. v29}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {v2}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    const-string v3, "com.google.android.apps.miphone.aiai.echo.search.ResultType"

    .line 122
    .line 123
    invoke-direct {v1, v3, v2}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 124
    .line 125
    .line 126
    const-string v2, "resultType"

    .line 127
    .line 128
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 129
    .line 130
    .line 131
    sget-object v1, Lizp;->c:Lizp;

    .line 132
    .line 133
    invoke-virtual {v0, v5, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 134
    .line 135
    .line 136
    sget-object v1, Lizx;->c:Lizx;

    .line 137
    .line 138
    invoke-virtual {v0, v4, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 139
    .line 140
    .line 141
    new-instance v1, Lizm;

    .line 142
    .line 143
    const-string v18, "FA_SCORE_P_CORPUS"

    .line 144
    .line 145
    const-string v19, "FA_SCORE_P_QUERY"

    .line 146
    .line 147
    const-string v2, "APP_TARGET"

    .line 148
    .line 149
    const-string v3, "NOTIFICATION"

    .line 150
    .line 151
    const-string v4, "BLOCKED_APP"

    .line 152
    .line 153
    const-string v5, "CONTEXT_WIFI"

    .line 154
    .line 155
    const-string v6, "CONTEXT_AUDIO_DEVICE"

    .line 156
    .line 157
    const-string v7, "SHARESHEET"

    .line 158
    .line 159
    const-string v8, "SCREENSHOT"

    .line 160
    .line 161
    const-string v9, "SEARCH"

    .line 162
    .line 163
    const-string v10, "PRIORITY_SUGGESTION"

    .line 164
    .line 165
    const-string v11, "PRIORITY_SUGGESTION_OPT_OUT"

    .line 166
    .line 167
    const-string v12, "SMARTSPACE"

    .line 168
    .line 169
    const-string v13, "TOAST_CORPUS_RESULT"

    .line 170
    .line 171
    const-string v14, "PNB_AGGREGATION"

    .line 172
    .line 173
    const-string v15, "IN_APP_INTERACTION"

    .line 174
    .line 175
    const-string v16, "SEARCH_BLOCKED_ZERO_STATE"

    .line 176
    .line 177
    const-string v17, "CHAT_MESSAGE"

    .line 178
    .line 179
    filled-new-array/range {v2 .. v19}, [Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-static {v2}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    const-string v3, "com.google.android.apps.miphone.aiai.echo.commons.EventType"

    .line 188
    .line 189
    invoke-direct {v1, v3, v2}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 190
    .line 191
    .line 192
    const-string v2, "eventType"

    .line 193
    .line 194
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 195
    .line 196
    .line 197
    const-string v1, "blob"

    .line 198
    .line 199
    sget-object v2, Lizi;->c:Lizi;

    .line 200
    .line 201
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 202
    .line 203
    .line 204
    sget v1, Logx;->a:I

    .line 205
    .line 206
    new-instance v1, Logj;

    .line 207
    .line 208
    const-class v2, Lfgx;

    .line 209
    .line 210
    invoke-direct {v1, v2}, Logj;-><init>(Ljava/lang/Class;)V

    .line 211
    .line 212
    .line 213
    sget-object v2, Lfhm;->f:Lfhm;

    .line 214
    .line 215
    const-string v3, "com.google.android.apps.miphone.aiai.echo.proto.SearchEventProtos.EchoSearchEventProto"

    .line 216
    .line 217
    invoke-virtual {v0, v3, v1, v2}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    const-string v2, "searchEventProto"

    .line 222
    .line 223
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 224
    .line 225
    .line 226
    sget-object v0, Locn;->a:Locn;

    .line 227
    .line 228
    return-object v0

    .line 229
    :cond_0
    move-object/from16 v0, p1

    .line 230
    .line 231
    check-cast v0, Lizc;

    .line 232
    .line 233
    invoke-static {v0, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    sget-object v1, Lizx;->c:Lizx;

    .line 237
    .line 238
    invoke-virtual {v0, v6, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 239
    .line 240
    .line 241
    sget v1, Logx;->a:I

    .line 242
    .line 243
    new-instance v1, Logj;

    .line 244
    .line 245
    const-class v6, Lmmy;

    .line 246
    .line 247
    invoke-direct {v1, v6}, Logj;-><init>(Ljava/lang/Class;)V

    .line 248
    .line 249
    .line 250
    sget-object v6, Lfhm;->b:Lfhm;

    .line 251
    .line 252
    const-string v7, "com.google.protobuf.ByteString"

    .line 253
    .line 254
    invoke-virtual {v0, v7, v1, v6}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    const-string v6, "queryBytes"

    .line 259
    .line 260
    invoke-virtual {v0, v6, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 261
    .line 262
    .line 263
    sget-object v1, Lizp;->c:Lizp;

    .line 264
    .line 265
    invoke-virtual {v0, v5, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 266
    .line 267
    .line 268
    const-string v1, "triggerTimeMillis"

    .line 269
    .line 270
    sget-object v5, Lizr;->c:Lizr;

    .line 271
    .line 272
    invoke-virtual {v0, v1, v5}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 273
    .line 274
    .line 275
    sget-object v1, Lizx;->c:Lizx;

    .line 276
    .line 277
    invoke-virtual {v0, v4, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 278
    .line 279
    .line 280
    new-instance v1, Logj;

    .line 281
    .line 282
    const-class v4, Lmmy;

    .line 283
    .line 284
    invoke-direct {v1, v4}, Logj;-><init>(Ljava/lang/Class;)V

    .line 285
    .line 286
    .line 287
    sget-object v4, Lfhm;->a:Lfhm;

    .line 288
    .line 289
    invoke-virtual {v0, v7, v1, v4}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    const-string v4, "resultIdBytes"

    .line 294
    .line 295
    invoke-virtual {v0, v4, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 296
    .line 297
    .line 298
    const-string v1, "resultTypeName"

    .line 299
    .line 300
    sget-object v4, Lizx;->c:Lizx;

    .line 301
    .line 302
    invoke-virtual {v0, v1, v4}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 303
    .line 304
    .line 305
    new-instance v1, Logj;

    .line 306
    .line 307
    const-class v4, Lmmy;

    .line 308
    .line 309
    invoke-direct {v1, v4}, Logj;-><init>(Ljava/lang/Class;)V

    .line 310
    .line 311
    .line 312
    sget-object v4, Lfhm;->c:Lfhm;

    .line 313
    .line 314
    invoke-virtual {v0, v7, v1, v4}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    const-string v4, "resultTypeNameBytes"

    .line 319
    .line 320
    invoke-virtual {v0, v4, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 321
    .line 322
    .line 323
    sget-object v1, Lizx;->c:Lizx;

    .line 324
    .line 325
    invoke-virtual {v0, v3, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 326
    .line 327
    .line 328
    new-instance v1, Logj;

    .line 329
    .line 330
    const-class v3, Lmmy;

    .line 331
    .line 332
    invoke-direct {v1, v3}, Logj;-><init>(Ljava/lang/Class;)V

    .line 333
    .line 334
    .line 335
    sget-object v3, Lfhm;->d:Lfhm;

    .line 336
    .line 337
    invoke-virtual {v0, v7, v1, v3}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    const-string v3, "packageNameBytes"

    .line 342
    .line 343
    invoke-virtual {v0, v3, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 344
    .line 345
    .line 346
    sget-object v1, Lizp;->c:Lizp;

    .line 347
    .line 348
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 349
    .line 350
    .line 351
    const-string v1, "location"

    .line 352
    .line 353
    sget-object v2, Lizx;->c:Lizx;

    .line 354
    .line 355
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 356
    .line 357
    .line 358
    new-instance v1, Logj;

    .line 359
    .line 360
    const-class v2, Lmmy;

    .line 361
    .line 362
    invoke-direct {v1, v2}, Logj;-><init>(Ljava/lang/Class;)V

    .line 363
    .line 364
    .line 365
    sget-object v2, Lfhm;->e:Lfhm;

    .line 366
    .line 367
    invoke-virtual {v0, v7, v1, v2}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    const-string v2, "locationBytes"

    .line 372
    .line 373
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 374
    .line 375
    .line 376
    sget-object v0, Locn;->a:Locn;

    .line 377
    .line 378
    return-object v0

    .line 379
    :cond_1
    move-object/from16 v0, p1

    .line 380
    .line 381
    check-cast v0, Lizc;

    .line 382
    .line 383
    invoke-static {v0}, Lfha;->a(Lizc;)V

    .line 384
    .line 385
    .line 386
    sget-object v0, Locn;->a:Locn;

    .line 387
    .line 388
    return-object v0

    .line 389
    :cond_2
    move-object/from16 v0, p1

    .line 390
    .line 391
    check-cast v0, Lizc;

    .line 392
    .line 393
    invoke-static {v0}, Lfha;->a(Lizc;)V

    .line 394
    .line 395
    .line 396
    sget-object v0, Locn;->a:Locn;

    .line 397
    .line 398
    return-object v0

    .line 399
    :cond_3
    move-object/from16 v0, p1

    .line 400
    .line 401
    check-cast v0, Lizc;

    .line 402
    .line 403
    invoke-static {v0}, Lfha;->a(Lizc;)V

    .line 404
    .line 405
    .line 406
    sget-object v0, Locn;->a:Locn;

    .line 407
    .line 408
    return-object v0

    .line 409
    :cond_4
    move-object/from16 v0, p1

    .line 410
    .line 411
    check-cast v0, Lizc;

    .line 412
    .line 413
    invoke-static {v0}, Lfha;->a(Lizc;)V

    .line 414
    .line 415
    .line 416
    sget-object v0, Locn;->a:Locn;

    .line 417
    .line 418
    return-object v0

    .line 419
    :cond_5
    move-object/from16 v0, p1

    .line 420
    .line 421
    check-cast v0, Lizc;

    .line 422
    .line 423
    invoke-static {v0}, Lfha;->a(Lizc;)V

    .line 424
    .line 425
    .line 426
    sget-object v0, Locn;->a:Locn;

    .line 427
    .line 428
    return-object v0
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
