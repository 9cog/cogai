.class public final synthetic Lgqs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhel;


# instance fields
.field public final synthetic a:Lgqv;


# direct methods
.method public synthetic constructor <init>(Lgqv;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgqs;->a:Lgqv;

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
.method public final m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object p0, p0, Lgqs;->a:Lgqv;

    .line 2
    .line 3
    iget-object v0, p0, Lgqv;->c:Lhdy;

    .line 4
    .line 5
    check-cast p1, Lgnm;

    .line 6
    .line 7
    check-cast p2, Lgnm;

    .line 8
    .line 9
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lgnm;

    .line 14
    .line 15
    iget-boolean v0, v0, Lgnm;->M:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget p2, p2, Lgnm;->O:I

    .line 20
    .line 21
    iget p1, p1, Lgnm;->O:I

    .line 22
    .line 23
    if-eq p2, p1, :cond_1

    .line 24
    .line 25
    sget-object v0, Lgqv;->a:Llph;

    .line 26
    .line 27
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Llpe;

    .line 32
    .line 33
    const-string v1, "setDownloadTriggeringByModelVersion"

    .line 34
    .line 35
    const/16 v2, 0x43

    .line 36
    .line 37
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl"

    .line 38
    .line 39
    const-string v4, "SentencePieceTokenizerModelManagerImpl.java"

    .line 40
    .line 41
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Llpe;

    .line 46
    .line 47
    const-string v1, "[SentencePieceTokenizerModelManagerImpl]: setDownloadTriggeringByModelVersion: Model version number changed, triggering a sync of a new model. Previous model version: %s, new model version: %s."

    .line 48
    .line 49
    invoke-interface {v0, v1, p2, p1}, Llpe;->x(Ljava/lang/String;II)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lgqv;->b()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    iget-boolean p1, p1, Lgnm;->M:Z

    .line 57
    .line 58
    iget-boolean p2, p2, Lgnm;->M:Z

    .line 59
    .line 60
    if-eq p1, p2, :cond_1

    .line 61
    .line 62
    iget-object p0, p0, Lgqv;->b:Liwp;

    .line 63
    .line 64
    const-string p1, "sentence_piece_tokenizer"

    .line 65
    .line 66
    invoke-static {p1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance p2, Lgqt;

    .line 71
    .line 72
    invoke-direct {p2}, Lgqt;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, p1, p2}, Liwp;->f(Ljava/util/List;Loft;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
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
.end method
