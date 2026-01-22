.class public final synthetic Lhzb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lhzv;

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lhzv;ZLjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lhzb;->d:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhzb;->a:Lhzv;

    .line 7
    .line 8
    iput-boolean p2, p0, Lhzb;->b:Z

    .line 9
    .line 10
    iput-object p3, p0, Lhzb;->c:Ljava/lang/Object;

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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 7

    .line 1
    iget v0, p0, Lhzb;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lhzb;->a:Lhzv;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p0, v0, Lhzv;->b:Liet;

    .line 16
    .line 17
    const/16 p1, 0x40c

    .line 18
    .line 19
    invoke-interface {p0, p1}, Liet;->k(I)V

    .line 20
    .line 21
    .line 22
    new-instance p0, Ljava/io/IOException;

    .line 23
    .line 24
    const-string p1, "Unable to update file group metadata"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p1, p0, Lhzb;->c:Ljava/lang/Object;

    .line 35
    .line 36
    iget-boolean p0, p0, Lhzb;->b:Z

    .line 37
    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lhzv;->b:Liet;

    .line 41
    .line 42
    new-instance v0, Lggp;

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-direct {v0, p0, v1}, Lggp;-><init>(Ljava/lang/Object;[B)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lhvj;

    .line 53
    .line 54
    const/16 v1, 0x430

    .line 55
    .line 56
    invoke-virtual {v0, v1, p0}, Lggp;->t(ILhvj;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    invoke-static {p1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Lhvj;

    .line 64
    .line 65
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    :goto_0
    return-object p0

    .line 70
    :cond_2
    check-cast p1, Ljava/util/List;

    .line 71
    .line 72
    new-instance v0, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :cond_3
    :goto_1
    iget-object v1, p0, Lhzb;->a:Lhzv;

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_4

    .line 88
    .line 89
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Lhvs;

    .line 94
    .line 95
    iget-boolean v3, v2, Lhvs;->f:Z

    .line 96
    .line 97
    if-nez v3, :cond_3

    .line 98
    .line 99
    iget-object v3, p0, Lhzb;->c:Ljava/lang/Object;

    .line 100
    .line 101
    iget-boolean v4, p0, Lhzb;->b:Z

    .line 102
    .line 103
    iget-object v5, v1, Lhzv;->c:Lhzw;

    .line 104
    .line 105
    invoke-interface {v5, v2}, Lhzw;->g(Lhvs;)Lman;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    new-instance v6, Lhzo;

    .line 110
    .line 111
    invoke-direct {v6, v1, v4, v2, v3}, Lhzo;-><init>(Lhzv;ZLhvs;Llzc;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, v5, v6}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    invoke-static {v0}, Lgsc;->H(Ljava/lang/Iterable;)Lggp;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    new-instance p1, Lhyx;

    .line 127
    .line 128
    const/4 v0, 0x3

    .line 129
    invoke-direct {p1, v0}, Lhyx;-><init>(I)V

    .line 130
    .line 131
    .line 132
    iget-object v0, v1, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 133
    .line 134
    invoke-virtual {p0, p1, v0}, Lggp;->m(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0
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
