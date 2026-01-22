.class public final synthetic Ledt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field public final synthetic a:Ledu;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ledu;I)V
    .locals 0

    .line 1
    iput p2, p0, Ledt;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ledt;->a:Ledu;

    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Ledt;->b:I

    .line 2
    .line 3
    const-string v1, "sync"

    .line 4
    .line 5
    const-string v2, "com/google/android/apps/miphone/aiai/common/config/impl/ModelSynchronizerImpl"

    .line 6
    .line 7
    const-string v3, "ModelSynchronizerImpl.java"

    .line 8
    .line 9
    const/4 v4, -0x1

    .line 10
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p1, Likn;

    .line 17
    .line 18
    check-cast p2, Ljava/lang/Throwable;

    .line 19
    .line 20
    iget-object p0, p0, Ledt;->a:Ledu;

    .line 21
    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    sget-object p1, Ledu;->a:Llph;

    .line 25
    .line 26
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Llpe;

    .line 31
    .line 32
    const/16 v0, 0x69

    .line 33
    .line 34
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Llpe;

    .line 39
    .line 40
    iget-object v0, p0, Ledu;->b:Ljava/lang/String;

    .line 41
    .line 42
    const-string v1, "Superpacks sync failed for %s [%s]"

    .line 43
    .line 44
    invoke-interface {p1, v1, v0, p2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Ledu;->e:Lhmg;

    .line 48
    .line 49
    invoke-virtual {p0, v4}, Lhmg;->f(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    sget-object p1, Ledu;->a:Llph;

    .line 54
    .line 55
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Llpe;

    .line 60
    .line 61
    const/16 p2, 0x6f

    .line 62
    .line 63
    invoke-interface {p1, v2, v1, p2, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Llpe;

    .line 68
    .line 69
    iget-object p2, p0, Ledu;->b:Ljava/lang/String;

    .line 70
    .line 71
    const-string v0, "Model reader [%s], superpacks sync successful."

    .line 72
    .line 73
    invoke-interface {p1, v0, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Ledu;->e:Lhmg;

    .line 77
    .line 78
    iget p0, p0, Ledu;->d:I

    .line 79
    .line 80
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p1, p0}, Lhmg;->f(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_1
    check-cast p1, Lijj;

    .line 91
    .line 92
    move-object v11, p2

    .line 93
    check-cast v11, Ljava/lang/Throwable;

    .line 94
    .line 95
    iget-object p0, p0, Ledt;->a:Ledu;

    .line 96
    .line 97
    if-eqz v11, :cond_2

    .line 98
    .line 99
    sget-object p1, Ledu;->a:Llph;

    .line 100
    .line 101
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    const-string v8, "sync"

    .line 106
    .line 107
    const/16 v9, 0x54

    .line 108
    .line 109
    const-string v6, "Failed to register model manifest"

    .line 110
    .line 111
    const-string v7, "com/google/android/apps/miphone/aiai/common/config/impl/ModelSynchronizerImpl"

    .line 112
    .line 113
    const-string v10, "ModelSynchronizerImpl.java"

    .line 114
    .line 115
    invoke-static/range {v5 .. v11}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    iget-object p0, p0, Ledu;->e:Lhmg;

    .line 119
    .line 120
    invoke-virtual {p0, v4}, Lhmg;->f(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    sget-object p0, Locn;->a:Locn;

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_2
    if-nez p1, :cond_3

    .line 127
    .line 128
    sget-object p1, Ledu;->a:Llph;

    .line 129
    .line 130
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Llpe;

    .line 135
    .line 136
    const/16 p2, 0x59

    .line 137
    .line 138
    invoke-interface {p1, v2, v1, p2, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    check-cast p1, Llpe;

    .line 143
    .line 144
    const-string p2, "Model manifest does not exist"

    .line 145
    .line 146
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-object p0, p0, Ledu;->e:Lhmg;

    .line 150
    .line 151
    invoke-virtual {p0, v4}, Lhmg;->f(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    sget-object p0, Locn;->a:Locn;

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_3
    invoke-static {}, Lijf;->e()Lije;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    invoke-virtual {p1}, Lijj;->i()Ljava/util/Collection;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_4

    .line 174
    .line 175
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    check-cast v0, Lino;

    .line 180
    .line 181
    invoke-static {v0}, Liny;->h(Lino;)Liny;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {p2, v0}, Lije;->b(Liny;)V

    .line 186
    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_4
    invoke-virtual {p2}, Lije;->a()Lijf;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iget-object p2, p0, Ledu;->c:Liwp;

    .line 194
    .line 195
    iget-object v0, p0, Ledu;->b:Ljava/lang/String;

    .line 196
    .line 197
    new-instance v1, Ledt;

    .line 198
    .line 199
    const/4 v2, 0x1

    .line 200
    invoke-direct {v1, p0, v2}, Ledt;-><init>(Ledu;I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, v0, p1, v1}, Liwp;->a(Ljava/lang/String;Lijf;Lofx;)V

    .line 204
    .line 205
    .line 206
    sget-object p0, Locn;->a:Locn;

    .line 207
    .line 208
    :goto_2
    return-object p0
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
