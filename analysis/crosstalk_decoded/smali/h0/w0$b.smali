.class public abstract Lh0/w0$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh0/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static c(Lh0/o0;Ljava/util/List;)Lh0/w0$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/o0;",
            "Ljava/util/List<",
            "Lh0/w0$d;",
            ">;)",
            "Lh0/w0$b;"
        }
    .end annotation

    new-instance v0, Lh0/d;

    invoke-direct {v0, p0, p1}, Lh0/d;-><init>(Lh0/o0;Ljava/util/List;)V

    return-object v0
.end method


# virtual methods
.method public abstract a()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh0/w0$d;",
            ">;"
        }
    .end annotation
.end method

.method public abstract b()Lh0/o0;
.end method
