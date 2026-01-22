.class public final Lnfh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lnfi;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnfi;

    .line 5
    .line 6
    invoke-direct {v0}, Lnfi;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lnfh;->b:Lnfi;

    .line 10
    .line 11
    iput-object p1, p0, Lnfh;->a:Ljin;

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


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lnfh;->b:Lnfi;

    .line 2
    .line 3
    new-instance v1, Lnfi;

    .line 4
    .line 5
    invoke-direct {v1}, Lnfi;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lnfh;->b:Lnfi;

    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Screenshot"

    .line 2
    .line 3
    return-object p0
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

.method public final c()[Ljava/lang/String;
    .locals 17

    .line 1
    const-string v15, "Screenshot__min_lens_screenshots_agsa_app_version"

    .line 2
    .line 3
    const-string v16, "Screenshot__screenshot_boarding_pass_tsa_precheck_url"

    .line 4
    .line 5
    const-string v0, "Screenshot__can_use_gms_core_to_save_boarding_pass"

    .line 6
    .line 7
    const-string v1, "Screenshot__can_use_gpay_to_save_boarding_pass"

    .line 8
    .line 9
    const-string v2, "Screenshot__enable_add_to_wallet_title"

    .line 10
    .line 11
    const-string v3, "Screenshot__enable_barhopper_late_loading"

    .line 12
    .line 13
    const-string v4, "Screenshot__enable_covid_card_action"

    .line 14
    .line 15
    const-string v5, "Screenshot__enable_covid_card_inflate_buffer"

    .line 16
    .line 17
    const-string v6, "Screenshot__enable_in_work_profile"

    .line 18
    .line 19
    const-string v7, "Screenshot__enable_jwt_private_key_early_loading"

    .line 20
    .line 21
    const-string v8, "Screenshot__enable_lens_screenshots_search_action"

    .line 22
    .line 23
    const-string v9, "Screenshot__enable_lens_screenshots_similar_styles_action"

    .line 24
    .line 25
    const-string v10, "Screenshot__enable_lens_screenshots_translate_action"

    .line 26
    .line 27
    const-string v11, "Screenshot__enable_quick_share_smart_action"

    .line 28
    .line 29
    const-string v12, "Screenshot__enable_screenshot_notification_smart_actions"

    .line 30
    .line 31
    const-string v13, "Screenshot__enable_walletable_resource_intent"

    .line 32
    .line 33
    const-string v14, "Screenshot__kill_switch_lens_screenshot"

    .line 34
    .line 35
    filled-new-array/range {v0 .. v16}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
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

.method public final bridge synthetic d()V
    .locals 5

    .line 1
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 2
    .line 3
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 4
    .line 5
    const-string v2, "Screenshot__can_use_gms_core_to_save_boarding_pass"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput-boolean v0, v1, Lnfi;->a:Z

    .line 13
    .line 14
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 15
    .line 16
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    const-string v4, "Screenshot__can_use_gpay_to_save_boarding_pass"

    .line 20
    .line 21
    invoke-interface {v0, v4, v2}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput-boolean v0, v1, Lnfi;->b:Z

    .line 26
    .line 27
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 28
    .line 29
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 30
    .line 31
    const-string v2, "Screenshot__enable_add_to_wallet_title"

    .line 32
    .line 33
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput-boolean v0, v1, Lnfi;->c:Z

    .line 38
    .line 39
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 40
    .line 41
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 42
    .line 43
    const-string v2, "Screenshot__enable_barhopper_late_loading"

    .line 44
    .line 45
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iput-boolean v0, v1, Lnfi;->d:Z

    .line 50
    .line 51
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 52
    .line 53
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 54
    .line 55
    const-string v2, "Screenshot__enable_covid_card_action"

    .line 56
    .line 57
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iput-boolean v0, v1, Lnfi;->e:Z

    .line 62
    .line 63
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 64
    .line 65
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 66
    .line 67
    const-string v2, "Screenshot__enable_covid_card_inflate_buffer"

    .line 68
    .line 69
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput-boolean v0, v1, Lnfi;->f:Z

    .line 74
    .line 75
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 76
    .line 77
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 78
    .line 79
    const-string v2, "Screenshot__enable_in_work_profile"

    .line 80
    .line 81
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iput-boolean v0, v1, Lnfi;->g:Z

    .line 86
    .line 87
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 88
    .line 89
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 90
    .line 91
    const-string v2, "Screenshot__enable_jwt_private_key_early_loading"

    .line 92
    .line 93
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    iput-boolean v0, v1, Lnfi;->h:Z

    .line 98
    .line 99
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 100
    .line 101
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 102
    .line 103
    const-string v2, "Screenshot__enable_lens_screenshots_search_action"

    .line 104
    .line 105
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iput-boolean v0, v1, Lnfi;->i:Z

    .line 110
    .line 111
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 112
    .line 113
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 114
    .line 115
    const-string v2, "Screenshot__enable_lens_screenshots_similar_styles_action"

    .line 116
    .line 117
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    iput-boolean v0, v1, Lnfi;->j:Z

    .line 122
    .line 123
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 124
    .line 125
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 126
    .line 127
    const-string v2, "Screenshot__enable_lens_screenshots_translate_action"

    .line 128
    .line 129
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    iput-boolean v0, v1, Lnfi;->k:Z

    .line 134
    .line 135
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 136
    .line 137
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 138
    .line 139
    const-string v2, "Screenshot__enable_quick_share_smart_action"

    .line 140
    .line 141
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    iput-boolean v0, v1, Lnfi;->l:Z

    .line 146
    .line 147
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 148
    .line 149
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 150
    .line 151
    const-string v2, "Screenshot__enable_screenshot_notification_smart_actions"

    .line 152
    .line 153
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    iput-boolean v0, v1, Lnfi;->m:Z

    .line 158
    .line 159
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 160
    .line 161
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 162
    .line 163
    const-string v2, "Screenshot__enable_walletable_resource_intent"

    .line 164
    .line 165
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    iput-boolean v0, v1, Lnfi;->n:Z

    .line 170
    .line 171
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 172
    .line 173
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 174
    .line 175
    const-string v2, "Screenshot__kill_switch_lens_screenshot"

    .line 176
    .line 177
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    iput-boolean v0, v1, Lnfi;->o:Z

    .line 182
    .line 183
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 184
    .line 185
    iget-object v1, p0, Lnfh;->b:Lnfi;

    .line 186
    .line 187
    const-wide/32 v2, 0x11f26891

    .line 188
    .line 189
    .line 190
    const-string v4, "Screenshot__min_lens_screenshots_agsa_app_version"

    .line 191
    .line 192
    invoke-interface {v0, v4, v2, v3}, Ljin;->d(Ljava/lang/String;J)J

    .line 193
    .line 194
    .line 195
    move-result-wide v2

    .line 196
    iput-wide v2, v1, Lnfi;->p:J

    .line 197
    .line 198
    iget-object v0, p0, Lnfh;->a:Ljin;

    .line 199
    .line 200
    iget-object p0, p0, Lnfh;->b:Lnfi;

    .line 201
    .line 202
    const-string v1, "Screenshot__screenshot_boarding_pass_tsa_precheck_url"

    .line 203
    .line 204
    const-string v2, ""

    .line 205
    .line 206
    invoke-interface {v0, v1, v2}, Ljin;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    iput-object v0, p0, Lnfi;->q:Ljava/lang/String;

    .line 211
    .line 212
    iget-object p0, p0, Lnfi;->q:Ljava/lang/String;

    .line 213
    .line 214
    return-void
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
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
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
