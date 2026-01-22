.class public final synthetic Lme/carda/awesome_notifications/core/enumerators/p;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Ljava/lang/String;IIC)Z
    .locals 1

    const/4 v0, 0x0

    if-gt p1, p2, :cond_0

    return v0

    :cond_0
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    move-result p0

    invoke-static {p0}, Ljava/lang/Character;->toLowerCase(C)C

    move-result p0

    if-ne p3, p0, :cond_1

    const/4 v0, 0x1

    :cond_1
    return v0
.end method
