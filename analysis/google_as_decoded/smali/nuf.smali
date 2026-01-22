.class public final synthetic Lnuf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnih;


# instance fields
.field public final synthetic a:Lnun;

.field public final synthetic b:Lnum;


# direct methods
.method public synthetic constructor <init>(Lnun;Lnum;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lnuf;->a:Lnun;

    .line 5
    .line 6
    iput-object p2, p0, Lnuf;->b:Lnum;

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
.method public final a(Lngj;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lnuf;->a:Lnun;

    .line 2
    .line 3
    iget-object v1, v0, Lnun;->h:Ljava/util/Map;

    .line 4
    .line 5
    iget-object p0, p0, Lnuf;->b:Lnum;

    .line 6
    .line 7
    iget-object v2, p0, Lnum;->a:Lnif;

    .line 8
    .line 9
    invoke-static {v2}, Lnun;->k(Lnif;)Ljava/net/SocketAddress;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eq p0, v1, :cond_0

    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    iget-object v1, p1, Lngj;->a:Lngi;

    .line 22
    .line 23
    sget-object v2, Lngi;->e:Lngi;

    .line 24
    .line 25
    if-eq v1, v2, :cond_11

    .line 26
    .line 27
    sget-object v2, Lngi;->d:Lngi;

    .line 28
    .line 29
    if-ne v1, v2, :cond_1

    .line 30
    .line 31
    iget-object v2, p0, Lnum;->b:Lngi;

    .line 32
    .line 33
    sget-object v3, Lngi;->b:Lngi;

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object v2, v0, Lnun;->g:Lnia;

    .line 38
    .line 39
    invoke-virtual {v2}, Lnia;->e()V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-virtual {p0, v1}, Lnum;->b(Lngi;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, v0, Lnun;->l:Lngi;

    .line 46
    .line 47
    sget-object v3, Lngi;->c:Lngi;

    .line 48
    .line 49
    if-eq v2, v3, :cond_2

    .line 50
    .line 51
    iget-object v2, v0, Lnun;->m:Lngi;

    .line 52
    .line 53
    if-ne v2, v3, :cond_3

    .line 54
    .line 55
    :cond_2
    sget-object v2, Lngi;->a:Lngi;

    .line 56
    .line 57
    if-eq v1, v2, :cond_11

    .line 58
    .line 59
    sget-object v2, Lngi;->d:Lngi;

    .line 60
    .line 61
    if-eq v1, v2, :cond_10

    .line 62
    .line 63
    :cond_3
    invoke-virtual {v1}, Lngi;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_f

    .line 68
    .line 69
    const/4 v3, 0x1

    .line 70
    if-eq v2, v3, :cond_b

    .line 71
    .line 72
    const/4 v4, 0x2

    .line 73
    if-eq v2, v4, :cond_5

    .line 74
    .line 75
    const/4 p0, 0x3

    .line 76
    if-ne v2, p0, :cond_4

    .line 77
    .line 78
    iget-object p0, v0, Lnun;->i:Lnui;

    .line 79
    .line 80
    invoke-virtual {p0}, Lnui;->c()V

    .line 81
    .line 82
    .line 83
    sget-object p0, Lngi;->d:Lngi;

    .line 84
    .line 85
    iput-object p0, v0, Lnun;->l:Lngi;

    .line 86
    .line 87
    new-instance p1, Lnul;

    .line 88
    .line 89
    invoke-direct {p1, v0, v0}, Lnul;-><init>(Lnun;Lnun;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, p0, p1}, Lnun;->h(Lngi;Lnig;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string v0, "Unsupported state:"

    .line 103
    .line 104
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_5
    iget-object v1, v0, Lnun;->i:Lnui;

    .line 113
    .line 114
    invoke-virtual {v1}, Lnui;->f()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_7

    .line 119
    .line 120
    iget-object v1, v0, Lnun;->h:Ljava/util/Map;

    .line 121
    .line 122
    iget-object v2, v0, Lnun;->i:Lnui;

    .line 123
    .line 124
    invoke-virtual {v2}, Lnui;->b()Ljava/net/SocketAddress;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-ne v1, p0, :cond_7

    .line 133
    .line 134
    iget-object p0, v0, Lnun;->i:Lnui;

    .line 135
    .line 136
    invoke-virtual {p0}, Lnui;->e()Z

    .line 137
    .line 138
    .line 139
    move-result p0

    .line 140
    if-eqz p0, :cond_6

    .line 141
    .line 142
    invoke-virtual {v0}, Lnun;->f()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, Lnii;->d()V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_6
    invoke-virtual {v0}, Lnun;->g()V

    .line 150
    .line 151
    .line 152
    :cond_7
    :goto_0
    iget-object p0, v0, Lnun;->h:Ljava/util/Map;

    .line 153
    .line 154
    iget-object v1, v0, Lnun;->i:Lnui;

    .line 155
    .line 156
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    iget v1, v1, Lnui;->a:I

    .line 161
    .line 162
    if-lt p0, v1, :cond_11

    .line 163
    .line 164
    iget-object p0, v0, Lnun;->h:Ljava/util/Map;

    .line 165
    .line 166
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    :cond_8
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_9

    .line 179
    .line 180
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    check-cast v1, Lnum;

    .line 185
    .line 186
    iget-boolean v1, v1, Lnum;->c:Z

    .line 187
    .line 188
    if-nez v1, :cond_8

    .line 189
    .line 190
    goto/16 :goto_2

    .line 191
    .line 192
    :cond_9
    sget-object p0, Lngi;->c:Lngi;

    .line 193
    .line 194
    iput-object p0, v0, Lnun;->l:Lngi;

    .line 195
    .line 196
    iget-object p1, p1, Lngj;->b:Lnkf;

    .line 197
    .line 198
    new-instance v1, Lnuk;

    .line 199
    .line 200
    invoke-static {p1}, Lnic;->b(Lnkf;)Lnic;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-direct {v1, p1}, Lnuk;-><init>(Lnic;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, p0, v1}, Lnun;->h(Lngi;Lnig;)V

    .line 208
    .line 209
    .line 210
    iget p0, v0, Lnun;->j:I

    .line 211
    .line 212
    add-int/2addr p0, v3

    .line 213
    iput p0, v0, Lnun;->j:I

    .line 214
    .line 215
    iget-object p1, v0, Lnun;->i:Lnui;

    .line 216
    .line 217
    iget p1, p1, Lnui;->a:I

    .line 218
    .line 219
    if-ge p0, p1, :cond_a

    .line 220
    .line 221
    iget-boolean p0, v0, Lnun;->k:Z

    .line 222
    .line 223
    if-eqz p0, :cond_11

    .line 224
    .line 225
    :cond_a
    const/4 p0, 0x0

    .line 226
    iput-boolean p0, v0, Lnun;->k:Z

    .line 227
    .line 228
    iput p0, v0, Lnun;->j:I

    .line 229
    .line 230
    iget-object p0, v0, Lnun;->g:Lnia;

    .line 231
    .line 232
    invoke-virtual {p0}, Lnia;->e()V

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :cond_b
    iget-object p1, v0, Lnun;->q:Lpar;

    .line 237
    .line 238
    const/4 v1, 0x0

    .line 239
    if-eqz p1, :cond_c

    .line 240
    .line 241
    invoke-virtual {p1}, Lpar;->h()V

    .line 242
    .line 243
    .line 244
    iput-object v1, v0, Lnun;->q:Lpar;

    .line 245
    .line 246
    :cond_c
    iput-object v1, v0, Lnun;->o:Lnqr;

    .line 247
    .line 248
    invoke-virtual {v0}, Lnun;->f()V

    .line 249
    .line 250
    .line 251
    iget-object p1, v0, Lnun;->h:Ljava/util/Map;

    .line 252
    .line 253
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    :cond_d
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    if-eqz v1, :cond_e

    .line 266
    .line 267
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    check-cast v1, Lnum;

    .line 272
    .line 273
    iget-object v2, v1, Lnum;->a:Lnif;

    .line 274
    .line 275
    iget-object v3, p0, Lnum;->a:Lnif;

    .line 276
    .line 277
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    if-nez v2, :cond_d

    .line 282
    .line 283
    iget-object v1, v1, Lnum;->a:Lnif;

    .line 284
    .line 285
    invoke-virtual {v1}, Lnif;->b()V

    .line 286
    .line 287
    .line 288
    goto :goto_1

    .line 289
    :cond_e
    iget-object p1, v0, Lnun;->h:Ljava/util/Map;

    .line 290
    .line 291
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 292
    .line 293
    .line 294
    sget-object p1, Lngi;->b:Lngi;

    .line 295
    .line 296
    invoke-virtual {p0, p1}, Lnum;->b(Lngi;)V

    .line 297
    .line 298
    .line 299
    iget-object p1, v0, Lnun;->h:Ljava/util/Map;

    .line 300
    .line 301
    iget-object v1, p0, Lnum;->a:Lnif;

    .line 302
    .line 303
    invoke-static {v1}, Lnun;->k(Lnif;)Ljava/net/SocketAddress;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    invoke-interface {p1, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    iget-object p1, v0, Lnun;->i:Lnui;

    .line 311
    .line 312
    iget-object v1, p0, Lnum;->a:Lnif;

    .line 313
    .line 314
    invoke-static {v1}, Lnun;->k(Lnif;)Ljava/net/SocketAddress;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {p1, v1}, Lnui;->g(Ljava/net/SocketAddress;)Z

    .line 319
    .line 320
    .line 321
    sget-object p1, Lngi;->b:Lngi;

    .line 322
    .line 323
    iput-object p1, v0, Lnun;->l:Lngi;

    .line 324
    .line 325
    invoke-virtual {v0, p0}, Lnun;->i(Lnum;)V

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :cond_f
    sget-object p0, Lngi;->a:Lngi;

    .line 330
    .line 331
    iput-object p0, v0, Lnun;->l:Lngi;

    .line 332
    .line 333
    new-instance p1, Lnuk;

    .line 334
    .line 335
    sget-object v1, Lnic;->a:Lnic;

    .line 336
    .line 337
    invoke-direct {p1, v1}, Lnuk;-><init>(Lnic;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0, p0, p1}, Lnun;->h(Lngi;Lnig;)V

    .line 341
    .line 342
    .line 343
    return-void

    .line 344
    :cond_10
    invoke-virtual {v0}, Lnii;->d()V

    .line 345
    .line 346
    .line 347
    :cond_11
    :goto_2
    return-void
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
