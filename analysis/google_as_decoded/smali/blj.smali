.class public final Lblj;
.super Lagt;
.source "PG"


# instance fields
.field final synthetic d:Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lblj;->d:Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;

    .line 2
    .line 3
    const-string p1, "807020ae8658310c74f8c61cfb6c6894"

    .line 4
    .line 5
    const-string v0, "e1d00119fdf0d0a54641abcf6bdf60fa"

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {p0, v1, p1, v0}, Lagt;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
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
.method public final a()V
    .locals 0

    .line 1
    return-void
    .line 2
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

.method public final b()V
    .locals 0

    .line 1
    return-void
    .line 2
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

.method public final c(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "CREATE TABLE IF NOT EXISTS `action_invocations` (`app_key` TEXT NOT NULL, `frequency_score` REAL NOT NULL, `last_invoke_time_in_millis` INTEGER NOT NULL, PRIMARY KEY(`app_key`))"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `action_invocation_meta` (`table_name` TEXT NOT NULL, `last_updated_time_in_millis` INTEGER NOT NULL, PRIMARY KEY(`table_name`))"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'807020ae8658310c74f8c61cfb6c6894\')"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final d(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "DROP TABLE IF EXISTS `action_invocations`"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `action_invocation_meta`"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final e(Lbdx;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lblj;->d:Lcom/google/android/apps/miphone/aiai/actions/data/ActionInvocationDatabase_Impl;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lagp;->y(Lbdx;)V

    .line 4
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

.method public final f(Lbdx;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lwl;->A(Lbdx;)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final g(Lbdx;)Lngw;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v9, Laiw;

    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v8, 0x1

    .line 12
    const-string v3, "app_key"

    .line 13
    .line 14
    const-string v4, "TEXT"

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    const/4 v6, 0x1

    .line 18
    move-object v2, v9

    .line 19
    invoke-direct/range {v2 .. v8}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    const-string v2, "app_key"

    .line 23
    .line 24
    invoke-interface {v1, v2, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    new-instance v2, Laiw;

    .line 28
    .line 29
    const/4 v15, 0x0

    .line 30
    const/16 v16, 0x1

    .line 31
    .line 32
    const-string v11, "frequency_score"

    .line 33
    .line 34
    const-string v12, "REAL"

    .line 35
    .line 36
    const/4 v13, 0x1

    .line 37
    const/4 v14, 0x0

    .line 38
    move-object v10, v2

    .line 39
    invoke-direct/range {v10 .. v16}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    const-string v3, "frequency_score"

    .line 43
    .line 44
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    new-instance v2, Laiw;

    .line 48
    .line 49
    const/4 v9, 0x0

    .line 50
    const/4 v10, 0x1

    .line 51
    const-string v5, "last_invoke_time_in_millis"

    .line 52
    .line 53
    const-string v6, "INTEGER"

    .line 54
    .line 55
    const/4 v7, 0x1

    .line 56
    const/4 v8, 0x0

    .line 57
    move-object v4, v2

    .line 58
    invoke-direct/range {v4 .. v10}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 59
    .line 60
    .line 61
    const-string v3, "last_invoke_time_in_millis"

    .line 62
    .line 63
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 67
    .line 68
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 69
    .line 70
    .line 71
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 72
    .line 73
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 74
    .line 75
    .line 76
    new-instance v4, Laiz;

    .line 77
    .line 78
    const-string v5, "action_invocations"

    .line 79
    .line 80
    invoke-direct {v4, v5, v1, v2, v3}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v0, v5}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-static {v4, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    const/4 v3, 0x0

    .line 92
    const-string v5, "\n Found:\n"

    .line 93
    .line 94
    if-nez v2, :cond_0

    .line 95
    .line 96
    new-instance v0, Lngw;

    .line 97
    .line 98
    const-string v2, "action_invocations(com.google.android.apps.miphone.aiai.actions.data.ActionInvocation).\n Expected:\n"

    .line 99
    .line 100
    invoke-static {v1, v4, v2, v5}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-direct {v0, v3, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-object v0

    .line 108
    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 109
    .line 110
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 111
    .line 112
    .line 113
    new-instance v2, Laiw;

    .line 114
    .line 115
    const/4 v11, 0x0

    .line 116
    const/4 v12, 0x1

    .line 117
    const-string v7, "table_name"

    .line 118
    .line 119
    const-string v8, "TEXT"

    .line 120
    .line 121
    const/4 v9, 0x1

    .line 122
    const/4 v10, 0x1

    .line 123
    move-object v6, v2

    .line 124
    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 125
    .line 126
    .line 127
    const-string v4, "table_name"

    .line 128
    .line 129
    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    new-instance v2, Laiw;

    .line 133
    .line 134
    const-string v7, "last_updated_time_in_millis"

    .line 135
    .line 136
    const-string v8, "INTEGER"

    .line 137
    .line 138
    const/4 v10, 0x0

    .line 139
    move-object v6, v2

    .line 140
    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 141
    .line 142
    .line 143
    const-string v4, "last_updated_time_in_millis"

    .line 144
    .line 145
    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 149
    .line 150
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 151
    .line 152
    .line 153
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 154
    .line 155
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 156
    .line 157
    .line 158
    new-instance v6, Laiz;

    .line 159
    .line 160
    const-string v7, "action_invocation_meta"

    .line 161
    .line 162
    invoke-direct {v6, v7, v1, v2, v4}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 163
    .line 164
    .line 165
    invoke-static {v0, v7}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-static {v6, v0}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-nez v1, :cond_1

    .line 174
    .line 175
    new-instance v1, Lngw;

    .line 176
    .line 177
    const-string v2, "action_invocation_meta(com.google.android.apps.miphone.aiai.actions.data.ActionInvocationMeta).\n Expected:\n"

    .line 178
    .line 179
    invoke-static {v0, v6, v2, v5}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-direct {v1, v3, v0}, Lngw;-><init>(ZLjava/lang/String;)V

    .line 184
    .line 185
    .line 186
    return-object v1

    .line 187
    :cond_1
    new-instance v0, Lngw;

    .line 188
    .line 189
    const/4 v1, 0x1

    .line 190
    const/4 v2, 0x0

    .line 191
    invoke-direct {v0, v1, v2}, Lngw;-><init>(ZLjava/lang/String;)V

    .line 192
    .line 193
    .line 194
    return-object v0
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
