.class final Ldjx;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final b:Llph;


# instance fields
.field public final a:F

.field private final c:Landroid/view/View;

.field private d:Landroid/animation/Animator;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldjx;->b:Llph;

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

.method public constructor <init>(Landroid/content/Context;Landroid/view/View;Ljzm;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ldjx;->c:Landroid/view/View;

    .line 5
    .line 6
    invoke-virtual {p3}, Ljzm;->k()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    int-to-float p2, p2

    .line 11
    const p3, 0x7f0400b1

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p3}, Lws;->m(Landroid/content/Context;I)F

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    add-float/2addr p3, p3

    .line 19
    const v0, 0x7f0400b2

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v0}, Lws;->m(Landroid/content/Context;I)F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    add-float/2addr p1, p1

    .line 27
    sub-float p1, p2, p1

    .line 28
    .line 29
    sub-float/2addr p2, p3

    .line 30
    div-float/2addr p1, p2

    .line 31
    iput p1, p0, Ldjx;->a:F

    .line 32
    .line 33
    return-void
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
.end method


# virtual methods
.method public final a(FF)V
    .locals 6

    .line 1
    sget-object v0, Ldjx;->b:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const/16 v2, 0x28

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionGripAnimator"

    .line 12
    .line 13
    const-string v4, "animateScaling"

    .line 14
    .line 15
    const-string v5, "CaptionGripAnimator.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    invoke-interface {v1, p1, p2}, Llpe;->V(FF)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Ldjx;->d:Landroid/animation/Animator;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/animation/Animator;->isRunning()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Llpe;

    .line 41
    .line 42
    const/16 v1, 0x2b

    .line 43
    .line 44
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Llpe;

    .line 49
    .line 50
    const-string v1, "animateScaling(): Cancel previous animator"

    .line 51
    .line 52
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/animation/Animator;->cancel()V

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object p1, p0, Ldjx;->c:Landroid/view/View;

    .line 59
    .line 60
    sget-object v0, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    new-array v2, v1, [F

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    aput p2, v2, v3

    .line 67
    .line 68
    invoke-static {v0, v2}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    sget-object v0, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 73
    .line 74
    new-array v1, v1, [F

    .line 75
    .line 76
    const/high16 v2, 0x3f800000    # 1.0f

    .line 77
    .line 78
    aput v2, v1, v3

    .line 79
    .line 80
    invoke-static {v0, v1}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    filled-new-array {p2, v0}, [Landroid/animation/PropertyValuesHolder;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-static {p1, p2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const-wide/16 v0, 0x50

    .line 93
    .line 94
    invoke-virtual {p1, v0, v1}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 98
    .line 99
    .line 100
    iput-object p1, p0, Ldjx;->d:Landroid/animation/Animator;

    .line 101
    .line 102
    return-void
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
