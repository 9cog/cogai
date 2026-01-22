.class final Ljtn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljtg;
.implements Ljur;


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final c:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;

.field public e:J

.field final synthetic f:Ljto;


# direct methods
.method public constructor <init>(Ljto;)V
    .locals 1

    .line 1
    iput-object p1, p0, Ljtn;->f:Ljto;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Ljtn;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ljtn;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Ljtn;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 27
    .line 28
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Ljtn;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    .line 35
    return-void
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
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    sget-object v0, Ljto;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const/16 v1, 0x91

    .line 10
    .line 11
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener"

    .line 12
    .line 13
    const-string v3, "onMicrophoneCloseRequested"

    .line 14
    .line 15
    const-string v4, "RecognitionClient.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    const-string v1, "#onMicrophoneCloseRequested"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Ljvm;->a:Llob;

    .line 29
    .line 30
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Llnz;

    .line 35
    .line 36
    const-string v1, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$1"

    .line 37
    .line 38
    const/16 v2, 0xd3

    .line 39
    .line 40
    const-string v4, "RecognitionServiceImpl.java"

    .line 41
    .line 42
    invoke-interface {v0, v1, v3, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Llnz;

    .line 47
    .line 48
    const-string v1, "RecognitionService#onMicrophoneCloseRequested"

    .line 49
    .line 50
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, Ljve;

    .line 54
    .line 55
    const/4 v1, 0x2

    .line 56
    invoke-direct {v0, v1}, Ljve;-><init>(I)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Ljtn;->f:Ljto;

    .line 60
    .line 61
    iget-object p0, p0, Ljto;->d:Ljtg;

    .line 62
    .line 63
    check-cast p0, Ljvf;

    .line 64
    .line 65
    iget-object p0, p0, Ljvf;->b:Ljvm;

    .line 66
    .line 67
    iget-object p0, p0, Ljvm;->f:Lj$/util/Optional;

    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 70
    .line 71
    .line 72
    return-void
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
.end method

.method public final b()V
    .locals 4

    .line 1
    sget-object p0, Ljto;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llnz;

    .line 8
    .line 9
    const-string v0, "onMicrophoneClosed"

    .line 10
    .line 11
    const/16 v1, 0x97

    .line 12
    .line 13
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener"

    .line 14
    .line 15
    const-string v3, "RecognitionClient.java"

    .line 16
    .line 17
    invoke-interface {p0, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llnz;

    .line 22
    .line 23
    const-string v0, "#onMicrophoneClosed"

    .line 24
    .line 25
    invoke-interface {p0, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final c()V
    .locals 6

    .line 1
    sget-object v0, Ljto;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const/16 v1, 0x6c

    .line 10
    .line 11
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener"

    .line 12
    .line 13
    const-string v3, "onMicrophoneOpened"

    .line 14
    .line 15
    const-string v4, "RecognitionClient.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    const-string v1, "#onMicrophoneOpened"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    iput-wide v0, p0, Ljtn;->e:J

    .line 33
    .line 34
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljto;->c()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 43
    .line 44
    iget-object v0, v0, Ljto;->h:Licq;

    .line 45
    .line 46
    iget-object v1, v0, Licq;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_0

    .line 55
    .line 56
    iget-object v0, v0, Licq;->a:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Ljsb;

    .line 59
    .line 60
    const v1, 0x7f120018

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljsb;->a(I)V

    .line 64
    .line 65
    .line 66
    :cond_0
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 67
    .line 68
    sget-object v1, Ljvm;->a:Llob;

    .line 69
    .line 70
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Llnz;

    .line 75
    .line 76
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$1"

    .line 77
    .line 78
    const/16 v4, 0xc6

    .line 79
    .line 80
    const-string v5, "RecognitionServiceImpl.java"

    .line 81
    .line 82
    invoke-interface {v1, v2, v3, v4, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Llnz;

    .line 87
    .line 88
    const-string v2, "RecognitionService#onMicrophoneOpened"

    .line 89
    .line 90
    invoke-interface {v1, v2}, Llnz;->s(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v1, Landroid/os/Bundle;

    .line 94
    .line 95
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 96
    .line 97
    .line 98
    iget-object v0, v0, Ljto;->d:Ljtg;

    .line 99
    .line 100
    new-instance v2, Ljvs;

    .line 101
    .line 102
    check-cast v0, Ljvf;

    .line 103
    .line 104
    iget-object v3, v0, Ljvf;->c:Lkbj;

    .line 105
    .line 106
    iget-object v3, v3, Lkbj;->a:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v3, Landroid/speech/RecognitionService$Callback;

    .line 109
    .line 110
    const/4 v4, 0x2

    .line 111
    invoke-direct {v2, v3, v1, v4}, Ljvs;-><init>(Landroid/speech/RecognitionService$Callback;Landroid/os/Bundle;I)V

    .line 112
    .line 113
    .line 114
    invoke-static {v2}, Lkbj;->c(Ljvu;)V

    .line 115
    .line 116
    .line 117
    new-instance v1, Ljve;

    .line 118
    .line 119
    const/4 v2, 0x0

    .line 120
    invoke-direct {v1, v2}, Ljve;-><init>(I)V

    .line 121
    .line 122
    .line 123
    iget-object v0, v0, Ljvf;->b:Ljvm;

    .line 124
    .line 125
    iget-object v0, v0, Ljvm;->f:Lj$/util/Optional;

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 131
    .line 132
    iget-object v1, v0, Ljto;->c:Ljut;

    .line 133
    .line 134
    iget v1, v1, Ljut;->f:I

    .line 135
    .line 136
    if-lez v1, :cond_1

    .line 137
    .line 138
    iget-object v0, v0, Ljto;->b:Lmar;

    .line 139
    .line 140
    new-instance v1, Ljtl;

    .line 141
    .line 142
    invoke-direct {v1, p0}, Ljtl;-><init>(Ljtn;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v1}, Lkwy;->d(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iget-object v2, p0, Ljtn;->f:Ljto;

    .line 150
    .line 151
    iget-object v2, v2, Ljto;->c:Ljut;

    .line 152
    .line 153
    iget v2, v2, Ljut;->f:I

    .line 154
    .line 155
    int-to-long v2, v2

    .line 156
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 157
    .line 158
    invoke-interface {v0, v1, v2, v3, v4}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 159
    .line 160
    .line 161
    :cond_1
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 162
    .line 163
    iget-object v0, v0, Ljto;->c:Ljut;

    .line 164
    .line 165
    iget v0, v0, Ljut;->g:I

    .line 166
    .line 167
    if-lez v0, :cond_2

    .line 168
    .line 169
    invoke-virtual {p0, v0}, Ljtn;->f(I)V

    .line 170
    .line 171
    .line 172
    :cond_2
    return-void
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
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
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

.method public final d(I)V
    .locals 5

    .line 1
    sget-object v0, Ljto;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    invoke-interface {v0, v1, v2}, Llnz;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Llnz;

    .line 17
    .line 18
    const-string v1, "onSoundLevelChanged"

    .line 19
    .line 20
    const/16 v2, 0x9d

    .line 21
    .line 22
    const-string v3, "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener"

    .line 23
    .line 24
    const-string v4, "RecognitionClient.java"

    .line 25
    .line 26
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Llnz;

    .line 31
    .line 32
    const-string v1, "#onSoundLevelChanged %d"

    .line 33
    .line 34
    invoke-interface {v0, v1, p1}, Llnz;->t(Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Ljtn;->f:Ljto;

    .line 38
    .line 39
    iget-object p0, p0, Ljto;->d:Ljtg;

    .line 40
    .line 41
    check-cast p0, Ljvf;

    .line 42
    .line 43
    iget v0, p0, Ljvf;->a:I

    .line 44
    .line 45
    if-eq p1, v0, :cond_0

    .line 46
    .line 47
    iput p1, p0, Ljvf;->a:I

    .line 48
    .line 49
    iget-object p0, p0, Ljvf;->c:Lkbj;

    .line 50
    .line 51
    int-to-float p1, p1

    .line 52
    const/high16 v0, 0x42c80000    # 100.0f

    .line 53
    .line 54
    div-float/2addr p1, v0

    .line 55
    const/high16 v0, 0x41400000    # 12.0f

    .line 56
    .line 57
    mul-float/2addr p1, v0

    .line 58
    new-instance v0, Ljvq;

    .line 59
    .line 60
    iget-object p0, p0, Lkbj;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Landroid/speech/RecognitionService$Callback;

    .line 63
    .line 64
    const/high16 v1, -0x40000000    # -2.0f

    .line 65
    .line 66
    add-float/2addr p1, v1

    .line 67
    invoke-direct {v0, p0, p1}, Ljvq;-><init>(Landroid/speech/RecognitionService$Callback;F)V

    .line 68
    .line 69
    .line 70
    invoke-static {v0}, Lkbj;->c(Ljvu;)V

    .line 71
    .line 72
    .line 73
    :cond_0
    return-void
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
.end method

.method public final e(Ljsk;)V
    .locals 10

    .line 1
    sget-object v0, Ljto;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const/16 v1, 0xd5

    .line 10
    .line 11
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener"

    .line 12
    .line 13
    const-string v3, "onError"

    .line 14
    .line 15
    const-string v4, "RecognitionClient.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    iget-object v1, p1, Ljsk;->b:Ljsd;

    .line 24
    .line 25
    iget v5, v1, Ljsd;->b:I

    .line 26
    .line 27
    invoke-static {v5}, Lhgz;->a(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    const/4 v7, 0x0

    .line 32
    if-eqz v5, :cond_a

    .line 33
    .line 34
    iget v1, v1, Ljsd;->a:I

    .line 35
    .line 36
    const-string v5, "agsa_transcription_"

    .line 37
    .line 38
    invoke-virtual {v5, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const-string v6, "#onError space %s code %d!"

    .line 43
    .line 44
    invoke-interface {v0, v6, v5, v1}, Llnz;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Ljtn;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    const/4 v5, 0x1

    .line 51
    invoke-virtual {v0, v1, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    sget-object p0, Ljto;->a:Llob;

    .line 58
    .line 59
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Llnz;

    .line 64
    .line 65
    const/16 p1, 0xda

    .line 66
    .line 67
    invoke-interface {p0, v2, v3, p1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Llnz;

    .line 72
    .line 73
    const-string p1, "#onError already finished - ignoring"

    .line 74
    .line 75
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_0
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 80
    .line 81
    iget-object v0, v0, Ljto;->f:Ljuu;

    .line 82
    .line 83
    invoke-interface {v0}, Ljuu;->d()V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 87
    .line 88
    invoke-virtual {v0}, Ljto;->c()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    const/4 v2, 0x2

    .line 93
    if-eqz v0, :cond_3

    .line 94
    .line 95
    iget-object v0, p1, Ljsk;->b:Ljsd;

    .line 96
    .line 97
    iget v0, v0, Ljsd;->b:I

    .line 98
    .line 99
    if-eqz v0, :cond_2

    .line 100
    .line 101
    if-ne v0, v2, :cond_1

    .line 102
    .line 103
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 104
    .line 105
    iget-object v0, v0, Ljto;->h:Licq;

    .line 106
    .line 107
    iget-object v4, v0, Licq;->b:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v4, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 110
    .line 111
    invoke-virtual {v4, v1, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_3

    .line 116
    .line 117
    iget-object v0, v0, Licq;->a:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Ljsb;

    .line 120
    .line 121
    const v1, 0x7f120017

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v1}, Ljsb;->a(I)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_1
    iget-object v0, p0, Ljtn;->f:Ljto;

    .line 129
    .line 130
    iget-object v0, v0, Ljto;->h:Licq;

    .line 131
    .line 132
    iget-object v4, v0, Licq;->b:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v4, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 135
    .line 136
    invoke-virtual {v4, v1, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_3

    .line 141
    .line 142
    iget-object v0, v0, Licq;->a:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v0, Ljsb;

    .line 145
    .line 146
    const v1, 0x7f12000c

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljsb;->a(I)V

    .line 150
    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_2
    throw v7

    .line 154
    :cond_3
    :goto_0
    iget-object p0, p0, Ljtn;->f:Ljto;

    .line 155
    .line 156
    iget-object p1, p1, Ljsk;->b:Ljsd;

    .line 157
    .line 158
    iget v0, p1, Ljsd;->b:I

    .line 159
    .line 160
    iget p1, p1, Ljsd;->a:I

    .line 161
    .line 162
    sget-object v1, Ljvm;->a:Llob;

    .line 163
    .line 164
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    check-cast v1, Llnz;

    .line 169
    .line 170
    const/16 v4, 0xfe

    .line 171
    .line 172
    const-string v6, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2"

    .line 173
    .line 174
    const-string v8, "RecognitionServiceImpl.java"

    .line 175
    .line 176
    invoke-interface {v1, v6, v3, v4, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    check-cast v1, Llnz;

    .line 181
    .line 182
    invoke-static {v0}, Lhgz;->a(I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    if-eqz v0, :cond_9

    .line 187
    .line 188
    iget-object p0, p0, Ljto;->e:Ljur;

    .line 189
    .line 190
    const-string v7, "Speech recognition error type %s with error code %d"

    .line 191
    .line 192
    invoke-interface {v1, v7, v4, p1}, Llnz;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 193
    .line 194
    .line 195
    add-int/lit8 v1, v0, -0x1

    .line 196
    .line 197
    const/16 v4, 0xd

    .line 198
    .line 199
    const/4 v7, 0x3

    .line 200
    const/4 v9, 0x5

    .line 201
    packed-switch v1, :pswitch_data_0

    .line 202
    .line 203
    .line 204
    const/16 v1, 0xc

    .line 205
    .line 206
    if-eq p1, v1, :cond_7

    .line 207
    .line 208
    if-eq p1, v4, :cond_7

    .line 209
    .line 210
    sget-object v1, Ljvm;->a:Llob;

    .line 211
    .line 212
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    check-cast v1, Llnz;

    .line 217
    .line 218
    const/16 v4, 0x134

    .line 219
    .line 220
    invoke-interface {v1, v6, v3, v4, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    check-cast v1, Llnz;

    .line 225
    .line 226
    const-string v3, "Invalid error code for LANGUAGE_PACK_ERROR: %d"

    .line 227
    .line 228
    invoke-interface {v1, v3, p1}, Llnz;->t(Ljava/lang/String;I)V

    .line 229
    .line 230
    .line 231
    goto :goto_1

    .line 232
    :pswitch_0
    move-object v1, p0

    .line 233
    check-cast v1, Ljvl;

    .line 234
    .line 235
    iget-object v1, v1, Ljvl;->b:Ljut;

    .line 236
    .line 237
    iget-boolean v1, v1, Ljut;->e:Z

    .line 238
    .line 239
    if-eqz v1, :cond_5

    .line 240
    .line 241
    const/16 v1, 0x8

    .line 242
    .line 243
    if-eq p1, v2, :cond_4

    .line 244
    .line 245
    if-ne p1, v4, :cond_6

    .line 246
    .line 247
    :cond_4
    move p1, v1

    .line 248
    goto :goto_2

    .line 249
    :pswitch_1
    const/4 p1, 0x7

    .line 250
    goto :goto_2

    .line 251
    :cond_5
    :pswitch_2
    move p1, v2

    .line 252
    goto :goto_2

    .line 253
    :pswitch_3
    move-object p1, p0

    .line 254
    check-cast p1, Ljvl;

    .line 255
    .line 256
    iget-object p1, p1, Ljvl;->b:Ljut;

    .line 257
    .line 258
    iget-boolean p1, p1, Ljut;->e:Z

    .line 259
    .line 260
    if-eqz p1, :cond_5

    .line 261
    .line 262
    goto :goto_1

    .line 263
    :pswitch_4
    move p1, v7

    .line 264
    goto :goto_2

    .line 265
    :cond_6
    :goto_1
    :pswitch_5
    move p1, v9

    .line 266
    :cond_7
    :goto_2
    if-ne v0, v2, :cond_8

    .line 267
    .line 268
    check-cast p0, Ljvl;

    .line 269
    .line 270
    iget-object v0, p0, Ljvl;->d:Lkbj;

    .line 271
    .line 272
    invoke-virtual {v0, p1}, Lkbj;->a(I)V

    .line 273
    .line 274
    .line 275
    iget-object v0, p0, Ljvl;->c:Ljvm;

    .line 276
    .line 277
    iget-object v1, p0, Ljvl;->d:Lkbj;

    .line 278
    .line 279
    iget-object v0, v0, Ljvm;->d:Lj$/util/concurrent/ConcurrentHashMap;

    .line 280
    .line 281
    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    iget-object v0, p0, Ljvl;->c:Ljvm;

    .line 285
    .line 286
    iget-object p0, p0, Ljvl;->a:Ljava/lang/String;

    .line 287
    .line 288
    new-instance v1, Ljvk;

    .line 289
    .line 290
    invoke-direct {v1, p0, p1, v5}, Ljvk;-><init>(Ljava/lang/String;II)V

    .line 291
    .line 292
    .line 293
    iget-object p0, v0, Ljvm;->f:Lj$/util/Optional;

    .line 294
    .line 295
    invoke-virtual {p0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 296
    .line 297
    .line 298
    return-void

    .line 299
    :cond_8
    check-cast p0, Ljvl;

    .line 300
    .line 301
    iget-object v0, p0, Ljvl;->c:Ljvm;

    .line 302
    .line 303
    iget-object v1, p0, Ljvl;->d:Lkbj;

    .line 304
    .line 305
    iget-object v2, p0, Ljvl;->a:Ljava/lang/String;

    .line 306
    .line 307
    new-instance v3, Ljvh;

    .line 308
    .line 309
    invoke-direct {v3, p0, v1, p1, v2}, Ljvh;-><init>(Ljvl;Lkbj;ILjava/lang/String;)V

    .line 310
    .line 311
    .line 312
    new-instance p0, Ljuy;

    .line 313
    .line 314
    iget-object p1, v0, Ljvm;->c:Ljuz;

    .line 315
    .line 316
    invoke-direct {p0, p1, v3, v5}, Ljuy;-><init>(Ljuz;Ljava/lang/Runnable;I)V

    .line 317
    .line 318
    .line 319
    invoke-static {p0}, Lkwy;->d(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    iget-object p1, p1, Ljuz;->a:Lmar;

    .line 324
    .line 325
    invoke-interface {p1, p0}, Lmar;->a(Ljava/lang/Runnable;)Lman;

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :cond_9
    throw v7

    .line 330
    :cond_a
    throw v7

    .line 331
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_5
        :pswitch_1
        :pswitch_4
        :pswitch_5
        :pswitch_5
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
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

.method public final f(I)V
    .locals 1

    .line 1
    new-instance v0, Ljtk;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ljtk;-><init>(Ljtn;I)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ljtn;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lj$/util/concurrent/atomic/DesugarAtomicReference;->getAndUpdate(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/function/UnaryOperator;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lmap;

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
