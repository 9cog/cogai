.class public final Leqi;
.super Landroid/view/ViewGroup;
.source "PG"


# instance fields
.field public final a:[I

.field public final b:Landroid/graphics/Paint;

.field public final c:I

.field public d:Landroid/widget/PopupWindow;

.field public e:Z

.field public f:Landroid/view/View;

.field public g:I

.field public h:Landroid/view/View;

.field public i:Landroid/graphics/Rect;

.field public j:I

.field private final k:Landroid/graphics/Path;

.field private final l:Landroid/graphics/RectF;

.field private final m:I

.field private final n:I

.field private final o:I

.field private final p:I

.field private final q:I

.field private r:Z

.field private final s:F

.field private final t:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/high16 p1, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput p1, p0, Leqi;->s:F

    .line 7
    .line 8
    const/high16 p1, -0x40800000    # -1.0f

    .line 9
    .line 10
    iput p1, p0, Leqi;->t:F

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p1}, Leqi;->setWillNotDraw(Z)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    new-array p1, p1, [I

    .line 18
    .line 19
    iput-object p1, p0, Leqi;->a:[I

    .line 20
    .line 21
    new-instance p1, Landroid/graphics/Path;

    .line 22
    .line 23
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Leqi;->k:Landroid/graphics/Path;

    .line 27
    .line 28
    new-instance p1, Landroid/graphics/RectF;

    .line 29
    .line 30
    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Leqi;->l:Landroid/graphics/RectF;

    .line 34
    .line 35
    new-instance p1, Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Leqi;->b:Landroid/graphics/Paint;

    .line 41
    .line 42
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Leqi;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/16 v0, 0x10

    .line 56
    .line 57
    invoke-static {p1, v0}, Lftc;->j(Landroid/util/DisplayMetrics;I)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iput v0, p0, Leqi;->m:I

    .line 62
    .line 63
    const/4 v0, 0x5

    .line 64
    invoke-static {p1, v0}, Lftc;->j(Landroid/util/DisplayMetrics;I)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput v0, p0, Leqi;->n:I

    .line 69
    .line 70
    const/16 v0, 0x8

    .line 71
    .line 72
    invoke-static {p1, v0}, Lftc;->j(Landroid/util/DisplayMetrics;I)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput v0, p0, Leqi;->o:I

    .line 77
    .line 78
    const/16 v0, 0xa

    .line 79
    .line 80
    invoke-static {p1, v0}, Lftc;->j(Landroid/util/DisplayMetrics;I)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    iput v0, p0, Leqi;->p:I

    .line 85
    .line 86
    const/16 v0, 0x19

    .line 87
    .line 88
    invoke-static {p1, v0}, Lftc;->j(Landroid/util/DisplayMetrics;I)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    iput v0, p0, Leqi;->q:I

    .line 93
    .line 94
    const/16 v0, -0xa

    .line 95
    .line 96
    invoke-static {p1, v0}, Lftc;->j(Landroid/util/DisplayMetrics;I)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    iput p1, p0, Leqi;->c:I

    .line 101
    .line 102
    const/4 p1, 0x1

    .line 103
    iput-boolean p1, p0, Leqi;->e:Z

    .line 104
    .line 105
    return-void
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

.method private static a(III)I
    .locals 0

    .line 1
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p2, p0}, Ljava/lang/Math;->min(II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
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

.method private final b()Landroid/graphics/Rect;
    .locals 1

    .line 1
    invoke-virtual {p0}, Leqi;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroid/view/WindowManager;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/view/WindowManager;

    .line 12
    .line 13
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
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

.method private final c(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v0, p0, Leqi;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Leqi;->getLocationOnScreen([I)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget v2, v0, v1

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    aget v4, v0, v3

    .line 11
    .line 12
    iget-object v5, p0, Leqi;->h:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {v5, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 15
    .line 16
    .line 17
    aget v5, v0, v1

    .line 18
    .line 19
    sub-int/2addr v2, v5

    .line 20
    aget v5, v0, v3

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iget-object v5, p0, Leqi;->h:Landroid/view/View;

    .line 24
    .line 25
    invoke-virtual {v5, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 26
    .line 27
    .line 28
    aget v5, v0, v1

    .line 29
    .line 30
    add-int/2addr v2, v5

    .line 31
    aget v5, v0, v3

    .line 32
    .line 33
    add-int/2addr v4, v5

    .line 34
    aput v2, v0, v1

    .line 35
    .line 36
    aput v4, v0, v3

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 39
    .line 40
    .line 41
    iget v0, p0, Leqi;->g:I

    .line 42
    .line 43
    invoke-static {v0}, Lftc;->m(I)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/4 v4, 0x0

    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    iget v0, p0, Leqi;->n:I

    .line 51
    .line 52
    iget-object v2, p0, Leqi;->a:[I

    .line 53
    .line 54
    aget v1, v2, v1

    .line 55
    .line 56
    sub-int/2addr v0, v1

    .line 57
    int-to-float v0, v0

    .line 58
    invoke-virtual {p1, v0, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const/4 v1, 0x5

    .line 63
    if-eq v0, v1, :cond_1

    .line 64
    .line 65
    const/4 v1, 0x6

    .line 66
    if-ne v0, v1, :cond_2

    .line 67
    .line 68
    :cond_1
    iget v0, p0, Leqi;->n:I

    .line 69
    .line 70
    iget-object v1, p0, Leqi;->a:[I

    .line 71
    .line 72
    aget v1, v1, v3

    .line 73
    .line 74
    sub-int/2addr v0, v1

    .line 75
    int-to-float v0, v0

    .line 76
    invoke-virtual {p1, v4, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 77
    .line 78
    .line 79
    :cond_2
    :goto_0
    iget-object v0, p0, Leqi;->k:Landroid/graphics/Path;

    .line 80
    .line 81
    iget-object p0, p0, Leqi;->b:Landroid/graphics/Paint;

    .line 82
    .line 83
    invoke-virtual {p1, v0, p0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 87
    .line 88
    .line 89
    return-void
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
.end method


# virtual methods
.method protected final onDraw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Leqi;->g:I

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x6

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    :cond_0
    invoke-direct {p0, p1}, Leqi;->c(Landroid/graphics/Canvas;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Leqi;->l:Landroid/graphics/RectF;

    .line 16
    .line 17
    iget v1, p0, Leqi;->q:I

    .line 18
    .line 19
    iget-object v2, p0, Leqi;->b:Landroid/graphics/Paint;

    .line 20
    .line 21
    int-to-float v1, v1

    .line 22
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 23
    .line 24
    .line 25
    iget v0, p0, Leqi;->g:I

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    if-eq v0, v1, :cond_2

    .line 29
    .line 30
    const/4 v1, 0x5

    .line 31
    if-ne v0, v1, :cond_3

    .line 32
    .line 33
    :cond_2
    invoke-direct {p0, p1}, Leqi;->c(Landroid/graphics/Canvas;)V

    .line 34
    .line 35
    .line 36
    :cond_3
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 37
    .line 38
    .line 39
    return-void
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

.method protected final onLayout(ZIIII)V
    .locals 21

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Leqi;->f:Landroid/view/View;

    iget v2, v0, Leqi;->g:I

    const/4 v3, 0x0

    const/4 v4, 0x6

    if-ne v2, v4, :cond_0

    iget v5, v0, Leqi;->o:I

    goto :goto_0

    :cond_0
    move v5, v3

    :goto_0
    iget v6, v0, Leqi;->m:I

    const/4 v7, 0x2

    if-ne v2, v7, :cond_1

    iget v8, v0, Leqi;->o:I

    goto :goto_1

    :cond_1
    move v8, v3

    :goto_1
    add-int/2addr v8, v6

    sub-int v9, p4, p2

    const/4 v10, 0x5

    if-ne v2, v10, :cond_2

    iget v11, v0, Leqi;->o:I

    goto :goto_2

    :cond_2
    move v11, v3

    :goto_2
    sub-int/2addr v9, v6

    sub-int v12, p5, p3

    const/4 v13, 0x1

    if-ne v2, v13, :cond_3

    iget v2, v0, Leqi;->o:I

    goto :goto_3

    :cond_3
    move v2, v3

    :goto_3
    sub-int/2addr v12, v6

    sub-int/2addr v9, v11

    add-int/2addr v6, v5

    sub-int/2addr v12, v2

    invoke-virtual {v1, v6, v8, v9, v12}, Landroid/view/View;->layout(IIII)V

    .line 2
    invoke-direct/range {p0 .. p0}, Leqi;->b()Landroid/graphics/Rect;

    move-result-object v1

    .line 3
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v2

    .line 4
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v1

    iget v5, v0, Leqi;->g:I

    if-eq v5, v13, :cond_7

    if-eq v5, v7, :cond_6

    if-eq v5, v10, :cond_5

    if-ne v5, v4, :cond_4

    iget-object v5, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 5
    iget v5, v5, Landroid/graphics/Rect;->left:I

    sub-int v5, v2, v5

    iget-object v6, v0, Leqi;->i:Landroid/graphics/Rect;

    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    move-result v6

    sub-int/2addr v5, v6

    iget v6, v0, Leqi;->n:I

    add-int v8, v6, v6

    sub-int v8, v1, v8

    sub-int/2addr v5, v6

    goto :goto_5

    .line 6
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    .line 8
    :cond_5
    iget-object v5, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 9
    iget v5, v5, Landroid/graphics/Rect;->left:I

    iget v6, v0, Leqi;->n:I

    sub-int/2addr v5, v6

    add-int/2addr v6, v6

    sub-int v8, v1, v6

    goto :goto_5

    :cond_6
    iget v5, v0, Leqi;->n:I

    add-int/2addr v5, v5

    sub-int v5, v2, v5

    iget-object v6, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 10
    iget v6, v6, Landroid/graphics/Rect;->top:I

    sub-int v6, v1, v6

    iget-object v8, v0, Leqi;->i:Landroid/graphics/Rect;

    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    move-result v8

    sub-int/2addr v6, v8

    iget v8, v0, Leqi;->n:I

    goto :goto_4

    :cond_7
    iget v5, v0, Leqi;->n:I

    add-int/2addr v5, v5

    sub-int v5, v2, v5

    iget-object v6, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 11
    iget v6, v6, Landroid/graphics/Rect;->top:I

    iget v8, v0, Leqi;->n:I

    :goto_4
    sub-int v8, v6, v8

    :goto_5
    const/high16 v6, -0x80000000

    .line 12
    invoke-static {v5, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v5

    .line 13
    invoke-static {v8, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v6

    .line 14
    invoke-virtual {v0, v5, v6}, Leqi;->measure(II)V

    iget-object v5, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 15
    iget v5, v5, Landroid/graphics/Rect;->left:I

    iget-object v6, v0, Leqi;->i:Landroid/graphics/Rect;

    iget v6, v6, Landroid/graphics/Rect;->top:I

    .line 16
    invoke-virtual/range {p0 .. p0}, Leqi;->getMeasuredWidth()I

    move-result v8

    .line 17
    invoke-virtual/range {p0 .. p0}, Leqi;->getMeasuredHeight()I

    move-result v9

    iget v11, v0, Leqi;->g:I

    if-ne v11, v13, :cond_8

    neg-int v11, v9

    :goto_6
    move/from16 v20, v11

    move v11, v3

    move/from16 v3, v20

    goto :goto_7

    :cond_8
    if-ne v11, v7, :cond_9

    .line 18
    iget-object v11, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 19
    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    move-result v11

    goto :goto_6

    :cond_9
    if-ne v11, v10, :cond_a

    neg-int v3, v8

    iget-object v11, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 20
    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    move-result v11

    sub-int/2addr v11, v9

    div-int/2addr v11, v7

    goto :goto_6

    :cond_a
    if-ne v11, v4, :cond_b

    iget-object v3, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 21
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v3

    iget-object v11, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 22
    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    move-result v11

    sub-int/2addr v11, v9

    div-int/2addr v11, v7

    goto :goto_6

    :cond_b
    move v11, v3

    :goto_7
    add-int/2addr v6, v3

    .line 23
    sget v3, Lwt;->a:I

    .line 24
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getLayoutDirection()I

    move-result v3

    iget v12, v0, Leqi;->g:I

    invoke-static {v12}, Lftc;->m(I)Z

    move-result v12

    if-eqz v12, :cond_e

    iget v11, v0, Leqi;->j:I

    if-eq v11, v13, :cond_d

    if-ne v11, v7, :cond_c

    iget-object v3, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 25
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v3

    sub-int/2addr v3, v8

    div-int/2addr v3, v7

    add-int/2addr v5, v3

    goto :goto_8

    .line 26
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_d
    if-ne v3, v13, :cond_f

    .line 28
    iget-object v3, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 29
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v3

    add-int/2addr v5, v3

    sub-int/2addr v5, v8

    goto :goto_8

    :cond_e
    add-int/2addr v5, v11

    .line 30
    :cond_f
    :goto_8
    iget v3, v0, Leqi;->n:I

    sub-int/2addr v2, v3

    sub-int/2addr v2, v8

    sub-int/2addr v1, v3

    sub-int/2addr v1, v9

    .line 31
    invoke-static {v5, v3, v2}, Leqi;->a(III)I

    move-result v15

    .line 32
    invoke-static {v6, v3, v1}, Leqi;->a(III)I

    move-result v16

    iget-object v14, v0, Leqi;->d:Landroid/widget/PopupWindow;

    const/16 v19, 0x1

    move/from16 v17, v8

    move/from16 v18, v9

    .line 33
    invoke-virtual/range {v14 .. v19}, Landroid/widget/PopupWindow;->update(IIIIZ)V

    iget v1, v0, Leqi;->j:I

    if-eq v1, v13, :cond_11

    if-ne v1, v7, :cond_10

    .line 34
    iget-object v1, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 35
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v1

    div-int/2addr v1, v7

    goto :goto_9

    .line 36
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 37
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    .line 38
    :cond_11
    iget v1, v0, Leqi;->p:I

    div-int/2addr v1, v7

    iget v2, v0, Leqi;->n:I

    add-int/2addr v2, v2

    add-int/2addr v1, v2

    .line 39
    :goto_9
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getLayoutDirection()I

    move-result v2

    if-ne v2, v13, :cond_12

    iget-object v2, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 40
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result v2

    sub-int v1, v2, v1

    :cond_12
    iget-object v2, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 41
    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v2

    iget-object v2, v0, Leqi;->k:Landroid/graphics/Path;

    .line 42
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget v2, v0, Leqi;->g:I

    const/4 v3, 0x0

    const/high16 v5, 0x40000000    # 2.0f

    if-ne v2, v13, :cond_13

    iget-object v2, v0, Leqi;->k:Landroid/graphics/Path;

    iget v4, v0, Leqi;->n:I

    sub-int/2addr v1, v4

    iget v4, v0, Leqi;->p:I

    int-to-float v4, v4

    div-float/2addr v4, v5

    iget-object v6, v0, Leqi;->l:Landroid/graphics/RectF;

    int-to-float v1, v1

    sub-float/2addr v1, v4

    .line 43
    iget v4, v6, Landroid/graphics/RectF;->bottom:F

    invoke-virtual {v2, v1, v4}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->p:I

    int-to-float v2, v2

    .line 44
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->p:I

    neg-int v2, v2

    int-to-float v2, v2

    div-float/2addr v2, v5

    iget v3, v0, Leqi;->o:I

    int-to-float v3, v3

    .line 45
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->p:I

    neg-int v2, v2

    int-to-float v2, v2

    div-float/2addr v2, v5

    iget v3, v0, Leqi;->o:I

    neg-int v3, v3

    int-to-float v3, v3

    .line 46
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v0, v0, Leqi;->k:Landroid/graphics/Path;

    .line 47
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    return-void

    :cond_13
    if-ne v2, v7, :cond_14

    iget-object v2, v0, Leqi;->k:Landroid/graphics/Path;

    iget v4, v0, Leqi;->n:I

    sub-int/2addr v1, v4

    iget v4, v0, Leqi;->p:I

    int-to-float v4, v4

    div-float/2addr v4, v5

    iget-object v6, v0, Leqi;->l:Landroid/graphics/RectF;

    int-to-float v1, v1

    add-float/2addr v1, v4

    .line 48
    iget v4, v6, Landroid/graphics/RectF;->top:F

    invoke-virtual {v2, v1, v4}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->p:I

    neg-int v2, v2

    int-to-float v2, v2

    .line 49
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->p:I

    int-to-float v2, v2

    div-float/2addr v2, v5

    iget v3, v0, Leqi;->o:I

    neg-int v3, v3

    int-to-float v3, v3

    .line 50
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->p:I

    int-to-float v2, v2

    div-float/2addr v2, v5

    iget v3, v0, Leqi;->o:I

    int-to-float v3, v3

    .line 51
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v0, v0, Leqi;->k:Landroid/graphics/Path;

    .line 52
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    return-void

    :cond_14
    if-ne v2, v10, :cond_15

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget-object v2, v0, Leqi;->l:Landroid/graphics/RectF;

    .line 53
    iget v2, v2, Landroid/graphics/RectF;->right:F

    iget-object v4, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 54
    invoke-virtual {v4}, Landroid/graphics/Rect;->centerY()I

    move-result v4

    iget v6, v0, Leqi;->n:I

    sub-int/2addr v4, v6

    iget v6, v0, Leqi;->p:I

    int-to-float v6, v6

    div-float/2addr v6, v5

    int-to-float v4, v4

    sub-float/2addr v4, v6

    .line 55
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->o:I

    iget v4, v0, Leqi;->p:I

    int-to-float v4, v4

    div-float/2addr v4, v5

    int-to-float v2, v2

    .line 56
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->o:I

    iget v4, v0, Leqi;->p:I

    int-to-float v4, v4

    div-float/2addr v4, v5

    neg-int v2, v2

    int-to-float v2, v2

    .line 57
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->p:I

    neg-int v2, v2

    int-to-float v2, v2

    .line 58
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v0, v0, Leqi;->k:Landroid/graphics/Path;

    .line 59
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    return-void

    :cond_15
    if-ne v2, v4, :cond_16

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget-object v2, v0, Leqi;->l:Landroid/graphics/RectF;

    .line 60
    iget v2, v2, Landroid/graphics/RectF;->left:F

    iget-object v4, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 61
    invoke-virtual {v4}, Landroid/graphics/Rect;->centerY()I

    move-result v4

    iget v6, v0, Leqi;->n:I

    sub-int/2addr v4, v6

    iget v6, v0, Leqi;->p:I

    int-to-float v6, v6

    div-float/2addr v6, v5

    int-to-float v4, v4

    sub-float/2addr v4, v6

    .line 62
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->p:I

    int-to-float v2, v2

    .line 63
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->o:I

    iget v3, v0, Leqi;->p:I

    neg-int v3, v3

    int-to-float v3, v3

    div-float/2addr v3, v5

    neg-int v2, v2

    int-to-float v2, v2

    .line 64
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v1, v0, Leqi;->k:Landroid/graphics/Path;

    iget v2, v0, Leqi;->o:I

    iget v3, v0, Leqi;->p:I

    neg-int v3, v3

    int-to-float v3, v3

    div-float/2addr v3, v5

    int-to-float v2, v2

    .line 65
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->rLineTo(FF)V

    iget-object v0, v0, Leqi;->k:Landroid/graphics/Path;

    .line 66
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    :cond_16
    return-void
.end method

.method protected final onMeasure(II)V
    .locals 9

    .line 1
    iget-boolean v0, p0, Leqi;->r:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Leqi;->g:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0, p0}, Lftc;->k(ILandroid/view/View;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Leqi;->g:I

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Leqi;->r:Z

    .line 17
    .line 18
    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    iget v0, p0, Leqi;->m:I

    .line 27
    .line 28
    add-int/2addr v0, v0

    .line 29
    sub-int/2addr p1, v0

    .line 30
    sub-int/2addr p2, v0

    .line 31
    iget v0, p0, Leqi;->g:I

    .line 32
    .line 33
    invoke-static {v0}, Lftc;->m(I)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v2, 0x5

    .line 38
    const/4 v3, 0x6

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget v0, p0, Leqi;->o:I

    .line 42
    .line 43
    sub-int/2addr p2, v0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    if-eq v0, v2, :cond_2

    .line 46
    .line 47
    if-ne v0, v3, :cond_3

    .line 48
    .line 49
    :cond_2
    iget v0, p0, Leqi;->o:I

    .line 50
    .line 51
    sub-int/2addr p1, v0

    .line 52
    :cond_3
    :goto_0
    invoke-direct {p0}, Leqi;->b()Landroid/graphics/Rect;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    int-to-float v0, v0

    .line 61
    iget v1, p0, Leqi;->s:F

    .line 62
    .line 63
    iget v4, p0, Leqi;->t:F

    .line 64
    .line 65
    const/high16 v5, -0x40800000    # -1.0f

    .line 66
    .line 67
    cmpl-float v5, v4, v5

    .line 68
    .line 69
    mul-float/2addr v0, v1

    .line 70
    float-to-int v0, v0

    .line 71
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v5, :cond_4

    .line 76
    .line 77
    int-to-float v0, v0

    .line 78
    invoke-static {v0, v4}, Ljava/lang/Math;->min(FF)F

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    float-to-int v0, v0

    .line 83
    :cond_4
    iget-object v1, p0, Leqi;->f:Landroid/view/View;

    .line 84
    .line 85
    const/high16 v4, -0x80000000

    .line 86
    .line 87
    invoke-static {v0, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    const/4 v5, 0x0

    .line 92
    invoke-static {p2, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    invoke-virtual {v1, v0, v6}, Landroid/view/View;->measure(II)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Leqi;->f:Landroid/view/View;

    .line 100
    .line 101
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-le v0, p2, :cond_5

    .line 106
    .line 107
    iget-object v0, p0, Leqi;->f:Landroid/view/View;

    .line 108
    .line 109
    invoke-static {p1, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    invoke-static {p2, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->measure(II)V

    .line 118
    .line 119
    .line 120
    :cond_5
    iget-object p1, p0, Leqi;->f:Landroid/view/View;

    .line 121
    .line 122
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iget p2, p0, Leqi;->m:I

    .line 127
    .line 128
    add-int/2addr p2, p2

    .line 129
    add-int/2addr p1, p2

    .line 130
    iget-object p2, p0, Leqi;->f:Landroid/view/View;

    .line 131
    .line 132
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    iget v0, p0, Leqi;->m:I

    .line 137
    .line 138
    add-int/2addr v0, v0

    .line 139
    add-int/2addr p2, v0

    .line 140
    iget-object v0, p0, Leqi;->l:Landroid/graphics/RectF;

    .line 141
    .line 142
    iget v1, p0, Leqi;->g:I

    .line 143
    .line 144
    const/4 v4, 0x0

    .line 145
    if-ne v1, v3, :cond_6

    .line 146
    .line 147
    iget v6, p0, Leqi;->o:I

    .line 148
    .line 149
    int-to-float v6, v6

    .line 150
    goto :goto_1

    .line 151
    :cond_6
    move v6, v4

    .line 152
    :goto_1
    const/4 v7, 0x2

    .line 153
    if-ne v1, v7, :cond_7

    .line 154
    .line 155
    iget v4, p0, Leqi;->o:I

    .line 156
    .line 157
    int-to-float v4, v4

    .line 158
    :cond_7
    if-ne v1, v3, :cond_8

    .line 159
    .line 160
    iget v8, p0, Leqi;->o:I

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_8
    move v8, v5

    .line 164
    :goto_2
    add-int/2addr p1, v8

    .line 165
    if-ne v1, v7, :cond_9

    .line 166
    .line 167
    iget v5, p0, Leqi;->o:I

    .line 168
    .line 169
    :cond_9
    int-to-float p1, p1

    .line 170
    add-int/2addr p2, v5

    .line 171
    int-to-float p2, p2

    .line 172
    invoke-virtual {v0, v6, v4, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 173
    .line 174
    .line 175
    iget-object p1, p0, Leqi;->l:Landroid/graphics/RectF;

    .line 176
    .line 177
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    float-to-int p1, p1

    .line 182
    iget-object p2, p0, Leqi;->l:Landroid/graphics/RectF;

    .line 183
    .line 184
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 185
    .line 186
    .line 187
    move-result p2

    .line 188
    float-to-int p2, p2

    .line 189
    iget v0, p0, Leqi;->g:I

    .line 190
    .line 191
    invoke-static {v0}, Lftc;->m(I)Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_a

    .line 196
    .line 197
    iget v0, p0, Leqi;->o:I

    .line 198
    .line 199
    add-int/2addr p2, v0

    .line 200
    goto :goto_3

    .line 201
    :cond_a
    if-eq v0, v2, :cond_b

    .line 202
    .line 203
    if-ne v0, v3, :cond_c

    .line 204
    .line 205
    :cond_b
    iget v0, p0, Leqi;->o:I

    .line 206
    .line 207
    add-int/2addr p1, v0

    .line 208
    :cond_c
    :goto_3
    invoke-virtual {p0, p1, p2}, Leqi;->setMeasuredDimension(II)V

    .line 209
    .line 210
    .line 211
    return-void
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
