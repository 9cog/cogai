.class public final synthetic Ld3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La3/i;


# instance fields
.field public final synthetic a:Lb3/u;


# direct methods
.method public synthetic constructor <init>(Lb3/u;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld3/b;->a:Lb3/u;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Ld3/e;

    check-cast p2, Lw3/m;

    sget v0, Ld3/d;->n:I

    invoke-virtual {p1}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Ld3/a;

    iget-object v0, p0, Ld3/b;->a:Lb3/u;

    invoke-virtual {p1, v0}, Ld3/a;->G1(Lb3/u;)V

    const/4 p1, 0x0

    invoke-virtual {p2, p1}, Lw3/m;->c(Ljava/lang/Object;)V

    return-void
.end method
