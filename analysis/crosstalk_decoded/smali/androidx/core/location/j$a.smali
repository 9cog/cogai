.class Landroidx/core/location/j$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/location/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# direct methods
.method static a(Landroid/location/Location;)F
    .locals 0

    invoke-static {p0}, Landroidx/core/location/f;->a(Landroid/location/Location;)F

    move-result p0

    return p0
.end method

.method static b(Landroid/location/Location;)F
    .locals 0

    invoke-static {p0}, Landroidx/core/location/a;->a(Landroid/location/Location;)F

    move-result p0

    return p0
.end method

.method static c(Landroid/location/Location;)F
    .locals 0

    invoke-static {p0}, Landroidx/core/location/i;->a(Landroid/location/Location;)F

    move-result p0

    return p0
.end method

.method static d(Landroid/location/Location;)Z
    .locals 0

    invoke-static {p0}, Landroidx/core/location/e;->a(Landroid/location/Location;)Z

    move-result p0

    return p0
.end method

.method static e(Landroid/location/Location;)Z
    .locals 0

    invoke-static {p0}, Landroidx/core/location/g;->a(Landroid/location/Location;)Z

    move-result p0

    return p0
.end method

.method static f(Landroid/location/Location;)Z
    .locals 0

    invoke-static {p0}, Landroidx/core/location/d;->a(Landroid/location/Location;)Z

    move-result p0

    return p0
.end method

.method static g(Landroid/location/Location;)V
    .locals 2

    :try_start_0
    invoke-static {}, Landroidx/core/location/j;->d()Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->getByte(Ljava/lang/Object;)B

    move-result v0

    invoke-static {}, Landroidx/core/location/j;->e()I

    move-result v1

    not-int v1, v1

    and-int/2addr v0, v1

    int-to-byte v0, v0

    invoke-static {}, Landroidx/core/location/j;->d()Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, p0, v0}, Ljava/lang/reflect/Field;->setByte(Ljava/lang/Object;B)V
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/IllegalAccessError;

    invoke-direct {v0}, Ljava/lang/IllegalAccessError;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v0

    :catch_1
    move-exception p0

    new-instance v0, Ljava/lang/NoSuchFieldError;

    invoke-direct {v0}, Ljava/lang/NoSuchFieldError;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v0
.end method

.method static h(Landroid/location/Location;)V
    .locals 2

    :try_start_0
    invoke-static {}, Landroidx/core/location/j;->d()Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->getByte(Ljava/lang/Object;)B

    move-result v0

    invoke-static {}, Landroidx/core/location/j;->f()I

    move-result v1

    not-int v1, v1

    and-int/2addr v0, v1

    int-to-byte v0, v0

    invoke-static {}, Landroidx/core/location/j;->d()Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, p0, v0}, Ljava/lang/reflect/Field;->setByte(Ljava/lang/Object;B)V
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/IllegalAccessError;

    invoke-direct {v0}, Ljava/lang/IllegalAccessError;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v0

    :catch_1
    move-exception p0

    new-instance v0, Ljava/lang/NoSuchFieldError;

    invoke-direct {v0}, Ljava/lang/NoSuchFieldError;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v0
.end method

.method static i(Landroid/location/Location;)V
    .locals 2

    :try_start_0
    invoke-static {}, Landroidx/core/location/j;->d()Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->getByte(Ljava/lang/Object;)B

    move-result v0

    invoke-static {}, Landroidx/core/location/j;->g()I

    move-result v1

    not-int v1, v1

    and-int/2addr v0, v1

    int-to-byte v0, v0

    invoke-static {}, Landroidx/core/location/j;->d()Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, p0, v0}, Ljava/lang/reflect/Field;->setByte(Ljava/lang/Object;B)V
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    :goto_0
    new-instance v0, Ljava/lang/IllegalAccessError;

    invoke-direct {v0}, Ljava/lang/IllegalAccessError;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v0
.end method

.method static j(Landroid/location/Location;F)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/core/location/h;->a(Landroid/location/Location;F)V

    return-void
.end method

.method static k(Landroid/location/Location;F)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/core/location/b;->a(Landroid/location/Location;F)V

    return-void
.end method

.method static l(Landroid/location/Location;F)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/core/location/c;->a(Landroid/location/Location;F)V

    return-void
.end method
