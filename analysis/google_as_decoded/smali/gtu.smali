.class public final synthetic Lgtu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgtu;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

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
.method public final accept(Ljava/lang/Object;)V
    .locals 9

    .line 1
    iget v0, p0, Lgtu;->b:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity"

    .line 4
    .line 5
    const-string v2, "AutoTranslateSettingLanguageActivity.java"

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lgsf;

    .line 11
    .line 12
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

    .line 13
    .line 14
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v3, "onCancelDownloadLanguage"

    .line 19
    .line 20
    const/16 v4, 0x19a

    .line 21
    .line 22
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llpe;

    .line 27
    .line 28
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 29
    .line 30
    const-string v2, "onCancelDownloadLanguage %s"

    .line 31
    .line 32
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p1, Lgsf;->a:Ljava/lang/String;

    .line 36
    .line 37
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 38
    .line 39
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lgut;->a(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_0
    check-cast p1, Lgsf;

    .line 46
    .line 47
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

    .line 48
    .line 49
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v3, "onSetAsDefaultTargetLanguage"

    .line 54
    .line 55
    const/16 v4, 0x195

    .line 56
    .line 57
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Llpe;

    .line 62
    .line 63
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 64
    .line 65
    const-string v2, "onSetAsDefaultTargetLanguage %s"

    .line 66
    .line 67
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v4, p1, Lgsf;->a:Ljava/lang/String;

    .line 71
    .line 72
    iget-wide v6, p1, Lgsf;->c:J

    .line 73
    .line 74
    iget v8, p1, Lgsf;->g:I

    .line 75
    .line 76
    iget-object v3, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 77
    .line 78
    const/4 v5, 0x1

    .line 79
    invoke-virtual/range {v3 .. v8}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->r(Ljava/lang/String;IJI)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :pswitch_1
    check-cast p1, Lgsf;

    .line 84
    .line 85
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->f()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_2
    check-cast p1, Lgsf;

    .line 92
    .line 93
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->f()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :pswitch_3
    check-cast p1, Lgsf;

    .line 100
    .line 101
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

    .line 102
    .line 103
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    const-string v3, "onDownloadLanguage"

    .line 108
    .line 109
    const/16 v4, 0x1a4

    .line 110
    .line 111
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Llpe;

    .line 116
    .line 117
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 118
    .line 119
    const-string v2, "onDownloadLanguage %s"

    .line 120
    .line 121
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object v4, p1, Lgsf;->a:Ljava/lang/String;

    .line 125
    .line 126
    iget-wide v6, p1, Lgsf;->c:J

    .line 127
    .line 128
    iget v8, p1, Lgsf;->g:I

    .line 129
    .line 130
    iget-object v3, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 131
    .line 132
    const/4 v5, 0x2

    .line 133
    invoke-virtual/range {v3 .. v8}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->r(Ljava/lang/String;IJI)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :pswitch_4
    check-cast p1, Lgsf;

    .line 138
    .line 139
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->f()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :pswitch_5
    check-cast p1, Lgsf;

    .line 146
    .line 147
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->f()V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_6
    check-cast p1, Lgsf;

    .line 154
    .line 155
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->f()V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_7
    check-cast p1, Lgsf;

    .line 162
    .line 163
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->f()V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :pswitch_8
    check-cast p1, Lgsf;

    .line 170
    .line 171
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

    .line 172
    .line 173
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    const-string v3, "onDeleteLanguage"

    .line 178
    .line 179
    const/16 v4, 0x19f

    .line 180
    .line 181
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Llpe;

    .line 186
    .line 187
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 188
    .line 189
    const-string v2, "onDeleteLanguage %s"

    .line 190
    .line 191
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p1, Lgsf;->a:Ljava/lang/String;

    .line 195
    .line 196
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 197
    .line 198
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 199
    .line 200
    invoke-virtual {p0, p1}, Lgut;->l(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :pswitch_9
    check-cast p1, Lgsf;

    .line 205
    .line 206
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 207
    .line 208
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->u()V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :pswitch_a
    check-cast p1, Lgsf;

    .line 213
    .line 214
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

    .line 215
    .line 216
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    const-string v3, "onLanguageSelectedInPicker"

    .line 221
    .line 222
    const/16 v4, 0x190

    .line 223
    .line 224
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Llpe;

    .line 229
    .line 230
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 231
    .line 232
    const-string v2, "onLanguageSelectedInPicker %s"

    .line 233
    .line 234
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    iget-object p0, p0, Lgtu;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 238
    .line 239
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t(Lgsf;)V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 1

    .line 1
    iget v0, p0, Lgtu;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :pswitch_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :pswitch_1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_2
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_3
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :pswitch_4
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_5
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :pswitch_6
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :pswitch_7
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :pswitch_8
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :pswitch_9
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :pswitch_a
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 68
    .line 69
.end method
