.class public final Lcli;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# instance fields
.field private final a:Lcfb;

.field private final b:Lcot;

.field private final c:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lcot;Lcfb;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcli;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    iput-object p1, p0, Lcli;->b:Lcot;

    .line 13
    .line 14
    iput-object p2, p0, Lcli;->a:Lcfb;

    .line 15
    .line 16
    return-void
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
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const v0, 0xe98bfe6

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eq p2, v0, :cond_2

    .line 18
    .line 19
    const v0, 0xf5d1132

    .line 20
    .line 21
    .line 22
    if-eq p2, v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const-string p2, "android.intent.action.DREAMING_STOPPED"

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_3

    .line 32
    .line 33
    move p2, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const-string p2, "android.intent.action.DREAMING_STARTED"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    move p2, v2

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    const/4 p2, -0x1

    .line 46
    :goto_1
    const-string v0, "onReceive"

    .line 47
    .line 48
    const-string v3, "com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsPersistentReceivers$CaptionsDreamingBroadcastReceiver"

    .line 49
    .line 50
    const-string v4, "CaptionsPersistentReceivers.java"

    .line 51
    .line 52
    if-eqz p2, :cond_6

    .line 53
    .line 54
    if-eq p2, v1, :cond_4

    .line 55
    .line 56
    sget-object p0, Lclk;->a:Llph;

    .line 57
    .line 58
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Llpe;

    .line 63
    .line 64
    const/16 p2, 0x45

    .line 65
    .line 66
    invoke-interface {p0, v3, v0, p2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Llpe;

    .line 71
    .line 72
    const-string p2, "onReceive(): Unexpected action \'%s\'"

    .line 73
    .line 74
    invoke-interface {p0, p2, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_4
    iget-object p1, p0, Lcli;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_5

    .line 85
    .line 86
    iget-object p0, p0, Lcli;->b:Lcot;

    .line 87
    .line 88
    const-string p1, "Exited dreaming state"

    .line 89
    .line 90
    invoke-interface {p0, p1, v2}, Lcot;->k(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    :cond_5
    :goto_2
    return-void

    .line 94
    :cond_6
    iget-object p1, p0, Lcli;->b:Lcot;

    .line 95
    .line 96
    invoke-interface {p1}, Lcot;->e()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_8

    .line 101
    .line 102
    iget-object p1, p0, Lcli;->a:Lcfb;

    .line 103
    .line 104
    invoke-interface {p1}, Lcfb;->b()Lchv;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-static {p1}, Lchv;->a(Lchv;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_7

    .line 113
    .line 114
    sget-object p0, Lclk;->a:Llph;

    .line 115
    .line 116
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Llpe;

    .line 121
    .line 122
    const/16 p1, 0x34

    .line 123
    .line 124
    invoke-interface {p0, v3, v0, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    check-cast p0, Llpe;

    .line 129
    .line 130
    const-string p1, "onReceive(): during a call, ignoring dreaming state captions turn off request."

    .line 131
    .line 132
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_7
    iget-object p1, p0, Lcli;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 137
    .line 138
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 139
    .line 140
    .line 141
    iget-object p0, p0, Lcli;->b:Lcot;

    .line 142
    .line 143
    const-string p1, "Entered dreaming state"

    .line 144
    .line 145
    invoke-interface {p0, p1, v2}, Lcot;->i(Ljava/lang/String;Z)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_8
    iget-object p0, p0, Lcli;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 150
    .line 151
    invoke-virtual {p0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 152
    .line 153
    .line 154
    return-void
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
