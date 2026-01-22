.class public final Ldhv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lixb;


# static fields
.field private static final b:Llph;


# instance fields
.field final a:Ljava/util/Set;

.field private final c:Landroid/content/Context;

.field private final d:Landroid/media/audiopolicy/AudioMix;

.field private final e:Ljava/lang/Object;

.field private f:Landroid/media/audiopolicy/AudioPolicy;

.field private final g:Lftc;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldhv;->b:Llph;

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

.method public constructor <init>(Landroid/content/Context;Lftc;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lhie;->u()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Ldhv;->a:Ljava/util/Set;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/Object;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Ldhv;->e:Ljava/lang/Object;

    .line 16
    .line 17
    iput-object p2, p0, Ldhv;->g:Lftc;

    .line 18
    .line 19
    iput-object p1, p0, Ldhv;->c:Landroid/content/Context;

    .line 20
    .line 21
    new-instance p1, Landroid/media/audiopolicy/AudioMixingRule$Builder;

    .line 22
    .line 23
    invoke-direct {p1}, Landroid/media/audiopolicy/AudioMixingRule$Builder;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance p2, Landroid/media/AudioAttributes$Builder;

    .line 27
    .line 28
    invoke-direct {p2}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x7

    .line 32
    invoke-virtual {p2, v0}, Landroid/media/AudioAttributes$Builder;->setCapturePreset(I)Landroid/media/AudioAttributes$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const/4 v0, 0x2

    .line 41
    invoke-virtual {p1, p2, v0}, Landroid/media/audiopolicy/AudioMixingRule$Builder;->addRule(Landroid/media/AudioAttributes;I)Landroid/media/audiopolicy/AudioMixingRule$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Landroid/media/audiopolicy/AudioMixingRule$Builder;->build()Landroid/media/audiopolicy/AudioMixingRule;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const/4 p2, 0x0

    .line 50
    invoke-static {p2}, Landroid/media/AudioTrack;->getNativeOutputSampleRate(I)I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    sget-object v1, Ldhv;->b:Llph;

    .line 55
    .line 56
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Llpe;

    .line 61
    .line 62
    const-string v2, "createAudioMix"

    .line 63
    .line 64
    const/16 v3, 0x7c

    .line 65
    .line 66
    const-string v4, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory"

    .line 67
    .line 68
    const-string v5, "VoipUplinkAudioTrackFactory.java"

    .line 69
    .line 70
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Llpe;

    .line 75
    .line 76
    const-string v2, "VoipUplinkAudioTrackFactory.createAudioMix(): Created AudioMix for sample rate: %d"

    .line 77
    .line 78
    invoke-interface {v1, v2, p2}, Llpe;->t(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    new-instance v1, Landroid/media/AudioFormat$Builder;

    .line 82
    .line 83
    invoke-direct {v1}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v0}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    const/4 v2, 0x4

    .line 91
    invoke-virtual {v1, v2}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1, p2}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p2}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    new-instance v1, Landroid/media/audiopolicy/AudioMix$Builder;

    .line 104
    .line 105
    invoke-direct {v1, p1}, Landroid/media/audiopolicy/AudioMix$Builder;-><init>(Landroid/media/audiopolicy/AudioMixingRule;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, p2}, Landroid/media/audiopolicy/AudioMix$Builder;->setFormat(Landroid/media/AudioFormat;)Landroid/media/audiopolicy/AudioMix$Builder;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1, v0}, Landroid/media/audiopolicy/AudioMix$Builder;->setRouteFlags(I)Landroid/media/audiopolicy/AudioMix$Builder;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Landroid/media/audiopolicy/AudioMix$Builder;->build()Landroid/media/audiopolicy/AudioMix;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iput-object p1, p0, Ldhv;->d:Landroid/media/audiopolicy/AudioMix;

    .line 121
    .line 122
    return-void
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
.method public final a(Landroid/media/AudioFormat;)Lixa;
    .locals 7

    .line 1
    sget-object v0, Ldhv;->b:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const-string v2, "VoipUplinkAudioTrackFactory.java"

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory"

    .line 12
    .line 13
    const-string v4, "createUplinkAudioTrack"

    .line 14
    .line 15
    const/16 v5, 0x39

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "VoipUplinkAudioTrackFactory.createUplinkAudioTrack(): Creating audio track. Format: %s."

    .line 24
    .line 25
    invoke-interface {v1, v2, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Ldhv;->e:Ljava/lang/Object;

    .line 29
    .line 30
    monitor-enter v1

    .line 31
    :try_start_0
    iget-object v2, p0, Ldhv;->f:Landroid/media/audiopolicy/AudioPolicy;

    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Llpe;

    .line 40
    .line 41
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory"

    .line 42
    .line 43
    const-string v4, "setupAudioPolicy"

    .line 44
    .line 45
    const-string v5, "VoipUplinkAudioTrackFactory.java"

    .line 46
    .line 47
    const/16 v6, 0x96

    .line 48
    .line 49
    invoke-interface {v2, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Llpe;

    .line 54
    .line 55
    const-string v3, "VoipUplinkAudioTrackFactory.setupAudioPolicy(): Setting up AudioPolicy..."

    .line 56
    .line 57
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    new-instance v2, Landroid/media/audiopolicy/AudioPolicy$Builder;

    .line 61
    .line 62
    iget-object v3, p0, Ldhv;->c:Landroid/content/Context;

    .line 63
    .line 64
    invoke-direct {v2, v3}, Landroid/media/audiopolicy/AudioPolicy$Builder;-><init>(Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    iget-object v3, p0, Ldhv;->d:Landroid/media/audiopolicy/AudioMix;

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Landroid/media/audiopolicy/AudioPolicy$Builder;->addMix(Landroid/media/audiopolicy/AudioMix;)Landroid/media/audiopolicy/AudioPolicy$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2}, Landroid/media/audiopolicy/AudioPolicy$Builder;->build()Landroid/media/audiopolicy/AudioPolicy;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iput-object v2, p0, Ldhv;->f:Landroid/media/audiopolicy/AudioPolicy;

    .line 78
    .line 79
    iget-object v3, p0, Ldhv;->g:Lftc;

    .line 80
    .line 81
    invoke-virtual {v3, v2}, Lftc;->J(Landroid/media/audiopolicy/AudioPolicy;)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_0

    .line 86
    .line 87
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Llpe;

    .line 92
    .line 93
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory"

    .line 94
    .line 95
    const-string v3, "setupAudioPolicy"

    .line 96
    .line 97
    const-string v4, "VoipUplinkAudioTrackFactory.java"

    .line 98
    .line 99
    const/16 v5, 0xa1

    .line 100
    .line 101
    invoke-interface {v0, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Llpe;

    .line 106
    .line 107
    const-string v2, "VoipUplinkAudioTrackFactory.setupAudioPolicy(): Audio policy was successfully set up!"

    .line 108
    .line 109
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_0
    new-instance p0, Liwz;

    .line 114
    .line 115
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 116
    .line 117
    const-string v0, "Error %d registering audio policy"

    .line 118
    .line 119
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {p1, v0, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-direct {p0, p1}, Liwz;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p0

    .line 135
    :cond_1
    :goto_0
    iget-object v0, p0, Ldhv;->f:Landroid/media/audiopolicy/AudioPolicy;

    .line 136
    .line 137
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 141
    iget-object v1, p0, Ldhv;->d:Landroid/media/audiopolicy/AudioMix;

    .line 142
    .line 143
    invoke-virtual {v0, v1}, Landroid/media/audiopolicy/AudioPolicy;->createAudioTrackSource(Landroid/media/audiopolicy/AudioMix;)Landroid/media/AudioTrack;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getState()I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    const/4 v2, 0x1

    .line 152
    if-ne v1, v2, :cond_2

    .line 153
    .line 154
    invoke-virtual {p1}, Landroid/media/AudioFormat;->getSampleRate()I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    invoke-virtual {v0, p1}, Landroid/media/AudioTrack;->setPlaybackRate(I)I

    .line 159
    .line 160
    .line 161
    iget-object p0, p0, Ldhv;->a:Ljava/util/Set;

    .line 162
    .line 163
    invoke-interface {p0, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    new-instance p0, Liwv;

    .line 167
    .line 168
    invoke-direct {p0, v0}, Liwv;-><init>(Landroid/media/AudioTrack;)V

    .line 169
    .line 170
    .line 171
    return-object p0

    .line 172
    :cond_2
    new-instance p0, Liwz;

    .line 173
    .line 174
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getState()I

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    new-instance v0, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    const-string v1, "Failed to create audio track for the policy, current state: "

    .line 181
    .line 182
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-direct {p0, p1}, Liwz;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p0

    .line 196
    :catchall_0
    move-exception p0

    .line 197
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 198
    throw p0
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

.method public final b()V
    .locals 9

    .line 1
    sget-object v0, Ldhv;->b:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "VoipUplinkAudioTrackFactory.java"

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory"

    .line 12
    .line 13
    const-string v3, "shutdown"

    .line 14
    .line 15
    const/16 v4, 0x53

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "VoipUplinkAudioTrackFactory.shutdown(): Shutting down..."

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ldhv;->a:Ljava/util/Set;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/media/AudioTrack;

    .line 45
    .line 46
    :try_start_0
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getState()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlayState()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    const/4 v3, 0x3

    .line 57
    if-ne v2, v3, :cond_0

    .line 58
    .line 59
    invoke-virtual {v1}, Landroid/media/AudioTrack;->stop()V

    .line 60
    .line 61
    .line 62
    :cond_0
    invoke-virtual {v1}, Landroid/media/AudioTrack;->release()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception v1

    .line 67
    move-object v8, v1

    .line 68
    sget-object v1, Ldhv;->b:Llph;

    .line 69
    .line 70
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    const-string v3, "Failed to release audio track object"

    .line 75
    .line 76
    const-string v7, "VoipUplinkAudioTrackFactory.java"

    .line 77
    .line 78
    const-string v4, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory"

    .line 79
    .line 80
    const-string v5, "shutdown"

    .line 81
    .line 82
    const/16 v6, 0x5d

    .line 83
    .line 84
    invoke-static/range {v2 .. v8}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    iget-object v0, p0, Ldhv;->a:Ljava/util/Set;

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Ldhv;->e:Ljava/lang/Object;

    .line 94
    .line 95
    monitor-enter v0

    .line 96
    :try_start_1
    iget-object v1, p0, Ldhv;->f:Landroid/media/audiopolicy/AudioPolicy;

    .line 97
    .line 98
    if-eqz v1, :cond_2

    .line 99
    .line 100
    sget-object v1, Ldhv;->b:Llph;

    .line 101
    .line 102
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Llpe;

    .line 107
    .line 108
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory"

    .line 109
    .line 110
    const-string v3, "releaseAudioPolicy"

    .line 111
    .line 112
    const-string v4, "VoipUplinkAudioTrackFactory.java"

    .line 113
    .line 114
    const/16 v5, 0xac

    .line 115
    .line 116
    invoke-interface {v1, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Llpe;

    .line 121
    .line 122
    const-string v2, "VoipUplinkAudioTrackFactory.releaseAudioPolicy(): Releasing AudioPolicy..."

    .line 123
    .line 124
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v1, p0, Ldhv;->g:Lftc;

    .line 128
    .line 129
    iget-object v2, p0, Ldhv;->f:Landroid/media/audiopolicy/AudioPolicy;

    .line 130
    .line 131
    invoke-static {v2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1, v2}, Lftc;->K(Landroid/media/audiopolicy/AudioPolicy;)V

    .line 135
    .line 136
    .line 137
    const/4 v1, 0x0

    .line 138
    iput-object v1, p0, Ldhv;->f:Landroid/media/audiopolicy/AudioPolicy;

    .line 139
    .line 140
    :cond_2
    monitor-exit v0

    .line 141
    return-void

    .line 142
    :catchall_0
    move-exception p0

    .line 143
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 144
    throw p0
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
.end method
