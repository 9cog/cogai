.class public final synthetic Lcze;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcze;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;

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
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Llpe;

    .line 8
    .line 9
    const-string p2, "downloadClicked"

    .line 10
    .line 11
    const/16 v0, 0x2c6

    .line 12
    .line 13
    const-string v1, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity"

    .line 14
    .line 15
    const-string v2, "CaptionsSettingsActivity.java"

    .line 16
    .line 17
    invoke-interface {p1, v1, p2, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llpe;

    .line 22
    .line 23
    const-string p2, "downloadClicked(): triggering foreground download"

    .line 24
    .line 25
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcze;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;

    .line 29
    .line 30
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->E:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    .line 32
    const/4 p2, 0x1

    .line 33
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->I:Lcyq;

    .line 37
    .line 38
    new-instance p2, Lpac;

    .line 39
    .line 40
    invoke-direct {p2, p0}, Lpac;-><init>(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p1, Lcyq;->b:Labl;

    .line 44
    .line 45
    sget-object v1, Lcyp;->b:Lcyp;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Labl;->i(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Lckz;->a:Llph;

    .line 51
    .line 52
    const-class v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;

    .line 53
    .line 54
    new-instance v1, Landroid/content/Intent;

    .line 55
    .line 56
    invoke-direct {v1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 60
    .line 61
    .line 62
    invoke-static {p0}, Lckz;->a(Landroid/content/Context;)Lman;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Lcyk;

    .line 71
    .line 72
    invoke-direct {v1, p1, p0}, Lcyk;-><init>(Lcyq;Landroid/content/Context;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, p1, Lcyq;->c:Ljava/util/concurrent/ExecutorService;

    .line 76
    .line 77
    invoke-static {v0, v1, p0}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    new-instance v0, Lcyl;

    .line 82
    .line 83
    invoke-direct {v0}, Lcyl;-><init>()V

    .line 84
    .line 85
    .line 86
    iget-object v1, p1, Lcyq;->c:Ljava/util/concurrent/ExecutorService;

    .line 87
    .line 88
    const-class v2, Ljava/lang/Throwable;

    .line 89
    .line 90
    invoke-static {p0, v2, v0, v1}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    new-instance v0, Lcyn;

    .line 95
    .line 96
    invoke-direct {v0, p1, p2}, Lcyn;-><init>(Lcyq;Lpac;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p1, Lcyq;->c:Ljava/util/concurrent/ExecutorService;

    .line 100
    .line 101
    invoke-static {p0, v0, p1}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 102
    .line 103
    .line 104
    return-void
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
