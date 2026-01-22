.class Lx/l1$b;
.super Landroidx/camera/core/impl/x0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx/l1;-><init>(Landroid/util/Size;Landroidx/camera/core/impl/h0;Lx/z;Landroid/util/Range;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic o:Lx/l1;


# direct methods
.method constructor <init>(Lx/l1;Landroid/util/Size;I)V
    .locals 0

    iput-object p1, p0, Lx/l1$b;->o:Lx/l1;

    invoke-direct {p0, p2, p3}, Landroidx/camera/core/impl/x0;-><init>(Landroid/util/Size;I)V

    return-void
.end method


# virtual methods
.method protected r()Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb5/a<",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lx/l1$b;->o:Lx/l1;

    iget-object v0, v0, Lx/l1;->f:Lb5/a;

    return-object v0
.end method
