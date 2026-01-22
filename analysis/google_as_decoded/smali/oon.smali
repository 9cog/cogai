.class public final Loon;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Looa;


# instance fields
.field final synthetic a:Looa;

.field final synthetic b:Lofz;


# direct methods
.method public constructor <init>(Looa;Lofz;)V
    .locals 0

    .line 1
    iput-object p1, p0, Loon;->a:Looa;

    .line 2
    .line 3
    iput-object p2, p0, Loon;->b:Lofz;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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
.method public final bU(Loob;Loei;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, Loom;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Loom;

    .line 7
    .line 8
    iget v1, v0, Loom;->b:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Loom;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Loom;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Loom;-><init>(Loon;Loei;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Loom;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Loeq;->a:Loeq;

    .line 28
    .line 29
    iget v2, v0, Loom;->b:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-wide p0, v0, Loom;->f:J

    .line 40
    .line 41
    iget-object v2, v0, Loom;->e:Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v5, v0, Loom;->d:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v6, v0, Loom;->g:Loon;

    .line 46
    .line 47
    invoke-static {p2}, Lobr;->k(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    iget-wide p0, v0, Loom;->f:J

    .line 60
    .line 61
    iget-object v2, v0, Loom;->d:Ljava/lang/Object;

    .line 62
    .line 63
    iget-object v5, v0, Loom;->g:Loon;

    .line 64
    .line 65
    invoke-static {p2}, Lobr;->k(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object v6, v5

    .line 69
    move-object v5, v2

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    invoke-static {p2}, Lobr;->k(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const-wide/16 v5, 0x0

    .line 75
    .line 76
    :goto_1
    iget-object p2, p0, Loon;->a:Looa;

    .line 77
    .line 78
    iput-object p0, v0, Loom;->g:Loon;

    .line 79
    .line 80
    iput-object p1, v0, Loom;->d:Ljava/lang/Object;

    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    iput-object v2, v0, Loom;->e:Ljava/lang/Object;

    .line 84
    .line 85
    iput-wide v5, v0, Loom;->f:J

    .line 86
    .line 87
    iput v4, v0, Loom;->b:I

    .line 88
    .line 89
    invoke-static {p2, p1, v0}, Logy;->am(Looa;Loob;Loei;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-eq p2, v1, :cond_8

    .line 94
    .line 95
    move-wide v9, v5

    .line 96
    move-object v6, p0

    .line 97
    move-object v5, p1

    .line 98
    move-wide p0, v9

    .line 99
    :goto_2
    move-object v2, p2

    .line 100
    check-cast v2, Ljava/lang/Throwable;

    .line 101
    .line 102
    if-eqz v2, :cond_6

    .line 103
    .line 104
    iget-object p2, v6, Loon;->b:Lofz;

    .line 105
    .line 106
    new-instance p2, Ljava/lang/Long;

    .line 107
    .line 108
    invoke-direct {p2, p0, p1}, Ljava/lang/Long;-><init>(J)V

    .line 109
    .line 110
    .line 111
    iput-object v6, v0, Loom;->g:Loon;

    .line 112
    .line 113
    iput-object v5, v0, Loom;->d:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object v2, v0, Loom;->e:Ljava/lang/Object;

    .line 116
    .line 117
    iput-wide p0, v0, Loom;->f:J

    .line 118
    .line 119
    iput v3, v0, Loom;->b:I

    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 122
    .line 123
    .line 124
    move-result-wide v7

    .line 125
    new-instance p2, Larr;

    .line 126
    .line 127
    invoke-direct {p2, v0}, Larr;-><init>(Loei;)V

    .line 128
    .line 129
    .line 130
    iput-object v2, p2, Larr;->b:Ljava/lang/Object;

    .line 131
    .line 132
    iput-wide v7, p2, Larr;->c:J

    .line 133
    .line 134
    sget-object v7, Locn;->a:Locn;

    .line 135
    .line 136
    invoke-virtual {p2, v7}, Larr;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    if-eq p2, v1, :cond_5

    .line 141
    .line 142
    :goto_3
    check-cast p2, Ljava/lang/Boolean;

    .line 143
    .line 144
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    if-eqz p2, :cond_4

    .line 149
    .line 150
    const-wide/16 v7, 0x1

    .line 151
    .line 152
    add-long/2addr p0, v7

    .line 153
    move p2, v4

    .line 154
    goto :goto_4

    .line 155
    :cond_4
    check-cast v2, Ljava/lang/Throwable;

    .line 156
    .line 157
    throw v2

    .line 158
    :cond_5
    return-object v1

    .line 159
    :cond_6
    const/4 p2, 0x0

    .line 160
    :goto_4
    move-wide v9, p0

    .line 161
    move-object p1, v5

    .line 162
    move-object p0, v6

    .line 163
    move-wide v5, v9

    .line 164
    if-eqz p2, :cond_7

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_7
    sget-object p0, Locn;->a:Locn;

    .line 168
    .line 169
    return-object p0

    .line 170
    :cond_8
    return-object v1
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
