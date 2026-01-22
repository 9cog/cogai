.class public final synthetic Lgtw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

.field public final synthetic b:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgtw;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lgtw;->b:Landroid/os/Bundle;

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


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget-object v0, p0, Lgtw;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 2
    .line 3
    const v1, 0x7f0d001c

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->setContentView(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getIntent()Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v3, "picker_launch_action"

    .line 15
    .line 16
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iput v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getIntent()Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "selected_language_name"

    .line 31
    .line 32
    const-string v4, ""

    .line 33
    .line 34
    invoke-virtual {v1, v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->x:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getIntent()Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v5, "picker_custom_title"

    .line 49
    .line 50
    invoke-virtual {v1, v5, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iput-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->y:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getIntent()Landroid/content/Intent;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v5, "source_language_name"

    .line 65
    .line 66
    invoke-virtual {v1, v5, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iput-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->z:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getIntent()Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const-string v6, "target_language_name"

    .line 81
    .line 82
    invoke-virtual {v1, v6, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iput-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->A:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getIntent()Landroid/content/Intent;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const-string v7, "preselected_for_download_language_name"

    .line 97
    .line 98
    invoke-virtual {v1, v7, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iput-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->B:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getActionBar()Landroid/app/ActionBar;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    const/4 v4, 0x1

    .line 109
    if-eqz v1, :cond_1

    .line 110
    .line 111
    invoke-virtual {v1, v4}, Landroid/app/ActionBar;->setDisplayHomeAsUpEnabled(Z)V

    .line 112
    .line 113
    .line 114
    iget-object v8, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->y:Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-nez v8, :cond_0

    .line 121
    .line 122
    iget-object v8, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->y:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v1, v8}, Landroid/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->y:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->setTitle(Ljava/lang/CharSequence;)V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_0
    iget v8, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 134
    .line 135
    const v9, 0x7f13015a

    .line 136
    .line 137
    .line 138
    packed-switch v8, :pswitch_data_0

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :pswitch_0
    const v9, 0x7f130273

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :pswitch_1
    const v9, 0x7f13027e

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :pswitch_2
    const v9, 0x7f13027d

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :pswitch_3
    const v9, 0x7f13027c

    .line 155
    .line 156
    .line 157
    goto :goto_0

    .line 158
    :pswitch_4
    const v9, 0x7f130132

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :pswitch_5
    const v9, 0x7f130131

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :pswitch_6
    const v9, 0x7f130023

    .line 167
    .line 168
    .line 169
    :goto_0
    :pswitch_7
    invoke-virtual {v1, v9}, Landroid/app/ActionBar;->setTitle(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v9}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->setTitle(I)V

    .line 173
    .line 174
    .line 175
    :cond_1
    :goto_1
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 176
    .line 177
    if-nez v1, :cond_2

    .line 178
    .line 179
    new-instance v1, Lacj;

    .line 180
    .line 181
    iget-object v8, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->q:Lacg;

    .line 182
    .line 183
    invoke-direct {v1, v0, v8}, Lacj;-><init>(Lack;Lacg;)V

    .line 184
    .line 185
    .line 186
    const-class v8, Lgut;

    .line 187
    .line 188
    invoke-virtual {v1, v8}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    check-cast v1, Lgut;

    .line 193
    .line 194
    iput-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 195
    .line 196
    :cond_2
    iget-object p0, p0, Lgtw;->b:Landroid/os/Bundle;

    .line 197
    .line 198
    sget-object v1, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

    .line 199
    .line 200
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    check-cast v1, Llpe;

    .line 205
    .line 206
    const-string v8, "buildUiElements"

    .line 207
    .line 208
    const/16 v9, 0x9b

    .line 209
    .line 210
    const-string v10, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity"

    .line 211
    .line 212
    const-string v11, "AutoTranslateSettingLanguageActivity.java"

    .line 213
    .line 214
    invoke-interface {v1, v10, v8, v9, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    check-cast v1, Llpe;

    .line 219
    .line 220
    iget-object v8, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 221
    .line 222
    const-string v9, "viewModel: %s"

    .line 223
    .line 224
    invoke-interface {v1, v9, v8}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    if-nez p0, :cond_a

    .line 228
    .line 229
    sget-object p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

    .line 230
    .line 231
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    check-cast p0, Llpe;

    .line 236
    .line 237
    const-string v1, "initLanguageFragment"

    .line 238
    .line 239
    const/16 v8, 0xa3

    .line 240
    .line 241
    invoke-interface {p0, v10, v1, v8, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    check-cast p0, Llpe;

    .line 246
    .line 247
    iget v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 248
    .line 249
    const-string v8, "initLanguageFragment, %d"

    .line 250
    .line 251
    invoke-interface {p0, v8, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 252
    .line 253
    .line 254
    iget p0, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 255
    .line 256
    if-eqz p0, :cond_8

    .line 257
    .line 258
    if-ne p0, v4, :cond_3

    .line 259
    .line 260
    goto :goto_4

    .line 261
    :cond_3
    const/4 v1, 0x3

    .line 262
    if-eq p0, v1, :cond_7

    .line 263
    .line 264
    const/4 v1, 0x2

    .line 265
    if-ne p0, v1, :cond_4

    .line 266
    .line 267
    goto :goto_3

    .line 268
    :cond_4
    const/4 v1, 0x4

    .line 269
    if-eq p0, v1, :cond_6

    .line 270
    .line 271
    const/4 v1, 0x5

    .line 272
    if-ne p0, v1, :cond_5

    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_5
    new-instance p0, Lgsr;

    .line 276
    .line 277
    invoke-direct {p0}, Lgsr;-><init>()V

    .line 278
    .line 279
    .line 280
    goto :goto_5

    .line 281
    :cond_6
    :goto_2
    new-instance p0, Lgsx;

    .line 282
    .line 283
    invoke-direct {p0}, Lgsx;-><init>()V

    .line 284
    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_7
    :goto_3
    new-instance p0, Lgtc;

    .line 288
    .line 289
    invoke-direct {p0}, Lgtc;-><init>()V

    .line 290
    .line 291
    .line 292
    goto :goto_5

    .line 293
    :cond_8
    :goto_4
    new-instance p0, Lgtn;

    .line 294
    .line 295
    invoke-direct {p0}, Lgtn;-><init>()V

    .line 296
    .line 297
    .line 298
    :goto_5
    new-instance v1, Landroid/os/Bundle;

    .line 299
    .line 300
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 301
    .line 302
    .line 303
    iget v4, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 304
    .line 305
    invoke-virtual {v1, v3, v4}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 306
    .line 307
    .line 308
    iget-object v3, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->x:Ljava/lang/String;

    .line 309
    .line 310
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->z:Ljava/lang/String;

    .line 314
    .line 315
    invoke-virtual {v1, v5, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->A:Ljava/lang/String;

    .line 319
    .line 320
    invoke-virtual {v1, v6, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->B:Ljava/lang/String;

    .line 324
    .line 325
    invoke-virtual {v1, v7, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {p0, v1}, Lac;->aa(Landroid/os/Bundle;)V

    .line 329
    .line 330
    .line 331
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->y:Ljava/lang/String;

    .line 332
    .line 333
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getActionBar()Landroid/app/ActionBar;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    if-eqz v2, :cond_9

    .line 338
    .line 339
    invoke-virtual {v2}, Landroid/app/ActionBar;->getTitle()Ljava/lang/CharSequence;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    :cond_9
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->bj()Lbd;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    new-instance v2, Ld;

    .line 352
    .line 353
    invoke-direct {v2, v0}, Ld;-><init>(Lbd;)V

    .line 354
    .line 355
    .line 356
    const v0, 0x7f0a016a

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2, v0, p0, v1}, Lbp;->s(ILac;Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2}, Lbp;->i()V

    .line 363
    .line 364
    .line 365
    :cond_a
    return-void

    .line 366
    nop

    .line 367
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
