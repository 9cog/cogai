.class public final Ljez;
.super Lagt;
.source "PG"


# instance fields
.field final synthetic d:Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;


# direct methods
.method public constructor <init>(Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Ljez;->d:Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;

    .line 2
    .line 3
    const-string p1, "1ef9b2df3f59a8f7533251c27669ad66"

    .line 4
    .line 5
    const-string v0, "117a29873c88f02ee25d9e9887218170"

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
    const-string p0, "CREATE TABLE IF NOT EXISTS `blobs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `key` TEXT NOT NULL, `locusId` TEXT NOT NULL, `createdTimestampMillis` INTEGER NOT NULL, `updateTimestampMillis` INTEGER NOT NULL, `dtdName` TEXT NOT NULL, `blob` BLOB NOT NULL)"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_blobs_key_dtdName` ON `blobs` (`key`, `dtdName`)"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS `packages` (`blobId` INTEGER NOT NULL, `packageName` TEXT NOT NULL, PRIMARY KEY(`blobId`, `packageName`), FOREIGN KEY(`blobId`) REFERENCES `blobs`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'1ef9b2df3f59a8f7533251c27669ad66\')"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final d(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "DROP TABLE IF EXISTS `blobs`"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `packages`"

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
    .locals 1

    .line 1
    const-string v0, "PRAGMA foreign_keys = ON"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ljez;->d:Lcom/google/android/libraries/pcc/chronicle/storage/blobstore/db/BlobDatabase_Impl;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lagp;->y(Lbdx;)V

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
    const-string v3, "id"

    .line 13
    .line 14
    const-string v4, "INTEGER"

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
    const-string v2, "id"

    .line 23
    .line 24
    invoke-interface {v1, v2, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    new-instance v3, Laiw;

    .line 28
    .line 29
    const/4 v15, 0x0

    .line 30
    const/16 v16, 0x1

    .line 31
    .line 32
    const-string v11, "key"

    .line 33
    .line 34
    const-string v12, "TEXT"

    .line 35
    .line 36
    const/4 v13, 0x1

    .line 37
    const/4 v14, 0x0

    .line 38
    move-object v10, v3

    .line 39
    invoke-direct/range {v10 .. v16}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    const-string v4, "key"

    .line 43
    .line 44
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    new-instance v3, Laiw;

    .line 48
    .line 49
    const/4 v10, 0x0

    .line 50
    const/4 v11, 0x1

    .line 51
    const-string v6, "locusId"

    .line 52
    .line 53
    const-string v7, "TEXT"

    .line 54
    .line 55
    const/4 v9, 0x0

    .line 56
    move-object v5, v3

    .line 57
    invoke-direct/range {v5 .. v11}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    const-string v5, "locusId"

    .line 61
    .line 62
    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    new-instance v3, Laiw;

    .line 66
    .line 67
    const/4 v11, 0x0

    .line 68
    const/4 v12, 0x1

    .line 69
    const-string v7, "createdTimestampMillis"

    .line 70
    .line 71
    const-string v8, "INTEGER"

    .line 72
    .line 73
    const/4 v9, 0x1

    .line 74
    const/4 v10, 0x0

    .line 75
    move-object v6, v3

    .line 76
    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    const-string v5, "createdTimestampMillis"

    .line 80
    .line 81
    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    new-instance v3, Laiw;

    .line 85
    .line 86
    const-string v7, "updateTimestampMillis"

    .line 87
    .line 88
    const-string v8, "INTEGER"

    .line 89
    .line 90
    move-object v6, v3

    .line 91
    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 92
    .line 93
    .line 94
    const-string v5, "updateTimestampMillis"

    .line 95
    .line 96
    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    new-instance v3, Laiw;

    .line 100
    .line 101
    const-string v7, "dtdName"

    .line 102
    .line 103
    const-string v8, "TEXT"

    .line 104
    .line 105
    move-object v6, v3

    .line 106
    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 107
    .line 108
    .line 109
    const-string v5, "dtdName"

    .line 110
    .line 111
    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    new-instance v3, Laiw;

    .line 115
    .line 116
    const-string v7, "blob"

    .line 117
    .line 118
    const-string v8, "BLOB"

    .line 119
    .line 120
    move-object v6, v3

    .line 121
    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    const-string v6, "blob"

    .line 125
    .line 126
    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 130
    .line 131
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 132
    .line 133
    .line 134
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 135
    .line 136
    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 137
    .line 138
    .line 139
    new-instance v7, Laiy;

    .line 140
    .line 141
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-static {v4}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    const-string v5, "ASC"

    .line 150
    .line 151
    filled-new-array {v5, v5}, [Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    invoke-static {v5}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    const-string v8, "index_blobs_key_dtdName"

    .line 160
    .line 161
    invoke-direct {v7, v8, v9, v4, v5}, Laiy;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v6, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    new-instance v4, Laiz;

    .line 168
    .line 169
    const-string v5, "blobs"

    .line 170
    .line 171
    invoke-direct {v4, v5, v1, v3, v6}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v0, v5}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-static {v4, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    const/4 v5, 0x0

    .line 183
    const-string v6, "\n Found:\n"

    .line 184
    .line 185
    if-nez v3, :cond_0

    .line 186
    .line 187
    new-instance v0, Lngw;

    .line 188
    .line 189
    const-string v2, "blobs(com.google.android.libraries.pcc.chronicle.storage.blobstore.db.BlobEntity).\n Expected:\n"

    .line 190
    .line 191
    invoke-static {v1, v4, v2, v6}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-direct {v0, v5, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    .line 196
    .line 197
    .line 198
    return-object v0

    .line 199
    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 200
    .line 201
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 202
    .line 203
    .line 204
    new-instance v3, Laiw;

    .line 205
    .line 206
    const/4 v15, 0x0

    .line 207
    const/16 v16, 0x1

    .line 208
    .line 209
    const-string v11, "blobId"

    .line 210
    .line 211
    const-string v12, "INTEGER"

    .line 212
    .line 213
    const/4 v13, 0x1

    .line 214
    const/4 v14, 0x1

    .line 215
    move-object v10, v3

    .line 216
    invoke-direct/range {v10 .. v16}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 217
    .line 218
    .line 219
    const-string v4, "blobId"

    .line 220
    .line 221
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    new-instance v3, Laiw;

    .line 225
    .line 226
    const-string v11, "packageName"

    .line 227
    .line 228
    const-string v12, "TEXT"

    .line 229
    .line 230
    const/4 v14, 0x2

    .line 231
    move-object v10, v3

    .line 232
    invoke-direct/range {v10 .. v16}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 233
    .line 234
    .line 235
    const-string v7, "packageName"

    .line 236
    .line 237
    invoke-interface {v1, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 241
    .line 242
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 243
    .line 244
    .line 245
    new-instance v7, Laix;

    .line 246
    .line 247
    invoke-static {v4}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object v14

    .line 251
    invoke-static {v2}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 252
    .line 253
    .line 254
    move-result-object v15

    .line 255
    const-string v11, "blobs"

    .line 256
    .line 257
    const-string v12, "CASCADE"

    .line 258
    .line 259
    const-string v13, "CASCADE"

    .line 260
    .line 261
    move-object v10, v7

    .line 262
    invoke-direct/range {v10 .. v15}, Laix;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v3, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 269
    .line 270
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 271
    .line 272
    .line 273
    new-instance v4, Laiz;

    .line 274
    .line 275
    const-string v7, "packages"

    .line 276
    .line 277
    invoke-direct {v4, v7, v1, v3, v2}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 278
    .line 279
    .line 280
    invoke-static {v0, v7}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-static {v4, v0}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    if-nez v1, :cond_1

    .line 289
    .line 290
    new-instance v1, Lngw;

    .line 291
    .line 292
    const-string v2, "packages(com.google.android.libraries.pcc.chronicle.storage.blobstore.db.PackageEntity).\n Expected:\n"

    .line 293
    .line 294
    invoke-static {v0, v4, v2, v6}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-direct {v1, v5, v0}, Lngw;-><init>(ZLjava/lang/String;)V

    .line 299
    .line 300
    .line 301
    return-object v1

    .line 302
    :cond_1
    new-instance v0, Lngw;

    .line 303
    .line 304
    const/4 v1, 0x0

    .line 305
    invoke-direct {v0, v9, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    .line 306
    .line 307
    .line 308
    return-object v0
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
