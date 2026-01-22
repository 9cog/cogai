.class public final synthetic Ljuc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljuo;

.field public final synthetic b:Lhqd;


# direct methods
.method public synthetic constructor <init>(Ljuo;Lhqd;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljuc;->a:Ljuo;

    .line 5
    .line 6
    iput-object p2, p0, Ljuc;->b:Lhqd;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 5

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    sget-object p1, Ljuo;->a:Llob;

    .line 4
    .line 5
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Llnz;

    .line 10
    .line 11
    const-string v0, "initializeSodaDetectionHandler"

    .line 12
    .line 13
    const/16 v1, 0x22c

    .line 14
    .line 15
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    .line 16
    .line 17
    const-string v3, "SodaSpeechRecognizer.java"

    .line 18
    .line 19
    invoke-interface {p1, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Llnz;

    .line 24
    .line 25
    const-string v0, "SodaDetectionHandler.blockingReconnect"

    .line 26
    .line 27
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Ljuc;->b:Lhqd;

    .line 31
    .line 32
    iget-boolean v0, p1, Lhqd;->e:Z

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1}, Lhqd;->b()Lnat;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_0
    invoke-virtual {p1}, Lhqd;->g()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const-string v1, "blockingReconnect"

    .line 47
    .line 48
    const-string v2, "com/google/android/libraries/assistant/soda/SodaDetectionHandler"

    .line 49
    .line 50
    const-string v3, "SodaDetectionHandler.java"

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    :try_start_0
    sget-object v0, Lhqd;->a:Llob;

    .line 55
    .line 56
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Llnz;

    .line 61
    .line 62
    const/16 v4, 0x14d

    .line 63
    .line 64
    invoke-interface {v0, v2, v1, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Llnz;

    .line 69
    .line 70
    const-string v4, "Trying to stop SODA if it is running"

    .line 71
    .line 72
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p1, Lhqd;->f:Lkzi;

    .line 76
    .line 77
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lhqi;

    .line 82
    .line 83
    invoke-interface {v0}, Lhqi;->n()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :catch_0
    move-exception v0

    .line 88
    sget-object v4, Lhqd;->a:Llob;

    .line 89
    .line 90
    invoke-virtual {v4}, Llns;->g()Lloq;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    check-cast v4, Llnz;

    .line 95
    .line 96
    invoke-interface {v4, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Llnz;

    .line 101
    .line 102
    const/16 v4, 0x150

    .line 103
    .line 104
    invoke-interface {v0, v2, v1, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Llnz;

    .line 109
    .line 110
    const-string v4, "SODA failed to stop capturing; simply deleting SODA"

    .line 111
    .line 112
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    sget-object v0, Lhqd;->a:Llob;

    .line 116
    .line 117
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Llnz;

    .line 122
    .line 123
    const/16 v4, 0x151

    .line 124
    .line 125
    invoke-interface {v0, v2, v1, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Llnz;

    .line 130
    .line 131
    const-string v4, "Deleting SODA due to failure in stopping capture."

    .line 132
    .line 133
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object v0, p1, Lhqd;->f:Lkzi;

    .line 137
    .line 138
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, Lhqi;

    .line 143
    .line 144
    invoke-interface {v0}, Lhqi;->k()V

    .line 145
    .line 146
    .line 147
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lhqd;->g()Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_3

    .line 152
    .line 153
    iget-object v0, p1, Lhqd;->f:Lkzi;

    .line 154
    .line 155
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Lhqi;

    .line 160
    .line 161
    invoke-virtual {p1}, Lhqd;->a()Lmza;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-interface {v0, v4}, Lhqi;->s(Lmza;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-nez v0, :cond_3

    .line 170
    .line 171
    iget-object v0, p1, Lhqd;->c:Lhpw;

    .line 172
    .line 173
    if-eqz v0, :cond_2

    .line 174
    .line 175
    iget-object v0, p1, Lhqd;->f:Lkzi;

    .line 176
    .line 177
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Lhqi;

    .line 182
    .line 183
    iget-object v1, p1, Lhqd;->c:Lhpw;

    .line 184
    .line 185
    invoke-interface {v0, v1}, Lhqi;->m(Lhpw;)V

    .line 186
    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_2
    sget-object v0, Lhqd;->a:Llob;

    .line 190
    .line 191
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Llnz;

    .line 196
    .line 197
    const/16 v4, 0x15c

    .line 198
    .line 199
    invoke-interface {v0, v2, v1, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    check-cast v0, Llnz;

    .line 204
    .line 205
    const-string v1, "No soda callback provided. Events will not be reported back"

    .line 206
    .line 207
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    :goto_1
    sget-object v0, Lnat;->a:Lnat;

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_3
    sget-object v0, Lhqd;->a:Llob;

    .line 214
    .line 215
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    check-cast v0, Llnz;

    .line 220
    .line 221
    const/16 v1, 0x133

    .line 222
    .line 223
    const-string v4, "blockingDisconnect"

    .line 224
    .line 225
    invoke-interface {v0, v2, v4, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    check-cast v0, Llnz;

    .line 230
    .line 231
    const-string v1, "#blockingDisconnect"

    .line 232
    .line 233
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    iget-boolean v0, p1, Lhqd;->e:Z

    .line 237
    .line 238
    if-eqz v0, :cond_4

    .line 239
    .line 240
    iget-object v0, p1, Lhqd;->g:Lhpp;

    .line 241
    .line 242
    invoke-virtual {p1}, Lhqd;->c()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    iget-object v2, p1, Lhqd;->c:Lhpw;

    .line 247
    .line 248
    invoke-virtual {v0, v1, v2}, Lhpp;->e(Ljava/lang/String;Lhpw;)V

    .line 249
    .line 250
    .line 251
    goto :goto_2

    .line 252
    :cond_4
    invoke-virtual {p1}, Lhqd;->g()Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_5

    .line 257
    .line 258
    sget-object v0, Lhqd;->a:Llob;

    .line 259
    .line 260
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    check-cast v0, Llnz;

    .line 265
    .line 266
    const/16 v1, 0x13a

    .line 267
    .line 268
    invoke-interface {v0, v2, v4, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    check-cast v0, Llnz;

    .line 273
    .line 274
    const-string v1, "Deleting SODA"

    .line 275
    .line 276
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    iget-object v0, p1, Lhqd;->f:Lkzi;

    .line 280
    .line 281
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    check-cast v0, Lhqi;

    .line 286
    .line 287
    invoke-interface {v0}, Lhqi;->k()V

    .line 288
    .line 289
    .line 290
    :cond_5
    :goto_2
    invoke-virtual {p1}, Lhqd;->b()Lnat;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    :goto_3
    sget-object v1, Lnat;->a:Lnat;

    .line 295
    .line 296
    if-eq v0, v1, :cond_6

    .line 297
    .line 298
    new-instance p0, Ljsh;

    .line 299
    .line 300
    invoke-direct {p0, v0}, Ljsh;-><init>(Lnat;)V

    .line 301
    .line 302
    .line 303
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    goto :goto_5

    .line 308
    :cond_6
    iget-object p0, p0, Ljuc;->a:Ljuo;

    .line 309
    .line 310
    iget-object p0, p0, Ljuo;->g:Lmnj;

    .line 311
    .line 312
    iget-wide v0, p0, Lmnj;->b:J

    .line 313
    .line 314
    const-wide/16 v2, -0x1

    .line 315
    .line 316
    cmp-long v0, v0, v2

    .line 317
    .line 318
    if-nez v0, :cond_7

    .line 319
    .line 320
    invoke-virtual {p1}, Lhqd;->d()V

    .line 321
    .line 322
    .line 323
    goto :goto_4

    .line 324
    :cond_7
    invoke-virtual {p1, p0}, Lhqd;->e(Lmnj;)V

    .line 325
    .line 326
    .line 327
    :goto_4
    invoke-static {p1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    :goto_5
    return-object p0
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
