.class public final Lowo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lozi;


# instance fields
.field public final a:J

.field public b:Z

.field public final c:Loyj;

.field public final d:Loyj;

.field public e:Z

.field final synthetic f:Lowq;


# direct methods
.method public constructor <init>(Lowq;JZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lowo;->f:Lowq;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, Lowo;->a:J

    .line 7
    .line 8
    iput-boolean p4, p0, Lowo;->b:Z

    .line 9
    .line 10
    new-instance p1, Loyj;

    .line 11
    .line 12
    invoke-direct {p1}, Loyj;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lowo;->c:Loyj;

    .line 16
    .line 17
    new-instance p1, Loyj;

    .line 18
    .line 19
    invoke-direct {p1}, Loyj;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lowo;->d:Loyj;

    .line 23
    .line 24
    return-void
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


# virtual methods
.method public final a()Lozk;
    .locals 0

    .line 1
    iget-object p0, p0, Lowo;->f:Lowq;

    .line 2
    .line 3
    iget-object p0, p0, Lowq;->i:Lowp;

    .line 4
    .line 5
    return-object p0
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

.method public final b(Loyj;J)J
    .locals 10

    .line 1
    :cond_0
    iget-object p2, p0, Lowo;->f:Lowq;

    .line 2
    .line 3
    monitor-enter p2

    .line 4
    :try_start_0
    iget-object p3, p2, Lowq;->i:Lowp;

    .line 5
    .line 6
    invoke-virtual {p3}, Loyh;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    .line 8
    .line 9
    :try_start_1
    invoke-virtual {p2}, Lowq;->b()Lovo;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    iget-boolean p3, p0, Lowo;->b:Z

    .line 17
    .line 18
    if-nez p3, :cond_1

    .line 19
    .line 20
    iget-object p3, p2, Lowq;->k:Ljava/io/IOException;

    .line 21
    .line 22
    if-nez p3, :cond_2

    .line 23
    .line 24
    new-instance p3, Loww;

    .line 25
    .line 26
    invoke-virtual {p2}, Lowq;->b()Lovo;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p3, v1}, Loww;-><init>(Lovo;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object p3, v0

    .line 38
    :cond_2
    :goto_0
    iget-boolean v1, p0, Lowo;->e:Z

    .line 39
    .line 40
    if-nez v1, :cond_9

    .line 41
    .line 42
    iget-object v1, p0, Lowo;->d:Loyj;

    .line 43
    .line 44
    iget-wide v2, v1, Loyj;->b:J

    .line 45
    .line 46
    const-wide/16 v4, 0x0

    .line 47
    .line 48
    cmp-long v4, v2, v4

    .line 49
    .line 50
    const-wide/16 v5, -0x1

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    if-lez v4, :cond_4

    .line 54
    .line 55
    const-wide/16 v8, 0x2000

    .line 56
    .line 57
    invoke-static {v8, v9, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    invoke-virtual {v1, p1, v2, v3}, Loyj;->b(Loyj;J)J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    iget-wide v3, p2, Lowq;->c:J

    .line 66
    .line 67
    add-long/2addr v3, v1

    .line 68
    iput-wide v3, p2, Lowq;->c:J

    .line 69
    .line 70
    iget-wide v8, p2, Lowq;->d:J

    .line 71
    .line 72
    sub-long/2addr v3, v8

    .line 73
    if-nez p3, :cond_3

    .line 74
    .line 75
    iget-object p3, p2, Lowq;->b:Lowj;

    .line 76
    .line 77
    iget-object v8, p3, Lowj;->q:Lowv;

    .line 78
    .line 79
    invoke-virtual {v8}, Lowv;->c()I

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    div-int/lit8 v8, v8, 0x2

    .line 84
    .line 85
    int-to-long v8, v8

    .line 86
    cmp-long v8, v3, v8

    .line 87
    .line 88
    if-ltz v8, :cond_6

    .line 89
    .line 90
    iget v8, p2, Lowq;->a:I

    .line 91
    .line 92
    invoke-virtual {p3, v8, v3, v4}, Lowj;->l(IJ)V

    .line 93
    .line 94
    .line 95
    iget-wide v3, p2, Lowq;->c:J

    .line 96
    .line 97
    iput-wide v3, p2, Lowq;->d:J

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_3
    move-object v0, p3

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    iget-boolean v1, p0, Lowo;->b:Z

    .line 103
    .line 104
    if-nez v1, :cond_5

    .line 105
    .line 106
    if-nez p3, :cond_5

    .line 107
    .line 108
    invoke-virtual {p2}, Lowq;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    .line 110
    .line 111
    const/4 v7, 0x1

    .line 112
    goto :goto_1

    .line 113
    :cond_5
    move-object v0, p3

    .line 114
    :goto_1
    move-wide v1, v5

    .line 115
    :cond_6
    :goto_2
    :try_start_2
    iget-object p3, p2, Lowq;->i:Lowp;

    .line 116
    .line 117
    invoke-virtual {p3}, Lowp;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 118
    .line 119
    .line 120
    monitor-exit p2

    .line 121
    if-nez v7, :cond_0

    .line 122
    .line 123
    cmp-long p0, v1, v5

    .line 124
    .line 125
    if-eqz p0, :cond_7

    .line 126
    .line 127
    return-wide v1

    .line 128
    :cond_7
    if-nez v0, :cond_8

    .line 129
    .line 130
    return-wide v5

    .line 131
    :cond_8
    throw v0

    .line 132
    :cond_9
    :try_start_3
    new-instance p0, Ljava/io/IOException;

    .line 133
    .line 134
    const-string p1, "stream closed"

    .line 135
    .line 136
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 140
    :catchall_0
    move-exception p0

    .line 141
    :try_start_4
    iget-object p1, p2, Lowq;->i:Lowp;

    .line 142
    .line 143
    invoke-virtual {p1}, Lowp;->b()V

    .line 144
    .line 145
    .line 146
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 147
    :catchall_1
    move-exception p0

    .line 148
    monitor-exit p2

    .line 149
    throw p0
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

.method public final c(J)V
    .locals 1

    .line 1
    sget-object v0, Loty;->a:[B

    .line 2
    .line 3
    iget-object p0, p0, Lowo;->f:Lowq;

    .line 4
    .line 5
    iget-object p0, p0, Lowq;->b:Lowj;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lowj;->g(J)V

    .line 8
    .line 9
    .line 10
    return-void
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

.method public final close()V
    .locals 4

    .line 1
    iget-object v0, p0, Lowo;->f:Lowq;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lowo;->e:Z

    .line 6
    .line 7
    iget-object v1, p0, Lowo;->d:Loyj;

    .line 8
    .line 9
    iget-wide v2, v1, Loyj;->b:J

    .line 10
    .line 11
    invoke-virtual {v1}, Loyj;->w()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    cmp-long v0, v2, v0

    .line 21
    .line 22
    if-lez v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, v2, v3}, Lowo;->c(J)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lowo;->f:Lowq;

    .line 28
    .line 29
    invoke-virtual {p0}, Lowq;->e()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    monitor-exit v0

    .line 35
    throw p0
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
