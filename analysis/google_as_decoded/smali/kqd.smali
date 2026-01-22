.class public final Lkqd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkqi;


# static fields
.field public static final o:Lbdy;


# instance fields
.field public final a:Landroid/content/Context;

.field final b:Z

.field final c:Z

.field final d:Z

.field final e:Z

.field public f:Landroid/widget/LinearLayout;

.field public g:Lkqe;

.field public h:Lkqe;

.field public i:I

.field j:I

.field k:I

.field final l:I

.field final m:I

.field public final n:Lnfq;

.field private final p:Landroid/view/ViewStub;

.field private q:I

.field private r:I

.field private s:I

.field private final t:I

.field private final u:I

.field private final v:I

.field private final w:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lbdy;

    .line 2
    .line 3
    const-string v1, "FooterBarMixin"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lbdy;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lkqd;->o:Lbdy;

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
.end method

.method public constructor <init>(Lcom/google/android/setupcompat/internal/TemplateLayout;Landroid/util/AttributeSet;I)V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lnfq;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v2, v3}, Lnfq;-><init>([B)V

    .line 12
    .line 13
    .line 14
    iput-object v2, v0, Lkqd;->n:Lnfq;

    .line 15
    .line 16
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/setupcompat/internal/TemplateLayout;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iput-object v3, v0, Lkqd;->a:Landroid/content/Context;

    .line 21
    .line 22
    const v4, 0x7f0a02e0

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v4}, Lcom/google/android/setupcompat/internal/TemplateLayout;->g(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Landroid/view/ViewStub;

    .line 30
    .line 31
    iput-object v4, v0, Lkqd;->p:Landroid/view/ViewStub;

    .line 32
    .line 33
    sget-object v4, Lkqf;->a:Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/util/HashMap;->clear()V

    .line 36
    .line 37
    .line 38
    check-cast v1, Lkpf;

    .line 39
    .line 40
    invoke-virtual {v1}, Lkpf;->e()Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    iput-boolean v4, v0, Lkqd;->b:Z

    .line 45
    .line 46
    invoke-virtual {v1}, Lkpf;->d()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    iput-boolean v4, v0, Lkqd;->c:Z

    .line 51
    .line 52
    invoke-virtual {v1}, Lkpf;->f()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iput-boolean v1, v0, Lkqd;->d:Z

    .line 57
    .line 58
    sget-object v1, Lkpg;->a:[I

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    move-object/from16 v5, p2

    .line 62
    .line 63
    move/from16 v6, p3

    .line 64
    .line 65
    invoke-virtual {v3, v5, v1, v6, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const/16 v5, 0x10

    .line 70
    .line 71
    invoke-virtual {v1, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    iput v5, v0, Lkqd;->l:I

    .line 76
    .line 77
    const/16 v6, 0xf

    .line 78
    .line 79
    invoke-virtual {v1, v6, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    iput v6, v0, Lkqd;->r:I

    .line 84
    .line 85
    const/16 v6, 0xc

    .line 86
    .line 87
    invoke-virtual {v1, v6, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    iput v5, v0, Lkqd;->s:I

    .line 92
    .line 93
    const/16 v5, 0xe

    .line 94
    .line 95
    invoke-virtual {v1, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    iput v5, v0, Lkqd;->j:I

    .line 100
    .line 101
    const/16 v5, 0xd

    .line 102
    .line 103
    invoke-virtual {v1, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    iput v5, v0, Lkqd;->k:I

    .line 108
    .line 109
    const/16 v5, 0x11

    .line 110
    .line 111
    invoke-virtual {v1, v5, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    iput v5, v0, Lkqd;->t:I

    .line 116
    .line 117
    const/16 v6, 0x15

    .line 118
    .line 119
    invoke-virtual {v1, v6, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    iput v6, v0, Lkqd;->u:I

    .line 124
    .line 125
    invoke-virtual {v1, v4, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    iput-boolean v7, v0, Lkqd;->e:Z

    .line 130
    .line 131
    const/16 v7, 0x14

    .line 132
    .line 133
    invoke-virtual {v1, v7, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    iput v7, v0, Lkqd;->v:I

    .line 138
    .line 139
    const/16 v8, 0x18

    .line 140
    .line 141
    invoke-virtual {v1, v8, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    iput v8, v0, Lkqd;->w:I

    .line 146
    .line 147
    const/16 v9, 0x13

    .line 148
    .line 149
    invoke-virtual {v1, v9, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 150
    .line 151
    .line 152
    const/16 v9, 0x17

    .line 153
    .line 154
    invoke-virtual {v1, v9, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 155
    .line 156
    .line 157
    const/16 v9, 0x8

    .line 158
    .line 159
    invoke-virtual {v1, v9, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    iput v9, v0, Lkqd;->m:I

    .line 164
    .line 165
    const/16 v9, 0x12

    .line 166
    .line 167
    invoke-virtual {v1, v9, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 168
    .line 169
    .line 170
    move-result v9

    .line 171
    const/16 v10, 0x16

    .line 172
    .line 173
    invoke-virtual {v1, v10, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 174
    .line 175
    .line 176
    move-result v10

    .line 177
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 178
    .line 179
    .line 180
    const/4 v1, 0x1

    .line 181
    if-eqz v10, :cond_4

    .line 182
    .line 183
    invoke-static {v10, v3}, Lkgj;->w(ILandroid/content/Context;)Lkqe;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    const-string v11, "setSecondaryButton"

    .line 188
    .line 189
    invoke-static {v11}, Lknj;->c(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-direct/range {p0 .. p0}, Lkqd;->j()Landroid/widget/LinearLayout;

    .line 193
    .line 194
    .line 195
    invoke-static {v3}, Lkpz;->q(Landroid/content/Context;)Z

    .line 196
    .line 197
    .line 198
    move-result v11

    .line 199
    if-eq v1, v11, :cond_0

    .line 200
    .line 201
    const v11, 0x7f140303

    .line 202
    .line 203
    .line 204
    goto :goto_0

    .line 205
    :cond_0
    const v11, 0x7f140301

    .line 206
    .line 207
    .line 208
    :goto_0
    sget-object v12, Lkpx;->I:Lkpx;

    .line 209
    .line 210
    invoke-direct {v0, v10, v11, v12}, Lkqd;->i(Lkqe;ILkpx;)I

    .line 211
    .line 212
    .line 213
    move-result v14

    .line 214
    sget-object v15, Lkpx;->I:Lkpx;

    .line 215
    .line 216
    sget-object v16, Lkpx;->B:Lkpx;

    .line 217
    .line 218
    sget-object v17, Lkpx;->C:Lkpx;

    .line 219
    .line 220
    sget-object v18, Lkpx;->E:Lkpx;

    .line 221
    .line 222
    iget v11, v10, Lkqe;->a:I

    .line 223
    .line 224
    invoke-static {v11}, Lkqd;->k(I)Lkpx;

    .line 225
    .line 226
    .line 227
    move-result-object v19

    .line 228
    sget-object v27, Lkpx;->v:Lkpx;

    .line 229
    .line 230
    sget-object v28, Lkpx;->w:Lkpx;

    .line 231
    .line 232
    sget-object v20, Lkpx;->J:Lkpx;

    .line 233
    .line 234
    sget-object v21, Lkpx;->K:Lkpx;

    .line 235
    .line 236
    sget-object v22, Lkpx;->x:Lkpx;

    .line 237
    .line 238
    sget-object v23, Lkpx;->z:Lkpx;

    .line 239
    .line 240
    sget-object v24, Lkpx;->j:Lkpx;

    .line 241
    .line 242
    sget-object v25, Lkpx;->k:Lkpx;

    .line 243
    .line 244
    sget-object v26, Lkpx;->y:Lkpx;

    .line 245
    .line 246
    new-instance v11, Lkpk;

    .line 247
    .line 248
    move-object v13, v11

    .line 249
    invoke-direct/range {v13 .. v28}, Lkpk;-><init>(ILkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;)V

    .line 250
    .line 251
    .line 252
    invoke-direct {v0, v10, v11}, Lkqd;->l(Lkqe;Lkpk;)Lkqg;

    .line 253
    .line 254
    .line 255
    move-result-object v12

    .line 256
    move-object v13, v12

    .line 257
    check-cast v13, Landroid/widget/Button;

    .line 258
    .line 259
    invoke-virtual {v13}, Landroid/widget/Button;->getId()I

    .line 260
    .line 261
    .line 262
    move-result v14

    .line 263
    iput v14, v0, Lkqd;->q:I

    .line 264
    .line 265
    instance-of v14, v12, Lkqh;

    .line 266
    .line 267
    if-eqz v14, :cond_1

    .line 268
    .line 269
    check-cast v12, Lkqh;

    .line 270
    .line 271
    goto :goto_1

    .line 272
    :cond_1
    instance-of v14, v13, Lcom/google/android/setupcompat/template/FooterActionButton;

    .line 273
    .line 274
    if-eqz v14, :cond_2

    .line 275
    .line 276
    check-cast v12, Lcom/google/android/setupcompat/template/FooterActionButton;

    .line 277
    .line 278
    iput-boolean v4, v12, Lcom/google/android/setupcompat/template/FooterActionButton;->b:Z

    .line 279
    .line 280
    goto :goto_1

    .line 281
    :cond_2
    sget-object v12, Lkqd;->o:Lbdy;

    .line 282
    .line 283
    const-string v14, "Set the primary button style error when setting secondary button."

    .line 284
    .line 285
    invoke-virtual {v12, v14}, Lbdy;->r(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    :goto_1
    iput-object v10, v0, Lkqd;->h:Lkqe;

    .line 289
    .line 290
    invoke-virtual {v0, v13, v6}, Lkqd;->c(Landroid/widget/Button;I)V

    .line 291
    .line 292
    .line 293
    invoke-direct {v0, v13, v11}, Lkqd;->m(Landroid/widget/Button;Lkpk;)V

    .line 294
    .line 295
    .line 296
    invoke-static {v3}, Lkpz;->q(Landroid/content/Context;)Z

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    if-eqz v6, :cond_3

    .line 301
    .line 302
    iget-object v6, v0, Lkqd;->h:Lkqe;

    .line 303
    .line 304
    iget-boolean v6, v6, Lkqe;->c:Z

    .line 305
    .line 306
    invoke-static {v13, v8}, Lkqf;->c(Landroid/widget/Button;I)V

    .line 307
    .line 308
    .line 309
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lkqd;->d()V

    .line 310
    .line 311
    .line 312
    new-instance v6, Lkqb;

    .line 313
    .line 314
    invoke-direct {v6, v0, v13, v4}, Lkqb;-><init>(Lkqd;Landroid/widget/Button;I)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v13, v6}, Landroid/widget/Button;->post(Ljava/lang/Runnable;)Z

    .line 318
    .line 319
    .line 320
    invoke-virtual {v2, v1, v1}, Lnfq;->f(ZZ)V

    .line 321
    .line 322
    .line 323
    :cond_4
    if-eqz v9, :cond_9

    .line 324
    .line 325
    invoke-static {v9, v3}, Lkgj;->w(ILandroid/content/Context;)Lkqe;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    const-string v6, "setPrimaryButton"

    .line 330
    .line 331
    invoke-static {v6}, Lknj;->c(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    invoke-direct/range {p0 .. p0}, Lkqd;->j()Landroid/widget/LinearLayout;

    .line 335
    .line 336
    .line 337
    invoke-static {v3}, Lkpz;->q(Landroid/content/Context;)Z

    .line 338
    .line 339
    .line 340
    move-result v6

    .line 341
    if-eq v1, v6, :cond_5

    .line 342
    .line 343
    const v6, 0x7f140302

    .line 344
    .line 345
    .line 346
    goto :goto_2

    .line 347
    :cond_5
    const v6, 0x7f140300

    .line 348
    .line 349
    .line 350
    :goto_2
    sget-object v8, Lkpx;->F:Lkpx;

    .line 351
    .line 352
    invoke-direct {v0, v4, v6, v8}, Lkqd;->i(Lkqe;ILkpx;)I

    .line 353
    .line 354
    .line 355
    move-result v10

    .line 356
    sget-object v11, Lkpx;->F:Lkpx;

    .line 357
    .line 358
    sget-object v12, Lkpx;->B:Lkpx;

    .line 359
    .line 360
    sget-object v13, Lkpx;->C:Lkpx;

    .line 361
    .line 362
    sget-object v14, Lkpx;->D:Lkpx;

    .line 363
    .line 364
    iget v6, v4, Lkqe;->a:I

    .line 365
    .line 366
    invoke-static {v6}, Lkqd;->k(I)Lkpx;

    .line 367
    .line 368
    .line 369
    move-result-object v15

    .line 370
    sget-object v23, Lkpx;->v:Lkpx;

    .line 371
    .line 372
    sget-object v24, Lkpx;->w:Lkpx;

    .line 373
    .line 374
    sget-object v16, Lkpx;->G:Lkpx;

    .line 375
    .line 376
    sget-object v17, Lkpx;->H:Lkpx;

    .line 377
    .line 378
    sget-object v18, Lkpx;->x:Lkpx;

    .line 379
    .line 380
    sget-object v19, Lkpx;->z:Lkpx;

    .line 381
    .line 382
    sget-object v20, Lkpx;->j:Lkpx;

    .line 383
    .line 384
    sget-object v21, Lkpx;->k:Lkpx;

    .line 385
    .line 386
    sget-object v22, Lkpx;->y:Lkpx;

    .line 387
    .line 388
    new-instance v6, Lkpk;

    .line 389
    .line 390
    move-object v9, v6

    .line 391
    invoke-direct/range {v9 .. v24}, Lkpk;-><init>(ILkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;Lkpx;)V

    .line 392
    .line 393
    .line 394
    invoke-direct {v0, v4, v6}, Lkqd;->l(Lkqe;Lkpk;)Lkqg;

    .line 395
    .line 396
    .line 397
    move-result-object v8

    .line 398
    move-object v9, v8

    .line 399
    check-cast v9, Landroid/widget/Button;

    .line 400
    .line 401
    invoke-virtual {v9}, Landroid/widget/Button;->getId()I

    .line 402
    .line 403
    .line 404
    move-result v10

    .line 405
    iput v10, v0, Lkqd;->i:I

    .line 406
    .line 407
    instance-of v10, v8, Lkqh;

    .line 408
    .line 409
    if-eqz v10, :cond_6

    .line 410
    .line 411
    check-cast v8, Lkqh;

    .line 412
    .line 413
    goto :goto_3

    .line 414
    :cond_6
    instance-of v10, v9, Lcom/google/android/setupcompat/template/FooterActionButton;

    .line 415
    .line 416
    if-eqz v10, :cond_7

    .line 417
    .line 418
    check-cast v8, Lcom/google/android/setupcompat/template/FooterActionButton;

    .line 419
    .line 420
    iput-boolean v1, v8, Lcom/google/android/setupcompat/template/FooterActionButton;->b:Z

    .line 421
    .line 422
    goto :goto_3

    .line 423
    :cond_7
    sget-object v8, Lkqd;->o:Lbdy;

    .line 424
    .line 425
    const-string v10, "Set the primary button style error when setting primary button."

    .line 426
    .line 427
    invoke-virtual {v8, v10}, Lbdy;->r(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    :goto_3
    iput-object v4, v0, Lkqd;->g:Lkqe;

    .line 431
    .line 432
    invoke-virtual {v0, v9, v5}, Lkqd;->c(Landroid/widget/Button;I)V

    .line 433
    .line 434
    .line 435
    invoke-direct {v0, v9, v6}, Lkqd;->m(Landroid/widget/Button;Lkpk;)V

    .line 436
    .line 437
    .line 438
    invoke-static {v3}, Lkpz;->q(Landroid/content/Context;)Z

    .line 439
    .line 440
    .line 441
    move-result v3

    .line 442
    if-eqz v3, :cond_8

    .line 443
    .line 444
    iget-object v3, v0, Lkqd;->g:Lkqe;

    .line 445
    .line 446
    iget-boolean v3, v3, Lkqe;->c:Z

    .line 447
    .line 448
    invoke-static {v9, v7}, Lkqf;->c(Landroid/widget/Button;I)V

    .line 449
    .line 450
    .line 451
    :cond_8
    invoke-virtual/range {p0 .. p0}, Lkqd;->d()V

    .line 452
    .line 453
    .line 454
    new-instance v3, Lkqb;

    .line 455
    .line 456
    invoke-direct {v3, v0, v9, v1}, Lkqb;-><init>(Lkqd;Landroid/widget/Button;I)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v9, v3}, Landroid/widget/Button;->post(Ljava/lang/Runnable;)Z

    .line 460
    .line 461
    .line 462
    invoke-virtual {v2, v1, v1}, Lnfq;->g(ZZ)V

    .line 463
    .line 464
    .line 465
    :cond_9
    return-void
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
.end method

.method public static final h(Landroid/widget/Button;F)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/widget/Button;->getText()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p0}, Landroid/widget/Button;->getPaint()Landroid/text/TextPaint;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    float-to-int p1, p1

    .line 14
    invoke-virtual {p0}, Landroid/widget/Button;->getPaddingLeft()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sub-int/2addr p1, v0

    .line 19
    invoke-virtual {p0}, Landroid/widget/Button;->getPaddingRight()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    sub-int v4, p1, p0

    .line 24
    .line 25
    new-instance p0, Landroid/text/StaticLayout;

    .line 26
    .line 27
    sget-object v5, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 28
    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    const/high16 v6, 0x3f800000    # 1.0f

    .line 32
    .line 33
    move-object v1, p0

    .line 34
    invoke-direct/range {v1 .. v8}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/text/StaticLayout;->getLineCount()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    const/4 p1, 0x1

    .line 42
    if-le p0, p1, :cond_0

    .line 43
    .line 44
    return p1

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
    return p0
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method private final i(Lkqe;ILkpx;)I
    .locals 1

    .line 1
    iget p1, p1, Lkqe;->d:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lkqd;->b:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lkqd;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Lkpz;->q(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    move p2, p1

    .line 18
    :cond_0
    iget-boolean p1, p0, Lkqd;->b:Z

    .line 19
    .line 20
    if-eqz p1, :cond_4

    .line 21
    .line 22
    iget-object p1, p0, Lkqd;->a:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {p1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p2, p1, p3}, Lkpz;->c(Landroid/content/Context;Lkpx;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 p2, 0x1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    iget-object p0, p0, Lkqd;->a:Landroid/content/Context;

    .line 36
    .line 37
    invoke-static {p0}, Lkpz;->q(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eq p2, p0, :cond_1

    .line 42
    .line 43
    const p2, 0x7f140303

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const p2, 0x7f140301

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object p0, p0, Lkqd;->a:Landroid/content/Context;

    .line 52
    .line 53
    invoke-static {p0}, Lkpz;->q(Landroid/content/Context;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eq p2, p0, :cond_3

    .line 58
    .line 59
    const p2, 0x7f140302

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    const p2, 0x7f140300

    .line 64
    .line 65
    .line 66
    :cond_4
    :goto_0
    return p2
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

.method private final j()Landroid/widget/LinearLayout;
    .locals 5

    .line 1
    iget-object v0, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    if-nez v0, :cond_9

    .line 4
    .line 5
    iget-object v0, p0, Lkqd;->p:Landroid/view/ViewStub;

    .line 6
    .line 7
    if-eqz v0, :cond_8

    .line 8
    .line 9
    iget-object v0, p0, Lkqd;->a:Landroid/content/Context;

    .line 10
    .line 11
    new-instance v1, Landroid/view/ContextThemeWrapper;

    .line 12
    .line 13
    const v2, 0x7f140305

    .line 14
    .line 15
    .line 16
    invoke-direct {v1, v0, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lkqd;->p:Landroid/view/ViewStub;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/view/ViewStub;->setLayoutInflater(Landroid/view/LayoutInflater;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lkqd;->p:Landroid/view/ViewStub;

    .line 29
    .line 30
    const v1, 0x7f0d00d2

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/ViewStub;->setLayoutResource(I)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lkqd;->p:Landroid/view/ViewStub;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/LinearLayout;

    .line 43
    .line 44
    iput-object v0, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 45
    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setId(I)V

    .line 54
    .line 55
    .line 56
    iget v1, p0, Lkqd;->j:I

    .line 57
    .line 58
    iget v2, p0, Lkqd;->r:I

    .line 59
    .line 60
    iget v3, p0, Lkqd;->k:I

    .line 61
    .line 62
    iget v4, p0, Lkqd;->s:I

    .line 63
    .line 64
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lkqd;->e()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_1

    .line 72
    .line 73
    const v1, 0x800015

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 77
    .line 78
    .line 79
    :cond_1
    :goto_0
    iget-object v0, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 80
    .line 81
    if-nez v0, :cond_2

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_2
    iget-boolean v1, p0, Lkqd;->b:Z

    .line 86
    .line 87
    if-eqz v1, :cond_9

    .line 88
    .line 89
    iget-boolean v1, p0, Lkqd;->d:Z

    .line 90
    .line 91
    if-nez v1, :cond_3

    .line 92
    .line 93
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 94
    .line 95
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    sget-object v3, Lkpx;->e:Lkpx;

    .line 100
    .line 101
    invoke-virtual {v2, v1, v3}, Lkpz;->c(Landroid/content/Context;Lkpx;)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 106
    .line 107
    .line 108
    :cond_3
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 109
    .line 110
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    sget-object v2, Lkpx;->t:Lkpx;

    .line 115
    .line 116
    invoke-virtual {v1, v2}, Lkpz;->s(Lkpx;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_4

    .line 121
    .line 122
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 123
    .line 124
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    sget-object v3, Lkpx;->t:Lkpx;

    .line 129
    .line 130
    invoke-virtual {v2, v1, v3}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    float-to-int v1, v1

    .line 135
    iput v1, p0, Lkqd;->r:I

    .line 136
    .line 137
    :cond_4
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 138
    .line 139
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    sget-object v2, Lkpx;->u:Lkpx;

    .line 144
    .line 145
    invoke-virtual {v1, v2}, Lkpz;->s(Lkpx;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_5

    .line 150
    .line 151
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 152
    .line 153
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    sget-object v3, Lkpx;->u:Lkpx;

    .line 158
    .line 159
    invoke-virtual {v2, v1, v3}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    float-to-int v1, v1

    .line 164
    iput v1, p0, Lkqd;->s:I

    .line 165
    .line 166
    :cond_5
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 167
    .line 168
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    sget-object v2, Lkpx;->g:Lkpx;

    .line 173
    .line 174
    invoke-virtual {v1, v2}, Lkpz;->s(Lkpx;)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_6

    .line 179
    .line 180
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 181
    .line 182
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    sget-object v3, Lkpx;->g:Lkpx;

    .line 187
    .line 188
    invoke-virtual {v2, v1, v3}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    float-to-int v1, v1

    .line 193
    iput v1, p0, Lkqd;->j:I

    .line 194
    .line 195
    :cond_6
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 196
    .line 197
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    sget-object v2, Lkpx;->h:Lkpx;

    .line 202
    .line 203
    invoke-virtual {v1, v2}, Lkpz;->s(Lkpx;)Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-eqz v1, :cond_7

    .line 208
    .line 209
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 210
    .line 211
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    sget-object v3, Lkpx;->h:Lkpx;

    .line 216
    .line 217
    invoke-virtual {v2, v1, v3}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    float-to-int v1, v1

    .line 222
    iput v1, p0, Lkqd;->k:I

    .line 223
    .line 224
    :cond_7
    iget v1, p0, Lkqd;->j:I

    .line 225
    .line 226
    iget v2, p0, Lkqd;->r:I

    .line 227
    .line 228
    iget v3, p0, Lkqd;->k:I

    .line 229
    .line 230
    iget v4, p0, Lkqd;->s:I

    .line 231
    .line 232
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 233
    .line 234
    .line 235
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 236
    .line 237
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    sget-object v2, Lkpx;->f:Lkpx;

    .line 242
    .line 243
    invoke-virtual {v1, v2}, Lkpz;->s(Lkpx;)Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_9

    .line 248
    .line 249
    iget-object v1, p0, Lkqd;->a:Landroid/content/Context;

    .line 250
    .line 251
    invoke-static {v1}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    sget-object v3, Lkpx;->f:Lkpx;

    .line 256
    .line 257
    invoke-virtual {v2, v1, v3}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    float-to-int v1, v1

    .line 262
    if-lez v1, :cond_9

    .line 263
    .line 264
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 265
    .line 266
    .line 267
    goto :goto_1

    .line 268
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 269
    .line 270
    const-string v0, "Footer stub is not found in this template"

    .line 271
    .line 272
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    throw p0

    .line 276
    :cond_9
    :goto_1
    iget-object p0, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 277
    .line 278
    return-object p0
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

.method private static k(I)Lkpx;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :pswitch_0
    sget-object p0, Lkpx;->s:Lkpx;

    .line 7
    .line 8
    return-object p0

    .line 9
    :pswitch_1
    sget-object p0, Lkpx;->r:Lkpx;

    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_2
    sget-object p0, Lkpx;->q:Lkpx;

    .line 13
    .line 14
    return-object p0

    .line 15
    :pswitch_3
    sget-object p0, Lkpx;->p:Lkpx;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_4
    sget-object p0, Lkpx;->o:Lkpx;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_5
    sget-object p0, Lkpx;->n:Lkpx;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_6
    sget-object p0, Lkpx;->m:Lkpx;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_7
    sget-object p0, Lkpx;->l:Lkpx;

    .line 28
    .line 29
    return-object p0

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method private final l(Lkqe;Lkpk;)Lkqg;
    .locals 5

    .line 1
    iget-object p0, p0, Lkqd;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget p2, p2, Lkpk;->o:I

    .line 4
    .line 5
    invoke-static {p0}, Lkpz;->q(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    const v0, 0x7f140300

    .line 13
    .line 14
    .line 15
    if-ne p2, v0, :cond_0

    .line 16
    .line 17
    :try_start_0
    new-instance v2, Lkqh;

    .line 18
    .line 19
    new-instance v3, Landroid/view/ContextThemeWrapper;

    .line 20
    .line 21
    invoke-direct {v3, p0, v0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 22
    .line 23
    .line 24
    const v4, 0x7f040562

    .line 25
    .line 26
    .line 27
    invoke-direct {v2, v3, v4}, Lkqh;-><init>(Landroid/content/Context;I)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    new-instance v2, Lkqh;

    .line 32
    .line 33
    new-instance v3, Landroid/view/ContextThemeWrapper;

    .line 34
    .line 35
    invoke-direct {v3, p0, p2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 36
    .line 37
    .line 38
    const v4, 0x7f040563

    .line 39
    .line 40
    .line 41
    invoke-direct {v2, v3, v4}, Lkqh;-><init>(Landroid/content/Context;I)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catch_0
    move-exception v2

    .line 46
    sget-object v3, Lkqd;->o:Lbdy;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const-string v4, "Applyed invalid material theme: "

    .line 53
    .line 54
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v3, v2}, Lbdy;->r(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    if-ne p2, v0, :cond_1

    .line 62
    .line 63
    const p2, 0x7f140302

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const p2, 0x7f140303

    .line 68
    .line 69
    .line 70
    :cond_2
    :goto_0
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 71
    .line 72
    invoke-direct {v0, p0, p2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 73
    .line 74
    .line 75
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    const p2, 0x7f0d00d1

    .line 80
    .line 81
    .line 82
    const/4 v0, 0x0

    .line 83
    invoke-virtual {p0, p2, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    move-object v2, p0

    .line 88
    check-cast v2, Lkqg;

    .line 89
    .line 90
    :goto_1
    move-object p0, v2

    .line 91
    check-cast p0, Landroid/widget/Button;

    .line 92
    .line 93
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    invoke-virtual {p0, p2}, Landroid/widget/Button;->setId(I)V

    .line 98
    .line 99
    .line 100
    iget-object p2, p1, Lkqe;->b:Ljava/lang/CharSequence;

    .line 101
    .line 102
    invoke-virtual {p0, p2}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, p1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v1}, Landroid/widget/Button;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    const/4 p2, 0x1

    .line 112
    invoke-virtual {p0, p2}, Landroid/widget/Button;->setEnabled(Z)V

    .line 113
    .line 114
    .line 115
    instance-of p2, v2, Lkqh;

    .line 116
    .line 117
    if-eqz p2, :cond_3

    .line 118
    .line 119
    move-object p2, v2

    .line 120
    check-cast p2, Lkqh;

    .line 121
    .line 122
    iput-object p1, p2, Lkqh;->g:Lkqe;

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_3
    instance-of p2, p0, Lcom/google/android/setupcompat/template/FooterActionButton;

    .line 126
    .line 127
    if-eqz p2, :cond_4

    .line 128
    .line 129
    move-object p2, v2

    .line 130
    check-cast p2, Lcom/google/android/setupcompat/template/FooterActionButton;

    .line 131
    .line 132
    iput-object p1, p2, Lcom/google/android/setupcompat/template/FooterActionButton;->a:Lkqe;

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_4
    sget-object p1, Lkqd;->o:Lbdy;

    .line 136
    .line 137
    const-string p2, "Set the footer button error!"

    .line 138
    .line 139
    invoke-virtual {p1, p2}, Lbdy;->r(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :goto_2
    invoke-virtual {p0}, Landroid/widget/Button;->getId()I

    .line 143
    .line 144
    .line 145
    return-object v2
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

.method private final m(Landroid/widget/Button;Lkpk;)V
    .locals 13

    .line 1
    iget-boolean v0, p0, Lkqd;->b:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_b

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lkqd;->a:Landroid/content/Context;

    .line 8
    .line 9
    iget-boolean v1, p0, Lkqd;->c:Z

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/widget/Button;->getId()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    iget v3, p0, Lkqd;->i:I

    .line 16
    .line 17
    sget-object v4, Lkqf;->a:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/widget/Button;->getId()I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {p1}, Landroid/widget/Button;->getTextColors()Landroid/content/res/ColorStateList;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-virtual {v4, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    if-nez v1, :cond_4

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/widget/Button;->isEnabled()Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_1

    .line 44
    .line 45
    iget-object v7, p2, Lkpk;->f:Lkpx;

    .line 46
    .line 47
    invoke-static {v0, p1, v7}, Lkqf;->d(Landroid/content/Context;Landroid/widget/Button;Lkpx;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v7, p2, Lkpk;->d:Lkpx;

    .line 52
    .line 53
    invoke-static {v0, p1, v7}, Lkqf;->b(Landroid/content/Context;Landroid/widget/Button;Lkpx;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-object v7, p2, Lkpk;->a:Lkpx;

    .line 57
    .line 58
    iget-object v8, p2, Lkpk;->b:Lkpx;

    .line 59
    .line 60
    iget-object v9, p2, Lkpk;->c:Lkpx;

    .line 61
    .line 62
    const-string v10, "Update button background only support on sdk Q or higher"

    .line 63
    .line 64
    invoke-static {v4, v10}, Lknj;->b(ZLjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-virtual {v10, v0, v7}, Lkpz;->c(Landroid/content/Context;Lkpx;)I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 76
    .line 77
    .line 78
    move-result-object v10

    .line 79
    invoke-virtual {v10, v0, v8}, Lkpz;->A(Landroid/content/Context;Lkpx;)F

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    invoke-virtual {v10, v0, v9}, Lkpz;->c(Landroid/content/Context;Lkpx;)I

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    const v10, -0x101009e

    .line 92
    .line 93
    .line 94
    filled-new-array {v10}, [I

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    new-array v11, v6, [I

    .line 99
    .line 100
    if-eqz v7, :cond_4

    .line 101
    .line 102
    cmpg-float v12, v8, v5

    .line 103
    .line 104
    if-gtz v12, :cond_2

    .line 105
    .line 106
    const v8, 0x1010033

    .line 107
    .line 108
    .line 109
    filled-new-array {v8}, [I

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    invoke-virtual {v0, v8}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    const v12, 0x3e851eb8    # 0.26f

    .line 118
    .line 119
    .line 120
    invoke-virtual {v8, v6, v12}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 121
    .line 122
    .line 123
    move-result v12

    .line 124
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    .line 125
    .line 126
    .line 127
    move v8, v12

    .line 128
    :cond_2
    if-nez v9, :cond_3

    .line 129
    .line 130
    move v9, v7

    .line 131
    :cond_3
    new-instance v12, Landroid/content/res/ColorStateList;

    .line 132
    .line 133
    filled-new-array {v10, v11}, [[I

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    invoke-static {v9, v8}, Lkqf;->a(IF)I

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    filled-new-array {v8, v7}, [I

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    invoke-direct {v12, v10, v7}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Landroid/widget/Button;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    new-array v8, v6, [I

    .line 157
    .line 158
    invoke-virtual {v7, v8}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Landroid/widget/Button;->refreshDrawableState()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, v12}, Landroid/widget/Button;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 165
    .line 166
    .line 167
    :cond_4
    iget-object v7, p2, Lkpk;->f:Lkpx;

    .line 168
    .line 169
    iget-object v8, p2, Lkpk;->n:Lkpx;

    .line 170
    .line 171
    if-eqz v1, :cond_5

    .line 172
    .line 173
    invoke-virtual {p1}, Landroid/widget/Button;->getTextColors()Landroid/content/res/ColorStateList;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    goto :goto_1

    .line 182
    :cond_5
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v1, v0, v7}, Lkpz;->c(Landroid/content/Context;Lkpx;)I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    :goto_1
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    invoke-virtual {v7, v0, v8}, Lkpz;->A(Landroid/content/Context;Lkpx;)F

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    invoke-virtual {p1}, Landroid/widget/Button;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    instance-of v9, v8, Landroid/graphics/drawable/InsetDrawable;

    .line 203
    .line 204
    const/4 v10, 0x0

    .line 205
    if-eqz v9, :cond_6

    .line 206
    .line 207
    check-cast v8, Landroid/graphics/drawable/InsetDrawable;

    .line 208
    .line 209
    invoke-virtual {v8}, Landroid/graphics/drawable/InsetDrawable;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 210
    .line 211
    .line 212
    move-result-object v8

    .line 213
    check-cast v8, Landroid/graphics/drawable/RippleDrawable;

    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_6
    instance-of v9, v8, Landroid/graphics/drawable/RippleDrawable;

    .line 217
    .line 218
    if-eqz v9, :cond_7

    .line 219
    .line 220
    check-cast v8, Landroid/graphics/drawable/RippleDrawable;

    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_7
    move-object v8, v10

    .line 224
    :goto_2
    if-nez v8, :cond_8

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_8
    const v9, 0x10100a7

    .line 228
    .line 229
    .line 230
    filled-new-array {v9}, [I

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    const v11, 0x101009c

    .line 235
    .line 236
    .line 237
    filled-new-array {v11}, [I

    .line 238
    .line 239
    .line 240
    move-result-object v11

    .line 241
    invoke-static {v1, v7}, Lkqf;->a(IF)I

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    new-instance v7, Landroid/content/res/ColorStateList;

    .line 246
    .line 247
    sget-object v12, Landroid/util/StateSet;->NOTHING:[I

    .line 248
    .line 249
    filled-new-array {v9, v11, v12}, [[I

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    filled-new-array {v1, v1, v6}, [I

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-direct {v7, v9, v1}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 258
    .line 259
    .line 260
    invoke-static {v0}, Lkpz;->q(Landroid/content/Context;)Z

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    if-eqz v1, :cond_9

    .line 265
    .line 266
    instance-of v1, p1, Lkqh;

    .line 267
    .line 268
    if-eqz v1, :cond_9

    .line 269
    .line 270
    move-object v1, p1

    .line 271
    check-cast v1, Lkqh;

    .line 272
    .line 273
    invoke-virtual {v1}, Lcom/google/android/material/button/MaterialButton;->g()Z

    .line 274
    .line 275
    .line 276
    move-result v8

    .line 277
    if-eqz v8, :cond_a

    .line 278
    .line 279
    iget-object v1, v1, Lcom/google/android/material/button/MaterialButton;->b:Lkjd;

    .line 280
    .line 281
    iget-object v8, v1, Lkjd;->m:Landroid/content/res/ColorStateList;

    .line 282
    .line 283
    if-eq v8, v7, :cond_a

    .line 284
    .line 285
    iput-object v7, v1, Lkjd;->m:Landroid/content/res/ColorStateList;

    .line 286
    .line 287
    iget-object v8, v1, Lkjd;->a:Lcom/google/android/material/button/MaterialButton;

    .line 288
    .line 289
    invoke-virtual {v8}, Lcom/google/android/material/button/MaterialButton;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    instance-of v8, v8, Landroid/graphics/drawable/RippleDrawable;

    .line 294
    .line 295
    if-eqz v8, :cond_a

    .line 296
    .line 297
    iget-object v1, v1, Lkjd;->a:Lcom/google/android/material/button/MaterialButton;

    .line 298
    .line 299
    invoke-virtual {v1}, Lcom/google/android/material/button/MaterialButton;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    check-cast v1, Landroid/graphics/drawable/RippleDrawable;

    .line 304
    .line 305
    invoke-static {v7}, Lknc;->a(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-virtual {v1, v7}, Landroid/graphics/drawable/RippleDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    .line 310
    .line 311
    .line 312
    goto :goto_3

    .line 313
    :cond_9
    invoke-virtual {v8, v7}, Landroid/graphics/drawable/RippleDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    .line 314
    .line 315
    .line 316
    :cond_a
    :goto_3
    iget-object v1, p2, Lkpk;->g:Lkpx;

    .line 317
    .line 318
    invoke-virtual {p1}, Landroid/widget/Button;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 319
    .line 320
    .line 321
    move-result-object v7

    .line 322
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 323
    .line 324
    .line 325
    move-result-object v8

    .line 326
    invoke-virtual {v8, v1}, Lkpz;->s(Lkpx;)Z

    .line 327
    .line 328
    .line 329
    move-result v8

    .line 330
    if-eqz v8, :cond_b

    .line 331
    .line 332
    instance-of v8, v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 333
    .line 334
    if-eqz v8, :cond_b

    .line 335
    .line 336
    check-cast v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 337
    .line 338
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    invoke-virtual {v8, v0, v1}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 343
    .line 344
    .line 345
    move-result v1

    .line 346
    float-to-int v1, v1

    .line 347
    iget v8, v7, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 348
    .line 349
    iget v9, v7, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 350
    .line 351
    iget v11, v7, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 352
    .line 353
    invoke-virtual {v7, v1, v8, v9, v11}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 354
    .line 355
    .line 356
    :cond_b
    iget-object v1, p2, Lkpk;->h:Lkpx;

    .line 357
    .line 358
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    invoke-virtual {v7, v0, v1}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    cmpl-float v7, v1, v5

    .line 367
    .line 368
    if-lez v7, :cond_c

    .line 369
    .line 370
    invoke-virtual {p1, v6, v1}, Landroid/widget/Button;->setTextSize(IF)V

    .line 371
    .line 372
    .line 373
    :cond_c
    iget-object v1, p2, Lkpk;->i:Lkpx;

    .line 374
    .line 375
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 376
    .line 377
    .line 378
    move-result-object v7

    .line 379
    invoke-virtual {v7, v1}, Lkpz;->s(Lkpx;)Z

    .line 380
    .line 381
    .line 382
    move-result v7

    .line 383
    if-eqz v7, :cond_d

    .line 384
    .line 385
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 386
    .line 387
    .line 388
    move-result-object v7

    .line 389
    invoke-virtual {v7, v0, v1}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    cmpl-float v5, v1, v5

    .line 394
    .line 395
    if-lez v5, :cond_d

    .line 396
    .line 397
    float-to-int v1, v1

    .line 398
    invoke-virtual {p1, v1}, Landroid/widget/Button;->setMinHeight(I)V

    .line 399
    .line 400
    .line 401
    :cond_d
    iget-object v1, p2, Lkpk;->j:Lkpx;

    .line 402
    .line 403
    iget-object v5, p2, Lkpk;->k:Lkpx;

    .line 404
    .line 405
    iget-object v7, p2, Lkpk;->l:Lkpx;

    .line 406
    .line 407
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 408
    .line 409
    .line 410
    move-result-object v8

    .line 411
    invoke-virtual {v8, v0, v1}, Lkpz;->j(Landroid/content/Context;Lkpx;)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 416
    .line 417
    .line 418
    move-result-object v8

    .line 419
    invoke-virtual {v8, v7}, Lkpz;->s(Lkpx;)Z

    .line 420
    .line 421
    .line 422
    move-result v8

    .line 423
    if-eqz v8, :cond_e

    .line 424
    .line 425
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 426
    .line 427
    .line 428
    move-result-object v8

    .line 429
    invoke-virtual {v8, v0, v7, v6}, Lkpz;->d(Landroid/content/Context;Lkpx;I)I

    .line 430
    .line 431
    .line 432
    move-result v7

    .line 433
    goto :goto_4

    .line 434
    :cond_e
    move v7, v6

    .line 435
    :goto_4
    invoke-static {v0}, Lkpz;->o(Landroid/content/Context;)Z

    .line 436
    .line 437
    .line 438
    move-result v8

    .line 439
    if-eqz v8, :cond_f

    .line 440
    .line 441
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 442
    .line 443
    .line 444
    move-result-object v8

    .line 445
    invoke-virtual {v8, v5}, Lkpz;->s(Lkpx;)Z

    .line 446
    .line 447
    .line 448
    move-result v8

    .line 449
    if-eqz v8, :cond_f

    .line 450
    .line 451
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 452
    .line 453
    .line 454
    move-result-object v8

    .line 455
    const/16 v9, 0x190

    .line 456
    .line 457
    invoke-virtual {v8, v0, v5, v9}, Lkpz;->d(Landroid/content/Context;Lkpx;I)I

    .line 458
    .line 459
    .line 460
    move-result v5

    .line 461
    invoke-static {v1, v7}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    invoke-static {v1, v5, v6}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 466
    .line 467
    .line 468
    move-result-object v1

    .line 469
    goto :goto_5

    .line 470
    :cond_f
    invoke-static {v1, v7}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 471
    .line 472
    .line 473
    move-result-object v1

    .line 474
    :goto_5
    if-eqz v1, :cond_10

    .line 475
    .line 476
    invoke-virtual {p1, v1}, Landroid/widget/Button;->setTypeface(Landroid/graphics/Typeface;)V

    .line 477
    .line 478
    .line 479
    :cond_10
    iget-object v1, p2, Lkpk;->m:Lkpx;

    .line 480
    .line 481
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    invoke-virtual {v5, v0, v1}, Lkpz;->a(Landroid/content/Context;Lkpx;)F

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    invoke-static {v0}, Lkpz;->q(Landroid/content/Context;)Z

    .line 490
    .line 491
    .line 492
    move-result v5

    .line 493
    if-eqz v5, :cond_12

    .line 494
    .line 495
    instance-of v5, p1, Lkqh;

    .line 496
    .line 497
    if-eqz v5, :cond_12

    .line 498
    .line 499
    move-object v5, p1

    .line 500
    check-cast v5, Lkqh;

    .line 501
    .line 502
    float-to-int v1, v1

    .line 503
    invoke-virtual {v5}, Lcom/google/android/material/button/MaterialButton;->g()Z

    .line 504
    .line 505
    .line 506
    move-result v7

    .line 507
    if-eqz v7, :cond_16

    .line 508
    .line 509
    iget-object v5, v5, Lcom/google/android/material/button/MaterialButton;->b:Lkjd;

    .line 510
    .line 511
    iget-boolean v7, v5, Lkjd;->p:Z

    .line 512
    .line 513
    if-eqz v7, :cond_11

    .line 514
    .line 515
    iget v7, v5, Lkjd;->h:I

    .line 516
    .line 517
    if-eq v7, v1, :cond_16

    .line 518
    .line 519
    :cond_11
    iput v1, v5, Lkjd;->h:I

    .line 520
    .line 521
    iput-boolean v4, v5, Lkjd;->p:Z

    .line 522
    .line 523
    iget-object v4, v5, Lkjd;->b:Lknr;

    .line 524
    .line 525
    int-to-float v1, v1

    .line 526
    invoke-virtual {v4, v1}, Lknr;->e(F)Lknr;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    invoke-virtual {v5, v1}, Lkjd;->c(Lknr;)V

    .line 531
    .line 532
    .line 533
    goto :goto_7

    .line 534
    :cond_12
    invoke-virtual {p1}, Landroid/widget/Button;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 535
    .line 536
    .line 537
    move-result-object v4

    .line 538
    instance-of v5, v4, Landroid/graphics/drawable/InsetDrawable;

    .line 539
    .line 540
    if-eqz v5, :cond_13

    .line 541
    .line 542
    check-cast v4, Landroid/graphics/drawable/InsetDrawable;

    .line 543
    .line 544
    invoke-virtual {v4}, Landroid/graphics/drawable/InsetDrawable;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 545
    .line 546
    .line 547
    move-result-object v4

    .line 548
    check-cast v4, Landroid/graphics/drawable/LayerDrawable;

    .line 549
    .line 550
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    check-cast v4, Landroid/graphics/drawable/GradientDrawable;

    .line 555
    .line 556
    goto :goto_6

    .line 557
    :cond_13
    instance-of v5, v4, Landroid/graphics/drawable/RippleDrawable;

    .line 558
    .line 559
    if-eqz v5, :cond_15

    .line 560
    .line 561
    check-cast v4, Landroid/graphics/drawable/RippleDrawable;

    .line 562
    .line 563
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/RippleDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 564
    .line 565
    .line 566
    move-result-object v5

    .line 567
    instance-of v5, v5, Landroid/graphics/drawable/GradientDrawable;

    .line 568
    .line 569
    if-eqz v5, :cond_14

    .line 570
    .line 571
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/RippleDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    check-cast v4, Landroid/graphics/drawable/GradientDrawable;

    .line 576
    .line 577
    goto :goto_6

    .line 578
    :cond_14
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/RippleDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 579
    .line 580
    .line 581
    move-result-object v4

    .line 582
    check-cast v4, Landroid/graphics/drawable/InsetDrawable;

    .line 583
    .line 584
    invoke-virtual {v4}, Landroid/graphics/drawable/InsetDrawable;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 585
    .line 586
    .line 587
    move-result-object v4

    .line 588
    check-cast v4, Landroid/graphics/drawable/GradientDrawable;

    .line 589
    .line 590
    goto :goto_6

    .line 591
    :cond_15
    move-object v4, v10

    .line 592
    :goto_6
    if-eqz v4, :cond_16

    .line 593
    .line 594
    invoke-virtual {v4, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 595
    .line 596
    .line 597
    :cond_16
    :goto_7
    iget-object v1, p2, Lkpk;->e:Lkpx;

    .line 598
    .line 599
    if-nez p1, :cond_17

    .line 600
    .line 601
    goto :goto_a

    .line 602
    :cond_17
    if-eqz v1, :cond_18

    .line 603
    .line 604
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 605
    .line 606
    .line 607
    move-result-object v4

    .line 608
    invoke-virtual {v4, v0, v1}, Lkpz;->f(Landroid/content/Context;Lkpx;)Landroid/graphics/drawable/Drawable;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    goto :goto_8

    .line 613
    :cond_18
    move-object v0, v10

    .line 614
    :goto_8
    if-eqz v0, :cond_19

    .line 615
    .line 616
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 617
    .line 618
    .line 619
    move-result v1

    .line 620
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 621
    .line 622
    .line 623
    move-result v4

    .line 624
    invoke-virtual {v0, v6, v6, v4, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 625
    .line 626
    .line 627
    :cond_19
    if-eq v2, v3, :cond_1a

    .line 628
    .line 629
    move-object v1, v10

    .line 630
    goto :goto_9

    .line 631
    :cond_1a
    move-object v1, v0

    .line 632
    :goto_9
    if-ne v2, v3, :cond_1b

    .line 633
    .line 634
    move-object v0, v10

    .line 635
    :cond_1b
    invoke-virtual {p1, v0, v10, v1, v10}, Landroid/widget/Button;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 636
    .line 637
    .line 638
    :goto_a
    iget-boolean v0, p0, Lkqd;->c:Z

    .line 639
    .line 640
    if-nez v0, :cond_1d

    .line 641
    .line 642
    iget-object v0, p2, Lkpk;->f:Lkpx;

    .line 643
    .line 644
    iget-object p2, p2, Lkpk;->d:Lkpx;

    .line 645
    .line 646
    invoke-virtual {p1}, Landroid/widget/Button;->isEnabled()Z

    .line 647
    .line 648
    .line 649
    move-result v1

    .line 650
    if-eqz v1, :cond_1c

    .line 651
    .line 652
    iget-object p0, p0, Lkqd;->a:Landroid/content/Context;

    .line 653
    .line 654
    invoke-static {p0, p1, v0}, Lkqf;->d(Landroid/content/Context;Landroid/widget/Button;Lkpx;)V

    .line 655
    .line 656
    .line 657
    return-void

    .line 658
    :cond_1c
    iget-object p0, p0, Lkqd;->a:Landroid/content/Context;

    .line 659
    .line 660
    invoke-static {p0, p1, p2}, Lkqf;->b(Landroid/content/Context;Landroid/widget/Button;Lkpx;)V

    .line 661
    .line 662
    .line 663
    :cond_1d
    :goto_b
    return-void
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method


# virtual methods
.method public final a()Landroid/widget/Button;
    .locals 1

    .line 1
    iget-object v0, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    iget p0, p0, Lkqd;->i:I

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/widget/Button;

    .line 14
    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Landroid/widget/Button;
    .locals 1

    .line 1
    iget-object v0, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    iget p0, p0, Lkqd;->q:I

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/widget/Button;

    .line 14
    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method protected final c(Landroid/widget/Button;I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lkqd;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    sget-object v0, Lkqf;->a:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/Button;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 18
    .line 19
    invoke-virtual {v0, p2, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p2, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lkqd;->a()Landroid/widget/Button;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0}, Lkqd;->b()Landroid/widget/Button;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const/4 v0, 0x1

    .line 36
    const/4 v1, 0x0

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/widget/Button;->getVisibility()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_1

    .line 44
    .line 45
    move p1, v0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move p1, v1

    .line 48
    :goto_0
    if-eqz p2, :cond_2

    .line 49
    .line 50
    invoke-virtual {p2}, Landroid/widget/Button;->getVisibility()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-nez p2, :cond_2

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move v0, v1

    .line 58
    :goto_1
    iget-object p0, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 59
    .line 60
    if-eqz p0, :cond_5

    .line 61
    .line 62
    if-nez p1, :cond_4

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    const/16 v1, 0x8

    .line 68
    .line 69
    :cond_4
    :goto_2
    invoke-virtual {p0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    :cond_5
    return-void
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

.method protected final d()V
    .locals 8

    .line 1
    invoke-direct {p0}, Lkqd;->j()Landroid/widget/LinearLayout;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lkqd;->a()Landroid/widget/Button;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lkqd;->b()Landroid/widget/Button;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 14
    .line 15
    .line 16
    iget-object v3, p0, Lkqd;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    iget v3, v3, Landroid/content/res/Configuration;->orientation:I

    .line 27
    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Lkqd;->e()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    iget-object v3, p0, Lkqd;->a:Landroid/content/Context;

    .line 40
    .line 41
    invoke-static {v3}, Lkpz;->q(Landroid/content/Context;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_1

    .line 46
    .line 47
    iget-object v3, p0, Lkqd;->a:Landroid/content/Context;

    .line 48
    .line 49
    invoke-direct {p0}, Lkqd;->j()Landroid/widget/LinearLayout;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    new-instance v5, Landroid/view/View;

    .line 54
    .line 55
    invoke-direct {v5, v3}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 56
    .line 57
    .line 58
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    .line 59
    .line 60
    const/high16 v6, 0x3f800000    # 1.0f

    .line 61
    .line 62
    const/4 v7, 0x0

    .line 63
    invoke-direct {v3, v7, v7, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v5, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 67
    .line 68
    .line 69
    const/4 v3, 0x4

    .line 70
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    if-eqz v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    const/4 v0, 0x0

    .line 82
    const/4 v3, -0x2

    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    invoke-virtual {v1}, Landroid/widget/Button;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    check-cast v4, Landroid/widget/LinearLayout$LayoutParams;

    .line 90
    .line 91
    if-eqz v4, :cond_3

    .line 92
    .line 93
    iput v3, v4, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 94
    .line 95
    iput v0, v4, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 96
    .line 97
    invoke-virtual {v1, v4}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz v2, :cond_4

    .line 101
    .line 102
    invoke-virtual {v2}, Landroid/widget/Button;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 107
    .line 108
    if-eqz v1, :cond_4

    .line 109
    .line 110
    iput v3, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 111
    .line 112
    iput v0, v1, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 113
    .line 114
    invoke-virtual {v2, v1}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    iget-object v0, p0, Lkqd;->a:Landroid/content/Context;

    .line 118
    .line 119
    invoke-static {v0}, Lkpz;->q(Landroid/content/Context;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_5

    .line 124
    .line 125
    new-instance v0, Lkqc;

    .line 126
    .line 127
    invoke-direct {v0, p0}, Lkqc;-><init>(Lkqd;)V

    .line 128
    .line 129
    .line 130
    iget-object p0, p0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 131
    .line 132
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {p0, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 137
    .line 138
    .line 139
    :cond_5
    return-void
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

.method protected final e()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lkqd;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lkpx;->A:Lkpx;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lkpz;->s(Lkpx;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lkqd;->a:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {p0}, Lkpz;->h(Landroid/content/Context;)Lkpz;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lkpx;->A:Lkpx;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v0, p0, v1, v2}, Lkpz;->l(Landroid/content/Context;Lkpx;Z)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0

    .line 29
    :cond_0
    iget-boolean p0, p0, Lkqd;->e:Z

    .line 30
    .line 31
    return p0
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

.method public final f()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkqd;->a()Landroid/widget/Button;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lkqd;->a()Landroid/widget/Button;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/widget/Button;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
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
.end method

.method public final g()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkqd;->b()Landroid/widget/Button;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lkqd;->b()Landroid/widget/Button;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/widget/Button;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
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
.end method
