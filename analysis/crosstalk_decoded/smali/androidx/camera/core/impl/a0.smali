.class public Landroidx/camera/core/impl/a0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/impl/a0$a;
    }
.end annotation


# static fields
.field private static final a:Landroidx/camera/core/impl/w;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/camera/core/impl/a0$a;

    invoke-direct {v0}, Landroidx/camera/core/impl/a0$a;-><init>()V

    sput-object v0, Landroidx/camera/core/impl/a0;->a:Landroidx/camera/core/impl/w;

    return-void
.end method

.method public static a()Landroidx/camera/core/impl/w;
    .locals 1

    sget-object v0, Landroidx/camera/core/impl/a0;->a:Landroidx/camera/core/impl/w;

    return-object v0
.end method
