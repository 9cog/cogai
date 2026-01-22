.class public final Lgeb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lgdy;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Lhdy;

.field private final c:Lhdy;

.field private d:Lcom/google/android/libraries/barhopper/BarhopperV2;

.field private e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflx;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgeb;->a:Llph;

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

.method public constructor <init>(Lhdy;Lhdy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgeb;->b:Lhdy;

    .line 5
    .line 6
    iput-object p2, p0, Lgeb;->c:Lhdy;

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

.method private final d()V
    .locals 5

    .line 1
    iget-object v0, p0, Lgeb;->d:Lcom/google/android/libraries/barhopper/BarhopperV2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lgeb;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Llpe;

    .line 12
    .line 13
    const-string v1, "createBarHopperIfNecessary"

    .line 14
    .line 15
    const/16 v2, 0x51

    .line 16
    .line 17
    const-string v3, "com/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderImpl"

    .line 18
    .line 19
    const-string v4, "BarcodeReaderImpl.java"

    .line 20
    .line 21
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v1, "Loading Barhopper."

    .line 28
    .line 29
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lcom/google/android/libraries/barhopper/BarhopperV2;

    .line 33
    .line 34
    invoke-direct {v0}, Lcom/google/android/libraries/barhopper/BarhopperV2;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lgeb;->d:Lcom/google/android/libraries/barhopper/BarhopperV2;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/google/android/libraries/barhopper/BarhopperV2;->create()V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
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

.method private final e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lgeb;->d:Lcom/google/android/libraries/barhopper/BarhopperV2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/libraries/barhopper/BarhopperV2;->close()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lgeb;->d:Lcom/google/android/libraries/barhopper/BarhopperV2;

    .line 10
    .line 11
    :cond_0
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private final f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lgeb;->c:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lfte;

    .line 8
    .line 9
    iget-boolean v0, v0, Lfte;->a:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lgeb;->c:Lhdy;

    .line 14
    .line 15
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lfte;

    .line 20
    .line 21
    iget-boolean v0, v0, Lfte;->l:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :cond_0
    iget-object p0, p0, Lgeb;->b:Lhdy;

    .line 28
    .line 29
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lgem;

    .line 34
    .line 35
    iget-boolean p0, p0, Lgem;->h:Z

    .line 36
    .line 37
    return p0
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
.method public final declared-synchronized a(Landroid/graphics/Bitmap;Lcom/google/android/libraries/barhopper/RecognitionOptions;)Llgq;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lgeb;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget-object p1, Lgeb;->a:Llph;

    .line 7
    .line 8
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Llpe;

    .line 13
    .line 14
    const-string p2, "BarcodeReaderImpl.java"

    .line 15
    .line 16
    const-string v0, "com/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderImpl"

    .line 17
    .line 18
    const-string v1, "process"

    .line 19
    .line 20
    const/16 v2, 0x2c

    .line 21
    .line 22
    invoke-interface {p1, v0, v1, v2, p2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Llpe;

    .line 27
    .line 28
    const-string p2, "--BarcodeReaderImpl#process: Engine is not initialized."

    .line 29
    .line 30
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget p1, Llgq;->d:I

    .line 34
    .line 35
    sget-object p1, Llmc;->a:Llgq;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-object p1

    .line 39
    :cond_0
    :try_start_1
    invoke-direct {p0}, Lgeb;->d()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lgeb;->d:Lcom/google/android/libraries/barhopper/BarhopperV2;

    .line 43
    .line 44
    invoke-virtual {v0, p1, p2}, Lcom/google/android/libraries/barhopper/BarhopperV2;->recognize(Landroid/graphics/Bitmap;Lcom/google/android/libraries/barhopper/RecognitionOptions;)[Lcom/google/android/libraries/barhopper/Barcode;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {p0}, Lgeb;->f()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    invoke-direct {p0}, Lgeb;->e()V

    .line 55
    .line 56
    .line 57
    :cond_1
    if-nez p1, :cond_2

    .line 58
    .line 59
    sget-object p1, Lgeb;->a:Llph;

    .line 60
    .line 61
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Llpe;

    .line 66
    .line 67
    const-string p2, "BarcodeReaderImpl.java"

    .line 68
    .line 69
    const-string v0, "com/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderImpl"

    .line 70
    .line 71
    const-string v1, "process"

    .line 72
    .line 73
    const/16 v2, 0x39

    .line 74
    .line 75
    invoke-interface {p1, v0, v1, v2, p2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Llpe;

    .line 80
    .line 81
    const-string p2, "--BarcodeReaderImpl#process: Invalid input for barcode reader."

    .line 82
    .line 83
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    sget p1, Llgq;->d:I

    .line 87
    .line 88
    sget-object p1, Llmc;->a:Llgq;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    .line 90
    monitor-exit p0

    .line 91
    return-object p1

    .line 92
    :cond_2
    :try_start_2
    invoke-static {p1}, Lj$/util/DesugarArrays;->stream([Ljava/lang/Object;)Lj$/util/stream/Stream;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    new-instance p2, Lgea;

    .line 97
    .line 98
    invoke-direct {p2}, Lgea;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-interface {p1, p2}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    sget p2, Llgq;->d:I

    .line 106
    .line 107
    sget-object p2, Lled;->a:Lj$/util/stream/Collector;

    .line 108
    .line 109
    invoke-interface {p1, p2}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Llgq;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 114
    .line 115
    monitor-exit p0

    .line 116
    return-object p1

    .line 117
    :catchall_0
    move-exception p1

    .line 118
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 119
    throw p1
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

.method public final declared-synchronized b()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lgeb;->e:Z

    .line 4
    .line 5
    invoke-direct {p0}, Lgeb;->f()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lgeb;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :cond_0
    :try_start_1
    sget-object v0, Lgeb;->a:Llph;

    .line 17
    .line 18
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "BarcodeReaderImpl.java"

    .line 25
    .line 26
    const-string v2, "com/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderImpl"

    .line 27
    .line 28
    const-string v3, "initialize"

    .line 29
    .line 30
    const/16 v4, 0x4a

    .line 31
    .line 32
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Llpe;

    .line 37
    .line 38
    const-string v1, "Skip loading Barhopper in BarcodeReaderImpl#initialize()"

    .line 39
    .line 40
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    throw v0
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

.method public final declared-synchronized c()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lgeb;->e:Z

    .line 4
    .line 5
    invoke-direct {p0}, Lgeb;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    throw v0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
