.class final Lema;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:I

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Leln;

.field final synthetic d:Lelp;

.field final synthetic e:Ljava/lang/Object;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Lelp;ILjava/lang/String;Ljava/lang/String;Leln;Loei;I)V
    .locals 0

    .line 1
    iput p7, p0, Lema;->f:I

    iput-object p1, p0, Lema;->d:Lelp;

    iput p2, p0, Lema;->a:I

    iput-object p3, p0, Lema;->e:Ljava/lang/Object;

    iput-object p4, p0, Lema;->b:Ljava/lang/String;

    iput-object p5, p0, Lema;->c:Leln;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lelp;ILjava/lang/String;Ljava/lang/String;Leln;Loei;I[B)V
    .locals 0

    .line 2
    iput p7, p0, Lema;->f:I

    iput-object p1, p0, Lema;->d:Lelp;

    iput p2, p0, Lema;->a:I

    iput-object p3, p0, Lema;->b:Ljava/lang/String;

    iput-object p4, p0, Lema;->e:Ljava/lang/Object;

    iput-object p5, p0, Lema;->c:Leln;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lelp;ILjava/lang/String;Ljava/util/List;Leln;Loei;I)V
    .locals 0

    .line 3
    iput p7, p0, Lema;->f:I

    iput-object p1, p0, Lema;->d:Lelp;

    iput p2, p0, Lema;->a:I

    iput-object p3, p0, Lema;->b:Ljava/lang/String;

    iput-object p4, p0, Lema;->e:Ljava/lang/Object;

    iput-object p5, p0, Lema;->c:Leln;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lelp;ILjava/lang/String;Ljava/util/List;Leln;Loei;I[B)V
    .locals 0

    .line 4
    iput p7, p0, Lema;->f:I

    iput-object p1, p0, Lema;->d:Lelp;

    iput p2, p0, Lema;->a:I

    iput-object p3, p0, Lema;->b:Ljava/lang/String;

    iput-object p4, p0, Lema;->e:Ljava/lang/Object;

    iput-object p5, p0, Lema;->c:Leln;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lema;->f:I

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
    check-cast p0, Lema;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lema;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    check-cast p0, Lema;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lema;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    check-cast p0, Lema;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lema;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    check-cast p0, Lema;

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lema;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget v0, p0, Lema;->f:I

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
    sget p1, Leme;->a:I

    .line 16
    .line 17
    iget-object p1, p0, Lema;->e:Ljava/lang/Object;

    .line 18
    .line 19
    new-instance v0, Lelv;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-static {p1}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :cond_0
    iget-object p1, p0, Lema;->d:Lelp;

    .line 28
    .line 29
    iget-object v2, p0, Lema;->b:Ljava/lang/String;

    .line 30
    .line 31
    iget v3, p0, Lema;->a:I

    .line 32
    .line 33
    invoke-direct {v0, v3, v2, v1}, Lelv;-><init>(ILjava/lang/String;Ljava/util/Set;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lema;->c:Leln;

    .line 37
    .line 38
    iget-object p1, p1, Lelp;->b:Lftc;

    .line 39
    .line 40
    invoke-static {p1, v0, p0}, Leme;->b(Lftc;Lelw;Leln;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Locn;->a:Locn;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget p1, Leme;->a:I

    .line 50
    .line 51
    iget-object p1, p0, Lema;->e:Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v0, p0, Lema;->b:Ljava/lang/String;

    .line 54
    .line 55
    iget v1, p0, Lema;->a:I

    .line 56
    .line 57
    new-instance v2, Lelu;

    .line 58
    .line 59
    check-cast p1, Ljava/lang/String;

    .line 60
    .line 61
    invoke-direct {v2, v1, v0, p1}, Lelu;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lema;->c:Leln;

    .line 65
    .line 66
    iget-object p0, p0, Lema;->d:Lelp;

    .line 67
    .line 68
    iget-object p0, p0, Lelp;->b:Lftc;

    .line 69
    .line 70
    invoke-static {p0, v2, p1}, Leme;->b(Lftc;Lelw;Leln;)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Locn;->a:Locn;

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_2
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    sget p1, Leme;->a:I

    .line 80
    .line 81
    iget-object p1, p0, Lema;->b:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v0, p0, Lema;->e:Ljava/lang/Object;

    .line 84
    .line 85
    iget v1, p0, Lema;->a:I

    .line 86
    .line 87
    new-instance v2, Lelu;

    .line 88
    .line 89
    check-cast v0, Ljava/lang/String;

    .line 90
    .line 91
    invoke-direct {v2, v1, v0, p1}, Lelu;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lema;->c:Leln;

    .line 95
    .line 96
    iget-object p0, p0, Lema;->d:Lelp;

    .line 97
    .line 98
    iget-object p0, p0, Lelp;->b:Lftc;

    .line 99
    .line 100
    invoke-static {p0, v2, p1}, Leme;->a(Lftc;Lelw;Leln;)V

    .line 101
    .line 102
    .line 103
    sget-object p0, Locn;->a:Locn;

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    sget p1, Leme;->a:I

    .line 110
    .line 111
    iget-object p1, p0, Lema;->e:Ljava/lang/Object;

    .line 112
    .line 113
    new-instance v0, Lelv;

    .line 114
    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    invoke-static {p1}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    :cond_4
    iget-object p1, p0, Lema;->d:Lelp;

    .line 122
    .line 123
    iget-object v2, p0, Lema;->b:Ljava/lang/String;

    .line 124
    .line 125
    iget v3, p0, Lema;->a:I

    .line 126
    .line 127
    invoke-direct {v0, v3, v2, v1}, Lelv;-><init>(ILjava/lang/String;Ljava/util/Set;)V

    .line 128
    .line 129
    .line 130
    iget-object p0, p0, Lema;->c:Leln;

    .line 131
    .line 132
    iget-object p1, p1, Lelp;->b:Lftc;

    .line 133
    .line 134
    invoke-static {p1, v0, p0}, Leme;->a(Lftc;Lelw;Leln;)V

    .line 135
    .line 136
    .line 137
    sget-object p0, Locn;->a:Locn;

    .line 138
    .line 139
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lema;->f:I

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v1, v2, :cond_1

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    new-instance v1, Lema;

    .line 14
    .line 15
    iget-object v4, v0, Lema;->d:Lelp;

    .line 16
    .line 17
    iget v5, v0, Lema;->a:I

    .line 18
    .line 19
    iget-object v6, v0, Lema;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v7, v0, Lema;->e:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v8, v0, Lema;->c:Leln;

    .line 24
    .line 25
    const/4 v10, 0x3

    .line 26
    const/4 v11, 0x0

    .line 27
    move-object v3, v1

    .line 28
    move-object/from16 v9, p2

    .line 29
    .line 30
    invoke-direct/range {v3 .. v11}, Lema;-><init>(Lelp;ILjava/lang/String;Ljava/util/List;Leln;Loei;I[B)V

    .line 31
    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_0
    new-instance v1, Lema;

    .line 35
    .line 36
    iget-object v13, v0, Lema;->d:Lelp;

    .line 37
    .line 38
    iget v14, v0, Lema;->a:I

    .line 39
    .line 40
    iget-object v15, v0, Lema;->b:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v2, v0, Lema;->e:Ljava/lang/Object;

    .line 43
    .line 44
    iget-object v0, v0, Lema;->c:Leln;

    .line 45
    .line 46
    move-object/from16 v16, v2

    .line 47
    .line 48
    check-cast v16, Ljava/lang/String;

    .line 49
    .line 50
    const/16 v19, 0x2

    .line 51
    .line 52
    const/16 v20, 0x0

    .line 53
    .line 54
    move-object v12, v1

    .line 55
    move-object/from16 v17, v0

    .line 56
    .line 57
    move-object/from16 v18, p2

    .line 58
    .line 59
    invoke-direct/range {v12 .. v20}, Lema;-><init>(Lelp;ILjava/lang/String;Ljava/lang/String;Leln;Loei;I[B)V

    .line 60
    .line 61
    .line 62
    return-object v1

    .line 63
    :cond_1
    new-instance v1, Lema;

    .line 64
    .line 65
    iget-object v3, v0, Lema;->d:Lelp;

    .line 66
    .line 67
    iget v4, v0, Lema;->a:I

    .line 68
    .line 69
    iget-object v2, v0, Lema;->e:Ljava/lang/Object;

    .line 70
    .line 71
    iget-object v6, v0, Lema;->b:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v7, v0, Lema;->c:Leln;

    .line 74
    .line 75
    move-object v5, v2

    .line 76
    check-cast v5, Ljava/lang/String;

    .line 77
    .line 78
    const/4 v9, 0x1

    .line 79
    move-object v2, v1

    .line 80
    move-object/from16 v8, p2

    .line 81
    .line 82
    invoke-direct/range {v2 .. v9}, Lema;-><init>(Lelp;ILjava/lang/String;Ljava/lang/String;Leln;Loei;I)V

    .line 83
    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_2
    new-instance v1, Lema;

    .line 87
    .line 88
    iget-object v11, v0, Lema;->d:Lelp;

    .line 89
    .line 90
    iget v12, v0, Lema;->a:I

    .line 91
    .line 92
    iget-object v13, v0, Lema;->b:Ljava/lang/String;

    .line 93
    .line 94
    iget-object v14, v0, Lema;->e:Ljava/lang/Object;

    .line 95
    .line 96
    iget-object v15, v0, Lema;->c:Leln;

    .line 97
    .line 98
    const/16 v17, 0x0

    .line 99
    .line 100
    move-object v10, v1

    .line 101
    move-object/from16 v16, p2

    .line 102
    .line 103
    invoke-direct/range {v10 .. v17}, Lema;-><init>(Lelp;ILjava/lang/String;Ljava/util/List;Leln;Loei;I)V

    .line 104
    .line 105
    .line 106
    return-object v1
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
