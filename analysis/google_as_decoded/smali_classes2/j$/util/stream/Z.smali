.class final Lj$/util/stream/Z;
.super Ljava/util/concurrent/CountedCompleter;
.source "SourceFile"


# instance fields
.field private final a:Lj$/util/stream/b;

.field private b:Lj$/util/Spliterator;

.field private final c:J

.field private final d:Lj$/util/concurrent/ConcurrentHashMap;

.field private final e:Lj$/util/stream/X;

.field private final f:Lj$/util/stream/Z;

.field private g:Lj$/util/stream/R0;


# direct methods
.method constructor <init>(Lj$/util/stream/Z;Lj$/util/Spliterator;Lj$/util/stream/Z;)V
    .locals 2

    .line 8
    invoke-direct {p0, p1}, Ljava/util/concurrent/CountedCompleter;-><init>(Ljava/util/concurrent/CountedCompleter;)V

    .line 9
    iget-object v0, p1, Lj$/util/stream/Z;->a:Lj$/util/stream/b;

    iput-object v0, p0, Lj$/util/stream/Z;->a:Lj$/util/stream/b;

    .line 10
    iput-object p2, p0, Lj$/util/stream/Z;->b:Lj$/util/Spliterator;

    .line 11
    iget-wide v0, p1, Lj$/util/stream/Z;->c:J

    iput-wide v0, p0, Lj$/util/stream/Z;->c:J

    .line 12
    iget-object p2, p1, Lj$/util/stream/Z;->d:Lj$/util/concurrent/ConcurrentHashMap;

    iput-object p2, p0, Lj$/util/stream/Z;->d:Lj$/util/concurrent/ConcurrentHashMap;

    .line 13
    iget-object p1, p1, Lj$/util/stream/Z;->e:Lj$/util/stream/X;

    iput-object p1, p0, Lj$/util/stream/Z;->e:Lj$/util/stream/X;

    .line 14
    iput-object p3, p0, Lj$/util/stream/Z;->f:Lj$/util/stream/Z;

    return-void
.end method

.method protected constructor <init>(Lj$/util/stream/b;Lj$/util/Spliterator;Lj$/util/stream/X;)V
    .locals 2

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Ljava/util/concurrent/CountedCompleter;-><init>(Ljava/util/concurrent/CountedCompleter;)V

    .line 2
    iput-object p1, p0, Lj$/util/stream/Z;->a:Lj$/util/stream/b;

    .line 3
    iput-object p2, p0, Lj$/util/stream/Z;->b:Lj$/util/Spliterator;

    .line 4
    invoke-interface {p2}, Lj$/util/Spliterator;->estimateSize()J

    move-result-wide p1

    invoke-static {p1, p2}, Lj$/util/stream/e;->g(J)J

    move-result-wide p1

    iput-wide p1, p0, Lj$/util/stream/Z;->c:J

    .line 5
    new-instance p1, Lj$/util/concurrent/ConcurrentHashMap;

    invoke-static {}, Lj$/util/stream/e;->b()I

    move-result p2

    shl-int/lit8 p2, p2, 0x1

    const/16 v1, 0x10

    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-direct {p1, p2}, Lj$/util/concurrent/ConcurrentHashMap;-><init>(I)V

    iput-object p1, p0, Lj$/util/stream/Z;->d:Lj$/util/concurrent/ConcurrentHashMap;

    .line 6
    iput-object p3, p0, Lj$/util/stream/Z;->e:Lj$/util/stream/X;

    .line 7
    iput-object v0, p0, Lj$/util/stream/Z;->f:Lj$/util/stream/Z;

    return-void
.end method


# virtual methods
.method public final compute()V
    .locals 10

    .line 1
    iget-object v0, p0, Lj$/util/stream/Z;->b:Lj$/util/Spliterator;

    .line 2
    .line 3
    iget-wide v1, p0, Lj$/util/stream/Z;->c:J

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v4, p0

    .line 7
    :goto_0
    invoke-interface {v0}, Lj$/util/Spliterator;->estimateSize()J

    .line 8
    .line 9
    .line 10
    move-result-wide v5

    .line 11
    cmp-long v7, v5, v1

    .line 12
    .line 13
    if-lez v7, :cond_3

    .line 14
    .line 15
    invoke-interface {v0}, Lj$/util/Spliterator;->trySplit()Lj$/util/Spliterator;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    if-eqz v5, :cond_3

    .line 20
    .line 21
    new-instance v6, Lj$/util/stream/Z;

    .line 22
    .line 23
    iget-object v7, v4, Lj$/util/stream/Z;->f:Lj$/util/stream/Z;

    .line 24
    .line 25
    invoke-direct {v6, v4, v5, v7}, Lj$/util/stream/Z;-><init>(Lj$/util/stream/Z;Lj$/util/Spliterator;Lj$/util/stream/Z;)V

    .line 26
    .line 27
    .line 28
    new-instance v7, Lj$/util/stream/Z;

    .line 29
    .line 30
    invoke-direct {v7, v4, v0, v6}, Lj$/util/stream/Z;-><init>(Lj$/util/stream/Z;Lj$/util/Spliterator;Lj$/util/stream/Z;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v4}, Lj$/util/stream/Y;->q(Lj$/util/stream/Z;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v7}, Lj$/util/stream/Y;->q(Lj$/util/stream/Z;)V

    .line 37
    .line 38
    .line 39
    iget-object v8, v4, Lj$/util/stream/Z;->d:Lj$/util/concurrent/ConcurrentHashMap;

    .line 40
    .line 41
    invoke-virtual {v8, v6, v7}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    iget-object v8, v4, Lj$/util/stream/Z;->f:Lj$/util/stream/Z;

    .line 45
    .line 46
    if-eqz v8, :cond_1

    .line 47
    .line 48
    invoke-static {v6}, Lj$/util/stream/Y;->q(Lj$/util/stream/Z;)V

    .line 49
    .line 50
    .line 51
    iget-object v8, v4, Lj$/util/stream/Z;->d:Lj$/util/concurrent/ConcurrentHashMap;

    .line 52
    .line 53
    iget-object v9, v4, Lj$/util/stream/Z;->f:Lj$/util/stream/Z;

    .line 54
    .line 55
    invoke-virtual {v8, v9, v4, v6}, Lj$/util/concurrent/ConcurrentHashMap;->replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-eqz v8, :cond_0

    .line 60
    .line 61
    invoke-static {v4}, Lj$/util/stream/Y;->y(Lj$/util/stream/Z;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_0
    invoke-static {v6}, Lj$/util/stream/Y;->y(Lj$/util/stream/Z;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    :goto_1
    if-eqz v3, :cond_2

    .line 69
    .line 70
    move-object v0, v5

    .line 71
    move-object v4, v6

    .line 72
    move-object v6, v7

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    move-object v4, v7

    .line 75
    :goto_2
    xor-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    invoke-virtual {v6}, Ljava/util/concurrent/ForkJoinTask;->fork()Ljava/util/concurrent/ForkJoinTask;

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-static {v4}, Lj$/util/stream/Y;->a(Lj$/util/stream/Z;)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-lez v1, :cond_4

    .line 86
    .line 87
    new-instance v1, Lj$/util/stream/q;

    .line 88
    .line 89
    const/16 v2, 0x15

    .line 90
    .line 91
    invoke-direct {v1, v2}, Lj$/util/stream/q;-><init>(I)V

    .line 92
    .line 93
    .line 94
    iget-object v2, v4, Lj$/util/stream/Z;->a:Lj$/util/stream/b;

    .line 95
    .line 96
    invoke-virtual {v2, v0}, Lj$/util/stream/b;->C(Lj$/util/Spliterator;)J

    .line 97
    .line 98
    .line 99
    move-result-wide v5

    .line 100
    invoke-virtual {v2, v5, v6, v1}, Lj$/util/stream/b;->J(JLjava/util/function/IntFunction;)Lj$/util/stream/J0;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    iget-object v2, v4, Lj$/util/stream/Z;->a:Lj$/util/stream/b;

    .line 105
    .line 106
    invoke-virtual {v2, v0, v1}, Lj$/util/stream/b;->R(Lj$/util/Spliterator;Lj$/util/stream/z2;)Lj$/util/stream/z2;

    .line 107
    .line 108
    .line 109
    invoke-interface {v1}, Lj$/util/stream/J0;->a()Lj$/util/stream/R0;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    iput-object v0, v4, Lj$/util/stream/Z;->g:Lj$/util/stream/R0;

    .line 114
    .line 115
    const/4 v0, 0x0

    .line 116
    iput-object v0, v4, Lj$/util/stream/Z;->b:Lj$/util/Spliterator;

    .line 117
    .line 118
    :cond_4
    invoke-static {v4}, Lj$/util/stream/H;->p(Lj$/util/stream/Z;)V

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

.method public final onCompletion(Ljava/util/concurrent/CountedCompleter;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lj$/util/stream/Z;->g:Lj$/util/stream/R0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lj$/util/stream/Z;->e:Lj$/util/stream/X;

    .line 7
    .line 8
    invoke-interface {p1, v1}, Lj$/util/stream/R0;->forEach(Ljava/util/function/Consumer;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lj$/util/stream/Z;->g:Lj$/util/stream/R0;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, Lj$/util/stream/Z;->b:Lj$/util/Spliterator;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Lj$/util/stream/Z;->a:Lj$/util/stream/b;

    .line 19
    .line 20
    iget-object v2, p0, Lj$/util/stream/Z;->e:Lj$/util/stream/X;

    .line 21
    .line 22
    invoke-virtual {v1, p1, v2}, Lj$/util/stream/b;->R(Lj$/util/Spliterator;Lj$/util/stream/z2;)Lj$/util/stream/z2;

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lj$/util/stream/Z;->b:Lj$/util/Spliterator;

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object p1, p0, Lj$/util/stream/Z;->d:Lj$/util/concurrent/ConcurrentHashMap;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lj$/util/stream/Z;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-static {p1}, Lj$/util/stream/H;->p(Lj$/util/stream/Z;)V

    .line 38
    .line 39
    .line 40
    :cond_2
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
