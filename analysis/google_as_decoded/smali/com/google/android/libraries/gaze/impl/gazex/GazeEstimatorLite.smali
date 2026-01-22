.class public final Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhte;


# static fields
.field private static final d:Llph;

.field private static final g:I


# instance fields
.field public b:Lhty;

.field public c:Lhtd;

.field private final e:F

.field private final f:Landroid/content/Context;

.field private final h:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lhua;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    sput v0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->g:I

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
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->f:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {p1}, Lhty;->a(Landroid/content/Context;)Lhty;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->b:Lhty;

    .line 11
    .line 12
    invoke-static {}, Lhtd;->a()Lhtc;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lhtc;->a()Lhtd;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->c:Lhtd;

    .line 21
    .line 22
    const/high16 v0, 0x40000000    # 2.0f

    .line 23
    .line 24
    iput v0, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->e:F

    .line 25
    .line 26
    const-string v1, "aiai_native"

    .line 27
    .line 28
    invoke-static {v1}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v1, "camera"

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/hardware/camera2/CameraManager;

    .line 38
    .line 39
    if-nez v1, :cond_0

    .line 40
    .line 41
    sget v1, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->g:I

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    sget-object v2, Lhtj;->d:Lhtj;

    .line 45
    .line 46
    invoke-static {v1, v2}, Lhtf;->a(Landroid/hardware/camera2/CameraManager;Lhtj;)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-static {v1}, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->e(I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    :goto_0
    iput v1, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->h:I

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const-string v2, "fssd_25_8bit_gray_4orient_v3.tflite"

    .line 61
    .line 62
    const-string v3, "fssd_anchors_v3.pb"

    .line 63
    .line 64
    const-string v4, "gazexnet_v1_1.tflite"

    .line 65
    .line 66
    invoke-direct {p0, p1, v2, v3, v4}, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->nativeInitGazeClient(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    const-string v5, "initGazeClient"

    .line 71
    .line 72
    const-string v6, "com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite"

    .line 73
    .line 74
    const-string v7, "GazeEstimatorLite.java"

    .line 75
    .line 76
    if-nez p1, :cond_1

    .line 77
    .line 78
    sget-object p1, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 79
    .line 80
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Llpe;

    .line 85
    .line 86
    const/16 v8, 0xda

    .line 87
    .line 88
    invoke-interface {p1, v6, v5, v8, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Llpe;

    .line 93
    .line 94
    const-string v5, "Gaze estimator loaded successfully:\nFace detector model from %s\nFace anchor layers from %s\nGaze model from: %s"

    .line 95
    .line 96
    invoke-interface {p1, v5, v2, v3, v4}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_1
    sget-object p1, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 101
    .line 102
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Llpe;

    .line 107
    .line 108
    const/16 v2, 0xe1

    .line 109
    .line 110
    invoke-interface {p1, v6, v5, v2, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Llpe;

    .line 115
    .line 116
    const-string v2, "Gaze model init failed"

    .line 117
    .line 118
    invoke-interface {p1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :goto_1
    invoke-direct {p0, v0, v1}, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->f(FI)V

    .line 122
    .line 123
    .line 124
    return-void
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

.method private static e(I)I
    .locals 1

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    const/16 v0, 0x5a

    .line 4
    .line 5
    if-eq p0, v0, :cond_2

    .line 6
    .line 7
    const/16 v0, 0xb4

    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const/16 v0, 0x10e

    .line 12
    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    sget p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->g:I

    .line 16
    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x2

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x3

    .line 21
    return p0

    .line 22
    :cond_2
    const/4 p0, 0x4

    .line 23
    return p0

    .line 24
    :cond_3
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method private final f(FI)V
    .locals 4

    .line 1
    sget-object v0, Lmro;->a:Lmro;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 8
    .line 9
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lmns;->o()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 19
    .line 20
    move-object v2, v1

    .line 21
    check-cast v2, Lmro;

    .line 22
    .line 23
    iget v3, v2, Lmro;->b:I

    .line 24
    .line 25
    or-int/lit8 v3, v3, 0x2

    .line 26
    .line 27
    iput v3, v2, Lmro;->b:I

    .line 28
    .line 29
    iput p1, v2, Lmro;->d:F

    .line 30
    .line 31
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Lmns;->o()V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 41
    .line 42
    check-cast p1, Lmro;

    .line 43
    .line 44
    add-int/lit8 v1, p2, -0x1

    .line 45
    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    iput v1, p1, Lmro;->c:I

    .line 49
    .line 50
    iget p2, p1, Lmro;->b:I

    .line 51
    .line 52
    or-int/lit8 p2, p2, 0x1

    .line 53
    .line 54
    iput p2, p1, Lmro;->b:I

    .line 55
    .line 56
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lmro;

    .line 61
    .line 62
    invoke-virtual {p1}, Lmmh;->toByteArray()[B

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-direct {p0, p1}, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->nativeSetInputProcessingOptions([B)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_2
    const/4 p0, 0x0

    .line 71
    throw p0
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
.end method

.method private native nativeClose()V
.end method

.method private native nativeEstimateGaze(Landroid/graphics/Bitmap;)[B
.end method

.method private native nativeInitGazeClient(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
.end method

.method private native nativeSetInputProcessingOptions([B)V
.end method


# virtual methods
.method public final a(Landroid/graphics/Bitmap;)Lmrk;
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const-string v2, "estimateFaces"

    .line 7
    .line 8
    const-string v3, "com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite"

    .line 9
    .line 10
    const-string v4, "GazeEstimatorLite.java"

    .line 11
    .line 12
    if-lez v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-gtz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 22
    .line 23
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    const/16 v6, 0x9f

    .line 28
    .line 29
    invoke-interface {v5, v3, v2, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    check-cast v5, Llpe;

    .line 34
    .line 35
    const-string v6, "Prediction started."

    .line 36
    .line 37
    invoke-interface {v5, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0, p1}, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->nativeEstimateGaze(Landroid/graphics/Bitmap;)[B

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/16 v5, 0xa1

    .line 49
    .line 50
    invoke-interface {p1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Llpe;

    .line 55
    .line 56
    const-string v5, "Prediction finished."

    .line 57
    .line 58
    invoke-interface {p1, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    if-nez p0, :cond_1

    .line 62
    .line 63
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const/16 p1, 0xa3

    .line 68
    .line 69
    invoke-interface {p0, v3, v2, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Llpe;

    .line 74
    .line 75
    const-string p1, "Prediction is empty."

    .line 76
    .line 77
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_1
    :try_start_0
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    sget-object v0, Lmrk;->a:Lmrk;

    .line 86
    .line 87
    invoke-static {v0, p0, p1}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Lmrk;
    :try_end_0
    .catch Lmor; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    return-object p0

    .line 94
    :catch_0
    move-exception p0

    .line 95
    sget-object p1, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 96
    .line 97
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-interface {p1, p0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, Llpe;

    .line 106
    .line 107
    const/16 p1, 0xaa

    .line 108
    .line 109
    invoke-interface {p0, v3, v2, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    check-cast p0, Llpe;

    .line 114
    .line 115
    const-string p1, "Could not parse Faces message."

    .line 116
    .line 117
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    return-object v1

    .line 121
    :cond_2
    :goto_0
    sget-object p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 122
    .line 123
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    const/16 p1, 0x9b

    .line 128
    .line 129
    invoke-interface {p0, v3, v2, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p0, Llpe;

    .line 134
    .line 135
    const-string p1, "Frame is empty."

    .line 136
    .line 137
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-object v1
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

.method public final b(Lhti;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->f:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lhty;->a(Landroid/content/Context;)Lhty;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->b:Lhty;

    .line 8
    .line 9
    iget v0, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->e:F

    .line 10
    .line 11
    iget p1, p1, Lhti;->a:I

    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->e(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-direct {p0, v0, p1}, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->f(FI)V

    .line 18
    .line 19
    .line 20
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c(Lhtd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->c:Lhtd;

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final synthetic d(Lmrk;)Z
    .locals 11

    .line 1
    sget v0, Lhsy;->a:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    const-string v2, "estimateGaze"

    .line 6
    .line 7
    const-string v3, "com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite"

    .line 8
    .line 9
    const-string v4, "GazeEstimatorLite.java"

    .line 10
    .line 11
    if-eqz p1, :cond_d

    .line 12
    .line 13
    iget-object v5, p1, Lmrk;->b:Lmoo;

    .line 14
    .line 15
    invoke-interface {v5}, Lmoo;->size()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :cond_0
    iget-object p1, p1, Lmrk;->b:Lmoo;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_c

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Lmrj;

    .line 40
    .line 41
    sget-object v6, Lmrm;->b:Lmnx;

    .line 42
    .line 43
    invoke-virtual {v5, v6}, Lmnv;->c(Lmnx;)V

    .line 44
    .line 45
    .line 46
    iget-object v7, v5, Lmnv;->i:Lmnn;

    .line 47
    .line 48
    iget-object v8, v6, Lmnx;->d:Lmnw;

    .line 49
    .line 50
    invoke-virtual {v7, v8}, Lmnn;->k(Lmnw;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    if-nez v7, :cond_2

    .line 55
    .line 56
    iget-object v6, v6, Lmnx;->b:Ljava/lang/Object;

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {v6, v7}, Lmnx;->ae(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    :goto_0
    check-cast v6, Lmrm;

    .line 64
    .line 65
    iget-object v6, v6, Lmrm;->c:Lmrl;

    .line 66
    .line 67
    if-nez v6, :cond_3

    .line 68
    .line 69
    sget-object v6, Lmrl;->a:Lmrl;

    .line 70
    .line 71
    :cond_3
    iget-object v6, v6, Lmrl;->b:Lmrp;

    .line 72
    .line 73
    if-nez v6, :cond_4

    .line 74
    .line 75
    sget-object v6, Lmrp;->a:Lmrp;

    .line 76
    .line 77
    :cond_4
    iget v7, v6, Lmrp;->b:I

    .line 78
    .line 79
    and-int/2addr v7, v0

    .line 80
    if-eqz v7, :cond_1

    .line 81
    .line 82
    iget p1, v5, Lmrj;->e:F

    .line 83
    .line 84
    const/high16 v5, 0x41a00000    # 20.0f

    .line 85
    .line 86
    cmpl-float v5, p1, v5

    .line 87
    .line 88
    if-gtz v5, :cond_b

    .line 89
    .line 90
    const/high16 v5, -0x3e600000    # -20.0f

    .line 91
    .line 92
    cmpg-float v5, p1, v5

    .line 93
    .line 94
    if-gez v5, :cond_5

    .line 95
    .line 96
    goto/16 :goto_2

    .line 97
    .line 98
    :cond_5
    iget-object v5, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->c:Lhtd;

    .line 99
    .line 100
    iget v5, v5, Lhtd;->c:I

    .line 101
    .line 102
    int-to-float v7, v5

    .line 103
    cmpl-float v7, p1, v7

    .line 104
    .line 105
    if-gtz v7, :cond_a

    .line 106
    .line 107
    neg-int v5, v5

    .line 108
    int-to-float v5, v5

    .line 109
    cmpg-float v5, p1, v5

    .line 110
    .line 111
    if-gez v5, :cond_6

    .line 112
    .line 113
    goto/16 :goto_1

    .line 114
    .line 115
    :cond_6
    iget-object p1, v6, Lmrp;->c:Lmre;

    .line 116
    .line 117
    if-nez p1, :cond_7

    .line 118
    .line 119
    sget-object p1, Lmre;->a:Lmre;

    .line 120
    .line 121
    :cond_7
    iget-object v1, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->c:Lhtd;

    .line 122
    .line 123
    iget-object v1, v1, Lhtd;->b:Lhsz;

    .line 124
    .line 125
    sget-object v5, Lmre;->a:Lmre;

    .line 126
    .line 127
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    iget v6, v1, Lhsz;->a:F

    .line 132
    .line 133
    iget v7, p1, Lmre;->c:F

    .line 134
    .line 135
    const/4 v8, 0x0

    .line 136
    add-float/2addr v7, v8

    .line 137
    mul-float/2addr v6, v7

    .line 138
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 139
    .line 140
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-nez v7, :cond_8

    .line 145
    .line 146
    invoke-virtual {v5}, Lmns;->o()V

    .line 147
    .line 148
    .line 149
    :cond_8
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 150
    .line 151
    move-object v9, v7

    .line 152
    check-cast v9, Lmre;

    .line 153
    .line 154
    iget v10, v9, Lmre;->b:I

    .line 155
    .line 156
    or-int/2addr v10, v0

    .line 157
    iput v10, v9, Lmre;->b:I

    .line 158
    .line 159
    iput v6, v9, Lmre;->c:F

    .line 160
    .line 161
    iget v1, v1, Lhsz;->b:F

    .line 162
    .line 163
    iget p1, p1, Lmre;->d:F

    .line 164
    .line 165
    add-float/2addr p1, v8

    .line 166
    mul-float/2addr v1, p1

    .line 167
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-nez p1, :cond_9

    .line 172
    .line 173
    invoke-virtual {v5}, Lmns;->o()V

    .line 174
    .line 175
    .line 176
    :cond_9
    iget-object p1, v5, Lmns;->b:Lmnz;

    .line 177
    .line 178
    check-cast p1, Lmre;

    .line 179
    .line 180
    iget v6, p1, Lmre;->b:I

    .line 181
    .line 182
    or-int/lit8 v6, v6, 0x2

    .line 183
    .line 184
    iput v6, p1, Lmre;->b:I

    .line 185
    .line 186
    iput v1, p1, Lmre;->d:F

    .line 187
    .line 188
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    check-cast p1, Lmre;

    .line 193
    .line 194
    iget v1, p1, Lmre;->c:F

    .line 195
    .line 196
    iget p1, p1, Lmre;->d:F

    .line 197
    .line 198
    iget-object v5, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->b:Lhty;

    .line 199
    .line 200
    iget v6, v5, Lhty;->c:F

    .line 201
    .line 202
    iget v7, v5, Lhty;->d:F

    .line 203
    .line 204
    invoke-static {v1, v6}, Lhtz;->a(FF)I

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    invoke-static {p1, v7}, Lhtz;->a(FF)I

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    iget-object v8, v5, Lhty;->e:Lhtx;

    .line 213
    .line 214
    iget v8, v8, Lhtx;->k:F

    .line 215
    .line 216
    invoke-static {v8, v6}, Lhtz;->a(FF)I

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    iget-object v8, v5, Lhty;->e:Lhtx;

    .line 221
    .line 222
    iget v8, v8, Lhtx;->l:F

    .line 223
    .line 224
    invoke-static {v8, v7}, Lhtz;->a(FF)I

    .line 225
    .line 226
    .line 227
    move-result v7

    .line 228
    iget v8, v5, Lhty;->a:I

    .line 229
    .line 230
    iget v5, v5, Lhty;->b:I

    .line 231
    .line 232
    add-int/2addr v1, v6

    .line 233
    sub-int/2addr p1, v7

    .line 234
    new-instance v5, Lhta;

    .line 235
    .line 236
    invoke-direct {v5, v1, p1}, Lhta;-><init>(II)V

    .line 237
    .line 238
    .line 239
    sget-object p1, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 240
    .line 241
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    const/16 v1, 0x8d

    .line 246
    .line 247
    invoke-interface {p1, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    check-cast p1, Llpe;

    .line 252
    .line 253
    iget v1, v5, Lhta;->a:I

    .line 254
    .line 255
    iget v2, v5, Lhta;->b:I

    .line 256
    .line 257
    const-string v3, "prediction (px): %d %d"

    .line 258
    .line 259
    invoke-interface {p1, v3, v1, v2}, Llpe;->x(Ljava/lang/String;II)V

    .line 260
    .line 261
    .line 262
    move-object v1, v5

    .line 263
    goto :goto_4

    .line 264
    :cond_a
    :goto_1
    sget-object v5, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 265
    .line 266
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    const/16 v6, 0x84

    .line 271
    .line 272
    invoke-interface {v5, v3, v2, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    check-cast v2, Llpe;

    .line 277
    .line 278
    iget-object v3, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->c:Lhtd;

    .line 279
    .line 280
    iget v3, v3, Lhtd;->c:I

    .line 281
    .line 282
    const-string v4, "Face yaw=%.1f is above client threshold=%s, returning null"

    .line 283
    .line 284
    invoke-interface {v2, v4, p1, v3}, Llpe;->w(Ljava/lang/String;FI)V

    .line 285
    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_b
    :goto_2
    sget-object v5, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 289
    .line 290
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    const/16 v6, 0x7d

    .line 295
    .line 296
    invoke-interface {v5, v3, v2, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    check-cast v2, Llpe;

    .line 301
    .line 302
    const-string v3, "Could not estimate gaze: face yaw=%.1f is above threshold=%s"

    .line 303
    .line 304
    const/16 v4, 0x14

    .line 305
    .line 306
    invoke-interface {v2, v3, p1, v4}, Llpe;->w(Ljava/lang/String;FI)V

    .line 307
    .line 308
    .line 309
    goto :goto_4

    .line 310
    :cond_c
    sget-object p1, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 311
    .line 312
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    const/16 v5, 0x92

    .line 317
    .line 318
    invoke-interface {p1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    check-cast p1, Llpe;

    .line 323
    .line 324
    const-string v2, "Could not estimate gaze: ScreenGaze is empty"

    .line 325
    .line 326
    invoke-interface {p1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    goto :goto_4

    .line 330
    :cond_d
    :goto_3
    sget-object p1, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 331
    .line 332
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    const/16 v5, 0x73

    .line 337
    .line 338
    invoke-interface {p1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    check-cast p1, Llpe;

    .line 343
    .line 344
    const-string v2, "Could not estimate gaze: Faces is null or empty"

    .line 345
    .line 346
    invoke-interface {p1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    :goto_4
    iget-object p1, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->c:Lhtd;

    .line 350
    .line 351
    iget-object p0, p0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->b:Lhty;

    .line 352
    .line 353
    if-nez v1, :cond_e

    .line 354
    .line 355
    goto :goto_5

    .line 356
    :cond_e
    iget-object p1, p1, Lhtd;->a:Lhtb;

    .line 357
    .line 358
    iget v2, p1, Lhtb;->a:I

    .line 359
    .line 360
    neg-int v3, v2

    .line 361
    iget v4, v1, Lhta;->a:I

    .line 362
    .line 363
    if-lt v4, v3, :cond_f

    .line 364
    .line 365
    iget v1, v1, Lhta;->b:I

    .line 366
    .line 367
    iget p1, p1, Lhtb;->b:I

    .line 368
    .line 369
    neg-int v3, p1

    .line 370
    if-lt v1, v3, :cond_f

    .line 371
    .line 372
    iget v3, p0, Lhty;->a:I

    .line 373
    .line 374
    add-int/2addr v3, v2

    .line 375
    if-gt v4, v3, :cond_f

    .line 376
    .line 377
    iget p0, p0, Lhty;->b:I

    .line 378
    .line 379
    add-int/2addr p0, p1

    .line 380
    if-gt v1, p0, :cond_f

    .line 381
    .line 382
    return v0

    .line 383
    :cond_f
    :goto_5
    const/4 p0, 0x0

    .line 384
    return p0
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

.method protected final finalize()V
    .locals 5

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->d:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Llpe;

    .line 11
    .line 12
    const-string v1, "finalize"

    .line 13
    .line 14
    const/16 v2, 0xce

    .line 15
    .line 16
    const-string v3, "com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite"

    .line 17
    .line 18
    const-string v4, "GazeEstimatorLite.java"

    .line 19
    .line 20
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Llpe;

    .line 25
    .line 26
    const-string v1, "Cleanup gaze native resource"

    .line 27
    .line 28
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite;->nativeClose()V

    .line 32
    .line 33
    .line 34
    return-void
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
