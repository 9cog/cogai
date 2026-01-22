.class public Lke;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfw;


# instance fields
.field private a:Landroid/content/Context;

.field private b:Landroid/widget/ListAdapter;

.field private c:I

.field private d:I

.field public e:Lje;

.field public f:I

.field public g:I

.field public h:Z

.field public i:Z

.field public j:I

.field k:I

.field public l:Landroid/view/View;

.field public m:Landroid/widget/AdapterView$OnItemClickListener;

.field public n:Landroid/widget/AdapterView$OnItemSelectedListener;

.field final o:Lkd;

.field final p:Landroid/os/Handler;

.field public q:Z

.field public r:Landroid/widget/PopupWindow;

.field private s:I

.field private t:Z

.field private u:Landroid/database/DataSetObserver;

.field private final v:Lkc;

.field private final w:Lkb;

.field private final x:Landroid/graphics/Rect;

.field private y:Landroid/graphics/Rect;

.field private final z:Lkd;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lke;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I[B)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I[B)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p4, -0x2

    iput p4, p0, Lke;->c:I

    iput p4, p0, Lke;->f:I

    const/16 p4, 0x3ea

    iput p4, p0, Lke;->s:I

    const/4 p4, 0x0

    iput p4, p0, Lke;->j:I

    const v0, 0x7fffffff

    iput v0, p0, Lke;->k:I

    new-instance v0, Lkd;

    invoke-direct {v0, p0, p4}, Lkd;-><init>(Lke;I)V

    iput-object v0, p0, Lke;->o:Lkd;

    new-instance v0, Lkc;

    invoke-direct {v0, p0}, Lkc;-><init>(Lke;)V

    iput-object v0, p0, Lke;->v:Lkc;

    new-instance v0, Lkb;

    invoke-direct {v0, p0}, Lkb;-><init>(Lke;)V

    iput-object v0, p0, Lke;->w:Lkb;

    new-instance v0, Lkd;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lkd;-><init>(Lke;I)V

    iput-object v0, p0, Lke;->z:Lkd;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lke;->x:Landroid/graphics/Rect;

    iput-object p1, p0, Lke;->a:Landroid/content/Context;

    new-instance v0, Landroid/os/Handler;

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lke;->p:Landroid/os/Handler;

    .line 4
    sget-object v0, Led;->o:[I

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    .line 5
    invoke-virtual {v0, p4, p4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Lke;->g:I

    .line 6
    invoke-virtual {v0, v1, p4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p4

    iput p4, p0, Lke;->d:I

    if-eqz p4, :cond_0

    iput-boolean v1, p0, Lke;->t:Z

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p4, Lhi;

    .line 8
    invoke-direct {p4, p1, p2, p3}, Lhi;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object p4, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 9
    invoke-virtual {p4, v1}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lke;->g:I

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

.method public final aL()Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lke;->e:Lje;

    .line 2
    .line 3
    return-object p0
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
    .locals 1

    .line 1
    iget-boolean v0, p0, Lke;->t:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    iget p0, p0, Lke;->d:I

    .line 8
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
.end method

.method public final c()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public e(Landroid/widget/ListAdapter;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lke;->u:Landroid/database/DataSetObserver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lka;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lka;-><init>(Lke;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lke;->u:Landroid/database/DataSetObserver;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v1, p0, Lke;->b:Landroid/widget/ListAdapter;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v1, v0}, Landroid/widget/ListAdapter;->unregisterDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    iput-object p1, p0, Lke;->b:Landroid/widget/ListAdapter;

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lke;->u:Landroid/database/DataSetObserver;

    .line 25
    .line 26
    invoke-interface {p1, v0}, Landroid/widget/ListAdapter;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    iget-object p1, p0, Lke;->e:Lje;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    iget-object p0, p0, Lke;->b:Landroid/widget/ListAdapter;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Lje;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 36
    .line 37
    .line 38
    :cond_3
    return-void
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

.method public final f(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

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

.method public final g(I)V
    .locals 0

    .line 1
    iput p1, p0, Lke;->g:I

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

.method public final j(I)V
    .locals 0

    .line 1
    iput p1, p0, Lke;->d:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lke;->t:Z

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

.method public final k()V
    .locals 2

    .line 1
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lke;->e:Lje;

    .line 13
    .line 14
    iget-object v0, p0, Lke;->p:Landroid/os/Handler;

    .line 15
    .line 16
    iget-object p0, p0, Lke;->o:Lkd;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 19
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

.method public final o()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lke;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, -0x1

    .line 8
    return p0

    .line 9
    :cond_0
    iget-object p0, p0, Lke;->e:Lje;

    .line 10
    .line 11
    invoke-virtual {p0}, Lje;->getSelectedItemPosition()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
    .line 16
    .line 17
    .line 18
.end method

.method public p(Landroid/content/Context;Z)Lje;
    .locals 0

    .line 1
    new-instance p0, Lje;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lje;-><init>(Landroid/content/Context;Z)V

    .line 4
    .line 5
    .line 6
    return-object p0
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
.end method

.method public final q()V
    .locals 1

    .line 1
    iget-object p0, p0, Lke;->e:Lje;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lje;->a:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lje;->requestLayout()V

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
.end method

.method public final r(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lke;->x:Landroid/graphics/Rect;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lke;->x:Landroid/graphics/Rect;

    .line 15
    .line 16
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 17
    .line 18
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 19
    .line 20
    add-int/2addr v1, v0

    .line 21
    add-int/2addr v1, p1

    .line 22
    iput v1, p0, Lke;->f:I

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iput p1, p0, Lke;->f:I

    .line 26
    .line 27
    return-void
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

.method public final s()V
    .locals 13

    .line 1
    iget-object v0, p0, Lke;->e:Lje;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lke;->a:Landroid/content/Context;

    .line 7
    .line 8
    iget-boolean v2, p0, Lke;->q:Z

    .line 9
    .line 10
    xor-int/2addr v2, v1

    .line 11
    invoke-virtual {p0, v0, v2}, Lke;->p(Landroid/content/Context;Z)Lje;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lke;->e:Lje;

    .line 16
    .line 17
    iget-object v2, p0, Lke;->b:Landroid/widget/ListAdapter;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Lje;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lke;->e:Lje;

    .line 23
    .line 24
    iget-object v2, p0, Lke;->m:Landroid/widget/AdapterView$OnItemClickListener;

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Lje;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lke;->e:Lje;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lje;->setFocusable(Z)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lke;->e:Lje;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lje;->setFocusableInTouchMode(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lke;->e:Lje;

    .line 40
    .line 41
    new-instance v2, Ljz;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Ljz;-><init>(Lke;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v2}, Lje;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lke;->e:Lje;

    .line 50
    .line 51
    iget-object v2, p0, Lke;->w:Lkb;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Lje;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lke;->n:Landroid/widget/AdapterView$OnItemSelectedListener;

    .line 57
    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    iget-object v2, p0, Lke;->e:Lje;

    .line 61
    .line 62
    invoke-virtual {v2, v0}, Lje;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    iget-object v0, p0, Lke;->e:Lje;

    .line 66
    .line 67
    iget-object v2, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 68
    .line 69
    invoke-virtual {v2, v0}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Landroid/view/ViewGroup;

    .line 80
    .line 81
    :goto_0
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const/4 v2, 0x0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    iget-object v3, p0, Lke;->x:Landroid/graphics/Rect;

    .line 91
    .line 92
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lke;->x:Landroid/graphics/Rect;

    .line 96
    .line 97
    iget v3, v0, Landroid/graphics/Rect;->top:I

    .line 98
    .line 99
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 100
    .line 101
    add-int/2addr v3, v0

    .line 102
    iget-boolean v0, p0, Lke;->t:Z

    .line 103
    .line 104
    if-nez v0, :cond_3

    .line 105
    .line 106
    iget-object v0, p0, Lke;->x:Landroid/graphics/Rect;

    .line 107
    .line 108
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 109
    .line 110
    neg-int v0, v0

    .line 111
    iput v0, p0, Lke;->d:I

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    iget-object v0, p0, Lke;->x:Landroid/graphics/Rect;

    .line 115
    .line 116
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 117
    .line 118
    .line 119
    move v3, v2

    .line 120
    :cond_3
    :goto_1
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 121
    .line 122
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getInputMethodMode()I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    const/4 v4, 0x2

    .line 127
    if-ne v0, v4, :cond_4

    .line 128
    .line 129
    move v0, v1

    .line 130
    goto :goto_2

    .line 131
    :cond_4
    move v0, v2

    .line 132
    :goto_2
    iget-object v4, p0, Lke;->l:Landroid/view/View;

    .line 133
    .line 134
    iget v5, p0, Lke;->d:I

    .line 135
    .line 136
    iget-object v6, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 137
    .line 138
    invoke-virtual {v6, v4, v5, v0}, Landroid/widget/PopupWindow;->getMaxAvailableHeight(Landroid/view/View;IZ)I

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    iget v4, p0, Lke;->c:I

    .line 143
    .line 144
    const/4 v5, -0x2

    .line 145
    const/4 v6, -0x1

    .line 146
    if-ne v4, v6, :cond_5

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_5
    iget v4, p0, Lke;->f:I

    .line 150
    .line 151
    if-eq v4, v5, :cond_7

    .line 152
    .line 153
    const/high16 v7, 0x40000000    # 2.0f

    .line 154
    .line 155
    if-eq v4, v6, :cond_6

    .line 156
    .line 157
    invoke-static {v4, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    goto :goto_3

    .line 162
    :cond_6
    iget-object v4, p0, Lke;->a:Landroid/content/Context;

    .line 163
    .line 164
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    iget v4, v4, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 173
    .line 174
    iget-object v8, p0, Lke;->x:Landroid/graphics/Rect;

    .line 175
    .line 176
    iget v9, v8, Landroid/graphics/Rect;->left:I

    .line 177
    .line 178
    iget v8, v8, Landroid/graphics/Rect;->right:I

    .line 179
    .line 180
    add-int/2addr v9, v8

    .line 181
    sub-int/2addr v4, v9

    .line 182
    invoke-static {v4, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    goto :goto_3

    .line 187
    :cond_7
    iget-object v4, p0, Lke;->a:Landroid/content/Context;

    .line 188
    .line 189
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    iget v4, v4, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 198
    .line 199
    iget-object v7, p0, Lke;->x:Landroid/graphics/Rect;

    .line 200
    .line 201
    iget v8, v7, Landroid/graphics/Rect;->left:I

    .line 202
    .line 203
    iget v7, v7, Landroid/graphics/Rect;->right:I

    .line 204
    .line 205
    add-int/2addr v8, v7

    .line 206
    sub-int/2addr v4, v8

    .line 207
    const/high16 v7, -0x80000000

    .line 208
    .line 209
    invoke-static {v4, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    :goto_3
    iget-object v7, p0, Lke;->e:Lje;

    .line 214
    .line 215
    invoke-virtual {v7, v4, v0}, Lje;->b(II)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-lez v0, :cond_8

    .line 220
    .line 221
    iget-object v4, p0, Lke;->e:Lje;

    .line 222
    .line 223
    invoke-virtual {v4}, Lje;->getPaddingTop()I

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    iget-object v7, p0, Lke;->e:Lje;

    .line 228
    .line 229
    invoke-virtual {v7}, Lje;->getPaddingBottom()I

    .line 230
    .line 231
    .line 232
    move-result v7

    .line 233
    add-int/2addr v4, v7

    .line 234
    add-int/2addr v3, v4

    .line 235
    goto :goto_4

    .line 236
    :cond_8
    move v3, v2

    .line 237
    :goto_4
    invoke-virtual {p0}, Lke;->w()Z

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    iget-object v7, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 242
    .line 243
    iget v8, p0, Lke;->s:I

    .line 244
    .line 245
    invoke-virtual {v7, v8}, Landroid/widget/PopupWindow;->setWindowLayoutType(I)V

    .line 246
    .line 247
    .line 248
    iget-object v7, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 249
    .line 250
    invoke-virtual {v7}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 251
    .line 252
    .line 253
    move-result v7

    .line 254
    add-int/2addr v0, v3

    .line 255
    if-eqz v7, :cond_14

    .line 256
    .line 257
    iget-object v3, p0, Lke;->l:Landroid/view/View;

    .line 258
    .line 259
    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-nez v3, :cond_9

    .line 264
    .line 265
    goto/16 :goto_c

    .line 266
    .line 267
    :cond_9
    iget v3, p0, Lke;->f:I

    .line 268
    .line 269
    if-ne v3, v6, :cond_a

    .line 270
    .line 271
    move v3, v6

    .line 272
    goto :goto_5

    .line 273
    :cond_a
    if-ne v3, v5, :cond_b

    .line 274
    .line 275
    iget-object v3, p0, Lke;->l:Landroid/view/View;

    .line 276
    .line 277
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    :cond_b
    :goto_5
    iget v7, p0, Lke;->c:I

    .line 282
    .line 283
    if-ne v7, v6, :cond_10

    .line 284
    .line 285
    if-eq v1, v4, :cond_c

    .line 286
    .line 287
    move v0, v6

    .line 288
    :cond_c
    if-eqz v4, :cond_e

    .line 289
    .line 290
    iget-object v4, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 291
    .line 292
    iget v5, p0, Lke;->f:I

    .line 293
    .line 294
    if-ne v5, v6, :cond_d

    .line 295
    .line 296
    move v5, v6

    .line 297
    goto :goto_6

    .line 298
    :cond_d
    move v5, v2

    .line 299
    :goto_6
    invoke-virtual {v4, v5}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 300
    .line 301
    .line 302
    iget-object v4, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 303
    .line 304
    invoke-virtual {v4, v2}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 305
    .line 306
    .line 307
    goto :goto_7

    .line 308
    :cond_e
    iget-object v4, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 309
    .line 310
    iget v5, p0, Lke;->f:I

    .line 311
    .line 312
    if-ne v5, v6, :cond_f

    .line 313
    .line 314
    move v2, v6

    .line 315
    :cond_f
    invoke-virtual {v4, v2}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 316
    .line 317
    .line 318
    iget-object v2, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 319
    .line 320
    invoke-virtual {v2, v6}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 321
    .line 322
    .line 323
    goto :goto_7

    .line 324
    :cond_10
    if-eq v7, v5, :cond_11

    .line 325
    .line 326
    move v0, v7

    .line 327
    :cond_11
    :goto_7
    iget-object v2, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 328
    .line 329
    invoke-virtual {v2, v1}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 330
    .line 331
    .line 332
    iget-object v7, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 333
    .line 334
    iget-object v8, p0, Lke;->l:Landroid/view/View;

    .line 335
    .line 336
    iget v9, p0, Lke;->g:I

    .line 337
    .line 338
    iget v10, p0, Lke;->d:I

    .line 339
    .line 340
    if-gez v3, :cond_12

    .line 341
    .line 342
    move v11, v6

    .line 343
    goto :goto_8

    .line 344
    :cond_12
    move v11, v3

    .line 345
    :goto_8
    if-gez v0, :cond_13

    .line 346
    .line 347
    move v12, v6

    .line 348
    goto :goto_9

    .line 349
    :cond_13
    move v12, v0

    .line 350
    :goto_9
    invoke-virtual/range {v7 .. v12}, Landroid/widget/PopupWindow;->update(Landroid/view/View;IIII)V

    .line 351
    .line 352
    .line 353
    return-void

    .line 354
    :cond_14
    iget v2, p0, Lke;->f:I

    .line 355
    .line 356
    if-ne v2, v6, :cond_15

    .line 357
    .line 358
    move v2, v6

    .line 359
    goto :goto_a

    .line 360
    :cond_15
    if-ne v2, v5, :cond_16

    .line 361
    .line 362
    iget-object v2, p0, Lke;->l:Landroid/view/View;

    .line 363
    .line 364
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 365
    .line 366
    .line 367
    move-result v2

    .line 368
    :cond_16
    :goto_a
    iget v3, p0, Lke;->c:I

    .line 369
    .line 370
    if-ne v3, v6, :cond_17

    .line 371
    .line 372
    move v0, v6

    .line 373
    goto :goto_b

    .line 374
    :cond_17
    if-eq v3, v5, :cond_18

    .line 375
    .line 376
    move v0, v3

    .line 377
    :cond_18
    :goto_b
    iget-object v3, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 378
    .line 379
    invoke-virtual {v3, v2}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 380
    .line 381
    .line 382
    iget-object v2, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 383
    .line 384
    invoke-virtual {v2, v0}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 385
    .line 386
    .line 387
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 388
    .line 389
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setIsClippedToScreen(Z)V

    .line 390
    .line 391
    .line 392
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 393
    .line 394
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 395
    .line 396
    .line 397
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 398
    .line 399
    iget-object v1, p0, Lke;->v:Lkc;

    .line 400
    .line 401
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setTouchInterceptor(Landroid/view/View$OnTouchListener;)V

    .line 402
    .line 403
    .line 404
    iget-boolean v0, p0, Lke;->i:Z

    .line 405
    .line 406
    if-eqz v0, :cond_19

    .line 407
    .line 408
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 409
    .line 410
    iget-boolean v1, p0, Lke;->h:Z

    .line 411
    .line 412
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setOverlapAnchor(Z)V

    .line 413
    .line 414
    .line 415
    :cond_19
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 416
    .line 417
    iget-object v1, p0, Lke;->y:Landroid/graphics/Rect;

    .line 418
    .line 419
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setEpicenterBounds(Landroid/graphics/Rect;)V

    .line 420
    .line 421
    .line 422
    iget-object v0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 423
    .line 424
    iget-object v1, p0, Lke;->l:Landroid/view/View;

    .line 425
    .line 426
    iget v2, p0, Lke;->g:I

    .line 427
    .line 428
    iget v3, p0, Lke;->d:I

    .line 429
    .line 430
    iget v4, p0, Lke;->j:I

    .line 431
    .line 432
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;III)V

    .line 433
    .line 434
    .line 435
    iget-object v0, p0, Lke;->e:Lje;

    .line 436
    .line 437
    invoke-virtual {v0, v6}, Lje;->setSelection(I)V

    .line 438
    .line 439
    .line 440
    iget-boolean v0, p0, Lke;->q:Z

    .line 441
    .line 442
    if-eqz v0, :cond_1a

    .line 443
    .line 444
    iget-object v0, p0, Lke;->e:Lje;

    .line 445
    .line 446
    invoke-virtual {v0}, Lje;->isInTouchMode()Z

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    if-eqz v0, :cond_1b

    .line 451
    .line 452
    :cond_1a
    invoke-virtual {p0}, Lke;->q()V

    .line 453
    .line 454
    .line 455
    :cond_1b
    iget-boolean v0, p0, Lke;->q:Z

    .line 456
    .line 457
    if-nez v0, :cond_1c

    .line 458
    .line 459
    iget-object v0, p0, Lke;->p:Landroid/os/Handler;

    .line 460
    .line 461
    iget-object p0, p0, Lke;->z:Lkd;

    .line 462
    .line 463
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 464
    .line 465
    .line 466
    :cond_1c
    :goto_c
    return-void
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

.method public final t(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Landroid/graphics/Rect;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iput-object v0, p0, Lke;->y:Landroid/graphics/Rect;

    .line 11
    .line 12
    return-void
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

.method public final u()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final v(Landroid/widget/PopupWindow$OnDismissListener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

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

.method public final w()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/PopupWindow;->getInputMethodMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x2

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final x()V
    .locals 1

    .line 1
    iget-object p0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, v0}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    .line 5
    .line 6
    .line 7
    return-void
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

.method public final y()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lke;->q:Z

    .line 3
    .line 4
    iget-object p0, p0, Lke;->r:Landroid/widget/PopupWindow;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    .line 7
    .line 8
    .line 9
    return-void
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
