.class Le4/a$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le4/a;->b(Le4/d;)Landroid/animation/Animator$AnimatorListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Le4/d;


# direct methods
.method constructor <init>(Le4/d;)V
    .locals 0

    iput-object p1, p0, Le4/a$a;->a:Le4/d;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    iget-object p1, p0, Le4/a$a;->a:Le4/d;

    invoke-interface {p1}, Le4/d;->b()V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    iget-object p1, p0, Le4/a$a;->a:Le4/d;

    invoke-interface {p1}, Le4/d;->a()V

    return-void
.end method
