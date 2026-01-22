.class public final Lcom/google/android/libraries/phenotype/client/stable/AccountRemovedBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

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
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 7

    .line 1
    const-string v0, "android.accounts.action.ACCOUNT_REMOVED"

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_4

    .line 14
    .line 15
    :cond_0
    const-string v0, "accountType"

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_8

    .line 22
    .line 23
    const-string v1, "com.google"

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    const-string v1, "com.google.work"

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    const-string v1, "cn.google"

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    const-string v1, "__logged_out_type"

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_8

    .line 54
    .line 55
    :cond_1
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    if-eqz p2, :cond_2

    .line 60
    .line 61
    const-string v0, "authAccount"

    .line 62
    .line 63
    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const/4 p2, 0x0

    .line 69
    :goto_0
    const-string v0, "AccountRemovedRecv"

    .line 70
    .line 71
    if-eqz p2, :cond_4

    .line 72
    .line 73
    const-string v1, "../"

    .line 74
    .line 75
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_3

    .line 80
    .line 81
    const-string v1, "/.."

    .line 82
    .line 83
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_3

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    const-string p0, "Got an invalid account name for P/H that includes \'..\':"

    .line 91
    .line 92
    const-string p1, ". Exiting."

    .line 93
    .line 94
    invoke-static {p2, p0, p1}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_4
    :goto_1
    invoke-static {}, Ljgz;->c()V

    .line 103
    .line 104
    .line 105
    invoke-static {p1}, Ljgz;->a(Landroid/content/Context;)Ljgz;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-nez v1, :cond_5

    .line 110
    .line 111
    const-string p0, "Did not set PhenotypeContext before Account Removed Broadcast. Exiting."

    .line 112
    .line 113
    invoke-static {v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_5
    invoke-virtual {p0}, Lcom/google/android/libraries/phenotype/client/stable/AccountRemovedBroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    const/4 v0, 0x2

    .line 122
    new-array v0, v0, [Lman;

    .line 123
    .line 124
    const/4 v2, 0x1

    .line 125
    if-eqz p2, :cond_6

    .line 126
    .line 127
    invoke-static {v1}, Ljhv;->b(Ljgz;)Lkas;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    new-instance v4, Ljhu;

    .line 132
    .line 133
    invoke-direct {v4, p2, v2}, Ljhu;-><init>(Ljava/lang/String;I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1}, Ljgz;->b()Lmar;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v3, v4, v5}, Lkas;->b(Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-static {v3}, Lmaf;->q(Lman;)Lmaf;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    new-instance v4, Ljht;

    .line 149
    .line 150
    invoke-direct {v4, v1, p2}, Ljht;-><init>(Ljgz;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljgz;->b()Lmar;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-static {v3, v4, v5}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    goto :goto_2

    .line 162
    :cond_6
    sget-object v3, Lmai;->a:Lman;

    .line 163
    .line 164
    :goto_2
    new-instance v4, Ljhm;

    .line 165
    .line 166
    invoke-direct {v4}, Ljhm;-><init>()V

    .line 167
    .line 168
    .line 169
    sget-object v5, Llzj;->a:Llzj;

    .line 170
    .line 171
    const-class v6, Ljava/io/IOException;

    .line 172
    .line 173
    invoke-static {v3, v6, v4, v5}, Llxz;->g(Lman;Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    const/4 v4, 0x0

    .line 178
    aput-object v3, v0, v4

    .line 179
    .line 180
    if-eqz p2, :cond_7

    .line 181
    .line 182
    invoke-virtual {v1}, Ljgz;->b()Lmar;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    new-instance v3, Ljhn;

    .line 187
    .line 188
    invoke-direct {v3, p1, p2}, Ljhn;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-interface {v1, v3}, Lmar;->a(Ljava/lang/Runnable;)Lman;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    goto :goto_3

    .line 196
    :cond_7
    sget-object p1, Lmai;->a:Lman;

    .line 197
    .line 198
    :goto_3
    aput-object p1, v0, v2

    .line 199
    .line 200
    invoke-static {v0}, Lmgb;->T([Lman;)Lngw;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    new-instance p2, Ljho;

    .line 205
    .line 206
    invoke-direct {p2, p0}, Ljho;-><init>(Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 207
    .line 208
    .line 209
    sget-object p0, Llzj;->a:Llzj;

    .line 210
    .line 211
    invoke-virtual {p1, p2, p0}, Lngw;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 212
    .line 213
    .line 214
    :cond_8
    :goto_4
    return-void
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
