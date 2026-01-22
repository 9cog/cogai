.class public abstract Lq3/hi;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static f(FFFFF)Lq3/hi;
    .locals 6

    new-instance p4, Lq3/fi;

    const/4 v5, 0x0

    move-object v0, p4

    move v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    invoke-direct/range {v0 .. v5}, Lq3/fi;-><init>(FFFFF)V

    return-object p4
.end method


# virtual methods
.method abstract a()F
.end method

.method abstract b()F
.end method

.method abstract c()F
.end method

.method abstract d()F
.end method

.method abstract e()F
.end method
