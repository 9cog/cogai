.class public final Lepi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lned;


# direct methods
.method public static b(Landroid/content/Context;Liuo;)Liuv;
    .locals 3

    .line 1
    new-instance v0, Lnfq;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Lnfq;-><init>([B[B)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Leph;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v2}, Leph;-><init>(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1, v1}, Lnfq;->k(Livr;Lkzk;)V

    .line 14
    .line 15
    .line 16
    sget p1, Liva;->a:I

    .line 17
    .line 18
    new-instance p1, Liuz;

    .line 19
    .line 20
    invoke-direct {p1}, Liuz;-><init>()V

    .line 21
    .line 22
    .line 23
    const-class v1, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;

    .line 24
    .line 25
    iput-object v1, p1, Liuz;->c:Ljava/lang/Class;

    .line 26
    .line 27
    iput-object p0, p1, Liuz;->b:Landroid/content/Context;

    .line 28
    .line 29
    const/16 p0, 0x4000

    .line 30
    .line 31
    iput p0, p1, Liuz;->f:I

    .line 32
    .line 33
    const/16 p0, 0x7fff

    .line 34
    .line 35
    iput p0, p1, Liuz;->g:I

    .line 36
    .line 37
    invoke-virtual {p1}, Liuz;->a()Liva;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance p1, Leph;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-direct {p1, v1}, Leph;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p0, p1}, Lnfq;->k(Livr;Lkzk;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, v0, Lnfq;->b:Ljava/lang/Object;

    .line 51
    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    check-cast p0, Llgl;

    .line 55
    .line 56
    invoke-virtual {p0}, Llgl;->g()Llgq;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    iput-object p0, v0, Lnfq;->a:Ljava/lang/Object;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object p0, v0, Lnfq;->a:Ljava/lang/Object;

    .line 64
    .line 65
    if-nez p0, :cond_1

    .line 66
    .line 67
    sget p0, Llgq;->d:I

    .line 68
    .line 69
    sget-object p0, Llmc;->a:Llgq;

    .line 70
    .line 71
    iput-object p0, v0, Lnfq;->a:Ljava/lang/Object;

    .line 72
    .line 73
    :cond_1
    :goto_0
    new-instance p0, Liuv;

    .line 74
    .line 75
    iget-object p1, v0, Lnfq;->a:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Llgq;

    .line 78
    .line 79
    invoke-direct {p0, p1}, Liuv;-><init>(Llgq;)V

    .line 80
    .line 81
    .line 82
    return-object p0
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


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
    .line 4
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
