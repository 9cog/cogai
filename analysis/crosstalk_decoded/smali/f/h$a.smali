.class public final Lf/h$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Lg/d$f;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lg/d$b;->a:Lg/d$b;

    iput-object v0, p0, Lf/h$a;->a:Lg/d$f;

    return-void
.end method


# virtual methods
.method public final a()Lf/h;
    .locals 2

    new-instance v0, Lf/h;

    invoke-direct {v0}, Lf/h;-><init>()V

    iget-object v1, p0, Lf/h$a;->a:Lg/d$f;

    invoke-virtual {v0, v1}, Lf/h;->b(Lg/d$f;)V

    return-object v0
.end method

.method public final b(Lg/d$f;)Lf/h$a;
    .locals 1

    const-string v0, "mediaType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lf/h$a;->a:Lg/d$f;

    return-object p0
.end method
