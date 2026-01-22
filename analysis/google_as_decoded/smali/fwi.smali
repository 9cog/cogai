.class public final Lfwi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lgvv;
.implements Lgvu;
.implements Liza;
.implements Ljad;


# static fields
.field public static final a:Ljava/lang/String;

.field private static final d:Llph;


# instance fields
.field public b:Z

.field public c:J

.field private final e:Lfwr;

.field private final f:Lfwp;

.field private final g:Lfwq;

.field private final h:Lokh;

.field private final i:Ldqg;

.field private final j:Landroid/util/LruCache;

.field private final k:Ljava/util/Map;

.field private final l:Ljava/util/Set;

.field private final m:Ldpu;

.field private final n:Lnzn;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lflt;->a:Llph;

    .line 2
    .line 3
    const-string v1, "people(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lfwi;->d:Llph;

    .line 9
    .line 10
    const-string v0, "fwi"

    .line 11
    .line 12
    sput-object v0, Lfwi;->a:Ljava/lang/String;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Liys;Lfwr;Lfwp;Lfwq;Landroid/content/pm/PackageManager;Landroid/app/usage/UsageStatsManager;Lfvz;Lokh;Lnzn;Llxu;Ljay;Ldqg;)V
    .locals 1

    .line 1
    const-string v0, "chronicle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "signatureCalculator"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "newMessageReviser"

    .line 12
    .line 13
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "senderReviser"

    .line 17
    .line 18
    invoke-static {p4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "packageManager"

    .line 22
    .line 23
    invoke-static {p5, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p5, "usageStatsManager"

    .line 27
    .line 28
    invoke-static {p6, p5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p5, "configReader"

    .line 32
    .line 33
    invoke-static {p7, p5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p5, "diagnosticsLogger"

    .line 37
    .line 38
    invoke-static {p9, p5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p5, "timeSource"

    .line 42
    .line 43
    invoke-static {p10, p5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p5, "policy"

    .line 47
    .line 48
    invoke-static {p11, p5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p5, "pecanDeletionTrigger"

    .line 52
    .line 53
    invoke-static {p12, p5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p2, p0, Lfwi;->e:Lfwr;

    .line 60
    .line 61
    iput-object p3, p0, Lfwi;->f:Lfwp;

    .line 62
    .line 63
    iput-object p4, p0, Lfwi;->g:Lfwq;

    .line 64
    .line 65
    iput-object p8, p0, Lfwi;->h:Lokh;

    .line 66
    .line 67
    iput-object p9, p0, Lfwi;->n:Lnzn;

    .line 68
    .line 69
    iput-object p12, p0, Lfwi;->i:Ldqg;

    .line 70
    .line 71
    new-instance p2, Landroid/util/LruCache;

    .line 72
    .line 73
    const/16 p3, 0x14

    .line 74
    .line 75
    invoke-direct {p2, p3}, Landroid/util/LruCache;-><init>(I)V

    .line 76
    .line 77
    .line 78
    iput-object p2, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 79
    .line 80
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 81
    .line 82
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object p2, p0, Lfwi;->k:Ljava/util/Map;

    .line 86
    .line 87
    const-class p2, Ldpu;

    .line 88
    .line 89
    invoke-static {p2}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    iput-object p2, p0, Lfwi;->l:Ljava/util/Set;

    .line 94
    .line 95
    invoke-virtual {p7}, Lfvz;->f()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    check-cast p2, Lfvw;

    .line 100
    .line 101
    iget-boolean p2, p2, Lfvw;->b:Z

    .line 102
    .line 103
    iput-boolean p2, p0, Lfwi;->b:Z

    .line 104
    .line 105
    invoke-virtual {p7}, Lfvz;->f()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    check-cast p2, Lfvw;

    .line 110
    .line 111
    iget-wide p2, p2, Lfvw;->c:J

    .line 112
    .line 113
    iput-wide p2, p0, Lfwi;->c:J

    .line 114
    .line 115
    new-instance p2, Lfwb;

    .line 116
    .line 117
    invoke-direct {p2, p0}, Lfwb;-><init>(Lfwi;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p7, p2}, Lfvz;->g(Lhel;)V

    .line 121
    .line 122
    .line 123
    new-instance p2, Liyx;

    .line 124
    .line 125
    const-class p3, Ldpu;

    .line 126
    .line 127
    const/4 p4, 0x0

    .line 128
    invoke-direct {p2, p3, p0, p4}, Liyx;-><init>(Ljava/lang/Class;Ljad;Ljay;)V

    .line 129
    .line 130
    .line 131
    sget-object p3, Lfwi;->d:Llph;

    .line 132
    .line 133
    const-string p4, "ConversationFragmentWriter"

    .line 134
    .line 135
    invoke-static {p3, p4}, Lfye;->c(Llph;Ljava/lang/String;)Loft;

    .line 136
    .line 137
    .line 138
    move-result-object p3

    .line 139
    invoke-interface {p1, p2, p3}, Liys;->b(Liyx;Loft;)Liyt;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    check-cast p1, Ldpu;

    .line 144
    .line 145
    iput-object p1, p0, Lfwi;->m:Ldpu;

    .line 146
    .line 147
    return-void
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

.method private final h(Lfvg;Lfvu;Lfvl;Ljava/util/List;Lfwd;Lj$/time/Instant;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v12, p2

    .line 6
    .line 7
    move-object/from16 v13, p3

    .line 8
    .line 9
    move-object/from16 v14, p5

    .line 10
    .line 11
    invoke-virtual/range {p5 .. p5}, Lfwd;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const-string v3, "pecan inConversation"

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    if-eq v2, v4, :cond_1

    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    if-eq v2, v5, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lfvg;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-static {v3, v2}, Landroid/os/Trace;->endAsyncSection(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lfvg;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-static {v3, v2}, Landroid/os/Trace;->beginAsyncSection(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    :goto_0
    new-instance v15, Lfww;

    .line 40
    .line 41
    sget-object v7, Lfvc;->c:Lfvc;

    .line 42
    .line 43
    invoke-static/range {p1 .. p1}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    invoke-virtual/range {p5 .. p5}, Lfwd;->ordinal()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eq v2, v4, :cond_4

    .line 52
    .line 53
    const/4 v3, 0x2

    .line 54
    if-eq v2, v3, :cond_3

    .line 55
    .line 56
    const/4 v3, 0x3

    .line 57
    if-eq v2, v3, :cond_2

    .line 58
    .line 59
    sget-object v2, Lfvv;->g:Lfvv;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    sget-object v2, Lfvv;->i:Lfvv;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    sget-object v2, Lfvv;->h:Lfvv;

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    sget-object v2, Lfvv;->b:Lfvv;

    .line 69
    .line 70
    :goto_1
    move-object v9, v2

    .line 71
    const/4 v5, 0x0

    .line 72
    const/4 v11, 0x1

    .line 73
    move-object v2, v15

    .line 74
    move-object/from16 v3, p2

    .line 75
    .line 76
    move-object/from16 v4, p4

    .line 77
    .line 78
    move-object/from16 v6, p3

    .line 79
    .line 80
    move-object/from16 v10, p6

    .line 81
    .line 82
    invoke-direct/range {v2 .. v11}, Lfww;-><init>(Lfvu;Ljava/util/List;ZLfvl;Lfvc;Ljava/util/Set;Lfvv;Lj$/time/Instant;I)V

    .line 83
    .line 84
    .line 85
    sget-object v8, Lfwi;->d:Llph;

    .line 86
    .line 87
    invoke-virtual {v8}, Llpf;->l()Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    sget-object v9, Lfwi;->a:Ljava/lang/String;

    .line 92
    .line 93
    const-string v3, "[%s][dispatchConversationActivityEvent] [%s]"

    .line 94
    .line 95
    invoke-interface {v2, v3, v9, v15}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object v2, v0, Lfwi;->m:Ldpu;

    .line 99
    .line 100
    if-eqz v2, :cond_5

    .line 101
    .line 102
    invoke-interface {v2, v15}, Ldpu;->a(Lfww;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    sget-object v2, Lfwd;->d:Lfwd;

    .line 106
    .line 107
    if-ne v14, v2, :cond_6

    .line 108
    .line 109
    sget-object v2, Lfwd;->b:Lfwd;

    .line 110
    .line 111
    move-object v5, v2

    .line 112
    goto :goto_2

    .line 113
    :cond_6
    move-object v5, v14

    .line 114
    :goto_2
    iget-object v2, v0, Lfwi;->j:Landroid/util/LruCache;

    .line 115
    .line 116
    invoke-virtual {v2, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    move-object v10, v2

    .line 121
    check-cast v10, Lfwc;

    .line 122
    .line 123
    sget-object v2, Lfwd;->b:Lfwd;

    .line 124
    .line 125
    if-eq v14, v2, :cond_8

    .line 126
    .line 127
    if-eqz v10, :cond_7

    .line 128
    .line 129
    iget-object v2, v10, Lfwc;->b:Lfvl;

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_7
    const/4 v2, 0x0

    .line 133
    :goto_3
    invoke-static {v13, v2}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-nez v2, :cond_8

    .line 138
    .line 139
    invoke-virtual {v8}, Llns;->h()Lloq;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v2, Llpe;

    .line 144
    .line 145
    const-string v3, "[%s][dispatchConversationActivityEvent] inconsistent thread ids"

    .line 146
    .line 147
    invoke-interface {v2, v3, v9}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    :cond_8
    iget-object v3, v1, Lfvg;->a:Ljava/lang/String;

    .line 151
    .line 152
    iget-object v6, v10, Lfwc;->d:Lfww;

    .line 153
    .line 154
    new-instance v11, Lfwc;

    .line 155
    .line 156
    move-object v2, v11

    .line 157
    move-object/from16 v4, p3

    .line 158
    .line 159
    move-object/from16 v7, p6

    .line 160
    .line 161
    invoke-direct/range {v2 .. v7}, Lfwc;-><init>(Ljava/lang/String;Lfvl;Lfwd;Lfww;Lj$/time/Instant;)V

    .line 162
    .line 163
    .line 164
    iget-object v2, v0, Lfwi;->j:Landroid/util/LruCache;

    .line 165
    .line 166
    invoke-virtual {v2, v1, v11}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    sget-object v1, Lfwd;->b:Lfwd;

    .line 170
    .line 171
    if-ne v14, v1, :cond_a

    .line 172
    .line 173
    if-eqz v10, :cond_a

    .line 174
    .line 175
    iget-object v1, v10, Lfwc;->b:Lfvl;

    .line 176
    .line 177
    invoke-static {v13, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-eqz v1, :cond_a

    .line 182
    .line 183
    iget-object v1, v10, Lfwc;->f:Ljava/util/List;

    .line 184
    .line 185
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    const-string v2, "instant(...)"

    .line 190
    .line 191
    if-nez v1, :cond_9

    .line 192
    .line 193
    invoke-virtual {v8}, Llpf;->l()Lloq;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    iget-object v3, v10, Lfwc;->f:Ljava/util/List;

    .line 198
    .line 199
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    const-string v4, "[%s][onConversationTurn] Post-exited buffered events detected, replaying buffered %s event for package %s."

    .line 208
    .line 209
    invoke-interface {v1, v4, v9, v3, v12}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    iget-object v1, v10, Lfwc;->f:Ljava/util/List;

    .line 213
    .line 214
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    if-eqz v3, :cond_a

    .line 223
    .line 224
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    move-object v4, v3

    .line 229
    check-cast v4, Lfww;

    .line 230
    .line 231
    iget-object v3, v12, Lfvu;->a:Ljava/lang/String;

    .line 232
    .line 233
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 234
    .line 235
    .line 236
    move-result-object v8

    .line 237
    invoke-static {v8, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    const/16 v9, 0xff

    .line 241
    .line 242
    const/4 v5, 0x0

    .line 243
    const/4 v6, 0x0

    .line 244
    const/4 v7, 0x0

    .line 245
    invoke-static/range {v4 .. v9}, Lfww;->b(Lfww;Ljava/util/List;ZLfvl;Lj$/time/Instant;I)Lfww;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    invoke-direct {v0, v3, v4}, Lfwi;->i(Ljava/lang/String;Lfww;)V

    .line 250
    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_9
    iget-object v1, v10, Lfwc;->d:Lfww;

    .line 254
    .line 255
    iget-object v1, v1, Lfww;->c:Ljava/util/List;

    .line 256
    .line 257
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-nez v1, :cond_a

    .line 262
    .line 263
    iget-object v1, v10, Lfwc;->d:Lfww;

    .line 264
    .line 265
    iget-object v1, v1, Lfww;->e:Lfvl;

    .line 266
    .line 267
    invoke-static {v1, v13}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-eqz v1, :cond_a

    .line 272
    .line 273
    invoke-virtual {v8}, Llpf;->l()Lloq;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    const-string v3, "[%s][onConversationTurn] Restore previous messages after re-entering"

    .line 278
    .line 279
    invoke-interface {v1, v3, v9}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    iget-object v1, v12, Lfvu;->a:Ljava/lang/String;

    .line 283
    .line 284
    iget-object v3, v10, Lfwc;->d:Lfww;

    .line 285
    .line 286
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    invoke-static {v4, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    const/16 v2, 0xff

    .line 294
    .line 295
    const/4 v5, 0x0

    .line 296
    const/4 v6, 0x0

    .line 297
    const/4 v7, 0x0

    .line 298
    move-object/from16 p1, v3

    .line 299
    .line 300
    move-object/from16 p2, v5

    .line 301
    .line 302
    move/from16 p3, v6

    .line 303
    .line 304
    move-object/from16 p4, v7

    .line 305
    .line 306
    move-object/from16 p5, v4

    .line 307
    .line 308
    move/from16 p6, v2

    .line 309
    .line 310
    invoke-static/range {p1 .. p6}, Lfww;->b(Lfww;Ljava/util/List;ZLfvl;Lj$/time/Instant;I)Lfww;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    invoke-direct {v0, v1, v2}, Lfwi;->i(Ljava/lang/String;Lfww;)V

    .line 315
    .line 316
    .line 317
    :cond_a
    sget-object v0, Lfwi;->d:Llph;

    .line 318
    .line 319
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    const-string v1, "[%s][dispatchConversationActivityEvent] current session state  [%s]"

    .line 324
    .line 325
    sget-object v2, Lfwi;->a:Ljava/lang/String;

    .line 326
    .line 327
    invoke-interface {v0, v1, v2, v11}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    return-void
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
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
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
.end method

.method private final declared-synchronized i(Ljava/lang/String;Lfww;)V
    .locals 10

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p2}, Lfwi;->l(Lfww;)Lfvg;

    .line 3
    .line 4
    .line 5
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    iget-object v1, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lfwc;

    .line 17
    .line 18
    if-eqz v1, :cond_4

    .line 19
    .line 20
    invoke-virtual {v1}, Lfwc;->a()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x1

    .line 25
    if-ne v2, v3, :cond_4

    .line 26
    .line 27
    iget-object v2, p0, Lfwi;->m:Ldpu;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-interface {v2, p2}, Ldpu;->a(Lfww;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    sget-object v2, Lfwi;->d:Llph;

    .line 35
    .line 36
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iget-object v4, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 41
    .line 42
    sget-object v9, Lfwi;->a:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v4, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    const-string v4, "[%s][dispatchConversationFragmentOnActiveSessions] dispatched conversation event from [%s] to active session. \n Session State : [%s] \n ConversationFragment : [%s]."

    .line 49
    .line 50
    move-object v5, v9

    .line 51
    move-object v6, p1

    .line 52
    move-object v8, p2

    .line 53
    invoke-interface/range {v3 .. v8}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p2, Lfww;->e:Lfvl;

    .line 57
    .line 58
    iget-object v3, v1, Lfwc;->b:Lfvl;

    .line 59
    .line 60
    invoke-static {p1, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Llpe;

    .line 71
    .line 72
    const-string v2, "[%s][dispatchConversationFragmentOnActiveSessions] inconsistent thread ids"

    .line 73
    .line 74
    invoke-interface {p1, v2, v9}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    iget-object p1, p2, Lfww;->c:Ljava/util/List;

    .line 78
    .line 79
    new-instance v3, Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-static {p1}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    const/4 v8, 0x0

    .line 97
    if-eqz v2, :cond_3

    .line 98
    .line 99
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Lfxj;

    .line 104
    .line 105
    const/16 v4, 0x7df

    .line 106
    .line 107
    invoke-static {v2, v8, v4}, Lfxj;->c(Lfxj;Ljava/lang/String;I)Lfxj;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    const/4 v6, 0x0

    .line 116
    const/16 v7, 0x1fb

    .line 117
    .line 118
    const/4 v4, 0x0

    .line 119
    const/4 v5, 0x0

    .line 120
    move-object v2, p2

    .line 121
    invoke-static/range {v2 .. v7}, Lfww;->b(Lfww;Ljava/util/List;ZLfvl;Lj$/time/Instant;I)Lfww;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    const/16 p2, 0x37

    .line 126
    .line 127
    invoke-static {v1, p1, v8, p2}, Lfwc;->b(Lfwc;Lfww;Ljava/util/List;I)Lfwc;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iget-object p2, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 132
    .line 133
    invoke-virtual {p2, v0, p1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 134
    .line 135
    .line 136
    monitor-exit p0

    .line 137
    return-void

    .line 138
    :cond_4
    :try_start_2
    iget-object v1, p0, Lfwi;->n:Lnzn;

    .line 139
    .line 140
    sget-object v2, Lfwf;->a:Lfwf;

    .line 141
    .line 142
    invoke-virtual {v1, v2}, Lnzn;->F(Lofi;)V

    .line 143
    .line 144
    .line 145
    sget-object v1, Lfwi;->d:Llph;

    .line 146
    .line 147
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    iget-object v1, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 152
    .line 153
    sget-object v4, Lfwi;->a:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v1, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    const-string v3, "[%s][dispatchConversationFragmentOnActiveSessions] illegal state detected, skip dispatching conversation fragment from [%s] to inactive session. \n Session State : [%s] \n ConversationFragment : [%s]."

    .line 160
    .line 161
    move-object v5, p1

    .line 162
    move-object v7, p2

    .line 163
    invoke-interface/range {v2 .. v7}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 164
    .line 165
    .line 166
    monitor-exit p0

    .line 167
    return-void

    .line 168
    :catchall_0
    move-exception p1

    .line 169
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 170
    throw p1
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
.end method

.method private final j(Lfvg;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lfwi;->k:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lolm;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Lokl;->o(Lolm;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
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

.method private final k(Lfvg;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lfwc;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lfwc;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    iget-object v6, v0, Lfwc;->b:Lfvl;

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    iget-object v5, v0, Lfwc;->g:Lfvu;

    .line 23
    .line 24
    iget-object v1, v0, Lfwc;->d:Lfww;

    .line 25
    .line 26
    invoke-static {v1}, Lfwi;->m(Lfww;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    sget-object v8, Lfwd;->e:Lfwd;

    .line 31
    .line 32
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    const-string v1, "instant(...)"

    .line 37
    .line 38
    invoke-static {v9, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    move-object v3, p0

    .line 42
    move-object v4, p1

    .line 43
    invoke-direct/range {v3 .. v9}, Lfwi;->h(Lfvg;Lfvu;Lfvl;Ljava/util/List;Lfwd;Lj$/time/Instant;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    sget-object v1, Lfwi;->d:Llph;

    .line 47
    .line 48
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-string v2, "[%s] resetConversationSession for session [%s], last session state: \n | %s"

    .line 53
    .line 54
    sget-object v3, Lfwi;->a:Ljava/lang/String;

    .line 55
    .line 56
    invoke-interface {v1, v2, v3, p1, v0}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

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

.method private static final l(Lfww;)Lfvg;
    .locals 6

    .line 1
    iget-object v0, p0, Lfww;->g:Ljava/util/Set;

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    move-object v3, v2

    .line 28
    check-cast v3, Lfvj;

    .line 29
    .line 30
    const-class v4, Lfvg;

    .line 31
    .line 32
    invoke-virtual {v4, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    const/4 v3, 0x0

    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Lfvj;

    .line 63
    .line 64
    const/4 v4, 0x1

    .line 65
    instance-of v5, v2, Lfvj;

    .line 66
    .line 67
    if-eq v4, v5, :cond_3

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    move-object v3, v2

    .line 71
    :goto_2
    if-eqz v3, :cond_2

    .line 72
    .line 73
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    invoke-static {v0}, Lobr;->ai(Ljava/util/List;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lfvj;

    .line 82
    .line 83
    check-cast v0, Lfvg;

    .line 84
    .line 85
    if-nez v0, :cond_5

    .line 86
    .line 87
    sget-object v0, Lfwi;->d:Llph;

    .line 88
    .line 89
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Llpe;

    .line 94
    .line 95
    iget-object p0, p0, Lfww;->a:Lfvk;

    .line 96
    .line 97
    const-string v1, "[%s] Null conversationSessionId for [%s]"

    .line 98
    .line 99
    sget-object v2, Lfwi;->a:Ljava/lang/String;

    .line 100
    .line 101
    invoke-interface {v0, v1, v2, p0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    return-object v3

    .line 105
    :cond_5
    return-object v0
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
.end method

.method private static final m(Lfww;)Ljava/util/List;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lfww;->c:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    move-object v3, v2

    .line 28
    check-cast v3, Lfxj;

    .line 29
    .line 30
    iget-object v3, v3, Lfxj;->b:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-static {v1}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lfxj;

    .line 66
    .line 67
    const-string v2, ""

    .line 68
    .line 69
    const/16 v3, 0x4d7

    .line 70
    .line 71
    invoke-static {v1, v2, v3}, Lfxj;->c(Lfxj;Ljava/lang/String;I)Lfxj;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {p0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    return-object p0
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
.end method


# virtual methods
.method public final a(Landroid/view/contentcapture/DataRemovalRequest;)V
    .locals 6

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/contentcapture/DataRemovalRequest;->getPackageName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getPackageName(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/util/LruCache;->snapshot()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    move-object v5, v4

    .line 45
    check-cast v5, Lfvg;

    .line 46
    .line 47
    iget-object v5, v5, Lfvg;->b:Landroid/content/ComponentName;

    .line 48
    .line 49
    invoke-virtual {v5}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-static {v5, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_0

    .line 58
    .line 59
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    sget-object v2, Lfwi;->d:Llph;

    .line 70
    .line 71
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    check-cast v2, Llpe;

    .line 76
    .line 77
    const-string v3, "Did not reset the conversation session for %s"

    .line 78
    .line 79
    invoke-interface {v2, v3, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_3

    .line 92
    .line 93
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    const-string v3, "next(...)"

    .line 98
    .line 99
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    check-cast v2, Lfvg;

    .line 103
    .line 104
    invoke-direct {p0, v2}, Lfwi;->k(Lfvg;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_3
    :goto_2
    iget-object p0, p0, Lfwi;->i:Ldqg;

    .line 109
    .line 110
    invoke-virtual {p1}, Landroid/view/contentcapture/DataRemovalRequest;->getPackageName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p1, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-static {p0, p1}, Ldoz;->a(Ldqg;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    return-void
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
.end method

.method public final b(Lfvg;Lfww;Loei;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, Lfwe;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lfwe;

    .line 7
    .line 8
    iget v1, v0, Lfwe;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lfwe;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lfwe;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lfwe;-><init>(Lfwi;Loei;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lfwe;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Loeq;->a:Loeq;

    .line 28
    .line 29
    iget v2, v0, Lfwe;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p2, v0, Lfwe;->f:Lfww;

    .line 37
    .line 38
    iget-object p1, v0, Lfwe;->e:Lfvg;

    .line 39
    .line 40
    iget-object p0, v0, Lfwe;->d:Lfwi;

    .line 41
    .line 42
    invoke-static {p3}, Lobr;->k(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Lobr;->k(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-wide v4, p0, Lfwi;->c:J

    .line 58
    .line 59
    iput-object p0, v0, Lfwe;->d:Lfwi;

    .line 60
    .line 61
    iput-object p1, v0, Lfwe;->e:Lfvg;

    .line 62
    .line 63
    iput-object p2, v0, Lfwe;->f:Lfww;

    .line 64
    .line 65
    iput v3, v0, Lfwe;->c:I

    .line 66
    .line 67
    invoke-static {v4, v5, v0}, Lokl;->e(JLoei;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    if-ne p3, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    sget-object p3, Lfwi;->d:Llph;

    .line 75
    .line 76
    invoke-virtual {p3}, Llpf;->l()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    const-string v0, "[%s][Scrolled] scrollDelay reached, CF : [%s]"

    .line 81
    .line 82
    sget-object v1, Lfwi;->a:Ljava/lang/String;

    .line 83
    .line 84
    invoke-interface {p3, v0, v1, p2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p1, Lfvg;->b:Landroid/content/ComponentName;

    .line 88
    .line 89
    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string p3, "getPackageName(...)"

    .line 94
    .line 95
    invoke-static {p1, p3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-direct {p0, p1, p2}, Lfwi;->i(Ljava/lang/String;Lfww;)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Locn;->a:Locn;

    .line 102
    .line 103
    return-object p0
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

.method public final synthetic c()Ljava/util/Set;
    .locals 0

    .line 1
    invoke-static {p0}, Lhjl;->x(Ljad;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final d()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lfwi;->l:Ljava/util/Set;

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

.method public final declared-synchronized e(Lgvp;)V
    .locals 23

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v1, v0, Lgvp;->a:Landroid/content/ComponentName;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-string v3, "getPackageName(...)"

    .line 13
    .line 14
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v3, Lfwi;->d:Llph;

    .line 18
    .line 19
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const-string v4, "[%s][onConversationEntered] [%s] [%s]"

    .line 24
    .line 25
    sget-object v5, Lfwi;->a:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v10, v0, Lgvp;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {v3, v4, v5, v2, v10}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance v3, Lfwh;

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    invoke-direct {v3, v2, v10, v4}, Lfwh;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    iget-object v5, v8, Lfwi;->n:Lnzn;

    .line 39
    .line 40
    invoke-virtual {v5, v3}, Lnzn;->F(Lofi;)V

    .line 41
    .line 42
    .line 43
    new-instance v3, Lfvg;

    .line 44
    .line 45
    invoke-static {v10}, Logo;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v3, v10, v1}, Lfvg;-><init>(Ljava/lang/String;Landroid/content/ComponentName;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v8, v3}, Lfwi;->j(Lfvg;)V

    .line 55
    .line 56
    .line 57
    iget-object v1, v8, Lfwi;->j:Landroid/util/LruCache;

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lfwc;

    .line 64
    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    invoke-virtual {v1}, Lfwc;->a()Z

    .line 68
    .line 69
    .line 70
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    if-eq v5, v4, :cond_0

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    monitor-exit p0

    .line 75
    return-void

    .line 76
    :cond_1
    :goto_0
    const/4 v4, 0x0

    .line 77
    if-eqz v1, :cond_2

    .line 78
    .line 79
    :try_start_1
    iget-object v5, v1, Lfwc;->b:Lfvl;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    move-object v5, v4

    .line 83
    :goto_1
    if-eqz v1, :cond_3

    .line 84
    .line 85
    iget-object v4, v1, Lfwc;->d:Lfww;

    .line 86
    .line 87
    :cond_3
    if-eqz v5, :cond_5

    .line 88
    .line 89
    if-eqz v4, :cond_5

    .line 90
    .line 91
    iget-object v1, v4, Lfww;->e:Lfvl;

    .line 92
    .line 93
    invoke-static {v1, v5}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_4

    .line 98
    .line 99
    invoke-static {v4}, Lfwi;->m(Lfww;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    goto :goto_2

    .line 104
    :cond_4
    sget-object v1, Lodc;->a:Lodc;

    .line 105
    .line 106
    :goto_2
    move-object v6, v1

    .line 107
    new-instance v4, Lfvu;

    .line 108
    .line 109
    invoke-direct {v4, v2}, Lfvu;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iget-object v7, v0, Lgvp;->d:Lj$/time/Instant;

    .line 113
    .line 114
    const-string v0, "timestamp(...)"

    .line 115
    .line 116
    sget-object v9, Lfwd;->b:Lfwd;

    .line 117
    .line 118
    invoke-static {v7, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    move-object/from16 v1, p0

    .line 122
    .line 123
    move-object v2, v3

    .line 124
    move-object v3, v4

    .line 125
    move-object v4, v5

    .line 126
    move-object v5, v6

    .line 127
    move-object v6, v9

    .line 128
    invoke-direct/range {v1 .. v7}, Lfwi;->h(Lfvg;Lfvu;Lfvl;Ljava/util/List;Lfwd;Lj$/time/Instant;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 129
    .line 130
    .line 131
    monitor-exit p0

    .line 132
    return-void

    .line 133
    :cond_5
    :try_start_2
    iget-object v1, v8, Lfwi;->j:Landroid/util/LruCache;

    .line 134
    .line 135
    new-instance v4, Lfwc;

    .line 136
    .line 137
    sget-object v12, Lfwd;->a:Lfwd;

    .line 138
    .line 139
    new-instance v5, Lfww;

    .line 140
    .line 141
    new-instance v14, Lfvu;

    .line 142
    .line 143
    invoke-direct {v14, v2}, Lfvu;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    sget-object v15, Lodc;->a:Lodc;

    .line 147
    .line 148
    const/16 v21, 0x0

    .line 149
    .line 150
    const/16 v22, 0x1f1

    .line 151
    .line 152
    const/16 v16, 0x0

    .line 153
    .line 154
    const/16 v17, 0x0

    .line 155
    .line 156
    const/16 v18, 0x0

    .line 157
    .line 158
    const/16 v19, 0x0

    .line 159
    .line 160
    const/16 v20, 0x0

    .line 161
    .line 162
    move-object v13, v5

    .line 163
    invoke-direct/range {v13 .. v22}, Lfww;-><init>(Lfvu;Ljava/util/List;ZLfvl;Lfvc;Ljava/util/Set;Lfvv;Lj$/time/Instant;I)V

    .line 164
    .line 165
    .line 166
    iget-object v14, v0, Lgvp;->d:Lj$/time/Instant;

    .line 167
    .line 168
    const-string v0, "timestamp(...)"

    .line 169
    .line 170
    invoke-static {v14, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    const/4 v11, 0x0

    .line 174
    move-object v9, v4

    .line 175
    move-object v13, v5

    .line 176
    invoke-direct/range {v9 .. v14}, Lfwc;-><init>(Ljava/lang/String;Lfvl;Lfwd;Lfww;Lj$/time/Instant;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v3, v4}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 180
    .line 181
    .line 182
    monitor-exit p0

    .line 183
    return-void

    .line 184
    :catchall_0
    move-exception v0

    .line 185
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 186
    throw v0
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

.method public final declared-synchronized f(Lgvp;Lgvw;Z)V
    .locals 10

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v1, "exitReason"

    .line 3
    .line 4
    invoke-static {p2, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p1, Lgvp;->a:Landroid/content/ComponentName;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const-string v2, "getPackageName(...)"

    .line 14
    .line 15
    invoke-static {v3, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    invoke-static {v3}, Logy;->v(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    iget-object v2, p0, Lfwi;->i:Ldqg;

    .line 27
    .line 28
    invoke-static {v2, v3}, Ldoz;->a(Ldqg;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v4, p1, Lgvp;->b:Ljava/lang/String;

    .line 32
    .line 33
    new-instance v6, Lfvg;

    .line 34
    .line 35
    invoke-static {v4}, Logo;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v6, v4, v1}, Lfvg;-><init>(Ljava/lang/String;Landroid/content/ComponentName;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0, v6}, Lfwi;->j(Lfvg;)V

    .line 45
    .line 46
    .line 47
    sget-object v1, Lgvw;->a:Lgvw;

    .line 48
    .line 49
    if-eq p2, v1, :cond_1

    .line 50
    .line 51
    sget-object v0, Lfwi;->d:Llph;

    .line 52
    .line 53
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "[%s][onConversationExited] [%s] [%s] exitReason (%s), resetConversationSession"

    .line 58
    .line 59
    sget-object v2, Lfwi;->a:Ljava/lang/String;

    .line 60
    .line 61
    move-object v5, p2

    .line 62
    invoke-interface/range {v0 .. v5}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-direct {p0, v6}, Lfwi;->k(Lfvg;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return-void

    .line 70
    :cond_1
    :try_start_1
    sget-object v1, Lfwi;->d:Llph;

    .line 71
    .line 72
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    const-string v5, "[%s][onConversationExited] [%s] [%s]"

    .line 77
    .line 78
    sget-object v7, Lfwi;->a:Ljava/lang/String;

    .line 79
    .line 80
    invoke-interface {v2, v5, v7, v3, v4}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object v2, p0, Lfwi;->n:Lnzn;

    .line 84
    .line 85
    new-instance v5, Lfwh;

    .line 86
    .line 87
    const/4 v8, 0x0

    .line 88
    invoke-direct {v5, v3, v4, v8}, Lfwh;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, v5}, Lnzn;->F(Lofi;)V

    .line 92
    .line 93
    .line 94
    iget-object v2, p0, Lfwi;->j:Landroid/util/LruCache;

    .line 95
    .line 96
    invoke-virtual {v2, v6}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    check-cast v2, Lfwc;

    .line 101
    .line 102
    if-nez v2, :cond_2

    .line 103
    .line 104
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Llpe;

    .line 109
    .line 110
    const-string v1, "[%s] [onConversationExited] Invalid State ERROR: current state is null."

    .line 111
    .line 112
    invoke-interface {v0, v1, v7}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    .line 114
    .line 115
    monitor-exit p0

    .line 116
    return-void

    .line 117
    :cond_2
    :try_start_2
    invoke-virtual {v2}, Lfwc;->a()Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_4

    .line 122
    .line 123
    iget-object v4, v2, Lfwc;->b:Lfvl;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 124
    .line 125
    if-nez v4, :cond_3

    .line 126
    .line 127
    monitor-exit p0

    .line 128
    return-void

    .line 129
    :cond_3
    :try_start_3
    new-instance v5, Lfvu;

    .line 130
    .line 131
    invoke-direct {v5, v3}, Lfvu;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object v1, v2, Lfwc;->d:Lfww;

    .line 135
    .line 136
    iget-object v7, p1, Lgvp;->d:Lj$/time/Instant;

    .line 137
    .line 138
    const-string v0, "timestamp(...)"

    .line 139
    .line 140
    invoke-static {v1}, Lfwi;->m(Lfww;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    sget-object v9, Lfwd;->e:Lfwd;

    .line 145
    .line 146
    invoke-static {v7, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    move-object v1, p0

    .line 150
    move-object v2, v6

    .line 151
    move-object v3, v5

    .line 152
    move-object v5, v8

    .line 153
    move-object v6, v9

    .line 154
    invoke-direct/range {v1 .. v7}, Lfwi;->h(Lfvg;Lfvu;Lfvl;Ljava/util/List;Lfwd;Lj$/time/Instant;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 155
    .line 156
    .line 157
    monitor-exit p0

    .line 158
    return-void

    .line 159
    :cond_4
    :try_start_4
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    check-cast v0, Llpe;

    .line 164
    .line 165
    const-string v1, "[%s] [onConversationExited] Current session is not active"

    .line 166
    .line 167
    invoke-interface {v0, v1, v7}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 168
    .line 169
    .line 170
    monitor-exit p0

    .line 171
    return-void

    .line 172
    :catchall_0
    move-exception v0

    .line 173
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 174
    throw v0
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

.method public final declared-synchronized g(Lgvp;Ljava/util/List;ZZ)V
    .locals 45

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    sget-object v1, Lfwi;->d:Llph;

    .line 7
    .line 8
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v10

    .line 12
    const-string v11, "Received : [%s][onConversationTurn] %s] [NewMessage : %s] [Scroll %s] [Needs Revision %s],[GroupChat %s],[vcSessionId : %s] [ActivityID: %s][LocusId %s][ComponentName %s]"

    .line 13
    .line 14
    sget-object v2, Lfwi;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual/range {p1 .. p1}, Lgvp;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v13

    .line 20
    invoke-static/range {p3 .. p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object v14

    .line 24
    invoke-static/range {p4 .. p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v15

    .line 28
    iget-boolean v3, v9, Lgvp;->g:Z

    .line 29
    .line 30
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object v16

    .line 34
    iget-boolean v3, v9, Lgvp;->f:Z

    .line 35
    .line 36
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v17

    .line 40
    iget-object v3, v9, Lgvp;->b:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v4, v9, Lgvp;->e:Lbqh;

    .line 43
    .line 44
    iget-object v5, v9, Lgvp;->c:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v6, v9, Lgvp;->a:Landroid/content/ComponentName;

    .line 47
    .line 48
    move-object v12, v2

    .line 49
    move-object/from16 v18, v3

    .line 50
    .line 51
    move-object/from16 v19, v4

    .line 52
    .line 53
    move-object/from16 v20, v5

    .line 54
    .line 55
    move-object/from16 v21, v6

    .line 56
    .line 57
    invoke-interface/range {v10 .. v21}, Llpe;->Q(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-interface/range {p2 .. p2}, Ljava/util/Collection;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_0

    .line 65
    .line 66
    goto/16 :goto_36

    .line 67
    .line 68
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lgvp;->b()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v10

    .line 72
    iget-object v3, v9, Lgvp;->b:Ljava/lang/String;

    .line 73
    .line 74
    const-string v4, "vcSessionId(...)"

    .line 75
    .line 76
    new-instance v11, Lfvg;

    .line 77
    .line 78
    invoke-static {v3, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v4, v9, Lgvp;->a:Landroid/content/ComponentName;

    .line 82
    .line 83
    const-string v5, "componentName(...)"

    .line 84
    .line 85
    invoke-static {v4, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-direct {v11, v3, v4}, Lfvg;-><init>(Ljava/lang/String;Landroid/content/ComponentName;)V

    .line 89
    .line 90
    .line 91
    iget-object v3, v8, Lfwi;->j:Landroid/util/LruCache;

    .line 92
    .line 93
    invoke-virtual {v3, v11}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    move-object v12, v3

    .line 98
    check-cast v12, Lfwc;

    .line 99
    .line 100
    if-nez v12, :cond_1

    .line 101
    .line 102
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    const-string v3, "[%s] Received onConversationTurn event with null currentSessionState for package [%s], skip processing"

    .line 107
    .line 108
    invoke-interface {v1, v3, v2, v10}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 109
    .line 110
    .line 111
    monitor-exit p0

    .line 112
    return-void

    .line 113
    :cond_1
    :try_start_1
    iget-object v3, v9, Lgvp;->b:Ljava/lang/String;

    .line 114
    .line 115
    iget-object v4, v12, Lfwc;->a:Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {v4, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-nez v3, :cond_2

    .line 122
    .line 123
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    iget-object v4, v12, Lfwc;->c:Lfwd;

    .line 128
    .line 129
    iget-object v5, v12, Lfwc;->a:Ljava/lang/String;

    .line 130
    .line 131
    iget-object v6, v9, Lgvp;->b:Ljava/lang/String;

    .line 132
    .line 133
    const-string v7, "[current state %s] [current session id %s] [capture session id %s]"

    .line 134
    .line 135
    invoke-interface {v3, v7, v4, v5, v6}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    check-cast v1, Llpe;

    .line 143
    .line 144
    const-string v3, "[%s][onConversationTurn] Invalid state detected, ignoring and returning."

    .line 145
    .line 146
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-direct {v8, v11}, Lfwi;->k(Lfvg;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 150
    .line 151
    .line 152
    monitor-exit p0

    .line 153
    return-void

    .line 154
    :cond_2
    const/4 v1, 0x2

    .line 155
    if-nez p3, :cond_3

    .line 156
    .line 157
    :try_start_2
    invoke-static/range {p2 .. p2}, Lobr;->ai(Ljava/util/List;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    check-cast v2, Lgvs;

    .line 162
    .line 163
    if-eqz v2, :cond_3

    .line 164
    .line 165
    iget v2, v2, Lgvs;->i:I

    .line 166
    .line 167
    if-eq v2, v1, :cond_5d

    .line 168
    .line 169
    :cond_3
    iget-boolean v2, v9, Lgvp;->g:Z

    .line 170
    .line 171
    const/4 v13, 0x0

    .line 172
    if-eqz v2, :cond_1c

    .line 173
    .line 174
    iget-object v2, v8, Lfwi;->g:Lfwq;

    .line 175
    .line 176
    new-instance v4, Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-static/range {p2 .. p2}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 183
    .line 184
    .line 185
    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    if-eqz v6, :cond_4

    .line 194
    .line 195
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    check-cast v6, Lgvs;

    .line 200
    .line 201
    iget-object v6, v6, Lgvs;->c:Lgvq;

    .line 202
    .line 203
    iget-object v6, v6, Lgvq;->c:Ljava/lang/String;

    .line 204
    .line 205
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    goto :goto_0

    .line 209
    :cond_4
    invoke-static {v4}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    iget-boolean v5, v9, Lgvp;->f:Z

    .line 214
    .line 215
    if-nez v5, :cond_d

    .line 216
    .line 217
    invoke-interface {v4}, Ljava/util/Set;->size()I

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-ne v5, v1, :cond_d

    .line 222
    .line 223
    move-object/from16 v5, p2

    .line 224
    .line 225
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    check-cast v6, Lgvs;

    .line 230
    .line 231
    iget-object v6, v6, Lgvs;->a:Lgvq;

    .line 232
    .line 233
    iget-object v6, v6, Lgvq;->c:Ljava/lang/String;

    .line 234
    .line 235
    invoke-interface {v4, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v7

    .line 239
    if-eqz v7, :cond_d

    .line 240
    .line 241
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 246
    .line 247
    .line 248
    move-result v7

    .line 249
    if-eqz v7, :cond_c

    .line 250
    .line 251
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    move-object v15, v7

    .line 256
    check-cast v15, Ljava/lang/String;

    .line 257
    .line 258
    invoke-static {v15, v6}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v16

    .line 262
    if-nez v16, :cond_b

    .line 263
    .line 264
    sget-object v4, Lfwq;->a:Llph;

    .line 265
    .line 266
    invoke-virtual {v4}, Llpf;->l()Lloq;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    const-string v6, "[%s] Sender identified via Individual Chat"

    .line 271
    .line 272
    sget-object v14, Lfwq;->b:Ljava/lang/String;

    .line 273
    .line 274
    invoke-interface {v4, v6, v14}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual/range {p1 .. p1}, Lgvp;->b()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    const-string v6, "packageName(...)"

    .line 282
    .line 283
    invoke-static {v4, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-static {v15}, Logo;->b(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    iget-object v6, v2, Lfwq;->c:Ldqc;

    .line 290
    .line 291
    if-nez v6, :cond_5

    .line 292
    .line 293
    sget-object v2, Lfwq;->a:Llph;

    .line 294
    .line 295
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    check-cast v2, Llpe;

    .line 300
    .line 301
    const-string v4, "[%s] senderIDReader is null"

    .line 302
    .line 303
    sget-object v6, Lfwq;->b:Ljava/lang/String;

    .line 304
    .line 305
    invoke-interface {v2, v4, v6}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    goto/16 :goto_4

    .line 309
    .line 310
    :cond_5
    iget-object v14, v2, Lfwq;->d:Ldqd;

    .line 311
    .line 312
    if-nez v14, :cond_6

    .line 313
    .line 314
    sget-object v2, Lfwq;->a:Llph;

    .line 315
    .line 316
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    check-cast v2, Llpe;

    .line 321
    .line 322
    const-string v4, "[%s] senderIDWriter is null"

    .line 323
    .line 324
    sget-object v6, Lfwq;->b:Ljava/lang/String;

    .line 325
    .line 326
    invoke-interface {v2, v4, v6}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    goto :goto_4

    .line 330
    :cond_6
    invoke-interface {v6}, Ldqc;->a()Ljava/util/List;

    .line 331
    .line 332
    .line 333
    move-result-object v6

    .line 334
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 335
    .line 336
    .line 337
    move-result-object v6

    .line 338
    const/4 v14, 0x1

    .line 339
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 340
    .line 341
    .line 342
    move-result v17

    .line 343
    if-eqz v17, :cond_9

    .line 344
    .line 345
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v17

    .line 349
    move-object/from16 v1, v17

    .line 350
    .line 351
    check-cast v1, Lfws;

    .line 352
    .line 353
    iget-object v13, v1, Lfws;->a:Ljava/lang/String;

    .line 354
    .line 355
    invoke-static {v15, v13}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v13

    .line 359
    iget-boolean v3, v1, Lfws;->c:Z

    .line 360
    .line 361
    if-eq v13, v3, :cond_7

    .line 362
    .line 363
    iget-object v3, v1, Lfws;->a:Ljava/lang/String;

    .line 364
    .line 365
    iget-object v5, v1, Lfws;->b:Ljava/lang/String;

    .line 366
    .line 367
    iget-object v1, v1, Lfws;->d:Ljava/util/Set;

    .line 368
    .line 369
    move-object/from16 v20, v6

    .line 370
    .line 371
    new-instance v6, Lfws;

    .line 372
    .line 373
    invoke-direct {v6, v3, v5, v13, v1}, Lfws;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;)V

    .line 374
    .line 375
    .line 376
    sget-object v1, Lfwq;->a:Llph;

    .line 377
    .line 378
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    const-string v3, "[%s] Erroneous sender updated."

    .line 383
    .line 384
    sget-object v5, Lfwq;->b:Ljava/lang/String;

    .line 385
    .line 386
    invoke-interface {v1, v3, v5}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    iget-object v1, v2, Lfwq;->d:Ldqd;

    .line 390
    .line 391
    invoke-interface {v1}, Ldqd;->a()V

    .line 392
    .line 393
    .line 394
    goto :goto_3

    .line 395
    :cond_7
    move-object/from16 v20, v6

    .line 396
    .line 397
    :goto_3
    move-object/from16 v5, p2

    .line 398
    .line 399
    move-object/from16 v6, v20

    .line 400
    .line 401
    const/4 v1, 0x2

    .line 402
    if-eqz v13, :cond_8

    .line 403
    .line 404
    const/4 v13, 0x0

    .line 405
    const/4 v14, 0x0

    .line 406
    goto :goto_2

    .line 407
    :cond_8
    const/4 v13, 0x0

    .line 408
    goto :goto_2

    .line 409
    :cond_9
    if-eqz v14, :cond_a

    .line 410
    .line 411
    new-instance v1, Lfws;

    .line 412
    .line 413
    sget-object v3, Lode;->a:Lode;

    .line 414
    .line 415
    const/4 v5, 0x1

    .line 416
    invoke-direct {v1, v15, v4, v5, v3}, Lfws;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;)V

    .line 417
    .line 418
    .line 419
    iget-object v1, v2, Lfwq;->d:Ldqd;

    .line 420
    .line 421
    invoke-interface {v1}, Ldqd;->a()V

    .line 422
    .line 423
    .line 424
    :cond_a
    :goto_4
    move-object v1, v7

    .line 425
    check-cast v1, Ljava/lang/String;

    .line 426
    .line 427
    :goto_5
    move-object v13, v1

    .line 428
    goto/16 :goto_f

    .line 429
    .line 430
    :cond_b
    move-object/from16 v5, p2

    .line 431
    .line 432
    goto/16 :goto_1

    .line 433
    .line 434
    :cond_c
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 435
    .line 436
    const-string v2, "Collection contains no element matching the predicate."

    .line 437
    .line 438
    invoke-direct {v1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    throw v1

    .line 442
    :cond_d
    iget-object v1, v2, Lfwq;->c:Ldqc;

    .line 443
    .line 444
    if-eqz v1, :cond_1c

    .line 445
    .line 446
    invoke-virtual/range {p1 .. p1}, Lgvp;->b()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v2

    .line 450
    const-string v3, "packageName(...)"

    .line 451
    .line 452
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    invoke-interface {v1}, Ldqc;->a()Ljava/util/List;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    if-nez v1, :cond_e

    .line 460
    .line 461
    goto/16 :goto_e

    .line 462
    .line 463
    :cond_e
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 464
    .line 465
    .line 466
    move-result-object v2

    .line 467
    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 468
    .line 469
    .line 470
    move-result v3

    .line 471
    if-eqz v3, :cond_10

    .line 472
    .line 473
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v3

    .line 477
    move-object v4, v3

    .line 478
    check-cast v4, Lfws;

    .line 479
    .line 480
    iget-boolean v4, v4, Lfws;->c:Z

    .line 481
    .line 482
    if-eqz v4, :cond_f

    .line 483
    .line 484
    goto :goto_6

    .line 485
    :cond_10
    const/4 v3, 0x0

    .line 486
    :goto_6
    check-cast v3, Lfws;

    .line 487
    .line 488
    if-eqz v3, :cond_11

    .line 489
    .line 490
    iget-object v2, v3, Lfws;->a:Ljava/lang/String;

    .line 491
    .line 492
    if-eqz v2, :cond_11

    .line 493
    .line 494
    sget-object v1, Lfwq;->a:Llph;

    .line 495
    .line 496
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    const-string v3, "[%s] Sender identified via participant history"

    .line 501
    .line 502
    sget-object v4, Lfwq;->b:Ljava/lang/String;

    .line 503
    .line 504
    invoke-interface {v1, v3, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    move-object v13, v2

    .line 508
    goto/16 :goto_f

    .line 509
    .line 510
    :cond_11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 515
    .line 516
    .line 517
    move-result v3

    .line 518
    if-nez v3, :cond_12

    .line 519
    .line 520
    const/4 v3, 0x0

    .line 521
    goto :goto_9

    .line 522
    :cond_12
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v3

    .line 526
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 527
    .line 528
    .line 529
    move-result v4

    .line 530
    if-eqz v4, :cond_15

    .line 531
    .line 532
    move-object v4, v3

    .line 533
    check-cast v4, Lfws;

    .line 534
    .line 535
    iget-object v4, v4, Lfws;->d:Ljava/util/Set;

    .line 536
    .line 537
    invoke-interface {v4}, Ljava/util/Set;->size()I

    .line 538
    .line 539
    .line 540
    move-result v4

    .line 541
    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v5

    .line 545
    move-object v6, v5

    .line 546
    check-cast v6, Lfws;

    .line 547
    .line 548
    iget-object v6, v6, Lfws;->d:Ljava/util/Set;

    .line 549
    .line 550
    invoke-interface {v6}, Ljava/util/Set;->size()I

    .line 551
    .line 552
    .line 553
    move-result v6

    .line 554
    if-ge v4, v6, :cond_13

    .line 555
    .line 556
    move v7, v6

    .line 557
    goto :goto_8

    .line 558
    :cond_13
    move v7, v4

    .line 559
    :goto_8
    if-ge v4, v6, :cond_14

    .line 560
    .line 561
    move-object v3, v5

    .line 562
    :cond_14
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 563
    .line 564
    .line 565
    move-result v4

    .line 566
    if-eqz v4, :cond_15

    .line 567
    .line 568
    move v4, v7

    .line 569
    goto :goto_7

    .line 570
    :cond_15
    :goto_9
    check-cast v3, Lfws;

    .line 571
    .line 572
    if-eqz v3, :cond_16

    .line 573
    .line 574
    iget-object v2, v3, Lfws;->d:Ljava/util/Set;

    .line 575
    .line 576
    if-eqz v2, :cond_16

    .line 577
    .line 578
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 579
    .line 580
    .line 581
    move-result v2

    .line 582
    goto :goto_a

    .line 583
    :cond_16
    const/4 v2, 0x0

    .line 584
    :goto_a
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 585
    .line 586
    .line 587
    move-result-object v1

    .line 588
    const/4 v3, 0x0

    .line 589
    const/4 v4, 0x0

    .line 590
    :cond_17
    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 591
    .line 592
    .line 593
    move-result v5

    .line 594
    if-eqz v5, :cond_19

    .line 595
    .line 596
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v5

    .line 600
    move-object v6, v5

    .line 601
    check-cast v6, Lfws;

    .line 602
    .line 603
    iget-object v6, v6, Lfws;->d:Ljava/util/Set;

    .line 604
    .line 605
    invoke-interface {v6}, Ljava/util/Set;->size()I

    .line 606
    .line 607
    .line 608
    move-result v6

    .line 609
    if-ne v6, v2, :cond_17

    .line 610
    .line 611
    if-eqz v4, :cond_18

    .line 612
    .line 613
    goto :goto_c

    .line 614
    :cond_18
    move-object v3, v5

    .line 615
    const/4 v4, 0x1

    .line 616
    goto :goto_b

    .line 617
    :cond_19
    if-nez v4, :cond_1a

    .line 618
    .line 619
    :goto_c
    const/4 v3, 0x0

    .line 620
    :cond_1a
    check-cast v3, Lfws;

    .line 621
    .line 622
    if-eqz v3, :cond_1b

    .line 623
    .line 624
    iget-object v1, v3, Lfws;->a:Ljava/lang/String;

    .line 625
    .line 626
    if-eqz v1, :cond_1b

    .line 627
    .line 628
    const/4 v3, 0x1

    .line 629
    if-le v2, v3, :cond_1b

    .line 630
    .line 631
    goto :goto_d

    .line 632
    :cond_1b
    const/4 v1, 0x0

    .line 633
    :goto_d
    if-eqz v1, :cond_1c

    .line 634
    .line 635
    sget-object v2, Lfwq;->a:Llph;

    .line 636
    .line 637
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 638
    .line 639
    .line 640
    move-result-object v2

    .line 641
    const-string v3, "[%s] Sender identified via best guess"

    .line 642
    .line 643
    sget-object v4, Lfwq;->b:Ljava/lang/String;

    .line 644
    .line 645
    invoke-interface {v2, v3, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 646
    .line 647
    .line 648
    goto/16 :goto_5

    .line 649
    .line 650
    :cond_1c
    :goto_e
    const/4 v13, 0x0

    .line 651
    :goto_f
    new-instance v1, Ljava/util/ArrayList;

    .line 652
    .line 653
    invoke-static/range {p2 .. p2}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 654
    .line 655
    .line 656
    move-result v2

    .line 657
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 658
    .line 659
    .line 660
    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 661
    .line 662
    .line 663
    move-result-object v2

    .line 664
    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 665
    .line 666
    .line 667
    move-result v3

    .line 668
    const/4 v4, 0x4

    .line 669
    const/4 v14, 0x3

    .line 670
    if-eqz v3, :cond_22

    .line 671
    .line 672
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    move-result-object v3

    .line 676
    check-cast v3, Lgvs;

    .line 677
    .line 678
    iget-object v5, v3, Lgvs;->d:Lgvq;

    .line 679
    .line 680
    if-eqz v5, :cond_1d

    .line 681
    .line 682
    iget-object v6, v5, Lgvq;->b:Lj$/util/Optional;

    .line 683
    .line 684
    goto :goto_11

    .line 685
    :cond_1d
    const/4 v6, 0x0

    .line 686
    :goto_11
    if-eqz v6, :cond_1e

    .line 687
    .line 688
    iget-object v6, v5, Lgvq;->b:Lj$/util/Optional;

    .line 689
    .line 690
    invoke-virtual {v6}, Lj$/util/Optional;->isPresent()Z

    .line 691
    .line 692
    .line 693
    move-result v6

    .line 694
    if-eqz v6, :cond_1e

    .line 695
    .line 696
    iget-object v6, v5, Lgvq;->b:Lj$/util/Optional;

    .line 697
    .line 698
    invoke-virtual {v6}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 699
    .line 700
    .line 701
    iget-object v5, v5, Lgvq;->b:Lj$/util/Optional;

    .line 702
    .line 703
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 704
    .line 705
    .line 706
    move-result-object v5

    .line 707
    check-cast v5, Lhdg;

    .line 708
    .line 709
    iget-object v5, v5, Lhdg;->a:Lbqi;

    .line 710
    .line 711
    move-object/from16 v30, v5

    .line 712
    .line 713
    goto :goto_12

    .line 714
    :cond_1e
    const/16 v30, 0x0

    .line 715
    .line 716
    :goto_12
    if-eqz v13, :cond_1f

    .line 717
    .line 718
    iget-object v5, v3, Lgvs;->c:Lgvq;

    .line 719
    .line 720
    iget-object v5, v5, Lgvq;->c:Ljava/lang/String;

    .line 721
    .line 722
    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 723
    .line 724
    .line 725
    move-result v5

    .line 726
    goto :goto_13

    .line 727
    :cond_1f
    iget-boolean v5, v3, Lgvs;->e:Z

    .line 728
    .line 729
    :goto_13
    move/from16 v25, v5

    .line 730
    .line 731
    iget-boolean v5, v3, Lgvs;->f:Z

    .line 732
    .line 733
    if-eqz v5, :cond_20

    .line 734
    .line 735
    const/16 v31, 0x2

    .line 736
    .line 737
    goto :goto_14

    .line 738
    :cond_20
    if-eqz v25, :cond_21

    .line 739
    .line 740
    move/from16 v31, v14

    .line 741
    .line 742
    goto :goto_14

    .line 743
    :cond_21
    move/from16 v31, v4

    .line 744
    .line 745
    :goto_14
    iget-object v4, v3, Lgvs;->a:Lgvq;

    .line 746
    .line 747
    iget-object v4, v4, Lgvq;->c:Ljava/lang/String;

    .line 748
    .line 749
    new-instance v5, Lfxj;

    .line 750
    .line 751
    const-string v6, "value(...)"

    .line 752
    .line 753
    invoke-static {v4, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 754
    .line 755
    .line 756
    iget-object v6, v3, Lgvs;->c:Lgvq;

    .line 757
    .line 758
    iget-object v6, v6, Lgvq;->c:Ljava/lang/String;

    .line 759
    .line 760
    const-string v7, "value(...)"

    .line 761
    .line 762
    invoke-static {v6, v7}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 763
    .line 764
    .line 765
    iget-object v7, v3, Lgvs;->d:Lgvq;

    .line 766
    .line 767
    iget-object v7, v7, Lgvq;->c:Ljava/lang/String;

    .line 768
    .line 769
    const-string v14, "value(...)"

    .line 770
    .line 771
    invoke-static {v7, v14}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 772
    .line 773
    .line 774
    iget-object v14, v3, Lgvs;->b:Lgvq;

    .line 775
    .line 776
    iget-object v14, v14, Lgvq;->c:Ljava/lang/String;

    .line 777
    .line 778
    const-string v15, "value(...)"

    .line 779
    .line 780
    invoke-static {v14, v15}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    iget-object v15, v9, Lgvp;->d:Lj$/time/Instant;

    .line 784
    .line 785
    move-object/from16 v32, v2

    .line 786
    .line 787
    const-string v2, "timestamp(...)"

    .line 788
    .line 789
    invoke-static {v15, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 790
    .line 791
    .line 792
    iget-object v2, v8, Lfwi;->e:Lfwr;

    .line 793
    .line 794
    move-object/from16 v33, v10

    .line 795
    .line 796
    invoke-virtual/range {p1 .. p1}, Lgvp;->b()Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v10

    .line 800
    move-object/from16 v34, v13

    .line 801
    .line 802
    const-string v13, "packageName(...)"

    .line 803
    .line 804
    invoke-static {v10, v13}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 805
    .line 806
    .line 807
    const-string v13, "messageTurn"

    .line 808
    .line 809
    invoke-static {v3, v13}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 810
    .line 811
    .line 812
    const-string v13, "packageName"

    .line 813
    .line 814
    invoke-static {v10, v13}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 815
    .line 816
    .line 817
    iget-object v13, v3, Lgvs;->a:Lgvq;

    .line 818
    .line 819
    iget-object v13, v13, Lgvq;->c:Ljava/lang/String;

    .line 820
    .line 821
    move-object/from16 v35, v11

    .line 822
    .line 823
    iget-object v11, v3, Lgvs;->c:Lgvq;

    .line 824
    .line 825
    iget-object v11, v11, Lgvq;->c:Ljava/lang/String;

    .line 826
    .line 827
    move-object/from16 v36, v12

    .line 828
    .line 829
    iget-boolean v12, v3, Lgvs;->e:Z

    .line 830
    .line 831
    invoke-static {v12}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 832
    .line 833
    .line 834
    move-result-object v12

    .line 835
    iget-object v3, v3, Lgvs;->d:Lgvq;

    .line 836
    .line 837
    iget-object v3, v3, Lgvq;->c:Ljava/lang/String;

    .line 838
    .line 839
    filled-new-array {v13, v11, v12, v3}, [Ljava/lang/String;

    .line 840
    .line 841
    .line 842
    move-result-object v3

    .line 843
    invoke-static {v3}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 844
    .line 845
    .line 846
    move-result-object v37

    .line 847
    const-string v38, "|"

    .line 848
    .line 849
    const/16 v43, 0x0

    .line 850
    .line 851
    const/16 v44, 0x3e

    .line 852
    .line 853
    const/16 v39, 0x0

    .line 854
    .line 855
    const/16 v40, 0x0

    .line 856
    .line 857
    const/16 v41, 0x0

    .line 858
    .line 859
    const/16 v42, 0x0

    .line 860
    .line 861
    invoke-static/range {v37 .. v44}, Lobr;->aE(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Loft;I)Ljava/lang/String;

    .line 862
    .line 863
    .line 864
    move-result-object v3

    .line 865
    invoke-virtual {v2, v3, v10}, Lfwr;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 866
    .line 867
    .line 868
    move-result-object v29

    .line 869
    const-string v2, "message_"

    .line 870
    .line 871
    new-instance v3, Lfvm;

    .line 872
    .line 873
    invoke-static {v2}, Lfye;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 874
    .line 875
    .line 876
    move-result-object v2

    .line 877
    invoke-direct {v3, v2}, Lfvm;-><init>(Ljava/lang/String;)V

    .line 878
    .line 879
    .line 880
    const/16 v26, 0x1

    .line 881
    .line 882
    move-object/from16 v20, v5

    .line 883
    .line 884
    move-object/from16 v21, v3

    .line 885
    .line 886
    move-object/from16 v22, v4

    .line 887
    .line 888
    move-object/from16 v23, v6

    .line 889
    .line 890
    move-object/from16 v24, v7

    .line 891
    .line 892
    move-object/from16 v27, v14

    .line 893
    .line 894
    move-object/from16 v28, v15

    .line 895
    .line 896
    invoke-direct/range {v20 .. v31}, Lfxj;-><init>(Lfvm;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lj$/time/Instant;Ljava/lang/String;Lbqi;I)V

    .line 897
    .line 898
    .line 899
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 900
    .line 901
    .line 902
    move-object/from16 v2, v32

    .line 903
    .line 904
    move-object/from16 v10, v33

    .line 905
    .line 906
    move-object/from16 v13, v34

    .line 907
    .line 908
    move-object/from16 v11, v35

    .line 909
    .line 910
    move-object/from16 v12, v36

    .line 911
    .line 912
    goto/16 :goto_10

    .line 913
    .line 914
    :cond_22
    move-object/from16 v33, v10

    .line 915
    .line 916
    move-object/from16 v35, v11

    .line 917
    .line 918
    move-object/from16 v36, v12

    .line 919
    .line 920
    move-object/from16 v34, v13

    .line 921
    .line 922
    new-instance v2, Lfww;

    .line 923
    .line 924
    new-instance v3, Lfvu;

    .line 925
    .line 926
    invoke-virtual/range {p1 .. p1}, Lgvp;->b()Ljava/lang/String;

    .line 927
    .line 928
    .line 929
    move-result-object v5

    .line 930
    const-string v6, "packageName(...)"

    .line 931
    .line 932
    invoke-static {v5, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 933
    .line 934
    .line 935
    invoke-direct {v3, v5}, Lfvu;-><init>(Ljava/lang/String;)V

    .line 936
    .line 937
    .line 938
    xor-int/lit8 v23, p3, 0x1

    .line 939
    .line 940
    iget-object v5, v9, Lgvp;->c:Ljava/lang/String;

    .line 941
    .line 942
    sget-object v25, Lfvc;->c:Lfvc;

    .line 943
    .line 944
    new-array v4, v4, [Lfvj;

    .line 945
    .line 946
    if-eqz v5, :cond_23

    .line 947
    .line 948
    new-instance v6, Lfvi;

    .line 949
    .line 950
    invoke-direct {v6, v5}, Lfvi;-><init>(Ljava/lang/String;)V

    .line 951
    .line 952
    .line 953
    const/4 v5, 0x0

    .line 954
    goto :goto_15

    .line 955
    :cond_23
    const/4 v5, 0x0

    .line 956
    const/4 v6, 0x0

    .line 957
    :goto_15
    aput-object v6, v4, v5

    .line 958
    .line 959
    iget-object v5, v9, Lgvp;->e:Lbqh;

    .line 960
    .line 961
    if-eqz v5, :cond_24

    .line 962
    .line 963
    new-instance v6, Lfvf;

    .line 964
    .line 965
    invoke-direct {v6, v5}, Lfvf;-><init>(Lbqh;)V

    .line 966
    .line 967
    .line 968
    const/4 v5, 0x1

    .line 969
    goto :goto_16

    .line 970
    :cond_24
    const/4 v5, 0x1

    .line 971
    const/4 v6, 0x0

    .line 972
    :goto_16
    aput-object v6, v4, v5

    .line 973
    .line 974
    iget-object v5, v9, Lgvp;->a:Landroid/content/ComponentName;

    .line 975
    .line 976
    iget-object v6, v9, Lgvp;->b:Ljava/lang/String;

    .line 977
    .line 978
    const-string v7, "vcSessionId(...)"

    .line 979
    .line 980
    new-instance v10, Lfvg;

    .line 981
    .line 982
    invoke-static {v6, v7}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 983
    .line 984
    .line 985
    invoke-static {v5}, Logo;->b(Ljava/lang/Object;)V

    .line 986
    .line 987
    .line 988
    invoke-direct {v10, v6, v5}, Lfvg;-><init>(Ljava/lang/String;Landroid/content/ComponentName;)V

    .line 989
    .line 990
    .line 991
    const/4 v5, 0x2

    .line 992
    aput-object v10, v4, v5

    .line 993
    .line 994
    iget-object v5, v9, Lgvp;->h:Landroid/os/IBinder;

    .line 995
    .line 996
    if-eqz v5, :cond_25

    .line 997
    .line 998
    new-instance v6, Lfvh;

    .line 999
    .line 1000
    invoke-virtual/range {p1 .. p1}, Lgvp;->b()Ljava/lang/String;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v7

    .line 1004
    const-string v10, "packageName(...)"

    .line 1005
    .line 1006
    invoke-static {v7, v10}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1007
    .line 1008
    .line 1009
    invoke-direct {v6, v7, v5}, Lfvh;-><init>(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 1010
    .line 1011
    .line 1012
    goto :goto_17

    .line 1013
    :cond_25
    const/4 v6, 0x0

    .line 1014
    :goto_17
    aput-object v6, v4, v14

    .line 1015
    .line 1016
    invoke-static {v4}, Lobr;->aT([Ljava/lang/Object;)Ljava/util/List;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v4

    .line 1020
    new-instance v5, Ljava/util/ArrayList;

    .line 1021
    .line 1022
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 1023
    .line 1024
    .line 1025
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v4

    .line 1029
    :cond_26
    :goto_18
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1030
    .line 1031
    .line 1032
    move-result v6

    .line 1033
    if-eqz v6, :cond_27

    .line 1034
    .line 1035
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v6

    .line 1039
    move-object v7, v6

    .line 1040
    check-cast v7, Lfvj;

    .line 1041
    .line 1042
    invoke-virtual {v7}, Lfvj;->a()Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v7

    .line 1046
    invoke-static {v7}, Logy;->v(Ljava/lang/CharSequence;)Z

    .line 1047
    .line 1048
    .line 1049
    move-result v7

    .line 1050
    if-nez v7, :cond_26

    .line 1051
    .line 1052
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1053
    .line 1054
    .line 1055
    goto :goto_18

    .line 1056
    :cond_27
    invoke-static {v5}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v26

    .line 1060
    invoke-static/range {p2 .. p2}, Lobr;->ai(Ljava/util/List;)Ljava/lang/Object;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v4

    .line 1064
    check-cast v4, Lgvs;

    .line 1065
    .line 1066
    if-eqz v4, :cond_28

    .line 1067
    .line 1068
    iget v4, v4, Lgvs;->i:I

    .line 1069
    .line 1070
    const/4 v5, 0x2

    .line 1071
    if-ne v4, v5, :cond_28

    .line 1072
    .line 1073
    sget-object v4, Lfvv;->c:Lfvv;

    .line 1074
    .line 1075
    :goto_19
    move-object/from16 v27, v4

    .line 1076
    .line 1077
    goto :goto_1e

    .line 1078
    :cond_28
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 1079
    .line 1080
    .line 1081
    move-result v4

    .line 1082
    if-eqz v4, :cond_29

    .line 1083
    .line 1084
    const/4 v4, 0x0

    .line 1085
    goto :goto_1a

    .line 1086
    :cond_29
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 1087
    .line 1088
    .line 1089
    move-result v4

    .line 1090
    add-int/lit8 v4, v4, -0x1

    .line 1091
    .line 1092
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v4

    .line 1096
    :goto_1a
    check-cast v4, Lfxj;

    .line 1097
    .line 1098
    if-eqz v4, :cond_2a

    .line 1099
    .line 1100
    iget v5, v4, Lfxj;->g:I

    .line 1101
    .line 1102
    goto :goto_1b

    .line 1103
    :cond_2a
    const/4 v5, 0x0

    .line 1104
    :goto_1b
    if-nez v5, :cond_2b

    .line 1105
    .line 1106
    goto :goto_1c

    .line 1107
    :cond_2b
    add-int/lit8 v5, v5, -0x1

    .line 1108
    .line 1109
    const/4 v6, 0x1

    .line 1110
    if-eq v5, v6, :cond_30

    .line 1111
    .line 1112
    :goto_1c
    if-eqz v4, :cond_2c

    .line 1113
    .line 1114
    iget-boolean v4, v4, Lfxj;->d:Z

    .line 1115
    .line 1116
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v4

    .line 1120
    goto :goto_1d

    .line 1121
    :cond_2c
    const/4 v4, 0x0

    .line 1122
    :goto_1d
    if-nez v4, :cond_2d

    .line 1123
    .line 1124
    sget-object v4, Lfvv;->a:Lfvv;

    .line 1125
    .line 1126
    goto :goto_19

    .line 1127
    :cond_2d
    const/4 v5, 0x1

    .line 1128
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v6

    .line 1132
    invoke-static {v4, v6}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1133
    .line 1134
    .line 1135
    move-result v5

    .line 1136
    if-eqz v5, :cond_2e

    .line 1137
    .line 1138
    sget-object v4, Lfvv;->d:Lfvv;

    .line 1139
    .line 1140
    goto :goto_19

    .line 1141
    :cond_2e
    const/4 v5, 0x0

    .line 1142
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v6

    .line 1146
    invoke-static {v4, v6}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1147
    .line 1148
    .line 1149
    move-result v4

    .line 1150
    if-eqz v4, :cond_2f

    .line 1151
    .line 1152
    sget-object v4, Lfvv;->e:Lfvv;

    .line 1153
    .line 1154
    goto :goto_19

    .line 1155
    :cond_2f
    new-instance v1, Lobz;

    .line 1156
    .line 1157
    invoke-direct {v1}, Lobz;-><init>()V

    .line 1158
    .line 1159
    .line 1160
    throw v1

    .line 1161
    :cond_30
    sget-object v4, Lfvv;->f:Lfvv;

    .line 1162
    .line 1163
    goto :goto_19

    .line 1164
    :goto_1e
    iget-object v4, v9, Lgvp;->d:Lj$/time/Instant;

    .line 1165
    .line 1166
    const-string v5, "timestamp(...)"

    .line 1167
    .line 1168
    invoke-static {v4, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1169
    .line 1170
    .line 1171
    const/16 v29, 0x11

    .line 1172
    .line 1173
    const/16 v24, 0x0

    .line 1174
    .line 1175
    move-object/from16 v20, v2

    .line 1176
    .line 1177
    move-object/from16 v21, v3

    .line 1178
    .line 1179
    move-object/from16 v22, v1

    .line 1180
    .line 1181
    move-object/from16 v28, v4

    .line 1182
    .line 1183
    invoke-direct/range {v20 .. v29}, Lfww;-><init>(Lfvu;Ljava/util/List;ZLfvl;Lfvc;Ljava/util/Set;Lfvv;Lj$/time/Instant;I)V

    .line 1184
    .line 1185
    .line 1186
    iget-object v1, v8, Lfwi;->f:Lfwp;

    .line 1187
    .line 1188
    new-instance v3, Ljava/util/ArrayList;

    .line 1189
    .line 1190
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1191
    .line 1192
    .line 1193
    iget-object v4, v2, Lfww;->g:Ljava/util/Set;

    .line 1194
    .line 1195
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v4

    .line 1199
    :cond_31
    :goto_1f
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1200
    .line 1201
    .line 1202
    move-result v5

    .line 1203
    if-eqz v5, :cond_32

    .line 1204
    .line 1205
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v5

    .line 1209
    instance-of v6, v5, Lfvi;

    .line 1210
    .line 1211
    if-eqz v6, :cond_31

    .line 1212
    .line 1213
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1214
    .line 1215
    .line 1216
    goto :goto_1f

    .line 1217
    :cond_32
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 1218
    .line 1219
    .line 1220
    move-result v4

    .line 1221
    if-nez v4, :cond_33

    .line 1222
    .line 1223
    invoke-static {v3}, Lobr;->ag(Ljava/util/List;)Ljava/lang/Object;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v4

    .line 1227
    check-cast v4, Lfvi;

    .line 1228
    .line 1229
    iget-object v4, v4, Lfvi;->a:Ljava/lang/String;

    .line 1230
    .line 1231
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1232
    .line 1233
    .line 1234
    move-result v4

    .line 1235
    if-nez v4, :cond_33

    .line 1236
    .line 1237
    invoke-static {v3}, Lobr;->ag(Ljava/util/List;)Ljava/lang/Object;

    .line 1238
    .line 1239
    .line 1240
    move-result-object v3

    .line 1241
    check-cast v3, Lfvi;

    .line 1242
    .line 1243
    iget-object v3, v3, Lfvi;->a:Ljava/lang/String;

    .line 1244
    .line 1245
    goto :goto_20

    .line 1246
    :cond_33
    iget-object v3, v2, Lfww;->c:Ljava/util/List;

    .line 1247
    .line 1248
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 1249
    .line 1250
    .line 1251
    move-result v3

    .line 1252
    if-nez v3, :cond_34

    .line 1253
    .line 1254
    iget-object v3, v2, Lfww;->c:Ljava/util/List;

    .line 1255
    .line 1256
    invoke-static {v3}, Lobr;->ag(Ljava/util/List;)Ljava/lang/Object;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v3

    .line 1260
    check-cast v3, Lfxj;

    .line 1261
    .line 1262
    iget-object v3, v3, Lfxj;->a:Ljava/lang/String;

    .line 1263
    .line 1264
    goto :goto_20

    .line 1265
    :cond_34
    const-string v3, ""

    .line 1266
    .line 1267
    :goto_20
    iget-object v4, v1, Lfwp;->c:Lfwr;

    .line 1268
    .line 1269
    iget-object v5, v2, Lfww;->b:Lfvu;

    .line 1270
    .line 1271
    iget-object v5, v5, Lfvu;->a:Ljava/lang/String;

    .line 1272
    .line 1273
    invoke-virtual {v4, v3, v5}, Lfwr;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1274
    .line 1275
    .line 1276
    move-result-object v3

    .line 1277
    if-nez v3, :cond_35

    .line 1278
    .line 1279
    :goto_21
    move-object v10, v2

    .line 1280
    goto/16 :goto_2e

    .line 1281
    .line 1282
    :cond_35
    iget-object v4, v1, Lfwp;->c:Lfwr;

    .line 1283
    .line 1284
    invoke-virtual {v4, v2}, Lfwr;->a(Lfww;)Ljava/lang/String;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v4

    .line 1288
    const/16 v5, 0x7df

    .line 1289
    .line 1290
    if-nez v4, :cond_36

    .line 1291
    .line 1292
    goto :goto_23

    .line 1293
    :cond_36
    iget-object v6, v1, Lfwp;->d:Landroid/util/LruCache;

    .line 1294
    .line 1295
    invoke-virtual {v6, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v6

    .line 1299
    check-cast v6, Lfwn;

    .line 1300
    .line 1301
    if-eqz v6, :cond_38

    .line 1302
    .line 1303
    iget-object v7, v6, Lfwn;->a:Ljava/lang/String;

    .line 1304
    .line 1305
    invoke-static {v4, v7}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1306
    .line 1307
    .line 1308
    move-result v4

    .line 1309
    if-nez v4, :cond_43

    .line 1310
    .line 1311
    iget-object v4, v6, Lfwn;->b:Ljava/util/List;

    .line 1312
    .line 1313
    if-eqz v4, :cond_38

    .line 1314
    .line 1315
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 1316
    .line 1317
    .line 1318
    move-result v6

    .line 1319
    if-nez v6, :cond_38

    .line 1320
    .line 1321
    new-instance v6, Lfwo;

    .line 1322
    .line 1323
    const/4 v7, 0x0

    .line 1324
    invoke-direct {v6, v4, v7}, Lfwo;-><init>(Ljava/lang/Iterable;I)V

    .line 1325
    .line 1326
    .line 1327
    invoke-static {v6}, Lobr;->L(Lodf;)Ljava/util/Map;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v4

    .line 1331
    invoke-static {v4}, Lobr;->H(Ljava/util/Map;)Ljava/util/Map;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v4

    .line 1335
    iget-object v6, v2, Lfww;->c:Ljava/util/List;

    .line 1336
    .line 1337
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v6

    .line 1341
    :cond_37
    :goto_22
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1342
    .line 1343
    .line 1344
    move-result v7

    .line 1345
    if-eqz v7, :cond_43

    .line 1346
    .line 1347
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v7

    .line 1351
    check-cast v7, Lfxj;

    .line 1352
    .line 1353
    invoke-virtual {v7}, Lfxj;->b()Ljava/lang/String;

    .line 1354
    .line 1355
    .line 1356
    move-result-object v10

    .line 1357
    invoke-interface {v4, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1358
    .line 1359
    .line 1360
    move-result v10

    .line 1361
    if-eqz v10, :cond_38

    .line 1362
    .line 1363
    invoke-virtual {v7}, Lfxj;->b()Ljava/lang/String;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v10

    .line 1367
    invoke-interface {v4, v10}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v10

    .line 1371
    check-cast v10, Ljava/lang/Integer;

    .line 1372
    .line 1373
    if-eqz v10, :cond_37

    .line 1374
    .line 1375
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 1376
    .line 1377
    .line 1378
    move-result v10

    .line 1379
    const/4 v11, 0x1

    .line 1380
    if-le v10, v11, :cond_37

    .line 1381
    .line 1382
    invoke-virtual {v7}, Lfxj;->b()Ljava/lang/String;

    .line 1383
    .line 1384
    .line 1385
    move-result-object v7

    .line 1386
    add-int/lit8 v10, v10, -0x1

    .line 1387
    .line 1388
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1389
    .line 1390
    .line 1391
    move-result-object v10

    .line 1392
    invoke-interface {v4, v7, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1393
    .line 1394
    .line 1395
    goto :goto_22

    .line 1396
    :cond_38
    :goto_23
    if-nez p4, :cond_43

    .line 1397
    .line 1398
    iget-object v4, v2, Lfww;->h:Lfvv;

    .line 1399
    .line 1400
    sget-object v6, Lfvv;->c:Lfvv;

    .line 1401
    .line 1402
    if-ne v4, v6, :cond_39

    .line 1403
    .line 1404
    goto/16 :goto_28

    .line 1405
    .line 1406
    :cond_39
    if-eqz p3, :cond_42

    .line 1407
    .line 1408
    iget-object v4, v1, Lfwp;->d:Landroid/util/LruCache;

    .line 1409
    .line 1410
    invoke-virtual {v4, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v4

    .line 1414
    check-cast v4, Lfwn;

    .line 1415
    .line 1416
    if-eqz v4, :cond_3a

    .line 1417
    .line 1418
    iget-object v4, v4, Lfwn;->b:Ljava/util/List;

    .line 1419
    .line 1420
    if-nez v4, :cond_3b

    .line 1421
    .line 1422
    :cond_3a
    sget-object v4, Lodc;->a:Lodc;

    .line 1423
    .line 1424
    :cond_3b
    if-eqz v4, :cond_41

    .line 1425
    .line 1426
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 1427
    .line 1428
    .line 1429
    move-result v6

    .line 1430
    if-eqz v6, :cond_3c

    .line 1431
    .line 1432
    goto :goto_26

    .line 1433
    :cond_3c
    new-instance v6, Lfwo;

    .line 1434
    .line 1435
    const/4 v7, 0x1

    .line 1436
    invoke-direct {v6, v4, v7}, Lfwo;-><init>(Ljava/lang/Iterable;I)V

    .line 1437
    .line 1438
    .line 1439
    invoke-static {v6}, Lobr;->L(Lodf;)Ljava/util/Map;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v4

    .line 1443
    invoke-static {v4}, Lobr;->H(Ljava/util/Map;)Ljava/util/Map;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v4

    .line 1447
    iget-object v6, v2, Lfww;->c:Ljava/util/List;

    .line 1448
    .line 1449
    new-instance v7, Ljava/util/ArrayList;

    .line 1450
    .line 1451
    invoke-static {v6}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 1452
    .line 1453
    .line 1454
    move-result v10

    .line 1455
    invoke-direct {v7, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 1456
    .line 1457
    .line 1458
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v6

    .line 1462
    const/4 v10, 0x0

    .line 1463
    :goto_24
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1464
    .line 1465
    .line 1466
    move-result v11

    .line 1467
    if-eqz v11, :cond_40

    .line 1468
    .line 1469
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1470
    .line 1471
    .line 1472
    move-result-object v11

    .line 1473
    add-int/lit8 v12, v10, 0x1

    .line 1474
    .line 1475
    if-gez v10, :cond_3d

    .line 1476
    .line 1477
    invoke-static {}, Lobr;->T()V

    .line 1478
    .line 1479
    .line 1480
    :cond_3d
    check-cast v11, Lfxj;

    .line 1481
    .line 1482
    invoke-virtual {v11}, Lfxj;->b()Ljava/lang/String;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v13

    .line 1486
    invoke-interface {v4, v13}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v13

    .line 1490
    check-cast v13, Ljava/lang/Integer;

    .line 1491
    .line 1492
    if-eqz v13, :cond_3f

    .line 1493
    .line 1494
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 1495
    .line 1496
    .line 1497
    move-result v13

    .line 1498
    const/4 v15, 0x1

    .line 1499
    if-le v13, v15, :cond_3e

    .line 1500
    .line 1501
    invoke-virtual {v11}, Lfxj;->b()Ljava/lang/String;

    .line 1502
    .line 1503
    .line 1504
    move-result-object v11

    .line 1505
    add-int/lit8 v13, v13, -0x1

    .line 1506
    .line 1507
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1508
    .line 1509
    .line 1510
    move-result-object v13

    .line 1511
    invoke-interface {v4, v11, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1512
    .line 1513
    .line 1514
    :cond_3e
    iget-object v11, v2, Lfww;->c:Ljava/util/List;

    .line 1515
    .line 1516
    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v10

    .line 1520
    check-cast v10, Lfxj;

    .line 1521
    .line 1522
    const/4 v11, 0x0

    .line 1523
    invoke-static {v10, v11, v5}, Lfxj;->c(Lfxj;Ljava/lang/String;I)Lfxj;

    .line 1524
    .line 1525
    .line 1526
    move-result-object v10

    .line 1527
    move-object v11, v10

    .line 1528
    goto :goto_25

    .line 1529
    :cond_3f
    const/4 v15, 0x1

    .line 1530
    :goto_25
    invoke-interface {v7, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1531
    .line 1532
    .line 1533
    move v10, v12

    .line 1534
    goto :goto_24

    .line 1535
    :cond_40
    move-object/from16 v38, v7

    .line 1536
    .line 1537
    goto :goto_2a

    .line 1538
    :cond_41
    :goto_26
    iget-object v4, v2, Lfww;->c:Ljava/util/List;

    .line 1539
    .line 1540
    move-object/from16 v38, v4

    .line 1541
    .line 1542
    goto :goto_2a

    .line 1543
    :cond_42
    sget-object v4, Lfwp;->a:Llph;

    .line 1544
    .line 1545
    invoke-virtual {v4}, Llns;->h()Lloq;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v4

    .line 1549
    check-cast v4, Llpe;

    .line 1550
    .line 1551
    const-string v6, "[%s] Conflict state: some messages have not been observed.\nnewMessage: false, isScroll: false"

    .line 1552
    .line 1553
    sget-object v7, Lfwp;->b:Ljava/lang/String;

    .line 1554
    .line 1555
    invoke-interface {v4, v6, v7}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1556
    .line 1557
    .line 1558
    iget-object v4, v2, Lfww;->c:Ljava/util/List;

    .line 1559
    .line 1560
    new-instance v6, Ljava/util/ArrayList;

    .line 1561
    .line 1562
    invoke-static {v4}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 1563
    .line 1564
    .line 1565
    move-result v7

    .line 1566
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 1567
    .line 1568
    .line 1569
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1570
    .line 1571
    .line 1572
    move-result-object v4

    .line 1573
    :goto_27
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1574
    .line 1575
    .line 1576
    move-result v7

    .line 1577
    if-eqz v7, :cond_44

    .line 1578
    .line 1579
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1580
    .line 1581
    .line 1582
    move-result-object v7

    .line 1583
    check-cast v7, Lfxj;

    .line 1584
    .line 1585
    const/4 v10, 0x0

    .line 1586
    invoke-static {v7, v10, v5}, Lfxj;->c(Lfxj;Ljava/lang/String;I)Lfxj;

    .line 1587
    .line 1588
    .line 1589
    move-result-object v7

    .line 1590
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1591
    .line 1592
    .line 1593
    goto :goto_27

    .line 1594
    :cond_43
    :goto_28
    iget-object v4, v2, Lfww;->c:Ljava/util/List;

    .line 1595
    .line 1596
    new-instance v6, Ljava/util/ArrayList;

    .line 1597
    .line 1598
    invoke-static {v4}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 1599
    .line 1600
    .line 1601
    move-result v7

    .line 1602
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 1603
    .line 1604
    .line 1605
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v4

    .line 1609
    :goto_29
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1610
    .line 1611
    .line 1612
    move-result v7

    .line 1613
    if-eqz v7, :cond_44

    .line 1614
    .line 1615
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1616
    .line 1617
    .line 1618
    move-result-object v7

    .line 1619
    check-cast v7, Lfxj;

    .line 1620
    .line 1621
    const/4 v10, 0x0

    .line 1622
    invoke-static {v7, v10, v5}, Lfxj;->c(Lfxj;Ljava/lang/String;I)Lfxj;

    .line 1623
    .line 1624
    .line 1625
    move-result-object v7

    .line 1626
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1627
    .line 1628
    .line 1629
    goto :goto_29

    .line 1630
    :cond_44
    move-object/from16 v38, v6

    .line 1631
    .line 1632
    :goto_2a
    new-instance v4, Lfvl;

    .line 1633
    .line 1634
    invoke-direct {v4, v3}, Lfvl;-><init>(Ljava/lang/String;)V

    .line 1635
    .line 1636
    .line 1637
    const/16 v41, 0x0

    .line 1638
    .line 1639
    const/16 v42, 0x1e3

    .line 1640
    .line 1641
    move-object/from16 v37, v2

    .line 1642
    .line 1643
    move/from16 v39, p4

    .line 1644
    .line 1645
    move-object/from16 v40, v4

    .line 1646
    .line 1647
    invoke-static/range {v37 .. v42}, Lfww;->b(Lfww;Ljava/util/List;ZLfvl;Lj$/time/Instant;I)Lfww;

    .line 1648
    .line 1649
    .line 1650
    move-result-object v2

    .line 1651
    iget-object v3, v1, Lfwp;->c:Lfwr;

    .line 1652
    .line 1653
    invoke-virtual {v3, v2}, Lfwr;->a(Lfww;)Ljava/lang/String;

    .line 1654
    .line 1655
    .line 1656
    move-result-object v3

    .line 1657
    if-nez v3, :cond_45

    .line 1658
    .line 1659
    goto/16 :goto_21

    .line 1660
    .line 1661
    :cond_45
    iget-object v4, v2, Lfww;->e:Lfvl;

    .line 1662
    .line 1663
    iget-object v5, v1, Lfwp;->d:Landroid/util/LruCache;

    .line 1664
    .line 1665
    iget-object v4, v4, Lfvl;->a:Ljava/lang/String;

    .line 1666
    .line 1667
    invoke-virtual {v5, v4}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v5

    .line 1671
    check-cast v5, Lfwn;

    .line 1672
    .line 1673
    if-eqz v5, :cond_46

    .line 1674
    .line 1675
    iget-object v6, v5, Lfwn;->a:Ljava/lang/String;

    .line 1676
    .line 1677
    goto :goto_2b

    .line 1678
    :cond_46
    const/4 v6, 0x0

    .line 1679
    :goto_2b
    invoke-static {v3, v6}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1680
    .line 1681
    .line 1682
    move-result v6

    .line 1683
    if-eqz v6, :cond_47

    .line 1684
    .line 1685
    goto/16 :goto_21

    .line 1686
    .line 1687
    :cond_47
    if-eqz v5, :cond_48

    .line 1688
    .line 1689
    iget-object v5, v5, Lfwn;->b:Ljava/util/List;

    .line 1690
    .line 1691
    if-nez v5, :cond_49

    .line 1692
    .line 1693
    :cond_48
    sget-object v5, Lodc;->a:Lodc;

    .line 1694
    .line 1695
    :cond_49
    iget-object v6, v2, Lfww;->c:Ljava/util/List;

    .line 1696
    .line 1697
    new-instance v7, Ljava/util/ArrayList;

    .line 1698
    .line 1699
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 1700
    .line 1701
    .line 1702
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v6

    .line 1706
    :cond_4a
    :goto_2c
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1707
    .line 1708
    .line 1709
    move-result v10

    .line 1710
    if-eqz v10, :cond_4b

    .line 1711
    .line 1712
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1713
    .line 1714
    .line 1715
    move-result-object v10

    .line 1716
    move-object v11, v10

    .line 1717
    check-cast v11, Lfxj;

    .line 1718
    .line 1719
    iget-boolean v11, v11, Lfxj;->e:Z

    .line 1720
    .line 1721
    if-eqz v11, :cond_4a

    .line 1722
    .line 1723
    invoke-interface {v7, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1724
    .line 1725
    .line 1726
    goto :goto_2c

    .line 1727
    :cond_4b
    new-instance v6, Ljava/util/ArrayList;

    .line 1728
    .line 1729
    invoke-static {v7}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 1730
    .line 1731
    .line 1732
    move-result v10

    .line 1733
    invoke-direct {v6, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 1734
    .line 1735
    .line 1736
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1737
    .line 1738
    .line 1739
    move-result-object v7

    .line 1740
    :goto_2d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 1741
    .line 1742
    .line 1743
    move-result v10

    .line 1744
    if-eqz v10, :cond_4c

    .line 1745
    .line 1746
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1747
    .line 1748
    .line 1749
    move-result-object v10

    .line 1750
    check-cast v10, Lfxj;

    .line 1751
    .line 1752
    invoke-virtual {v10}, Lfxj;->b()Ljava/lang/String;

    .line 1753
    .line 1754
    .line 1755
    move-result-object v10

    .line 1756
    invoke-interface {v6, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1757
    .line 1758
    .line 1759
    goto :goto_2d

    .line 1760
    :cond_4c
    invoke-static {v5, v6}, Lobr;->am(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 1761
    .line 1762
    .line 1763
    move-result-object v5

    .line 1764
    const/16 v6, 0x14

    .line 1765
    .line 1766
    invoke-static {v5, v6}, Lobr;->ar(Ljava/util/List;I)Ljava/util/List;

    .line 1767
    .line 1768
    .line 1769
    move-result-object v5

    .line 1770
    iget-object v1, v1, Lfwp;->d:Landroid/util/LruCache;

    .line 1771
    .line 1772
    new-instance v6, Lfwn;

    .line 1773
    .line 1774
    invoke-direct {v6, v3, v5}, Lfwn;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 1775
    .line 1776
    .line 1777
    invoke-virtual {v1, v4, v6}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1778
    .line 1779
    .line 1780
    goto/16 :goto_21

    .line 1781
    .line 1782
    :goto_2e
    iget-object v1, v10, Lfww;->i:Lj$/time/Instant;

    .line 1783
    .line 1784
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 1785
    .line 1786
    .line 1787
    move-result-wide v1

    .line 1788
    long-to-int v1, v1

    .line 1789
    const-string v2, "pecan onConversationTurn"

    .line 1790
    .line 1791
    invoke-static {v2, v1}, Landroid/os/Trace;->beginAsyncSection(Ljava/lang/String;I)V

    .line 1792
    .line 1793
    .line 1794
    iget-object v1, v10, Lfww;->i:Lj$/time/Instant;

    .line 1795
    .line 1796
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 1797
    .line 1798
    .line 1799
    move-result-wide v1

    .line 1800
    long-to-int v1, v1

    .line 1801
    const-string v2, "autofill onConversationTurn"

    .line 1802
    .line 1803
    invoke-static {v2, v1}, Landroid/os/Trace;->beginAsyncSection(Ljava/lang/String;I)V

    .line 1804
    .line 1805
    .line 1806
    move-object/from16 v11, v36

    .line 1807
    .line 1808
    iget-object v1, v11, Lfwc;->b:Lfvl;

    .line 1809
    .line 1810
    if-eqz v1, :cond_4f

    .line 1811
    .line 1812
    iget-object v2, v10, Lfww;->e:Lfvl;

    .line 1813
    .line 1814
    invoke-static {v2, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1815
    .line 1816
    .line 1817
    move-result v2

    .line 1818
    if-nez v2, :cond_4f

    .line 1819
    .line 1820
    invoke-static/range {p2 .. p2}, Lobr;->ag(Ljava/util/List;)Ljava/lang/Object;

    .line 1821
    .line 1822
    .line 1823
    move-result-object v2

    .line 1824
    check-cast v2, Lgvs;

    .line 1825
    .line 1826
    iget-object v2, v2, Lgvs;->a:Lgvq;

    .line 1827
    .line 1828
    sget-object v3, Lgvq;->a:Lgvq;

    .line 1829
    .line 1830
    invoke-virtual {v2, v3}, Lgvq;->equals(Ljava/lang/Object;)Z

    .line 1831
    .line 1832
    .line 1833
    move-result v2

    .line 1834
    if-nez v2, :cond_4f

    .line 1835
    .line 1836
    sget-object v2, Lfwi;->d:Llph;

    .line 1837
    .line 1838
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 1839
    .line 1840
    .line 1841
    move-result-object v2

    .line 1842
    iget-object v3, v10, Lfww;->e:Lfvl;

    .line 1843
    .line 1844
    const-string v4, "[%s][onConversationTurn]: the conversationThreadId is changed, exit %s, enter %s"

    .line 1845
    .line 1846
    sget-object v5, Lfwi;->a:Ljava/lang/String;

    .line 1847
    .line 1848
    invoke-interface {v2, v4, v5, v1, v3}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1849
    .line 1850
    .line 1851
    iget-object v1, v11, Lfwc;->a:Ljava/lang/String;

    .line 1852
    .line 1853
    iget-object v2, v9, Lgvp;->a:Landroid/content/ComponentName;

    .line 1854
    .line 1855
    const-string v3, "componentName(...)"

    .line 1856
    .line 1857
    new-instance v4, Lfvg;

    .line 1858
    .line 1859
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1860
    .line 1861
    .line 1862
    invoke-direct {v4, v1, v2}, Lfvg;-><init>(Ljava/lang/String;Landroid/content/ComponentName;)V

    .line 1863
    .line 1864
    .line 1865
    iget-object v1, v8, Lfwi;->j:Landroid/util/LruCache;

    .line 1866
    .line 1867
    sget-object v6, Lfwd;->e:Lfwd;

    .line 1868
    .line 1869
    invoke-virtual {v1, v4}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1870
    .line 1871
    .line 1872
    move-result-object v1

    .line 1873
    check-cast v1, Lfwc;

    .line 1874
    .line 1875
    if-eqz v1, :cond_4d

    .line 1876
    .line 1877
    iget-object v2, v1, Lfwc;->b:Lfvl;

    .line 1878
    .line 1879
    goto :goto_2f

    .line 1880
    :cond_4d
    const/4 v2, 0x0

    .line 1881
    :goto_2f
    if-eqz v2, :cond_4e

    .line 1882
    .line 1883
    iget-object v3, v1, Lfwc;->g:Lfvu;

    .line 1884
    .line 1885
    iget-object v5, v1, Lfwc;->b:Lfvl;

    .line 1886
    .line 1887
    iget-object v1, v1, Lfwc;->d:Lfww;

    .line 1888
    .line 1889
    invoke-static {v1}, Lfwi;->m(Lfww;)Ljava/util/List;

    .line 1890
    .line 1891
    .line 1892
    move-result-object v7

    .line 1893
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 1894
    .line 1895
    .line 1896
    move-result-object v12

    .line 1897
    const-string v1, "instant(...)"

    .line 1898
    .line 1899
    invoke-static {v12, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1900
    .line 1901
    .line 1902
    move-object/from16 v1, p0

    .line 1903
    .line 1904
    move-object v2, v4

    .line 1905
    move-object v4, v5

    .line 1906
    move-object v5, v7

    .line 1907
    move-object v7, v12

    .line 1908
    invoke-direct/range {v1 .. v7}, Lfwi;->h(Lfvg;Lfvu;Lfvl;Ljava/util/List;Lfwd;Lj$/time/Instant;)V

    .line 1909
    .line 1910
    .line 1911
    :cond_4e
    iget-object v3, v10, Lfww;->b:Lfvu;

    .line 1912
    .line 1913
    iget-object v4, v10, Lfww;->e:Lfvl;

    .line 1914
    .line 1915
    invoke-static {v10}, Lfwi;->m(Lfww;)Ljava/util/List;

    .line 1916
    .line 1917
    .line 1918
    move-result-object v5

    .line 1919
    iget-object v7, v11, Lfwc;->e:Lj$/time/Instant;

    .line 1920
    .line 1921
    sget-object v6, Lfwd;->b:Lfwd;

    .line 1922
    .line 1923
    move-object/from16 v1, p0

    .line 1924
    .line 1925
    move-object/from16 v2, v35

    .line 1926
    .line 1927
    invoke-direct/range {v1 .. v7}, Lfwi;->h(Lfvg;Lfvu;Lfvl;Ljava/util/List;Lfwd;Lj$/time/Instant;)V

    .line 1928
    .line 1929
    .line 1930
    :cond_4f
    iget-boolean v1, v9, Lgvp;->g:Z

    .line 1931
    .line 1932
    if-eqz v1, :cond_57

    .line 1933
    .line 1934
    iget-object v1, v8, Lfwi;->g:Lfwq;

    .line 1935
    .line 1936
    iget-object v2, v1, Lfwq;->c:Ldqc;

    .line 1937
    .line 1938
    if-nez v2, :cond_50

    .line 1939
    .line 1940
    sget-object v1, Lfwq;->a:Llph;

    .line 1941
    .line 1942
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 1943
    .line 1944
    .line 1945
    move-result-object v1

    .line 1946
    check-cast v1, Llpe;

    .line 1947
    .line 1948
    const-string v2, "[%s] senderIDReader is null"

    .line 1949
    .line 1950
    sget-object v3, Lfwq;->b:Ljava/lang/String;

    .line 1951
    .line 1952
    invoke-interface {v1, v2, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1953
    .line 1954
    .line 1955
    goto/16 :goto_34

    .line 1956
    .line 1957
    :cond_50
    iget-object v3, v1, Lfwq;->d:Ldqd;

    .line 1958
    .line 1959
    if-nez v3, :cond_51

    .line 1960
    .line 1961
    sget-object v1, Lfwq;->a:Llph;

    .line 1962
    .line 1963
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 1964
    .line 1965
    .line 1966
    move-result-object v1

    .line 1967
    check-cast v1, Llpe;

    .line 1968
    .line 1969
    const-string v2, "[%s] senderIDWriter is null"

    .line 1970
    .line 1971
    sget-object v3, Lfwq;->b:Ljava/lang/String;

    .line 1972
    .line 1973
    invoke-interface {v1, v2, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1974
    .line 1975
    .line 1976
    goto/16 :goto_34

    .line 1977
    .line 1978
    :cond_51
    iget-object v3, v10, Lfww;->b:Lfvu;

    .line 1979
    .line 1980
    iget-object v3, v3, Lfvu;->a:Ljava/lang/String;

    .line 1981
    .line 1982
    invoke-interface {v2}, Ldqc;->a()Ljava/util/List;

    .line 1983
    .line 1984
    .line 1985
    move-result-object v2

    .line 1986
    invoke-static {v2}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 1987
    .line 1988
    .line 1989
    move-result v4

    .line 1990
    invoke-static {v4}, Lobr;->B(I)I

    .line 1991
    .line 1992
    .line 1993
    move-result v4

    .line 1994
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 1995
    .line 1996
    const/16 v6, 0x10

    .line 1997
    .line 1998
    invoke-static {v4, v6}, Logl;->i(II)I

    .line 1999
    .line 2000
    .line 2001
    move-result v4

    .line 2002
    invoke-direct {v5, v4}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 2003
    .line 2004
    .line 2005
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2006
    .line 2007
    .line 2008
    move-result-object v2

    .line 2009
    :goto_30
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2010
    .line 2011
    .line 2012
    move-result v4

    .line 2013
    if-eqz v4, :cond_52

    .line 2014
    .line 2015
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2016
    .line 2017
    .line 2018
    move-result-object v4

    .line 2019
    move-object v6, v4

    .line 2020
    check-cast v6, Lfws;

    .line 2021
    .line 2022
    iget-object v6, v6, Lfws;->a:Ljava/lang/String;

    .line 2023
    .line 2024
    invoke-interface {v5, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2025
    .line 2026
    .line 2027
    goto :goto_30

    .line 2028
    :cond_52
    iget-object v2, v10, Lfww;->c:Ljava/util/List;

    .line 2029
    .line 2030
    new-instance v4, Ljava/util/ArrayList;

    .line 2031
    .line 2032
    invoke-static {v2}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 2033
    .line 2034
    .line 2035
    move-result v6

    .line 2036
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 2037
    .line 2038
    .line 2039
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2040
    .line 2041
    .line 2042
    move-result-object v2

    .line 2043
    :goto_31
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2044
    .line 2045
    .line 2046
    move-result v6

    .line 2047
    if-eqz v6, :cond_53

    .line 2048
    .line 2049
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2050
    .line 2051
    .line 2052
    move-result-object v6

    .line 2053
    check-cast v6, Lfxj;

    .line 2054
    .line 2055
    iget-object v6, v6, Lfxj;->b:Ljava/lang/String;

    .line 2056
    .line 2057
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 2058
    .line 2059
    .line 2060
    goto :goto_31

    .line 2061
    :cond_53
    invoke-static {v4}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 2062
    .line 2063
    .line 2064
    move-result-object v2

    .line 2065
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2066
    .line 2067
    .line 2068
    move-result-object v2

    .line 2069
    :goto_32
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2070
    .line 2071
    .line 2072
    move-result v4

    .line 2073
    if-eqz v4, :cond_55

    .line 2074
    .line 2075
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2076
    .line 2077
    .line 2078
    move-result-object v4

    .line 2079
    check-cast v4, Ljava/lang/String;

    .line 2080
    .line 2081
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2082
    .line 2083
    .line 2084
    move-result-object v6

    .line 2085
    check-cast v6, Lfws;

    .line 2086
    .line 2087
    if-eqz v6, :cond_54

    .line 2088
    .line 2089
    iget-object v4, v10, Lfww;->e:Lfvl;

    .line 2090
    .line 2091
    const-string v7, "threadId"

    .line 2092
    .line 2093
    invoke-static {v4, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2094
    .line 2095
    .line 2096
    iget-boolean v7, v6, Lfws;->c:Z

    .line 2097
    .line 2098
    iget-object v9, v6, Lfws;->b:Ljava/lang/String;

    .line 2099
    .line 2100
    iget-object v11, v6, Lfws;->a:Ljava/lang/String;

    .line 2101
    .line 2102
    iget-object v6, v6, Lfws;->d:Ljava/util/Set;

    .line 2103
    .line 2104
    invoke-static {v6, v4}, Lobr;->A(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 2105
    .line 2106
    .line 2107
    move-result-object v4

    .line 2108
    new-instance v6, Lfws;

    .line 2109
    .line 2110
    invoke-direct {v6, v11, v9, v7, v4}, Lfws;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;)V

    .line 2111
    .line 2112
    .line 2113
    const/4 v9, 0x0

    .line 2114
    goto :goto_33

    .line 2115
    :cond_54
    iget-object v6, v10, Lfww;->e:Lfvl;

    .line 2116
    .line 2117
    new-instance v7, Lfws;

    .line 2118
    .line 2119
    invoke-static {v6}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 2120
    .line 2121
    .line 2122
    move-result-object v6

    .line 2123
    const/4 v9, 0x0

    .line 2124
    invoke-direct {v7, v4, v3, v9, v6}, Lfws;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;)V

    .line 2125
    .line 2126
    .line 2127
    :goto_33
    iget-object v4, v1, Lfwq;->d:Ldqd;

    .line 2128
    .line 2129
    invoke-interface {v4}, Ldqd;->a()V

    .line 2130
    .line 2131
    .line 2132
    goto :goto_32

    .line 2133
    :cond_55
    :goto_34
    if-eqz v34, :cond_56

    .line 2134
    .line 2135
    goto :goto_35

    .line 2136
    :cond_56
    sget-object v1, Lfwi;->d:Llph;

    .line 2137
    .line 2138
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 2139
    .line 2140
    .line 2141
    move-result-object v1

    .line 2142
    check-cast v1, Llpe;

    .line 2143
    .line 2144
    const-string v2, "[ConversationReconstructionConnector] exit because sender could not be identified."

    .line 2145
    .line 2146
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 2147
    .line 2148
    .line 2149
    monitor-exit p0

    .line 2150
    return-void

    .line 2151
    :cond_57
    :goto_35
    :try_start_3
    iget-boolean v1, v8, Lfwi;->b:Z

    .line 2152
    .line 2153
    if-eqz v1, :cond_58

    .line 2154
    .line 2155
    if-eqz p4, :cond_58

    .line 2156
    .line 2157
    iget-wide v1, v8, Lfwi;->c:J

    .line 2158
    .line 2159
    const-wide/16 v3, 0x0

    .line 2160
    .line 2161
    cmp-long v1, v1, v3

    .line 2162
    .line 2163
    if-eqz v1, :cond_58

    .line 2164
    .line 2165
    sget-object v1, Lfwi;->d:Llph;

    .line 2166
    .line 2167
    invoke-virtual {v1}, Llpf;->m()Lloq;

    .line 2168
    .line 2169
    .line 2170
    move-result-object v1

    .line 2171
    iget-object v2, v10, Lfww;->a:Lfvk;

    .line 2172
    .line 2173
    const-string v3, "[%s] handleScrollingEvent: %s"

    .line 2174
    .line 2175
    sget-object v4, Lfwi;->a:Ljava/lang/String;

    .line 2176
    .line 2177
    invoke-interface {v1, v3, v4, v2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2178
    .line 2179
    .line 2180
    invoke-static {v10}, Lfwi;->l(Lfww;)Lfvg;

    .line 2181
    .line 2182
    .line 2183
    move-result-object v1

    .line 2184
    if-eqz v1, :cond_5d

    .line 2185
    .line 2186
    iget-object v2, v8, Lfwi;->k:Ljava/util/Map;

    .line 2187
    .line 2188
    iget-object v3, v8, Lfwi;->h:Lokh;

    .line 2189
    .line 2190
    new-instance v4, Lfwg;

    .line 2191
    .line 2192
    const/4 v5, 0x0

    .line 2193
    invoke-direct {v4, v8, v1, v10, v5}, Lfwg;-><init>(Lfwi;Lfvg;Lfww;Loei;)V

    .line 2194
    .line 2195
    .line 2196
    invoke-static {v3, v5, v5, v4, v14}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 2197
    .line 2198
    .line 2199
    move-result-object v3

    .line 2200
    invoke-interface {v2, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2201
    .line 2202
    .line 2203
    move-result-object v1

    .line 2204
    check-cast v1, Lolm;

    .line 2205
    .line 2206
    if-eqz v1, :cond_5d

    .line 2207
    .line 2208
    invoke-static {v1}, Lokl;->o(Lolm;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 2209
    .line 2210
    .line 2211
    monitor-exit p0

    .line 2212
    return-void

    .line 2213
    :cond_58
    move-object/from16 v2, v35

    .line 2214
    .line 2215
    :try_start_4
    invoke-direct {v8, v2}, Lfwi;->j(Lfvg;)V

    .line 2216
    .line 2217
    .line 2218
    iget-boolean v1, v8, Lfwi;->b:Z

    .line 2219
    .line 2220
    if-nez v1, :cond_59

    .line 2221
    .line 2222
    if-nez p4, :cond_5d

    .line 2223
    .line 2224
    :cond_59
    iget-object v1, v8, Lfwi;->j:Landroid/util/LruCache;

    .line 2225
    .line 2226
    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2227
    .line 2228
    .line 2229
    move-result-object v1

    .line 2230
    check-cast v1, Lfwc;

    .line 2231
    .line 2232
    if-eqz v1, :cond_5d

    .line 2233
    .line 2234
    iget-object v3, v1, Lfwc;->c:Lfwd;

    .line 2235
    .line 2236
    sget-object v4, Lfwd;->e:Lfwd;

    .line 2237
    .line 2238
    if-ne v3, v4, :cond_5b

    .line 2239
    .line 2240
    iget-object v3, v10, Lfww;->h:Lfvv;

    .line 2241
    .line 2242
    sget-object v4, Lfvv;->d:Lfvv;

    .line 2243
    .line 2244
    if-eq v3, v4, :cond_5a

    .line 2245
    .line 2246
    sget-object v4, Lfvv;->e:Lfvv;

    .line 2247
    .line 2248
    if-ne v3, v4, :cond_5d

    .line 2249
    .line 2250
    :cond_5a
    sget-object v3, Lfwi;->d:Llph;

    .line 2251
    .line 2252
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 2253
    .line 2254
    .line 2255
    move-result-object v3

    .line 2256
    const-string v4, "[%s][onConversationTurn] Post-exited background events detected, buffering event for package %s."

    .line 2257
    .line 2258
    sget-object v5, Lfwi;->a:Ljava/lang/String;

    .line 2259
    .line 2260
    move-object/from16 v9, v33

    .line 2261
    .line 2262
    invoke-interface {v3, v4, v5, v9}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2263
    .line 2264
    .line 2265
    iget-object v3, v1, Lfwc;->f:Ljava/util/List;

    .line 2266
    .line 2267
    invoke-static {v3, v10}, Lobr;->an(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 2268
    .line 2269
    .line 2270
    move-result-object v3

    .line 2271
    invoke-static {v3, v14}, Lobr;->ar(Ljava/util/List;I)Ljava/util/List;

    .line 2272
    .line 2273
    .line 2274
    move-result-object v3

    .line 2275
    const/16 v4, 0x1f

    .line 2276
    .line 2277
    const/4 v5, 0x0

    .line 2278
    invoke-static {v1, v5, v3, v4}, Lfwc;->b(Lfwc;Lfww;Ljava/util/List;I)Lfwc;

    .line 2279
    .line 2280
    .line 2281
    move-result-object v1

    .line 2282
    iget-object v3, v8, Lfwi;->j:Landroid/util/LruCache;

    .line 2283
    .line 2284
    invoke-virtual {v3, v2, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 2285
    .line 2286
    .line 2287
    monitor-exit p0

    .line 2288
    return-void

    .line 2289
    :cond_5b
    move-object/from16 v9, v33

    .line 2290
    .line 2291
    :try_start_5
    sget-object v4, Lfwd;->a:Lfwd;

    .line 2292
    .line 2293
    if-ne v3, v4, :cond_5c

    .line 2294
    .line 2295
    iget-object v3, v10, Lfww;->b:Lfvu;

    .line 2296
    .line 2297
    iget-object v4, v10, Lfww;->e:Lfvl;

    .line 2298
    .line 2299
    invoke-static {v10}, Lfwi;->m(Lfww;)Ljava/util/List;

    .line 2300
    .line 2301
    .line 2302
    move-result-object v5

    .line 2303
    iget-object v7, v1, Lfwc;->e:Lj$/time/Instant;

    .line 2304
    .line 2305
    sget-object v6, Lfwd;->b:Lfwd;

    .line 2306
    .line 2307
    move-object/from16 v1, p0

    .line 2308
    .line 2309
    invoke-direct/range {v1 .. v7}, Lfwi;->h(Lfvg;Lfvu;Lfvl;Ljava/util/List;Lfwd;Lj$/time/Instant;)V

    .line 2310
    .line 2311
    .line 2312
    :cond_5c
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 2313
    .line 2314
    .line 2315
    invoke-direct {v8, v9, v10}, Lfwi;->i(Ljava/lang/String;Lfww;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 2316
    .line 2317
    .line 2318
    monitor-exit p0

    .line 2319
    return-void

    .line 2320
    :cond_5d
    :goto_36
    monitor-exit p0

    .line 2321
    return-void

    .line 2322
    :catchall_0
    move-exception v0

    .line 2323
    move-object v1, v0

    .line 2324
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 2325
    throw v1
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
    .line 3113
    .line 3114
    .line 3115
    .line 3116
    .line 3117
    .line 3118
    .line 3119
    .line 3120
    .line 3121
    .line 3122
    .line 3123
    .line 3124
    .line 3125
    .line 3126
    .line 3127
    .line 3128
    .line 3129
    .line 3130
    .line 3131
    .line 3132
    .line 3133
    .line 3134
    .line 3135
    .line 3136
    .line 3137
    .line 3138
    .line 3139
    .line 3140
    .line 3141
    .line 3142
    .line 3143
    .line 3144
    .line 3145
    .line 3146
    .line 3147
    .line 3148
    .line 3149
    .line 3150
    .line 3151
    .line 3152
    .line 3153
    .line 3154
    .line 3155
    .line 3156
    .line 3157
    .line 3158
    .line 3159
    .line 3160
    .line 3161
    .line 3162
    .line 3163
    .line 3164
    .line 3165
    .line 3166
    .line 3167
    .line 3168
    .line 3169
    .line 3170
    .line 3171
    .line 3172
    .line 3173
    .line 3174
    .line 3175
    .line 3176
    .line 3177
    .line 3178
    .line 3179
    .line 3180
    .line 3181
    .line 3182
    .line 3183
    .line 3184
    .line 3185
    .line 3186
    .line 3187
    .line 3188
    .line 3189
    .line 3190
    .line 3191
    .line 3192
    .line 3193
    .line 3194
    .line 3195
    .line 3196
    .line 3197
    .line 3198
    .line 3199
.end method
