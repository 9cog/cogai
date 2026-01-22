.class public final Landroidx/camera/core/impl/p1;
.super Landroidx/camera/core/impl/x0;
.source "SourceFile"


# instance fields
.field private final o:Landroid/view/Surface;


# direct methods
.method public constructor <init>(Landroid/view/Surface;)V
    .locals 0

    invoke-direct {p0}, Landroidx/camera/core/impl/x0;-><init>()V

    iput-object p1, p0, Landroidx/camera/core/impl/p1;->o:Landroid/view/Surface;

    return-void
.end method

.method public constructor <init>(Landroid/view/Surface;Landroid/util/Size;I)V
    .locals 0

    invoke-direct {p0, p2, p3}, Landroidx/camera/core/impl/x0;-><init>(Landroid/util/Size;I)V

    iput-object p1, p0, Landroidx/camera/core/impl/p1;->o:Landroid/view/Surface;

    return-void
.end method


# virtual methods
.method public r()Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb5/a<",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/core/impl/p1;->o:Landroid/view/Surface;

    invoke-static {v0}, Lb0/f;->h(Ljava/lang/Object;)Lb5/a;

    move-result-object v0

    return-object v0
.end method
