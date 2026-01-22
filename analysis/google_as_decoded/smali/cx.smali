.class public Lcx;
.super Lah;
.source "PG"


# instance fields
.field private p:Ldc;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lah;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lni;->au()Lchy;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcv;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcv;-><init>(Lcx;)V

    .line 11
    .line 12
    .line 13
    const-string v2, "androidx:appcompat"

    .line 14
    .line 15
    invoke-virtual {v0, v2, v1}, Lchy;->c(Ljava/lang/String;Laje;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lcw;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcw;-><init>(Lcx;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lni;->n(Loc;)V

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
.end method

.method private final r()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcx;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p0}, Lwo;->d(Landroid/view/View;Labc;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcx;->getWindow()Landroid/view/Window;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, p0}, Lwp;->d(Landroid/view/View;Lack;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcx;->getWindow()Landroid/view/Window;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0, p0}, Lwp;->f(Landroid/view/View;Lajg;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcx;->getWindow()Landroid/view/Window;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0, p0}, La;->af(Landroid/view/View;Lny;)V

    .line 43
    .line 44
    .line 45
    return-void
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


# virtual methods
.method public final addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcx;->r()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0, p1, p2}, Ldc;->d(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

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
.end method

.method protected final attachBaseContext(Landroid/content/Context;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lds;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, v0, Lds;->A:Z

    .line 9
    .line 10
    invoke-virtual {v0}, Lds;->q()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual {v0, p1, v2}, Lds;->r(Landroid/content/Context;I)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-static {p1}, Lds;->n(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    invoke-static {p1}, Ldc;->n(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-boolean v3, Ldc;->c:Z

    .line 32
    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    sget-object v3, Ldc;->a:Lda;

    .line 36
    .line 37
    new-instance v4, Lcy;

    .line 38
    .line 39
    invoke-direct {v4, p1}, Lcy;-><init>(Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v4}, Lda;->execute(Ljava/lang/Runnable;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    instance-of v3, p1, Landroid/view/ContextThemeWrapper;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    const/4 v5, 0x0

    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0, p1, v2, v5, v4}, Lds;->O(Landroid/content/Context;ILandroid/content/res/Configuration;Z)Landroid/content/res/Configuration;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    :try_start_0
    move-object v6, p1

    .line 56
    check-cast v6, Landroid/view/ContextThemeWrapper;

    .line 57
    .line 58
    invoke-virtual {v6, v3}, Landroid/view/ContextThemeWrapper;->applyOverrideConfiguration(Landroid/content/res/Configuration;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    goto/16 :goto_2

    .line 62
    .line 63
    :catch_0
    :cond_2
    instance-of v3, p1, Los;

    .line 64
    .line 65
    if-eqz v3, :cond_3

    .line 66
    .line 67
    invoke-virtual {v0, p1, v2, v5, v4}, Lds;->O(Landroid/content/Context;ILandroid/content/res/Configuration;Z)Landroid/content/res/Configuration;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    :try_start_1
    move-object v4, p1

    .line 72
    check-cast v4, Los;

    .line 73
    .line 74
    invoke-virtual {v4, v3}, Los;->a(Landroid/content/res/Configuration;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 75
    .line 76
    .line 77
    goto/16 :goto_2

    .line 78
    .line 79
    :catch_1
    :cond_3
    sget-boolean v3, Lds;->f:Z

    .line 80
    .line 81
    if-eqz v3, :cond_1c

    .line 82
    .line 83
    new-instance v3, Landroid/content/res/Configuration;

    .line 84
    .line 85
    invoke-direct {v3}, Landroid/content/res/Configuration;-><init>()V

    .line 86
    .line 87
    .line 88
    const/4 v4, -0x1

    .line 89
    iput v4, v3, Landroid/content/res/Configuration;->uiMode:I

    .line 90
    .line 91
    const/4 v4, 0x0

    .line 92
    iput v4, v3, Landroid/content/res/Configuration;->fontScale:F

    .line 93
    .line 94
    invoke-virtual {p1, v3}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    iget v7, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 115
    .line 116
    iput v7, v3, Landroid/content/res/Configuration;->uiMode:I

    .line 117
    .line 118
    invoke-virtual {v3, v6}, Landroid/content/res/Configuration;->equals(Landroid/content/res/Configuration;)Z

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-nez v7, :cond_1a

    .line 123
    .line 124
    new-instance v5, Landroid/content/res/Configuration;

    .line 125
    .line 126
    invoke-direct {v5}, Landroid/content/res/Configuration;-><init>()V

    .line 127
    .line 128
    .line 129
    iput v4, v5, Landroid/content/res/Configuration;->fontScale:F

    .line 130
    .line 131
    if-eqz v6, :cond_1a

    .line 132
    .line 133
    invoke-virtual {v3, v6}, Landroid/content/res/Configuration;->diff(Landroid/content/res/Configuration;)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-nez v4, :cond_4

    .line 138
    .line 139
    goto/16 :goto_1

    .line 140
    .line 141
    :cond_4
    iget v4, v3, Landroid/content/res/Configuration;->fontScale:F

    .line 142
    .line 143
    iget v7, v6, Landroid/content/res/Configuration;->fontScale:F

    .line 144
    .line 145
    cmpl-float v4, v4, v7

    .line 146
    .line 147
    if-eqz v4, :cond_5

    .line 148
    .line 149
    iget v4, v6, Landroid/content/res/Configuration;->fontScale:F

    .line 150
    .line 151
    iput v4, v5, Landroid/content/res/Configuration;->fontScale:F

    .line 152
    .line 153
    :cond_5
    iget v4, v3, Landroid/content/res/Configuration;->mcc:I

    .line 154
    .line 155
    iget v7, v6, Landroid/content/res/Configuration;->mcc:I

    .line 156
    .line 157
    if-eq v4, v7, :cond_6

    .line 158
    .line 159
    iget v4, v6, Landroid/content/res/Configuration;->mcc:I

    .line 160
    .line 161
    iput v4, v5, Landroid/content/res/Configuration;->mcc:I

    .line 162
    .line 163
    :cond_6
    iget v4, v3, Landroid/content/res/Configuration;->mnc:I

    .line 164
    .line 165
    iget v7, v6, Landroid/content/res/Configuration;->mnc:I

    .line 166
    .line 167
    if-eq v4, v7, :cond_7

    .line 168
    .line 169
    iget v4, v6, Landroid/content/res/Configuration;->mnc:I

    .line 170
    .line 171
    iput v4, v5, Landroid/content/res/Configuration;->mnc:I

    .line 172
    .line 173
    :cond_7
    invoke-virtual {v3}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    invoke-virtual {v6}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-virtual {v4, v7}, Landroid/os/LocaleList;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    if-nez v4, :cond_8

    .line 186
    .line 187
    invoke-virtual {v5, v7}, Landroid/content/res/Configuration;->setLocales(Landroid/os/LocaleList;)V

    .line 188
    .line 189
    .line 190
    iget-object v4, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 191
    .line 192
    iput-object v4, v5, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 193
    .line 194
    :cond_8
    iget v4, v3, Landroid/content/res/Configuration;->touchscreen:I

    .line 195
    .line 196
    iget v7, v6, Landroid/content/res/Configuration;->touchscreen:I

    .line 197
    .line 198
    if-eq v4, v7, :cond_9

    .line 199
    .line 200
    iget v4, v6, Landroid/content/res/Configuration;->touchscreen:I

    .line 201
    .line 202
    iput v4, v5, Landroid/content/res/Configuration;->touchscreen:I

    .line 203
    .line 204
    :cond_9
    iget v4, v3, Landroid/content/res/Configuration;->keyboard:I

    .line 205
    .line 206
    iget v7, v6, Landroid/content/res/Configuration;->keyboard:I

    .line 207
    .line 208
    if-eq v4, v7, :cond_a

    .line 209
    .line 210
    iget v4, v6, Landroid/content/res/Configuration;->keyboard:I

    .line 211
    .line 212
    iput v4, v5, Landroid/content/res/Configuration;->keyboard:I

    .line 213
    .line 214
    :cond_a
    iget v4, v3, Landroid/content/res/Configuration;->keyboardHidden:I

    .line 215
    .line 216
    iget v7, v6, Landroid/content/res/Configuration;->keyboardHidden:I

    .line 217
    .line 218
    if-eq v4, v7, :cond_b

    .line 219
    .line 220
    iget v4, v6, Landroid/content/res/Configuration;->keyboardHidden:I

    .line 221
    .line 222
    iput v4, v5, Landroid/content/res/Configuration;->keyboardHidden:I

    .line 223
    .line 224
    :cond_b
    iget v4, v3, Landroid/content/res/Configuration;->navigation:I

    .line 225
    .line 226
    iget v7, v6, Landroid/content/res/Configuration;->navigation:I

    .line 227
    .line 228
    if-eq v4, v7, :cond_c

    .line 229
    .line 230
    iget v4, v6, Landroid/content/res/Configuration;->navigation:I

    .line 231
    .line 232
    iput v4, v5, Landroid/content/res/Configuration;->navigation:I

    .line 233
    .line 234
    :cond_c
    iget v4, v3, Landroid/content/res/Configuration;->navigationHidden:I

    .line 235
    .line 236
    iget v7, v6, Landroid/content/res/Configuration;->navigationHidden:I

    .line 237
    .line 238
    if-eq v4, v7, :cond_d

    .line 239
    .line 240
    iget v4, v6, Landroid/content/res/Configuration;->navigationHidden:I

    .line 241
    .line 242
    iput v4, v5, Landroid/content/res/Configuration;->navigationHidden:I

    .line 243
    .line 244
    :cond_d
    iget v4, v3, Landroid/content/res/Configuration;->orientation:I

    .line 245
    .line 246
    iget v7, v6, Landroid/content/res/Configuration;->orientation:I

    .line 247
    .line 248
    if-eq v4, v7, :cond_e

    .line 249
    .line 250
    iget v4, v6, Landroid/content/res/Configuration;->orientation:I

    .line 251
    .line 252
    iput v4, v5, Landroid/content/res/Configuration;->orientation:I

    .line 253
    .line 254
    :cond_e
    iget v4, v3, Landroid/content/res/Configuration;->screenLayout:I

    .line 255
    .line 256
    and-int/lit8 v4, v4, 0xf

    .line 257
    .line 258
    iget v7, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 259
    .line 260
    and-int/lit8 v7, v7, 0xf

    .line 261
    .line 262
    if-eq v4, v7, :cond_f

    .line 263
    .line 264
    iget v4, v5, Landroid/content/res/Configuration;->screenLayout:I

    .line 265
    .line 266
    iget v7, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 267
    .line 268
    and-int/lit8 v7, v7, 0xf

    .line 269
    .line 270
    or-int/2addr v4, v7

    .line 271
    iput v4, v5, Landroid/content/res/Configuration;->screenLayout:I

    .line 272
    .line 273
    :cond_f
    iget v4, v3, Landroid/content/res/Configuration;->screenLayout:I

    .line 274
    .line 275
    and-int/lit16 v4, v4, 0xc0

    .line 276
    .line 277
    iget v7, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 278
    .line 279
    and-int/lit16 v7, v7, 0xc0

    .line 280
    .line 281
    if-eq v4, v7, :cond_10

    .line 282
    .line 283
    iget v4, v5, Landroid/content/res/Configuration;->screenLayout:I

    .line 284
    .line 285
    iget v7, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 286
    .line 287
    and-int/lit16 v7, v7, 0xc0

    .line 288
    .line 289
    or-int/2addr v4, v7

    .line 290
    iput v4, v5, Landroid/content/res/Configuration;->screenLayout:I

    .line 291
    .line 292
    :cond_10
    iget v4, v3, Landroid/content/res/Configuration;->screenLayout:I

    .line 293
    .line 294
    and-int/lit8 v4, v4, 0x30

    .line 295
    .line 296
    iget v7, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 297
    .line 298
    and-int/lit8 v7, v7, 0x30

    .line 299
    .line 300
    if-eq v4, v7, :cond_11

    .line 301
    .line 302
    iget v4, v5, Landroid/content/res/Configuration;->screenLayout:I

    .line 303
    .line 304
    iget v7, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 305
    .line 306
    and-int/lit8 v7, v7, 0x30

    .line 307
    .line 308
    or-int/2addr v4, v7

    .line 309
    iput v4, v5, Landroid/content/res/Configuration;->screenLayout:I

    .line 310
    .line 311
    :cond_11
    iget v4, v3, Landroid/content/res/Configuration;->screenLayout:I

    .line 312
    .line 313
    and-int/lit16 v4, v4, 0x300

    .line 314
    .line 315
    iget v7, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 316
    .line 317
    and-int/lit16 v7, v7, 0x300

    .line 318
    .line 319
    if-eq v4, v7, :cond_12

    .line 320
    .line 321
    iget v4, v5, Landroid/content/res/Configuration;->screenLayout:I

    .line 322
    .line 323
    iget v7, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 324
    .line 325
    and-int/lit16 v7, v7, 0x300

    .line 326
    .line 327
    or-int/2addr v4, v7

    .line 328
    iput v4, v5, Landroid/content/res/Configuration;->screenLayout:I

    .line 329
    .line 330
    :cond_12
    iget v4, v3, Landroid/content/res/Configuration;->colorMode:I

    .line 331
    .line 332
    and-int/lit8 v4, v4, 0x3

    .line 333
    .line 334
    iget v7, v6, Landroid/content/res/Configuration;->colorMode:I

    .line 335
    .line 336
    and-int/lit8 v7, v7, 0x3

    .line 337
    .line 338
    if-eq v4, v7, :cond_13

    .line 339
    .line 340
    iget v4, v5, Landroid/content/res/Configuration;->colorMode:I

    .line 341
    .line 342
    iget v7, v6, Landroid/content/res/Configuration;->colorMode:I

    .line 343
    .line 344
    and-int/lit8 v7, v7, 0x3

    .line 345
    .line 346
    or-int/2addr v4, v7

    .line 347
    iput v4, v5, Landroid/content/res/Configuration;->colorMode:I

    .line 348
    .line 349
    :cond_13
    iget v4, v3, Landroid/content/res/Configuration;->colorMode:I

    .line 350
    .line 351
    and-int/lit8 v4, v4, 0xc

    .line 352
    .line 353
    iget v7, v6, Landroid/content/res/Configuration;->colorMode:I

    .line 354
    .line 355
    and-int/lit8 v7, v7, 0xc

    .line 356
    .line 357
    if-eq v4, v7, :cond_14

    .line 358
    .line 359
    iget v4, v5, Landroid/content/res/Configuration;->colorMode:I

    .line 360
    .line 361
    iget v7, v6, Landroid/content/res/Configuration;->colorMode:I

    .line 362
    .line 363
    and-int/lit8 v7, v7, 0xc

    .line 364
    .line 365
    or-int/2addr v4, v7

    .line 366
    iput v4, v5, Landroid/content/res/Configuration;->colorMode:I

    .line 367
    .line 368
    :cond_14
    iget v4, v3, Landroid/content/res/Configuration;->uiMode:I

    .line 369
    .line 370
    and-int/lit8 v4, v4, 0xf

    .line 371
    .line 372
    iget v7, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 373
    .line 374
    and-int/lit8 v7, v7, 0xf

    .line 375
    .line 376
    if-eq v4, v7, :cond_15

    .line 377
    .line 378
    iget v4, v5, Landroid/content/res/Configuration;->uiMode:I

    .line 379
    .line 380
    iget v7, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 381
    .line 382
    and-int/lit8 v7, v7, 0xf

    .line 383
    .line 384
    or-int/2addr v4, v7

    .line 385
    iput v4, v5, Landroid/content/res/Configuration;->uiMode:I

    .line 386
    .line 387
    :cond_15
    iget v4, v3, Landroid/content/res/Configuration;->uiMode:I

    .line 388
    .line 389
    and-int/lit8 v4, v4, 0x30

    .line 390
    .line 391
    iget v7, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 392
    .line 393
    and-int/lit8 v7, v7, 0x30

    .line 394
    .line 395
    if-eq v4, v7, :cond_16

    .line 396
    .line 397
    iget v4, v5, Landroid/content/res/Configuration;->uiMode:I

    .line 398
    .line 399
    iget v7, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 400
    .line 401
    and-int/lit8 v7, v7, 0x30

    .line 402
    .line 403
    or-int/2addr v4, v7

    .line 404
    iput v4, v5, Landroid/content/res/Configuration;->uiMode:I

    .line 405
    .line 406
    :cond_16
    iget v4, v3, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 407
    .line 408
    iget v7, v6, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 409
    .line 410
    if-eq v4, v7, :cond_17

    .line 411
    .line 412
    iget v4, v6, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 413
    .line 414
    iput v4, v5, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 415
    .line 416
    :cond_17
    iget v4, v3, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 417
    .line 418
    iget v7, v6, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 419
    .line 420
    if-eq v4, v7, :cond_18

    .line 421
    .line 422
    iget v4, v6, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 423
    .line 424
    iput v4, v5, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 425
    .line 426
    :cond_18
    iget v4, v3, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 427
    .line 428
    iget v7, v6, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 429
    .line 430
    if-eq v4, v7, :cond_19

    .line 431
    .line 432
    iget v4, v6, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 433
    .line 434
    iput v4, v5, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 435
    .line 436
    :cond_19
    iget v3, v3, Landroid/content/res/Configuration;->densityDpi:I

    .line 437
    .line 438
    iget v4, v6, Landroid/content/res/Configuration;->densityDpi:I

    .line 439
    .line 440
    if-eq v3, v4, :cond_1a

    .line 441
    .line 442
    iget v3, v6, Landroid/content/res/Configuration;->densityDpi:I

    .line 443
    .line 444
    iput v3, v5, Landroid/content/res/Configuration;->densityDpi:I

    .line 445
    .line 446
    :cond_1a
    :goto_1
    invoke-virtual {v0, p1, v2, v5, v1}, Lds;->O(Landroid/content/Context;ILandroid/content/res/Configuration;Z)Landroid/content/res/Configuration;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    new-instance v1, Los;

    .line 451
    .line 452
    const v2, 0x7f14053f

    .line 453
    .line 454
    .line 455
    invoke-direct {v1, p1, v2}, Los;-><init>(Landroid/content/Context;I)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {v1, v0}, Los;->a(Landroid/content/res/Configuration;)V

    .line 459
    .line 460
    .line 461
    :try_start_2
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 462
    .line 463
    .line 464
    move-result-object p1
    :try_end_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_2

    .line 465
    if-eqz p1, :cond_1b

    .line 466
    .line 467
    invoke-virtual {v1}, Los;->getTheme()Landroid/content/res/Resources$Theme;

    .line 468
    .line 469
    .line 470
    move-result-object p1

    .line 471
    invoke-virtual {p1}, Landroid/content/res/Resources$Theme;->rebase()V

    .line 472
    .line 473
    .line 474
    :catch_2
    :cond_1b
    move-object p1, v1

    .line 475
    :cond_1c
    :goto_2
    invoke-super {p0, p1}, Lah;->attachBaseContext(Landroid/content/Context;)V

    .line 476
    .line 477
    .line 478
    return-void
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final bk()Lck;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ldc;->b()Lck;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public final closeOptionsMenu()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcx;->bk()Lck;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/Window;->hasFeature(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0}, Lah;->closeOptionsMenu()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->bk()Lck;

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1}, Lah;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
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

.method public final f()Ldc;
    .locals 2

    .line 1
    iget-object v0, p0, Lcx;->p:Ldc;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget v0, Ldc;->b:I

    .line 6
    .line 7
    new-instance v0, Lds;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p0, v1, p0}, Lds;-><init>(Landroid/content/Context;Landroid/view/Window;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcx;->p:Ldc;

    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcx;->p:Ldc;

    .line 16
    .line 17
    return-object p0
    .line 18
.end method

.method public final findViewById(I)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Ldc;->c(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public g()Z
    .locals 6

    .line 1
    invoke-static {p0}, Lta;->t(Landroid/app/Activity;)Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_6

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/app/Activity;->shouldUpRecreateTask(Landroid/content/Intent;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_5

    .line 13
    .line 14
    new-instance v0, Ltw;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Ltw;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lta;->t(Landroid/app/Activity;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    invoke-static {p0}, Lta;->t(Landroid/app/Activity;)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :cond_0
    if-eqz v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    if-nez v3, :cond_1

    .line 36
    .line 37
    iget-object v3, v0, Ltw;->b:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v2, v3}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    :cond_1
    iget-object v4, v0, Ltw;->a:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    :try_start_0
    iget-object v5, v0, Ltw;->b:Landroid/content/Context;

    .line 54
    .line 55
    invoke-static {v5, v3}, Lta;->u(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    :goto_0
    if-eqz v3, :cond_2

    .line 60
    .line 61
    iget-object v5, v0, Ltw;->a:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v5, v4, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v5, v0, Ltw;->b:Landroid/content/Context;

    .line 67
    .line 68
    invoke-virtual {v3}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-static {v5, v3}, Lta;->u(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    move-result-object v3
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    iget-object v3, v0, Ltw;->a:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :catch_0
    move-exception p0

    .line 84
    const-string v0, "TaskStackBuilder"

    .line 85
    .line 86
    const-string v1, "Bad ComponentName while traversing activity parent metadata"

    .line 87
    .line 88
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 92
    .line 93
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :cond_3
    :goto_1
    iget-object v2, v0, Ltw;->a:Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-nez v2, :cond_4

    .line 104
    .line 105
    iget-object v2, v0, Ltw;->a:Ljava/util/ArrayList;

    .line 106
    .line 107
    new-array v3, v1, [Landroid/content/Intent;

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    check-cast v2, [Landroid/content/Intent;

    .line 114
    .line 115
    new-instance v3, Landroid/content/Intent;

    .line 116
    .line 117
    aget-object v4, v2, v1

    .line 118
    .line 119
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 120
    .line 121
    .line 122
    const v4, 0x1000c000

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    aput-object v3, v2, v1

    .line 130
    .line 131
    iget-object v0, v0, Ltw;->b:Landroid/content/Context;

    .line 132
    .line 133
    const/4 v1, 0x0

    .line 134
    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->startActivities([Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 135
    .line 136
    .line 137
    :try_start_1
    invoke-virtual {p0}, Landroid/app/Activity;->finishAffinity()V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :catch_1
    invoke-virtual {p0}, Lcx;->finish()V

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 146
    .line 147
    const-string v0, "No intents added to TaskStackBuilder; cannot startActivities"

    .line 148
    .line 149
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p0

    .line 153
    :cond_5
    invoke-virtual {p0, v0}, Landroid/app/Activity;->navigateUpTo(Landroid/content/Intent;)Z

    .line 154
    .line 155
    .line 156
    :goto_2
    const/4 p0, 0x1

    .line 157
    return p0

    .line 158
    :cond_6
    return v1
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final getMenuInflater()Landroid/view/MenuInflater;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lds;

    .line 6
    .line 7
    iget-object v0, p0, Lds;->k:Landroid/view/MenuInflater;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lds;->B()V

    .line 12
    .line 13
    .line 14
    new-instance v0, Leo;

    .line 15
    .line 16
    iget-object v1, p0, Lds;->j:Lck;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lck;->a()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, p0, Lds;->h:Landroid/content/Context;

    .line 26
    .line 27
    :goto_0
    invoke-direct {v0, v1}, Leo;-><init>(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lds;->k:Landroid/view/MenuInflater;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lds;->k:Landroid/view/MenuInflater;

    .line 33
    .line 34
    return-object p0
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

.method public final h()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Ldc;->p(I)V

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

.method public final invalidateOptionsMenu()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ldc;->f()V

    .line 6
    .line 7
    .line 8
    return-void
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

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lah;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lds;

    .line 9
    .line 10
    iget-boolean p1, p0, Lds;->u:Z

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-boolean p1, p0, Lds;->r:Z

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lds;->b()Lck;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    check-cast p1, Lec;

    .line 25
    .line 26
    iget-object v0, p1, Lec;->a:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {v0}, La;->S(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lec;->k()V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object p1, p0, Lds;->h:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {}, Lhd;->d()Lhd;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, p1}, Lhd;->e(Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lds;->h:Landroid/content/Context;

    .line 44
    .line 45
    new-instance v0, Landroid/content/res/Configuration;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {v0, p1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, Lds;->C:Landroid/content/res/Configuration;

    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    invoke-virtual {p0, p1}, Lds;->N(Z)V

    .line 62
    .line 63
    .line 64
    return-void
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final onContentChanged()V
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

.method protected onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lah;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ldc;->g()V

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
.end method

.method public final onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lah;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcx;->bk()Lck;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p2}, Landroid/view/MenuItem;->getItemId()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const v0, 0x102002c

    .line 18
    .line 19
    .line 20
    if-ne p2, v0, :cond_1

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    check-cast p1, Lec;

    .line 25
    .line 26
    iget-object p1, p1, Lec;->p:Lmm;

    .line 27
    .line 28
    iget p1, p1, Lmm;->b:I

    .line 29
    .line 30
    and-int/lit8 p1, p1, 0x4

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcx;->g()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_1
    const/4 p0, 0x0

    .line 40
    return p0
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

.method protected final onPostCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lah;->onPostCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lds;

    .line 9
    .line 10
    invoke-virtual {p0}, Lds;->A()V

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

.method protected final onPostResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lah;->onPostResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lds;

    .line 9
    .line 10
    invoke-virtual {p0}, Lds;->b()Lck;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p0, v0}, Lck;->e(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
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

.method protected onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lah;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lds;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, v0}, Lds;->N(Z)V

    .line 12
    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method protected onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lah;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ldc;->h()V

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
.end method

.method protected final onTitleChanged(Ljava/lang/CharSequence;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lah;->onTitleChanged(Ljava/lang/CharSequence;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0, p1}, Ldc;->m(Ljava/lang/CharSequence;)V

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
.end method

.method public final openOptionsMenu()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcx;->bk()Lck;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/Window;->hasFeature(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0}, Lah;->openOptionsMenu()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final setContentView(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcx;->r()V

    .line 2
    invoke-virtual {p0}, Lcx;->f()Ldc;

    move-result-object p0

    invoke-virtual {p0, p1}, Ldc;->j(I)V

    return-void
.end method

.method public final setContentView(Landroid/view/View;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcx;->r()V

    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    move-result-object p0

    invoke-virtual {p0, p1}, Ldc;->k(Landroid/view/View;)V

    return-void
.end method

.method public final setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Lcx;->r()V

    .line 6
    invoke-virtual {p0}, Lcx;->f()Ldc;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Ldc;->l(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public final setTheme(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lah;->setTheme(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->f()Ldc;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lds;

    .line 9
    .line 10
    iput p1, p0, Lds;->D:I

    .line 11
    .line 12
    return-void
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
