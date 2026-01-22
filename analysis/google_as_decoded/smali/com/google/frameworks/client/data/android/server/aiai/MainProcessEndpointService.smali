.class public final Lcom/google/frameworks/client/data/android/server/aiai/MainProcessEndpointService;
.super Lmcd;
.source "PG"


# instance fields
.field public a:Lmbx;

.field public b:Lnkv;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lmcd;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lmcd;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/frameworks/client/data/android/server/aiai/MainProcessEndpointService;->a:Lmbx;

    .line 5
    .line 6
    iget-object p0, p0, Lmbx;->d:Lnkt;

    .line 7
    .line 8
    iget-object p0, p0, Lnkt;->a:Landroid/os/IBinder;

    .line 9
    .line 10
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p0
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

.method public final onCreate()V
    .locals 5

    .line 1
    invoke-super {p0}, Lmcd;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/google/frameworks/client/data/android/server/aiai/MainProcessEndpointService;->a:Lmbx;

    .line 10
    .line 11
    new-instance v2, Lpar;

    .line 12
    .line 13
    invoke-static {v0}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {v2, v0}, Lpar;-><init>(Llgy;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/google/frameworks/client/data/android/server/aiai/MainProcessEndpointService;->b:Lnkv;

    .line 21
    .line 22
    invoke-static {}, Lhud;->a()V

    .line 23
    .line 24
    .line 25
    iget-object v0, v1, Lmbx;->a:Labe;

    .line 26
    .line 27
    invoke-static {v0}, Lnko;->b(Landroid/content/Context;)Lnko;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v3, v1, Lmbx;->d:Lnkt;

    .line 32
    .line 33
    new-instance v4, Lnks;

    .line 34
    .line 35
    invoke-direct {v4, v0, v3}, Lnks;-><init>(Lnko;Lnkt;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, v4, Lnks;->b:Lnlg;

    .line 39
    .line 40
    iput-object v2, v0, Lnlg;->e:Ljava/lang/Object;

    .line 41
    .line 42
    const-string v2, "inboundParcelablePolicy"

    .line 43
    .line 44
    invoke-static {p0, v2}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object p0, v0, Lnlg;->f:Ljava/lang/Object;

    .line 48
    .line 49
    iget-object p0, v1, Lmbx;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 50
    .line 51
    invoke-virtual {v4, p0}, Lnhd;->b(Ljava/util/concurrent/Executor;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, v1, Lmbx;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 55
    .line 56
    iget-object v0, v4, Lnks;->b:Lnlg;

    .line 57
    .line 58
    new-instance v2, Lnqu;

    .line 59
    .line 60
    const-string v3, "scheduledExecutorService"

    .line 61
    .line 62
    invoke-static {p0, v3}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-direct {v2, p0}, Lnqu;-><init>(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iput-object v2, v0, Lnlg;->d:Ljava/lang/Object;

    .line 69
    .line 70
    iget-object p0, v1, Lmbx;->c:Lnhf;

    .line 71
    .line 72
    invoke-virtual {v4, p0}, Lnhd;->c(Lnhf;)V

    .line 73
    .line 74
    .line 75
    new-instance p0, Lngx;

    .line 76
    .line 77
    invoke-direct {p0}, Lngx;-><init>()V

    .line 78
    .line 79
    .line 80
    iget-object v0, v4, Lnks;->a:Lnxd;

    .line 81
    .line 82
    iput-object p0, v0, Lnxd;->j:Lngx;

    .line 83
    .line 84
    invoke-static {}, Lngg;->a()Lngg;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    iput-object p0, v0, Lnxd;->k:Lngg;

    .line 89
    .line 90
    invoke-virtual {v4}, Lnhd;->a()Lnju;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    :try_start_0
    move-object v0, p0

    .line 95
    check-cast v0, Lnxa;

    .line 96
    .line 97
    invoke-virtual {v0}, Lnxa;->e()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    .line 99
    .line 100
    iget-object v0, v1, Lmbx;->a:Labe;

    .line 101
    .line 102
    invoke-virtual {v0}, Labe;->J()Laaz;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0, p0}, Lnxl;->p(Laaz;Lnju;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :catch_0
    move-exception p0

    .line 111
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 112
    .line 113
    iget-object v1, v1, Lmbx;->a:Labe;

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const-string v2, "Failed to start Server for Endpoint Service "

    .line 128
    .line 129
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    throw v0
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
