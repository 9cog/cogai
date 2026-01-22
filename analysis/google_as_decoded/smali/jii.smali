.class public final synthetic Ljii;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljim;


# direct methods
.method public synthetic constructor <init>(Ljim;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljii;->a:Ljim;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Ljhk;

    .line 2
    .line 3
    new-instance v0, Lnfq;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, v1, v1}, Lnfq;-><init>([B[B)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Landroid/os/StrictMode;->getThreadPolicy()Landroid/os/StrictMode$ThreadPolicy;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 14
    .line 15
    invoke-direct {v3, v2}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3}, Landroid/os/StrictMode$ThreadPolicy$Builder;->permitDiskWrites()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-static {v3}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Ljii;->a:Ljim;

    .line 30
    .line 31
    :try_start_0
    sget-object v3, Ljim;->a:Ljava/lang/Object;

    .line 32
    .line 33
    monitor-enter v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 34
    :try_start_1
    iget-object v4, p0, Ljim;->e:Llab;

    .line 35
    .line 36
    invoke-interface {v4}, Llab;->a()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Lnzn;

    .line 41
    .line 42
    iget-object v5, p0, Ljim;->f:Landroid/net/Uri;

    .line 43
    .line 44
    iget-object v6, p1, Ljhk;->c:Ljhi;

    .line 45
    .line 46
    if-nez v6, :cond_0

    .line 47
    .line 48
    sget-object v6, Ljhi;->a:Ljhi;

    .line 49
    .line 50
    :cond_0
    new-instance v7, Ljyv;

    .line 51
    .line 52
    invoke-direct {v7, v6}, Ljyv;-><init>(Lmpk;)V

    .line 53
    .line 54
    .line 55
    const/4 v6, 0x1

    .line 56
    new-array v8, v6, [Lnfq;

    .line 57
    .line 58
    const/4 v9, 0x0

    .line 59
    aput-object v0, v8, v9

    .line 60
    .line 61
    iput-object v8, v7, Ljyv;->a:[Lnfq;

    .line 62
    .line 63
    invoke-virtual {v4, v5, v7}, Lnzn;->j(Landroid/net/Uri;Ljxh;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    iget-object v4, p1, Ljhk;->c:Ljhi;

    .line 67
    .line 68
    if-nez v4, :cond_1

    .line 69
    .line 70
    sget-object v4, Ljhi;->a:Ljhi;

    .line 71
    .line 72
    :cond_1
    iput-object v4, p0, Ljim;->g:Ljhi;

    .line 73
    .line 74
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 75
    :try_start_2
    sget-object v3, Ljim;->b:Ljava/lang/Object;

    .line 76
    .line 77
    monitor-enter v3
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 78
    :try_start_3
    iget-object v4, p0, Ljim;->e:Llab;

    .line 79
    .line 80
    invoke-interface {v4}, Llab;->a()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, Lnzn;

    .line 85
    .line 86
    iget-object v5, p0, Ljim;->h:Landroid/net/Uri;

    .line 87
    .line 88
    iget-object v7, p1, Ljhk;->d:Ljhj;

    .line 89
    .line 90
    if-nez v7, :cond_2

    .line 91
    .line 92
    sget-object v7, Ljhj;->a:Ljhj;

    .line 93
    .line 94
    :cond_2
    new-instance v8, Ljyv;

    .line 95
    .line 96
    invoke-direct {v8, v7}, Ljyv;-><init>(Lmpk;)V

    .line 97
    .line 98
    .line 99
    new-array v6, v6, [Lnfq;

    .line 100
    .line 101
    aput-object v0, v6, v9

    .line 102
    .line 103
    iput-object v6, v8, Ljyv;->a:[Lnfq;

    .line 104
    .line 105
    invoke-virtual {v4, v5, v8}, Lnzn;->j(Landroid/net/Uri;Ljxh;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    iget-object p1, p1, Ljhk;->d:Ljhj;

    .line 109
    .line 110
    if-nez p1, :cond_3

    .line 111
    .line 112
    sget-object p1, Ljhj;->a:Ljhj;

    .line 113
    .line 114
    :cond_3
    iput-object p1, p0, Ljim;->i:Ljhj;

    .line 115
    .line 116
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 117
    invoke-static {v2}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 118
    .line 119
    .line 120
    return-object v1

    .line 121
    :catchall_0
    move-exception p0

    .line 122
    :try_start_4
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 123
    :try_start_5
    throw p0
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 124
    :catchall_1
    move-exception p0

    .line 125
    :try_start_6
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 126
    :try_start_7
    throw p0
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 127
    :catchall_2
    move-exception p0

    .line 128
    goto :goto_0

    .line 129
    :catch_0
    move-exception p0

    .line 130
    :try_start_8
    new-instance p1, Ljava/lang/RuntimeException;

    .line 131
    .line 132
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 133
    .line 134
    .line 135
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 136
    :goto_0
    invoke-static {v2}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 137
    .line 138
    .line 139
    throw p0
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
