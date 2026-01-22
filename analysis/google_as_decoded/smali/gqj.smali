.class public final synthetic Lgqj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhel;


# instance fields
.field public final synthetic a:Lgqp;


# direct methods
.method public synthetic constructor <init>(Lgqp;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgqj;->a:Lgqp;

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
    .locals 8

    .line 1
    check-cast p1, Lgnm;

    .line 2
    .line 3
    check-cast p2, Lgnm;

    .line 4
    .line 5
    iget v0, p2, Lgnm;->x:I

    .line 6
    .line 7
    iget v1, p1, Lgnm;->x:I

    .line 8
    .line 9
    iget-object p0, p0, Lgqj;->a:Lgqp;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v3, "setDownloadTriggeringByModelVersion"

    .line 13
    .line 14
    const-string v4, "com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl"

    .line 15
    .line 16
    const-string v5, "TcLibModelManagerImpl.java"

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    sget-object v6, Lgqp;->a:Llph;

    .line 21
    .line 22
    invoke-virtual {v6}, Llpf;->l()Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    const/16 v7, 0x89

    .line 27
    .line 28
    invoke-interface {v6, v4, v3, v7, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    check-cast v6, Llpe;

    .line 33
    .line 34
    const-string v7, "[TcLibModelManagerImpl]: setDownloadTriggeringByModelVersion: Annotator model version number changed, triggering a sync of a new model. Previous model version: %s, new model version: %s."

    .line 35
    .line 36
    invoke-interface {v6, v7, v0, v1}, Llpe;->x(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sget-object v0, Lgqh;->a:Lgqh;

    .line 40
    .line 41
    invoke-virtual {p0, v0, v2}, Lgqp;->b(Lgqh;Z)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget v0, p2, Lgnm;->z:I

    .line 45
    .line 46
    iget v1, p1, Lgnm;->z:I

    .line 47
    .line 48
    if-eq v0, v1, :cond_1

    .line 49
    .line 50
    sget-object v6, Lgqp;->a:Llph;

    .line 51
    .line 52
    invoke-virtual {v6}, Llpf;->l()Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    const/16 v7, 0x93

    .line 57
    .line 58
    invoke-interface {v6, v4, v3, v7, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    check-cast v6, Llpe;

    .line 63
    .line 64
    const-string v7, "[TcLibModelManagerImpl]:  setDownloadTriggeringByModelVersion: Actions model version number changed, triggering a sync of a new model. Previous manifest version: %s, new model version: %s."

    .line 65
    .line 66
    invoke-interface {v6, v7, v0, v1}, Llpe;->x(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sget-object v0, Lgqh;->b:Lgqh;

    .line 70
    .line 71
    invoke-virtual {p0, v0, v2}, Lgqp;->b(Lgqh;Z)V

    .line 72
    .line 73
    .line 74
    :cond_1
    iget p2, p2, Lgnm;->B:I

    .line 75
    .line 76
    iget p1, p1, Lgnm;->B:I

    .line 77
    .line 78
    if-eq p2, p1, :cond_2

    .line 79
    .line 80
    sget-object v0, Lgqp;->a:Llph;

    .line 81
    .line 82
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const/16 v1, 0x9e

    .line 87
    .line 88
    invoke-interface {v0, v4, v3, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Llpe;

    .line 93
    .line 94
    const-string v1, "[TcLibModelManagerImpl]:  setDownloadTriggeringByModelVersion: Lang ID model version number changed, triggering a sync of a new model. Previous model version: %s, new model version: %s."

    .line 95
    .line 96
    invoke-interface {v0, v1, p2, p1}, Llpe;->x(Ljava/lang/String;II)V

    .line 97
    .line 98
    .line 99
    sget-object p1, Lgqh;->c:Lgqh;

    .line 100
    .line 101
    invoke-virtual {p0, p1, v2}, Lgqp;->b(Lgqh;Z)V

    .line 102
    .line 103
    .line 104
    :cond_2
    return-void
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
