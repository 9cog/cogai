.class final Loxv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lotk;


# instance fields
.field final synthetic a:Loxw;

.field private b:Z


# direct methods
.method public constructor <init>(Loxw;)V
    .locals 0

    .line 1
    iput-object p1, p0, Loxv;->a:Loxw;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final a(Lovb;)Lots;
    .locals 3

    .line 1
    iget-object v0, p0, Loxv;->a:Loxw;

    .line 2
    .line 3
    iget-object v0, v0, Loxw;->f:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Loxv;->a:Loxw;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    iput-boolean v2, v1, Loxw;->h:Z

    .line 10
    .line 11
    invoke-virtual {p1}, Lovb;->b()Loup;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v2, v2, Loup;->a:Lotv;

    .line 16
    .line 17
    iget-object v2, v2, Lotv;->b:Ljava/net/Proxy;

    .line 18
    .line 19
    iput-object v2, v1, Loxw;->i:Ljava/net/Proxy;

    .line 20
    .line 21
    invoke-virtual {p1}, Lovb;->b()Loup;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v2, v2, Loup;->d:Lotg;

    .line 26
    .line 27
    iput-object v2, v1, Loxw;->j:Lotg;

    .line 28
    .line 29
    iget-object v1, v1, Loxw;->f:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 32
    .line 33
    .line 34
    :goto_0
    :try_start_1
    iget-boolean v1, p0, Loxv;->b:Z

    .line 35
    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    iget-object v1, p0, Loxv;->a:Loxw;

    .line 39
    .line 40
    iget-object v1, v1, Loxw;->f:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    iget-object v0, p1, Lovb;->b:Lotp;

    .line 48
    .line 49
    iget-object v1, v0, Lotp;->d:Lotq;

    .line 50
    .line 51
    instance-of v2, v1, Loxy;

    .line 52
    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    check-cast v1, Loxy;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Loxy;->d(Lotp;)Lotp;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    :cond_1
    invoke-virtual {p1, v0}, Lovb;->a(Lotp;)Lots;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object v0, p0, Loxv;->a:Loxw;

    .line 66
    .line 67
    iget-object v1, v0, Loxw;->f:Ljava/lang/Object;

    .line 68
    .line 69
    monitor-enter v1

    .line 70
    :try_start_3
    iget-object p0, p0, Loxv;->a:Loxw;

    .line 71
    .line 72
    iput-object p1, p0, Loxw;->g:Lots;

    .line 73
    .line 74
    iget-object v0, p1, Lots;->a:Lotp;

    .line 75
    .line 76
    iget-object v0, v0, Lotp;->a:Lotj;

    .line 77
    .line 78
    invoke-virtual {v0}, Lotj;->g()Ljava/net/URL;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {p0, v0}, Loxw;->b(Loxw;Ljava/net/URL;)V

    .line 83
    .line 84
    .line 85
    monitor-exit v1

    .line 86
    return-object p1

    .line 87
    :catchall_0
    move-exception p0

    .line 88
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 89
    throw p0

    .line 90
    :catch_0
    :try_start_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 95
    .line 96
    .line 97
    new-instance p0, Ljava/io/InterruptedIOException;

    .line 98
    .line 99
    invoke-direct {p0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 100
    .line 101
    .line 102
    throw p0

    .line 103
    :catchall_1
    move-exception p0

    .line 104
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 105
    throw p0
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

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Loxv;->a:Loxw;

    .line 2
    .line 3
    iget-object v0, v0, Loxw;->f:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    const/4 v1, 0x1

    .line 7
    :try_start_0
    iput-boolean v1, p0, Loxv;->b:Z

    .line 8
    .line 9
    iget-object p0, p0, Loxv;->a:Loxw;

    .line 10
    .line 11
    iget-object p0, p0, Loxw;->f:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 14
    .line 15
    .line 16
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p0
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
.end method
