.class public final Lixs;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llob;


# instance fields
.field public final b:Lixj;

.field public c:Lixt;

.field public d:Lj$/util/Optional;

.field private e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lixs;->a:Llob;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(Lmaq;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lixs;->d:Lj$/util/Optional;

    .line 9
    .line 10
    new-instance v0, Lixj;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lixj;-><init>(Lmaq;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lixs;->b:Lixj;

    .line 16
    .line 17
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method private final g()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lixs;->d()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p0, Lixq;

    .line 9
    .line 10
    const-string v0, "UplinkAudioPlaybackManager isn\'t running"

    .line 11
    .line 12
    invoke-direct {p0, v0}, Lixq;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
    .line 16
    .line 17
    .line 18
.end method

.method private final declared-synchronized h()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lixs;->d:Lj$/util/Optional;

    .line 3
    .line 4
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return v0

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


# virtual methods
.method public final declared-synchronized a([B)Lman;
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lixs;->e([B)Lman;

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
.end method

.method public final declared-synchronized b(Lmaq;)Lman;
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lixs;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object p1, Lixs;->a:Llob;

    .line 9
    .line 10
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Llnz;

    .line 15
    .line 16
    const-string v0, "UplinkAudioPlaybackManagerImpl.java"

    .line 17
    .line 18
    const-string v1, "com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl"

    .line 19
    .line 20
    const-string v2, "shutdown"

    .line 21
    .line 22
    const/16 v3, 0x45

    .line 23
    .line 24
    invoke-interface {p1, v1, v2, v3, v0}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Llnz;

    .line 29
    .line 30
    const-string v0, "Shutdown called but UplinkAudioPlaybackManagerImpl is already shutting down"

    .line 31
    .line 32
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lixs;->d:Lj$/util/Optional;

    .line 36
    .line 37
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    monitor-exit p0

    .line 42
    return-object p1

    .line 43
    :cond_0
    :try_start_1
    iget-boolean v0, p0, Lixs;->e:Z

    .line 44
    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    sget-object p1, Lixs;->a:Llob;

    .line 48
    .line 49
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Llnz;

    .line 54
    .line 55
    const-string v0, "UplinkAudioPlaybackManagerImpl.java"

    .line 56
    .line 57
    const-string v1, "com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl"

    .line 58
    .line 59
    const-string v2, "shutdown"

    .line 60
    .line 61
    const/16 v3, 0x4b

    .line 62
    .line 63
    invoke-interface {p1, v1, v2, v3, v0}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Llnz;

    .line 68
    .line 69
    const-string v0, "Shutdown called but UplinkAudioPlaybackManagerImpl isn\'t running"

    .line 70
    .line 71
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    invoke-static {p1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 76
    .line 77
    .line 78
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    monitor-exit p0

    .line 80
    return-object p1

    .line 81
    :cond_1
    const/4 v0, 0x0

    .line 82
    :try_start_2
    iput-boolean v0, p0, Lixs;->e:Z

    .line 83
    .line 84
    sget-object v0, Lixs;->a:Llob;

    .line 85
    .line 86
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Llnz;

    .line 91
    .line 92
    const-string v1, "UplinkAudioPlaybackManagerImpl.java"

    .line 93
    .line 94
    const-string v2, "com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl"

    .line 95
    .line 96
    const-string v3, "shutdown"

    .line 97
    .line 98
    const/16 v4, 0x4f

    .line 99
    .line 100
    invoke-interface {v0, v2, v3, v4, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Llnz;

    .line 105
    .line 106
    const-string v1, "shutdown(): Shutting down uplink audio playback manager"

    .line 107
    .line 108
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Lixr;

    .line 112
    .line 113
    invoke-direct {v0, p0}, Lixr;-><init>(Lixs;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p1, v0}, Lmaq;->b(Ljava/util/concurrent/Callable;)Lman;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    iput-object p1, p0, Lixs;->d:Lj$/util/Optional;

    .line 125
    .line 126
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 130
    monitor-exit p0

    .line 131
    return-object p1

    .line 132
    :catchall_0
    move-exception p1

    .line 133
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 134
    throw p1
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

.method public final declared-synchronized c(Lixb;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lixs;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-boolean v0, p0, Lixs;->e:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object p1, Lixs;->a:Llob;

    .line 13
    .line 14
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Llnz;

    .line 19
    .line 20
    const-string v0, "UplinkAudioPlaybackManagerImpl.java"

    .line 21
    .line 22
    const-string v1, "com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl"

    .line 23
    .line 24
    const-string v2, "start"

    .line 25
    .line 26
    const/16 v3, 0x32

    .line 27
    .line 28
    invoke-interface {p1, v1, v2, v3, v0}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Llnz;

    .line 33
    .line 34
    const-string v0, "start() called but UplinkAudioPlaybackManagerImpl is already running"

    .line 35
    .line 36
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :cond_0
    const/4 v0, 0x1

    .line 42
    :try_start_1
    iput-boolean v0, p0, Lixs;->e:Z

    .line 43
    .line 44
    new-instance v0, Lixm;

    .line 45
    .line 46
    invoke-direct {v0, p1}, Lixm;-><init>(Lixb;)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lixs;->c:Lixt;

    .line 50
    .line 51
    sget-object p1, Lixs;->a:Llob;

    .line 52
    .line 53
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Llnz;

    .line 58
    .line 59
    const-string v0, "UplinkAudioPlaybackManagerImpl.java"

    .line 60
    .line 61
    const-string v1, "com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl"

    .line 62
    .line 63
    const-string v2, "start"

    .line 64
    .line 65
    const/16 v3, 0x39

    .line 66
    .line 67
    invoke-interface {p1, v1, v2, v3, v0}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Llnz;

    .line 72
    .line 73
    const-string v0, "start(): starting uplink audio playback manager"

    .line 74
    .line 75
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    .line 78
    monitor-exit p0

    .line 79
    return-void

    .line 80
    :cond_1
    :try_start_2
    new-instance p1, Lixq;

    .line 81
    .line 82
    const-string v0, "start() called but UplinkAudioPlaybackManagerImpl is currently shutting down"

    .line 83
    .line 84
    invoke-direct {p1, v0}, Lixq;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    throw p1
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

.method public final declared-synchronized d()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lixs;->e:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lixs;->h()Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    throw v0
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
.end method

.method public final declared-synchronized e([B)Lman;
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lixs;->g()V

    .line 3
    .line 4
    .line 5
    sget-object v0, Lixs;->a:Llob;

    .line 6
    .line 7
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Llnz;

    .line 12
    .line 13
    const-string v1, "UplinkAudioPlaybackManagerImpl.java"

    .line 14
    .line 15
    const-string v2, "com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl"

    .line 16
    .line 17
    const-string v3, "playAudioMessage"

    .line 18
    .line 19
    const/16 v4, 0x8d

    .line 20
    .line 21
    invoke-interface {v0, v2, v3, v4, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llnz;

    .line 26
    .line 27
    const-string v1, "playAudioMessage(): Queueing audio message for uplink playback"

    .line 28
    .line 29
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Lixs;->c:Lixt;

    .line 33
    .line 34
    new-instance v0, Lixp;

    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, -0x1

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v6, 0x0

    .line 40
    move-object v2, v0

    .line 41
    move-object v5, p1

    .line 42
    invoke-direct/range {v2 .. v8}, Lixp;-><init>(Lixt;Ljava/io/File;[BLnzn;Lixj;I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lixs;->b:Lixj;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lixj;->d(Ljava/util/concurrent/Callable;)Lman;

    .line 48
    .line 49
    .line 50
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    monitor-exit p0

    .line 52
    return-object p1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw p1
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

.method public final declared-synchronized f(Ljava/io/File;Lnzn;Lixj;)Lman;
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lixs;->g()V

    .line 3
    .line 4
    .line 5
    sget-object v0, Lixs;->a:Llob;

    .line 6
    .line 7
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Llnz;

    .line 12
    .line 13
    const-string v1, "UplinkAudioPlaybackManagerImpl.java"

    .line 14
    .line 15
    const-string v2, "com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl"

    .line 16
    .line 17
    const-string v3, "playAudioMessage"

    .line 18
    .line 19
    const/16 v4, 0x7c

    .line 20
    .line 21
    invoke-interface {v0, v2, v3, v4, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llnz;

    .line 26
    .line 27
    const-string v1, "playAudioMessage(): Queueing audio message for uplink playback"

    .line 28
    .line 29
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Lixs;->c:Lixt;

    .line 33
    .line 34
    new-instance v0, Lixp;

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v8, 0x5

    .line 38
    move-object v2, v0

    .line 39
    move-object v4, p1

    .line 40
    move-object v6, p2

    .line 41
    move-object v7, p3

    .line 42
    invoke-direct/range {v2 .. v8}, Lixp;-><init>(Lixt;Ljava/io/File;[BLnzn;Lixj;I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lixs;->b:Lixj;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lixj;->d(Ljava/util/concurrent/Callable;)Lman;

    .line 48
    .line 49
    .line 50
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    monitor-exit p0

    .line 52
    return-object p1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw p1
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
