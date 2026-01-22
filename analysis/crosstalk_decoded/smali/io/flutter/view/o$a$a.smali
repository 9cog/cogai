.class Lio/flutter/view/o$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/view/o$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lio/flutter/view/o$a;


# direct methods
.method constructor <init>(Lio/flutter/view/o$a;)V
    .locals 0

    iput-object p1, p0, Lio/flutter/view/o$a$a;->a:Lio/flutter/view/o$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    iget-object p1, p0, Lio/flutter/view/o$a$a;->a:Lio/flutter/view/o$a;

    invoke-static {p1}, Lio/flutter/view/o$a;->a(Lio/flutter/view/o$a;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lio/flutter/view/o$a$a;->a:Lio/flutter/view/o$a;

    iget-object p1, p1, Lio/flutter/view/o$a;->e:Lio/flutter/view/o;

    invoke-static {p1}, Lio/flutter/view/o;->m(Lio/flutter/view/o;)Lio/flutter/view/n;

    :cond_0
    return-void
.end method
