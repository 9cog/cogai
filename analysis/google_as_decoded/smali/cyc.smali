.class public final Lcyc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcxo;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Landroid/content/Intent;

.field public final d:Lmbc;

.field public final e:Landroid/content/ServiceConnection;

.field public final f:Lcha;

.field public final g:Ljava/util/function/Consumer;

.field public volatile h:Z

.field public final i:Lpac;

.field private final j:Lihp;

.field private final k:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcyc;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Landroid/content/Intent;Lpac;Ljava/util/concurrent/ExecutorService;Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcxi;

    .line 5
    .line 6
    invoke-static {v0}, Lihp;->a(Ljava/lang/Class;)Lihp;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcyc;->j:Lihp;

    .line 11
    .line 12
    iput-object p4, p0, Lcyc;->b:Landroid/content/Context;

    .line 13
    .line 14
    iput-object p1, p0, Lcyc;->c:Landroid/content/Intent;

    .line 15
    .line 16
    iput-object p2, p0, Lcyc;->i:Lpac;

    .line 17
    .line 18
    iput-object p3, p0, Lcyc;->k:Ljava/util/concurrent/ExecutorService;

    .line 19
    .line 20
    new-instance p1, Lmbc;

    .line 21
    .line 22
    invoke-direct {p1}, Lmbc;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcyc;->d:Lmbc;

    .line 26
    .line 27
    new-instance p1, Lcyb;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lcyb;-><init>(Lcyc;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcyc;->e:Landroid/content/ServiceConnection;

    .line 33
    .line 34
    new-instance p1, Lcha;

    .line 35
    .line 36
    invoke-direct {p1, p3}, Lcha;-><init>(Ljava/util/concurrent/Executor;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcyc;->f:Lcha;

    .line 40
    .line 41
    invoke-static {p2}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    new-instance p1, Lcya;

    .line 45
    .line 46
    invoke-direct {p1}, Lcya;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lcyc;->g:Ljava/util/function/Consumer;

    .line 50
    .line 51
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method public final a(Lcia;)Lman;
    .locals 5

    .line 1
    sget-object v0, Lcyc;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "bindInternal"

    .line 10
    .line 11
    const/16 v2, 0x89

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl"

    .line 14
    .line 15
    const-string v4, "SessionServiceBindingImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    iget-object v1, p0, Lcyc;->d:Lmbc;

    .line 24
    .line 25
    invoke-virtual {v1}, Lmbc;->isDone()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, Lcyc;->d:Lmbc;

    .line 34
    .line 35
    invoke-virtual {v2}, Lmbc;->isCancelled()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-boolean v3, p0, Lcyc;->h:Z

    .line 44
    .line 45
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const-string v4, "SessionServiceBinding::bindInternal(): isDone: %s. isCancelled: %s. bindingActive: %s"

    .line 50
    .line 51
    invoke-interface {v0, v4, v1, v2, v3}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcyc;->d:Lmbc;

    .line 55
    .line 56
    invoke-virtual {v0}, Lmbc;->isDone()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_0

    .line 61
    .line 62
    iget-boolean v0, p0, Lcyc;->h:Z

    .line 63
    .line 64
    if-nez v0, :cond_0

    .line 65
    .line 66
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    const-string v1, "The binding was released or failed and can\'t be reused."

    .line 69
    .line 70
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    iget-object v0, p0, Lcyc;->j:Lihp;

    .line 79
    .line 80
    new-instance v1, Lcxz;

    .line 81
    .line 82
    invoke-direct {v1, p0}, Lcxz;-><init>(Lcyc;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Lihp;->b(Llab;)Lman;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    :goto_0
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v1, Lcxw;

    .line 94
    .line 95
    invoke-direct {v1, p1}, Lcxw;-><init>(Lcia;)V

    .line 96
    .line 97
    .line 98
    iget-object p0, p0, Lcyc;->k:Ljava/util/concurrent/ExecutorService;

    .line 99
    .line 100
    invoke-static {v0, v1, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0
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

.method public final b()V
    .locals 5

    .line 1
    sget-object v0, Lcyc;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "releaseInternal"

    .line 10
    .line 11
    const/16 v2, 0xb4

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl"

    .line 14
    .line 15
    const-string v4, "SessionServiceBindingImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "SessionServiceBinding::releaseInternal()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcyc;->d:Lmbc;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-virtual {v0, v1}, Lmbc;->cancel(Z)Z

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-boolean v0, p0, Lcyc;->h:Z

    .line 36
    .line 37
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final c()V
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, Lcyc;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, Lcyc;->e:Landroid/content/ServiceConnection;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    move-object v6, p0

    .line 11
    sget-object p0, Lcyc;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v3, "unbindService"

    .line 18
    .line 19
    const/16 v4, 0x82

    .line 20
    .line 21
    const-string v1, "SessionServiceBinding::release(): Error unbinding service."

    .line 22
    .line 23
    const-string v2, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl"

    .line 24
    .line 25
    const-string v5, "SessionServiceBindingImpl.java"

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
