.class public final Lntg;
.super Lnim;
.source "PG"

# interfaces
.implements Lnhn;


# static fields
.field static final a:Ljava/util/logging/Logger;

.field static final b:Lnkf;

.field static final c:Lnkf;

.field public static final d:Lntr;

.field public static final e:Lnhm;

.field public static final f:Lnib;

.field public static final g:Lnfz;


# instance fields
.field public A:Z

.field public volatile B:Z

.field public final C:Lnop;

.field public final D:Lnoq;

.field public final E:Lnos;

.field public final F:Lnfy;

.field public final G:Lnhl;

.field public final H:Lntd;

.field public I:Lntr;

.field public J:Z

.field public final K:Z

.field public final L:J

.field public final M:J

.field public final N:Z

.field final O:Lnro;

.field public final P:Lnsq;

.field public Q:I

.field public final R:Lnzl;

.field private final S:Ljava/lang/String;

.field private final T:Ljava/net/URI;

.field private final U:Lnjk;

.field private final V:Lnjd;

.field private final W:Lnud;

.field private final X:Lnsu;

.field private final Y:Lnsu;

.field private final Z:J

.field private final aa:Lnfx;

.field private volatile ab:Lnig;

.field private final ac:Ljava/util/Set;

.field private final ad:Ljava/util/concurrent/CountDownLatch;

.field private final ae:Lnts;

.field private final af:Lnvd;

.field private final ag:Lpar;

.field public final h:Lnho;

.field public final i:Lnpg;

.field public final j:Lnte;

.field public final k:Ljava/util/concurrent/Executor;

.field public final l:Lnxv;

.field final m:Lnkl;

.field public final n:Lngx;

.field public final o:Lnpo;

.field public final p:Ljava/util/List;

.field public q:Lnjj;

.field public r:Z

.field public s:Lnsx;

.field public t:Z

.field public final u:Ljava/util/Set;

.field public v:Ljava/util/Collection;

.field public final w:Ljava/lang/Object;

.field public final x:Lnqc;

.field public final y:Lntf;

.field public final z:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-class v0, Lntg;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lntg;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    sget-object v0, Lnkf;->k:Lnkf;

    .line 14
    .line 15
    const-string v1, "Channel shutdownNow invoked"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 18
    .line 19
    .line 20
    sget-object v0, Lnkf;->k:Lnkf;

    .line 21
    .line 22
    const-string v1, "Channel shutdown invoked"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sput-object v0, Lntg;->b:Lnkf;

    .line 29
    .line 30
    sget-object v0, Lnkf;->k:Lnkf;

    .line 31
    .line 32
    const-string v1, "Subchannel shutdown invoked"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lntg;->c:Lnkf;

    .line 39
    .line 40
    new-instance v0, Lntr;

    .line 41
    .line 42
    new-instance v3, Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v4, Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v2, 0x0

    .line 55
    const/4 v5, 0x0

    .line 56
    move-object v1, v0

    .line 57
    invoke-direct/range {v1 .. v7}, Lntr;-><init>(Lntp;Ljava/util/Map;Ljava/util/Map;Lnvx;Ljava/lang/Object;Ljava/util/Map;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lntg;->d:Lntr;

    .line 61
    .line 62
    new-instance v0, Lnsl;

    .line 63
    .line 64
    invoke-direct {v0}, Lnsl;-><init>()V

    .line 65
    .line 66
    .line 67
    sput-object v0, Lntg;->e:Lnhm;

    .line 68
    .line 69
    new-instance v0, Lnue;

    .line 70
    .line 71
    invoke-direct {v0}, Lnue;-><init>()V

    .line 72
    .line 73
    .line 74
    sput-object v0, Lntg;->f:Lnib;

    .line 75
    .line 76
    new-instance v0, Lnsp;

    .line 77
    .line 78
    invoke-direct {v0}, Lnsp;-><init>()V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lntg;->g:Lnfz;

    .line 82
    .line 83
    return-void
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
.end method

.method public constructor <init>(Lntm;Lnpg;Ljava/net/URI;Lnjk;Lnud;Llab;Ljava/util/List;Lnxv;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p8

    .line 12
    .line 13
    invoke-direct/range {p0 .. p0}, Lnim;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v14, Lnkl;

    .line 17
    .line 18
    new-instance v6, Lnso;

    .line 19
    .line 20
    invoke-direct {v6, v0}, Lnso;-><init>(Lntg;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {v14, v6}, Lnkl;-><init>(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 24
    .line 25
    .line 26
    iput-object v14, v0, Lntg;->m:Lnkl;

    .line 27
    .line 28
    new-instance v6, Lnpo;

    .line 29
    .line 30
    invoke-direct {v6}, Lnpo;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v6, v0, Lntg;->o:Lnpo;

    .line 34
    .line 35
    new-instance v6, Ljava/util/HashSet;

    .line 36
    .line 37
    const/16 v7, 0x10

    .line 38
    .line 39
    const/high16 v8, 0x3f400000    # 0.75f

    .line 40
    .line 41
    invoke-direct {v6, v7, v8}, Ljava/util/HashSet;-><init>(IF)V

    .line 42
    .line 43
    .line 44
    iput-object v6, v0, Lntg;->u:Ljava/util/Set;

    .line 45
    .line 46
    new-instance v6, Ljava/lang/Object;

    .line 47
    .line 48
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v6, v0, Lntg;->w:Ljava/lang/Object;

    .line 52
    .line 53
    new-instance v6, Ljava/util/HashSet;

    .line 54
    .line 55
    const/4 v15, 0x1

    .line 56
    invoke-direct {v6, v15, v8}, Ljava/util/HashSet;-><init>(IF)V

    .line 57
    .line 58
    .line 59
    iput-object v6, v0, Lntg;->ac:Ljava/util/Set;

    .line 60
    .line 61
    new-instance v6, Lntf;

    .line 62
    .line 63
    invoke-direct {v6, v0}, Lntf;-><init>(Lntg;)V

    .line 64
    .line 65
    .line 66
    iput-object v6, v0, Lntg;->y:Lntf;

    .line 67
    .line 68
    new-instance v6, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 69
    .line 70
    const/4 v13, 0x0

    .line 71
    invoke-direct {v6, v13}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 72
    .line 73
    .line 74
    iput-object v6, v0, Lntg;->z:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 75
    .line 76
    new-instance v6, Ljava/util/concurrent/CountDownLatch;

    .line 77
    .line 78
    invoke-direct {v6, v15}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 79
    .line 80
    .line 81
    iput-object v6, v0, Lntg;->ad:Ljava/util/concurrent/CountDownLatch;

    .line 82
    .line 83
    iput v15, v0, Lntg;->Q:I

    .line 84
    .line 85
    sget-object v6, Lntg;->d:Lntr;

    .line 86
    .line 87
    iput-object v6, v0, Lntg;->I:Lntr;

    .line 88
    .line 89
    iput-boolean v13, v0, Lntg;->J:Z

    .line 90
    .line 91
    new-instance v6, Lnzl;

    .line 92
    .line 93
    const/4 v7, 0x0

    .line 94
    invoke-direct {v6, v7}, Lnzl;-><init>([B)V

    .line 95
    .line 96
    .line 97
    iput-object v6, v0, Lntg;->R:Lnzl;

    .line 98
    .line 99
    sget-object v6, Lngu;->c:Logl;

    .line 100
    .line 101
    new-instance v12, Lnst;

    .line 102
    .line 103
    invoke-direct {v12, v0}, Lnst;-><init>(Lntg;)V

    .line 104
    .line 105
    .line 106
    iput-object v12, v0, Lntg;->ae:Lnts;

    .line 107
    .line 108
    new-instance v6, Lnsv;

    .line 109
    .line 110
    invoke-direct {v6, v0}, Lnsv;-><init>(Lntg;)V

    .line 111
    .line 112
    .line 113
    iput-object v6, v0, Lntg;->O:Lnro;

    .line 114
    .line 115
    new-instance v6, Lnsq;

    .line 116
    .line 117
    invoke-direct {v6, v0}, Lnsq;-><init>(Lntg;)V

    .line 118
    .line 119
    .line 120
    iput-object v6, v0, Lntg;->P:Lnsq;

    .line 121
    .line 122
    iget-object v6, v1, Lntm;->k:Ljava/lang/String;

    .line 123
    .line 124
    const-string v7, "target"

    .line 125
    .line 126
    invoke-static {v6, v7}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iput-object v6, v0, Lntg;->S:Ljava/lang/String;

    .line 130
    .line 131
    const-string v7, "Channel"

    .line 132
    .line 133
    invoke-static {v7, v6}, Lnho;->b(Ljava/lang/String;Ljava/lang/String;)Lnho;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    iput-object v7, v0, Lntg;->h:Lnho;

    .line 138
    .line 139
    const-string v8, "timeProvider"

    .line 140
    .line 141
    invoke-static {v5, v8}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    iput-object v5, v0, Lntg;->l:Lnxv;

    .line 145
    .line 146
    iget-object v8, v1, Lntm;->f:Lnud;

    .line 147
    .line 148
    const-string v9, "executorPool"

    .line 149
    .line 150
    invoke-static {v8, v9}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iput-object v8, v0, Lntg;->W:Lnud;

    .line 154
    .line 155
    invoke-interface {v8}, Lnud;->a()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v11

    .line 159
    const-string v8, "executor"

    .line 160
    .line 161
    invoke-static {v11, v8}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    iput-object v11, v0, Lntg;->k:Ljava/util/concurrent/Executor;

    .line 165
    .line 166
    new-instance v10, Lnsu;

    .line 167
    .line 168
    iget-object v8, v1, Lntm;->g:Lnud;

    .line 169
    .line 170
    const-string v9, "offloadExecutorPool"

    .line 171
    .line 172
    invoke-static {v8, v9}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    invoke-direct {v10, v8}, Lnsu;-><init>(Lnud;)V

    .line 176
    .line 177
    .line 178
    iput-object v10, v0, Lntg;->Y:Lnsu;

    .line 179
    .line 180
    new-instance v9, Lnoo;

    .line 181
    .line 182
    invoke-direct {v9, v2, v10}, Lnoo;-><init>(Lnpg;Ljava/util/concurrent/Executor;)V

    .line 183
    .line 184
    .line 185
    iput-object v9, v0, Lntg;->i:Lnpg;

    .line 186
    .line 187
    new-instance v8, Lnoo;

    .line 188
    .line 189
    invoke-direct {v8, v2, v10}, Lnoo;-><init>(Lnpg;Ljava/util/concurrent/Executor;)V

    .line 190
    .line 191
    .line 192
    new-instance v2, Lnte;

    .line 193
    .line 194
    invoke-interface {v9}, Lnpg;->c()Ljava/util/concurrent/ScheduledExecutorService;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    invoke-direct {v2, v8}, Lnte;-><init>(Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 199
    .line 200
    .line 201
    iput-object v2, v0, Lntg;->j:Lnte;

    .line 202
    .line 203
    new-instance v8, Lnos;

    .line 204
    .line 205
    move-object/from16 v16, v14

    .line 206
    .line 207
    invoke-interface/range {p8 .. p8}, Lnxv;->a()J

    .line 208
    .line 209
    .line 210
    move-result-wide v13

    .line 211
    new-instance v15, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    move-object/from16 v17, v9

    .line 214
    .line 215
    const-string v9, "Channel for \'"

    .line 216
    .line 217
    invoke-direct {v15, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    const-string v6, "\'"

    .line 224
    .line 225
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-direct {v8, v7, v13, v14, v6}, Lnos;-><init>(Lnho;JLjava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iput-object v8, v0, Lntg;->E:Lnos;

    .line 236
    .line 237
    new-instance v13, Lnor;

    .line 238
    .line 239
    invoke-direct {v13, v8, v5}, Lnor;-><init>(Lnos;Lnxv;)V

    .line 240
    .line 241
    .line 242
    iput-object v13, v0, Lntg;->F:Lnfy;

    .line 243
    .line 244
    sget-object v8, Lnrh;->l:Lnjs;

    .line 245
    .line 246
    iget-boolean v6, v1, Lntm;->q:Z

    .line 247
    .line 248
    iput-boolean v6, v0, Lntg;->N:Z

    .line 249
    .line 250
    new-instance v7, Lpar;

    .line 251
    .line 252
    invoke-static {}, Lnil;->b()Lnil;

    .line 253
    .line 254
    .line 255
    move-result-object v9

    .line 256
    invoke-direct {v7, v9}, Lpar;-><init>(Lnil;)V

    .line 257
    .line 258
    .line 259
    iput-object v7, v0, Lntg;->ag:Lpar;

    .line 260
    .line 261
    iput-object v3, v0, Lntg;->T:Ljava/net/URI;

    .line 262
    .line 263
    iput-object v4, v0, Lntg;->U:Lnjk;

    .line 264
    .line 265
    new-instance v14, Lnji;

    .line 266
    .line 267
    invoke-direct {v14, v6, v7}, Lnji;-><init>(ZLpar;)V

    .line 268
    .line 269
    .line 270
    const/16 v6, 0x1bb

    .line 271
    .line 272
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    invoke-static {v8}, Lhgz;->at(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    invoke-static/range {v16 .. v16}, Lhgz;->at(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    invoke-static {v2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    invoke-static {v13}, Lhgz;->at(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    new-instance v15, Lnjd;

    .line 289
    .line 290
    move-object v6, v15

    .line 291
    move-object/from16 v9, v16

    .line 292
    .line 293
    move-object/from16 v18, v10

    .line 294
    .line 295
    move-object v10, v14

    .line 296
    move-object v14, v11

    .line 297
    move-object v11, v2

    .line 298
    move-object v2, v12

    .line 299
    move-object v12, v13

    .line 300
    const/4 v5, 0x0

    .line 301
    move-object/from16 v13, v18

    .line 302
    .line 303
    invoke-direct/range {v6 .. v13}, Lnjd;-><init>(Ljava/lang/Integer;Lnjs;Lnkl;Lnji;Ljava/util/concurrent/ScheduledExecutorService;Lnfy;Ljava/util/concurrent/Executor;)V

    .line 304
    .line 305
    .line 306
    iput-object v15, v0, Lntg;->V:Lnjd;

    .line 307
    .line 308
    invoke-static {v3, v4, v15}, Lntg;->l(Ljava/net/URI;Lnjk;Lnjd;)Lnjj;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    iput-object v3, v0, Lntg;->q:Lnjj;

    .line 313
    .line 314
    new-instance v3, Lnsu;

    .line 315
    .line 316
    move-object/from16 v4, p5

    .line 317
    .line 318
    invoke-direct {v3, v4}, Lnsu;-><init>(Lnud;)V

    .line 319
    .line 320
    .line 321
    iput-object v3, v0, Lntg;->X:Lnsu;

    .line 322
    .line 323
    new-instance v3, Lnqc;

    .line 324
    .line 325
    move-object/from16 v4, v16

    .line 326
    .line 327
    invoke-direct {v3, v14, v4}, Lnqc;-><init>(Ljava/util/concurrent/Executor;Lnkl;)V

    .line 328
    .line 329
    .line 330
    iput-object v3, v0, Lntg;->x:Lnqc;

    .line 331
    .line 332
    iput-object v2, v3, Lnqc;->f:Lnts;

    .line 333
    .line 334
    new-instance v6, Lnqa;

    .line 335
    .line 336
    const/4 v7, 0x1

    .line 337
    invoke-direct {v6, v2, v7}, Lnqa;-><init>(Ljava/lang/Object;I)V

    .line 338
    .line 339
    .line 340
    iput-object v6, v3, Lnqc;->c:Ljava/lang/Runnable;

    .line 341
    .line 342
    new-instance v6, Lnqa;

    .line 343
    .line 344
    invoke-direct {v6, v2, v5}, Lnqa;-><init>(Ljava/lang/Object;I)V

    .line 345
    .line 346
    .line 347
    iput-object v6, v3, Lnqc;->d:Ljava/lang/Runnable;

    .line 348
    .line 349
    new-instance v6, Lnqa;

    .line 350
    .line 351
    const/4 v8, 0x2

    .line 352
    invoke-direct {v6, v2, v8}, Lnqa;-><init>(Ljava/lang/Object;I)V

    .line 353
    .line 354
    .line 355
    iput-object v6, v3, Lnqc;->e:Ljava/lang/Runnable;

    .line 356
    .line 357
    iput-boolean v7, v0, Lntg;->K:Z

    .line 358
    .line 359
    new-instance v2, Lntd;

    .line 360
    .line 361
    iget-object v3, v0, Lntg;->q:Lnjj;

    .line 362
    .line 363
    invoke-virtual {v3}, Lnjj;->a()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-direct {v2, v0, v3}, Lntd;-><init>(Lntg;Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    iput-object v2, v0, Lntg;->H:Lntd;

    .line 371
    .line 372
    move-object/from16 v3, p7

    .line 373
    .line 374
    invoke-static {v2, v3}, Logl;->S(Lnfx;Ljava/util/List;)Lnfx;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    iput-object v2, v0, Lntg;->aa:Lnfx;

    .line 379
    .line 380
    new-instance v2, Ljava/util/ArrayList;

    .line 381
    .line 382
    iget-object v3, v1, Lntm;->j:Ljava/util/List;

    .line 383
    .line 384
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 385
    .line 386
    .line 387
    iput-object v2, v0, Lntg;->p:Ljava/util/List;

    .line 388
    .line 389
    const-string v2, "stopwatchSupplier"

    .line 390
    .line 391
    move-object/from16 v3, p6

    .line 392
    .line 393
    invoke-static {v3, v2}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 394
    .line 395
    .line 396
    iget-wide v2, v1, Lntm;->p:J

    .line 397
    .line 398
    const-wide/16 v9, -0x1

    .line 399
    .line 400
    cmp-long v6, v2, v9

    .line 401
    .line 402
    if-nez v6, :cond_0

    .line 403
    .line 404
    iput-wide v9, v0, Lntg;->Z:J

    .line 405
    .line 406
    goto :goto_1

    .line 407
    :cond_0
    sget-wide v9, Lntm;->c:J

    .line 408
    .line 409
    cmp-long v6, v2, v9

    .line 410
    .line 411
    if-ltz v6, :cond_1

    .line 412
    .line 413
    move v15, v7

    .line 414
    goto :goto_0

    .line 415
    :cond_1
    move v15, v5

    .line 416
    :goto_0
    const-string v5, "invalid idleTimeoutMillis %s"

    .line 417
    .line 418
    invoke-static {v15, v5, v2, v3}, Lhgz;->ae(ZLjava/lang/String;J)V

    .line 419
    .line 420
    .line 421
    iget-wide v2, v1, Lntm;->p:J

    .line 422
    .line 423
    iput-wide v2, v0, Lntg;->Z:J

    .line 424
    .line 425
    :goto_1
    new-instance v2, Lnvd;

    .line 426
    .line 427
    new-instance v3, Lnsn;

    .line 428
    .line 429
    invoke-direct {v3, v0, v8}, Lnsn;-><init>(Ljava/lang/Object;I)V

    .line 430
    .line 431
    .line 432
    invoke-interface/range {v17 .. v17}, Lnpg;->c()Ljava/util/concurrent/ScheduledExecutorService;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    new-instance v6, Lkzz;

    .line 437
    .line 438
    invoke-direct {v6}, Lkzz;-><init>()V

    .line 439
    .line 440
    .line 441
    invoke-direct {v2, v3, v4, v5, v6}, Lnvd;-><init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;Lkzz;)V

    .line 442
    .line 443
    .line 444
    iput-object v2, v0, Lntg;->af:Lnvd;

    .line 445
    .line 446
    iget-object v2, v1, Lntm;->n:Lngx;

    .line 447
    .line 448
    const-string v3, "decompressorRegistry"

    .line 449
    .line 450
    invoke-static {v2, v3}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    iput-object v2, v0, Lntg;->n:Lngx;

    .line 454
    .line 455
    iget-object v2, v1, Lntm;->o:Lngg;

    .line 456
    .line 457
    const-string v3, "compressorRegistry"

    .line 458
    .line 459
    invoke-static {v2, v3}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    const-wide/32 v2, 0x1000000

    .line 463
    .line 464
    .line 465
    iput-wide v2, v0, Lntg;->M:J

    .line 466
    .line 467
    const-wide/32 v2, 0x100000

    .line 468
    .line 469
    .line 470
    iput-wide v2, v0, Lntg;->L:J

    .line 471
    .line 472
    new-instance v2, Lnsm;

    .line 473
    .line 474
    move-object/from16 v3, p8

    .line 475
    .line 476
    invoke-direct {v2, v3}, Lnsm;-><init>(Lnxv;)V

    .line 477
    .line 478
    .line 479
    iput-object v2, v0, Lntg;->C:Lnop;

    .line 480
    .line 481
    invoke-interface {v2}, Lnop;->a()Lnoq;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    iput-object v2, v0, Lntg;->D:Lnoq;

    .line 486
    .line 487
    iget-object v1, v1, Lntm;->r:Lnhl;

    .line 488
    .line 489
    invoke-static {v1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    iput-object v1, v0, Lntg;->G:Lnhl;

    .line 493
    .line 494
    iget-object v1, v1, Lnhl;->d:Ljava/util/concurrent/ConcurrentNavigableMap;

    .line 495
    .line 496
    invoke-static {v1, v0}, Lnhl;->b(Ljava/util/Map;Lnhn;)V

    .line 497
    .line 498
    .line 499
    invoke-static {}, Logl;->O()V

    .line 500
    .line 501
    .line 502
    return-void
.end method

.method static l(Ljava/net/URI;Lnjk;Lnjd;)Lnjj;
    .locals 3

    .line 1
    invoke-virtual {p1, p0, p2}, Lnjk;->a(Ljava/net/URI;Lnjd;)Lnjj;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p2, Lnjd;->e:Ljava/util/concurrent/ScheduledExecutorService;

    .line 8
    .line 9
    iget-object v0, p2, Lnjd;->c:Lnkl;

    .line 10
    .line 11
    new-instance v1, Lnwd;

    .line 12
    .line 13
    new-instance v2, Lnom;

    .line 14
    .line 15
    invoke-direct {v2, p0, v0}, Lnom;-><init>(Ljava/util/concurrent/ScheduledExecutorService;Lnkl;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p2, Lnjd;->c:Lnkl;

    .line 19
    .line 20
    invoke-direct {v1, p1, v2, p0}, Lnwd;-><init>(Lnjj;Lnwa;Lnkl;)V

    .line 21
    .line 22
    .line 23
    return-object v1

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const-string p2, "cannot create a NameResolver for "

    .line 35
    .line 36
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1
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
.end method


# virtual methods
.method public final a(Lnjc;Lnfw;)Lnfz;
    .locals 0

    .line 1
    iget-object p0, p0, Lntg;->aa:Lnfx;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lnfx;->a(Lnjc;Lnfw;)Lnfz;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lntg;->aa:Lnfx;

    .line 2
    .line 3
    invoke-virtual {p0}, Lnfx;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final c()Lnho;
    .locals 0

    .line 1
    iget-object p0, p0, Lntg;->h:Lnho;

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

.method public final bridge synthetic d()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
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

.method public final e(Lnfw;)Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    iget-object p1, p1, Lnfw;->c:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lntg;->k:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object p1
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
.end method

.method public final f(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lntg;->af:Lnvd;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lnvd;->e:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lnvd;->f:Ljava/util/concurrent/ScheduledFuture;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-interface {p1, v0}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lnvd;->f:Ljava/util/concurrent/ScheduledFuture;

    .line 17
    .line 18
    :cond_0
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method final g()V
    .locals 3

    .line 1
    iget-object v0, p0, Lntg;->m:Lnkl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lnkl;->c()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lntg;->z:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-boolean v0, p0, Lntg;->t:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object v0, p0, Lntg;->O:Lnro;

    .line 20
    .line 21
    iget-object v0, v0, Lnro;->b:Ljava/util/Set;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p0, v0}, Lntg;->f(Z)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p0}, Lntg;->i()V

    .line 35
    .line 36
    .line 37
    :goto_0
    iget-object v0, p0, Lntg;->s:Lnsx;

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lntg;->F:Lnfy;

    .line 42
    .line 43
    const/4 v1, 0x2

    .line 44
    const-string v2, "Exiting idle mode"

    .line 45
    .line 46
    invoke-virtual {v0, v1, v2}, Lnfy;->a(ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Lnsx;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lnsx;-><init>(Lntg;)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lntg;->ag:Lpar;

    .line 55
    .line 56
    new-instance v2, Lnog;

    .line 57
    .line 58
    invoke-direct {v2, v1, v0}, Lnog;-><init>(Lpar;Lnia;)V

    .line 59
    .line 60
    .line 61
    iput-object v2, v0, Lnsx;->a:Lnog;

    .line 62
    .line 63
    iput-object v0, p0, Lntg;->s:Lnsx;

    .line 64
    .line 65
    iget-object v1, p0, Lntg;->o:Lnpo;

    .line 66
    .line 67
    sget-object v2, Lngi;->a:Lngi;

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Lnpo;->a(Lngi;)V

    .line 70
    .line 71
    .line 72
    new-instance v1, Lnsz;

    .line 73
    .line 74
    iget-object v2, p0, Lntg;->q:Lnjj;

    .line 75
    .line 76
    invoke-direct {v1, p0, v0, v2}, Lnsz;-><init>(Lntg;Lnsx;Lnjj;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lntg;->q:Lnjj;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Lnjj;->c(Lnjg;)V

    .line 82
    .line 83
    .line 84
    const/4 v0, 0x1

    .line 85
    iput-boolean v0, p0, Lntg;->r:Z

    .line 86
    .line 87
    :cond_2
    :goto_1
    return-void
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
.end method

.method public final h()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lntg;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lntg;->z:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lntg;->u:Ljava/util/Set;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lntg;->ac:Ljava/util/Set;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lntg;->F:Lnfy;

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    const-string v2, "Terminated"

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Lnfy;->a(ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lntg;->G:Lnhl;

    .line 39
    .line 40
    iget-object v0, v0, Lnhl;->d:Ljava/util/concurrent/ConcurrentNavigableMap;

    .line 41
    .line 42
    invoke-static {v0, p0}, Lnhl;->c(Ljava/util/Map;Lnhn;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lntg;->W:Lnud;

    .line 46
    .line 47
    iget-object v1, p0, Lntg;->k:Ljava/util/concurrent/Executor;

    .line 48
    .line 49
    invoke-interface {v0, v1}, Lnud;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lntg;->X:Lnsu;

    .line 53
    .line 54
    invoke-virtual {v0}, Lnsu;->b()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lntg;->Y:Lnsu;

    .line 58
    .line 59
    invoke-virtual {v0}, Lnsu;->b()V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lntg;->i:Lnpg;

    .line 63
    .line 64
    invoke-interface {v0}, Lnpg;->close()V

    .line 65
    .line 66
    .line 67
    const/4 v0, 0x1

    .line 68
    iput-boolean v0, p0, Lntg;->B:Z

    .line 69
    .line 70
    iget-object p0, p0, Lntg;->ad:Ljava/util/concurrent/CountDownLatch;

    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 73
    .line 74
    .line 75
    :cond_1
    :goto_0
    return-void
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
.end method

.method public final i()V
    .locals 8

    .line 1
    iget-wide v0, p0, Lntg;->Z:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v2, v0, v2

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p0, p0, Lntg;->af:Lnvd;

    .line 11
    .line 12
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 13
    .line 14
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-virtual {p0}, Lnvd;->a()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    add-long/2addr v2, v0

    .line 23
    const/4 v4, 0x1

    .line 24
    iput-boolean v4, p0, Lnvd;->e:Z

    .line 25
    .line 26
    iget-wide v4, p0, Lnvd;->d:J

    .line 27
    .line 28
    sub-long v4, v2, v4

    .line 29
    .line 30
    const-wide/16 v6, 0x0

    .line 31
    .line 32
    cmp-long v4, v4, v6

    .line 33
    .line 34
    if-ltz v4, :cond_1

    .line 35
    .line 36
    iget-object v4, p0, Lnvd;->f:Ljava/util/concurrent/ScheduledFuture;

    .line 37
    .line 38
    if-nez v4, :cond_3

    .line 39
    .line 40
    :cond_1
    iget-object v4, p0, Lnvd;->f:Ljava/util/concurrent/ScheduledFuture;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    invoke-interface {v4, v5}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    .line 46
    .line 47
    .line 48
    :cond_2
    iget-object v4, p0, Lnvd;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 49
    .line 50
    new-instance v6, Lnvc;

    .line 51
    .line 52
    invoke-direct {v6, p0, v5}, Lnvc;-><init>(Lnvd;I)V

    .line 53
    .line 54
    .line 55
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 56
    .line 57
    invoke-interface {v4, v6, v0, v1, v5}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lnvd;->f:Ljava/util/concurrent/ScheduledFuture;

    .line 62
    .line 63
    :cond_3
    iput-wide v2, p0, Lnvd;->d:J

    .line 64
    .line 65
    return-void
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
.end method

.method public final j(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lntg;->m:Lnkl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lnkl;->c()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-boolean v1, p0, Lntg;->r:Z

    .line 10
    .line 11
    const-string v2, "nameResolver is not started"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lntg;->s:Lnsx;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v1, v0

    .line 23
    :goto_0
    const-string v2, "lbHelper is null"

    .line 24
    .line 25
    invoke-static {v1, v2}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v1, p0, Lntg;->q:Lnjj;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {v1}, Lnjj;->b()V

    .line 34
    .line 35
    .line 36
    iput-boolean v0, p0, Lntg;->r:Z

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, Lntg;->T:Ljava/net/URI;

    .line 41
    .line 42
    iget-object v0, p0, Lntg;->U:Lnjk;

    .line 43
    .line 44
    iget-object v1, p0, Lntg;->V:Lnjd;

    .line 45
    .line 46
    invoke-static {p1, v0, v1}, Lntg;->l(Ljava/net/URI;Lnjk;Lnjd;)Lnjj;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lntg;->q:Lnjj;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iput-object v2, p0, Lntg;->q:Lnjj;

    .line 54
    .line 55
    :cond_3
    :goto_1
    iget-object p1, p0, Lntg;->s:Lnsx;

    .line 56
    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    iget-object p1, p1, Lnsx;->a:Lnog;

    .line 60
    .line 61
    iget-object v0, p1, Lnog;->b:Lnii;

    .line 62
    .line 63
    invoke-virtual {v0}, Lnii;->e()V

    .line 64
    .line 65
    .line 66
    iput-object v2, p1, Lnog;->b:Lnii;

    .line 67
    .line 68
    iput-object v2, p0, Lntg;->s:Lnsx;

    .line 69
    .line 70
    :cond_4
    iput-object v2, p0, Lntg;->ab:Lnig;

    .line 71
    .line 72
    return-void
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
.end method

.method public final k(Lnig;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lntg;->ab:Lnig;

    .line 2
    .line 3
    iget-object p0, p0, Lntg;->x:Lnqc;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lnqc;->a(Lnig;)V

    .line 6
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
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p0}, Lhgz;->aA(Ljava/lang/Object;)Lkzh;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lntg;->h:Lnho;

    .line 6
    .line 7
    const-string v2, "logId"

    .line 8
    .line 9
    iget-wide v3, v1, Lnho;->a:J

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, v4}, Lkzh;->f(Ljava/lang/String;J)V

    .line 12
    .line 13
    .line 14
    const-string v1, "target"

    .line 15
    .line 16
    iget-object p0, p0, Lntg;->S:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1, p0}, Lkzh;->b(Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lkzh;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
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
