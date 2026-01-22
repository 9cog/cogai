.class public final Lcbv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcbs;


# static fields
.field public static final synthetic b:I

.field private static final c:Llph;


# instance fields
.field public final a:Landroid/content/Context;

.field private final d:Landroid/app/UiModeManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcbv;->c:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Landroid/content/Context;Landroid/app/UiModeManager;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcbv;->a:Landroid/content/Context;

    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    sget-object p1, Lcbv;->c:Llph;

    .line 9
    .line 10
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Llpe;

    .line 15
    .line 16
    const-string v0, "<init>"

    .line 17
    .line 18
    const/16 v1, 0xab

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/autofill/ui/impl/SuggestionsViewMakerImpl"

    .line 21
    .line 22
    const-string v3, "SuggestionsViewMakerImpl.java"

    .line 23
    .line 24
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Llpe;

    .line 29
    .line 30
    const-string v0, "UiModeManager is null."

    .line 31
    .line 32
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iput-object p2, p0, Lcbv;->d:Landroid/app/UiModeManager;

    .line 36
    .line 37
    return-void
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
.end method


# virtual methods
.method public final a(Lboa;Ljava/lang/Runnable;Ljava/lang/Runnable;)Landroid/view/View;
    .locals 11

    .line 1
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 2
    .line 3
    iget-object v1, p0, Lcbv;->d:Landroid/app/UiModeManager;

    .line 4
    .line 5
    const v2, 0x7f1405f2

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x2

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/app/UiModeManager;->getNightMode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ne v1, v3, :cond_0

    .line 16
    .line 17
    const v2, 0x7f1405f1

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v1, 0x7f0d015e

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcbu;

    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    invoke-direct {v1, p2, v4}, Lcbu;-><init>(Ljava/lang/Runnable;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    const p2, 0x7f0a0319

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    check-cast p2, Landroid/widget/ImageView;

    .line 54
    .line 55
    iget-object v1, p1, Lboa;->h:Lj$/util/Optional;

    .line 56
    .line 57
    iget-object v5, p1, Lboa;->b:Lbnz;

    .line 58
    .line 59
    iget-object v5, v5, Lbnz;->b:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v6, p1, Lboa;->d:Lgax;

    .line 62
    .line 63
    iget-object v7, p1, Lboa;->c:Lboq;

    .line 64
    .line 65
    iget-object v7, v7, Lboq;->a:Ljava/lang/String;

    .line 66
    .line 67
    new-instance v8, Lcbt;

    .line 68
    .line 69
    invoke-direct {v8, p0}, Lcbt;-><init>(Lcbv;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v8}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    const/4 v9, 0x0

    .line 81
    if-eqz v8, :cond_2

    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    sparse-switch v1, :sswitch_data_0

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :sswitch_0
    const-string v1, "musician"

    .line 92
    .line 93
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_1

    .line 98
    .line 99
    const/4 v1, 0x7

    .line 100
    goto :goto_1

    .line 101
    :sswitch_1
    const-string v1, "phone"

    .line 102
    .line 103
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_1

    .line 108
    .line 109
    move v1, v3

    .line 110
    goto :goto_1

    .line 111
    :sswitch_2
    const-string v1, "email"

    .line 112
    .line 113
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_1

    .line 118
    .line 119
    move v1, v4

    .line 120
    goto :goto_1

    .line 121
    :sswitch_3
    const-string v1, "url"

    .line 122
    .line 123
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_1

    .line 128
    .line 129
    const/4 v1, 0x3

    .line 130
    goto :goto_1

    .line 131
    :sswitch_4
    const-string v1, "address"

    .line 132
    .line 133
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_1

    .line 138
    .line 139
    move v1, v9

    .line 140
    goto :goto_1

    .line 141
    :sswitch_5
    const-string v1, "restaurant_name"

    .line 142
    .line 143
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-eqz v1, :cond_1

    .line 148
    .line 149
    const/4 v1, 0x6

    .line 150
    goto :goto_1

    .line 151
    :sswitch_6
    const-string v1, "flight"

    .line 152
    .line 153
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_1

    .line 158
    .line 159
    const/4 v1, 0x4

    .line 160
    goto :goto_1

    .line 161
    :sswitch_7
    const-string v1, "restaurant"

    .line 162
    .line 163
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-eqz v1, :cond_1

    .line 168
    .line 169
    const/4 v1, 0x5

    .line 170
    goto :goto_1

    .line 171
    :cond_1
    :goto_0
    const/4 v1, -0x1

    .line 172
    :goto_1
    packed-switch v1, :pswitch_data_0

    .line 173
    .line 174
    .line 175
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    goto :goto_2

    .line 180
    :pswitch_0
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 181
    .line 182
    const v5, 0x7f0801f5

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    goto :goto_2

    .line 194
    :pswitch_1
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 195
    .line 196
    const v5, 0x7f080201

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    goto :goto_2

    .line 208
    :pswitch_2
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 209
    .line 210
    const v5, 0x7f0801fd

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    goto :goto_2

    .line 222
    :pswitch_3
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 223
    .line 224
    const v5, 0x7f0801ff

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    goto :goto_2

    .line 236
    :pswitch_4
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 237
    .line 238
    const v5, 0x7f080200

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    goto :goto_2

    .line 250
    :pswitch_5
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 251
    .line 252
    const v5, 0x7f0801fc

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    goto :goto_2

    .line 264
    :pswitch_6
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 265
    .line 266
    const v5, 0x7f080202

    .line 267
    .line 268
    .line 269
    invoke-virtual {v1, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    :goto_2
    move v5, v9

    .line 278
    goto :goto_3

    .line 279
    :cond_2
    move v5, v4

    .line 280
    :goto_3
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 281
    .line 282
    .line 283
    move-result v8

    .line 284
    const v10, 0x7f0801fa

    .line 285
    .line 286
    .line 287
    if-eqz v8, :cond_5

    .line 288
    .line 289
    invoke-virtual {v6}, Lgax;->ordinal()I

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    if-eq v1, v3, :cond_4

    .line 294
    .line 295
    const/16 v3, 0xe

    .line 296
    .line 297
    if-eq v1, v3, :cond_3

    .line 298
    .line 299
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    goto :goto_4

    .line 304
    :cond_3
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 305
    .line 306
    const v3, 0x7f0801fb

    .line 307
    .line 308
    .line 309
    invoke-virtual {v1, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    goto :goto_4

    .line 318
    :cond_4
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 319
    .line 320
    invoke-virtual {v1, v10}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    :goto_4
    move v5, v9

    .line 329
    :cond_5
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 330
    .line 331
    .line 332
    move-result v3

    .line 333
    if-eqz v3, :cond_6

    .line 334
    .line 335
    :try_start_0
    iget-object v1, p0, Lcbv;->a:Landroid/content/Context;

    .line 336
    .line 337
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-virtual {v1, v7}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 342
    .line 343
    .line 344
    move-result-object v1

    .line 345
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 346
    .line 347
    .line 348
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 349
    .line 350
    .line 351
    move-result-object v1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 352
    goto :goto_5

    .line 353
    :catch_0
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    :goto_5
    move v5, v4

    .line 358
    :cond_6
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    if-eqz v3, :cond_7

    .line 363
    .line 364
    iget-object p0, p0, Lcbv;->a:Landroid/content/Context;

    .line 365
    .line 366
    invoke-virtual {p0, v10}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    goto :goto_6

    .line 375
    :cond_7
    move v4, v5

    .line 376
    :goto_6
    if-eqz v4, :cond_8

    .line 377
    .line 378
    invoke-virtual {p2, v2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 379
    .line 380
    .line 381
    :cond_8
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object p0

    .line 385
    check-cast p0, Landroid/graphics/drawable/Drawable;

    .line 386
    .line 387
    invoke-virtual {p2, p0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 388
    .line 389
    .line 390
    const p0, 0x7f0a031a

    .line 391
    .line 392
    .line 393
    invoke-virtual {v0, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 394
    .line 395
    .line 396
    move-result-object p0

    .line 397
    check-cast p0, Landroid/widget/TextView;

    .line 398
    .line 399
    iget-object p2, p1, Lboa;->b:Lbnz;

    .line 400
    .line 401
    iget-object p2, p2, Lbnz;->a:Ljava/lang/String;

    .line 402
    .line 403
    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 404
    .line 405
    .line 406
    const p0, 0x7f0a0317

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 410
    .line 411
    .line 412
    move-result-object p0

    .line 413
    check-cast p0, Landroid/widget/TextView;

    .line 414
    .line 415
    iget-object p1, p1, Lboa;->g:Lj$/util/Optional;

    .line 416
    .line 417
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 418
    .line 419
    .line 420
    const/16 p1, 0x8

    .line 421
    .line 422
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 423
    .line 424
    .line 425
    const p0, 0x7f0a0318

    .line 426
    .line 427
    .line 428
    invoke-virtual {v0, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 429
    .line 430
    .line 431
    move-result-object p0

    .line 432
    check-cast p0, Landroid/widget/ImageView;

    .line 433
    .line 434
    new-instance p1, Lcbu;

    .line 435
    .line 436
    invoke-direct {p1, p3, v9}, Lcbu;-><init>(Ljava/lang/Runnable;I)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 440
    .line 441
    .line 442
    return-object v0

    .line 443
    :sswitch_data_0
    .sparse-switch
        -0x69a5b4c3 -> :sswitch_7
        -0x4bce7b90 -> :sswitch_6
        -0x451d99b3 -> :sswitch_5
        -0x4468640c -> :sswitch_4
        0x1c56f -> :sswitch_3
        0x5c24b9c -> :sswitch_2
        0x65b3d6e -> :sswitch_1
        0x324cba11 -> :sswitch_0
    .end sparse-switch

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
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
