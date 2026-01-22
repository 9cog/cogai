.class public final synthetic Lhzx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Liac;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lhzx;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhzx;->a:Ljava/lang/Object;

    iput-object p2, p0, Lhzx;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Liac;Lmnz;I)V
    .locals 0

    .line 2
    iput p3, p0, Lhzx;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhzx;->b:Ljava/lang/Object;

    iput-object p2, p0, Lhzx;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 4

    .line 1
    iget v0, p0, Lhzx;->c:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ligi;

    .line 9
    .line 10
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Liac;

    .line 15
    .line 16
    check-cast v0, Ligi;

    .line 17
    .line 18
    const/16 v1, 0x442

    .line 19
    .line 20
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Liac;

    .line 28
    .line 29
    iget-object v1, v0, Liac;->a:Libf;

    .line 30
    .line 31
    check-cast p1, Ligi;

    .line 32
    .line 33
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Lhvj;

    .line 36
    .line 37
    invoke-virtual {v1, p0}, Libf;->a(Lhvj;)Lman;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0, p0}, Liac;->n(Lman;)Lman;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    new-instance v1, Lhzx;

    .line 46
    .line 47
    const/4 v2, 0x4

    .line 48
    invoke-direct {v1, v0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    iget-object p1, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 52
    .line 53
    invoke-static {p0, v1, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_1
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Liac;

    .line 61
    .line 62
    iget-object v1, v0, Liac;->a:Libf;

    .line 63
    .line 64
    check-cast p1, Ligi;

    .line 65
    .line 66
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, Lhvs;

    .line 69
    .line 70
    invoke-virtual {v1, p0}, Libf;->g(Lhvs;)Lman;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {v0, p0}, Liac;->n(Lman;)Lman;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    new-instance v1, Lhzx;

    .line 79
    .line 80
    invoke-direct {v1, v0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 81
    .line 82
    .line 83
    iget-object p1, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 84
    .line 85
    invoke-static {p0, v1, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :pswitch_2
    check-cast p1, Ligi;

    .line 91
    .line 92
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 93
    .line 94
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p0, Liac;

    .line 97
    .line 98
    check-cast v0, Ligi;

    .line 99
    .line 100
    const/16 v1, 0x441

    .line 101
    .line 102
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :pswitch_3
    iget-object v0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v0, Liac;

    .line 110
    .line 111
    iget-object v2, v0, Liac;->a:Libf;

    .line 112
    .line 113
    check-cast p1, Ligi;

    .line 114
    .line 115
    iget-object p0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 116
    .line 117
    invoke-virtual {v2, p0}, Libf;->j(Ljava/util/List;)Lman;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {v0, p0}, Liac;->n(Lman;)Lman;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    new-instance v2, Lhzx;

    .line 126
    .line 127
    invoke-direct {v2, v0, p1, v1}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 128
    .line 129
    .line 130
    iget-object p1, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 131
    .line 132
    invoke-static {p0, v2, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    return-object p0

    .line 137
    :pswitch_4
    iget-object v0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v0, Liac;

    .line 140
    .line 141
    iget-object v2, v0, Liac;->a:Libf;

    .line 142
    .line 143
    check-cast p1, Ligi;

    .line 144
    .line 145
    invoke-virtual {v2}, Libf;->d()Lman;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v0, v2}, Liac;->n(Lman;)Lman;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    iget-object p0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 154
    .line 155
    new-instance v3, Liaa;

    .line 156
    .line 157
    invoke-direct {v3, v0, p1, p0, v1}, Liaa;-><init>(Liac;Ligi;Ljava/util/Comparator;I)V

    .line 158
    .line 159
    .line 160
    iget-object p0, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 161
    .line 162
    invoke-static {v2, v3, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    return-object p0

    .line 167
    :pswitch_5
    check-cast p1, Ligi;

    .line 168
    .line 169
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 170
    .line 171
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast p0, Liac;

    .line 174
    .line 175
    check-cast v0, Ligi;

    .line 176
    .line 177
    const/16 v1, 0x44b

    .line 178
    .line 179
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    return-object p0

    .line 184
    :pswitch_6
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v0, Liac;

    .line 187
    .line 188
    iget-object v1, v0, Liac;->a:Libf;

    .line 189
    .line 190
    check-cast p1, Ligi;

    .line 191
    .line 192
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast p0, Lhvs;

    .line 195
    .line 196
    invoke-virtual {v1, p0}, Libf;->h(Lhvs;)Lman;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    invoke-virtual {v0, p0}, Liac;->n(Lman;)Lman;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    new-instance v1, Lhzx;

    .line 205
    .line 206
    const/16 v2, 0x11

    .line 207
    .line 208
    invoke-direct {v1, v0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 209
    .line 210
    .line 211
    iget-object p1, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 212
    .line 213
    invoke-static {p0, v1, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    return-object p0

    .line 218
    :pswitch_7
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v0, Liac;

    .line 221
    .line 222
    iget-object v1, v0, Liac;->a:Libf;

    .line 223
    .line 224
    check-cast p1, Ligi;

    .line 225
    .line 226
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast p0, Lhvs;

    .line 229
    .line 230
    invoke-virtual {v1, p0}, Libf;->i(Lhvs;)Lman;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {v0, p0}, Liac;->n(Lman;)Lman;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    new-instance v1, Lhzx;

    .line 239
    .line 240
    const/16 v2, 0xe

    .line 241
    .line 242
    invoke-direct {v1, v0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 243
    .line 244
    .line 245
    iget-object p1, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 246
    .line 247
    invoke-static {p0, v1, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    return-object p0

    .line 252
    :pswitch_8
    check-cast p1, Ligi;

    .line 253
    .line 254
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 255
    .line 256
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast p0, Liac;

    .line 259
    .line 260
    check-cast v0, Ligi;

    .line 261
    .line 262
    const/16 v1, 0x449

    .line 263
    .line 264
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    return-object p0

    .line 269
    :pswitch_9
    check-cast p1, Ligi;

    .line 270
    .line 271
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 272
    .line 273
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast p0, Liac;

    .line 276
    .line 277
    check-cast v0, Ligi;

    .line 278
    .line 279
    const/16 v1, 0x440

    .line 280
    .line 281
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    return-object p0

    .line 286
    :pswitch_a
    check-cast p1, Ligi;

    .line 287
    .line 288
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 289
    .line 290
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast p0, Liac;

    .line 293
    .line 294
    check-cast v0, Ligi;

    .line 295
    .line 296
    const/16 v1, 0x447

    .line 297
    .line 298
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    return-object p0

    .line 303
    :pswitch_b
    iget-object v0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 304
    .line 305
    check-cast v0, Liac;

    .line 306
    .line 307
    iget-object v1, v0, Liac;->a:Libf;

    .line 308
    .line 309
    check-cast p1, Ligi;

    .line 310
    .line 311
    iget-object p0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 312
    .line 313
    invoke-virtual {v1, p0}, Libf;->m(Ljava/util/List;)Lman;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    invoke-virtual {v0, p0}, Liac;->n(Lman;)Lman;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    new-instance v1, Lhzx;

    .line 322
    .line 323
    const/16 v2, 0x8

    .line 324
    .line 325
    invoke-direct {v1, v0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 326
    .line 327
    .line 328
    iget-object p1, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 329
    .line 330
    invoke-static {p0, v1, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    return-object p0

    .line 335
    :pswitch_c
    check-cast p1, Ligi;

    .line 336
    .line 337
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 338
    .line 339
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast p0, Liac;

    .line 342
    .line 343
    check-cast v0, Ligi;

    .line 344
    .line 345
    const/16 v1, 0x448

    .line 346
    .line 347
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 348
    .line 349
    .line 350
    move-result-object p0

    .line 351
    return-object p0

    .line 352
    :pswitch_d
    check-cast p1, Ligi;

    .line 353
    .line 354
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 355
    .line 356
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast p0, Liac;

    .line 359
    .line 360
    check-cast v0, Ligi;

    .line 361
    .line 362
    const/16 v1, 0x44a

    .line 363
    .line 364
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    return-object p0

    .line 369
    :pswitch_e
    check-cast p1, Ligi;

    .line 370
    .line 371
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 372
    .line 373
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 374
    .line 375
    check-cast p0, Liac;

    .line 376
    .line 377
    check-cast v0, Ligi;

    .line 378
    .line 379
    const/16 v1, 0x446

    .line 380
    .line 381
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 382
    .line 383
    .line 384
    move-result-object p0

    .line 385
    return-object p0

    .line 386
    :pswitch_f
    check-cast p1, Ligi;

    .line 387
    .line 388
    iget-object v0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 389
    .line 390
    iget-object p0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 391
    .line 392
    check-cast p0, Liac;

    .line 393
    .line 394
    check-cast v0, Ligi;

    .line 395
    .line 396
    const/16 v1, 0x43f

    .line 397
    .line 398
    invoke-virtual {p0, v0, p1, v1}, Liac;->o(Ligi;Ligi;I)Lman;

    .line 399
    .line 400
    .line 401
    move-result-object p0

    .line 402
    return-object p0

    .line 403
    :pswitch_10
    iget-object v0, p0, Lhzx;->a:Ljava/lang/Object;

    .line 404
    .line 405
    check-cast v0, Liac;

    .line 406
    .line 407
    iget-object v1, v0, Liac;->a:Libf;

    .line 408
    .line 409
    check-cast p1, Ligi;

    .line 410
    .line 411
    invoke-virtual {v1}, Libf;->c()Lman;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    invoke-virtual {v0, v1}, Liac;->n(Lman;)Lman;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    iget-object p0, p0, Lhzx;->b:Ljava/lang/Object;

    .line 420
    .line 421
    new-instance v3, Liaa;

    .line 422
    .line 423
    invoke-direct {v3, v0, p1, p0, v2}, Liaa;-><init>(Liac;Ligi;Ljava/util/Comparator;I)V

    .line 424
    .line 425
    .line 426
    iget-object p0, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 427
    .line 428
    invoke-static {v1, v3, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 429
    .line 430
    .line 431
    move-result-object p0

    .line 432
    return-object p0

    .line 433
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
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
