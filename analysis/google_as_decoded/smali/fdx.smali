.class public final Lfdx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfdc;
.implements Leyt;


# instance fields
.field public final a:Leyu;

.field private final b:Lhdy;

.field private final c:Lokh;

.field private final d:Lj$/util/Optional;

.field private e:Lewi;


# direct methods
.method public constructor <init>(Leyu;Lhdy;Lokh;Lj$/util/Optional;)V
    .locals 1

    .line 1
    const-string v0, "eventBuffer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "configReader"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "echoCoroutineScope"

    .line 12
    .line 13
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "postureManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lfdx;->a:Leyu;

    .line 25
    .line 26
    iput-object p2, p0, Lfdx;->b:Lhdy;

    .line 27
    .line 28
    iput-object p3, p0, Lfdx;->c:Lokh;

    .line 29
    .line 30
    iput-object p4, p0, Lfdx;->d:Lj$/util/Optional;

    .line 31
    .line 32
    invoke-interface {p2}, Lhdy;->f()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lexb;

    .line 37
    .line 38
    iget-boolean p1, p1, Lexb;->j:Z

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    invoke-virtual {p0, p1}, Lfdx;->f(Z)V

    .line 44
    .line 45
    .line 46
    :cond_0
    new-instance p1, Lfdv;

    .line 47
    .line 48
    invoke-direct {p1, p0}, Lfdv;-><init>(Lfdx;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p2, p1}, Lhdy;->g(Lhel;)V

    .line 52
    .line 53
    .line 54
    return-void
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
.method public final e(Lewx;)Lewx;
    .locals 4

    .line 1
    const-string v0, "predictionUpdate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lfdx;->b:Lhdy;

    .line 7
    .line 8
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lexb;

    .line 13
    .line 14
    iget-boolean v0, v0, Lexb;->j:Z

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lfdx;->b:Lhdy;

    .line 19
    .line 20
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lexb;

    .line 25
    .line 26
    iget-boolean v0, v0, Lexb;->O:Z

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    iget-object v0, p0, Lfdx;->d:Lj$/util/Optional;

    .line 31
    .line 32
    new-instance v1, Lfdu;

    .line 33
    .line 34
    invoke-direct {v1}, Lfdu;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-static {v0, v1}, Logy;->d(Lj$/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lfey;

    .line 42
    .line 43
    invoke-interface {v0}, Lfey;->a()Leww;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sget-object v1, Leww;->c:Leww;

    .line 48
    .line 49
    if-eq v0, v1, :cond_0

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_0
    iget-object v0, p1, Lewx;->b:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const/4 v1, 0x0

    .line 59
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Lewi;

    .line 70
    .line 71
    instance-of v3, v2, Lewi;

    .line 72
    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    iget-object v3, p0, Lfdx;->e:Lewi;

    .line 76
    .line 77
    invoke-static {v2, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_1

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    const/4 v1, -0x1

    .line 88
    :goto_1
    if-ltz v1, :cond_3

    .line 89
    .line 90
    iget-object p0, p1, Lewx;->b:Ljava/util/List;

    .line 91
    .line 92
    invoke-interface {p0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    :cond_3
    :goto_2
    return-object p1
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
.end method

.method public final f(Z)V
    .locals 2

    .line 1
    new-instance v0, Lfdw;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p0, v1}, Lfdw;-><init>(ZLfdx;Loei;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lfdx;->c:Lokh;

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-static {p0, v1, v1, v0, p1}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final n()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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

.method public final o(Lewl;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lfdx;->b:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lexb;

    .line 8
    .line 9
    iget-boolean v0, v0, Lexb;->j:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    instance-of v0, p1, Lewk;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    check-cast p1, Lewk;

    .line 19
    .line 20
    iget-object v0, p1, Lewk;->c:Lewi;

    .line 21
    .line 22
    iget-object v0, v0, Lewi;->b:Ljava/lang/String;

    .line 23
    .line 24
    const-string v1, "com.google.android.apps.nexuslauncher"

    .line 25
    .line 26
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    sget-object p1, Lfli;->a:Llph;

    .line 33
    .line 34
    invoke-virtual {p1}, Llpf;->m()Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "TaskbarDeduping unsetting active app"

    .line 39
    .line 40
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    iput-object p1, p0, Lfdx;->e:Lewi;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    sget-object v0, Lfli;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "TaskbarDeduping setting active app"

    .line 54
    .line 55
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p1, Lewk;->c:Lewi;

    .line 59
    .line 60
    iput-object p1, p0, Lfdx;->e:Lewi;

    .line 61
    .line 62
    :cond_2
    :goto_0
    return-void
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final p()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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

.method public final q()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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
