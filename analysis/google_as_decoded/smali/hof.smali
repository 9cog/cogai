.class public final Lhof;
.super Lbjp;
.source "PG"

# interfaces
.implements Landroid/os/IInterface;


# instance fields
.field private final a:Lico;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-string v0, "com.google.android.gms.phenotype.internal.IPhenotypeCallbacks"

    invoke-direct {p0, v0}, Lbjp;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lico;)V
    .locals 1

    .line 1
    const-string v0, "com.google.android.gms.phenotype.internal.IPhenotypeCallbacks"

    invoke-direct {p0, v0}, Lbjp;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lhof;->a:Lico;

    return-void
.end method


# virtual methods
.method protected final x(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 2

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0

    .line 6
    :pswitch_0
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lhof;->a:Lico;

    .line 22
    .line 23
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p1, p2, p0}, Lgrx;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lico;)V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :pswitch_1
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 33
    .line 34
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 39
    .line 40
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lhof;->a:Lico;

    .line 44
    .line 45
    invoke-static {p1, p0}, Lgrx;->r(Lcom/google/android/gms/common/api/Status;Lico;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :pswitch_2
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 51
    .line 52
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 57
    .line 58
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, Lhof;->a:Lico;

    .line 62
    .line 63
    invoke-static {p1, p0}, Lgrx;->r(Lcom/google/android/gms/common/api/Status;Lico;)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :pswitch_3
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 69
    .line 70
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 75
    .line 76
    sget-object p3, Lhnu;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 77
    .line 78
    invoke-static {p2, p3}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    check-cast p3, Lhnu;

    .line 83
    .line 84
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, Lhof;->a:Lico;

    .line 88
    .line 89
    invoke-static {p1, p3, p0}, Lgrx;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lico;)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_0

    .line 93
    .line 94
    :pswitch_4
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 95
    .line 96
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 101
    .line 102
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 103
    .line 104
    .line 105
    iget-object p0, p0, Lhof;->a:Lico;

    .line 106
    .line 107
    invoke-static {p1, p0}, Lgrx;->r(Lcom/google/android/gms/common/api/Status;Lico;)V

    .line 108
    .line 109
    .line 110
    goto/16 :goto_0

    .line 111
    .line 112
    :pswitch_5
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 113
    .line 114
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 119
    .line 120
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 121
    .line 122
    .line 123
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 124
    .line 125
    .line 126
    const/4 p2, 0x0

    .line 127
    iget-object p0, p0, Lhof;->a:Lico;

    .line 128
    .line 129
    invoke-static {p1, p2, p0}, Lgrx;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lico;)V

    .line 130
    .line 131
    .line 132
    goto/16 :goto_0

    .line 133
    .line 134
    :pswitch_6
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 135
    .line 136
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 141
    .line 142
    sget-object p3, Lhnj;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 143
    .line 144
    invoke-static {p2, p3}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 145
    .line 146
    .line 147
    move-result-object p3

    .line 148
    check-cast p3, Lhnj;

    .line 149
    .line 150
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 151
    .line 152
    .line 153
    iget-object p0, p0, Lhof;->a:Lico;

    .line 154
    .line 155
    invoke-static {p1, p3, p0}, Lgrx;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lico;)V

    .line 156
    .line 157
    .line 158
    goto/16 :goto_0

    .line 159
    .line 160
    :pswitch_7
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 161
    .line 162
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 167
    .line 168
    sget-object p3, Lhnq;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 169
    .line 170
    invoke-static {p2, p3}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    check-cast p3, Lhnq;

    .line 175
    .line 176
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 177
    .line 178
    .line 179
    iget-object p0, p0, Lhof;->a:Lico;

    .line 180
    .line 181
    invoke-static {p1, p3, p0}, Lgrx;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lico;)V

    .line 182
    .line 183
    .line 184
    goto/16 :goto_0

    .line 185
    .line 186
    :pswitch_8
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 187
    .line 188
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 193
    .line 194
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 195
    .line 196
    .line 197
    iget-object p0, p0, Lhof;->a:Lico;

    .line 198
    .line 199
    invoke-static {p1, p0}, Lgrx;->r(Lcom/google/android/gms/common/api/Status;Lico;)V

    .line 200
    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :pswitch_9
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 205
    .line 206
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 211
    .line 212
    sget-object p3, Lhnl;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 213
    .line 214
    invoke-static {p2, p3}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 215
    .line 216
    .line 217
    move-result-object p3

    .line 218
    check-cast p3, Lhnl;

    .line 219
    .line 220
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 221
    .line 222
    .line 223
    iget-object p0, p0, Lhof;->a:Lico;

    .line 224
    .line 225
    invoke-static {p1, p3, p0}, Lgrx;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lico;)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_0

    .line 229
    .line 230
    :pswitch_a
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 231
    .line 232
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 237
    .line 238
    sget-object p3, Lhnn;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 239
    .line 240
    invoke-static {p2, p3}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 241
    .line 242
    .line 243
    move-result-object p3

    .line 244
    check-cast p3, Lhnn;

    .line 245
    .line 246
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 247
    .line 248
    .line 249
    iget-object p0, p0, Lhof;->a:Lico;

    .line 250
    .line 251
    invoke-static {p1, p3, p0}, Lgrx;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lico;)V

    .line 252
    .line 253
    .line 254
    goto :goto_0

    .line 255
    :pswitch_b
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 256
    .line 257
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 262
    .line 263
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 264
    .line 265
    .line 266
    iget-object p0, p0, Lhof;->a:Lico;

    .line 267
    .line 268
    invoke-static {p1, p0}, Lgrx;->r(Lcom/google/android/gms/common/api/Status;Lico;)V

    .line 269
    .line 270
    .line 271
    goto :goto_0

    .line 272
    :pswitch_c
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 273
    .line 274
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 279
    .line 280
    sget-object p3, Lhnj;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 281
    .line 282
    invoke-static {p2, p3}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 283
    .line 284
    .line 285
    move-result-object p3

    .line 286
    check-cast p3, Lhnj;

    .line 287
    .line 288
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 289
    .line 290
    .line 291
    iget-object p0, p0, Lhof;->a:Lico;

    .line 292
    .line 293
    invoke-static {p1, p3, p0}, Lgrx;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lico;)V

    .line 294
    .line 295
    .line 296
    goto :goto_0

    .line 297
    :pswitch_d
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 298
    .line 299
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 304
    .line 305
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 306
    .line 307
    .line 308
    iget-object p0, p0, Lhof;->a:Lico;

    .line 309
    .line 310
    invoke-static {p1, p0}, Lgrx;->r(Lcom/google/android/gms/common/api/Status;Lico;)V

    .line 311
    .line 312
    .line 313
    goto :goto_0

    .line 314
    :pswitch_e
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 315
    .line 316
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 321
    .line 322
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 323
    .line 324
    .line 325
    iget-object p0, p0, Lhof;->a:Lico;

    .line 326
    .line 327
    invoke-static {p1, p0}, Lgrx;->r(Lcom/google/android/gms/common/api/Status;Lico;)V

    .line 328
    .line 329
    .line 330
    goto :goto_0

    .line 331
    :pswitch_f
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 332
    .line 333
    invoke-static {p2, p1}, Lbjq;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 338
    .line 339
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 340
    .line 341
    .line 342
    iget-object p0, p0, Lhof;->a:Lico;

    .line 343
    .line 344
    invoke-static {p1, p0}, Lgrx;->r(Lcom/google/android/gms/common/api/Status;Lico;)V

    .line 345
    .line 346
    .line 347
    :goto_0
    const/4 p0, 0x1

    .line 348
    return p0

    .line 349
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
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
.end method
