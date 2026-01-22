.class final Lddb;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# instance fields
.field final synthetic a:Lddf;


# direct methods
.method public constructor <init>(Lddf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lddb;->a:Lddf;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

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
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5

    .line 1
    iget-object p0, p0, Lddb;->a:Lddf;

    .line 2
    .line 3
    iget-object p1, p0, Lddf;->d:Lcfb;

    .line 4
    .line 5
    invoke-interface {p1}, Lcfb;->a()Lcfd;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, "onUserPresentEvent"

    .line 10
    .line 11
    const-string v0, "com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl"

    .line 12
    .line 13
    const-string v1, "CaptionsTriggerImpl.java"

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    sget-object p0, Lddf;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    const/16 p1, 0x1ce

    .line 26
    .line 27
    invoke-interface {p0, v0, p2, p1, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llpe;

    .line 32
    .line 33
    const-string p1, "onUserPresentEvent(): Screen is turned on but there is no active stream."

    .line 34
    .line 35
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    iget-object v2, p1, Lcfd;->b:Lchv;

    .line 40
    .line 41
    invoke-static {v2}, Lchv;->a(Lchv;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    sget-object p0, Lddf;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Llpe;

    .line 54
    .line 55
    const/16 p1, 0x1d5

    .line 56
    .line 57
    invoke-interface {p0, v0, p2, p1, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Llpe;

    .line 62
    .line 63
    const-string p1, "onUserPresentEvent(): Screen turned on and phone unlocked during a voice or voip call - NOT restarting captions"

    .line 64
    .line 65
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    invoke-virtual {p0, p1}, Lddf;->h(Lcfd;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    const/4 v3, 0x0

    .line 74
    if-eqz v2, :cond_2

    .line 75
    .line 76
    sget-object v2, Lddf;->a:Llph;

    .line 77
    .line 78
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Llpe;

    .line 83
    .line 84
    const/16 v4, 0x1da

    .line 85
    .line 86
    invoke-interface {v2, v0, p2, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Llpe;

    .line 91
    .line 92
    const-string v0, "onUserPresentEvent(): Screen turned on and phone unlocked - starting Captions"

    .line 93
    .line 94
    invoke-interface {p2, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-boolean p2, p0, Lddf;->l:Z

    .line 98
    .line 99
    invoke-virtual {p0, p2, v3, p1}, Lddf;->d(ZZLcfd;)V

    .line 100
    .line 101
    .line 102
    iput-boolean v3, p0, Lddf;->l:Z

    .line 103
    .line 104
    return-void

    .line 105
    :cond_2
    iget-boolean p1, p0, Lddf;->l:Z

    .line 106
    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    sget-object p1, Lddf;->a:Llph;

    .line 110
    .line 111
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Llpe;

    .line 116
    .line 117
    const/16 v2, 0x1e0

    .line 118
    .line 119
    invoke-interface {p1, v0, p2, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, Llpe;

    .line 124
    .line 125
    const-string p2, "onUserPresentEvent(): Screen turned on and phone unlocked - show onboarding"

    .line 126
    .line 127
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Lddf;->e()V

    .line 131
    .line 132
    .line 133
    iput-boolean v3, p0, Lddf;->l:Z

    .line 134
    .line 135
    return-void

    .line 136
    :cond_3
    sget-object p0, Lddf;->a:Llph;

    .line 137
    .line 138
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Llpe;

    .line 143
    .line 144
    const/16 p1, 0x1e5

    .line 145
    .line 146
    invoke-interface {p0, v0, p2, p1, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    check-cast p0, Llpe;

    .line 151
    .line 152
    const-string p1, "onUserPresentEvent(): Screen turned on but not eligible to start Captions"

    .line 153
    .line 154
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    return-void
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
