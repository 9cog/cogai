.class final Leoz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ledl;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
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


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lnfk;

    .line 2
    .line 3
    new-instance p0, Leow;

    .line 4
    .line 5
    invoke-direct {p0}, Leow;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Leow;->a(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Leow;->e(Z)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v1}, Leow;->c(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Leow;->d(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1}, Leow;->b(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v1}, Leow;->f(Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v1}, Leow;->g(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1}, Leow;->h(Z)V

    .line 32
    .line 33
    .line 34
    iget-boolean v1, p1, Lnfk;->a:Z

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Leow;->a(Z)V

    .line 37
    .line 38
    .line 39
    iget-boolean v1, p1, Lnfk;->e:Z

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Leow;->e(Z)V

    .line 42
    .line 43
    .line 44
    iget-boolean v1, p1, Lnfk;->c:Z

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Leow;->c(Z)V

    .line 47
    .line 48
    .line 49
    iget-boolean v1, p1, Lnfk;->d:Z

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Leow;->d(Z)V

    .line 52
    .line 53
    .line 54
    iget-boolean v1, p1, Lnfk;->b:Z

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Leow;->b(Z)V

    .line 57
    .line 58
    .line 59
    sget v1, Lus;->a:I

    .line 60
    .line 61
    invoke-virtual {p0, v0}, Leow;->f(Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v0}, Leow;->g(Z)V

    .line 65
    .line 66
    .line 67
    iget-boolean p1, p1, Lnfk;->h:Z

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Leow;->h(Z)V

    .line 70
    .line 71
    .line 72
    iget-byte p1, p0, Leow;->i:B

    .line 73
    .line 74
    const/4 v1, -0x1

    .line 75
    if-eq p1, v1, :cond_8

    .line 76
    .line 77
    new-instance p1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-byte v1, p0, Leow;->i:B

    .line 83
    .line 84
    and-int/2addr v0, v1

    .line 85
    if-nez v0, :cond_0

    .line 86
    .line 87
    const-string v0, " downloadJobEnabled"

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    :cond_0
    iget-byte v0, p0, Leow;->i:B

    .line 93
    .line 94
    and-int/lit8 v0, v0, 0x2

    .line 95
    .line 96
    if-nez v0, :cond_1

    .line 97
    .line 98
    const-string v0, " requireWifiByDefault"

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    :cond_1
    iget-byte v0, p0, Leow;->i:B

    .line 104
    .line 105
    and-int/lit8 v0, v0, 0x4

    .line 106
    .line 107
    if-nez v0, :cond_2

    .line 108
    .line 109
    const-string v0, " requireChargingByDefault"

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    :cond_2
    iget-byte v0, p0, Leow;->i:B

    .line 115
    .line 116
    and-int/lit8 v0, v0, 0x8

    .line 117
    .line 118
    if-nez v0, :cond_3

    .line 119
    .line 120
    const-string v0, " requireIdleByDefault"

    .line 121
    .line 122
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    :cond_3
    iget-byte v0, p0, Leow;->i:B

    .line 126
    .line 127
    and-int/lit8 v0, v0, 0x10

    .line 128
    .line 129
    if-nez v0, :cond_4

    .line 130
    .line 131
    const-string v0, " requireBatteryNotLowByDefault"

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    :cond_4
    iget-byte v0, p0, Leow;->i:B

    .line 137
    .line 138
    and-int/lit8 v0, v0, 0x20

    .line 139
    .line 140
    if-nez v0, :cond_5

    .line 141
    .line 142
    const-string v0, " useAstreaHttpDownloaderTransport"

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    :cond_5
    iget-byte v0, p0, Leow;->i:B

    .line 148
    .line 149
    and-int/lit8 v0, v0, 0x40

    .line 150
    .line 151
    if-nez v0, :cond_6

    .line 152
    .line 153
    const-string v0, " useAstreaPirDownloaderTransport"

    .line 154
    .line 155
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    :cond_6
    iget-byte p0, p0, Leow;->i:B

    .line 159
    .line 160
    and-int/lit16 p0, p0, 0x80

    .line 161
    .line 162
    if-nez p0, :cond_7

    .line 163
    .line 164
    const-string p0, " useLoggingListener"

    .line 165
    .line 166
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    const-string v0, "Missing required properties:"

    .line 176
    .line 177
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw p0

    .line 185
    :cond_8
    new-instance p1, Leox;

    .line 186
    .line 187
    iget-boolean v1, p0, Leow;->a:Z

    .line 188
    .line 189
    iget-boolean v2, p0, Leow;->b:Z

    .line 190
    .line 191
    iget-boolean v3, p0, Leow;->c:Z

    .line 192
    .line 193
    iget-boolean v4, p0, Leow;->d:Z

    .line 194
    .line 195
    iget-boolean v5, p0, Leow;->e:Z

    .line 196
    .line 197
    iget-boolean v6, p0, Leow;->f:Z

    .line 198
    .line 199
    iget-boolean v7, p0, Leow;->g:Z

    .line 200
    .line 201
    iget-boolean v8, p0, Leow;->h:Z

    .line 202
    .line 203
    move-object v0, p1

    .line 204
    invoke-direct/range {v0 .. v8}, Leox;-><init>(ZZZZZZZZ)V

    .line 205
    .line 206
    .line 207
    return-object p1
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
