.class final Lyd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lye;


# direct methods
.method public constructor <init>(Lye;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lyd;->a:Lye;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final run()V
    .locals 15

    .line 1
    iget-object v0, p0, Lyd;->a:Lye;

    .line 2
    .line 3
    iget-boolean v1, v0, Lye;->e:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-boolean v1, v0, Lye;->c:Z

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iput-boolean v2, v0, Lye;->c:Z

    .line 14
    .line 15
    iget-object v0, v0, Lye;->a:Lyc;

    .line 16
    .line 17
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    iput-wide v3, v0, Lyc;->e:J

    .line 22
    .line 23
    const-wide/16 v5, -0x1

    .line 24
    .line 25
    iput-wide v5, v0, Lyc;->g:J

    .line 26
    .line 27
    iput-wide v3, v0, Lyc;->f:J

    .line 28
    .line 29
    const/high16 v1, 0x3f000000    # 0.5f

    .line 30
    .line 31
    iput v1, v0, Lyc;->h:F

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lyd;->a:Lye;

    .line 34
    .line 35
    iget-object v0, v0, Lye;->a:Lyc;

    .line 36
    .line 37
    iget-wide v3, v0, Lyc;->g:J

    .line 38
    .line 39
    const-wide/16 v5, 0x0

    .line 40
    .line 41
    cmp-long v1, v3, v5

    .line 42
    .line 43
    if-lez v1, :cond_2

    .line 44
    .line 45
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    iget-wide v7, v0, Lyc;->g:J

    .line 50
    .line 51
    iget v1, v0, Lyc;->i:I

    .line 52
    .line 53
    int-to-long v9, v1

    .line 54
    add-long/2addr v7, v9

    .line 55
    cmp-long v1, v3, v7

    .line 56
    .line 57
    if-gtz v1, :cond_3

    .line 58
    .line 59
    :cond_2
    iget-object v1, p0, Lyd;->a:Lye;

    .line 60
    .line 61
    invoke-virtual {v1}, Lye;->b()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_4

    .line 66
    .line 67
    :cond_3
    iget-object p0, p0, Lyd;->a:Lye;

    .line 68
    .line 69
    iput-boolean v2, p0, Lye;->e:Z

    .line 70
    .line 71
    return-void

    .line 72
    :cond_4
    iget-object v1, p0, Lyd;->a:Lye;

    .line 73
    .line 74
    iget-boolean v3, v1, Lye;->d:Z

    .line 75
    .line 76
    if-eqz v3, :cond_5

    .line 77
    .line 78
    iput-boolean v2, v1, Lye;->d:Z

    .line 79
    .line 80
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 81
    .line 82
    .line 83
    move-result-wide v9

    .line 84
    const/4 v13, 0x0

    .line 85
    const/4 v14, 0x0

    .line 86
    const/4 v11, 0x3

    .line 87
    const/4 v12, 0x0

    .line 88
    move-wide v7, v9

    .line 89
    invoke-static/range {v7 .. v14}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    iget-object v1, v1, Lye;->b:Landroid/view/View;

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2}, Landroid/view/MotionEvent;->recycle()V

    .line 99
    .line 100
    .line 101
    :cond_5
    iget-wide v1, v0, Lyc;->f:J

    .line 102
    .line 103
    cmp-long v1, v1, v5

    .line 104
    .line 105
    if-eqz v1, :cond_6

    .line 106
    .line 107
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 108
    .line 109
    .line 110
    move-result-wide v1

    .line 111
    invoke-virtual {v0, v1, v2}, Lyc;->a(J)F

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    const/high16 v4, -0x3f800000    # -4.0f

    .line 116
    .line 117
    mul-float/2addr v4, v3

    .line 118
    mul-float/2addr v4, v3

    .line 119
    const/high16 v5, 0x40800000    # 4.0f

    .line 120
    .line 121
    mul-float/2addr v3, v5

    .line 122
    iget-wide v5, v0, Lyc;->f:J

    .line 123
    .line 124
    sub-long v5, v1, v5

    .line 125
    .line 126
    iput-wide v1, v0, Lyc;->f:J

    .line 127
    .line 128
    iget v0, v0, Lyc;->d:F

    .line 129
    .line 130
    long-to-float v1, v5

    .line 131
    add-float/2addr v4, v3

    .line 132
    mul-float/2addr v1, v4

    .line 133
    mul-float/2addr v1, v0

    .line 134
    iget-object v0, p0, Lyd;->a:Lye;

    .line 135
    .line 136
    iget-object v0, v0, Lye;->f:Landroid/widget/ListView;

    .line 137
    .line 138
    float-to-int v1, v1

    .line 139
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->scrollListBy(I)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Lyd;->a:Lye;

    .line 143
    .line 144
    sget v1, Lwt;->a:I

    .line 145
    .line 146
    iget-object v0, v0, Lye;->b:Landroid/view/View;

    .line 147
    .line 148
    invoke-virtual {v0, p0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_6
    new-instance p0, Ljava/lang/RuntimeException;

    .line 153
    .line 154
    const-string v0, "Cannot compute scroll delta before calling start()"

    .line 155
    .line 156
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
