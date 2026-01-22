.class public Lh0/u$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh0/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field private static a:Ln/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln/a<",
            "Lx/z;",
            "Lh0/s0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lh0/t;

    invoke-direct {v0}, Lh0/t;-><init>()V

    sput-object v0, Lh0/u$a;->a:Ln/a;

    return-void
.end method

.method public static a(Lx/z;)Lh0/s0;
    .locals 1

    sget-object v0, Lh0/u$a;->a:Ln/a;

    invoke-interface {v0, p0}, Ln/a;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lh0/s0;

    return-object p0
.end method
