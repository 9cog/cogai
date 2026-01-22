.class final Lkmb;
.super Lzj;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzj;-><init>()V

    .line 2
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


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)F
    .locals 0

    .line 1
    check-cast p1, Lkmc;

    .line 2
    .line 3
    invoke-virtual {p1}, Lkmc;->d()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const p1, 0x461c4000    # 10000.0f

    .line 8
    .line 9
    .line 10
    mul-float/2addr p0, p1

    .line 11
    return p0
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

.method public final bridge synthetic b(Ljava/lang/Object;F)V
    .locals 2

    .line 1
    check-cast p1, Lkmc;

    .line 2
    .line 3
    const p0, 0x461c4000    # 10000.0f

    .line 4
    .line 5
    .line 6
    div-float p0, p2, p0

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lkmc;->f(F)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p1, Lkmc;->i:Lklm;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Lklm;->b(Z)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :cond_0
    iget-object p0, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    iget-object p0, p1, Lkmc;->h:Landroid/content/Context;

    .line 27
    .line 28
    const v0, 0x7f04042c

    .line 29
    .line 30
    .line 31
    sget-object v1, Lkhf;->a:Landroid/animation/TimeInterpolator;

    .line 32
    .line 33
    invoke-static {p0, v0, v1}, Lkjt;->l(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iput-object p0, p1, Lkmc;->f:Landroid/animation/TimeInterpolator;

    .line 38
    .line 39
    iget-object p0, p1, Lkmc;->h:Landroid/content/Context;

    .line 40
    .line 41
    const v0, 0x7f040424

    .line 42
    .line 43
    .line 44
    sget-object v1, Lkhf;->a:Landroid/animation/TimeInterpolator;

    .line 45
    .line 46
    invoke-static {p0, v0, v1}, Lkjt;->l(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    iput-object p0, p1, Lkmc;->g:Landroid/animation/TimeInterpolator;

    .line 51
    .line 52
    new-instance p0, Landroid/animation/ValueAnimator;

    .line 53
    .line 54
    invoke-direct {p0}, Landroid/animation/ValueAnimator;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p0, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 58
    .line 59
    iget-object p0, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 60
    .line 61
    const-wide/16 v0, 0x1f4

    .line 62
    .line 63
    invoke-virtual {p0, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 64
    .line 65
    .line 66
    iget-object p0, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 67
    .line 68
    const/4 v0, 0x2

    .line 69
    new-array v0, v0, [F

    .line 70
    .line 71
    fill-array-data v0, :array_0

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 75
    .line 76
    .line 77
    iget-object p0, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    invoke-virtual {p0, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 84
    .line 85
    new-instance v0, Lklz;

    .line 86
    .line 87
    invoke-direct {v0, p1}, Lklz;-><init>(Lkmc;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 91
    .line 92
    .line 93
    :cond_1
    float-to-int p0, p2

    .line 94
    invoke-virtual {p1, p0}, Lkmc;->c(I)F

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    iget p2, p1, Lkmc;->c:F

    .line 99
    .line 100
    cmpl-float p2, p0, p2

    .line 101
    .line 102
    if-eqz p2, :cond_4

    .line 103
    .line 104
    iget-object p2, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 105
    .line 106
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    if-eqz p2, :cond_2

    .line 111
    .line 112
    iget-object p2, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 113
    .line 114
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 115
    .line 116
    .line 117
    :cond_2
    iput p0, p1, Lkmc;->c:F

    .line 118
    .line 119
    const/high16 p2, 0x3f800000    # 1.0f

    .line 120
    .line 121
    cmpl-float p0, p0, p2

    .line 122
    .line 123
    if-nez p0, :cond_3

    .line 124
    .line 125
    iget-object p0, p1, Lkmc;->f:Landroid/animation/TimeInterpolator;

    .line 126
    .line 127
    iput-object p0, p1, Lkmc;->e:Landroid/animation/TimeInterpolator;

    .line 128
    .line 129
    iget-object p0, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 130
    .line 131
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->start()V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_3
    iget-object p0, p1, Lkmc;->g:Landroid/animation/TimeInterpolator;

    .line 136
    .line 137
    iput-object p0, p1, Lkmc;->e:Landroid/animation/TimeInterpolator;

    .line 138
    .line 139
    iget-object p0, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 140
    .line 141
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->reverse()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_4
    iget-object p2, p1, Lkmc;->d:Landroid/animation/ValueAnimator;

    .line 146
    .line 147
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    if-nez p2, :cond_5

    .line 152
    .line 153
    invoke-virtual {p1, p0}, Lkmc;->e(F)V

    .line 154
    .line 155
    .line 156
    :cond_5
    :goto_0
    return-void

    .line 157
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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
