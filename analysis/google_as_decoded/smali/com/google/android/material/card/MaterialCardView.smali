.class public Lcom/google/android/material/card/MaterialCardView;
.super Landroidx/cardview/widget/CardView;
.source "PG"

# interfaces
.implements Landroid/widget/Checkable;
.implements Lkoa;


# static fields
.field private static final h:[I

.field private static final i:[I


# instance fields
.field public g:Z

.field private final j:Lkji;

.field private k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const v0, 0x101009f

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/google/android/material/card/MaterialCardView;->h:[I

    .line 9
    .line 10
    const v0, 0x10100a0

    .line 11
    .line 12
    .line 13
    filled-new-array {v0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/google/android/material/card/MaterialCardView;->i:[I

    .line 18
    .line 19
    return-void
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
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/card/MaterialCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x7f0403db

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/card/MaterialCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    const v0, 0x7f14096a

    .line 3
    invoke-static {p1, p2, p3, v0}, Lkpc;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroidx/cardview/widget/CardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/google/android/material/card/MaterialCardView;->k:Z

    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->getContext()Landroid/content/Context;

    move-result-object v2

    .line 5
    sget-object v3, Lkjj;->b:[I

    .line 6
    invoke-static {v2, p2, v3, p3, v0}, Lkla;->b(Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    .line 7
    new-instance v2, Lkji;

    invoke-direct {v2, p0, p2, p3}, Lkji;-><init>(Lcom/google/android/material/card/MaterialCardView;Landroid/util/AttributeSet;I)V

    iput-object v2, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    iget-object p2, p0, Landroidx/cardview/widget/CardView;->e:Lyx;

    iget-object p2, p2, Lyx;->a:Ljava/lang/Object;

    check-cast p2, Lpl;

    iget-object p2, p2, Lpl;->e:Landroid/content/res/ColorStateList;

    .line 8
    invoke-virtual {v2, p2}, Lkji;->f(Landroid/content/res/ColorStateList;)V

    iget-object p2, p0, Landroidx/cardview/widget/CardView;->c:Landroid/graphics/Rect;

    .line 9
    iget p2, p2, Landroid/graphics/Rect;->left:I

    iget-object p3, p0, Landroidx/cardview/widget/CardView;->c:Landroid/graphics/Rect;

    .line 10
    iget p3, p3, Landroid/graphics/Rect;->top:I

    iget-object v3, p0, Landroidx/cardview/widget/CardView;->c:Landroid/graphics/Rect;

    .line 11
    iget v3, v3, Landroid/graphics/Rect;->right:I

    iget-object p0, p0, Landroidx/cardview/widget/CardView;->c:Landroid/graphics/Rect;

    .line 12
    iget p0, p0, Landroid/graphics/Rect;->bottom:I

    iget-object v4, v2, Lkji;->c:Landroid/graphics/Rect;

    .line 13
    invoke-virtual {v4, p2, p3, v3, p0}, Landroid/graphics/Rect;->set(IIII)V

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    iget-boolean p0, p0, Landroidx/cardview/widget/CardView;->b:Z

    const/4 p2, 0x0

    if-eqz p0, :cond_0

    .line 14
    invoke-virtual {v2}, Lkji;->j()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v2}, Lkji;->m()Z

    move-result p0

    if-nez p0, :cond_1

    move p0, p2

    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    invoke-virtual {v2}, Lkji;->a()F

    move-result p0

    :goto_1
    iget-object p3, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    iget-boolean v3, p3, Landroidx/cardview/widget/CardView;->b:Z

    if-eqz v3, :cond_2

    iget-boolean v3, p3, Landroidx/cardview/widget/CardView;->a:Z

    if-eqz v3, :cond_2

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    sget-wide v5, Lkji;->a:D

    sub-double/2addr v3, v5

    iget-object p2, p3, Landroidx/cardview/widget/CardView;->e:Lyx;

    .line 17
    invoke-static {p2}, La;->ac(Lyx;)F

    move-result p2

    float-to-double p2, p2

    mul-double/2addr v3, p2

    double-to-float p2, v3

    :cond_2
    sub-float/2addr p0, p2

    iget-object p2, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    iget-object p3, v2, Lkji;->c:Landroid/graphics/Rect;

    .line 18
    iget p3, p3, Landroid/graphics/Rect;->left:I

    float-to-int p0, p0

    add-int/2addr p3, p0

    iget-object v3, v2, Lkji;->c:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->top:I

    add-int/2addr v3, p0

    iget-object v4, v2, Lkji;->c:Landroid/graphics/Rect;

    iget v4, v4, Landroid/graphics/Rect;->right:I

    add-int/2addr v4, p0

    iget-object v5, v2, Lkji;->c:Landroid/graphics/Rect;

    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    add-int/2addr v5, p0

    iget-object p0, p2, Landroidx/cardview/widget/CardView;->c:Landroid/graphics/Rect;

    .line 19
    invoke-virtual {p0, p3, v3, v4, v5}, Landroid/graphics/Rect;->set(IIII)V

    iget-object p0, p2, Landroidx/cardview/widget/CardView;->e:Lyx;

    .line 20
    invoke-static {p0}, La;->ad(Lyx;)V

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->getContext()Landroid/content/Context;

    move-result-object p0

    const/16 p2, 0xb

    .line 22
    invoke-static {p0, v0, p2}, Lknj;->l(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p0

    iput-object p0, v2, Lkji;->n:Landroid/content/res/ColorStateList;

    iget-object p0, v2, Lkji;->n:Landroid/content/res/ColorStateList;

    if-nez p0, :cond_3

    const/4 p0, -0x1

    .line 23
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    iput-object p0, v2, Lkji;->n:Landroid/content/res/ColorStateList;

    :cond_3
    const/16 p0, 0xc

    .line 24
    invoke-virtual {v0, p0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p0

    iput p0, v2, Lkji;->i:I

    .line 25
    invoke-virtual {v0, p1, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p0

    iput-boolean p0, v2, Lkji;->r:Z

    iget-object p2, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    .line 26
    invoke-virtual {p2, p0}, Lcom/google/android/material/card/MaterialCardView;->setLongClickable(Z)V

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    .line 27
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->getContext()Landroid/content/Context;

    move-result-object p0

    const/4 p2, 0x6

    .line 28
    invoke-static {p0, v0, p2}, Lknj;->l(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p0

    iput-object p0, v2, Lkji;->m:Landroid/content/res/ColorStateList;

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    .line 29
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->getContext()Landroid/content/Context;

    move-result-object p0

    const/4 p2, 0x2

    .line 30
    invoke-static {p0, v0, p2}, Lknj;->m(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    if-eqz p0, :cond_4

    .line 31
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    iput-object p0, v2, Lkji;->k:Landroid/graphics/drawable/Drawable;

    iget-object p0, v2, Lkji;->k:Landroid/graphics/drawable/Drawable;

    iget-object p2, v2, Lkji;->m:Landroid/content/res/ColorStateList;

    .line 32
    invoke-virtual {p0, p2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    iget-boolean p0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 33
    invoke-virtual {v2, p0, p1}, Lkji;->g(ZZ)V

    goto :goto_2

    :cond_4
    const/4 p0, 0x0

    .line 34
    iput-object p0, v2, Lkji;->k:Landroid/graphics/drawable/Drawable;

    .line 35
    :goto_2
    iget-object p0, v2, Lkji;->p:Landroid/graphics/drawable/LayerDrawable;

    if-eqz p0, :cond_5

    const p2, 0x7f0a0203

    iget-object p3, v2, Lkji;->k:Landroid/graphics/drawable/Drawable;

    .line 36
    invoke-virtual {p0, p2, p3}, Landroid/graphics/drawable/LayerDrawable;->setDrawableByLayerId(ILandroid/graphics/drawable/Drawable;)Z

    :cond_5
    const/4 p0, 0x5

    .line 37
    invoke-virtual {v0, p0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p0

    iput p0, v2, Lkji;->g:I

    const/4 p0, 0x4

    .line 38
    invoke-virtual {v0, p0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p0

    iput p0, v2, Lkji;->f:I

    const/4 p0, 0x3

    const p2, 0x800035

    .line 39
    invoke-virtual {v0, p0, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p0

    iput p0, v2, Lkji;->h:I

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    .line 40
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->getContext()Landroid/content/Context;

    move-result-object p0

    const/4 p2, 0x7

    .line 41
    invoke-static {p0, v0, p2}, Lknj;->l(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p0

    iput-object p0, v2, Lkji;->l:Landroid/content/res/ColorStateList;

    iget-object p0, v2, Lkji;->l:Landroid/content/res/ColorStateList;

    if-nez p0, :cond_6

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    const p2, 0x7f040127

    .line 42
    invoke-static {p0, p2}, Lkjt;->g(Landroid/view/View;I)I

    move-result p0

    .line 43
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    iput-object p0, v2, Lkji;->l:Landroid/content/res/ColorStateList;

    :cond_6
    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    .line 44
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->getContext()Landroid/content/Context;

    move-result-object p0

    .line 45
    invoke-static {p0, v0, v1}, Lknj;->l(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p0

    iget-object p2, v2, Lkji;->e:Lknm;

    if-nez p0, :cond_7

    .line 46
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    .line 47
    :cond_7
    invoke-virtual {p2, p0}, Lknm;->m(Landroid/content/res/ColorStateList;)V

    iget-object p0, v2, Lkji;->o:Landroid/graphics/drawable/Drawable;

    if-eqz p0, :cond_8

    iget-object p1, v2, Lkji;->l:Landroid/content/res/ColorStateList;

    check-cast p0, Landroid/graphics/drawable/RippleDrawable;

    .line 48
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/RippleDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    :cond_8
    iget-object p0, v2, Lkji;->d:Lknm;

    iget-object p1, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    iget-object p1, p1, Landroidx/cardview/widget/CardView;->e:Lyx;

    iget-object p1, p1, Lyx;->b:Ljava/lang/Object;

    check-cast p1, Landroid/view/View;

    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getElevation()F

    move-result p1

    .line 50
    invoke-virtual {p0, p1}, Lknm;->l(F)V

    iget-object p0, v2, Lkji;->e:Lknm;

    iget p1, v2, Lkji;->i:I

    int-to-float p1, p1

    iget-object p2, v2, Lkji;->n:Landroid/content/res/ColorStateList;

    .line 51
    invoke-virtual {p0, p1, p2}, Lknm;->o(FLandroid/content/res/ColorStateList;)V

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    iget-object p1, v2, Lkji;->d:Lknm;

    .line 52
    invoke-virtual {v2, p1}, Lkji;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 53
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 54
    invoke-virtual {v2}, Lkji;->n()Z

    move-result p0

    if-eqz p0, :cond_9

    invoke-virtual {v2}, Lkji;->d()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    goto :goto_3

    .line 55
    :cond_9
    iget-object p0, v2, Lkji;->e:Lknm;

    .line 56
    :goto_3
    iput-object p0, v2, Lkji;->j:Landroid/graphics/drawable/Drawable;

    iget-object p0, v2, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    iget-object p1, v2, Lkji;->j:Landroid/graphics/drawable/Drawable;

    .line 57
    invoke-virtual {v2, p1}, Lkji;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/card/MaterialCardView;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 58
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public final c(Lknr;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 7
    .line 8
    iget-object v1, v1, Lkji;->d:Lknm;

    .line 9
    .line 10
    invoke-virtual {v1}, Lknm;->getBounds()Landroid/graphics/Rect;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lknr;->g(Landroid/graphics/RectF;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0}, Lcom/google/android/material/card/MaterialCardView;->setClipToOutline(Z)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lkji;->h(Lknr;)V

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final d(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lkji;->f(Landroid/content/res/ColorStateList;)V

    .line 8
    .line 9
    .line 10
    return-void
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

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-boolean p0, p0, Lkji;->r:Z

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final isChecked()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 2
    .line 3
    return p0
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

.method protected final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/cardview/widget/CardView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 5
    .line 6
    invoke-virtual {v0}, Lkji;->i()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 10
    .line 11
    iget-object v0, v0, Lkji;->d:Lknm;

    .line 12
    .line 13
    invoke-static {p0, v0}, Lknj;->g(Landroid/view/View;Lknm;)V

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method

.method protected final onCreateDrawableState(I)[I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->e()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/google/android/material/card/MaterialCardView;->h:[I

    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/google/android/material/card/MaterialCardView;->mergeDrawableStates([I[I)[I

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-boolean p0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    sget-object p0, Lcom/google/android/material/card/MaterialCardView;->i:[I

    .line 23
    .line 24
    invoke-static {p1, p0}, Lcom/google/android/material/card/MaterialCardView;->mergeDrawableStates([I[I)[I

    .line 25
    .line 26
    .line 27
    :cond_1
    return-object p1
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
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.cardview.widget.CardView"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityEvent;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityEvent;->setChecked(Z)V

    .line 12
    .line 13
    .line 14
    return-void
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

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.cardview.widget.CardView"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->isClickable()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 21
    .line 22
    .line 23
    iget-boolean p0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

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

.method protected final onMeasure(II)V
    .locals 10

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/cardview/widget/CardView;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->getMeasuredWidth()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->getMeasuredHeight()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    iget-object p0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 13
    .line 14
    iget-object v0, p0, Lkji;->p:Landroid/graphics/drawable/LayerDrawable;

    .line 15
    .line 16
    if-eqz v0, :cond_7

    .line 17
    .line 18
    iget-object v0, p0, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    .line 19
    .line 20
    iget-boolean v0, v0, Landroidx/cardview/widget/CardView;->a:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lkji;->c()F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    add-float/2addr v0, v0

    .line 29
    float-to-double v0, v0

    .line 30
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    double-to-int v0, v0

    .line 35
    invoke-virtual {p0}, Lkji;->b()F

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-float/2addr v1, v1

    .line 40
    float-to-double v1, v1

    .line 41
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    double-to-int v1, v1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v0, 0x0

    .line 48
    move v1, v0

    .line 49
    :goto_0
    invoke-virtual {p0}, Lkji;->l()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    iget v2, p0, Lkji;->f:I

    .line 56
    .line 57
    sub-int v2, p1, v2

    .line 58
    .line 59
    iget v3, p0, Lkji;->g:I

    .line 60
    .line 61
    sub-int/2addr v2, v3

    .line 62
    sub-int/2addr v2, v1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    iget v2, p0, Lkji;->f:I

    .line 65
    .line 66
    :goto_1
    invoke-virtual {p0}, Lkji;->k()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    iget v3, p0, Lkji;->f:I

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    iget v3, p0, Lkji;->f:I

    .line 76
    .line 77
    sub-int v3, p2, v3

    .line 78
    .line 79
    iget v4, p0, Lkji;->g:I

    .line 80
    .line 81
    sub-int/2addr v3, v4

    .line 82
    sub-int/2addr v3, v0

    .line 83
    :goto_2
    move v9, v3

    .line 84
    invoke-virtual {p0}, Lkji;->l()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_3

    .line 89
    .line 90
    iget p1, p0, Lkji;->f:I

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_3
    iget v3, p0, Lkji;->f:I

    .line 94
    .line 95
    sub-int/2addr p1, v3

    .line 96
    iget v3, p0, Lkji;->g:I

    .line 97
    .line 98
    sub-int/2addr p1, v3

    .line 99
    sub-int/2addr p1, v1

    .line 100
    :goto_3
    invoke-virtual {p0}, Lkji;->k()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_4

    .line 105
    .line 106
    iget v1, p0, Lkji;->f:I

    .line 107
    .line 108
    sub-int/2addr p2, v1

    .line 109
    iget v1, p0, Lkji;->g:I

    .line 110
    .line 111
    sub-int/2addr p2, v1

    .line 112
    sub-int/2addr p2, v0

    .line 113
    goto :goto_4

    .line 114
    :cond_4
    iget p2, p0, Lkji;->f:I

    .line 115
    .line 116
    :goto_4
    move v7, p2

    .line 117
    iget-object p2, p0, Lkji;->b:Lcom/google/android/material/card/MaterialCardView;

    .line 118
    .line 119
    invoke-virtual {p2}, Lcom/google/android/material/card/MaterialCardView;->getLayoutDirection()I

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    const/4 v0, 0x1

    .line 124
    if-ne p2, v0, :cond_5

    .line 125
    .line 126
    move v8, v2

    .line 127
    goto :goto_5

    .line 128
    :cond_5
    move v8, p1

    .line 129
    :goto_5
    if-eq p2, v0, :cond_6

    .line 130
    .line 131
    move v6, v2

    .line 132
    goto :goto_6

    .line 133
    :cond_6
    move v6, p1

    .line 134
    :goto_6
    iget-object v4, p0, Lkji;->p:Landroid/graphics/drawable/LayerDrawable;

    .line 135
    .line 136
    const/4 v5, 0x2

    .line 137
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/drawable/LayerDrawable;->setLayerInset(IIIII)V

    .line 138
    .line 139
    .line 140
    :cond_7
    return-void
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

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/card/MaterialCardView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 6
    .line 7
    iget-boolean v0, v0, Lkji;->q:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, "MaterialCardView"

    .line 12
    .line 13
    const-string v1, "Setting a custom background is not supported."

    .line 14
    .line 15
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    iput-boolean v1, v0, Lkji;->q:Z

    .line 22
    .line 23
    :cond_0
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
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
.end method

.method public final setChecked(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->toggle()V

    .line 6
    .line 7
    .line 8
    :cond_0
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
.end method

.method public final setClickable(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->setClickable(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lkji;->i()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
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

.method public final toggle()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    xor-int/2addr v0, v1

    .line 17
    iput-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->refreshDrawableState()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 23
    .line 24
    iget-object v2, v0, Lkji;->o:Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget v3, v2, Landroid/graphics/Rect;->bottom:I

    .line 33
    .line 34
    iget-object v4, v0, Lkji;->o:Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    iget v5, v2, Landroid/graphics/Rect;->left:I

    .line 37
    .line 38
    iget v6, v2, Landroid/graphics/Rect;->top:I

    .line 39
    .line 40
    iget v7, v2, Landroid/graphics/Rect;->right:I

    .line 41
    .line 42
    add-int/lit8 v8, v3, -0x1

    .line 43
    .line 44
    invoke-virtual {v4, v5, v6, v7, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 45
    .line 46
    .line 47
    iget-object v0, v0, Lkji;->o:Landroid/graphics/drawable/Drawable;

    .line 48
    .line 49
    iget v4, v2, Landroid/graphics/Rect;->left:I

    .line 50
    .line 51
    iget v5, v2, Landroid/graphics/Rect;->top:I

    .line 52
    .line 53
    iget v2, v2, Landroid/graphics/Rect;->right:I

    .line 54
    .line 55
    invoke-virtual {v0, v4, v5, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->j:Lkji;

    .line 59
    .line 60
    iget-boolean p0, p0, Lcom/google/android/material/card/MaterialCardView;->g:Z

    .line 61
    .line 62
    invoke-virtual {v0, p0, v1}, Lkji;->g(ZZ)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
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
