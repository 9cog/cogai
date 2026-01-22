.class public final Lbms;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbmc;


# static fields
.field public static final a:J

.field private static final b:Llph;

.field private static final c:D


# instance fields
.field private final d:J

.field private final e:Lmaq;

.field private final f:J

.field private g:J

.field private h:Llgy;

.field private final i:Lbno;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lfmf;->a:Llph;

    .line 2
    .line 3
    const-string v1, "textClassifier(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lbms;->b:Llph;

    .line 9
    .line 10
    const-wide v0, 0x9a7ec800L

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    sput-wide v0, Lbms;->a:J

    .line 16
    .line 17
    const-wide v0, 0x4194997000000000L    # 8.64E7

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    sput-wide v0, Lbms;->c:D

    .line 23
    .line 24
    return-void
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

.method public constructor <init>(Lbno;JLmaq;J)V
    .locals 1

    .line 1
    const-string v0, "usageStatsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lbms;->i:Lbno;

    .line 10
    .line 11
    iput-wide p2, p0, Lbms;->d:J

    .line 12
    .line 13
    iput-object p4, p0, Lbms;->e:Lmaq;

    .line 14
    .line 15
    iput-wide p5, p0, Lbms;->f:J

    .line 16
    .line 17
    const-wide/16 p1, -0x1

    .line 18
    .line 19
    iput-wide p1, p0, Lbms;->g:J

    .line 20
    .line 21
    sget-object p1, Llmh;->a:Llgy;

    .line 22
    .line 23
    iput-object p1, p0, Lbms;->h:Llgy;

    .line 24
    .line 25
    return-void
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
.end method


# virtual methods
.method public final declared-synchronized a()Ljava/util/List;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lbms;->h:Llgy;

    .line 3
    .line 4
    invoke-virtual {v0}, Llgy;->values()Ljava/util/Collection;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lbmr;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v1, v2}, Lbmr;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Lobr;->ap(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lbmb;

    .line 42
    .line 43
    iget-object v2, v2, Lbmb;->a:Ljava/lang/String;

    .line 44
    .line 45
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    monitor-exit p0

    .line 50
    return-object v1

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw v0
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final declared-synchronized b(J)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    new-instance v6, Ljava/util/HashMap;

    .line 15
    .line 16
    iget-object v0, v1, Lbms;->h:Llgy;

    .line 17
    .line 18
    invoke-direct {v6, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual/range {p0 .. p2}, Lbms;->h(J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v7

    .line 25
    invoke-static {v7, v8, v2, v3}, Lbkr;->a(JJ)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-gtz v0, :cond_0

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_0
    invoke-virtual/range {p0 .. p2}, Lbms;->h(J)J

    .line 34
    .line 35
    .line 36
    move-result-wide v9

    .line 37
    invoke-static {v9, v10, v2, v3}, Lbkr;->a(JJ)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-lez v0, :cond_2

    .line 42
    .line 43
    invoke-virtual/range {p0 .. p0}, Lbms;->c()Z

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    if-nez v9, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    if-eqz v10, :cond_2

    .line 63
    .line 64
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    check-cast v10, Ljava/util/Map$Entry;

    .line 69
    .line 70
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    check-cast v11, Ljava/lang/String;

    .line 75
    .line 76
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    move-object v12, v10

    .line 81
    check-cast v12, Lbmb;

    .line 82
    .line 83
    iget-wide v13, v12, Lbmb;->c:D

    .line 84
    .line 85
    invoke-static {v0, v13, v14}, Lbkr;->c(ID)D

    .line 86
    .line 87
    .line 88
    move-result-wide v13

    .line 89
    sget-wide v7, Lbms;->c:D

    .line 90
    .line 91
    invoke-static {v13, v14, v7, v8}, Logl;->h(DD)D

    .line 92
    .line 93
    .line 94
    move-result-wide v15

    .line 95
    const-wide/16 v17, 0x0

    .line 96
    .line 97
    const/16 v19, 0xb

    .line 98
    .line 99
    const-wide/16 v13, 0x0

    .line 100
    .line 101
    invoke-static/range {v12 .. v19}, Lbmb;->a(Lbmb;JDDI)Lbmb;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    invoke-interface {v6, v11, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    :goto_1
    invoke-virtual/range {p0 .. p2}, Lbms;->h(J)J

    .line 110
    .line 111
    .line 112
    move-result-wide v7

    .line 113
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const-string v9, "getInstance(...)"

    .line 118
    .line 119
    invoke-static {v0, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-static {v0, v7}, Lbkr;->b(Ljava/util/Calendar;Ljava/lang/Long;)V

    .line 127
    .line 128
    .line 129
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    const-string v8, "getInstance(...)"

    .line 134
    .line 135
    invoke-static {v7, v8}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    invoke-static {v7, v8}, Lbkr;->b(Ljava/util/Calendar;Ljava/lang/Long;)V

    .line 143
    .line 144
    .line 145
    const/16 v8, 0xe

    .line 146
    .line 147
    const/4 v9, -0x1

    .line 148
    invoke-virtual {v7, v8, v9}, Ljava/util/Calendar;->add(II)V

    .line 149
    .line 150
    .line 151
    iget-object v8, v1, Lbms;->i:Lbno;

    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 154
    .line 155
    .line 156
    move-result-wide v9

    .line 157
    invoke-virtual {v7}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 158
    .line 159
    .line 160
    move-result-wide v11

    .line 161
    invoke-virtual {v8, v9, v10, v11, v12}, Lbno;->a(JJ)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    :cond_3
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    if-eqz v8, :cond_5

    .line 174
    .line 175
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    check-cast v8, Lbmj;

    .line 180
    .line 181
    iget-wide v9, v8, Lbmj;->d:J

    .line 182
    .line 183
    const-wide/16 v11, 0x0

    .line 184
    .line 185
    cmp-long v9, v9, v11

    .line 186
    .line 187
    if-lez v9, :cond_3

    .line 188
    .line 189
    iget-object v9, v8, Lbmj;->a:Ljava/lang/String;

    .line 190
    .line 191
    invoke-interface {v6, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v10

    .line 195
    check-cast v10, Lbmb;

    .line 196
    .line 197
    if-nez v10, :cond_4

    .line 198
    .line 199
    new-instance v10, Lbmb;

    .line 200
    .line 201
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    invoke-direct {v10, v9}, Lbmb;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    :cond_4
    move-object v11, v10

    .line 208
    iget-wide v12, v8, Lbmj;->b:J

    .line 209
    .line 210
    invoke-static {v12, v13, v2, v3}, Lbkr;->a(JJ)I

    .line 211
    .line 212
    .line 213
    move-result v10

    .line 214
    iget-wide v12, v8, Lbmj;->d:J

    .line 215
    .line 216
    long-to-double v12, v12

    .line 217
    invoke-static {v10, v12, v13}, Lbkr;->c(ID)D

    .line 218
    .line 219
    .line 220
    move-result-wide v12

    .line 221
    iget-wide v14, v11, Lbmb;->c:D

    .line 222
    .line 223
    add-double/2addr v14, v12

    .line 224
    sget-wide v12, Lbms;->c:D

    .line 225
    .line 226
    invoke-static {v14, v15, v12, v13}, Logl;->h(DD)D

    .line 227
    .line 228
    .line 229
    move-result-wide v14

    .line 230
    const-wide/16 v16, 0x0

    .line 231
    .line 232
    const/16 v18, 0xb

    .line 233
    .line 234
    const-wide/16 v12, 0x0

    .line 235
    .line 236
    invoke-static/range {v11 .. v18}, Lbmb;->a(Lbmb;JDDI)Lbmb;

    .line 237
    .line 238
    .line 239
    move-result-object v8

    .line 240
    invoke-interface {v6, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_5
    sget-object v7, Lbms;->b:Llph;

    .line 245
    .line 246
    invoke-virtual {v7}, Llpf;->l()Lloq;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    const-string v8, "AppUsageStatsDataManager - foregroundTimeScore refreshed, total number of app foreground time stats events retrieved : %d"

    .line 255
    .line 256
    invoke-interface {v7, v8, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 257
    .line 258
    .line 259
    :goto_3
    invoke-virtual/range {p0 .. p2}, Lbms;->h(J)J

    .line 260
    .line 261
    .line 262
    move-result-wide v7

    .line 263
    cmp-long v0, v2, v7

    .line 264
    .line 265
    if-gtz v0, :cond_6

    .line 266
    .line 267
    goto :goto_5

    .line 268
    :cond_6
    iget-object v0, v1, Lbms;->i:Lbno;

    .line 269
    .line 270
    invoke-virtual {v0, v7, v8, v2, v3}, Lbno;->a(JJ)Ljava/util/List;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 275
    .line 276
    .line 277
    move-result-object v7

    .line 278
    :cond_7
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 279
    .line 280
    .line 281
    move-result v8

    .line 282
    if-eqz v8, :cond_9

    .line 283
    .line 284
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v8

    .line 288
    check-cast v8, Lbmj;

    .line 289
    .line 290
    iget-wide v9, v8, Lbmj;->d:J

    .line 291
    .line 292
    const-wide/16 v11, 0x0

    .line 293
    .line 294
    cmp-long v9, v9, v11

    .line 295
    .line 296
    if-lez v9, :cond_7

    .line 297
    .line 298
    iget-object v9, v8, Lbmj;->a:Ljava/lang/String;

    .line 299
    .line 300
    invoke-interface {v6, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v10

    .line 304
    check-cast v10, Lbmb;

    .line 305
    .line 306
    if-nez v10, :cond_8

    .line 307
    .line 308
    new-instance v10, Lbmb;

    .line 309
    .line 310
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    invoke-direct {v10, v9}, Lbmb;-><init>(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    :cond_8
    move-object v11, v10

    .line 317
    iget-wide v12, v8, Lbmj;->c:J

    .line 318
    .line 319
    iget-wide v14, v11, Lbmb;->b:J

    .line 320
    .line 321
    cmp-long v8, v12, v14

    .line 322
    .line 323
    if-lez v8, :cond_7

    .line 324
    .line 325
    const-wide/16 v16, 0x0

    .line 326
    .line 327
    const/16 v18, 0xd

    .line 328
    .line 329
    const-wide/16 v14, 0x0

    .line 330
    .line 331
    invoke-static/range {v11 .. v18}, Lbmb;->a(Lbmb;JDDI)Lbmb;

    .line 332
    .line 333
    .line 334
    move-result-object v8

    .line 335
    invoke-interface {v6, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    goto :goto_4

    .line 339
    :cond_9
    sget-object v7, Lbms;->b:Llph;

    .line 340
    .line 341
    invoke-virtual {v7}, Llpf;->l()Lloq;

    .line 342
    .line 343
    .line 344
    move-result-object v7

    .line 345
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    const-string v8, "AppUsageStatsDataManager - lastTimeUsed refreshed, total number of UsageStats retrieved : %d"

    .line 350
    .line 351
    invoke-interface {v7, v8, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 352
    .line 353
    .line 354
    :goto_5
    invoke-virtual/range {p0 .. p2}, Lbms;->h(J)J

    .line 355
    .line 356
    .line 357
    move-result-wide v7

    .line 358
    invoke-static {v7, v8, v2, v3}, Lbkr;->a(JJ)I

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    const-wide v7, 0x408f400000000000L    # 1000.0

    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    if-lez v0, :cond_b

    .line 368
    .line 369
    invoke-virtual/range {p0 .. p0}, Lbms;->c()Z

    .line 370
    .line 371
    .line 372
    move-result v9

    .line 373
    if-nez v9, :cond_a

    .line 374
    .line 375
    goto :goto_7

    .line 376
    :cond_a
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 377
    .line 378
    .line 379
    move-result-object v9

    .line 380
    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 381
    .line 382
    .line 383
    move-result-object v9

    .line 384
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 385
    .line 386
    .line 387
    move-result v10

    .line 388
    if-eqz v10, :cond_b

    .line 389
    .line 390
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v10

    .line 394
    check-cast v10, Ljava/util/Map$Entry;

    .line 395
    .line 396
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v11

    .line 400
    check-cast v11, Ljava/lang/String;

    .line 401
    .line 402
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v10

    .line 406
    move-object v12, v10

    .line 407
    check-cast v12, Lbmb;

    .line 408
    .line 409
    iget-wide v13, v12, Lbmb;->d:D

    .line 410
    .line 411
    invoke-static {v0, v13, v14}, Lbkr;->c(ID)D

    .line 412
    .line 413
    .line 414
    move-result-wide v13

    .line 415
    invoke-static {v13, v14, v7, v8}, Logl;->h(DD)D

    .line 416
    .line 417
    .line 418
    move-result-wide v17

    .line 419
    const/16 v19, 0x7

    .line 420
    .line 421
    const-wide/16 v13, 0x0

    .line 422
    .line 423
    const-wide/16 v15, 0x0

    .line 424
    .line 425
    invoke-static/range {v12 .. v19}, Lbmb;->a(Lbmb;JDDI)Lbmb;

    .line 426
    .line 427
    .line 428
    move-result-object v10

    .line 429
    invoke-interface {v6, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    goto :goto_6

    .line 433
    :cond_b
    :goto_7
    iget-object v0, v1, Lbms;->i:Lbno;

    .line 434
    .line 435
    invoke-virtual/range {p0 .. p2}, Lbms;->h(J)J

    .line 436
    .line 437
    .line 438
    move-result-wide v9

    .line 439
    const-string v11, "usageStatsManager"

    .line 440
    .line 441
    invoke-static {v0, v11}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    cmp-long v11, v9, v2

    .line 445
    .line 446
    const/4 v12, 0x0

    .line 447
    const/4 v13, 0x1

    .line 448
    if-ltz v11, :cond_c

    .line 449
    .line 450
    sget v0, Llgq;->d:I

    .line 451
    .line 452
    sget-object v0, Llmc;->a:Llgq;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 453
    .line 454
    goto/16 :goto_c

    .line 455
    .line 456
    :cond_c
    :try_start_1
    iget-object v0, v0, Lbno;->b:Landroid/app/usage/UsageStatsManager;

    .line 457
    .line 458
    invoke-virtual {v0, v9, v10, v2, v3}, Landroid/app/usage/UsageStatsManager;->queryEvents(JJ)Landroid/app/usage/UsageEvents;

    .line 459
    .line 460
    .line 461
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 462
    if-nez v0, :cond_d

    .line 463
    .line 464
    :try_start_2
    sget v0, Llgq;->d:I

    .line 465
    .line 466
    sget-object v0, Llmc;->a:Llgq;

    .line 467
    .line 468
    goto/16 :goto_c

    .line 469
    .line 470
    :cond_d
    new-instance v9, Ljava/util/ArrayList;

    .line 471
    .line 472
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 473
    .line 474
    .line 475
    :goto_8
    invoke-virtual {v0}, Landroid/app/usage/UsageEvents;->hasNextEvent()Z

    .line 476
    .line 477
    .line 478
    move-result v10

    .line 479
    if-eqz v10, :cond_16

    .line 480
    .line 481
    new-instance v10, Landroid/app/usage/UsageEvents$Event;

    .line 482
    .line 483
    invoke-direct {v10}, Landroid/app/usage/UsageEvents$Event;-><init>()V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v0, v10}, Landroid/app/usage/UsageEvents;->getNextEvent(Landroid/app/usage/UsageEvents$Event;)Z

    .line 487
    .line 488
    .line 489
    new-instance v11, Lcpm;

    .line 490
    .line 491
    invoke-direct {v11, v12}, Lcpm;-><init>([C)V

    .line 492
    .line 493
    .line 494
    const-wide/16 v14, 0x0

    .line 495
    .line 496
    invoke-virtual {v11, v14, v15}, Lcpm;->g(J)V

    .line 497
    .line 498
    .line 499
    const-string v12, ""

    .line 500
    .line 501
    invoke-virtual {v11, v12}, Lcpm;->f(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    const-string v12, ""

    .line 505
    .line 506
    invoke-virtual {v11, v12}, Lcpm;->e(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v10}, Landroid/app/usage/UsageEvents$Event;->getTimeStamp()J

    .line 510
    .line 511
    .line 512
    move-result-wide v14

    .line 513
    invoke-virtual {v11, v14, v15}, Lcpm;->g(J)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v10}, Landroid/app/usage/UsageEvents$Event;->getPackageName()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v12

    .line 520
    if-nez v12, :cond_e

    .line 521
    .line 522
    const-string v12, ""

    .line 523
    .line 524
    goto :goto_9

    .line 525
    :cond_e
    invoke-virtual {v10}, Landroid/app/usage/UsageEvents$Event;->getPackageName()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v12

    .line 529
    :goto_9
    invoke-virtual {v11, v12}, Lcpm;->f(Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    invoke-virtual {v10}, Landroid/app/usage/UsageEvents$Event;->getClassName()Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v12

    .line 536
    if-nez v12, :cond_f

    .line 537
    .line 538
    const-string v12, ""

    .line 539
    .line 540
    goto :goto_a

    .line 541
    :cond_f
    invoke-virtual {v10}, Landroid/app/usage/UsageEvents$Event;->getClassName()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v12

    .line 545
    :goto_a
    invoke-virtual {v11, v12}, Lcpm;->e(Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v10}, Landroid/app/usage/UsageEvents$Event;->getEventType()I

    .line 549
    .line 550
    .line 551
    move-result v25

    .line 552
    iget-byte v10, v11, Lcpm;->b:B

    .line 553
    .line 554
    or-int/lit8 v10, v10, 0x2

    .line 555
    .line 556
    int-to-byte v12, v10

    .line 557
    iput-byte v12, v11, Lcpm;->b:B

    .line 558
    .line 559
    const/4 v12, 0x3

    .line 560
    if-ne v10, v12, :cond_11

    .line 561
    .line 562
    iget-object v10, v11, Lcpm;->d:Ljava/lang/Object;

    .line 563
    .line 564
    if-eqz v10, :cond_11

    .line 565
    .line 566
    iget-object v12, v11, Lcpm;->c:Ljava/lang/Object;

    .line 567
    .line 568
    if-nez v12, :cond_10

    .line 569
    .line 570
    goto :goto_b

    .line 571
    :cond_10
    new-instance v14, Lbmh;

    .line 572
    .line 573
    iget-wide v7, v11, Lcpm;->a:J

    .line 574
    .line 575
    move-object/from16 v24, v12

    .line 576
    .line 577
    check-cast v24, Ljava/lang/String;

    .line 578
    .line 579
    move-object/from16 v23, v10

    .line 580
    .line 581
    check-cast v23, Ljava/lang/String;

    .line 582
    .line 583
    move-object/from16 v20, v14

    .line 584
    .line 585
    move-wide/from16 v21, v7

    .line 586
    .line 587
    invoke-direct/range {v20 .. v25}, Lbmh;-><init>(JLjava/lang/String;Ljava/lang/String;I)V

    .line 588
    .line 589
    .line 590
    invoke-interface {v9, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 591
    .line 592
    .line 593
    const-wide v7, 0x408f400000000000L    # 1000.0

    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    const/4 v12, 0x0

    .line 599
    goto :goto_8

    .line 600
    :cond_11
    :goto_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 601
    .line 602
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 603
    .line 604
    .line 605
    iget-byte v2, v11, Lcpm;->b:B

    .line 606
    .line 607
    and-int/2addr v2, v13

    .line 608
    if-nez v2, :cond_12

    .line 609
    .line 610
    const-string v2, " timeStampMillis"

    .line 611
    .line 612
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    :cond_12
    iget-object v2, v11, Lcpm;->d:Ljava/lang/Object;

    .line 616
    .line 617
    if-nez v2, :cond_13

    .line 618
    .line 619
    const-string v2, " packageName"

    .line 620
    .line 621
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 622
    .line 623
    .line 624
    :cond_13
    iget-object v2, v11, Lcpm;->c:Ljava/lang/Object;

    .line 625
    .line 626
    if-nez v2, :cond_14

    .line 627
    .line 628
    const-string v2, " className"

    .line 629
    .line 630
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    :cond_14
    iget-byte v2, v11, Lcpm;->b:B

    .line 634
    .line 635
    and-int/lit8 v2, v2, 0x2

    .line 636
    .line 637
    if-nez v2, :cond_15

    .line 638
    .line 639
    const-string v2, " eventType"

    .line 640
    .line 641
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    .line 644
    :cond_15
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 645
    .line 646
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v0

    .line 650
    const-string v3, "Missing required properties:"

    .line 651
    .line 652
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 657
    .line 658
    .line 659
    throw v2

    .line 660
    :cond_16
    invoke-static {v9}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 661
    .line 662
    .line 663
    move-result-object v0

    .line 664
    goto :goto_c

    .line 665
    :catch_0
    move-exception v0

    .line 666
    sget-object v7, Lbno;->a:Llob;

    .line 667
    .line 668
    invoke-virtual {v7}, Llns;->g()Lloq;

    .line 669
    .line 670
    .line 671
    move-result-object v7

    .line 672
    check-cast v7, Llnz;

    .line 673
    .line 674
    invoke-interface {v7, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 675
    .line 676
    .line 677
    move-result-object v0

    .line 678
    check-cast v0, Llnz;

    .line 679
    .line 680
    const-string v7, "UsageStatsManagerWrapperImpl.java"

    .line 681
    .line 682
    const-string v8, "com/google/android/apps/miphone/aiai/actions/ranking/impl/UsageStatsManagerWrapperImpl"

    .line 683
    .line 684
    const-string v9, "queryEvents"

    .line 685
    .line 686
    const/16 v10, 0x1f

    .line 687
    .line 688
    invoke-interface {v0, v8, v9, v10, v7}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 689
    .line 690
    .line 691
    move-result-object v0

    .line 692
    check-cast v0, Llnz;

    .line 693
    .line 694
    const-string v7, "UsageStatsManager is misbehaving. Skipping"

    .line 695
    .line 696
    invoke-interface {v0, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 697
    .line 698
    .line 699
    sget v0, Llgq;->d:I

    .line 700
    .line 701
    sget-object v0, Llmc;->a:Llgq;

    .line 702
    .line 703
    :goto_c
    const-string v7, "queryEvents(...)"

    .line 704
    .line 705
    invoke-static {v0, v7}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 706
    .line 707
    .line 708
    new-instance v7, Ljava/util/ArrayList;

    .line 709
    .line 710
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 711
    .line 712
    .line 713
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 714
    .line 715
    .line 716
    move-result-object v0

    .line 717
    :cond_17
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 718
    .line 719
    .line 720
    move-result v8

    .line 721
    if-eqz v8, :cond_19

    .line 722
    .line 723
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v8

    .line 727
    move-object v9, v8

    .line 728
    check-cast v9, Lbmh;

    .line 729
    .line 730
    iget v9, v9, Lbmh;->c:I

    .line 731
    .line 732
    if-eq v9, v13, :cond_18

    .line 733
    .line 734
    const/16 v10, 0x8

    .line 735
    .line 736
    if-ne v9, v10, :cond_17

    .line 737
    .line 738
    :cond_18
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 739
    .line 740
    .line 741
    goto :goto_d

    .line 742
    :cond_19
    new-instance v0, Lbks;

    .line 743
    .line 744
    invoke-direct {v0}, Lbks;-><init>()V

    .line 745
    .line 746
    .line 747
    invoke-static {v7, v0}, Lobr;->ap(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 748
    .line 749
    .line 750
    move-result-object v0

    .line 751
    new-instance v7, Ljava/util/ArrayList;

    .line 752
    .line 753
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 754
    .line 755
    .line 756
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 757
    .line 758
    .line 759
    move-result-object v8

    .line 760
    const/4 v10, 0x0

    .line 761
    :goto_e
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 762
    .line 763
    .line 764
    move-result v11

    .line 765
    if-eqz v11, :cond_1d

    .line 766
    .line 767
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 768
    .line 769
    .line 770
    move-result-object v11

    .line 771
    add-int/lit8 v12, v10, 0x1

    .line 772
    .line 773
    if-gez v10, :cond_1a

    .line 774
    .line 775
    invoke-static {}, Lobr;->T()V

    .line 776
    .line 777
    .line 778
    :cond_1a
    move-object v13, v11

    .line 779
    check-cast v13, Lbmh;

    .line 780
    .line 781
    if-eqz v10, :cond_1b

    .line 782
    .line 783
    iget-object v13, v13, Lbmh;->b:Ljava/lang/String;

    .line 784
    .line 785
    add-int/lit8 v10, v10, -0x1

    .line 786
    .line 787
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-result-object v10

    .line 791
    check-cast v10, Lbmh;

    .line 792
    .line 793
    iget-object v10, v10, Lbmh;->b:Ljava/lang/String;

    .line 794
    .line 795
    invoke-static {v13, v10}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 796
    .line 797
    .line 798
    move-result v10

    .line 799
    if-nez v10, :cond_1c

    .line 800
    .line 801
    :cond_1b
    invoke-interface {v7, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 802
    .line 803
    .line 804
    :cond_1c
    move v10, v12

    .line 805
    goto :goto_e

    .line 806
    :cond_1d
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 807
    .line 808
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 809
    .line 810
    .line 811
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 812
    .line 813
    .line 814
    move-result-object v8

    .line 815
    :goto_f
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 816
    .line 817
    .line 818
    move-result v10

    .line 819
    if-eqz v10, :cond_1f

    .line 820
    .line 821
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 822
    .line 823
    .line 824
    move-result-object v10

    .line 825
    move-object v11, v10

    .line 826
    check-cast v11, Lbmh;

    .line 827
    .line 828
    iget-object v11, v11, Lbmh;->b:Ljava/lang/String;

    .line 829
    .line 830
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 831
    .line 832
    .line 833
    move-result-object v12

    .line 834
    if-nez v12, :cond_1e

    .line 835
    .line 836
    new-instance v12, Ljava/util/ArrayList;

    .line 837
    .line 838
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 839
    .line 840
    .line 841
    invoke-interface {v0, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    :cond_1e
    check-cast v12, Ljava/util/List;

    .line 845
    .line 846
    invoke-interface {v12, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 847
    .line 848
    .line 849
    goto :goto_f

    .line 850
    :cond_1f
    new-instance v8, Ljava/util/ArrayList;

    .line 851
    .line 852
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 853
    .line 854
    .line 855
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 856
    .line 857
    .line 858
    move-result-object v0

    .line 859
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 864
    .line 865
    .line 866
    move-result v10

    .line 867
    if-eqz v10, :cond_27

    .line 868
    .line 869
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 870
    .line 871
    .line 872
    move-result-object v10

    .line 873
    check-cast v10, Ljava/util/Map$Entry;

    .line 874
    .line 875
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 876
    .line 877
    .line 878
    move-result-object v11

    .line 879
    check-cast v11, Ljava/lang/Iterable;

    .line 880
    .line 881
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 882
    .line 883
    .line 884
    move-result-object v11

    .line 885
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 886
    .line 887
    .line 888
    move-result v12

    .line 889
    if-nez v12, :cond_20

    .line 890
    .line 891
    move-wide/from16 v20, v4

    .line 892
    .line 893
    const/4 v12, 0x0

    .line 894
    goto :goto_12

    .line 895
    :cond_20
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 896
    .line 897
    .line 898
    move-result-object v12

    .line 899
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 900
    .line 901
    .line 902
    move-result v13

    .line 903
    if-eqz v13, :cond_23

    .line 904
    .line 905
    move-object v13, v12

    .line 906
    check-cast v13, Lbmh;

    .line 907
    .line 908
    iget-wide v13, v13, Lbmh;->a:J

    .line 909
    .line 910
    :goto_11
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 911
    .line 912
    .line 913
    move-result-object v15

    .line 914
    move-object v9, v15

    .line 915
    check-cast v9, Lbmh;

    .line 916
    .line 917
    move-wide/from16 v20, v4

    .line 918
    .line 919
    iget-wide v4, v9, Lbmh;->a:J

    .line 920
    .line 921
    cmp-long v9, v13, v4

    .line 922
    .line 923
    if-gez v9, :cond_21

    .line 924
    .line 925
    move-wide v13, v4

    .line 926
    :cond_21
    if-gez v9, :cond_22

    .line 927
    .line 928
    move-object v12, v15

    .line 929
    :cond_22
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 930
    .line 931
    .line 932
    move-result v4

    .line 933
    if-eqz v4, :cond_24

    .line 934
    .line 935
    move-wide/from16 v4, v20

    .line 936
    .line 937
    goto :goto_11

    .line 938
    :cond_23
    move-wide/from16 v20, v4

    .line 939
    .line 940
    :cond_24
    :goto_12
    check-cast v12, Lbmh;

    .line 941
    .line 942
    if-eqz v12, :cond_25

    .line 943
    .line 944
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 945
    .line 946
    .line 947
    move-result-object v4

    .line 948
    iget-wide v9, v12, Lbmh;->a:J

    .line 949
    .line 950
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 951
    .line 952
    .line 953
    move-result-object v5

    .line 954
    new-instance v9, Locb;

    .line 955
    .line 956
    invoke-direct {v9, v4, v5}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 957
    .line 958
    .line 959
    goto :goto_13

    .line 960
    :cond_25
    const/4 v9, 0x0

    .line 961
    :goto_13
    if-eqz v9, :cond_26

    .line 962
    .line 963
    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 964
    .line 965
    .line 966
    :cond_26
    move-wide/from16 v4, v20

    .line 967
    .line 968
    goto :goto_10

    .line 969
    :cond_27
    move-wide/from16 v20, v4

    .line 970
    .line 971
    invoke-static {v8}, Lobr;->F(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 972
    .line 973
    .line 974
    move-result-object v0

    .line 975
    new-instance v4, Ljava/util/ArrayList;

    .line 976
    .line 977
    invoke-static {v7}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 978
    .line 979
    .line 980
    move-result v5

    .line 981
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 982
    .line 983
    .line 984
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 985
    .line 986
    .line 987
    move-result-object v5

    .line 988
    :goto_14
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 989
    .line 990
    .line 991
    move-result v8

    .line 992
    if-eqz v8, :cond_28

    .line 993
    .line 994
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 995
    .line 996
    .line 997
    move-result-object v8

    .line 998
    check-cast v8, Lbmh;

    .line 999
    .line 1000
    iget-object v9, v8, Lbmh;->b:Ljava/lang/String;

    .line 1001
    .line 1002
    iget-wide v10, v8, Lbmh;->a:J

    .line 1003
    .line 1004
    new-instance v8, Locb;

    .line 1005
    .line 1006
    invoke-static {v10, v11, v2, v3}, Lbkr;->a(JJ)I

    .line 1007
    .line 1008
    .line 1009
    move-result v10

    .line 1010
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v10

    .line 1014
    invoke-direct {v8, v9, v10}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1015
    .line 1016
    .line 1017
    invoke-interface {v4, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1018
    .line 1019
    .line 1020
    goto :goto_14

    .line 1021
    :cond_28
    new-instance v5, Lbmq;

    .line 1022
    .line 1023
    invoke-direct {v5, v4}, Lbmq;-><init>(Ljava/lang/Iterable;)V

    .line 1024
    .line 1025
    .line 1026
    invoke-static {v5}, Lobr;->L(Lodf;)Ljava/util/Map;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v4

    .line 1030
    new-instance v5, Ljava/util/ArrayList;

    .line 1031
    .line 1032
    invoke-interface {v4}, Ljava/util/Map;->size()I

    .line 1033
    .line 1034
    .line 1035
    move-result v8

    .line 1036
    invoke-direct {v5, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 1037
    .line 1038
    .line 1039
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v4

    .line 1043
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v4

    .line 1047
    :goto_15
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1048
    .line 1049
    .line 1050
    move-result v8

    .line 1051
    if-eqz v8, :cond_2b

    .line 1052
    .line 1053
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v8

    .line 1057
    check-cast v8, Ljava/util/Map$Entry;

    .line 1058
    .line 1059
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v9

    .line 1063
    check-cast v9, Locb;

    .line 1064
    .line 1065
    iget-object v9, v9, Locb;->a:Ljava/lang/Object;

    .line 1066
    .line 1067
    check-cast v9, Ljava/lang/String;

    .line 1068
    .line 1069
    invoke-interface {v6, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v10

    .line 1073
    check-cast v10, Lbmb;

    .line 1074
    .line 1075
    if-nez v10, :cond_29

    .line 1076
    .line 1077
    new-instance v10, Lbmb;

    .line 1078
    .line 1079
    invoke-static {v9}, Logo;->b(Ljava/lang/Object;)V

    .line 1080
    .line 1081
    .line 1082
    invoke-direct {v10, v9}, Lbmb;-><init>(Ljava/lang/String;)V

    .line 1083
    .line 1084
    .line 1085
    :cond_29
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v11

    .line 1089
    check-cast v11, Locb;

    .line 1090
    .line 1091
    iget-object v11, v11, Locb;->b:Ljava/lang/Object;

    .line 1092
    .line 1093
    check-cast v11, Ljava/lang/Number;

    .line 1094
    .line 1095
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 1096
    .line 1097
    .line 1098
    move-result v11

    .line 1099
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v8

    .line 1103
    check-cast v8, Ljava/lang/Number;

    .line 1104
    .line 1105
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 1106
    .line 1107
    .line 1108
    move-result v8

    .line 1109
    int-to-double v12, v8

    .line 1110
    invoke-static {v11, v12, v13}, Lbkr;->c(ID)D

    .line 1111
    .line 1112
    .line 1113
    move-result-wide v11

    .line 1114
    iget-wide v13, v10, Lbmb;->d:D

    .line 1115
    .line 1116
    add-double/2addr v13, v11

    .line 1117
    const-wide v11, 0x408f400000000000L    # 1000.0

    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    invoke-static {v13, v14, v11, v12}, Logl;->h(DD)D

    .line 1123
    .line 1124
    .line 1125
    move-result-wide v27

    .line 1126
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v8

    .line 1130
    check-cast v8, Ljava/lang/Long;

    .line 1131
    .line 1132
    if-eqz v8, :cond_2a

    .line 1133
    .line 1134
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 1135
    .line 1136
    .line 1137
    move-result-wide v13

    .line 1138
    goto :goto_16

    .line 1139
    :cond_2a
    const-wide/16 v13, 0x0

    .line 1140
    .line 1141
    :goto_16
    iget-wide v11, v10, Lbmb;->b:J

    .line 1142
    .line 1143
    invoke-static {v11, v12, v13, v14}, Logl;->k(JJ)J

    .line 1144
    .line 1145
    .line 1146
    move-result-wide v23

    .line 1147
    const-wide/16 v25, 0x0

    .line 1148
    .line 1149
    const/16 v29, 0x5

    .line 1150
    .line 1151
    move-object/from16 v22, v10

    .line 1152
    .line 1153
    invoke-static/range {v22 .. v29}, Lbmb;->a(Lbmb;JDDI)Lbmb;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v8

    .line 1157
    invoke-interface {v6, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1158
    .line 1159
    .line 1160
    sget-object v8, Locn;->a:Locn;

    .line 1161
    .line 1162
    invoke-interface {v5, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1163
    .line 1164
    .line 1165
    goto :goto_15

    .line 1166
    :cond_2b
    sget-object v0, Lbms;->b:Llph;

    .line 1167
    .line 1168
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v0

    .line 1172
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 1173
    .line 1174
    .line 1175
    move-result v4

    .line 1176
    const-string v5, "AppUsageStatsDataManager - launchFrequencyScore refreshed, total valid number of app launch events retrieved : %d"

    .line 1177
    .line 1178
    invoke-interface {v0, v5, v4}, Llpe;->t(Ljava/lang/String;I)V

    .line 1179
    .line 1180
    .line 1181
    invoke-interface {v6}, Ljava/util/Map;->size()I

    .line 1182
    .line 1183
    .line 1184
    move-result v0

    .line 1185
    const/16 v4, 0xbb8

    .line 1186
    .line 1187
    if-gt v0, v4, :cond_2c

    .line 1188
    .line 1189
    goto :goto_18

    .line 1190
    :cond_2c
    const-wide v4, 0x4072c00000000000L    # 300.0

    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    .line 1196
    .line 1197
    .line 1198
    move-result-wide v4

    .line 1199
    double-to-int v0, v4

    .line 1200
    invoke-static {v6}, Lobr;->K(Ljava/util/Map;)Ljava/util/List;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v4

    .line 1204
    new-instance v5, Lbmr;

    .line 1205
    .line 1206
    const/4 v7, 0x0

    .line 1207
    invoke-direct {v5, v7}, Lbmr;-><init>(I)V

    .line 1208
    .line 1209
    .line 1210
    invoke-static {v4, v5}, Lobr;->ap(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v4

    .line 1214
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v4

    .line 1218
    move v9, v7

    .line 1219
    :goto_17
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1220
    .line 1221
    .line 1222
    move-result v5

    .line 1223
    if-eqz v5, :cond_2d

    .line 1224
    .line 1225
    add-int/lit8 v5, v9, 0x1

    .line 1226
    .line 1227
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v7

    .line 1231
    check-cast v7, Locb;

    .line 1232
    .line 1233
    if-ge v9, v0, :cond_2d

    .line 1234
    .line 1235
    iget-object v7, v7, Locb;->a:Ljava/lang/Object;

    .line 1236
    .line 1237
    invoke-interface {v6, v7}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1238
    .line 1239
    .line 1240
    move-result-object v7

    .line 1241
    check-cast v7, Lbmb;

    .line 1242
    .line 1243
    move v9, v5

    .line 1244
    goto :goto_17

    .line 1245
    :cond_2d
    :goto_18
    invoke-virtual/range {p0 .. p0}, Lbms;->g()J

    .line 1246
    .line 1247
    .line 1248
    move-result-wide v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 1249
    cmp-long v0, v2, v4

    .line 1250
    .line 1251
    if-gtz v0, :cond_2e

    .line 1252
    .line 1253
    monitor-exit p0

    .line 1254
    return-void

    .line 1255
    :cond_2e
    :try_start_3
    invoke-static {v6}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v0

    .line 1259
    iput-object v0, v1, Lbms;->h:Llgy;

    .line 1260
    .line 1261
    sget-object v0, Lbms;->b:Llph;

    .line 1262
    .line 1263
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v0

    .line 1267
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v4

    .line 1271
    invoke-virtual {v4}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 1272
    .line 1273
    .line 1274
    move-result-wide v4

    .line 1275
    sub-long v4, v4, v20

    .line 1276
    .line 1277
    iget-object v6, v1, Lbms;->h:Llgy;

    .line 1278
    .line 1279
    invoke-virtual {v6}, Llgy;->size()I

    .line 1280
    .line 1281
    .line 1282
    move-result v6

    .line 1283
    const-string v7, "AppUsageStatsDataManager cache refreshed, time took : %d ms, current number of app profiles : %d"

    .line 1284
    .line 1285
    invoke-interface {v0, v7, v4, v5, v6}, Llpe;->B(Ljava/lang/String;JI)V

    .line 1286
    .line 1287
    .line 1288
    iput-wide v2, v1, Lbms;->g:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 1289
    .line 1290
    monitor-exit p0

    .line 1291
    return-void

    .line 1292
    :catchall_0
    move-exception v0

    .line 1293
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 1294
    throw v0
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lbms;->h:Llgy;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final declared-synchronized d(I)Lman;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lbmp;

    .line 3
    .line 4
    invoke-direct {v0, p0, p1}, Lbmp;-><init>(Lbms;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lbms;->e:Lmaq;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lmaq;->b(Ljava/util/concurrent/Callable;)Lman;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "submit(...)"

    .line 14
    .line 15
    invoke-static {p1, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
    .line 23
    .line 24
    .line 25
.end method

.method public final declared-synchronized e(IJJ)Lman;
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lbms;->d(I)Lman;

    .line 3
    .line 4
    .line 5
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    monitor-exit p0

    .line 7
    return-object p1

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    throw p1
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

.method public final synthetic f()Lj$/util/Optional;
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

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

.method public final declared-synchronized g()J
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lbms;->g:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-wide v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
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

.method public final declared-synchronized h(J)J
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lbms;->g()J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    iget-wide v2, p0, Lbms;->d:J

    .line 7
    .line 8
    invoke-static {v0, v1, v2, v3}, Logl;->k(JJ)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iget-wide v2, p0, Lbms;->f:J

    .line 13
    .line 14
    sub-long/2addr p1, v2

    .line 15
    invoke-static {v0, v1, p1, p2}, Logl;->k(JJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    monitor-exit p0

    .line 20
    return-wide p1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
    .line 24
    .line 25
.end method

.method public final i(I)Z
    .locals 0

    .line 1
    invoke-static {p1}, La;->j(I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final declared-synchronized j()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Llmh;->a:Llgy;

    .line 3
    .line 4
    iput-object v0, p0, Lbms;->h:Llgy;

    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    iput-wide v0, p0, Lbms;->g:J

    .line 9
    .line 10
    sget-object v0, Lbms;->b:Llph;

    .line 11
    .line 12
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lbms;->h:Llgy;

    .line 17
    .line 18
    invoke-virtual {v1}, Llgy;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Lbms;->g()J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    const-string v4, "AppUsageStatsDataManager - All cached data cleared, current cache size %d, with timestamp %d."

    .line 27
    .line 28
    invoke-interface {v0, v4, v1, v2, v3}, Llpe;->y(Ljava/lang/String;IJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw v0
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
