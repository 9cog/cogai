.class public final Leqb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lepu;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Ljava/util/List;

.field public final c:Ljava/util/List;

.field public final d:Ljava/util/List;

.field public e:Lmvt;

.field private final f:Landroid/content/Context;

.field private g:I

.field private final h:Lggp;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Leqb;->a:Llph;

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

.method public constructor <init>(Lggp;Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    iput v0, p0, Leqb;->g:I

    .line 6
    .line 7
    iput-object p1, p0, Leqb;->h:Lggp;

    .line 8
    .line 9
    iput-object p2, p0, Leqb;->f:Landroid/content/Context;

    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Leqb;->b:Ljava/util/List;

    .line 17
    .line 18
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Leqb;->c:Ljava/util/List;

    .line 24
    .line 25
    new-instance p1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Leqb;->d:Ljava/util/List;

    .line 31
    .line 32
    sget-object p1, Lmvt;->b:Lmvt;

    .line 33
    .line 34
    iput-object p1, p0, Leqb;->e:Lmvt;

    .line 35
    .line 36
    return-void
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

.method public static d(Lhhv;)Lkpr;
    .locals 5

    .line 1
    iget-object v0, p0, Lhhv;->c:Lhhz;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lhhz;->a:Lhhz;

    .line 6
    .line 7
    :cond_0
    iget-object v0, v0, Lhhz;->b:Lmmy;

    .line 8
    .line 9
    invoke-virtual {v0}, Lmmy;->v()[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lhhv;->b:Lhia;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    sget-object v1, Lhia;->a:Lhia;

    .line 18
    .line 19
    :cond_1
    iget-object v1, v1, Lhia;->c:Lmoo;

    .line 20
    .line 21
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, Lepw;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v2, v3}, Lepw;-><init>(I)V

    .line 29
    .line 30
    .line 31
    new-instance v3, Lepw;

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    invoke-direct {v3, v4}, Lepw;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-static {v2, v3}, Lled;->a(Ljava/util/function/Function;Ljava/util/function/Function;)Lj$/util/stream/Collector;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Llgy;

    .line 46
    .line 47
    new-instance v2, Lkpr;

    .line 48
    .line 49
    iget-object p0, p0, Lhhv;->b:Lhia;

    .line 50
    .line 51
    if-nez p0, :cond_2

    .line 52
    .line 53
    sget-object p0, Lhia;->a:Lhia;

    .line 54
    .line 55
    :cond_2
    iget p0, p0, Lhia;->b:I

    .line 56
    .line 57
    invoke-direct {v2, p0, v1, v0}, Lkpr;-><init>(ILjava/util/Map;[B)V

    .line 58
    .line 59
    .line 60
    return-object v2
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

.method private static e(Lkbb;)Llgq;
    .locals 2

    .line 1
    iget-object p0, p0, Lkbb;->c:Llgq;

    .line 2
    .line 3
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Lepw;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {v0, v1}, Lepw;-><init>(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget v0, Llgq;->d:I

    .line 18
    .line 19
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 20
    .line 21
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llgq;

    .line 26
    .line 27
    return-object p0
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
.end method


# virtual methods
.method public final declared-synchronized a(Lol;)Lman;
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lmbc;

    .line 3
    .line 4
    invoke-direct {v0}, Lmbc;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Leqb;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v1, "Empty survey, skipped"

    .line 16
    .line 17
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lmbc;->n(Ljava/lang/Throwable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-object v0

    .line 25
    :cond_0
    :try_start_1
    new-instance v1, Landroid/content/Intent;

    .line 26
    .line 27
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v2, Landroid/content/ComponentName;

    .line 31
    .line 32
    const-string v3, "com.google.android.as.oss"

    .line 33
    .line 34
    const-string v4, "com.google.android.apps.miphone.astrea.survey.service.SurveyConfirmActivity"

    .line 35
    .line 36
    invoke-direct {v2, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    const/high16 v2, 0x80000

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Leqb;->b:Ljava/util/List;

    .line 48
    .line 49
    sget-object v3, Lhhy;->a:Lhhy;

    .line 50
    .line 51
    invoke-virtual {v3}, Lmnz;->createBuilder()Lmns;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    sget-object v4, Lhhu;->a:Lhhu;

    .line 56
    .line 57
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 62
    .line 63
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_1

    .line 68
    .line 69
    invoke-virtual {v4}, Lmns;->o()V

    .line 70
    .line 71
    .line 72
    :cond_1
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 73
    .line 74
    check-cast v5, Lhhu;

    .line 75
    .line 76
    iget-object v6, v5, Lhhu;->b:Lmoo;

    .line 77
    .line 78
    invoke-interface {v6}, Lmoo;->c()Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-nez v7, :cond_2

    .line 83
    .line 84
    invoke-static {v6}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    iput-object v6, v5, Lhhu;->b:Lmoo;

    .line 89
    .line 90
    :cond_2
    iget-object v5, v5, Lhhu;->b:Lmoo;

    .line 91
    .line 92
    invoke-static {v2, v5}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lhhu;

    .line 100
    .line 101
    const/4 v4, 0x0

    .line 102
    :goto_0
    iget-object v5, p0, Leqb;->c:Ljava/util/List;

    .line 103
    .line 104
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-ge v4, v5, :cond_7

    .line 109
    .line 110
    sget-object v5, Lhib;->a:Lhib;

    .line 111
    .line 112
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    iget-object v6, p0, Leqb;->c:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    check-cast v6, Ljava/lang/String;

    .line 123
    .line 124
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 125
    .line 126
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-nez v7, :cond_3

    .line 131
    .line 132
    invoke-virtual {v5}, Lmns;->o()V

    .line 133
    .line 134
    .line 135
    :cond_3
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 136
    .line 137
    check-cast v7, Lhib;

    .line 138
    .line 139
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    iget v8, v7, Lhib;->b:I

    .line 143
    .line 144
    or-int/lit8 v8, v8, 0x1

    .line 145
    .line 146
    iput v8, v7, Lhib;->b:I

    .line 147
    .line 148
    iput-object v6, v7, Lhib;->c:Ljava/lang/String;

    .line 149
    .line 150
    iget-object v6, p0, Leqb;->d:Ljava/util/List;

    .line 151
    .line 152
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    check-cast v6, Ljava/lang/String;

    .line 157
    .line 158
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 159
    .line 160
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    if-nez v7, :cond_4

    .line 165
    .line 166
    invoke-virtual {v5}, Lmns;->o()V

    .line 167
    .line 168
    .line 169
    :cond_4
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 170
    .line 171
    check-cast v7, Lhib;

    .line 172
    .line 173
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    iget v8, v7, Lhib;->b:I

    .line 177
    .line 178
    or-int/lit8 v8, v8, 0x2

    .line 179
    .line 180
    iput v8, v7, Lhib;->b:I

    .line 181
    .line 182
    iput-object v6, v7, Lhib;->d:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    check-cast v5, Lhib;

    .line 189
    .line 190
    iget-object v6, v3, Lmns;->b:Lmnz;

    .line 191
    .line 192
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    if-nez v6, :cond_5

    .line 197
    .line 198
    invoke-virtual {v3}, Lmns;->o()V

    .line 199
    .line 200
    .line 201
    :cond_5
    iget-object v6, v3, Lmns;->b:Lmnz;

    .line 202
    .line 203
    check-cast v6, Lhhy;

    .line 204
    .line 205
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iget-object v7, v6, Lhhy;->d:Lmoo;

    .line 209
    .line 210
    invoke-interface {v7}, Lmoo;->c()Z

    .line 211
    .line 212
    .line 213
    move-result v8

    .line 214
    if-nez v8, :cond_6

    .line 215
    .line 216
    invoke-static {v7}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 217
    .line 218
    .line 219
    move-result-object v7

    .line 220
    iput-object v7, v6, Lhhy;->d:Lmoo;

    .line 221
    .line 222
    :cond_6
    iget-object v6, v6, Lhhy;->d:Lmoo;

    .line 223
    .line 224
    invoke-interface {v6, v5}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    add-int/lit8 v4, v4, 0x1

    .line 228
    .line 229
    goto :goto_0

    .line 230
    :cond_7
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 231
    .line 232
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    if-nez v4, :cond_8

    .line 237
    .line 238
    invoke-virtual {v3}, Lmns;->o()V

    .line 239
    .line 240
    .line 241
    :cond_8
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 242
    .line 243
    move-object v5, v4

    .line 244
    check-cast v5, Lhhy;

    .line 245
    .line 246
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 247
    .line 248
    .line 249
    iput-object v2, v5, Lhhy;->c:Lhhu;

    .line 250
    .line 251
    iget v2, v5, Lhhy;->b:I

    .line 252
    .line 253
    or-int/lit8 v2, v2, 0x1

    .line 254
    .line 255
    iput v2, v5, Lhhy;->b:I

    .line 256
    .line 257
    iget v2, p0, Leqb;->g:I

    .line 258
    .line 259
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    if-nez v4, :cond_9

    .line 264
    .line 265
    invoke-virtual {v3}, Lmns;->o()V

    .line 266
    .line 267
    .line 268
    :cond_9
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 269
    .line 270
    check-cast v4, Lhhy;

    .line 271
    .line 272
    invoke-static {v2}, La;->G(I)I

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    iput v2, v4, Lhhy;->e:I

    .line 277
    .line 278
    iget v2, v4, Lhhy;->b:I

    .line 279
    .line 280
    or-int/lit8 v2, v2, 0x2

    .line 281
    .line 282
    iput v2, v4, Lhhy;->b:I

    .line 283
    .line 284
    invoke-virtual {v3}, Lmns;->j()Lmnz;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    check-cast v2, Lhhy;

    .line 289
    .line 290
    invoke-virtual {v2}, Lmmh;->toByteArray()[B

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    const-string v3, "requests"

    .line 295
    .line 296
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;

    .line 297
    .line 298
    .line 299
    new-instance v2, Lor;

    .line 300
    .line 301
    invoke-direct {v2}, Lor;-><init>()V

    .line 302
    .line 303
    .line 304
    new-instance v3, Leqa;

    .line 305
    .line 306
    invoke-direct {v3, v0}, Leqa;-><init>(Lmbc;)V

    .line 307
    .line 308
    .line 309
    const-string v4, "AIAI_SURVEY"

    .line 310
    .line 311
    invoke-virtual {p1, v4, v2, v3}, Lol;->a(Ljava/lang/String;Lop;Lof;)Log;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    invoke-virtual {p1, v1}, Log;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 316
    .line 317
    .line 318
    monitor-exit p0

    .line 319
    return-object v0

    .line 320
    :catchall_0
    move-exception p1

    .line 321
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 322
    throw p1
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

.method public final b()Z
    .locals 1

    .line 1
    iget-object p0, p0, Leqb;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Lepv;

    .line 8
    .line 9
    invoke-direct {v0}, Lepv;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
    .line 17
    .line 18
.end method

.method public final declared-synchronized c(Lkbb;Lkay;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, v2, Lkbb;->a:Landroid/net/Uri;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    const/4 v5, 0x0

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    sget-object v0, Leqb;->a:Llph;

    .line 22
    .line 23
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llpe;

    .line 28
    .line 29
    const-string v2, "SurveyManagerClientImpl.java"

    .line 30
    .line 31
    const-string v4, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl"

    .line 32
    .line 33
    const-string v6, "send"

    .line 34
    .line 35
    const/16 v7, 0x5e

    .line 36
    .line 37
    invoke-interface {v0, v4, v6, v7, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Llpe;

    .line 42
    .line 43
    const-string v2, "Invalid survey url"

    .line 44
    .line 45
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v3, v5}, Lkay;->a(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return-void

    .line 53
    :cond_0
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    const v6, -0x663716f8

    .line 58
    .line 59
    .line 60
    const/4 v7, -0x1

    .line 61
    const/4 v8, 0x0

    .line 62
    const/4 v9, 0x2

    .line 63
    const/4 v10, 0x1

    .line 64
    if-eq v4, v6, :cond_3

    .line 65
    .line 66
    const v6, -0x61718bc

    .line 67
    .line 68
    .line 69
    if-eq v4, v6, :cond_2

    .line 70
    .line 71
    const v6, 0x3322fea6

    .line 72
    .line 73
    .line 74
    if-eq v4, v6, :cond_1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    const-string v4, "trigger_anonymous"

    .line 78
    .line 79
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_4

    .line 84
    .line 85
    move v4, v8

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    const-string v4, "startup_config"

    .line 88
    .line 89
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_4

    .line 94
    .line 95
    move v4, v9

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    const-string v4, "event_anonymous"

    .line 98
    .line 99
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-eqz v4, :cond_4

    .line 104
    .line 105
    move v4, v10

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    :goto_0
    move v4, v7

    .line 108
    :goto_1
    const/4 v6, 0x3

    .line 109
    if-eqz v4, :cond_16

    .line 110
    .line 111
    if-eq v4, v10, :cond_b

    .line 112
    .line 113
    if-eq v4, v9, :cond_5

    .line 114
    .line 115
    sget-object v2, Leqb;->a:Llph;

    .line 116
    .line 117
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    check-cast v2, Llpe;

    .line 122
    .line 123
    const-string v4, "SurveyManagerClientImpl.java"

    .line 124
    .line 125
    const-string v6, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl"

    .line 126
    .line 127
    const-string v7, "send"

    .line 128
    .line 129
    const/16 v8, 0xb9

    .line 130
    .line 131
    invoke-interface {v2, v6, v7, v8, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Llpe;

    .line 136
    .line 137
    const-string v4, "Unsupported request: %s"

    .line 138
    .line 139
    invoke-interface {v2, v4, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-interface {v3, v5}, Lkay;->a(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 143
    .line 144
    .line 145
    monitor-exit p0

    .line 146
    return-void

    .line 147
    :cond_5
    :try_start_2
    sget-object v0, Lhhw;->a:Lhhw;

    .line 148
    .line 149
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iget-object v4, v2, Lkbb;->a:Landroid/net/Uri;

    .line 154
    .line 155
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    iget-object v7, v0, Lmns;->b:Lmnz;

    .line 160
    .line 161
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 162
    .line 163
    .line 164
    move-result v7

    .line 165
    if-nez v7, :cond_6

    .line 166
    .line 167
    invoke-virtual {v0}, Lmns;->o()V

    .line 168
    .line 169
    .line 170
    :cond_6
    iget-object v7, v0, Lmns;->b:Lmnz;

    .line 171
    .line 172
    move-object v11, v7

    .line 173
    check-cast v11, Lhhw;

    .line 174
    .line 175
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    iget v12, v11, Lhhw;->b:I

    .line 179
    .line 180
    or-int/2addr v10, v12

    .line 181
    iput v10, v11, Lhhw;->b:I

    .line 182
    .line 183
    iput-object v4, v11, Lhhw;->c:Ljava/lang/String;

    .line 184
    .line 185
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    if-nez v4, :cond_7

    .line 190
    .line 191
    invoke-virtual {v0}, Lmns;->o()V

    .line 192
    .line 193
    .line 194
    :cond_7
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 195
    .line 196
    check-cast v4, Lhhw;

    .line 197
    .line 198
    invoke-static {v6}, La;->G(I)I

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    iput v6, v4, Lhhw;->e:I

    .line 203
    .line 204
    iget v6, v4, Lhhw;->b:I

    .line 205
    .line 206
    or-int/2addr v6, v9

    .line 207
    iput v6, v4, Lhhw;->b:I

    .line 208
    .line 209
    invoke-static/range {p1 .. p1}, Leqb;->e(Lkbb;)Llgq;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 214
    .line 215
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    if-nez v4, :cond_8

    .line 220
    .line 221
    invoke-virtual {v0}, Lmns;->o()V

    .line 222
    .line 223
    .line 224
    :cond_8
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 225
    .line 226
    check-cast v4, Lhhw;

    .line 227
    .line 228
    iget-object v6, v4, Lhhw;->d:Lmoo;

    .line 229
    .line 230
    invoke-interface {v6}, Lmoo;->c()Z

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    if-nez v7, :cond_9

    .line 235
    .line 236
    invoke-static {v6}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    iput-object v6, v4, Lhhw;->d:Lmoo;

    .line 241
    .line 242
    :cond_9
    iget-object v4, v4, Lhhw;->d:Lmoo;

    .line 243
    .line 244
    invoke-static {v2, v4}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    check-cast v0, Lhhw;

    .line 252
    .line 253
    if-nez v0, :cond_a

    .line 254
    .line 255
    invoke-interface {v3, v5}, Lkay;->a(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 256
    .line 257
    .line 258
    monitor-exit p0

    .line 259
    return-void

    .line 260
    :cond_a
    :try_start_3
    iget-object v2, v1, Leqb;->h:Lggp;

    .line 261
    .line 262
    iget-object v2, v2, Lggp;->a:Ljava/lang/Object;

    .line 263
    .line 264
    check-cast v2, Lnfx;

    .line 265
    .line 266
    invoke-static {v2}, Lhie;->a(Lnfx;)Loap;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    new-instance v4, Lhih;

    .line 271
    .line 272
    invoke-direct {v4, v2, v0, v8}, Lhih;-><init>(Loap;Lmnz;I)V

    .line 273
    .line 274
    .line 275
    invoke-static {v4}, Lkr;->y(Lqq;)Lman;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    new-instance v2, Lepz;

    .line 280
    .line 281
    invoke-direct {v2, v3}, Lepz;-><init>(Lkay;)V

    .line 282
    .line 283
    .line 284
    sget-object v3, Llzj;->a:Llzj;

    .line 285
    .line 286
    invoke-static {v0, v2, v3}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 287
    .line 288
    .line 289
    monitor-exit p0

    .line 290
    return-void

    .line 291
    :cond_b
    :try_start_4
    iget-object v0, v2, Lkbb;->b:[B

    .line 292
    .line 293
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    sget-object v6, Lhic;->a:Lhic;

    .line 298
    .line 299
    invoke-static {v6, v0, v4}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    check-cast v0, Lhic;
    :try_end_4
    .catch Lmor; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 304
    .line 305
    :try_start_5
    sget-object v4, Lhht;->a:Lhht;

    .line 306
    .line 307
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    iget-object v5, v2, Lkbb;->a:Landroid/net/Uri;

    .line 312
    .line 313
    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 318
    .line 319
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 320
    .line 321
    .line 322
    move-result v6

    .line 323
    if-nez v6, :cond_c

    .line 324
    .line 325
    invoke-virtual {v4}, Lmns;->o()V

    .line 326
    .line 327
    .line 328
    :cond_c
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 329
    .line 330
    check-cast v6, Lhht;

    .line 331
    .line 332
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 333
    .line 334
    .line 335
    iget v7, v6, Lhht;->b:I

    .line 336
    .line 337
    or-int/2addr v7, v10

    .line 338
    iput v7, v6, Lhht;->b:I

    .line 339
    .line 340
    iput-object v5, v6, Lhht;->c:Ljava/lang/String;

    .line 341
    .line 342
    iget-object v0, v0, Lhic;->b:Lhhr;

    .line 343
    .line 344
    if-nez v0, :cond_d

    .line 345
    .line 346
    sget-object v0, Lhhr;->a:Lhhr;

    .line 347
    .line 348
    :cond_d
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 349
    .line 350
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 351
    .line 352
    .line 353
    move-result v5

    .line 354
    if-nez v5, :cond_e

    .line 355
    .line 356
    invoke-virtual {v4}, Lmns;->o()V

    .line 357
    .line 358
    .line 359
    :cond_e
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 360
    .line 361
    check-cast v5, Lhht;

    .line 362
    .line 363
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 364
    .line 365
    .line 366
    iput-object v0, v5, Lhht;->e:Lhhr;

    .line 367
    .line 368
    iget v0, v5, Lhht;->b:I

    .line 369
    .line 370
    or-int/2addr v0, v9

    .line 371
    iput v0, v5, Lhht;->b:I

    .line 372
    .line 373
    invoke-static/range {p1 .. p1}, Leqb;->e(Lkbb;)Llgq;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    iget-object v2, v4, Lmns;->b:Lmnz;

    .line 378
    .line 379
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    if-nez v2, :cond_f

    .line 384
    .line 385
    invoke-virtual {v4}, Lmns;->o()V

    .line 386
    .line 387
    .line 388
    :cond_f
    iget-object v2, v4, Lmns;->b:Lmnz;

    .line 389
    .line 390
    check-cast v2, Lhht;

    .line 391
    .line 392
    iget-object v5, v2, Lhht;->d:Lmoo;

    .line 393
    .line 394
    invoke-interface {v5}, Lmoo;->c()Z

    .line 395
    .line 396
    .line 397
    move-result v6

    .line 398
    if-nez v6, :cond_10

    .line 399
    .line 400
    invoke-static {v5}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 401
    .line 402
    .line 403
    move-result-object v5

    .line 404
    iput-object v5, v2, Lhht;->d:Lmoo;

    .line 405
    .line 406
    :cond_10
    iget-object v2, v2, Lhht;->d:Lmoo;

    .line 407
    .line 408
    invoke-static {v0, v2}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    move-object v5, v0

    .line 416
    check-cast v5, Lhht;

    .line 417
    .line 418
    goto :goto_2

    .line 419
    :catch_0
    move-exception v0

    .line 420
    move-object v15, v0

    .line 421
    sget-object v0, Leqb;->a:Llph;

    .line 422
    .line 423
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 424
    .line 425
    .line 426
    move-result-object v9

    .line 427
    const-string v10, "createSurveyRecordEventRequest error"

    .line 428
    .line 429
    const-string v14, "SurveyManagerClientImpl.java"

    .line 430
    .line 431
    const-string v11, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl"

    .line 432
    .line 433
    const-string v12, "createSurveyRecordEventRequest"

    .line 434
    .line 435
    const/16 v13, 0x170

    .line 436
    .line 437
    invoke-static/range {v9 .. v15}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 438
    .line 439
    .line 440
    :goto_2
    if-eqz v5, :cond_15

    .line 441
    .line 442
    iget-object v0, v1, Leqb;->c:Ljava/util/List;

    .line 443
    .line 444
    iget-object v2, v5, Lhht;->e:Lhhr;

    .line 445
    .line 446
    if-nez v2, :cond_11

    .line 447
    .line 448
    sget-object v2, Lhhr;->a:Lhhr;

    .line 449
    .line 450
    :cond_11
    iget v2, v2, Lhhr;->b:I

    .line 451
    .line 452
    const/4 v4, 0x5

    .line 453
    if-ne v2, v4, :cond_14

    .line 454
    .line 455
    iget-object v2, v5, Lhht;->e:Lhhr;

    .line 456
    .line 457
    if-nez v2, :cond_12

    .line 458
    .line 459
    sget-object v2, Lhhr;->a:Lhhr;

    .line 460
    .line 461
    :cond_12
    iget v6, v2, Lhhr;->b:I

    .line 462
    .line 463
    if-ne v6, v4, :cond_13

    .line 464
    .line 465
    iget-object v2, v2, Lhhr;->c:Ljava/lang/Object;

    .line 466
    .line 467
    check-cast v2, Lhhn;

    .line 468
    .line 469
    goto :goto_3

    .line 470
    :cond_13
    sget-object v2, Lhhn;->a:Lhhn;

    .line 471
    .line 472
    :goto_3
    iget v2, v2, Lhhn;->b:I

    .line 473
    .line 474
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v2

    .line 478
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v0

    .line 482
    if-eqz v0, :cond_15

    .line 483
    .line 484
    :cond_14
    iget-object v0, v1, Leqb;->b:Ljava/util/List;

    .line 485
    .line 486
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    :cond_15
    new-instance v0, Lkpr;

    .line 490
    .line 491
    sget-object v2, Llmh;->a:Llgy;

    .line 492
    .line 493
    new-array v4, v8, [B

    .line 494
    .line 495
    const/16 v5, 0xc8

    .line 496
    .line 497
    invoke-direct {v0, v5, v2, v4}, Lkpr;-><init>(ILjava/util/Map;[B)V

    .line 498
    .line 499
    .line 500
    invoke-interface {v3, v0}, Lkay;->a(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 501
    .line 502
    .line 503
    monitor-exit p0

    .line 504
    return-void

    .line 505
    :cond_16
    :try_start_6
    iget-object v0, v2, Lkbb;->b:[B

    .line 506
    .line 507
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 508
    .line 509
    .line 510
    move-result-object v4

    .line 511
    sget-object v11, Lhif;->a:Lhif;

    .line 512
    .line 513
    invoke-static {v11, v0, v4}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    check-cast v0, Lhif;
    :try_end_6
    .catch Lmor; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 518
    .line 519
    goto :goto_4

    .line 520
    :catch_1
    move-exception v0

    .line 521
    move-object/from16 v17, v0

    .line 522
    .line 523
    :try_start_7
    sget-object v0, Leqb;->a:Llph;

    .line 524
    .line 525
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 526
    .line 527
    .line 528
    move-result-object v11

    .line 529
    const-string v12, "createSurveyTriggerRequest error"

    .line 530
    .line 531
    const-string v16, "SurveyManagerClientImpl.java"

    .line 532
    .line 533
    const-string v13, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl"

    .line 534
    .line 535
    const-string v14, "parseSurveyTriggerRequest"

    .line 536
    .line 537
    const/16 v15, 0x118

    .line 538
    .line 539
    invoke-static/range {v11 .. v17}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 540
    .line 541
    .line 542
    move-object v0, v5

    .line 543
    :goto_4
    if-nez v0, :cond_17

    .line 544
    .line 545
    invoke-interface {v3, v5}, Lkay;->a(Ljava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 546
    .line 547
    .line 548
    monitor-exit p0

    .line 549
    return-void

    .line 550
    :cond_17
    :try_start_8
    iget-object v4, v0, Lhif;->b:Lhig;

    .line 551
    .line 552
    if-nez v4, :cond_18

    .line 553
    .line 554
    sget-object v4, Lhig;->a:Lhig;

    .line 555
    .line 556
    :cond_18
    iget-object v4, v4, Lhig;->b:Ljava/lang/String;

    .line 557
    .line 558
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    if-nez v5, :cond_25

    .line 563
    .line 564
    const-string v5, "BUm9xoo5m0qDdAHCFS70Qnvr8ZNC"

    .line 565
    .line 566
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move-result v4

    .line 570
    if-eq v10, v4, :cond_19

    .line 571
    .line 572
    move v4, v9

    .line 573
    goto :goto_5

    .line 574
    :cond_19
    move v4, v6

    .line 575
    :goto_5
    iput v4, v1, Leqb;->g:I

    .line 576
    .line 577
    iget-object v4, v2, Lkbb;->a:Landroid/net/Uri;

    .line 578
    .line 579
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v4

    .line 583
    iget v5, v1, Leqb;->g:I

    .line 584
    .line 585
    iget-object v11, v1, Leqb;->f:Landroid/content/Context;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 586
    .line 587
    :try_start_9
    invoke-virtual {v11}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 588
    .line 589
    .line 590
    move-result-object v12

    .line 591
    invoke-virtual {v11}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v11

    .line 595
    invoke-virtual {v12, v11, v8}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 596
    .line 597
    .line 598
    move-result-object v8

    .line 599
    iget v7, v8, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_9
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 600
    .line 601
    goto :goto_6

    .line 602
    :catch_2
    :try_start_a
    sget-object v8, Leqb;->a:Llph;

    .line 603
    .line 604
    invoke-virtual {v8}, Llns;->h()Lloq;

    .line 605
    .line 606
    .line 607
    move-result-object v8

    .line 608
    check-cast v8, Llpe;

    .line 609
    .line 610
    const-string v11, "SurveyManagerClientImpl.java"

    .line 611
    .line 612
    const-string v12, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl"

    .line 613
    .line 614
    const-string v13, "getAiAiVersionCode"

    .line 615
    .line 616
    const/16 v14, 0x195

    .line 617
    .line 618
    invoke-interface {v8, v12, v13, v14, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 619
    .line 620
    .line 621
    move-result-object v8

    .line 622
    check-cast v8, Llpe;

    .line 623
    .line 624
    const-string v11, "getAiAiVersionCode(): NameNotFoundException"

    .line 625
    .line 626
    invoke-interface {v8, v11}, Llpe;->s(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    :goto_6
    invoke-static/range {p1 .. p1}, Leqb;->e(Lkbb;)Llgq;

    .line 630
    .line 631
    .line 632
    move-result-object v2

    .line 633
    sget-object v8, Lhhx;->a:Lhhx;

    .line 634
    .line 635
    invoke-virtual {v8}, Lmnz;->createBuilder()Lmns;

    .line 636
    .line 637
    .line 638
    move-result-object v8

    .line 639
    iget-object v11, v8, Lmns;->b:Lmnz;

    .line 640
    .line 641
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    .line 642
    .line 643
    .line 644
    move-result v11

    .line 645
    if-nez v11, :cond_1a

    .line 646
    .line 647
    invoke-virtual {v8}, Lmns;->o()V

    .line 648
    .line 649
    .line 650
    :cond_1a
    iget-object v11, v8, Lmns;->b:Lmnz;

    .line 651
    .line 652
    move-object v12, v11

    .line 653
    check-cast v12, Lhhx;

    .line 654
    .line 655
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 656
    .line 657
    .line 658
    iget v13, v12, Lhhx;->b:I

    .line 659
    .line 660
    or-int/2addr v13, v10

    .line 661
    iput v13, v12, Lhhx;->b:I

    .line 662
    .line 663
    iput-object v4, v12, Lhhx;->c:Ljava/lang/String;

    .line 664
    .line 665
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    .line 666
    .line 667
    .line 668
    move-result v4

    .line 669
    if-nez v4, :cond_1b

    .line 670
    .line 671
    invoke-virtual {v8}, Lmns;->o()V

    .line 672
    .line 673
    .line 674
    :cond_1b
    iget-object v4, v8, Lmns;->b:Lmnz;

    .line 675
    .line 676
    check-cast v4, Lhhx;

    .line 677
    .line 678
    invoke-static {v5}, La;->G(I)I

    .line 679
    .line 680
    .line 681
    move-result v5

    .line 682
    iput v5, v4, Lhhx;->e:I

    .line 683
    .line 684
    iget v5, v4, Lhhx;->b:I

    .line 685
    .line 686
    or-int/2addr v5, v9

    .line 687
    iput v5, v4, Lhhx;->b:I

    .line 688
    .line 689
    iget-object v4, v8, Lmns;->b:Lmnz;

    .line 690
    .line 691
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 692
    .line 693
    .line 694
    move-result v4

    .line 695
    if-nez v4, :cond_1c

    .line 696
    .line 697
    invoke-virtual {v8}, Lmns;->o()V

    .line 698
    .line 699
    .line 700
    :cond_1c
    iget-object v4, v8, Lmns;->b:Lmnz;

    .line 701
    .line 702
    check-cast v4, Lhhx;

    .line 703
    .line 704
    invoke-static {v6}, La;->G(I)I

    .line 705
    .line 706
    .line 707
    move-result v5

    .line 708
    iput v5, v4, Lhhx;->i:I

    .line 709
    .line 710
    iget v5, v4, Lhhx;->b:I

    .line 711
    .line 712
    or-int/lit8 v5, v5, 0x20

    .line 713
    .line 714
    iput v5, v4, Lhhx;->b:I

    .line 715
    .line 716
    iget-object v4, v0, Lhif;->b:Lhig;

    .line 717
    .line 718
    if-nez v4, :cond_1d

    .line 719
    .line 720
    sget-object v4, Lhig;->a:Lhig;

    .line 721
    .line 722
    :cond_1d
    iget-boolean v4, v4, Lhig;->c:Z

    .line 723
    .line 724
    iget-object v5, v8, Lmns;->b:Lmnz;

    .line 725
    .line 726
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 727
    .line 728
    .line 729
    move-result v5

    .line 730
    if-nez v5, :cond_1e

    .line 731
    .line 732
    invoke-virtual {v8}, Lmns;->o()V

    .line 733
    .line 734
    .line 735
    :cond_1e
    iget-object v5, v8, Lmns;->b:Lmnz;

    .line 736
    .line 737
    move-object v6, v5

    .line 738
    check-cast v6, Lhhx;

    .line 739
    .line 740
    iget v9, v6, Lhhx;->b:I

    .line 741
    .line 742
    or-int/lit8 v9, v9, 0x4

    .line 743
    .line 744
    iput v9, v6, Lhhx;->b:I

    .line 745
    .line 746
    iput-boolean v4, v6, Lhhx;->f:Z

    .line 747
    .line 748
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 749
    .line 750
    .line 751
    move-result v4

    .line 752
    if-nez v4, :cond_1f

    .line 753
    .line 754
    invoke-virtual {v8}, Lmns;->o()V

    .line 755
    .line 756
    .line 757
    :cond_1f
    iget-object v4, v8, Lmns;->b:Lmnz;

    .line 758
    .line 759
    check-cast v4, Lhhx;

    .line 760
    .line 761
    iget v5, v4, Lhhx;->b:I

    .line 762
    .line 763
    or-int/lit8 v5, v5, 0x10

    .line 764
    .line 765
    iput v5, v4, Lhhx;->b:I

    .line 766
    .line 767
    iput v7, v4, Lhhx;->h:I

    .line 768
    .line 769
    iget-object v0, v0, Lhif;->c:Lhhl;

    .line 770
    .line 771
    if-nez v0, :cond_20

    .line 772
    .line 773
    sget-object v0, Lhhl;->a:Lhhl;

    .line 774
    .line 775
    :cond_20
    iget-object v0, v0, Lhhl;->b:Lhhk;

    .line 776
    .line 777
    if-nez v0, :cond_21

    .line 778
    .line 779
    sget-object v0, Lhhk;->a:Lhhk;

    .line 780
    .line 781
    :cond_21
    iget v0, v0, Lhhk;->b:I

    .line 782
    .line 783
    iget-object v4, v8, Lmns;->b:Lmnz;

    .line 784
    .line 785
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 786
    .line 787
    .line 788
    move-result v4

    .line 789
    if-nez v4, :cond_22

    .line 790
    .line 791
    invoke-virtual {v8}, Lmns;->o()V

    .line 792
    .line 793
    .line 794
    :cond_22
    iget-object v4, v8, Lmns;->b:Lmnz;

    .line 795
    .line 796
    move-object v5, v4

    .line 797
    check-cast v5, Lhhx;

    .line 798
    .line 799
    iget v6, v5, Lhhx;->b:I

    .line 800
    .line 801
    or-int/lit8 v6, v6, 0x8

    .line 802
    .line 803
    iput v6, v5, Lhhx;->b:I

    .line 804
    .line 805
    iput v0, v5, Lhhx;->g:I

    .line 806
    .line 807
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 808
    .line 809
    .line 810
    move-result v0

    .line 811
    if-nez v0, :cond_23

    .line 812
    .line 813
    invoke-virtual {v8}, Lmns;->o()V

    .line 814
    .line 815
    .line 816
    :cond_23
    iget-object v0, v8, Lmns;->b:Lmnz;

    .line 817
    .line 818
    check-cast v0, Lhhx;

    .line 819
    .line 820
    iget-object v4, v0, Lhhx;->d:Lmoo;

    .line 821
    .line 822
    invoke-interface {v4}, Lmoo;->c()Z

    .line 823
    .line 824
    .line 825
    move-result v5

    .line 826
    if-nez v5, :cond_24

    .line 827
    .line 828
    invoke-static {v4}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 829
    .line 830
    .line 831
    move-result-object v4

    .line 832
    iput-object v4, v0, Lhhx;->d:Lmoo;

    .line 833
    .line 834
    :cond_24
    iget-object v0, v0, Lhhx;->d:Lmoo;

    .line 835
    .line 836
    invoke-static {v2, v0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v8}, Lmns;->j()Lmnz;

    .line 840
    .line 841
    .line 842
    move-result-object v0

    .line 843
    check-cast v0, Lhhx;

    .line 844
    .line 845
    iget-object v2, v1, Leqb;->h:Lggp;

    .line 846
    .line 847
    iget-object v2, v2, Lggp;->a:Ljava/lang/Object;

    .line 848
    .line 849
    check-cast v2, Lnfx;

    .line 850
    .line 851
    invoke-static {v2}, Lhie;->a(Lnfx;)Loap;

    .line 852
    .line 853
    .line 854
    move-result-object v2

    .line 855
    new-instance v4, Lhih;

    .line 856
    .line 857
    invoke-direct {v4, v2, v0, v10}, Lhih;-><init>(Loap;Lmnz;I)V

    .line 858
    .line 859
    .line 860
    invoke-static {v4}, Lkr;->y(Lqq;)Lman;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    new-instance v2, Lepy;

    .line 865
    .line 866
    invoke-direct {v2, v1, v3}, Lepy;-><init>(Leqb;Lkay;)V

    .line 867
    .line 868
    .line 869
    sget-object v3, Llzj;->a:Llzj;

    .line 870
    .line 871
    invoke-static {v0, v2, v3}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 872
    .line 873
    .line 874
    monitor-exit p0

    .line 875
    return-void

    .line 876
    :cond_25
    :try_start_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 877
    .line 878
    const-string v2, "triggerId cannot be empty"

    .line 879
    .line 880
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 881
    .line 882
    .line 883
    throw v0

    .line 884
    :catchall_0
    move-exception v0

    .line 885
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 886
    throw v0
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
