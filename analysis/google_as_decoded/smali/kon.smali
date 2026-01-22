.class public Lkon;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field static final a:Landroid/os/Handler;

.field public static final b:Ljava/lang/String;

.field private static final t:Landroid/animation/TimeInterpolator;

.field private static final u:Landroid/animation/TimeInterpolator;

.field private static final v:Landroid/animation/TimeInterpolator;

.field private static final w:[I


# instance fields
.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Landroid/animation/TimeInterpolator;

.field public final g:Landroid/animation/TimeInterpolator;

.field public final h:Landroid/view/ViewGroup;

.field public final i:Landroid/content/Context;

.field protected final j:Lkom;

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:Z

.field public final r:Lcom/google/android/material/snackbar/SnackbarContentLayout;

.field public final s:Lpac;

.field private final x:Landroid/animation/TimeInterpolator;

.field private final y:Ljava/lang/Runnable;

.field private final z:Landroid/view/accessibility/AccessibilityManager;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Lkhf;->b:Landroid/animation/TimeInterpolator;

    .line 2
    .line 3
    sput-object v0, Lkon;->t:Landroid/animation/TimeInterpolator;

    .line 4
    .line 5
    sget-object v0, Lkhf;->a:Landroid/animation/TimeInterpolator;

    .line 6
    .line 7
    sput-object v0, Lkon;->u:Landroid/animation/TimeInterpolator;

    .line 8
    .line 9
    sget-object v0, Lkhf;->d:Landroid/animation/TimeInterpolator;

    .line 10
    .line 11
    sput-object v0, Lkon;->v:Landroid/animation/TimeInterpolator;

    .line 12
    .line 13
    const v0, 0x7f0404fc

    .line 14
    .line 15
    .line 16
    filled-new-array {v0}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lkon;->w:[I

    .line 21
    .line 22
    const-string v0, "kon"

    .line 23
    .line 24
    sput-object v0, Lkon;->b:Ljava/lang/String;

    .line 25
    .line 26
    new-instance v0, Landroid/os/Handler;

    .line 27
    .line 28
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Lkog;

    .line 33
    .line 34
    invoke-direct {v2}, Lkog;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lkon;->a:Landroid/os/Handler;

    .line 41
    .line 42
    return-void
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
.end method

.method protected constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;Lcom/google/android/material/snackbar/SnackbarContentLayout;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lkoj;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p0, v1}, Lkoj;-><init>(Lkon;I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lkon;->y:Ljava/lang/Runnable;

    .line 11
    .line 12
    new-instance v0, Lpac;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v0, p0, v2}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lkon;->s:Lpac;

    .line 19
    .line 20
    if-eqz p3, :cond_3

    .line 21
    .line 22
    if-eqz p4, :cond_2

    .line 23
    .line 24
    iput-object p2, p0, Lkon;->h:Landroid/view/ViewGroup;

    .line 25
    .line 26
    iput-object p4, p0, Lkon;->r:Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 27
    .line 28
    iput-object p1, p0, Lkon;->i:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {p1}, Lkla;->a(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    sget-object v0, Lkon;->w:[I

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v3, -0x1

    .line 45
    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 50
    .line 51
    .line 52
    if-eq v4, v3, :cond_0

    .line 53
    .line 54
    const v0, 0x7f0d0086

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const v0, 0x7f0d0047

    .line 59
    .line 60
    .line 61
    :goto_0
    invoke-virtual {p4, v0, p2, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Lkom;

    .line 66
    .line 67
    iput-object p2, p0, Lkon;->j:Lkom;

    .line 68
    .line 69
    iput-object p0, p2, Lkom;->a:Lkon;

    .line 70
    .line 71
    iget p4, p2, Lkom;->d:F

    .line 72
    .line 73
    const/high16 v0, 0x3f800000    # 1.0f

    .line 74
    .line 75
    cmpl-float v0, p4, v0

    .line 76
    .line 77
    if-eqz v0, :cond_1

    .line 78
    .line 79
    move-object v0, p3

    .line 80
    check-cast v0, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 81
    .line 82
    iget-object v2, v0, Lcom/google/android/material/snackbar/SnackbarContentLayout;->b:Landroid/widget/Button;

    .line 83
    .line 84
    invoke-virtual {v2}, Landroid/widget/Button;->getCurrentTextColor()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    const v3, 0x7f040173

    .line 89
    .line 90
    .line 91
    invoke-static {p3, v3}, Lkjt;->g(Landroid/view/View;I)I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    invoke-static {v3, v2, p4}, Lkjt;->i(IIF)I

    .line 96
    .line 97
    .line 98
    move-result p4

    .line 99
    iget-object v0, v0, Lcom/google/android/material/snackbar/SnackbarContentLayout;->b:Landroid/widget/Button;

    .line 100
    .line 101
    invoke-virtual {v0, p4}, Landroid/widget/Button;->setTextColor(I)V

    .line 102
    .line 103
    .line 104
    :cond_1
    iget p4, p2, Lkom;->e:I

    .line 105
    .line 106
    move-object v0, p3

    .line 107
    check-cast v0, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 108
    .line 109
    iput p4, v0, Lcom/google/android/material/snackbar/SnackbarContentLayout;->d:I

    .line 110
    .line 111
    invoke-virtual {p2, p3}, Lkom;->addView(Landroid/view/View;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2, v1}, Lkom;->setAccessibilityLiveRegion(I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2, v1}, Lkom;->setImportantForAccessibility(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2, v1}, Lkom;->setFitsSystemWindows(Z)V

    .line 121
    .line 122
    .line 123
    new-instance p3, Lkoh;

    .line 124
    .line 125
    invoke-direct {p3, p0}, Lkoh;-><init>(Lkon;)V

    .line 126
    .line 127
    .line 128
    sget p4, Lwt;->a:I

    .line 129
    .line 130
    invoke-static {p2, p3}, Lwn;->i(Landroid/view/View;Lwd;)V

    .line 131
    .line 132
    .line 133
    new-instance p3, Lkoi;

    .line 134
    .line 135
    invoke-direct {p3, p0}, Lkoi;-><init>(Lkon;)V

    .line 136
    .line 137
    .line 138
    invoke-static {p2, p3}, Lwt;->g(Landroid/view/View;Lvu;)V

    .line 139
    .line 140
    .line 141
    const-string p2, "accessibility"

    .line 142
    .line 143
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    check-cast p2, Landroid/view/accessibility/AccessibilityManager;

    .line 148
    .line 149
    iput-object p2, p0, Lkon;->z:Landroid/view/accessibility/AccessibilityManager;

    .line 150
    .line 151
    const/16 p2, 0xfa

    .line 152
    .line 153
    const p3, 0x7f040416

    .line 154
    .line 155
    .line 156
    invoke-static {p1, p3, p2}, Lknj;->n(Landroid/content/Context;II)I

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    iput p2, p0, Lkon;->e:I

    .line 161
    .line 162
    const/16 p2, 0x96

    .line 163
    .line 164
    invoke-static {p1, p3, p2}, Lknj;->n(Landroid/content/Context;II)I

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    iput p2, p0, Lkon;->c:I

    .line 169
    .line 170
    const p2, 0x7f040419

    .line 171
    .line 172
    .line 173
    const/16 p3, 0x4b

    .line 174
    .line 175
    invoke-static {p1, p2, p3}, Lknj;->n(Landroid/content/Context;II)I

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    iput p2, p0, Lkon;->d:I

    .line 180
    .line 181
    sget-object p2, Lkon;->u:Landroid/animation/TimeInterpolator;

    .line 182
    .line 183
    const p3, 0x7f040426

    .line 184
    .line 185
    .line 186
    invoke-static {p1, p3, p2}, Lkjt;->l(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    iput-object p2, p0, Lkon;->x:Landroid/animation/TimeInterpolator;

    .line 191
    .line 192
    sget-object p2, Lkon;->v:Landroid/animation/TimeInterpolator;

    .line 193
    .line 194
    invoke-static {p1, p3, p2}, Lkjt;->l(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    iput-object p2, p0, Lkon;->g:Landroid/animation/TimeInterpolator;

    .line 199
    .line 200
    sget-object p2, Lkon;->t:Landroid/animation/TimeInterpolator;

    .line 201
    .line 202
    invoke-static {p1, p3, p2}, Lkjt;->l(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    iput-object p1, p0, Lkon;->f:Landroid/animation/TimeInterpolator;

    .line 207
    .line 208
    return-void

    .line 209
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 210
    .line 211
    const-string p1, "Transient bottom bar must have non-null callback"

    .line 212
    .line 213
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw p0

    .line 217
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 218
    .line 219
    const-string p1, "Transient bottom bar must have non-null content"

    .line 220
    .line 221
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw p0
    .line 225
    .line 226
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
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

.method public final b()I
    .locals 2

    .line 1
    iget-object p0, p0, Lkon;->j:Lkom;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkom;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lkom;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    instance-of v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 16
    .line 17
    iget p0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 18
    .line 19
    add-int/2addr v0, p0

    .line 20
    :cond_0
    return v0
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
.end method

.method public final varargs c([F)Landroid/animation/ValueAnimator;
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lkon;->x:Landroid/animation/TimeInterpolator;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lkod;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, p0, v1}, Lkod;-><init>(Lkon;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 17
    .line 18
    .line 19
    return-object p1
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final d(I)V
    .locals 3

    .line 1
    invoke-static {}, Lkos;->a()Lkos;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Lkos;->a:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p0, p0, Lkon;->s:Lpac;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    invoke-virtual {v0, p0}, Lkos;->g(Lpac;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object p0, v0, Lkos;->c:Lkor;

    .line 17
    .line 18
    invoke-virtual {v0, p0, p1}, Lkos;->d(Lkor;I)Z

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0, p0}, Lkos;->h(Lpac;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    iget-object p0, v0, Lkos;->d:Lkor;

    .line 29
    .line 30
    invoke-virtual {v0, p0, p1}, Lkos;->d(Lkor;I)Z

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    monitor-exit v1

    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p0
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
.end method

.method final e()V
    .locals 2

    .line 1
    invoke-static {}, Lkos;->a()Lkos;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Lkos;->a:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p0, p0, Lkon;->s:Lpac;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    invoke-virtual {v0, p0}, Lkos;->g(Lpac;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    iget-object p0, v0, Lkos;->c:Lkor;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Lkos;->b(Lkor;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    monitor-exit v1

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw p0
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
.end method

.method public final f()V
    .locals 4

    .line 1
    invoke-static {}, Lkos;->a()Lkos;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Lkos;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {p0}, Lkon;->a()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object p0, p0, Lkon;->s:Lpac;

    .line 12
    .line 13
    monitor-enter v1

    .line 14
    :try_start_0
    invoke-virtual {v0, p0}, Lkos;->g(Lpac;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    iget-object p0, v0, Lkos;->c:Lkor;

    .line 21
    .line 22
    iput v2, p0, Lkor;->a:I

    .line 23
    .line 24
    iget-object v2, v0, Lkos;->b:Landroid/os/Handler;

    .line 25
    .line 26
    invoke-virtual {v2, p0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, v0, Lkos;->c:Lkor;

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Lkos;->b(Lkor;)V

    .line 32
    .line 33
    .line 34
    monitor-exit v1

    .line 35
    return-void

    .line 36
    :cond_0
    invoke-virtual {v0, p0}, Lkos;->h(Lpac;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, Lkos;->d:Lkor;

    .line 43
    .line 44
    iput v2, p0, Lkor;->a:I

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    new-instance v3, Lkor;

    .line 48
    .line 49
    invoke-direct {v3, v2, p0}, Lkor;-><init>(ILpac;)V

    .line 50
    .line 51
    .line 52
    iput-object v3, v0, Lkos;->d:Lkor;

    .line 53
    .line 54
    :goto_0
    iget-object p0, v0, Lkos;->c:Lkor;

    .line 55
    .line 56
    if-eqz p0, :cond_2

    .line 57
    .line 58
    const/4 v2, 0x4

    .line 59
    invoke-virtual {v0, p0, v2}, Lkos;->d(Lkor;I)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    monitor-exit v1

    .line 66
    return-void

    .line 67
    :cond_2
    const/4 p0, 0x0

    .line 68
    iput-object p0, v0, Lkos;->c:Lkor;

    .line 69
    .line 70
    invoke-virtual {v0}, Lkos;->c()V

    .line 71
    .line 72
    .line 73
    monitor-exit v1

    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception p0

    .line 76
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    throw p0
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

.method public final g()V
    .locals 3

    .line 1
    sget v0, Lwt;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 4
    .line 5
    invoke-static {v0}, Lwq;->a(Landroid/view/View;)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 12
    .line 13
    iget-object v1, p0, Lkon;->i:Landroid/content/Context;

    .line 14
    .line 15
    const v2, 0x7f130393

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v0, v1}, Lwt;->h(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lkon;->i()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 32
    .line 33
    new-instance v1, Lkoj;

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    invoke-direct {v1, p0, v2}, Lkoj;-><init>(Lkon;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lkom;->post(Ljava/lang/Runnable;)Z

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 44
    .line 45
    invoke-virtual {v0}, Lkom;->getParent()Landroid/view/ViewParent;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-virtual {v0, v1}, Lkom;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    invoke-virtual {p0}, Lkon;->e()V

    .line 58
    .line 59
    .line 60
    return-void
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
.end method

.method public final h()V
    .locals 6

    .line 1
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 2
    .line 3
    invoke-virtual {v0}, Lkom;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    sget-object p0, Lkon;->b:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "Unable to update margins because layout params are not MarginLayoutParams"

    .line 14
    .line 15
    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v1, p0, Lkon;->j:Lkom;

    .line 20
    .line 21
    iget-object v2, v1, Lkom;->f:Landroid/graphics/Rect;

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    sget-object p0, Lkon;->b:Ljava/lang/String;

    .line 26
    .line 27
    const-string v0, "Unable to update margins because original view margins are not set"

    .line 28
    .line 29
    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-virtual {v1}, Lkom;->getParent()Landroid/view/ViewParent;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    iget v1, p0, Lkon;->l:I

    .line 41
    .line 42
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 43
    .line 44
    iget-object v2, p0, Lkon;->j:Lkom;

    .line 45
    .line 46
    iget-object v2, v2, Lkom;->f:Landroid/graphics/Rect;

    .line 47
    .line 48
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 49
    .line 50
    add-int/2addr v2, v1

    .line 51
    iget-object v1, p0, Lkon;->j:Lkom;

    .line 52
    .line 53
    iget-object v1, v1, Lkom;->f:Landroid/graphics/Rect;

    .line 54
    .line 55
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 56
    .line 57
    iget v3, p0, Lkon;->m:I

    .line 58
    .line 59
    add-int/2addr v1, v3

    .line 60
    iget-object v3, p0, Lkon;->j:Lkom;

    .line 61
    .line 62
    iget-object v3, v3, Lkom;->f:Landroid/graphics/Rect;

    .line 63
    .line 64
    iget v3, v3, Landroid/graphics/Rect;->right:I

    .line 65
    .line 66
    iget v4, p0, Lkon;->n:I

    .line 67
    .line 68
    add-int/2addr v3, v4

    .line 69
    iget-object v4, p0, Lkon;->j:Lkom;

    .line 70
    .line 71
    iget-object v4, v4, Lkom;->f:Landroid/graphics/Rect;

    .line 72
    .line 73
    iget v4, v4, Landroid/graphics/Rect;->top:I

    .line 74
    .line 75
    iget v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 76
    .line 77
    if-ne v5, v2, :cond_4

    .line 78
    .line 79
    iget v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 80
    .line 81
    if-ne v5, v1, :cond_4

    .line 82
    .line 83
    iget v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 84
    .line 85
    if-ne v5, v3, :cond_4

    .line 86
    .line 87
    iget v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 88
    .line 89
    if-eq v5, v4, :cond_3

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    iget v0, p0, Lkon;->p:I

    .line 93
    .line 94
    iget v1, p0, Lkon;->o:I

    .line 95
    .line 96
    if-eq v0, v1, :cond_5

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    :goto_0
    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 100
    .line 101
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 102
    .line 103
    iput v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 104
    .line 105
    iput v4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 106
    .line 107
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 108
    .line 109
    invoke-virtual {v0}, Lkom;->requestLayout()V

    .line 110
    .line 111
    .line 112
    :goto_1
    iget v0, p0, Lkon;->o:I

    .line 113
    .line 114
    if-lez v0, :cond_5

    .line 115
    .line 116
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 117
    .line 118
    invoke-virtual {v0}, Lkom;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    instance-of v1, v0, Ltd;

    .line 123
    .line 124
    if-eqz v1, :cond_5

    .line 125
    .line 126
    check-cast v0, Ltd;

    .line 127
    .line 128
    iget-object v0, v0, Ltd;->a:Lta;

    .line 129
    .line 130
    instance-of v0, v0, Lcom/google/android/material/behavior/SwipeDismissBehavior;

    .line 131
    .line 132
    if-eqz v0, :cond_5

    .line 133
    .line 134
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 135
    .line 136
    iget-object v1, p0, Lkon;->y:Ljava/lang/Runnable;

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Lkom;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 142
    .line 143
    iget-object p0, p0, Lkon;->y:Ljava/lang/Runnable;

    .line 144
    .line 145
    invoke-virtual {v0, p0}, Lkom;->post(Ljava/lang/Runnable;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    :goto_2
    return-void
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

.method final i()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lkon;->z:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {p0, v0}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    return v0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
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
.end method

.method final j()V
    .locals 3

    .line 1
    invoke-static {}, Lkos;->a()Lkos;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Lkos;->a:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v2, p0, Lkon;->s:Lpac;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    invoke-virtual {v0, v2}, Lkos;->g(Lpac;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    iput-object v2, v0, Lkos;->c:Lkor;

    .line 18
    .line 19
    iget-object v2, v0, Lkos;->d:Lkor;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lkos;->c()V

    .line 24
    .line 25
    .line 26
    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 28
    .line 29
    invoke-virtual {v0}, Lkom;->getParent()Landroid/view/ViewParent;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    check-cast v0, Landroid/view/ViewGroup;

    .line 38
    .line 39
    iget-object p0, p0, Lkon;->j:Lkom;

    .line 40
    .line 41
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw p0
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
.end method
