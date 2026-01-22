.class public final Lmnu;
.super Lmns;
.source "PG"

# interfaces
.implements Lmpl;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lmnv;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lmns;-><init>(Lmnz;)V

    return-void
.end method


# virtual methods
.method public final ap()Lmnv;
    .locals 1

    .line 1
    iget-object v0, p0, Lmnu;->b:Lmnz;

    .line 2
    .line 3
    check-cast v0, Lmnv;

    .line 4
    .line 5
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lmnu;->b:Lmnz;

    .line 12
    .line 13
    check-cast p0, Lmnv;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    iget-object v0, p0, Lmnu;->b:Lmnz;

    .line 17
    .line 18
    check-cast v0, Lmnv;

    .line 19
    .line 20
    iget-object v0, v0, Lmnv;->i:Lmnn;

    .line 21
    .line 22
    invoke-virtual {v0}, Lmnn;->e()V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, Lmns;->k()Lmnz;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lmnv;

    .line 30
    .line 31
    return-object p0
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
.end method

.method public final aq(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmnu;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lnbo;

    .line 15
    .line 16
    sget-object v0, Lnbo;->a:Lnbo;

    .line 17
    .line 18
    iget-object v0, p0, Lnbo;->e:Lmoo;

    .line 19
    .line 20
    invoke-interface {v0}, Lmoo;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lnbo;->e:Lmoo;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lnbo;->e:Lmoo;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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
.end method

.method public final ar(Lmns;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmnu;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lmys;

    .line 15
    .line 16
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lmyr;

    .line 21
    .line 22
    sget-object v0, Lmys;->a:Lmys;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lmys;->c:Lmoo;

    .line 28
    .line 29
    invoke-interface {v0}, Lmoo;->c()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lmys;->c:Lmoo;

    .line 40
    .line 41
    :cond_1
    iget-object p0, p0, Lmys;->c:Lmoo;

    .line 42
    .line 43
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    return-void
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
.end method

.method public final as(Lmic;Ljava/lang/Object;)V
    .locals 3

    .line 1
    sget v0, Lmnz;->aB:I

    .line 2
    .line 3
    check-cast p1, Lmnx;

    .line 4
    .line 5
    iget-object v0, p1, Lmnx;->a:Lmpk;

    .line 6
    .line 7
    iget-object v1, p0, Lmns;->a:Lmnz;

    .line 8
    .line 9
    if-ne v0, v1, :cond_5

    .line 10
    .line 11
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 12
    .line 13
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lmns;->o()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lmnu;->b:Lmnz;

    .line 23
    .line 24
    check-cast v0, Lmnv;

    .line 25
    .line 26
    iget-object v0, v0, Lmnv;->i:Lmnn;

    .line 27
    .line 28
    iget-boolean v1, v0, Lmnn;->c:Z

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lmnn;->c()Lmnn;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object p0, p0, Lmnu;->b:Lmnz;

    .line 37
    .line 38
    check-cast p0, Lmnv;

    .line 39
    .line 40
    iput-object v0, p0, Lmnv;->i:Lmnn;

    .line 41
    .line 42
    :cond_1
    iget-object p0, p1, Lmnx;->d:Lmnw;

    .line 43
    .line 44
    iget-boolean v1, p0, Lmnw;->c:Z

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lmnw;->a()Lmqs;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    sget-object v2, Lmqs;->h:Lmqs;

    .line 53
    .line 54
    if-ne v1, v2, :cond_4

    .line 55
    .line 56
    new-instance v1, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    check-cast p2, Ljava/util/List;

    .line 62
    .line 63
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {p1, v2}, Lmnx;->ag(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    move-object p2, v1

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    invoke-virtual {p1, p2}, Lmnx;->ag(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    :cond_4
    :goto_1
    invoke-virtual {v0, p0, p2}, Lmnn;->m(Lmnw;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 96
    .line 97
    const-string p1, "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings."

    .line 98
    .line 99
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p0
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

.method public final bridge synthetic k()Lmnz;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lmnu;->ap()Lmnv;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final bridge synthetic n()Lmpk;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lmnu;->ap()Lmnv;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final o()V
    .locals 2

    .line 1
    invoke-super {p0}, Lmns;->o()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lmnu;->b:Lmnz;

    .line 5
    .line 6
    check-cast v0, Lmnv;

    .line 7
    .line 8
    iget-object v0, v0, Lmnv;->i:Lmnn;

    .line 9
    .line 10
    sget-object v1, Lmnn;->a:Lmnn;

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lmnu;->b:Lmnz;

    .line 15
    .line 16
    check-cast p0, Lmnv;

    .line 17
    .line 18
    iget-object v0, p0, Lmnv;->i:Lmnn;

    .line 19
    .line 20
    invoke-virtual {v0}, Lmnn;->c()Lmnn;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lmnv;->i:Lmnn;

    .line 25
    .line 26
    :cond_0
    return-void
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
.end method
