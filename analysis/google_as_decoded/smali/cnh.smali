.class final Lcnh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lj$/util/Optional;

.field final synthetic b:Ldzi;

.field final synthetic c:Lcnq;


# direct methods
.method public constructor <init>(Lcnq;Lj$/util/Optional;Ldzi;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcnh;->a:Lj$/util/Optional;

    .line 2
    .line 3
    iput-object p3, p0, Lcnh;->b:Ldzi;

    .line 4
    .line 5
    iput-object p1, p0, Lcnh;->c:Lcnq;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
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
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    sget-object p0, Lcnq;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v3, "onFailure"

    .line 8
    .line 9
    const/16 v4, 0x10e

    .line 10
    .line 11
    const-string v1, "setDetectedActiveLanguageAndUpdateListeners(): Failed to initialize remote language manager."

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$1"

    .line 14
    .line 15
    const-string v5, "RemoteLanguageManagerImpl.java"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 12

    .line 1
    check-cast p1, Lcky;

    .line 2
    .line 3
    iget-object p1, p0, Lcnh;->c:Lcnq;

    .line 4
    .line 5
    iget-object p1, p1, Lcnq;->q:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const-string v0, "onSuccess"

    .line 12
    .line 13
    const-string v1, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$1"

    .line 14
    .line 15
    const-string v2, "RemoteLanguageManagerImpl.java"

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    sget-object p0, Lcnq;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const/16 p1, 0xb7

    .line 28
    .line 29
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string p1, "setDetectedActiveLanguageAndUpdateListeners(): language detected after setting user override."

    .line 36
    .line 37
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object p1, p0, Lcnh;->c:Lcnq;

    .line 42
    .line 43
    iget-object p1, p1, Lcnq;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lj$/util/Optional;

    .line 50
    .line 51
    iget-object v3, p0, Lcnh;->a:Lj$/util/Optional;

    .line 52
    .line 53
    invoke-virtual {v3}, Lj$/util/Optional;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    const/4 v4, 0x2

    .line 58
    if-eqz v3, :cond_1

    .line 59
    .line 60
    new-instance v0, Lcnb;

    .line 61
    .line 62
    invoke-direct {v0, p0, v4}, Lcnb;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    iget-object v3, p0, Lcnh;->c:Lcnq;

    .line 70
    .line 71
    iget-object v3, v3, Lcnq;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Llgy;

    .line 78
    .line 79
    iget-object v5, p0, Lcnh;->a:Lj$/util/Optional;

    .line 80
    .line 81
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v3, v5}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-nez v3, :cond_2

    .line 90
    .line 91
    sget-object p1, Lcnq;->a:Llph;

    .line 92
    .line 93
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Llpe;

    .line 98
    .line 99
    const/16 v3, 0xcb

    .line 100
    .line 101
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    check-cast p1, Llpe;

    .line 106
    .line 107
    const-string v3, "setDetectedActiveLanguageAndUpdateListeners(): detected language is not supported."

    .line 108
    .line 109
    invoke-interface {p1, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    sget-object p1, Lcnq;->a:Llph;

    .line 113
    .line 114
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const/16 v3, 0xce

    .line 119
    .line 120
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Llpe;

    .line 125
    .line 126
    iget-object p0, p0, Lcnh;->a:Lj$/util/Optional;

    .line 127
    .line 128
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    check-cast p0, Ljava/util/Locale;

    .line 133
    .line 134
    invoke-virtual {p0}, Ljava/util/Locale;->getDisplayName()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    const-string v0, "setDetectedActiveLanguageAndUpdateListeners(): %s"

    .line 139
    .line 140
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_2
    iget-object v3, p0, Lcnh;->c:Lcnq;

    .line 145
    .line 146
    iget-object v3, v3, Lcnq;->c:Lcji;

    .line 147
    .line 148
    invoke-interface {v3}, Lcji;->am()V

    .line 149
    .line 150
    .line 151
    iget-object v3, p0, Lcnh;->c:Lcnq;

    .line 152
    .line 153
    iget-object v5, p0, Lcnh;->b:Ldzi;

    .line 154
    .line 155
    iget-object v6, p0, Lcnh;->a:Lj$/util/Optional;

    .line 156
    .line 157
    invoke-virtual {v6}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    check-cast v6, Ljava/util/Locale;

    .line 162
    .line 163
    iget-object v7, p0, Lcnh;->c:Lcnq;

    .line 164
    .line 165
    iget-object v7, v7, Lcnq;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 166
    .line 167
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    check-cast v7, Lj$/util/Optional;

    .line 172
    .line 173
    sget-object v8, Ldzi;->d:Ldzi;

    .line 174
    .line 175
    const/4 v9, 0x1

    .line 176
    if-eq v5, v8, :cond_3

    .line 177
    .line 178
    sget-object v8, Ldzi;->e:Ldzi;

    .line 179
    .line 180
    if-eq v5, v8, :cond_3

    .line 181
    .line 182
    goto/16 :goto_4

    .line 183
    .line 184
    :cond_3
    iget-object v8, v3, Lcnq;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 185
    .line 186
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    check-cast v8, Llgy;

    .line 191
    .line 192
    invoke-virtual {v8, v6}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v8

    .line 196
    check-cast v8, Lcll;

    .line 197
    .line 198
    const-string v10, "refineSwitchSkippedNoLpResult(): asr switch result could not be refined."

    .line 199
    .line 200
    const-string v11, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl"

    .line 201
    .line 202
    if-nez v8, :cond_4

    .line 203
    .line 204
    sget-object p1, Lcnq;->a:Llph;

    .line 205
    .line 206
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    const-string v3, "getRefinedAsrSwitchResult"

    .line 211
    .line 212
    const/16 v4, 0x348

    .line 213
    .line 214
    invoke-interface {p1, v11, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    check-cast p1, Llpe;

    .line 219
    .line 220
    invoke-interface {p1, v10}, Llpe;->s(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    sget-object v5, Ldzi;->e:Ldzi;

    .line 224
    .line 225
    goto/16 :goto_4

    .line 226
    .line 227
    :cond_4
    invoke-static {v6, v7}, Lcnq;->w(Ljava/util/Locale;Lj$/util/Optional;)Z

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    if-nez v7, :cond_6

    .line 232
    .line 233
    invoke-static {v6, p1}, Lcnq;->w(Ljava/util/Locale;Lj$/util/Optional;)Z

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    if-eqz p1, :cond_5

    .line 238
    .line 239
    goto :goto_0

    .line 240
    :cond_5
    const/4 p1, 0x0

    .line 241
    goto :goto_1

    .line 242
    :cond_6
    :goto_0
    move p1, v9

    .line 243
    :goto_1
    sget-object v6, Ldzi;->d:Ldzi;

    .line 244
    .line 245
    if-ne v5, v6, :cond_c

    .line 246
    .line 247
    invoke-virtual {v8}, Lcll;->ordinal()I

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    if-eqz v5, :cond_a

    .line 252
    .line 253
    if-eq v5, v9, :cond_a

    .line 254
    .line 255
    if-eq v5, v4, :cond_9

    .line 256
    .line 257
    const/4 v3, 0x3

    .line 258
    if-eq v5, v3, :cond_7

    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_7
    if-eqz p1, :cond_8

    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_8
    :goto_2
    sget-object p1, Lcnq;->a:Llph;

    .line 265
    .line 266
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    const-string v3, "refineSwitchSkippedNoLpResult"

    .line 271
    .line 272
    const/16 v4, 0x36f

    .line 273
    .line 274
    invoke-interface {p1, v11, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    check-cast p1, Llpe;

    .line 279
    .line 280
    invoke-interface {p1, v10}, Llpe;->s(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    sget-object v5, Ldzi;->e:Ldzi;

    .line 284
    .line 285
    goto :goto_4

    .line 286
    :cond_9
    sget-object v5, Ldzi;->h:Ldzi;

    .line 287
    .line 288
    goto :goto_4

    .line 289
    :cond_a
    iget-object p1, v3, Lcnq;->r:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 290
    .line 291
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 292
    .line 293
    .line 294
    move-result p1

    .line 295
    if-eqz p1, :cond_b

    .line 296
    .line 297
    sget-object v5, Ldzi;->e:Ldzi;

    .line 298
    .line 299
    goto :goto_4

    .line 300
    :cond_b
    sget-object v5, Ldzi;->g:Ldzi;

    .line 301
    .line 302
    goto :goto_4

    .line 303
    :cond_c
    sget-object v3, Lcll;->d:Lcll;

    .line 304
    .line 305
    if-ne v8, v3, :cond_d

    .line 306
    .line 307
    if-eqz p1, :cond_d

    .line 308
    .line 309
    :goto_3
    sget-object v5, Ldzi;->f:Ldzi;

    .line 310
    .line 311
    goto :goto_4

    .line 312
    :cond_d
    sget-object p1, Lcnq;->a:Llph;

    .line 313
    .line 314
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    const-string v3, "refinedNoSwitchUnrefineResult"

    .line 319
    .line 320
    const/16 v4, 0x37a

    .line 321
    .line 322
    invoke-interface {p1, v11, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    check-cast p1, Llpe;

    .line 327
    .line 328
    const-string v3, "refinedNoSwitchUnrefineResult(): asr switch result could not be refined."

    .line 329
    .line 330
    invoke-interface {p1, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    sget-object v5, Ldzi;->e:Ldzi;

    .line 334
    .line 335
    :goto_4
    sget-object p1, Ldzi;->e:Ldzi;

    .line 336
    .line 337
    if-ne v5, p1, :cond_e

    .line 338
    .line 339
    sget-object p0, Lcnq;->a:Llph;

    .line 340
    .line 341
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    const/16 p1, 0xed

    .line 346
    .line 347
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 348
    .line 349
    .line 350
    move-result-object p0

    .line 351
    check-cast p0, Llpe;

    .line 352
    .line 353
    const-string p1, "setDetectedActiveLanguageAndUpdateListeners(): NO_SWITCH result could not be refined"

    .line 354
    .line 355
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    return-void

    .line 359
    :cond_e
    sget-object p1, Ldzi;->b:Ldzi;

    .line 360
    .line 361
    if-ne v5, p1, :cond_f

    .line 362
    .line 363
    iget-object p1, p0, Lcnh;->c:Lcnq;

    .line 364
    .line 365
    iget v3, p1, Lcnq;->s:I

    .line 366
    .line 367
    add-int/2addr v3, v9

    .line 368
    iput v3, p1, Lcnq;->s:I

    .line 369
    .line 370
    :cond_f
    iget-object p1, p0, Lcnh;->c:Lcnq;

    .line 371
    .line 372
    iget-object v3, p0, Lcnh;->a:Lj$/util/Optional;

    .line 373
    .line 374
    invoke-virtual {v3}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    check-cast v3, Ljava/util/Locale;

    .line 379
    .line 380
    invoke-virtual {p1, v3, v5}, Lcnq;->v(Ljava/util/Locale;Ldzi;)Z

    .line 381
    .line 382
    .line 383
    move-result p1

    .line 384
    if-eqz p1, :cond_10

    .line 385
    .line 386
    iget-object p1, p0, Lcnh;->c:Lcnq;

    .line 387
    .line 388
    iget-object p1, p1, Lcnq;->e:Lj$/util/Optional;

    .line 389
    .line 390
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 391
    .line 392
    .line 393
    sget-object p1, Lcnq;->a:Llph;

    .line 394
    .line 395
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    check-cast p1, Llpe;

    .line 400
    .line 401
    const/16 v3, 0x104

    .line 402
    .line 403
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    check-cast p1, Llpe;

    .line 408
    .line 409
    iget-object v0, p0, Lcnh;->a:Lj$/util/Optional;

    .line 410
    .line 411
    const-string v1, "setDetectedActiveLanguageAndUpdateListeners(): update listener with detected language: %s and AsrResult: %s"

    .line 412
    .line 413
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    invoke-interface {p1, v1, v0, v5}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    iget-object p1, p0, Lcnh;->c:Lcnq;

    .line 421
    .line 422
    iget-object p0, p0, Lcnh;->a:Lj$/util/Optional;

    .line 423
    .line 424
    invoke-virtual {p1, p0, v5}, Lcnq;->y(Lj$/util/Optional;Ldzi;)V

    .line 425
    .line 426
    .line 427
    :cond_10
    return-void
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
