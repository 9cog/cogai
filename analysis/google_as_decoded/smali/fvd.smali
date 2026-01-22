.class final Lfvd;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfvd;

.field public static final b:Lfvd;

.field public static final c:Lfvd;

.field public static final d:Lfvd;

.field public static final e:Lfvd;


# instance fields
.field private final synthetic f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfvd;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Lfvd;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfvd;->e:Lfvd;

    .line 8
    .line 9
    new-instance v0, Lfvd;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, v1}, Lfvd;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfvd;->d:Lfvd;

    .line 16
    .line 17
    new-instance v0, Lfvd;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-direct {v0, v1}, Lfvd;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lfvd;->c:Lfvd;

    .line 24
    .line 25
    new-instance v0, Lfvd;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {v0, v1}, Lfvd;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lfvd;->b:Lfvd;

    .line 32
    .line 33
    new-instance v0, Lfvd;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {v0, v1}, Lfvd;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lfvd;->a:Lfvd;

    .line 40
    .line 41
    return-void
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

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfvd;->f:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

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
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, Lfvd;->f:I

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    move-object/from16 v0, p1

    .line 17
    .line 18
    check-cast v0, Lizc;

    .line 19
    .line 20
    const-string v1, "$this$dataTypeDescriptor"

    .line 21
    .line 22
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lizm;

    .line 26
    .line 27
    const-string v6, "TRANSCRIPTION_CAPTION"

    .line 28
    .line 29
    const-string v7, "AMBIENT_ASR"

    .line 30
    .line 31
    const-string v2, "UNKNOWN"

    .line 32
    .line 33
    const-string v3, "CONVERSATION_NOTIFICATION"

    .line 34
    .line 35
    const-string v4, "CONVERSATION_RECONSTRUCTION"

    .line 36
    .line 37
    const-string v5, "MY_VOICE"

    .line 38
    .line 39
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {v2}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const-string v3, "com.google.android.apps.miphone.aiai.pecan.api.ConversationDataSource"

    .line 48
    .line 49
    invoke-direct {v1, v3, v2}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    const-string v2, "dataSource"

    .line 53
    .line 54
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 55
    .line 56
    .line 57
    const-string v1, "hasNewMessage"

    .line 58
    .line 59
    sget-object v2, Lizg;->c:Lizg;

    .line 60
    .line 61
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 62
    .line 63
    .line 64
    new-instance v1, Lizm;

    .line 65
    .line 66
    const-string v15, "NOTIFICATION_REPLIED_MESSAGE"

    .line 67
    .line 68
    const-string v16, "NOTIFICATION_REMOVED"

    .line 69
    .line 70
    const-string v2, "UNKNOWN"

    .line 71
    .line 72
    const-string v3, "CONVERSATION_ENTERED"

    .line 73
    .line 74
    const-string v4, "CONVERSATION_ZERO_STATE"

    .line 75
    .line 76
    const-string v5, "CONVERSATION_SENT"

    .line 77
    .line 78
    const-string v6, "CONVERSATION_RECEIVED"

    .line 79
    .line 80
    const-string v7, "CONVERSATION_DELETED"

    .line 81
    .line 82
    const-string v8, "CONVERSATION_EXITED"

    .line 83
    .line 84
    const-string v9, "CONVERSATION_ON_SCREEN_PAUSED"

    .line 85
    .line 86
    const-string v10, "CONVERSATION_ON_SCREEN_RESUMED"

    .line 87
    .line 88
    const-string v11, "NOTIFICATION_RECEIVED"

    .line 89
    .line 90
    const-string v12, "NOTIFICATION_SEEN"

    .line 91
    .line 92
    const-string v13, "NOTIFICATION_DIRECT_REPLIED"

    .line 93
    .line 94
    const-string v14, "NOTIFICATION_SUGGESTED_REPLY_SENT"

    .line 95
    .line 96
    filled-new-array/range {v2 .. v16}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-static {v2}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    const-string v3, "com.google.android.apps.miphone.aiai.pecan.api.UserActivity"

    .line 105
    .line 106
    invoke-direct {v1, v3, v2}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 107
    .line 108
    .line 109
    const-string v2, "userActivity"

    .line 110
    .line 111
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 112
    .line 113
    .line 114
    sget v1, Logx;->a:I

    .line 115
    .line 116
    new-instance v1, Logj;

    .line 117
    .line 118
    const-class v2, Lfvk;

    .line 119
    .line 120
    invoke-direct {v1, v2}, Logj;-><init>(Ljava/lang/Class;)V

    .line 121
    .line 122
    .line 123
    sget-object v2, Lfvd;->b:Lfvd;

    .line 124
    .line 125
    const-string v3, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationFragmentId"

    .line 126
    .line 127
    invoke-virtual {v0, v3, v1, v2}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    const-string v2, "conversationFragmentId"

    .line 132
    .line 133
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 134
    .line 135
    .line 136
    new-instance v1, Logj;

    .line 137
    .line 138
    const-class v2, Lfvl;

    .line 139
    .line 140
    invoke-direct {v1, v2}, Logj;-><init>(Ljava/lang/Class;)V

    .line 141
    .line 142
    .line 143
    sget-object v2, Lfvd;->a:Lfvd;

    .line 144
    .line 145
    const-string v3, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId"

    .line 146
    .line 147
    invoke-virtual {v0, v3, v1, v2}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    const-string v2, "conversationThreadId"

    .line 152
    .line 153
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 154
    .line 155
    .line 156
    new-instance v1, Logj;

    .line 157
    .line 158
    const-class v2, Lfvn;

    .line 159
    .line 160
    invoke-direct {v1, v2}, Logj;-><init>(Ljava/lang/Class;)V

    .line 161
    .line 162
    .line 163
    sget-object v2, Lfvd;->c:Lfvd;

    .line 164
    .line 165
    const-string v3, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId"

    .line 166
    .line 167
    invoke-virtual {v0, v3, v1, v2}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    const-string v2, "deviceUserId"

    .line 172
    .line 173
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 174
    .line 175
    .line 176
    new-instance v1, Lizq;

    .line 177
    .line 178
    new-instance v2, Logj;

    .line 179
    .line 180
    const-class v4, Lfvn;

    .line 181
    .line 182
    invoke-direct {v2, v4}, Logj;-><init>(Ljava/lang/Class;)V

    .line 183
    .line 184
    .line 185
    sget-object v4, Lfvd;->d:Lfvd;

    .line 186
    .line 187
    invoke-virtual {v0, v3, v2, v4}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-direct {v1, v2}, Lizq;-><init>(Lhie;)V

    .line 192
    .line 193
    .line 194
    const-string v2, "participantIds"

    .line 195
    .line 196
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 197
    .line 198
    .line 199
    const-string v1, "processingTimestamp"

    .line 200
    .line 201
    sget-object v2, Lizo;->c:Lizo;

    .line 202
    .line 203
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 204
    .line 205
    .line 206
    sget-object v0, Locn;->a:Locn;

    .line 207
    .line 208
    return-object v0

    .line 209
    :cond_0
    invoke-static/range {p1 .. p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    return-object v0

    .line 214
    :cond_1
    invoke-static/range {p1 .. p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    return-object v0

    .line 219
    :cond_2
    invoke-static/range {p1 .. p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    return-object v0

    .line 224
    :cond_3
    invoke-static/range {p1 .. p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    return-object v0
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
