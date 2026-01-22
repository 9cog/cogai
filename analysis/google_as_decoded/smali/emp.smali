.class public final Lemp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Labb;


# instance fields
.field public final a:Laaz;

.field public final b:Lemh;

.field public final c:Labb;

.field public final d:Ljava/util/Map;

.field public e:Lcu;

.field public f:Landroid/widget/RadioGroup;

.field private final g:Ljava/lang/CharSequence;

.field private final h:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(Laaz;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lemh;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lemo;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lemo;-><init>(Lemp;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lemp;->c:Labb;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lemp;->d:Ljava/util/Map;

    .line 17
    .line 18
    iput-object p1, p0, Lemp;->a:Laaz;

    .line 19
    .line 20
    iput-object p2, p0, Lemp;->g:Ljava/lang/CharSequence;

    .line 21
    .line 22
    iput-object p3, p0, Lemp;->h:Ljava/lang/CharSequence;

    .line 23
    .line 24
    iput-object p4, p0, Lemp;->b:Lemh;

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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, Lemp;->e:Lcu;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Ldu;->dismiss()V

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

.method public final b(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lemp;->e:Lcu;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p0, p0, Lcu;->a:Lcs;

    .line 7
    .line 8
    iget-object p0, p0, Lcs;->j:Landroid/widget/Button;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/widget/Button;->setEnabled(Z)V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final c(Landroid/content/Context;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lemp;->e:Lcu;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lemp;->a:Laaz;

    .line 8
    .line 9
    iget-object v1, p0, Lemp;->c:Labb;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Laaz;->a(Labb;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lct;

    .line 15
    .line 16
    const v1, 0x7f140565

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, p1, v1}, Lct;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lemp;->g:Ljava/lang/CharSequence;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lct;->i(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f0d003f

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lct;->j(I)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Lemk;

    .line 34
    .line 35
    invoke-direct {p1}, Lemk;-><init>()V

    .line 36
    .line 37
    .line 38
    const v1, 0x7f130135

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1, p1}, Lct;->e(ILandroid/content/DialogInterface$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    new-instance p1, Leml;

    .line 45
    .line 46
    invoke-direct {p1, p0}, Leml;-><init>(Lemp;)V

    .line 47
    .line 48
    .line 49
    const v1, 0x7f130139

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1, p1}, Lct;->g(ILandroid/content/DialogInterface$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Lct;->b()Lcu;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v0, Lemm;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Lemm;-><init>(Lemp;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lcu;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Lcu;->show()V

    .line 68
    .line 69
    .line 70
    const v0, 0x7f0a01f9

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, Ldu;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/TextView;

    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    if-eqz v0, :cond_1

    .line 81
    .line 82
    iget-object v2, p0, Lemp;->h:Ljava/lang/CharSequence;

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 85
    .line 86
    .line 87
    iget-object v2, p0, Lemp;->h:Ljava/lang/CharSequence;

    .line 88
    .line 89
    instance-of v3, v2, Landroid/text/Spanned;

    .line 90
    .line 91
    if-eqz v3, :cond_1

    .line 92
    .line 93
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    add-int/lit8 v3, v3, -0x1

    .line 98
    .line 99
    const-class v4, Landroid/text/style/URLSpan;

    .line 100
    .line 101
    invoke-interface {v2, v1, v3, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    check-cast v2, [Landroid/text/style/URLSpan;

    .line 106
    .line 107
    array-length v2, v2

    .line 108
    if-lez v2, :cond_1

    .line 109
    .line 110
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 115
    .line 116
    .line 117
    :cond_1
    const v0, 0x7f0a0175

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v0}, Ldu;->findViewById(I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Landroid/widget/RadioGroup;

    .line 125
    .line 126
    if-eqz v0, :cond_2

    .line 127
    .line 128
    new-instance v2, Lemn;

    .line 129
    .line 130
    invoke-direct {v2, p0}, Lemn;-><init>(Lemp;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v2}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    .line 134
    .line 135
    .line 136
    iput-object v0, p0, Lemp;->f:Landroid/widget/RadioGroup;

    .line 137
    .line 138
    :cond_2
    iput-object p1, p0, Lemp;->e:Lcu;

    .line 139
    .line 140
    iget-object p1, p0, Lemp;->b:Lemh;

    .line 141
    .line 142
    check-cast p1, Lemj;

    .line 143
    .line 144
    iput-object p0, p1, Lemj;->i:Lemp;

    .line 145
    .line 146
    iget v0, p1, Lemj;->h:I

    .line 147
    .line 148
    iget-object v2, p0, Lemp;->f:Landroid/widget/RadioGroup;

    .line 149
    .line 150
    const/4 v3, 0x1

    .line 151
    if-nez v2, :cond_3

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_3
    if-eq v0, v3, :cond_5

    .line 155
    .line 156
    const/4 v4, 0x2

    .line 157
    if-eq v0, v4, :cond_4

    .line 158
    .line 159
    const v0, 0x7f0a005f

    .line 160
    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_4
    const v0, 0x7f0a01cd

    .line 164
    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_5
    const v0, 0x7f0a01cc

    .line 168
    .line 169
    .line 170
    :goto_0
    invoke-virtual {v2}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-eq v4, v0, :cond_6

    .line 175
    .line 176
    invoke-virtual {v2, v0}, Landroid/widget/RadioGroup;->check(I)V

    .line 177
    .line 178
    .line 179
    :cond_6
    :goto_1
    iget-object v0, p1, Lemj;->b:Ljava/util/List;

    .line 180
    .line 181
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :cond_7
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    if-eqz v2, :cond_8

    .line 190
    .line 191
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    check-cast v2, Lekc;

    .line 196
    .line 197
    invoke-interface {v2}, Lekc;->a()I

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    invoke-interface {v2}, Lekc;->b()I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    iget-object v5, p0, Lemp;->e:Lcu;

    .line 206
    .line 207
    if-eqz v5, :cond_7

    .line 208
    .line 209
    const v6, 0x7f0a00c8

    .line 210
    .line 211
    .line 212
    invoke-virtual {v5, v6}, Ldu;->findViewById(I)Landroid/view/View;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    check-cast v5, Landroid/widget/LinearLayout;

    .line 217
    .line 218
    if-eqz v5, :cond_7

    .line 219
    .line 220
    iget-object v6, p0, Lemp;->e:Lcu;

    .line 221
    .line 222
    invoke-virtual {v6}, Lcu;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    const v7, 0x7f0d009e

    .line 227
    .line 228
    .line 229
    invoke-virtual {v6, v7, v5, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    check-cast v6, Landroid/support/v7/widget/AppCompatCheckBox;

    .line 234
    .line 235
    invoke-virtual {v6, v2}, Landroid/support/v7/widget/AppCompatCheckBox;->setText(I)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 239
    .line 240
    .line 241
    iget-object v2, p0, Lemp;->d:Ljava/util/Map;

    .line 242
    .line 243
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    invoke-interface {v2, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_8
    iget-object p0, p1, Lemj;->g:Lelk;

    .line 252
    .line 253
    if-nez p0, :cond_a

    .line 254
    .line 255
    iget-object p0, p1, Lemj;->i:Lemp;

    .line 256
    .line 257
    if-eqz p0, :cond_9

    .line 258
    .line 259
    invoke-virtual {p0, v1}, Lemp;->b(Z)V

    .line 260
    .line 261
    .line 262
    :cond_9
    iget-object p0, p1, Lemj;->c:Landroid/content/Context;

    .line 263
    .line 264
    const-class v0, Lcom/google/android/apps/miphone/aiai/common/settings/service/ClearDataService;

    .line 265
    .line 266
    new-instance v1, Landroid/content/Intent;

    .line 267
    .line 268
    invoke-direct {v1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 269
    .line 270
    .line 271
    iget-object p0, p1, Lemj;->c:Landroid/content/Context;

    .line 272
    .line 273
    iget-object p1, p1, Lemj;->f:Landroid/content/ServiceConnection;

    .line 274
    .line 275
    invoke-virtual {p0, v1, p1, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 276
    .line 277
    .line 278
    move-result p0

    .line 279
    if-nez p0, :cond_a

    .line 280
    .line 281
    sget-object p0, Lemj;->a:Llph;

    .line 282
    .line 283
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    check-cast p0, Llpe;

    .line 288
    .line 289
    const-string p1, "bindClearDataService"

    .line 290
    .line 291
    const/16 v0, 0xc0

    .line 292
    .line 293
    const-string v1, "com/google/android/apps/miphone/aiai/common/settings/ui/ClearDataPresenterImpl"

    .line 294
    .line 295
    const-string v2, "ClearDataPresenterImpl.java"

    .line 296
    .line 297
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    check-cast p0, Llpe;

    .line 302
    .line 303
    const-string p1, "Could not bind to clear data service"

    .line 304
    .line 305
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    :cond_a
    :goto_3
    return-void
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
