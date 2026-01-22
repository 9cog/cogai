.class public final Lnli;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnrs;
.implements Lnmd;


# static fields
.field public static final a:Ljava/util/logging/Logger;


# instance fields
.field public final b:Lnme;

.field private final c:Lnud;

.field private final d:Lnud;

.field private final e:Llgq;

.field private final f:Lnko;

.field private final g:Lnkv;

.field private h:Lnxe;

.field private i:Ljava/util/concurrent/ScheduledExecutorService;

.field private j:Ljava/util/concurrent/Executor;

.field private k:Z

.field private final l:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lnli;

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
    sput-object v0, Lnli;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Lnlg;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lnlg;->b:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    check-cast v0, Lnko;

    .line 10
    .line 11
    iput-object v0, p0, Lnli;->f:Lnko;

    .line 12
    .line 13
    iget-object v0, p1, Lnlg;->c:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lnli;->d:Lnud;

    .line 19
    .line 20
    iget-object v0, p1, Lnlg;->d:Ljava/lang/Object;

    .line 21
    .line 22
    iput-object v0, p0, Lnli;->c:Lnud;

    .line 23
    .line 24
    iget-object v0, p1, Lnlg;->a:Ljava/util/List;

    .line 25
    .line 26
    const-string v1, "streamTracerFactories"

    .line 27
    .line 28
    invoke-static {v0, v1}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lnli;->e:Llgq;

    .line 36
    .line 37
    iget-object v0, p1, Lnlg;->e:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-static {v0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    new-instance v1, Lpac;

    .line 43
    .line 44
    invoke-direct {v1, v0}, Lpac;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lnli;->l:Lpac;

    .line 48
    .line 49
    iget-object p1, p1, Lnlg;->f:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Lnkv;

    .line 52
    .line 53
    iput-object p1, p0, Lnli;->g:Lnkv;

    .line 54
    .line 55
    new-instance p1, Lnme;

    .line 56
    .line 57
    invoke-direct {p1, p0}, Lnme;-><init>(Lnmd;)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lnli;->b:Lnme;

    .line 61
    .line 62
    return-void
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method


# virtual methods
.method public final declared-synchronized a(ILandroid/os/Parcel;)Z
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v1, :cond_1

    .line 5
    .line 6
    :try_start_0
    iget-boolean p1, p0, Lnli;->k:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    sget-object p1, Lnlh;->a:Lnlh;

    .line 11
    .line 12
    invoke-virtual {p1, v1, p2}, Lnlh;->a(ILandroid/os/Parcel;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return v0

    .line 17
    :cond_0
    :try_start_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-lez p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    sget-object v0, Lnfs;->a:Lnfs;

    .line 34
    .line 35
    new-instance v0, Lnfq;

    .line 36
    .line 37
    sget-object v2, Lnfs;->a:Lnfs;

    .line 38
    .line 39
    invoke-direct {v0, v2}, Lnfq;-><init>(Lnfs;)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lnli;->f:Lnko;

    .line 43
    .line 44
    sget-object v3, Lnhe;->b:Lnfr;

    .line 45
    .line 46
    invoke-virtual {v0, v3, v2}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lnhe;->a:Lnfr;

    .line 50
    .line 51
    new-instance v3, Lnlw;

    .line 52
    .line 53
    invoke-direct {v3, p2}, Lnlw;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v2, v3}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sget-object v2, Lnlp;->f:Lnfr;

    .line 60
    .line 61
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v0, v2, v3}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object v2, p0, Lnli;->f:Lnko;

    .line 69
    .line 70
    sget-object v3, Lnlp;->g:Lnfr;

    .line 71
    .line 72
    invoke-virtual {v2}, Lnko;->d()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v0, v3, v2}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v2, p0, Lnli;->g:Lnkv;

    .line 80
    .line 81
    sget-object v3, Lnlp;->h:Lnfr;

    .line 82
    .line 83
    invoke-virtual {v0, v3, v2}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lnli;->l:Lpac;

    .line 87
    .line 88
    iget-object v3, p0, Lnli;->j:Ljava/util/concurrent/Executor;

    .line 89
    .line 90
    const-string v4, "Not started?"

    .line 91
    .line 92
    invoke-static {v3, v4}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    sget-object v4, Lnlt;->a:Lnfr;

    .line 96
    .line 97
    new-instance v5, Lnls;

    .line 98
    .line 99
    invoke-direct {v5, p2, v2, v3}, Lnls;-><init>(ILpac;Ljava/util/concurrent/Executor;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v4, v5}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    sget-object p2, Lnra;->a:Lnfr;

    .line 106
    .line 107
    sget-object v2, Lnjt;->c:Lnjt;

    .line 108
    .line 109
    invoke-virtual {v0, p2, v2}, Lnfq;->b(Lnfr;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    iget-object p2, p0, Lnli;->c:Lnud;

    .line 113
    .line 114
    new-instance v2, Lnlo;

    .line 115
    .line 116
    invoke-virtual {v0}, Lnfq;->a()Lnfs;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget-object v3, p0, Lnli;->e:Llgq;

    .line 121
    .line 122
    sget-object v4, Lnmm;->a:Ljava/util/logging/Logger;

    .line 123
    .line 124
    invoke-direct {v2, p2, v0, v3, p1}, Lnlo;-><init>(Lnud;Lnfs;Ljava/util/List;Landroid/os/IBinder;)V

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lnli;->h:Lnxe;

    .line 128
    .line 129
    monitor-enter p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 130
    :try_start_2
    move-object p2, p1

    .line 131
    check-cast p2, Lnlb;

    .line 132
    .line 133
    iget-boolean p2, p2, Lnlb;->b:Z

    .line 134
    .line 135
    xor-int/2addr p2, v1

    .line 136
    const-string v0, "Illegal transportCreated() after serverShutdown()"

    .line 137
    .line 138
    invoke-static {p2, v0}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    move-object p2, p1

    .line 142
    check-cast p2, Lnlb;

    .line 143
    .line 144
    iget p2, p2, Lnlb;->c:I

    .line 145
    .line 146
    add-int/2addr p2, v1

    .line 147
    move-object v0, p1

    .line 148
    check-cast v0, Lnlb;

    .line 149
    .line 150
    iput p2, v0, Lnlb;->c:I

    .line 151
    .line 152
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 153
    :try_start_3
    move-object p2, p1

    .line 154
    check-cast p2, Lnlb;

    .line 155
    .line 156
    iget-object p2, p2, Lnlb;->a:Lnxe;

    .line 157
    .line 158
    invoke-interface {p2, v2}, Lnxe;->a(Lnxh;)Lnxi;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    new-instance v0, Lnla;

    .line 163
    .line 164
    check-cast p1, Lnlb;

    .line 165
    .line 166
    invoke-direct {v0, p1, p2}, Lnla;-><init>(Lnlb;Lnxi;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2, v0}, Lnlo;->e(Lnxi;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 170
    .line 171
    .line 172
    monitor-exit p0

    .line 173
    return v1

    .line 174
    :catchall_0
    move-exception p2

    .line 175
    :try_start_4
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 176
    :try_start_5
    throw p2

    .line 177
    :catchall_1
    move-exception p1

    .line 178
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 179
    throw p1

    .line 180
    :cond_1
    monitor-exit p0

    .line 181
    return v0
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

.method public final b()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lnli;->f:Lnko;

    .line 2
    .line 3
    invoke-static {p0}, Llgq;->m(Ljava/lang/Object;)Llgq;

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

.method public final declared-synchronized c()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lnli;->d:Lnud;

    .line 3
    .line 4
    iget-object v1, p0, Lnli;->j:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    invoke-interface {v0, v1}, Lnud;->b(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lnli;->j:Ljava/util/concurrent/Executor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw v0
    .line 17
    .line 18
.end method

.method public final declared-synchronized d()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lnli;->k:Z

    .line 3
    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lnli;->k:Z

    .line 8
    .line 9
    iget-object v1, p0, Lnli;->b:Lnme;

    .line 10
    .line 11
    sget-object v2, Lnlh;->a:Lnlh;

    .line 12
    .line 13
    iput-object v2, v1, Lnme;->a:Lnmd;

    .line 14
    .line 15
    iget-object v1, p0, Lnli;->h:Lnxe;

    .line 16
    .line 17
    move-object v2, v1

    .line 18
    check-cast v2, Lnlb;

    .line 19
    .line 20
    iget-object v2, v2, Lnlb;->a:Lnxe;

    .line 21
    .line 22
    invoke-interface {v2}, Lnxe;->c()V

    .line 23
    .line 24
    .line 25
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    :try_start_1
    move-object v2, v1

    .line 27
    check-cast v2, Lnlb;

    .line 28
    .line 29
    iput-boolean v0, v2, Lnlb;->b:Z

    .line 30
    .line 31
    move-object v0, v1

    .line 32
    check-cast v0, Lnlb;

    .line 33
    .line 34
    invoke-virtual {v0}, Lnlb;->b()Ljava/lang/Runnable;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    :try_start_2
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Lnli;->c:Lnud;

    .line 45
    .line 46
    iget-object v1, p0, Lnli;->i:Ljava/util/concurrent/ScheduledExecutorService;

    .line 47
    .line 48
    invoke-interface {v0, v1}, Lnud;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    iput-object v0, p0, Lnli;->i:Ljava/util/concurrent/ScheduledExecutorService;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 53
    .line 54
    monitor-exit p0

    .line 55
    return-void

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 58
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 59
    :cond_1
    monitor-exit p0

    .line 60
    return-void

    .line 61
    :catchall_1
    move-exception v0

    .line 62
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 63
    throw v0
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
.end method

.method public final declared-synchronized e(Lnxe;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lnlb;

    .line 3
    .line 4
    new-instance v1, Lnlf;

    .line 5
    .line 6
    invoke-direct {v1, p0}, Lnlf;-><init>(Lnli;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, Lnlb;-><init>(Lnxe;Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lnli;->h:Lnxe;

    .line 13
    .line 14
    iget-object p1, p0, Lnli;->c:Lnud;

    .line 15
    .line 16
    invoke-interface {p1}, Lnud;->a()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 21
    .line 22
    iput-object p1, p0, Lnli;->i:Ljava/util/concurrent/ScheduledExecutorService;

    .line 23
    .line 24
    iget-object p1, p0, Lnli;->d:Lnud;

    .line 25
    .line 26
    invoke-interface {p1}, Lnud;->a()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lnli;->j:Ljava/util/concurrent/Executor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw p1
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

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lnli;->f:Lnko;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v1, "BinderServer["

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p0, "]"

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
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
