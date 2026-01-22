.class public final synthetic Lgpg;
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
    iput-object p1, p0, Lgpg;->a:Lgpp;

    .line 5
    .line 6
    iput-object p2, p0, Lgpg;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lgpg;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lgpg;->d:Lmbc;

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
    check-cast p1, Likn;

    .line 2
    .line 3
    iget-object p1, p0, Lgpg;->d:Lmbc;

    .line 4
    .line 5
    iget-object v0, p0, Lgpg;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget v1, p0, Lgpg;->c:I

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Throwable;

    .line 10
    .line 11
    const-string v2, "downloadResourceInner"

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl"

    .line 14
    .line 15
    const-string v4, "ResourceDownloaderImpl.java"

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    sget-object p0, Lgpp;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const/16 v5, 0x91

    .line 28
    .line 29
    invoke-interface {p0, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string v5, "[ResourceDownloaderImpl]: downloadResource(): Failed to sync superpack %s,download version: %s."

    .line 36
    .line 37
    invoke-interface {p0, v5, v0, v1}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lgpp;->a:Llph;

    .line 41
    .line 42
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-interface {p0, p2}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Llpe;

    .line 51
    .line 52
    const/16 v0, 0x95

    .line 53
    .line 54
    invoke-interface {p0, v3, v2, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Llpe;

    .line 59
    .line 60
    const-string v0, "[ResourceDownloaderImpl]: downloadResource()"

    .line 61
    .line 62
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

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
    move-result-object p2

    .line 71
    invoke-direct {p0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p0}, Lmbc;->n(Ljava/lang/Throwable;)Z

    .line 75
    .line 76
    .line 77
    sget-object p0, Locn;->a:Locn;

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_0
    iget-object p0, p0, Lgpg;->a:Lgpp;

    .line 81
    .line 82
    iget-object p0, p0, Lgpp;->b:Liwp;

    .line 83
    .line 84
    invoke-virtual {p0, v0}, Liwp;->b(Ljava/lang/String;)Linv;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    const/4 p2, 0x1

    .line 89
    if-nez p0, :cond_1

    .line 90
    .line 91
    sget-object p0, Lgpp;->a:Llph;

    .line 92
    .line 93
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Llpe;

    .line 98
    .line 99
    const-string v5, "getDownloadedModelVersion"

    .line 100
    .line 101
    const/16 v6, 0xc0

    .line 102
    .line 103
    invoke-interface {p0, v3, v5, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    check-cast p0, Llpe;

    .line 108
    .line 109
    const-string v5, "[ResourceDownloaderImpl]: getDownloadedModelVersion(): Failed to acquire pack set for superpack \'%s\'."

    .line 110
    .line 111
    invoke-interface {p0, v5, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    goto :goto_0

    .line 119
    :cond_1
    iget-object p0, p0, Linv;->a:Linc;

    .line 120
    .line 121
    invoke-static {p0}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    new-instance v5, Lgpm;

    .line 126
    .line 127
    invoke-direct {v5, p2}, Lgpm;-><init>(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, v5}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    :goto_0
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    const/4 v6, 0x0

    .line 139
    if-eqz v5, :cond_2

    .line 140
    .line 141
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    check-cast p0, Ljava/lang/Integer;

    .line 146
    .line 147
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    if-ne p0, v1, :cond_2

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_2
    move p2, v6

    .line 155
    :goto_1
    if-eqz p2, :cond_3

    .line 156
    .line 157
    sget-object p0, Lgpp;->a:Llph;

    .line 158
    .line 159
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    check-cast p0, Llpe;

    .line 164
    .line 165
    const/16 v5, 0xa0

    .line 166
    .line 167
    invoke-interface {p0, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    check-cast p0, Llpe;

    .line 172
    .line 173
    const-string v2, "[ResourceDownloaderImpl]: downloadResource(): Successfully downloaded superpack \'%s\', download version %d."

    .line 174
    .line 175
    invoke-interface {p0, v2, v0, v1}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 176
    .line 177
    .line 178
    :cond_3
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {p1, p0}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    sget-object p0, Locn;->a:Locn;

    .line 186
    .line 187
    :goto_2
    return-object p0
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
