.class public final synthetic Lgpk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field public final synthetic a:Lgpp;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Lmbc;


# direct methods
.method public synthetic constructor <init>(Lgpp;Ljava/lang/String;ILmbc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgpk;->a:Lgpp;

    .line 5
    .line 6
    iput-object p2, p0, Lgpk;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lgpk;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lgpk;->d:Lmbc;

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
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lgpk;->b:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p0, Lgpk;->c:I

    .line 4
    .line 5
    iget-object v2, p0, Lgpk;->d:Lmbc;

    .line 6
    .line 7
    check-cast p1, Lijj;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Throwable;

    .line 10
    .line 11
    const-string v3, "[ResourceDownloaderImpl]: downloadResource()"

    .line 12
    .line 13
    const-string v4, "downloadResourceInner"

    .line 14
    .line 15
    const-string v5, "com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl"

    .line 16
    .line 17
    const-string v6, "ResourceDownloaderImpl.java"

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    sget-object p0, Lgpp;->a:Llph;

    .line 22
    .line 23
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Llpe;

    .line 28
    .line 29
    const/16 p1, 0x71

    .line 30
    .line 31
    invoke-interface {p0, v5, v4, p1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Llpe;

    .line 36
    .line 37
    const-string p1, "[ResourceDownloaderImpl]: downloadResource(): Failed to register superpack manifest for: %s, download version: %s."

    .line 38
    .line 39
    invoke-interface {p0, p1, v0, v1}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lgpp;->a:Llph;

    .line 43
    .line 44
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-interface {p0, p2}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Llpe;

    .line 53
    .line 54
    const/16 p1, 0x75

    .line 55
    .line 56
    invoke-interface {p0, v5, v4, p1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Llpe;

    .line 61
    .line 62
    invoke-interface {p0, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance p0, Ljava/lang/RuntimeException;

    .line 66
    .line 67
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, p0}, Lmbc;->n(Ljava/lang/Throwable;)Z

    .line 75
    .line 76
    .line 77
    sget-object p0, Locn;->a:Locn;

    .line 78
    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :cond_0
    if-nez p1, :cond_1

    .line 82
    .line 83
    sget-object p0, Lgpp;->a:Llph;

    .line 84
    .line 85
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    check-cast p0, Llpe;

    .line 90
    .line 91
    const/16 p1, 0x7c

    .line 92
    .line 93
    invoke-interface {p0, v5, v4, p1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Llpe;

    .line 98
    .line 99
    const-string p1, "[ResourceDownloaderImpl]: downloadResource(): Failed to register superpack manifest %s, download version: %s."

    .line 100
    .line 101
    invoke-interface {p0, p1, v0, v1}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lgpp;->a:Llph;

    .line 105
    .line 106
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    const/4 p1, 0x0

    .line 111
    invoke-interface {p0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Llpe;

    .line 116
    .line 117
    const/16 p1, 0x80

    .line 118
    .line 119
    invoke-interface {p0, v5, v4, p1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    check-cast p0, Llpe;

    .line 124
    .line 125
    invoke-interface {p0, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const/4 p0, 0x0

    .line 129
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-virtual {v2, p0}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    sget-object p0, Locn;->a:Locn;

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_1
    iget-object p0, p0, Lgpk;->a:Lgpp;

    .line 140
    .line 141
    sget-object p2, Lgpp;->a:Llph;

    .line 142
    .line 143
    invoke-virtual {p2}, Llns;->f()Lloq;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    check-cast p2, Llpe;

    .line 148
    .line 149
    const/16 v3, 0x86

    .line 150
    .line 151
    invoke-interface {p2, v5, v4, v3, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    check-cast p2, Llpe;

    .line 156
    .line 157
    const-string v3, "[ResourceDownloaderImpl]: downloadResource(): Successfully loaded embedded superpacks manifest for \'%s\' (download version %s), starting to download superpack."

    .line 158
    .line 159
    invoke-interface {p2, v3, v0, v1}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 160
    .line 161
    .line 162
    invoke-static {}, Lijf;->e()Lije;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {p1}, Lijj;->i()Ljava/util/Collection;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-eqz v3, :cond_2

    .line 179
    .line 180
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    check-cast v3, Lino;

    .line 185
    .line 186
    invoke-static {}, Liny;->g()Linx;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-virtual {v4, v3}, Linx;->f(Lino;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v4}, Linx;->a()Liny;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    invoke-virtual {p2, v3}, Lije;->b(Liny;)V

    .line 198
    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_2
    iget-object p1, p0, Lgpp;->b:Liwp;

    .line 202
    .line 203
    invoke-virtual {p2}, Lije;->a()Lijf;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    new-instance v3, Lgpg;

    .line 208
    .line 209
    invoke-direct {v3, p0, v0, v1, v2}, Lgpg;-><init>(Lgpp;Ljava/lang/String;ILmbc;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, v0, p2, v3}, Liwp;->a(Ljava/lang/String;Lijf;Lofx;)V

    .line 213
    .line 214
    .line 215
    sget-object p0, Locn;->a:Locn;

    .line 216
    .line 217
    :goto_1
    return-object p0
    .line 218
    .line 219
    .line 220
    .line 221
.end method
