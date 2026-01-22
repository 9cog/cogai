.class final Lmpo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmpz;


# instance fields
.field private final a:Lmpk;

.field private final b:Lmqi;

.field private final c:Z


# direct methods
.method public constructor <init>(Lmqi;Lmpk;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmpo;->b:Lmqi;

    .line 5
    .line 6
    instance-of p1, p2, Lmnv;

    .line 7
    .line 8
    iput-boolean p1, p0, Lmpo;->c:Z

    .line 9
    .line 10
    iput-object p2, p0, Lmpo;->a:Lmpk;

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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)I
    .locals 8

    .line 1
    invoke-static {p1}, Lmqi;->f(Ljava/lang/Object;)Lmqj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, v0, Lmqj;->e:I

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-ne v1, v2, :cond_1

    .line 10
    .line 11
    move v1, v3

    .line 12
    move v2, v1

    .line 13
    :goto_0
    iget v4, v0, Lmqj;->b:I

    .line 14
    .line 15
    if-ge v2, v4, :cond_0

    .line 16
    .line 17
    iget-object v4, v0, Lmqj;->c:[I

    .line 18
    .line 19
    aget v4, v4, v2

    .line 20
    .line 21
    invoke-static {v4}, Lmqt;->a(I)I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    iget-object v5, v0, Lmqj;->d:[Ljava/lang/Object;

    .line 26
    .line 27
    aget-object v5, v5, v2

    .line 28
    .line 29
    check-cast v5, Lmmy;

    .line 30
    .line 31
    const/4 v6, 0x1

    .line 32
    invoke-static {v6}, Lmnh;->Y(I)I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    add-int/2addr v6, v6

    .line 37
    const/4 v7, 0x2

    .line 38
    invoke-static {v7, v4}, Lmnh;->Z(II)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    add-int/2addr v6, v4

    .line 43
    const/4 v4, 0x3

    .line 44
    invoke-static {v4, v5}, Lmnh;->G(ILmmy;)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    add-int/2addr v6, v4

    .line 49
    add-int/2addr v1, v6

    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iput v1, v0, Lmqj;->e:I

    .line 54
    .line 55
    :cond_1
    iget-boolean p0, p0, Lmpo;->c:Z

    .line 56
    .line 57
    if-eqz p0, :cond_4

    .line 58
    .line 59
    invoke-static {p1}, Lmic;->u(Ljava/lang/Object;)Lmnn;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    iget-object p1, p0, Lmnn;->b:Lmqe;

    .line 64
    .line 65
    iget p1, p1, Lmqe;->b:I

    .line 66
    .line 67
    move v0, v3

    .line 68
    :goto_1
    if-ge v3, p1, :cond_2

    .line 69
    .line 70
    iget-object v2, p0, Lmnn;->b:Lmqe;

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Lmqe;->d(I)Ljava/util/Map$Entry;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {p0, v2}, Lmnn;->b(Ljava/util/Map$Entry;)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    add-int/2addr v0, v2

    .line 81
    add-int/lit8 v3, v3, 0x1

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    iget-object p1, p0, Lmnn;->b:Lmqe;

    .line 85
    .line 86
    invoke-virtual {p1}, Lmqe;->a()Ljava/lang/Iterable;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_3

    .line 99
    .line 100
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Ljava/util/Map$Entry;

    .line 105
    .line 106
    invoke-virtual {p0, v2}, Lmnn;->b(Ljava/util/Map$Entry;)I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    add-int/2addr v0, v2

    .line 111
    goto :goto_2

    .line 112
    :cond_3
    add-int/2addr v1, v0

    .line 113
    :cond_4
    return v1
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
.end method

.method public final b(Ljava/lang/Object;)I
    .locals 1

    .line 1
    invoke-static {p1}, Lmqi;->f(Ljava/lang/Object;)Lmqj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-boolean p0, p0, Lmpo;->c:Z

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lmic;->u(Ljava/lang/Object;)Lmnn;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    mul-int/lit8 v0, v0, 0x35

    .line 18
    .line 19
    invoke-virtual {p0}, Lmnn;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    add-int/2addr v0, p0

    .line 24
    :cond_0
    return v0
    .line 25
.end method

.method public final e()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lmpo;->a:Lmpk;

    .line 2
    .line 3
    instance-of v0, p0, Lmnz;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lmnz;

    .line 8
    .line 9
    invoke-virtual {p0}, Lmnz;->newMutableInstance()Lmnz;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-interface {p0}, Lmpk;->newBuilderForType()Lmpj;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, Lmpj;->n()Lmpk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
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
.end method

.method public final g(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lmpo;->b:Lmqi;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lmqi;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lmic;->x(Ljava/lang/Object;)V

    .line 7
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final h(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lmqa;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p0, p0, Lmpo;->c:Z

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p2}, Lmqa;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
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

.method public final i(Ljava/lang/Object;[BIILmmn;)V
    .locals 10

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lmnz;

    .line 3
    .line 4
    iget-object v1, v0, Lmnz;->unknownFields:Lmqj;

    .line 5
    .line 6
    sget-object v2, Lmqj;->a:Lmqj;

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    new-instance v1, Lmqj;

    .line 11
    .line 12
    invoke-direct {v1}, Lmqj;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, v0, Lmnz;->unknownFields:Lmqj;

    .line 16
    .line 17
    :cond_0
    check-cast p1, Lmnv;

    .line 18
    .line 19
    invoke-virtual {p1}, Lmnv;->b()Lmnn;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 v0, 0x0

    .line 24
    move-object v2, v0

    .line 25
    :goto_0
    if-ge p3, p4, :cond_a

    .line 26
    .line 27
    invoke-static {p2, p3, p5}, Lmmo;->m([BILmmn;)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    iget p3, p5, Lmmn;->a:I

    .line 32
    .line 33
    sget v3, Lmqt;->a:I

    .line 34
    .line 35
    const/4 v5, 0x2

    .line 36
    if-eq p3, v3, :cond_3

    .line 37
    .line 38
    invoke-static {p3}, Lmqt;->b(I)I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-ne v3, v5, :cond_2

    .line 43
    .line 44
    iget-object v2, p5, Lmmn;->d:Lmnl;

    .line 45
    .line 46
    iget-object v3, p0, Lmpo;->a:Lmpk;

    .line 47
    .line 48
    invoke-static {p3}, Lmqt;->a(I)I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-virtual {v2, v3, v5}, Lmnl;->b(Lmpk;I)Lmnx;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    if-eqz v8, :cond_1

    .line 57
    .line 58
    iget-object p3, v8, Lmnx;->c:Lmpk;

    .line 59
    .line 60
    sget-object v2, Lmpt;->a:Lmpt;

    .line 61
    .line 62
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-virtual {v2, p3}, Lmpt;->a(Ljava/lang/Class;)Lmpz;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-static {p3, p2, v4, p4, p5}, Lmmo;->f(Lmpz;[BIILmmn;)I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    iget-object v2, p5, Lmmn;->c:Ljava/lang/Object;

    .line 75
    .line 76
    iget-object v3, v8, Lmnx;->d:Lmnw;

    .line 77
    .line 78
    invoke-virtual {p1, v3, v2}, Lmnn;->m(Lmnw;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    move v2, p3

    .line 83
    move-object v3, p2

    .line 84
    move v5, p4

    .line 85
    move-object v6, v1

    .line 86
    move-object v7, p5

    .line 87
    invoke-static/range {v2 .. v7}, Lmmo;->l(I[BIILmqj;Lmmn;)I

    .line 88
    .line 89
    .line 90
    move-result p3

    .line 91
    :goto_1
    move-object v2, v8

    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-static {p3, p2, v4, p4, p5}, Lmmo;->s(I[BIILmmn;)I

    .line 94
    .line 95
    .line 96
    move-result p3

    .line 97
    goto :goto_0

    .line 98
    :cond_3
    const/4 p3, 0x0

    .line 99
    move-object v3, v0

    .line 100
    :goto_2
    if-ge v4, p4, :cond_8

    .line 101
    .line 102
    invoke-static {p2, v4, p5}, Lmmo;->m([BILmmn;)I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    iget v6, p5, Lmmn;->a:I

    .line 107
    .line 108
    invoke-static {v6}, Lmqt;->a(I)I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    invoke-static {v6}, Lmqt;->b(I)I

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-eq v7, v5, :cond_6

    .line 117
    .line 118
    const/4 v9, 0x3

    .line 119
    if-eq v7, v9, :cond_4

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_4
    if-eqz v2, :cond_5

    .line 123
    .line 124
    iget-object v6, v2, Lmnx;->c:Lmpk;

    .line 125
    .line 126
    sget-object v7, Lmpt;->a:Lmpt;

    .line 127
    .line 128
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    invoke-virtual {v7, v6}, Lmpt;->a(Ljava/lang/Class;)Lmpz;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-static {v6, p2, v4, p4, p5}, Lmmo;->f(Lmpz;[BIILmmn;)I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    iget-object v6, p5, Lmmn;->c:Ljava/lang/Object;

    .line 141
    .line 142
    iget-object v7, v2, Lmnx;->d:Lmnw;

    .line 143
    .line 144
    invoke-virtual {p1, v7, v6}, Lmnn;->m(Lmnw;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_5
    if-ne v8, v5, :cond_7

    .line 149
    .line 150
    invoke-static {p2, v4, p5}, Lmmo;->c([BILmmn;)I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    iget-object v3, p5, Lmmn;->c:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v3, Lmmy;

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_6
    if-nez v8, :cond_7

    .line 160
    .line 161
    invoke-static {p2, v4, p5}, Lmmo;->m([BILmmn;)I

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    iget p3, p5, Lmmn;->a:I

    .line 166
    .line 167
    iget-object v2, p5, Lmmn;->d:Lmnl;

    .line 168
    .line 169
    iget-object v6, p0, Lmpo;->a:Lmpk;

    .line 170
    .line 171
    invoke-virtual {v2, v6, p3}, Lmnl;->b(Lmpk;I)Lmnx;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    goto :goto_2

    .line 176
    :cond_7
    :goto_3
    sget v7, Lmqt;->b:I

    .line 177
    .line 178
    if-eq v6, v7, :cond_8

    .line 179
    .line 180
    invoke-static {v6, p2, v4, p4, p5}, Lmmo;->s(I[BIILmmn;)I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    goto :goto_2

    .line 185
    :cond_8
    if-eqz v3, :cond_9

    .line 186
    .line 187
    invoke-static {p3, v5}, Lmqt;->c(II)I

    .line 188
    .line 189
    .line 190
    move-result p3

    .line 191
    invoke-virtual {v1, p3, v3}, Lmqj;->e(ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :cond_9
    move p3, v4

    .line 195
    goto/16 :goto_0

    .line 196
    .line 197
    :cond_a
    if-ne p3, p4, :cond_b

    .line 198
    .line 199
    return-void

    .line 200
    :cond_b
    new-instance p0, Lmor;

    .line 201
    .line 202
    const-string p1, "Failed to parse the message."

    .line 203
    .line 204
    invoke-direct {p0, p1}, Lmor;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p0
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
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
.end method

.method public final j(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    invoke-static {p1}, Lmqi;->f(Ljava/lang/Object;)Lmqj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p2}, Lmqi;->f(Ljava/lang/Object;)Lmqj;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    iget-boolean p0, p0, Lmpo;->c:Z

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-static {p1}, Lmic;->u(Ljava/lang/Object;)Lmnn;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p2}, Lmic;->u(Ljava/lang/Object;)Lmnn;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Lmnn;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0

    .line 34
    :cond_1
    const/4 p0, 0x1

    .line 35
    return p0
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

.method public final k(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lmic;->u(Ljava/lang/Object;)Lmnn;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lmnn;->i()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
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

.method public final l(Ljava/lang/Object;Lmnd;Lmnl;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lmpo;->b:Lmqi;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lmqi;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {p1}, Lmic;->v(Ljava/lang/Object;)Lmnn;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    :cond_0
    :goto_0
    :try_start_0
    invoke-virtual {p2}, Lmnd;->c()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const v4, 0x7fffffff

    .line 16
    .line 17
    .line 18
    if-ne v3, v4, :cond_1

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    iget v3, p2, Lmnd;->a:I

    .line 22
    .line 23
    sget v5, Lmqt;->a:I

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    if-eq v3, v5, :cond_5

    .line 27
    .line 28
    invoke-static {v3}, Lmqt;->b(I)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x2

    .line 33
    if-ne v4, v5, :cond_3

    .line 34
    .line 35
    iget-object v4, p0, Lmpo;->a:Lmpk;

    .line 36
    .line 37
    invoke-static {v3}, Lmqt;->a(I)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-virtual {p3, v4, v3}, Lmnl;->b(Lmpk;I)Lmnx;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    invoke-static {p2, v3, p3, v2}, Lmic;->w(Lmnd;Ljava/lang/Object;Lmnl;Lmnn;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-virtual {v0, v1, p2, v6}, Lmqi;->a(Ljava/lang/Object;Lmnd;I)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-virtual {p2}, Lmnd;->P()Z

    .line 57
    .line 58
    .line 59
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    :goto_1
    if-eqz v3, :cond_4

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_4
    :goto_2
    check-cast v1, Lmqj;

    .line 64
    .line 65
    invoke-static {p1, v1}, Lmqi;->g(Ljava/lang/Object;Lmqj;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_5
    const/4 v3, 0x0

    .line 70
    move-object v5, v3

    .line 71
    move v7, v6

    .line 72
    :cond_6
    :goto_3
    :try_start_1
    invoke-virtual {p2}, Lmnd;->c()I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-ne v8, v4, :cond_7

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_7
    iget v8, p2, Lmnd;->a:I

    .line 80
    .line 81
    sget v9, Lmqt;->c:I

    .line 82
    .line 83
    if-ne v8, v9, :cond_8

    .line 84
    .line 85
    invoke-virtual {p2}, Lmnd;->i()I

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    iget-object v3, p0, Lmpo;->a:Lmpk;

    .line 90
    .line 91
    invoke-virtual {p3, v3, v7}, Lmnl;->b(Lmpk;I)Lmnx;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    goto :goto_3

    .line 96
    :cond_8
    sget v9, Lmqt;->d:I

    .line 97
    .line 98
    if-ne v8, v9, :cond_a

    .line 99
    .line 100
    if-eqz v3, :cond_9

    .line 101
    .line 102
    invoke-static {p2, v3, p3, v2}, Lmic;->w(Lmnd;Ljava/lang/Object;Lmnl;Lmnn;)V

    .line 103
    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_9
    invoke-virtual {p2}, Lmnd;->o()Lmmy;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    goto :goto_3

    .line 111
    :cond_a
    invoke-virtual {p2}, Lmnd;->P()Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-nez v8, :cond_6

    .line 116
    .line 117
    :goto_4
    iget v4, p2, Lmnd;->a:I

    .line 118
    .line 119
    sget v8, Lmqt;->b:I

    .line 120
    .line 121
    if-ne v4, v8, :cond_c

    .line 122
    .line 123
    if-eqz v5, :cond_0

    .line 124
    .line 125
    if-eqz v3, :cond_b

    .line 126
    .line 127
    iget-object v4, v3, Lmnx;->c:Lmpk;

    .line 128
    .line 129
    invoke-interface {v4}, Lmpk;->newBuilderForType()Lmpj;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v5}, Lmmy;->k()Lmnc;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-interface {v4, v5, p3}, Lmpj;->g(Lmnc;Lmnl;)V

    .line 138
    .line 139
    .line 140
    iget-object v3, v3, Lmnx;->d:Lmnw;

    .line 141
    .line 142
    invoke-interface {v4}, Lmpj;->n()Lmpk;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    invoke-virtual {v2, v3, v4}, Lmnn;->m(Lmnw;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v5, v6}, Lmnc;->z(I)V

    .line 150
    .line 151
    .line 152
    goto/16 :goto_0

    .line 153
    .line 154
    :cond_b
    invoke-virtual {v0, v1, v7, v5}, Lmqi;->c(Ljava/lang/Object;ILmmy;)V

    .line 155
    .line 156
    .line 157
    goto/16 :goto_0

    .line 158
    .line 159
    :cond_c
    new-instance p0, Lmor;

    .line 160
    .line 161
    const-string p2, "Protocol message end-group tag did not match expected tag."

    .line 162
    .line 163
    invoke-direct {p0, p2}, Lmor;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 167
    :catchall_0
    move-exception p0

    .line 168
    check-cast v1, Lmqj;

    .line 169
    .line 170
    invoke-static {p1, v1}, Lmqi;->g(Ljava/lang/Object;Lmqj;)V

    .line 171
    .line 172
    .line 173
    throw p0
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
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method public final m(Ljava/lang/Object;Lnzl;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lmic;->u(Ljava/lang/Object;)Lmnn;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lmnn;->d()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Map$Entry;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lmnw;

    .line 26
    .line 27
    invoke-virtual {v1}, Lmnw;->a()Lmqs;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Lmqs;->i:Lmqs;

    .line 32
    .line 33
    if-ne v2, v3, :cond_1

    .line 34
    .line 35
    iget-boolean v2, v1, Lmnw;->c:Z

    .line 36
    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    instance-of v2, v0, Lmou;

    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    iget v1, v1, Lmnw;->a:I

    .line 44
    .line 45
    check-cast v0, Lmou;

    .line 46
    .line 47
    iget-object v0, v0, Lmou;->a:Ljava/util/Map$Entry;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lmow;

    .line 54
    .line 55
    invoke-virtual {v0}, Lmox;->a()Lmmy;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p2, v1, v0}, Lnzl;->r(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget v1, v1, Lmnw;->a:I

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p2, v1, v0}, Lnzl;->r(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 74
    .line 75
    const-string p1, "Found invalid MessageSet item."

    .line 76
    .line 77
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p0

    .line 81
    :cond_2
    invoke-static {p1}, Lmqi;->f(Ljava/lang/Object;)Lmqj;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    const/4 p1, 0x0

    .line 86
    :goto_1
    iget v0, p0, Lmqj;->b:I

    .line 87
    .line 88
    if-ge p1, v0, :cond_3

    .line 89
    .line 90
    iget-object v0, p0, Lmqj;->c:[I

    .line 91
    .line 92
    aget v0, v0, p1

    .line 93
    .line 94
    invoke-static {v0}, Lmqt;->a(I)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    iget-object v1, p0, Lmqj;->d:[Ljava/lang/Object;

    .line 99
    .line 100
    aget-object v1, v1, p1

    .line 101
    .line 102
    invoke-virtual {p2, v0, v1}, Lnzl;->r(ILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    add-int/lit8 p1, p1, 0x1

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_3
    return-void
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
