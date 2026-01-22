.class public final Lbxh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lboe;


# static fields
.field private static final b:Llph;


# instance fields
.field public a:Lpac;

.field private final c:Lbxg;

.field private final d:Lbov;

.field private final e:Lhdy;

.field private f:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lbxh;->b:Llph;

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

.method public constructor <init>(Lbxg;Lbov;Lhnd;Lhdy;)V
    .locals 1

    .line 1
    const-string v0, "responseStrategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dumpHistory"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "clock"

    .line 12
    .line 13
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p3, "configReader"

    .line 17
    .line 18
    invoke-static {p4, p3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lbxh;->c:Lbxg;

    .line 25
    .line 26
    iput-object p2, p0, Lbxh;->d:Lbov;

    .line 27
    .line 28
    iput-object p4, p0, Lbxh;->e:Lhdy;

    .line 29
    .line 30
    return-void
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
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lbxh;->a:Lpac;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lodc;->a:Lodc;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :cond_0
    :try_start_1
    iget-object v1, p0, Lbxh;->c:Lbxg;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lbxg;->e(Lpac;)Llgq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "getFillEventHistory(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-object v0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 25
    throw v0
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

.method public final declared-synchronized b(Landroid/content/ComponentName;Lbqi;)V
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "component"

    .line 3
    .line 4
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget v2, Loiw;->b:I

    .line 12
    .line 13
    iget-wide v2, p0, Lbxh;->f:J

    .line 14
    .line 15
    sub-long v2, v0, v2

    .line 16
    .line 17
    sget-object v4, Loiy;->c:Loiy;

    .line 18
    .line 19
    invoke-static {v2, v3, v4}, Logy;->i(JLoiy;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    iget-object v4, p0, Lbxh;->a:Lpac;

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    sget-object v0, Lbxh;->b:Llph;

    .line 29
    .line 30
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "Skip requestAutofill: No autofillConnectorCallback is set."

    .line 35
    .line 36
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    move v11, v5

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    iget-wide v6, p0, Lbxh;->f:J

    .line 42
    .line 43
    const-wide/16 v8, 0x0

    .line 44
    .line 45
    cmp-long v4, v6, v8

    .line 46
    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    iget-object v4, p0, Lbxh;->e:Lhdy;

    .line 50
    .line 51
    invoke-interface {v4}, Lhdy;->f()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Lbvh;

    .line 56
    .line 57
    iget-wide v6, v4, Lbvh;->c:J

    .line 58
    .line 59
    invoke-static {v2, v3, v6, v7}, Loiw;->a(JJ)I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-gez v4, :cond_1

    .line 64
    .line 65
    sget-object v0, Lbxh;->b:Llph;

    .line 66
    .line 67
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    new-instance v1, Loiw;

    .line 72
    .line 73
    invoke-direct {v1, v2, v3}, Loiw;-><init>(J)V

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lbxh;->e:Lhdy;

    .line 77
    .line 78
    invoke-interface {v2}, Lhdy;->f()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Lbvh;

    .line 83
    .line 84
    iget-wide v2, v2, Lbvh;->c:J

    .line 85
    .line 86
    new-instance v4, Loiw;

    .line 87
    .line 88
    invoke-direct {v4, v2, v3}, Loiw;-><init>(J)V

    .line 89
    .line 90
    .line 91
    const-string v2, "Skip requestAutofill: Too frequent proactive request: %s (min interval %s)."

    .line 92
    .line 93
    invoke-interface {v0, v2, v1, v4}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    iput-wide v0, p0, Lbxh;->f:J

    .line 98
    .line 99
    iget-object v0, p0, Lbxh;->c:Lbxg;

    .line 100
    .line 101
    iget-object v1, p0, Lbxh;->a:Lpac;

    .line 102
    .line 103
    invoke-interface {v0, v1, p1, p2}, Lbxg;->f(Lpac;Landroid/content/ComponentName;Lbqi;)Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    goto :goto_0

    .line 108
    :goto_1
    iget-object v0, p0, Lbxh;->d:Lbov;

    .line 109
    .line 110
    new-instance v1, Lbyp;

    .line 111
    .line 112
    invoke-virtual {p1}, Landroid/content/ComponentName;->toShortString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    const-string p1, "toShortString(...)"

    .line 117
    .line 118
    invoke-static {v7, p1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Lj$/time/Instant;->toEpochMilli()J

    .line 126
    .line 127
    .line 128
    move-result-wide v9

    .line 129
    move-object v6, v1

    .line 130
    move-object v8, p2

    .line 131
    invoke-direct/range {v6 .. v11}, Lbyp;-><init>(Ljava/lang/String;Lbqi;JZ)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1}, Lbov;->a(Lbou;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    .line 136
    .line 137
    monitor-exit p0

    .line 138
    return-void

    .line 139
    :catchall_0
    move-exception p1

    .line 140
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 141
    throw p1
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
.end method

.method public final declared-synchronized c(Ljava/util/Set;)Z
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "packages"

    .line 3
    .line 4
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lbxh;->a:Lpac;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :try_start_1
    sget-object v2, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {v2}, Llpf;->m()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v3, "com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService$1"

    .line 19
    .line 20
    const-string v4, "setAugmentedAutofillWhitelist"

    .line 21
    .line 22
    const-string v5, "AiAiAugmentedAutofillService.java"

    .line 23
    .line 24
    const/16 v6, 0x4e

    .line 25
    .line 26
    invoke-interface {v2, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Llpe;

    .line 31
    .line 32
    const-string v3, "Setting whitelist for augmented autofill (%d packages, %d activities)"

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    invoke-interface {v2, v3, v4, v1}, Llpe;->x(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    iget-object v0, v0, Lpac;->a:Ljava/lang/Object;

    .line 42
    .line 43
    const-class v2, Landroid/view/autofill/AutofillManager;

    .line 44
    .line 45
    check-cast v0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/view/autofill/AutofillManager;

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const/4 v3, 0x0

    .line 58
    if-eqz v2, :cond_0

    .line 59
    .line 60
    move-object p1, v3

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    invoke-static {p1}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :goto_0
    invoke-virtual {v0, p1, v3}, Landroid/view/autofill/AutofillManager;->setAugmentedAutofillWhitelist(Ljava/util/Set;Ljava/util/Set;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    .line 69
    const/4 v1, 0x1

    .line 70
    goto :goto_1

    .line 71
    :catch_0
    move-exception p1

    .line 72
    move-object v8, p1

    .line 73
    :try_start_2
    sget-object p1, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->a:Llph;

    .line 74
    .line 75
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const-string v3, "Failed to set whitelist for augmented autofill service."

    .line 80
    .line 81
    const-string v7, "AiAiAugmentedAutofillService.java"

    .line 82
    .line 83
    const-string v4, "com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService$1"

    .line 84
    .line 85
    const-string v5, "setAugmentedAutofillWhitelist"

    .line 86
    .line 87
    const/16 v6, 0x58

    .line 88
    .line 89
    invoke-static/range {v2 .. v8}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    .line 91
    .line 92
    :goto_1
    monitor-exit p0

    .line 93
    return v1

    .line 94
    :cond_1
    monitor-exit p0

    .line 95
    return v1

    .line 96
    :catchall_0
    move-exception p1

    .line 97
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 98
    throw p1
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
