.class final Lezu;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field final synthetic e:Lezy;

.field private synthetic f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lezy;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lezu;->e:Lezy;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Loob;

    .line 2
    .line 3
    check-cast p2, Loei;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Locn;->a:Locn;

    .line 10
    .line 11
    check-cast p0, Lezu;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lezu;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Loeq;->a:Loeq;

    .line 4
    .line 5
    iget v2, v0, Lezu;->d:I

    .line 6
    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    iget-object v2, v0, Lezu;->c:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v3, v0, Lezu;->b:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v4, v0, Lezu;->a:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v5, v0, Lezu;->f:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v5, Loob;

    .line 18
    .line 19
    invoke-static/range {p1 .. p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    move-object/from16 v20, v3

    .line 23
    .line 24
    move-object v3, v2

    .line 25
    move-object/from16 v2, v20

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static/range {p1 .. p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, v0, Lezu;->f:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v2, Loob;

    .line 34
    .line 35
    sget-object v3, Lezy;->a:Lj$/time/Duration;

    .line 36
    .line 37
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Lj$/time/Instant;->toEpochMilli()J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    iget-object v5, v0, Lezu;->e:Lezy;

    .line 46
    .line 47
    sget-object v6, Lews;->a:Lews;

    .line 48
    .line 49
    iget-object v6, v6, Lews;->u:Lj$/time/Duration;

    .line 50
    .line 51
    invoke-virtual {v6}, Lj$/time/Duration;->toMillis()J

    .line 52
    .line 53
    .line 54
    move-result-wide v6

    .line 55
    sub-long v6, v3, v6

    .line 56
    .line 57
    iget-object v5, v5, Lezy;->e:Landroid/app/usage/UsageStatsManager;

    .line 58
    .line 59
    invoke-virtual {v5, v6, v7, v3, v4}, Landroid/app/usage/UsageStatsManager;->queryEvents(JJ)Landroid/app/usage/UsageEvents;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    new-instance v4, Landroid/app/usage/UsageEvents$Event;

    .line 64
    .line 65
    invoke-direct {v4}, Landroid/app/usage/UsageEvents$Event;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v5, Landroid/app/usage/UsageEvents$Event;

    .line 69
    .line 70
    invoke-direct {v5}, Landroid/app/usage/UsageEvents$Event;-><init>()V

    .line 71
    .line 72
    .line 73
    move-object/from16 v20, v5

    .line 74
    .line 75
    move-object v5, v2

    .line 76
    move-object/from16 v2, v20

    .line 77
    .line 78
    move-object/from16 v21, v4

    .line 79
    .line 80
    move-object v4, v3

    .line 81
    move-object/from16 v3, v21

    .line 82
    .line 83
    :goto_0
    move-object v6, v4

    .line 84
    check-cast v6, Landroid/app/usage/UsageEvents;

    .line 85
    .line 86
    invoke-virtual {v6}, Landroid/app/usage/UsageEvents;->hasNextEvent()Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_7

    .line 91
    .line 92
    move-object v7, v3

    .line 93
    check-cast v7, Landroid/app/usage/UsageEvents$Event;

    .line 94
    .line 95
    invoke-virtual {v6, v7}, Landroid/app/usage/UsageEvents;->getNextEvent(Landroid/app/usage/UsageEvents$Event;)Z

    .line 96
    .line 97
    .line 98
    const-string v6, "<this>"

    .line 99
    .line 100
    invoke-static {v3, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const-string v6, "priorEvent"

    .line 104
    .line 105
    invoke-static {v2, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    move-object v6, v2

    .line 109
    check-cast v6, Landroid/app/usage/UsageEvents$Event;

    .line 110
    .line 111
    invoke-virtual {v6}, Landroid/app/usage/UsageEvents$Event;->getPackageName()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    const-string v8, "com.google.android.apps.nexuslauncher"

    .line 116
    .line 117
    invoke-static {v6, v8}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    const/4 v9, 0x0

    .line 122
    const/4 v10, 0x1

    .line 123
    if-eqz v6, :cond_2

    .line 124
    .line 125
    invoke-virtual {v7}, Landroid/app/usage/UsageEvents$Event;->getPackageName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-static {v6, v8}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    if-nez v6, :cond_2

    .line 134
    .line 135
    move v6, v10

    .line 136
    goto :goto_1

    .line 137
    :cond_2
    move v6, v9

    .line 138
    :goto_1
    invoke-virtual {v7}, Landroid/app/usage/UsageEvents$Event;->getEventType()I

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    if-eq v8, v10, :cond_3

    .line 143
    .line 144
    invoke-virtual {v7}, Landroid/app/usage/UsageEvents$Event;->getEventType()I

    .line 145
    .line 146
    .line 147
    move-result v8

    .line 148
    const/16 v11, 0x8

    .line 149
    .line 150
    if-ne v8, v11, :cond_4

    .line 151
    .line 152
    :cond_3
    move v9, v10

    .line 153
    :cond_4
    if-eqz v6, :cond_0

    .line 154
    .line 155
    if-eqz v9, :cond_0

    .line 156
    .line 157
    iget-object v6, v0, Lezu;->e:Lezy;

    .line 158
    .line 159
    sget-object v8, Lewe;->e:Lewe;

    .line 160
    .line 161
    iget-object v8, v8, Lewe;->s:Ljava/lang/String;

    .line 162
    .line 163
    sget-object v9, Lezy;->a:Lj$/time/Duration;

    .line 164
    .line 165
    invoke-virtual {v7}, Landroid/app/usage/UsageEvents$Event;->getShortcutId()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    const-string v11, "getPackageName(...)"

    .line 170
    .line 171
    if-eqz v9, :cond_5

    .line 172
    .line 173
    new-instance v6, Lewi;

    .line 174
    .line 175
    sget-object v13, Levx;->c:Levx;

    .line 176
    .line 177
    invoke-virtual {v7}, Landroid/app/usage/UsageEvents$Event;->getPackageName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v14

    .line 181
    invoke-static {v14, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7}, Landroid/app/usage/UsageEvents$Event;->getShortcutId()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v15

    .line 188
    const-string v9, "getShortcutId(...)"

    .line 189
    .line 190
    invoke-static {v15, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    .line 194
    .line 195
    .line 196
    move-result-object v9

    .line 197
    invoke-virtual {v9}, Landroid/os/UserHandle;->getIdentifier()I

    .line 198
    .line 199
    .line 200
    move-result v16

    .line 201
    const/16 v18, 0x0

    .line 202
    .line 203
    const/16 v19, 0x30

    .line 204
    .line 205
    const/16 v17, 0x0

    .line 206
    .line 207
    move-object v12, v6

    .line 208
    invoke-direct/range {v12 .. v19}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;FI)V

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_5
    iget-object v6, v6, Lezy;->f:Lfjp;

    .line 213
    .line 214
    invoke-virtual {v7}, Landroid/app/usage/UsageEvents$Event;->getPackageName()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    invoke-static {v9, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    .line 222
    .line 223
    .line 224
    move-result-object v11

    .line 225
    invoke-virtual {v11}, Landroid/os/UserHandle;->getIdentifier()I

    .line 226
    .line 227
    .line 228
    move-result v11

    .line 229
    invoke-static {v6, v9, v11}, Lfha;->b(Lfjp;Ljava/lang/String;I)Lewi;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    :goto_2
    if-nez v6, :cond_6

    .line 234
    .line 235
    const/4 v6, 0x0

    .line 236
    goto :goto_3

    .line 237
    :cond_6
    new-instance v9, Lewk;

    .line 238
    .line 239
    invoke-virtual {v7}, Landroid/app/usage/UsageEvents$Event;->getTimeStamp()J

    .line 240
    .line 241
    .line 242
    move-result-wide v11

    .line 243
    invoke-static {v11, v12}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    const-string v11, "ofEpochMilli(...)"

    .line 248
    .line 249
    invoke-static {v7, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-direct {v9, v10, v6, v8, v7}, Lewk;-><init>(ILewi;Ljava/lang/String;Lj$/time/Instant;)V

    .line 253
    .line 254
    .line 255
    move-object v6, v9

    .line 256
    :goto_3
    if-eqz v6, :cond_0

    .line 257
    .line 258
    iput-object v5, v0, Lezu;->f:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v4, v0, Lezu;->a:Ljava/lang/Object;

    .line 261
    .line 262
    iput-object v3, v0, Lezu;->b:Ljava/lang/Object;

    .line 263
    .line 264
    iput-object v2, v0, Lezu;->c:Ljava/lang/Object;

    .line 265
    .line 266
    iput v10, v0, Lezu;->d:I

    .line 267
    .line 268
    invoke-interface {v5, v6, v0}, Loob;->a(Ljava/lang/Object;Loei;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    if-ne v6, v1, :cond_0

    .line 273
    .line 274
    return-object v1

    .line 275
    :cond_7
    sget-object v0, Lfli;->a:Llph;

    .line 276
    .line 277
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    const-string v1, "Fetched events from UsageStatsManager"

    .line 282
    .line 283
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    sget-object v0, Locn;->a:Locn;

    .line 287
    .line 288
    return-object v0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 1

    .line 1
    new-instance v0, Lezu;

    .line 2
    .line 3
    iget-object p0, p0, Lezu;->e:Lezy;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lezu;-><init>(Lezy;Loei;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lezu;->f:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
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
