.class final Lene;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:Lenk;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lelm;

.field final synthetic d:Ljava/lang/Object;

.field private synthetic e:Ljava/lang/Object;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Lenk;Ljava/lang/String;Ljava/lang/String;Lelm;Loei;I)V
    .locals 0

    .line 1
    iput p6, p0, Lene;->f:I

    iput-object p1, p0, Lene;->a:Lenk;

    iput-object p2, p0, Lene;->d:Ljava/lang/Object;

    iput-object p3, p0, Lene;->b:Ljava/lang/String;

    iput-object p4, p0, Lene;->c:Lelm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lenk;Ljava/lang/String;Ljava/lang/String;Lelm;Loei;I[B)V
    .locals 0

    .line 2
    iput p6, p0, Lene;->f:I

    iput-object p1, p0, Lene;->a:Lenk;

    iput-object p2, p0, Lene;->b:Ljava/lang/String;

    iput-object p3, p0, Lene;->d:Ljava/lang/Object;

    iput-object p4, p0, Lene;->c:Lelm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lenk;Ljava/lang/String;Ljava/util/Set;Lelm;Loei;I)V
    .locals 0

    .line 3
    iput p6, p0, Lene;->f:I

    iput-object p1, p0, Lene;->a:Lenk;

    iput-object p2, p0, Lene;->b:Ljava/lang/String;

    iput-object p3, p0, Lene;->d:Ljava/lang/Object;

    iput-object p4, p0, Lene;->c:Lelm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lenk;Ljava/lang/String;Ljava/util/Set;Lelm;Loei;I[B)V
    .locals 0

    .line 4
    iput p6, p0, Lene;->f:I

    iput-object p1, p0, Lene;->a:Lenk;

    iput-object p2, p0, Lene;->b:Ljava/lang/String;

    iput-object p3, p0, Lene;->d:Ljava/lang/Object;

    iput-object p4, p0, Lene;->c:Lelm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lene;->f:I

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
    check-cast p1, Lelq;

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
    check-cast p0, Lene;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lene;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    check-cast p1, Lelq;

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
    check-cast p0, Lene;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lene;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    check-cast p1, Lelq;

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
    check-cast p0, Lene;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lene;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_2
    check-cast p1, Lelq;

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
    check-cast p0, Lene;

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lene;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, Lene;->f:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_2

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq v0, v2, :cond_1

    .line 11
    .line 12
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lene;->e:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Lelq;

    .line 18
    .line 19
    iget-object v0, p0, Lene;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v2, p0, Lene;->a:Lenk;

    .line 22
    .line 23
    iget-object v2, v2, Lenk;->c:Loft;

    .line 24
    .line 25
    invoke-interface {v2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/lang/Number;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v2, p0, Lene;->d:Ljava/lang/Object;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-static {v2}, Lobr;->as(Ljava/lang/Iterable;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :cond_0
    iget-object v2, p0, Lene;->b:Ljava/lang/String;

    .line 44
    .line 45
    iget-object p0, p0, Lene;->c:Lelm;

    .line 46
    .line 47
    invoke-interface {p1, v0, v2, v1, p0}, Lelq;->m(ILjava/lang/String;Ljava/util/List;Leln;)V

    .line 48
    .line 49
    .line 50
    sget-object p0, Locn;->a:Locn;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lene;->e:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, Lelq;

    .line 59
    .line 60
    iget-object v0, p0, Lene;->b:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v1, p0, Lene;->a:Lenk;

    .line 63
    .line 64
    iget-object v1, v1, Lenk;->c:Loft;

    .line 65
    .line 66
    invoke-interface {v1, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Ljava/lang/Number;

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iget-object v1, p0, Lene;->c:Lelm;

    .line 77
    .line 78
    iget-object v2, p0, Lene;->d:Ljava/lang/Object;

    .line 79
    .line 80
    iget-object p0, p0, Lene;->b:Ljava/lang/String;

    .line 81
    .line 82
    check-cast v2, Ljava/lang/String;

    .line 83
    .line 84
    invoke-interface {p1, v0, p0, v2, v1}, Lelq;->l(ILjava/lang/String;Ljava/lang/String;Leln;)V

    .line 85
    .line 86
    .line 87
    sget-object p0, Locn;->a:Locn;

    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_2
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lene;->e:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p1, Lelq;

    .line 96
    .line 97
    iget-object v0, p0, Lene;->d:Ljava/lang/Object;

    .line 98
    .line 99
    iget-object v1, p0, Lene;->a:Lenk;

    .line 100
    .line 101
    iget-object v1, v1, Lenk;->c:Loft;

    .line 102
    .line 103
    invoke-interface {v1, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Ljava/lang/Number;

    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iget-object v1, p0, Lene;->c:Lelm;

    .line 114
    .line 115
    iget-object v2, p0, Lene;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object p0, p0, Lene;->d:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p0, Ljava/lang/String;

    .line 120
    .line 121
    invoke-interface {p1, v0, p0, v2, v1}, Lelq;->g(ILjava/lang/String;Ljava/lang/String;Leln;)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Locn;->a:Locn;

    .line 125
    .line 126
    return-object p0

    .line 127
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lene;->e:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast p1, Lelq;

    .line 133
    .line 134
    iget-object v0, p0, Lene;->b:Ljava/lang/String;

    .line 135
    .line 136
    iget-object v2, p0, Lene;->a:Lenk;

    .line 137
    .line 138
    iget-object v2, v2, Lenk;->c:Loft;

    .line 139
    .line 140
    invoke-interface {v2, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Ljava/lang/Number;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    iget-object v2, p0, Lene;->d:Ljava/lang/Object;

    .line 151
    .line 152
    if-eqz v2, :cond_4

    .line 153
    .line 154
    invoke-static {v2}, Lobr;->as(Ljava/lang/Iterable;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    :cond_4
    iget-object v2, p0, Lene;->b:Ljava/lang/String;

    .line 159
    .line 160
    iget-object p0, p0, Lene;->c:Lelm;

    .line 161
    .line 162
    invoke-interface {p1, v0, v2, v1, p0}, Lelq;->h(ILjava/lang/String;Ljava/util/List;Leln;)V

    .line 163
    .line 164
    .line 165
    sget-object p0, Locn;->a:Locn;

    .line 166
    .line 167
    return-object p0
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lene;->f:I

    .line 6
    .line 7
    if-eqz v2, :cond_2

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v2, v3, :cond_1

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    if-eq v2, v3, :cond_0

    .line 14
    .line 15
    new-instance v2, Lene;

    .line 16
    .line 17
    iget-object v5, v0, Lene;->a:Lenk;

    .line 18
    .line 19
    iget-object v6, v0, Lene;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v7, v0, Lene;->d:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v8, v0, Lene;->c:Lelm;

    .line 24
    .line 25
    const/4 v10, 0x3

    .line 26
    const/4 v11, 0x0

    .line 27
    move-object v4, v2

    .line 28
    move-object/from16 v9, p2

    .line 29
    .line 30
    invoke-direct/range {v4 .. v11}, Lene;-><init>(Lenk;Ljava/lang/String;Ljava/util/Set;Lelm;Loei;I[B)V

    .line 31
    .line 32
    .line 33
    iput-object v1, v2, Lene;->e:Ljava/lang/Object;

    .line 34
    .line 35
    return-object v2

    .line 36
    :cond_0
    new-instance v2, Lene;

    .line 37
    .line 38
    iget-object v13, v0, Lene;->a:Lenk;

    .line 39
    .line 40
    iget-object v14, v0, Lene;->b:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v3, v0, Lene;->d:Ljava/lang/Object;

    .line 43
    .line 44
    iget-object v0, v0, Lene;->c:Lelm;

    .line 45
    .line 46
    move-object v15, v3

    .line 47
    check-cast v15, Ljava/lang/String;

    .line 48
    .line 49
    const/16 v18, 0x2

    .line 50
    .line 51
    const/16 v19, 0x0

    .line 52
    .line 53
    move-object v12, v2

    .line 54
    move-object/from16 v16, v0

    .line 55
    .line 56
    move-object/from16 v17, p2

    .line 57
    .line 58
    invoke-direct/range {v12 .. v19}, Lene;-><init>(Lenk;Ljava/lang/String;Ljava/lang/String;Lelm;Loei;I[B)V

    .line 59
    .line 60
    .line 61
    iput-object v1, v2, Lene;->e:Ljava/lang/Object;

    .line 62
    .line 63
    return-object v2

    .line 64
    :cond_1
    new-instance v2, Lene;

    .line 65
    .line 66
    iget-object v4, v0, Lene;->a:Lenk;

    .line 67
    .line 68
    iget-object v3, v0, Lene;->d:Ljava/lang/Object;

    .line 69
    .line 70
    iget-object v6, v0, Lene;->b:Ljava/lang/String;

    .line 71
    .line 72
    iget-object v7, v0, Lene;->c:Lelm;

    .line 73
    .line 74
    move-object v5, v3

    .line 75
    check-cast v5, Ljava/lang/String;

    .line 76
    .line 77
    const/4 v9, 0x1

    .line 78
    move-object v3, v2

    .line 79
    move-object/from16 v8, p2

    .line 80
    .line 81
    invoke-direct/range {v3 .. v9}, Lene;-><init>(Lenk;Ljava/lang/String;Ljava/lang/String;Lelm;Loei;I)V

    .line 82
    .line 83
    .line 84
    iput-object v1, v2, Lene;->e:Ljava/lang/Object;

    .line 85
    .line 86
    return-object v2

    .line 87
    :cond_2
    new-instance v2, Lene;

    .line 88
    .line 89
    iget-object v11, v0, Lene;->a:Lenk;

    .line 90
    .line 91
    iget-object v12, v0, Lene;->b:Ljava/lang/String;

    .line 92
    .line 93
    iget-object v13, v0, Lene;->d:Ljava/lang/Object;

    .line 94
    .line 95
    iget-object v14, v0, Lene;->c:Lelm;

    .line 96
    .line 97
    const/16 v16, 0x0

    .line 98
    .line 99
    move-object v10, v2

    .line 100
    move-object/from16 v15, p2

    .line 101
    .line 102
    invoke-direct/range {v10 .. v16}, Lene;-><init>(Lenk;Ljava/lang/String;Ljava/util/Set;Lelm;Loei;I)V

    .line 103
    .line 104
    .line 105
    iput-object v1, v2, Lene;->e:Ljava/lang/Object;

    .line 106
    .line 107
    return-object v2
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
