.class final Lgvd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lgvl;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lgvl;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgvd;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lgvd;->a:Lgvl;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    iget p0, p0, Lgvd;->b:I

    .line 2
    .line 3
    if-eqz p0, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    sget-object p0, Lgvl;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v3, "onFailure"

    .line 21
    .line 22
    const/16 v4, 0x13c

    .line 23
    .line 24
    const-string v1, "downloadLanguageAsr() failed"

    .line 25
    .line 26
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$5"

    .line 27
    .line 28
    const-string v5, "LiveCaptionSettingPortalViewModelImpl.java"

    .line 29
    .line 30
    move-object v6, p1

    .line 31
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    sget-object p0, Lgvl;->a:Llph;

    .line 36
    .line 37
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v3, "onFailure"

    .line 42
    .line 43
    const/16 v4, 0xea

    .line 44
    .line 45
    const-string v1, "getUsedInLiveCaptionLanguages() failed"

    .line 46
    .line 47
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$4"

    .line 48
    .line 49
    const-string v5, "LiveCaptionSettingPortalViewModelImpl.java"

    .line 50
    .line 51
    move-object v6, p1

    .line 52
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    sget-object p0, Lgvl;->a:Llph;

    .line 57
    .line 58
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v3, "onFailure"

    .line 63
    .line 64
    const/16 v4, 0xd1

    .line 65
    .line 66
    const-string v1, "getUsedInLiveCaptionLanguages() failed"

    .line 67
    .line 68
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$3"

    .line 69
    .line 70
    const-string v5, "LiveCaptionSettingPortalViewModelImpl.java"

    .line 71
    .line 72
    move-object v6, p1

    .line 73
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    sget-object p0, Lgvl;->a:Llph;

    .line 78
    .line 79
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v3, "onFailure"

    .line 84
    .line 85
    const/16 v4, 0xa6

    .line 86
    .line 87
    const-string v1, "getUsedInLiveCaptionLanguages() failed"

    .line 88
    .line 89
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$1"

    .line 90
    .line 91
    const-string v5, "LiveCaptionSettingPortalViewModelImpl.java"

    .line 92
    .line 93
    move-object v6, p1

    .line 94
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_3
    sget-object p0, Lgvl;->a:Llph;

    .line 99
    .line 100
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const-string v3, "onFailure"

    .line 105
    .line 106
    const/16 v4, 0xb8

    .line 107
    .line 108
    const-string v1, "getUsedInLiveCaptionLanguages() failed"

    .line 109
    .line 110
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$2"

    .line 111
    .line 112
    const-string v5, "LiveCaptionSettingPortalViewModelImpl.java"

    .line 113
    .line 114
    move-object v6, p1

    .line 115
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    return-void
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
.end method

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget v0, p0, Lgvd;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_2

    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    if-eq v0, v2, :cond_1

    .line 13
    .line 14
    check-cast p1, Lj$/util/Optional;

    .line 15
    .line 16
    invoke-virtual {p1}, Lj$/util/Optional;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lgvd;->a:Lgvl;

    .line 23
    .line 24
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/util/Locale;

    .line 29
    .line 30
    iget-object v3, v0, Lgvl;->o:Ljava/util/Map;

    .line 31
    .line 32
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    iget-object v0, v0, Lgvl;->o:Ljava/util/Map;

    .line 39
    .line 40
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcll;

    .line 45
    .line 46
    sget-object v2, Lcll;->b:Lcll;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcll;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    iget-object v0, p0, Lgvd;->a:Lgvl;

    .line 55
    .line 56
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Ljava/util/Locale;

    .line 61
    .line 62
    sget-object v2, Lcre;->b:Lcre;

    .line 63
    .line 64
    new-instance v3, Lgvf;

    .line 65
    .line 66
    invoke-direct {v3}, Lgvf;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-static {v3}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    new-instance v4, Lgvg;

    .line 74
    .line 75
    invoke-direct {v4, p0, p1}, Lgvg;-><init>(Lgvd;Lj$/util/Optional;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v4}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    iget-object p1, v0, Lgvl;->m:Lclx;

    .line 83
    .line 84
    invoke-interface {p1, v1, v2, v3, p0}, Lclx;->f(Ljava/util/Locale;Lcre;Lj$/util/Optional;Lj$/util/Optional;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_0
    sget-object v0, Lgvl;->a:Llph;

    .line 89
    .line 90
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Llpe;

    .line 95
    .line 96
    const-string v2, "onSuccess"

    .line 97
    .line 98
    const/16 v3, 0x11a

    .line 99
    .line 100
    const-string v4, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$5"

    .line 101
    .line 102
    const-string v5, "LiveCaptionSettingPortalViewModelImpl.java"

    .line 103
    .line 104
    invoke-interface {v0, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Llpe;

    .line 109
    .line 110
    const-string v2, "downloadLanguageAsr(), empty locale [%s] or not available for downaload"

    .line 111
    .line 112
    invoke-interface {v0, v2, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iget-object p0, p0, Lgvd;->a:Lgvl;

    .line 116
    .line 117
    iget-object p0, p0, Lgvl;->g:Labl;

    .line 118
    .line 119
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_1
    check-cast p1, Ljava/util/List;

    .line 128
    .line 129
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    new-instance v0, Lgve;

    .line 134
    .line 135
    const/4 v1, 0x0

    .line 136
    invoke-direct {v0, v1}, Lgve;-><init>(I)V

    .line 137
    .line 138
    .line 139
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    new-instance v0, Lgvc;

    .line 144
    .line 145
    invoke-direct {v0, v2}, Lgvc;-><init>(I)V

    .line 146
    .line 147
    .line 148
    invoke-static {v0}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    check-cast p1, Ljava/util/List;

    .line 157
    .line 158
    iget-object p0, p0, Lgvd;->a:Lgvl;

    .line 159
    .line 160
    iget-object p0, p0, Lgvl;->j:Labl;

    .line 161
    .line 162
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_2
    check-cast p1, Ljava/util/List;

    .line 167
    .line 168
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    new-instance v0, Lgve;

    .line 173
    .line 174
    invoke-direct {v0, v1}, Lgve;-><init>(I)V

    .line 175
    .line 176
    .line 177
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    new-instance v0, Lgvc;

    .line 182
    .line 183
    invoke-direct {v0, v2}, Lgvc;-><init>(I)V

    .line 184
    .line 185
    .line 186
    invoke-static {v0}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Ljava/util/List;

    .line 195
    .line 196
    iget-object p0, p0, Lgvd;->a:Lgvl;

    .line 197
    .line 198
    iget-object p0, p0, Lgvl;->j:Labl;

    .line 199
    .line 200
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :cond_3
    iget-object p0, p0, Lgvd;->a:Lgvl;

    .line 205
    .line 206
    iget-object p0, p0, Lgvl;->j:Labl;

    .line 207
    .line 208
    check-cast p1, Ljava/util/List;

    .line 209
    .line 210
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :cond_4
    iget-object p0, p0, Lgvd;->a:Lgvl;

    .line 215
    .line 216
    iget-object p0, p0, Lgvl;->j:Labl;

    .line 217
    .line 218
    check-cast p1, Ljava/util/List;

    .line 219
    .line 220
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    return-void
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
