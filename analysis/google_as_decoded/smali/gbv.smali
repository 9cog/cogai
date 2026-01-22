.class final Lgbv;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lgbv;

.field public static final b:Lgbv;

.field public static final c:Lgbv;

.field public static final d:Lgbv;


# instance fields
.field private final synthetic e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lgbv;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lgbv;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lgbv;->d:Lgbv;

    .line 8
    .line 9
    new-instance v0, Lgbv;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Lgbv;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lgbv;->c:Lgbv;

    .line 16
    .line 17
    new-instance v0, Lgbv;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, v1}, Lgbv;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lgbv;->b:Lgbv;

    .line 24
    .line 25
    new-instance v0, Lgbv;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Lgbv;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lgbv;->a:Lgbv;

    .line 32
    .line 33
    return-void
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
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgbv;->e:I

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
    .locals 5

    .line 1
    iget p0, p0, Lgbv;->e:I

    .line 2
    .line 3
    const-string v0, "rawText"

    .line 4
    .line 5
    const-string v1, "$this$dataTypeDescriptor"

    .line 6
    .line 7
    if-eqz p0, :cond_2

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq p0, v2, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    check-cast p1, Lizc;

    .line 16
    .line 17
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lizr;->c:Lizr;

    .line 21
    .line 22
    const-string v0, "version"

    .line 23
    .line 24
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 25
    .line 26
    .line 27
    new-instance p0, Lizm;

    .line 28
    .line 29
    const-string v1, "PHISHING"

    .line 30
    .line 31
    const-string v2, "PASSWORD_THEFT"

    .line 32
    .line 33
    const-string v3, "OTHER"

    .line 34
    .line 35
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v2, "com.google.android.apps.miphone.aiai.safecomms.common.ConversationAnalysisResult.RiskType"

    .line 44
    .line 45
    invoke-direct {p0, v2, v1}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    const-string v1, "riskType"

    .line 49
    .line 50
    invoke-virtual {p1, v1, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, Lizm;

    .line 54
    .line 55
    const-string v1, "AMBIGUOUS"

    .line 56
    .line 57
    const-string v2, "HARMFUL"

    .line 58
    .line 59
    const-string v3, "NOT_APPLICABLE"

    .line 60
    .line 61
    const-string v4, "SAFE"

    .line 62
    .line 63
    filled-new-array {v3, v4, v1, v2}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {v1}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const-string v2, "com.google.android.apps.miphone.aiai.safecomms.common.ConversationAnalysisResult.Verdict"

    .line 72
    .line 73
    invoke-direct {p0, v2, v1}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 74
    .line 75
    .line 76
    const-string v1, "verdict"

    .line 77
    .line 78
    invoke-virtual {p1, v1, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 79
    .line 80
    .line 81
    new-instance p0, Lizq;

    .line 82
    .line 83
    sget v1, Logx;->a:I

    .line 84
    .line 85
    new-instance v1, Logj;

    .line 86
    .line 87
    const-class v2, Lgbs;

    .line 88
    .line 89
    invoke-direct {v1, v2}, Logj;-><init>(Ljava/lang/Class;)V

    .line 90
    .line 91
    .line 92
    sget-object v2, Lgbv;->a:Lgbv;

    .line 93
    .line 94
    const-string v3, "com.google.android.apps.miphone.aiai.safecomms.common.Message"

    .line 95
    .line 96
    invoke-virtual {p1, v3, v1, v2}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-direct {p0, v1}, Lizq;-><init>(Lhie;)V

    .line 101
    .line 102
    .line 103
    const-string v1, "harmfulMessages"

    .line 104
    .line 105
    invoke-virtual {p1, v1, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 106
    .line 107
    .line 108
    new-instance p0, Logj;

    .line 109
    .line 110
    const-class v1, Lgbr;

    .line 111
    .line 112
    invoke-direct {p0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 113
    .line 114
    .line 115
    sget-object v1, Lgbv;->c:Lgbv;

    .line 116
    .line 117
    const-string v2, "com.google.android.apps.miphone.aiai.safecomms.common.ConversationContext"

    .line 118
    .line 119
    invoke-virtual {p1, v2, p0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    const-string v1, "conversationContext"

    .line 124
    .line 125
    invoke-virtual {p1, v1, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 126
    .line 127
    .line 128
    sget-object p0, Lizr;->c:Lizr;

    .line 129
    .line 130
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 131
    .line 132
    .line 133
    sget-object p0, Locn;->a:Locn;

    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_0
    check-cast p1, Lizc;

    .line 137
    .line 138
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const-string p0, "appPackageName"

    .line 142
    .line 143
    sget-object v0, Lizx;->c:Lizx;

    .line 144
    .line 145
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 146
    .line 147
    .line 148
    new-instance p0, Lizm;

    .line 149
    .line 150
    const-string v0, "SCREEN_CONTENTS"

    .line 151
    .line 152
    const-string v1, "NOTIFICATION"

    .line 153
    .line 154
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    const-string v1, "com.google.android.apps.miphone.aiai.safecomms.common.ConversationContext.Source"

    .line 163
    .line 164
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 165
    .line 166
    .line 167
    const-string v0, "lastSource"

    .line 168
    .line 169
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 170
    .line 171
    .line 172
    new-instance p0, Lizt;

    .line 173
    .line 174
    sget-object v0, Lizx;->c:Lizx;

    .line 175
    .line 176
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 177
    .line 178
    .line 179
    const-string v0, "notificationKey"

    .line 180
    .line 181
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 182
    .line 183
    .line 184
    new-instance p0, Lizt;

    .line 185
    .line 186
    sget-object v0, Lizx;->c:Lizx;

    .line 187
    .line 188
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 189
    .line 190
    .line 191
    const-string v0, "conversationThreadId"

    .line 192
    .line 193
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 194
    .line 195
    .line 196
    sget-object p0, Locn;->a:Locn;

    .line 197
    .line 198
    return-object p0

    .line 199
    :cond_1
    check-cast p1, Lizc;

    .line 200
    .line 201
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    sget-object p0, Lizx;->c:Lizx;

    .line 205
    .line 206
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 207
    .line 208
    .line 209
    sget-object p0, Locn;->a:Locn;

    .line 210
    .line 211
    return-object p0

    .line 212
    :cond_2
    check-cast p1, Lizc;

    .line 213
    .line 214
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    sget-object p0, Lizx;->c:Lizx;

    .line 218
    .line 219
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 220
    .line 221
    .line 222
    sget p0, Logx;->a:I

    .line 223
    .line 224
    new-instance p0, Logj;

    .line 225
    .line 226
    const-class v0, Lgbt;

    .line 227
    .line 228
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 229
    .line 230
    .line 231
    sget-object v0, Lgbv;->b:Lgbv;

    .line 232
    .line 233
    const-string v1, "com.google.android.apps.miphone.aiai.safecomms.common.Sender"

    .line 234
    .line 235
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    const-string v0, "sender"

    .line 240
    .line 241
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 242
    .line 243
    .line 244
    sget-object p0, Locn;->a:Locn;

    .line 245
    .line 246
    return-object p0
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
