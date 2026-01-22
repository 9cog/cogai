.class public final synthetic Lgpj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Lgpp;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Limd;


# direct methods
.method public synthetic constructor <init>(Lgpp;Ljava/lang/String;ILimd;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgpj;->a:Lgpp;

    .line 5
    .line 6
    iput-object p2, p0, Lgpj;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lgpj;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lgpj;->d:Limd;

    .line 11
    .line 12
    return-void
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
.method public final a()Lman;
    .locals 9

    .line 1
    iget-object v0, p0, Lgpj;->a:Lgpp;

    .line 2
    .line 3
    iget v1, p0, Lgpj;->c:I

    .line 4
    .line 5
    iget-object v2, v0, Lgpp;->c:Ljava/util/HashMap;

    .line 6
    .line 7
    iget-object v3, p0, Lgpj;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget-object v2, v0, Lgpp;->c:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lgpo;

    .line 22
    .line 23
    iget-object v2, v2, Lgpo;->a:Lmbc;

    .line 24
    .line 25
    invoke-virtual {v2}, Lmbc;->isDone()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-nez v4, :cond_1

    .line 30
    .line 31
    iget-object v4, v0, Lgpp;->c:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Lgpo;

    .line 38
    .line 39
    iget v4, v4, Lgpo;->b:I

    .line 40
    .line 41
    const-string v5, "downloadResource"

    .line 42
    .line 43
    const-string v6, "com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl"

    .line 44
    .line 45
    const-string v7, "ResourceDownloaderImpl.java"

    .line 46
    .line 47
    if-ne v4, v1, :cond_0

    .line 48
    .line 49
    sget-object p0, Lgpp;->a:Llph;

    .line 50
    .line 51
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Llpe;

    .line 56
    .line 57
    const/16 v1, 0x48

    .line 58
    .line 59
    invoke-interface {p0, v6, v5, v1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Llpe;

    .line 64
    .line 65
    const-string v1, "[ResourceDownloaderImpl]: downloadResource: Another download of %s is in progress."

    .line 66
    .line 67
    invoke-interface {p0, v1, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 p0, 0x0

    .line 71
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v2, p0}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    new-instance p0, Lgph;

    .line 79
    .line 80
    invoke-direct {p0}, Lgph;-><init>()V

    .line 81
    .line 82
    .line 83
    iget-object v0, v0, Lgpp;->d:Ljava/util/concurrent/Executor;

    .line 84
    .line 85
    invoke-static {v2, p0, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    goto :goto_0

    .line 90
    :cond_0
    sget-object v4, Lgpp;->a:Llph;

    .line 91
    .line 92
    invoke-virtual {v4}, Llns;->f()Lloq;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    check-cast v4, Llpe;

    .line 97
    .line 98
    const/16 v8, 0x55

    .line 99
    .line 100
    invoke-interface {v4, v6, v5, v8, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    check-cast v4, Llpe;

    .line 105
    .line 106
    const-string v5, "[ResourceDownloaderImpl]: downloadResource: A new download of %s is executed, canceling previous download."

    .line 107
    .line 108
    invoke-interface {v4, v5, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    const/4 v4, 0x1

    .line 112
    invoke-virtual {v2, v4}, Lmbc;->cancel(Z)Z

    .line 113
    .line 114
    .line 115
    :cond_1
    iget-object p0, p0, Lgpj;->d:Limd;

    .line 116
    .line 117
    new-instance v2, Lmbc;

    .line 118
    .line 119
    invoke-direct {v2}, Lmbc;-><init>()V

    .line 120
    .line 121
    .line 122
    iget-object v4, v0, Lgpp;->c:Ljava/util/HashMap;

    .line 123
    .line 124
    new-instance v5, Lgpo;

    .line 125
    .line 126
    invoke-direct {v5, v2, v1}, Lgpo;-><init>(Lmbc;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v1, v3, p0, v2}, Lgpp;->d(ILjava/lang/String;Limd;Lmbc;)Lman;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    :goto_0
    return-object p0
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
.end method
