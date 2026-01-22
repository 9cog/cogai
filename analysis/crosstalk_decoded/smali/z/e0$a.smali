.class abstract Lz/e0$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x408
    name = "a"
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static d(II)Lz/e0$a;
    .locals 2

    new-instance v0, Lz/f;

    new-instance v1, Lh0/v;

    invoke-direct {v1}, Lh0/v;-><init>()V

    invoke-direct {v0, v1, p0, p1}, Lz/f;-><init>(Lh0/v;II)V

    return-object v0
.end method


# virtual methods
.method abstract a()Lh0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/v<",
            "Lz/e0$b;",
            ">;"
        }
    .end annotation
.end method

.method abstract b()I
.end method

.method abstract c()I
.end method
