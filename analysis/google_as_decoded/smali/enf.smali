.class public final Lenf;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Lenk;

.field final synthetic e:Ljava/lang/Object;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lenk;Ljava/lang/String;Loei;I)V
    .locals 0

    .line 1
    iput p5, p0, Lenf;->f:I

    iput-object p1, p0, Lenf;->e:Ljava/lang/Object;

    iput-object p2, p0, Lenf;->d:Lenk;

    iput-object p3, p0, Lenf;->c:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lenk;Ljava/util/Set;Loei;I)V
    .locals 0

    .line 2
    iput p5, p0, Lenf;->f:I

    iput-object p1, p0, Lenf;->c:Ljava/lang/String;

    iput-object p2, p0, Lenf;->d:Lenk;

    iput-object p3, p0, Lenf;->e:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lenk;Loei;I)V
    .locals 0

    .line 3
    iput p5, p0, Lenf;->f:I

    iput-object p1, p0, Lenf;->c:Ljava/lang/String;

    iput-object p2, p0, Lenf;->e:Ljava/lang/Object;

    iput-object p3, p0, Lenf;->d:Lenk;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/Set;Lenk;Loei;I)V
    .locals 0

    .line 4
    iput p5, p0, Lenf;->f:I

    iput-object p1, p0, Lenf;->c:Ljava/lang/String;

    iput-object p2, p0, Lenf;->e:Ljava/lang/Object;

    iput-object p3, p0, Lenf;->d:Lenk;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lenf;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    check-cast p1, Lokh;

    .line 12
    .line 13
    check-cast p2, Loei;

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, Locn;->a:Locn;

    .line 20
    .line 21
    check-cast p0, Lenf;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lenf;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    check-cast p1, Lokh;

    .line 29
    .line 30
    check-cast p2, Loei;

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    sget-object p1, Locn;->a:Locn;

    .line 37
    .line 38
    check-cast p0, Lenf;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lenf;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    check-cast p1, Lokh;

    .line 46
    .line 47
    check-cast p2, Loei;

    .line 48
    .line 49
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    sget-object p1, Locn;->a:Locn;

    .line 54
    .line 55
    check-cast p0, Lenf;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lenf;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_2
    check-cast p1, Lokh;

    .line 63
    .line 64
    check-cast p2, Loei;

    .line 65
    .line 66
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object p1, Locn;->a:Locn;

    .line 71
    .line 72
    check-cast p0, Lenf;

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lenf;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget v0, p0, Lenf;->f:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eqz v0, :cond_f

    .line 7
    .line 8
    if-eq v0, v3, :cond_9

    .line 9
    .line 10
    const-string v4, "Setting %s to %s"

    .line 11
    .line 12
    if-eq v0, v2, :cond_4

    .line 13
    .line 14
    sget-object v0, Loeq;->a:Loeq;

    .line 15
    .line 16
    iget v5, p0, Lenf;->b:I

    .line 17
    .line 18
    if-eqz v5, :cond_1

    .line 19
    .line 20
    if-eq v5, v3, :cond_0

    .line 21
    .line 22
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-object v3, p0, Lenf;->a:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    sget-object p1, Lenk;->a:Llph;

    .line 36
    .line 37
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v5, p0, Lenf;->c:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v6, p0, Lenf;->e:Ljava/lang/Object;

    .line 44
    .line 45
    invoke-interface {p1, v4, v5, v6}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lenf;->c:Ljava/lang/String;

    .line 49
    .line 50
    new-instance v12, Lelm;

    .line 51
    .line 52
    invoke-static {p1}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    const/16 v10, 0xf

    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v7, 0x0

    .line 61
    const/4 v8, 0x0

    .line 62
    move-object v4, v12

    .line 63
    invoke-direct/range {v4 .. v10}, Lelm;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;I)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lenf;->d:Lenk;

    .line 67
    .line 68
    iget-object v6, p0, Lenf;->c:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v7, p0, Lenf;->e:Ljava/lang/Object;

    .line 71
    .line 72
    new-instance v13, Lene;

    .line 73
    .line 74
    const/4 v10, 0x3

    .line 75
    const/4 v11, 0x0

    .line 76
    const/4 v9, 0x0

    .line 77
    move-object v4, v13

    .line 78
    move-object v5, p1

    .line 79
    move-object v8, v12

    .line 80
    invoke-direct/range {v4 .. v11}, Lene;-><init>(Lenk;Ljava/lang/String;Ljava/util/Set;Lelm;Loei;I[B)V

    .line 81
    .line 82
    .line 83
    iput-object v12, p0, Lenf;->a:Ljava/lang/Object;

    .line 84
    .line 85
    iput v3, p0, Lenf;->b:I

    .line 86
    .line 87
    iget-object p1, p1, Lenk;->b:Lokn;

    .line 88
    .line 89
    invoke-static {p1, v13, p0}, Ldph;->f(Lokn;Lofx;Loei;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eq p1, v0, :cond_3

    .line 94
    .line 95
    move-object v3, v12

    .line 96
    :goto_0
    iget-object p1, p0, Lenf;->c:Ljava/lang/String;

    .line 97
    .line 98
    filled-new-array {p1}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iput-object v1, p0, Lenf;->a:Ljava/lang/Object;

    .line 103
    .line 104
    iput v2, p0, Lenf;->b:I

    .line 105
    .line 106
    check-cast v3, Lelm;

    .line 107
    .line 108
    invoke-virtual {v3, p1, p0}, Lelm;->b([Ljava/lang/String;Loei;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-ne p0, v0, :cond_2

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_2
    :goto_1
    sget-object p0, Locn;->a:Locn;

    .line 116
    .line 117
    return-object p0

    .line 118
    :cond_3
    :goto_2
    return-object v0

    .line 119
    :cond_4
    sget-object v0, Loeq;->a:Loeq;

    .line 120
    .line 121
    iget v5, p0, Lenf;->b:I

    .line 122
    .line 123
    if-eqz v5, :cond_6

    .line 124
    .line 125
    if-eq v5, v3, :cond_5

    .line 126
    .line 127
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_5
    iget-object v3, p0, Lenf;->a:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_6
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    sget-object p1, Lenk;->a:Llph;

    .line 141
    .line 142
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    iget-object v5, p0, Lenf;->c:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v6, p0, Lenf;->e:Ljava/lang/Object;

    .line 149
    .line 150
    invoke-interface {p1, v4, v5, v6}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lenf;->c:Ljava/lang/String;

    .line 154
    .line 155
    new-instance v12, Lelm;

    .line 156
    .line 157
    invoke-static {p1}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    const/4 v9, 0x0

    .line 162
    const/16 v10, 0x17

    .line 163
    .line 164
    const/4 v5, 0x0

    .line 165
    const/4 v6, 0x0

    .line 166
    const/4 v7, 0x0

    .line 167
    move-object v4, v12

    .line 168
    invoke-direct/range {v4 .. v10}, Lelm;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;I)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lenf;->d:Lenk;

    .line 172
    .line 173
    iget-object v6, p0, Lenf;->c:Ljava/lang/String;

    .line 174
    .line 175
    iget-object v4, p0, Lenf;->e:Ljava/lang/Object;

    .line 176
    .line 177
    new-instance v13, Lene;

    .line 178
    .line 179
    move-object v7, v4

    .line 180
    check-cast v7, Ljava/lang/String;

    .line 181
    .line 182
    const/4 v10, 0x2

    .line 183
    const/4 v11, 0x0

    .line 184
    move-object v4, v13

    .line 185
    move-object v5, p1

    .line 186
    move-object v8, v12

    .line 187
    invoke-direct/range {v4 .. v11}, Lene;-><init>(Lenk;Ljava/lang/String;Ljava/lang/String;Lelm;Loei;I[B)V

    .line 188
    .line 189
    .line 190
    iput-object v12, p0, Lenf;->a:Ljava/lang/Object;

    .line 191
    .line 192
    iput v3, p0, Lenf;->b:I

    .line 193
    .line 194
    iget-object p1, p1, Lenk;->b:Lokn;

    .line 195
    .line 196
    invoke-static {p1, v13, p0}, Ldph;->f(Lokn;Lofx;Loei;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    if-eq p1, v0, :cond_8

    .line 201
    .line 202
    move-object v3, v12

    .line 203
    :goto_3
    iget-object p1, p0, Lenf;->c:Ljava/lang/String;

    .line 204
    .line 205
    filled-new-array {p1}, [Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iput-object v1, p0, Lenf;->a:Ljava/lang/Object;

    .line 210
    .line 211
    iput v2, p0, Lenf;->b:I

    .line 212
    .line 213
    check-cast v3, Lelm;

    .line 214
    .line 215
    invoke-virtual {v3, p1, p0}, Lelm;->b([Ljava/lang/String;Loei;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    if-ne p0, v0, :cond_7

    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_7
    :goto_4
    sget-object p0, Locn;->a:Locn;

    .line 223
    .line 224
    return-object p0

    .line 225
    :cond_8
    :goto_5
    return-object v0

    .line 226
    :cond_9
    sget-object v0, Loeq;->a:Loeq;

    .line 227
    .line 228
    iget v4, p0, Lenf;->b:I

    .line 229
    .line 230
    if-eqz v4, :cond_b

    .line 231
    .line 232
    if-eq v4, v3, :cond_a

    .line 233
    .line 234
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    goto :goto_7

    .line 238
    :cond_a
    iget-object v3, p0, Lenf;->a:Ljava/lang/Object;

    .line 239
    .line 240
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    goto :goto_6

    .line 244
    :cond_b
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    iget-object p1, p0, Lenf;->e:Ljava/lang/Object;

    .line 248
    .line 249
    new-instance v11, Lelm;

    .line 250
    .line 251
    invoke-static {p1}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    const/4 v9, 0x0

    .line 256
    const/16 v10, 0x17

    .line 257
    .line 258
    const/4 v5, 0x0

    .line 259
    const/4 v6, 0x0

    .line 260
    const/4 v7, 0x0

    .line 261
    move-object v4, v11

    .line 262
    invoke-direct/range {v4 .. v10}, Lelm;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;I)V

    .line 263
    .line 264
    .line 265
    iget-object p1, p0, Lenf;->d:Lenk;

    .line 266
    .line 267
    iget-object v4, p0, Lenf;->e:Ljava/lang/Object;

    .line 268
    .line 269
    iget-object v7, p0, Lenf;->c:Ljava/lang/String;

    .line 270
    .line 271
    new-instance v12, Lene;

    .line 272
    .line 273
    move-object v6, v4

    .line 274
    check-cast v6, Ljava/lang/String;

    .line 275
    .line 276
    const/4 v10, 0x1

    .line 277
    move-object v4, v12

    .line 278
    move-object v5, p1

    .line 279
    move-object v8, v11

    .line 280
    invoke-direct/range {v4 .. v10}, Lene;-><init>(Lenk;Ljava/lang/String;Ljava/lang/String;Lelm;Loei;I)V

    .line 281
    .line 282
    .line 283
    iput-object v11, p0, Lenf;->a:Ljava/lang/Object;

    .line 284
    .line 285
    iput v3, p0, Lenf;->b:I

    .line 286
    .line 287
    iget-object p1, p1, Lenk;->b:Lokn;

    .line 288
    .line 289
    invoke-static {p1, v12, p0}, Ldph;->f(Lokn;Lofx;Loei;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    if-eq p1, v0, :cond_e

    .line 294
    .line 295
    move-object v3, v11

    .line 296
    :goto_6
    iget-object p1, p0, Lenf;->e:Ljava/lang/Object;

    .line 297
    .line 298
    iput-object v1, p0, Lenf;->a:Ljava/lang/Object;

    .line 299
    .line 300
    iput v2, p0, Lenf;->b:I

    .line 301
    .line 302
    check-cast v3, Lelm;

    .line 303
    .line 304
    iget-object v1, v3, Lelm;->d:Ljava/util/Map;

    .line 305
    .line 306
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    check-cast v1, Lojt;

    .line 311
    .line 312
    if-eqz v1, :cond_d

    .line 313
    .line 314
    invoke-virtual {v1, p0}, Lolt;->y(Loei;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    if-ne p1, v0, :cond_c

    .line 319
    .line 320
    goto :goto_8

    .line 321
    :cond_c
    :goto_7
    return-object p1

    .line 322
    :cond_d
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 323
    .line 324
    check-cast p1, Ljava/lang/String;

    .line 325
    .line 326
    const-string v0, "No string with key "

    .line 327
    .line 328
    const-string v1, " was requested. Did you forget to pass stringKeys in constructor?"

    .line 329
    .line 330
    invoke-static {p1, v0, v1}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    throw p0

    .line 338
    :cond_e
    :goto_8
    return-object v0

    .line 339
    :cond_f
    sget-object v0, Loeq;->a:Loeq;

    .line 340
    .line 341
    iget v4, p0, Lenf;->b:I

    .line 342
    .line 343
    if-eqz v4, :cond_11

    .line 344
    .line 345
    if-eq v4, v3, :cond_10

    .line 346
    .line 347
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    goto :goto_a

    .line 351
    :cond_10
    iget-object v3, p0, Lenf;->a:Ljava/lang/Object;

    .line 352
    .line 353
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    goto :goto_9

    .line 357
    :cond_11
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    iget-object p1, p0, Lenf;->c:Ljava/lang/String;

    .line 361
    .line 362
    new-instance v11, Lelm;

    .line 363
    .line 364
    invoke-static {p1}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 365
    .line 366
    .line 367
    move-result-object v9

    .line 368
    const/16 v10, 0xf

    .line 369
    .line 370
    const/4 v5, 0x0

    .line 371
    const/4 v6, 0x0

    .line 372
    const/4 v7, 0x0

    .line 373
    const/4 v8, 0x0

    .line 374
    move-object v4, v11

    .line 375
    invoke-direct/range {v4 .. v10}, Lelm;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;I)V

    .line 376
    .line 377
    .line 378
    iget-object p1, p0, Lenf;->d:Lenk;

    .line 379
    .line 380
    iget-object v6, p0, Lenf;->c:Ljava/lang/String;

    .line 381
    .line 382
    iget-object v7, p0, Lenf;->e:Ljava/lang/Object;

    .line 383
    .line 384
    new-instance v12, Lene;

    .line 385
    .line 386
    const/4 v9, 0x0

    .line 387
    const/4 v10, 0x0

    .line 388
    move-object v4, v12

    .line 389
    move-object v5, p1

    .line 390
    move-object v8, v11

    .line 391
    invoke-direct/range {v4 .. v10}, Lene;-><init>(Lenk;Ljava/lang/String;Ljava/util/Set;Lelm;Loei;I)V

    .line 392
    .line 393
    .line 394
    iput-object v11, p0, Lenf;->a:Ljava/lang/Object;

    .line 395
    .line 396
    iput v3, p0, Lenf;->b:I

    .line 397
    .line 398
    iget-object p1, p1, Lenk;->b:Lokn;

    .line 399
    .line 400
    invoke-static {p1, v12, p0}, Ldph;->f(Lokn;Lofx;Loei;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object p1

    .line 404
    if-eq p1, v0, :cond_14

    .line 405
    .line 406
    move-object v3, v11

    .line 407
    :goto_9
    iget-object p1, p0, Lenf;->c:Ljava/lang/String;

    .line 408
    .line 409
    iput-object v1, p0, Lenf;->a:Ljava/lang/Object;

    .line 410
    .line 411
    iput v2, p0, Lenf;->b:I

    .line 412
    .line 413
    check-cast v3, Lelm;

    .line 414
    .line 415
    iget-object v1, v3, Lelm;->e:Ljava/util/Map;

    .line 416
    .line 417
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    check-cast v1, Lojt;

    .line 422
    .line 423
    if-eqz v1, :cond_13

    .line 424
    .line 425
    invoke-virtual {v1, p0}, Lolt;->y(Loei;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object p1

    .line 429
    if-ne p1, v0, :cond_12

    .line 430
    .line 431
    goto :goto_b

    .line 432
    :cond_12
    :goto_a
    return-object p1

    .line 433
    :cond_13
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 434
    .line 435
    const-string v0, "No string set with key "

    .line 436
    .line 437
    const-string v1, " was requested. Did you forget to pass stringSetKeys in constructor?"

    .line 438
    .line 439
    invoke-static {p1, v0, v1}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object p1

    .line 443
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    throw p0

    .line 447
    :cond_14
    :goto_b
    return-object v0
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
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 13

    .line 1
    iget p1, p0, Lenf;->f:I

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    new-instance p1, Lenf;

    .line 12
    .line 13
    iget-object v2, p0, Lenf;->c:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p0, Lenf;->e:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v4, p0, Lenf;->d:Lenk;

    .line 18
    .line 19
    const/4 v6, 0x3

    .line 20
    move-object v1, p1

    .line 21
    move-object v5, p2

    .line 22
    invoke-direct/range {v1 .. v6}, Lenf;-><init>(Ljava/lang/String;Ljava/util/Set;Lenk;Loei;I)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    new-instance p1, Lenf;

    .line 27
    .line 28
    iget-object v8, p0, Lenf;->c:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v0, p0, Lenf;->e:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object v10, p0, Lenf;->d:Lenk;

    .line 33
    .line 34
    move-object v9, v0

    .line 35
    check-cast v9, Ljava/lang/String;

    .line 36
    .line 37
    const/4 v12, 0x2

    .line 38
    move-object v7, p1

    .line 39
    move-object v11, p2

    .line 40
    invoke-direct/range {v7 .. v12}, Lenf;-><init>(Ljava/lang/String;Ljava/lang/String;Lenk;Loei;I)V

    .line 41
    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_1
    iget-object p1, p0, Lenf;->e:Ljava/lang/Object;

    .line 45
    .line 46
    iget-object v2, p0, Lenf;->d:Lenk;

    .line 47
    .line 48
    iget-object v3, p0, Lenf;->c:Ljava/lang/String;

    .line 49
    .line 50
    new-instance p0, Lenf;

    .line 51
    .line 52
    move-object v1, p1

    .line 53
    check-cast v1, Ljava/lang/String;

    .line 54
    .line 55
    const/4 v5, 0x1

    .line 56
    move-object v0, p0

    .line 57
    move-object v4, p2

    .line 58
    invoke-direct/range {v0 .. v5}, Lenf;-><init>(Ljava/lang/String;Lenk;Ljava/lang/String;Loei;I)V

    .line 59
    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_2
    new-instance p1, Lenf;

    .line 63
    .line 64
    iget-object v7, p0, Lenf;->c:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v8, p0, Lenf;->d:Lenk;

    .line 67
    .line 68
    iget-object v9, p0, Lenf;->e:Ljava/lang/Object;

    .line 69
    .line 70
    const/4 v11, 0x0

    .line 71
    move-object v6, p1

    .line 72
    move-object v10, p2

    .line 73
    invoke-direct/range {v6 .. v11}, Lenf;-><init>(Ljava/lang/String;Lenk;Ljava/util/Set;Loei;I)V

    .line 74
    .line 75
    .line 76
    return-object p1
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
.end method
