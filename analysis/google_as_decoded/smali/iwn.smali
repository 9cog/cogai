.class final Liwn;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Liwp;

.field final synthetic c:Ljava/lang/Object;

.field final synthetic d:Ljava/lang/Object;

.field private final synthetic e:I


# direct methods
.method public constructor <init>(Liwp;Ljava/util/List;Loft;Loei;I)V
    .locals 0

    .line 1
    iput p5, p0, Liwn;->e:I

    iput-object p1, p0, Liwn;->b:Liwp;

    iput-object p2, p0, Liwn;->c:Ljava/lang/Object;

    iput-object p3, p0, Liwn;->d:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Liwp;Ljava/util/List;Loft;Loei;I[B)V
    .locals 0

    .line 2
    iput p5, p0, Liwn;->e:I

    iput-object p1, p0, Liwn;->b:Liwp;

    iput-object p2, p0, Liwn;->c:Ljava/lang/Object;

    iput-object p3, p0, Liwn;->d:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lokn;Ljava/util/Set;Liwp;Loei;I)V
    .locals 0

    .line 3
    iput p5, p0, Liwn;->e:I

    iput-object p1, p0, Liwn;->d:Ljava/lang/Object;

    iput-object p2, p0, Liwn;->c:Ljava/lang/Object;

    iput-object p3, p0, Liwn;->b:Liwp;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Liwn;->e:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    check-cast p1, Lokh;

    .line 9
    .line 10
    check-cast p2, Loei;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Locn;->a:Locn;

    .line 17
    .line 18
    check-cast p0, Liwn;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Liwn;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    check-cast p1, Lokh;

    .line 26
    .line 27
    check-cast p2, Loei;

    .line 28
    .line 29
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object p1, Locn;->a:Locn;

    .line 34
    .line 35
    check-cast p0, Liwn;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Liwn;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_1
    check-cast p1, Lokh;

    .line 43
    .line 44
    check-cast p2, Loei;

    .line 45
    .line 46
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object p1, Locn;->a:Locn;

    .line 51
    .line 52
    check-cast p0, Liwn;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Liwn;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Liwn;->e:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_6

    .line 5
    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    sget-object v0, Loeq;->a:Loeq;

    .line 9
    .line 10
    iget v2, p0, Liwn;->a:I

    .line 11
    .line 12
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v4, p0, Liwn;->b:Liwp;

    .line 19
    .line 20
    iget-object v5, p0, Liwn;->c:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v6, p0, Liwn;->d:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance p1, Liwn;

    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    move-object v3, p1

    .line 29
    invoke-direct/range {v3 .. v8}, Liwn;-><init>(Liwp;Ljava/util/List;Loft;Loei;I)V

    .line 30
    .line 31
    .line 32
    iput v1, p0, Liwn;->a:I

    .line 33
    .line 34
    invoke-static {p1, p0}, Logo;->D(Lofx;Loei;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-ne p0, v0, :cond_1

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_1
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 45
    .line 46
    iget v2, p0, Liwn;->a:I

    .line 47
    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Liwn;->d:Ljava/lang/Object;

    .line 58
    .line 59
    iput v1, p0, Liwn;->a:I

    .line 60
    .line 61
    invoke-interface {p1, p0}, Lokn;->l(Loei;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v0, :cond_4

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    :goto_1
    iget-object v0, p0, Liwn;->c:Ljava/lang/Object;

    .line 69
    .line 70
    iget-object p0, p0, Liwn;->b:Liwp;

    .line 71
    .line 72
    check-cast p1, Liwa;

    .line 73
    .line 74
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_5

    .line 83
    .line 84
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Liwi;

    .line 89
    .line 90
    invoke-virtual {p0, p1, v1}, Liwp;->e(Liwa;Liwi;)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    move-object v0, p1

    .line 95
    :goto_3
    return-object v0

    .line 96
    :cond_6
    sget-object v0, Loeq;->a:Loeq;

    .line 97
    .line 98
    iget v2, p0, Liwn;->a:I

    .line 99
    .line 100
    if-eqz v2, :cond_7

    .line 101
    .line 102
    :try_start_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    goto :goto_4

    .line 106
    :catch_0
    move-exception p1

    .line 107
    goto :goto_5

    .line 108
    :cond_7
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :try_start_1
    iget-object p1, p0, Liwn;->b:Liwp;

    .line 112
    .line 113
    iget-object p1, p1, Liwp;->b:Lokn;

    .line 114
    .line 115
    iput v1, p0, Liwn;->a:I

    .line 116
    .line 117
    invoke-interface {p1, p0}, Lokn;->l(Loei;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-ne p1, v0, :cond_8

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_8
    :goto_4
    check-cast p1, Liwa;

    .line 125
    .line 126
    iget-object v0, p0, Liwn;->c:Ljava/lang/Object;

    .line 127
    .line 128
    new-instance v1, Liwm;

    .line 129
    .line 130
    iget-object v2, p0, Liwn;->d:Ljava/lang/Object;

    .line 131
    .line 132
    invoke-direct {v1, v2}, Liwm;-><init>(Loft;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {p1, v0, v1}, Liwa;->k(Ljava/util/List;Livx;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 136
    .line 137
    .line 138
    goto :goto_6

    .line 139
    :goto_5
    iget-object p0, p0, Liwn;->d:Ljava/lang/Object;

    .line 140
    .line 141
    invoke-interface {p0, p1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    :goto_6
    sget-object v0, Locn;->a:Locn;

    .line 145
    .line 146
    :goto_7
    return-object v0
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
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Liwn;->e:I

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    new-instance v1, Liwn;

    .line 11
    .line 12
    iget-object v4, v0, Liwn;->b:Liwp;

    .line 13
    .line 14
    iget-object v5, v0, Liwn;->c:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v6, v0, Liwn;->d:Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v8, 0x2

    .line 19
    const/4 v9, 0x0

    .line 20
    move-object v3, v1

    .line 21
    move-object/from16 v7, p2

    .line 22
    .line 23
    invoke-direct/range {v3 .. v9}, Liwn;-><init>(Liwp;Ljava/util/List;Loft;Loei;I[B)V

    .line 24
    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_0
    new-instance v1, Liwn;

    .line 28
    .line 29
    iget-object v11, v0, Liwn;->d:Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v12, v0, Liwn;->c:Ljava/lang/Object;

    .line 32
    .line 33
    iget-object v13, v0, Liwn;->b:Liwp;

    .line 34
    .line 35
    const/4 v15, 0x1

    .line 36
    move-object v10, v1

    .line 37
    move-object/from16 v14, p2

    .line 38
    .line 39
    invoke-direct/range {v10 .. v15}, Liwn;-><init>(Lokn;Ljava/util/Set;Liwp;Loei;I)V

    .line 40
    .line 41
    .line 42
    return-object v1

    .line 43
    :cond_1
    new-instance v1, Liwn;

    .line 44
    .line 45
    iget-object v3, v0, Liwn;->b:Liwp;

    .line 46
    .line 47
    iget-object v4, v0, Liwn;->c:Ljava/lang/Object;

    .line 48
    .line 49
    iget-object v5, v0, Liwn;->d:Ljava/lang/Object;

    .line 50
    .line 51
    const/4 v7, 0x0

    .line 52
    move-object v2, v1

    .line 53
    move-object/from16 v6, p2

    .line 54
    .line 55
    invoke-direct/range {v2 .. v7}, Liwn;-><init>(Liwp;Ljava/util/List;Loft;Loei;I)V

    .line 56
    .line 57
    .line 58
    return-object v1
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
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
