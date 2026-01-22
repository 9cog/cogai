.class final Lnso;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# instance fields
.field final synthetic a:Lntg;


# direct methods
.method public constructor <init>(Lntg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnso;->a:Lntg;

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
.method public final uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    const-string p1, "PANIC! Entering TRANSIENT_FAILURE"

    .line 2
    .line 3
    const-string v0, "Panic! This is a bug!"

    .line 4
    .line 5
    sget-object v1, Lntg;->a:Ljava/util/logging/Logger;

    .line 6
    .line 7
    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 8
    .line 9
    iget-object v3, p0, Lnso;->a:Lntg;

    .line 10
    .line 11
    iget-object v3, v3, Lntg;->h:Lnho;

    .line 12
    .line 13
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v5, "["

    .line 20
    .line 21
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v3, "] Uncaught exception in the SynchronizationContext. Panic!"

    .line 28
    .line 29
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const-string v3, "io.grpc.internal.ManagedChannelImpl$3"

    .line 37
    .line 38
    const-string v4, "uncaughtException"

    .line 39
    .line 40
    move-object v6, p2

    .line 41
    invoke-virtual/range {v1 .. v6}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lnso;->a:Lntg;

    .line 45
    .line 46
    iget-boolean v1, p0, Lntg;->t:Z

    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    const/4 v1, 0x1

    .line 52
    iput-boolean v1, p0, Lntg;->t:Z

    .line 53
    .line 54
    const/4 v2, 0x4

    .line 55
    const/4 v3, 0x0

    .line 56
    :try_start_0
    invoke-virtual {p0, v1}, Lntg;->f(Z)V

    .line 57
    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {p0, v1}, Lntg;->j(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    new-instance v1, Lnhz;

    .line 64
    .line 65
    sget-object v4, Lnkf;->j:Lnkf;

    .line 66
    .line 67
    invoke-virtual {v4, v0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0, p2}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-static {p2}, Lnic;->a(Lnkf;)Lnic;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-direct {v1, p2}, Lnhz;-><init>(Lnic;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v1}, Lntg;->k(Lnig;)V

    .line 83
    .line 84
    .line 85
    iget-object p2, p0, Lntg;->H:Lntd;

    .line 86
    .line 87
    invoke-virtual {p2, v3}, Lntd;->d(Lnhm;)V

    .line 88
    .line 89
    .line 90
    iget-object p2, p0, Lntg;->F:Lnfy;

    .line 91
    .line 92
    invoke-virtual {p2, v2, p1}, Lnfy;->a(ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object p0, p0, Lntg;->o:Lnpo;

    .line 96
    .line 97
    sget-object p1, Lngi;->c:Lngi;

    .line 98
    .line 99
    invoke-virtual {p0, p1}, Lnpo;->a(Lngi;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :catchall_0
    move-exception v1

    .line 104
    new-instance v4, Lnhz;

    .line 105
    .line 106
    sget-object v5, Lnkf;->j:Lnkf;

    .line 107
    .line 108
    invoke-virtual {v5, v0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0, p2}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-static {p2}, Lnic;->a(Lnkf;)Lnic;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-direct {v4, p2}, Lnhz;-><init>(Lnic;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v4}, Lntg;->k(Lnig;)V

    .line 124
    .line 125
    .line 126
    iget-object p2, p0, Lntg;->H:Lntd;

    .line 127
    .line 128
    invoke-virtual {p2, v3}, Lntd;->d(Lnhm;)V

    .line 129
    .line 130
    .line 131
    iget-object p2, p0, Lntg;->F:Lnfy;

    .line 132
    .line 133
    invoke-virtual {p2, v2, p1}, Lnfy;->a(ILjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object p0, p0, Lntg;->o:Lnpo;

    .line 137
    .line 138
    sget-object p1, Lngi;->c:Lngi;

    .line 139
    .line 140
    invoke-virtual {p0, p1}, Lnpo;->a(Lngi;)V

    .line 141
    .line 142
    .line 143
    throw v1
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
