.class abstract Lz/o$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x408
    name = "c"
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static e(II)Lz/o$c;
    .locals 3

    new-instance v0, Lz/c;

    new-instance v1, Lh0/v;

    invoke-direct {v1}, Lh0/v;-><init>()V

    new-instance v2, Lh0/v;

    invoke-direct {v2}, Lh0/v;-><init>()V

    invoke-direct {v0, v1, v2, p0, p1}, Lz/c;-><init>(Lh0/v;Lh0/v;II)V

    return-object v0
.end method


# virtual methods
.method abstract a()Lh0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/v<",
            "Landroidx/camera/core/o;",
            ">;"
        }
    .end annotation
.end method

.method abstract b()I
.end method

.method abstract c()I
.end method

.method abstract d()Lh0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/v<",
            "Lz/f0;",
            ">;"
        }
    .end annotation
.end method
