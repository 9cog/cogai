.class public Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbnt;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lcic;

.field public final c:Lcrf;

.field public final d:Lcji;

.field public final e:Lcot;

.field public final f:Lcnt;

.field final g:Lcjh;

.field private final h:Lcfb;

.field private final i:Landroid/content/Context;

.field private final j:Lcto;

.field private final k:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final l:Ldct;

.field private final m:Lcld;

.field private final n:Lcly;

.field private final o:Lmaq;

.field private final p:Lcos;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Lcic;Lcrf;Lcfb;Lcji;Lcot;Lcto;Ldct;Lcnt;Lcly;Lmaq;Lcld;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    new-instance v0, Lclf;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lclf;-><init>(Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->p:Lcos;

    .line 18
    .line 19
    new-instance v0, Lclg;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lclg;-><init>(Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->g:Lcjh;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->i:Landroid/content/Context;

    .line 27
    .line 28
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->b:Lcic;

    .line 29
    .line 30
    iput-object p3, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->c:Lcrf;

    .line 31
    .line 32
    iput-object p4, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->h:Lcfb;

    .line 33
    .line 34
    iput-object p5, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->d:Lcji;

    .line 35
    .line 36
    iput-object p6, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->e:Lcot;

    .line 37
    .line 38
    iput-object p7, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->j:Lcto;

    .line 39
    .line 40
    iput-object p8, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->l:Ldct;

    .line 41
    .line 42
    iput-object p9, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->f:Lcnt;

    .line 43
    .line 44
    iput-object p10, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->n:Lcly;

    .line 45
    .line 46
    iput-object p12, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->m:Lcld;

    .line 47
    .line 48
    iput-object p11, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->o:Lmaq;

    .line 49
    .line 50
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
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
.end method

.method private final e()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->d:Lcji;

    .line 2
    .line 3
    invoke-interface {v0}, Lcji;->I()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->b:Lcic;

    .line 10
    .line 11
    invoke-interface {p0}, Lcic;->d()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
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


# virtual methods
.method public final b(Z)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->j:Lcto;

    .line 8
    .line 9
    sget-object v0, Lcre;->a:Lcre;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-interface {p0, v0, v1, v2, p1}, Lcto;->b(Lcre;ZZZ)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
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

.method public final c(Z)V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "maybeUpdateComponentsManagerAndRegisterListeners"

    .line 6
    .line 7
    const-string v2, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer"

    .line 8
    .line 9
    const-string v3, "CaptionsAppInitializer.java"

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const/16 v0, 0xd0

    .line 22
    .line 23
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Llpe;

    .line 28
    .line 29
    const-string v0, "maybeUpdateComponentsManagerAndRegisterListeners(): should not be enabled"

    .line 30
    .line 31
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->b:Lcic;

    .line 35
    .line 36
    invoke-interface {p0}, Lcic;->h()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 41
    .line 42
    const/4 v4, 0x1

    .line 43
    invoke-virtual {v0, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->a:Llph;

    .line 50
    .line 51
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Llpe;

    .line 56
    .line 57
    const/16 v5, 0xd7

    .line 58
    .line 59
    invoke-interface {v0, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Llpe;

    .line 64
    .line 65
    const-string v1, "maybeUpdateComponentsManagerAndRegisterListeners(): registering receivers"

    .line 66
    .line 67
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Landroid/content/IntentFilter;

    .line 71
    .line 72
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string v1, "android.os.action.POWER_SAVE_MODE_CHANGED"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->i:Landroid/content/Context;

    .line 81
    .line 82
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->e:Lcot;

    .line 83
    .line 84
    new-instance v3, Lclj;

    .line 85
    .line 86
    invoke-direct {v3, v2}, Lclj;-><init>(Lcot;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v3, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    new-instance v0, Landroid/content/IntentFilter;

    .line 93
    .line 94
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v1, "android.intent.action.DREAMING_STARTED"

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-string v1, "android.intent.action.DREAMING_STOPPED"

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->i:Landroid/content/Context;

    .line 108
    .line 109
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->e:Lcot;

    .line 110
    .line 111
    iget-object v3, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->h:Lcfb;

    .line 112
    .line 113
    new-instance v5, Lcli;

    .line 114
    .line 115
    invoke-direct {v5, v2, v3}, Lcli;-><init>(Lcot;Lcfb;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v5, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->l:Ldct;

    .line 122
    .line 123
    invoke-interface {v0}, Ldct;->a()V

    .line 124
    .line 125
    .line 126
    :cond_1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->j:Lcto;

    .line 127
    .line 128
    sget-object v0, Lcre;->a:Lcre;

    .line 129
    .line 130
    const/4 v1, 0x0

    .line 131
    invoke-interface {p0, v0, v1, p1, v4}, Lcto;->b(Lcre;ZZZ)V

    .line 132
    .line 133
    .line 134
    return-void
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->b:Lcic;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-interface {v0, v1}, Lcic;->g(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->e:Lcot;

    .line 8
    .line 9
    const-string v0, "Model is not available"

    .line 10
    .line 11
    invoke-interface {p0, v0}, Lcot;->h(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final k()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->e:Lcot;

    .line 2
    .line 3
    invoke-interface {v0}, Lcot;->b()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->m:Lcld;

    .line 7
    .line 8
    iget-object v1, v0, Lcld;->c:Lcto;

    .line 9
    .line 10
    iget-object v2, v0, Lcld;->h:Lctn;

    .line 11
    .line 12
    invoke-interface {v1, v2}, Lcto;->a(Lctn;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lcld;->d:Lcot;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Lcot;->a(Lcos;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcla;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Lcla;-><init>(Lcld;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v0, Lcld;->e:Lj$/util/Optional;

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, v0, Lcld;->g:Landroid/content/SharedPreferences;

    .line 31
    .line 32
    invoke-interface {v1, v0}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, Lcld;->f:Lekv;

    .line 36
    .line 37
    iget-object v0, v0, Lcld;->g:Landroid/content/SharedPreferences;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lekv;->f(Landroid/content/SharedPreferences;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->e:Lcot;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->p:Lcos;

    .line 45
    .line 46
    invoke-interface {v0, v1}, Lcot;->a(Lcos;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->d:Lcji;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->g:Lcjh;

    .line 52
    .line 53
    invoke-interface {v0, v1}, Lcji;->A(Lcjh;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->b:Lcic;

    .line 57
    .line 58
    invoke-interface {v0}, Lcic;->a()V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->n:Lcly;

    .line 62
    .line 63
    invoke-interface {v0}, Lcly;->a()Lman;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    new-instance v1, Lcle;

    .line 72
    .line 73
    invoke-direct {v1, p0}, Lcle;-><init>(Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;)V

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->o:Lmaq;

    .line 77
    .line 78
    invoke-static {v0, v1, v2}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v1, Lclh;

    .line 83
    .line 84
    invoke-direct {v1, p0}, Lclh;-><init>(Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;)V

    .line 85
    .line 86
    .line 87
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->o:Lmaq;

    .line 88
    .line 89
    invoke-static {v0, v1, v2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->f:Lcnt;

    .line 93
    .line 94
    invoke-interface {v0}, Lcnt;->z()V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer;->f:Lcnt;

    .line 98
    .line 99
    invoke-interface {p0}, Lcnt;->A()V

    .line 100
    .line 101
    .line 102
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
