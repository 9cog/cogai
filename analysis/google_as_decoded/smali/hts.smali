.class public final Lhts;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhtn;


# static fields
.field public static final g:Llph;

.field public static final h:Z

.field public static final i:Z

.field private static final p:Z


# instance fields
.field public final j:Ljava/util/concurrent/Executor;

.field public final k:Ljava/lang/Object;

.field l:Lhtr;

.field m:J

.field public n:Landroid/hardware/camera2/CameraDevice;

.field public o:Lhtt;

.field private final q:Landroid/hardware/camera2/CameraManager;

.field private final r:Lhtw;

.field private final s:Lhtv;

.field private t:Landroid/hardware/camera2/CameraDevice$StateCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lhua;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lhts;->g:Llph;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    sput-boolean v0, Lhts;->h:Z

    .line 7
    .line 8
    sget v1, Lus;->a:I

    .line 9
    .line 10
    sput-boolean v0, Lhts;->p:Z

    .line 11
    .line 12
    sput-boolean v0, Lhts;->i:Z

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lhtw;Lhtv;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lhtr;->c:Lhtr;

    .line 5
    .line 6
    iput-object v0, p0, Lhts;->l:Lhtr;

    .line 7
    .line 8
    const-string v0, "camera"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroid/hardware/camera2/CameraManager;

    .line 19
    .line 20
    iput-object p1, p0, Lhts;->q:Landroid/hardware/camera2/CameraManager;

    .line 21
    .line 22
    iput-object p2, p0, Lhts;->j:Ljava/util/concurrent/Executor;

    .line 23
    .line 24
    iput-object p3, p0, Lhts;->r:Lhtw;

    .line 25
    .line 26
    iput-object p4, p0, Lhts;->s:Lhtv;

    .line 27
    .line 28
    new-instance p1, Ljava/lang/Object;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lhts;->k:Ljava/lang/Object;

    .line 34
    .line 35
    return-void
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

.method public static c(Landroid/content/Context;Ljava/util/concurrent/Executor;)Lhtn;
    .locals 3

    .line 1
    new-instance v0, Lhts;

    .line 2
    .line 3
    new-instance v1, Lhtw;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lhtw;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lhtv;

    .line 9
    .line 10
    invoke-direct {v2}, Lhtv;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, p0, p1, v1, v2}, Lhts;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lhtw;Lhtv;)V

    .line 14
    .line 15
    .line 16
    return-object v0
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

.method private final d(Lhtj;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lhts;->k:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lhts;->g:Llph;

    .line 5
    .line 6
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    check-cast v2, Llpe;

    .line 11
    .line 12
    const-string v3, "com/google/android/libraries/gaze/camera/CameraCapturerImpl"

    .line 13
    .line 14
    const-string v4, "openCamera"

    .line 15
    .line 16
    const-string v5, "CameraCapturerImpl.java"

    .line 17
    .line 18
    const/16 v6, 0xb6

    .line 19
    .line 20
    invoke-interface {v2, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Llpe;

    .line 25
    .line 26
    const-string v3, "Trying to open camera with id=%s"

    .line 27
    .line 28
    iget-object v4, p1, Lhtj;->e:Ljava/lang/String;

    .line 29
    .line 30
    invoke-interface {v2, v3, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    sget-object v2, Lhtr;->a:Lhtr;

    .line 34
    .line 35
    iput-object v2, p0, Lhts;->l:Lhtr;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    :try_start_1
    iget-object v2, p0, Lhts;->q:Landroid/hardware/camera2/CameraManager;

    .line 38
    .line 39
    invoke-virtual {v2}, Landroid/hardware/camera2/CameraManager;->getCameraIdList()[Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sget-object v3, Lhtj;->d:Lhtj;

    .line 48
    .line 49
    if-ne p1, v3, :cond_1

    .line 50
    .line 51
    iget-object p1, p0, Lhts;->q:Landroid/hardware/camera2/CameraManager;

    .line 52
    .line 53
    invoke-static {p1}, Lhtf;->d(Landroid/hardware/camera2/CameraManager;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    sget-object p1, Lhtj;->c:Lhtj;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    sget-object p1, Lhtj;->b:Lhtj;

    .line 63
    .line 64
    :cond_1
    :goto_0
    iget-object v3, p1, Lhtj;->e:Ljava/lang/String;

    .line 65
    .line 66
    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_2

    .line 71
    .line 72
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Llpe;

    .line 77
    .line 78
    const-string v3, "com/google/android/libraries/gaze/camera/CameraCapturerImpl"

    .line 79
    .line 80
    const-string v4, "openCamera"

    .line 81
    .line 82
    const-string v5, "CameraCapturerImpl.java"

    .line 83
    .line 84
    const/16 v6, 0xc6

    .line 85
    .line 86
    invoke-interface {v2, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Llpe;

    .line 91
    .line 92
    const-string v3, "Selected camera id=%s is not available on this device"

    .line 93
    .line 94
    iget-object v4, p1, Lhtj;->e:Ljava/lang/String;

    .line 95
    .line 96
    invoke-interface {v2, v3, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, Llpe;

    .line 104
    .line 105
    const-string v2, "com/google/android/libraries/gaze/camera/CameraCapturerImpl"

    .line 106
    .line 107
    const-string v3, "openCamera"

    .line 108
    .line 109
    const-string v4, "CameraCapturerImpl.java"

    .line 110
    .line 111
    const/16 v5, 0xca

    .line 112
    .line 113
    invoke-interface {v1, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    check-cast v1, Llpe;

    .line 118
    .line 119
    const-string v2, "Selected camera id=%s"

    .line 120
    .line 121
    iget-object v3, p1, Lhtj;->e:Ljava/lang/String;

    .line 122
    .line 123
    invoke-interface {v1, v2, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    sget-boolean v1, Lhts;->h:Z

    .line 127
    .line 128
    if-eqz v1, :cond_4

    .line 129
    .line 130
    iget-object v1, p0, Lhts;->j:Ljava/util/concurrent/Executor;

    .line 131
    .line 132
    sget-boolean v2, Lhts;->p:Z

    .line 133
    .line 134
    if-eqz v2, :cond_3

    .line 135
    .line 136
    if-lez p2, :cond_3

    .line 137
    .line 138
    iget-object v2, p0, Lhts;->q:Landroid/hardware/camera2/CameraManager;

    .line 139
    .line 140
    iget-object p1, p1, Lhtj;->e:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v3, p0, Lhts;->t:Landroid/hardware/camera2/CameraDevice$StateCallback;

    .line 143
    .line 144
    invoke-virtual {v2, p1, p2, v1, v3}, Landroid/hardware/camera2/CameraManager;->openCamera(Ljava/lang/String;ILjava/util/concurrent/Executor;Landroid/hardware/camera2/CameraDevice$StateCallback;)V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_3
    iget-object p2, p0, Lhts;->q:Landroid/hardware/camera2/CameraManager;

    .line 149
    .line 150
    iget-object p1, p1, Lhtj;->e:Ljava/lang/String;

    .line 151
    .line 152
    iget-object v2, p0, Lhts;->t:Landroid/hardware/camera2/CameraDevice$StateCallback;

    .line 153
    .line 154
    invoke-virtual {p2, p1, v1, v2}, Landroid/hardware/camera2/CameraManager;->openCamera(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroid/hardware/camera2/CameraDevice$StateCallback;)V

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_4
    iget-object p2, p0, Lhts;->q:Landroid/hardware/camera2/CameraManager;

    .line 159
    .line 160
    iget-object p1, p1, Lhtj;->e:Ljava/lang/String;

    .line 161
    .line 162
    iget-object v1, p0, Lhts;->t:Landroid/hardware/camera2/CameraDevice$StateCallback;

    .line 163
    .line 164
    const/4 v2, 0x0

    .line 165
    invoke-virtual {p2, p1, v1, v2}, Landroid/hardware/camera2/CameraManager;->openCamera(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V
    :try_end_1
    .catch Landroid/hardware/camera2/CameraAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :catch_0
    move-exception p1

    .line 170
    move-object v7, p1

    .line 171
    :try_start_2
    instance-of p1, v7, Landroid/hardware/camera2/CameraAccessException;

    .line 172
    .line 173
    if-eqz p1, :cond_5

    .line 174
    .line 175
    sget-object p1, Lhts;->g:Llph;

    .line 176
    .line 177
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    const-string v3, "com/google/android/libraries/gaze/camera/CameraCapturerImpl"

    .line 182
    .line 183
    const-string v4, "openCamera"

    .line 184
    .line 185
    const-string v6, "CameraCapturerImpl.java"

    .line 186
    .line 187
    const-string v2, "Lost arbitration - can\'t open the camera."

    .line 188
    .line 189
    const/16 v5, 0xdc

    .line 190
    .line 191
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_5
    sget-object p1, Lhts;->g:Llph;

    .line 196
    .line 197
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    const-string v3, "com/google/android/libraries/gaze/camera/CameraCapturerImpl"

    .line 202
    .line 203
    const-string v4, "openCamera"

    .line 204
    .line 205
    const-string v6, "CameraCapturerImpl.java"

    .line 206
    .line 207
    const-string v2, "Failed to open camera."

    .line 208
    .line 209
    const/16 v5, 0xde

    .line 210
    .line 211
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 212
    .line 213
    .line 214
    :goto_1
    invoke-virtual {p0}, Lhts;->a()V

    .line 215
    .line 216
    .line 217
    :goto_2
    monitor-exit v0

    .line 218
    return-void

    .line 219
    :catchall_0
    move-exception p0

    .line 220
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 221
    throw p0
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    iget-object v0, p0, Lhts;->k:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lhts;->g:Llph;

    .line 5
    .line 6
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    check-cast v2, Llpe;

    .line 11
    .line 12
    const-string v3, "com/google/android/libraries/gaze/camera/CameraCapturerImpl"

    .line 13
    .line 14
    const-string v4, "close"

    .line 15
    .line 16
    const-string v5, "CameraCapturerImpl.java"

    .line 17
    .line 18
    const/16 v6, 0xe8

    .line 19
    .line 20
    invoke-interface {v2, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Llpe;

    .line 25
    .line 26
    const-string v3, "Trying to close camera"

    .line 27
    .line 28
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lhts;->l:Lhtr;

    .line 32
    .line 33
    sget-object v3, Lhtr;->a:Lhtr;

    .line 34
    .line 35
    if-ne v2, v3, :cond_0

    .line 36
    .line 37
    invoke-static {}, Lhnd;->L()Lj$/time/Duration;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2}, Lj$/time/Duration;->toMillis()J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    iput-wide v2, p0, Lhts;->m:J

    .line 46
    .line 47
    :cond_0
    iget-object v2, p0, Lhts;->l:Lhtr;

    .line 48
    .line 49
    sget-object v3, Lhtr;->c:Lhtr;

    .line 50
    .line 51
    if-ne v2, v3, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Llpe;

    .line 58
    .line 59
    const-string v1, "com/google/android/libraries/gaze/camera/CameraCapturerImpl"

    .line 60
    .line 61
    const-string v2, "close"

    .line 62
    .line 63
    const-string v3, "CameraCapturerImpl.java"

    .line 64
    .line 65
    const/16 v4, 0xef

    .line 66
    .line 67
    invoke-interface {p0, v1, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Llpe;

    .line 72
    .line 73
    const-string v1, "There is nothing to close."

    .line 74
    .line 75
    invoke-interface {p0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    monitor-exit v0

    .line 79
    return-void

    .line 80
    :cond_1
    sget-object v1, Lhtr;->b:Lhtr;

    .line 81
    .line 82
    iput-object v1, p0, Lhts;->l:Lhtr;

    .line 83
    .line 84
    iget-object v1, p0, Lhts;->o:Lhtt;

    .line 85
    .line 86
    invoke-interface {v1}, Lhtt;->d()V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lhts;->n:Landroid/hardware/camera2/CameraDevice;

    .line 90
    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    invoke-virtual {v1}, Landroid/hardware/camera2/CameraDevice;->close()V

    .line 94
    .line 95
    .line 96
    :cond_2
    iget-object p0, p0, Lhts;->o:Lhtt;

    .line 97
    .line 98
    invoke-interface {p0}, Lhtt;->b()V

    .line 99
    .line 100
    .line 101
    monitor-exit v0

    .line 102
    return-void

    .line 103
    :catchall_0
    move-exception p0

    .line 104
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    throw p0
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

.method public final b(Lhtm;Lbtl;)V
    .locals 9

    .line 1
    sget-object v0, Lhts;->g:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const/16 v2, 0x9a

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/gaze/camera/CameraCapturerImpl"

    .line 12
    .line 13
    const-string v4, "getFrames"

    .line 14
    .line 15
    const-string v5, "CameraCapturerImpl.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "getFrames()"

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lhnd;->L()Lj$/time/Duration;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lj$/time/Duration;->toMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    iget-wide v6, p0, Lhts;->m:J

    .line 37
    .line 38
    sub-long/2addr v1, v6

    .line 39
    iget-object v6, p0, Lhts;->l:Lhtr;

    .line 40
    .line 41
    sget-object v7, Lhtr;->b:Lhtr;

    .line 42
    .line 43
    if-ne v6, v7, :cond_0

    .line 44
    .line 45
    const-wide/16 v7, 0x1388

    .line 46
    .line 47
    cmp-long v7, v1, v7

    .line 48
    .line 49
    if-lez v7, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Llpe;

    .line 56
    .line 57
    const/16 v6, 0xa0

    .line 58
    .line 59
    invoke-interface {v0, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Llpe;

    .line 64
    .line 65
    iget-object v3, p0, Lhts;->l:Lhtr;

    .line 66
    .line 67
    const-string v4, "Camera has been in %s state for over %s ms, resetting to CLOSED."

    .line 68
    .line 69
    invoke-interface {v0, v4, v3, v1, v2}, Llpe;->F(Ljava/lang/String;Ljava/lang/Object;J)V

    .line 70
    .line 71
    .line 72
    sget-object v0, Lhtr;->c:Lhtr;

    .line 73
    .line 74
    iput-object v0, p0, Lhts;->l:Lhtr;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    sget-object v1, Lhtr;->c:Lhtr;

    .line 78
    .line 79
    if-eq v6, v1, :cond_1

    .line 80
    .line 81
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Llpe;

    .line 86
    .line 87
    const/16 v0, 0xa4

    .line 88
    .line 89
    invoke-interface {p1, v3, v4, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Llpe;

    .line 94
    .line 95
    iget-object p0, p0, Lhts;->l:Lhtr;

    .line 96
    .line 97
    const-string v0, "Camera is %s, we don\'t accept new listeners."

    .line 98
    .line 99
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Lbtl;->b()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_1
    :goto_0
    iget v0, p1, Lhtm;->j:I

    .line 107
    .line 108
    const/4 v1, 0x1

    .line 109
    if-ne v0, v1, :cond_2

    .line 110
    .line 111
    iget-object v0, p0, Lhts;->r:Lhtw;

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    iget-object v0, p0, Lhts;->s:Lhtv;

    .line 115
    .line 116
    :goto_1
    iput-object v0, p0, Lhts;->o:Lhtt;

    .line 117
    .line 118
    invoke-interface {v0, p2, p1}, Lhtt;->e(Lbtl;Lhtm;)V

    .line 119
    .line 120
    .line 121
    new-instance p2, Lhtp;

    .line 122
    .line 123
    invoke-direct {p2, p0, p1}, Lhtp;-><init>(Lhts;Lhtm;)V

    .line 124
    .line 125
    .line 126
    iput-object p2, p0, Lhts;->t:Landroid/hardware/camera2/CameraDevice$StateCallback;

    .line 127
    .line 128
    iget-object p2, p1, Lhtm;->h:Lhtj;

    .line 129
    .line 130
    iget p1, p1, Lhtm;->i:I

    .line 131
    .line 132
    invoke-direct {p0, p2, p1}, Lhts;->d(Lhtj;I)V

    .line 133
    .line 134
    .line 135
    return-void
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
