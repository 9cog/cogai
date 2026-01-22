.class public final Lowr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/io/Closeable;


# static fields
.field private static final b:Ljava/util/logging/Logger;


# instance fields
.field public a:I

.field private final c:Loyk;

.field private final d:Loyj;

.field private e:Z

.field private final f:Lovr;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lovt;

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
    sput-object v0, Lowr;->b:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Loyk;)V
    .locals 1

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lowr;->c:Loyk;

    .line 10
    .line 11
    new-instance p1, Loyj;

    .line 12
    .line 13
    invoke-direct {p1}, Loyj;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lowr;->d:Loyj;

    .line 17
    .line 18
    const/16 v0, 0x4000

    .line 19
    .line 20
    iput v0, p0, Lowr;->a:I

    .line 21
    .line 22
    new-instance v0, Lovr;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lovr;-><init>(Loyj;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lowr;->f:Lovr;

    .line 28
    .line 29
    return-void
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
.method public final declared-synchronized a(Lowv;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "peerSettings"

    .line 3
    .line 4
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lowr;->e:Z

    .line 8
    .line 9
    if-nez v0, :cond_5

    .line 10
    .line 11
    iget v0, p0, Lowr;->a:I

    .line 12
    .line 13
    iget v1, p1, Lowv;->a:I

    .line 14
    .line 15
    and-int/lit8 v1, v1, 0x20

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p1, Lowv;->b:[I

    .line 20
    .line 21
    const/4 v1, 0x5

    .line 22
    aget v0, v0, v1

    .line 23
    .line 24
    :cond_0
    iput v0, p0, Lowr;->a:I

    .line 25
    .line 26
    invoke-virtual {p1}, Lowv;->b()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, -0x1

    .line 31
    const/4 v2, 0x1

    .line 32
    if-eq v0, v1, :cond_4

    .line 33
    .line 34
    iget-object v0, p0, Lowr;->f:Lovr;

    .line 35
    .line 36
    invoke-virtual {p1}, Lowv;->b()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/16 v1, 0x4000

    .line 41
    .line 42
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iget v1, v0, Lovr;->d:I

    .line 47
    .line 48
    if-ne v1, p1, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    if-ge p1, v1, :cond_2

    .line 52
    .line 53
    iget v1, v0, Lovr;->b:I

    .line 54
    .line 55
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    iput v1, v0, Lovr;->b:I

    .line 60
    .line 61
    :cond_2
    iput-boolean v2, v0, Lovr;->c:Z

    .line 62
    .line 63
    iput p1, v0, Lovr;->d:I

    .line 64
    .line 65
    iget v1, v0, Lovr;->h:I

    .line 66
    .line 67
    if-ge p1, v1, :cond_4

    .line 68
    .line 69
    if-nez p1, :cond_3

    .line 70
    .line 71
    invoke-virtual {v0}, Lovr;->a()V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    sub-int/2addr v1, p1

    .line 76
    invoke-virtual {v0, v1}, Lovr;->e(I)V

    .line 77
    .line 78
    .line 79
    :cond_4
    :goto_0
    const/4 p1, 0x4

    .line 80
    const/4 v0, 0x0

    .line 81
    invoke-virtual {p0, v0, v0, p1, v2}, Lowr;->e(IIII)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 85
    .line 86
    invoke-interface {p1}, Loyk;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    monitor-exit p0

    .line 90
    return-void

    .line 91
    :cond_5
    :try_start_1
    new-instance p1, Ljava/io/IOException;

    .line 92
    .line 93
    const-string v0, "closed"

    .line 94
    .line 95
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p1

    .line 99
    :catchall_0
    move-exception p1

    .line 100
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 101
    throw p1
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

.method public final declared-synchronized b()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lowr;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_2

    .line 5
    .line 6
    sget-object v0, Lowr;->b:Ljava/util/logging/Logger;

    .line 7
    .line 8
    sget-object v1, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    sget-object v1, Lovt;->a:Loym;

    .line 17
    .line 18
    invoke-virtual {v1}, Loym;->d()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, ">> CONNECTION "

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    new-array v2, v2, [Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {v1, v2}, Loty;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    iget-object v0, p0, Lowr;->c:Loyk;

    .line 39
    .line 40
    sget-object v1, Lovt;->a:Loym;

    .line 41
    .line 42
    const-string v2, "byteString"

    .line 43
    .line 44
    invoke-static {v1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    move-object v2, v0

    .line 48
    check-cast v2, Loza;

    .line 49
    .line 50
    iget-boolean v2, v2, Loza;->c:Z

    .line 51
    .line 52
    if-nez v2, :cond_1

    .line 53
    .line 54
    move-object v2, v0

    .line 55
    check-cast v2, Loza;

    .line 56
    .line 57
    iget-object v2, v2, Loza;->b:Loyj;

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Loyj;->E(Loym;)V

    .line 60
    .line 61
    .line 62
    check-cast v0, Loza;

    .line 63
    .line 64
    invoke-virtual {v0}, Loza;->c()V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lowr;->c:Loyk;

    .line 68
    .line 69
    invoke-interface {v0}, Loyk;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :cond_1
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    const-string v1, "closed"

    .line 77
    .line 78
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    new-instance v0, Ljava/io/IOException;

    .line 83
    .line 84
    const-string v1, "closed"

    .line 85
    .line 86
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw v0

    .line 90
    :catchall_0
    move-exception v0

    .line 91
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    throw v0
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

.method public final declared-synchronized c(ZILoyj;I)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lowr;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p2, p4, v0, p1}, Lowr;->e(IIII)V

    .line 8
    .line 9
    .line 10
    if-lez p4, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 13
    .line 14
    invoke-static {p3}, Logo;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    int-to-long v0, p4

    .line 18
    invoke-interface {p1, p3, v0, v1}, Loyk;->bV(Loyj;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :cond_0
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :cond_1
    :try_start_1
    new-instance p1, Ljava/io/IOException;

    .line 26
    .line 27
    const-string p2, "closed"

    .line 28
    .line 29
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw p1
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

.method public final declared-synchronized close()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lowr;->e:Z

    .line 4
    .line 5
    iget-object v0, p0, Lowr;->c:Loyk;

    .line 6
    .line 7
    invoke-interface {v0}, Loyk;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final declared-synchronized d()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lowr;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lowr;->c:Loyk;

    .line 7
    .line 8
    invoke-interface {v0}, Loyk;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :cond_0
    :try_start_1
    new-instance v0, Ljava/io/IOException;

    .line 14
    .line 15
    const-string v1, "closed"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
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

.method public final e(IIII)V
    .locals 2

    .line 1
    sget-object v0, Lowr;->b:Ljava/util/logging/Logger;

    .line 2
    .line 3
    sget-object v1, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    sget-object v1, Lovt;->a:Loym;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v1, p1, p2, p3, p4}, Lovt;->b(ZIIII)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget v0, p0, Lowr;->a:I

    .line 22
    .line 23
    if-gt p2, v0, :cond_2

    .line 24
    .line 25
    const/high16 v0, -0x80000000

    .line 26
    .line 27
    and-int/2addr v0, p1

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lowr;->c:Loyk;

    .line 31
    .line 32
    sget-object v1, Loty;->a:[B

    .line 33
    .line 34
    const-string v1, "<this>"

    .line 35
    .line 36
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    ushr-int/lit8 v1, p2, 0x10

    .line 40
    .line 41
    and-int/lit16 v1, v1, 0xff

    .line 42
    .line 43
    invoke-interface {v0, v1}, Loyk;->J(I)V

    .line 44
    .line 45
    .line 46
    ushr-int/lit8 v1, p2, 0x8

    .line 47
    .line 48
    and-int/lit16 v1, v1, 0xff

    .line 49
    .line 50
    invoke-interface {v0, v1}, Loyk;->J(I)V

    .line 51
    .line 52
    .line 53
    and-int/lit16 p2, p2, 0xff

    .line 54
    .line 55
    invoke-interface {v0, p2}, Loyk;->J(I)V

    .line 56
    .line 57
    .line 58
    iget-object p2, p0, Lowr;->c:Loyk;

    .line 59
    .line 60
    invoke-interface {p2, p3}, Loyk;->J(I)V

    .line 61
    .line 62
    .line 63
    iget-object p2, p0, Lowr;->c:Loyk;

    .line 64
    .line 65
    invoke-interface {p2, p4}, Loyk;->J(I)V

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Lowr;->c:Loyk;

    .line 69
    .line 70
    const p2, 0x7fffffff

    .line 71
    .line 72
    .line 73
    and-int/2addr p1, p2

    .line 74
    invoke-interface {p0, p1}, Loyk;->L(I)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_1
    const-string p0, "reserved bit set: "

    .line 79
    .line 80
    invoke-static {p1, p0}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 85
    .line 86
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1

    .line 90
    :cond_2
    const-string p0, "FRAME_SIZE_ERROR length > "

    .line 91
    .line 92
    const-string p1, ": "

    .line 93
    .line 94
    invoke-static {p2, v0, p0, p1}, Lbfn;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 99
    .line 100
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p1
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

.method public final declared-synchronized f(ZILjava/util/List;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-boolean v2, v1, Lowr;->e:Z

    .line 7
    .line 8
    if-nez v2, :cond_11

    .line 9
    .line 10
    iget-object v2, v1, Lowr;->f:Lovr;

    .line 11
    .line 12
    iget-boolean v3, v2, Lovr;->c:Z

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    iget v3, v2, Lovr;->b:I

    .line 18
    .line 19
    iget v5, v2, Lovr;->d:I

    .line 20
    .line 21
    const/16 v6, 0x20

    .line 22
    .line 23
    const/16 v7, 0x1f

    .line 24
    .line 25
    if-ge v3, v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2, v3, v7, v6}, Lovr;->d(III)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iput-boolean v4, v2, Lovr;->c:Z

    .line 31
    .line 32
    const v3, 0x7fffffff

    .line 33
    .line 34
    .line 35
    iput v3, v2, Lovr;->b:I

    .line 36
    .line 37
    iget v3, v2, Lovr;->d:I

    .line 38
    .line 39
    invoke-virtual {v2, v3, v7, v6}, Lovr;->d(III)V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    move v5, v4

    .line 47
    :goto_0
    const/4 v6, 0x1

    .line 48
    if-ge v5, v3, :cond_c

    .line 49
    .line 50
    move-object/from16 v7, p3

    .line 51
    .line 52
    invoke-interface {v7, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    check-cast v8, Lovp;

    .line 57
    .line 58
    iget-object v9, v8, Lovp;->g:Loym;

    .line 59
    .line 60
    invoke-virtual {v9}, Loym;->g()Loym;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    iget-object v10, v8, Lovp;->h:Loym;

    .line 65
    .line 66
    sget-object v11, Lovs;->a:[Lovp;

    .line 67
    .line 68
    sget-object v11, Lovs;->b:Ljava/util/Map;

    .line 69
    .line 70
    invoke-interface {v11, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    check-cast v11, Ljava/lang/Integer;

    .line 75
    .line 76
    const/4 v12, -0x1

    .line 77
    if-eqz v11, :cond_4

    .line 78
    .line 79
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    add-int/lit8 v13, v11, 0x1

    .line 84
    .line 85
    const/4 v14, 0x2

    .line 86
    if-lt v13, v14, :cond_3

    .line 87
    .line 88
    const/16 v14, 0x8

    .line 89
    .line 90
    if-ge v13, v14, :cond_3

    .line 91
    .line 92
    sget-object v14, Lovs;->a:[Lovp;

    .line 93
    .line 94
    aget-object v14, v14, v11

    .line 95
    .line 96
    iget-object v14, v14, Lovp;->h:Loym;

    .line 97
    .line 98
    invoke-static {v14, v10}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v14

    .line 102
    if-eqz v14, :cond_2

    .line 103
    .line 104
    move v11, v13

    .line 105
    goto :goto_1

    .line 106
    :cond_2
    sget-object v14, Lovs;->a:[Lovp;

    .line 107
    .line 108
    aget-object v14, v14, v13

    .line 109
    .line 110
    iget-object v14, v14, Lovp;->h:Loym;

    .line 111
    .line 112
    invoke-static {v14, v10}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v14

    .line 116
    if-eqz v14, :cond_3

    .line 117
    .line 118
    add-int/lit8 v11, v11, 0x2

    .line 119
    .line 120
    move v15, v13

    .line 121
    move v13, v11

    .line 122
    move v11, v15

    .line 123
    goto :goto_1

    .line 124
    :cond_3
    move v11, v13

    .line 125
    move v13, v12

    .line 126
    goto :goto_1

    .line 127
    :cond_4
    move v11, v12

    .line 128
    move v13, v11

    .line 129
    :goto_1
    if-ne v13, v12, :cond_8

    .line 130
    .line 131
    iget v13, v2, Lovr;->f:I

    .line 132
    .line 133
    add-int/2addr v13, v6

    .line 134
    iget-object v6, v2, Lovr;->e:[Lovp;

    .line 135
    .line 136
    array-length v6, v6

    .line 137
    :goto_2
    if-ge v13, v6, :cond_7

    .line 138
    .line 139
    iget-object v14, v2, Lovr;->e:[Lovp;

    .line 140
    .line 141
    aget-object v14, v14, v13

    .line 142
    .line 143
    invoke-static {v14}, Logo;->b(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iget-object v14, v14, Lovp;->g:Loym;

    .line 147
    .line 148
    invoke-static {v14, v9}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v14

    .line 152
    if-eqz v14, :cond_6

    .line 153
    .line 154
    iget-object v14, v2, Lovr;->e:[Lovp;

    .line 155
    .line 156
    aget-object v14, v14, v13

    .line 157
    .line 158
    invoke-static {v14}, Logo;->b(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    iget-object v14, v14, Lovp;->h:Loym;

    .line 162
    .line 163
    invoke-static {v14, v10}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v14

    .line 167
    if-eqz v14, :cond_5

    .line 168
    .line 169
    iget v6, v2, Lovr;->f:I

    .line 170
    .line 171
    sub-int/2addr v13, v6

    .line 172
    sget-object v6, Lovs;->a:[Lovp;

    .line 173
    .line 174
    array-length v6, v6

    .line 175
    add-int/lit8 v13, v13, 0x3d

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_5
    if-ne v11, v12, :cond_6

    .line 179
    .line 180
    iget v11, v2, Lovr;->f:I

    .line 181
    .line 182
    sub-int v11, v13, v11

    .line 183
    .line 184
    sget-object v14, Lovs;->a:[Lovp;

    .line 185
    .line 186
    array-length v14, v14

    .line 187
    add-int/lit8 v11, v11, 0x3d

    .line 188
    .line 189
    :cond_6
    add-int/lit8 v13, v13, 0x1

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_7
    move v13, v12

    .line 193
    :cond_8
    :goto_3
    if-eq v13, v12, :cond_9

    .line 194
    .line 195
    const/16 v6, 0x7f

    .line 196
    .line 197
    const/16 v8, 0x80

    .line 198
    .line 199
    invoke-virtual {v2, v13, v6, v8}, Lovr;->d(III)V

    .line 200
    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_9
    const/16 v6, 0x40

    .line 204
    .line 205
    if-ne v11, v12, :cond_a

    .line 206
    .line 207
    iget-object v11, v2, Lovr;->a:Loyj;

    .line 208
    .line 209
    invoke-virtual {v11, v6}, Loyj;->I(I)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v2, v9}, Lovr;->c(Loym;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2, v10}, Lovr;->c(Loym;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2, v8}, Lovr;->b(Lovp;)V

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_a
    sget-object v12, Lovp;->a:Loym;

    .line 223
    .line 224
    invoke-virtual {v9, v12}, Loym;->i(Loym;)Z

    .line 225
    .line 226
    .line 227
    move-result v12

    .line 228
    if-eqz v12, :cond_b

    .line 229
    .line 230
    sget-object v12, Lovp;->f:Loym;

    .line 231
    .line 232
    invoke-static {v12, v9}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v9

    .line 236
    if-nez v9, :cond_b

    .line 237
    .line 238
    const/16 v6, 0xf

    .line 239
    .line 240
    invoke-virtual {v2, v11, v6, v4}, Lovr;->d(III)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v2, v10}, Lovr;->c(Loym;)V

    .line 244
    .line 245
    .line 246
    goto :goto_4

    .line 247
    :cond_b
    const/16 v9, 0x3f

    .line 248
    .line 249
    invoke-virtual {v2, v11, v9, v6}, Lovr;->d(III)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v2, v10}, Lovr;->c(Loym;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v2, v8}, Lovr;->b(Lovp;)V

    .line 256
    .line 257
    .line 258
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 259
    .line 260
    goto/16 :goto_0

    .line 261
    .line 262
    :cond_c
    iget-object v2, v1, Lowr;->d:Loyj;

    .line 263
    .line 264
    iget-wide v2, v2, Loyj;->b:J

    .line 265
    .line 266
    iget v5, v1, Lowr;->a:I

    .line 267
    .line 268
    int-to-long v7, v5

    .line 269
    invoke-static {v7, v8, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 270
    .line 271
    .line 272
    move-result-wide v7

    .line 273
    cmp-long v5, v2, v7

    .line 274
    .line 275
    const/4 v9, 0x4

    .line 276
    if-nez v5, :cond_d

    .line 277
    .line 278
    move v10, v9

    .line 279
    goto :goto_5

    .line 280
    :cond_d
    move v10, v4

    .line 281
    :goto_5
    if-eqz p1, :cond_e

    .line 282
    .line 283
    or-int/lit8 v10, v10, 0x1

    .line 284
    .line 285
    :cond_e
    long-to-int v11, v7

    .line 286
    invoke-virtual {v1, v0, v11, v6, v10}, Lowr;->e(IIII)V

    .line 287
    .line 288
    .line 289
    iget-object v6, v1, Lowr;->c:Loyk;

    .line 290
    .line 291
    iget-object v10, v1, Lowr;->d:Loyj;

    .line 292
    .line 293
    invoke-interface {v6, v10, v7, v8}, Loyk;->bV(Loyj;J)V

    .line 294
    .line 295
    .line 296
    if-lez v5, :cond_10

    .line 297
    .line 298
    sub-long/2addr v2, v7

    .line 299
    :goto_6
    const-wide/16 v5, 0x0

    .line 300
    .line 301
    cmp-long v7, v2, v5

    .line 302
    .line 303
    if-lez v7, :cond_10

    .line 304
    .line 305
    iget v7, v1, Lowr;->a:I

    .line 306
    .line 307
    int-to-long v7, v7

    .line 308
    invoke-static {v7, v8, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 309
    .line 310
    .line 311
    move-result-wide v7

    .line 312
    sub-long/2addr v2, v7

    .line 313
    long-to-int v10, v7

    .line 314
    cmp-long v5, v2, v5

    .line 315
    .line 316
    if-nez v5, :cond_f

    .line 317
    .line 318
    move v5, v9

    .line 319
    goto :goto_7

    .line 320
    :cond_f
    move v5, v4

    .line 321
    :goto_7
    const/16 v6, 0x9

    .line 322
    .line 323
    invoke-virtual {v1, v0, v10, v6, v5}, Lowr;->e(IIII)V

    .line 324
    .line 325
    .line 326
    iget-object v5, v1, Lowr;->c:Loyk;

    .line 327
    .line 328
    iget-object v6, v1, Lowr;->d:Loyj;

    .line 329
    .line 330
    invoke-interface {v5, v6, v7, v8}, Loyk;->bV(Loyj;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 331
    .line 332
    .line 333
    goto :goto_6

    .line 334
    :cond_10
    monitor-exit p0

    .line 335
    return-void

    .line 336
    :cond_11
    :try_start_1
    new-instance v0, Ljava/io/IOException;

    .line 337
    .line 338
    const-string v2, "closed"

    .line 339
    .line 340
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    throw v0

    .line 344
    :catchall_0
    move-exception v0

    .line 345
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 346
    throw v0
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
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
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method public final declared-synchronized g(ZII)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lowr;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {p0, v2, v0, v1, p1}, Lowr;->e(IIII)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 14
    .line 15
    invoke-interface {p1, p2}, Loyk;->L(I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 19
    .line 20
    invoke-interface {p1, p3}, Loyk;->L(I)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 24
    .line 25
    invoke-interface {p1}, Loyk;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :cond_0
    :try_start_1
    new-instance p1, Ljava/io/IOException;

    .line 31
    .line 32
    const-string p2, "closed"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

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

.method public final declared-synchronized h(ILovo;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "errorCode"

    .line 3
    .line 4
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lowr;->e:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget v0, p2, Lovo;->o:I

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x4

    .line 16
    invoke-virtual {p0, p1, v2, v0, v1}, Lowr;->e(IIII)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 20
    .line 21
    iget p2, p2, Lovo;->o:I

    .line 22
    .line 23
    invoke-interface {p1, p2}, Loyk;->L(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 27
    .line 28
    invoke-interface {p1}, Loyk;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :cond_0
    :try_start_1
    new-instance p1, Ljava/io/IOException;

    .line 34
    .line 35
    const-string p2, "closed"

    .line 36
    .line 37
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p1
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final declared-synchronized i(Lowv;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lowr;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_4

    .line 5
    .line 6
    iget v0, p1, Lowv;->a:I

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->bitCount(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    mul-int/lit8 v0, v0, 0x6

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p0, v2, v0, v1, v2}, Lowr;->e(IIII)V

    .line 17
    .line 18
    .line 19
    :goto_0
    const/16 v0, 0xa

    .line 20
    .line 21
    if-ge v2, v0, :cond_3

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Lowv;->f(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    if-eq v2, v1, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x7

    .line 32
    if-eq v2, v0, :cond_0

    .line 33
    .line 34
    move v0, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    move v0, v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/4 v0, 0x3

    .line 39
    :goto_1
    iget-object v3, p0, Lowr;->c:Loyk;

    .line 40
    .line 41
    invoke-interface {v3, v0}, Loyk;->M(I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lowr;->c:Loyk;

    .line 45
    .line 46
    invoke-virtual {p1, v2}, Lowv;->a(I)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-interface {v0, v3}, Loyk;->L(I)V

    .line 51
    .line 52
    .line 53
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 57
    .line 58
    invoke-interface {p1}, Loyk;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    monitor-exit p0

    .line 62
    return-void

    .line 63
    :cond_4
    :try_start_1
    new-instance p1, Ljava/io/IOException;

    .line 64
    .line 65
    const-string v0, "closed"

    .line 66
    .line 67
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    throw p1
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
.end method

.method public final declared-synchronized j(IJ)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lowr;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    cmp-long v0, p2, v0

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-wide/32 v0, 0x7fffffff

    .line 13
    .line 14
    .line 15
    cmp-long v0, p2, v0

    .line 16
    .line 17
    if-gtz v0, :cond_0

    .line 18
    .line 19
    const/16 v0, 0x8

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x4

    .line 23
    invoke-virtual {p0, p1, v2, v0, v1}, Lowr;->e(IIII)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 27
    .line 28
    long-to-int p2, p2

    .line 29
    invoke-interface {p1, p2}, Loyk;->L(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 33
    .line 34
    invoke-interface {p1}, Loyk;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :cond_0
    :try_start_1
    const-string p1, "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: "

    .line 40
    .line 41
    invoke-static {p2, p3, p1}, La;->as(JLjava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p2

    .line 51
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 52
    .line 53
    const-string p2, "closed"

    .line 54
    .line 55
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :catchall_0
    move-exception p1

    .line 60
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    throw p1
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
.end method

.method public final declared-synchronized k(ILovo;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "errorCode"

    .line 3
    .line 4
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lowr;->e:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget v0, p2, Lovo;->o:I

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    const/4 v1, 0x7

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p0, v2, v0, v1, v2}, Lowr;->e(IIII)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lowr;->c:Loyk;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Loyk;->L(I)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 26
    .line 27
    iget p2, p2, Lovo;->o:I

    .line 28
    .line 29
    invoke-interface {p1, p2}, Loyk;->L(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lowr;->c:Loyk;

    .line 33
    .line 34
    invoke-interface {p1}, Loyk;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :cond_0
    :try_start_1
    new-instance p1, Ljava/io/IOException;

    .line 40
    .line 41
    const-string p2, "closed"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw p1
    .line 50
.end method
