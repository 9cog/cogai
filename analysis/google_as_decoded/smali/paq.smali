.class public final Lpaq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public a:Lorg/tensorflow/lite/NativeInterpreterWrapper;


# direct methods
.method public constructor <init>(Ljava/nio/ByteBuffer;Lpap;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;-><init>(Ljava/nio/ByteBuffer;Lpap;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lpaq;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 10
    .line 11
    invoke-virtual {p0}, Lpaq;->a()V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lpaq;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 15
    .line 16
    iget-wide p0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    .line 17
    .line 18
    invoke-static {p0, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->getSignatureKeys(J)[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    return-void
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
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, Lpaq;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "Internal error: The Interpreter has already been closed."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 11

    .line 1
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v0, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lpaq;->a()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lpaq;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 22
    .line 23
    const-wide/16 v2, -0x1

    .line 24
    .line 25
    iput-wide v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->inferenceDurationNanoseconds:J

    .line 26
    .line 27
    invoke-virtual {p0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->a()Lorg/tensorflow/lite/TensorImpl;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    aget-object v2, p1, v1

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    :goto_0
    move-object v9, v3

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    instance-of v4, v2, Ljava/nio/Buffer;

    .line 39
    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p2, v2}, Lorg/tensorflow/lite/TensorImpl;->i(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, v2}, Lorg/tensorflow/lite/TensorImpl;->j(Ljava/lang/Object;)[I

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget-object p2, p2, Lorg/tensorflow/lite/TensorImpl;->b:[I

    .line 51
    .line 52
    invoke-static {p2, v2}, Ljava/util/Arrays;->equals([I[I)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    move-object v9, v2

    .line 60
    :goto_1
    if-eqz v9, :cond_3

    .line 61
    .line 62
    iget-wide v4, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    .line 63
    .line 64
    iget-wide v6, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->a:J

    .line 65
    .line 66
    const/4 v8, 0x0

    .line 67
    const/4 v10, 0x0

    .line 68
    invoke-static/range {v4 .. v10}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->resizeInput(JJI[IZ)Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-eqz p2, :cond_3

    .line 73
    .line 74
    iput-boolean v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->e:Z

    .line 75
    .line 76
    iget-object p2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:[Lorg/tensorflow/lite/TensorImpl;

    .line 77
    .line 78
    aget-object p2, p2, v1

    .line 79
    .line 80
    if-eqz p2, :cond_3

    .line 81
    .line 82
    invoke-virtual {p2}, Lorg/tensorflow/lite/TensorImpl;->h()V

    .line 83
    .line 84
    .line 85
    :cond_3
    iget-boolean p2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->e:Z

    .line 86
    .line 87
    if-eqz p2, :cond_4

    .line 88
    .line 89
    move p2, v1

    .line 90
    goto :goto_3

    .line 91
    :cond_4
    const/4 p2, 0x1

    .line 92
    iput-boolean p2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->e:Z

    .line 93
    .line 94
    iget-wide v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    .line 95
    .line 96
    iget-wide v4, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->a:J

    .line 97
    .line 98
    invoke-static {v2, v3, v4, v5}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->allocateTensors(JJ)J

    .line 99
    .line 100
    .line 101
    iget-object v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d:[Lorg/tensorflow/lite/TensorImpl;

    .line 102
    .line 103
    array-length v3, v2

    .line 104
    move v4, v1

    .line 105
    :goto_2
    if-ge v4, v3, :cond_6

    .line 106
    .line 107
    aget-object v5, v2, v4

    .line 108
    .line 109
    if-eqz v5, :cond_5

    .line 110
    .line 111
    invoke-virtual {v5}, Lorg/tensorflow/lite/TensorImpl;->h()V

    .line 112
    .line 113
    .line 114
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_6
    :goto_3
    invoke-virtual {p0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->a()Lorg/tensorflow/lite/TensorImpl;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    aget-object p1, p1, v1

    .line 122
    .line 123
    if-nez p1, :cond_8

    .line 124
    .line 125
    iget-wide v2, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 126
    .line 127
    invoke-static {v2, v3}, Lorg/tensorflow/lite/TensorImpl;->hasDelegateBufferHandle(J)Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_7

    .line 132
    .line 133
    goto/16 :goto_5

    .line 134
    .line 135
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 136
    .line 137
    const-string p1, "Null inputs are allowed only if the Tensor is bound to a buffer handle."

    .line 138
    .line 139
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p0

    .line 143
    :cond_8
    invoke-virtual {v2, p1}, Lorg/tensorflow/lite/TensorImpl;->i(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    instance-of v3, p1, Ljava/nio/Buffer;

    .line 147
    .line 148
    if-eqz v3, :cond_15

    .line 149
    .line 150
    move-object v3, p1

    .line 151
    check-cast v3, Ljava/nio/Buffer;

    .line 152
    .line 153
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->b()I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    instance-of p1, p1, Ljava/nio/ByteBuffer;

    .line 158
    .line 159
    if-eqz p1, :cond_9

    .line 160
    .line 161
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    goto :goto_4

    .line 166
    :cond_9
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    iget v5, v2, Lorg/tensorflow/lite/TensorImpl;->c:I

    .line 171
    .line 172
    invoke-static {v5}, Lobr;->bl(I)I

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    mul-int/2addr p1, v5

    .line 177
    :goto_4
    if-ne v4, p1, :cond_14

    .line 178
    .line 179
    instance-of p1, v3, Ljava/nio/ByteBuffer;

    .line 180
    .line 181
    if-eqz p1, :cond_b

    .line 182
    .line 183
    move-object p1, v3

    .line 184
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->isDirect()Z

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    if-eqz v4, :cond_a

    .line 191
    .line 192
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    if-ne v4, v5, :cond_a

    .line 201
    .line 202
    iget-wide v4, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 203
    .line 204
    invoke-static {v4, v5, v3}, Lorg/tensorflow/lite/TensorImpl;->writeDirectBuffer(JLjava/nio/Buffer;)V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_5

    .line 208
    .line 209
    :cond_a
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    invoke-virtual {v2, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 214
    .line 215
    .line 216
    goto/16 :goto_5

    .line 217
    .line 218
    :cond_b
    instance-of p1, v3, Ljava/nio/LongBuffer;

    .line 219
    .line 220
    if-eqz p1, :cond_d

    .line 221
    .line 222
    move-object p1, v3

    .line 223
    check-cast p1, Ljava/nio/LongBuffer;

    .line 224
    .line 225
    invoke-virtual {p1}, Ljava/nio/LongBuffer;->isDirect()Z

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    if-eqz v4, :cond_c

    .line 230
    .line 231
    invoke-virtual {p1}, Ljava/nio/LongBuffer;->order()Ljava/nio/ByteOrder;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    if-ne v4, v5, :cond_c

    .line 240
    .line 241
    iget-wide v4, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 242
    .line 243
    invoke-static {v4, v5, v3}, Lorg/tensorflow/lite/TensorImpl;->writeDirectBuffer(JLjava/nio/Buffer;)V

    .line 244
    .line 245
    .line 246
    goto/16 :goto_5

    .line 247
    .line 248
    :cond_c
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asLongBuffer()Ljava/nio/LongBuffer;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-virtual {v2, p1}, Ljava/nio/LongBuffer;->put(Ljava/nio/LongBuffer;)Ljava/nio/LongBuffer;

    .line 257
    .line 258
    .line 259
    goto/16 :goto_5

    .line 260
    .line 261
    :cond_d
    instance-of p1, v3, Ljava/nio/FloatBuffer;

    .line 262
    .line 263
    if-eqz p1, :cond_f

    .line 264
    .line 265
    move-object p1, v3

    .line 266
    check-cast p1, Ljava/nio/FloatBuffer;

    .line 267
    .line 268
    invoke-virtual {p1}, Ljava/nio/FloatBuffer;->isDirect()Z

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    if-eqz v4, :cond_e

    .line 273
    .line 274
    invoke-virtual {p1}, Ljava/nio/FloatBuffer;->order()Ljava/nio/ByteOrder;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 279
    .line 280
    .line 281
    move-result-object v5

    .line 282
    if-ne v4, v5, :cond_e

    .line 283
    .line 284
    iget-wide v4, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 285
    .line 286
    invoke-static {v4, v5, v3}, Lorg/tensorflow/lite/TensorImpl;->writeDirectBuffer(JLjava/nio/Buffer;)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_5

    .line 290
    .line 291
    :cond_e
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-virtual {v2, p1}, Ljava/nio/FloatBuffer;->put(Ljava/nio/FloatBuffer;)Ljava/nio/FloatBuffer;

    .line 300
    .line 301
    .line 302
    goto/16 :goto_5

    .line 303
    .line 304
    :cond_f
    instance-of p1, v3, Ljava/nio/IntBuffer;

    .line 305
    .line 306
    if-eqz p1, :cond_11

    .line 307
    .line 308
    move-object p1, v3

    .line 309
    check-cast p1, Ljava/nio/IntBuffer;

    .line 310
    .line 311
    invoke-virtual {p1}, Ljava/nio/IntBuffer;->isDirect()Z

    .line 312
    .line 313
    .line 314
    move-result v4

    .line 315
    if-eqz v4, :cond_10

    .line 316
    .line 317
    invoke-virtual {p1}, Ljava/nio/IntBuffer;->order()Ljava/nio/ByteOrder;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    if-ne v4, v5, :cond_10

    .line 326
    .line 327
    iget-wide v4, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 328
    .line 329
    invoke-static {v4, v5, v3}, Lorg/tensorflow/lite/TensorImpl;->writeDirectBuffer(JLjava/nio/Buffer;)V

    .line 330
    .line 331
    .line 332
    goto/16 :goto_5

    .line 333
    .line 334
    :cond_10
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    invoke-virtual {v2, p1}, Ljava/nio/IntBuffer;->put(Ljava/nio/IntBuffer;)Ljava/nio/IntBuffer;

    .line 343
    .line 344
    .line 345
    goto/16 :goto_5

    .line 346
    .line 347
    :cond_11
    instance-of p1, v3, Ljava/nio/ShortBuffer;

    .line 348
    .line 349
    if-eqz p1, :cond_13

    .line 350
    .line 351
    move-object p1, v3

    .line 352
    check-cast p1, Ljava/nio/ShortBuffer;

    .line 353
    .line 354
    invoke-virtual {p1}, Ljava/nio/ShortBuffer;->isDirect()Z

    .line 355
    .line 356
    .line 357
    move-result v4

    .line 358
    if-eqz v4, :cond_12

    .line 359
    .line 360
    invoke-virtual {p1}, Ljava/nio/ShortBuffer;->order()Ljava/nio/ByteOrder;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 365
    .line 366
    .line 367
    move-result-object v5

    .line 368
    if-ne v4, v5, :cond_12

    .line 369
    .line 370
    iget-wide v4, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 371
    .line 372
    invoke-static {v4, v5, v3}, Lorg/tensorflow/lite/TensorImpl;->writeDirectBuffer(JLjava/nio/Buffer;)V

    .line 373
    .line 374
    .line 375
    goto :goto_5

    .line 376
    :cond_12
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asShortBuffer()Ljava/nio/ShortBuffer;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    invoke-virtual {v2, p1}, Ljava/nio/ShortBuffer;->put(Ljava/nio/ShortBuffer;)Ljava/nio/ShortBuffer;

    .line 385
    .line 386
    .line 387
    goto :goto_5

    .line 388
    :cond_13
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 389
    .line 390
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    const-string p2, "Unexpected input buffer type: "

    .line 395
    .line 396
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object p1

    .line 400
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    throw p0

    .line 404
    :cond_14
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 405
    .line 406
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->c()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object p2

    .line 410
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 415
    .line 416
    .line 417
    move-result-object p1

    .line 418
    filled-new-array {p2, v0, p1}, [Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object p1

    .line 422
    const-string p2, "Cannot copy to a TensorFlowLite tensor (%s) with %d bytes from a Java Buffer with %d bytes."

    .line 423
    .line 424
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object p1

    .line 428
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    throw p0

    .line 432
    :cond_15
    invoke-virtual {v2, p1}, Lorg/tensorflow/lite/TensorImpl;->j(Ljava/lang/Object;)[I

    .line 433
    .line 434
    .line 435
    move-result-object v3

    .line 436
    iget-object v4, v2, Lorg/tensorflow/lite/TensorImpl;->b:[I

    .line 437
    .line 438
    invoke-static {v3, v4}, Ljava/util/Arrays;->equals([I[I)Z

    .line 439
    .line 440
    .line 441
    move-result v4

    .line 442
    if-eqz v4, :cond_29

    .line 443
    .line 444
    iget v3, v2, Lorg/tensorflow/lite/TensorImpl;->c:I

    .line 445
    .line 446
    const/4 v4, 0x5

    .line 447
    if-ne v3, v4, :cond_16

    .line 448
    .line 449
    iget-object v3, v2, Lorg/tensorflow/lite/TensorImpl;->b:[I

    .line 450
    .line 451
    array-length v3, v3

    .line 452
    if-nez v3, :cond_16

    .line 453
    .line 454
    iget-wide v2, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 455
    .line 456
    invoke-static {v2, v3, p1}, Lorg/tensorflow/lite/TensorImpl;->writeScalar(JLjava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    goto :goto_5

    .line 460
    :cond_16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 461
    .line 462
    .line 463
    move-result-object v3

    .line 464
    invoke-virtual {v3}, Ljava/lang/Class;->isArray()Z

    .line 465
    .line 466
    .line 467
    move-result v3

    .line 468
    if-eqz v3, :cond_17

    .line 469
    .line 470
    iget-wide v2, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 471
    .line 472
    invoke-static {v2, v3, p1}, Lorg/tensorflow/lite/TensorImpl;->writeMultiDimensionalArray(JLjava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    goto :goto_5

    .line 476
    :cond_17
    iget-wide v2, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 477
    .line 478
    invoke-static {v2, v3, p1}, Lorg/tensorflow/lite/TensorImpl;->writeScalar(JLjava/lang/Object;)V

    .line 479
    .line 480
    .line 481
    :goto_5
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 482
    .line 483
    .line 484
    move-result-wide v2

    .line 485
    iget-wide v4, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    .line 486
    .line 487
    iget-wide v6, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->a:J

    .line 488
    .line 489
    invoke-static {v4, v5, v6, v7}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->run(JJ)V

    .line 490
    .line 491
    .line 492
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 493
    .line 494
    .line 495
    move-result-wide v4

    .line 496
    sub-long/2addr v4, v2

    .line 497
    if-eqz p2, :cond_19

    .line 498
    .line 499
    iget-object p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d:[Lorg/tensorflow/lite/TensorImpl;

    .line 500
    .line 501
    array-length p2, p1

    .line 502
    :goto_6
    if-ge v1, p2, :cond_19

    .line 503
    .line 504
    aget-object v2, p1, v1

    .line 505
    .line 506
    if-eqz v2, :cond_18

    .line 507
    .line 508
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->h()V

    .line 509
    .line 510
    .line 511
    :cond_18
    add-int/lit8 v1, v1, 0x1

    .line 512
    .line 513
    goto :goto_6

    .line 514
    :cond_19
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 515
    .line 516
    .line 517
    move-result-object p1

    .line 518
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 519
    .line 520
    .line 521
    move-result-object p1

    .line 522
    :cond_1a
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 523
    .line 524
    .line 525
    move-result p2

    .line 526
    if-eqz p2, :cond_28

    .line 527
    .line 528
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object p2

    .line 532
    check-cast p2, Ljava/util/Map$Entry;

    .line 533
    .line 534
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    if-eqz v0, :cond_1a

    .line 539
    .line 540
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    check-cast v0, Ljava/lang/Integer;

    .line 545
    .line 546
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 547
    .line 548
    .line 549
    move-result v0

    .line 550
    if-ltz v0, :cond_27

    .line 551
    .line 552
    iget-object v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d:[Lorg/tensorflow/lite/TensorImpl;

    .line 553
    .line 554
    array-length v2, v1

    .line 555
    if-ge v0, v2, :cond_27

    .line 556
    .line 557
    aget-object v2, v1, v0

    .line 558
    .line 559
    if-nez v2, :cond_1b

    .line 560
    .line 561
    iget-wide v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    .line 562
    .line 563
    invoke-static {v2, v3, v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->getOutputTensorIndex(JI)I

    .line 564
    .line 565
    .line 566
    move-result v6

    .line 567
    invoke-static {v2, v3, v6}, Lorg/tensorflow/lite/TensorImpl;->e(JI)Lorg/tensorflow/lite/TensorImpl;

    .line 568
    .line 569
    .line 570
    move-result-object v2

    .line 571
    aput-object v2, v1, v0

    .line 572
    .line 573
    :cond_1b
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object p2

    .line 577
    if-nez p2, :cond_1d

    .line 578
    .line 579
    iget-wide v0, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 580
    .line 581
    invoke-static {v0, v1}, Lorg/tensorflow/lite/TensorImpl;->hasDelegateBufferHandle(J)Z

    .line 582
    .line 583
    .line 584
    move-result p2

    .line 585
    if-eqz p2, :cond_1c

    .line 586
    .line 587
    goto :goto_7

    .line 588
    :cond_1c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 589
    .line 590
    const-string p1, "Null outputs are allowed only if the Tensor is bound to a buffer handle."

    .line 591
    .line 592
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 593
    .line 594
    .line 595
    throw p0

    .line 596
    :cond_1d
    invoke-virtual {v2, p2}, Lorg/tensorflow/lite/TensorImpl;->i(Ljava/lang/Object;)V

    .line 597
    .line 598
    .line 599
    instance-of v0, p2, Ljava/nio/Buffer;

    .line 600
    .line 601
    if-eqz v0, :cond_25

    .line 602
    .line 603
    move-object v0, p2

    .line 604
    check-cast v0, Ljava/nio/Buffer;

    .line 605
    .line 606
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->b()I

    .line 607
    .line 608
    .line 609
    move-result v1

    .line 610
    instance-of p2, p2, Ljava/nio/ByteBuffer;

    .line 611
    .line 612
    if-eqz p2, :cond_1e

    .line 613
    .line 614
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 615
    .line 616
    .line 617
    move-result p2

    .line 618
    goto :goto_8

    .line 619
    :cond_1e
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 620
    .line 621
    .line 622
    move-result p2

    .line 623
    iget v3, v2, Lorg/tensorflow/lite/TensorImpl;->c:I

    .line 624
    .line 625
    invoke-static {v3}, Lobr;->bl(I)I

    .line 626
    .line 627
    .line 628
    move-result v3

    .line 629
    mul-int/2addr p2, v3

    .line 630
    :goto_8
    if-gt v1, p2, :cond_24

    .line 631
    .line 632
    instance-of p2, v0, Ljava/nio/ByteBuffer;

    .line 633
    .line 634
    if-eqz p2, :cond_1f

    .line 635
    .line 636
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 637
    .line 638
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 639
    .line 640
    .line 641
    move-result-object p2

    .line 642
    invoke-virtual {v0, p2}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 643
    .line 644
    .line 645
    goto :goto_7

    .line 646
    :cond_1f
    instance-of p2, v0, Ljava/nio/FloatBuffer;

    .line 647
    .line 648
    if-eqz p2, :cond_20

    .line 649
    .line 650
    check-cast v0, Ljava/nio/FloatBuffer;

    .line 651
    .line 652
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 653
    .line 654
    .line 655
    move-result-object p2

    .line 656
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 657
    .line 658
    .line 659
    move-result-object p2

    .line 660
    invoke-virtual {v0, p2}, Ljava/nio/FloatBuffer;->put(Ljava/nio/FloatBuffer;)Ljava/nio/FloatBuffer;

    .line 661
    .line 662
    .line 663
    goto/16 :goto_7

    .line 664
    .line 665
    :cond_20
    instance-of p2, v0, Ljava/nio/LongBuffer;

    .line 666
    .line 667
    if-eqz p2, :cond_21

    .line 668
    .line 669
    check-cast v0, Ljava/nio/LongBuffer;

    .line 670
    .line 671
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 672
    .line 673
    .line 674
    move-result-object p2

    .line 675
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->asLongBuffer()Ljava/nio/LongBuffer;

    .line 676
    .line 677
    .line 678
    move-result-object p2

    .line 679
    invoke-virtual {v0, p2}, Ljava/nio/LongBuffer;->put(Ljava/nio/LongBuffer;)Ljava/nio/LongBuffer;

    .line 680
    .line 681
    .line 682
    goto/16 :goto_7

    .line 683
    .line 684
    :cond_21
    instance-of p2, v0, Ljava/nio/IntBuffer;

    .line 685
    .line 686
    if-eqz p2, :cond_22

    .line 687
    .line 688
    check-cast v0, Ljava/nio/IntBuffer;

    .line 689
    .line 690
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 691
    .line 692
    .line 693
    move-result-object p2

    .line 694
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    .line 695
    .line 696
    .line 697
    move-result-object p2

    .line 698
    invoke-virtual {v0, p2}, Ljava/nio/IntBuffer;->put(Ljava/nio/IntBuffer;)Ljava/nio/IntBuffer;

    .line 699
    .line 700
    .line 701
    goto/16 :goto_7

    .line 702
    .line 703
    :cond_22
    instance-of p2, v0, Ljava/nio/ShortBuffer;

    .line 704
    .line 705
    if-eqz p2, :cond_23

    .line 706
    .line 707
    check-cast v0, Ljava/nio/ShortBuffer;

    .line 708
    .line 709
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->d()Ljava/nio/ByteBuffer;

    .line 710
    .line 711
    .line 712
    move-result-object p2

    .line 713
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->asShortBuffer()Ljava/nio/ShortBuffer;

    .line 714
    .line 715
    .line 716
    move-result-object p2

    .line 717
    invoke-virtual {v0, p2}, Ljava/nio/ShortBuffer;->put(Ljava/nio/ShortBuffer;)Ljava/nio/ShortBuffer;

    .line 718
    .line 719
    .line 720
    goto/16 :goto_7

    .line 721
    .line 722
    :cond_23
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 723
    .line 724
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object p1

    .line 728
    const-string p2, "Unexpected output buffer type: "

    .line 729
    .line 730
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object p1

    .line 734
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 735
    .line 736
    .line 737
    throw p0

    .line 738
    :cond_24
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 739
    .line 740
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->c()Ljava/lang/String;

    .line 741
    .line 742
    .line 743
    move-result-object p1

    .line 744
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 745
    .line 746
    .line 747
    move-result-object v0

    .line 748
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 749
    .line 750
    .line 751
    move-result-object p2

    .line 752
    filled-new-array {p1, v0, p2}, [Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    move-result-object p1

    .line 756
    const-string p2, "Cannot copy from a TensorFlowLite tensor (%s) with %d bytes to a Java Buffer with %d bytes."

    .line 757
    .line 758
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object p1

    .line 762
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 763
    .line 764
    .line 765
    throw p0

    .line 766
    :cond_25
    invoke-virtual {v2, p2}, Lorg/tensorflow/lite/TensorImpl;->j(Ljava/lang/Object;)[I

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    iget-object v1, v2, Lorg/tensorflow/lite/TensorImpl;->b:[I

    .line 771
    .line 772
    invoke-static {v0, v1}, Ljava/util/Arrays;->equals([I[I)Z

    .line 773
    .line 774
    .line 775
    move-result v1

    .line 776
    if-eqz v1, :cond_26

    .line 777
    .line 778
    iget-wide v0, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 779
    .line 780
    invoke-static {v0, v1, p2}, Lorg/tensorflow/lite/TensorImpl;->readMultiDimensionalArray(JLjava/lang/Object;)V

    .line 781
    .line 782
    .line 783
    goto/16 :goto_7

    .line 784
    .line 785
    :cond_26
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 786
    .line 787
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->c()Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    move-result-object p1

    .line 791
    iget-object p2, v2, Lorg/tensorflow/lite/TensorImpl;->b:[I

    .line 792
    .line 793
    invoke-static {p2}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 794
    .line 795
    .line 796
    move-result-object p2

    .line 797
    invoke-static {v0}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 798
    .line 799
    .line 800
    move-result-object v0

    .line 801
    filled-new-array {p1, p2, v0}, [Ljava/lang/Object;

    .line 802
    .line 803
    .line 804
    move-result-object p1

    .line 805
    const-string p2, "Cannot copy from a TensorFlowLite tensor (%s) with shape %s to a Java object with shape %s."

    .line 806
    .line 807
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 808
    .line 809
    .line 810
    move-result-object p1

    .line 811
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 812
    .line 813
    .line 814
    throw p0

    .line 815
    :cond_27
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 816
    .line 817
    const-string p1, "Invalid output Tensor index: "

    .line 818
    .line 819
    invoke-static {v0, p1}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    move-result-object p1

    .line 823
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    throw p0

    .line 827
    :cond_28
    iput-wide v4, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->inferenceDurationNanoseconds:J

    .line 828
    .line 829
    return-void

    .line 830
    :cond_29
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 831
    .line 832
    invoke-virtual {v2}, Lorg/tensorflow/lite/TensorImpl;->c()Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object p1

    .line 836
    iget-object p2, v2, Lorg/tensorflow/lite/TensorImpl;->b:[I

    .line 837
    .line 838
    invoke-static {p2}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object p2

    .line 842
    invoke-static {v3}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v0

    .line 846
    filled-new-array {p1, p2, v0}, [Ljava/lang/Object;

    .line 847
    .line 848
    .line 849
    move-result-object p1

    .line 850
    const-string p2, "Cannot copy to a TensorFlowLite tensor (%s) with shape %s from a Java object with shape %s."

    .line 851
    .line 852
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 853
    .line 854
    .line 855
    move-result-object p1

    .line 856
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    throw p0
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

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lpaq;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->close()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lpaq;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 10
    .line 11
    :cond_0
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method protected final finalize()V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lpaq;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 10
    .line 11
    .line 12
    throw v0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
