.class final Lklp;
.super Landroid/animation/AnimatorListenerAdapter;
.source "PG"


# instance fields
.field final synthetic a:Lkls;


# direct methods
.method public constructor <init>(Lkls;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lklp;->a:Lkls;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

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
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lklp;->a:Lkls;

    .line 5
    .line 6
    invoke-virtual {p1}, Lkls;->a()V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lklp;->a:Lkls;

    .line 10
    .line 11
    iget-object p1, p0, Lkls;->i:Lakr;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lkls;->j:Lkmk;

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lakr;->b(Landroid/graphics/drawable/Drawable;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
