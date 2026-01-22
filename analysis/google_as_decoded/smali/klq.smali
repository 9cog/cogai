.class final Lklq;
.super Landroid/util/Property;
.source "PG"


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1

    .line 1
    const-string v0, "animationFraction"

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkls;

    .line 2
    .line 3
    sget-object p0, Lkls;->a:[I

    .line 4
    .line 5
    iget p0, p1, Lkls;->g:F

    .line 6
    .line 7
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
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
.end method

.method public final bridge synthetic set(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Lkls;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Float;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    iput p0, p1, Lkls;->g:F

    .line 10
    .line 11
    const p2, 0x45a8c000    # 5400.0f

    .line 12
    .line 13
    .line 14
    mul-float/2addr p0, p2

    .line 15
    iget-object p2, p1, Lkls;->k:Ljava/util/List;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lkmh;

    .line 23
    .line 24
    iget v1, p1, Lkls;->g:F

    .line 25
    .line 26
    const/high16 v2, 0x44be0000    # 1520.0f

    .line 27
    .line 28
    mul-float/2addr v1, v2

    .line 29
    const/high16 v2, -0x3e600000    # -20.0f

    .line 30
    .line 31
    add-float/2addr v2, v1

    .line 32
    iput v2, p2, Lkmh;->a:F

    .line 33
    .line 34
    iput v1, p2, Lkmh;->b:F

    .line 35
    .line 36
    move v1, v0

    .line 37
    :goto_0
    float-to-int v2, p0

    .line 38
    const/4 v3, 0x4

    .line 39
    if-ge v1, v3, :cond_0

    .line 40
    .line 41
    sget-object v3, Lkls;->a:[I

    .line 42
    .line 43
    aget v3, v3, v1

    .line 44
    .line 45
    const/16 v4, 0x29b

    .line 46
    .line 47
    invoke-static {v2, v3, v4}, Lkls;->f(III)F

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    iget v5, p2, Lkmh;->b:F

    .line 52
    .line 53
    iget-object v6, p1, Lkls;->d:Laaj;

    .line 54
    .line 55
    invoke-virtual {v6, v3}, Laaj;->getInterpolation(F)F

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    const/high16 v6, 0x437a0000    # 250.0f

    .line 60
    .line 61
    mul-float/2addr v3, v6

    .line 62
    add-float/2addr v5, v3

    .line 63
    iput v5, p2, Lkmh;->b:F

    .line 64
    .line 65
    sget-object v3, Lkls;->b:[I

    .line 66
    .line 67
    aget v3, v3, v1

    .line 68
    .line 69
    invoke-static {v2, v3, v4}, Lkls;->f(III)F

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    iget v3, p2, Lkmh;->a:F

    .line 74
    .line 75
    iget-object v4, p1, Lkls;->d:Laaj;

    .line 76
    .line 77
    invoke-virtual {v4, v2}, Laaj;->getInterpolation(F)F

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    mul-float/2addr v2, v6

    .line 82
    add-float/2addr v3, v2

    .line 83
    iput v3, p2, Lkmh;->a:F

    .line 84
    .line 85
    add-int/lit8 v1, v1, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    iget p0, p2, Lkmh;->a:F

    .line 89
    .line 90
    iget v1, p2, Lkmh;->b:F

    .line 91
    .line 92
    sub-float v4, v1, p0

    .line 93
    .line 94
    iget v5, p1, Lkls;->h:F

    .line 95
    .line 96
    mul-float/2addr v4, v5

    .line 97
    add-float/2addr p0, v4

    .line 98
    iput p0, p2, Lkmh;->a:F

    .line 99
    .line 100
    const/high16 v4, 0x43b40000    # 360.0f

    .line 101
    .line 102
    div-float/2addr p0, v4

    .line 103
    iput p0, p2, Lkmh;->a:F

    .line 104
    .line 105
    div-float/2addr v1, v4

    .line 106
    iput v1, p2, Lkmh;->b:F

    .line 107
    .line 108
    move p0, v0

    .line 109
    :goto_1
    if-ge p0, v3, :cond_2

    .line 110
    .line 111
    sget-object p2, Lkls;->c:[I

    .line 112
    .line 113
    aget p2, p2, p0

    .line 114
    .line 115
    const/16 v1, 0x14d

    .line 116
    .line 117
    invoke-static {v2, p2, v1}, Lkls;->f(III)F

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    const/4 v1, 0x0

    .line 122
    cmpl-float v1, p2, v1

    .line 123
    .line 124
    if-lez v1, :cond_1

    .line 125
    .line 126
    const/high16 v1, 0x3f800000    # 1.0f

    .line 127
    .line 128
    cmpg-float v1, p2, v1

    .line 129
    .line 130
    if-gez v1, :cond_1

    .line 131
    .line 132
    iget v1, p1, Lkls;->f:I

    .line 133
    .line 134
    add-int/2addr p0, v1

    .line 135
    iget-object v1, p1, Lkls;->e:Lklm;

    .line 136
    .line 137
    iget-object v1, v1, Lklm;->c:[I

    .line 138
    .line 139
    array-length v2, v1

    .line 140
    rem-int/2addr p0, v2

    .line 141
    add-int/lit8 v3, p0, 0x1

    .line 142
    .line 143
    rem-int/2addr v3, v2

    .line 144
    aget p0, v1, p0

    .line 145
    .line 146
    aget v1, v1, v3

    .line 147
    .line 148
    iget-object v2, p1, Lkls;->d:Laaj;

    .line 149
    .line 150
    invoke-virtual {v2, p2}, Laaj;->getInterpolation(F)F

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    iget-object v2, p1, Lkls;->k:Ljava/util/List;

    .line 155
    .line 156
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Lkmh;

    .line 161
    .line 162
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-static {p2, p0, v1}, Lkhg;->a(FLjava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    iput p0, v0, Lkmh;->c:I

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_1
    add-int/lit8 p0, p0, 0x1

    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_2
    :goto_2
    iget-object p0, p1, Lkls;->j:Lkmk;

    .line 185
    .line 186
    invoke-virtual {p0}, Lkmk;->invalidateSelf()V

    .line 187
    .line 188
    .line 189
    return-void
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
