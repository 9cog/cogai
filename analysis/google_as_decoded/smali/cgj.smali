.class final Lcgj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcfa;


# instance fields
.field public final a:Lcfe;

.field public volatile b:Lcgh;

.field final synthetic c:Lcgk;


# direct methods
.method public constructor <init>(Lcgk;Lcfe;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcgj;->c:Lcgk;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcgj;->a:Lcfe;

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

.method private final f()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcgj;->c:Lcgk;

    .line 2
    .line 3
    iget-object v0, v0, Lcgk;->f:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lcgj;->c:Lcgk;

    .line 7
    .line 8
    iget-object v1, v1, Lcgk;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lj$/util/Optional;

    .line 15
    .line 16
    new-instance v2, Lcgi;

    .line 17
    .line 18
    invoke-direct {v2, p0}, Lcgi;-><init>(Lcgj;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p0, v1}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    monitor-exit v0

    .line 41
    return p0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    throw p0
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
.method final a()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcgj;->c:Lcgk;

    .line 2
    .line 3
    iget-object v0, v0, Lcgk;->e:Ljava/util/Set;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcfa;

    .line 20
    .line 21
    iget-object v2, p0, Lcgj;->b:Lcgh;

    .line 22
    .line 23
    iget-object v2, v2, Lcgh;->d:Lj$/util/Optional;

    .line 24
    .line 25
    iget-object v3, p0, Lcgj;->b:Lcgh;

    .line 26
    .line 27
    iget v3, v3, Lcgh;->c:I

    .line 28
    .line 29
    iget-object v4, p0, Lcgj;->b:Lcgh;

    .line 30
    .line 31
    iget-object v4, v4, Lcgh;->b:Lchv;

    .line 32
    .line 33
    iget-object v5, p0, Lcgj;->b:Lcgh;

    .line 34
    .line 35
    iget v5, v5, Lcgh;->a:I

    .line 36
    .line 37
    invoke-interface {v1, v2, v3, v4, v5}, Lcfa;->b(Lj$/util/Optional;ILchv;I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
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

.method public final b(Lj$/util/Optional;ILchv;I)V
    .locals 8

    .line 1
    sget-object v0, Lcgk;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "AudioSourceManagerImpl.java"

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler"

    .line 12
    .line 13
    const-string v3, "onNewStreamStart"

    .line 14
    .line 15
    const/16 v4, 0xf6

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "ObserverHandler.onNewStreamStart(): Observer handler for source: %s. Package: %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p3, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 29
    .line 30
    .line 31
    if-eqz p3, :cond_4

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    new-instance v0, Lcgh;

    .line 36
    .line 37
    move-object v2, v0

    .line 38
    move v3, p4

    .line 39
    move-object v4, p3

    .line 40
    move v5, p2

    .line 41
    move-object v6, p1

    .line 42
    move-object v7, p0

    .line 43
    invoke-direct/range {v2 .. v7}, Lcgh;-><init>(ILchv;ILj$/util/Optional;Lcgj;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lcgj;->b:Lcgh;

    .line 47
    .line 48
    iget-object p1, p0, Lcgj;->c:Lcgk;

    .line 49
    .line 50
    iget-object p1, p1, Lcgk;->f:Ljava/lang/Object;

    .line 51
    .line 52
    monitor-enter p1

    .line 53
    :try_start_0
    iget-object p2, p0, Lcgj;->c:Lcgk;

    .line 54
    .line 55
    iget-object p2, p2, Lcgk;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, Lj$/util/Optional;

    .line 62
    .line 63
    invoke-virtual {p2}, Lj$/util/Optional;->isPresent()Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_2

    .line 68
    .line 69
    iget-object p2, p0, Lcgj;->c:Lcgk;

    .line 70
    .line 71
    iget-object p2, p2, Lcgk;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    check-cast p2, Lj$/util/Optional;

    .line 78
    .line 79
    invoke-virtual {p2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Lcgh;

    .line 84
    .line 85
    iget-object p2, p2, Lcgh;->b:Lchv;

    .line 86
    .line 87
    iget p4, p3, Lchv;->d:I

    .line 88
    .line 89
    iget v0, p2, Lchv;->d:I

    .line 90
    .line 91
    if-gt p4, v0, :cond_1

    .line 92
    .line 93
    if-eq p3, p2, :cond_0

    .line 94
    .line 95
    iget-object p4, p0, Lcgj;->c:Lcgk;

    .line 96
    .line 97
    invoke-virtual {p4, p3}, Lcgk;->c(Lchv;)Lcfc;

    .line 98
    .line 99
    .line 100
    move-result-object p4

    .line 101
    iget-object v0, p0, Lcgj;->c:Lcgk;

    .line 102
    .line 103
    invoke-virtual {v0, p2}, Lcgk;->c(Lchv;)Lcfc;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eq p4, v0, :cond_1

    .line 108
    .line 109
    :cond_0
    sget-object p0, Lcgk;->a:Llph;

    .line 110
    .line 111
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Llpe;

    .line 116
    .line 117
    const-string p4, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler"

    .line 118
    .line 119
    const-string v0, "onNewStreamStart"

    .line 120
    .line 121
    const-string v1, "AudioSourceManagerImpl.java"

    .line 122
    .line 123
    const/16 v2, 0x10e

    .line 124
    .line 125
    invoke-interface {p0, p4, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Llpe;

    .line 130
    .line 131
    const-string p4, "ObserverHandler.onNewStreamStart(): There is still an active audio source with higher or equal priority: %s in process. Not switching to: %s"

    .line 132
    .line 133
    invoke-interface {p0, p4, p2, p3}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    monitor-exit p1

    .line 137
    return-void

    .line 138
    :cond_1
    sget-object p4, Lcgk;->a:Llph;

    .line 139
    .line 140
    invoke-virtual {p4}, Llns;->f()Lloq;

    .line 141
    .line 142
    .line 143
    move-result-object p4

    .line 144
    check-cast p4, Llpe;

    .line 145
    .line 146
    const-string v0, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler"

    .line 147
    .line 148
    const-string v1, "onNewStreamStart"

    .line 149
    .line 150
    const-string v2, "AudioSourceManagerImpl.java"

    .line 151
    .line 152
    const/16 v3, 0x114

    .line 153
    .line 154
    invoke-interface {p4, v0, v1, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 155
    .line 156
    .line 157
    move-result-object p4

    .line 158
    check-cast p4, Llpe;

    .line 159
    .line 160
    const-string v0, "ObserverHandler.onNewStreamStart(): There is still an active audio source: %s in process but its priority is less than the new one: %s"

    .line 161
    .line 162
    invoke-interface {p4, v0, p2, p3}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_2
    iget-object p2, p0, Lcgj;->c:Lcgk;

    .line 166
    .line 167
    iget-object p3, p0, Lcgj;->b:Lcgh;

    .line 168
    .line 169
    invoke-static {p3}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 170
    .line 171
    .line 172
    move-result-object p3

    .line 173
    invoke-virtual {p2, p3}, Lcgk;->e(Lj$/util/Optional;)V

    .line 174
    .line 175
    .line 176
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 177
    invoke-virtual {p0}, Lcgj;->a()V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :catchall_0
    move-exception p0

    .line 182
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 183
    throw p0

    .line 184
    :cond_3
    new-instance p0, Ljava/lang/NullPointerException;

    .line 185
    .line 186
    const-string p1, "Null packageName"

    .line 187
    .line 188
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p0

    .line 192
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    .line 193
    .line 194
    const-string p1, "Null audioSource"

    .line 195
    .line 196
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw p0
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

.method public final c(Ljava/util/Set;)V
    .locals 5

    .line 1
    sget-object v0, Lcgk;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onStreamOptedOut"

    .line 10
    .line 11
    const/16 v2, 0x14c

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler"

    .line 14
    .line 15
    const-string v4, "AudioSourceManagerImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    iget-object v1, p0, Lcgj;->c:Lcgk;

    .line 24
    .line 25
    const-string v2, "ObserverHandler.onStreamOptedOut(): Observer handler for source: \'%s\'."

    .line 26
    .line 27
    invoke-virtual {v1}, Lcgk;->b()Lchv;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcgj;->c:Lcgk;

    .line 35
    .line 36
    iget-object p0, p0, Lcgk;->e:Ljava/util/Set;

    .line 37
    .line 38
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcfa;

    .line 53
    .line 54
    invoke-interface {v0, p1}, Lcfa;->c(Ljava/util/Set;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    return-void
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

.method public final d()V
    .locals 6

    .line 1
    sget-object v0, Lcgk;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const/16 v1, 0x122

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler"

    .line 12
    .line 13
    const-string v3, "onStreamPause"

    .line 14
    .line 15
    const-string v4, "AudioSourceManagerImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    iget-object v1, p0, Lcgj;->c:Lcgk;

    .line 24
    .line 25
    const-string v5, "ObserverHandler.onStreamPause(): Observer handler for source : \'%s\'."

    .line 26
    .line 27
    invoke-virtual {v1}, Lcgk;->b()Lchv;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, v5, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcgj;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    sget-object v0, Lcgk;->a:Llph;

    .line 41
    .line 42
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Llpe;

    .line 47
    .line 48
    const/16 v1, 0x127

    .line 49
    .line 50
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Llpe;

    .line 55
    .line 56
    iget-object p0, p0, Lcgj;->a:Lcfe;

    .line 57
    .line 58
    const-string v1, "ObserverHandler.onStreamPause(): Handler \'%s\' is not active - skipping the event."

    .line 59
    .line 60
    invoke-interface {v0, v1, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    iget-object v0, p0, Lcgj;->c:Lcgk;

    .line 65
    .line 66
    iget-object v0, v0, Lcgk;->e:Ljava/util/Set;

    .line 67
    .line 68
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lcfa;

    .line 83
    .line 84
    invoke-interface {v1}, Lcfa;->d()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    iget-object p0, p0, Lcgj;->c:Lcgk;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcgk;->d()V

    .line 91
    .line 92
    .line 93
    return-void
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

.method public final e()V
    .locals 6

    .line 1
    sget-object v0, Lcgk;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const/16 v1, 0x138

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler"

    .line 12
    .line 13
    const-string v3, "onStreamStop"

    .line 14
    .line 15
    const-string v4, "AudioSourceManagerImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    iget-object v1, p0, Lcgj;->c:Lcgk;

    .line 24
    .line 25
    const-string v5, "ObserverHandler.onStreamStop(): Observer handler for source: \'%s\'."

    .line 26
    .line 27
    invoke-virtual {v1}, Lcgk;->b()Lchv;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, v5, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcgj;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    sget-object v0, Lcgk;->a:Llph;

    .line 41
    .line 42
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Llpe;

    .line 47
    .line 48
    const/16 v1, 0x13c

    .line 49
    .line 50
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Llpe;

    .line 55
    .line 56
    iget-object p0, p0, Lcgj;->a:Lcfe;

    .line 57
    .line 58
    const-string v1, "ObserverHandler.onStreamStop(): Handler \'%s\' is not active - skipping the event."

    .line 59
    .line 60
    invoke-interface {v0, v1, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    iget-object v0, p0, Lcgj;->c:Lcgk;

    .line 65
    .line 66
    iget-object v0, v0, Lcgk;->e:Ljava/util/Set;

    .line 67
    .line 68
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lcfa;

    .line 83
    .line 84
    invoke-interface {v1}, Lcfa;->e()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    iget-object p0, p0, Lcgj;->c:Lcgk;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcgk;->d()V

    .line 91
    .line 92
    .line 93
    return-void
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
