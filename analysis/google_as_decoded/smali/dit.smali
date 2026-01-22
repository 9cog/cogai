.class public abstract Ldit;
.super Ldmc;
.source "PG"

# interfaces
.implements Ldkq;
.implements Ldkh;


# static fields
.field public static final a:Llph;

.field static final b:Lj$/time/Duration;

.field static final c:Lj$/time/Duration;


# instance fields
.field protected final A:Lnzn;

.field private final B:I

.field private final C:Lmar;

.field private D:Ldkk;

.field private E:Lj$/util/Optional;

.field private F:Lj$/util/Optional;

.field private G:Lj$/util/Optional;

.field private I:Lj$/util/Optional;

.field private J:Ldkg;

.field private K:Ldig;

.field private final L:Lftc;

.field public final d:Lcji;

.field public final e:Ldkd;

.field public final f:Ldkr;

.field public final g:Ldki;

.field public final h:Lcnt;

.field public final i:Lcpc;

.field public j:Ldin;

.field public k:Ldkf;

.field public l:Landroid/view/WindowManager;

.field public m:Ldmg;

.field public n:Landroid/view/ViewGroup;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/view/ViewGroup;

.field public q:Ldkp;

.field public r:Lj$/util/Optional;

.field public s:Ldjz;

.field public t:Ldlc;

.field public u:I

.field v:Lj$/util/Optional;

.field public w:Landroid/view/ViewPropertyAnimator;

.field public x:Landroid/view/ViewPropertyAnimator;

.field public final y:Ldiv;

.field public z:Ljzm;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldit;->a:Llph;

    .line 4
    .line 5
    const-wide/16 v0, 0xa

    .line 6
    .line 7
    invoke-static {v0, v1}, Lj$/time/Duration;->ofSeconds(J)Lj$/time/Duration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Ldit;->b:Lj$/time/Duration;

    .line 12
    .line 13
    const-wide/16 v0, 0x2

    .line 14
    .line 15
    invoke-static {v0, v1}, Lj$/time/Duration;->ofSeconds(J)Lj$/time/Duration;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Ldit;->c:Lj$/time/Duration;

    .line 20
    .line 21
    return-void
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

.method public constructor <init>(ILandroid/content/Context;Lcji;Ldkd;Ldkr;Lftc;Lnzn;Ldiv;Ldki;Ldin;Lmar;Lcnt;Lcpc;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Ldmc;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    iput-object p2, p0, Ldit;->r:Lj$/util/Optional;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    iput p2, p0, Ldit;->u:I

    .line 12
    .line 13
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iput-object p2, p0, Ldit;->v:Lj$/util/Optional;

    .line 18
    .line 19
    iput p1, p0, Ldit;->B:I

    .line 20
    .line 21
    iput-object p3, p0, Ldit;->d:Lcji;

    .line 22
    .line 23
    iput-object p4, p0, Ldit;->e:Ldkd;

    .line 24
    .line 25
    iput-object p5, p0, Ldit;->f:Ldkr;

    .line 26
    .line 27
    iput-object p6, p0, Ldit;->L:Lftc;

    .line 28
    .line 29
    iput-object p7, p0, Ldit;->A:Lnzn;

    .line 30
    .line 31
    iput-object p8, p0, Ldit;->y:Ldiv;

    .line 32
    .line 33
    iput-object p9, p0, Ldit;->g:Ldki;

    .line 34
    .line 35
    iput-object p10, p0, Ldit;->j:Ldin;

    .line 36
    .line 37
    iput-object p11, p0, Ldit;->C:Lmar;

    .line 38
    .line 39
    iput-object p12, p0, Ldit;->h:Lcnt;

    .line 40
    .line 41
    iput-object p13, p0, Ldit;->i:Lcpc;

    .line 42
    .line 43
    return-void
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
.end method


# virtual methods
.method protected abstract A()Lj$/util/Optional;
.end method

.method protected abstract B()Lj$/util/Optional;
.end method

.method protected abstract C()Lj$/util/Optional;
.end method

.method protected abstract D()Lj$/util/Optional;
.end method

.method public final E()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ldit;->r()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Ldit;->F(I)V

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
.end method

.method public final F(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Ldit;->t:Ldlc;

    .line 2
    .line 3
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ldit;->z:Ljzm;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljzm;->j()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    sget-object v0, Ldit;->a:Llph;

    .line 17
    .line 18
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "animateToHeight"

    .line 25
    .line 26
    const/16 v2, 0x316

    .line 27
    .line 28
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 29
    .line 30
    const-string v4, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 31
    .line 32
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Llpe;

    .line 37
    .line 38
    iget-object v1, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getHeight()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    iget-object v3, p0, Ldit;->o:Landroid/widget/TextView;

    .line 53
    .line 54
    invoke-static {v3}, Lftc;->H(Landroid/widget/TextView;)I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    const-string v4, "animateToHeight(): Animating from %d to %d. Line height: %d"

    .line 63
    .line 64
    invoke-interface {v0, v4, v1, v2, v3}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Ldit;->t:Ldlc;

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ldlc;->a(I)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Ldit;->F:Lj$/util/Optional;

    .line 73
    .line 74
    new-instance v0, Ldib;

    .line 75
    .line 76
    invoke-direct {v0, p0}, Ldib;-><init>(Ldit;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 80
    .line 81
    .line 82
    iget-object p0, p0, Ldit;->v:Lj$/util/Optional;

    .line 83
    .line 84
    new-instance p1, Ldie;

    .line 85
    .line 86
    const/4 v0, 0x0

    .line 87
    invoke-direct {p1, v0}, Ldie;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 91
    .line 92
    .line 93
    return-void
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

.method protected abstract G()V
.end method

.method protected H()V
    .locals 4

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    invoke-interface {v0}, Ldki;->y()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Ldit;->y:Ldiv;

    .line 11
    .line 12
    invoke-virtual {v0}, Ldiv;->c()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {p0, v1}, Ldit;->z(Z)Ldkb;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p0, Ldit;->A:Lnzn;

    .line 23
    .line 24
    invoke-virtual {v0, v2, v1, v3}, Ldkd;->f(Ldkb;ZLnzn;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ldit;->I()V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Ldit;->y:Ldiv;

    .line 31
    .line 32
    invoke-virtual {p0}, Ldiv;->d()V

    .line 33
    .line 34
    .line 35
    return-void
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

.method final I()V
    .locals 5

    .line 1
    iget-object v0, p0, Ldit;->E:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Ldit;->d:Lcji;

    .line 10
    .line 11
    invoke-interface {v0}, Lcji;->N()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Ldit;->j:Ldin;

    .line 18
    .line 19
    iget v1, v0, Ldin;->d:I

    .line 20
    .line 21
    const/4 v2, -0x1

    .line 22
    if-ne v1, v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, v0, Ldin;->a:Landroid/hardware/display/DisplayManager;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/view/Display;->isValid()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/Display;->getState()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v1, 0x2

    .line 42
    if-ne v0, v1, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, Ldit;->E:Lj$/util/Optional;

    .line 45
    .line 46
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    move-object v1, v0

    .line 51
    check-cast v1, Landroid/widget/ImageButton;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v1, v2}, Landroid/widget/ImageButton;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    const/high16 v3, 0x3f800000    # 1.0f

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Landroid/widget/ImageButton;->setAlpha(F)V

    .line 60
    .line 61
    .line 62
    new-instance v4, Ldif;

    .line 63
    .line 64
    invoke-direct {v4, v0, v2}, Ldif;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    new-instance v0, Landroid/view/animation/AlphaAnimation;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    invoke-direct {v0, v3, v2}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    .line 71
    .line 72
    .line 73
    const-wide/16 v2, 0x12c

    .line 74
    .line 75
    invoke-virtual {v0, v2, v3}, Landroid/view/animation/AlphaAnimation;->setDuration(J)V

    .line 76
    .line 77
    .line 78
    const-wide/16 v2, 0xbb8

    .line 79
    .line 80
    invoke-virtual {v0, v2, v3}, Landroid/view/animation/AlphaAnimation;->setStartOffset(J)V

    .line 81
    .line 82
    .line 83
    new-instance v2, Ldih;

    .line 84
    .line 85
    invoke-direct {v2, v4}, Ldih;-><init>(Ljava/lang/Runnable;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v2}, Landroid/view/animation/AlphaAnimation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v0}, Landroid/widget/ImageButton;->startAnimation(Landroid/view/animation/Animation;)V

    .line 92
    .line 93
    .line 94
    new-instance v0, Ldip;

    .line 95
    .line 96
    const/4 v2, 0x1

    .line 97
    invoke-direct {v0, p0, v2}, Ldip;-><init>(Ljava/lang/Object;I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v0}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 101
    .line 102
    .line 103
    :cond_1
    :goto_0
    return-void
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

.method protected K()V
    .locals 4

    .line 1
    sget-object p0, Ldit;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const-string v0, "maybeTurnFocusableFlagOn"

    .line 10
    .line 11
    const/16 v1, 0x153

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 14
    .line 15
    const-string v3, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 16
    .line 17
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string v0, "maybeSetOverlayFocusable(): not setting focusable flag; default mode."

    .line 24
    .line 25
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public L()V
    .locals 9

    .line 1
    iget-object v0, p0, Ldit;->j:Ldin;

    .line 2
    .line 3
    iget-object v1, v0, Ldin;->a:Landroid/hardware/display/DisplayManager;

    .line 4
    .line 5
    iget v0, v0, Ldin;->c:I

    .line 6
    .line 7
    iget-object v2, p0, Ldit;->H:Landroid/content/Context;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/content/Context;->getDisplay()Landroid/view/Display;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eq v3, v1, :cond_0

    .line 22
    .line 23
    invoke-static {v2, v0}, Ldle;->d(Landroid/content/Context;I)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-class v1, Landroid/view/WindowManager;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/view/WindowManager;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const-class v0, Landroid/view/WindowManager;

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/view/WindowManager;

    .line 43
    .line 44
    :goto_0
    iput-object v0, p0, Ldit;->l:Landroid/view/WindowManager;

    .line 45
    .line 46
    iget-object v0, p0, Ldit;->H:Landroid/content/Context;

    .line 47
    .line 48
    new-instance v1, Ldkk;

    .line 49
    .line 50
    iget-object v2, p0, Ldit;->l:Landroid/view/WindowManager;

    .line 51
    .line 52
    invoke-direct {v1, v0, v2}, Ldkk;-><init>(Landroid/content/Context;Landroid/view/WindowManager;)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Ldit;->D:Ldkk;

    .line 56
    .line 57
    new-instance v0, Ldmg;

    .line 58
    .line 59
    iget-object v1, p0, Ldit;->l:Landroid/view/WindowManager;

    .line 60
    .line 61
    iget-object v2, p0, Ldit;->D:Ldkk;

    .line 62
    .line 63
    invoke-direct {v0, v1, v2}, Ldmg;-><init>(Landroid/view/WindowManager;Ldkk;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Ldit;->m:Ldmg;

    .line 67
    .line 68
    invoke-virtual {p0}, Ldit;->w()Landroid/view/ViewGroup;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 73
    .line 74
    iget-object v1, p0, Ldit;->g:Ldki;

    .line 75
    .line 76
    iget v2, p0, Ldit;->B:I

    .line 77
    .line 78
    invoke-interface {v1, v0, v2}, Ldki;->j(Landroid/view/ViewGroup;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Ldit;->v()Landroid/view/ViewGroup;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Ldit;->p:Landroid/view/ViewGroup;

    .line 86
    .line 87
    invoke-virtual {p0}, Ldit;->x()Landroid/widget/TextView;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iput-object v0, p0, Ldit;->o:Landroid/widget/TextView;

    .line 92
    .line 93
    invoke-virtual {p0}, Ldit;->X()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Ldit;->A()Lj$/util/Optional;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Ldit;->E:Lj$/util/Optional;

    .line 101
    .line 102
    invoke-virtual {p0}, Ldit;->B()Lj$/util/Optional;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iput-object v0, p0, Ldit;->F:Lj$/util/Optional;

    .line 107
    .line 108
    invoke-virtual {p0}, Ldit;->D()Lj$/util/Optional;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput-object v0, p0, Ldit;->G:Lj$/util/Optional;

    .line 113
    .line 114
    invoke-virtual {p0}, Ldit;->C()Lj$/util/Optional;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    iput-object v0, p0, Ldit;->I:Lj$/util/Optional;

    .line 119
    .line 120
    new-instance v0, Ljzm;

    .line 121
    .line 122
    iget-object v2, p0, Ldit;->l:Landroid/view/WindowManager;

    .line 123
    .line 124
    iget-object v1, p0, Ldit;->H:Landroid/content/Context;

    .line 125
    .line 126
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    iget-object v4, p0, Ldit;->L:Lftc;

    .line 135
    .line 136
    iget-object v5, p0, Ldit;->A:Lnzn;

    .line 137
    .line 138
    iget-object v6, p0, Ldit;->o:Landroid/widget/TextView;

    .line 139
    .line 140
    iget-object v7, p0, Ldit;->d:Lcji;

    .line 141
    .line 142
    move-object v1, v0

    .line 143
    invoke-direct/range {v1 .. v7}, Ljzm;-><init>(Landroid/view/WindowManager;Landroid/util/DisplayMetrics;Lftc;Lnzn;Landroid/widget/TextView;Lcji;)V

    .line 144
    .line 145
    .line 146
    iput-object v0, p0, Ldit;->z:Ljzm;

    .line 147
    .line 148
    iget-object v0, p0, Ldit;->H:Landroid/content/Context;

    .line 149
    .line 150
    invoke-virtual {p0}, Ldit;->y()Ldjy;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    iget-object v2, p0, Ldit;->i:Lcpc;

    .line 155
    .line 156
    new-instance v3, Ldjz;

    .line 157
    .line 158
    invoke-direct {v3, v0, v1, v2}, Ldjz;-><init>(Landroid/content/Context;Ldjy;Lcpc;)V

    .line 159
    .line 160
    .line 161
    iput-object v3, p0, Ldit;->s:Ldjz;

    .line 162
    .line 163
    new-instance v0, Ldlc;

    .line 164
    .line 165
    iget-object v1, p0, Ldit;->p:Landroid/view/ViewGroup;

    .line 166
    .line 167
    iget-object v2, p0, Ldit;->e:Ldkd;

    .line 168
    .line 169
    invoke-direct {v0, v1, v2}, Ldlc;-><init>(Landroid/view/ViewGroup;Ldkd;)V

    .line 170
    .line 171
    .line 172
    iput-object v0, p0, Ldit;->t:Ldlc;

    .line 173
    .line 174
    iget-object v0, p0, Ldit;->H:Landroid/content/Context;

    .line 175
    .line 176
    new-instance v8, Ldkf;

    .line 177
    .line 178
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    iget-object v3, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 183
    .line 184
    iget-object v4, p0, Ldit;->l:Landroid/view/WindowManager;

    .line 185
    .line 186
    iget-object v5, p0, Ldit;->z:Ljzm;

    .line 187
    .line 188
    iget-object v6, p0, Ldit;->p:Landroid/view/ViewGroup;

    .line 189
    .line 190
    iget-object v7, p0, Ldit;->F:Lj$/util/Optional;

    .line 191
    .line 192
    move-object v1, v8

    .line 193
    invoke-direct/range {v1 .. v7}, Ldkf;-><init>(Landroid/content/res/Resources;Landroid/view/View;Landroid/view/WindowManager;Ljzm;Landroid/view/View;Lj$/util/Optional;)V

    .line 194
    .line 195
    .line 196
    iput-object v8, p0, Ldit;->k:Ldkf;

    .line 197
    .line 198
    invoke-virtual {p0}, Ldit;->R()V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Ldit;->P()V

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, Ldit;->f:Ldkr;

    .line 205
    .line 206
    invoke-interface {v0, p0}, Ldkr;->b(Ldkq;)V

    .line 207
    .line 208
    .line 209
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 210
    .line 211
    new-instance v1, Ldic;

    .line 212
    .line 213
    const/4 v2, 0x5

    .line 214
    invoke-direct {v1, p0, v2}, Ldic;-><init>(Ldit;I)V

    .line 215
    .line 216
    .line 217
    iget-object v0, v0, Ldkd;->i:Labl;

    .line 218
    .line 219
    invoke-virtual {v0, p0, v1}, Labk;->d(Labc;Labm;)V

    .line 220
    .line 221
    .line 222
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 223
    .line 224
    new-instance v1, Ldic;

    .line 225
    .line 226
    const/4 v2, 0x4

    .line 227
    invoke-direct {v1, p0, v2}, Ldic;-><init>(Ldit;I)V

    .line 228
    .line 229
    .line 230
    iget-object v0, v0, Ldkd;->j:Labl;

    .line 231
    .line 232
    invoke-virtual {v0, p0, v1}, Labk;->d(Labc;Labm;)V

    .line 233
    .line 234
    .line 235
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 236
    .line 237
    new-instance v1, Ldid;

    .line 238
    .line 239
    invoke-direct {v1, p0}, Ldid;-><init>(Ldit;)V

    .line 240
    .line 241
    .line 242
    iget-object v0, v0, Ldkd;->e:Labl;

    .line 243
    .line 244
    invoke-virtual {v0, p0, v1}, Labk;->d(Labc;Labm;)V

    .line 245
    .line 246
    .line 247
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 248
    .line 249
    new-instance v1, Ldic;

    .line 250
    .line 251
    const/4 v2, 0x3

    .line 252
    invoke-direct {v1, p0, v2}, Ldic;-><init>(Ldit;I)V

    .line 253
    .line 254
    .line 255
    iget-object v0, v0, Ldkd;->h:Labl;

    .line 256
    .line 257
    invoke-virtual {v0, p0, v1}, Labk;->d(Labc;Labm;)V

    .line 258
    .line 259
    .line 260
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 261
    .line 262
    new-instance v1, Ldic;

    .line 263
    .line 264
    const/4 v2, 0x0

    .line 265
    invoke-direct {v1, p0, v2}, Ldic;-><init>(Ldit;I)V

    .line 266
    .line 267
    .line 268
    iget-object v0, v0, Ldkd;->f:Labl;

    .line 269
    .line 270
    invoke-virtual {v0, p0, v1}, Labk;->d(Labc;Labm;)V

    .line 271
    .line 272
    .line 273
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 274
    .line 275
    new-instance v1, Ldic;

    .line 276
    .line 277
    const/4 v2, 0x1

    .line 278
    invoke-direct {v1, p0, v2}, Ldic;-><init>(Ldit;I)V

    .line 279
    .line 280
    .line 281
    iget-object v0, v0, Ldkd;->g:Labl;

    .line 282
    .line 283
    invoke-virtual {v0, p0, v1}, Labk;->d(Labc;Labm;)V

    .line 284
    .line 285
    .line 286
    iget-object v0, p0, Ldit;->d:Lcji;

    .line 287
    .line 288
    invoke-interface {v0}, Lcji;->O()Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_1

    .line 293
    .line 294
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 295
    .line 296
    new-instance v1, Ldic;

    .line 297
    .line 298
    const/4 v2, 0x2

    .line 299
    invoke-direct {v1, p0, v2}, Ldic;-><init>(Ldit;I)V

    .line 300
    .line 301
    .line 302
    iget-object v0, v0, Ldkd;->q:Labl;

    .line 303
    .line 304
    invoke-virtual {v0, p0, v1}, Labk;->d(Labc;Labm;)V

    .line 305
    .line 306
    .line 307
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 308
    .line 309
    iget-object v1, v0, Ldkd;->b:Lcrk;

    .line 310
    .line 311
    invoke-interface {v1}, Lcrk;->e()Lman;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    new-instance v2, Ldka;

    .line 316
    .line 317
    invoke-direct {v2, v0}, Ldka;-><init>(Ldkd;)V

    .line 318
    .line 319
    .line 320
    iget-object v0, v0, Ldkd;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 321
    .line 322
    invoke-static {v1, v2, v0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 323
    .line 324
    .line 325
    :cond_1
    iget-object v0, p0, Ldit;->d:Lcji;

    .line 326
    .line 327
    new-instance v1, Ldkg;

    .line 328
    .line 329
    iget-object v2, p0, Ldit;->k:Ldkf;

    .line 330
    .line 331
    iget-object v3, p0, Ldit;->e:Ldkd;

    .line 332
    .line 333
    iget-object v4, p0, Ldit;->A:Lnzn;

    .line 334
    .line 335
    invoke-direct {v1, v0, v2, v3, v4}, Ldkg;-><init>(Lcji;Ldkf;Ldkd;Lnzn;)V

    .line 336
    .line 337
    .line 338
    iput-object v1, p0, Ldit;->J:Ldkg;

    .line 339
    .line 340
    iget-object v0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 341
    .line 342
    invoke-static {v0, v1}, Lwt;->g(Landroid/view/View;Lvu;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {p0}, Ldit;->I()V

    .line 346
    .line 347
    .line 348
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 349
    .line 350
    iget-object v1, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 351
    .line 352
    invoke-virtual {p0}, Ldit;->q()I

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    iget-object v3, p0, Ldit;->y:Ldiv;

    .line 357
    .line 358
    invoke-interface {v0, v1, v2, p0, v3}, Ldki;->G(Landroid/view/ViewGroup;ILdkh;Ldiv;)V

    .line 359
    .line 360
    .line 361
    iget-object v0, p0, Ldit;->q:Ldkp;

    .line 362
    .line 363
    invoke-virtual {p0, v0}, Ldit;->Q(Ldkp;)V

    .line 364
    .line 365
    .line 366
    return-void
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method

.method public final M(I)V
    .locals 5

    .line 1
    sget-object v0, Ldit;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onNextDisplayRefresh"

    .line 10
    .line 11
    const/16 v2, 0x46a

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 14
    .line 15
    const-string v4, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "onRefresh(): Updating next display id to %d"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ldit;->j:Ldin;

    .line 29
    .line 30
    new-instance v1, Ldim;

    .line 31
    .line 32
    invoke-direct {v1, v0}, Ldim;-><init>(Ldin;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ldim;->b(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ldim;->a()Ldin;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Ldit;->j:Ldin;

    .line 43
    .line 44
    return-void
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

.method protected N(Ldkb;)V
    .locals 7

    .line 1
    const-string v0, "onSizeChanged"

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 4
    .line 5
    const-string v2, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p0, Ldit;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llpe;

    .line 16
    .line 17
    const/16 p1, 0x2b5

    .line 18
    .line 19
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    const-string p1, "onSizeChanged(): Unexpected null size"

    .line 26
    .line 27
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    sget-object v3, Ldkb;->a:Ldkb;

    .line 32
    .line 33
    invoke-static {p1, v3}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    iget-object v4, p0, Ldit;->d:Lcji;

    .line 38
    .line 39
    invoke-interface {v4}, Lcji;->M()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    if-nez v3, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object p0, Ldit;->a:Llph;

    .line 49
    .line 50
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Llpe;

    .line 55
    .line 56
    const/16 p1, 0x2bd

    .line 57
    .line 58
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Llpe;

    .line 63
    .line 64
    const-string p1, "onSizeChanged(): skip on init size"

    .line 65
    .line 66
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_2
    if-eqz v3, :cond_3

    .line 71
    .line 72
    iget-object p1, p0, Ldit;->A:Lnzn;

    .line 73
    .line 74
    invoke-virtual {p1}, Lnzn;->O()Ldkb;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    :cond_3
    :goto_0
    sget-object v3, Ldit;->a:Llph;

    .line 79
    .line 80
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, Llpe;

    .line 85
    .line 86
    const/16 v5, 0x2c6

    .line 87
    .line 88
    invoke-interface {v4, v1, v0, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Llpe;

    .line 93
    .line 94
    const-string v5, "onSizeChanged(): set size to %d"

    .line 95
    .line 96
    iget v6, p1, Ldkb;->b:I

    .line 97
    .line 98
    invoke-interface {v4, v5, v6}, Llpe;->t(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, p1}, Ldit;->p(Ldkb;)I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    iget-object v5, p0, Ldit;->z:Ljzm;

    .line 106
    .line 107
    invoke-virtual {v5}, Ljzm;->j()I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-ge v5, v4, :cond_5

    .line 112
    .line 113
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    check-cast v3, Llpe;

    .line 118
    .line 119
    const/16 v4, 0x2cb

    .line 120
    .line 121
    invoke-interface {v3, v1, v0, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Llpe;

    .line 126
    .line 127
    iget v1, p1, Ldkb;->b:I

    .line 128
    .line 129
    const-string v2, "onSizeChanged(): exceed max height, size to %d"

    .line 130
    .line 131
    invoke-interface {v0, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Ldit;->A:Lnzn;

    .line 135
    .line 136
    invoke-virtual {v0, p1}, Lnzn;->Q(Ldkb;)Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_4

    .line 141
    .line 142
    iget-object p1, p0, Ldit;->e:Ldkd;

    .line 143
    .line 144
    iget-object p0, p0, Ldit;->A:Lnzn;

    .line 145
    .line 146
    invoke-virtual {p0}, Lnzn;->O()Ldkb;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-virtual {p1, p0}, Ldkd;->d(Ldkb;)V

    .line 151
    .line 152
    .line 153
    :cond_4
    return-void

    .line 154
    :cond_5
    iget-object v0, p0, Ldit;->J:Ldkg;

    .line 155
    .line 156
    iput-object p1, v0, Ldkg;->a:Ldkb;

    .line 157
    .line 158
    invoke-virtual {p0, v4}, Ldit;->F(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v4}, Ldit;->S(I)V

    .line 162
    .line 163
    .line 164
    return-void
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

.method public final O()V
    .locals 3

    .line 1
    iget-object v0, p0, Ldit;->v:Lj$/util/Optional;

    .line 2
    .line 3
    new-instance v1, Ldie;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, v2}, Ldie;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Ldit;->v:Lj$/util/Optional;

    .line 17
    .line 18
    return-void
.end method

.method protected final P()V
    .locals 12

    .line 1
    new-instance v0, Ldjx;

    .line 2
    .line 3
    iget-object v1, p0, Ldit;->H:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Ldit;->p:Landroid/view/ViewGroup;

    .line 6
    .line 7
    iget-object v3, p0, Ldit;->z:Ljzm;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Ldjx;-><init>(Landroid/content/Context;Landroid/view/View;Ljzm;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Ldit;->H:Landroid/content/Context;

    .line 13
    .line 14
    const v2, 0x7f0400b9

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2}, Lws;->m(Landroid/content/Context;I)F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const v3, 0x7f0400b8

    .line 22
    .line 23
    .line 24
    invoke-static {v1, v3}, Lws;->m(Landroid/content/Context;I)F

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    new-instance v3, Ldig;

    .line 29
    .line 30
    invoke-direct {v3, p0, v0, v2, v1}, Ldig;-><init>(Ldit;Ldjx;FF)V

    .line 31
    .line 32
    .line 33
    iput-object v3, p0, Ldit;->K:Ldig;

    .line 34
    .line 35
    new-instance v0, Ldkp;

    .line 36
    .line 37
    iget-object v5, p0, Ldit;->H:Landroid/content/Context;

    .line 38
    .line 39
    iget-object v6, p0, Ldit;->K:Ldig;

    .line 40
    .line 41
    iget-object v7, p0, Ldit;->k:Ldkf;

    .line 42
    .line 43
    iget-object v8, p0, Ldit;->D:Ldkk;

    .line 44
    .line 45
    iget-object v9, p0, Ldit;->C:Lmar;

    .line 46
    .line 47
    iget-object v10, p0, Ldit;->d:Lcji;

    .line 48
    .line 49
    iget-object v11, p0, Ldit;->h:Lcnt;

    .line 50
    .line 51
    move-object v4, v0

    .line 52
    invoke-direct/range {v4 .. v11}, Ldkp;-><init>(Landroid/content/Context;Ldig;Ldkf;Ldkk;Lmar;Lcji;Lcnt;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v0}, Ldit;->Q(Ldkp;)V

    .line 56
    .line 57
    .line 58
    return-void
    .line 59
.end method

.method public Q(Ldkp;)V
    .locals 2

    .line 1
    iput-object p1, p0, Ldit;->q:Ldkp;

    .line 2
    .line 3
    iget-object v0, p0, Ldit;->p:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Ldit;->g:Ldki;

    .line 9
    .line 10
    invoke-interface {p1}, Ldki;->B()Ljava/lang/Iterable;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/view/View;

    .line 29
    .line 30
    iget-object v1, p0, Ldit;->q:Ldkp;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void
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
.end method

.method public final R()V
    .locals 1

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ldki;->s(Ldkh;)V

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
.end method

.method public final S(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    iget-object v1, p0, Ldit;->H:Landroid/content/Context;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ldki;->d(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-interface {v0, v1}, Ldki;->c(Landroid/content/Context;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    add-int/2addr v2, v0

    .line 14
    sget-object v0, Ldit;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "updateLastCaptionBoxHeight"

    .line 21
    .line 22
    const/16 v3, 0x359

    .line 23
    .line 24
    const-string v4, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 25
    .line 26
    const-string v5, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 27
    .line 28
    invoke-interface {v0, v4, v1, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Llpe;

    .line 33
    .line 34
    sub-int v1, p1, v2

    .line 35
    .line 36
    const-string v2, "updateLastCaptionBoxHeight(): heightPixels:%d, final height is %d"

    .line 37
    .line 38
    invoke-interface {v0, v2, p1, v1}, Llpe;->x(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Ldmc;->am()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    iget-object p0, p0, Ldit;->e:Ldkd;

    .line 48
    .line 49
    iget-object p1, p0, Ldkd;->r:Lcpf;

    .line 50
    .line 51
    iget-object p1, p1, Lcpf;->a:Ljava/util/HashMap;

    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "boxHeightLandscape"

    .line 58
    .line 59
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Ldkd;->p:Labl;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Labl;->h(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_0
    iget-object p0, p0, Ldit;->e:Ldkd;

    .line 69
    .line 70
    iget-object p1, p0, Ldkd;->r:Lcpf;

    .line 71
    .line 72
    iget-object p1, p1, Lcpf;->a:Ljava/util/HashMap;

    .line 73
    .line 74
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const-string v1, "boxHeightPortrait"

    .line 79
    .line 80
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, Ldkd;->o:Labl;

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Labl;->h(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-void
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

.method public final T()V
    .locals 8

    .line 1
    iget-object v0, p0, Ldit;->d:Lcji;

    .line 2
    .line 3
    invoke-interface {v0}, Lcji;->O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "updateTooltipControl"

    .line 8
    .line 9
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 10
    .line 11
    const-string v3, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Ldit;->i:Lcpc;

    .line 16
    .line 17
    invoke-interface {v0}, Lcpc;->C()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Ldit;->I:Lj$/util/Optional;

    .line 24
    .line 25
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Ldit;->I:Lj$/util/Optional;

    .line 32
    .line 33
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    sget-object v0, Ldit;->a:Llph;

    .line 47
    .line 48
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Llpe;

    .line 53
    .line 54
    const/16 v4, 0x32e

    .line 55
    .line 56
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Llpe;

    .line 61
    .line 62
    const-string v1, "call createEcEffectsTooltipControl"

    .line 63
    .line 64
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget-object v4, p0, Ldit;->H:Landroid/content/Context;

    .line 68
    .line 69
    iget-object v5, p0, Ldit;->g:Ldki;

    .line 70
    .line 71
    new-instance v0, Ldik;

    .line 72
    .line 73
    iget-object v6, p0, Ldit;->I:Lj$/util/Optional;

    .line 74
    .line 75
    sget-object v7, Ldir;->c:Ldir;

    .line 76
    .line 77
    move-object v2, v0

    .line 78
    move-object v3, p0

    .line 79
    invoke-direct/range {v2 .. v7}, Ldik;-><init>(Ldit;Landroid/content/Context;Ldki;Lj$/util/Optional;Ldir;)V

    .line 80
    .line 81
    .line 82
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v0, p0, Ldit;->v:Lj$/util/Optional;

    .line 87
    .line 88
    return-void

    .line 89
    :cond_1
    :goto_0
    iget-object v0, p0, Ldit;->d:Lcji;

    .line 90
    .line 91
    invoke-interface {v0}, Lcji;->M()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_3

    .line 96
    .line 97
    iget-object v0, p0, Ldit;->i:Lcpc;

    .line 98
    .line 99
    invoke-interface {v0}, Lcpc;->B()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    iget-object v0, p0, Ldit;->F:Lj$/util/Optional;

    .line 106
    .line 107
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_2

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    sget-object v0, Ldit;->a:Llph;

    .line 115
    .line 116
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Llpe;

    .line 121
    .line 122
    const/16 v4, 0x333

    .line 123
    .line 124
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Llpe;

    .line 129
    .line 130
    const-string v1, "call createDragbarTooltipControl"

    .line 131
    .line 132
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    iget-object v4, p0, Ldit;->H:Landroid/content/Context;

    .line 136
    .line 137
    iget-object v5, p0, Ldit;->g:Ldki;

    .line 138
    .line 139
    new-instance v0, Ldii;

    .line 140
    .line 141
    iget-object v6, p0, Ldit;->F:Lj$/util/Optional;

    .line 142
    .line 143
    sget-object v7, Ldir;->a:Ldir;

    .line 144
    .line 145
    move-object v2, v0

    .line 146
    move-object v3, p0

    .line 147
    invoke-direct/range {v2 .. v7}, Ldii;-><init>(Ldit;Landroid/content/Context;Ldki;Lj$/util/Optional;Ldir;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iput-object v0, p0, Ldit;->v:Lj$/util/Optional;

    .line 155
    .line 156
    return-void

    .line 157
    :cond_3
    :goto_1
    iget-object v0, p0, Ldit;->d:Lcji;

    .line 158
    .line 159
    invoke-interface {v0}, Lcji;->V()Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_4

    .line 164
    .line 165
    iget-object v0, p0, Ldit;->i:Lcpc;

    .line 166
    .line 167
    invoke-interface {v0}, Lcpc;->E()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_4

    .line 172
    .line 173
    iget-object v0, p0, Ldit;->G:Lj$/util/Optional;

    .line 174
    .line 175
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_4

    .line 180
    .line 181
    iget-object v0, p0, Ldit;->G:Lj$/util/Optional;

    .line 182
    .line 183
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Landroid/view/View;

    .line 188
    .line 189
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_4

    .line 194
    .line 195
    sget-object v0, Ldit;->a:Llph;

    .line 196
    .line 197
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Llpe;

    .line 202
    .line 203
    const/16 v4, 0x339

    .line 204
    .line 205
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Llpe;

    .line 210
    .line 211
    const-string v1, "call createLiveTranscribeTooltipControl"

    .line 212
    .line 213
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    iget-object v4, p0, Ldit;->H:Landroid/content/Context;

    .line 217
    .line 218
    iget-object v5, p0, Ldit;->g:Ldki;

    .line 219
    .line 220
    new-instance v0, Ldij;

    .line 221
    .line 222
    iget-object v6, p0, Ldit;->G:Lj$/util/Optional;

    .line 223
    .line 224
    sget-object v7, Ldir;->b:Ldir;

    .line 225
    .line 226
    move-object v2, v0

    .line 227
    move-object v3, p0

    .line 228
    invoke-direct/range {v2 .. v7}, Ldij;-><init>(Ldit;Landroid/content/Context;Ldki;Lj$/util/Optional;Ldir;)V

    .line 229
    .line 230
    .line 231
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    iput-object v0, p0, Ldit;->v:Lj$/util/Optional;

    .line 236
    .line 237
    return-void

    .line 238
    :cond_4
    sget-object v0, Ldit;->a:Llph;

    .line 239
    .line 240
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    check-cast v0, Llpe;

    .line 245
    .line 246
    const/16 v4, 0x33c

    .line 247
    .line 248
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    check-cast v0, Llpe;

    .line 253
    .line 254
    const-string v1, "no tooltip is needed"

    .line 255
    .line 256
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    iput-object v0, p0, Ldit;->v:Lj$/util/Optional;

    .line 264
    .line 265
    return-void
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method

.method public final U()V
    .locals 6

    .line 1
    iget-object v0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->isAttachedToWindow()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "updateWidth"

    .line 8
    .line 9
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 10
    .line 11
    const-string v3, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object p0, Ldit;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const/16 v0, 0x3fd

    .line 24
    .line 25
    invoke-interface {p0, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llpe;

    .line 30
    .line 31
    const-string v0, "Cannot update width, not attached to window"

    .line 32
    .line 33
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget-object v0, p0, Ldit;->z:Ljzm;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljzm;->h()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    sget-object v4, Ldit;->a:Llph;

    .line 44
    .line 45
    invoke-virtual {v4}, Llns;->f()Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Llpe;

    .line 50
    .line 51
    const/16 v5, 0x402

    .line 52
    .line 53
    invoke-interface {v4, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Llpe;

    .line 58
    .line 59
    const-string v2, "Updating width to %dpx"

    .line 60
    .line 61
    invoke-interface {v1, v2, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 65
    .line 66
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Landroid/view/WindowManager$LayoutParams;

    .line 71
    .line 72
    iput v0, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 73
    .line 74
    iget-object v0, p0, Ldit;->l:Landroid/view/WindowManager;

    .line 75
    .line 76
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 77
    .line 78
    invoke-interface {v0, p0, v1}, Landroid/view/WindowManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    .line 80
    .line 81
    return-void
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

.method protected abstract V()Z
.end method

.method public W(I)V
    .locals 5

    .line 1
    sget-object v0, Ldit;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onDestroy"

    .line 10
    .line 11
    const/16 v2, 0x460

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 14
    .line 15
    const-string v4, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "onDestroy(): Removing view"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 29
    .line 30
    invoke-virtual {v0}, Ldkd;->a()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 34
    .line 35
    iget-object v0, v0, Ldkd;->g:Labl;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v0, v1}, Labl;->h(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Ldit;->f:Ldkr;

    .line 42
    .line 43
    invoke-interface {v0, p0}, Ldkr;->c(Ldkq;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Ldit;->m:Ldmg;

    .line 47
    .line 48
    iget-object v1, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ldmg;->a(Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, Ldit;->g:Ldki;

    .line 54
    .line 55
    invoke-interface {p0, p1}, Ldki;->z(I)V

    .line 56
    .line 57
    .line 58
    return-void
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

.method protected abstract X()V
.end method

.method protected Y()V
    .locals 0

    .line 1
    return-void
    .line 2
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

.method protected p(Ldkb;)I
    .locals 2

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    iget-object v1, p0, Ldit;->H:Landroid/content/Context;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ldki;->d(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Ldit;->z:Ljzm;

    .line 10
    .line 11
    invoke-virtual {p0}, Ldit;->Y()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljzm;->l(Ldkb;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    add-int/2addr v0, p1

    .line 19
    iget-object p1, p0, Ldit;->g:Ldki;

    .line 20
    .line 21
    iget-object p0, p0, Ldit;->H:Landroid/content/Context;

    .line 22
    .line 23
    invoke-interface {p1, p0}, Ldki;->c(Landroid/content/Context;)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    add-int/2addr v0, p0

    .line 28
    return v0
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
.end method

.method protected abstract q()I
.end method

.method public r()I
    .locals 6

    .line 1
    invoke-virtual {p0}, Ldmc;->am()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 8
    .line 9
    iget-object v0, v0, Ldkd;->p:Labl;

    .line 10
    .line 11
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Integer;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 19
    .line 20
    iget-object v0, v0, Ldkd;->o:Labl;

    .line 21
    .line 22
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/Integer;

    .line 27
    .line 28
    :goto_0
    const-string v1, "getDefaultCaptionsBoxHeightForCurrentState"

    .line 29
    .line 30
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 31
    .line 32
    const-string v3, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    sget-object v0, Ldit;->a:Llph;

    .line 37
    .line 38
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Llpe;

    .line 43
    .line 44
    const/16 v4, 0x371

    .line 45
    .line 46
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Llpe;

    .line 51
    .line 52
    const-string v1, "getDefaultCaptionsBoxHeightForCurrentState(): Size is null, using normal"

    .line 53
    .line 54
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Ldit;->A:Lnzn;

    .line 58
    .line 59
    invoke-virtual {v0}, Lnzn;->O()Ldkb;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0, v0}, Ldit;->p(Ldkb;)I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    return p0

    .line 68
    :cond_1
    sget-object v4, Ldit;->a:Llph;

    .line 69
    .line 70
    invoke-virtual {v4}, Llpf;->l()Lloq;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const/16 v5, 0x376

    .line 75
    .line 76
    invoke-interface {v4, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Llpe;

    .line 81
    .line 82
    const-string v2, "getDefaultCaptionsBoxHeightForCurrentState(): heightPixels:%d"

    .line 83
    .line 84
    invoke-interface {v1, v2, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, Ldit;->g:Ldki;

    .line 88
    .line 89
    iget-object v2, p0, Ldit;->H:Landroid/content/Context;

    .line 90
    .line 91
    invoke-interface {v1, v2}, Ldki;->d(Landroid/content/Context;)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    add-int/2addr v1, v0

    .line 100
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 101
    .line 102
    iget-object p0, p0, Ldit;->H:Landroid/content/Context;

    .line 103
    .line 104
    invoke-interface {v0, p0}, Ldki;->c(Landroid/content/Context;)I

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    add-int/2addr v1, p0

    .line 109
    return v1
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

.method protected abstract s()I
.end method

.method public final t()I
    .locals 3

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    iget-object v1, p0, Ldit;->H:Landroid/content/Context;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ldki;->d(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Ldit;->z:Ljzm;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {p0, v2}, Ldit;->z(Z)Ldkb;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Ldit;->Y()V

    .line 16
    .line 17
    .line 18
    iget-object v2, v1, Ljzm;->b:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v1, v1, Ljzm;->g:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Lftc;

    .line 23
    .line 24
    iget-object v2, v2, Lftc;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Lnzn;

    .line 27
    .line 28
    invoke-virtual {v2}, Lnzn;->O()Ldkb;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v1, Landroid/widget/TextView;

    .line 33
    .line 34
    invoke-static {v2, v1}, Lftc;->I(Ldkb;Landroid/widget/TextView;)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    add-int/2addr v0, v1

    .line 39
    iget-object v1, p0, Ldit;->g:Ldki;

    .line 40
    .line 41
    iget-object p0, p0, Ldit;->H:Landroid/content/Context;

    .line 42
    .line 43
    invoke-interface {v1, p0}, Ldki;->c(Landroid/content/Context;)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    add-int/2addr v0, p0

    .line 48
    return v0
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

.method protected abstract u()I
.end method

.method protected abstract v()Landroid/view/ViewGroup;
.end method

.method protected abstract w()Landroid/view/ViewGroup;
.end method

.method protected abstract x()Landroid/widget/TextView;
.end method

.method protected abstract y()Ldjy;
.end method

.method protected final z(Z)Ldkb;
    .locals 6

    .line 1
    iget-object v0, p0, Ldit;->p:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Ldit;->g:Ldki;

    .line 8
    .line 9
    iget-object v2, p0, Ldit;->H:Landroid/content/Context;

    .line 10
    .line 11
    invoke-interface {v1, v2}, Ldki;->d(Landroid/content/Context;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    iget-object v1, p0, Ldit;->g:Ldki;

    .line 17
    .line 18
    iget-object v2, p0, Ldit;->H:Landroid/content/Context;

    .line 19
    .line 20
    invoke-interface {v1, v2}, Ldki;->c(Landroid/content/Context;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    sub-int/2addr v0, v1

    .line 25
    iget-object v1, p0, Ldit;->o:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-static {v1}, Lftc;->G(Landroid/widget/TextView;)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    int-to-double v2, v2

    .line 32
    invoke-static {v1}, Lftc;->H(Landroid/widget/TextView;)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    int-to-double v4, v1

    .line 37
    int-to-double v0, v0

    .line 38
    sub-double/2addr v0, v2

    .line 39
    div-double/2addr v0, v4

    .line 40
    sget-object v2, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 41
    .line 42
    invoke-static {v0, v1, v2}, Llxl;->a(DLjava/math/RoundingMode;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object p0, p0, Ldit;->L:Lftc;

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    iget-object p0, p0, Lftc;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p0, Lnzn;

    .line 53
    .line 54
    iget-object p1, p0, Lnzn;->a:Ljava/lang/Object;

    .line 55
    .line 56
    iget-object v1, p0, Lnzn;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v1, Llgq;

    .line 59
    .line 60
    invoke-virtual {v1}, Llgq;->size()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 65
    .line 66
    if-ltz v1, :cond_2

    .line 67
    .line 68
    iget-object v2, p0, Lnzn;->b:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v2, Llgq;

    .line 71
    .line 72
    invoke-virtual {v2, v1}, Llgq;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Ldkb;

    .line 77
    .line 78
    iget v2, v2, Ldkb;->b:I

    .line 79
    .line 80
    if-gt v2, v0, :cond_0

    .line 81
    .line 82
    iget-object p0, p0, Lnzn;->b:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p0, Llgq;

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Llgq;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    move-object p1, p0

    .line 91
    check-cast p1, Ldkb;

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    new-instance p1, Ldkb;

    .line 95
    .line 96
    iget-object v1, p0, Lftc;->a:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v1, Lnzn;

    .line 99
    .line 100
    iget-object v1, v1, Lnzn;->a:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v1, Ldkb;

    .line 103
    .line 104
    iget v1, v1, Ldkb;->b:I

    .line 105
    .line 106
    new-instance v2, Ldkb;

    .line 107
    .line 108
    invoke-direct {v2, v1}, Ldkb;-><init>(I)V

    .line 109
    .line 110
    .line 111
    iget v1, v2, Ldkb;->b:I

    .line 112
    .line 113
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iget-object p0, p0, Lftc;->a:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p0, Lnzn;

    .line 120
    .line 121
    invoke-virtual {p0}, Lnzn;->O()Ldkb;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    iget p0, p0, Ldkb;->b:I

    .line 126
    .line 127
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    invoke-direct {p1, p0}, Ldkb;-><init>(I)V

    .line 132
    .line 133
    .line 134
    :cond_2
    :goto_0
    check-cast p1, Ldkb;

    .line 135
    .line 136
    return-object p1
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
