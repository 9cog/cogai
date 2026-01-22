.class public final Loum;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public final a:Lotm;

.field public final b:Lotp;

.field public final c:Lour;

.field public final d:Lotd;

.field public final e:Loul;

.field public final f:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public g:Loui;

.field public h:Loup;

.field public i:Z

.field public j:Z

.field public k:Z

.field public volatile l:Z

.field public volatile m:Loup;

.field public n:Loyz;

.field public volatile o:Loyz;

.field private p:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lotm;Lotp;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loum;->a:Lotm;

    .line 5
    .line 6
    iput-object p2, p0, Loum;->b:Lotp;

    .line 7
    .line 8
    iget-object p2, p1, Lotm;->A:Lftc;

    .line 9
    .line 10
    iget-object p2, p2, Lftc;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p2, Lour;

    .line 13
    .line 14
    iput-object p2, p0, Loum;->c:Lour;

    .line 15
    .line 16
    iget-object p1, p1, Lotm;->y:Lpac;

    .line 17
    .line 18
    iget-object p1, p1, Lpac;->a:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object p2, Loty;->a:[B

    .line 21
    .line 22
    check-cast p1, Lotd;

    .line 23
    .line 24
    iput-object p1, p0, Loum;->d:Lotd;

    .line 25
    .line 26
    new-instance p1, Loul;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Loul;-><init>(Loum;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 v0, 0x0

    .line 32
    .line 33
    sget-object p2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 34
    .line 35
    invoke-virtual {p1, v0, v1, p2}, Lozk;->n(JLjava/util/concurrent/TimeUnit;)Lozk;

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Loum;->e:Loul;

    .line 39
    .line 40
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Loum;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    iput-boolean p1, p0, Loum;->k:Z

    .line 49
    .line 50
    return-void
.end method

.method private final j(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    .line 1
    sget-object v0, Loty;->a:[B

    .line 2
    .line 3
    iget-object v0, p0, Loum;->h:Loup;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Loum;->c()Ljava/net/Socket;

    .line 9
    .line 10
    .line 11
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    monitor-exit v0

    .line 13
    iget-object v0, p0, Loum;->h:Loup;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    invoke-static {v1}, Loty;->r(Ljava/net/Socket;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "Check failed."

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    monitor-exit v0

    .line 36
    throw p0

    .line 37
    :cond_2
    :goto_0
    iget-object p0, p0, Loum;->e:Loul;

    .line 38
    .line 39
    invoke-virtual {p0}, Loyh;->f()Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_3

    .line 44
    .line 45
    move-object p0, p1

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    new-instance p0, Ljava/io/InterruptedIOException;

    .line 48
    .line 49
    const-string v0, "timeout"

    .line 50
    .line 51
    invoke-direct {p0, v0}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ljava/io/InterruptedIOException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 57
    .line 58
    .line 59
    :cond_4
    :goto_1
    if-eqz p1, :cond_5

    .line 60
    .line 61
    invoke-static {p0}, Logo;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const-string p1, "ioe"

    .line 65
    .line 66
    invoke-static {p0, p1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_5
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Loum;->k:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput-boolean v1, p0, Loum;->k:Z

    .line 8
    .line 9
    iget-boolean v0, p0, Loum;->i:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Loum;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    :cond_0
    monitor-exit p0

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-direct {p0, p1}, Loum;->j(Ljava/io/IOException;)Ljava/io/IOException;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    return-object p1

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    monitor-exit p0

    .line 29
    throw p1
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

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Loum;->b:Lotp;

    .line 2
    .line 3
    iget-object p0, p0, Lotp;->a:Lotj;

    .line 4
    .line 5
    invoke-virtual {p0}, Lotj;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public final c()Ljava/net/Socket;
    .locals 6

    .line 1
    iget-object v0, p0, Loum;->h:Loup;

    .line 2
    .line 3
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Loty;->a:[B

    .line 7
    .line 8
    iget-object v1, v0, Loup;->l:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    const/4 v5, -0x1

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Ljava/lang/ref/Reference;

    .line 27
    .line 28
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-static {v4, p0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move v3, v5

    .line 43
    :goto_1
    if-eq v3, v5, :cond_5

    .line 44
    .line 45
    invoke-interface {v1, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    iput-object v2, p0, Loum;->h:Loup;

    .line 50
    .line 51
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    iput-wide v3, v0, Loup;->m:J

    .line 62
    .line 63
    iget-object p0, p0, Loum;->c:Lour;

    .line 64
    .line 65
    const-string v1, "connection"

    .line 66
    .line 67
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-boolean v1, v0, Loup;->i:Z

    .line 71
    .line 72
    if-nez v1, :cond_2

    .line 73
    .line 74
    iget-object v0, p0, Lour;->b:Louc;

    .line 75
    .line 76
    iget-object p0, p0, Lour;->c:Louq;

    .line 77
    .line 78
    invoke-virtual {v0, p0}, Louc;->e(Loua;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    invoke-virtual {v0}, Loup;->l()V

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, Lour;->d:Lj$/util/concurrent/ConcurrentLinkedQueue;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentLinkedQueue;->remove(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lour;->d:Lj$/util/concurrent/ConcurrentLinkedQueue;

    .line 91
    .line 92
    invoke-virtual {v1}, Lj$/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_3

    .line 97
    .line 98
    iget-object p0, p0, Lour;->b:Louc;

    .line 99
    .line 100
    invoke-virtual {p0}, Louc;->a()V

    .line 101
    .line 102
    .line 103
    :cond_3
    invoke-virtual {v0}, Loup;->a()Ljava/net/Socket;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :cond_4
    :goto_2
    return-object v2

    .line 109
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 110
    .line 111
    const-string v0, "Check failed."

    .line 112
    .line 113
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p0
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

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Loum;

    .line 2
    .line 3
    iget-object v1, p0, Loum;->a:Lotm;

    .line 4
    .line 5
    iget-object p0, p0, Loum;->b:Lotp;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Loum;-><init>(Lotm;Lotp;)V

    .line 8
    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d()Lots;
    .locals 10

    .line 1
    new-instance v2, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Loum;->a:Lotm;

    .line 7
    .line 8
    iget-object v0, v0, Lotm;->d:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {v2, v0}, Lobr;->aA(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lovd;

    .line 14
    .line 15
    iget-object v1, p0, Loum;->a:Lotm;

    .line 16
    .line 17
    invoke-direct {v0, v1}, Lovd;-><init>(Lotm;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    new-instance v0, Louv;

    .line 24
    .line 25
    iget-object v1, p0, Loum;->a:Lotm;

    .line 26
    .line 27
    iget-object v1, v1, Lotm;->i:Losz;

    .line 28
    .line 29
    invoke-direct {v0, v1}, Louv;-><init>(Losz;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    new-instance v0, Lotz;

    .line 36
    .line 37
    invoke-direct {v0}, Lotz;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    sget-object v0, Louf;->a:Louf;

    .line 44
    .line 45
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Loum;->a:Lotm;

    .line 49
    .line 50
    iget-object v0, v0, Lotm;->e:Ljava/util/List;

    .line 51
    .line 52
    invoke-static {v2, v0}, Lobr;->aA(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 53
    .line 54
    .line 55
    new-instance v0, Louw;

    .line 56
    .line 57
    invoke-direct {v0}, Louw;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    iget-object v5, p0, Loum;->b:Lotp;

    .line 64
    .line 65
    iget-object v0, p0, Loum;->a:Lotm;

    .line 66
    .line 67
    iget v6, v0, Lotm;->v:I

    .line 68
    .line 69
    iget v7, v0, Lotm;->w:I

    .line 70
    .line 71
    new-instance v9, Lovb;

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    iget v8, v0, Lotm;->x:I

    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    move-object v0, v9

    .line 78
    move-object v1, p0

    .line 79
    invoke-direct/range {v0 .. v8}, Lovb;-><init>(Loum;Ljava/util/List;ILoyz;Lotp;III)V

    .line 80
    .line 81
    .line 82
    const/4 v0, 0x0

    .line 83
    :try_start_0
    iget-object v1, p0, Loum;->b:Lotp;

    .line 84
    .line 85
    invoke-virtual {v9, v1}, Lovb;->a(Lotp;)Lots;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-boolean v2, p0, Loum;->l:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    if-nez v2, :cond_0

    .line 92
    .line 93
    invoke-virtual {p0, v0}, Loum;->a(Ljava/io/IOException;)Ljava/io/IOException;

    .line 94
    .line 95
    .line 96
    return-object v1

    .line 97
    :cond_0
    :try_start_1
    invoke-static {v1}, Loty;->q(Ljava/io/Closeable;)V

    .line 98
    .line 99
    .line 100
    new-instance v1, Ljava/io/IOException;

    .line 101
    .line 102
    const-string v2, "Canceled"

    .line 103
    .line 104
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    :catchall_0
    move-exception v1

    .line 109
    const/4 v2, 0x0

    .line 110
    goto :goto_0

    .line 111
    :catch_0
    move-exception v1

    .line 112
    :try_start_2
    invoke-virtual {p0, v1}, Loum;->a(Ljava/io/IOException;)Ljava/io/IOException;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const-string v2, "null cannot be cast to non-null type kotlin.Throwable"

    .line 117
    .line 118
    invoke-static {v1, v2}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 122
    :catchall_1
    move-exception v1

    .line 123
    const/4 v2, 0x1

    .line 124
    :goto_0
    if-nez v2, :cond_1

    .line 125
    .line 126
    invoke-virtual {p0, v0}, Loum;->a(Ljava/io/IOException;)Ljava/io/IOException;

    .line 127
    .line 128
    .line 129
    :cond_1
    throw v1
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

.method public final e(Loup;)V
    .locals 2

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Loty;->a:[B

    .line 7
    .line 8
    iget-object v0, p0, Loum;->h:Loup;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iput-object p1, p0, Loum;->h:Loup;

    .line 13
    .line 14
    iget-object p1, p1, Loup;->l:Ljava/util/List;

    .line 15
    .line 16
    new-instance v0, Louk;

    .line 17
    .line 18
    iget-object v1, p0, Loum;->p:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-direct {v0, p0, v1}, Louk;-><init>(Loum;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "Check failed."

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0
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

.method public final f()V
    .locals 1

    .line 1
    sget-object v0, Loxc;->b:Loxc;

    .line 2
    .line 3
    invoke-virtual {v0}, Loxc;->h()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Loum;->p:Ljava/lang/Object;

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

.method public final g()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Loum;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Loum;->l:Z

    .line 8
    .line 9
    iget-object v0, p0, Loum;->o:Loyz;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, v0, Loyz;->g:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-interface {v0}, Louz;->f()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object p0, p0, Loum;->m:Loup;

    .line 19
    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Loup;->b()V

    .line 23
    .line 24
    .line 25
    :cond_2
    :goto_0
    return-void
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

.method public final h(Z)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Loum;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Loum;->o:Loyz;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v1, p1, Loyz;->g:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-interface {v1}, Louz;->f()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p1, Loyz;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Loum;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v1, p1, v2, v2, v0}, Loum;->i(Loyz;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 25
    .line 26
    .line 27
    :cond_0
    iput-object v0, p0, Loum;->n:Loyz;

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    :try_start_1
    const-string p1, "released"

    .line 31
    .line 32
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    monitor-exit p0

    .line 40
    throw p1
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

.method public final i(Loyz;ZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 2

    .line 1
    iget-object v0, p0, Loum;->o:Loyz;

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_5

    .line 10
    :cond_0
    monitor-enter p0

    .line 11
    const/4 p1, 0x1

    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    :try_start_0
    iget-boolean v1, p0, Loum;->i:Z

    .line 16
    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_3

    .line 22
    :cond_1
    :goto_0
    if-eqz p3, :cond_7

    .line 23
    .line 24
    iget-boolean p3, p0, Loum;->j:Z

    .line 25
    .line 26
    if-eqz p3, :cond_7

    .line 27
    .line 28
    move p3, p1

    .line 29
    :cond_2
    if-eqz p2, :cond_3

    .line 30
    .line 31
    iput-boolean v0, p0, Loum;->i:Z

    .line 32
    .line 33
    :cond_3
    if-eqz p3, :cond_4

    .line 34
    .line 35
    iput-boolean v0, p0, Loum;->j:Z

    .line 36
    .line 37
    :cond_4
    iget-boolean p2, p0, Loum;->i:Z

    .line 38
    .line 39
    if-nez p2, :cond_5

    .line 40
    .line 41
    iget-boolean p3, p0, Loum;->j:Z

    .line 42
    .line 43
    if-nez p3, :cond_5

    .line 44
    .line 45
    move p3, p1

    .line 46
    goto :goto_1

    .line 47
    :cond_5
    move p3, v0

    .line 48
    :goto_1
    if-nez p2, :cond_6

    .line 49
    .line 50
    iget-boolean p2, p0, Loum;->j:Z

    .line 51
    .line 52
    if-nez p2, :cond_6

    .line 53
    .line 54
    iget-boolean p2, p0, Loum;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    if-nez p2, :cond_6

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_6
    move p1, v0

    .line 60
    :goto_2
    move v0, p3

    .line 61
    goto :goto_4

    .line 62
    :goto_3
    monitor-exit p0

    .line 63
    throw p1

    .line 64
    :cond_7
    move p1, v0

    .line 65
    :goto_4
    monitor-exit p0

    .line 66
    if-eqz v0, :cond_8

    .line 67
    .line 68
    const/4 p2, 0x0

    .line 69
    iput-object p2, p0, Loum;->o:Loyz;

    .line 70
    .line 71
    iget-object p2, p0, Loum;->h:Loup;

    .line 72
    .line 73
    if-eqz p2, :cond_8

    .line 74
    .line 75
    invoke-virtual {p2}, Loup;->c()V

    .line 76
    .line 77
    .line 78
    :cond_8
    if-eqz p1, :cond_9

    .line 79
    .line 80
    invoke-direct {p0, p4}, Loum;->j(Ljava/io/IOException;)Ljava/io/IOException;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :cond_9
    :goto_5
    return-object p4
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
