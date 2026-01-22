.class public final Leyd;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Ljava/lang/Object;

.field final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public constructor <init>(Lfqf;Landroid/app/prediction/AppPredictionSessionId;Loei;I)V
    .locals 0

    .line 1
    iput p4, p0, Leyd;->d:I

    iput-object p1, p0, Leyd;->b:Ljava/lang/Object;

    iput-object p2, p0, Leyd;->c:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lfqf;Landroid/app/prediction/AppPredictionSessionId;Loei;I[B)V
    .locals 0

    .line 2
    iput p4, p0, Leyd;->d:I

    iput-object p1, p0, Leyd;->b:Ljava/lang/Object;

    iput-object p2, p0, Leyd;->c:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lfqf;Ljava/util/function/BiConsumer;Loei;I)V
    .locals 0

    .line 3
    iput p4, p0, Leyd;->d:I

    iput-object p1, p0, Leyd;->c:Ljava/lang/Object;

    iput-object p2, p0, Leyd;->b:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Leyd;->d:I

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
    check-cast p0, Leyd;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Leyd;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    check-cast p0, Leyd;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Leyd;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    check-cast p0, Leyd;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Leyd;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, Leyd;->d:I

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
    iget v2, p0, Leyd;->a:I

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
    iget-object p1, p0, Leyd;->b:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v2, p0, Leyd;->c:Ljava/lang/Object;

    .line 21
    .line 22
    iput v1, p0, Leyd;->a:I

    .line 23
    .line 24
    check-cast p1, Lfqf;

    .line 25
    .line 26
    iget-object p0, p1, Lfqf;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Leya;

    .line 29
    .line 30
    check-cast v2, Landroid/app/prediction/AppPredictionSessionId;

    .line 31
    .line 32
    invoke-virtual {p0, v2}, Leya;->e(Landroid/app/prediction/AppPredictionSessionId;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-ne p0, v0, :cond_1

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 43
    .line 44
    iget v2, p0, Leyd;->a:I

    .line 45
    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Leyd;->c:Ljava/lang/Object;

    .line 56
    .line 57
    iget-object v2, p0, Leyd;->b:Ljava/lang/Object;

    .line 58
    .line 59
    iput v1, p0, Leyd;->a:I

    .line 60
    .line 61
    check-cast p1, Lfqf;

    .line 62
    .line 63
    iget-object p0, p1, Lfqf;->a:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Leya;

    .line 66
    .line 67
    iget-object p1, p0, Leya;->g:Lhdy;

    .line 68
    .line 69
    invoke-interface {p1}, Lhdy;->f()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lfjw;

    .line 74
    .line 75
    iget-boolean p1, p1, Lfjw;->d:Z

    .line 76
    .line 77
    if-nez p1, :cond_4

    .line 78
    .line 79
    sget-object p0, Locn;->a:Locn;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    iget-object p0, p0, Leya;->b:Lexo;

    .line 83
    .line 84
    invoke-interface {p0, v2}, Lexo;->a(Ljava/util/function/BiConsumer;)V

    .line 85
    .line 86
    .line 87
    sget-object p0, Locn;->a:Locn;

    .line 88
    .line 89
    :goto_1
    if-ne p0, v0, :cond_5

    .line 90
    .line 91
    return-object v0

    .line 92
    :cond_5
    :goto_2
    sget-object p0, Locn;->a:Locn;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_6
    sget-object v0, Loeq;->a:Loeq;

    .line 96
    .line 97
    iget v2, p0, Leyd;->a:I

    .line 98
    .line 99
    if-eqz v2, :cond_7

    .line 100
    .line 101
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_7
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Leyd;->b:Ljava/lang/Object;

    .line 109
    .line 110
    iget-object v2, p0, Leyd;->c:Ljava/lang/Object;

    .line 111
    .line 112
    iput v1, p0, Leyd;->a:I

    .line 113
    .line 114
    check-cast p1, Lfqf;

    .line 115
    .line 116
    iget-object p0, p1, Lfqf;->a:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast p0, Leya;

    .line 119
    .line 120
    iget-object p1, p0, Leya;->i:Lfhy;

    .line 121
    .line 122
    invoke-virtual {p1, v2}, Lfhy;->e(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iget-object p0, p0, Leya;->j:Ljzm;

    .line 126
    .line 127
    iget-object p0, p0, Ljzm;->a:Ljava/lang/Object;

    .line 128
    .line 129
    invoke-interface {p0}, Lfjf;->f()V

    .line 130
    .line 131
    .line 132
    sget-object p0, Locn;->a:Locn;

    .line 133
    .line 134
    if-ne p0, v0, :cond_8

    .line 135
    .line 136
    return-object v0

    .line 137
    :cond_8
    :goto_3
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
    .locals 7

    .line 1
    iget p1, p0, Leyd;->d:I

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Leyd;->b:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object p0, p0, Leyd;->c:Ljava/lang/Object;

    .line 11
    .line 12
    new-instance v6, Leyd;

    .line 13
    .line 14
    move-object v2, p0

    .line 15
    check-cast v2, Landroid/app/prediction/AppPredictionSessionId;

    .line 16
    .line 17
    move-object v1, p1

    .line 18
    check-cast v1, Lfqf;

    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    const/4 v5, 0x0

    .line 22
    move-object v0, v6

    .line 23
    move-object v3, p2

    .line 24
    invoke-direct/range {v0 .. v5}, Leyd;-><init>(Lfqf;Landroid/app/prediction/AppPredictionSessionId;Loei;I[B)V

    .line 25
    .line 26
    .line 27
    return-object v6

    .line 28
    :cond_0
    iget-object p1, p0, Leyd;->c:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object p0, p0, Leyd;->b:Ljava/lang/Object;

    .line 31
    .line 32
    new-instance v1, Leyd;

    .line 33
    .line 34
    check-cast p1, Lfqf;

    .line 35
    .line 36
    invoke-direct {v1, p1, p0, p2, v0}, Leyd;-><init>(Lfqf;Ljava/util/function/BiConsumer;Loei;I)V

    .line 37
    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_1
    iget-object p1, p0, Leyd;->b:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object p0, p0, Leyd;->c:Ljava/lang/Object;

    .line 43
    .line 44
    new-instance v0, Leyd;

    .line 45
    .line 46
    check-cast p0, Landroid/app/prediction/AppPredictionSessionId;

    .line 47
    .line 48
    check-cast p1, Lfqf;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {v0, p1, p0, p2, v1}, Leyd;-><init>(Lfqf;Landroid/app/prediction/AppPredictionSessionId;Loei;I)V

    .line 52
    .line 53
    .line 54
    return-object v0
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
