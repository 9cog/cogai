.class final Liwt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field final synthetic a:Liwu;


# direct methods
.method public constructor <init>(Liwu;)V
    .locals 0

    .line 1
    iput-object p1, p0, Liwt;->a:Liwu;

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
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 4

    .line 1
    sget-object p1, Lilj;->e:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "SuperpacksServiceClient.java"

    .line 8
    .line 9
    const-string v1, "com/google/android/libraries/micore/superpacks/service/SuperpacksServiceClient$1"

    .line 10
    .line 11
    const-string v2, "onServiceConnected"

    .line 12
    .line 13
    const/16 v3, 0x2c

    .line 14
    .line 15
    invoke-interface {p1, v1, v2, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string v0, "Connected to Superpacks Service"

    .line 22
    .line 23
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Liwt;->a:Liwu;

    .line 27
    .line 28
    monitor-enter p1

    .line 29
    :try_start_0
    iget-object p0, p0, Liwt;->a:Liwu;

    .line 30
    .line 31
    iget-object p0, p0, Liwu;->a:Lmbc;

    .line 32
    .line 33
    if-eqz p0, :cond_2

    .line 34
    .line 35
    if-nez p2, :cond_0

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const-string v0, "com.google.android.libraries.micore.superpacks.service.ISuperpacksService"

    .line 40
    .line 41
    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    instance-of v1, v0, Liwa;

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    move-object p2, v0

    .line 50
    check-cast p2, Liwa;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    new-instance v0, Livy;

    .line 54
    .line 55
    invoke-direct {v0, p2}, Livy;-><init>(Landroid/os/IBinder;)V

    .line 56
    .line 57
    .line 58
    move-object p2, v0

    .line 59
    :goto_0
    invoke-virtual {p0, p2}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    sget-object p0, Lilj;->e:Llph;

    .line 64
    .line 65
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Llpe;

    .line 70
    .line 71
    const-string p2, "com/google/android/libraries/micore/superpacks/service/SuperpacksServiceClient$1"

    .line 72
    .line 73
    const-string v0, "onServiceConnected"

    .line 74
    .line 75
    const-string v1, "SuperpacksServiceClient.java"

    .line 76
    .line 77
    const/16 v2, 0x34

    .line 78
    .line 79
    invoke-interface {p0, p2, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Llpe;

    .line 84
    .line 85
    const-string p2, "Superpacks service is connected, but there is no future to return the service handle"

    .line 86
    .line 87
    invoke-interface {p0, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :goto_1
    monitor-exit p1

    .line 91
    return-void

    .line 92
    :catchall_0
    move-exception p0

    .line 93
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    throw p0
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

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 4

    .line 1
    sget-object p1, Lilj;->e:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "SuperpacksServiceClient.java"

    .line 8
    .line 9
    const-string v1, "com/google/android/libraries/micore/superpacks/service/SuperpacksServiceClient$1"

    .line 10
    .line 11
    const-string v2, "onServiceDisconnected"

    .line 12
    .line 13
    const/16 v3, 0x3d

    .line 14
    .line 15
    invoke-interface {p1, v1, v2, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string v0, "Disconnected from Superpacks Service"

    .line 22
    .line 23
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Liwt;->a:Liwu;

    .line 27
    .line 28
    monitor-enter p1

    .line 29
    :try_start_0
    iget-object p0, p0, Liwt;->a:Liwu;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Liwu;->a:Lmbc;

    .line 33
    .line 34
    monitor-exit p1

    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    throw p0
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
