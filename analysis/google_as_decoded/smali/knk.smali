.class public final Lknk;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "PG"


# instance fields
.field public a:Lknr;

.field public b:Lkju;

.field c:Landroid/graphics/ColorFilter;

.field public d:Landroid/content/res/ColorStateList;

.field e:Landroid/content/res/ColorStateList;

.field f:Landroid/content/res/ColorStateList;

.field g:Landroid/content/res/ColorStateList;

.field h:Landroid/graphics/PorterDuff$Mode;

.field i:Landroid/graphics/Rect;

.field j:F

.field public k:F

.field l:F

.field m:I

.field public n:F

.field o:F

.field p:F

.field q:I

.field r:I

.field s:I

.field t:I

.field u:Z

.field v:Landroid/graphics/Paint$Style;

.field w:Lnls;


# direct methods
.method public constructor <init>(Lknk;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lknk;->d:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lknk;->e:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lknk;->f:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lknk;->g:Landroid/content/res/ColorStateList;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v1, p0, Lknk;->h:Landroid/graphics/PorterDuff$Mode;

    iput-object v0, p0, Lknk;->i:Landroid/graphics/Rect;

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, p0, Lknk;->j:F

    iput v1, p0, Lknk;->k:F

    const/16 v1, 0xff

    iput v1, p0, Lknk;->m:I

    const/4 v1, 0x0

    iput v1, p0, Lknk;->n:F

    iput v1, p0, Lknk;->o:F

    iput v1, p0, Lknk;->p:F

    const/4 v2, 0x0

    iput v2, p0, Lknk;->q:I

    iput v2, p0, Lknk;->r:I

    iput v2, p0, Lknk;->s:I

    iput v2, p0, Lknk;->t:I

    iput-boolean v2, p0, Lknk;->u:Z

    sget-object v3, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v3, p0, Lknk;->v:Landroid/graphics/Paint$Style;

    .line 2
    iget-object v3, p1, Lknk;->a:Lknr;

    iput-object v3, p0, Lknk;->a:Lknr;

    .line 3
    iget-object v3, p1, Lknk;->w:Lnls;

    iput-object v3, p0, Lknk;->w:Lnls;

    .line 4
    iget-object v3, p1, Lknk;->b:Lkju;

    iput-object v3, p0, Lknk;->b:Lkju;

    .line 5
    iget v3, p1, Lknk;->l:F

    iput v3, p0, Lknk;->l:F

    .line 6
    iget-object v3, p1, Lknk;->c:Landroid/graphics/ColorFilter;

    iput-object v3, p0, Lknk;->c:Landroid/graphics/ColorFilter;

    .line 7
    iget-object v3, p1, Lknk;->d:Landroid/content/res/ColorStateList;

    iput-object v3, p0, Lknk;->d:Landroid/content/res/ColorStateList;

    .line 8
    iget-object v3, p1, Lknk;->e:Landroid/content/res/ColorStateList;

    iput-object v3, p0, Lknk;->e:Landroid/content/res/ColorStateList;

    .line 9
    iget-object v3, p1, Lknk;->h:Landroid/graphics/PorterDuff$Mode;

    iput-object v3, p0, Lknk;->h:Landroid/graphics/PorterDuff$Mode;

    .line 10
    iget-object v3, p1, Lknk;->g:Landroid/content/res/ColorStateList;

    iput-object v3, p0, Lknk;->g:Landroid/content/res/ColorStateList;

    .line 11
    iget v3, p1, Lknk;->m:I

    iput v3, p0, Lknk;->m:I

    .line 12
    iget v3, p1, Lknk;->j:F

    iput v3, p0, Lknk;->j:F

    .line 13
    iget v3, p1, Lknk;->s:I

    iput v3, p0, Lknk;->s:I

    .line 14
    iget v3, p1, Lknk;->q:I

    iput v2, p0, Lknk;->q:I

    .line 15
    iget-boolean v3, p1, Lknk;->u:Z

    iput-boolean v2, p0, Lknk;->u:Z

    .line 16
    iget v3, p1, Lknk;->k:F

    iput v3, p0, Lknk;->k:F

    .line 17
    iget v3, p1, Lknk;->n:F

    iput v3, p0, Lknk;->n:F

    .line 18
    iget v3, p1, Lknk;->o:F

    iput v3, p0, Lknk;->o:F

    .line 19
    iget v3, p1, Lknk;->p:F

    iput v1, p0, Lknk;->p:F

    .line 20
    iget v1, p1, Lknk;->r:I

    iput v1, p0, Lknk;->r:I

    .line 21
    iget v1, p1, Lknk;->t:I

    iput v2, p0, Lknk;->t:I

    .line 22
    iget-object v1, p1, Lknk;->f:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lknk;->f:Landroid/content/res/ColorStateList;

    .line 23
    iget-object v0, p1, Lknk;->v:Landroid/graphics/Paint$Style;

    iput-object v0, p0, Lknk;->v:Landroid/graphics/Paint$Style;

    .line 24
    iget-object p1, p1, Lknk;->i:Landroid/graphics/Rect;

    if-eqz p1, :cond_0

    new-instance v0, Landroid/graphics/Rect;

    .line 25
    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iput-object v0, p0, Lknk;->i:Landroid/graphics/Rect;

    :cond_0
    return-void
.end method

.method public constructor <init>(Lknr;)V
    .locals 2

    .line 26
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lknk;->d:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lknk;->e:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lknk;->f:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lknk;->g:Landroid/content/res/ColorStateList;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v1, p0, Lknk;->h:Landroid/graphics/PorterDuff$Mode;

    iput-object v0, p0, Lknk;->i:Landroid/graphics/Rect;

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, p0, Lknk;->j:F

    iput v1, p0, Lknk;->k:F

    const/16 v1, 0xff

    iput v1, p0, Lknk;->m:I

    const/4 v1, 0x0

    iput v1, p0, Lknk;->n:F

    iput v1, p0, Lknk;->o:F

    iput v1, p0, Lknk;->p:F

    const/4 v1, 0x0

    iput v1, p0, Lknk;->q:I

    iput v1, p0, Lknk;->r:I

    iput v1, p0, Lknk;->s:I

    iput v1, p0, Lknk;->t:I

    iput-boolean v1, p0, Lknk;->u:Z

    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v1, p0, Lknk;->v:Landroid/graphics/Paint$Style;

    iput-object p1, p0, Lknk;->a:Lknr;

    iput-object v0, p0, Lknk;->b:Lkju;

    return-void
.end method


# virtual methods
.method public final getChangingConfigurations()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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

.method public final newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    new-instance v0, Lknm;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lknm;-><init>(Lknk;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    iput-boolean p0, v0, Lknm;->e:Z

    .line 8
    .line 9
    iput-boolean p0, v0, Lknm;->f:Z

    .line 10
    .line 11
    return-object v0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
