.class final Lcsr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lcsz;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcsr;->c:I

    const-string p2, "LIVE_CAPTION"

    iput-object p2, p0, Lcsr;->b:Ljava/lang/Object;

    iput-object p1, p0, Lcsr;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcsz;Lcrj;I)V
    .locals 0

    .line 2
    iput p3, p0, Lcsr;->c:I

    iput-object p2, p0, Lcsr;->a:Ljava/lang/Object;

    iput-object p1, p0, Lcsr;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    iget v0, p0, Lcsr;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcsz;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v3, "onFailure"

    .line 12
    .line 13
    const/16 v4, 0x15f

    .line 14
    .line 15
    const-string v1, "closeResources(): Exception getting SuperpacksService"

    .line 16
    .line 17
    const-string v2, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$1"

    .line 18
    .line 19
    const-string v5, "CaptionsResourceManagerImpl.java"

    .line 20
    .line 21
    move-object v6, p1

    .line 22
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v0, p0, Lcsr;->a:Ljava/lang/Object;

    .line 27
    .line 28
    iget-object p0, p0, Lcsr;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, Lcsz;

    .line 31
    .line 32
    iget-object p0, p0, Lcsz;->i:Ljava/util/Map;

    .line 33
    .line 34
    invoke-interface {p0, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    sget-object p0, Lcsz;->a:Llph;

    .line 38
    .line 39
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v3, "onFailure"

    .line 44
    .line 45
    const/16 v4, 0x1d3

    .line 46
    .line 47
    const-string v1, "removeListener(): Exception trying to remove listener"

    .line 48
    .line 49
    const-string v2, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$3"

    .line 50
    .line 51
    const-string v5, "CaptionsResourceManagerImpl.java"

    .line 52
    .line 53
    move-object v6, p1

    .line 54
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, Lcsr;->c:I

    .line 2
    .line 3
    const-string v1, "onSuccess"

    .line 4
    .line 5
    const-string v2, "CaptionsResourceManagerImpl.java"

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p1, Lcsx;

    .line 10
    .line 11
    :try_start_0
    iget-object v0, p1, Lcsx;->b:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v3, p0, Lcsr;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v3, Lcsz;

    .line 16
    .line 17
    iget-object v3, v3, Lcsz;->h:Ljava/util/Map;

    .line 18
    .line 19
    iget-object v4, p0, Lcsr;->b:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ljava/util/Set;

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Ljava/lang/String;

    .line 44
    .line 45
    iget-object v5, p0, Lcsr;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v5, Ljava/lang/String;

    .line 48
    .line 49
    invoke-interface {v0, v4, v5}, Liwa;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object v0, p0, Lcsr;->a:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lcsz;

    .line 56
    .line 57
    iget-object v0, v0, Lcsz;->h:Ljava/util/Map;

    .line 58
    .line 59
    iget-object v3, p0, Lcsr;->b:Ljava/lang/Object;

    .line 60
    .line 61
    invoke-interface {v0, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    sget-object v0, Lcsz;->a:Llph;

    .line 65
    .line 66
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Llpe;

    .line 71
    .line 72
    const-string v3, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$1"

    .line 73
    .line 74
    const/16 v4, 0x152

    .line 75
    .line 76
    invoke-interface {v0, v3, v1, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Llpe;

    .line 81
    .line 82
    const-string v1, "closeResources(): Successfully closed captions superpacks for client: %s"

    .line 83
    .line 84
    iget-object v3, p0, Lcsr;->b:Ljava/lang/Object;

    .line 85
    .line 86
    invoke-interface {v0, v1, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p0, p0, Lcsr;->a:Ljava/lang/Object;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1

    .line 90
    .line 91
    :try_start_1
    check-cast p0, Lcsz;

    .line 92
    .line 93
    iget-object p0, p0, Lcsz;->b:Landroid/content/Context;

    .line 94
    .line 95
    iget-object p1, p1, Lcsx;->a:Ljava/lang/Object;

    .line 96
    .line 97
    invoke-virtual {p0, p1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lcsz;->a:Llph;

    .line 101
    .line 102
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    check-cast p0, Llpe;

    .line 107
    .line 108
    const-string p1, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl"

    .line 109
    .line 110
    const-string v0, "unbindService"

    .line 111
    .line 112
    const/16 v1, 0x169

    .line 113
    .line 114
    invoke-interface {p0, p1, v0, v1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    check-cast p0, Llpe;

    .line 119
    .line 120
    const-string p1, "unbindService(): Successfully disconnected from service"

    .line 121
    .line 122
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :catch_0
    move-exception p0

    .line 127
    move-object v6, p0

    .line 128
    :try_start_2
    sget-object p0, Lcsz;->a:Llph;

    .line 129
    .line 130
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const-string v2, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl"

    .line 135
    .line 136
    const-string v3, "unbindService"

    .line 137
    .line 138
    const-string v5, "CaptionsResourceManagerImpl.java"

    .line 139
    .line 140
    const-string v1, "unbindService(): failed to unbind service, it is already unbound."

    .line 141
    .line 142
    const/16 v4, 0x16c

    .line 143
    .line 144
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_1

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :catch_1
    move-exception p0

    .line 149
    move-object v6, p0

    .line 150
    sget-object p0, Lcsz;->a:Llph;

    .line 151
    .line 152
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    const-string v3, "onSuccess"

    .line 157
    .line 158
    const/16 v4, 0x158

    .line 159
    .line 160
    const-string v1, "closeResources(): Remote exception closing captions superpacks"

    .line 161
    .line 162
    const-string v2, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$1"

    .line 163
    .line 164
    const-string v5, "CaptionsResourceManagerImpl.java"

    .line 165
    .line 166
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    return-void

    .line 170
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 171
    .line 172
    iget-object p1, p0, Lcsr;->a:Ljava/lang/Object;

    .line 173
    .line 174
    iget-object p0, p0, Lcsr;->b:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast p0, Lcsz;

    .line 177
    .line 178
    iget-object p0, p0, Lcsz;->i:Ljava/util/Map;

    .line 179
    .line 180
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    sget-object p0, Lcsz;->a:Llph;

    .line 184
    .line 185
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    check-cast p0, Llpe;

    .line 190
    .line 191
    const-string p1, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl$3"

    .line 192
    .line 193
    const/16 v0, 0x1cb

    .line 194
    .line 195
    invoke-interface {p0, p1, v1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    check-cast p0, Llpe;

    .line 200
    .line 201
    const-string p1, "removeListener(): Successfully removed listener"

    .line 202
    .line 203
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    return-void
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
