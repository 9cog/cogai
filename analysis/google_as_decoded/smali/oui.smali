.class public final Loui;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Losn;

.field public final b:Loum;

.field public c:Lout;

.field public d:Louu;

.field public e:I

.field public f:I

.field public g:I

.field public h:Lotv;

.field private final i:Lour;


# direct methods
.method public constructor <init>(Lour;Losn;Loum;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loui;->i:Lour;

    .line 5
    .line 6
    iput-object p2, p0, Loui;->a:Losn;

    .line 7
    .line 8
    iput-object p3, p0, Loui;->b:Loum;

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
.method public final a(Lotm;Lovb;)Louz;
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    :try_start_0
    iget v4, v3, Lovb;->c:I

    .line 8
    .line 9
    iget v5, v3, Lovb;->d:I

    .line 10
    .line 11
    iget v6, v3, Lovb;->e:I

    .line 12
    .line 13
    iget-boolean v7, v2, Lotm;->f:Z

    .line 14
    .line 15
    iget-object v8, v3, Lovb;->b:Lotp;

    .line 16
    .line 17
    iget-object v8, v8, Lotp;->b:Ljava/lang/String;

    .line 18
    .line 19
    const-string v9, "GET"

    .line 20
    .line 21
    invoke-static {v8, v9}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v8

    .line 25
    :goto_0
    iget-object v9, v1, Loui;->b:Loum;

    .line 26
    .line 27
    iget-boolean v9, v9, Loum;->l:Z

    .line 28
    .line 29
    if-nez v9, :cond_51

    .line 30
    .line 31
    iget-object v9, v1, Loui;->b:Loum;

    .line 32
    .line 33
    iget-object v9, v9, Loum;->h:Loup;

    .line 34
    .line 35
    const/4 v10, 0x0

    .line 36
    if-eqz v9, :cond_4

    .line 37
    .line 38
    monitor-enter v9
    :try_end_0
    .catch Lous; {:try_start_0 .. :try_end_0} :catch_d
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_c

    .line 39
    :try_start_1
    iget-boolean v11, v9, Loup;->i:Z

    .line 40
    .line 41
    if-nez v11, :cond_1

    .line 42
    .line 43
    iget-object v11, v9, Loup;->a:Lotv;

    .line 44
    .line 45
    iget-object v11, v11, Lotv;->a:Losn;

    .line 46
    .line 47
    iget-object v11, v11, Losn;->i:Lotj;

    .line 48
    .line 49
    invoke-virtual {v1, v11}, Loui;->c(Lotj;)Z

    .line 50
    .line 51
    .line 52
    move-result v11

    .line 53
    if-nez v11, :cond_0

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    move-object v11, v10

    .line 57
    goto :goto_2

    .line 58
    :cond_1
    :goto_1
    iget-object v11, v1, Loui;->b:Loum;

    .line 59
    .line 60
    invoke-virtual {v11}, Loum;->c()Ljava/net/Socket;

    .line 61
    .line 62
    .line 63
    move-result-object v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    :goto_2
    :try_start_2
    monitor-exit v9

    .line 65
    iget-object v12, v1, Loui;->b:Loum;

    .line 66
    .line 67
    iget-object v12, v12, Loum;->h:Loup;

    .line 68
    .line 69
    if-eqz v12, :cond_3

    .line 70
    .line 71
    if-nez v11, :cond_2

    .line 72
    .line 73
    :goto_3
    move/from16 v20, v4

    .line 74
    .line 75
    move/from16 v21, v5

    .line 76
    .line 77
    move/from16 v22, v6

    .line 78
    .line 79
    move/from16 v16, v7

    .line 80
    .line 81
    :goto_4
    move/from16 v23, v8

    .line 82
    .line 83
    goto/16 :goto_29

    .line 84
    .line 85
    :cond_2
    const-string v2, "Check failed."

    .line 86
    .line 87
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 88
    .line 89
    invoke-direct {v3, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v3

    .line 93
    :cond_3
    if-eqz v11, :cond_4

    .line 94
    .line 95
    invoke-static {v11}, Loty;->r(Ljava/net/Socket;)V

    .line 96
    .line 97
    .line 98
    goto :goto_5

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    move-object v2, v0

    .line 101
    monitor-exit v9

    .line 102
    throw v2

    .line 103
    :cond_4
    :goto_5
    const/4 v9, 0x0

    .line 104
    iput v9, v1, Loui;->e:I

    .line 105
    .line 106
    iput v9, v1, Loui;->f:I

    .line 107
    .line 108
    iput v9, v1, Loui;->g:I

    .line 109
    .line 110
    iget-object v11, v1, Loui;->i:Lour;

    .line 111
    .line 112
    iget-object v12, v1, Loui;->a:Losn;

    .line 113
    .line 114
    iget-object v13, v1, Loui;->b:Loum;

    .line 115
    .line 116
    invoke-virtual {v11, v12, v13, v10, v9}, Lour;->a(Losn;Loum;Ljava/util/List;Z)Z

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    if-eqz v11, :cond_5

    .line 121
    .line 122
    iget-object v9, v1, Loui;->b:Loum;

    .line 123
    .line 124
    iget-object v9, v9, Loum;->h:Loup;

    .line 125
    .line 126
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-static {v9}, Lotd;->c(Loup;)V

    .line 130
    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_5
    iget-object v11, v1, Loui;->h:Lotv;

    .line 134
    .line 135
    if-eqz v11, :cond_6

    .line 136
    .line 137
    iput-object v10, v1, Loui;->h:Lotv;

    .line 138
    .line 139
    :goto_6
    move/from16 v16, v7

    .line 140
    .line 141
    move-object v9, v10

    .line 142
    goto/16 :goto_10

    .line 143
    .line 144
    :cond_6
    iget-object v11, v1, Loui;->c:Lout;

    .line 145
    .line 146
    if-eqz v11, :cond_7

    .line 147
    .line 148
    invoke-virtual {v11}, Lout;->b()Z

    .line 149
    .line 150
    .line 151
    move-result v11

    .line 152
    if-eqz v11, :cond_7

    .line 153
    .line 154
    iget-object v11, v1, Loui;->c:Lout;

    .line 155
    .line 156
    invoke-static {v11}, Logo;->b(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v11}, Lout;->a()Lotv;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    goto :goto_6

    .line 164
    :cond_7
    iget-object v11, v1, Loui;->d:Louu;

    .line 165
    .line 166
    if-nez v11, :cond_8

    .line 167
    .line 168
    new-instance v11, Louu;

    .line 169
    .line 170
    iget-object v12, v1, Loui;->a:Losn;

    .line 171
    .line 172
    iget-object v13, v1, Loui;->b:Loum;

    .line 173
    .line 174
    iget-object v13, v13, Loum;->a:Lotm;

    .line 175
    .line 176
    iget-object v13, v13, Lotm;->z:Lftc;

    .line 177
    .line 178
    invoke-direct {v11, v12, v13}, Louu;-><init>(Losn;Lftc;)V

    .line 179
    .line 180
    .line 181
    iput-object v11, v1, Loui;->d:Louu;

    .line 182
    .line 183
    :cond_8
    invoke-virtual {v11}, Louu;->a()Z

    .line 184
    .line 185
    .line 186
    move-result v12

    .line 187
    if-eqz v12, :cond_50

    .line 188
    .line 189
    new-instance v12, Ljava/util/ArrayList;

    .line 190
    .line 191
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 192
    .line 193
    .line 194
    :goto_7
    invoke-virtual {v11}, Louu;->b()Z

    .line 195
    .line 196
    .line 197
    move-result v13

    .line 198
    if-eqz v13, :cond_16

    .line 199
    .line 200
    invoke-virtual {v11}, Louu;->b()Z

    .line 201
    .line 202
    .line 203
    move-result v13

    .line 204
    if-eqz v13, :cond_15

    .line 205
    .line 206
    iget-object v13, v11, Louu;->b:Ljava/util/List;

    .line 207
    .line 208
    iget v14, v11, Louu;->c:I

    .line 209
    .line 210
    add-int/lit8 v15, v14, 0x1

    .line 211
    .line 212
    iput v15, v11, Louu;->c:I

    .line 213
    .line 214
    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v13

    .line 218
    check-cast v13, Ljava/net/Proxy;

    .line 219
    .line 220
    new-instance v14, Ljava/util/ArrayList;

    .line 221
    .line 222
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 223
    .line 224
    .line 225
    iput-object v14, v11, Louu;->d:Ljava/util/List;

    .line 226
    .line 227
    invoke-virtual {v13}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 228
    .line 229
    .line 230
    move-result-object v15

    .line 231
    sget-object v10, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 232
    .line 233
    if-eq v15, v10, :cond_c

    .line 234
    .line 235
    invoke-virtual {v13}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    sget-object v15, Ljava/net/Proxy$Type;->SOCKS:Ljava/net/Proxy$Type;

    .line 240
    .line 241
    if-ne v10, v15, :cond_9

    .line 242
    .line 243
    goto :goto_9

    .line 244
    :cond_9
    invoke-virtual {v13}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 245
    .line 246
    .line 247
    move-result-object v10

    .line 248
    instance-of v15, v10, Ljava/net/InetSocketAddress;

    .line 249
    .line 250
    if-eqz v15, :cond_b

    .line 251
    .line 252
    check-cast v10, Ljava/net/InetSocketAddress;

    .line 253
    .line 254
    const-string v15, "<this>"

    .line 255
    .line 256
    invoke-static {v10, v15}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v10}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 260
    .line 261
    .line 262
    move-result-object v15

    .line 263
    if-nez v15, :cond_a

    .line 264
    .line 265
    invoke-virtual {v10}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v15

    .line 269
    const-string v9, "getHostName(...)"

    .line 270
    .line 271
    invoke-static {v15, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    goto :goto_8

    .line 275
    :cond_a
    invoke-virtual {v15}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v15

    .line 279
    const-string v9, "getHostAddress(...)"

    .line 280
    .line 281
    invoke-static {v15, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    :goto_8
    invoke-virtual {v10}, Ljava/net/InetSocketAddress;->getPort()I

    .line 285
    .line 286
    .line 287
    move-result v9

    .line 288
    goto :goto_a

    .line 289
    :cond_b
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    const-string v3, "Proxy.address() is not an InetSocketAddress: "

    .line 294
    .line 295
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 307
    .line 308
    invoke-direct {v3, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw v3

    .line 312
    :cond_c
    :goto_9
    iget-object v9, v11, Louu;->a:Losn;

    .line 313
    .line 314
    iget-object v9, v9, Losn;->i:Lotj;

    .line 315
    .line 316
    iget-object v15, v9, Lotj;->c:Ljava/lang/String;

    .line 317
    .line 318
    iget v9, v9, Lotj;->d:I

    .line 319
    .line 320
    :goto_a
    if-lez v9, :cond_14

    .line 321
    .line 322
    const/high16 v10, 0x10000

    .line 323
    .line 324
    if-ge v9, v10, :cond_14

    .line 325
    .line 326
    invoke-virtual {v13}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    move/from16 v16, v7

    .line 331
    .line 332
    sget-object v7, Ljava/net/Proxy$Type;->SOCKS:Ljava/net/Proxy$Type;

    .line 333
    .line 334
    if-ne v10, v7, :cond_d

    .line 335
    .line 336
    invoke-static {v15, v9}, Ljava/net/InetSocketAddress;->createUnresolved(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    .line 337
    .line 338
    .line 339
    move-result-object v7

    .line 340
    invoke-interface {v14, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    goto :goto_d

    .line 344
    :cond_d
    invoke-static {v15}, Loty;->s(Ljava/lang/String;)Z

    .line 345
    .line 346
    .line 347
    move-result v7

    .line 348
    if-eqz v7, :cond_e

    .line 349
    .line 350
    invoke-static {v15}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 351
    .line 352
    .line 353
    move-result-object v7

    .line 354
    invoke-static {v7}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    goto :goto_b

    .line 359
    :cond_e
    const-string v7, "domainName"

    .line 360
    .line 361
    invoke-static {v15, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    const-string v7, "hostname"

    .line 365
    .line 366
    invoke-static {v15, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catch Lous; {:try_start_2 .. :try_end_2} :catch_d
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_c

    .line 367
    .line 368
    .line 369
    :try_start_3
    invoke-static {v15}, Ljava/net/InetAddress;->getAllByName(Ljava/lang/String;)[Ljava/net/InetAddress;

    .line 370
    .line 371
    .line 372
    move-result-object v7

    .line 373
    const-string v10, "getAllByName(...)"

    .line 374
    .line 375
    invoke-static {v7, v10}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-static {v7}, Lobr;->aU([Ljava/lang/Object;)Ljava/util/List;

    .line 379
    .line 380
    .line 381
    move-result-object v7
    :try_end_3
    .catch Ljava/lang/NullPointerException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Lous; {:try_start_3 .. :try_end_3} :catch_d
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_c

    .line 382
    :try_start_4
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 383
    .line 384
    .line 385
    move-result v10

    .line 386
    if-nez v10, :cond_13

    .line 387
    .line 388
    const-string v10, "domainName"

    .line 389
    .line 390
    invoke-static {v15, v10}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    const-string v10, "inetAddressList"

    .line 394
    .line 395
    invoke-static {v7, v10}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    :goto_b
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 399
    .line 400
    .line 401
    move-result-object v7

    .line 402
    :goto_c
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 403
    .line 404
    .line 405
    move-result v10

    .line 406
    if-eqz v10, :cond_f

    .line 407
    .line 408
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v10

    .line 412
    check-cast v10, Ljava/net/InetAddress;

    .line 413
    .line 414
    new-instance v15, Ljava/net/InetSocketAddress;

    .line 415
    .line 416
    invoke-direct {v15, v10, v9}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 417
    .line 418
    .line 419
    invoke-interface {v14, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    goto :goto_c

    .line 423
    :cond_f
    :goto_d
    iget-object v7, v11, Louu;->d:Ljava/util/List;

    .line 424
    .line 425
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 426
    .line 427
    .line 428
    move-result-object v7

    .line 429
    :goto_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 430
    .line 431
    .line 432
    move-result v9

    .line 433
    if-eqz v9, :cond_11

    .line 434
    .line 435
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v9

    .line 439
    check-cast v9, Ljava/net/InetSocketAddress;

    .line 440
    .line 441
    new-instance v10, Lotv;

    .line 442
    .line 443
    iget-object v14, v11, Louu;->a:Losn;

    .line 444
    .line 445
    invoke-direct {v10, v14, v13, v9}, Lotv;-><init>(Losn;Ljava/net/Proxy;Ljava/net/InetSocketAddress;)V

    .line 446
    .line 447
    .line 448
    iget-object v9, v11, Louu;->f:Lftc;

    .line 449
    .line 450
    invoke-virtual {v9, v10}, Lftc;->Q(Lotv;)Z

    .line 451
    .line 452
    .line 453
    move-result v9

    .line 454
    if-eqz v9, :cond_10

    .line 455
    .line 456
    iget-object v9, v11, Louu;->e:Ljava/util/List;

    .line 457
    .line 458
    invoke-interface {v9, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    goto :goto_e

    .line 462
    :cond_10
    invoke-interface {v12, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    goto :goto_e

    .line 466
    :cond_11
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 467
    .line 468
    .line 469
    move-result v7

    .line 470
    if-nez v7, :cond_12

    .line 471
    .line 472
    goto/16 :goto_f

    .line 473
    .line 474
    :cond_12
    move/from16 v7, v16

    .line 475
    .line 476
    const/4 v9, 0x0

    .line 477
    const/4 v10, 0x0

    .line 478
    goto/16 :goto_7

    .line 479
    .line 480
    :cond_13
    new-instance v2, Ljava/net/UnknownHostException;

    .line 481
    .line 482
    iget-object v3, v11, Louu;->a:Losn;

    .line 483
    .line 484
    iget-object v3, v3, Losn;->a:Lotc;

    .line 485
    .line 486
    new-instance v4, Ljava/lang/StringBuilder;

    .line 487
    .line 488
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 492
    .line 493
    .line 494
    const-string v3, " returned no addresses for "

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    invoke-direct {v2, v3}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    throw v2

    .line 510
    :catch_0
    move-exception v0

    .line 511
    move-object v2, v0

    .line 512
    invoke-static {v15}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    const-string v4, "Broken system behaviour for dns lookup of "

    .line 517
    .line 518
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v3

    .line 522
    new-instance v4, Ljava/net/UnknownHostException;

    .line 523
    .line 524
    invoke-direct {v4, v3}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v4, v2}, Ljava/net/UnknownHostException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 528
    .line 529
    .line 530
    throw v4

    .line 531
    :cond_14
    new-instance v2, Ljava/net/SocketException;

    .line 532
    .line 533
    new-instance v3, Ljava/lang/StringBuilder;

    .line 534
    .line 535
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 536
    .line 537
    .line 538
    const-string v4, "No route to "

    .line 539
    .line 540
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 541
    .line 542
    .line 543
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 544
    .line 545
    .line 546
    const-string v4, ":"

    .line 547
    .line 548
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    .line 551
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    const-string v4, "; port is out of range"

    .line 555
    .line 556
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v3

    .line 563
    invoke-direct {v2, v3}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 564
    .line 565
    .line 566
    throw v2

    .line 567
    :cond_15
    new-instance v2, Ljava/net/SocketException;

    .line 568
    .line 569
    iget-object v3, v11, Louu;->a:Losn;

    .line 570
    .line 571
    iget-object v3, v3, Losn;->i:Lotj;

    .line 572
    .line 573
    iget-object v3, v3, Lotj;->c:Ljava/lang/String;

    .line 574
    .line 575
    iget-object v4, v11, Louu;->b:Ljava/util/List;

    .line 576
    .line 577
    new-instance v5, Ljava/lang/StringBuilder;

    .line 578
    .line 579
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 580
    .line 581
    .line 582
    const-string v6, "No route to "

    .line 583
    .line 584
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    const-string v3, "; exhausted proxy configurations: "

    .line 591
    .line 592
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 596
    .line 597
    .line 598
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v3

    .line 602
    invoke-direct {v2, v3}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 603
    .line 604
    .line 605
    throw v2

    .line 606
    :cond_16
    move/from16 v16, v7

    .line 607
    .line 608
    :goto_f
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 609
    .line 610
    .line 611
    move-result v7

    .line 612
    if-eqz v7, :cond_17

    .line 613
    .line 614
    iget-object v7, v11, Louu;->e:Ljava/util/List;

    .line 615
    .line 616
    invoke-static {v12, v7}, Lobr;->aA(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 617
    .line 618
    .line 619
    iget-object v7, v11, Louu;->e:Ljava/util/List;

    .line 620
    .line 621
    invoke-interface {v7}, Ljava/util/List;->clear()V

    .line 622
    .line 623
    .line 624
    :cond_17
    new-instance v7, Lout;

    .line 625
    .line 626
    invoke-direct {v7, v12}, Lout;-><init>(Ljava/util/List;)V

    .line 627
    .line 628
    .line 629
    iput-object v7, v1, Loui;->c:Lout;

    .line 630
    .line 631
    iget-object v9, v7, Lout;->b:Ljava/lang/Object;

    .line 632
    .line 633
    iget-object v10, v1, Loui;->b:Loum;

    .line 634
    .line 635
    iget-boolean v10, v10, Loum;->l:Z

    .line 636
    .line 637
    if-nez v10, :cond_4f

    .line 638
    .line 639
    iget-object v10, v1, Loui;->i:Lour;

    .line 640
    .line 641
    iget-object v11, v1, Loui;->a:Losn;

    .line 642
    .line 643
    iget-object v12, v1, Loui;->b:Loum;

    .line 644
    .line 645
    const/4 v13, 0x0

    .line 646
    invoke-virtual {v10, v11, v12, v9, v13}, Lour;->a(Losn;Loum;Ljava/util/List;Z)Z

    .line 647
    .line 648
    .line 649
    move-result v10

    .line 650
    if-eqz v10, :cond_18

    .line 651
    .line 652
    iget-object v7, v1, Loui;->b:Loum;

    .line 653
    .line 654
    iget-object v9, v7, Loum;->h:Loup;

    .line 655
    .line 656
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 657
    .line 658
    .line 659
    invoke-static {v9}, Lotd;->c(Loup;)V

    .line 660
    .line 661
    .line 662
    move/from16 v20, v4

    .line 663
    .line 664
    move/from16 v21, v5

    .line 665
    .line 666
    move/from16 v22, v6

    .line 667
    .line 668
    goto/16 :goto_4

    .line 669
    .line 670
    :cond_18
    invoke-virtual {v7}, Lout;->a()Lotv;

    .line 671
    .line 672
    .line 673
    move-result-object v11

    .line 674
    :goto_10
    new-instance v7, Loup;

    .line 675
    .line 676
    invoke-direct {v7, v11}, Loup;-><init>(Lotv;)V

    .line 677
    .line 678
    .line 679
    iget-object v10, v1, Loui;->b:Loum;

    .line 680
    .line 681
    iput-object v7, v10, Loum;->m:Loup;
    :try_end_4
    .catch Lous; {:try_start_4 .. :try_end_4} :catch_d
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_c

    .line 682
    .line 683
    :try_start_5
    iget-object v10, v7, Loup;->e:Lotn;

    .line 684
    .line 685
    if-nez v10, :cond_4e

    .line 686
    .line 687
    iget-object v10, v7, Loup;->a:Lotv;

    .line 688
    .line 689
    iget-object v10, v10, Lotv;->a:Losn;

    .line 690
    .line 691
    iget-object v10, v10, Losn;->k:Ljava/util/List;

    .line 692
    .line 693
    const-string v12, "connectionSpecs"

    .line 694
    .line 695
    invoke-static {v10, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 696
    .line 697
    .line 698
    iget-object v12, v7, Loup;->a:Lotv;

    .line 699
    .line 700
    iget-object v12, v12, Lotv;->a:Losn;

    .line 701
    .line 702
    iget-object v13, v12, Losn;->c:Ljavax/net/ssl/SSLSocketFactory;

    .line 703
    .line 704
    if-nez v13, :cond_1b

    .line 705
    .line 706
    sget-object v12, Losw;->b:Losw;

    .line 707
    .line 708
    invoke-interface {v10, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 709
    .line 710
    .line 711
    move-result v12

    .line 712
    if-eqz v12, :cond_1a

    .line 713
    .line 714
    iget-object v12, v7, Loup;->a:Lotv;

    .line 715
    .line 716
    iget-object v12, v12, Lotv;->a:Losn;

    .line 717
    .line 718
    iget-object v12, v12, Losn;->i:Lotj;

    .line 719
    .line 720
    sget-object v13, Loxc;->b:Loxc;

    .line 721
    .line 722
    iget-object v12, v12, Lotj;->c:Ljava/lang/String;

    .line 723
    .line 724
    invoke-virtual {v13, v12}, Loxc;->e(Ljava/lang/String;)Z

    .line 725
    .line 726
    .line 727
    move-result v13

    .line 728
    if-eqz v13, :cond_19

    .line 729
    .line 730
    goto :goto_11

    .line 731
    :cond_19
    new-instance v2, Lous;

    .line 732
    .line 733
    new-instance v3, Ljava/net/UnknownServiceException;

    .line 734
    .line 735
    const-string v4, "CLEARTEXT communication to "

    .line 736
    .line 737
    const-string v5, " not permitted by network security policy"

    .line 738
    .line 739
    invoke-static {v12, v4, v5}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v4

    .line 743
    invoke-direct {v3, v4}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 744
    .line 745
    .line 746
    invoke-direct {v2, v3}, Lous;-><init>(Ljava/io/IOException;)V

    .line 747
    .line 748
    .line 749
    throw v2

    .line 750
    :cond_1a
    const-string v2, "CLEARTEXT communication not enabled for client"

    .line 751
    .line 752
    new-instance v3, Lous;

    .line 753
    .line 754
    new-instance v4, Ljava/net/UnknownServiceException;

    .line 755
    .line 756
    invoke-direct {v4, v2}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 757
    .line 758
    .line 759
    invoke-direct {v3, v4}, Lous;-><init>(Ljava/io/IOException;)V

    .line 760
    .line 761
    .line 762
    throw v3

    .line 763
    :cond_1b
    iget-object v12, v12, Losn;->j:Ljava/util/List;

    .line 764
    .line 765
    sget-object v13, Lotn;->e:Lotn;

    .line 766
    .line 767
    invoke-interface {v12, v13}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 768
    .line 769
    .line 770
    move-result v12
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_15

    .line 771
    if-nez v12, :cond_4d

    .line 772
    .line 773
    :goto_11
    const/4 v13, 0x0

    .line 774
    const/4 v14, 0x0

    .line 775
    const/4 v15, 0x0

    .line 776
    const/16 v17, 0x0

    .line 777
    .line 778
    :goto_12
    :try_start_6
    iget-object v12, v7, Loup;->a:Lotv;

    .line 779
    .line 780
    invoke-virtual {v12}, Lotv;->a()Z

    .line 781
    .line 782
    .line 783
    move-result v12
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_b
    .catchall {:try_start_6 .. :try_end_6} :catchall_15

    .line 784
    if-eqz v12, :cond_20

    .line 785
    .line 786
    :try_start_7
    new-instance v12, Loto;

    .line 787
    .line 788
    invoke-direct {v12}, Loto;-><init>()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_15

    .line 789
    .line 790
    .line 791
    move/from16 v18, v14

    .line 792
    .line 793
    :try_start_8
    iget-object v14, v7, Loup;->a:Lotv;

    .line 794
    .line 795
    iget-object v14, v14, Lotv;->a:Losn;

    .line 796
    .line 797
    iget-object v14, v14, Losn;->i:Lotj;

    .line 798
    .line 799
    iput-object v14, v12, Loto;->a:Ljava/lang/Object;

    .line 800
    .line 801
    const-string v14, "CONNECT"
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_15

    .line 802
    .line 803
    move-object/from16 v19, v15

    .line 804
    .line 805
    const/4 v15, 0x0

    .line 806
    :try_start_9
    invoke-virtual {v12, v14, v15}, Loto;->c(Ljava/lang/String;Lotq;)V

    .line 807
    .line 808
    .line 809
    const-string v14, "Host"

    .line 810
    .line 811
    iget-object v15, v7, Loup;->a:Lotv;

    .line 812
    .line 813
    iget-object v15, v15, Lotv;->a:Losn;

    .line 814
    .line 815
    iget-object v15, v15, Losn;->i:Lotj;

    .line 816
    .line 817
    const/4 v2, 0x1

    .line 818
    invoke-static {v15, v2}, Loty;->l(Lotj;Z)Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v15

    .line 822
    invoke-virtual {v12, v14, v15}, Loto;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 823
    .line 824
    .line 825
    const-string v2, "Proxy-Connection"

    .line 826
    .line 827
    const-string v14, "Keep-Alive"

    .line 828
    .line 829
    invoke-virtual {v12, v2, v14}, Loto;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 830
    .line 831
    .line 832
    const-string v2, "User-Agent"

    .line 833
    .line 834
    const-string v14, "okhttp/4.12.0"

    .line 835
    .line 836
    invoke-virtual {v12, v2, v14}, Loto;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v12}, Loto;->a()Lotp;

    .line 840
    .line 841
    .line 842
    move-result-object v2

    .line 843
    new-instance v12, Lotr;

    .line 844
    .line 845
    invoke-direct {v12}, Lotr;-><init>()V

    .line 846
    .line 847
    .line 848
    invoke-virtual {v12, v2}, Lotr;->f(Lotp;)V

    .line 849
    .line 850
    .line 851
    sget-object v14, Lotn;->b:Lotn;

    .line 852
    .line 853
    invoke-virtual {v12, v14}, Lotr;->e(Lotn;)V

    .line 854
    .line 855
    .line 856
    const/16 v14, 0x197

    .line 857
    .line 858
    iput v14, v12, Lotr;->a:I

    .line 859
    .line 860
    const-string v15, "Preemptive Authenticate"

    .line 861
    .line 862
    invoke-virtual {v12, v15}, Lotr;->d(Ljava/lang/String;)V

    .line 863
    .line 864
    .line 865
    sget-object v15, Loty;->c:Lotu;

    .line 866
    .line 867
    iput-object v15, v12, Lotr;->c:Lotu;

    .line 868
    .line 869
    const-wide/16 v14, -0x1

    .line 870
    .line 871
    iput-wide v14, v12, Lotr;->g:J

    .line 872
    .line 873
    iput-wide v14, v12, Lotr;->h:J

    .line 874
    .line 875
    const-string v14, "Proxy-Authenticate"

    .line 876
    .line 877
    const-string v15, "OkHttp-Preemptive"

    .line 878
    .line 879
    iget-object v3, v12, Lotr;->j:Lftc;

    .line 880
    .line 881
    invoke-virtual {v3, v14, v15}, Lftc;->V(Ljava/lang/String;Ljava/lang/String;)V

    .line 882
    .line 883
    .line 884
    invoke-virtual {v12}, Lotr;->a()Lots;

    .line 885
    .line 886
    .line 887
    iget-object v3, v7, Loup;->a:Lotv;

    .line 888
    .line 889
    iget-object v3, v3, Lotv;->a:Losn;

    .line 890
    .line 891
    iget-object v3, v2, Lotp;->a:Lotj;

    .line 892
    .line 893
    invoke-virtual {v7, v4, v5}, Loup;->j(II)V

    .line 894
    .line 895
    .line 896
    const/4 v12, 0x1

    .line 897
    invoke-static {v3, v12}, Loty;->l(Lotj;Z)Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v3

    .line 901
    new-instance v12, Ljava/lang/StringBuilder;

    .line 902
    .line 903
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 904
    .line 905
    .line 906
    const-string v14, "CONNECT "

    .line 907
    .line 908
    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 909
    .line 910
    .line 911
    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 912
    .line 913
    .line 914
    const-string v3, " HTTP/1.1"

    .line 915
    .line 916
    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 917
    .line 918
    .line 919
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object v3

    .line 923
    iget-object v12, v7, Loup;->g:Loyl;

    .line 924
    .line 925
    invoke-static {v12}, Logo;->b(Ljava/lang/Object;)V

    .line 926
    .line 927
    .line 928
    iget-object v14, v7, Loup;->h:Loyk;

    .line 929
    .line 930
    invoke-static {v14}, Logo;->b(Ljava/lang/Object;)V

    .line 931
    .line 932
    .line 933
    new-instance v15, Lovm;
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_15

    .line 934
    .line 935
    move/from16 v23, v8

    .line 936
    .line 937
    const/4 v8, 0x0

    .line 938
    :try_start_a
    invoke-direct {v15, v8, v7, v12, v14}, Lovm;-><init>(Lotm;Loup;Loyl;Loyk;)V

    .line 939
    .line 940
    .line 941
    invoke-interface {v12}, Loyl;->a()Lozk;

    .line 942
    .line 943
    .line 944
    move-result-object v8
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_15

    .line 945
    move-object/from16 v24, v9

    .line 946
    .line 947
    move-object/from16 v25, v10

    .line 948
    .line 949
    int-to-long v9, v5

    .line 950
    move-object/from16 v26, v11

    .line 951
    .line 952
    :try_start_b
    sget-object v11, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 953
    .line 954
    invoke-virtual {v8, v9, v10, v11}, Lozk;->n(JLjava/util/concurrent/TimeUnit;)Lozk;

    .line 955
    .line 956
    .line 957
    invoke-interface {v14}, Loyk;->a()Lozk;

    .line 958
    .line 959
    .line 960
    move-result-object v8

    .line 961
    int-to-long v9, v6

    .line 962
    sget-object v11, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 963
    .line 964
    invoke-virtual {v8, v9, v10, v11}, Lozk;->n(JLjava/util/concurrent/TimeUnit;)Lozk;

    .line 965
    .line 966
    .line 967
    iget-object v8, v2, Lotp;->c:Loth;

    .line 968
    .line 969
    invoke-virtual {v15, v8, v3}, Lovm;->k(Loth;Ljava/lang/String;)V

    .line 970
    .line 971
    .line 972
    invoke-virtual {v15}, Lovm;->g()V

    .line 973
    .line 974
    .line 975
    const/4 v3, 0x0

    .line 976
    invoke-virtual {v15, v3}, Lovm;->b(Z)Lotr;

    .line 977
    .line 978
    .line 979
    move-result-object v8

    .line 980
    invoke-static {v8}, Logo;->b(Ljava/lang/Object;)V

    .line 981
    .line 982
    .line 983
    invoke-virtual {v8, v2}, Lotr;->f(Lotp;)V

    .line 984
    .line 985
    .line 986
    invoke-virtual {v8}, Lotr;->a()Lots;

    .line 987
    .line 988
    .line 989
    move-result-object v2

    .line 990
    invoke-static {v2}, Loty;->i(Lots;)J

    .line 991
    .line 992
    .line 993
    move-result-wide v8

    .line 994
    const-wide/16 v10, -0x1

    .line 995
    .line 996
    cmp-long v3, v8, v10

    .line 997
    .line 998
    if-eqz v3, :cond_1c

    .line 999
    .line 1000
    invoke-virtual {v15, v8, v9}, Lovm;->j(J)Lozi;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v3

    .line 1004
    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 1005
    .line 1006
    const v9, 0x7fffffff

    .line 1007
    .line 1008
    .line 1009
    invoke-static {v3, v9, v8}, Loty;->x(Lozi;ILjava/util/concurrent/TimeUnit;)Z

    .line 1010
    .line 1011
    .line 1012
    invoke-interface {v3}, Lozi;->close()V

    .line 1013
    .line 1014
    .line 1015
    :cond_1c
    iget v2, v2, Lots;->d:I

    .line 1016
    .line 1017
    const/16 v3, 0xc8

    .line 1018
    .line 1019
    if-eq v2, v3, :cond_1e

    .line 1020
    .line 1021
    const/16 v3, 0x197

    .line 1022
    .line 1023
    if-eq v2, v3, :cond_1d

    .line 1024
    .line 1025
    new-instance v3, Ljava/io/IOException;

    .line 1026
    .line 1027
    const-string v8, "Unexpected response code for CONNECT: "

    .line 1028
    .line 1029
    invoke-static {v2, v8}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v2

    .line 1033
    invoke-direct {v3, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1034
    .line 1035
    .line 1036
    throw v3

    .line 1037
    :cond_1d
    iget-object v2, v7, Loup;->a:Lotv;

    .line 1038
    .line 1039
    iget-object v2, v2, Lotv;->a:Losn;

    .line 1040
    .line 1041
    new-instance v2, Ljava/io/IOException;

    .line 1042
    .line 1043
    const-string v3, "Failed to authenticate with proxy"

    .line 1044
    .line 1045
    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1046
    .line 1047
    .line 1048
    throw v2

    .line 1049
    :cond_1e
    check-cast v12, Lozc;

    .line 1050
    .line 1051
    iget-object v2, v12, Lozc;->b:Loyj;

    .line 1052
    .line 1053
    invoke-virtual {v2}, Loyj;->z()Z

    .line 1054
    .line 1055
    .line 1056
    move-result v2

    .line 1057
    if-eqz v2, :cond_1f

    .line 1058
    .line 1059
    check-cast v14, Loza;

    .line 1060
    .line 1061
    iget-object v2, v14, Loza;->b:Loyj;

    .line 1062
    .line 1063
    invoke-virtual {v2}, Loyj;->z()Z

    .line 1064
    .line 1065
    .line 1066
    move-result v2

    .line 1067
    if-eqz v2, :cond_1f

    .line 1068
    .line 1069
    iget-object v2, v7, Loup;->b:Ljava/net/Socket;

    .line 1070
    .line 1071
    if-nez v2, :cond_21

    .line 1072
    .line 1073
    move/from16 v20, v4

    .line 1074
    .line 1075
    move/from16 v21, v5

    .line 1076
    .line 1077
    move/from16 v22, v6

    .line 1078
    .line 1079
    goto/16 :goto_27

    .line 1080
    .line 1081
    :cond_1f
    new-instance v2, Ljava/io/IOException;

    .line 1082
    .line 1083
    const-string v3, "TLS tunnel buffered too many bytes!"

    .line 1084
    .line 1085
    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    throw v2
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_5
    .catchall {:try_start_b .. :try_end_b} :catchall_15

    .line 1089
    :catch_1
    move-exception v0

    .line 1090
    goto :goto_13

    .line 1091
    :catch_2
    move-exception v0

    .line 1092
    move/from16 v23, v8

    .line 1093
    .line 1094
    :goto_13
    move-object/from16 v24, v9

    .line 1095
    .line 1096
    move-object/from16 v25, v10

    .line 1097
    .line 1098
    move-object/from16 v26, v11

    .line 1099
    .line 1100
    goto :goto_15

    .line 1101
    :catch_3
    move-exception v0

    .line 1102
    move/from16 v23, v8

    .line 1103
    .line 1104
    move-object/from16 v24, v9

    .line 1105
    .line 1106
    move-object/from16 v25, v10

    .line 1107
    .line 1108
    move-object/from16 v26, v11

    .line 1109
    .line 1110
    goto :goto_14

    .line 1111
    :catch_4
    move-exception v0

    .line 1112
    move/from16 v23, v8

    .line 1113
    .line 1114
    move-object/from16 v24, v9

    .line 1115
    .line 1116
    move-object/from16 v25, v10

    .line 1117
    .line 1118
    move-object/from16 v26, v11

    .line 1119
    .line 1120
    move/from16 v18, v14

    .line 1121
    .line 1122
    :goto_14
    move-object/from16 v19, v15

    .line 1123
    .line 1124
    :goto_15
    move-object/from16 v8, p1

    .line 1125
    .line 1126
    move-object/from16 v15, p2

    .line 1127
    .line 1128
    move-object v2, v0

    .line 1129
    move/from16 v20, v4

    .line 1130
    .line 1131
    move/from16 v21, v5

    .line 1132
    .line 1133
    move/from16 v22, v6

    .line 1134
    .line 1135
    :goto_16
    const/4 v6, 0x0

    .line 1136
    goto/16 :goto_3d

    .line 1137
    .line 1138
    :cond_20
    move/from16 v23, v8

    .line 1139
    .line 1140
    move-object/from16 v24, v9

    .line 1141
    .line 1142
    move-object/from16 v25, v10

    .line 1143
    .line 1144
    move-object/from16 v26, v11

    .line 1145
    .line 1146
    move/from16 v18, v14

    .line 1147
    .line 1148
    move-object/from16 v19, v15

    .line 1149
    .line 1150
    :try_start_c
    invoke-virtual {v7, v4, v5}, Loup;->j(II)V

    .line 1151
    .line 1152
    .line 1153
    :cond_21
    iget-object v2, v7, Loup;->a:Lotv;

    .line 1154
    .line 1155
    iget-object v2, v2, Lotv;->a:Losn;

    .line 1156
    .line 1157
    iget-object v3, v2, Losn;->c:Ljavax/net/ssl/SSLSocketFactory;
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_a
    .catchall {:try_start_c .. :try_end_c} :catchall_15

    .line 1158
    .line 1159
    if-nez v3, :cond_23

    .line 1160
    .line 1161
    :try_start_d
    iget-object v2, v2, Losn;->j:Ljava/util/List;

    .line 1162
    .line 1163
    sget-object v3, Lotn;->e:Lotn;

    .line 1164
    .line 1165
    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 1166
    .line 1167
    .line 1168
    move-result v2

    .line 1169
    if-eqz v2, :cond_22

    .line 1170
    .line 1171
    iget-object v2, v7, Loup;->b:Ljava/net/Socket;

    .line 1172
    .line 1173
    iput-object v2, v7, Loup;->c:Ljava/net/Socket;

    .line 1174
    .line 1175
    sget-object v2, Lotn;->e:Lotn;

    .line 1176
    .line 1177
    iput-object v2, v7, Loup;->e:Lotn;

    .line 1178
    .line 1179
    invoke-virtual {v7}, Loup;->m()V

    .line 1180
    .line 1181
    .line 1182
    goto :goto_17

    .line 1183
    :cond_22
    iget-object v2, v7, Loup;->b:Ljava/net/Socket;

    .line 1184
    .line 1185
    iput-object v2, v7, Loup;->c:Ljava/net/Socket;

    .line 1186
    .line 1187
    sget-object v2, Lotn;->b:Lotn;

    .line 1188
    .line 1189
    iput-object v2, v7, Loup;->e:Lotn;
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_5
    .catchall {:try_start_d .. :try_end_d} :catchall_15

    .line 1190
    .line 1191
    :goto_17
    move/from16 v20, v4

    .line 1192
    .line 1193
    move/from16 v21, v5

    .line 1194
    .line 1195
    move/from16 v22, v6

    .line 1196
    .line 1197
    move/from16 v12, v17

    .line 1198
    .line 1199
    move/from16 v14, v18

    .line 1200
    .line 1201
    move-object/from16 v10, v25

    .line 1202
    .line 1203
    const/4 v6, 0x0

    .line 1204
    goto/16 :goto_26

    .line 1205
    .line 1206
    :catch_5
    move-exception v0

    .line 1207
    move-object/from16 v8, p1

    .line 1208
    .line 1209
    move-object/from16 v15, p2

    .line 1210
    .line 1211
    move-object v2, v0

    .line 1212
    move/from16 v20, v4

    .line 1213
    .line 1214
    move/from16 v21, v5

    .line 1215
    .line 1216
    move/from16 v22, v6

    .line 1217
    .line 1218
    move-object/from16 v9, v24

    .line 1219
    .line 1220
    move-object/from16 v10, v25

    .line 1221
    .line 1222
    move-object/from16 v11, v26

    .line 1223
    .line 1224
    goto :goto_16

    .line 1225
    :cond_23
    :try_start_e
    iget-object v8, v7, Loup;->b:Ljava/net/Socket;

    .line 1226
    .line 1227
    iget-object v9, v2, Losn;->i:Lotj;

    .line 1228
    .line 1229
    iget-object v10, v9, Lotj;->c:Ljava/lang/String;

    .line 1230
    .line 1231
    iget v9, v9, Lotj;->d:I

    .line 1232
    .line 1233
    const/4 v11, 0x1

    .line 1234
    invoke-virtual {v3, v8, v10, v9, v11}, Ljavax/net/ssl/SSLSocketFactory;->createSocket(Ljava/net/Socket;Ljava/lang/String;IZ)Ljava/net/Socket;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v3

    .line 1238
    const-string v8, "null cannot be cast to non-null type javax.net.ssl.SSLSocket"

    .line 1239
    .line 1240
    invoke-static {v3, v8}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1241
    .line 1242
    .line 1243
    check-cast v3, Ljavax/net/ssl/SSLSocket;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_14

    .line 1244
    .line 1245
    :try_start_f
    const-string v8, "sslSocket"

    .line 1246
    .line 1247
    invoke-static {v3, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1248
    .line 1249
    .line 1250
    invoke-interface/range {v25 .. v25}, Ljava/util/List;->size()I

    .line 1251
    .line 1252
    .line 1253
    move-result v8
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_13

    .line 1254
    move/from16 v9, v17

    .line 1255
    .line 1256
    :goto_18
    if-ge v9, v8, :cond_25

    .line 1257
    .line 1258
    move-object/from16 v10, v25

    .line 1259
    .line 1260
    :try_start_10
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v11

    .line 1264
    check-cast v11, Losw;

    .line 1265
    .line 1266
    invoke-virtual {v11, v3}, Losw;->c(Ljavax/net/ssl/SSLSocket;)Z

    .line 1267
    .line 1268
    .line 1269
    move-result v12
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 1270
    if-eqz v12, :cond_24

    .line 1271
    .line 1272
    add-int/lit8 v12, v9, 0x1

    .line 1273
    .line 1274
    goto :goto_19

    .line 1275
    :cond_24
    add-int/lit8 v9, v9, 0x1

    .line 1276
    .line 1277
    move-object/from16 v25, v10

    .line 1278
    .line 1279
    goto :goto_18

    .line 1280
    :catchall_1
    move-exception v0

    .line 1281
    move-object/from16 v8, p1

    .line 1282
    .line 1283
    move-object/from16 v15, p2

    .line 1284
    .line 1285
    move-object v2, v0

    .line 1286
    move/from16 v20, v4

    .line 1287
    .line 1288
    move/from16 v21, v5

    .line 1289
    .line 1290
    move/from16 v22, v6

    .line 1291
    .line 1292
    move-object/from16 v9, v24

    .line 1293
    .line 1294
    move-object/from16 v11, v26

    .line 1295
    .line 1296
    const/4 v6, 0x0

    .line 1297
    goto/16 :goto_37

    .line 1298
    .line 1299
    :cond_25
    move-object/from16 v10, v25

    .line 1300
    .line 1301
    move/from16 v12, v17

    .line 1302
    .line 1303
    const/4 v11, 0x0

    .line 1304
    :goto_19
    if-eqz v11, :cond_45

    .line 1305
    .line 1306
    :try_start_11
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 1307
    .line 1308
    .line 1309
    move-result v8
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_11

    .line 1310
    move v9, v12

    .line 1311
    :goto_1a
    if-ge v9, v8, :cond_27

    .line 1312
    .line 1313
    :try_start_12
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v14

    .line 1317
    check-cast v14, Losw;

    .line 1318
    .line 1319
    invoke-virtual {v14, v3}, Losw;->c(Ljavax/net/ssl/SSLSocket;)Z

    .line 1320
    .line 1321
    .line 1322
    move-result v14
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_2

    .line 1323
    if-eqz v14, :cond_26

    .line 1324
    .line 1325
    const/4 v8, 0x1

    .line 1326
    goto :goto_1b

    .line 1327
    :cond_26
    add-int/lit8 v9, v9, 0x1

    .line 1328
    .line 1329
    goto :goto_1a

    .line 1330
    :catchall_2
    move-exception v0

    .line 1331
    move-object/from16 v8, p1

    .line 1332
    .line 1333
    move-object/from16 v15, p2

    .line 1334
    .line 1335
    move-object v2, v0

    .line 1336
    move/from16 v20, v4

    .line 1337
    .line 1338
    move/from16 v21, v5

    .line 1339
    .line 1340
    move/from16 v22, v6

    .line 1341
    .line 1342
    move/from16 v25, v12

    .line 1343
    .line 1344
    move-object/from16 v9, v24

    .line 1345
    .line 1346
    move-object/from16 v11, v26

    .line 1347
    .line 1348
    const/4 v6, 0x0

    .line 1349
    goto/16 :goto_35

    .line 1350
    .line 1351
    :cond_27
    const/4 v8, 0x0

    .line 1352
    :goto_1b
    :try_start_13
    const-string v9, "sslSocket"

    .line 1353
    .line 1354
    invoke-static {v3, v9}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1355
    .line 1356
    .line 1357
    iget-object v9, v11, Losw;->e:[Ljava/lang/String;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_10

    .line 1358
    .line 1359
    if-eqz v9, :cond_28

    .line 1360
    .line 1361
    :try_start_14
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getEnabledCipherSuites()[Ljava/lang/String;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v9

    .line 1365
    const-string v14, "getEnabledCipherSuites(...)"

    .line 1366
    .line 1367
    invoke-static {v9, v14}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1368
    .line 1369
    .line 1370
    iget-object v14, v11, Losw;->e:[Ljava/lang/String;

    .line 1371
    .line 1372
    sget-object v15, Losu;->a:Ljava/util/Comparator;

    .line 1373
    .line 1374
    invoke-static {v9, v14, v15}, Loty;->y([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v9
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    .line 1378
    goto :goto_1d

    .line 1379
    :catchall_3
    move-exception v0

    .line 1380
    move-object/from16 v15, p2

    .line 1381
    .line 1382
    move-object v2, v0

    .line 1383
    move/from16 v20, v4

    .line 1384
    .line 1385
    :goto_1c
    move/from16 v21, v5

    .line 1386
    .line 1387
    move/from16 v22, v6

    .line 1388
    .line 1389
    move/from16 v17, v8

    .line 1390
    .line 1391
    move/from16 v25, v12

    .line 1392
    .line 1393
    move-object/from16 v9, v24

    .line 1394
    .line 1395
    move-object/from16 v11, v26

    .line 1396
    .line 1397
    const/4 v6, 0x0

    .line 1398
    move-object/from16 v8, p1

    .line 1399
    .line 1400
    goto/16 :goto_33

    .line 1401
    .line 1402
    :cond_28
    :try_start_15
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getEnabledCipherSuites()[Ljava/lang/String;

    .line 1403
    .line 1404
    .line 1405
    move-result-object v9

    .line 1406
    :goto_1d
    iget-object v14, v11, Losw;->f:[Ljava/lang/String;
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_10

    .line 1407
    .line 1408
    if-eqz v14, :cond_29

    .line 1409
    .line 1410
    :try_start_16
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getEnabledProtocols()[Ljava/lang/String;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v14

    .line 1414
    const-string v15, "getEnabledProtocols(...)"

    .line 1415
    .line 1416
    invoke-static {v14, v15}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1417
    .line 1418
    .line 1419
    iget-object v15, v11, Losw;->f:[Ljava/lang/String;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    .line 1420
    .line 1421
    move/from16 v20, v4

    .line 1422
    .line 1423
    :try_start_17
    sget-object v4, Loea;->a:Loea;

    .line 1424
    .line 1425
    invoke-static {v14, v15, v4}, Loty;->y([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v4
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_4

    .line 1429
    goto :goto_1f

    .line 1430
    :catchall_4
    move-exception v0

    .line 1431
    goto :goto_1e

    .line 1432
    :catchall_5
    move-exception v0

    .line 1433
    move/from16 v20, v4

    .line 1434
    .line 1435
    :goto_1e
    move-object/from16 v15, p2

    .line 1436
    .line 1437
    move-object v2, v0

    .line 1438
    goto :goto_1c

    .line 1439
    :cond_29
    move/from16 v20, v4

    .line 1440
    .line 1441
    :try_start_18
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getEnabledProtocols()[Ljava/lang/String;

    .line 1442
    .line 1443
    .line 1444
    move-result-object v4

    .line 1445
    :goto_1f
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getSupportedCipherSuites()[Ljava/lang/String;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v14

    .line 1449
    invoke-static {v14}, Logo;->b(Ljava/lang/Object;)V

    .line 1450
    .line 1451
    .line 1452
    sget-object v15, Losu;->a:Ljava/util/Comparator;

    .line 1453
    .line 1454
    sget-object v17, Loty;->a:[B
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_f

    .line 1455
    .line 1456
    move/from16 v21, v5

    .line 1457
    .line 1458
    :try_start_19
    const-string v5, "<this>"
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_e

    .line 1459
    .line 1460
    move/from16 v22, v6

    .line 1461
    .line 1462
    :try_start_1a
    const-string v6, "TLS_FALLBACK_SCSV"

    .line 1463
    .line 1464
    invoke-static {v14, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1465
    .line 1466
    .line 1467
    array-length v5, v14
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_d

    .line 1468
    move/from16 v17, v8

    .line 1469
    .line 1470
    move/from16 v25, v12

    .line 1471
    .line 1472
    const/4 v8, 0x0

    .line 1473
    :goto_20
    if-ge v8, v5, :cond_2b

    .line 1474
    .line 1475
    :try_start_1b
    aget-object v12, v14, v8

    .line 1476
    .line 1477
    invoke-interface {v15, v12, v6}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 1478
    .line 1479
    .line 1480
    move-result v12

    .line 1481
    if-nez v12, :cond_2a

    .line 1482
    .line 1483
    goto :goto_21

    .line 1484
    :cond_2a
    add-int/lit8 v8, v8, 0x1

    .line 1485
    .line 1486
    goto :goto_20

    .line 1487
    :catchall_6
    move-exception v0

    .line 1488
    move-object/from16 v8, p1

    .line 1489
    .line 1490
    move-object/from16 v15, p2

    .line 1491
    .line 1492
    move-object v2, v0

    .line 1493
    move-object/from16 v9, v24

    .line 1494
    .line 1495
    move-object/from16 v11, v26

    .line 1496
    .line 1497
    const/4 v6, 0x0

    .line 1498
    goto/16 :goto_33

    .line 1499
    .line 1500
    :cond_2b
    const/4 v8, -0x1

    .line 1501
    :goto_21
    if-eqz v13, :cond_2c

    .line 1502
    .line 1503
    const/4 v5, -0x1

    .line 1504
    if-eq v8, v5, :cond_2c

    .line 1505
    .line 1506
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 1507
    .line 1508
    .line 1509
    aget-object v5, v14, v8

    .line 1510
    .line 1511
    const-string v6, "get(...)"

    .line 1512
    .line 1513
    invoke-static {v5, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1514
    .line 1515
    .line 1516
    const-string v6, "<this>"

    .line 1517
    .line 1518
    invoke-static {v9, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1519
    .line 1520
    .line 1521
    const-string v6, "value"

    .line 1522
    .line 1523
    invoke-static {v5, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1524
    .line 1525
    .line 1526
    array-length v6, v9

    .line 1527
    const/4 v8, 0x1

    .line 1528
    add-int/2addr v6, v8

    .line 1529
    invoke-static {v9, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v6

    .line 1533
    const-string v8, "copyOf(...)"

    .line 1534
    .line 1535
    invoke-static {v6, v8}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1536
    .line 1537
    .line 1538
    move-object v9, v6

    .line 1539
    check-cast v9, [Ljava/lang/String;

    .line 1540
    .line 1541
    invoke-static {v9}, Lobr;->aR([Ljava/lang/Object;)I

    .line 1542
    .line 1543
    .line 1544
    move-result v6

    .line 1545
    aput-object v5, v9, v6
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_6

    .line 1546
    .line 1547
    :cond_2c
    :try_start_1c
    new-instance v5, Losv;

    .line 1548
    .line 1549
    invoke-direct {v5, v11}, Losv;-><init>(Losw;)V

    .line 1550
    .line 1551
    .line 1552
    array-length v6, v9

    .line 1553
    invoke-static {v9, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v6

    .line 1557
    check-cast v6, [Ljava/lang/String;

    .line 1558
    .line 1559
    invoke-virtual {v5, v6}, Losv;->b([Ljava/lang/String;)V

    .line 1560
    .line 1561
    .line 1562
    array-length v6, v4

    .line 1563
    invoke-static {v4, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 1564
    .line 1565
    .line 1566
    move-result-object v4

    .line 1567
    check-cast v4, [Ljava/lang/String;

    .line 1568
    .line 1569
    invoke-virtual {v5, v4}, Losv;->d([Ljava/lang/String;)V

    .line 1570
    .line 1571
    .line 1572
    invoke-virtual {v5}, Losv;->a()Losw;

    .line 1573
    .line 1574
    .line 1575
    move-result-object v4

    .line 1576
    invoke-virtual {v4}, Losw;->b()Ljava/util/List;

    .line 1577
    .line 1578
    .line 1579
    move-result-object v5
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_c

    .line 1580
    if-eqz v5, :cond_2d

    .line 1581
    .line 1582
    :try_start_1d
    iget-object v5, v4, Losw;->f:[Ljava/lang/String;

    .line 1583
    .line 1584
    invoke-virtual {v3, v5}, Ljavax/net/ssl/SSLSocket;->setEnabledProtocols([Ljava/lang/String;)V
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_6

    .line 1585
    .line 1586
    .line 1587
    :cond_2d
    :try_start_1e
    invoke-virtual {v4}, Losw;->a()Ljava/util/List;

    .line 1588
    .line 1589
    .line 1590
    move-result-object v5
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_c

    .line 1591
    if-eqz v5, :cond_2e

    .line 1592
    .line 1593
    :try_start_1f
    iget-object v4, v4, Losw;->e:[Ljava/lang/String;

    .line 1594
    .line 1595
    invoke-virtual {v3, v4}, Ljavax/net/ssl/SSLSocket;->setEnabledCipherSuites([Ljava/lang/String;)V
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_6

    .line 1596
    .line 1597
    .line 1598
    :cond_2e
    :try_start_20
    iget-boolean v4, v11, Losw;->d:Z
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_c

    .line 1599
    .line 1600
    if-eqz v4, :cond_2f

    .line 1601
    .line 1602
    :try_start_21
    sget-object v4, Loxc;->b:Loxc;

    .line 1603
    .line 1604
    iget-object v5, v2, Losn;->i:Lotj;

    .line 1605
    .line 1606
    iget-object v5, v5, Lotj;->c:Ljava/lang/String;

    .line 1607
    .line 1608
    iget-object v6, v2, Losn;->j:Ljava/util/List;

    .line 1609
    .line 1610
    invoke-virtual {v4, v3, v5, v6}, Loxc;->d(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_6

    .line 1611
    .line 1612
    .line 1613
    :cond_2f
    :try_start_22
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->startHandshake()V

    .line 1614
    .line 1615
    .line 1616
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getSession()Ljavax/net/ssl/SSLSession;

    .line 1617
    .line 1618
    .line 1619
    move-result-object v4

    .line 1620
    invoke-static {v4}, Logo;->b(Ljava/lang/Object;)V

    .line 1621
    .line 1622
    .line 1623
    invoke-static {v4}, Lnxl;->R(Ljavax/net/ssl/SSLSession;)Lotg;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v5

    .line 1627
    iget-object v6, v2, Losn;->d:Ljavax/net/ssl/HostnameVerifier;

    .line 1628
    .line 1629
    invoke-static {v6}, Logo;->b(Ljava/lang/Object;)V

    .line 1630
    .line 1631
    .line 1632
    iget-object v8, v2, Losn;->i:Lotj;

    .line 1633
    .line 1634
    iget-object v8, v8, Lotj;->c:Ljava/lang/String;

    .line 1635
    .line 1636
    invoke-interface {v6, v8, v4}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 1637
    .line 1638
    .line 1639
    move-result v4
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_c

    .line 1640
    if-nez v4, :cond_31

    .line 1641
    .line 1642
    :try_start_23
    invoke-virtual {v5}, Lotg;->a()Ljava/util/List;

    .line 1643
    .line 1644
    .line 1645
    move-result-object v4

    .line 1646
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 1647
    .line 1648
    .line 1649
    move-result v5
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_8

    .line 1650
    if-nez v5, :cond_30

    .line 1651
    .line 1652
    const/4 v6, 0x0

    .line 1653
    :try_start_24
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1654
    .line 1655
    .line 1656
    move-result-object v4

    .line 1657
    const-string v5, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 1658
    .line 1659
    invoke-static {v4, v5}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1660
    .line 1661
    .line 1662
    check-cast v4, Ljava/security/cert/X509Certificate;

    .line 1663
    .line 1664
    new-instance v5, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 1665
    .line 1666
    iget-object v2, v2, Losn;->i:Lotj;

    .line 1667
    .line 1668
    iget-object v2, v2, Lotj;->c:Ljava/lang/String;

    .line 1669
    .line 1670
    sget-object v8, Loss;->a:Loss;

    .line 1671
    .line 1672
    invoke-static {v4}, Lokl;->t(Ljava/security/cert/Certificate;)Ljava/lang/String;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v8

    .line 1676
    invoke-virtual {v4}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    .line 1677
    .line 1678
    .line 1679
    move-result-object v9

    .line 1680
    invoke-interface {v9}, Ljava/security/Principal;->getName()Ljava/lang/String;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v9

    .line 1684
    const-string v11, "certificate"

    .line 1685
    .line 1686
    invoke-static {v4, v11}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1687
    .line 1688
    .line 1689
    const/4 v11, 0x7

    .line 1690
    invoke-static {v4, v11}, Loxp;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    .line 1691
    .line 1692
    .line 1693
    move-result-object v11

    .line 1694
    const/4 v12, 0x2

    .line 1695
    invoke-static {v4, v12}, Loxp;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    .line 1696
    .line 1697
    .line 1698
    move-result-object v4

    .line 1699
    invoke-static {v11, v4}, Lobr;->am(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v4

    .line 1703
    new-instance v11, Ljava/lang/StringBuilder;

    .line 1704
    .line 1705
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 1706
    .line 1707
    .line 1708
    const-string v12, "\n              |Hostname "

    .line 1709
    .line 1710
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1711
    .line 1712
    .line 1713
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1714
    .line 1715
    .line 1716
    const-string v2, " not verified:\n              |    certificate: "

    .line 1717
    .line 1718
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1719
    .line 1720
    .line 1721
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1722
    .line 1723
    .line 1724
    const-string v2, "\n              |    DN: "

    .line 1725
    .line 1726
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1727
    .line 1728
    .line 1729
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1730
    .line 1731
    .line 1732
    const-string v2, "\n              |    subjectAltNames: "

    .line 1733
    .line 1734
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1735
    .line 1736
    .line 1737
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1738
    .line 1739
    .line 1740
    const-string v2, "\n              "

    .line 1741
    .line 1742
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1743
    .line 1744
    .line 1745
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1746
    .line 1747
    .line 1748
    move-result-object v2

    .line 1749
    invoke-static {v2}, Logy;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 1750
    .line 1751
    .line 1752
    move-result-object v2

    .line 1753
    invoke-direct {v5, v2}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    .line 1754
    .line 1755
    .line 1756
    throw v5

    .line 1757
    :cond_30
    const/4 v6, 0x0

    .line 1758
    new-instance v4, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 1759
    .line 1760
    iget-object v2, v2, Losn;->i:Lotj;

    .line 1761
    .line 1762
    iget-object v2, v2, Lotj;->c:Ljava/lang/String;

    .line 1763
    .line 1764
    const-string v5, "Hostname "

    .line 1765
    .line 1766
    const-string v8, " not verified (no certificates)"

    .line 1767
    .line 1768
    invoke-static {v2, v5, v8}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v2

    .line 1772
    invoke-direct {v4, v2}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    .line 1773
    .line 1774
    .line 1775
    throw v4
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_7

    .line 1776
    :catchall_7
    move-exception v0

    .line 1777
    goto :goto_22

    .line 1778
    :catchall_8
    move-exception v0

    .line 1779
    const/4 v6, 0x0

    .line 1780
    :goto_22
    move-object/from16 v8, p1

    .line 1781
    .line 1782
    move-object/from16 v15, p2

    .line 1783
    .line 1784
    move-object v2, v0

    .line 1785
    move-object/from16 v9, v24

    .line 1786
    .line 1787
    move-object/from16 v11, v26

    .line 1788
    .line 1789
    goto/16 :goto_33

    .line 1790
    .line 1791
    :cond_31
    const/4 v6, 0x0

    .line 1792
    :try_start_25
    iget-object v4, v2, Losn;->e:Loss;

    .line 1793
    .line 1794
    invoke-static {v4}, Logo;->b(Ljava/lang/Object;)V

    .line 1795
    .line 1796
    .line 1797
    new-instance v8, Lotg;

    .line 1798
    .line 1799
    iget-object v9, v5, Lotg;->a:Lotw;

    .line 1800
    .line 1801
    iget-object v12, v5, Lotg;->b:Losu;

    .line 1802
    .line 1803
    iget-object v13, v5, Lotg;->c:Ljava/util/List;

    .line 1804
    .line 1805
    new-instance v14, Louo;

    .line 1806
    .line 1807
    invoke-direct {v14, v4, v5, v2}, Louo;-><init>(Loss;Lotg;Losn;)V

    .line 1808
    .line 1809
    .line 1810
    invoke-direct {v8, v9, v12, v13, v14}, Lotg;-><init>(Lotw;Losu;Ljava/util/List;Lofi;)V

    .line 1811
    .line 1812
    .line 1813
    iput-object v8, v7, Loup;->d:Lotg;

    .line 1814
    .line 1815
    invoke-virtual {v4}, Loss;->b()V

    .line 1816
    .line 1817
    .line 1818
    iget-boolean v2, v11, Losw;->d:Z
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_b

    .line 1819
    .line 1820
    if-eqz v2, :cond_32

    .line 1821
    .line 1822
    :try_start_26
    sget-object v2, Loxc;->b:Loxc;

    .line 1823
    .line 1824
    invoke-virtual {v2, v3}, Loxc;->a(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;

    .line 1825
    .line 1826
    .line 1827
    move-result-object v2
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_7

    .line 1828
    goto :goto_23

    .line 1829
    :cond_32
    const/4 v2, 0x0

    .line 1830
    :goto_23
    :try_start_27
    iput-object v3, v7, Loup;->c:Ljava/net/Socket;

    .line 1831
    .line 1832
    invoke-static {v3}, Loyt;->d(Ljava/net/Socket;)Lozi;

    .line 1833
    .line 1834
    .line 1835
    move-result-object v4

    .line 1836
    new-instance v5, Lozc;

    .line 1837
    .line 1838
    invoke-direct {v5, v4}, Lozc;-><init>(Lozi;)V

    .line 1839
    .line 1840
    .line 1841
    iput-object v5, v7, Loup;->g:Loyl;

    .line 1842
    .line 1843
    invoke-static {v3}, Loyt;->b(Ljava/net/Socket;)Lozg;

    .line 1844
    .line 1845
    .line 1846
    move-result-object v4

    .line 1847
    invoke-static {v4}, Lobr;->br(Lozg;)Loyk;

    .line 1848
    .line 1849
    .line 1850
    move-result-object v4

    .line 1851
    iput-object v4, v7, Loup;->h:Loyk;
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_b

    .line 1852
    .line 1853
    if-eqz v2, :cond_39

    .line 1854
    .line 1855
    :try_start_28
    sget-object v4, Lotn;->a:Lotn;

    .line 1856
    .line 1857
    iget-object v4, v4, Lotn;->g:Ljava/lang/String;

    .line 1858
    .line 1859
    invoke-static {v2, v4}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1860
    .line 1861
    .line 1862
    move-result v4

    .line 1863
    if-eqz v4, :cond_33

    .line 1864
    .line 1865
    sget-object v2, Lotn;->a:Lotn;

    .line 1866
    .line 1867
    goto :goto_24

    .line 1868
    :cond_33
    sget-object v4, Lotn;->b:Lotn;

    .line 1869
    .line 1870
    iget-object v4, v4, Lotn;->g:Ljava/lang/String;

    .line 1871
    .line 1872
    invoke-static {v2, v4}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1873
    .line 1874
    .line 1875
    move-result v4

    .line 1876
    if-eqz v4, :cond_34

    .line 1877
    .line 1878
    sget-object v2, Lotn;->b:Lotn;

    .line 1879
    .line 1880
    goto :goto_24

    .line 1881
    :cond_34
    sget-object v4, Lotn;->e:Lotn;

    .line 1882
    .line 1883
    iget-object v4, v4, Lotn;->g:Ljava/lang/String;

    .line 1884
    .line 1885
    invoke-static {v2, v4}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1886
    .line 1887
    .line 1888
    move-result v4

    .line 1889
    if-eqz v4, :cond_35

    .line 1890
    .line 1891
    sget-object v2, Lotn;->e:Lotn;

    .line 1892
    .line 1893
    goto :goto_24

    .line 1894
    :cond_35
    sget-object v4, Lotn;->d:Lotn;

    .line 1895
    .line 1896
    iget-object v4, v4, Lotn;->g:Ljava/lang/String;

    .line 1897
    .line 1898
    invoke-static {v2, v4}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1899
    .line 1900
    .line 1901
    move-result v4

    .line 1902
    if-eqz v4, :cond_36

    .line 1903
    .line 1904
    sget-object v2, Lotn;->d:Lotn;

    .line 1905
    .line 1906
    goto :goto_24

    .line 1907
    :cond_36
    sget-object v4, Lotn;->c:Lotn;

    .line 1908
    .line 1909
    iget-object v4, v4, Lotn;->g:Ljava/lang/String;

    .line 1910
    .line 1911
    invoke-static {v2, v4}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1912
    .line 1913
    .line 1914
    move-result v4

    .line 1915
    if-eqz v4, :cond_37

    .line 1916
    .line 1917
    sget-object v2, Lotn;->c:Lotn;

    .line 1918
    .line 1919
    goto :goto_24

    .line 1920
    :cond_37
    sget-object v4, Lotn;->f:Lotn;

    .line 1921
    .line 1922
    iget-object v4, v4, Lotn;->g:Ljava/lang/String;

    .line 1923
    .line 1924
    invoke-static {v2, v4}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1925
    .line 1926
    .line 1927
    move-result v4

    .line 1928
    if-eqz v4, :cond_38

    .line 1929
    .line 1930
    sget-object v2, Lotn;->f:Lotn;

    .line 1931
    .line 1932
    goto :goto_24

    .line 1933
    :cond_38
    new-instance v4, Ljava/io/IOException;

    .line 1934
    .line 1935
    const-string v5, "Unexpected protocol: "

    .line 1936
    .line 1937
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1938
    .line 1939
    .line 1940
    move-result-object v2

    .line 1941
    invoke-direct {v4, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1942
    .line 1943
    .line 1944
    throw v4
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_7

    .line 1945
    :cond_39
    :try_start_29
    sget-object v2, Lotn;->b:Lotn;

    .line 1946
    .line 1947
    :goto_24
    iput-object v2, v7, Loup;->e:Lotn;
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_b

    .line 1948
    .line 1949
    :try_start_2a
    sget-object v2, Loxc;->b:Loxc;

    .line 1950
    .line 1951
    invoke-virtual {v2, v3}, Loxc;->j(Ljavax/net/ssl/SSLSocket;)V

    .line 1952
    .line 1953
    .line 1954
    iget-object v2, v7, Loup;->e:Lotn;

    .line 1955
    .line 1956
    sget-object v3, Lotn;->d:Lotn;
    :try_end_2a
    .catch Ljava/io/IOException; {:try_start_2a .. :try_end_2a} :catch_8
    .catchall {:try_start_2a .. :try_end_2a} :catchall_15

    .line 1957
    .line 1958
    if-ne v2, v3, :cond_3a

    .line 1959
    .line 1960
    :try_start_2b
    invoke-virtual {v7}, Loup;->m()V
    :try_end_2b
    .catch Ljava/io/IOException; {:try_start_2b .. :try_end_2b} :catch_6
    .catchall {:try_start_2b .. :try_end_2b} :catchall_15

    .line 1961
    .line 1962
    .line 1963
    goto :goto_25

    .line 1964
    :catch_6
    move-exception v0

    .line 1965
    move-object/from16 v8, p1

    .line 1966
    .line 1967
    move-object/from16 v15, p2

    .line 1968
    .line 1969
    move-object v2, v0

    .line 1970
    move-object/from16 v9, v24

    .line 1971
    .line 1972
    move-object/from16 v11, v26

    .line 1973
    .line 1974
    goto/16 :goto_2e

    .line 1975
    .line 1976
    :cond_3a
    :goto_25
    move/from16 v14, v17

    .line 1977
    .line 1978
    move/from16 v12, v25

    .line 1979
    .line 1980
    :goto_26
    :try_start_2c
    iget-object v2, v7, Loup;->a:Lotv;

    .line 1981
    .line 1982
    iget-object v3, v2, Lotv;->c:Ljava/net/InetSocketAddress;

    .line 1983
    .line 1984
    iget-object v2, v2, Lotv;->b:Ljava/net/Proxy;

    .line 1985
    .line 1986
    const-string v4, "inetSocketAddress"

    .line 1987
    .line 1988
    invoke-static {v3, v4}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1989
    .line 1990
    .line 1991
    const-string v3, "proxy"

    .line 1992
    .line 1993
    invoke-static {v2, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2c
    .catch Ljava/io/IOException; {:try_start_2c .. :try_end_2c} :catch_7
    .catchall {:try_start_2c .. :try_end_2c} :catchall_15

    .line 1994
    .line 1995
    .line 1996
    :goto_27
    :try_start_2d
    iget-object v2, v7, Loup;->a:Lotv;

    .line 1997
    .line 1998
    invoke-virtual {v2}, Lotv;->a()Z

    .line 1999
    .line 2000
    .line 2001
    move-result v2

    .line 2002
    if-eqz v2, :cond_3c

    .line 2003
    .line 2004
    iget-object v2, v7, Loup;->b:Ljava/net/Socket;

    .line 2005
    .line 2006
    if-eqz v2, :cond_3b

    .line 2007
    .line 2008
    goto :goto_28

    .line 2009
    :cond_3b
    const-string v2, "Too many tunnel connections attempted: 21"

    .line 2010
    .line 2011
    new-instance v3, Lous;

    .line 2012
    .line 2013
    new-instance v4, Ljava/net/ProtocolException;

    .line 2014
    .line 2015
    invoke-direct {v4, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 2016
    .line 2017
    .line 2018
    invoke-direct {v3, v4}, Lous;-><init>(Ljava/io/IOException;)V

    .line 2019
    .line 2020
    .line 2021
    throw v3

    .line 2022
    :cond_3c
    :goto_28
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2023
    .line 2024
    .line 2025
    move-result-wide v2

    .line 2026
    iput-wide v2, v7, Loup;->m:J
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_15

    .line 2027
    .line 2028
    :try_start_2e
    iget-object v2, v1, Loui;->b:Loum;

    .line 2029
    .line 2030
    const/4 v3, 0x0

    .line 2031
    iput-object v3, v2, Loum;->m:Loup;

    .line 2032
    .line 2033
    iget-object v2, v1, Loui;->b:Loum;

    .line 2034
    .line 2035
    iget-object v2, v2, Loum;->a:Lotm;

    .line 2036
    .line 2037
    iget-object v2, v2, Lotm;->z:Lftc;

    .line 2038
    .line 2039
    iget-object v3, v7, Loup;->a:Lotv;

    .line 2040
    .line 2041
    invoke-virtual {v2, v3}, Lftc;->O(Lotv;)V

    .line 2042
    .line 2043
    .line 2044
    iget-object v2, v1, Loui;->i:Lour;

    .line 2045
    .line 2046
    iget-object v3, v1, Loui;->a:Losn;

    .line 2047
    .line 2048
    iget-object v4, v1, Loui;->b:Loum;

    .line 2049
    .line 2050
    move-object/from16 v9, v24

    .line 2051
    .line 2052
    const/4 v5, 0x1

    .line 2053
    invoke-virtual {v2, v3, v4, v9, v5}, Lour;->a(Losn;Loum;Ljava/util/List;Z)Z

    .line 2054
    .line 2055
    .line 2056
    move-result v2

    .line 2057
    if-eqz v2, :cond_3d

    .line 2058
    .line 2059
    iget-object v2, v1, Loui;->b:Loum;

    .line 2060
    .line 2061
    iget-object v9, v2, Loum;->h:Loup;

    .line 2062
    .line 2063
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 2064
    .line 2065
    .line 2066
    move-object/from16 v11, v26

    .line 2067
    .line 2068
    iput-object v11, v1, Loui;->h:Lotv;

    .line 2069
    .line 2070
    invoke-virtual {v7}, Loup;->a()Ljava/net/Socket;

    .line 2071
    .line 2072
    .line 2073
    move-result-object v2

    .line 2074
    invoke-static {v2}, Loty;->r(Ljava/net/Socket;)V

    .line 2075
    .line 2076
    .line 2077
    invoke-static {v9}, Lotd;->c(Loup;)V

    .line 2078
    .line 2079
    .line 2080
    goto :goto_29

    .line 2081
    :cond_3d
    monitor-enter v7
    :try_end_2e
    .catch Lous; {:try_start_2e .. :try_end_2e} :catch_d
    .catch Ljava/io/IOException; {:try_start_2e .. :try_end_2e} :catch_c

    .line 2082
    :try_start_2f
    iget-object v2, v1, Loui;->i:Lour;

    .line 2083
    .line 2084
    sget-object v3, Loty;->a:[B

    .line 2085
    .line 2086
    iget-object v3, v2, Lour;->d:Lj$/util/concurrent/ConcurrentLinkedQueue;

    .line 2087
    .line 2088
    invoke-virtual {v3, v7}, Lj$/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 2089
    .line 2090
    .line 2091
    iget-object v3, v2, Lour;->b:Louc;

    .line 2092
    .line 2093
    iget-object v2, v2, Lour;->c:Louq;

    .line 2094
    .line 2095
    invoke-virtual {v3, v2}, Louc;->e(Loua;)V

    .line 2096
    .line 2097
    .line 2098
    iget-object v2, v1, Loui;->b:Loum;

    .line 2099
    .line 2100
    invoke-virtual {v2, v7}, Loum;->e(Loup;)V
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_a

    .line 2101
    .line 2102
    .line 2103
    :try_start_30
    monitor-exit v7

    .line 2104
    invoke-static {v7}, Lotd;->c(Loup;)V

    .line 2105
    .line 2106
    .line 2107
    move-object v9, v7

    .line 2108
    :goto_29
    sget-object v2, Loty;->a:[B

    .line 2109
    .line 2110
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2111
    .line 2112
    .line 2113
    move-result-wide v2

    .line 2114
    iget-object v4, v9, Loup;->b:Ljava/net/Socket;

    .line 2115
    .line 2116
    invoke-static {v4}, Logo;->b(Ljava/lang/Object;)V

    .line 2117
    .line 2118
    .line 2119
    iget-object v5, v9, Loup;->c:Ljava/net/Socket;

    .line 2120
    .line 2121
    invoke-static {v5}, Logo;->b(Ljava/lang/Object;)V

    .line 2122
    .line 2123
    .line 2124
    iget-object v6, v9, Loup;->g:Loyl;

    .line 2125
    .line 2126
    invoke-static {v6}, Logo;->b(Ljava/lang/Object;)V

    .line 2127
    .line 2128
    .line 2129
    invoke-virtual {v4}, Ljava/net/Socket;->isClosed()Z

    .line 2130
    .line 2131
    .line 2132
    move-result v4

    .line 2133
    if-nez v4, :cond_42

    .line 2134
    .line 2135
    invoke-virtual {v5}, Ljava/net/Socket;->isClosed()Z

    .line 2136
    .line 2137
    .line 2138
    move-result v4

    .line 2139
    if-nez v4, :cond_42

    .line 2140
    .line 2141
    invoke-virtual {v5}, Ljava/net/Socket;->isInputShutdown()Z

    .line 2142
    .line 2143
    .line 2144
    move-result v4

    .line 2145
    if-nez v4, :cond_42

    .line 2146
    .line 2147
    invoke-virtual {v5}, Ljava/net/Socket;->isOutputShutdown()Z

    .line 2148
    .line 2149
    .line 2150
    move-result v4

    .line 2151
    if-eqz v4, :cond_3e

    .line 2152
    .line 2153
    goto :goto_2c

    .line 2154
    :cond_3e
    iget-object v4, v9, Loup;->f:Lowj;

    .line 2155
    .line 2156
    if-eqz v4, :cond_3f

    .line 2157
    .line 2158
    invoke-virtual {v4, v2, v3}, Lowj;->m(J)Z

    .line 2159
    .line 2160
    .line 2161
    move-result v2

    .line 2162
    goto :goto_2a

    .line 2163
    :cond_3f
    monitor-enter v9
    :try_end_30
    .catch Lous; {:try_start_30 .. :try_end_30} :catch_d
    .catch Ljava/io/IOException; {:try_start_30 .. :try_end_30} :catch_c

    .line 2164
    :try_start_31
    iget-wide v7, v9, Loup;->m:J
    :try_end_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_9

    .line 2165
    .line 2166
    sub-long/2addr v2, v7

    .line 2167
    :try_start_32
    monitor-exit v9

    .line 2168
    const-wide v7, 0x2540be400L

    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    cmp-long v2, v2, v7

    .line 2174
    .line 2175
    if-ltz v2, :cond_40

    .line 2176
    .line 2177
    if-nez v23, :cond_40

    .line 2178
    .line 2179
    invoke-static {v5, v6}, Loty;->v(Ljava/net/Socket;Loyl;)Z

    .line 2180
    .line 2181
    .line 2182
    move-result v2

    .line 2183
    :goto_2a
    if-eqz v2, :cond_42

    .line 2184
    .line 2185
    :cond_40
    iget-object v2, v9, Loup;->c:Ljava/net/Socket;

    .line 2186
    .line 2187
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 2188
    .line 2189
    .line 2190
    iget-object v3, v9, Loup;->g:Loyl;

    .line 2191
    .line 2192
    invoke-static {v3}, Logo;->b(Ljava/lang/Object;)V

    .line 2193
    .line 2194
    .line 2195
    iget-object v4, v9, Loup;->h:Loyk;

    .line 2196
    .line 2197
    invoke-static {v4}, Logo;->b(Ljava/lang/Object;)V

    .line 2198
    .line 2199
    .line 2200
    iget-object v5, v9, Loup;->f:Lowj;

    .line 2201
    .line 2202
    if-eqz v5, :cond_41

    .line 2203
    .line 2204
    new-instance v2, Lowk;

    .line 2205
    .line 2206
    move-object/from16 v8, p1

    .line 2207
    .line 2208
    move-object/from16 v15, p2

    .line 2209
    .line 2210
    invoke-direct {v2, v8, v9, v15, v5}, Lowk;-><init>(Lotm;Loup;Lovb;Lowj;)V

    .line 2211
    .line 2212
    .line 2213
    goto :goto_2b

    .line 2214
    :cond_41
    move-object/from16 v8, p1

    .line 2215
    .line 2216
    move-object/from16 v15, p2

    .line 2217
    .line 2218
    iget v5, v15, Lovb;->d:I

    .line 2219
    .line 2220
    invoke-virtual {v2, v5}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 2221
    .line 2222
    .line 2223
    invoke-interface {v3}, Loyl;->a()Lozk;

    .line 2224
    .line 2225
    .line 2226
    move-result-object v2

    .line 2227
    iget v5, v15, Lovb;->d:I

    .line 2228
    .line 2229
    int-to-long v5, v5

    .line 2230
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2231
    .line 2232
    invoke-virtual {v2, v5, v6, v7}, Lozk;->n(JLjava/util/concurrent/TimeUnit;)Lozk;

    .line 2233
    .line 2234
    .line 2235
    invoke-interface {v4}, Loyk;->a()Lozk;

    .line 2236
    .line 2237
    .line 2238
    move-result-object v2

    .line 2239
    iget v5, v15, Lovb;->e:I

    .line 2240
    .line 2241
    int-to-long v5, v5

    .line 2242
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2243
    .line 2244
    invoke-virtual {v2, v5, v6, v7}, Lozk;->n(JLjava/util/concurrent/TimeUnit;)Lozk;

    .line 2245
    .line 2246
    .line 2247
    new-instance v2, Lovm;

    .line 2248
    .line 2249
    invoke-direct {v2, v8, v9, v3, v4}, Lovm;-><init>(Lotm;Loup;Loyl;Loyk;)V

    .line 2250
    .line 2251
    .line 2252
    :goto_2b
    return-object v2

    .line 2253
    :catchall_9
    move-exception v0

    .line 2254
    move-object v2, v0

    .line 2255
    monitor-exit v9

    .line 2256
    throw v2

    .line 2257
    :cond_42
    :goto_2c
    move-object/from16 v8, p1

    .line 2258
    .line 2259
    move-object/from16 v15, p2

    .line 2260
    .line 2261
    invoke-virtual {v9}, Loup;->e()V

    .line 2262
    .line 2263
    .line 2264
    iget-object v2, v1, Loui;->h:Lotv;

    .line 2265
    .line 2266
    if-nez v2, :cond_44

    .line 2267
    .line 2268
    iget-object v2, v1, Loui;->c:Lout;

    .line 2269
    .line 2270
    if-eqz v2, :cond_44

    .line 2271
    .line 2272
    invoke-virtual {v2}, Lout;->b()Z

    .line 2273
    .line 2274
    .line 2275
    move-result v2

    .line 2276
    if-nez v2, :cond_44

    .line 2277
    .line 2278
    iget-object v2, v1, Loui;->d:Louu;

    .line 2279
    .line 2280
    if-eqz v2, :cond_44

    .line 2281
    .line 2282
    invoke-virtual {v2}, Louu;->a()Z

    .line 2283
    .line 2284
    .line 2285
    move-result v2

    .line 2286
    if-eqz v2, :cond_43

    .line 2287
    .line 2288
    goto :goto_2d

    .line 2289
    :cond_43
    new-instance v2, Ljava/io/IOException;

    .line 2290
    .line 2291
    const-string v3, "exhausted all routes"

    .line 2292
    .line 2293
    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 2294
    .line 2295
    .line 2296
    throw v2

    .line 2297
    :cond_44
    :goto_2d
    move-object v2, v8

    .line 2298
    move-object v3, v15

    .line 2299
    move/from16 v7, v16

    .line 2300
    .line 2301
    move/from16 v4, v20

    .line 2302
    .line 2303
    move/from16 v5, v21

    .line 2304
    .line 2305
    move/from16 v6, v22

    .line 2306
    .line 2307
    move/from16 v8, v23

    .line 2308
    .line 2309
    goto/16 :goto_0

    .line 2310
    .line 2311
    :catchall_a
    move-exception v0

    .line 2312
    move-object v2, v0

    .line 2313
    monitor-exit v7

    .line 2314
    throw v2
    :try_end_32
    .catch Lous; {:try_start_32 .. :try_end_32} :catch_d
    .catch Ljava/io/IOException; {:try_start_32 .. :try_end_32} :catch_c

    .line 2315
    :catch_7
    move-exception v0

    .line 2316
    move-object/from16 v8, p1

    .line 2317
    .line 2318
    move-object/from16 v15, p2

    .line 2319
    .line 2320
    move-object/from16 v9, v24

    .line 2321
    .line 2322
    move-object/from16 v11, v26

    .line 2323
    .line 2324
    goto/16 :goto_39

    .line 2325
    .line 2326
    :catch_8
    move-exception v0

    .line 2327
    move-object/from16 v8, p1

    .line 2328
    .line 2329
    move-object/from16 v15, p2

    .line 2330
    .line 2331
    move-object/from16 v9, v24

    .line 2332
    .line 2333
    move-object/from16 v11, v26

    .line 2334
    .line 2335
    move-object v2, v0

    .line 2336
    :goto_2e
    move/from16 v14, v17

    .line 2337
    .line 2338
    move/from16 v17, v25

    .line 2339
    .line 2340
    goto/16 :goto_3e

    .line 2341
    .line 2342
    :catchall_b
    move-exception v0

    .line 2343
    move-object/from16 v8, p1

    .line 2344
    .line 2345
    move-object/from16 v15, p2

    .line 2346
    .line 2347
    move-object/from16 v9, v24

    .line 2348
    .line 2349
    move-object/from16 v11, v26

    .line 2350
    .line 2351
    goto :goto_32

    .line 2352
    :catchall_c
    move-exception v0

    .line 2353
    move-object/from16 v8, p1

    .line 2354
    .line 2355
    move-object/from16 v15, p2

    .line 2356
    .line 2357
    move-object/from16 v9, v24

    .line 2358
    .line 2359
    move-object/from16 v11, v26

    .line 2360
    .line 2361
    const/4 v6, 0x0

    .line 2362
    goto :goto_32

    .line 2363
    :catchall_d
    move-exception v0

    .line 2364
    move-object/from16 v15, p2

    .line 2365
    .line 2366
    goto :goto_31

    .line 2367
    :catchall_e
    move-exception v0

    .line 2368
    move-object/from16 v15, p2

    .line 2369
    .line 2370
    goto :goto_30

    .line 2371
    :catchall_f
    move-exception v0

    .line 2372
    move-object/from16 v15, p2

    .line 2373
    .line 2374
    goto :goto_2f

    .line 2375
    :catchall_10
    move-exception v0

    .line 2376
    move-object/from16 v15, p2

    .line 2377
    .line 2378
    move/from16 v20, v4

    .line 2379
    .line 2380
    :goto_2f
    move/from16 v21, v5

    .line 2381
    .line 2382
    :goto_30
    move/from16 v22, v6

    .line 2383
    .line 2384
    :goto_31
    move/from16 v17, v8

    .line 2385
    .line 2386
    move/from16 v25, v12

    .line 2387
    .line 2388
    move-object/from16 v9, v24

    .line 2389
    .line 2390
    move-object/from16 v11, v26

    .line 2391
    .line 2392
    const/4 v6, 0x0

    .line 2393
    move-object/from16 v8, p1

    .line 2394
    .line 2395
    :goto_32
    move-object v2, v0

    .line 2396
    :goto_33
    move/from16 v14, v17

    .line 2397
    .line 2398
    goto :goto_36

    .line 2399
    :catchall_11
    move-exception v0

    .line 2400
    move-object/from16 v8, p1

    .line 2401
    .line 2402
    move-object/from16 v15, p2

    .line 2403
    .line 2404
    move/from16 v20, v4

    .line 2405
    .line 2406
    move/from16 v21, v5

    .line 2407
    .line 2408
    move/from16 v22, v6

    .line 2409
    .line 2410
    move/from16 v25, v12

    .line 2411
    .line 2412
    move-object/from16 v9, v24

    .line 2413
    .line 2414
    move-object/from16 v11, v26

    .line 2415
    .line 2416
    const/4 v6, 0x0

    .line 2417
    :goto_34
    move-object v2, v0

    .line 2418
    goto :goto_35

    .line 2419
    :cond_45
    move-object/from16 v8, p1

    .line 2420
    .line 2421
    move-object/from16 v15, p2

    .line 2422
    .line 2423
    move/from16 v20, v4

    .line 2424
    .line 2425
    move/from16 v21, v5

    .line 2426
    .line 2427
    move/from16 v22, v6

    .line 2428
    .line 2429
    move/from16 v25, v12

    .line 2430
    .line 2431
    move-object/from16 v9, v24

    .line 2432
    .line 2433
    move-object/from16 v11, v26

    .line 2434
    .line 2435
    const/4 v6, 0x0

    .line 2436
    :try_start_33
    new-instance v2, Ljava/net/UnknownServiceException;

    .line 2437
    .line 2438
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getEnabledProtocols()[Ljava/lang/String;

    .line 2439
    .line 2440
    .line 2441
    move-result-object v4

    .line 2442
    invoke-static {v4}, Logo;->b(Ljava/lang/Object;)V

    .line 2443
    .line 2444
    .line 2445
    invoke-static {v4}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 2446
    .line 2447
    .line 2448
    move-result-object v4

    .line 2449
    const-string v5, "toString(...)"

    .line 2450
    .line 2451
    invoke-static {v4, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2452
    .line 2453
    .line 2454
    new-instance v5, Ljava/lang/StringBuilder;

    .line 2455
    .line 2456
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 2457
    .line 2458
    .line 2459
    const-string v12, "Unable to find acceptable protocols. isFallback="

    .line 2460
    .line 2461
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2462
    .line 2463
    .line 2464
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2465
    .line 2466
    .line 2467
    const-string v12, ", modes="

    .line 2468
    .line 2469
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2470
    .line 2471
    .line 2472
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2473
    .line 2474
    .line 2475
    const-string v12, ", supported protocols="

    .line 2476
    .line 2477
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2478
    .line 2479
    .line 2480
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2481
    .line 2482
    .line 2483
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2484
    .line 2485
    .line 2486
    move-result-object v4

    .line 2487
    invoke-direct {v2, v4}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 2488
    .line 2489
    .line 2490
    throw v2
    :try_end_33
    .catchall {:try_start_33 .. :try_end_33} :catchall_12

    .line 2491
    :catchall_12
    move-exception v0

    .line 2492
    goto :goto_34

    .line 2493
    :goto_35
    move/from16 v14, v18

    .line 2494
    .line 2495
    :goto_36
    move/from16 v12, v25

    .line 2496
    .line 2497
    goto :goto_38

    .line 2498
    :catchall_13
    move-exception v0

    .line 2499
    move-object/from16 v8, p1

    .line 2500
    .line 2501
    move-object/from16 v15, p2

    .line 2502
    .line 2503
    move/from16 v20, v4

    .line 2504
    .line 2505
    move/from16 v21, v5

    .line 2506
    .line 2507
    move/from16 v22, v6

    .line 2508
    .line 2509
    move-object/from16 v9, v24

    .line 2510
    .line 2511
    move-object/from16 v10, v25

    .line 2512
    .line 2513
    move-object/from16 v11, v26

    .line 2514
    .line 2515
    const/4 v6, 0x0

    .line 2516
    move-object v2, v0

    .line 2517
    :goto_37
    move/from16 v12, v17

    .line 2518
    .line 2519
    move/from16 v14, v18

    .line 2520
    .line 2521
    goto :goto_38

    .line 2522
    :catchall_14
    move-exception v0

    .line 2523
    move-object/from16 v8, p1

    .line 2524
    .line 2525
    move-object/from16 v15, p2

    .line 2526
    .line 2527
    move/from16 v20, v4

    .line 2528
    .line 2529
    move/from16 v21, v5

    .line 2530
    .line 2531
    move/from16 v22, v6

    .line 2532
    .line 2533
    move-object/from16 v9, v24

    .line 2534
    .line 2535
    move-object/from16 v10, v25

    .line 2536
    .line 2537
    move-object/from16 v11, v26

    .line 2538
    .line 2539
    const/4 v6, 0x0

    .line 2540
    move-object v2, v0

    .line 2541
    move/from16 v12, v17

    .line 2542
    .line 2543
    move/from16 v14, v18

    .line 2544
    .line 2545
    const/4 v3, 0x0

    .line 2546
    :goto_38
    if-eqz v3, :cond_46

    .line 2547
    .line 2548
    :try_start_34
    sget-object v4, Loxc;->b:Loxc;

    .line 2549
    .line 2550
    invoke-virtual {v4, v3}, Loxc;->j(Ljavax/net/ssl/SSLSocket;)V

    .line 2551
    .line 2552
    .line 2553
    goto :goto_3a

    .line 2554
    :catch_9
    move-exception v0

    .line 2555
    :goto_39
    move-object v2, v0

    .line 2556
    goto :goto_3b

    .line 2557
    :cond_46
    :goto_3a
    if-eqz v3, :cond_47

    .line 2558
    .line 2559
    invoke-static {v3}, Loty;->r(Ljava/net/Socket;)V

    .line 2560
    .line 2561
    .line 2562
    :cond_47
    throw v2
    :try_end_34
    .catch Ljava/io/IOException; {:try_start_34 .. :try_end_34} :catch_9
    .catchall {:try_start_34 .. :try_end_34} :catchall_15

    .line 2563
    :goto_3b
    move/from16 v17, v12

    .line 2564
    .line 2565
    goto :goto_3e

    .line 2566
    :catch_a
    move-exception v0

    .line 2567
    move-object/from16 v8, p1

    .line 2568
    .line 2569
    move-object/from16 v15, p2

    .line 2570
    .line 2571
    move/from16 v20, v4

    .line 2572
    .line 2573
    move/from16 v21, v5

    .line 2574
    .line 2575
    move/from16 v22, v6

    .line 2576
    .line 2577
    move-object/from16 v9, v24

    .line 2578
    .line 2579
    move-object/from16 v10, v25

    .line 2580
    .line 2581
    move-object/from16 v11, v26

    .line 2582
    .line 2583
    const/4 v6, 0x0

    .line 2584
    goto :goto_3c

    .line 2585
    :catch_b
    move-exception v0

    .line 2586
    move/from16 v20, v4

    .line 2587
    .line 2588
    move/from16 v21, v5

    .line 2589
    .line 2590
    move/from16 v22, v6

    .line 2591
    .line 2592
    move/from16 v23, v8

    .line 2593
    .line 2594
    move/from16 v18, v14

    .line 2595
    .line 2596
    move-object/from16 v19, v15

    .line 2597
    .line 2598
    const/4 v6, 0x0

    .line 2599
    move-object v8, v2

    .line 2600
    move-object v15, v3

    .line 2601
    :goto_3c
    move-object v2, v0

    .line 2602
    :goto_3d
    move/from16 v14, v18

    .line 2603
    .line 2604
    :goto_3e
    :try_start_35
    iget-object v3, v7, Loup;->c:Ljava/net/Socket;

    .line 2605
    .line 2606
    if-eqz v3, :cond_48

    .line 2607
    .line 2608
    invoke-static {v3}, Loty;->r(Ljava/net/Socket;)V

    .line 2609
    .line 2610
    .line 2611
    :cond_48
    iget-object v3, v7, Loup;->b:Ljava/net/Socket;

    .line 2612
    .line 2613
    if-eqz v3, :cond_49

    .line 2614
    .line 2615
    invoke-static {v3}, Loty;->r(Ljava/net/Socket;)V

    .line 2616
    .line 2617
    .line 2618
    :cond_49
    const/4 v3, 0x0

    .line 2619
    iput-object v3, v7, Loup;->c:Ljava/net/Socket;

    .line 2620
    .line 2621
    iput-object v3, v7, Loup;->b:Ljava/net/Socket;

    .line 2622
    .line 2623
    iput-object v3, v7, Loup;->g:Loyl;

    .line 2624
    .line 2625
    iput-object v3, v7, Loup;->h:Loyk;

    .line 2626
    .line 2627
    iput-object v3, v7, Loup;->d:Lotg;

    .line 2628
    .line 2629
    iput-object v3, v7, Loup;->e:Lotn;

    .line 2630
    .line 2631
    iput-object v3, v7, Loup;->f:Lowj;

    .line 2632
    .line 2633
    const/4 v3, 0x1

    .line 2634
    iput v3, v7, Loup;->k:I

    .line 2635
    .line 2636
    iget-object v4, v7, Loup;->a:Lotv;

    .line 2637
    .line 2638
    iget-object v5, v4, Lotv;->c:Ljava/net/InetSocketAddress;

    .line 2639
    .line 2640
    iget-object v4, v4, Lotv;->b:Ljava/net/Proxy;

    .line 2641
    .line 2642
    const-string v12, "inetSocketAddress"

    .line 2643
    .line 2644
    invoke-static {v5, v12}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2645
    .line 2646
    .line 2647
    const-string v5, "proxy"

    .line 2648
    .line 2649
    invoke-static {v4, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2650
    .line 2651
    .line 2652
    if-nez v19, :cond_4a

    .line 2653
    .line 2654
    new-instance v4, Lous;

    .line 2655
    .line 2656
    invoke-direct {v4, v2}, Lous;-><init>(Ljava/io/IOException;)V

    .line 2657
    .line 2658
    .line 2659
    goto :goto_3f

    .line 2660
    :cond_4a
    move-object/from16 v4, v19

    .line 2661
    .line 2662
    iget-object v5, v4, Lous;->a:Ljava/io/IOException;

    .line 2663
    .line 2664
    invoke-static {v5, v2}, Lobr;->m(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 2665
    .line 2666
    .line 2667
    iput-object v2, v4, Lous;->b:Ljava/io/IOException;

    .line 2668
    .line 2669
    :goto_3f
    if-eqz v16, :cond_4c

    .line 2670
    .line 2671
    if-eqz v14, :cond_4c

    .line 2672
    .line 2673
    instance-of v5, v2, Ljava/net/ProtocolException;

    .line 2674
    .line 2675
    if-nez v5, :cond_4c

    .line 2676
    .line 2677
    instance-of v5, v2, Ljava/io/InterruptedIOException;

    .line 2678
    .line 2679
    if-nez v5, :cond_4c

    .line 2680
    .line 2681
    instance-of v5, v2, Ljavax/net/ssl/SSLHandshakeException;

    .line 2682
    .line 2683
    if-eqz v5, :cond_4b

    .line 2684
    .line 2685
    invoke-virtual {v2}, Ljava/io/IOException;->getCause()Ljava/lang/Throwable;

    .line 2686
    .line 2687
    .line 2688
    move-result-object v5

    .line 2689
    instance-of v5, v5, Ljava/security/cert/CertificateException;

    .line 2690
    .line 2691
    if-nez v5, :cond_4c

    .line 2692
    .line 2693
    :cond_4b
    instance-of v5, v2, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 2694
    .line 2695
    if-nez v5, :cond_4c

    .line 2696
    .line 2697
    instance-of v2, v2, Ljavax/net/ssl/SSLException;

    .line 2698
    .line 2699
    if-eqz v2, :cond_4c

    .line 2700
    .line 2701
    move v13, v3

    .line 2702
    move-object v2, v8

    .line 2703
    move-object v3, v15

    .line 2704
    move/from16 v5, v21

    .line 2705
    .line 2706
    move/from16 v6, v22

    .line 2707
    .line 2708
    move/from16 v8, v23

    .line 2709
    .line 2710
    move-object v15, v4

    .line 2711
    move/from16 v4, v20

    .line 2712
    .line 2713
    goto/16 :goto_12

    .line 2714
    .line 2715
    :cond_4c
    throw v4

    .line 2716
    :cond_4d
    const-string v2, "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"

    .line 2717
    .line 2718
    new-instance v3, Lous;

    .line 2719
    .line 2720
    new-instance v4, Ljava/net/UnknownServiceException;

    .line 2721
    .line 2722
    invoke-direct {v4, v2}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 2723
    .line 2724
    .line 2725
    invoke-direct {v3, v4}, Lous;-><init>(Ljava/io/IOException;)V

    .line 2726
    .line 2727
    .line 2728
    throw v3

    .line 2729
    :cond_4e
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 2730
    .line 2731
    const-string v3, "already connected"

    .line 2732
    .line 2733
    invoke-direct {v2, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2734
    .line 2735
    .line 2736
    throw v2
    :try_end_35
    .catchall {:try_start_35 .. :try_end_35} :catchall_15

    .line 2737
    :catchall_15
    move-exception v0

    .line 2738
    move-object v2, v0

    .line 2739
    :try_start_36
    iget-object v3, v1, Loui;->b:Loum;

    .line 2740
    .line 2741
    const/4 v4, 0x0

    .line 2742
    iput-object v4, v3, Loum;->m:Loup;

    .line 2743
    .line 2744
    throw v2

    .line 2745
    :cond_4f
    new-instance v2, Ljava/io/IOException;

    .line 2746
    .line 2747
    const-string v3, "Canceled"

    .line 2748
    .line 2749
    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 2750
    .line 2751
    .line 2752
    throw v2

    .line 2753
    :cond_50
    new-instance v2, Ljava/util/NoSuchElementException;

    .line 2754
    .line 2755
    invoke-direct {v2}, Ljava/util/NoSuchElementException;-><init>()V

    .line 2756
    .line 2757
    .line 2758
    throw v2

    .line 2759
    :cond_51
    new-instance v2, Ljava/io/IOException;

    .line 2760
    .line 2761
    const-string v3, "Canceled"

    .line 2762
    .line 2763
    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 2764
    .line 2765
    .line 2766
    throw v2
    :try_end_36
    .catch Lous; {:try_start_36 .. :try_end_36} :catch_d
    .catch Ljava/io/IOException; {:try_start_36 .. :try_end_36} :catch_c

    .line 2767
    :catch_c
    move-exception v0

    .line 2768
    move-object v2, v0

    .line 2769
    invoke-virtual {v1, v2}, Loui;->b(Ljava/io/IOException;)V

    .line 2770
    .line 2771
    .line 2772
    new-instance v1, Lous;

    .line 2773
    .line 2774
    invoke-direct {v1, v2}, Lous;-><init>(Ljava/io/IOException;)V

    .line 2775
    .line 2776
    .line 2777
    throw v1

    .line 2778
    :catch_d
    move-exception v0

    .line 2779
    move-object v2, v0

    .line 2780
    iget-object v3, v2, Lous;->b:Ljava/io/IOException;

    .line 2781
    .line 2782
    invoke-virtual {v1, v3}, Loui;->b(Ljava/io/IOException;)V

    .line 2783
    .line 2784
    .line 2785
    throw v2
.end method

.method public final b(Ljava/io/IOException;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Loui;->h:Lotv;

    .line 8
    .line 9
    instance-of v0, p1, Loww;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Loww;

    .line 15
    .line 16
    iget-object v0, v0, Loww;->a:Lovo;

    .line 17
    .line 18
    sget-object v1, Lovo;->h:Lovo;

    .line 19
    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget p1, p0, Loui;->e:I

    .line 24
    .line 25
    add-int/lit8 p1, p1, 0x1

    .line 26
    .line 27
    iput p1, p0, Loui;->e:I

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    :goto_0
    instance-of p1, p1, Lovn;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    iget p1, p0, Loui;->f:I

    .line 35
    .line 36
    add-int/lit8 p1, p1, 0x1

    .line 37
    .line 38
    iput p1, p0, Loui;->f:I

    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget p1, p0, Loui;->g:I

    .line 42
    .line 43
    add-int/lit8 p1, p1, 0x1

    .line 44
    .line 45
    iput p1, p0, Loui;->g:I

    .line 46
    .line 47
    return-void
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

.method public final c(Lotj;)Z
    .locals 2

    .line 1
    iget-object p0, p0, Loui;->a:Losn;

    .line 2
    .line 3
    iget-object p0, p0, Losn;->i:Lotj;

    .line 4
    .line 5
    iget v0, p1, Lotj;->d:I

    .line 6
    .line 7
    iget v1, p0, Lotj;->d:I

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p1, p1, Lotj;->c:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p0, p0, Lotj;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p1, p0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
    .line 25
.end method
