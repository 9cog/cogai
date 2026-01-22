.class public Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiSuperpacksService;
.super Lepd;
.source "PG"


# instance fields
.field public a:Lnco;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lepd;-><init>()V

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
.method protected final a()Likf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiSuperpacksService;->a:Lnco;

    .line 2
    .line 3
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Likf;

    .line 8
    .line 9
    return-object p0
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

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiSuperpacksService;->a()Likf;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "captions_v1"

    .line 6
    .line 7
    const-wide/32 v1, 0x19000000

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0, v1, v2}, Likf;->j(Ljava/lang/String;J)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-virtual {p1, v0, v1}, Likf;->i(Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Liko;

    .line 18
    .line 19
    const/16 v1, 0xc8

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v0, v1, v2}, Liko;-><init>(II)V

    .line 23
    .line 24
    .line 25
    const-string v1, "captions_v1"

    .line 26
    .line 27
    invoke-virtual {p1, v1, v0}, Likf;->h(Ljava/lang/String;Likz;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Liko;

    .line 31
    .line 32
    const/16 v1, 0x64

    .line 33
    .line 34
    invoke-direct {v0, v1, v2}, Liko;-><init>(II)V

    .line 35
    .line 36
    .line 37
    sget-object v1, Lilj;->a:Llph;

    .line 38
    .line 39
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v2, "Superpacks.java"

    .line 44
    .line 45
    const-string v3, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 46
    .line 47
    const-string v4, "setBaseGcPriority"

    .line 48
    .line 49
    const/16 v5, 0x14b

    .line 50
    .line 51
    invoke-interface {v1, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Llpe;

    .line 56
    .line 57
    const-string v2, "Setting base GC priority for %s to %s"

    .line 58
    .line 59
    const-string v3, "captions_v1"

    .line 60
    .line 61
    invoke-interface {v1, v2, v3, v0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p1, Likf;->e:Lips;

    .line 65
    .line 66
    iget-object v1, p1, Lips;->b:Ljava/lang/Object;

    .line 67
    .line 68
    const-string v2, "captions_v1"

    .line 69
    .line 70
    monitor-enter v1

    .line 71
    :try_start_0
    iget-object p1, p1, Lips;->k:Ljava/util/Map;

    .line 72
    .line 73
    invoke-interface {p1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    invoke-virtual {p0}, Liws;->a()Likf;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object p1, p1, Likf;->i:Lilm;

    .line 82
    .line 83
    iget-object v0, p0, Liws;->d:Lpac;

    .line 84
    .line 85
    invoke-interface {p1, v0}, Lilk;->a(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    new-instance p1, Landroid/os/RemoteCallbackList;

    .line 89
    .line 90
    invoke-direct {p1}, Landroid/os/RemoteCallbackList;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object p1, p0, Liws;->b:Landroid/os/RemoteCallbackList;

    .line 94
    .line 95
    iget-object p0, p0, Liws;->c:Livz;

    .line 96
    .line 97
    return-object p0

    .line 98
    :catchall_0
    move-exception p0

    .line 99
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    throw p0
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
