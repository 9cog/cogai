.class public final Li8/g1$a;
.super Lq7/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li8/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq7/b<",
        "Li8/g0;",
        "Li8/g1;",
        ">;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 2

    sget-object v0, Li8/g0;->f:Li8/g0$a;

    sget-object v1, Li8/g1$a$a;->e:Li8/g1$a$a;

    invoke-direct {p0, v0, v1}, Lq7/b;-><init>(Lq7/g$c;Ly7/l;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    invoke-direct {p0}, Li8/g1$a;-><init>()V

    return-void
.end method
