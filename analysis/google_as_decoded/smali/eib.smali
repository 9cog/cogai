.class public final Leib;
.super Lhdv;
.source "PG"


# static fields
.field static final a:Lheb;

.field static final b:Lheb;

.field static final c:Lhef;

.field static final d:Lhee;

.field static final e:Lheb;

.field static final f:Lhef;

.field static final g:Lhef;

.field static final h:Lhee;


# instance fields
.field public final i:Lhei;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lheb;

    .line 7
    .line 8
    const-string v2, "StatsLog__enabled"

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Leib;->a:Lheb;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lheb;

    .line 21
    .line 22
    const-string v2, "StatsLog__active_users_logger_enabled"

    .line 23
    .line 24
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Leib;->b:Lheb;

    .line 28
    .line 29
    const-wide/16 v1, 0x78

    .line 30
    .line 31
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lhef;

    .line 36
    .line 37
    const-string v3, "StatsLog__active_users_logging_timeout_seconds"

    .line 38
    .line 39
    invoke-direct {v2, v3, v1}, Lhef;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    .line 40
    .line 41
    .line 42
    sput-object v2, Leib;->c:Lhef;

    .line 43
    .line 44
    const/16 v1, 0xa

    .line 45
    .line 46
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, Lhee;

    .line 51
    .line 52
    const-string v3, "StatsLog__active_users_logging_max_delay_hours"

    .line 53
    .line 54
    invoke-direct {v2, v3, v1}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 55
    .line 56
    .line 57
    sput-object v2, Leib;->d:Lhee;

    .line 58
    .line 59
    new-instance v1, Lheb;

    .line 60
    .line 61
    const-string v2, "StatsLog__active_users_logger_non_persistent"

    .line 62
    .line 63
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 64
    .line 65
    .line 66
    sput-object v1, Leib;->e:Lheb;

    .line 67
    .line 68
    const-wide/16 v0, 0x0

    .line 69
    .line 70
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    new-instance v1, Lhef;

    .line 75
    .line 76
    const-string v2, "StatsLog__active_users_logger_non_persistent_initial_delay"

    .line 77
    .line 78
    invoke-direct {v1, v2, v0}, Lhef;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    .line 79
    .line 80
    .line 81
    sput-object v1, Leib;->f:Lhef;

    .line 82
    .line 83
    const-wide/16 v0, 0x1

    .line 84
    .line 85
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v1, Lhef;

    .line 90
    .line 91
    const-string v2, "StatsLog__active_users_logger_non_persistent_period"

    .line 92
    .line 93
    invoke-direct {v1, v2, v0}, Lhef;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    .line 94
    .line 95
    .line 96
    sput-object v1, Leib;->g:Lhef;

    .line 97
    .line 98
    const/4 v0, 0x5

    .line 99
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    new-instance v1, Lhee;

    .line 104
    .line 105
    const-string v2, "StatsLog__active_users_logging_reschedule_limit"

    .line 106
    .line 107
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 108
    .line 109
    .line 110
    sput-object v1, Leib;->h:Lhee;

    .line 111
    .line 112
    return-void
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

.method public constructor <init>(Lhei;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhdv;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Leib;->i:Lhei;

    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final synthetic a()Ljava/lang/Object;
    .locals 13

    .line 1
    new-instance v0, Legt;

    .line 2
    .line 3
    invoke-direct {v0}, Legt;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Legt;->a(Z)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v2, 0x78

    .line 11
    .line 12
    invoke-virtual {v0, v2, v3}, Legt;->g(J)V

    .line 13
    .line 14
    .line 15
    const/16 v2, 0xa

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Legt;->f(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Legt;->b(Z)V

    .line 21
    .line 22
    .line 23
    const-wide/16 v1, 0x0

    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, Legt;->c(J)V

    .line 26
    .line 27
    .line 28
    const-wide/16 v1, 0x1

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Legt;->d(J)V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x5

    .line 34
    invoke-virtual {v0, v1}, Legt;->e(I)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Leib;->i:Lhei;

    .line 38
    .line 39
    sget-object v2, Leib;->a:Lheb;

    .line 40
    .line 41
    invoke-static {v1, v2}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    iput-boolean v1, v0, Legt;->a:Z

    .line 50
    .line 51
    iget-byte v1, v0, Legt;->i:B

    .line 52
    .line 53
    or-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    int-to-byte v1, v1

    .line 56
    iput-byte v1, v0, Legt;->i:B

    .line 57
    .line 58
    iget-object v1, p0, Leib;->i:Lhei;

    .line 59
    .line 60
    sget-object v2, Leib;->b:Lheb;

    .line 61
    .line 62
    invoke-static {v1, v2}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {v0, v1}, Legt;->a(Z)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Leib;->i:Lhei;

    .line 74
    .line 75
    sget-object v2, Leib;->c:Lhef;

    .line 76
    .line 77
    invoke-static {v1, v2}, Lhfc;->f(Lhei;Lhef;)Ljava/lang/Long;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 82
    .line 83
    .line 84
    move-result-wide v1

    .line 85
    invoke-virtual {v0, v1, v2}, Legt;->g(J)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Leib;->i:Lhei;

    .line 89
    .line 90
    sget-object v2, Leib;->d:Lhee;

    .line 91
    .line 92
    invoke-static {v1, v2}, Lhfc;->e(Lhei;Lhee;)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    invoke-virtual {v0, v1}, Legt;->f(I)V

    .line 101
    .line 102
    .line 103
    iget-object v1, p0, Leib;->i:Lhei;

    .line 104
    .line 105
    sget-object v2, Leib;->e:Lheb;

    .line 106
    .line 107
    invoke-static {v1, v2}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-virtual {v0, v1}, Legt;->b(Z)V

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Leib;->i:Lhei;

    .line 119
    .line 120
    sget-object v2, Leib;->f:Lhef;

    .line 121
    .line 122
    invoke-static {v1, v2}, Lhfc;->f(Lhei;Lhef;)Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 127
    .line 128
    .line 129
    move-result-wide v1

    .line 130
    invoke-virtual {v0, v1, v2}, Legt;->c(J)V

    .line 131
    .line 132
    .line 133
    iget-object v1, p0, Leib;->i:Lhei;

    .line 134
    .line 135
    sget-object v2, Leib;->g:Lhef;

    .line 136
    .line 137
    invoke-static {v1, v2}, Lhfc;->f(Lhei;Lhef;)Ljava/lang/Long;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 142
    .line 143
    .line 144
    move-result-wide v1

    .line 145
    invoke-virtual {v0, v1, v2}, Legt;->d(J)V

    .line 146
    .line 147
    .line 148
    iget-object p0, p0, Leib;->i:Lhei;

    .line 149
    .line 150
    sget-object v1, Leib;->h:Lhee;

    .line 151
    .line 152
    invoke-static {p0, v1}, Lhfc;->e(Lhei;Lhee;)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    invoke-virtual {v0, p0}, Legt;->e(I)V

    .line 161
    .line 162
    .line 163
    iget-byte p0, v0, Legt;->i:B

    .line 164
    .line 165
    const/4 v1, -0x1

    .line 166
    if-eq p0, v1, :cond_8

    .line 167
    .line 168
    new-instance p0, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    iget-byte v1, v0, Legt;->i:B

    .line 174
    .line 175
    and-int/lit8 v1, v1, 0x1

    .line 176
    .line 177
    if-nez v1, :cond_0

    .line 178
    .line 179
    const-string v1, " enabled"

    .line 180
    .line 181
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    :cond_0
    iget-byte v1, v0, Legt;->i:B

    .line 185
    .line 186
    and-int/lit8 v1, v1, 0x2

    .line 187
    .line 188
    if-nez v1, :cond_1

    .line 189
    .line 190
    const-string v1, " activeUsersLoggerEnabled"

    .line 191
    .line 192
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    :cond_1
    iget-byte v1, v0, Legt;->i:B

    .line 196
    .line 197
    and-int/lit8 v1, v1, 0x4

    .line 198
    .line 199
    if-nez v1, :cond_2

    .line 200
    .line 201
    const-string v1, " activeUsersLoggingTimeoutSeconds"

    .line 202
    .line 203
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    :cond_2
    iget-byte v1, v0, Legt;->i:B

    .line 207
    .line 208
    and-int/lit8 v1, v1, 0x8

    .line 209
    .line 210
    if-nez v1, :cond_3

    .line 211
    .line 212
    const-string v1, " activeUsersLoggingMaxDelayHours"

    .line 213
    .line 214
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    :cond_3
    iget-byte v1, v0, Legt;->i:B

    .line 218
    .line 219
    and-int/lit8 v1, v1, 0x10

    .line 220
    .line 221
    if-nez v1, :cond_4

    .line 222
    .line 223
    const-string v1, " activeUsersLoggerNonPersistent"

    .line 224
    .line 225
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    :cond_4
    iget-byte v1, v0, Legt;->i:B

    .line 229
    .line 230
    and-int/lit8 v1, v1, 0x20

    .line 231
    .line 232
    if-nez v1, :cond_5

    .line 233
    .line 234
    const-string v1, " activeUsersLoggerNonPersistentInitialDelay"

    .line 235
    .line 236
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    :cond_5
    iget-byte v1, v0, Legt;->i:B

    .line 240
    .line 241
    and-int/lit8 v1, v1, 0x40

    .line 242
    .line 243
    if-nez v1, :cond_6

    .line 244
    .line 245
    const-string v1, " activeUsersLoggerNonPersistentPeriod"

    .line 246
    .line 247
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    :cond_6
    iget-byte v0, v0, Legt;->i:B

    .line 251
    .line 252
    and-int/lit16 v0, v0, 0x80

    .line 253
    .line 254
    if-nez v0, :cond_7

    .line 255
    .line 256
    const-string v0, " activeUsersLoggerRescheduleLimit"

    .line 257
    .line 258
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 262
    .line 263
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    const-string v1, "Missing required properties:"

    .line 268
    .line 269
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw v0

    .line 277
    :cond_8
    new-instance p0, Legu;

    .line 278
    .line 279
    iget-boolean v2, v0, Legt;->a:Z

    .line 280
    .line 281
    iget-boolean v3, v0, Legt;->b:Z

    .line 282
    .line 283
    iget-wide v4, v0, Legt;->c:J

    .line 284
    .line 285
    iget v6, v0, Legt;->d:I

    .line 286
    .line 287
    iget-boolean v7, v0, Legt;->e:Z

    .line 288
    .line 289
    iget-wide v8, v0, Legt;->f:J

    .line 290
    .line 291
    iget-wide v10, v0, Legt;->g:J

    .line 292
    .line 293
    iget v12, v0, Legt;->h:I

    .line 294
    .line 295
    move-object v1, p0

    .line 296
    invoke-direct/range {v1 .. v12}, Legu;-><init>(ZZJIZJJI)V

    .line 297
    .line 298
    .line 299
    return-object p0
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
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method
