.class public abstract Lnob;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnxs;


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
.method public final d()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lnob;->s()Lnub;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, Lnub;->f:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lnob;->s()Lnub;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object v0, p0, Lnub;->j:Lnza;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget v0, v0, Lnza;->c:I

    .line 18
    .line 19
    if-lez v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {p0, v0, v1}, Lnub;->b(ZZ)V

    .line 24
    .line 25
    .line 26
    :cond_0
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
.end method

.method public final f()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lnob;->p()Lnoa;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object v0, p0, Lnoa;->c:Lntx;

    .line 6
    .line 7
    iput-object p0, v0, Lntx;->a:Lntu;

    .line 8
    .line 9
    iput-object v0, p0, Lnoa;->p:Lntx;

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
.end method

.method public final g(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lnob;->p()Lnoa;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object v0, p0, Lnoa;->p:Lntx;

    .line 6
    .line 7
    sget v0, Lobq;->a:I

    .line 8
    .line 9
    new-instance v0, Lnnz;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, Lnnz;-><init>(Lnoa;I)V

    .line 12
    .line 13
    .line 14
    check-cast p0, Lnrk;

    .line 15
    .line 16
    iget-object p0, p0, Lnrk;->v:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter p0

    .line 19
    :try_start_0
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 20
    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p1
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

.method public final h(Lngf;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lnob;->s()Lnub;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iput-object p1, p0, Lnub;->b:Lngf;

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

.method public final n(Ljava/io/InputStream;)V
    .locals 8

    .line 1
    const-string v0, "Failed to frame message"

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Lnob;->s()Lnub;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-boolean v1, v1, Lnub;->f:Z

    .line 8
    .line 9
    if-nez v1, :cond_a

    .line 10
    .line 11
    invoke-virtual {p0}, Lnob;->s()Lnub;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-boolean v1, p0, Lnub;->f:Z

    .line 16
    .line 17
    if-nez v1, :cond_9

    .line 18
    .line 19
    iget v1, p0, Lnub;->g:I

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    add-int/2addr v1, v2

    .line 23
    iput v1, p0, Lnub;->g:I

    .line 24
    .line 25
    iget v1, p0, Lnub;->h:I

    .line 26
    .line 27
    add-int/2addr v1, v2

    .line 28
    iput v1, p0, Lnub;->h:I

    .line 29
    .line 30
    const-wide/16 v3, 0x0

    .line 31
    .line 32
    iput-wide v3, p0, Lnub;->i:J

    .line 33
    .line 34
    iget-object v1, p0, Lnub;->e:Lnxr;

    .line 35
    .line 36
    invoke-static {v1}, Lnxr;->e(Lnxr;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lnub;->b:Lngf;

    .line 40
    .line 41
    sget-object v3, Lngd;->a:Lnge;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 42
    .line 43
    :try_start_1
    invoke-virtual {p1}, Ljava/io/InputStream;->available()I

    .line 44
    .line 45
    .line 46
    move-result v4
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lnki; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 47
    const-string v5, "message too large %d > %d"

    .line 48
    .line 49
    const/4 v6, -0x1

    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    if-eq v1, v3, :cond_2

    .line 53
    .line 54
    :try_start_2
    new-instance v1, Lnty;

    .line 55
    .line 56
    invoke-direct {v1}, Lnty;-><init>()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lnki; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 57
    .line 58
    .line 59
    :try_start_3
    invoke-static {p1, v1}, Lnub;->a(Ljava/io/InputStream;Ljava/io/OutputStream;)I

    .line 60
    .line 61
    .line 62
    move-result v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 63
    :try_start_4
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    .line 64
    .line 65
    .line 66
    iget v7, p0, Lnub;->a:I

    .line 67
    .line 68
    if-ltz v7, :cond_1

    .line 69
    .line 70
    if-gt v3, v7, :cond_0

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    sget-object v1, Lnkf;->g:Lnkf;

    .line 74
    .line 75
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 76
    .line 77
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    iget p0, p0, Lnub;->a:I

    .line 82
    .line 83
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    filled-new-array {v3, p0}, [Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-static {v2, v5, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v1, p0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    new-instance v1, Lnki;

    .line 100
    .line 101
    invoke-direct {v1, p0}, Lnki;-><init>(Lnkf;)V

    .line 102
    .line 103
    .line 104
    throw v1

    .line 105
    :cond_1
    :goto_0
    invoke-virtual {p0, v1, v2}, Lnub;->c(Lnty;Z)V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :catchall_0
    move-exception p0

    .line 110
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    .line 111
    .line 112
    .line 113
    throw p0

    .line 114
    :cond_2
    const/4 v1, 0x0

    .line 115
    if-eq v4, v6, :cond_6

    .line 116
    .line 117
    int-to-long v2, v4

    .line 118
    iput-wide v2, p0, Lnub;->i:J

    .line 119
    .line 120
    iget v2, p0, Lnub;->a:I

    .line 121
    .line 122
    if-ltz v2, :cond_4

    .line 123
    .line 124
    if-gt v4, v2, :cond_3

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_3
    sget-object v1, Lnkf;->g:Lnkf;

    .line 128
    .line 129
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 130
    .line 131
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    iget p0, p0, Lnub;->a:I

    .line 136
    .line 137
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    filled-new-array {v3, p0}, [Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {v2, v5, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-virtual {v1, p0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    new-instance v1, Lnki;

    .line 154
    .line 155
    invoke-direct {v1, p0}, Lnki;-><init>(Lnkf;)V

    .line 156
    .line 157
    .line 158
    throw v1

    .line 159
    :cond_4
    :goto_1
    iget-object v2, p0, Lnub;->d:Ljava/nio/ByteBuffer;

    .line 160
    .line 161
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 162
    .line 163
    .line 164
    iget-object v2, p0, Lnub;->d:Ljava/nio/ByteBuffer;

    .line 165
    .line 166
    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 171
    .line 172
    .line 173
    iget-object v2, p0, Lnub;->j:Lnza;

    .line 174
    .line 175
    if-nez v2, :cond_5

    .line 176
    .line 177
    iget-object v2, p0, Lnub;->d:Ljava/nio/ByteBuffer;

    .line 178
    .line 179
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->position()I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    add-int/2addr v2, v4

    .line 184
    invoke-static {v2}, Lobr;->e(I)Lnza;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    iput-object v2, p0, Lnub;->j:Lnza;

    .line 189
    .line 190
    :cond_5
    iget-object v2, p0, Lnub;->d:Ljava/nio/ByteBuffer;

    .line 191
    .line 192
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    iget-object v3, p0, Lnub;->d:Ljava/nio/ByteBuffer;

    .line 197
    .line 198
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->position()I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    invoke-virtual {p0, v2, v1, v3}, Lnub;->d([BII)V

    .line 203
    .line 204
    .line 205
    iget-object v1, p0, Lnub;->c:Lntz;

    .line 206
    .line 207
    invoke-static {p1, v1}, Lnub;->a(Ljava/io/InputStream;Ljava/io/OutputStream;)I

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    goto :goto_2

    .line 212
    :cond_6
    new-instance v2, Lnty;

    .line 213
    .line 214
    invoke-direct {v2}, Lnty;-><init>()V

    .line 215
    .line 216
    .line 217
    invoke-static {p1, v2}, Lnub;->a(Ljava/io/InputStream;Ljava/io/OutputStream;)I

    .line 218
    .line 219
    .line 220
    move-result v3

    .line 221
    invoke-virtual {p0, v2, v1}, Lnub;->c(Lnty;Z)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lnki; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 222
    .line 223
    .line 224
    :goto_2
    if-eq v4, v6, :cond_8

    .line 225
    .line 226
    if-ne v3, v4, :cond_7

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_7
    :try_start_5
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    filled-new-array {p0, v0}, [Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    const-string v0, "Message length inaccurate %s != %s"

    .line 242
    .line 243
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    sget-object v0, Lnkf;->j:Lnkf;

    .line 248
    .line 249
    invoke-virtual {v0, p0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    new-instance v0, Lnki;

    .line 254
    .line 255
    invoke-direct {v0, p0}, Lnki;-><init>(Lnkf;)V

    .line 256
    .line 257
    .line 258
    throw v0

    .line 259
    :cond_8
    :goto_3
    iget-object v0, p0, Lnub;->e:Lnxr;

    .line 260
    .line 261
    invoke-static {v0}, Lnxr;->e(Lnxr;)V

    .line 262
    .line 263
    .line 264
    iget-object v0, p0, Lnub;->e:Lnxr;

    .line 265
    .line 266
    iget-wide v1, p0, Lnub;->i:J

    .line 267
    .line 268
    invoke-virtual {v0, v1, v2}, Lnxr;->a(J)V

    .line 269
    .line 270
    .line 271
    iget-object p0, p0, Lnub;->e:Lnxr;

    .line 272
    .line 273
    invoke-static {p0}, Lnxr;->e(Lnxr;)V

    .line 274
    .line 275
    .line 276
    goto :goto_4

    .line 277
    :catch_0
    move-exception p0

    .line 278
    sget-object v1, Lnkf;->j:Lnkf;

    .line 279
    .line 280
    invoke-virtual {v1, v0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v0, p0}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    new-instance v0, Lnki;

    .line 289
    .line 290
    invoke-direct {v0, p0}, Lnki;-><init>(Lnkf;)V

    .line 291
    .line 292
    .line 293
    throw v0

    .line 294
    :catch_1
    move-exception p0

    .line 295
    throw p0

    .line 296
    :catch_2
    move-exception p0

    .line 297
    sget-object v1, Lnkf;->j:Lnkf;

    .line 298
    .line 299
    invoke-virtual {v1, v0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-virtual {v0, p0}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    new-instance v0, Lnki;

    .line 308
    .line 309
    invoke-direct {v0, p0}, Lnki;-><init>(Lnkf;)V

    .line 310
    .line 311
    .line 312
    throw v0

    .line 313
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 314
    .line 315
    const-string v0, "Framer already closed"

    .line 316
    .line 317
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 321
    :cond_a
    :goto_4
    invoke-static {p1}, Lnrh;->g(Ljava/io/Closeable;)V

    .line 322
    .line 323
    .line 324
    return-void

    .line 325
    :catchall_1
    move-exception p0

    .line 326
    invoke-static {p1}, Lnrh;->g(Ljava/io/Closeable;)V

    .line 327
    .line 328
    .line 329
    throw p0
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

.method public o()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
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

.method protected abstract p()Lnoa;
.end method

.method protected abstract s()Lnub;
.end method
