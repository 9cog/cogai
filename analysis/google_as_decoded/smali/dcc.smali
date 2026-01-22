.class final Ldcc;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# instance fields
.field final synthetic a:Ldce;


# direct methods
.method public constructor <init>(Ldce;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldcc;->a:Ldce;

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
    .locals 3

    .line 1
    iget-object p0, p0, Ldcc;->a:Ldce;

    .line 2
    .line 3
    iget-object p1, p0, Ldce;->c:Lchv;

    .line 4
    .line 5
    invoke-static {p1}, Lchv;->a(Lchv;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const-string p2, "onScreenOffEvent"

    .line 10
    .line 11
    const-string v0, "com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl"

    .line 12
    .line 13
    const-string v1, "CaptionsTeardownImpl.java"

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Ldce;->b:Landroid/os/PowerManager;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/os/PowerManager;->isInteractive()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    sget-object p0, Ldce;->a:Llph;

    .line 28
    .line 29
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const/16 p1, 0xb2

    .line 36
    .line 37
    invoke-interface {p0, v0, p2, p1, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Llpe;

    .line 42
    .line 43
    const-string p1, "onScreenOffEvent(): Received screen off device is interactive"

    .line 44
    .line 45
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    sget-object p1, Ldce;->a:Llph;

    .line 50
    .line 51
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Llpe;

    .line 56
    .line 57
    const/16 v2, 0xb6

    .line 58
    .line 59
    invoke-interface {p1, v0, p2, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Llpe;

    .line 64
    .line 65
    const-string p2, "onScreenOffEvent(): Screen is off, closing captions"

    .line 66
    .line 67
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Ldce;->e()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    sget-object p0, Ldce;->a:Llph;

    .line 75
    .line 76
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Llpe;

    .line 81
    .line 82
    const/16 p1, 0xab

    .line 83
    .line 84
    invoke-interface {p0, v0, p2, p1, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Llpe;

    .line 89
    .line 90
    const-string p1, "onScreenOffEvent(): Received screen off, NOT turning off captions during an active call."

    .line 91
    .line 92
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-void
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
