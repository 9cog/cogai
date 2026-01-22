.class public final synthetic Lgjg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgjg;->a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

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
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Likn;

    .line 2
    .line 3
    move-object v6, p2

    .line 4
    check-cast v6, Ljava/lang/Throwable;

    .line 5
    .line 6
    if-eqz v6, :cond_0

    .line 7
    .line 8
    sget-object p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v3, "downloadPacks"

    .line 15
    .line 16
    const/16 v4, 0x166

    .line 17
    .line 18
    const-string v1, "Failed to sync Superpacks"

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator"

    .line 21
    .line 22
    const-string v5, "SpeechSuperpackDirGenerator.java"

    .line 23
    .line 24
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p0, p0, Lgjg;->a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 29
    .line 30
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->b:Lhdy;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->b()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-interface {p1}, Lhdy;->f()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lgjm;

    .line 41
    .line 42
    iget p1, p1, Lgjm;->f:I

    .line 43
    .line 44
    const-string p2, "downloadPacks"

    .line 45
    .line 46
    const-string v0, "com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator"

    .line 47
    .line 48
    const-string v1, "SpeechSuperpackDirGenerator.java"

    .line 49
    .line 50
    if-ne p0, p1, :cond_1

    .line 51
    .line 52
    sget-object p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 53
    .line 54
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Llpe;

    .line 59
    .line 60
    const/16 p1, 0x16c

    .line 61
    .line 62
    invoke-interface {p0, v0, p2, p1, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Llpe;

    .line 67
    .line 68
    const-string p1, "Superpacks successfully synced"

    .line 69
    .line 70
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    sget-object p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 75
    .line 76
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Llpe;

    .line 81
    .line 82
    const/16 p1, 0x16e

    .line 83
    .line 84
    invoke-interface {p0, v0, p2, p1, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Llpe;

    .line 89
    .line 90
    const-string p1, "Failed to sync Superpacks"

    .line 91
    .line 92
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 96
    .line 97
    return-object p0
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
.end method
