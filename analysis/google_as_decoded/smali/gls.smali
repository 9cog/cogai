.class final Lgls;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgls;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lgls;->a:Ljava/lang/Object;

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
    iget v0, p0, Lgls;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lgls;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lglw;

    .line 14
    .line 15
    iget-object p0, p0, Lglw;->j:Lglx;

    .line 16
    .line 17
    iget-object p0, p0, Lglx;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v3, "onFailure"

    .line 24
    .line 25
    const/16 v4, 0xd0

    .line 26
    .line 27
    const-string v1, "#onActive failed for LanguagesList."

    .line 28
    .line 29
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$LanguagesListLiveData$1"

    .line 30
    .line 31
    const-string v5, "SettingsViewModel.java"

    .line 32
    .line 33
    move-object v6, p1

    .line 34
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    iget-object p0, p0, Lgls;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lglt;

    .line 41
    .line 42
    iget-object p0, p0, Lglt;->j:Lglx;

    .line 43
    .line 44
    iget-object p0, p0, Lglx;->a:Llph;

    .line 45
    .line 46
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string v3, "onFailure"

    .line 51
    .line 52
    const/16 v4, 0x6b

    .line 53
    .line 54
    const-string v1, "#onActive failed for BackgroundDownloadCondition."

    .line 55
    .line 56
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$BackgroundDownloadConditionLiveData$1"

    .line 57
    .line 58
    const-string v5, "SettingsViewModel.java"

    .line 59
    .line 60
    move-object v6, p1

    .line 61
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    iget-object p0, p0, Lgls;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p0, Lglx;

    .line 68
    .line 69
    iget-object p0, p0, Lglx;->a:Llph;

    .line 70
    .line 71
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v3, "onFailure"

    .line 76
    .line 77
    const/16 v4, 0xed

    .line 78
    .line 79
    const-string v1, "#onActive failed for LanguagesList."

    .line 80
    .line 81
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$2"

    .line 82
    .line 83
    const-string v5, "SettingsViewModel.java"

    .line 84
    .line 85
    move-object v6, p1

    .line 86
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_2
    iget-object p0, p0, Lgls;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p0, Lglx;

    .line 93
    .line 94
    iget-object p0, p0, Lglx;->a:Llph;

    .line 95
    .line 96
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v3, "onFailure"

    .line 101
    .line 102
    const/16 v4, 0x102

    .line 103
    .line 104
    const-string v1, "#onActive failed for LanguagesList."

    .line 105
    .line 106
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$3"

    .line 107
    .line 108
    const-string v5, "SettingsViewModel.java"

    .line 109
    .line 110
    move-object v6, p1

    .line 111
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    return-void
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
.end method

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, Lgls;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lgls;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lglw;

    .line 14
    .line 15
    iget-object v0, v0, Lglw;->j:Lglx;

    .line 16
    .line 17
    check-cast p1, Lgkm;

    .line 18
    .line 19
    iget-object v0, v0, Lglx;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v3, "onSuccess"

    .line 28
    .line 29
    const/16 v4, 0xb9

    .line 30
    .line 31
    const-string v5, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$LanguagesListLiveData$1"

    .line 32
    .line 33
    const-string v6, "SettingsViewModel.java"

    .line 34
    .line 35
    invoke-interface {v0, v5, v3, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Llpe;

    .line 40
    .line 41
    const-string v3, "LanguagesListLiveData onSuccess"

    .line 42
    .line 43
    invoke-interface {v0, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p1, Lgkm;->b:Lmoo;

    .line 47
    .line 48
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v3, Lglv;

    .line 53
    .line 54
    invoke-direct {v3, v1}, Lglv;-><init>(I)V

    .line 55
    .line 56
    .line 57
    new-instance v4, Lglv;

    .line 58
    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-direct {v4, v5}, Lglv;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-static {v3, v4}, Lled;->a(Ljava/util/function/Function;Ljava/util/function/Function;)Lj$/util/stream/Collector;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-interface {v0, v3}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Llgy;

    .line 72
    .line 73
    iget-object v3, p1, Lgkm;->c:Lmoo;

    .line 74
    .line 75
    invoke-static {v3}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    iget-object p1, p1, Lgkm;->d:Lmoo;

    .line 80
    .line 81
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance v4, Lglv;

    .line 86
    .line 87
    invoke-direct {v4, v2}, Lglv;-><init>(I)V

    .line 88
    .line 89
    .line 90
    new-instance v2, Lglv;

    .line 91
    .line 92
    const/4 v5, 0x3

    .line 93
    invoke-direct {v2, v5}, Lglv;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-static {v4, v2}, Lled;->a(Ljava/util/function/Function;Ljava/util/function/Function;)Lj$/util/stream/Collector;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-interface {p1, v2}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Llgy;

    .line 105
    .line 106
    new-instance v2, Licq;

    .line 107
    .line 108
    invoke-virtual {p1}, Llgy;->bu()Llgh;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    invoke-static {v4}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    new-instance v5, Lglp;

    .line 117
    .line 118
    invoke-direct {v5, v0, v3}, Lglp;-><init>(Llgy;Llgh;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v4, v5}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    sget v5, Llgq;->d:I

    .line 126
    .line 127
    sget-object v5, Lled;->a:Lj$/util/stream/Collector;

    .line 128
    .line 129
    invoke-interface {v4, v5}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    check-cast v4, Llgq;

    .line 134
    .line 135
    invoke-static {v0}, Lluq;->e(Ljava/util/Map;)Lluq;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    new-instance v5, Lglq;

    .line 143
    .line 144
    invoke-direct {v5, p1, v1}, Lglq;-><init>(Ljava/lang/Object;I)V

    .line 145
    .line 146
    .line 147
    invoke-static {v5}, Lj$/util/function/Predicate$-CC;->$default$negate(Ljava/util/function/Predicate;)Ljava/util/function/Predicate;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {v0, p1}, Lluq;->c(Ljava/util/function/Predicate;)Lluq;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    new-instance v0, Llui;

    .line 156
    .line 157
    invoke-direct {v0, v1}, Llui;-><init>(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v0}, Lluq;->i(Ljava/util/function/BiFunction;)Lj$/util/stream/Stream;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    new-instance v0, Lglo;

    .line 165
    .line 166
    invoke-direct {v0, v3}, Lglo;-><init>(Llgh;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 174
    .line 175
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    check-cast p1, Llgq;

    .line 180
    .line 181
    invoke-direct {v2, v4, p1}, Licq;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    iget-object p0, p0, Lgls;->a:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast p0, Labl;

    .line 187
    .line 188
    invoke-virtual {p0, v2}, Labl;->i(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :cond_0
    check-cast p1, Lgjx;

    .line 193
    .line 194
    iget p1, p1, Lgjx;->c:I

    .line 195
    .line 196
    invoke-static {p1}, Ljnl;->b(I)Ljnl;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    if-nez p1, :cond_1

    .line 201
    .line 202
    sget-object p1, Ljnl;->a:Ljnl;

    .line 203
    .line 204
    :cond_1
    iget-object p0, p0, Lgls;->a:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast p0, Labl;

    .line 207
    .line 208
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :cond_2
    check-cast p1, Lgjt;

    .line 213
    .line 214
    iget-object p0, p0, Lgls;->a:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast p0, Lglx;

    .line 217
    .line 218
    iget-object p0, p0, Lglx;->d:Lj$/util/Optional;

    .line 219
    .line 220
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    check-cast p0, Lglw;

    .line 225
    .line 226
    invoke-virtual {p0}, Lglw;->j()V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :cond_3
    check-cast p1, Lgkq;

    .line 231
    .line 232
    iget-object p0, p0, Lgls;->a:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast p0, Lglx;

    .line 235
    .line 236
    iget-object p0, p0, Lglx;->d:Lj$/util/Optional;

    .line 237
    .line 238
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    check-cast p0, Lglw;

    .line 243
    .line 244
    invoke-virtual {p0}, Lglw;->j()V

    .line 245
    .line 246
    .line 247
    return-void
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
