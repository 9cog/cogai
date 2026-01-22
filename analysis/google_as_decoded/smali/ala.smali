.class final Lala;
.super Lalc;
.source "PG"


# instance fields
.field public a:[I

.field b:Lud;

.field c:F

.field d:Lud;

.field e:F

.field f:F

.field g:F

.field h:F

.field i:F

.field j:Landroid/graphics/Paint$Cap;

.field k:Landroid/graphics/Paint$Join;

.field l:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lalc;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lala;->c:F

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, p0, Lala;->e:F

    iput v1, p0, Lala;->f:F

    iput v0, p0, Lala;->g:F

    iput v1, p0, Lala;->h:F

    iput v0, p0, Lala;->i:F

    sget-object v0, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    iput-object v0, p0, Lala;->j:Landroid/graphics/Paint$Cap;

    sget-object v0, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    iput-object v0, p0, Lala;->k:Landroid/graphics/Paint$Join;

    const/high16 v0, 0x40800000    # 4.0f

    iput v0, p0, Lala;->l:F

    return-void
.end method

.method public constructor <init>(Lala;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1}, Lalc;-><init>(Lalc;)V

    const/4 v0, 0x0

    iput v0, p0, Lala;->c:F

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, p0, Lala;->e:F

    iput v1, p0, Lala;->f:F

    iput v0, p0, Lala;->g:F

    iput v1, p0, Lala;->h:F

    iput v0, p0, Lala;->i:F

    sget-object v0, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    iput-object v0, p0, Lala;->j:Landroid/graphics/Paint$Cap;

    sget-object v0, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    iput-object v0, p0, Lala;->k:Landroid/graphics/Paint$Join;

    const/high16 v0, 0x40800000    # 4.0f

    iput v0, p0, Lala;->l:F

    .line 3
    iget-object v0, p1, Lala;->a:[I

    const/4 v0, 0x0

    iput-object v0, p0, Lala;->a:[I

    .line 4
    iget-object v0, p1, Lala;->b:Lud;

    iput-object v0, p0, Lala;->b:Lud;

    .line 5
    iget v0, p1, Lala;->c:F

    iput v0, p0, Lala;->c:F

    .line 6
    iget v0, p1, Lala;->e:F

    iput v0, p0, Lala;->e:F

    .line 7
    iget-object v0, p1, Lala;->d:Lud;

    iput-object v0, p0, Lala;->d:Lud;

    .line 8
    iget v0, p1, Lala;->o:I

    iput v0, p0, Lala;->o:I

    .line 9
    iget v0, p1, Lala;->f:F

    iput v0, p0, Lala;->f:F

    .line 10
    iget v0, p1, Lala;->g:F

    iput v0, p0, Lala;->g:F

    .line 11
    iget v0, p1, Lala;->h:F

    iput v0, p0, Lala;->h:F

    .line 12
    iget v0, p1, Lala;->i:F

    iput v0, p0, Lala;->i:F

    .line 13
    iget-object v0, p1, Lala;->j:Landroid/graphics/Paint$Cap;

    iput-object v0, p0, Lala;->j:Landroid/graphics/Paint$Cap;

    .line 14
    iget-object v0, p1, Lala;->k:Landroid/graphics/Paint$Join;

    iput-object v0, p0, Lala;->k:Landroid/graphics/Paint$Join;

    .line 15
    iget p1, p1, Lala;->l:F

    iput p1, p0, Lala;->l:F

    return-void
.end method


# virtual methods
.method getFillAlpha()F
    .locals 0

    .line 1
    iget p0, p0, Lala;->f:F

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

.method getFillColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lala;->d:Lud;

    .line 2
    .line 3
    iget p0, p0, Lud;->a:I

    .line 4
    .line 5
    return p0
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

.method getStrokeAlpha()F
    .locals 0

    .line 1
    iget p0, p0, Lala;->e:F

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

.method getStrokeColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lala;->b:Lud;

    .line 2
    .line 3
    iget p0, p0, Lud;->a:I

    .line 4
    .line 5
    return p0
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

.method getStrokeWidth()F
    .locals 0

    .line 1
    iget p0, p0, Lala;->c:F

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

.method getTrimPathEnd()F
    .locals 0

    .line 1
    iget p0, p0, Lala;->h:F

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

.method getTrimPathOffset()F
    .locals 0

    .line 1
    iget p0, p0, Lala;->i:F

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

.method getTrimPathStart()F
    .locals 0

    .line 1
    iget p0, p0, Lala;->g:F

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

.method public final i()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lala;->d:Lud;

    .line 2
    .line 3
    invoke-virtual {v0}, Lud;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lala;->b:Lud;

    .line 10
    .line 11
    invoke-virtual {p0}, Lud;->b()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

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

.method public final j([I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lala;->d:Lud;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lud;->c([I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Lala;->b:Lud;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lud;->c([I)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    or-int/2addr p0, v0

    .line 14
    return p0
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

.method setFillAlpha(F)V
    .locals 0

    .line 1
    iput p1, p0, Lala;->f:F

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method setFillColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lala;->d:Lud;

    .line 2
    .line 3
    iput p1, p0, Lud;->a:I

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method setStrokeAlpha(F)V
    .locals 0

    .line 1
    iput p1, p0, Lala;->e:F

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method setStrokeColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lala;->b:Lud;

    .line 2
    .line 3
    iput p1, p0, Lud;->a:I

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method setStrokeWidth(F)V
    .locals 0

    .line 1
    iput p1, p0, Lala;->c:F

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method setTrimPathEnd(F)V
    .locals 0

    .line 1
    iput p1, p0, Lala;->h:F

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method setTrimPathOffset(F)V
    .locals 0

    .line 1
    iput p1, p0, Lala;->i:F

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method setTrimPathStart(F)V
    .locals 0

    .line 1
    iput p1, p0, Lala;->g:F

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
