.class final Lcyb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field final synthetic a:Lcyc;

.field private b:Lcxi;


# direct methods
.method public constructor <init>(Lcyc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcyb;->a:Lcyc;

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
    sget-object p1, Lcyc;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Llpe;

    .line 8
    .line 9
    const-string v0, "onServiceConnected"

    .line 10
    .line 11
    const/16 v1, 0xc0

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl$SessionServiceConnection"

    .line 14
    .line 15
    const-string v3, "SessionServiceBindingImpl.java"

    .line 16
    .line 17
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llpe;

    .line 22
    .line 23
    const-string v0, "SessionServiceBinding::onServiceConnected(): Connected to service"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    if-nez p2, :cond_0

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string p1, "com.google.android.apps.miphone.aiai.captions.sessionservice.ISessionService"

    .line 33
    .line 34
    invoke-interface {p2, p1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    instance-of v0, p1, Lcxi;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    check-cast p1, Lcxi;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance p1, Lcxg;

    .line 46
    .line 47
    invoke-direct {p1, p2}, Lcxg;-><init>(Landroid/os/IBinder;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iput-object p1, p0, Lcyb;->b:Lcxi;

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    iget-object p0, p0, Lcyb;->a:Lcyc;

    .line 55
    .line 56
    iget-object p0, p0, Lcyc;->d:Lmbc;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    iget-object p1, p0, Lcyb;->a:Lcyc;

    .line 63
    .line 64
    new-instance p2, Lcxp;

    .line 65
    .line 66
    const-string v0, "onServiceConnected(): Unable to connect to the service!"

    .line 67
    .line 68
    invoke-direct {p2, v0}, Lcxp;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p1, Lcyc;->d:Lmbc;

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Lmbc;->n(Ljava/lang/Throwable;)Z

    .line 74
    .line 75
    .line 76
    iget-object p0, p0, Lcyb;->a:Lcyc;

    .line 77
    .line 78
    const/4 p1, 0x0

    .line 79
    iput-boolean p1, p0, Lcyc;->h:Z

    .line 80
    .line 81
    return-void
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
    iget-object p1, p0, Lcyb;->b:Lcxi;

    .line 2
    .line 3
    const-string v0, "onServiceDisconnected"

    .line 4
    .line 5
    const-string v1, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl$SessionServiceConnection"

    .line 6
    .line 7
    const-string v2, "SessionServiceBindingImpl.java"

    .line 8
    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, Lcyb;->a:Lcyc;

    .line 12
    .line 13
    iget-object p1, p1, Lcyc;->d:Lmbc;

    .line 14
    .line 15
    invoke-virtual {p1}, Lmbc;->isDone()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p0, Lcyc;->a:Llph;

    .line 23
    .line 24
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Llpe;

    .line 29
    .line 30
    const/16 p1, 0xd4

    .line 31
    .line 32
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Llpe;

    .line 37
    .line 38
    const-string p1, "SessionServiceBinding::onServiceDisconnected(): Redundant callback - skipping."

    .line 39
    .line 40
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    :goto_0
    sget-object p1, Lcyc;->a:Llph;

    .line 45
    .line 46
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Llpe;

    .line 51
    .line 52
    const/16 v3, 0xd9

    .line 53
    .line 54
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Llpe;

    .line 59
    .line 60
    iget-object v0, p0, Lcyb;->b:Lcxi;

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v0, 0x0

    .line 67
    :goto_1
    const-string v1, "SessionServiceBinding::onServiceDisconnected(): Disconnected from the service. Connection active: \'%s\'"

    .line 68
    .line 69
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcyb;->a:Lcyc;

    .line 77
    .line 78
    invoke-virtual {p1}, Lcyc;->b()V

    .line 79
    .line 80
    .line 81
    iget-object p0, p0, Lcyb;->a:Lcyc;

    .line 82
    .line 83
    iget-object p0, p0, Lcyc;->i:Lpac;

    .line 84
    .line 85
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p0, Lddi;

    .line 88
    .line 89
    invoke-virtual {p0}, Lddi;->b()V

    .line 90
    .line 91
    .line 92
    return-void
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
    .line 174
.end method
