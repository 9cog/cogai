.class final Lr8/d$b;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr8/d;-><init>(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/l<",
        "Ljava/lang/Throwable;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Lr8/d;


# direct methods
.method constructor <init>(Lr8/d;)V
    .locals 0

    iput-object p1, p0, Lr8/d$b;->e:Lr8/d;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    iget-object p1, p0, Lr8/d$b;->e:Lr8/d;

    invoke-virtual {p1}, Lr8/d;->h()V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lr8/d$b;->a(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
