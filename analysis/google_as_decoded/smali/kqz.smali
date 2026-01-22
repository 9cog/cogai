.class final Lkqz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field final synthetic a:Landroid/widget/TextView;

.field final synthetic b:Lkra;


# direct methods
.method public constructor <init>(Lkra;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lkqz;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    iput-object p1, p0, Lkqz;->b:Lkra;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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


# virtual methods
.method public final onPreDraw()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lkqz;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/TextView;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lkqz;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/widget/TextView;->getLineCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lkqz;->b:Lkra;

    .line 17
    .line 18
    iget v2, v1, Lkra;->e:I

    .line 19
    .line 20
    if-le v0, v2, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lkqz;->a:Landroid/widget/TextView;

    .line 23
    .line 24
    iget v1, v1, Lkra;->c:F

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, v2, v1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lkqz;->a:Landroid/widget/TextView;

    .line 31
    .line 32
    iget-object v1, p0, Lkqz;->b:Lkra;

    .line 33
    .line 34
    iget v3, v1, Lkra;->d:F

    .line 35
    .line 36
    iget v1, v1, Lkra;->c:F

    .line 37
    .line 38
    add-float/2addr v3, v1

    .line 39
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setLineHeight(I)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lkqz;->a:Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/widget/TextView;->invalidate()V

    .line 49
    .line 50
    .line 51
    return v2

    .line 52
    :cond_0
    const/4 p0, 0x1

    .line 53
    return p0
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
