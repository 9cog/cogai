.class public final Loup;
.super Lovw;
.source "PG"


# instance fields
.field public final a:Lotv;

.field public b:Ljava/net/Socket;

.field public c:Ljava/net/Socket;

.field public d:Lotg;

.field public e:Lotn;

.field public f:Lowj;

.field public g:Loyl;

.field public h:Loyk;

.field public i:Z

.field public j:I

.field public k:I

.field public final l:Ljava/util/List;

.field public m:J

.field private o:Z

.field private p:I

.field private q:I


# direct methods
.method public constructor <init>(Lotv;)V
    .locals 2

    .line 1
    const-string v0, "route"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lovw;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Loup;->a:Lotv;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput p1, p0, Loup;->k:I

    .line 13
    .line 14
    new-instance p1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Loup;->l:Ljava/util/List;

    .line 20
    .line 21
    const-wide v0, 0x7fffffffffffffffL

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    iput-wide v0, p0, Loup;->m:J

    .line 27
    .line 28
    return-void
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
.method public final a()Ljava/net/Socket;
    .locals 0

    .line 1
    iget-object p0, p0, Loup;->c:Ljava/net/Socket;

    .line 2
    .line 3
    invoke-static {p0}, Logo;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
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

.method public final b()V
    .locals 0

    .line 1
    iget-object p0, p0, Loup;->b:Ljava/net/Socket;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Loty;->r(Ljava/net/Socket;)V

    .line 6
    .line 7
    .line 8
    :cond_0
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

.method public final declared-synchronized c()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Loup;->p:I

    .line 3
    .line 4
    add-int/lit8 v0, v0, 0x1

    .line 5
    .line 6
    iput v0, p0, Loup;->p:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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

.method public final declared-synchronized d()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Loup;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    throw v0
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
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Loup;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    throw v0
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

.method public final f(Lowq;)V
    .locals 1

    .line 1
    sget-object p0, Lovo;->h:Lovo;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, p0, v0}, Lowq;->g(Lovo;Ljava/io/IOException;)V

    .line 5
    .line 6
    .line 7
    return-void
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

.method public final declared-synchronized g(Loum;Ljava/io/IOException;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    instance-of v0, p2, Loww;

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    check-cast p2, Loww;

    .line 8
    .line 9
    iget-object v0, p2, Loww;->a:Lovo;

    .line 10
    .line 11
    sget-object v2, Lovo;->h:Lovo;

    .line 12
    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    iget p1, p0, Loup;->q:I

    .line 16
    .line 17
    add-int/2addr p1, v1

    .line 18
    iput p1, p0, Loup;->q:I

    .line 19
    .line 20
    if-le p1, v1, :cond_5

    .line 21
    .line 22
    iput-boolean v1, p0, Loup;->i:Z

    .line 23
    .line 24
    iget p1, p0, Loup;->j:I

    .line 25
    .line 26
    add-int/2addr p1, v1

    .line 27
    iput p1, p0, Loup;->j:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :cond_0
    :try_start_1
    iget-object p2, p2, Loww;->a:Lovo;

    .line 32
    .line 33
    sget-object v0, Lovo;->i:Lovo;

    .line 34
    .line 35
    if-ne p2, v0, :cond_1

    .line 36
    .line 37
    iget-boolean p1, p1, Loum;->l:Z

    .line 38
    .line 39
    if-nez p1, :cond_5

    .line 40
    .line 41
    :cond_1
    iput-boolean v1, p0, Loup;->i:Z

    .line 42
    .line 43
    iget p1, p0, Loup;->j:I

    .line 44
    .line 45
    add-int/2addr p1, v1

    .line 46
    iput p1, p0, Loup;->j:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return-void

    .line 50
    :cond_2
    :try_start_2
    invoke-virtual {p0}, Loup;->i()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    instance-of v0, p2, Lovn;

    .line 57
    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    :cond_3
    iput-boolean v1, p0, Loup;->i:Z

    .line 61
    .line 62
    iget v0, p0, Loup;->p:I

    .line 63
    .line 64
    if-nez v0, :cond_5

    .line 65
    .line 66
    iget-object p1, p1, Loum;->a:Lotm;

    .line 67
    .line 68
    iget-object v0, p0, Loup;->a:Lotv;

    .line 69
    .line 70
    const-string v2, "failedRoute"

    .line 71
    .line 72
    invoke-static {v0, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v2, v0, Lotv;->b:Ljava/net/Proxy;

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    sget-object v3, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 82
    .line 83
    if-eq v2, v3, :cond_4

    .line 84
    .line 85
    iget-object v2, v0, Lotv;->a:Losn;

    .line 86
    .line 87
    iget-object v3, v2, Losn;->h:Ljava/net/ProxySelector;

    .line 88
    .line 89
    iget-object v2, v2, Losn;->i:Lotj;

    .line 90
    .line 91
    iget-object v4, v0, Lotv;->b:Ljava/net/Proxy;

    .line 92
    .line 93
    invoke-virtual {v2}, Lotj;->f()Ljava/net/URI;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v4}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v3, v2, v4, p2}, Ljava/net/ProxySelector;->connectFailed(Ljava/net/URI;Ljava/net/SocketAddress;Ljava/io/IOException;)V

    .line 102
    .line 103
    .line 104
    :cond_4
    iget-object p1, p1, Lotm;->z:Lftc;

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Lftc;->P(Lotv;)V

    .line 107
    .line 108
    .line 109
    iget p1, p0, Loup;->j:I

    .line 110
    .line 111
    add-int/2addr p1, v1

    .line 112
    iput p1, p0, Loup;->j:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 113
    .line 114
    monitor-exit p0

    .line 115
    return-void

    .line 116
    :cond_5
    monitor-exit p0

    .line 117
    return-void

    .line 118
    :catchall_0
    move-exception p1

    .line 119
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 120
    throw p1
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

.method public final h(Losn;Ljava/util/List;)Z
    .locals 5

    .line 1
    sget-object v0, Loty;->a:[B

    .line 2
    .line 3
    iget-object v0, p0, Loup;->l:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p0, Loup;->k:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-ge v0, v1, :cond_7

    .line 13
    .line 14
    iget-boolean v0, p0, Loup;->i:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Loup;->a:Lotv;

    .line 21
    .line 22
    iget-object v0, v0, Lotv;->a:Losn;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Losn;->a(Losn;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_7

    .line 29
    .line 30
    iget-object v0, p1, Losn;->i:Lotj;

    .line 31
    .line 32
    iget-object v1, p0, Loup;->a:Lotv;

    .line 33
    .line 34
    iget-object v1, v1, Lotv;->a:Losn;

    .line 35
    .line 36
    iget-object v1, v1, Losn;->i:Lotj;

    .line 37
    .line 38
    iget-object v0, v0, Lotj;->c:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v1, v1, Lotj;->c:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/4 v1, 0x1

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    return v1

    .line 50
    :cond_1
    iget-object v0, p0, Loup;->f:Lowj;

    .line 51
    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    return v2

    .line 55
    :cond_2
    if-eqz p2, :cond_7

    .line 56
    .line 57
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :cond_3
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    :cond_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_7

    .line 74
    .line 75
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lotv;

    .line 80
    .line 81
    iget-object v3, v0, Lotv;->b:Ljava/net/Proxy;

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    sget-object v4, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 88
    .line 89
    if-ne v3, v4, :cond_4

    .line 90
    .line 91
    iget-object v3, p0, Loup;->a:Lotv;

    .line 92
    .line 93
    iget-object v3, v3, Lotv;->b:Ljava/net/Proxy;

    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    sget-object v4, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 100
    .line 101
    if-ne v3, v4, :cond_4

    .line 102
    .line 103
    iget-object v3, p0, Loup;->a:Lotv;

    .line 104
    .line 105
    iget-object v3, v3, Lotv;->c:Ljava/net/InetSocketAddress;

    .line 106
    .line 107
    iget-object v0, v0, Lotv;->c:Ljava/net/InetSocketAddress;

    .line 108
    .line 109
    invoke-static {v3, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    iget-object p2, p1, Losn;->d:Ljavax/net/ssl/HostnameVerifier;

    .line 116
    .line 117
    sget-object v0, Loxp;->a:Loxp;

    .line 118
    .line 119
    if-ne p2, v0, :cond_7

    .line 120
    .line 121
    iget-object p2, p1, Losn;->i:Lotj;

    .line 122
    .line 123
    iget-object v0, p0, Loup;->a:Lotv;

    .line 124
    .line 125
    iget-object v0, v0, Lotv;->a:Losn;

    .line 126
    .line 127
    iget-object v0, v0, Losn;->i:Lotj;

    .line 128
    .line 129
    iget v3, p2, Lotj;->d:I

    .line 130
    .line 131
    iget v4, v0, Lotj;->d:I

    .line 132
    .line 133
    if-eq v3, v4, :cond_5

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    iget-object v3, p2, Lotj;->c:Ljava/lang/String;

    .line 137
    .line 138
    iget-object v0, v0, Lotj;->c:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v3, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_6

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_6
    iget-boolean v0, p0, Loup;->o:Z

    .line 148
    .line 149
    if-nez v0, :cond_7

    .line 150
    .line 151
    iget-object v0, p0, Loup;->d:Lotg;

    .line 152
    .line 153
    if-eqz v0, :cond_7

    .line 154
    .line 155
    invoke-virtual {v0}, Lotg;->a()Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-nez v3, :cond_7

    .line 164
    .line 165
    iget-object p2, p2, Lotj;->c:Ljava/lang/String;

    .line 166
    .line 167
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    const-string v3, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 172
    .line 173
    invoke-static {v0, v3}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    check-cast v0, Ljava/security/cert/X509Certificate;

    .line 177
    .line 178
    invoke-static {p2, v0}, Loxp;->b(Ljava/lang/String;Ljava/security/cert/X509Certificate;)Z

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    if-eqz p2, :cond_7

    .line 183
    .line 184
    :goto_0
    :try_start_0
    iget-object p1, p1, Losn;->e:Loss;

    .line 185
    .line 186
    invoke-static {p1}, Logo;->b(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    iget-object p0, p0, Loup;->d:Lotg;

    .line 190
    .line 191
    invoke-static {p0}, Logo;->b(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0}, Lotg;->a()Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    const-string p2, "peerCertificates"

    .line 199
    .line 200
    invoke-static {p0, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1}, Loss;->b()V
    :try_end_0
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 204
    .line 205
    .line 206
    return v1

    .line 207
    :catch_0
    :cond_7
    :goto_1
    return v2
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

.method public final i()Z
    .locals 0

    .line 1
    iget-object p0, p0, Loup;->f:Lowj;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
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

.method public final j(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Loup;->a:Lotv;

    .line 2
    .line 3
    iget-object v1, v0, Lotv;->b:Ljava/net/Proxy;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v3, Loun;->a:[I

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/net/Proxy$Type;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    aget v2, v3, v2

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    if-eq v2, v3, :cond_1

    .line 22
    .line 23
    const/4 v3, 0x2

    .line 24
    if-eq v2, v3, :cond_1

    .line 25
    .line 26
    :goto_0
    new-instance v0, Ljava/net/Socket;

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/net/Socket;-><init>(Ljava/net/Proxy;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-object v0, v0, Lotv;->a:Losn;

    .line 33
    .line 34
    iget-object v0, v0, Losn;->b:Ljavax/net/SocketFactory;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljavax/net/SocketFactory;->createSocket()Ljava/net/Socket;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :goto_1
    iput-object v0, p0, Loup;->b:Ljava/net/Socket;

    .line 44
    .line 45
    iget-object v2, p0, Loup;->a:Lotv;

    .line 46
    .line 47
    iget-object v2, v2, Lotv;->c:Ljava/net/InetSocketAddress;

    .line 48
    .line 49
    const-string v3, "inetSocketAddress"

    .line 50
    .line 51
    invoke-static {v2, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v2, "proxy"

    .line 55
    .line 56
    invoke-static {v1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p2}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 60
    .line 61
    .line 62
    :try_start_0
    sget-object p2, Loxc;->b:Loxc;

    .line 63
    .line 64
    iget-object v1, p0, Loup;->a:Lotv;

    .line 65
    .line 66
    iget-object v1, v1, Lotv;->c:Ljava/net/InetSocketAddress;

    .line 67
    .line 68
    invoke-virtual {p2, v0, v1, p1}, Loxc;->f(Ljava/net/Socket;Ljava/net/InetSocketAddress;I)V
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_1

    .line 69
    .line 70
    .line 71
    :try_start_1
    invoke-static {v0}, Loyt;->d(Ljava/net/Socket;)Lozi;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance p2, Lozc;

    .line 76
    .line 77
    invoke-direct {p2, p1}, Lozc;-><init>(Lozi;)V

    .line 78
    .line 79
    .line 80
    iput-object p2, p0, Loup;->g:Loyl;

    .line 81
    .line 82
    invoke-static {v0}, Loyt;->b(Ljava/net/Socket;)Lozg;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p1}, Lobr;->br(Lozg;)Loyk;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iput-object p1, p0, Loup;->h:Loyk;
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0

    .line 91
    .line 92
    return-void

    .line 93
    :catch_0
    move-exception p0

    .line 94
    invoke-virtual {p0}, Ljava/lang/NullPointerException;->getMessage()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const-string p2, "throw with null exception"

    .line 99
    .line 100
    invoke-static {p1, p2}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_2

    .line 105
    .line 106
    return-void

    .line 107
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 108
    .line 109
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    throw p1

    .line 113
    :catch_1
    move-exception p1

    .line 114
    iget-object p0, p0, Loup;->a:Lotv;

    .line 115
    .line 116
    new-instance p2, Ljava/net/ConnectException;

    .line 117
    .line 118
    iget-object p0, p0, Lotv;->c:Ljava/net/InetSocketAddress;

    .line 119
    .line 120
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    const-string v0, "Failed to connect to "

    .line 128
    .line 129
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-direct {p2, p0}, Ljava/net/ConnectException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p2, p1}, Ljava/net/ConnectException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 137
    .line 138
    .line 139
    throw p2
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

.method public final declared-synchronized k(Lowv;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "settings"

    .line 3
    .line 4
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lowv;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Loup;->k:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw p1
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final l()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Loup;->i:Z

    .line 3
    .line 4
    return-void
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
.end method

.method public final m()V
    .locals 8

    .line 1
    iget-object v0, p0, Loup;->c:Ljava/net/Socket;

    .line 2
    .line 3
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Loup;->g:Loyl;

    .line 7
    .line 8
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Loup;->h:Loyk;

    .line 12
    .line 13
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-virtual {v0, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 18
    .line 19
    .line 20
    new-instance v4, Lovu;

    .line 21
    .line 22
    sget-object v5, Loue;->a:Loue;

    .line 23
    .line 24
    invoke-direct {v4, v5}, Lovu;-><init>(Loue;)V

    .line 25
    .line 26
    .line 27
    iget-object v5, p0, Loup;->a:Lotv;

    .line 28
    .line 29
    iget-object v5, v5, Lotv;->a:Losn;

    .line 30
    .line 31
    iget-object v5, v5, Losn;->i:Lotj;

    .line 32
    .line 33
    const-string v6, "socket"

    .line 34
    .line 35
    invoke-static {v0, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v6, "source"

    .line 39
    .line 40
    invoke-static {v1, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v6, "sink"

    .line 44
    .line 45
    invoke-static {v2, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v6, "<set-?>"

    .line 49
    .line 50
    invoke-static {v0, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, v4, Lovu;->b:Ljava/net/Socket;

    .line 54
    .line 55
    sget-object v0, Loty;->e:Ljava/lang/String;

    .line 56
    .line 57
    new-instance v7, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v0, " "

    .line 66
    .line 67
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget-object v0, v5, Lotj;->c:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, v4, Lovu;->c:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {v1, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iput-object v1, v4, Lovu;->d:Loyl;

    .line 85
    .line 86
    invoke-static {v2, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iput-object v2, v4, Lovu;->e:Loyk;

    .line 90
    .line 91
    iput-object p0, v4, Lovu;->f:Lovw;

    .line 92
    .line 93
    new-instance v0, Lowj;

    .line 94
    .line 95
    invoke-direct {v0, v4}, Lowj;-><init>(Lovu;)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p0, Loup;->f:Lowj;

    .line 99
    .line 100
    sget-object v1, Lowj;->a:Lowv;

    .line 101
    .line 102
    invoke-virtual {v1}, Lowv;->d()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    iput v1, p0, Loup;->k:I

    .line 107
    .line 108
    sget-object p0, Loue;->a:Loue;

    .line 109
    .line 110
    const-string v1, "taskRunner"

    .line 111
    .line 112
    invoke-static {p0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v1, v0, Lowj;->u:Lowr;

    .line 116
    .line 117
    invoke-virtual {v1}, Lowr;->b()V

    .line 118
    .line 119
    .line 120
    iget-object v1, v0, Lowj;->u:Lowr;

    .line 121
    .line 122
    iget-object v2, v0, Lowj;->q:Lowv;

    .line 123
    .line 124
    invoke-virtual {v1, v2}, Lowr;->i(Lowv;)V

    .line 125
    .line 126
    .line 127
    iget-object v1, v0, Lowj;->q:Lowv;

    .line 128
    .line 129
    invoke-virtual {v1}, Lowv;->c()I

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    const v2, 0xffff

    .line 134
    .line 135
    .line 136
    if-eq v1, v2, :cond_0

    .line 137
    .line 138
    iget-object v2, v0, Lowj;->u:Lowr;

    .line 139
    .line 140
    const v4, -0xffff

    .line 141
    .line 142
    .line 143
    add-int/2addr v1, v4

    .line 144
    int-to-long v4, v1

    .line 145
    invoke-virtual {v2, v3, v4, v5}, Lowr;->j(IJ)V

    .line 146
    .line 147
    .line 148
    :cond_0
    invoke-virtual {p0}, Loue;->a()Louc;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    iget-object v1, v0, Lowj;->d:Ljava/lang/String;

    .line 153
    .line 154
    iget-object v0, v0, Lowj;->v:Lowb;

    .line 155
    .line 156
    new-instance v2, Loub;

    .line 157
    .line 158
    invoke-direct {v2, v1, v0}, Loub;-><init>(Ljava/lang/String;Lofi;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v2}, Louc;->e(Loua;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Loup;->a:Lotv;

    .line 2
    .line 3
    iget-object v1, v0, Lotv;->a:Losn;

    .line 4
    .line 5
    iget-object v1, v1, Losn;->i:Lotj;

    .line 6
    .line 7
    iget-object v2, p0, Loup;->d:Lotg;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-object v2, v2, Lotg;->b:Losu;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v2, "none"

    .line 15
    .line 16
    :goto_0
    iget-object v3, v0, Lotv;->c:Ljava/net/InetSocketAddress;

    .line 17
    .line 18
    iget-object v0, v0, Lotv;->b:Ljava/net/Proxy;

    .line 19
    .line 20
    iget v4, v1, Lotj;->d:I

    .line 21
    .line 22
    iget-object v1, v1, Lotj;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-object p0, p0, Loup;->e:Lotn;

    .line 25
    .line 26
    new-instance v5, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v6, "Connection{"

    .line 29
    .line 30
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ":"

    .line 37
    .line 38
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v1, ", proxy="

    .line 45
    .line 46
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v0, " hostAddress="

    .line 53
    .line 54
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v0, " cipherSuite="

    .line 61
    .line 62
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v0, " protocol="

    .line 69
    .line 70
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p0, "}"

    .line 77
    .line 78
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0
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
