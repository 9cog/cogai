.class public final Lbtl;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field final synthetic a:J

.field final synthetic b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

.field final synthetic c:Lbdy;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;JLbdy;)V
    .locals 0

    .line 1
    iput-wide p2, p0, Lbtl;->a:J

    .line 2
    .line 3
    iput-object p4, p0, Lbtl;->c:Lbdy;

    .line 4
    .line 5
    iput-object p1, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.end method


# virtual methods
.method public final a(Lhth;)V
    .locals 14

    .line 1
    iget-object v0, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->o:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {}, Lhnd;->L()Lj$/time/Duration;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iget-wide v2, p0, Lbtl;->a:J

    .line 20
    .line 21
    sub-long/2addr v0, v2

    .line 22
    iget-object v2, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 23
    .line 24
    iget-object v3, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 25
    .line 26
    iget v3, v3, Lbsx;->o:I

    .line 27
    .line 28
    int-to-long v3, v3

    .line 29
    cmp-long v0, v0, v3

    .line 30
    .line 31
    if-lez v0, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, Lbtl;->c:Lbdy;

    .line 34
    .line 35
    const/4 p1, 0x5

    .line 36
    invoke-virtual {v2, p0, p1}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->e(Lbdy;I)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object v0, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->e:Lnco;

    .line 41
    .line 42
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lhte;

    .line 47
    .line 48
    iget-object p1, p1, Lhth;->a:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    invoke-interface {v0, p1}, Lhte;->a(Landroid/graphics/Bitmap;)Lmrk;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v0, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->e:Lnco;

    .line 57
    .line 58
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lhte;

    .line 63
    .line 64
    invoke-interface {v0, p1}, Lhte;->d(Lmrk;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iget-object v1, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 69
    .line 70
    iget-object v1, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->u:Lbtm;

    .line 71
    .line 72
    iget v2, v1, Lbtm;->a:I

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    if-gez v2, :cond_2

    .line 76
    .line 77
    move v2, v3

    .line 78
    :cond_2
    const/4 v4, 0x1

    .line 79
    add-int/2addr v2, v4

    .line 80
    iput v2, v1, Lbtm;->a:I

    .line 81
    .line 82
    iget v2, v1, Lbtm;->b:I

    .line 83
    .line 84
    if-gez v2, :cond_3

    .line 85
    .line 86
    goto/16 :goto_5

    .line 87
    .line 88
    :cond_3
    if-eqz p1, :cond_10

    .line 89
    .line 90
    iget-object v2, p1, Lmrk;->b:Lmoo;

    .line 91
    .line 92
    invoke-interface {v2}, Lmoo;->size()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_10

    .line 97
    .line 98
    iget v2, v1, Lbtm;->b:I

    .line 99
    .line 100
    add-int/2addr v2, v4

    .line 101
    iput v2, v1, Lbtm;->b:I

    .line 102
    .line 103
    iget-object v2, p1, Lmrk;->b:Lmoo;

    .line 104
    .line 105
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :cond_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-eqz v5, :cond_10

    .line 114
    .line 115
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    check-cast v5, Lmrj;

    .line 120
    .line 121
    sget-object v6, Lmrm;->b:Lmnx;

    .line 122
    .line 123
    invoke-virtual {v5, v6}, Lmnv;->c(Lmnx;)V

    .line 124
    .line 125
    .line 126
    iget-object v7, v5, Lmnv;->i:Lmnn;

    .line 127
    .line 128
    iget-object v8, v6, Lmnx;->d:Lmnw;

    .line 129
    .line 130
    invoke-virtual {v7, v8}, Lmnn;->k(Lmnw;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    if-nez v7, :cond_5

    .line 135
    .line 136
    iget-object v6, v6, Lmnx;->b:Ljava/lang/Object;

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_5
    invoke-virtual {v6, v7}, Lmnx;->ae(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    :goto_0
    check-cast v6, Lmrm;

    .line 144
    .line 145
    iget-object v6, v6, Lmrm;->c:Lmrl;

    .line 146
    .line 147
    if-nez v6, :cond_6

    .line 148
    .line 149
    sget-object v6, Lmrl;->a:Lmrl;

    .line 150
    .line 151
    :cond_6
    iget-object v6, v6, Lmrl;->b:Lmrp;

    .line 152
    .line 153
    if-nez v6, :cond_7

    .line 154
    .line 155
    sget-object v6, Lmrp;->a:Lmrp;

    .line 156
    .line 157
    :cond_7
    iget v6, v6, Lmrp;->b:I

    .line 158
    .line 159
    and-int/2addr v6, v4

    .line 160
    if-eqz v6, :cond_4

    .line 161
    .line 162
    iput-object v5, v1, Lbtm;->j:Lmrj;

    .line 163
    .line 164
    iget v2, v1, Lbtm;->a:I

    .line 165
    .line 166
    iput v2, v1, Lbtm;->k:I

    .line 167
    .line 168
    iget-object v2, p1, Lmrk;->b:Lmoo;

    .line 169
    .line 170
    invoke-interface {v2}, Lmoo;->size()I

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    iput v2, v1, Lbtm;->l:I

    .line 175
    .line 176
    iget v2, v1, Lbtm;->e:I

    .line 177
    .line 178
    add-int/2addr v2, v4

    .line 179
    iput v2, v1, Lbtm;->e:I

    .line 180
    .line 181
    iget v2, v1, Lbtm;->f:I

    .line 182
    .line 183
    add-int/2addr v2, v0

    .line 184
    iput v2, v1, Lbtm;->f:I

    .line 185
    .line 186
    iget v2, v5, Lmrj;->g:F

    .line 187
    .line 188
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    iput v2, v1, Lbtm;->g:I

    .line 193
    .line 194
    iget-object v2, v5, Lmrj;->b:Lmrg;

    .line 195
    .line 196
    if-nez v2, :cond_8

    .line 197
    .line 198
    sget-object v2, Lmrg;->a:Lmrg;

    .line 199
    .line 200
    :cond_8
    iget v6, v2, Lmrg;->d:F

    .line 201
    .line 202
    iget v7, v2, Lmrg;->b:F

    .line 203
    .line 204
    sub-float/2addr v6, v7

    .line 205
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    iput v6, v1, Lbtm;->h:I

    .line 214
    .line 215
    iget v6, v2, Lmrg;->e:F

    .line 216
    .line 217
    iget v2, v2, Lmrg;->c:F

    .line 218
    .line 219
    sub-float/2addr v6, v2

    .line 220
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    iput v2, v1, Lbtm;->i:I

    .line 229
    .line 230
    iget-object v2, v5, Lmrj;->c:Lmoo;

    .line 231
    .line 232
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    :cond_9
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    if-eqz v5, :cond_10

    .line 241
    .line 242
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    check-cast v5, Lmri;

    .line 247
    .line 248
    iget v6, v5, Lmri;->b:I

    .line 249
    .line 250
    invoke-static {v6}, Lmic;->O(I)I

    .line 251
    .line 252
    .line 253
    move-result v7

    .line 254
    const/4 v8, 0x2

    .line 255
    if-nez v7, :cond_a

    .line 256
    .line 257
    goto :goto_3

    .line 258
    :cond_a
    if-ne v7, v4, :cond_d

    .line 259
    .line 260
    iget v7, v1, Lbtm;->c:I

    .line 261
    .line 262
    iget v9, v5, Lmri;->c:I

    .line 263
    .line 264
    invoke-static {v9}, La;->E(I)I

    .line 265
    .line 266
    .line 267
    move-result v9

    .line 268
    if-nez v9, :cond_c

    .line 269
    .line 270
    :cond_b
    move v9, v3

    .line 271
    goto :goto_2

    .line 272
    :cond_c
    if-ne v9, v8, :cond_b

    .line 273
    .line 274
    move v9, v4

    .line 275
    :goto_2
    add-int/2addr v7, v9

    .line 276
    iput v7, v1, Lbtm;->c:I

    .line 277
    .line 278
    :cond_d
    :goto_3
    invoke-static {v6}, Lmic;->O(I)I

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    if-eqz v6, :cond_9

    .line 283
    .line 284
    if-ne v6, v8, :cond_9

    .line 285
    .line 286
    iget v6, v1, Lbtm;->d:I

    .line 287
    .line 288
    iget v5, v5, Lmri;->c:I

    .line 289
    .line 290
    invoke-static {v5}, La;->E(I)I

    .line 291
    .line 292
    .line 293
    move-result v5

    .line 294
    if-nez v5, :cond_f

    .line 295
    .line 296
    :cond_e
    move v5, v3

    .line 297
    goto :goto_4

    .line 298
    :cond_f
    if-ne v5, v8, :cond_e

    .line 299
    .line 300
    move v5, v4

    .line 301
    :goto_4
    add-int/2addr v6, v5

    .line 302
    iput v6, v1, Lbtm;->d:I

    .line 303
    .line 304
    goto :goto_1

    .line 305
    :cond_10
    :goto_5
    iget-object v1, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 306
    .line 307
    iget v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->x:I

    .line 308
    .line 309
    add-int/2addr v2, v4

    .line 310
    iput v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->x:I

    .line 311
    .line 312
    iget-object v1, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 313
    .line 314
    iget v1, v1, Lbsx;->b:I

    .line 315
    .line 316
    sget-object v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 317
    .line 318
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    const/16 v4, 0x184

    .line 323
    .line 324
    const-string v5, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService$2"

    .line 325
    .line 326
    const-string v6, "onNewFrame"

    .line 327
    .line 328
    const-string v7, "AttentionCheckService.java"

    .line 329
    .line 330
    invoke-interface {v2, v5, v6, v4, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    move-object v8, v2

    .line 335
    check-cast v8, Llpe;

    .line 336
    .line 337
    iget-object v2, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 338
    .line 339
    iget v2, v2, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->x:I

    .line 340
    .line 341
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 342
    .line 343
    .line 344
    move-result-object v10

    .line 345
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 346
    .line 347
    .line 348
    move-result-object v11

    .line 349
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 350
    .line 351
    .line 352
    move-result-object v12

    .line 353
    if-nez p1, :cond_11

    .line 354
    .line 355
    const-string p1, "(No face detected)"

    .line 356
    .line 357
    goto :goto_6

    .line 358
    :cond_11
    const-string p1, ""

    .line 359
    .line 360
    :goto_6
    move-object v13, p1

    .line 361
    const-string v9, "(%s out of %s) Attention on: %s %s"

    .line 362
    .line 363
    invoke-interface/range {v8 .. v13}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    if-nez v0, :cond_13

    .line 367
    .line 368
    iget-object p1, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 369
    .line 370
    iget p1, p1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->x:I

    .line 371
    .line 372
    if-le p1, v1, :cond_12

    .line 373
    .line 374
    goto :goto_7

    .line 375
    :cond_12
    return-void

    .line 376
    :cond_13
    :goto_7
    iget-object p1, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 377
    .line 378
    iget p1, p1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->x:I

    .line 379
    .line 380
    if-le p1, v1, :cond_14

    .line 381
    .line 382
    sget-object p1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 383
    .line 384
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    check-cast p1, Llpe;

    .line 389
    .line 390
    const/16 v1, 0x18c

    .line 391
    .line 392
    invoke-interface {p1, v5, v6, v1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    check-cast p1, Llpe;

    .line 397
    .line 398
    iget-object v1, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 399
    .line 400
    const-string v2, "Max frames per check reached: %s"

    .line 401
    .line 402
    iget v1, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->x:I

    .line 403
    .line 404
    invoke-interface {p1, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 405
    .line 406
    .line 407
    :cond_14
    iget-object p1, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 408
    .line 409
    iput v3, p1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->t:I

    .line 410
    .line 411
    iget-object p0, p0, Lbtl;->c:Lbdy;

    .line 412
    .line 413
    invoke-virtual {p1, p0, v0}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->f(Lbdy;I)V

    .line 414
    .line 415
    .line 416
    return-void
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

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lbtl;->b:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 2
    .line 3
    iget-object p0, p0, Lbtl;->c:Lbdy;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-virtual {v0, p0, v1}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->e(Lbdy;I)V

    .line 7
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
