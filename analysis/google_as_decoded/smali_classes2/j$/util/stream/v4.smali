.class final Lj$/util/stream/v4;
.super Lj$/util/stream/e;
.source "SourceFile"


# instance fields
.field private final h:Lj$/util/stream/b;

.field private final i:Ljava/util/function/IntFunction;

.field private final j:Z

.field private k:J

.field private l:J


# direct methods
.method constructor <init>(Lj$/util/stream/b;Lj$/util/stream/b;Lj$/util/Spliterator;Ljava/util/function/IntFunction;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3}, Lj$/util/stream/e;-><init>(Lj$/util/stream/b;Lj$/util/Spliterator;)V

    .line 2
    iput-object p1, p0, Lj$/util/stream/v4;->h:Lj$/util/stream/b;

    .line 3
    iput-object p4, p0, Lj$/util/stream/v4;->i:Ljava/util/function/IntFunction;

    .line 4
    sget-object p1, Lj$/util/stream/s3;->ORDERED:Lj$/util/stream/s3;

    invoke-virtual {p2}, Lj$/util/stream/b;->G()I

    move-result p2

    invoke-virtual {p1, p2}, Lj$/util/stream/s3;->w(I)Z

    move-result p1

    iput-boolean p1, p0, Lj$/util/stream/v4;->j:Z

    return-void
.end method

.method constructor <init>(Lj$/util/stream/v4;Lj$/util/Spliterator;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, Lj$/util/stream/e;-><init>(Lj$/util/stream/e;Lj$/util/Spliterator;)V

    .line 6
    iget-object p2, p1, Lj$/util/stream/v4;->h:Lj$/util/stream/b;

    iput-object p2, p0, Lj$/util/stream/v4;->h:Lj$/util/stream/b;

    .line 7
    iget-object p2, p1, Lj$/util/stream/v4;->i:Ljava/util/function/IntFunction;

    iput-object p2, p0, Lj$/util/stream/v4;->i:Ljava/util/function/IntFunction;

    .line 8
    iget-boolean p1, p1, Lj$/util/stream/v4;->j:Z

    iput-boolean p1, p0, Lj$/util/stream/v4;->j:Z

    return-void
.end method


# virtual methods
.method protected final a()Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lj$/util/stream/e;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-boolean v1, p0, Lj$/util/stream/v4;->j:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    sget-object v1, Lj$/util/stream/s3;->SIZED:Lj$/util/stream/s3;

    .line 12
    .line 13
    iget-object v2, p0, Lj$/util/stream/v4;->h:Lj$/util/stream/b;

    .line 14
    .line 15
    iget v2, v2, Lj$/util/stream/b;->c:I

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lj$/util/stream/s3;->A(I)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lj$/util/stream/v4;->h:Lj$/util/stream/b;

    .line 24
    .line 25
    iget-object v2, p0, Lj$/util/stream/e;->b:Lj$/util/Spliterator;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lj$/util/stream/b;->C(Lj$/util/Spliterator;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-wide/16 v1, -0x1

    .line 33
    .line 34
    :goto_0
    iget-object v3, p0, Lj$/util/stream/e;->a:Lj$/util/stream/b;

    .line 35
    .line 36
    iget-object v4, p0, Lj$/util/stream/v4;->i:Ljava/util/function/IntFunction;

    .line 37
    .line 38
    invoke-virtual {v3, v1, v2, v4}, Lj$/util/stream/b;->J(JLjava/util/function/IntFunction;)Lj$/util/stream/J0;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p0, Lj$/util/stream/v4;->h:Lj$/util/stream/b;

    .line 43
    .line 44
    check-cast v2, Lj$/util/stream/t4;

    .line 45
    .line 46
    iget-boolean v3, p0, Lj$/util/stream/v4;->j:Z

    .line 47
    .line 48
    if-eqz v3, :cond_1

    .line 49
    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/4 v0, 0x0

    .line 55
    :goto_1
    invoke-interface {v2, v1, v0}, Lj$/util/stream/t4;->j(Lj$/util/stream/J0;Z)Lj$/util/stream/u4;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v2, p0, Lj$/util/stream/e;->a:Lj$/util/stream/b;

    .line 60
    .line 61
    iget-object v3, p0, Lj$/util/stream/e;->b:Lj$/util/Spliterator;

    .line 62
    .line 63
    invoke-virtual {v2, v3, v0}, Lj$/util/stream/b;->R(Lj$/util/Spliterator;Lj$/util/stream/z2;)Lj$/util/stream/z2;

    .line 64
    .line 65
    .line 66
    invoke-interface {v1}, Lj$/util/stream/J0;->a()Lj$/util/stream/R0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v1}, Lj$/util/stream/R0;->count()J

    .line 71
    .line 72
    .line 73
    move-result-wide v2

    .line 74
    iput-wide v2, p0, Lj$/util/stream/v4;->k:J

    .line 75
    .line 76
    invoke-interface {v0}, Lj$/util/stream/u4;->f()J

    .line 77
    .line 78
    .line 79
    move-result-wide v2

    .line 80
    iput-wide v2, p0, Lj$/util/stream/v4;->l:J

    .line 81
    .line 82
    return-object v1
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
.end method

.method protected final e(Lj$/util/Spliterator;)Lj$/util/stream/e;
    .locals 1

    .line 1
    new-instance v0, Lj$/util/stream/v4;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lj$/util/stream/v4;-><init>(Lj$/util/stream/v4;Lj$/util/Spliterator;)V

    .line 4
    .line 5
    .line 6
    return-object v0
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
.end method

.method public final onCompletion(Ljava/util/concurrent/CountedCompleter;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lj$/util/stream/e;->d:Lj$/util/stream/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget-boolean v1, p0, Lj$/util/stream/v4;->j:Z

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    move-object v1, v0

    .line 12
    check-cast v1, Lj$/util/stream/v4;

    .line 13
    .line 14
    iget-wide v2, v1, Lj$/util/stream/v4;->l:J

    .line 15
    .line 16
    iput-wide v2, p0, Lj$/util/stream/v4;->l:J

    .line 17
    .line 18
    iget-wide v4, v1, Lj$/util/stream/v4;->k:J

    .line 19
    .line 20
    cmp-long v1, v2, v4

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lj$/util/stream/e;->e:Lj$/util/stream/e;

    .line 25
    .line 26
    check-cast v1, Lj$/util/stream/v4;

    .line 27
    .line 28
    iget-wide v4, v1, Lj$/util/stream/v4;->l:J

    .line 29
    .line 30
    add-long/2addr v2, v4

    .line 31
    iput-wide v2, p0, Lj$/util/stream/v4;->l:J

    .line 32
    .line 33
    :cond_1
    check-cast v0, Lj$/util/stream/v4;

    .line 34
    .line 35
    iget-wide v1, v0, Lj$/util/stream/v4;->k:J

    .line 36
    .line 37
    iget-object v3, p0, Lj$/util/stream/e;->e:Lj$/util/stream/e;

    .line 38
    .line 39
    check-cast v3, Lj$/util/stream/v4;

    .line 40
    .line 41
    iget-wide v4, v3, Lj$/util/stream/v4;->k:J

    .line 42
    .line 43
    add-long/2addr v1, v4

    .line 44
    iput-wide v1, p0, Lj$/util/stream/v4;->k:J

    .line 45
    .line 46
    iget-wide v1, v0, Lj$/util/stream/v4;->k:J

    .line 47
    .line 48
    const-wide/16 v4, 0x0

    .line 49
    .line 50
    cmp-long v6, v1, v4

    .line 51
    .line 52
    if-nez v6, :cond_2

    .line 53
    .line 54
    invoke-virtual {v3}, Lj$/util/stream/e;->c()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lj$/util/stream/R0;

    .line 59
    .line 60
    :goto_0
    move-object v1, v0

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    iget-wide v1, v3, Lj$/util/stream/v4;->k:J

    .line 63
    .line 64
    cmp-long v3, v1, v4

    .line 65
    .line 66
    if-nez v3, :cond_3

    .line 67
    .line 68
    invoke-virtual {v0}, Lj$/util/stream/e;->c()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Lj$/util/stream/R0;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iget-object v0, p0, Lj$/util/stream/v4;->h:Lj$/util/stream/b;

    .line 76
    .line 77
    invoke-virtual {v0}, Lj$/util/stream/b;->E()Lj$/util/stream/t3;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v1, p0, Lj$/util/stream/e;->d:Lj$/util/stream/e;

    .line 82
    .line 83
    check-cast v1, Lj$/util/stream/v4;

    .line 84
    .line 85
    invoke-virtual {v1}, Lj$/util/stream/e;->c()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Lj$/util/stream/R0;

    .line 90
    .line 91
    iget-object v2, p0, Lj$/util/stream/e;->e:Lj$/util/stream/e;

    .line 92
    .line 93
    check-cast v2, Lj$/util/stream/v4;

    .line 94
    .line 95
    invoke-virtual {v2}, Lj$/util/stream/e;->c()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lj$/util/stream/R0;

    .line 100
    .line 101
    invoke-static {v0, v1, v2}, Lj$/util/stream/F0;->F(Lj$/util/stream/t3;Lj$/util/stream/R0;Lj$/util/stream/R0;)Lj$/util/stream/T0;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    goto :goto_0

    .line 106
    :goto_1
    invoke-virtual {p0}, Lj$/util/stream/e;->d()Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    iget-boolean v0, p0, Lj$/util/stream/v4;->j:Z

    .line 113
    .line 114
    if-eqz v0, :cond_4

    .line 115
    .line 116
    iget-wide v2, p0, Lj$/util/stream/v4;->l:J

    .line 117
    .line 118
    invoke-interface {v1}, Lj$/util/stream/R0;->count()J

    .line 119
    .line 120
    .line 121
    move-result-wide v4

    .line 122
    iget-object v6, p0, Lj$/util/stream/v4;->i:Ljava/util/function/IntFunction;

    .line 123
    .line 124
    invoke-interface/range {v1 .. v6}, Lj$/util/stream/R0;->h(JJLjava/util/function/IntFunction;)Lj$/util/stream/R0;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    :cond_4
    invoke-virtual {p0, v1}, Lj$/util/stream/e;->f(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :goto_2
    invoke-super {p0, p1}, Lj$/util/stream/e;->onCompletion(Ljava/util/concurrent/CountedCompleter;)V

    .line 132
    .line 133
    .line 134
    return-void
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
.end method
