.class public final synthetic Ljpk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljpm;

.field public final synthetic b:Lj$/util/Optional;

.field public final synthetic c:Ljkw;

.field public final synthetic d:Ljkr;


# direct methods
.method public synthetic constructor <init>(Ljpm;Lj$/util/Optional;Ljkw;Ljkr;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljpk;->a:Ljpm;

    .line 5
    .line 6
    iput-object p2, p0, Ljpk;->b:Lj$/util/Optional;

    .line 7
    .line 8
    iput-object p3, p0, Ljpk;->c:Ljkw;

    .line 9
    .line 10
    iput-object p4, p0, Ljpk;->d:Ljkr;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 9

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    new-instance p1, Ljph;

    .line 4
    .line 5
    invoke-direct {p1}, Ljph;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Ljpk;->b:Lj$/util/Optional;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    sget-object v0, Lkyi;->a:Lkyi;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lkzi;

    .line 21
    .line 22
    iget-object v0, p0, Ljpk;->c:Ljkw;

    .line 23
    .line 24
    iget-object v1, p0, Ljpk;->a:Ljpm;

    .line 25
    .line 26
    iget-object v2, v1, Ljpm;->d:Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    iget-object v1, v1, Ljpm;->h:Ljoh;

    .line 35
    .line 36
    iget-object v2, v1, Ljoh;->d:Ljnt;

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljnt;->c(Ljkw;)V

    .line 39
    .line 40
    .line 41
    iget-object v2, v0, Ljkw;->a:Ljava/util/Locale;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget v3, v0, Ljkw;->b:I

    .line 48
    .line 49
    invoke-static {v2, v3}, Ljor;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {}, Lhuw;->a()Lhuv;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3, v2}, Lhuv;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-wide v4, v0, Ljkw;->e:J

    .line 61
    .line 62
    invoke-virtual {v3, v4, v5}, Lhuv;->c(J)V

    .line 63
    .line 64
    .line 65
    if-eqz p1, :cond_0

    .line 66
    .line 67
    iget-object p0, p0, Ljpk;->d:Ljkr;

    .line 68
    .line 69
    iput-object p1, v3, Lhuv;->d:Lkzi;

    .line 70
    .line 71
    sget-object v4, Ljoh;->a:Llob;

    .line 72
    .line 73
    invoke-virtual {v4}, Llns;->f()Lloq;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Llnz;

    .line 78
    .line 79
    const-string v5, "startDownloadWithForeground"

    .line 80
    .line 81
    const/16 v6, 0x6f

    .line 82
    .line 83
    const-string v7, "com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackDownloader"

    .line 84
    .line 85
    const-string v8, "MddLanguagePackDownloader.java"

    .line 86
    .line 87
    invoke-interface {v4, v7, v5, v6, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Llnz;

    .line 92
    .line 93
    const-string v5, "MDD.downloadFileGroupWithForegroundService(%s)"

    .line 94
    .line 95
    invoke-interface {v4, v5, v2}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object v4, v1, Ljoh;->f:Ljms;

    .line 99
    .line 100
    iget-object v5, v0, Ljkw;->a:Ljava/util/Locale;

    .line 101
    .line 102
    new-instance v6, Ljmp;

    .line 103
    .line 104
    invoke-direct {v6, v5}, Ljmp;-><init>(Ljava/util/Locale;)V

    .line 105
    .line 106
    .line 107
    iget-object v5, v4, Ljms;->c:Lman;

    .line 108
    .line 109
    iget-object v4, v4, Ljms;->b:Lmaq;

    .line 110
    .line 111
    invoke-static {v5, v6, v4}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-static {v4}, Lkxc;->d(Lman;)Lkxc;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    new-instance v5, Ljoe;

    .line 120
    .line 121
    invoke-direct {v5, v1, v3, p0}, Ljoe;-><init>(Ljoh;Lhuv;Ljkr;)V

    .line 122
    .line 123
    .line 124
    iget-object p0, v1, Ljoh;->e:Lmar;

    .line 125
    .line 126
    invoke-virtual {v4, v5, p0}, Lkxc;->f(Llzc;Ljava/util/concurrent/Executor;)Lkxc;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    new-instance v3, Ljof;

    .line 131
    .line 132
    invoke-direct {v3, v1, v2, p1, v0}, Ljof;-><init>(Ljoh;Ljava/lang/String;Lkzi;Ljkw;)V

    .line 133
    .line 134
    .line 135
    iget-object p1, v1, Ljoh;->e:Lmar;

    .line 136
    .line 137
    const-class v0, Ljava/lang/Exception;

    .line 138
    .line 139
    invoke-virtual {p0, v0, v3, p1}, Lkxc;->b(Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lkxc;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    goto :goto_0

    .line 144
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 145
    .line 146
    const-string p1, "Null listenerOptional"

    .line 147
    .line 148
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0

    .line 152
    :cond_1
    iget-object p0, v1, Ljpm;->h:Ljoh;

    .line 153
    .line 154
    invoke-virtual {p0, v0}, Ljoh;->a(Ljkw;)Lman;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    :goto_0
    return-object p0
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
