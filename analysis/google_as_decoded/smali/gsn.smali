.class public final Lgsn;
.super Lw;
.source "PG"


# instance fields
.field public ae:Lj$/util/Optional;

.field public final af:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final ag:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public ah:Lgsf;

.field public ai:Lgus;

.field private final aj:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final ak:Ljava/util/concurrent/atomic/AtomicInteger;

.field private final al:Ljava/util/concurrent/atomic/AtomicInteger;

.field private final am:Ljava/util/concurrent/atomic/AtomicInteger;

.field private an:Z

.field private ao:Z

.field private ap:Z

.field private aq:Z

.field private ar:Ljava/util/function/Consumer;

.field private as:Ljava/util/function/Consumer;

.field private at:I

.field private final au:Landroid/view/View$OnClickListener;

.field private final av:Landroid/view/View$OnClickListener;

.field private final aw:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lw;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lgsn;->ae:Lj$/util/Optional;

    .line 9
    .line 10
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lgsn;->af:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lgsn;->ag:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 24
    .line 25
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lgsn;->aj:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    .line 32
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lgsn;->ak:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 38
    .line 39
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lgsn;->al:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 45
    .line 46
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lgsn;->am:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 52
    .line 53
    new-instance v0, Lgsh;

    .line 54
    .line 55
    const/4 v1, 0x3

    .line 56
    invoke-direct {v0, p0, v1}, Lgsh;-><init>(Lgsn;I)V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lgsn;->au:Landroid/view/View$OnClickListener;

    .line 60
    .line 61
    new-instance v0, Lgsh;

    .line 62
    .line 63
    const/4 v1, 0x4

    .line 64
    invoke-direct {v0, p0, v1}, Lgsh;-><init>(Lgsn;I)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lgsn;->av:Landroid/view/View$OnClickListener;

    .line 68
    .line 69
    new-instance v0, Lgsh;

    .line 70
    .line 71
    const/4 v1, 0x5

    .line 72
    invoke-direct {v0, p0, v1}, Lgsh;-><init>(Lgsn;I)V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lgsn;->aw:Landroid/view/View$OnClickListener;

    .line 76
    .line 77
    return-void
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

.method public static aD(ILgsf;ZZZ)Landroid/os/Bundle;
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "dialog_layout_res"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    const-string p0, "language_name"

    .line 12
    .line 13
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p0, "language_size"

    .line 19
    .line 20
    iget-wide v1, p1, Lgsf;->c:J

    .line 21
    .line 22
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Bundle;->putLong(Ljava/lang/String;J)V

    .line 23
    .line 24
    .line 25
    const-string p0, "language_preference"

    .line 26
    .line 27
    iget v1, p1, Lgsf;->d:I

    .line 28
    .line 29
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    const-string p0, "language_target"

    .line 33
    .line 34
    iget-boolean v1, p1, Lgsf;->e:Z

    .line 35
    .line 36
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 37
    .line 38
    .line 39
    const-string p0, "language_usage"

    .line 40
    .line 41
    iget v1, p1, Lgsf;->b:I

    .line 42
    .line 43
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    const-string p0, "language_capability"

    .line 47
    .line 48
    iget v1, p1, Lgsf;->f:I

    .line 49
    .line 50
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    const-string p0, "language_use_area"

    .line 54
    .line 55
    iget p1, p1, Lgsf;->g:I

    .line 56
    .line 57
    invoke-virtual {v0, p0, p1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    const-string p0, "for_source_language"

    .line 61
    .line 62
    invoke-virtual {v0, p0, p2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 63
    .line 64
    .line 65
    const-string p0, "for_suw"

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    invoke-virtual {v0, p0, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 69
    .line 70
    .line 71
    const-string p0, "show_translation_preferences"

    .line 72
    .line 73
    invoke-virtual {v0, p0, p3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 74
    .line 75
    .line 76
    const-string p0, "for_lc_multilang_without_translate"

    .line 77
    .line 78
    invoke-virtual {v0, p0, p4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 79
    .line 80
    .line 81
    return-object v0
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
.end method

.method public static final aE(Landroid/view/View;Lgsf;)V
    .locals 5

    .line 1
    iget-boolean v0, p1, Lgsf;->e:Z

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move p1, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget p1, p1, Lgsf;->d:I

    .line 9
    .line 10
    :goto_0
    const v0, 0x7f0a006c

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v0}, Lgsn;->aF(Landroid/view/View;I)Landroid/widget/RadioButton;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    move v4, v3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v4, v2

    .line 24
    :goto_1
    invoke-virtual {v0, v4}, Landroid/widget/RadioButton;->setChecked(Z)V

    .line 25
    .line 26
    .line 27
    const v0, 0x7f0a0077

    .line 28
    .line 29
    .line 30
    invoke-static {p0, v0}, Lgsn;->aF(Landroid/view/View;I)Landroid/widget/RadioButton;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-ne p1, v3, :cond_2

    .line 35
    .line 36
    move v4, v3

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v4, v2

    .line 39
    :goto_2
    invoke-virtual {v0, v4}, Landroid/widget/RadioButton;->setChecked(Z)V

    .line 40
    .line 41
    .line 42
    const v0, 0x7f0a0228

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v0}, Lgsn;->aF(Landroid/view/View;I)Landroid/widget/RadioButton;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-ne p1, v1, :cond_3

    .line 50
    .line 51
    move v2, v3

    .line 52
    :cond_3
    invoke-virtual {p0, v2}, Landroid/widget/RadioButton;->setChecked(Z)V

    .line 53
    .line 54
    .line 55
    return-void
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

.method private static final aF(Landroid/view/View;I)Landroid/widget/RadioButton;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroid/widget/RadioButton;

    .line 6
    .line 7
    return-object p0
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

.method private static final aG(Landroid/os/Bundle;)Lgsf;
    .locals 3

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-static {v0}, Lhgz;->T(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lgsf;->a()Lgse;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "language_name"

    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-virtual {p0, v1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lgse;->d(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "language_size"

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    invoke-virtual {v0, v1, v2}, Lgse;->f(J)V

    .line 31
    .line 32
    .line 33
    const-string v1, "language_target"

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {v0, v1}, Lgse;->c(Z)V

    .line 40
    .line 41
    .line 42
    const-string v1, "language_usage"

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {v0, v1}, Lgse;->g(I)V

    .line 49
    .line 50
    .line 51
    const-string v1, "language_preference"

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-virtual {v0, v1}, Lgse;->e(I)V

    .line 58
    .line 59
    .line 60
    const-string v1, "language_capability"

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    invoke-virtual {v0, v1}, Lgse;->b(I)V

    .line 67
    .line 68
    .line 69
    const-string v1, "language_use_area"

    .line 70
    .line 71
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-virtual {v0, p0}, Lgse;->h(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Lgse;->a()Lgsf;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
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

.method public static aw(Lgsf;Z)Lgsn;
    .locals 4

    .line 1
    new-instance v0, Lgsn;

    .line 2
    .line 3
    invoke-direct {v0}, Lgsn;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const v3, 0x7f0d006f

    .line 9
    .line 10
    .line 11
    invoke-static {v3, p0, v1, v2, p1}, Lgsn;->aD(ILgsf;ZZZ)Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, p0}, Lac;->aa(Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-object v0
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

.method public static ax(Lgsf;)Lgsn;
    .locals 3

    .line 1
    new-instance v0, Lgsn;

    .line 2
    .line 3
    invoke-direct {v0}, Lgsn;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f0d006f

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v1, p0, v2, v2, v2}, Lgsn;->aD(ILgsf;ZZZ)Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {v0, p0}, Lac;->aa(Landroid/os/Bundle;)V

    .line 15
    .line 16
    .line 17
    return-object v0
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Lacj;

    .line 6
    .line 7
    invoke-direct {v2, v0}, Lacj;-><init>(Lack;)V

    .line 8
    .line 9
    .line 10
    const-class v3, Lgus;

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lgus;

    .line 17
    .line 18
    iput-object v2, v0, Lgsn;->ai:Lgus;

    .line 19
    .line 20
    iget-object v3, v0, Lgsn;->ar:Ljava/util/function/Consumer;

    .line 21
    .line 22
    iput-object v3, v2, Lgus;->a:Ljava/util/function/Consumer;

    .line 23
    .line 24
    iget-object v3, v0, Lgsn;->as:Ljava/util/function/Consumer;

    .line 25
    .line 26
    iput-object v3, v2, Lgus;->b:Ljava/util/function/Consumer;

    .line 27
    .line 28
    const-string v2, "for_lc_multilang_without_translate"

    .line 29
    .line 30
    const-string v3, "show_translation_preferences"

    .line 31
    .line 32
    const-string v4, "for_suw"

    .line 33
    .line 34
    const-string v5, "for_source_language"

    .line 35
    .line 36
    const-string v6, "dialog_layout_res"

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    const/4 v8, 0x0

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-static/range {p1 .. p1}, Lgsn;->aG(Landroid/os/Bundle;)Lgsf;

    .line 43
    .line 44
    .line 45
    move-result-object v9

    .line 46
    iput-object v9, v0, Lgsn;->ah:Lgsf;

    .line 47
    .line 48
    invoke-virtual {v1, v6}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    iput v6, v0, Lgsn;->at:I

    .line 53
    .line 54
    invoke-virtual {v1, v5}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    iput-boolean v5, v0, Lgsn;->ao:Z

    .line 59
    .line 60
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    iput-boolean v4, v0, Lgsn;->an:Z

    .line 65
    .line 66
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    iput-boolean v3, v0, Lgsn;->ap:Z

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    iput-boolean v2, v0, Lgsn;->aq:Z

    .line 77
    .line 78
    invoke-static {v7}, Lhgz;->T(Z)V

    .line 79
    .line 80
    .line 81
    iget-object v2, v0, Lgsn;->af:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 82
    .line 83
    const-string v3, "positive_button_visible"

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 90
    .line 91
    .line 92
    iget-object v2, v0, Lgsn;->ak:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 93
    .line 94
    const-string v3, "positive_button_title"

    .line 95
    .line 96
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 101
    .line 102
    .line 103
    iget-object v2, v0, Lgsn;->ag:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 104
    .line 105
    const-string v3, "negative_button_visible"

    .line 106
    .line 107
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 112
    .line 113
    .line 114
    iget-object v2, v0, Lgsn;->al:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 115
    .line 116
    const-string v3, "negative_button_title"

    .line 117
    .line 118
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 123
    .line 124
    .line 125
    iget-object v2, v0, Lgsn;->aj:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 126
    .line 127
    const-string v3, "suw_positive_button_visible"

    .line 128
    .line 129
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 134
    .line 135
    .line 136
    iget-object v2, v0, Lgsn;->am:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 137
    .line 138
    const-string v3, "suw_positive_button_title"

    .line 139
    .line 140
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_0
    iget-object v1, v0, Lac;->l:Landroid/os/Bundle;

    .line 149
    .line 150
    if-eqz v1, :cond_1

    .line 151
    .line 152
    move v9, v7

    .line 153
    goto :goto_0

    .line 154
    :cond_1
    move v9, v8

    .line 155
    :goto_0
    invoke-static {v9}, Lhgz;->T(Z)V

    .line 156
    .line 157
    .line 158
    invoke-static {v1}, Lgsn;->aG(Landroid/os/Bundle;)Lgsf;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    iput-object v9, v0, Lgsn;->ah:Lgsf;

    .line 163
    .line 164
    invoke-virtual {v1, v6}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    iput v6, v0, Lgsn;->at:I

    .line 169
    .line 170
    invoke-virtual {v1, v5}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    iput-boolean v5, v0, Lgsn;->ao:Z

    .line 175
    .line 176
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    iput-boolean v4, v0, Lgsn;->an:Z

    .line 181
    .line 182
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    iput-boolean v3, v0, Lgsn;->ap:Z

    .line 187
    .line 188
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    iput-boolean v1, v0, Lgsn;->aq:Z

    .line 193
    .line 194
    :goto_1
    iget v1, v0, Lgsn;->at:I

    .line 195
    .line 196
    const/4 v2, 0x0

    .line 197
    const v3, 0x7f0d006f

    .line 198
    .line 199
    .line 200
    if-ne v1, v3, :cond_1b

    .line 201
    .line 202
    invoke-virtual/range {p0 .. p0}, Lac;->D()Lah;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    iget-object v4, v0, Lgsn;->ah:Lgsf;

    .line 207
    .line 208
    iget-boolean v5, v0, Lgsn;->ao:Z

    .line 209
    .line 210
    iget-boolean v6, v0, Lgsn;->an:Z

    .line 211
    .line 212
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 213
    .line 214
    .line 215
    move-result-object v9

    .line 216
    iget-boolean v10, v0, Lgsn;->an:Z

    .line 217
    .line 218
    if-eq v7, v10, :cond_2

    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_2
    const v3, 0x7f0d0070

    .line 222
    .line 223
    .line 224
    :goto_2
    invoke-virtual {v9, v3, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    const v3, 0x7f0a01c7

    .line 229
    .line 230
    .line 231
    invoke-virtual {v2, v3}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    check-cast v3, Landroid/widget/TextView;

    .line 236
    .line 237
    iget-object v9, v4, Lgsf;->a:Ljava/lang/String;

    .line 238
    .line 239
    invoke-static {v9}, Lgvo;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v9

    .line 243
    invoke-virtual {v3, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 244
    .line 245
    .line 246
    iget v3, v4, Lgsf;->b:I

    .line 247
    .line 248
    const v9, 0x7f0a01b4

    .line 249
    .line 250
    .line 251
    invoke-virtual {v2, v9}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object v9

    .line 255
    const v10, 0x7f0a01ab

    .line 256
    .line 257
    .line 258
    invoke-virtual {v2, v10}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 259
    .line 260
    .line 261
    move-result-object v10

    .line 262
    check-cast v10, Landroid/widget/TextView;

    .line 263
    .line 264
    const v11, 0x7f0a01b7

    .line 265
    .line 266
    .line 267
    invoke-virtual {v2, v11}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 268
    .line 269
    .line 270
    move-result-object v11

    .line 271
    check-cast v11, Landroid/widget/TextView;

    .line 272
    .line 273
    const v12, 0x7f0a01b5

    .line 274
    .line 275
    .line 276
    invoke-virtual {v2, v12}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 277
    .line 278
    .line 279
    move-result-object v12

    .line 280
    check-cast v12, Landroid/widget/ImageView;

    .line 281
    .line 282
    const v13, 0x7f0a01b6

    .line 283
    .line 284
    .line 285
    invoke-virtual {v2, v13}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 286
    .line 287
    .line 288
    move-result-object v13

    .line 289
    check-cast v13, Landroid/widget/ProgressBar;

    .line 290
    .line 291
    const/4 v15, 0x2

    .line 292
    const/16 v7, 0x8

    .line 293
    .line 294
    if-eq v3, v15, :cond_b

    .line 295
    .line 296
    iget v14, v4, Lgsf;->b:I

    .line 297
    .line 298
    invoke-static {v14}, Lgvo;->d(I)Z

    .line 299
    .line 300
    .line 301
    move-result v16

    .line 302
    if-eqz v16, :cond_4

    .line 303
    .line 304
    if-ne v3, v15, :cond_3

    .line 305
    .line 306
    goto/16 :goto_8

    .line 307
    .line 308
    :cond_3
    const v3, 0x7f130250

    .line 309
    .line 310
    .line 311
    invoke-virtual {v11, v3}, Landroid/widget/TextView;->setText(I)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v13, v8}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v12, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 318
    .line 319
    .line 320
    goto/16 :goto_9

    .line 321
    .line 322
    :cond_4
    const/4 v3, 0x4

    .line 323
    if-ne v14, v3, :cond_5

    .line 324
    .line 325
    invoke-virtual {v10, v7}, Landroid/widget/TextView;->setVisibility(I)V

    .line 326
    .line 327
    .line 328
    goto/16 :goto_7

    .line 329
    .line 330
    :cond_5
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    sget-object v11, Lgvm;->a:Llph;

    .line 335
    .line 336
    const-class v11, Landroid/net/ConnectivityManager;

    .line 337
    .line 338
    invoke-virtual {v3, v11}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    check-cast v3, Landroid/net/ConnectivityManager;

    .line 343
    .line 344
    invoke-virtual {v3}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 345
    .line 346
    .line 347
    move-result-object v11

    .line 348
    const-string v12, "isActiveMobileNetworkConnection"

    .line 349
    .line 350
    const-string v13, "com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils"

    .line 351
    .line 352
    const-string v14, "ConnectionUtils.java"

    .line 353
    .line 354
    if-nez v11, :cond_6

    .line 355
    .line 356
    sget-object v3, Lgvm;->a:Llph;

    .line 357
    .line 358
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    check-cast v3, Llpe;

    .line 363
    .line 364
    const/16 v11, 0x39

    .line 365
    .line 366
    invoke-interface {v3, v13, v12, v11, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    check-cast v3, Llpe;

    .line 371
    .line 372
    const-string v11, "no active network connection."

    .line 373
    .line 374
    invoke-interface {v3, v11}, Llpe;->s(Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    goto :goto_4

    .line 378
    :cond_6
    invoke-virtual {v3, v11}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    if-nez v3, :cond_7

    .line 383
    .line 384
    sget-object v3, Lgvm;->a:Llph;

    .line 385
    .line 386
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 387
    .line 388
    .line 389
    move-result-object v3

    .line 390
    check-cast v3, Llpe;

    .line 391
    .line 392
    const/16 v11, 0x3e

    .line 393
    .line 394
    invoke-interface {v3, v13, v12, v11, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 395
    .line 396
    .line 397
    move-result-object v3

    .line 398
    check-cast v3, Llpe;

    .line 399
    .line 400
    const-string v11, "no active network capability."

    .line 401
    .line 402
    invoke-interface {v3, v11}, Llpe;->s(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    goto :goto_4

    .line 406
    :cond_7
    invoke-virtual {v3, v8}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 407
    .line 408
    .line 409
    move-result v3

    .line 410
    sget-object v11, Lgvm;->a:Llph;

    .line 411
    .line 412
    invoke-virtual {v11}, Llns;->f()Lloq;

    .line 413
    .line 414
    .line 415
    move-result-object v11

    .line 416
    check-cast v11, Llpe;

    .line 417
    .line 418
    const/16 v15, 0x42

    .line 419
    .line 420
    invoke-interface {v11, v13, v12, v15, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 421
    .line 422
    .line 423
    move-result-object v11

    .line 424
    check-cast v11, Llpe;

    .line 425
    .line 426
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 427
    .line 428
    .line 429
    move-result-object v12

    .line 430
    const-string v13, "mobile network connection %b."

    .line 431
    .line 432
    invoke-interface {v11, v13, v12}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    if-eqz v3, :cond_9

    .line 436
    .line 437
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 438
    .line 439
    .line 440
    move-result-object v3

    .line 441
    iget-boolean v11, v0, Lgsn;->aq:Z

    .line 442
    .line 443
    const/4 v12, 0x1

    .line 444
    if-eq v12, v11, :cond_8

    .line 445
    .line 446
    const v11, 0x7f13016d

    .line 447
    .line 448
    .line 449
    goto :goto_3

    .line 450
    :cond_8
    const v11, 0x7f130171

    .line 451
    .line 452
    .line 453
    :goto_3
    iget-wide v12, v4, Lgsf;->c:J

    .line 454
    .line 455
    invoke-static {v1, v12, v13}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v12

    .line 459
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v12

    .line 463
    invoke-virtual {v3, v11, v12}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v3

    .line 467
    invoke-virtual {v10, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 468
    .line 469
    .line 470
    goto :goto_6

    .line 471
    :cond_9
    :goto_4
    iget-boolean v3, v0, Lgsn;->aq:Z

    .line 472
    .line 473
    const/4 v11, 0x1

    .line 474
    if-eq v11, v3, :cond_a

    .line 475
    .line 476
    const v3, 0x7f13016e

    .line 477
    .line 478
    .line 479
    goto :goto_5

    .line 480
    :cond_a
    const v3, 0x7f130172

    .line 481
    .line 482
    .line 483
    :goto_5
    invoke-virtual {v10, v3}, Landroid/widget/TextView;->setText(I)V

    .line 484
    .line 485
    .line 486
    :goto_6
    const v3, 0x7f0801d0

    .line 487
    .line 488
    .line 489
    const v11, 0x1010038

    .line 490
    .line 491
    .line 492
    invoke-static {v1, v3, v11}, Lgsc;->c(Landroid/content/Context;II)Landroid/graphics/drawable/Drawable;

    .line 493
    .line 494
    .line 495
    move-result-object v3

    .line 496
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 497
    .line 498
    .line 499
    move-result-object v11

    .line 500
    const v12, 0x7f0702d4

    .line 501
    .line 502
    .line 503
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 504
    .line 505
    .line 506
    move-result v11

    .line 507
    invoke-virtual {v3, v8, v8, v11, v11}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 508
    .line 509
    .line 510
    new-instance v11, Landroid/text/style/ImageSpan;

    .line 511
    .line 512
    invoke-direct {v11, v3}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 513
    .line 514
    .line 515
    new-instance v3, Landroid/text/SpannableString;

    .line 516
    .line 517
    invoke-virtual {v10}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 518
    .line 519
    .line 520
    move-result-object v12

    .line 521
    invoke-static {v12}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v12

    .line 525
    invoke-static {v12}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v12

    .line 529
    const-string v13, "   "

    .line 530
    .line 531
    invoke-virtual {v13, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v12

    .line 535
    invoke-direct {v3, v12}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 536
    .line 537
    .line 538
    const/16 v12, 0x21

    .line 539
    .line 540
    const/4 v13, 0x1

    .line 541
    invoke-virtual {v3, v11, v8, v13, v12}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v10, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v10, v8}, Landroid/widget/TextView;->setVisibility(I)V

    .line 548
    .line 549
    .line 550
    :goto_7
    invoke-virtual {v9, v7}, Landroid/view/View;->setVisibility(I)V

    .line 551
    .line 552
    .line 553
    goto :goto_a

    .line 554
    :cond_b
    :goto_8
    const v3, 0x7f13024f

    .line 555
    .line 556
    .line 557
    invoke-virtual {v11, v3}, Landroid/widget/TextView;->setText(I)V

    .line 558
    .line 559
    .line 560
    const v3, 0x7f0801a5

    .line 561
    .line 562
    .line 563
    const v11, 0x1010212

    .line 564
    .line 565
    .line 566
    invoke-static {v1, v3, v11}, Lgsc;->c(Landroid/content/Context;II)Landroid/graphics/drawable/Drawable;

    .line 567
    .line 568
    .line 569
    move-result-object v3

    .line 570
    invoke-virtual {v12, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v12, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 574
    .line 575
    .line 576
    invoke-virtual {v13, v7}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 577
    .line 578
    .line 579
    :goto_9
    invoke-virtual {v9, v8}, Landroid/view/View;->setVisibility(I)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v10, v7}, Landroid/widget/TextView;->setVisibility(I)V

    .line 583
    .line 584
    .line 585
    :goto_a
    iget v3, v4, Lgsf;->b:I

    .line 586
    .line 587
    const/16 v9, 0x9

    .line 588
    .line 589
    if-ne v3, v9, :cond_c

    .line 590
    .line 591
    const v3, 0x7f0a01b0

    .line 592
    .line 593
    .line 594
    invoke-virtual {v2, v3}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 595
    .line 596
    .line 597
    move-result-object v3

    .line 598
    check-cast v3, Landroid/widget/TextView;

    .line 599
    .line 600
    const v9, 0x7f0a01af

    .line 601
    .line 602
    .line 603
    invoke-virtual {v2, v9}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 604
    .line 605
    .line 606
    move-result-object v9

    .line 607
    check-cast v9, Landroid/widget/TextView;

    .line 608
    .line 609
    const v10, 0x7f130398

    .line 610
    .line 611
    .line 612
    invoke-virtual {v3, v10}, Landroid/widget/TextView;->setText(I)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 616
    .line 617
    .line 618
    move-result-object v3

    .line 619
    iget-wide v10, v4, Lgsf;->c:J

    .line 620
    .line 621
    invoke-static {v1, v10, v11}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v10

    .line 625
    filled-new-array {v10}, [Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v10

    .line 629
    const v11, 0x7f130397

    .line 630
    .line 631
    .line 632
    invoke-virtual {v3, v11, v10}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v3

    .line 636
    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 637
    .line 638
    .line 639
    :cond_c
    iget v3, v4, Lgsf;->b:I

    .line 640
    .line 641
    invoke-static {v3}, Lgvo;->e(I)Z

    .line 642
    .line 643
    .line 644
    move-result v3

    .line 645
    const v9, 0x7f0a01b2

    .line 646
    .line 647
    .line 648
    const v10, 0x7f0a0399

    .line 649
    .line 650
    .line 651
    if-eqz v3, :cond_d

    .line 652
    .line 653
    invoke-virtual {v2, v9}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 654
    .line 655
    .line 656
    move-result-object v3

    .line 657
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 658
    .line 659
    .line 660
    const v3, 0x7f0a0105

    .line 661
    .line 662
    .line 663
    invoke-virtual {v2, v3}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 664
    .line 665
    .line 666
    move-result-object v3

    .line 667
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v2, v10}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 671
    .line 672
    .line 673
    move-result-object v3

    .line 674
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 675
    .line 676
    .line 677
    const v3, 0x7f0a01ad

    .line 678
    .line 679
    .line 680
    invoke-virtual {v2, v3}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    check-cast v3, Landroid/widget/LinearLayout;

    .line 685
    .line 686
    invoke-virtual {v3, v8}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 690
    .line 691
    .line 692
    move-result-object v10

    .line 693
    const v11, 0x7f0702d5

    .line 694
    .line 695
    .line 696
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 697
    .line 698
    .line 699
    move-result v10

    .line 700
    invoke-virtual {v3, v10}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 701
    .line 702
    .line 703
    goto/16 :goto_d

    .line 704
    .line 705
    :cond_d
    invoke-virtual {v2, v9}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 706
    .line 707
    .line 708
    move-result-object v3

    .line 709
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 710
    .line 711
    .line 712
    const v3, 0x7f0a0105

    .line 713
    .line 714
    .line 715
    invoke-virtual {v2, v3}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 716
    .line 717
    .line 718
    move-result-object v3

    .line 719
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 720
    .line 721
    .line 722
    iget-boolean v3, v0, Lgsn;->ap:Z

    .line 723
    .line 724
    if-eqz v3, :cond_10

    .line 725
    .line 726
    invoke-virtual {v2, v10}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 727
    .line 728
    .line 729
    move-result-object v3

    .line 730
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 731
    .line 732
    .line 733
    invoke-static {v2, v4}, Lgsn;->aE(Landroid/view/View;Lgsf;)V

    .line 734
    .line 735
    .line 736
    iget-boolean v3, v4, Lgsf;->e:Z

    .line 737
    .line 738
    if-eqz v3, :cond_f

    .line 739
    .line 740
    invoke-virtual {v2, v10}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 741
    .line 742
    .line 743
    move-result-object v3

    .line 744
    check-cast v3, Landroid/widget/LinearLayout;

    .line 745
    .line 746
    move v10, v8

    .line 747
    :goto_b
    invoke-virtual {v3}, Landroid/widget/LinearLayout;->getChildCount()I

    .line 748
    .line 749
    .line 750
    move-result v11

    .line 751
    if-ge v10, v11, :cond_f

    .line 752
    .line 753
    invoke-virtual {v3, v10}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    .line 754
    .line 755
    .line 756
    move-result-object v11

    .line 757
    instance-of v12, v11, Landroid/widget/RadioButton;

    .line 758
    .line 759
    if-eqz v12, :cond_e

    .line 760
    .line 761
    invoke-virtual {v11, v8}, Landroid/view/View;->setEnabled(Z)V

    .line 762
    .line 763
    .line 764
    :cond_e
    add-int/lit8 v10, v10, 0x1

    .line 765
    .line 766
    goto :goto_b

    .line 767
    :cond_f
    iget-object v3, v0, Lgsn;->ae:Lj$/util/Optional;

    .line 768
    .line 769
    new-instance v10, Lgsg;

    .line 770
    .line 771
    invoke-direct {v10, v0, v4, v2}, Lgsg;-><init>(Lgsn;Lgsf;Landroid/view/View;)V

    .line 772
    .line 773
    .line 774
    invoke-virtual {v3, v10}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 775
    .line 776
    .line 777
    const v3, 0x7f0a006c

    .line 778
    .line 779
    .line 780
    invoke-static {v2, v3}, Lgsn;->aF(Landroid/view/View;I)Landroid/widget/RadioButton;

    .line 781
    .line 782
    .line 783
    move-result-object v3

    .line 784
    new-instance v10, Lgsh;

    .line 785
    .line 786
    const/4 v11, 0x1

    .line 787
    invoke-direct {v10, v0, v11}, Lgsh;-><init>(Lgsn;I)V

    .line 788
    .line 789
    .line 790
    invoke-virtual {v3, v10}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 791
    .line 792
    .line 793
    const v3, 0x7f0a0077

    .line 794
    .line 795
    .line 796
    invoke-static {v2, v3}, Lgsn;->aF(Landroid/view/View;I)Landroid/widget/RadioButton;

    .line 797
    .line 798
    .line 799
    move-result-object v3

    .line 800
    new-instance v10, Lgsh;

    .line 801
    .line 802
    invoke-direct {v10, v0, v8}, Lgsh;-><init>(Lgsn;I)V

    .line 803
    .line 804
    .line 805
    invoke-virtual {v3, v10}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 806
    .line 807
    .line 808
    const v3, 0x7f0a0228

    .line 809
    .line 810
    .line 811
    invoke-static {v2, v3}, Lgsn;->aF(Landroid/view/View;I)Landroid/widget/RadioButton;

    .line 812
    .line 813
    .line 814
    move-result-object v3

    .line 815
    new-instance v10, Lgsh;

    .line 816
    .line 817
    const/4 v11, 0x2

    .line 818
    invoke-direct {v10, v0, v11}, Lgsh;-><init>(Lgsn;I)V

    .line 819
    .line 820
    .line 821
    invoke-virtual {v3, v10}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 822
    .line 823
    .line 824
    goto :goto_c

    .line 825
    :cond_10
    invoke-virtual {v2, v10}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 826
    .line 827
    .line 828
    move-result-object v3

    .line 829
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 830
    .line 831
    .line 832
    :goto_c
    const v3, 0x7f0a01ad

    .line 833
    .line 834
    .line 835
    invoke-virtual {v2, v3}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 836
    .line 837
    .line 838
    move-result-object v3

    .line 839
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 840
    .line 841
    .line 842
    :goto_d
    iget v3, v4, Lgsf;->g:I

    .line 843
    .line 844
    iget v4, v4, Lgsf;->f:I

    .line 845
    .line 846
    const v10, 0x7f0a01a2

    .line 847
    .line 848
    .line 849
    const v11, 0x7f0a019c

    .line 850
    .line 851
    .line 852
    const v12, 0x7f0a019e

    .line 853
    .line 854
    .line 855
    const v13, 0x7f0a01a0

    .line 856
    .line 857
    .line 858
    if-eqz v5, :cond_14

    .line 859
    .line 860
    and-int/lit8 v5, v4, 0x1

    .line 861
    .line 862
    const/4 v14, 0x1

    .line 863
    if-ne v5, v14, :cond_11

    .line 864
    .line 865
    and-int/lit8 v5, v3, 0x1

    .line 866
    .line 867
    if-ne v5, v14, :cond_11

    .line 868
    .line 869
    invoke-virtual {v2, v13}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 870
    .line 871
    .line 872
    move-result-object v5

    .line 873
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 874
    .line 875
    .line 876
    :cond_11
    and-int/lit8 v5, v4, 0x2

    .line 877
    .line 878
    const/4 v14, 0x2

    .line 879
    if-ne v5, v14, :cond_12

    .line 880
    .line 881
    and-int/lit8 v5, v3, 0x2

    .line 882
    .line 883
    if-ne v5, v14, :cond_12

    .line 884
    .line 885
    invoke-virtual {v2, v12}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 886
    .line 887
    .line 888
    move-result-object v5

    .line 889
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 890
    .line 891
    .line 892
    :cond_12
    and-int/lit8 v5, v4, 0x4

    .line 893
    .line 894
    const/4 v14, 0x4

    .line 895
    if-ne v5, v14, :cond_13

    .line 896
    .line 897
    and-int/lit8 v5, v3, 0x4

    .line 898
    .line 899
    if-ne v5, v14, :cond_13

    .line 900
    .line 901
    invoke-virtual {v2, v11}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 902
    .line 903
    .line 904
    move-result-object v5

    .line 905
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 906
    .line 907
    .line 908
    :cond_13
    and-int/2addr v4, v7

    .line 909
    if-ne v4, v7, :cond_18

    .line 910
    .line 911
    and-int/2addr v3, v7

    .line 912
    if-ne v3, v7, :cond_18

    .line 913
    .line 914
    invoke-virtual {v2, v10}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 915
    .line 916
    .line 917
    move-result-object v3

    .line 918
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 919
    .line 920
    .line 921
    goto :goto_e

    .line 922
    :cond_14
    and-int/lit8 v4, v3, 0x8

    .line 923
    .line 924
    and-int/lit8 v5, v3, 0x4

    .line 925
    .line 926
    and-int/lit8 v14, v3, 0x2

    .line 927
    .line 928
    const/4 v15, 0x1

    .line 929
    and-int/2addr v3, v15

    .line 930
    if-ne v3, v15, :cond_15

    .line 931
    .line 932
    invoke-virtual {v2, v13}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 933
    .line 934
    .line 935
    move-result-object v3

    .line 936
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 937
    .line 938
    .line 939
    :cond_15
    const/4 v3, 0x2

    .line 940
    if-ne v14, v3, :cond_16

    .line 941
    .line 942
    invoke-virtual {v2, v12}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 943
    .line 944
    .line 945
    move-result-object v3

    .line 946
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 947
    .line 948
    .line 949
    :cond_16
    const/4 v3, 0x4

    .line 950
    if-ne v5, v3, :cond_17

    .line 951
    .line 952
    invoke-virtual {v2, v11}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 953
    .line 954
    .line 955
    move-result-object v3

    .line 956
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 957
    .line 958
    .line 959
    :cond_17
    if-ne v4, v7, :cond_18

    .line 960
    .line 961
    invoke-virtual {v2, v10}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 962
    .line 963
    .line 964
    move-result-object v3

    .line 965
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 966
    .line 967
    .line 968
    :cond_18
    :goto_e
    iget-boolean v3, v0, Lgsn;->an:Z

    .line 969
    .line 970
    if-nez v3, :cond_1a

    .line 971
    .line 972
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 973
    .line 974
    .line 975
    move-result-object v3

    .line 976
    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 977
    .line 978
    .line 979
    move-result-object v3

    .line 980
    iget v3, v3, Landroid/content/res/Configuration;->orientation:I

    .line 981
    .line 982
    invoke-virtual {v2, v13}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 983
    .line 984
    .line 985
    move-result-object v4

    .line 986
    invoke-virtual {v2, v12}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 987
    .line 988
    .line 989
    move-result-object v5

    .line 990
    invoke-virtual {v2, v11}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 991
    .line 992
    .line 993
    move-result-object v11

    .line 994
    invoke-virtual {v2, v10}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 995
    .line 996
    .line 997
    move-result-object v10

    .line 998
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 999
    .line 1000
    .line 1001
    move-result v12

    .line 1002
    if-nez v12, :cond_19

    .line 1003
    .line 1004
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 1005
    .line 1006
    .line 1007
    move-result v12

    .line 1008
    if-nez v12, :cond_19

    .line 1009
    .line 1010
    invoke-virtual {v11}, Landroid/view/View;->getVisibility()I

    .line 1011
    .line 1012
    .line 1013
    move-result v12

    .line 1014
    if-nez v12, :cond_19

    .line 1015
    .line 1016
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 1017
    .line 1018
    .line 1019
    move-result v12

    .line 1020
    if-nez v12, :cond_19

    .line 1021
    .line 1022
    const/4 v12, 0x1

    .line 1023
    goto :goto_f

    .line 1024
    :cond_19
    move v12, v8

    .line 1025
    :goto_f
    const/4 v13, 0x1

    .line 1026
    if-ne v3, v13, :cond_1a

    .line 1027
    .line 1028
    if-eqz v12, :cond_1a

    .line 1029
    .line 1030
    invoke-virtual {v2, v9}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v3

    .line 1034
    check-cast v3, Landroid/widget/LinearLayout;

    .line 1035
    .line 1036
    invoke-virtual {v3}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v3, v13}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 1040
    .line 1041
    .line 1042
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    .line 1043
    .line 1044
    const/4 v12, -0x1

    .line 1045
    const/4 v13, -0x2

    .line 1046
    invoke-direct {v9, v12, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 1047
    .line 1048
    .line 1049
    new-instance v12, Landroid/widget/LinearLayout;

    .line 1050
    .line 1051
    invoke-direct {v12, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual {v12, v9}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1055
    .line 1056
    .line 1057
    invoke-virtual {v12, v8}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 1058
    .line 1059
    .line 1060
    new-instance v13, Landroid/widget/LinearLayout;

    .line 1061
    .line 1062
    invoke-direct {v13, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 1063
    .line 1064
    .line 1065
    invoke-virtual {v13, v9}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1066
    .line 1067
    .line 1068
    invoke-virtual {v13, v8}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 1069
    .line 1070
    .line 1071
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v1

    .line 1075
    const v9, 0x7f070059

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v1, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 1079
    .line 1080
    .line 1081
    move-result v1

    .line 1082
    invoke-virtual {v13, v8, v1, v8, v8}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 1083
    .line 1084
    .line 1085
    invoke-virtual {v3, v12}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v3, v13}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1089
    .line 1090
    .line 1091
    invoke-virtual {v12, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1092
    .line 1093
    .line 1094
    invoke-virtual {v12, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1095
    .line 1096
    .line 1097
    invoke-virtual {v13, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1098
    .line 1099
    .line 1100
    invoke-virtual {v13, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1101
    .line 1102
    .line 1103
    invoke-virtual {v3}, Landroid/widget/LinearLayout;->requestLayout()V

    .line 1104
    .line 1105
    .line 1106
    :cond_1a
    if-eqz v6, :cond_20

    .line 1107
    .line 1108
    const v1, 0x7f0a01b4

    .line 1109
    .line 1110
    .line 1111
    invoke-virtual {v2, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1112
    .line 1113
    .line 1114
    move-result-object v1

    .line 1115
    invoke-virtual {v1, v7}, Landroid/view/View;->setVisibility(I)V

    .line 1116
    .line 1117
    .line 1118
    goto/16 :goto_11

    .line 1119
    .line 1120
    :cond_1b
    invoke-virtual/range {p0 .. p0}, Lac;->D()Lah;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v1

    .line 1124
    iget-object v3, v0, Lgsn;->ah:Lgsf;

    .line 1125
    .line 1126
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v4

    .line 1130
    const v5, 0x7f0d0057

    .line 1131
    .line 1132
    .line 1133
    invoke-virtual {v4, v5, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v2

    .line 1137
    iget-object v4, v3, Lgsf;->a:Ljava/lang/String;

    .line 1138
    .line 1139
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1140
    .line 1141
    .line 1142
    move-result v4

    .line 1143
    const v5, 0x7f0a0114

    .line 1144
    .line 1145
    .line 1146
    if-nez v4, :cond_1f

    .line 1147
    .line 1148
    invoke-virtual {v2, v5}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v4

    .line 1152
    check-cast v4, Landroid/widget/TextView;

    .line 1153
    .line 1154
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v5

    .line 1158
    invoke-static {}, Lgrx;->a()Lgvn;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v6

    .line 1162
    sget-object v7, Lgvn;->a:Lgvn;

    .line 1163
    .line 1164
    if-ne v6, v7, :cond_1d

    .line 1165
    .line 1166
    iget-boolean v6, v0, Lgsn;->aq:Z

    .line 1167
    .line 1168
    if-eqz v6, :cond_1c

    .line 1169
    .line 1170
    const v6, 0x7f130279

    .line 1171
    .line 1172
    .line 1173
    goto :goto_10

    .line 1174
    :cond_1c
    const v6, 0x7f130178

    .line 1175
    .line 1176
    .line 1177
    goto :goto_10

    .line 1178
    :cond_1d
    iget-boolean v6, v0, Lgsn;->aq:Z

    .line 1179
    .line 1180
    if-eqz v6, :cond_1e

    .line 1181
    .line 1182
    const v6, 0x7f13027a

    .line 1183
    .line 1184
    .line 1185
    goto :goto_10

    .line 1186
    :cond_1e
    const v6, 0x7f130179

    .line 1187
    .line 1188
    .line 1189
    :goto_10
    iget-object v7, v3, Lgsf;->a:Ljava/lang/String;

    .line 1190
    .line 1191
    invoke-static {v7}, Lgvo;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v7

    .line 1195
    iget-wide v9, v3, Lgsf;->c:J

    .line 1196
    .line 1197
    invoke-static {v1, v9, v10}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v1

    .line 1201
    filled-new-array {v7, v1}, [Ljava/lang/Object;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v1

    .line 1205
    invoke-virtual {v5, v6, v1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v1

    .line 1209
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1210
    .line 1211
    .line 1212
    goto :goto_11

    .line 1213
    :cond_1f
    const v1, 0x7f0a0115

    .line 1214
    .line 1215
    .line 1216
    invoke-virtual {v2, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v1

    .line 1220
    check-cast v1, Landroid/widget/TextView;

    .line 1221
    .line 1222
    const v3, 0x7f13017a

    .line 1223
    .line 1224
    .line 1225
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(I)V

    .line 1226
    .line 1227
    .line 1228
    invoke-virtual {v2, v5}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1229
    .line 1230
    .line 1231
    move-result-object v1

    .line 1232
    check-cast v1, Landroid/widget/TextView;

    .line 1233
    .line 1234
    const v3, 0x7f130133

    .line 1235
    .line 1236
    .line 1237
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(I)V

    .line 1238
    .line 1239
    .line 1240
    :cond_20
    :goto_11
    const v1, 0x7f0a0291

    .line 1241
    .line 1242
    .line 1243
    invoke-virtual {v2, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v1

    .line 1247
    check-cast v1, Landroid/widget/ScrollView;

    .line 1248
    .line 1249
    new-instance v3, Lgsi;

    .line 1250
    .line 1251
    invoke-direct {v3, v0, v2}, Lgsi;-><init>(Lgsn;Landroid/view/View;)V

    .line 1252
    .line 1253
    .line 1254
    invoke-virtual {v1, v3}, Landroid/widget/ScrollView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 1255
    .line 1256
    .line 1257
    const v1, 0x7f0a0200

    .line 1258
    .line 1259
    .line 1260
    invoke-virtual {v2, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v1

    .line 1264
    check-cast v1, Landroid/widget/Button;

    .line 1265
    .line 1266
    new-instance v3, Lgsj;

    .line 1267
    .line 1268
    invoke-direct {v3, v0, v2}, Lgsj;-><init>(Lgsn;Landroid/view/View;)V

    .line 1269
    .line 1270
    .line 1271
    invoke-virtual {v1, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1272
    .line 1273
    .line 1274
    iget-object v1, v0, Lgsn;->af:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1275
    .line 1276
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 1277
    .line 1278
    .line 1279
    move-result v1

    .line 1280
    if-eqz v1, :cond_21

    .line 1281
    .line 1282
    const v1, 0x7f0a025c

    .line 1283
    .line 1284
    .line 1285
    invoke-virtual {v2, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v1

    .line 1289
    check-cast v1, Landroid/widget/Button;

    .line 1290
    .line 1291
    iget-object v3, v0, Lgsn;->au:Landroid/view/View$OnClickListener;

    .line 1292
    .line 1293
    invoke-virtual {v1, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1294
    .line 1295
    .line 1296
    iget-object v3, v0, Lgsn;->ak:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1297
    .line 1298
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1299
    .line 1300
    .line 1301
    move-result v3

    .line 1302
    invoke-virtual {v1, v3}, Landroid/widget/Button;->setText(I)V

    .line 1303
    .line 1304
    .line 1305
    :cond_21
    iget-object v1, v0, Lgsn;->ag:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1306
    .line 1307
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 1308
    .line 1309
    .line 1310
    move-result v1

    .line 1311
    if-eqz v1, :cond_22

    .line 1312
    .line 1313
    const v1, 0x7f0a0224

    .line 1314
    .line 1315
    .line 1316
    invoke-virtual {v2, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v1

    .line 1320
    check-cast v1, Landroid/widget/Button;

    .line 1321
    .line 1322
    iget-object v3, v0, Lgsn;->av:Landroid/view/View$OnClickListener;

    .line 1323
    .line 1324
    invoke-virtual {v1, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1325
    .line 1326
    .line 1327
    iget-object v3, v0, Lgsn;->al:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1328
    .line 1329
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1330
    .line 1331
    .line 1332
    move-result v3

    .line 1333
    invoke-virtual {v1, v3}, Landroid/widget/Button;->setText(I)V

    .line 1334
    .line 1335
    .line 1336
    :cond_22
    iget-object v1, v0, Lgsn;->aj:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1337
    .line 1338
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 1339
    .line 1340
    .line 1341
    move-result v1

    .line 1342
    if-eqz v1, :cond_23

    .line 1343
    .line 1344
    const v1, 0x7f0a0352

    .line 1345
    .line 1346
    .line 1347
    invoke-virtual {v2, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v1

    .line 1351
    check-cast v1, Landroid/widget/Button;

    .line 1352
    .line 1353
    iget-object v3, v0, Lgsn;->aw:Landroid/view/View$OnClickListener;

    .line 1354
    .line 1355
    invoke-virtual {v1, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1356
    .line 1357
    .line 1358
    iget-object v3, v0, Lgsn;->am:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1359
    .line 1360
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1361
    .line 1362
    .line 1363
    move-result v3

    .line 1364
    invoke-virtual {v1, v3}, Landroid/widget/Button;->setText(I)V

    .line 1365
    .line 1366
    .line 1367
    :cond_23
    new-instance v1, Landroid/app/AlertDialog$Builder;

    .line 1368
    .line 1369
    invoke-virtual/range {p0 .. p0}, Lac;->D()Lah;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v3

    .line 1373
    invoke-direct {v1, v3}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 1374
    .line 1375
    .line 1376
    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v3

    .line 1380
    invoke-virtual {v3, v8}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    .line 1381
    .line 1382
    .line 1383
    invoke-virtual {v1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 1384
    .line 1385
    .line 1386
    move-result-object v1

    .line 1387
    new-instance v3, Lgsk;

    .line 1388
    .line 1389
    invoke-direct {v3, v0, v1, v2}, Lgsk;-><init>(Lgsn;Landroid/app/Dialog;Landroid/view/View;)V

    .line 1390
    .line 1391
    .line 1392
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->setOnShowListener(Landroid/content/DialogInterface$OnShowListener;)V

    .line 1393
    .line 1394
    .line 1395
    return-object v1
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method

.method public final aA(ILjava/util/function/Consumer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lgsn;->af:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iput-object p2, p0, Lgsn;->ar:Ljava/util/function/Consumer;

    .line 8
    .line 9
    iget-object p0, p0, Lgsn;->ak:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 12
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

.method public final aB(Lah;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lah;->bj()Lbd;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "fragment_alert"

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lw;->p(Lbd;Ljava/lang/String;)V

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
.end method

.method public final aC(Landroid/view/View;Z)V
    .locals 6

    .line 1
    const v0, 0x7f0a0352

    .line 2
    .line 3
    .line 4
    const v1, 0x7f0a0224

    .line 5
    .line 6
    .line 7
    const v2, 0x7f0a025c

    .line 8
    .line 9
    .line 10
    const v3, 0x7f0a0200

    .line 11
    .line 12
    .line 13
    const/16 v4, 0x8

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    if-eqz p2, :cond_3

    .line 17
    .line 18
    invoke-virtual {p1, v3}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    iget-object p2, p0, Lgsn;->af:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1, v2}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object p2, p0, Lgsn;->ag:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object p0, p0, Lgsn;->aj:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    :cond_2
    return-void

    .line 71
    :cond_3
    invoke-virtual {p1, v3}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v2}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v1}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    return-void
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

.method public final ay(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lgsm;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lgsm;

    .line 14
    .line 15
    iget-object p0, p0, Lgsn;->ah:Lgsf;

    .line 16
    .line 17
    invoke-interface {v0, p0, p1}, Lgsm;->a(Lgsf;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final az(ILjava/util/function/Consumer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lgsn;->ag:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iput-object p2, p0, Lgsn;->as:Ljava/util/function/Consumer;

    .line 8
    .line 9
    iget-object p0, p0, Lgsn;->al:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 12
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

.method public final j(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Lhgz;->T(Z)V

    .line 3
    .line 4
    .line 5
    const-string v0, "dialog_layout_res"

    .line 6
    .line 7
    iget v1, p0, Lgsn;->at:I

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lgsn;->ah:Lgsf;

    .line 13
    .line 14
    iget-object v0, v0, Lgsf;->a:Ljava/lang/String;

    .line 15
    .line 16
    const-string v1, "language_name"

    .line 17
    .line 18
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lgsn;->ah:Lgsf;

    .line 22
    .line 23
    iget-wide v0, v0, Lgsf;->c:J

    .line 24
    .line 25
    const-string v2, "language_size"

    .line 26
    .line 27
    invoke-virtual {p1, v2, v0, v1}, Landroid/os/Bundle;->putLong(Ljava/lang/String;J)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lgsn;->ah:Lgsf;

    .line 31
    .line 32
    iget v0, v0, Lgsf;->d:I

    .line 33
    .line 34
    const-string v1, "language_preference"

    .line 35
    .line 36
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lgsn;->ah:Lgsf;

    .line 40
    .line 41
    iget-boolean v0, v0, Lgsf;->e:Z

    .line 42
    .line 43
    const-string v1, "language_target"

    .line 44
    .line 45
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lgsn;->ah:Lgsf;

    .line 49
    .line 50
    iget v0, v0, Lgsf;->b:I

    .line 51
    .line 52
    const-string v1, "language_usage"

    .line 53
    .line 54
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lgsn;->ah:Lgsf;

    .line 58
    .line 59
    iget v0, v0, Lgsf;->f:I

    .line 60
    .line 61
    const-string v1, "language_capability"

    .line 62
    .line 63
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lgsn;->ah:Lgsf;

    .line 67
    .line 68
    iget v0, v0, Lgsf;->g:I

    .line 69
    .line 70
    const-string v1, "language_use_area"

    .line 71
    .line 72
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    const-string v0, "for_source_language"

    .line 76
    .line 77
    iget-boolean v1, p0, Lgsn;->ao:Z

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 80
    .line 81
    .line 82
    const-string v0, "for_suw"

    .line 83
    .line 84
    iget-boolean v1, p0, Lgsn;->an:Z

    .line 85
    .line 86
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    const-string v0, "show_translation_preferences"

    .line 90
    .line 91
    iget-boolean v1, p0, Lgsn;->ap:Z

    .line 92
    .line 93
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lgsn;->af:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 97
    .line 98
    const-string v1, "positive_button_visible"

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lgsn;->ak:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 108
    .line 109
    const-string v1, "positive_button_title"

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lgsn;->ag:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 119
    .line 120
    const-string v1, "negative_button_visible"

    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lgsn;->al:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 130
    .line 131
    const-string v1, "negative_button_title"

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lgsn;->aj:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 141
    .line 142
    const-string v1, "suw_positive_button_visible"

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Lgsn;->am:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 152
    .line 153
    const-string v1, "suw_positive_button_title"

    .line 154
    .line 155
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 160
    .line 161
    .line 162
    invoke-super {p0, p1}, Lw;->j(Landroid/os/Bundle;)V

    .line 163
    .line 164
    .line 165
    return-void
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
