.class public abstract Lc0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx/n1;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static e(FFFF)Lx/n1;
    .locals 1

    new-instance v0, Lc0/a;

    invoke-direct {v0, p0, p1, p2, p3}, Lc0/a;-><init>(FFFF)V

    return-object v0
.end method

.method public static f(Lx/n1;)Lx/n1;
    .locals 4

    new-instance v0, Lc0/a;

    invoke-interface {p0}, Lx/n1;->c()F

    move-result v1

    invoke-interface {p0}, Lx/n1;->a()F

    move-result v2

    invoke-interface {p0}, Lx/n1;->b()F

    move-result v3

    invoke-interface {p0}, Lx/n1;->d()F

    move-result p0

    invoke-direct {v0, v1, v2, v3, p0}, Lc0/a;-><init>(FFFF)V

    return-object v0
.end method


# virtual methods
.method public abstract a()F
.end method

.method public abstract b()F
.end method

.method public abstract c()F
.end method

.method public abstract d()F
.end method
