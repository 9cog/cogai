.class public final Ljnt;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llob;


# instance fields
.field public final b:Lobt;

.field private final c:Lobt;

.field private final d:Lobt;

.field private final e:Lmar;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljnt;->a:Llob;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(Lobt;Lobt;Lobt;Lmar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljnt;->c:Lobt;

    .line 5
    .line 6
    iput-object p2, p0, Ljnt;->b:Lobt;

    .line 7
    .line 8
    iput-object p3, p0, Ljnt;->d:Lobt;

    .line 9
    .line 10
    iput-object p4, p0, Ljnt;->e:Lmar;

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
.method public final a(Ljava/lang/Runnable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ljnt;->e:Lmar;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lknj;->A(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)Lman;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lkxc;->d(Lman;)Lkxc;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v0, Ljns;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Ljns;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Ljnt;->e:Lmar;

    .line 17
    .line 18
    invoke-virtual {p1, v0, p0}, Lkxc;->g(Lmaa;Ljava/util/concurrent/Executor;)V

    .line 19
    .line 20
    .line 21
    return-void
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

.method public final b(Ljkw;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ljnt;->c:Lobt;

    .line 2
    .line 3
    check-cast v0, Lnee;

    .line 4
    .line 5
    iget-object v0, v0, Lnee;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/util/Set;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object p0, Ljnt;->a:Llob;

    .line 16
    .line 17
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget-object v0, Llpi;->a:Llot;

    .line 22
    .line 23
    const-string v1, "LanguagePackCBTrigger"

    .line 24
    .line 25
    invoke-interface {p0, v0, v1}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llnz;

    .line 30
    .line 31
    const-string v0, "onInstallComplete"

    .line 32
    .line 33
    const/16 v1, 0x2b

    .line 34
    .line 35
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger"

    .line 36
    .line 37
    const-string v3, "DownloaderCallbacksTrigger.java"

    .line 38
    .line 39
    invoke-interface {p0, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Llnz;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljkw;->b()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v0, "No #onInstallComplete callbacks registered. Installation finished for %s"

    .line 50
    .line 51
    invoke-interface {p0, v0, p1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v1, Ljnr;

    .line 60
    .line 61
    const/4 v2, 0x1

    .line 62
    invoke-direct {v1, p0, p1, v2}, Ljnr;-><init>(Ljnt;Ljkw;I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 66
    .line 67
    .line 68
    return-void
    .line 69
.end method

.method public final c(Ljkw;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ljnt;->d:Lobt;

    .line 2
    .line 3
    check-cast v0, Lnee;

    .line 4
    .line 5
    iget-object v0, v0, Lnee;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/util/Set;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object p0, Ljnt;->a:Llob;

    .line 16
    .line 17
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget-object v0, Llpi;->a:Llot;

    .line 22
    .line 23
    const-string v1, "LanguagePackCBTrigger"

    .line 24
    .line 25
    invoke-interface {p0, v0, v1}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llnz;

    .line 30
    .line 31
    const-string v0, "onInstallRequest"

    .line 32
    .line 33
    const/16 v1, 0x5d

    .line 34
    .line 35
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger"

    .line 36
    .line 37
    const-string v3, "DownloaderCallbacksTrigger.java"

    .line 38
    .line 39
    invoke-interface {p0, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Llnz;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljkw;->b()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v0, "No #onInstallRequest callbacks registered. Request logged for %s"

    .line 50
    .line 51
    invoke-interface {p0, v0, p1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v1, Ljnr;

    .line 60
    .line 61
    const/4 v2, 0x2

    .line 62
    invoke-direct {v1, p0, p1, v2}, Ljnr;-><init>(Ljnt;Ljkw;I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 66
    .line 67
    .line 68
    return-void
    .line 69
.end method
