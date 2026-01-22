.class public Lb3/v;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;)Lb3/w;
    .locals 1

    sget-object v0, Lb3/x;->c:Lb3/x;

    invoke-static {p0, v0}, Lb3/v;->b(Landroid/content/Context;Lb3/x;)Lb3/w;

    move-result-object p0

    return-object p0
.end method

.method public static b(Landroid/content/Context;Lb3/x;)Lb3/w;
    .locals 1

    new-instance v0, Ld3/d;

    invoke-direct {v0, p0, p1}, Ld3/d;-><init>(Landroid/content/Context;Lb3/x;)V

    return-object v0
.end method
