.class public final synthetic Landroidx/camera/camera2/internal/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/a;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/s;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/s;Ljava/util/List;III)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/l;->a:Landroidx/camera/camera2/internal/s;

    iput-object p2, p0, Landroidx/camera/camera2/internal/l;->b:Ljava/util/List;

    iput p3, p0, Landroidx/camera/camera2/internal/l;->c:I

    iput p4, p0, Landroidx/camera/camera2/internal/l;->d:I

    iput p5, p0, Landroidx/camera/camera2/internal/l;->e:I

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Lb5/a;
    .locals 6

    iget-object v0, p0, Landroidx/camera/camera2/internal/l;->a:Landroidx/camera/camera2/internal/s;

    iget-object v1, p0, Landroidx/camera/camera2/internal/l;->b:Ljava/util/List;

    iget v2, p0, Landroidx/camera/camera2/internal/l;->c:I

    iget v3, p0, Landroidx/camera/camera2/internal/l;->d:I

    iget v4, p0, Landroidx/camera/camera2/internal/l;->e:I

    move-object v5, p1

    check-cast v5, Ljava/lang/Void;

    invoke-static/range {v0 .. v5}, Landroidx/camera/camera2/internal/s;->p(Landroidx/camera/camera2/internal/s;Ljava/util/List;IIILjava/lang/Void;)Lb5/a;

    move-result-object p1

    return-object p1
.end method
