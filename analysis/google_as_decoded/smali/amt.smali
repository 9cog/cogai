.class public final Lamt;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:Ljava/lang/String;


# instance fields
.field private final b:Lpac;

.field private final c:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Logx;->a:I

    .line 2
    .line 3
    new-instance v0, Logj;

    .line 4
    .line 5
    const-class v1, Lamt;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Lohn;->c()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lamt;->a:Ljava/lang/String;

    .line 15
    .line 16
    new-instance v0, Landroid/os/Binder;

    .line 17
    .line 18
    invoke-direct {v0}, Landroid/os/Binder;-><init>()V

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

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lpac;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lamt;->c:Lpac;

    .line 11
    .line 12
    new-instance v0, Lpac;

    .line 13
    .line 14
    invoke-direct {v0, p0, v1}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lamt;->b:Lpac;

    .line 18
    .line 19
    return-void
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
.end method

.method public static final b(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;
    .locals 3

    .line 1
    const-string v0, "activityStack"

    .line 2
    .line 3
    invoke-static {p0, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lamt;->d()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x5

    .line 13
    if-ge v0, v1, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lws;->f(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lamk;

    .line 21
    .line 22
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/ActivityStack;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "getActivities(...)"

    .line 27
    .line 28
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/ActivityStack;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v0, v1, v2, p0}, Lamk;-><init>(Ljava/util/List;ZLandroidx/window/extensions/embedding/ActivityStack$Token;)V

    .line 40
    .line 41
    .line 42
    move-object p0, v0

    .line 43
    :goto_0
    return-object p0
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
.end method

.method public static final c(Landroidx/window/extensions/embedding/SplitAttributes;)Laof;
    .locals 8

    .line 1
    const-string v0, "splitAttributes"

    .line 2
    .line 3
    invoke-static {p0, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lbps;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lbps;-><init>([B)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "getSplitType(...)"

    .line 17
    .line 18
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m$2(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    sget-object v1, Laoe;->c:Laoe;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m$3(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    sget-object v1, Laoe;->a:Laoe;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_f

    .line 44
    .line 45
    sget-object v2, Laoe;->a:Laoe;

    .line 46
    .line 47
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Ljava/lang/Object;)Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;)F

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-static {v1}, Lxf;->n(F)Laoe;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :goto_0
    invoke-virtual {v0, v1}, Lbps;->f(Laoe;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes;)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    const/4 v2, 0x5

    .line 67
    const/4 v3, 0x1

    .line 68
    if-eqz v1, :cond_6

    .line 69
    .line 70
    if-eq v1, v3, :cond_5

    .line 71
    .line 72
    const/4 v4, 0x3

    .line 73
    if-eq v1, v4, :cond_4

    .line 74
    .line 75
    const/4 v4, 0x4

    .line 76
    if-eq v1, v4, :cond_3

    .line 77
    .line 78
    if-ne v1, v2, :cond_2

    .line 79
    .line 80
    sget-object v1, Laoc;->e:Laoc;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 84
    .line 85
    const-string v0, "Unknown layout direction: "

    .line 86
    .line 87
    invoke-static {v1, v0}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p0

    .line 95
    :cond_3
    sget-object v1, Laoc;->d:Laoc;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    sget-object v1, Laoc;->a:Laoc;

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    sget-object v1, Laoc;->c:Laoc;

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_6
    sget-object v1, Laoc;->b:Laoc;

    .line 105
    .line 106
    :goto_1
    iput-object v1, v0, Lbps;->a:Ljava/lang/Object;

    .line 107
    .line 108
    invoke-static {}, Lamt;->d()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    const-string v4, "getAnimationBackground(...)"

    .line 113
    .line 114
    const/4 v5, 0x7

    .line 115
    if-lt v1, v2, :cond_7

    .line 116
    .line 117
    if-ge v1, v5, :cond_7

    .line 118
    .line 119
    sget-object v1, Lamw;->a:Lamw;

    .line 120
    .line 121
    sget-object v1, Lamx;->a:Lamx;

    .line 122
    .line 123
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/AnimationBackground;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v2, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v2}, Lamt;->e(Landroidx/window/extensions/embedding/AnimationBackground;)Lamw;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-static {v2, v1, v1, v1}, Lann;->e(Lamw;Lamx;Lamx;Lamx;)Lamy;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iput-object v1, v0, Lbps;->b:Ljava/lang/Object;

    .line 139
    .line 140
    :cond_7
    invoke-static {}, Lamt;->d()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-lt v1, v5, :cond_8

    .line 145
    .line 146
    sget-object v1, Lamw;->a:Lamw;

    .line 147
    .line 148
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/AnimationParams;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/AnimationParams;)Landroidx/window/extensions/embedding/AnimationBackground;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-static {v1, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v1}, Lamt;->e(Landroidx/window/extensions/embedding/AnimationBackground;)Lamw;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/AnimationParams;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {v2}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/AnimationParams;)I

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    invoke-static {v2}, Lamt;->f(I)Lamx;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/AnimationParams;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    invoke-static {v4}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/AnimationParams;)I

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    invoke-static {v4}, Lamt;->f(I)Lamx;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/AnimationParams;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-static {v6}, Lame$$ExternalSyntheticApiModelOutline0;->m$2(Landroidx/window/extensions/embedding/AnimationParams;)I

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    invoke-static {v6}, Lamt;->f(I)Lamx;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    invoke-static {v1, v2, v4, v6}, Lann;->e(Lamw;Lamx;Lamx;Lamx;)Lamy;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    iput-object v1, v0, Lbps;->b:Ljava/lang/Object;

    .line 204
    .line 205
    :cond_8
    invoke-static {}, Lamt;->d()I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    const/4 v2, 0x6

    .line 210
    if-lt v1, v2, :cond_e

    .line 211
    .line 212
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/DividerAttributes;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    new-instance v1, Laly;

    .line 217
    .line 218
    invoke-direct {v1}, Laly;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, v2}, Laly;->a(I)V

    .line 222
    .line 223
    .line 224
    if-nez p0, :cond_9

    .line 225
    .line 226
    sget-object p0, Lams;->a:Lams;

    .line 227
    .line 228
    goto/16 :goto_4

    .line 229
    .line 230
    :cond_9
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/DividerAttributes;)I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    if-eq v1, v3, :cond_d

    .line 235
    .line 236
    const/4 v2, 0x2

    .line 237
    if-eq v1, v2, :cond_a

    .line 238
    .line 239
    sget-object v1, Lamt;->a:Ljava/lang/String;

    .line 240
    .line 241
    const-string v2, "Unknown divider type "

    .line 242
    .line 243
    const-string v3, ".dividerType, default to fixed divider type"

    .line 244
    .line 245
    invoke-static {p0, v2, v3}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 250
    .line 251
    .line 252
    new-instance v1, Lamq;

    .line 253
    .line 254
    invoke-direct {v1}, Lamq;-><init>()V

    .line 255
    .line 256
    .line 257
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/DividerAttributes;)I

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    invoke-virtual {v1, v2}, Lamq;->c(I)V

    .line 262
    .line 263
    .line 264
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$2(Landroidx/window/extensions/embedding/DividerAttributes;)I

    .line 265
    .line 266
    .line 267
    move-result p0

    .line 268
    invoke-virtual {v1, p0}, Lamq;->b(I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v1}, Lamq;->a()Lamr;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    goto :goto_4

    .line 276
    :cond_a
    sget-object v1, Lamo;->a:Lamo;

    .line 277
    .line 278
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/DividerAttributes;)I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    sget-object v2, Lams;->a:Lams;

    .line 283
    .line 284
    invoke-static {v1}, Lws;->h(I)V

    .line 285
    .line 286
    .line 287
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$2(Landroidx/window/extensions/embedding/DividerAttributes;)I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    invoke-static {v2}, Lws;->g(I)V

    .line 292
    .line 293
    .line 294
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/DividerAttributes;)F

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    const/high16 v6, -0x40800000    # -1.0f

    .line 299
    .line 300
    cmpg-float v4, v4, v6

    .line 301
    .line 302
    if-nez v4, :cond_b

    .line 303
    .line 304
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/DividerAttributes;)F

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    cmpg-float v4, v4, v6

    .line 309
    .line 310
    if-nez v4, :cond_b

    .line 311
    .line 312
    sget-object v4, Lamo;->a:Lamo;

    .line 313
    .line 314
    goto :goto_2

    .line 315
    :cond_b
    new-instance v4, Lamn;

    .line 316
    .line 317
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/DividerAttributes;)F

    .line 318
    .line 319
    .line 320
    move-result v6

    .line 321
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/DividerAttributes;)F

    .line 322
    .line 323
    .line 324
    move-result v7

    .line 325
    invoke-direct {v4, v6, v7}, Lamn;-><init>(FF)V

    .line 326
    .line 327
    .line 328
    :goto_2
    invoke-static {}, Lamt;->d()I

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    const/4 v7, 0x0

    .line 333
    if-lt v6, v5, :cond_c

    .line 334
    .line 335
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/DividerAttributes;)Z

    .line 336
    .line 337
    .line 338
    move-result p0

    .line 339
    if-eqz p0, :cond_c

    .line 340
    .line 341
    goto :goto_3

    .line 342
    :cond_c
    move v3, v7

    .line 343
    :goto_3
    new-instance p0, Lamp;

    .line 344
    .line 345
    invoke-direct {p0, v1, v2, v4, v3}, Lamp;-><init>(IILamo;Z)V

    .line 346
    .line 347
    .line 348
    goto :goto_4

    .line 349
    :cond_d
    new-instance v1, Lamq;

    .line 350
    .line 351
    invoke-direct {v1}, Lamq;-><init>()V

    .line 352
    .line 353
    .line 354
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/DividerAttributes;)I

    .line 355
    .line 356
    .line 357
    move-result v2

    .line 358
    invoke-virtual {v1, v2}, Lamq;->c(I)V

    .line 359
    .line 360
    .line 361
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$2(Landroidx/window/extensions/embedding/DividerAttributes;)I

    .line 362
    .line 363
    .line 364
    move-result p0

    .line 365
    invoke-virtual {v1, p0}, Lamq;->b(I)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v1}, Lamq;->a()Lamr;

    .line 369
    .line 370
    .line 371
    move-result-object p0

    .line 372
    :goto_4
    iput-object p0, v0, Lbps;->c:Ljava/lang/Object;

    .line 373
    .line 374
    :cond_e
    invoke-virtual {v0}, Lbps;->e()Laof;

    .line 375
    .line 376
    .line 377
    move-result-object p0

    .line 378
    return-object p0

    .line 379
    :cond_f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 380
    .line 381
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    const-string v1, "Unknown split type: "

    .line 389
    .line 390
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    throw p0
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

.method private static final d()I
    .locals 1

    .line 1
    new-instance v0, Laly;

    .line 2
    .line 3
    invoke-direct {v0}, Laly;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v0, v0, Laly;->a:I

    .line 7
    .line 8
    return v0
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

.method private static final e(Landroidx/window/extensions/embedding/AnimationBackground;)Lamw;
    .locals 2

    .line 1
    new-instance v0, Laly;

    .line 2
    .line 3
    invoke-direct {v0}, Laly;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x5

    .line 7
    invoke-virtual {v0, v1}, Laly;->a(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object v0, Lamw;->a:Lamw;

    .line 17
    .line 18
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Ljava/lang/Object;)Landroidx/window/extensions/embedding/AnimationBackground$ColorBackground;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/AnimationBackground$ColorBackground;)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    new-instance v0, Lamu;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lamu;-><init>(I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sget-object v0, Lamw;->a:Lamw;

    .line 33
    .line 34
    :goto_0
    return-object v0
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
.end method

.method private static final f(I)Lamx;
    .locals 2

    .line 1
    new-instance v0, Laly;

    .line 2
    .line 3
    invoke-direct {v0}, Laly;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    invoke-virtual {v0, v1}, Laly;->a(I)V

    .line 8
    .line 9
    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lamx;->b:Lamx;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object p0, Lamx;->a:Lamx;

    .line 16
    .line 17
    :goto_0
    return-object p0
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
.method public final a(Ljava/util/List;)V
    .locals 13

    .line 1
    const-string v0, "splitInfoList"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-static {p1}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_4

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Ljava/lang/Object;)Landroidx/window/extensions/embedding/SplitInfo;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {}, Lamt;->d()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/4 v3, 0x1

    .line 38
    const-string v4, "getSecondaryActivityStack(...)"

    .line 39
    .line 40
    const-string v5, "getPrimaryActivityStack(...)"

    .line 41
    .line 42
    const-string v6, "splitInfo"

    .line 43
    .line 44
    if-ne v2, v3, :cond_1

    .line 45
    .line 46
    invoke-static {v1, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Laog;

    .line 50
    .line 51
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/ActivityStack;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v3, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v3}, Lws;->f(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/ActivityStack;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-static {v5, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v5}, Lws;->f(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-static {v1, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    new-instance v5, Lbps;

    .line 77
    .line 78
    const/4 v6, 0x0

    .line 79
    invoke-direct {v5, v6}, Lbps;-><init>([B)V

    .line 80
    .line 81
    .line 82
    sget-object v6, Laoe;->a:Laoe;

    .line 83
    .line 84
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)F

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    sget-object v6, Laoe;->a:Laoe;

    .line 89
    .line 90
    iget v6, v6, Laoe;->d:F

    .line 91
    .line 92
    cmpg-float v6, v1, v6

    .line 93
    .line 94
    if-nez v6, :cond_0

    .line 95
    .line 96
    sget-object v1, Laoe;->a:Laoe;

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_0
    invoke-static {v1}, Lxf;->n(F)Laoe;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    :goto_1
    invoke-virtual {v5, v1}, Lbps;->f(Laoe;)V

    .line 104
    .line 105
    .line 106
    sget-object v1, Laoc;->a:Laoc;

    .line 107
    .line 108
    iput-object v1, v5, Lbps;->a:Ljava/lang/Object;

    .line 109
    .line 110
    invoke-virtual {v5}, Lbps;->e()Laof;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-direct {v2, v3, v4, v1}, Laog;-><init>(Lamk;Lamk;Laof;)V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_3

    .line 118
    .line 119
    :cond_1
    const/4 v3, 0x2

    .line 120
    const-string v7, "getSplitAttributes(...)"

    .line 121
    .line 122
    if-ne v2, v3, :cond_2

    .line 123
    .line 124
    iget-object v2, p0, Lamt;->c:Lpac;

    .line 125
    .line 126
    invoke-static {v1, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    new-instance v3, Laog;

    .line 130
    .line 131
    iget-object v6, v2, Lpac;->a:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/ActivityStack;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    invoke-static {v6, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v6}, Lws;->f(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    iget-object v6, v2, Lpac;->a:Ljava/lang/Object;

    .line 145
    .line 146
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/ActivityStack;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-static {v6, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v6}, Lws;->f(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    iget-object v2, v2, Lpac;->a:Ljava/lang/Object;

    .line 158
    .line 159
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/SplitAttributes;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-static {v1, v7}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v1}, Lamt;->c(Landroidx/window/extensions/embedding/SplitAttributes;)Laof;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-direct {v3, v5, v4, v1}, Laog;-><init>(Lamk;Lamk;Laof;)V

    .line 171
    .line 172
    .line 173
    :goto_2
    move-object v2, v3

    .line 174
    goto/16 :goto_3

    .line 175
    .line 176
    :cond_2
    const/4 v3, 0x3

    .line 177
    if-lt v2, v3, :cond_3

    .line 178
    .line 179
    const/4 v3, 0x5

    .line 180
    if-ge v2, v3, :cond_3

    .line 181
    .line 182
    iget-object v2, p0, Lamt;->b:Lpac;

    .line 183
    .line 184
    invoke-static {v1, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    new-instance v3, Laog;

    .line 188
    .line 189
    iget-object v6, v2, Lpac;->a:Ljava/lang/Object;

    .line 190
    .line 191
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/ActivityStack;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    invoke-static {v6, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-static {v6}, Lws;->f(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    iget-object v6, v2, Lpac;->a:Ljava/lang/Object;

    .line 203
    .line 204
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/ActivityStack;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    invoke-static {v6, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-static {v6}, Lws;->f(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    iget-object v2, v2, Lpac;->a:Ljava/lang/Object;

    .line 216
    .line 217
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/SplitAttributes;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-static {v2, v7}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-static {v2}, Lamt;->c(Landroidx/window/extensions/embedding/SplitAttributes;)Laof;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroid/os/IBinder;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    const-string v6, "getToken(...)"

    .line 233
    .line 234
    invoke-static {v1, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-direct {v3, v5, v4, v2, v1}, Laog;-><init>(Lamk;Lamk;Laof;Landroid/os/IBinder;)V

    .line 238
    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_3
    new-instance v2, Laog;

    .line 242
    .line 243
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/ActivityStack;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    invoke-static {v3, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-static {v3}, Lamt;->b(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 251
    .line 252
    .line 253
    move-result-object v8

    .line 254
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m$1(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/ActivityStack;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-static {v3, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    invoke-static {v3}, Lamt;->b(Landroidx/window/extensions/embedding/ActivityStack;)Lamk;

    .line 262
    .line 263
    .line 264
    move-result-object v9

    .line 265
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/SplitAttributes;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-static {v3, v7}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    invoke-static {v3}, Lamt;->c(Landroidx/window/extensions/embedding/SplitAttributes;)Laof;

    .line 273
    .line 274
    .line 275
    move-result-object v10

    .line 276
    invoke-static {v1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/extensions/embedding/SplitInfo$Token;

    .line 277
    .line 278
    .line 279
    move-result-object v12

    .line 280
    const-string v1, "getSplitInfoToken(...)"

    .line 281
    .line 282
    invoke-static {v12, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    const-string v1, "token"

    .line 286
    .line 287
    invoke-static {v12, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    const/4 v11, 0x0

    .line 291
    move-object v7, v2

    .line 292
    invoke-direct/range {v7 .. v12}, Laog;-><init>(Lamk;Lamk;Laof;Landroid/os/IBinder;Landroidx/window/extensions/embedding/SplitInfo$Token;)V

    .line 293
    .line 294
    .line 295
    :goto_3
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    goto/16 :goto_0

    .line 299
    .line 300
    :cond_4
    return-void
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
