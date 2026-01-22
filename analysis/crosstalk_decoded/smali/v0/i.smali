.class public Lv0/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/i$b;,
        Lv0/i$a;,
        Lv0/i$c;
    }
.end annotation


# direct methods
.method public static a(Landroid/content/Context;Landroid/os/CancellationSignal;[Lv0/i$b;)Landroid/graphics/Typeface;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p0, p1, p2, v0}, Landroidx/core/graphics/f;->b(Landroid/content/Context;Landroid/os/CancellationSignal;[Lv0/i$b;I)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0
.end method

.method public static b(Landroid/content/Context;Landroid/os/CancellationSignal;Lv0/g;)Lv0/i$a;
    .locals 0

    invoke-static {p0, p2, p1}, Lv0/e;->e(Landroid/content/Context;Lv0/g;Landroid/os/CancellationSignal;)Lv0/i$a;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/Context;Lv0/g;IZILandroid/os/Handler;Lv0/i$c;)Landroid/graphics/Typeface;
    .locals 1

    new-instance v0, Lv0/a;

    invoke-direct {v0, p6, p5}, Lv0/a;-><init>(Lv0/i$c;Landroid/os/Handler;)V

    if-eqz p3, :cond_0

    invoke-static {p0, p1, v0, p2, p4}, Lv0/h;->e(Landroid/content/Context;Lv0/g;Lv0/a;II)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p3, 0x0

    invoke-static {p0, p1, p2, p3, v0}, Lv0/h;->d(Landroid/content/Context;Lv0/g;ILjava/util/concurrent/Executor;Lv0/a;)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0
.end method
