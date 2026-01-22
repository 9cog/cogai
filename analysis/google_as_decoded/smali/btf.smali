.class public final synthetic Lbtf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbtp;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lbtf;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lbtf;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

    .line 7
    .line 8
    iput-object p2, p0, Lbtf;->b:Ljava/lang/Object;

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
.method public final a(Ljava/lang/Object;)V
    .locals 11

    .line 1
    iget v0, p0, Lbtf;->c:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    check-cast p1, Lbtz;

    .line 10
    .line 11
    iget-object v0, p0, Lbtf;->b:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object p0, p0, Lbtf;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    :try_start_0
    new-instance v1, Lbtv;

    .line 18
    .line 19
    move-object v3, v0

    .line 20
    check-cast v3, Landroid/service/attention/AttentionService$AttentionCallback;

    .line 21
    .line 22
    invoke-direct {v1, p0, v3}, Lbtv;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;Landroid/service/attention/AttentionService$AttentionCallback;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v1}, Lbtz;->f(Lbtw;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catch_0
    move-exception p0

    .line 30
    move-object v9, p0

    .line 31
    sget-object p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->a:Llph;

    .line 32
    .line 33
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    const-string v6, "onCheckAttention"

    .line 38
    .line 39
    const/16 v7, 0x78

    .line 40
    .line 41
    const-string v4, "Failed to check attention."

    .line 42
    .line 43
    const-string v5, "com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService"

    .line 44
    .line 45
    const-string v8, "AiAiAttentionService.java"

    .line 46
    .line 47
    invoke-static/range {v3 .. v9}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    check-cast v0, Landroid/service/attention/AttentionService$AttentionCallback;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroid/service/attention/AttentionService$AttentionCallback;->onFailure(I)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    check-cast v0, Landroid/service/attention/AttentionService$AttentionCallback;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/service/attention/AttentionService$AttentionCallback;->onFailure(I)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    check-cast p1, Lbtz;

    .line 63
    .line 64
    iget-object v0, p0, Lbtf;->b:Ljava/lang/Object;

    .line 65
    .line 66
    iget-object p0, p0, Lbtf;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

    .line 67
    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    :try_start_1
    new-instance v1, Lbtv;

    .line 71
    .line 72
    move-object v3, v0

    .line 73
    check-cast v3, Landroid/service/attention/AttentionService$AttentionCallback;

    .line 74
    .line 75
    invoke-direct {v1, p0, v3}, Lbtv;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;Landroid/service/attention/AttentionService$AttentionCallback;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p1, v1}, Lbtz;->e(Lbtw;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :catch_1
    move-exception p0

    .line 83
    move-object v9, p0

    .line 84
    sget-object p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->a:Llph;

    .line 85
    .line 86
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    const-string v6, "onCancelAttentionCheck"

    .line 91
    .line 92
    const/16 v7, 0x8b

    .line 93
    .line 94
    const-string v4, "Failed to cancel attention check."

    .line 95
    .line 96
    const-string v5, "com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService"

    .line 97
    .line 98
    const-string v8, "AiAiAttentionService.java"

    .line 99
    .line 100
    invoke-static/range {v3 .. v9}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    check-cast v0, Landroid/service/attention/AttentionService$AttentionCallback;

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Landroid/service/attention/AttentionService$AttentionCallback;->onFailure(I)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_2
    check-cast v0, Landroid/service/attention/AttentionService$AttentionCallback;

    .line 110
    .line 111
    const/4 p0, 0x3

    .line 112
    invoke-virtual {v0, p0}, Landroid/service/attention/AttentionService$AttentionCallback;->onFailure(I)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_3
    check-cast p1, Lbub;

    .line 117
    .line 118
    iget-object v0, p0, Lbtf;->b:Ljava/lang/Object;

    .line 119
    .line 120
    iget-object p0, p0, Lbtf;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

    .line 121
    .line 122
    const-wide/high16 v2, 0x4024000000000000L    # 10.0

    .line 123
    .line 124
    if-nez p1, :cond_4

    .line 125
    .line 126
    check-cast v0, Landroid/service/attention/AttentionService$ProximityUpdateCallback;

    .line 127
    .line 128
    invoke-virtual {v0, v2, v3}, Landroid/service/attention/AttentionService$ProximityUpdateCallback;->onProximityUpdate(D)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_4
    :try_start_2
    sget-object v4, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->a:Llph;

    .line 133
    .line 134
    invoke-virtual {v4}, Llns;->f()Lloq;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    check-cast v4, Llpe;

    .line 139
    .line 140
    const-string v5, "com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService"

    .line 141
    .line 142
    const-string v6, "onStartProximityUpdates"

    .line 143
    .line 144
    const-string v7, "AiAiAttentionService.java"

    .line 145
    .line 146
    const/16 v8, 0xab

    .line 147
    .line 148
    invoke-interface {v4, v5, v6, v8, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    check-cast v4, Llpe;

    .line 153
    .line 154
    const-string v5, "Start proximity updates."

    .line 155
    .line 156
    invoke-interface {v4, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    new-instance v4, Lbua;

    .line 160
    .line 161
    move-object v5, v0

    .line 162
    check-cast v5, Landroid/service/attention/AttentionService$ProximityUpdateCallback;

    .line 163
    .line 164
    invoke-direct {v4, p0, v5}, Lbua;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;Landroid/service/attention/AttentionService$ProximityUpdateCallback;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, Lbjo;->a()Landroid/os/Parcel;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-static {p0, v4}, Lbjq;->e(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, v1, p0}, Lbjo;->d(ILandroid/os/Parcel;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :catch_2
    move-exception p0

    .line 179
    move-object v10, p0

    .line 180
    sget-object p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->a:Llph;

    .line 181
    .line 182
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    const-string v7, "onStartProximityUpdates"

    .line 187
    .line 188
    const/16 v8, 0xae

    .line 189
    .line 190
    const-string v5, "Failed to start proximity detection."

    .line 191
    .line 192
    const-string v6, "com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService"

    .line 193
    .line 194
    const-string v9, "AiAiAttentionService.java"

    .line 195
    .line 196
    invoke-static/range {v4 .. v10}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 197
    .line 198
    .line 199
    check-cast v0, Landroid/service/attention/AttentionService$ProximityUpdateCallback;

    .line 200
    .line 201
    invoke-virtual {v0, v2, v3}, Landroid/service/attention/AttentionService$ProximityUpdateCallback;->onProximityUpdate(D)V

    .line 202
    .line 203
    .line 204
    return-void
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
