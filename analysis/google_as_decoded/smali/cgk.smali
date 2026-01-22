.class public final Lcgk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcfb;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lj$/util/Optional;

.field public final c:Llgy;

.field public final d:Lcji;

.field public final e:Ljava/util/Set;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/util/concurrent/atomic/AtomicReference;

.field public i:Z

.field private final j:Lcfc;

.field private final k:Lcjh;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcgk;->a:Llph;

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

.method public constructor <init>(Lcfc;Lj$/util/Optional;Lcji;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lhie;->u()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcgk;->e:Ljava/util/Set;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/Object;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcgk;->f:Ljava/lang/Object;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/Object;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcgk;->g:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    .line 26
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcgk;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-boolean v0, p0, Lcgk;->i:Z

    .line 37
    .line 38
    new-instance v1, Lcgg;

    .line 39
    .line 40
    invoke-direct {v1, p0}, Lcgg;-><init>(Lcgk;)V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, Lcgk;->k:Lcjh;

    .line 44
    .line 45
    iput-object p1, p0, Lcgk;->j:Lcfc;

    .line 46
    .line 47
    new-instance p1, Lcgd;

    .line 48
    .line 49
    invoke-direct {p1, v0}, Lcgd;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, p1}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcgk;->b:Lj$/util/Optional;

    .line 57
    .line 58
    iput-object p3, p0, Lcgk;->d:Lcji;

    .line 59
    .line 60
    invoke-interface {p3, v1}, Lcji;->A(Lcjh;)V

    .line 61
    .line 62
    .line 63
    sget-object p1, Lcfe;->a:Lcfe;

    .line 64
    .line 65
    new-instance p2, Lcgj;

    .line 66
    .line 67
    invoke-direct {p2, p0, p1}, Lcgj;-><init>(Lcgk;Lcfe;)V

    .line 68
    .line 69
    .line 70
    sget-object p3, Lcfe;->b:Lcfe;

    .line 71
    .line 72
    new-instance v0, Lcgj;

    .line 73
    .line 74
    invoke-direct {v0, p0, p3}, Lcgj;-><init>(Lcgk;Lcfe;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p1, p2, p3, v0}, Llgy;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lcgk;->c:Llgy;

    .line 82
    .line 83
    return-void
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


# virtual methods
.method public final a()Lcfd;
    .locals 2

    .line 1
    iget-object p0, p0, Lcgk;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj$/util/Optional;

    .line 8
    .line 9
    new-instance v0, Lcgd;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lcgd;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcfd;

    .line 25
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

.method public final b()Lchv;
    .locals 2

    .line 1
    iget-object p0, p0, Lcgk;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj$/util/Optional;

    .line 8
    .line 9
    new-instance v0, Lcgd;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Lcgd;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lchv;

    .line 25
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

.method public final c(Lchv;)Lcfc;
    .locals 2

    .line 1
    sget-object v0, Lchv;->a:Lchv;

    .line 2
    .line 3
    invoke-virtual {p1}, Lchv;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 17
    .line 18
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "Unrecognized source type: %s"

    .line 23
    .line 24
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    iget-object p0, p0, Lcgk;->b:Lj$/util/Optional;

    .line 33
    .line 34
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcfc;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    :goto_0
    iget-object p0, p0, Lcgk;->j:Lcfc;

    .line 42
    .line 43
    return-object p0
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

.method final d()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcgk;->d:Lcji;

    .line 2
    .line 3
    invoke-interface {v0}, Lcji;->J()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcgk;->b:Lj$/util/Optional;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcgk;->b:Lj$/util/Optional;

    .line 18
    .line 19
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcfc;

    .line 24
    .line 25
    invoke-interface {v0}, Lcfc;->h()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcgk;->c:Llgy;

    .line 32
    .line 33
    sget-object v1, Lcfe;->b:Lcfe;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcgj;

    .line 40
    .line 41
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object v0, p0, Lcgk;->j:Lcfc;

    .line 46
    .line 47
    invoke-interface {v0}, Lcfc;->h()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    iget-object v0, p0, Lcgk;->c:Llgy;

    .line 54
    .line 55
    sget-object v1, Lcfe;->a:Lcfe;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcgj;

    .line 62
    .line 63
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/4 v0, 0x0

    .line 68
    :goto_0
    if-eqz v0, :cond_2

    .line 69
    .line 70
    sget-object v1, Lcgk;->a:Llph;

    .line 71
    .line 72
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Llpe;

    .line 77
    .line 78
    const-string v2, "resetActiveAudioSource"

    .line 79
    .line 80
    const/16 v3, 0xdf

    .line 81
    .line 82
    const-string v4, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl"

    .line 83
    .line 84
    const-string v5, "AudioSourceManagerImpl.java"

    .line 85
    .line 86
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, Llpe;

    .line 91
    .line 92
    iget-object v2, v0, Lcgj;->b:Lcgh;

    .line 93
    .line 94
    iget-object v2, v2, Lcgh;->b:Lchv;

    .line 95
    .line 96
    const-string v3, "AudioSourceManagerImpl.resetActiveAudioSource(): %s stream is available - posting new stream event"

    .line 97
    .line 98
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v1, v0, Lcgj;->b:Lcgh;

    .line 102
    .line 103
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {p0, v1}, Lcgk;->e(Lj$/util/Optional;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, Lcgj;->a()V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_2
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {p0, v0}, Lcgk;->e(Lj$/util/Optional;)V

    .line 119
    .line 120
    .line 121
    return-void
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

.method public final e(Lj$/util/Optional;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcgk;->f:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lcgk;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw p0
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

.method public final f()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcgk;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcgk;->a:Llph;

    .line 5
    .line 6
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Llpe;

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl"

    .line 13
    .line 14
    const-string v3, "destroy"

    .line 15
    .line 16
    const-string v4, "AudioSourceManagerImpl.java"

    .line 17
    .line 18
    const/16 v5, 0x85

    .line 19
    .line 20
    invoke-interface {v1, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Llpe;

    .line 25
    .line 26
    const-string v2, "AudioSourceManagerImpl.destroy(): Active source: %s. Started: %s"

    .line 27
    .line 28
    invoke-virtual {p0}, Lcgk;->b()Lchv;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget-boolean v4, p0, Lcgk;->i:Z

    .line 33
    .line 34
    invoke-interface {v1, v2, v3, v4}, Llpe;->H(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 35
    .line 36
    .line 37
    iget-boolean v1, p0, Lcgk;->i:Z

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-object v1, p0, Lcgk;->j:Lcfc;

    .line 42
    .line 43
    invoke-interface {v1}, Lcfc;->f()V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcgk;->d:Lcji;

    .line 47
    .line 48
    invoke-interface {v1}, Lcji;->J()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_0

    .line 53
    .line 54
    iget-object v1, p0, Lcgk;->b:Lj$/util/Optional;

    .line 55
    .line 56
    new-instance v2, Lcge;

    .line 57
    .line 58
    invoke-direct {v2}, Lcge;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    iget-object v1, p0, Lcgk;->e:Ljava/util/Set;

    .line 65
    .line 66
    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 67
    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    iput-boolean v1, p0, Lcgk;->i:Z

    .line 71
    .line 72
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p0, v0}, Lcgk;->e(Lj$/util/Optional;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :catchall_0
    move-exception p0

    .line 82
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    throw p0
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

.method public final g(Lcfa;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcgk;->e:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcgk;->g:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, Lcgk;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl"

    .line 16
    .line 17
    const-string v3, "maybeStart"

    .line 18
    .line 19
    const-string v4, "AudioSourceManagerImpl.java"

    .line 20
    .line 21
    const/16 v5, 0xa5

    .line 22
    .line 23
    invoke-interface {v1, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Llpe;

    .line 28
    .line 29
    const-string v2, "AudioSourceManagerImpl.start(). Starting source observers. Started: %s. isStreamCurrentlyAvailable: %s"

    .line 30
    .line 31
    iget-boolean v3, p0, Lcgk;->i:Z

    .line 32
    .line 33
    invoke-virtual {p0}, Lcgk;->h()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-interface {v1, v2, v3, v4}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 38
    .line 39
    .line 40
    iget-boolean v1, p0, Lcgk;->i:Z

    .line 41
    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    iget-object p1, p0, Lcgk;->j:Lcfc;

    .line 45
    .line 46
    iget-object v1, p0, Lcgk;->c:Llgy;

    .line 47
    .line 48
    sget-object v2, Lcfe;->a:Lcfe;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lcgj;

    .line 55
    .line 56
    invoke-static {v1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, v1}, Lcfc;->g(Lcfa;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcgk;->d:Lcji;

    .line 63
    .line 64
    invoke-interface {p1}, Lcji;->J()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const/4 v1, 0x1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    iget-object p1, p0, Lcgk;->b:Lj$/util/Optional;

    .line 72
    .line 73
    new-instance v2, Lcgf;

    .line 74
    .line 75
    invoke-direct {v2, p0, v1}, Lcgf;-><init>(Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 79
    .line 80
    .line 81
    :cond_0
    iput-boolean v1, p0, Lcgk;->i:Z

    .line 82
    .line 83
    monitor-exit v0

    .line 84
    return-void

    .line 85
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 86
    iget-object v1, p0, Lcgk;->f:Ljava/lang/Object;

    .line 87
    .line 88
    monitor-enter v1

    .line 89
    :try_start_1
    invoke-virtual {p0}, Lcgk;->h()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-nez v0, :cond_2

    .line 94
    .line 95
    monitor-exit v1

    .line 96
    return-void

    .line 97
    :cond_2
    iget-object p0, p0, Lcgk;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    check-cast p0, Lj$/util/Optional;

    .line 104
    .line 105
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    check-cast p0, Lcgh;

    .line 110
    .line 111
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    iget-object v0, p0, Lcgh;->d:Lj$/util/Optional;

    .line 113
    .line 114
    iget v1, p0, Lcgh;->c:I

    .line 115
    .line 116
    iget-object v2, p0, Lcgh;->b:Lchv;

    .line 117
    .line 118
    iget p0, p0, Lcgh;->a:I

    .line 119
    .line 120
    invoke-interface {p1, v0, v1, v2, p0}, Lcfa;->b(Lj$/util/Optional;ILchv;I)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :catchall_0
    move-exception p0

    .line 125
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 126
    throw p0

    .line 127
    :catchall_1
    move-exception p0

    .line 128
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 129
    throw p0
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

.method public final h()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcgk;->b()Lchv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcgk;->c(Lchv;)Lcfc;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Lcfc;->h()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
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
