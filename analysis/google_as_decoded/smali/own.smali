.class public final Lown;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lozg;


# instance fields
.field public final a:Z

.field public b:Z

.field final synthetic c:Lowq;

.field private final d:Loyj;


# direct methods
.method public constructor <init>(Lowq;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lown;->c:Lowq;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lown;->a:Z

    .line 7
    .line 8
    new-instance p1, Loyj;

    .line 9
    .line 10
    invoke-direct {p1}, Loyj;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lown;->d:Loyj;

    .line 14
    .line 15
    return-void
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

.method private final c(Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Lown;->c:Lowq;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, v0, Lowq;->j:Lowp;

    .line 5
    .line 6
    invoke-virtual {v1}, Loyh;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 7
    .line 8
    .line 9
    :goto_0
    :try_start_1
    iget-wide v1, v0, Lowq;->e:J

    .line 10
    .line 11
    iget-wide v3, v0, Lowq;->f:J

    .line 12
    .line 13
    cmp-long v1, v1, v3

    .line 14
    .line 15
    if-ltz v1, :cond_0

    .line 16
    .line 17
    iget-boolean v1, p0, Lown;->a:Z

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    iget-boolean v1, p0, Lown;->b:Z

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lowq;->b()Lovo;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lowq;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    :try_start_2
    iget-object v1, v0, Lowq;->j:Lowp;

    .line 36
    .line 37
    invoke-virtual {v1}, Lowp;->b()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Lowq;->f()V

    .line 41
    .line 42
    .line 43
    iget-wide v1, v0, Lowq;->f:J

    .line 44
    .line 45
    iget-wide v3, v0, Lowq;->e:J

    .line 46
    .line 47
    sub-long/2addr v1, v3

    .line 48
    iget-object v3, p0, Lown;->d:Loyj;

    .line 49
    .line 50
    iget-wide v3, v3, Loyj;->b:J

    .line 51
    .line 52
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 53
    .line 54
    .line 55
    move-result-wide v9

    .line 56
    iget-wide v1, v0, Lowq;->e:J

    .line 57
    .line 58
    add-long/2addr v1, v9

    .line 59
    iput-wide v1, v0, Lowq;->e:J

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    iget-object p1, p0, Lown;->d:Loyj;

    .line 65
    .line 66
    iget-wide v2, p1, Loyj;->b:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 67
    .line 68
    cmp-long p1, v9, v2

    .line 69
    .line 70
    if-nez p1, :cond_1

    .line 71
    .line 72
    const/4 p1, 0x1

    .line 73
    move v7, p1

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    move v7, v1

    .line 76
    :goto_1
    monitor-exit v0

    .line 77
    iget-object p1, p0, Lown;->c:Lowq;

    .line 78
    .line 79
    iget-object p1, p1, Lowq;->j:Lowp;

    .line 80
    .line 81
    invoke-virtual {p1}, Loyh;->e()V

    .line 82
    .line 83
    .line 84
    :try_start_3
    iget-object p1, p0, Lown;->c:Lowq;

    .line 85
    .line 86
    iget-object v5, p1, Lowq;->b:Lowj;

    .line 87
    .line 88
    iget v6, p1, Lowq;->a:I

    .line 89
    .line 90
    iget-object v8, p0, Lown;->d:Loyj;

    .line 91
    .line 92
    invoke-virtual/range {v5 .. v10}, Lowj;->h(IZLoyj;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 93
    .line 94
    .line 95
    iget-object p0, p0, Lown;->c:Lowq;

    .line 96
    .line 97
    iget-object p0, p0, Lowq;->j:Lowp;

    .line 98
    .line 99
    invoke-virtual {p0}, Lowp;->b()V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :catchall_0
    move-exception p1

    .line 104
    iget-object p0, p0, Lown;->c:Lowq;

    .line 105
    .line 106
    iget-object p0, p0, Lowq;->j:Lowp;

    .line 107
    .line 108
    invoke-virtual {p0}, Lowp;->b()V

    .line 109
    .line 110
    .line 111
    throw p1

    .line 112
    :catchall_1
    move-exception p0

    .line 113
    :try_start_4
    iget-object p1, v0, Lowq;->j:Lowp;

    .line 114
    .line 115
    invoke-virtual {p1}, Lowp;->b()V

    .line 116
    .line 117
    .line 118
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 119
    :catchall_2
    move-exception p0

    .line 120
    monitor-exit v0

    .line 121
    throw p0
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


# virtual methods
.method public final a()Lozk;
    .locals 0

    .line 1
    iget-object p0, p0, Lown;->c:Lowq;

    .line 2
    .line 3
    iget-object p0, p0, Lowq;->j:Lowp;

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

.method public final bV(Loyj;J)V
    .locals 2

    .line 1
    sget-object v0, Loty;->a:[B

    .line 2
    .line 3
    iget-object v0, p0, Lown;->d:Loyj;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3}, Loyj;->bV(Loyj;J)V

    .line 6
    .line 7
    .line 8
    :goto_0
    iget-object p1, p0, Lown;->d:Loyj;

    .line 9
    .line 10
    iget-wide p1, p1, Loyj;->b:J

    .line 11
    .line 12
    const-wide/16 v0, 0x4000

    .line 13
    .line 14
    cmp-long p1, p1, v0

    .line 15
    .line 16
    if-ltz p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-direct {p0, p1}, Lown;->c(Z)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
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

.method public final close()V
    .locals 14

    .line 1
    sget-object v0, Loty;->a:[B

    .line 2
    .line 3
    iget-object v0, p0, Lown;->c:Lowq;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-boolean v1, p0, Lown;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :cond_0
    :try_start_1
    invoke-virtual {v0}, Lowq;->b()Lovo;

    .line 13
    .line 14
    .line 15
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 16
    monitor-exit v0

    .line 17
    iget-object v0, p0, Lown;->c:Lowq;

    .line 18
    .line 19
    iget-object v2, v0, Lowq;->h:Lown;

    .line 20
    .line 21
    iget-boolean v2, v2, Lown;->a:Z

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    iget-object v2, p0, Lown;->d:Loyj;

    .line 27
    .line 28
    iget-wide v4, v2, Loyj;->b:J

    .line 29
    .line 30
    const-wide/16 v6, 0x0

    .line 31
    .line 32
    cmp-long v2, v4, v6

    .line 33
    .line 34
    if-lez v2, :cond_1

    .line 35
    .line 36
    :goto_0
    iget-object v0, p0, Lown;->d:Loyj;

    .line 37
    .line 38
    iget-wide v0, v0, Loyj;->b:J

    .line 39
    .line 40
    cmp-long v0, v0, v6

    .line 41
    .line 42
    if-lez v0, :cond_2

    .line 43
    .line 44
    invoke-direct {p0, v3}, Lown;->c(Z)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    if-nez v1, :cond_2

    .line 49
    .line 50
    iget-object v8, v0, Lowq;->b:Lowj;

    .line 51
    .line 52
    iget v9, v0, Lowq;->a:I

    .line 53
    .line 54
    const/4 v11, 0x0

    .line 55
    const-wide/16 v12, 0x0

    .line 56
    .line 57
    const/4 v10, 0x1

    .line 58
    invoke-virtual/range {v8 .. v13}, Lowj;->h(IZLoyj;J)V

    .line 59
    .line 60
    .line 61
    :cond_2
    iget-object v0, p0, Lown;->c:Lowq;

    .line 62
    .line 63
    monitor-enter v0

    .line 64
    :try_start_2
    iput-boolean v3, p0, Lown;->b:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    .line 66
    monitor-exit v0

    .line 67
    iget-object v0, p0, Lown;->c:Lowq;

    .line 68
    .line 69
    iget-object v0, v0, Lowq;->b:Lowj;

    .line 70
    .line 71
    invoke-virtual {v0}, Lowj;->e()V

    .line 72
    .line 73
    .line 74
    iget-object p0, p0, Lown;->c:Lowq;

    .line 75
    .line 76
    invoke-virtual {p0}, Lowq;->e()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catchall_0
    move-exception p0

    .line 81
    monitor-exit v0

    .line 82
    throw p0

    .line 83
    :catchall_1
    move-exception p0

    .line 84
    monitor-exit v0

    .line 85
    throw p0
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

.method public final flush()V
    .locals 4

    .line 1
    sget-object v0, Loty;->a:[B

    .line 2
    .line 3
    iget-object v0, p0, Lown;->c:Lowq;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    invoke-virtual {v0}, Lowq;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    :goto_0
    iget-object v0, p0, Lown;->d:Loyj;

    .line 11
    .line 12
    iget-wide v0, v0, Loyj;->b:J

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    cmp-long v0, v0, v2

    .line 17
    .line 18
    if-lez v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-direct {p0, v0}, Lown;->c(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lown;->c:Lowq;

    .line 25
    .line 26
    iget-object v0, v0, Lowq;->b:Lowj;

    .line 27
    .line 28
    invoke-virtual {v0}, Lowj;->e()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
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
