.class public abstract Lnnx;
.super Lnob;
.source "PG"

# interfaces
.implements Lnpb;
.implements Lnua;


# static fields
.field public static final a:Ljava/util/logging/Logger;


# instance fields
.field public final b:Lnxx;

.field public final c:Z

.field private d:Lniy;

.field private volatile e:Z

.field private final f:Lnub;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lnnx;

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
    sput-object v0, Lnnx;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method protected constructor <init>(Lnxr;Lnxx;Lniy;Lnfw;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lnob;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "headers"

    .line 5
    .line 6
    invoke-static {p3, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "transportTracer"

    .line 10
    .line 11
    invoke-static {p2, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lnnx;->b:Lnxx;

    .line 15
    .line 16
    invoke-static {p4}, Lnrh;->h(Lnfw;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    iput-boolean p2, p0, Lnnx;->c:Z

    .line 21
    .line 22
    new-instance p2, Lnub;

    .line 23
    .line 24
    invoke-direct {p2, p0, p1}, Lnub;-><init>(Lnua;Lnxr;)V

    .line 25
    .line 26
    .line 27
    iput-object p2, p0, Lnnx;->f:Lnub;

    .line 28
    .line 29
    iput-object p3, p0, Lnnx;->d:Lniy;

    .line 30
    .line 31
    return-void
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


# virtual methods
.method public final b(Lnrp;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lnnx;->a()Lnfs;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lnhe;->a:Lnfr;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lnfs;->a(Lnfr;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "remote_addr"

    .line 12
    .line 13
    invoke-virtual {p1, v0, p0}, Lnrp;->b(Ljava/lang/String;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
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

.method public final c(Lnkf;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lnkf;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    xor-int/2addr v0, v1

    .line 7
    const-string v2, "Should not cancel with OK status"

    .line 8
    .line 9
    invoke-static {v0, v2}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-boolean v1, p0, Lnnx;->e:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Lnnx;->t()Lpac;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sget v0, Lobq;->a:I

    .line 19
    .line 20
    iget-object v0, p0, Lpac;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lnyn;

    .line 23
    .line 24
    iget-object v0, v0, Lnyn;->j:Lnrk;

    .line 25
    .line 26
    sget-object v2, Lnrk;->q:Lniu;

    .line 27
    .line 28
    iget-object v0, v0, Lnrk;->v:Ljava/lang/Object;

    .line 29
    .line 30
    monitor-enter v0

    .line 31
    :try_start_0
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, Lnyn;

    .line 34
    .line 35
    iget-object p0, p0, Lnyn;->j:Lnrk;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-virtual {p0, p1, v1, v2}, Lnrk;->m(Lnkf;ZLniy;)V

    .line 39
    .line 40
    .line 41
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    throw p0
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

.method public final e()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lnnx;->r()Lnoa;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, Lnoa;->m:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lnnx;->r()Lnoa;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x1

    .line 14
    iput-boolean v1, v0, Lnoa;->m:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Lnob;->s()Lnub;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget-boolean v0, p0, Lnub;->f:Z

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iput-boolean v1, p0, Lnub;->f:Z

    .line 25
    .line 26
    iget-object v0, p0, Lnub;->j:Lnza;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget v0, v0, Lnza;->c:I

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Lnub;->j:Lnza;

    .line 36
    .line 37
    :cond_0
    invoke-virtual {p0, v1, v1}, Lnub;->b(ZZ)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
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

.method public final i(Lngu;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lnnx;->d:Lniy;

    .line 2
    .line 3
    sget-object v1, Lnrh;->b:Lniu;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lniy;->d(Lniu;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lngu;->b(Ljava/util/concurrent/TimeUnit;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iget-object p0, p0, Lnnx;->d:Lniy;

    .line 21
    .line 22
    sget-object p1, Lnrh;->b:Lniu;

    .line 23
    .line 24
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, p1, v0}, Lniy;->f(Lniu;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final j(Lngx;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lnnx;->r()Lnoa;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object v0, p0, Lnoa;->i:Lnpd;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    const-string v1, "Already called start"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "decompressorRegistry"

    .line 18
    .line 19
    invoke-static {p1, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lnoa;->j:Lngx;

    .line 23
    .line 24
    return-void
    .line 25
.end method

.method public final k(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lnnx;->r()Lnoa;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lnoa;->p:Lntx;

    .line 6
    .line 7
    iput p1, p0, Lntx;->b:I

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final l(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lnnx;->f:Lnub;

    .line 2
    .line 3
    iget v0, p0, Lnub;->a:I

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const-string v1, "max size already set"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput p1, p0, Lnub;->a:I

    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final m(Lnpd;)V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lnnx;->r()Lnoa;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Lnoa;->i:Lnpd;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    move v1, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v3

    .line 14
    :goto_0
    const-string v4, "Already called setListener"

    .line 15
    .line 16
    invoke-static {v1, v4}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, Lnoa;->i:Lnpd;

    .line 20
    .line 21
    invoke-virtual {p0}, Lnnx;->t()Lpac;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object v0, p0, Lnnx;->d:Lniy;

    .line 26
    .line 27
    sget v1, Lobq;->a:I

    .line 28
    .line 29
    iget-object v1, p1, Lpac;->a:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, Lnyn;

    .line 32
    .line 33
    iget-object v1, v1, Lnyn;->e:Lnjc;

    .line 34
    .line 35
    iget-object v1, v1, Lnjc;->b:Ljava/lang/String;

    .line 36
    .line 37
    const-string v4, "/"

    .line 38
    .line 39
    invoke-static {v1, v4}, La;->aq(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-object v4, p1, Lpac;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v4, Lnyn;

    .line 46
    .line 47
    iget-object v4, v4, Lnyn;->j:Lnrk;

    .line 48
    .line 49
    sget-object v5, Lnrk;->q:Lniu;

    .line 50
    .line 51
    iget-object v4, v4, Lnrk;->v:Ljava/lang/Object;

    .line 52
    .line 53
    monitor-enter v4

    .line 54
    :try_start_0
    iget-object p1, p1, Lpac;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, Lnyn;

    .line 57
    .line 58
    iget-object p1, p1, Lnyn;->j:Lnrk;

    .line 59
    .line 60
    iget-object v5, p1, Lnrk;->K:Lnyn;

    .line 61
    .line 62
    iget-object v6, v5, Lnyn;->h:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v5, v5, Lnyn;->f:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v7, p1, Lnrk;->F:Lnyu;

    .line 67
    .line 68
    iget-object v7, v7, Lnyu;->t:Ljavax/net/ssl/SSLSocketFactory;

    .line 69
    .line 70
    const-string v8, "headers"

    .line 71
    .line 72
    sget-object v9, Lnyg;->a:Lnzy;

    .line 73
    .line 74
    invoke-static {v0, v8}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    const-string v8, "authority"

    .line 78
    .line 79
    invoke-static {v6, v8}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    sget-object v8, Lnrh;->h:Lniu;

    .line 83
    .line 84
    invoke-virtual {v0, v8}, Lniy;->d(Lniu;)V

    .line 85
    .line 86
    .line 87
    sget-object v8, Lnrh;->i:Lniu;

    .line 88
    .line 89
    invoke-virtual {v0, v8}, Lniy;->d(Lniu;)V

    .line 90
    .line 91
    .line 92
    sget-object v8, Lnrh;->j:Lniu;

    .line 93
    .line 94
    invoke-virtual {v0, v8}, Lniy;->d(Lniu;)V

    .line 95
    .line 96
    .line 97
    new-instance v8, Ljava/util/ArrayList;

    .line 98
    .line 99
    sget-object v9, Lnhq;->a:Ljava/nio/charset/Charset;

    .line 100
    .line 101
    iget v9, v0, Lniy;->d:I

    .line 102
    .line 103
    add-int/lit8 v9, v9, 0x7

    .line 104
    .line 105
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 106
    .line 107
    .line 108
    if-nez v7, :cond_1

    .line 109
    .line 110
    sget-object v7, Lnyg;->b:Lnzy;

    .line 111
    .line 112
    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_1
    sget-object v7, Lnyg;->a:Lnzy;

    .line 117
    .line 118
    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    :goto_1
    sget-object v7, Lnyg;->c:Lnzy;

    .line 122
    .line 123
    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    new-instance v7, Lnzy;

    .line 127
    .line 128
    sget-object v9, Lnzy;->e:Loym;

    .line 129
    .line 130
    invoke-direct {v7, v9, v6}, Lnzy;-><init>(Loym;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    new-instance v6, Lnzy;

    .line 137
    .line 138
    sget-object v7, Lnzy;->c:Loym;

    .line 139
    .line 140
    invoke-direct {v6, v7, v1}, Lnzy;-><init>(Loym;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v8, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    new-instance v1, Lnzy;

    .line 147
    .line 148
    sget-object v6, Lnrh;->j:Lniu;

    .line 149
    .line 150
    iget-object v6, v6, Lniu;->a:Ljava/lang/String;

    .line 151
    .line 152
    invoke-direct {v1, v6, v5}, Lnzy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    sget-object v1, Lnyg;->d:Lnzy;

    .line 159
    .line 160
    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    sget-object v1, Lnyg;->e:Lnzy;

    .line 164
    .line 165
    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    sget-object v1, Lnxw;->a:Ljava/util/logging/Logger;

    .line 169
    .line 170
    invoke-virtual {v0}, Lniy;->i()[[B

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    move v1, v3

    .line 175
    move v5, v1

    .line 176
    :goto_2
    array-length v6, v0

    .line 177
    if-ge v1, v6, :cond_6

    .line 178
    .line 179
    aget-object v6, v0, v1

    .line 180
    .line 181
    add-int/lit8 v7, v1, 0x1

    .line 182
    .line 183
    aget-object v7, v0, v7

    .line 184
    .line 185
    sget-object v9, Lnxw;->b:[B

    .line 186
    .line 187
    invoke-static {v6, v9}, Lnxw;->a([B[B)Z

    .line 188
    .line 189
    .line 190
    move-result v9

    .line 191
    if-eqz v9, :cond_2

    .line 192
    .line 193
    add-int/lit8 v9, v5, 0x2

    .line 194
    .line 195
    add-int/lit8 v10, v5, 0x1

    .line 196
    .line 197
    aput-object v6, v0, v5

    .line 198
    .line 199
    sget-object v5, Lnhq;->b:Lltw;

    .line 200
    .line 201
    invoke-virtual {v5, v7}, Lltw;->i([B)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    sget-object v6, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 206
    .line 207
    invoke-virtual {v5, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    aput-object v5, v0, v10

    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_2
    array-length v9, v7

    .line 215
    move v10, v3

    .line 216
    :goto_3
    if-ge v10, v9, :cond_5

    .line 217
    .line 218
    aget-byte v11, v7, v10

    .line 219
    .line 220
    const/16 v12, 0x20

    .line 221
    .line 222
    if-lt v11, v12, :cond_4

    .line 223
    .line 224
    const/16 v12, 0x7e

    .line 225
    .line 226
    if-le v11, v12, :cond_3

    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_4
    :goto_4
    new-instance v9, Ljava/lang/String;

    .line 233
    .line 234
    sget-object v10, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 235
    .line 236
    invoke-direct {v9, v6, v10}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 237
    .line 238
    .line 239
    sget-object v6, Lnxw;->a:Ljava/util/logging/Logger;

    .line 240
    .line 241
    sget-object v10, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 242
    .line 243
    invoke-static {v7}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    new-instance v11, Ljava/lang/StringBuilder;

    .line 248
    .line 249
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 250
    .line 251
    .line 252
    const-string v12, "Metadata key="

    .line 253
    .line 254
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    const-string v9, ", value="

    .line 261
    .line 262
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    const-string v7, " contains invalid ASCII characters"

    .line 269
    .line 270
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v7

    .line 277
    const-string v9, "toHttp2Headers"

    .line 278
    .line 279
    const-string v11, "io.grpc.internal.TransportFrameUtil"

    .line 280
    .line 281
    invoke-virtual {v6, v10, v11, v9, v7}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    goto :goto_6

    .line 285
    :cond_5
    add-int/lit8 v9, v5, 0x2

    .line 286
    .line 287
    add-int/lit8 v10, v5, 0x1

    .line 288
    .line 289
    aput-object v6, v0, v5

    .line 290
    .line 291
    aput-object v7, v0, v10

    .line 292
    .line 293
    :goto_5
    move v5, v9

    .line 294
    :goto_6
    add-int/lit8 v1, v1, 0x2

    .line 295
    .line 296
    goto :goto_2

    .line 297
    :cond_6
    if-ne v5, v6, :cond_7

    .line 298
    .line 299
    goto :goto_7

    .line 300
    :cond_7
    invoke-static {v0, v3, v5}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    check-cast v0, [[B

    .line 305
    .line 306
    :goto_7
    move v1, v3

    .line 307
    :goto_8
    array-length v5, v0

    .line 308
    if-ge v1, v5, :cond_9

    .line 309
    .line 310
    aget-object v5, v0, v1

    .line 311
    .line 312
    invoke-static {v5}, Loym;->f([B)Loym;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-virtual {v5}, Loym;->b()I

    .line 317
    .line 318
    .line 319
    move-result v6

    .line 320
    if-eqz v6, :cond_8

    .line 321
    .line 322
    invoke-virtual {v5, v3}, Loym;->a(I)B

    .line 323
    .line 324
    .line 325
    move-result v6

    .line 326
    const/16 v7, 0x3a

    .line 327
    .line 328
    if-eq v6, v7, :cond_8

    .line 329
    .line 330
    add-int/lit8 v6, v1, 0x1

    .line 331
    .line 332
    aget-object v6, v0, v6

    .line 333
    .line 334
    invoke-static {v6}, Loym;->f([B)Loym;

    .line 335
    .line 336
    .line 337
    move-result-object v6

    .line 338
    new-instance v7, Lnzy;

    .line 339
    .line 340
    invoke-direct {v7, v5, v6}, Lnzy;-><init>(Loym;Loym;)V

    .line 341
    .line 342
    .line 343
    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    :cond_8
    add-int/lit8 v1, v1, 0x2

    .line 347
    .line 348
    goto :goto_8

    .line 349
    :cond_9
    iput-object v8, p1, Lnrk;->w:Ljava/util/List;

    .line 350
    .line 351
    iget-object v0, p1, Lnrk;->F:Lnyu;

    .line 352
    .line 353
    iget-object p1, p1, Lnrk;->K:Lnyn;

    .line 354
    .line 355
    iget-object v1, v0, Lnyu;->p:Lnkf;

    .line 356
    .line 357
    if-eqz v1, :cond_a

    .line 358
    .line 359
    iget-object p1, p1, Lnyn;->j:Lnrk;

    .line 360
    .line 361
    sget-object v0, Lnpc;->d:Lnpc;

    .line 362
    .line 363
    new-instance v3, Lniy;

    .line 364
    .line 365
    invoke-direct {v3}, Lniy;-><init>()V

    .line 366
    .line 367
    .line 368
    invoke-virtual {p1, v1, v0, v2, v3}, Lnoa;->g(Lnkf;Lnpc;ZLniy;)V

    .line 369
    .line 370
    .line 371
    goto :goto_9

    .line 372
    :cond_a
    iget-object v1, v0, Lnyu;->k:Ljava/util/Map;

    .line 373
    .line 374
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    iget v2, v0, Lnyu;->u:I

    .line 379
    .line 380
    if-lt v1, v2, :cond_b

    .line 381
    .line 382
    iget-object v1, v0, Lnyu;->v:Ljava/util/Deque;

    .line 383
    .line 384
    invoke-interface {v1, p1}, Ljava/util/Deque;->add(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    invoke-virtual {v0, p1}, Lnyu;->k(Lnyn;)V

    .line 388
    .line 389
    .line 390
    goto :goto_9

    .line 391
    :cond_b
    invoke-virtual {v0, p1}, Lnyu;->m(Lnyn;)V

    .line 392
    .line 393
    .line 394
    :goto_9
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 395
    const/4 p1, 0x0

    .line 396
    iput-object p1, p0, Lnnx;->d:Lniy;

    .line 397
    .line 398
    return-void

    .line 399
    :catchall_0
    move-exception p0

    .line 400
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 401
    throw p0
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

.method public final o()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lnob;->p()Lnoa;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lnoa;->c()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean p0, p0, Lnnx;->e:Z

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method protected bridge synthetic p()Lnoa;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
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
.end method

.method public final q(Lnza;ZZI)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v2, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    :goto_0
    move v2, v1

    .line 11
    :goto_1
    const-string v3, "null frame before EOS"

    .line 12
    .line 13
    invoke-static {v2, v3}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lnnx;->t()Lpac;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    sget v2, Lobq;->a:I

    .line 21
    .line 22
    if-nez p1, :cond_2

    .line 23
    .line 24
    sget-object p1, Lnyn;->d:Loyj;

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_2
    iget-object p1, p1, Lnza;->a:Loyj;

    .line 28
    .line 29
    iget-wide v2, p1, Loyj;->b:J

    .line 30
    .line 31
    long-to-int v2, v2

    .line 32
    if-lez v2, :cond_3

    .line 33
    .line 34
    iget-object v3, p0, Lpac;->a:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Lnyn;

    .line 37
    .line 38
    iget-object v3, v3, Lnyn;->j:Lnrk;

    .line 39
    .line 40
    iget-object v4, v3, Lnoa;->a:Ljava/lang/Object;

    .line 41
    .line 42
    monitor-enter v4

    .line 43
    :try_start_0
    iget v5, v3, Lnoa;->d:I

    .line 44
    .line 45
    add-int/2addr v5, v2

    .line 46
    iput v5, v3, Lnoa;->d:I

    .line 47
    .line 48
    monitor-exit v4

    .line 49
    goto :goto_2

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw p0

    .line 53
    :cond_3
    :goto_2
    iget-object v2, p0, Lpac;->a:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, Lnyn;

    .line 56
    .line 57
    iget-object v2, v2, Lnyn;->j:Lnrk;

    .line 58
    .line 59
    sget-object v3, Lnrk;->q:Lniu;

    .line 60
    .line 61
    iget-object v2, v2, Lnrk;->v:Ljava/lang/Object;

    .line 62
    .line 63
    monitor-enter v2

    .line 64
    :try_start_1
    iget-object v3, p0, Lpac;->a:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v3, Lnyn;

    .line 67
    .line 68
    iget-object v3, v3, Lnyn;->j:Lnrk;

    .line 69
    .line 70
    iget-boolean v4, v3, Lnrk;->A:Z

    .line 71
    .line 72
    if-eqz v4, :cond_4

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget-boolean v4, v3, Lnrk;->G:Z

    .line 76
    .line 77
    if-eqz v4, :cond_5

    .line 78
    .line 79
    iget-wide v0, p1, Loyj;->b:J

    .line 80
    .line 81
    long-to-int v0, v0

    .line 82
    iget-object v1, v3, Lnrk;->x:Loyj;

    .line 83
    .line 84
    int-to-long v4, v0

    .line 85
    invoke-virtual {v1, p1, v4, v5}, Loyj;->bV(Loyj;J)V

    .line 86
    .line 87
    .line 88
    iget-boolean p1, v3, Lnrk;->y:Z

    .line 89
    .line 90
    or-int/2addr p1, p2

    .line 91
    iput-boolean p1, v3, Lnrk;->y:Z

    .line 92
    .line 93
    iget-boolean p1, v3, Lnrk;->z:Z

    .line 94
    .line 95
    or-int/2addr p1, p3

    .line 96
    iput-boolean p1, v3, Lnrk;->z:Z

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_5
    iget v4, v3, Lnrk;->J:I

    .line 100
    .line 101
    const/4 v5, -0x1

    .line 102
    if-eq v4, v5, :cond_6

    .line 103
    .line 104
    move v0, v1

    .line 105
    :cond_6
    const-string v1, "streamId should be set"

    .line 106
    .line 107
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, v3, Lnrk;->E:Lnzf;

    .line 111
    .line 112
    iget-object v1, v3, Lnrk;->I:Lnzc;

    .line 113
    .line 114
    invoke-virtual {v0, p2, v1, p1, p3}, Lnzf;->a(ZLnzc;Loyj;Z)V

    .line 115
    .line 116
    .line 117
    :goto_3
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p0, Lnnx;

    .line 120
    .line 121
    iget-object p0, p0, Lnnx;->b:Lnxx;

    .line 122
    .line 123
    if-eqz p4, :cond_7

    .line 124
    .line 125
    iget-wide p1, p0, Lnxx;->f:J

    .line 126
    .line 127
    int-to-long p3, p4

    .line 128
    add-long/2addr p1, p3

    .line 129
    iput-wide p1, p0, Lnxx;->f:J

    .line 130
    .line 131
    iget-object p0, p0, Lnxx;->a:Lnxv;

    .line 132
    .line 133
    invoke-interface {p0}, Lnxv;->a()J

    .line 134
    .line 135
    .line 136
    :cond_7
    monitor-exit v2

    .line 137
    return-void

    .line 138
    :catchall_1
    move-exception p0

    .line 139
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 140
    throw p0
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

.method protected abstract r()Lnoa;
.end method

.method protected final s()Lnub;
    .locals 0

    .line 1
    iget-object p0, p0, Lnnx;->f:Lnub;

    .line 2
    .line 3
    return-object p0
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
.end method

.method protected abstract t()Lpac;
.end method
