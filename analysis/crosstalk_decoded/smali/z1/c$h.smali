.class Lz1/c$h;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz1/c;->t(Landroid/view/ViewGroup;Lz1/s;Lz1/s;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lz1/c$k;

.field final synthetic b:Lz1/c;

.field private mViewBounds:Lz1/c$k;


# direct methods
.method constructor <init>(Lz1/c;Lz1/c$k;)V
    .locals 0

    iput-object p1, p0, Lz1/c$h;->b:Lz1/c;

    iput-object p2, p0, Lz1/c$h;->a:Lz1/c$k;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    iput-object p2, p0, Lz1/c$h;->mViewBounds:Lz1/c$k;

    return-void
.end method
