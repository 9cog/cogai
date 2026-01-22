.class public final Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lege;
.implements Lbnt;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lhdy;

.field public final c:Ldyj;

.field public final d:Ldyj;

.field public e:Z

.field private final f:Landroid/content/Context;

.field private final g:Landroid/location/LocationManager;

.field private final h:Lilk;

.field private i:Lj$/util/Optional;

.field private final j:Landroid/location/LocationListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfln;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Landroid/location/LocationManager;Lhdy;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->f:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->g:Landroid/location/LocationManager;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->b:Lhdy;

    .line 9
    .line 10
    new-instance p1, Lilm;

    .line 11
    .line 12
    invoke-direct {p1, p4}, Lilm;-><init>(Ljava/util/concurrent/Executor;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->h:Lilk;

    .line 16
    .line 17
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string p2, "empty(...)"

    .line 22
    .line 23
    invoke-static {p1, p2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->i:Lj$/util/Optional;

    .line 27
    .line 28
    new-instance p1, Legh;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Legh;-><init>(Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->j:Landroid/location/LocationListener;

    .line 34
    .line 35
    new-instance p1, Ldyj;

    .line 36
    .line 37
    invoke-direct {p1}, Ldyj;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->c:Ldyj;

    .line 41
    .line 42
    new-instance p1, Ldyj;

    .line 43
    .line 44
    invoke-direct {p1}, Ldyj;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->d:Ldyj;

    .line 48
    .line 49
    sget-object p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 50
    .line 51
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Llpe;

    .line 56
    .line 57
    invoke-interface {p3}, Lhdy;->f()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string p2, "Creating location tracker with config: %s"

    .line 62
    .line 63
    invoke-interface {p0, p2, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return-void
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

.method private final i()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->f:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "android.permission.ACCESS_COARSE_LOCATION"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ldoz;->b(Landroid/content/Context;Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Llpe;

    .line 19
    .line 20
    const-string v0, "Permission to get location is not granted"

    .line 21
    .line 22
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->f:Landroid/content/Context;

    .line 27
    .line 28
    const-string v0, "android.permission.ACCESS_BACKGROUND_LOCATION"

    .line 29
    .line 30
    invoke-static {p0, v0}, Ldoz;->b(Landroid/content/Context;Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    sget-object p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 37
    .line 38
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Llpe;

    .line 43
    .line 44
    const-string v0, "Permission to get location in background is not granted"

    .line 45
    .line 46
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_1
    const/4 p0, 0x1

    .line 51
    return p0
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
.method public final declared-synchronized b()Lj$/util/Optional;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->i:Lj$/util/Optional;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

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

.method public final declared-synchronized c(Ljava/io/PrintWriter;Z)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "writer"

    .line 3
    .line 4
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Legk;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Legk;-><init>(Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "<this>"

    .line 13
    .line 14
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "writer"

    .line 18
    .line 19
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lftc;

    .line 23
    .line 24
    invoke-direct {v1}, Lftc;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    iget-object v0, v1, Lftc;->a:Ljava/lang/Object;

    .line 31
    .line 32
    new-instance v1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Lefm;

    .line 56
    .line 57
    invoke-interface {v2, p2}, Lefm;->a(Z)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const-string v1, "\n"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_1
    monitor-exit p0

    .line 96
    return-void

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 99
    throw p1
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
.end method

.method public final declared-synchronized d()Lilk;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->h:Lilk;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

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

.method public final declared-synchronized e()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    iget-boolean v1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->e:Z

    .line 11
    .line 12
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "Maybe restart isTracking: %b"

    .line 17
    .line 18
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->e:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->g()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :cond_0
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw v0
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

.method public final declared-synchronized f()V
    .locals 10

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_2

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->i()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->f:Landroid/content/Context;

    .line 15
    .line 16
    const-string v1, "android.permission.ACCESS_COARSE_LOCATION"

    .line 17
    .line 18
    invoke-static {v0, v1}, Ldoz;->b(Landroid/content/Context;Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 25
    .line 26
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Llpe;

    .line 31
    .line 32
    const-string v1, "Permission to get coarse location is not granted, will not request location updates"

    .line 33
    .line 34
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :cond_1
    :try_start_1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->b:Lhdy;

    .line 40
    .line 41
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Legc;

    .line 46
    .line 47
    sget-object v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Llpe;

    .line 54
    .line 55
    const-string v2, "Requesting location updates with %s"

    .line 56
    .line 57
    invoke-interface {v1, v2, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->d:Ldyj;

    .line 61
    .line 62
    new-instance v2, Legi;

    .line 63
    .line 64
    invoke-direct {v2}, Legi;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ldyj;->a(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v3, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->g:Landroid/location/LocationManager;

    .line 71
    .line 72
    const-string v4, "network"

    .line 73
    .line 74
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 75
    .line 76
    iget-wide v5, v0, Legc;->a:J

    .line 77
    .line 78
    invoke-virtual {v1, v5, v6}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 79
    .line 80
    .line 81
    move-result-wide v5

    .line 82
    iget v0, v0, Legc;->b:I

    .line 83
    .line 84
    int-to-float v7, v0

    .line 85
    iget-object v8, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->j:Landroid/location/LocationListener;

    .line 86
    .line 87
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    invoke-virtual/range {v3 .. v9}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V

    .line 92
    .line 93
    .line 94
    const/4 v0, 0x1

    .line 95
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->e:Z
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    .line 97
    monitor-exit p0

    .line 98
    return-void

    .line 99
    :catch_0
    move-exception v0

    .line 100
    :try_start_2
    sget-object v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 101
    .line 102
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Llpe;

    .line 107
    .line 108
    invoke-interface {v1, v0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Llpe;

    .line 113
    .line 114
    const-string v1, "Failed to request location updates"

    .line 115
    .line 116
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 117
    .line 118
    .line 119
    monitor-exit p0

    .line 120
    return-void

    .line 121
    :catch_1
    move-exception v0

    .line 122
    :try_start_3
    sget-object v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 123
    .line 124
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Llpe;

    .line 129
    .line 130
    invoke-interface {v1, v0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Llpe;

    .line 135
    .line 136
    const-string v1, "Failed to request location updates"

    .line 137
    .line 138
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 139
    .line 140
    .line 141
    monitor-exit p0

    .line 142
    return-void

    .line 143
    :cond_2
    :goto_0
    monitor-exit p0

    .line 144
    return-void

    .line 145
    :catchall_0
    move-exception v0

    .line 146
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 147
    throw v0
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

.method public final declared-synchronized g()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->e:Z

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->i()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "Stopped tracking location changes"

    .line 20
    .line 21
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->g:Landroid/location/LocationManager;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->j:Landroid/location/LocationListener;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->removeUpdates(Landroid/location/LocationListener;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :cond_1
    :goto_0
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw v0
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

.method public final declared-synchronized h(Landroid/location/Location;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroid/location/Location;->getLatitude()D

    .line 5
    .line 6
    .line 7
    move-result-wide v2

    .line 8
    invoke-virtual/range {p1 .. p1}, Landroid/location/Location;->getLongitude()D

    .line 9
    .line 10
    .line 11
    move-result-wide v4

    .line 12
    new-instance v0, Llsf;

    .line 13
    .line 14
    invoke-static {v2, v3}, Llsc;->a(D)Llsc;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {v4, v5}, Llsc;->a(D)Llsc;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-direct {v0, v2, v3}, Llsf;-><init>(Llsc;Llsc;)V

    .line 23
    .line 24
    .line 25
    sget-object v2, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 26
    .line 27
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-static {v0}, Ldph;->e(Llsf;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const-string v5, "Location received from provider: %s (%s)"

    .line 36
    .line 37
    invoke-interface {v3, v5, v0, v4}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v3, v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->i:Lj$/util/Optional;

    .line 41
    .line 42
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    iget-object v3, v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->i:Lj$/util/Optional;

    .line 49
    .line 50
    invoke-virtual {v3}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    move-object v5, v3

    .line 59
    check-cast v5, Llsf;

    .line 60
    .line 61
    invoke-static {v5}, Ldph;->e(Llsf;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    const-string v6, "Current location: %s (%s)"

    .line 66
    .line 67
    invoke-interface {v4, v6, v3, v5}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object v4, v3

    .line 71
    check-cast v4, Llsf;

    .line 72
    .line 73
    iget-wide v4, v4, Llsf;->a:D

    .line 74
    .line 75
    iget-wide v6, v0, Llsf;->a:D

    .line 76
    .line 77
    check-cast v3, Llsf;

    .line 78
    .line 79
    iget-wide v8, v3, Llsf;->b:D

    .line 80
    .line 81
    iget-wide v10, v0, Llsf;->b:D

    .line 82
    .line 83
    sub-double v12, v6, v4

    .line 84
    .line 85
    const-wide/high16 v14, 0x3fe0000000000000L    # 0.5

    .line 86
    .line 87
    mul-double/2addr v12, v14

    .line 88
    invoke-static {v12, v13}, Ljava/lang/Math;->sin(D)D

    .line 89
    .line 90
    .line 91
    move-result-wide v12

    .line 92
    mul-double/2addr v12, v12

    .line 93
    sub-double/2addr v10, v8

    .line 94
    mul-double/2addr v10, v14

    .line 95
    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    .line 96
    .line 97
    .line 98
    move-result-wide v8

    .line 99
    mul-double/2addr v8, v8

    .line 100
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 101
    .line 102
    .line 103
    move-result-wide v3

    .line 104
    mul-double/2addr v8, v3

    .line 105
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 106
    .line 107
    .line 108
    move-result-wide v3

    .line 109
    mul-double/2addr v8, v3

    .line 110
    add-double/2addr v12, v8

    .line 111
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 112
    .line 113
    invoke-static {v3, v4, v12, v13}, Ljava/lang/Math;->min(DD)D

    .line 114
    .line 115
    .line 116
    move-result-wide v3

    .line 117
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    .line 118
    .line 119
    .line 120
    move-result-wide v3

    .line 121
    invoke-static {v3, v4}, Ljava/lang/Math;->asin(D)D

    .line 122
    .line 123
    .line 124
    move-result-wide v3

    .line 125
    add-double/2addr v3, v3

    .line 126
    new-instance v5, Llsc;

    .line 127
    .line 128
    invoke-direct {v5, v3, v4}, Llsc;-><init>(D)V

    .line 129
    .line 130
    .line 131
    iget-wide v3, v5, Llsc;->a:D

    .line 132
    .line 133
    iget-object v5, v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->b:Lhdy;

    .line 134
    .line 135
    invoke-interface {v5}, Lhdy;->f()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    check-cast v5, Legc;

    .line 140
    .line 141
    const-wide v6, 0x41584db080000000L    # 6371010.0

    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    mul-double/2addr v3, v6

    .line 147
    double-to-long v3, v3

    .line 148
    const-wide/16 v6, 0x0

    .line 149
    .line 150
    cmp-long v6, v3, v6

    .line 151
    .line 152
    if-lez v6, :cond_0

    .line 153
    .line 154
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    iget v7, v5, Legc;->b:I

    .line 159
    .line 160
    const-string v8, "Location changed by %d m (travel threshold: %d m)"

    .line 161
    .line 162
    invoke-interface {v6, v8, v3, v4, v7}, Llpe;->B(Ljava/lang/String;JI)V

    .line 163
    .line 164
    .line 165
    :cond_0
    iget v5, v5, Legc;->b:I

    .line 166
    .line 167
    int-to-long v5, v5

    .line 168
    cmp-long v3, v3, v5

    .line 169
    .line 170
    if-ltz v3, :cond_1

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_1
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Llpe;

    .line 178
    .line 179
    const-string v2, "Location did not change past travel threshold"

    .line 180
    .line 181
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 182
    .line 183
    .line 184
    monitor-exit p0

    .line 185
    return-void

    .line 186
    :cond_2
    :goto_0
    :try_start_1
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    check-cast v3, Llpe;

    .line 191
    .line 192
    const-string v4, "Location changed past travel threshold, updating current location"

    .line 193
    .line 194
    invoke-interface {v3, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    iput-object v3, v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->i:Lj$/util/Optional;

    .line 202
    .line 203
    iget-object v3, v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->c:Ldyj;

    .line 204
    .line 205
    move-object/from16 v4, p1

    .line 206
    .line 207
    invoke-virtual {v3, v4}, Ldyj;->a(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-static {v0}, Ldph;->e(Llsf;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    const-string v4, "New current location: %s (%s)"

    .line 219
    .line 220
    invoke-interface {v2, v4, v0, v3}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->d()Lilk;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    new-instance v2, Legf;

    .line 228
    .line 229
    invoke-direct {v2}, Legf;-><init>()V

    .line 230
    .line 231
    .line 232
    check-cast v0, Lilm;

    .line 233
    .line 234
    invoke-virtual {v0, v2}, Lilm;->c(Lihn;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 235
    .line 236
    .line 237
    monitor-exit p0

    .line 238
    return-void

    .line 239
    :catchall_0
    move-exception v0

    .line 240
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 241
    throw v0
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

.method public final k()V
    .locals 4

    .line 1
    const-string v0, "Failed to initialize location tracker"

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    check-cast v2, Llpe;

    .line 10
    .line 11
    const-string v3, "Initializing Android location tracker"

    .line 12
    .line 13
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->i()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    :try_start_0
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Llpe;

    .line 28
    .line 29
    const-string v3, "Fetching last known location"

    .line 30
    .line 31
    invoke-interface {v1, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->g:Landroid/location/LocationManager;

    .line 35
    .line 36
    const-string v3, "network"

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Landroid/location/LocationManager;->getLastKnownLocation(Ljava/lang/String;)Landroid/location/Location;

    .line 39
    .line 40
    .line 41
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception v1

    .line 44
    sget-object v3, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 45
    .line 46
    invoke-virtual {v3}, Llns;->g()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Llpe;

    .line 51
    .line 52
    invoke-interface {v3, v1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Llpe;

    .line 57
    .line 58
    invoke-interface {v1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_1
    move-exception v1

    .line 63
    sget-object v3, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 64
    .line 65
    invoke-virtual {v3}, Llns;->g()Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Llpe;

    .line 70
    .line 71
    invoke-interface {v3, v1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Llpe;

    .line 76
    .line 77
    invoke-interface {v1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    if-eqz v2, :cond_0

    .line 81
    .line 82
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 83
    .line 84
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Llpe;

    .line 89
    .line 90
    const-string v1, "Last known location returned by provider"

    .line 91
    .line 92
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v2}, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->h(Landroid/location/Location;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->a:Llph;

    .line 100
    .line 101
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Llpe;

    .line 106
    .line 107
    const-string v1, "No last known location returned by provider"

    .line 108
    .line 109
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :goto_1
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/location/impl/AndroidLocationTracker;->f()V

    .line 113
    .line 114
    .line 115
    :cond_1
    return-void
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
