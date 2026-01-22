.class public final Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public disallowCopyPaste:Z

.field public expandFocusRect:Z

.field public focusRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

.field public focusRectExpandPx:I

.field public interactionEvents:Ljava/util/List;

.field public interactionType:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$InteractionType;

.field public isPrimaryTask:Z

.field public isRtlContent:Z

.field public previousContents:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ContentParcelables$Contents;

.field public requestDebugInfo:Z

.field public requestStats:Z

.field public screenSessionId:J

.field public versionCode:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfri;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lfri;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 8
    .line 9
    return-void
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

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->readFromParcel(Landroid/os/Parcel;)V

    return-void
.end method

.method public static create()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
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

.method private readFromParcel(Landroid/os/Parcel;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->screenSessionId:J

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->focusRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->focusRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 26
    .line 27
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-ne v0, v3, :cond_1

    .line 34
    .line 35
    move v0, v3

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v0, v2

    .line 38
    :goto_1
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->expandFocusRect:Z

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->focusRectExpandPx:I

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->previousContents:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ContentParcelables$Contents;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ContentParcelables$Contents;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 56
    .line 57
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ContentParcelables$Contents;

    .line 62
    .line 63
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->previousContents:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ContentParcelables$Contents;

    .line 64
    .line 65
    :goto_2
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-ne v0, v3, :cond_3

    .line 70
    .line 71
    move v0, v3

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    move v0, v2

    .line 74
    :goto_3
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->requestStats:Z

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-ne v0, v3, :cond_4

    .line 81
    .line 82
    move v0, v3

    .line 83
    goto :goto_4

    .line 84
    :cond_4
    move v0, v2

    .line 85
    :goto_4
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->requestDebugInfo:Z

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-ne v0, v3, :cond_5

    .line 92
    .line 93
    move v0, v3

    .line 94
    goto :goto_5

    .line 95
    :cond_5
    move v0, v2

    .line 96
    :goto_5
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->isRtlContent:Z

    .line 97
    .line 98
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-ne v0, v3, :cond_6

    .line 103
    .line 104
    move v0, v3

    .line 105
    goto :goto_6

    .line 106
    :cond_6
    move v0, v2

    .line 107
    :goto_6
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->disallowCopyPaste:Z

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->versionCode:I

    .line 114
    .line 115
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_7

    .line 120
    .line 121
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionEvents:Ljava/util/List;

    .line 122
    .line 123
    goto :goto_9

    .line 124
    :cond_7
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    new-array v4, v0, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;

    .line 129
    .line 130
    move v5, v2

    .line 131
    :goto_7
    if-ge v5, v0, :cond_9

    .line 132
    .line 133
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    if-nez v6, :cond_8

    .line 138
    .line 139
    move-object v6, v1

    .line 140
    goto :goto_8

    .line 141
    :cond_8
    sget-object v6, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 142
    .line 143
    invoke-interface {v6, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    check-cast v6, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;

    .line 148
    .line 149
    :goto_8
    aput-object v6, v4, v5

    .line 150
    .line 151
    add-int/lit8 v5, v5, 0x1

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_9
    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionEvents:Ljava/util/List;

    .line 159
    .line 160
    :goto_9
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-nez v0, :cond_a

    .line 165
    .line 166
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionType:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$InteractionType;

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_a
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$InteractionType;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 170
    .line 171
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$InteractionType;

    .line 176
    .line 177
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionType:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$InteractionType;

    .line 178
    .line 179
    :goto_a
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    if-ne p1, v3, :cond_b

    .line 184
    .line 185
    move v2, v3

    .line 186
    :cond_b
    iput-boolean v2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->isPrimaryTask:Z

    .line 187
    .line 188
    return-void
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
.end method


# virtual methods
.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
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

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->screenSessionId:J

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->focusRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->focusRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 20
    .line 21
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;->writeToParcel(Landroid/os/Parcel;I)V

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->expandFocusRect:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 33
    .line 34
    .line 35
    :goto_1
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->focusRectExpandPx:I

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->previousContents:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ContentParcelables$Contents;

    .line 41
    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->previousContents:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ContentParcelables$Contents;

    .line 52
    .line 53
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/ContentParcelables$Contents;->writeToParcel(Landroid/os/Parcel;I)V

    .line 54
    .line 55
    .line 56
    :goto_2
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->requestStats:Z

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 65
    .line 66
    .line 67
    :goto_3
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->requestDebugInfo:Z

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 72
    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_4
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 76
    .line 77
    .line 78
    :goto_4
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->isRtlContent:Z

    .line 79
    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 83
    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_5
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 87
    .line 88
    .line 89
    :goto_5
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->disallowCopyPaste:Z

    .line 90
    .line 91
    if-eqz v0, :cond_6

    .line 92
    .line 93
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 94
    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_6
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 98
    .line 99
    .line 100
    :goto_6
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->versionCode:I

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionEvents:Ljava/util/List;

    .line 106
    .line 107
    if-nez v0, :cond_7

    .line 108
    .line 109
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 110
    .line 111
    .line 112
    goto :goto_8

    .line 113
    :cond_7
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionEvents:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionEvents:Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_9

    .line 136
    .line 137
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;

    .line 142
    .line 143
    if-nez v3, :cond_8

    .line 144
    .line 145
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 146
    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_8
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->writeToParcel(Landroid/os/Parcel;I)V

    .line 153
    .line 154
    .line 155
    goto :goto_7

    .line 156
    :cond_9
    :goto_8
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionType:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$InteractionType;

    .line 157
    .line 158
    if-nez v0, :cond_a

    .line 159
    .line 160
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 161
    .line 162
    .line 163
    goto :goto_9

    .line 164
    :cond_a
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->interactionType:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$InteractionType;

    .line 168
    .line 169
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$InteractionType;->writeToParcel(Landroid/os/Parcel;I)V

    .line 170
    .line 171
    .line 172
    :goto_9
    iget-boolean p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->isPrimaryTask:Z

    .line 173
    .line 174
    if-eqz p0, :cond_b

    .line 175
    .line 176
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_b
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 181
    .line 182
    .line 183
    return-void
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
