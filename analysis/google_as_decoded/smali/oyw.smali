.class public final Loyw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lozi;


# instance fields
.field private final a:Loyl;

.field private final b:Loyj;

.field private c:Lozd;

.field private d:I

.field private e:Z

.field private f:J


# direct methods
.method public constructor <init>(Loyl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loyw;->a:Loyl;

    .line 5
    .line 6
    check-cast p1, Lozc;

    .line 7
    .line 8
    iget-object p1, p1, Lozc;->b:Loyj;

    .line 9
    .line 10
    iput-object p1, p0, Loyw;->b:Loyj;

    .line 11
    .line 12
    iget-object p1, p1, Loyj;->a:Lozd;

    .line 13
    .line 14
    iput-object p1, p0, Loyw;->c:Lozd;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget p1, p1, Lozd;->b:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, -0x1

    .line 22
    :goto_0
    iput p1, p0, Loyw;->d:I

    .line 23
    .line 24
    return-void
    .line 25
.end method


# virtual methods
.method public final a()Lozk;
    .locals 0

    .line 1
    iget-object p0, p0, Loyw;->a:Loyl;

    .line 2
    .line 3
    invoke-interface {p0}, Loyl;->a()Lozk;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final b(Loyj;J)J
    .locals 6

    .line 1
    iget-boolean p2, p0, Loyw;->e:Z

    .line 2
    .line 3
    if-nez p2, :cond_4

    .line 4
    .line 5
    iget-object p2, p0, Loyw;->c:Lozd;

    .line 6
    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    iget-object p3, p0, Loyw;->b:Loyj;

    .line 10
    .line 11
    iget-object p3, p3, Loyj;->a:Lozd;

    .line 12
    .line 13
    if-ne p2, p3, :cond_0

    .line 14
    .line 15
    iget p2, p0, Loyw;->d:I

    .line 16
    .line 17
    invoke-static {p3}, Logo;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget p3, p3, Lozd;->b:I

    .line 21
    .line 22
    if-ne p2, p3, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "Peek source is invalid because upstream source was used"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    :goto_0
    iget-object p2, p0, Loyw;->a:Loyl;

    .line 34
    .line 35
    iget-wide v0, p0, Loyw;->f:J

    .line 36
    .line 37
    const-wide/16 v2, 0x1

    .line 38
    .line 39
    add-long/2addr v0, v2

    .line 40
    invoke-interface {p2, v0, v1}, Loyl;->A(J)Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-nez p2, :cond_2

    .line 45
    .line 46
    const-wide/16 p0, -0x1

    .line 47
    .line 48
    return-wide p0

    .line 49
    :cond_2
    iget-object p2, p0, Loyw;->c:Lozd;

    .line 50
    .line 51
    if-nez p2, :cond_3

    .line 52
    .line 53
    iget-object p2, p0, Loyw;->b:Loyj;

    .line 54
    .line 55
    iget-object p2, p2, Loyj;->a:Lozd;

    .line 56
    .line 57
    if-eqz p2, :cond_3

    .line 58
    .line 59
    iput-object p2, p0, Loyw;->c:Lozd;

    .line 60
    .line 61
    iget p2, p2, Lozd;->b:I

    .line 62
    .line 63
    iput p2, p0, Loyw;->d:I

    .line 64
    .line 65
    :cond_3
    iget-object p2, p0, Loyw;->b:Loyj;

    .line 66
    .line 67
    iget-wide p2, p2, Loyj;->b:J

    .line 68
    .line 69
    iget-wide v0, p0, Loyw;->f:J

    .line 70
    .line 71
    sub-long/2addr p2, v0

    .line 72
    iget-object v0, p0, Loyw;->b:Loyj;

    .line 73
    .line 74
    const-wide/16 v1, 0x2000

    .line 75
    .line 76
    invoke-static {v1, v2, p2, p3}, Ljava/lang/Math;->min(JJ)J

    .line 77
    .line 78
    .line 79
    move-result-wide p2

    .line 80
    iget-wide v2, p0, Loyw;->f:J

    .line 81
    .line 82
    move-object v1, p1

    .line 83
    move-wide v4, p2

    .line 84
    invoke-virtual/range {v0 .. v5}, Loyj;->D(Loyj;JJ)V

    .line 85
    .line 86
    .line 87
    iget-wide v0, p0, Loyw;->f:J

    .line 88
    .line 89
    add-long/2addr v0, p2

    .line 90
    iput-wide v0, p0, Loyw;->f:J

    .line 91
    .line 92
    return-wide p2

    .line 93
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 94
    .line 95
    const-string p1, "closed"

    .line 96
    .line 97
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p0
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

.method public final close()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Loyw;->e:Z

    .line 3
    .line 4
    return-void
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
