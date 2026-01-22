.class public final synthetic Ldns;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ldod;

.field public final synthetic b:Lcxc;

.field public final synthetic c:Landroid/view/ViewGroup;


# direct methods
.method public synthetic constructor <init>(Ldod;Lcxc;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldns;->a:Ldod;

    .line 5
    .line 6
    iput-object p2, p0, Ldns;->b:Lcxc;

    .line 7
    .line 8
    iput-object p3, p0, Ldns;->c:Landroid/view/ViewGroup;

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
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object p1, p0, Ldns;->b:Lcxc;

    .line 2
    .line 3
    invoke-interface {p1}, Lcxc;->e()V

    .line 4
    .line 5
    .line 6
    sget-object p1, Ldod;->a:Llph;

    .line 7
    .line 8
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Llpe;

    .line 13
    .line 14
    const-string v0, "showEditBox"

    .line 15
    .line 16
    const/16 v1, 0x1a0

    .line 17
    .line 18
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl"

    .line 19
    .line 20
    const-string v3, "TypingSectionAttacherImpl.java"

    .line 21
    .line 22
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Llpe;

    .line 27
    .line 28
    const-string v0, "showEditBox(): switching to type mode."

    .line 29
    .line 30
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Ldns;->c:Landroid/view/ViewGroup;

    .line 34
    .line 35
    invoke-static {p1}, Ldod;->o(Landroid/view/ViewGroup;)Landroid/widget/ImageButton;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/16 v1, 0x8

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    const/4 v2, -0x2

    .line 51
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    iget-object p0, p0, Ldns;->a:Ldod;

    .line 57
    .line 58
    invoke-static {p1}, Ldod;->m(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const/4 v2, 0x0

    .line 63
    const/4 v3, 0x1

    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    invoke-static {p1}, Ldod;->m(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :cond_1
    invoke-virtual {p0}, Ldod;->l()Landroid/view/LayoutInflater;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const v4, 0x7f0d0180

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v4, p1, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    invoke-static {p1}, Ldod;->E(Landroid/view/ViewGroup;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_2

    .line 90
    .line 91
    const v0, 0x7f0a02a3

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v4, Ldnr;

    .line 99
    .line 100
    const/4 v5, 0x2

    .line 101
    invoke-direct {v4, p0, p1, v5}, Ldnr;-><init>(Ldod;Landroid/view/ViewGroup;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    invoke-static {p1}, Ldod;->p(Landroid/view/ViewGroup;)Landroid/widget/ImageButton;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-boolean v4, p0, Ldod;->b:Z

    .line 112
    .line 113
    xor-int/2addr v4, v3

    .line 114
    invoke-virtual {p0, v0, v4}, Ldod;->C(Landroid/widget/ImageButton;Z)V

    .line 115
    .line 116
    .line 117
    :cond_2
    invoke-static {p1}, Ldod;->E(Landroid/view/ViewGroup;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_5

    .line 122
    .line 123
    const v0, 0x7f0a0185

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroid/widget/HorizontalScrollView;

    .line 131
    .line 132
    iput-object v0, p0, Ldod;->f:Landroid/widget/HorizontalScrollView;

    .line 133
    .line 134
    invoke-virtual {p0, v2}, Ldod;->D(I)V

    .line 135
    .line 136
    .line 137
    const v0, 0x7f0a0186

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Landroid/widget/LinearLayout;

    .line 145
    .line 146
    iput-object v0, p0, Ldod;->e:Landroid/widget/LinearLayout;

    .line 147
    .line 148
    iget-object v0, p0, Ldod;->e:Landroid/widget/LinearLayout;

    .line 149
    .line 150
    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 151
    .line 152
    .line 153
    move v0, v2

    .line 154
    :goto_0
    const/4 v4, 0x5

    .line 155
    if-ge v0, v4, :cond_3

    .line 156
    .line 157
    invoke-virtual {p0}, Ldod;->l()Landroid/view/LayoutInflater;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    const v5, 0x7f0d015d

    .line 162
    .line 163
    .line 164
    iget-object v6, p0, Ldod;->e:Landroid/widget/LinearLayout;

    .line 165
    .line 166
    invoke-virtual {v4, v5, v6, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    check-cast v4, Landroid/widget/Button;

    .line 171
    .line 172
    new-instance v5, Ldnr;

    .line 173
    .line 174
    invoke-direct {v5, p0, p1, v2}, Ldnr;-><init>(Ldod;Landroid/view/ViewGroup;I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4, v5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    iget-object v5, p0, Ldod;->e:Landroid/widget/LinearLayout;

    .line 181
    .line 182
    invoke-virtual {v5, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 183
    .line 184
    .line 185
    add-int/lit8 v0, v0, 0x1

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_3
    iget-object v0, p0, Ldod;->n:Ljava/util/List;

    .line 189
    .line 190
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_4

    .line 195
    .line 196
    invoke-virtual {p0, v1}, Ldod;->D(I)V

    .line 197
    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_4
    invoke-virtual {p0}, Ldod;->w()V

    .line 201
    .line 202
    .line 203
    :cond_5
    :goto_1
    iget-object v0, p0, Ldod;->c:Landroid/view/ViewGroup;

    .line 204
    .line 205
    if-eqz v0, :cond_6

    .line 206
    .line 207
    invoke-virtual {p0, v0}, Ldod;->r(Landroid/view/ViewGroup;)V

    .line 208
    .line 209
    .line 210
    iget-object v0, p0, Ldod;->c:Landroid/view/ViewGroup;

    .line 211
    .line 212
    invoke-virtual {p0, v0}, Ldod;->q(Landroid/view/ViewGroup;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0}, Ldod;->s()V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0}, Ldod;->t()V

    .line 219
    .line 220
    .line 221
    :cond_6
    iput-boolean v3, p0, Ldod;->o:Z

    .line 222
    .line 223
    invoke-virtual {p0}, Ldod;->A()V

    .line 224
    .line 225
    .line 226
    invoke-static {p1}, Ldod;->E(Landroid/view/ViewGroup;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-nez v0, :cond_7

    .line 231
    .line 232
    return-void

    .line 233
    :cond_7
    invoke-static {p1}, Ldod;->n(Landroid/view/ViewGroup;)Landroid/widget/EditText;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-virtual {p1}, Landroid/widget/EditText;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    iget-object v1, p0, Ldod;->p:Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;

    .line 242
    .line 243
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 244
    .line 245
    .line 246
    iget-object v0, p0, Ldod;->q:Landroid/view/View$OnFocusChangeListener;

    .line 247
    .line 248
    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 249
    .line 250
    .line 251
    new-instance v0, Ldny;

    .line 252
    .line 253
    invoke-direct {v0, p0, p1}, Ldny;-><init>(Ldod;Landroid/widget/EditText;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 257
    .line 258
    .line 259
    new-instance v0, Ldoc;

    .line 260
    .line 261
    invoke-direct {v0, p0}, Ldoc;-><init>(Ldod;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1, v0}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 265
    .line 266
    .line 267
    iget-object v0, p0, Ldod;->d:Ldmf;

    .line 268
    .line 269
    invoke-virtual {v0, v3}, Ldmf;->a(I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 273
    .line 274
    .line 275
    iput-boolean v3, p0, Ldod;->m:Z

    .line 276
    .line 277
    return-void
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
