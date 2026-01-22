.class final Lj$/util/stream/l2;
.super Lj$/util/stream/v2;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field c:Z

.field d:Ljava/lang/Object;

.field final synthetic e:Lj$/util/stream/b;


# direct methods
.method public constructor <init>(Lj$/util/stream/F;Lj$/util/stream/z2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lj$/util/stream/l2;->b:I

    .line 1
    iput-object p1, p0, Lj$/util/stream/l2;->e:Lj$/util/stream/b;

    invoke-direct {p0, p2}, Lj$/util/stream/v2;-><init>(Lj$/util/stream/z2;)V

    .line 2
    iget-object p1, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Lj$/util/stream/x;

    invoke-direct {p2, p1}, Lj$/util/stream/x;-><init>(Lj$/util/stream/z2;)V

    iput-object p2, p0, Lj$/util/stream/l2;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lj$/util/stream/q0;Lj$/util/stream/z2;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lj$/util/stream/l2;->b:I

    .line 3
    iput-object p1, p0, Lj$/util/stream/l2;->e:Lj$/util/stream/b;

    invoke-direct {p0, p2}, Lj$/util/stream/v2;-><init>(Lj$/util/stream/z2;)V

    .line 4
    iget-object p1, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Lj$/util/stream/m0;

    invoke-direct {p2, p1}, Lj$/util/stream/m0;-><init>(Lj$/util/stream/z2;)V

    iput-object p2, p0, Lj$/util/stream/l2;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lj$/util/stream/l2;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lj$/util/stream/l2;->e:Lj$/util/stream/b;

    .line 7
    .line 8
    check-cast v0, Lj$/util/stream/F;

    .line 9
    .line 10
    iget-object v0, v0, Lj$/util/stream/F;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lj$/util/stream/n;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lj$/util/stream/DoubleStream;

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    :try_start_0
    iget-boolean v0, p0, Lj$/util/stream/l2;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    iget-object v1, p0, Lj$/util/stream/l2;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Lj$/util/stream/x;

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    :try_start_1
    invoke-interface {p1}, Lj$/util/stream/DoubleStream;->sequential()Lj$/util/stream/DoubleStream;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0, v1}, Lj$/util/stream/DoubleStream;->forEach(Ljava/util/function/DoubleConsumer;)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-interface {p1}, Lj$/util/stream/DoubleStream;->sequential()Lj$/util/stream/DoubleStream;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lj$/util/stream/DoubleStream;->spliterator()Lj$/util/P;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :cond_1
    iget-object v2, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 49
    .line 50
    invoke-interface {v2}, Lj$/util/stream/z2;->n()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_2

    .line 55
    .line 56
    invoke-interface {v0, v1}, Lj$/util/P;->tryAdvance(Ljava/util/function/DoubleConsumer;)Z

    .line 57
    .line 58
    .line 59
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :goto_0
    :try_start_2
    invoke-interface {p1}, Lj$/util/stream/BaseStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    :goto_1
    throw v0

    .line 72
    :cond_2
    :goto_2
    if-eqz p1, :cond_3

    .line 73
    .line 74
    invoke-interface {p1}, Lj$/util/stream/BaseStream;->close()V

    .line 75
    .line 76
    .line 77
    :cond_3
    return-void

    .line 78
    :pswitch_0
    iget-object v0, p0, Lj$/util/stream/l2;->e:Lj$/util/stream/b;

    .line 79
    .line 80
    check-cast v0, Lj$/util/stream/q0;

    .line 81
    .line 82
    iget-object v0, v0, Lj$/util/stream/q0;->n:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lj$/util/stream/n;

    .line 85
    .line 86
    invoke-interface {v0, p1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lj$/util/stream/v0;

    .line 91
    .line 92
    if-eqz p1, :cond_6

    .line 93
    .line 94
    :try_start_3
    iget-boolean v0, p0, Lj$/util/stream/l2;->c:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 95
    .line 96
    iget-object v1, p0, Lj$/util/stream/l2;->d:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v1, Lj$/util/stream/m0;

    .line 99
    .line 100
    if-nez v0, :cond_4

    .line 101
    .line 102
    :try_start_4
    invoke-interface {p1}, Lj$/util/stream/v0;->sequential()Lj$/util/stream/v0;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-interface {v0, v1}, Lj$/util/stream/v0;->forEach(Ljava/util/function/LongConsumer;)V

    .line 107
    .line 108
    .line 109
    goto :goto_5

    .line 110
    :catchall_2
    move-exception v0

    .line 111
    goto :goto_3

    .line 112
    :cond_4
    invoke-interface {p1}, Lj$/util/stream/v0;->sequential()Lj$/util/stream/v0;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v0}, Lj$/util/stream/v0;->spliterator()Lj$/util/W;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    :cond_5
    iget-object v2, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 121
    .line 122
    invoke-interface {v2}, Lj$/util/stream/z2;->n()Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-nez v2, :cond_6

    .line 127
    .line 128
    invoke-interface {v0, v1}, Lj$/util/W;->tryAdvance(Ljava/util/function/LongConsumer;)Z

    .line 129
    .line 130
    .line 131
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 132
    if-nez v2, :cond_5

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :goto_3
    :try_start_5
    invoke-interface {p1}, Lj$/util/stream/BaseStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 136
    .line 137
    .line 138
    goto :goto_4

    .line 139
    :catchall_3
    move-exception p1

    .line 140
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    :goto_4
    throw v0

    .line 144
    :cond_6
    :goto_5
    if-eqz p1, :cond_7

    .line 145
    .line 146
    invoke-interface {p1}, Lj$/util/stream/BaseStream;->close()V

    .line 147
    .line 148
    .line 149
    :cond_7
    return-void

    .line 150
    nop

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
.end method

.method public final l(J)V
    .locals 2

    .line 1
    iget p1, p0, Lj$/util/stream/l2;->b:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 7
    .line 8
    const-wide/16 v0, -0x1

    .line 9
    .line 10
    invoke-interface {p1, v0, v1}, Lj$/util/stream/z2;->l(J)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 15
    .line 16
    const-wide/16 v0, -0x1

    .line 17
    .line 18
    invoke-interface {p1, v0, v1}, Lj$/util/stream/z2;->l(J)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public final n()Z
    .locals 1

    .line 1
    iget v0, p0, Lj$/util/stream/l2;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lj$/util/stream/l2;->c:Z

    .line 8
    .line 9
    iget-object v0, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 10
    .line 11
    invoke-interface {v0}, Lj$/util/stream/z2;->n()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :pswitch_0
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lj$/util/stream/l2;->c:Z

    .line 18
    .line 19
    iget-object v0, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 20
    .line 21
    invoke-interface {v0}, Lj$/util/stream/z2;->n()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
