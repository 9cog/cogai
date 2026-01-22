.class public final Loti;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public final f:Ljava/util/List;

.field public g:Ljava/util/List;

.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Loti;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Loti;->c:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    iput v1, p0, Loti;->e:I

    .line 12
    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Loti;->f:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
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

.method private final d()I
    .locals 2

    .line 1
    iget v0, p0, Loti;->e:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    sget-object v0, Lotj;->a:[C

    .line 8
    .line 9
    iget-object p0, p0, Loti;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {p0}, Logo;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lnxl;->L(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method


# virtual methods
.method public final a()Lotj;
    .locals 13

    .line 1
    iget-object v1, p0, Loti;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v1, :cond_6

    .line 4
    .line 5
    sget-object v0, Lotj;->a:[C

    .line 6
    .line 7
    iget-object v0, p0, Loti;->b:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x7

    .line 11
    invoke-static {v0, v2, v2, v2, v3}, Lnxl;->M(Ljava/lang/String;IIZI)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    iget-object v0, p0, Loti;->c:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v2, v2, v2, v3}, Lnxl;->M(Ljava/lang/String;IIZI)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    iget-object v6, p0, Loti;->d:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v6, :cond_5

    .line 24
    .line 25
    invoke-direct {p0}, Loti;->d()I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    iget-object v0, p0, Loti;->f:Ljava/util/List;

    .line 30
    .line 31
    new-instance v8, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 34
    .line 35
    .line 36
    move-result v9

    .line 37
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    if-eqz v9, :cond_0

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    check-cast v9, Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v9, v2, v2, v2, v3}, Lnxl;->M(Ljava/lang/String;IIZI)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    iget-object v0, p0, Loti;->g:Ljava/util/List;

    .line 65
    .line 66
    const/4 v8, 0x0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    new-instance v9, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_3

    .line 87
    .line 88
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    check-cast v10, Ljava/lang/String;

    .line 93
    .line 94
    if-eqz v10, :cond_1

    .line 95
    .line 96
    const/4 v11, 0x1

    .line 97
    const/4 v12, 0x3

    .line 98
    invoke-static {v10, v2, v2, v11, v12}, Lnxl;->M(Ljava/lang/String;IIZI)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    goto :goto_2

    .line 103
    :cond_1
    move-object v10, v8

    .line 104
    :goto_2
    invoke-interface {v9, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    move-object v9, v8

    .line 109
    :cond_3
    iget-object v0, p0, Loti;->h:Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v0, :cond_4

    .line 112
    .line 113
    invoke-static {v0, v2, v2, v2, v3}, Lnxl;->M(Ljava/lang/String;IIZI)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    move-object v8, v0

    .line 118
    :cond_4
    invoke-virtual {p0}, Loti;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    new-instance v10, Lotj;

    .line 123
    .line 124
    move-object v0, v10

    .line 125
    move-object v2, v4

    .line 126
    move-object v3, v5

    .line 127
    move-object v4, v6

    .line 128
    move v5, v7

    .line 129
    move-object v6, v9

    .line 130
    move-object v7, v8

    .line 131
    move-object v8, p0

    .line 132
    invoke-direct/range {v0 .. v8}, Lotj;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-object v10

    .line 136
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 137
    .line 138
    const-string v0, "host == null"

    .line 139
    .line 140
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p0

    .line 144
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    const-string v0, "scheme == null"

    .line 147
    .line 148
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0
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
.end method

.method public final b(Ljava/lang/String;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    sget-object v1, Lotj;->a:[C

    .line 5
    .line 6
    const/4 v9, 0x0

    .line 7
    const/16 v10, 0xd3

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    const-string v5, " \"\'<>#"

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x1

    .line 16
    move-object v2, p1

    .line 17
    invoke-static/range {v2 .. v10}, Lnxl;->O(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-static {p1}, Lnxl;->N(Ljava/lang/String;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_0
    iput-object v0, p0, Loti;->g:Ljava/util/List;

    .line 28
    .line 29
    return-void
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
.end method

.method public final c(Lotj;Ljava/lang/String;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v10, p2

    .line 6
    .line 7
    const-string v2, "input"

    .line 8
    .line 9
    invoke-static {v10, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v2, Loty;->a:[B

    .line 13
    .line 14
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v11, 0x0

    .line 19
    invoke-static {v10, v11, v2}, Loty;->d(Ljava/lang/String;II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-static {v10, v2, v3}, Loty;->e(Ljava/lang/String;II)I

    .line 28
    .line 29
    .line 30
    move-result v12

    .line 31
    sub-int v3, v12, v2

    .line 32
    .line 33
    const/16 v13, 0x5b

    .line 34
    .line 35
    const/16 v14, 0x3a

    .line 36
    .line 37
    const/4 v15, -0x1

    .line 38
    const/4 v4, 0x2

    .line 39
    if-ge v3, v4, :cond_1

    .line 40
    .line 41
    :cond_0
    :goto_0
    move v3, v15

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    invoke-virtual {v10, v2}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    const/16 v5, 0x61

    .line 48
    .line 49
    invoke-static {v3, v5}, Logo;->a(II)I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    const/16 v7, 0x41

    .line 54
    .line 55
    if-ltz v6, :cond_2

    .line 56
    .line 57
    const/16 v6, 0x7a

    .line 58
    .line 59
    invoke-static {v3, v6}, Logo;->a(II)I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-lez v6, :cond_3

    .line 64
    .line 65
    :cond_2
    invoke-static {v3, v7}, Logo;->a(II)I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-ltz v6, :cond_0

    .line 70
    .line 71
    const/16 v6, 0x5a

    .line 72
    .line 73
    invoke-static {v3, v6}, Logo;->a(II)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-lez v3, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    add-int/lit8 v3, v2, 0x1

    .line 81
    .line 82
    :goto_1
    if-ge v3, v12, :cond_0

    .line 83
    .line 84
    invoke-virtual {v10, v3}, Ljava/lang/String;->charAt(I)C

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-lt v6, v5, :cond_4

    .line 89
    .line 90
    const/16 v8, 0x7b

    .line 91
    .line 92
    if-ge v6, v8, :cond_4

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    if-lt v6, v7, :cond_5

    .line 96
    .line 97
    if-lt v6, v13, :cond_7

    .line 98
    .line 99
    :cond_5
    const/16 v8, 0x30

    .line 100
    .line 101
    if-lt v6, v8, :cond_6

    .line 102
    .line 103
    if-lt v6, v14, :cond_7

    .line 104
    .line 105
    :cond_6
    const/16 v8, 0x2b

    .line 106
    .line 107
    if-eq v6, v8, :cond_7

    .line 108
    .line 109
    const/16 v8, 0x2d

    .line 110
    .line 111
    if-eq v6, v8, :cond_7

    .line 112
    .line 113
    const/16 v8, 0x2e

    .line 114
    .line 115
    if-eq v6, v8, :cond_7

    .line 116
    .line 117
    if-eq v6, v14, :cond_8

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_7
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_8
    :goto_3
    const-string v9, "substring(...)"

    .line 124
    .line 125
    const/4 v8, 0x1

    .line 126
    if-eq v3, v15, :cond_b

    .line 127
    .line 128
    const-string v5, "https:"

    .line 129
    .line 130
    invoke-static {v10, v5, v2, v8}, Logy;->n(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    if-eqz v5, :cond_9

    .line 135
    .line 136
    const-string v3, "https"

    .line 137
    .line 138
    iput-object v3, v0, Loti;->a:Ljava/lang/String;

    .line 139
    .line 140
    add-int/lit8 v2, v2, 0x6

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_9
    const-string v5, "http:"

    .line 144
    .line 145
    invoke-static {v10, v5, v2, v8}, Logy;->n(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    if-eqz v5, :cond_a

    .line 150
    .line 151
    const-string v3, "http"

    .line 152
    .line 153
    iput-object v3, v0, Loti;->a:Ljava/lang/String;

    .line 154
    .line 155
    add-int/lit8 v2, v2, 0x5

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 159
    .line 160
    invoke-virtual {v10, v11, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-static {v1, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    new-instance v2, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    const-string v3, "Expected URL scheme \'http\' or \'https\' but was \'"

    .line 170
    .line 171
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const-string v1, "\'"

    .line 178
    .line 179
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw v0

    .line 190
    :cond_b
    if-eqz v1, :cond_2c

    .line 191
    .line 192
    iget-object v3, v1, Lotj;->b:Ljava/lang/String;

    .line 193
    .line 194
    iput-object v3, v0, Loti;->a:Ljava/lang/String;

    .line 195
    .line 196
    :goto_4
    move v3, v2

    .line 197
    move v5, v11

    .line 198
    :goto_5
    const/16 v7, 0x5c

    .line 199
    .line 200
    const/16 v6, 0x2f

    .line 201
    .line 202
    if-ge v3, v12, :cond_d

    .line 203
    .line 204
    invoke-virtual {v10, v3}, Ljava/lang/String;->charAt(I)C

    .line 205
    .line 206
    .line 207
    move-result v8

    .line 208
    if-eq v8, v6, :cond_c

    .line 209
    .line 210
    if-eq v8, v7, :cond_c

    .line 211
    .line 212
    goto :goto_6

    .line 213
    :cond_c
    add-int/lit8 v5, v5, 0x1

    .line 214
    .line 215
    add-int/lit8 v3, v3, 0x1

    .line 216
    .line 217
    const/4 v8, 0x1

    .line 218
    goto :goto_5

    .line 219
    :cond_d
    :goto_6
    const/16 v8, 0x3f

    .line 220
    .line 221
    const/16 v3, 0x23

    .line 222
    .line 223
    if-ge v5, v4, :cond_11

    .line 224
    .line 225
    if-eqz v1, :cond_11

    .line 226
    .line 227
    iget-object v4, v0, Loti;->a:Ljava/lang/String;

    .line 228
    .line 229
    iget-object v15, v1, Lotj;->b:Ljava/lang/String;

    .line 230
    .line 231
    invoke-static {v15, v4}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    if-nez v4, :cond_e

    .line 236
    .line 237
    goto :goto_7

    .line 238
    :cond_e
    invoke-virtual/range {p1 .. p1}, Lotj;->d()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    iput-object v4, v0, Loti;->b:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual/range {p1 .. p1}, Lotj;->a()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    iput-object v4, v0, Loti;->c:Ljava/lang/String;

    .line 249
    .line 250
    iget-object v4, v1, Lotj;->c:Ljava/lang/String;

    .line 251
    .line 252
    iput-object v4, v0, Loti;->d:Ljava/lang/String;

    .line 253
    .line 254
    iget v4, v1, Lotj;->d:I

    .line 255
    .line 256
    iput v4, v0, Loti;->e:I

    .line 257
    .line 258
    iget-object v4, v0, Loti;->f:Ljava/util/List;

    .line 259
    .line 260
    invoke-interface {v4}, Ljava/util/List;->clear()V

    .line 261
    .line 262
    .line 263
    iget-object v4, v0, Loti;->f:Ljava/util/List;

    .line 264
    .line 265
    invoke-virtual/range {p1 .. p1}, Lotj;->h()Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    invoke-interface {v4, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 270
    .line 271
    .line 272
    if-eq v2, v12, :cond_f

    .line 273
    .line 274
    invoke-virtual {v10, v2}, Ljava/lang/String;->charAt(I)C

    .line 275
    .line 276
    .line 277
    move-result v4

    .line 278
    if-ne v4, v3, :cond_10

    .line 279
    .line 280
    :cond_f
    invoke-virtual/range {p1 .. p1}, Lotj;->c()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v0, v1}, Loti;->b(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    :cond_10
    move/from16 v18, v12

    .line 288
    .line 289
    const/16 v16, 0x1

    .line 290
    .line 291
    goto/16 :goto_10

    .line 292
    .line 293
    :cond_11
    :goto_7
    add-int/2addr v2, v5

    .line 294
    move v15, v2

    .line 295
    move/from16 v17, v11

    .line 296
    .line 297
    move/from16 v18, v17

    .line 298
    .line 299
    :goto_8
    const-string v1, "@/\\?#"

    .line 300
    .line 301
    invoke-static {v10, v1, v15, v12}, Loty;->b(Ljava/lang/String;Ljava/lang/String;II)I

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    if-eq v5, v12, :cond_16

    .line 306
    .line 307
    invoke-virtual {v10, v5}, Ljava/lang/String;->charAt(I)C

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    if-eq v1, v3, :cond_16

    .line 312
    .line 313
    if-eq v1, v6, :cond_16

    .line 314
    .line 315
    if-eq v1, v7, :cond_16

    .line 316
    .line 317
    if-eq v1, v8, :cond_16

    .line 318
    .line 319
    const/16 v2, 0x40

    .line 320
    .line 321
    if-eq v1, v2, :cond_12

    .line 322
    .line 323
    goto :goto_8

    .line 324
    :cond_12
    const-string v4, "%40"

    .line 325
    .line 326
    if-nez v17, :cond_15

    .line 327
    .line 328
    invoke-static {v10, v14, v15, v5}, Loty;->a(Ljava/lang/String;CII)I

    .line 329
    .line 330
    .line 331
    move-result v2

    .line 332
    sget-object v1, Lotj;->a:[C

    .line 333
    .line 334
    const/16 v19, 0x0

    .line 335
    .line 336
    const/16 v20, 0xf0

    .line 337
    .line 338
    const-string v21, " \"\':;<=>@[]^`{}|/\\?#"

    .line 339
    .line 340
    const/16 v22, 0x1

    .line 341
    .line 342
    const/16 v23, 0x0

    .line 343
    .line 344
    const/16 v24, 0x0

    .line 345
    .line 346
    move-object/from16 v1, p2

    .line 347
    .line 348
    move/from16 p1, v2

    .line 349
    .line 350
    move v2, v15

    .line 351
    move v15, v3

    .line 352
    move/from16 v3, p1

    .line 353
    .line 354
    move-object v11, v4

    .line 355
    move-object/from16 v4, v21

    .line 356
    .line 357
    move v13, v5

    .line 358
    move/from16 v5, v22

    .line 359
    .line 360
    move/from16 v6, v23

    .line 361
    .line 362
    move/from16 v7, v24

    .line 363
    .line 364
    const/16 v16, 0x1

    .line 365
    .line 366
    move/from16 v8, v19

    .line 367
    .line 368
    move-object/from16 v25, v9

    .line 369
    .line 370
    move/from16 v9, v20

    .line 371
    .line 372
    invoke-static/range {v1 .. v9}, Lnxl;->O(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    if-eqz v18, :cond_13

    .line 377
    .line 378
    iget-object v2, v0, Loti;->b:Ljava/lang/String;

    .line 379
    .line 380
    new-instance v3, Ljava/lang/StringBuilder;

    .line 381
    .line 382
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    :cond_13
    iput-object v1, v0, Loti;->b:Ljava/lang/String;

    .line 399
    .line 400
    move/from16 v1, p1

    .line 401
    .line 402
    if-eq v1, v13, :cond_14

    .line 403
    .line 404
    add-int/lit8 v2, v1, 0x1

    .line 405
    .line 406
    const/4 v8, 0x0

    .line 407
    const/16 v9, 0xf0

    .line 408
    .line 409
    const-string v4, " \"\':;<=>@[]^`{}|/\\?#"

    .line 410
    .line 411
    const/4 v5, 0x1

    .line 412
    const/4 v6, 0x0

    .line 413
    const/4 v7, 0x0

    .line 414
    move-object/from16 v1, p2

    .line 415
    .line 416
    move v3, v13

    .line 417
    invoke-static/range {v1 .. v9}, Lnxl;->O(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    iput-object v1, v0, Loti;->c:Ljava/lang/String;

    .line 422
    .line 423
    move/from16 v8, v16

    .line 424
    .line 425
    goto :goto_9

    .line 426
    :cond_14
    move/from16 v8, v17

    .line 427
    .line 428
    :goto_9
    move/from16 v17, v8

    .line 429
    .line 430
    move/from16 v18, v16

    .line 431
    .line 432
    goto :goto_a

    .line 433
    :cond_15
    move-object v11, v4

    .line 434
    move v13, v5

    .line 435
    move-object/from16 v25, v9

    .line 436
    .line 437
    const/16 v16, 0x1

    .line 438
    .line 439
    move v9, v3

    .line 440
    iget-object v8, v0, Loti;->c:Ljava/lang/String;

    .line 441
    .line 442
    sget-object v1, Lotj;->a:[C

    .line 443
    .line 444
    const/16 v19, 0x0

    .line 445
    .line 446
    const/16 v20, 0xf0

    .line 447
    .line 448
    const-string v4, " \"\':;<=>@[]^`{}|/\\?#"

    .line 449
    .line 450
    const/4 v5, 0x1

    .line 451
    const/4 v6, 0x0

    .line 452
    const/4 v7, 0x0

    .line 453
    move-object/from16 v1, p2

    .line 454
    .line 455
    move v2, v15

    .line 456
    move v3, v13

    .line 457
    move-object v15, v8

    .line 458
    move/from16 v8, v19

    .line 459
    .line 460
    move/from16 v9, v20

    .line 461
    .line 462
    invoke-static/range {v1 .. v9}, Lnxl;->O(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    new-instance v2, Ljava/lang/StringBuilder;

    .line 467
    .line 468
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    iput-object v1, v0, Loti;->c:Ljava/lang/String;

    .line 485
    .line 486
    :goto_a
    add-int/lit8 v15, v13, 0x1

    .line 487
    .line 488
    move-object/from16 v9, v25

    .line 489
    .line 490
    const/16 v3, 0x23

    .line 491
    .line 492
    const/16 v6, 0x2f

    .line 493
    .line 494
    const/16 v7, 0x5c

    .line 495
    .line 496
    const/16 v8, 0x3f

    .line 497
    .line 498
    const/4 v11, 0x0

    .line 499
    const/16 v13, 0x5b

    .line 500
    .line 501
    goto/16 :goto_8

    .line 502
    .line 503
    :cond_16
    move v13, v5

    .line 504
    move-object/from16 v25, v9

    .line 505
    .line 506
    const/16 v16, 0x1

    .line 507
    .line 508
    move v5, v15

    .line 509
    :goto_b
    if-ge v5, v13, :cond_1a

    .line 510
    .line 511
    invoke-virtual {v10, v5}, Ljava/lang/String;->charAt(I)C

    .line 512
    .line 513
    .line 514
    move-result v1

    .line 515
    if-eq v1, v14, :cond_19

    .line 516
    .line 517
    const/16 v2, 0x5b

    .line 518
    .line 519
    if-eq v1, v2, :cond_17

    .line 520
    .line 521
    goto :goto_c

    .line 522
    :cond_17
    add-int/lit8 v5, v5, 0x1

    .line 523
    .line 524
    if-ge v5, v13, :cond_18

    .line 525
    .line 526
    invoke-virtual {v10, v5}, Ljava/lang/String;->charAt(I)C

    .line 527
    .line 528
    .line 529
    move-result v1

    .line 530
    const/16 v3, 0x5d

    .line 531
    .line 532
    if-ne v1, v3, :cond_17

    .line 533
    .line 534
    :cond_18
    :goto_c
    add-int/lit8 v5, v5, 0x1

    .line 535
    .line 536
    goto :goto_b

    .line 537
    :cond_19
    move v11, v5

    .line 538
    goto :goto_d

    .line 539
    :cond_1a
    move v11, v13

    .line 540
    :goto_d
    add-int/lit8 v14, v11, 0x1

    .line 541
    .line 542
    const-string v9, "\""

    .line 543
    .line 544
    const/4 v1, 0x4

    .line 545
    if-ge v14, v13, :cond_1e

    .line 546
    .line 547
    sget-object v2, Lotj;->a:[C

    .line 548
    .line 549
    const/4 v2, 0x0

    .line 550
    invoke-static {v10, v15, v11, v2, v1}, Lnxl;->M(Ljava/lang/String;IIZI)Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v1

    .line 554
    invoke-static {v1}, Lnxl;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v1

    .line 558
    iput-object v1, v0, Loti;->d:Ljava/lang/String;

    .line 559
    .line 560
    :try_start_0
    const-string v4, ""
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 561
    .line 562
    const/4 v8, 0x0

    .line 563
    const/16 v17, 0xf8

    .line 564
    .line 565
    const/4 v5, 0x0

    .line 566
    const/4 v6, 0x0

    .line 567
    const/4 v7, 0x0

    .line 568
    move-object/from16 v1, p2

    .line 569
    .line 570
    move v2, v14

    .line 571
    move v3, v13

    .line 572
    move/from16 v18, v12

    .line 573
    .line 574
    move-object v12, v9

    .line 575
    move/from16 v9, v17

    .line 576
    .line 577
    :try_start_1
    invoke-static/range {v1 .. v9}, Lnxl;->O(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v1

    .line 581
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 582
    .line 583
    .line 584
    move-result v1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 585
    if-lez v1, :cond_1b

    .line 586
    .line 587
    const/high16 v2, 0x10000

    .line 588
    .line 589
    if-lt v1, v2, :cond_1c

    .line 590
    .line 591
    goto :goto_e

    .line 592
    :catch_0
    move/from16 v18, v12

    .line 593
    .line 594
    move-object v12, v9

    .line 595
    :catch_1
    :cond_1b
    :goto_e
    const/4 v1, -0x1

    .line 596
    :cond_1c
    iput v1, v0, Loti;->e:I

    .line 597
    .line 598
    const/4 v2, -0x1

    .line 599
    if-eq v1, v2, :cond_1d

    .line 600
    .line 601
    move-object/from16 v2, v25

    .line 602
    .line 603
    goto :goto_f

    .line 604
    :cond_1d
    invoke-virtual {v10, v14, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    move-object/from16 v2, v25

    .line 609
    .line 610
    invoke-static {v0, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    new-instance v1, Ljava/lang/StringBuilder;

    .line 614
    .line 615
    const-string v2, "Invalid URL port: \""

    .line 616
    .line 617
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 621
    .line 622
    .line 623
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 631
    .line 632
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 633
    .line 634
    .line 635
    throw v1

    .line 636
    :cond_1e
    move/from16 v18, v12

    .line 637
    .line 638
    move-object/from16 v2, v25

    .line 639
    .line 640
    move-object v12, v9

    .line 641
    sget-object v3, Lotj;->a:[C

    .line 642
    .line 643
    const/4 v3, 0x0

    .line 644
    invoke-static {v10, v15, v11, v3, v1}, Lnxl;->M(Ljava/lang/String;IIZI)Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v1

    .line 648
    invoke-static {v1}, Lnxl;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v1

    .line 652
    iput-object v1, v0, Loti;->d:Ljava/lang/String;

    .line 653
    .line 654
    iget-object v1, v0, Loti;->a:Ljava/lang/String;

    .line 655
    .line 656
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 657
    .line 658
    .line 659
    invoke-static {v1}, Lnxl;->L(Ljava/lang/String;)I

    .line 660
    .line 661
    .line 662
    move-result v1

    .line 663
    iput v1, v0, Loti;->e:I

    .line 664
    .line 665
    :goto_f
    iget-object v1, v0, Loti;->d:Ljava/lang/String;

    .line 666
    .line 667
    if-eqz v1, :cond_2b

    .line 668
    .line 669
    move v2, v13

    .line 670
    :goto_10
    const-string v1, "?#"

    .line 671
    .line 672
    move/from16 v11, v18

    .line 673
    .line 674
    invoke-static {v10, v1, v2, v11}, Loty;->b(Ljava/lang/String;Ljava/lang/String;II)I

    .line 675
    .line 676
    .line 677
    move-result v12

    .line 678
    if-ne v2, v12, :cond_1f

    .line 679
    .line 680
    goto/16 :goto_16

    .line 681
    .line 682
    :cond_1f
    invoke-virtual {v10, v2}, Ljava/lang/String;->charAt(I)C

    .line 683
    .line 684
    .line 685
    move-result v1

    .line 686
    const-string v13, ""

    .line 687
    .line 688
    const/16 v3, 0x2f

    .line 689
    .line 690
    if-eq v1, v3, :cond_20

    .line 691
    .line 692
    const/16 v3, 0x5c

    .line 693
    .line 694
    if-eq v1, v3, :cond_20

    .line 695
    .line 696
    iget-object v1, v0, Loti;->f:Ljava/util/List;

    .line 697
    .line 698
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 699
    .line 700
    .line 701
    move-result v3

    .line 702
    const/4 v4, -0x1

    .line 703
    add-int/2addr v3, v4

    .line 704
    invoke-interface {v1, v3, v13}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    goto :goto_11

    .line 708
    :cond_20
    iget-object v1, v0, Loti;->f:Ljava/util/List;

    .line 709
    .line 710
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 711
    .line 712
    .line 713
    iget-object v1, v0, Loti;->f:Ljava/util/List;

    .line 714
    .line 715
    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 716
    .line 717
    .line 718
    add-int/lit8 v2, v2, 0x1

    .line 719
    .line 720
    :goto_11
    if-ge v2, v12, :cond_28

    .line 721
    .line 722
    const-string v1, "/\\"

    .line 723
    .line 724
    invoke-static {v10, v1, v2, v12}, Loty;->b(Ljava/lang/String;Ljava/lang/String;II)I

    .line 725
    .line 726
    .line 727
    move-result v14

    .line 728
    const/4 v8, 0x0

    .line 729
    const/16 v9, 0xf0

    .line 730
    .line 731
    const-string v4, " \"<>^`{}|/\\?#"

    .line 732
    .line 733
    const/4 v5, 0x1

    .line 734
    const/4 v6, 0x0

    .line 735
    const/4 v7, 0x0

    .line 736
    move-object/from16 v1, p2

    .line 737
    .line 738
    move v3, v14

    .line 739
    invoke-static/range {v1 .. v9}, Lnxl;->O(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v1

    .line 743
    const-string v2, "."

    .line 744
    .line 745
    invoke-static {v1, v2}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    move-result v2

    .line 749
    if-nez v2, :cond_26

    .line 750
    .line 751
    const-string v2, "%2e"

    .line 752
    .line 753
    invoke-static {v1, v2}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 754
    .line 755
    .line 756
    move-result v2

    .line 757
    if-eqz v2, :cond_21

    .line 758
    .line 759
    goto/16 :goto_14

    .line 760
    .line 761
    :cond_21
    const-string v2, ".."

    .line 762
    .line 763
    invoke-static {v1, v2}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 764
    .line 765
    .line 766
    move-result v2

    .line 767
    if-nez v2, :cond_24

    .line 768
    .line 769
    const-string v2, "%2e."

    .line 770
    .line 771
    invoke-static {v1, v2}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 772
    .line 773
    .line 774
    move-result v2

    .line 775
    if-nez v2, :cond_24

    .line 776
    .line 777
    const-string v2, ".%2e"

    .line 778
    .line 779
    invoke-static {v1, v2}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 780
    .line 781
    .line 782
    move-result v2

    .line 783
    if-nez v2, :cond_24

    .line 784
    .line 785
    const-string v2, "%2e%2e"

    .line 786
    .line 787
    invoke-static {v1, v2}, Logy;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 788
    .line 789
    .line 790
    move-result v2

    .line 791
    if-eqz v2, :cond_22

    .line 792
    .line 793
    goto :goto_13

    .line 794
    :cond_22
    iget-object v2, v0, Loti;->f:Ljava/util/List;

    .line 795
    .line 796
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 797
    .line 798
    .line 799
    move-result v3

    .line 800
    const/4 v4, -0x1

    .line 801
    add-int/2addr v3, v4

    .line 802
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 803
    .line 804
    .line 805
    move-result-object v2

    .line 806
    check-cast v2, Ljava/lang/CharSequence;

    .line 807
    .line 808
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 809
    .line 810
    .line 811
    move-result v2

    .line 812
    if-nez v2, :cond_23

    .line 813
    .line 814
    iget-object v2, v0, Loti;->f:Ljava/util/List;

    .line 815
    .line 816
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 817
    .line 818
    .line 819
    move-result v3

    .line 820
    add-int/2addr v3, v4

    .line 821
    invoke-interface {v2, v3, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 822
    .line 823
    .line 824
    goto :goto_12

    .line 825
    :cond_23
    iget-object v2, v0, Loti;->f:Ljava/util/List;

    .line 826
    .line 827
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 828
    .line 829
    .line 830
    :goto_12
    if-ge v14, v12, :cond_26

    .line 831
    .line 832
    iget-object v1, v0, Loti;->f:Ljava/util/List;

    .line 833
    .line 834
    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 835
    .line 836
    .line 837
    goto :goto_14

    .line 838
    :cond_24
    :goto_13
    iget-object v1, v0, Loti;->f:Ljava/util/List;

    .line 839
    .line 840
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 841
    .line 842
    .line 843
    move-result v2

    .line 844
    const/4 v3, -0x1

    .line 845
    add-int/2addr v2, v3

    .line 846
    invoke-interface {v1, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 847
    .line 848
    .line 849
    move-result-object v1

    .line 850
    check-cast v1, Ljava/lang/String;

    .line 851
    .line 852
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 853
    .line 854
    .line 855
    move-result v1

    .line 856
    if-nez v1, :cond_25

    .line 857
    .line 858
    iget-object v1, v0, Loti;->f:Ljava/util/List;

    .line 859
    .line 860
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 861
    .line 862
    .line 863
    move-result v1

    .line 864
    if-nez v1, :cond_25

    .line 865
    .line 866
    iget-object v1, v0, Loti;->f:Ljava/util/List;

    .line 867
    .line 868
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 869
    .line 870
    .line 871
    move-result v2

    .line 872
    add-int/2addr v2, v3

    .line 873
    invoke-interface {v1, v2, v13}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 874
    .line 875
    .line 876
    goto :goto_15

    .line 877
    :cond_25
    iget-object v1, v0, Loti;->f:Ljava/util/List;

    .line 878
    .line 879
    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 880
    .line 881
    .line 882
    goto :goto_15

    .line 883
    :cond_26
    :goto_14
    const/4 v3, -0x1

    .line 884
    :goto_15
    if-ge v14, v12, :cond_27

    .line 885
    .line 886
    add-int/lit8 v2, v14, 0x1

    .line 887
    .line 888
    goto/16 :goto_11

    .line 889
    .line 890
    :cond_27
    move v2, v14

    .line 891
    goto/16 :goto_11

    .line 892
    .line 893
    :cond_28
    :goto_16
    if-ge v12, v11, :cond_29

    .line 894
    .line 895
    invoke-virtual {v10, v12}, Ljava/lang/String;->charAt(I)C

    .line 896
    .line 897
    .line 898
    move-result v1

    .line 899
    const/16 v2, 0x3f

    .line 900
    .line 901
    if-ne v1, v2, :cond_29

    .line 902
    .line 903
    const/16 v13, 0x23

    .line 904
    .line 905
    invoke-static {v10, v13, v12, v11}, Loty;->a(Ljava/lang/String;CII)I

    .line 906
    .line 907
    .line 908
    move-result v14

    .line 909
    add-int/lit8 v2, v12, 0x1

    .line 910
    .line 911
    const/4 v8, 0x0

    .line 912
    const/16 v9, 0xd0

    .line 913
    .line 914
    const-string v4, " \"\'<>#"

    .line 915
    .line 916
    const/4 v5, 0x1

    .line 917
    const/4 v6, 0x0

    .line 918
    const/4 v7, 0x1

    .line 919
    move-object/from16 v1, p2

    .line 920
    .line 921
    move v3, v14

    .line 922
    invoke-static/range {v1 .. v9}, Lnxl;->O(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    .line 923
    .line 924
    .line 925
    move-result-object v1

    .line 926
    invoke-static {v1}, Lnxl;->N(Ljava/lang/String;)Ljava/util/List;

    .line 927
    .line 928
    .line 929
    move-result-object v1

    .line 930
    iput-object v1, v0, Loti;->g:Ljava/util/List;

    .line 931
    .line 932
    move v12, v14

    .line 933
    goto :goto_17

    .line 934
    :cond_29
    const/16 v13, 0x23

    .line 935
    .line 936
    :goto_17
    if-ge v12, v11, :cond_2a

    .line 937
    .line 938
    invoke-virtual {v10, v12}, Ljava/lang/String;->charAt(I)C

    .line 939
    .line 940
    .line 941
    move-result v1

    .line 942
    if-ne v1, v13, :cond_2a

    .line 943
    .line 944
    add-int/lit8 v2, v12, 0x1

    .line 945
    .line 946
    const/4 v8, 0x1

    .line 947
    const/16 v9, 0xb0

    .line 948
    .line 949
    const-string v4, ""

    .line 950
    .line 951
    const/4 v5, 0x1

    .line 952
    const/4 v6, 0x0

    .line 953
    const/4 v7, 0x0

    .line 954
    move-object/from16 v1, p2

    .line 955
    .line 956
    move v3, v11

    .line 957
    invoke-static/range {v1 .. v9}, Lnxl;->O(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    .line 958
    .line 959
    .line 960
    move-result-object v1

    .line 961
    iput-object v1, v0, Loti;->h:Ljava/lang/String;

    .line 962
    .line 963
    :cond_2a
    return-void

    .line 964
    :cond_2b
    invoke-virtual {v10, v15, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object v0

    .line 968
    invoke-static {v0, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 969
    .line 970
    .line 971
    new-instance v1, Ljava/lang/StringBuilder;

    .line 972
    .line 973
    const-string v2, "Invalid URL host: \""

    .line 974
    .line 975
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 976
    .line 977
    .line 978
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 979
    .line 980
    .line 981
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 982
    .line 983
    .line 984
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 985
    .line 986
    .line 987
    move-result-object v0

    .line 988
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 989
    .line 990
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 991
    .line 992
    .line 993
    throw v1

    .line 994
    :cond_2c
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 995
    .line 996
    .line 997
    move-result v0

    .line 998
    const/4 v1, 0x6

    .line 999
    if-le v0, v1, :cond_2d

    .line 1000
    .line 1001
    invoke-static {v10, v1}, Logy;->w(Ljava/lang/String;I)Ljava/lang/String;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v0

    .line 1005
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v0

    .line 1009
    const-string v1, "..."

    .line 1010
    .line 1011
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v0

    .line 1015
    goto :goto_18

    .line 1016
    :cond_2d
    move-object v0, v10

    .line 1017
    :goto_18
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v0

    .line 1021
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1022
    .line 1023
    const-string v2, "Expected URL scheme \'http\' or \'https\' but no scheme was found for "

    .line 1024
    .line 1025
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v0

    .line 1029
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1030
    .line 1031
    .line 1032
    throw v1
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method

.method public final toString()Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Loti;->a:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "://"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-string v1, "//"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-object v1, p0, Loti;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/16 v2, 0x3a

    .line 31
    .line 32
    if-lez v1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget-object v1, p0, Loti;->c:Ljava/lang/String;

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-lez v1, :cond_3

    .line 42
    .line 43
    :goto_1
    iget-object v1, p0, Loti;->b:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Loti;->c:Ljava/lang/String;

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-lez v1, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Loti;->c:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    :cond_2
    const/16 v1, 0x40

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    :cond_3
    iget-object v1, p0, Loti;->d:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    invoke-static {v1, v2}, Logy;->x(Ljava/lang/CharSequence;C)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    const/16 v1, 0x5b

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    iget-object v1, p0, Loti;->d:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const/16 v1, 0x5d

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    iget-object v1, p0, Loti;->d:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    :cond_5
    :goto_2
    iget v1, p0, Loti;->e:I

    .line 101
    .line 102
    const/4 v3, -0x1

    .line 103
    if-ne v1, v3, :cond_6

    .line 104
    .line 105
    iget-object v1, p0, Loti;->a:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v1, :cond_8

    .line 108
    .line 109
    :cond_6
    invoke-direct {p0}, Loti;->d()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    iget-object v3, p0, Loti;->a:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v3, :cond_7

    .line 116
    .line 117
    sget-object v3, Lotj;->a:[C

    .line 118
    .line 119
    iget-object v3, p0, Loti;->a:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v3}, Logo;->b(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v3}, Lnxl;->L(Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-eq v1, v3, :cond_8

    .line 129
    .line 130
    :cond_7
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    :cond_8
    sget-object v1, Lotj;->a:[C

    .line 137
    .line 138
    iget-object v1, p0, Loti;->f:Ljava/util/List;

    .line 139
    .line 140
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    const/4 v3, 0x0

    .line 145
    move v4, v3

    .line 146
    :goto_3
    if-ge v4, v2, :cond_9

    .line 147
    .line 148
    const/16 v5, 0x2f

    .line 149
    .line 150
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    check-cast v5, Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    add-int/lit8 v4, v4, 0x1

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_9
    iget-object v1, p0, Loti;->g:Ljava/util/List;

    .line 166
    .line 167
    if-eqz v1, :cond_e

    .line 168
    .line 169
    const/16 v1, 0x3f

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    iget-object v1, p0, Loti;->g:Ljava/util/List;

    .line 175
    .line 176
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    const-string v2, "<this>"

    .line 180
    .line 181
    invoke-static {v1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    invoke-static {v3, v2}, Logl;->o(II)Lohj;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    const/4 v3, 0x2

    .line 193
    invoke-static {v2, v3}, Logl;->n(Lohi;I)Lohi;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    iget v3, v2, Lohi;->a:I

    .line 198
    .line 199
    iget v4, v2, Lohi;->b:I

    .line 200
    .line 201
    iget v2, v2, Lohi;->c:I

    .line 202
    .line 203
    if-lez v2, :cond_a

    .line 204
    .line 205
    if-le v3, v4, :cond_b

    .line 206
    .line 207
    :cond_a
    if-gez v2, :cond_e

    .line 208
    .line 209
    if-gt v4, v3, :cond_e

    .line 210
    .line 211
    :cond_b
    :goto_4
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    check-cast v5, Ljava/lang/String;

    .line 216
    .line 217
    add-int/lit8 v6, v3, 0x1

    .line 218
    .line 219
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    check-cast v6, Ljava/lang/String;

    .line 224
    .line 225
    if-lez v3, :cond_c

    .line 226
    .line 227
    const/16 v7, 0x26

    .line 228
    .line 229
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    :cond_c
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    if-eqz v6, :cond_d

    .line 236
    .line 237
    const/16 v5, 0x3d

    .line 238
    .line 239
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    :cond_d
    if-eq v3, v4, :cond_e

    .line 246
    .line 247
    add-int/2addr v3, v2

    .line 248
    goto :goto_4

    .line 249
    :cond_e
    iget-object v1, p0, Loti;->h:Ljava/lang/String;

    .line 250
    .line 251
    if-eqz v1, :cond_f

    .line 252
    .line 253
    const/16 v1, 0x23

    .line 254
    .line 255
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    iget-object p0, p0, Loti;->h:Ljava/lang/String;

    .line 259
    .line 260
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    :cond_f
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    return-object p0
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
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method
