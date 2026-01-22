.class public Lc2/p$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc2/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private a:Ljava/lang/String;


# direct methods
.method synthetic constructor <init>(Lc2/u0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic c(Lc2/p$a;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lc2/p$a;->a:Ljava/lang/String;

    return-object p0
.end method


# virtual methods
.method public a()Lc2/p;
    .locals 2

    iget-object v0, p0, Lc2/p$a;->a:Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance v0, Lc2/p;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lc2/p;-><init>(Lc2/p$a;Lc2/v0;)V

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Product type must be set"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public b(Ljava/lang/String;)Lc2/p$a;
    .locals 0

    iput-object p1, p0, Lc2/p$a;->a:Ljava/lang/String;

    return-object p0
.end method
