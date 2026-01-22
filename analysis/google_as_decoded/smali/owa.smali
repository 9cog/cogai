.class public final Lowa;
.super Loua;
.source "PG"


# instance fields
.field final synthetic d:Lowb;

.field final synthetic e:Lowv;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lowb;Lowv;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lowa;->d:Lowb;

    .line 2
    .line 3
    iput-object p3, p0, Lowa;->e:Lowv;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Loua;-><init>(Ljava/lang/String;)V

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
.method public final a()J
    .locals 9

    .line 1
    new-instance v0, Logw;

    .line 2
    .line 3
    invoke-direct {v0}, Logw;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lowa;->e:Lowv;

    .line 7
    .line 8
    iget-object p0, p0, Lowa;->d:Lowb;

    .line 9
    .line 10
    iget-object p0, p0, Lowb;->a:Lowj;

    .line 11
    .line 12
    iget-object v2, p0, Lowj;->u:Lowr;

    .line 13
    .line 14
    monitor-enter v2

    .line 15
    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 16
    :try_start_1
    iget-object v3, p0, Lowj;->r:Lowv;

    .line 17
    .line 18
    new-instance v4, Lowv;

    .line 19
    .line 20
    invoke-direct {v4}, Lowv;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v4, v3}, Lowv;->e(Lowv;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v1}, Lowv;->e(Lowv;)V

    .line 27
    .line 28
    .line 29
    iput-object v4, v0, Logw;->a:Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v1, v0, Logw;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Lowv;

    .line 34
    .line 35
    invoke-virtual {v1}, Lowv;->c()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    int-to-long v4, v1

    .line 40
    invoke-virtual {v3}, Lowv;->c()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    int-to-long v6, v1

    .line 45
    sub-long/2addr v4, v6

    .line 46
    const-wide/16 v6, 0x0

    .line 47
    .line 48
    cmp-long v1, v4, v6

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    iget-object v1, p0, Lowj;->c:Ljava/util/Map;

    .line 55
    .line 56
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object v1, p0, Lowj;->c:Ljava/util/Map;

    .line 64
    .line 65
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-array v6, v3, [Lowq;

    .line 70
    .line 71
    invoke-interface {v1, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    move-object v8, v1

    .line 76
    check-cast v8, [Lowq;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    move-wide v4, v6

    .line 80
    :goto_0
    iget-object v1, v0, Logw;->a:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Lowv;

    .line 83
    .line 84
    const-string v6, "<set-?>"

    .line 85
    .line 86
    invoke-static {v1, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iput-object v1, p0, Lowj;->r:Lowv;

    .line 90
    .line 91
    iget-object v1, p0, Lowj;->k:Louc;

    .line 92
    .line 93
    iget-object v6, p0, Lowj;->d:Ljava/lang/String;

    .line 94
    .line 95
    new-instance v7, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v6, " onSettings"

    .line 104
    .line 105
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    new-instance v7, Lovx;

    .line 113
    .line 114
    invoke-direct {v7, v6, p0, v0}, Lovx;-><init>(Ljava/lang/String;Lowj;Logw;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v7}, Louc;->e(Loua;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 118
    .line 119
    .line 120
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 121
    :try_start_3
    iget-object v1, p0, Lowj;->u:Lowr;

    .line 122
    .line 123
    iget-object v0, v0, Logw;->a:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v0, Lowv;

    .line 126
    .line 127
    invoke-virtual {v1, v0}, Lowr;->a(Lowv;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :catch_0
    move-exception v0

    .line 132
    :try_start_4
    invoke-virtual {p0, v0}, Lowj;->d(Ljava/io/IOException;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 133
    .line 134
    .line 135
    :goto_1
    monitor-exit v2

    .line 136
    if-eqz v8, :cond_2

    .line 137
    .line 138
    :goto_2
    array-length p0, v8

    .line 139
    if-ge v3, p0, :cond_2

    .line 140
    .line 141
    aget-object p0, v8, v3

    .line 142
    .line 143
    monitor-enter p0

    .line 144
    :try_start_5
    invoke-virtual {p0, v4, v5}, Lowq;->d(J)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 145
    .line 146
    .line 147
    monitor-exit p0

    .line 148
    add-int/lit8 v3, v3, 0x1

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :catchall_0
    move-exception v0

    .line 152
    monitor-exit p0

    .line 153
    throw v0

    .line 154
    :cond_2
    const-wide/16 v0, -0x1

    .line 155
    .line 156
    return-wide v0

    .line 157
    :catchall_1
    move-exception v0

    .line 158
    :try_start_6
    monitor-exit p0

    .line 159
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 160
    :catchall_2
    move-exception p0

    .line 161
    monitor-exit v2

    .line 162
    throw p0
    .line 163
    .line 164
.end method
