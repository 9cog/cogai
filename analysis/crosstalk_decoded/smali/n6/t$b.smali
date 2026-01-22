.class public final Ln6/t$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln6/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    invoke-direct {p0}, Ln6/t$b;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lz5/b;)Lz5/a;
    .locals 1

    const-string v0, "getClient(...)"

    if-nez p1, :cond_0

    invoke-static {}, Lz5/c;->a()Lz5/a;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lz5/c;->b(Lz5/b;)Lz5/a;

    move-result-object p1

    :goto_0
    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
