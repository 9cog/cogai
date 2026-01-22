.class final Lklv;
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
    check-cast p1, Lklx;

    .line 2
    .line 3
    sget-object p0, Lklx;->a:[I

    .line 4
    .line 5
    iget p0, p1, Lklx;->f:F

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
    .locals 10

    .line 1
    check-cast p1, Lklx;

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
    iput p0, p1, Lklx;->f:F

    .line 10
    .line 11
    const p2, 0x45bb8000    # 6000.0f

    .line 12
    .line 13
    .line 14
    mul-float/2addr p0, p2

    .line 15
    iget-object p2, p1, Lklx;->k:Ljava/util/List;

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
    iget v1, p1, Lklx;->f:F

    .line 25
    .line 26
    const/high16 v2, 0x44870000    # 1080.0f

    .line 27
    .line 28
    mul-float/2addr v1, v2

    .line 29
    sget-object v2, Lklx;->a:[I

    .line 30
    .line 31
    array-length v3, v2

    .line 32
    const/4 v3, 0x0

    .line 33
    move v4, v0

    .line 34
    move v5, v3

    .line 35
    :goto_0
    float-to-int v6, p0

    .line 36
    const/4 v7, 0x4

    .line 37
    if-ge v4, v7, :cond_0

    .line 38
    .line 39
    aget v7, v2, v4

    .line 40
    .line 41
    iget-object v8, p1, Lklx;->c:Landroid/animation/TimeInterpolator;

    .line 42
    .line 43
    const/16 v9, 0x1f4

    .line 44
    .line 45
    invoke-static {v6, v7, v9}, Lklx;->f(III)F

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    invoke-interface {v8, v6}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    const/high16 v7, 0x42b40000    # 90.0f

    .line 54
    .line 55
    mul-float/2addr v6, v7

    .line 56
    add-float/2addr v5, v6

    .line 57
    add-int/lit8 v4, v4, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    add-float/2addr v1, v5

    .line 61
    iput v1, p2, Lkmh;->g:F

    .line 62
    .line 63
    iget-object p0, p1, Lklx;->c:Landroid/animation/TimeInterpolator;

    .line 64
    .line 65
    const/16 v1, 0xbb8

    .line 66
    .line 67
    invoke-static {v6, v0, v1}, Lklx;->f(III)F

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-interface {p0, v2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    iget-object v2, p1, Lklx;->c:Landroid/animation/TimeInterpolator;

    .line 76
    .line 77
    invoke-static {v6, v1, v1}, Lklx;->f(III)F

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-interface {v2, v1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    sub-float/2addr p0, v1

    .line 86
    iput v3, p2, Lkmh;->a:F

    .line 87
    .line 88
    sget-object v1, Lklx;->b:[F

    .line 89
    .line 90
    aget v2, v1, v0

    .line 91
    .line 92
    const/4 v4, 0x1

    .line 93
    aget v1, v1, v4

    .line 94
    .line 95
    invoke-static {v2, v1, p0}, Lkjt;->m(FFF)F

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    iput p0, p2, Lkmh;->b:F

    .line 100
    .line 101
    iget v1, p1, Lklx;->g:F

    .line 102
    .line 103
    cmpl-float v2, v1, v3

    .line 104
    .line 105
    const/high16 v4, 0x3f800000    # 1.0f

    .line 106
    .line 107
    if-lez v2, :cond_1

    .line 108
    .line 109
    sub-float v1, v4, v1

    .line 110
    .line 111
    mul-float/2addr p0, v1

    .line 112
    iput p0, p2, Lkmh;->b:F

    .line 113
    .line 114
    :cond_1
    move p0, v0

    .line 115
    :goto_1
    sget-object p2, Lklx;->a:[I

    .line 116
    .line 117
    array-length v1, p2

    .line 118
    if-ge p0, v7, :cond_3

    .line 119
    .line 120
    aget p2, p2, p0

    .line 121
    .line 122
    const/16 v1, 0x64

    .line 123
    .line 124
    invoke-static {v6, p2, v1}, Lklx;->f(III)F

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    cmpl-float v1, p2, v3

    .line 129
    .line 130
    if-ltz v1, :cond_2

    .line 131
    .line 132
    cmpg-float v1, p2, v4

    .line 133
    .line 134
    if-gtz v1, :cond_2

    .line 135
    .line 136
    iget v1, p1, Lklx;->e:I

    .line 137
    .line 138
    add-int/2addr p0, v1

    .line 139
    iget-object v1, p1, Lklx;->d:Lklm;

    .line 140
    .line 141
    iget-object v1, v1, Lklm;->c:[I

    .line 142
    .line 143
    array-length v2, v1

    .line 144
    rem-int/2addr p0, v2

    .line 145
    add-int/lit8 v3, p0, 0x1

    .line 146
    .line 147
    rem-int/2addr v3, v2

    .line 148
    aget p0, v1, p0

    .line 149
    .line 150
    aget v1, v1, v3

    .line 151
    .line 152
    iget-object v2, p1, Lklx;->c:Landroid/animation/TimeInterpolator;

    .line 153
    .line 154
    invoke-interface {v2, p2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    iget-object v2, p1, Lklx;->k:Ljava/util/List;

    .line 159
    .line 160
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Lkmh;

    .line 165
    .line 166
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-static {p2, p0, v1}, Lkhg;->a(FLjava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 179
    .line 180
    .line 181
    move-result p0

    .line 182
    iput p0, v0, Lkmh;->c:I

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_2
    add-int/lit8 p0, p0, 0x1

    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_3
    :goto_2
    iget-object p0, p1, Lklx;->j:Lkmk;

    .line 189
    .line 190
    invoke-virtual {p0}, Lkmk;->invalidateSelf()V

    .line 191
    .line 192
    .line 193
    return-void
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
