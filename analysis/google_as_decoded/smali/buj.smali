.class public final Lbuj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbug;
.implements Lbod;


# static fields
.field public static final synthetic a:I

.field private static final b:Llph;


# instance fields
.field private final c:Ledg;

.field private final d:Ljava/util/Deque;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lbuj;->b:Llph;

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

.method public constructor <init>(Ledg;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayDeque;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lbuj;->d:Ljava/util/Deque;

    .line 10
    .line 11
    iput-object p1, p0, Lbuj;->c:Ledg;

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

.method private final declared-synchronized e()V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lbuj;->c:Ledg;

    .line 3
    .line 4
    invoke-interface {v0}, Ledg;->b()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lbvx;

    .line 9
    .line 10
    iget-wide v0, v0, Lbvx;->c:J

    .line 11
    .line 12
    const-wide/32 v2, 0x493e0

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Lj$/time/Instant;->toEpochMilli()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    sub-long/2addr v2, v0

    .line 28
    iget-object v0, p0, Lbuj;->d:Ljava/util/Deque;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Deque;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lbuy;

    .line 45
    .line 46
    iget-wide v4, v1, Lbuy;->d:J

    .line 47
    .line 48
    cmp-long v4, v4, v2

    .line 49
    .line 50
    if-gtz v4, :cond_0

    .line 51
    .line 52
    iget-object v1, v1, Lbuy;->c:Ljava/util/Map;

    .line 53
    .line 54
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object v1, v1, Lbuy;->c:Ljava/util/Map;

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v4, Lbuw;

    .line 65
    .line 66
    invoke-direct {v4, v2, v3}, Lbuw;-><init>(J)V

    .line 67
    .line 68
    .line 69
    invoke-static {v1, v4}, Lj$/util/Collection$-EL;->removeIf(Ljava/util/Collection;Ljava/util/function/Predicate;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    monitor-exit p0

    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception v0

    .line 76
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    throw v0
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


# virtual methods
.method public final declared-synchronized a(Ljbo;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p1, Ljbo;->d:J

    .line 3
    .line 4
    iget-object p1, p1, Ljbo;->c:Ljava/lang/String;

    .line 5
    .line 6
    iget-object v2, p0, Lbuj;->d:Ljava/util/Deque;

    .line 7
    .line 8
    invoke-interface {v2}, Ljava/util/Deque;->peekFirst()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Lbuy;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    iget-object v3, v2, Lbuy;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    iget-wide v2, v2, Lbuy;->b:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    cmp-long v2, v2, v0

    .line 27
    .line 28
    if-gez v2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :cond_1
    :goto_0
    :try_start_1
    iget-object v2, p0, Lbuj;->d:Ljava/util/Deque;

    .line 34
    .line 35
    invoke-interface {v2}, Ljava/util/Deque;->size()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x5

    .line 40
    if-lt v2, v3, :cond_2

    .line 41
    .line 42
    iget-object v2, p0, Lbuj;->d:Ljava/util/Deque;

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/Deque;->removeLast()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object v2, p0, Lbuj;->d:Ljava/util/Deque;

    .line 48
    .line 49
    new-instance v3, Lbuy;

    .line 50
    .line 51
    invoke-direct {v3, p1, v0, v1}, Lbuy;-><init>(Ljava/lang/String;J)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v2, v3}, Ljava/util/Deque;->addFirst(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object v0, Lbuj;->b:Llph;

    .line 58
    .line 59
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-string v1, "ScreenCandidateManager.java"

    .line 64
    .line 65
    const-string v2, "com/google/android/apps/miphone/aiai/autofill/candidates/screen/ScreenCandidateManager"

    .line 66
    .line 67
    const-string v3, "onObserveAppSwitch"

    .line 68
    .line 69
    const/16 v4, 0xae

    .line 70
    .line 71
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Llpe;

    .line 76
    .line 77
    const-string v1, "Observed app switch to [%s]"

    .line 78
    .line 79
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-direct {p0}, Lbuj;->e()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return-void

    .line 87
    :catchall_0
    move-exception p1

    .line 88
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 89
    throw p1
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

.method public final declared-synchronized b(Llgq;)V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    :try_start_0
    move-object v1, p1

    .line 4
    check-cast v1, Llmc;

    .line 5
    .line 6
    iget v1, v1, Llmc;->c:I

    .line 7
    .line 8
    if-ge v0, v1, :cond_6

    .line 9
    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljbw;

    .line 15
    .line 16
    iget-object v2, v1, Ljbw;->c:Ljcn;

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    sget-object v2, Ljcn;->a:Ljcn;

    .line 21
    .line 22
    :cond_0
    iget-object v3, v2, Ljcn;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v4, v2, Ljcn;->d:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, v2, Ljcn;->e:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v3, v4, v2}, Lboq;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lboq;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget-wide v3, v1, Ljbw;->d:J

    .line 33
    .line 34
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    iget v6, v1, Ljbw;->b:I

    .line 39
    .line 40
    and-int/lit8 v6, v6, 0x10

    .line 41
    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    iget-object v5, v1, Ljbw;->g:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {v5}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    :cond_1
    new-instance v6, Lbpo;

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    invoke-direct {v6, v7, v7}, Lbpo;-><init>([B[B)V

    .line 54
    .line 55
    .line 56
    iget-object v7, v1, Ljbw;->e:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v6, v7}, Lbpo;->g(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, v1, Ljbw;->f:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v6, v1}, Lbpo;->h(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    if-eqz v5, :cond_5

    .line 67
    .line 68
    iput-object v5, v6, Lbpo;->b:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v6}, Lbpo;->f()Lbnz;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-direct {p0}, Lbuj;->e()V

    .line 75
    .line 76
    .line 77
    iget-object v5, p0, Lbuj;->d:Ljava/util/Deque;

    .line 78
    .line 79
    invoke-interface {v5}, Ljava/util/Deque;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_4

    .line 88
    .line 89
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    move-object v11, v6

    .line 94
    check-cast v11, Lbuy;

    .line 95
    .line 96
    iget-object v6, v11, Lbuy;->a:Ljava/lang/String;

    .line 97
    .line 98
    iget-object v7, v2, Lboq;->a:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_2

    .line 105
    .line 106
    iget-object v5, v11, Lbuy;->c:Ljava/util/Map;

    .line 107
    .line 108
    invoke-interface {v5, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    const/4 v6, 0x1

    .line 113
    if-eqz v5, :cond_3

    .line 114
    .line 115
    iget-object v5, v11, Lbuy;->c:Ljava/util/Map;

    .line 116
    .line 117
    invoke-interface {v5, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Lboa;

    .line 122
    .line 123
    iget v5, v5, Lboa;->e:I

    .line 124
    .line 125
    add-int/2addr v5, v6

    .line 126
    move v8, v5

    .line 127
    goto :goto_1

    .line 128
    :cond_3
    move v8, v6

    .line 129
    :goto_1
    iget-object v12, v11, Lbuy;->c:Ljava/util/Map;

    .line 130
    .line 131
    sget-object v7, Lgax;->b:Lgax;

    .line 132
    .line 133
    move-object v5, v1

    .line 134
    move-object v6, v2

    .line 135
    move-wide v9, v3

    .line 136
    invoke-static/range {v5 .. v10}, Lboa;->b(Lbnz;Lboq;Lgax;IJ)Lboa;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-interface {v12, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    iget-wide v5, v11, Lbuy;->d:J

    .line 144
    .line 145
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 146
    .line 147
    .line 148
    move-result-wide v3

    .line 149
    iput-wide v3, v11, Lbuy;->d:J

    .line 150
    .line 151
    sget-object v3, Lbuj;->b:Llph;

    .line 152
    .line 153
    invoke-virtual {v3}, Llpf;->m()Lloq;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    const-string v4, "ScreenCandidateManager.java"

    .line 158
    .line 159
    const-string v5, "com/google/android/apps/miphone/aiai/autofill/candidates/screen/ScreenCandidateManager"

    .line 160
    .line 161
    const-string v6, "onObserveEntity"

    .line 162
    .line 163
    const/16 v7, 0x96

    .line 164
    .line 165
    invoke-interface {v3, v5, v6, v7, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    check-cast v3, Llpe;

    .line 170
    .line 171
    iget-object v4, v1, Lbnz;->a:Ljava/lang/String;

    .line 172
    .line 173
    iget-object v1, v1, Lbnz;->b:Ljava/lang/String;

    .line 174
    .line 175
    iget-object v2, v2, Lboq;->a:Ljava/lang/String;

    .line 176
    .line 177
    const-string v5, "Observed entity \'%s\' [%s] from [%s]"

    .line 178
    .line 179
    invoke-interface {v3, v5, v4, v1, v2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 183
    .line 184
    goto/16 :goto_0

    .line 185
    .line 186
    :cond_5
    new-instance p1, Ljava/lang/NullPointerException;

    .line 187
    .line 188
    const-string v0, "Null webrefMid"

    .line 189
    .line 190
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 194
    :cond_6
    monitor-exit p0

    .line 195
    return-void

    .line 196
    :catchall_0
    move-exception p1

    .line 197
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 198
    throw p1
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

.method public final declared-synchronized c(Lboc;)Llgq;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p1, p1, Lboc;->d:Lboq;

    .line 3
    .line 4
    iget-object p1, p1, Lboq;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-direct {p0}, Lbuj;->e()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lbuj;->d:Ljava/util/Deque;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Deque;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lbuy;

    .line 26
    .line 27
    iget-object v2, v1, Lbuy;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    new-instance p1, Lbux;

    .line 36
    .line 37
    invoke-direct {p1}, Lbux;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-static {p1}, Lj$/util/Comparator$-CC;->comparing(Ljava/util/function/Function;)Ljava/util/Comparator;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, Lj$/util/Comparator$-EL;->reversed(Ljava/util/Comparator;)Ljava/util/Comparator;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object v0, v1, Lbuy;->c:Ljava/util/Map;

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {p1, v0}, Llgq;->C(Ljava/util/Comparator;Ljava/lang/Iterable;)Llgq;

    .line 55
    .line 56
    .line 57
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    monitor-exit p0

    .line 59
    return-object p1

    .line 60
    :cond_1
    :try_start_1
    sget p1, Llgq;->d:I

    .line 61
    .line 62
    sget-object p1, Llmc;->a:Llgq;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    .line 64
    monitor-exit p0

    .line 65
    return-object p1

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 68
    throw p1
    .line 69
.end method

.method public final declared-synchronized d(Leay;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p1, Leay;->b:Lj$/util/Optional;

    .line 3
    .line 4
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lbuj;->b:Llph;

    .line 11
    .line 12
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "ScreenCandidateManager.java"

    .line 17
    .line 18
    const-string v2, "com/google/android/apps/miphone/aiai/autofill/candidates/screen/ScreenCandidateManager"

    .line 19
    .line 20
    const-string v3, "clearData"

    .line 21
    .line 22
    const/16 v4, 0x39

    .line 23
    .line 24
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Llpe;

    .line 29
    .line 30
    iget-object v1, p1, Leay;->b:Lj$/util/Optional;

    .line 31
    .line 32
    const-string v2, "ScreenCandidateManager clearByPackage %s"

    .line 33
    .line 34
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lbuj;->d:Ljava/util/Deque;

    .line 38
    .line 39
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lbui;

    .line 44
    .line 45
    invoke-direct {v1, p1}, Lbui;-><init>(Leay;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    sget v0, Llgq;->d:I

    .line 53
    .line 54
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 55
    .line 56
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Llgq;

    .line 61
    .line 62
    iget-object v0, p0, Lbuj;->d:Ljava/util/Deque;

    .line 63
    .line 64
    invoke-interface {v0, p1}, Ljava/util/Deque;->removeAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    .line 66
    .line 67
    monitor-exit p0

    .line 68
    return-void

    .line 69
    :cond_0
    :try_start_1
    iget-object p1, p0, Lbuj;->d:Ljava/util/Deque;

    .line 70
    .line 71
    invoke-interface {p1}, Ljava/util/Deque;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    .line 74
    monitor-exit p0

    .line 75
    return-void

    .line 76
    :catchall_0
    move-exception p1

    .line 77
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    throw p1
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
