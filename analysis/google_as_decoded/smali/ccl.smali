.class final Lccl;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# instance fields
.field final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lccl;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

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
    .locals 8

    .line 1
    const-string p1, "com.google.android.apps.miphone.aiai.captions.DISMISS_ONBOARDING"

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lccl;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 17
    .line 18
    new-instance p1, Lccj;

    .line 19
    .line 20
    invoke-direct {p1}, Lccj;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0, v0, p1}, Ldhw;->f(ILjava/util/function/Supplier;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v1, "com.google.android.apps.miphone.aiai.captions.DISMISS_CAPTIONS"

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    const/4 v1, 0x2

    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    iget-object p1, p0, Lccl;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->q:Lcxm;

    .line 43
    .line 44
    check-cast p1, Lcyh;

    .line 45
    .line 46
    iput v1, p1, Lcyh;->j:I

    .line 47
    .line 48
    iget-object p0, p0, Lccl;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 49
    .line 50
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->h:Lcot;

    .line 51
    .line 52
    const-string p1, "User dismissed captions"

    .line 53
    .line 54
    invoke-interface {p0, p1}, Lcot;->h(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v2, "com.google.android.apps.miphone.aiai.captions.DISMISS_CALL_CONFIRMATION"

    .line 63
    .line 64
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    const-string p1, "extra_call_confirmation_action_enable"

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-virtual {p2, p1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    const-string v3, "extra_call_confirmation_action_dont_ask_again"

    .line 78
    .line 79
    invoke-virtual {p2, v3, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    sget-object v3, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 84
    .line 85
    invoke-virtual {v3}, Llns;->e()Lloq;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    check-cast v3, Llpe;

    .line 90
    .line 91
    const-string v4, "onReceive"

    .line 92
    .line 93
    const/16 v5, 0x19c

    .line 94
    .line 95
    const-string v6, "com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService$3"

    .line 96
    .line 97
    const-string v7, "CaptionsForegroundService.java"

    .line 98
    .line 99
    invoke-interface {v3, v6, v4, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Llpe;

    .line 104
    .line 105
    const-string v4, "CaptionsForegroundService::onReceive(): Dismiss confirmation dialog. shouldEnable %s, dontAskAgain %s"

    .line 106
    .line 107
    invoke-interface {v3, v4, p1, p2}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 108
    .line 109
    .line 110
    if-eqz p1, :cond_2

    .line 111
    .line 112
    iget-object p0, p0, Lccl;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 113
    .line 114
    invoke-static {p0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    new-instance p1, Lcck;

    .line 118
    .line 119
    invoke-direct {p1, p0, v2}, Lcck;-><init>(Ljava/lang/Object;I)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v0, p2, p1}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->f(ZZLjava/lang/Runnable;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_2
    iget-object p1, p0, Lccl;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 127
    .line 128
    new-instance v0, Lcck;

    .line 129
    .line 130
    invoke-direct {v0, p0, v1}, Lcck;-><init>(Ljava/lang/Object;I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v2, p2, v0}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->f(ZZLjava/lang/Runnable;)V

    .line 134
    .line 135
    .line 136
    :cond_3
    return-void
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
