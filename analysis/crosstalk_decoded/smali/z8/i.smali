.class public Lz8/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static a:Z = false


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public static a(Landroid/content/Context;)V
    .locals 0

    sget-boolean p0, Lz8/i;->a:Z

    if-eqz p0, :cond_0

    return-void

    :cond_0
    const/4 p0, 0x1

    sput-boolean p0, Lz8/i;->a:Z

    return-void
.end method
