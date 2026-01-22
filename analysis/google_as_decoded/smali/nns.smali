.class final Lnns;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnxf;


# instance fields
.field final a:Lnxr;

.field public b:Lnpd;

.field public final c:Lnkl;

.field public d:I

.field public final e:Ljava/util/ArrayDeque;

.field public f:Lnkf;

.field public g:Lniy;

.field public h:Z

.field final synthetic i:Lnnt;

.field private j:I


# direct methods
.method public constructor <init>(Lnnt;Lnjc;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lnns;->i:Lnnt;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lnkl;

    .line 7
    .line 8
    iget-object v1, p1, Lnnt;->f:Lnnv;

    .line 9
    .line 10
    iget-object v1, v1, Lnnv;->l:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lnkl;-><init>(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lnns;->c:Lnkl;

    .line 16
    .line 17
    new-instance v0, Ljava/util/ArrayDeque;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lnns;->e:Ljava/util/ArrayDeque;

    .line 23
    .line 24
    iget-object p1, p1, Lnnt;->f:Lnnv;

    .line 25
    .line 26
    iget-object p1, p1, Lnnv;->k:Ljava/util/List;

    .line 27
    .line 28
    iget-object p2, p2, Lnjc;->b:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {p1}, Lnxr;->f(Ljava/util/List;)Lnxr;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lnns;->a:Lnxr;

    .line 35
    .line 36
    return-void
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

.method private final r(Lnkf;Lniy;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 2
    .line 3
    iget-object v0, v0, Lnnt;->f:Lnnv;

    .line 4
    .line 5
    iget-boolean v0, v0, Lnnv;->d:Z

    .line 6
    .line 7
    invoke-static {p1, v0}, Lnnv;->e(Lnkf;Z)Lnkf;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-boolean v0, p0, Lnns;->h:Z

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lnns;->e:Ljava/util/ArrayDeque;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lnns;->h:Z

    .line 28
    .line 29
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 30
    .line 31
    iget-object v0, v0, Lnnt;->a:Lnnq;

    .line 32
    .line 33
    iget-object v0, v0, Lnnq;->a:Lnxr;

    .line 34
    .line 35
    invoke-static {v0}, Lnxr;->d(Lnxr;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 39
    .line 40
    iget-object v0, v0, Lnnt;->a:Lnnq;

    .line 41
    .line 42
    iget-object v0, v0, Lnnq;->a:Lnxr;

    .line 43
    .line 44
    invoke-virtual {v0}, Lnxr;->c()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lnns;->c:Lnkl;

    .line 48
    .line 49
    new-instance v1, Lnnr;

    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    invoke-direct {v1, p0, p1, p2, v2}, Lnnr;-><init>(Lnns;Lnkf;Lniy;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iput-object p1, p0, Lnns;->f:Lnkf;

    .line 60
    .line 61
    iput-object p2, p0, Lnns;->g:Lniy;

    .line 62
    .line 63
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    iget-object p1, p0, Lnns;->c:Lnkl;

    .line 65
    .line 66
    invoke-virtual {p1}, Lnkl;->a()V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lnns;->i:Lnnt;

    .line 70
    .line 71
    invoke-virtual {p0}, Lnnt;->a()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    throw p1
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


# virtual methods
.method public final a()Lnfs;
    .locals 0

    .line 1
    iget-object p0, p0, Lnns;->i:Lnnt;

    .line 2
    .line 3
    iget-object p0, p0, Lnnt;->f:Lnnv;

    .line 4
    .line 5
    iget-object p0, p0, Lnnv;->f:Lnfs;

    .line 6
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

.method public final b()Lnxr;
    .locals 0

    .line 1
    iget-object p0, p0, Lnns;->a:Lnxr;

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

.method public final c(Lnkf;)V
    .locals 2

    .line 1
    sget-object v0, Lnkf;->c:Lnkf;

    .line 2
    .line 3
    const-string v1, "server cancelled stream"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lnns;->q(Lnkf;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 17
    .line 18
    iget-object v0, v0, Lnnt;->a:Lnnq;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lnnq;->q(Lnkf;)Z

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lnns;->i:Lnnt;

    .line 24
    .line 25
    invoke-virtual {p0}, Lnnt;->a()V

    .line 26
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

.method public final d()V
    .locals 0

    .line 1
    return-void
    .line 2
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

.method public final e(Lnkf;Lniy;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 2
    .line 3
    iget-object v0, v0, Lnnt;->a:Lnnq;

    .line 4
    .line 5
    sget-object v1, Lnkf;->b:Lnkf;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lnnq;->q(Lnkf;)Z

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 11
    .line 12
    iget-object v0, v0, Lnnt;->f:Lnnv;

    .line 13
    .line 14
    iget v0, v0, Lnnv;->c:I

    .line 15
    .line 16
    const v1, 0x7fffffff

    .line 17
    .line 18
    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    iget-object v0, p1, Lnkf;->o:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :goto_0
    invoke-static {p2}, Lnnv;->a(Lniy;)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/2addr v1, v0

    .line 36
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 37
    .line 38
    iget-object v0, v0, Lnnt;->f:Lnnv;

    .line 39
    .line 40
    iget v0, v0, Lnnv;->c:I

    .line 41
    .line 42
    if-le v1, v0, :cond_1

    .line 43
    .line 44
    iget-object p1, p0, Lnns;->i:Lnnt;

    .line 45
    .line 46
    iget-object p1, p1, Lnnt;->f:Lnnv;

    .line 47
    .line 48
    iget p1, p1, Lnnv;->c:I

    .line 49
    .line 50
    sget-object p2, Lnkf;->g:Lnkf;

    .line 51
    .line 52
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 53
    .line 54
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    filled-new-array {p1, v1}, [Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-string v1, "Response header metadata larger than %d: %d"

    .line 67
    .line 68
    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p2, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance p2, Lniy;

    .line 77
    .line 78
    invoke-direct {p2}, Lniy;-><init>()V

    .line 79
    .line 80
    .line 81
    :cond_1
    invoke-direct {p0, p1, p2}, Lnns;->r(Lnkf;Lniy;)V

    .line 82
    .line 83
    .line 84
    return-void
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

.method public final f()V
    .locals 0

    .line 1
    return-void
    .line 2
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

.method public final g(I)V
    .locals 5

    .line 1
    iget-object p1, p0, Lnns;->i:Lnnt;

    .line 2
    .line 3
    iget-object p1, p1, Lnnt;->a:Lnnq;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget-boolean v0, p1, Lnnq;->h:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    monitor-exit p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget v0, p1, Lnnq;->e:I

    .line 13
    .line 14
    add-int/lit8 v1, v0, 0x2

    .line 15
    .line 16
    iput v1, p1, Lnnq;->e:I

    .line 17
    .line 18
    :goto_0
    iget v1, p1, Lnnq;->e:I

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    if-lez v1, :cond_1

    .line 22
    .line 23
    iget-object v1, p1, Lnnq;->f:Ljava/util/ArrayDeque;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    iget v1, p1, Lnnq;->e:I

    .line 32
    .line 33
    add-int/lit8 v1, v1, -0x1

    .line 34
    .line 35
    iput v1, p1, Lnnq;->e:I

    .line 36
    .line 37
    iget-object v1, p1, Lnnq;->f:Ljava/util/ArrayDeque;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lnxt;

    .line 44
    .line 45
    iget-object v3, p1, Lnnq;->d:Lnkl;

    .line 46
    .line 47
    new-instance v4, Lnno;

    .line 48
    .line 49
    invoke-direct {v4, p1, v1, v2}, Lnno;-><init>(Ljava/lang/Object;Lnxt;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v4}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object v1, p1, Lnnq;->f:Ljava/util/ArrayDeque;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    iget-boolean v1, p1, Lnnq;->g:Z

    .line 65
    .line 66
    if-eqz v1, :cond_2

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    iput-boolean v1, p1, Lnnq;->g:Z

    .line 70
    .line 71
    iget-object v1, p1, Lnnq;->d:Lnkl;

    .line 72
    .line 73
    new-instance v3, Lnnp;

    .line 74
    .line 75
    const/4 v4, 0x2

    .line 76
    invoke-direct {v3, p1, v4}, Lnnp;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v3}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    iget v1, p1, Lnnq;->e:I

    .line 83
    .line 84
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 85
    iget-object p1, p1, Lnnq;->d:Lnkl;

    .line 86
    .line 87
    invoke-virtual {p1}, Lnkl;->a()V

    .line 88
    .line 89
    .line 90
    if-gtz v0, :cond_4

    .line 91
    .line 92
    if-lez v1, :cond_4

    .line 93
    .line 94
    monitor-enter p0

    .line 95
    :try_start_1
    iget-boolean p1, p0, Lnns;->h:Z

    .line 96
    .line 97
    if-nez p1, :cond_3

    .line 98
    .line 99
    iget-object p1, p0, Lnns;->c:Lnkl;

    .line 100
    .line 101
    new-instance v0, Lnnp;

    .line 102
    .line 103
    invoke-direct {v0, p0, v2}, Lnnp;-><init>(Ljava/lang/Object;I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    monitor-exit p0

    .line 110
    goto :goto_1

    .line 111
    :catchall_0
    move-exception p1

    .line 112
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    throw p1

    .line 114
    :cond_4
    :goto_1
    iget-object p0, p0, Lnns;->c:Lnkl;

    .line 115
    .line 116
    invoke-virtual {p0}, Lnkl;->a()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :catchall_1
    move-exception p0

    .line 121
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 122
    throw p0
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

.method public final h(Lngf;)V
    .locals 0

    .line 1
    return-void
    .line 2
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final i(Lnxg;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lnns;->i:Lnnt;

    .line 2
    .line 3
    iget-object p0, p0, Lnnt;->a:Lnnq;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lnnq;->p(Lnxg;)V

    .line 6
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
.end method

.method public final j()V
    .locals 0

    .line 1
    return-void
    .line 2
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

.method public final k()V
    .locals 0

    .line 1
    return-void
    .line 2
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

.method public final l(Lniy;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 2
    .line 3
    iget-object v0, v0, Lnnt;->f:Lnnv;

    .line 4
    .line 5
    iget v0, v0, Lnnv;->c:I

    .line 6
    .line 7
    const v1, 0x7fffffff

    .line 8
    .line 9
    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    invoke-static {p1}, Lnnv;->a(Lniy;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lnns;->i:Lnnt;

    .line 17
    .line 18
    iget-object v1, v1, Lnnt;->f:Lnnv;

    .line 19
    .line 20
    iget v1, v1, Lnnv;->c:I

    .line 21
    .line 22
    if-gt v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object p1, Lnkf;->c:Lnkf;

    .line 26
    .line 27
    const-string v1, "Client cancelled the RPC"

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v1, p0, Lnns;->i:Lnnt;

    .line 34
    .line 35
    iget-object v1, v1, Lnnt;->a:Lnnq;

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Lnnq;->q(Lnkf;)Z

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lnns;->i:Lnnt;

    .line 41
    .line 42
    sget-object v1, Lnkf;->g:Lnkf;

    .line 43
    .line 44
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 45
    .line 46
    iget-object p1, p1, Lnnt;->f:Lnnv;

    .line 47
    .line 48
    iget p1, p1, Lnnv;->c:I

    .line 49
    .line 50
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v0, "Response header metadata larger than %d: %d"

    .line 63
    .line 64
    invoke-static {v2, v0, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {v1, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v0, Lniy;

    .line 73
    .line 74
    invoke-direct {v0}, Lniy;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-direct {p0, p1, v0}, Lnns;->r(Lnkf;Lniy;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_1
    :goto_0
    monitor-enter p0

    .line 82
    :try_start_0
    iget-boolean v0, p0, Lnns;->h:Z

    .line 83
    .line 84
    if-eqz v0, :cond_2

    .line 85
    .line 86
    monitor-exit p0

    .line 87
    return-void

    .line 88
    :cond_2
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 89
    .line 90
    iget-object v0, v0, Lnnt;->a:Lnnq;

    .line 91
    .line 92
    iget-object v0, v0, Lnnq;->a:Lnxr;

    .line 93
    .line 94
    invoke-static {v0}, Lnxr;->d(Lnxr;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lnns;->c:Lnkl;

    .line 98
    .line 99
    new-instance v1, Lnno;

    .line 100
    .line 101
    const/4 v2, 0x6

    .line 102
    invoke-direct {v1, p0, p1, v2}, Lnno;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v1}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 106
    .line 107
    .line 108
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 109
    iget-object p0, p0, Lnns;->c:Lnkl;

    .line 110
    .line 111
    invoke-virtual {p0}, Lnkl;->a()V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :catchall_0
    move-exception p1

    .line 116
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    throw p1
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

.method public final m()V
    .locals 0

    .line 1
    iget-object p0, p0, Lnns;->i:Lnnt;

    .line 2
    .line 3
    iget-object p0, p0, Lnnt;->e:Ljava/lang/String;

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

.method public final n(Ljava/io/InputStream;)V
    .locals 4

    .line 1
    sget-boolean v0, Lnnv;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 6
    .line 7
    iget-object v0, v0, Lnnt;->f:Lnnv;

    .line 8
    .line 9
    iget-wide v0, v0, Lnnv;->h:J

    .line 10
    .line 11
    const-wide/16 v2, -0x1

    .line 12
    .line 13
    cmp-long v2, v0, v2

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1}, Ljava/io/InputStream;->available()I

    .line 19
    .line 20
    .line 21
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    int-to-long v0, v0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    new-instance p1, Ljava/lang/RuntimeException;

    .line 26
    .line 27
    const-string v0, "Error processing the message length"

    .line 28
    .line 29
    invoke-direct {p1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const-wide/16 v0, 0x0

    .line 34
    .line 35
    :goto_0
    monitor-enter p0

    .line 36
    :try_start_1
    iget-boolean v2, p0, Lnns;->h:Z

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    monitor-exit p0

    .line 41
    return-void

    .line 42
    :cond_2
    iget-object v2, p0, Lnns;->a:Lnxr;

    .line 43
    .line 44
    invoke-static {v2}, Lnxr;->e(Lnxr;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lnns;->a:Lnxr;

    .line 48
    .line 49
    invoke-static {v2}, Lnxr;->e(Lnxr;)V

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lnns;->i:Lnnt;

    .line 53
    .line 54
    iget-object v2, v2, Lnnt;->a:Lnnq;

    .line 55
    .line 56
    iget-object v2, v2, Lnnq;->a:Lnxr;

    .line 57
    .line 58
    invoke-static {v2}, Lnxr;->e(Lnxr;)V

    .line 59
    .line 60
    .line 61
    iget-object v2, p0, Lnns;->i:Lnnt;

    .line 62
    .line 63
    iget-object v2, v2, Lnnt;->a:Lnnq;

    .line 64
    .line 65
    iget-object v2, v2, Lnnq;->a:Lnxr;

    .line 66
    .line 67
    invoke-static {v2}, Lnxr;->e(Lnxr;)V

    .line 68
    .line 69
    .line 70
    sget-boolean v2, Lnnv;->b:Z

    .line 71
    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    iget-object v2, p0, Lnns;->a:Lnxr;

    .line 75
    .line 76
    invoke-static {v2}, Lnxr;->e(Lnxr;)V

    .line 77
    .line 78
    .line 79
    iget-object v2, p0, Lnns;->a:Lnxr;

    .line 80
    .line 81
    invoke-virtual {v2, v0, v1}, Lnxr;->a(J)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 85
    .line 86
    iget-object v0, v0, Lnnt;->a:Lnnq;

    .line 87
    .line 88
    iget-object v0, v0, Lnnq;->a:Lnxr;

    .line 89
    .line 90
    invoke-static {v0}, Lnxr;->e(Lnxr;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lnns;->i:Lnnt;

    .line 94
    .line 95
    iget-object v0, v0, Lnnt;->a:Lnnq;

    .line 96
    .line 97
    iget-object v0, v0, Lnnq;->a:Lnxr;

    .line 98
    .line 99
    invoke-static {v0}, Lnxr;->e(Lnxr;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    iget v0, p0, Lnns;->j:I

    .line 103
    .line 104
    add-int/lit8 v0, v0, 0x1

    .line 105
    .line 106
    iput v0, p0, Lnns;->j:I

    .line 107
    .line 108
    new-instance v0, Lnnu;

    .line 109
    .line 110
    invoke-direct {v0, p1}, Lnnu;-><init>(Ljava/io/InputStream;)V

    .line 111
    .line 112
    .line 113
    iget p1, p0, Lnns;->d:I

    .line 114
    .line 115
    if-lez p1, :cond_4

    .line 116
    .line 117
    add-int/lit8 p1, p1, -0x1

    .line 118
    .line 119
    iput p1, p0, Lnns;->d:I

    .line 120
    .line 121
    iget-object p1, p0, Lnns;->c:Lnkl;

    .line 122
    .line 123
    new-instance v1, Lnno;

    .line 124
    .line 125
    const/4 v2, 0x7

    .line 126
    invoke-direct {v1, p0, v0, v2}, Lnno;-><init>(Ljava/lang/Object;Lnxt;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v1}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_4
    iget-object p1, p0, Lnns;->e:Ljava/util/ArrayDeque;

    .line 134
    .line 135
    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 139
    iget-object p0, p0, Lnns;->c:Lnkl;

    .line 140
    .line 141
    invoke-virtual {p0}, Lnkl;->a()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :catchall_0
    move-exception p1

    .line 146
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 147
    throw p1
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

.method public final declared-synchronized o()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    throw v0

    .line 4
    :catchall_0
    move-exception v0

    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    throw v0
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

.method public final declared-synchronized p(Lnpd;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lnns;->b:Lnpd;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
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

.method public final q(Lnkf;)Z
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lnns;->h:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lnns;->h:Z

    .line 11
    .line 12
    :cond_1
    iget-object v1, p0, Lnns;->e:Ljava/util/ArrayDeque;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lnxt;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    :goto_0
    invoke-interface {v1}, Lnxt;->g()Ljava/io/InputStream;

    .line 23
    .line 24
    .line 25
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    :try_start_1
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v8

    .line 33
    :try_start_2
    sget-object v3, Lnnv;->a:Ljava/util/logging/Logger;

    .line 34
    .line 35
    sget-object v4, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 36
    .line 37
    const-string v5, "io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessServerStream"

    .line 38
    .line 39
    const-string v6, "internalCancel"

    .line 40
    .line 41
    const-string v7, "Exception closing stream"

    .line 42
    .line 43
    invoke-virtual/range {v3 .. v8}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object v1, p0, Lnns;->i:Lnnt;

    .line 48
    .line 49
    iget-object v1, v1, Lnnt;->a:Lnnq;

    .line 50
    .line 51
    iget-object v1, v1, Lnnq;->a:Lnxr;

    .line 52
    .line 53
    invoke-virtual {v1}, Lnxr;->c()V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lnns;->c:Lnkl;

    .line 57
    .line 58
    new-instance v2, Lnno;

    .line 59
    .line 60
    const/4 v3, 0x5

    .line 61
    invoke-direct {v2, p0, p1, v3}, Lnno;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v2}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 68
    iget-object p0, p0, Lnns;->c:Lnkl;

    .line 69
    .line 70
    invoke-virtual {p0}, Lnkl;->a()V

    .line 71
    .line 72
    .line 73
    return v0

    .line 74
    :catchall_1
    move-exception p1

    .line 75
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 76
    throw p1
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
