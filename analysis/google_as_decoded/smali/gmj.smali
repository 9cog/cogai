.class public final Lgmj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhpq;


# static fields
.field public static final synthetic a:I

.field private static final b:Llph;


# instance fields
.field private final c:Lgmm;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgmj;->b:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Legr;Lmar;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lgmm;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, Lgmm;-><init>(Legr;Lmar;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lgmj;->c:Lgmm;

    .line 10
    .line 11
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


# virtual methods
.method public final a(Lnav;J)V
    .locals 5

    .line 1
    sget-object v0, Lgmj;->b:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onCacheCleared"

    .line 8
    .line 9
    const/16 v2, 0x35

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/DiarizationCacheWestworldMetricsLogger"

    .line 12
    .line 13
    const-string v4, "DiarizationCacheWestworldMetricsLogger.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "#onCacheCleared: %s, %d"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1, p2, p3}, Llpe;->F(Ljava/lang/String;Ljava/lang/Object;J)V

    .line 24
    .line 25
    .line 26
    sget-object v0, Lbgl;->a:Lbgl;

    .line 27
    .line 28
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 33
    .line 34
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lmns;->o()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 44
    .line 45
    move-object v2, v1

    .line 46
    check-cast v2, Lbgl;

    .line 47
    .line 48
    iget v3, v2, Lbgl;->b:I

    .line 49
    .line 50
    const/4 v4, 0x4

    .line 51
    or-int/2addr v3, v4

    .line 52
    iput v3, v2, Lbgl;->b:I

    .line 53
    .line 54
    iput-wide p2, v2, Lbgl;->e:J

    .line 55
    .line 56
    sget-object p2, Lnav;->e:Lnav;

    .line 57
    .line 58
    if-ne p1, p2, :cond_2

    .line 59
    .line 60
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, Lmns;->o()V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 70
    .line 71
    check-cast p1, Lbgl;

    .line 72
    .line 73
    iput v4, p1, Lbgl;->c:I

    .line 74
    .line 75
    iget p2, p1, Lbgl;->b:I

    .line 76
    .line 77
    or-int/lit8 p2, p2, 0x1

    .line 78
    .line 79
    iput p2, p1, Lbgl;->b:I

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-nez p2, :cond_3

    .line 87
    .line 88
    invoke-virtual {v0}, Lmns;->o()V

    .line 89
    .line 90
    .line 91
    :cond_3
    iget-object p2, v0, Lmns;->b:Lmnz;

    .line 92
    .line 93
    move-object p3, p2

    .line 94
    check-cast p3, Lbgl;

    .line 95
    .line 96
    const/4 v1, 0x3

    .line 97
    iput v1, p3, Lbgl;->c:I

    .line 98
    .line 99
    iget v1, p3, Lbgl;->b:I

    .line 100
    .line 101
    or-int/lit8 v1, v1, 0x1

    .line 102
    .line 103
    iput v1, p3, Lbgl;->b:I

    .line 104
    .line 105
    invoke-virtual {p2}, Lmnz;->isMutable()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    if-nez p2, :cond_4

    .line 110
    .line 111
    invoke-virtual {v0}, Lmns;->o()V

    .line 112
    .line 113
    .line 114
    :cond_4
    iget-object p2, v0, Lmns;->b:Lmnz;

    .line 115
    .line 116
    check-cast p2, Lbgl;

    .line 117
    .line 118
    iget p1, p1, Lnav;->f:I

    .line 119
    .line 120
    iput p1, p2, Lbgl;->d:I

    .line 121
    .line 122
    iget p1, p2, Lbgl;->b:I

    .line 123
    .line 124
    or-int/lit8 p1, p1, 0x2

    .line 125
    .line 126
    iput p1, p2, Lbgl;->b:I

    .line 127
    .line 128
    :goto_0
    iget-object p0, p0, Lgmj;->c:Lgmm;

    .line 129
    .line 130
    new-instance p1, Lgmi;

    .line 131
    .line 132
    const/4 p2, 0x0

    .line 133
    invoke-direct {p1, v0, p2}, Lgmi;-><init>(Ljava/lang/Object;I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p1}, Lgmm;->a(Ljava/util/function/Consumer;)V

    .line 137
    .line 138
    .line 139
    return-void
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

.method public final b()V
    .locals 5

    .line 1
    sget-object v0, Lgmj;->b:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onCacheCreated"

    .line 8
    .line 9
    const/16 v2, 0x20

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/DiarizationCacheWestworldMetricsLogger"

    .line 12
    .line 13
    const-string v4, "DiarizationCacheWestworldMetricsLogger.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "#onCacheCreated"

    .line 22
    .line 23
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, Lbgl;->a:Lbgl;

    .line 27
    .line 28
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 33
    .line 34
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lmns;->o()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 44
    .line 45
    check-cast v1, Lbgl;

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    iput v2, v1, Lbgl;->c:I

    .line 49
    .line 50
    iget v3, v1, Lbgl;->b:I

    .line 51
    .line 52
    or-int/2addr v3, v2

    .line 53
    iput v3, v1, Lbgl;->b:I

    .line 54
    .line 55
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lbgl;

    .line 60
    .line 61
    iget-object p0, p0, Lgmj;->c:Lgmm;

    .line 62
    .line 63
    new-instance v1, Lgmi;

    .line 64
    .line 65
    invoke-direct {v1, v0, v2}, Lgmi;-><init>(Ljava/lang/Object;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v1}, Lgmm;->a(Ljava/util/function/Consumer;)V

    .line 69
    .line 70
    .line 71
    return-void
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
.end method

.method public final c(J)V
    .locals 5

    .line 1
    sget-object v0, Lgmj;->b:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onCacheReused"

    .line 8
    .line 9
    const/16 v2, 0x29

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/DiarizationCacheWestworldMetricsLogger"

    .line 12
    .line 13
    const-string v4, "DiarizationCacheWestworldMetricsLogger.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "#onCacheReused: %d"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1, p2}, Llpe;->u(Ljava/lang/String;J)V

    .line 24
    .line 25
    .line 26
    sget-object v0, Lbgl;->a:Lbgl;

    .line 27
    .line 28
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 33
    .line 34
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lmns;->o()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 44
    .line 45
    move-object v2, v1

    .line 46
    check-cast v2, Lbgl;

    .line 47
    .line 48
    const/4 v3, 0x2

    .line 49
    iput v3, v2, Lbgl;->c:I

    .line 50
    .line 51
    iget v4, v2, Lbgl;->b:I

    .line 52
    .line 53
    or-int/lit8 v4, v4, 0x1

    .line 54
    .line 55
    iput v4, v2, Lbgl;->b:I

    .line 56
    .line 57
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    invoke-virtual {v0}, Lmns;->o()V

    .line 64
    .line 65
    .line 66
    :cond_1
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 67
    .line 68
    check-cast v1, Lbgl;

    .line 69
    .line 70
    iget v2, v1, Lbgl;->b:I

    .line 71
    .line 72
    or-int/lit8 v2, v2, 0x4

    .line 73
    .line 74
    iput v2, v1, Lbgl;->b:I

    .line 75
    .line 76
    iput-wide p1, v1, Lbgl;->e:J

    .line 77
    .line 78
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Lbgl;

    .line 83
    .line 84
    iget-object p0, p0, Lgmj;->c:Lgmm;

    .line 85
    .line 86
    new-instance p2, Lgmi;

    .line 87
    .line 88
    invoke-direct {p2, p1, v3}, Lgmi;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p2}, Lgmm;->a(Ljava/util/function/Consumer;)V

    .line 92
    .line 93
    .line 94
    return-void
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
.end method
