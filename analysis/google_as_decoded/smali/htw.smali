.class final Lhtw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/renderscript/Allocation$OnBufferAvailableListener;
.implements Lhtt;


# instance fields
.field a:I

.field b:I

.field c:J

.field final d:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final e:Landroid/renderscript/RenderScript;

.field private final f:Landroid/renderscript/ScriptIntrinsicYuvToRGB;

.field private g:Landroid/hardware/camera2/params/Face;

.field private h:Landroid/renderscript/Allocation;

.field private i:Landroid/renderscript/Allocation;

.field private j:J

.field private k:Lbtl;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Landroid/renderscript/RenderScript;->create(Landroid/content/Context;)Landroid/renderscript/RenderScript;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lhtw;->e:Landroid/renderscript/RenderScript;

    .line 9
    .line 10
    invoke-static {p1}, Landroid/renderscript/Element;->U8_4(Landroid/renderscript/RenderScript;)Landroid/renderscript/Element;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p1, v0}, Landroid/renderscript/ScriptIntrinsicYuvToRGB;->create(Landroid/renderscript/RenderScript;Landroid/renderscript/Element;)Landroid/renderscript/ScriptIntrinsicYuvToRGB;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lhtw;->f:Landroid/renderscript/ScriptIntrinsicYuvToRGB;

    .line 19
    .line 20
    const-wide/16 v0, 0x0

    .line 21
    .line 22
    iput-wide v0, p0, Lhtw;->j:J

    .line 23
    .line 24
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lhtw;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    .line 32
    return-void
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
.method public final a()Landroid/view/Surface;
    .locals 0

    .line 1
    iget-object p0, p0, Lhtw;->i:Landroid/renderscript/Allocation;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/renderscript/Allocation;->getSurface()Landroid/view/Surface;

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

.method public final b()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lhtw;->k:Lbtl;

    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lhtw;->c:J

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

.method public final c(Landroid/hardware/camera2/params/Face;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhtw;->g:Landroid/hardware/camera2/params/Face;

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

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lhtw;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lhtw;->k:Lbtl;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lbtl;->b()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final e(Lbtl;Lhtm;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lhtw;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lhtw;->k:Lbtl;

    .line 8
    .line 9
    iget p1, p2, Lhtm;->d:I

    .line 10
    .line 11
    iput p1, p0, Lhtw;->a:I

    .line 12
    .line 13
    iget p1, p2, Lhtm;->e:I

    .line 14
    .line 15
    iput p1, p0, Lhtw;->b:I

    .line 16
    .line 17
    iget-wide p1, p2, Lhtm;->a:J

    .line 18
    .line 19
    iput-wide p1, p0, Lhtw;->c:J

    .line 20
    .line 21
    new-instance p1, Landroid/renderscript/Type$Builder;

    .line 22
    .line 23
    iget-object p2, p0, Lhtw;->e:Landroid/renderscript/RenderScript;

    .line 24
    .line 25
    invoke-static {p2}, Landroid/renderscript/Element;->YUV(Landroid/renderscript/RenderScript;)Landroid/renderscript/Element;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {p1, p2, v0}, Landroid/renderscript/Type$Builder;-><init>(Landroid/renderscript/RenderScript;Landroid/renderscript/Element;)V

    .line 30
    .line 31
    .line 32
    iget p2, p0, Lhtw;->b:I

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/renderscript/Type$Builder;->setX(I)Landroid/renderscript/Type$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget p2, p0, Lhtw;->a:I

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/renderscript/Type$Builder;->setY(I)Landroid/renderscript/Type$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/16 p2, 0x23

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/renderscript/Type$Builder;->setYuvFormat(I)Landroid/renderscript/Type$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/renderscript/Type$Builder;->create()Landroid/renderscript/Type;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object p2, p0, Lhtw;->e:Landroid/renderscript/RenderScript;

    .line 55
    .line 56
    const/16 v0, 0x21

    .line 57
    .line 58
    invoke-static {p2, p1, v0}, Landroid/renderscript/Allocation;->createTyped(Landroid/renderscript/RenderScript;Landroid/renderscript/Type;I)Landroid/renderscript/Allocation;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Lhtw;->i:Landroid/renderscript/Allocation;

    .line 63
    .line 64
    invoke-virtual {p1, p0}, Landroid/renderscript/Allocation;->setOnBufferAvailableListener(Landroid/renderscript/Allocation$OnBufferAvailableListener;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, Landroid/renderscript/Type$Builder;

    .line 68
    .line 69
    iget-object p2, p0, Lhtw;->e:Landroid/renderscript/RenderScript;

    .line 70
    .line 71
    invoke-static {p2}, Landroid/renderscript/Element;->RGBA_8888(Landroid/renderscript/RenderScript;)Landroid/renderscript/Element;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p1, p2, v0}, Landroid/renderscript/Type$Builder;-><init>(Landroid/renderscript/RenderScript;Landroid/renderscript/Element;)V

    .line 76
    .line 77
    .line 78
    iget p2, p0, Lhtw;->b:I

    .line 79
    .line 80
    invoke-virtual {p1, p2}, Landroid/renderscript/Type$Builder;->setX(I)Landroid/renderscript/Type$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iget p2, p0, Lhtw;->a:I

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/renderscript/Type$Builder;->setY(I)Landroid/renderscript/Type$Builder;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Landroid/renderscript/Type$Builder;->create()Landroid/renderscript/Type;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iget-object p2, p0, Lhtw;->e:Landroid/renderscript/RenderScript;

    .line 95
    .line 96
    invoke-static {p2, p1, v1}, Landroid/renderscript/Allocation;->createTyped(Landroid/renderscript/RenderScript;Landroid/renderscript/Type;I)Landroid/renderscript/Allocation;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iput-object p1, p0, Lhtw;->h:Landroid/renderscript/Allocation;

    .line 101
    .line 102
    iget-object p1, p0, Lhtw;->f:Landroid/renderscript/ScriptIntrinsicYuvToRGB;

    .line 103
    .line 104
    iget-object p0, p0, Lhtw;->i:Landroid/renderscript/Allocation;

    .line 105
    .line 106
    invoke-virtual {p1, p0}, Landroid/renderscript/ScriptIntrinsicYuvToRGB;->setInput(Landroid/renderscript/Allocation;)V

    .line 107
    .line 108
    .line 109
    return-void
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

.method public final onBufferAvailable(Landroid/renderscript/Allocation;)V
    .locals 6

    .line 1
    const-string p1, "YUVtoRGB"

    .line 2
    .line 3
    invoke-static {p1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lhtw;->i:Landroid/renderscript/Allocation;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/renderscript/Allocation;->ioReceive()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lhtw;->k:Lbtl;

    .line 12
    .line 13
    if-eqz p1, :cond_3

    .line 14
    .line 15
    iget-object p1, p0, Lhtw;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lj$/time/Instant;->toEpochMilli()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    iget-wide v2, p0, Lhtw;->j:J

    .line 33
    .line 34
    sub-long v2, v0, v2

    .line 35
    .line 36
    iget-wide v4, p0, Lhtw;->c:J

    .line 37
    .line 38
    cmp-long p1, v2, v4

    .line 39
    .line 40
    if-ltz p1, :cond_3

    .line 41
    .line 42
    :try_start_0
    iget p1, p0, Lhtw;->b:I

    .line 43
    .line 44
    iget v2, p0, Lhtw;->a:I

    .line 45
    .line 46
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 47
    .line 48
    invoke-static {p1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object v2, p0, Lhtw;->f:Landroid/renderscript/ScriptIntrinsicYuvToRGB;

    .line 53
    .line 54
    iget-object v3, p0, Lhtw;->h:Landroid/renderscript/Allocation;

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Landroid/renderscript/ScriptIntrinsicYuvToRGB;->forEach(Landroid/renderscript/Allocation;)V

    .line 57
    .line 58
    .line 59
    iget-object v2, p0, Lhtw;->h:Landroid/renderscript/Allocation;

    .line 60
    .line 61
    invoke-virtual {v2, p1}, Landroid/renderscript/Allocation;->copyTo(Landroid/graphics/Bitmap;)V

    .line 62
    .line 63
    .line 64
    iput-wide v0, p0, Lhtw;->j:J

    .line 65
    .line 66
    iget-object v2, p0, Lhtw;->k:Lbtl;

    .line 67
    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    new-instance v2, Lhtg;

    .line 71
    .line 72
    invoke-direct {v2}, Lhtg;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p1, v2, Lhtg;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-virtual {v2, v0, v1}, Lhtg;->b(J)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lhtw;->g:Landroid/hardware/camera2/params/Face;

    .line 81
    .line 82
    if-eqz v0, :cond_1

    .line 83
    .line 84
    new-instance v1, Lgsc;

    .line 85
    .line 86
    invoke-direct {v1, v0}, Lgsc;-><init>(Landroid/hardware/camera2/params/Face;)V

    .line 87
    .line 88
    .line 89
    iput-object v1, v2, Lhtg;->b:Ljava/lang/Object;

    .line 90
    .line 91
    :cond_1
    iget-object p0, p0, Lhtw;->k:Lbtl;

    .line 92
    .line 93
    invoke-virtual {v2}, Lhtg;->a()Lhth;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p0, v0}, Lbtl;->a(Lhth;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    .line 102
    .line 103
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :catchall_0
    move-exception p0

    .line 108
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_3
    :goto_0
    return-void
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
